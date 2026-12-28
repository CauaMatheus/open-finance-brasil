package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiCensus.Api;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Predicate;

/**
 * The data behind the registry page: entries with provenance, the census fields each redacts by
 * endpoint, the form fields each covers, and the plan fields each masks.
 * Attribution runs the snapshot's own matching, so the page agrees with the redactor.
 *
 * <p>Built on the first request for a registry version; the JSON is reused until the version
 * changes.
 */
public class PiiRegistryReport {

	private static final String CATALOG = "static/js/config-field-catalog.json";

	private static final Gson GSON = new Gson();

	/** The catalog ships inside the jar; parsed on first use. */
	private static final Supplier<List<FormField>> CATALOG_FIELDS = Suppliers.memoize(PiiRegistryReport::readCatalog);

	private static final DateTimeFormatter GENERATED_AT =
		DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm 'UTC'").withZone(ZoneOffset.UTC);

	private final PiiRegistry registry;
	private final PiiPlanCensus plans;

	private volatile Memo memo;

	private record Memo(long version, String json) {
	}

	public PiiRegistryReport(PiiRegistry registry, PiiPlanCensus plans) {
		this.registry = registry;
		this.plans = plans;
	}

	public String json() {
		Memo cached = memo;
		// one read: a swap between two reads would mix versions
		PiiSnapshot snapshot = registry.getCurrent();
		if (cached == null || cached.version() != snapshot.getVersion()) {
			cached = new Memo(snapshot.getVersion(), GSON.toJson(report(snapshot)));
			memo = cached;
		}
		return cached.json();
	}

	/* ---- serialized as-is for the page ---- */

	public record FormField(String target, String section, String label, String description) {
	}

	/** Null members are omitted from the JSON. */
	record Entry(String path, String type, boolean deep, String createdBy, String createdAt,
				 String lastEditedBy, String lastEditedAt, List<FormField> formFields) {
	}

	/** {@code versions} is present only when some loaded version of the API lacks the field. */
	record FieldRef(String path, String rule, List<String> versions) {
	}

	record Message(String label, List<FieldRef> fields) {
	}

	record EndpointDetail(String method, String path, List<Message> messages) {
	}

	record ApiDetail(String title, List<String> versions, List<EndpointDetail> endpoints) {
	}

	/** {@code versions} is present only when some loaded version of the API lacks the field. */
	public record AffectedField(String path, List<String> messages, List<String> versions) {
	}

	public record AffectedEndpoint(String method, String path, List<AffectedField> fields) {
	}

	public record AffectedApi(String title, List<AffectedEndpoint> endpoints) {
	}

	record ApiSummary(String title, int flaggedFields, int endpoints) {
	}

	record ApiVersions(String title, List<String> loaded, List<String> skipped) {
	}

	/** {@code rule} is present only when the redactor masks the field. */
	record PlanField(String key, String label, String rule, boolean conditional) {
	}

	record PlanSection(String title, List<PlanField> fields) {
	}

	record PlanDetail(String name, String displayName, String profile, List<PlanSection> sections) {
	}

	record AffectedPlanField(String key, String label) {
	}

	record AffectedPlan(String name, String displayName, List<AffectedPlanField> fields) {
	}

	record PlanSummary(String name, String displayName, String profile, int flaggedFields, int fields) {
	}

	record Metadata(int censusApiCount) {
	}

	record RegistryView(Metadata metadata, List<ApiSummary> apis, List<PlanSummary> plans, List<Entry> apiRules,
						List<Entry> formRules, List<Entry> whitelist) {
	}

	/** Entry data comes from the registry lists; this only says what each rule affects. */
	record Report(RegistryView registry, Map<String, ApiDetail> apis, Map<String, List<AffectedApi>> rules,
				  Map<String, PlanDetail> plans, Map<String, List<AffectedPlan>> planRules,
				  List<ApiVersions> versions, String generatedAt, int swaggerFileCount, int skippedSwaggerFileCount,
				  long registryVersion) {
	}

	/* ---- assembly ---- */

