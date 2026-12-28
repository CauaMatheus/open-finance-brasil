package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.FvpHiddenConfigFields;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryReport.FormField;
import net.openid.conformance.variant.VariantService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * The plans this deployment offers and the config fields the schedule page shows for each, derived from the
 * same plan metadata the page reads. Fields are the union over variant choices; those only some choices show are conditional.
 */
public final class PiiPlanCensus {

	static final String OTHER_SECTION = "Other";

	/** One value of one variant parameter: what choosing it shows and hides. */
	public record Choice(Set<String> fields, Set<String> hides) {
	}

	/**
	 * A plan as {@code /api/plan/available} describes it: the fields it and its modules always
	 * show, the fields it hides, and one list of choices per selectable variant parameter.
	 */
	public record Source(String name, String displayName, String profile, Set<String> fields, Set<String> hides,
						 List<List<Choice>> variants) {
	}

	public record Field(String key, String label, boolean conditional) {
	}

	public record Section(String title, List<Field> fields) {
	}

	public record Plan(String name, String displayName, String profile, List<Section> sections) {

		public List<Field> fields() {
			return sections.stream().flatMap(section -> section.fields().stream()).toList();
		}
	}

	private final Map<String, Plan> plans;

	public PiiPlanCensus(Collection<Source> sources, List<FormField> catalog) {
		Map<String, Plan> byName = new LinkedHashMap<>();
		sources.stream()
			.sorted(Comparator.comparing(Source::profile).thenComparing(Source::displayName).thenComparing(Source::name))
			.forEach(source -> byName.put(source.name(), plan(source, catalog)));
		this.plans = Collections.unmodifiableMap(byName);
	}

	/** The running service already lists only the profiles this deployment surfaces. */
	public static PiiPlanCensus of(VariantService variants) {
		return new PiiPlanCensus(variants.getTestPlans().stream().map(PiiPlanCensus::source).toList(),
			PiiRegistryReport.catalogFields(target -> true));
	}

	// the accessors are typed for the JSON /api/plan/available serves; this reads that shape back
	@SuppressWarnings("unchecked")
	private static Source source(VariantService.TestPlanHolder plan) {
		Set<String> fields = new LinkedHashSet<>(plan.configurationFields());
		plan.getTestModulesWithConfigFields().forEach(module ->
			fields.addAll((List<String>) module.get("configurationFields")));
		List<List<Choice>> variants = ((Map<String, Map<String, Object>>) plan.getVariantSummary()).values().stream()
			.map(parameter -> choices((Map<String, ?>) parameter.get("variantValues")))
			.toList();
		return new Source(plan.info.testPlanName(), plan.info.displayName(), plan.info.profile(),
			fields, Set.copyOf(plan.hidesConfigurationFields()), variants);
	}

	/** {@code variantValues}: per value, its {@code configurationFields} and {@code hidesConfigurationFields}. */
	@SuppressWarnings("unchecked")
	private static List<Choice> choices(Map<String, ?> values) {
		return values.values().stream()
			.map(value -> (Map<String, Set<String>>) value)
			.map(value -> new Choice(value.get("configurationFields"), value.get("hidesConfigurationFields")))
			.toList();
	}

	/** In profile, then display name order. */
	public Collection<Plan> getPlans() {
		return plans.values();
	}

	private static Plan plan(Source source, List<FormField> catalog) {
		Set<String> shown = new HashSet<>(source.fields());
		Set<String> conditional = new HashSet<>();
		for (List<Choice> parameter : source.variants()) {
			Set<String> everyChoice = null;
			for (Choice choice : parameter) {
				if (everyChoice == null) {
					everyChoice = new HashSet<>(choice.fields());
				} else {
					everyChoice.retainAll(choice.fields());
				}
				conditional.addAll(choice.hides());
			}
			for (Choice choice : parameter) {
				for (String field : choice.fields()) {
					if (!source.fields().contains(field) && !everyChoice.contains(field)) {
						conditional.add(field);
					}
				}
				shown.addAll(choice.fields());
			}
		}
		shown.removeAll(source.hides());
		// the advice on /api/plan/available subtracts the same fields, so the page and the census agree
		shown.removeAll(FvpHiddenConfigFields.forProfile(source.profile()));

		Map<String, List<Field>> sections = new LinkedHashMap<>();
		Set<String> catalogued = new HashSet<>();
		for (FormField field : catalog) {
			if (shown.contains(field.target()) && catalogued.add(field.target())) {
				sections.computeIfAbsent(field.section(), title -> new ArrayList<>())
					.add(new Field(field.target(), field.label(), conditional.contains(field.target())));
			}
		}
		// a field the catalogue does not know still counts; the page shows its key
		Set<String> other = new TreeSet<>(shown);
		other.removeAll(catalogued);
		if (!other.isEmpty()) {
			sections.put(OTHER_SECTION, other.stream()
				.map(key -> new Field(key, key, conditional.contains(key))).toList());
		}
		return new Plan(source.name(), source.displayName(), source.profile(),
			sections.entrySet().stream().map(section -> new Section(section.getKey(), List.copyOf(section.getValue()))).toList());
	}
}