	private Report report(PiiSnapshot snapshot) {
		PiiCensus census = registry.getCensus();
		Matcher matcher = new Matcher(snapshot);
		Map<String, List<FormField>> formFields = formFieldsByRule(matcher);
		List<String> titles = List.copyOf(census.getTitles());

		// every catalogued API is listed, flagged or not: the page offers them all for browsing
		List<ApiSummary> summaries = new ArrayList<>();
		Map<String, ApiDetail> details = new LinkedHashMap<>();
		for (String title : titles) {
			Api api = census.api(title);
			int flagged = (int) cataloguedPaths(api).stream().filter(path -> matcher.rulePath(path) != null).count();
			summaries.add(new ApiSummary(title, flagged, api.endpoints().size()));
			details.put(title, apiDetail(title, api, census.loadedVersions(title), matcher));
		}

		List<Entry> apiRules = snapshot.getRules().stream()
			.filter(rule -> rule.getType() == PiiRegistryEntry.Type.API)
			.map(rule -> entry(rule, formFields)).toList();
		List<Entry> formRules = snapshot.getRules().stream()
			.filter(rule -> rule.getType() == PiiRegistryEntry.Type.FORM)
			.map(rule -> entry(rule, formFields)).toList();
		List<Entry> whitelist = snapshot.getWhitelist().stream().map(rule -> entry(rule, formFields)).toList();

		Map<String, List<AffectedApi>> affected = new LinkedHashMap<>();
		Map<String, List<AffectedPlan>> affectedPlans = new LinkedHashMap<>();
		for (PiiRule rule : snapshot.getRules()) {
			affected.computeIfAbsent(rule.getPath(),
				path -> affectedApis(census, field -> path.equals(matcher.rulePath(field))));
			affectedPlans.computeIfAbsent(rule.getPath(),
				path -> affectedPlans(field -> path.equals(matcher.rulePath(field.key()))));
		}

		// every plan is listed, flagged or not, like the APIs
		List<PlanSummary> planSummaries = new ArrayList<>();
		Map<String, PlanDetail> planDetails = new LinkedHashMap<>();
		for (PiiPlanCensus.Plan plan : plans.getPlans()) {
			int flagged = (int) plan.fields().stream().filter(field -> matcher.rulePath(field.key()) != null).count();
			planSummaries.add(new PlanSummary(plan.name(), plan.displayName(), plan.profile(), flagged, plan.fields().size()));
			planDetails.put(plan.name(), planDetail(plan, matcher));
		}

		List<ApiVersions> versions = census.getVersions().entrySet().stream()
			.map(api -> new ApiVersions(api.getKey(), List.copyOf(api.getValue().loaded()),
				List.copyOf(api.getValue().skipped())))
			.toList();

		RegistryView view = new RegistryView(new Metadata(titles.size()),
			summaries, planSummaries, apiRules, formRules, whitelist);
		return new Report(view, details, affected, planDetails, affectedPlans, versions,
			GENERATED_AT.format(Instant.now()), census.getSwaggerFileCount(), census.getSkippedSwaggerFileCount(),
			snapshot.getVersion());
	}

	private static Entry entry(PiiRule rule, Map<String, List<FormField>> formFields) {
		PiiRegistryEntry source = rule.getEntry();
		return new Entry(rule.getPath(), source.type().json(), rule.isDeep(),
			source.createdBy(), instant(source.createdAt()),
			source.lastEditedBy(), instant(source.lastEditedAt()),
			formFields.get(rule.getPath()));
	}

	private static String instant(Instant at) {
		return Optional.ofNullable(at).map(Instant::toString).orElse(null);
	}

	private static Set<String> cataloguedPaths(Api api) {
		Set<String> paths = new TreeSet<>();
		api.endpoints().values().forEach(messages ->
			messages.byLabel().values().forEach(message -> paths.addAll(message.fields().keySet())));
		return paths;
	}

	private static ApiDetail apiDetail(String title, Api api, Set<String> loaded, Matcher matcher) {
		List<EndpointDetail> detail = api.endpoints().entrySet().stream()
			.map(endpoint -> new EndpointDetail(endpoint.getKey().method(), endpoint.getKey().path(),
				endpoint.getValue().byLabel().entrySet().stream()
					.map(message -> new Message(message.getKey(), message.getValue().fields().entrySet().stream()
						.map(field -> new FieldRef(field.getKey(), matcher.rulePath(field.getKey()),
							partial(field.getValue(), loaded)))
						.toList()))
					.toList()))
			.toList();
		return new ApiDetail(title, List.copyOf(loaded), detail);
	}

	/** The declaring versions when they are not all of the API's loaded ones; null otherwise, so the JSON omits them. */
	private static List<String> partial(Set<String> declaring, Set<String> loaded) {
		return declaring.size() < loaded.size() ? List.copyOf(declaring) : null;
	}

	/** The census fields satisfying {@code affects}, grouped by API and endpoint, each with the messages carrying it. */
	static List<AffectedApi> affectedApis(PiiCensus census, Predicate<String> affects) {
		List<AffectedApi> affected = new ArrayList<>();
		for (String title : census.getTitles()) {
			Set<String> loaded = census.loadedVersions(title);
			List<AffectedEndpoint> endpoints = new ArrayList<>();
			census.api(title).endpoints().forEach((endpoint, messages) -> {
				Map<String, List<String>> matched = new TreeMap<>();
				Map<String, Set<String>> declaring = new HashMap<>();
				messages.byLabel().forEach((label, message) -> message.fields().forEach((field, versions) -> {
					if (affects.test(field)) {
						matched.computeIfAbsent(field, path -> new ArrayList<>()).add(label);
						declaring.computeIfAbsent(field, path -> new TreeSet<>(PiiCensus.VERSION_ORDER)).addAll(versions);
					}
				}));
				if (!matched.isEmpty()) {
					endpoints.add(new AffectedEndpoint(endpoint.method(), endpoint.path(),
						matched.entrySet().stream()
							.map(field -> new AffectedField(field.getKey(), field.getValue(),
								partial(declaring.get(field.getKey()), loaded)))
							.toList()));
				}
			});
			if (!endpoints.isEmpty()) {
				affected.add(new AffectedApi(title, endpoints));
			}
		}
		return affected;
	}

	/* ---- test plans and their configuration fields ---- */

	private static PlanDetail planDetail(PiiPlanCensus.Plan plan, Matcher matcher) {
		return new PlanDetail(plan.name(), plan.displayName(), plan.profile(), plan.sections().stream()
			.map(section -> new PlanSection(section.title(), section.fields().stream()
				.map(field -> new PlanField(field.key(), field.label(), matcher.rulePath(field.key()), field.conditional()))
				.toList()))
			.toList());
	}

	/** The plans showing a field satisfying {@code affects}, each with those fields. */
	private List<AffectedPlan> affectedPlans(Predicate<PiiPlanCensus.Field> affects) {
		List<AffectedPlan> affected = new ArrayList<>();
		for (PiiPlanCensus.Plan plan : plans.getPlans()) {
			List<AffectedPlanField> fields = plan.fields().stream().filter(affects)
				.map(field -> new AffectedPlanField(field.key(), field.label())).toList();
			if (!fields.isEmpty()) {
				affected.add(new AffectedPlan(plan.name(), plan.displayName(), fields));
			}
		}
		return affected;
	}

	/* ---- test configuration fields ---- */

	private static Map<String, List<FormField>> formFieldsByRule(Matcher matcher) {
		Map<String, List<FormField>> byRule = new LinkedHashMap<>();
		for (FormField field : CATALOG_FIELDS.get()) {
			String rule = matcher.rulePath(field.target());
			if (rule != null) {
				byRule.computeIfAbsent(rule, path -> new ArrayList<>()).add(field);
			}
		}
		return byRule;
	}

	static List<FormField> catalogFields(Predicate<String> covers) {
		return CATALOG_FIELDS.get().stream().filter(field -> covers.test(field.target())).toList();
	}

	private static List<FormField> readCatalog() {
		List<FormField> fields = new ArrayList<>();
		for (JsonElement section : catalog().getAsJsonArray("sections")) {
			JsonObject holder = section.getAsJsonObject();
			String title = OIDFJSON.getString(holder.get("title"));
			for (JsonElement element : holder.getAsJsonArray("fields")) {
				JsonObject field = element.getAsJsonObject();
				fields.add(new FormField(OIDFJSON.getString(field.get("key")), title,
					OIDFJSON.getString(field.get("label")), description(field)));
			}
		}
		return List.copyOf(fields);
	}

	private static String description(JsonObject field) {
		if (!field.has("tooltip")) {
			return null;
		}
		String tooltip = OIDFJSON.getString(field.get("tooltip"));
		if (field.has("tooltipHtml") && OIDFJSON.getBoolean(field.get("tooltipHtml"))) {
			tooltip = tooltip.replaceAll("<[^>]+>", " ");
		}
		// tooltips are bilingual; keep the English half
		String text = tooltip.split("\\bPT:")[0].replace("EN:", "").replaceAll("\\s+", " ").strip();
		return text.isEmpty() ? null : text;
	}

	private static JsonObject catalog() {
		try (InputStream in = new ClassPathResource(CATALOG).getInputStream()) {
			return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
		} catch (IOException | RuntimeException e) {
			throw new IllegalStateException("Unable to load the test config field catalog " + CATALOG, e);
		}
	}

	/** Caches matches by path; the same path recurs across endpoints and messages. */
	static final class Matcher {

		private final PiiSnapshot snapshot;
		private final Map<String, Optional<PiiRule>> cache = new HashMap<>();

		Matcher(PiiSnapshot snapshot) {
			this.snapshot = snapshot;
		}

		String rulePath(String path) {
			return cache.computeIfAbsent(path, candidate -> Optional.ofNullable(snapshot.match(candidate)))
				.map(PiiRule::getPath).orElse(null);
		}
	}
}
