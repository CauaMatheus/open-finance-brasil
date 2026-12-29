package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.negative.NegativeProviderException;
import net.openid.conformance.openbanking_brasil.specLoader.negative.NegativeProviderRegistry;
import net.openid.conformance.openbanking_brasil.specLoader.negative.NegativeResult;
import net.openid.conformance.openbanking_brasil.specLoader.negative.NegativeValueProvider;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticValueProvider;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticValueRegistry;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

// Builds env.request from an endpoint already loaded into env.api - see README.md for the layer precedence.
public abstract class AbstractBuildRequest extends AbstractCondition {

	public static final String ENV_REQUEST_KEY = "request";
	public static final String ENV_REQUEST_OVERRIDES_KEY = "request_overrides";

	// Override value sentinel: resolves the referenced env var at apply time.
	public static final String OVERRIDE_ENV_REF_KEY = "$envRef";

	// Override value sentinel: synthesises a constraint-violating value from the leaf schema at apply time.
	public static final String OVERRIDE_NEGATIVE_KEY = "$negative";

	// Override entry keys: the value to write, and whether the dot-path is validated against the schema.
	public static final String ENTRY_VALUE_KEY = "value";
	public static final String ENTRY_STRICT_KEY = "strict";
	// Optional structural action instead of a value write, for missing-required negative scenarios.
	public static final String ENTRY_ACTION_KEY = "action";
	public static final String ACTION_REMOVE = "remove";

	private static final String CYCLE_MARKER_KEY = "x-ref-cycle";

	protected abstract String getApiName();

	protected abstract String getPath();

	protected abstract String getMethod();

	protected void customize(Environment env, RequestBodyEditor body) { }

	protected void selectBranches(OneOfBranchSelector selector) { }

	public enum BuildMode { MANDATORY_ONLY, ALL_FIELDS }

	// MANDATORY_ONLY (default) builds required leaves only; ALL_FIELDS materialises optionals too.
	protected BuildMode buildMode() {
		return BuildMode.MANDATORY_ONLY;
	}

	// Empty by default so the engine stays API-agnostic; OBB builders return SemanticValueRegistry.defaults().
	protected SemanticValueRegistry semanticRegistry() {
		return new SemanticValueRegistry();
	}

	@Override
	@PreEnvironment(required = AbstractLoadSpecInEnvironment.ENV_API_KEY)
	@PostEnvironment(required = ENV_REQUEST_KEY)
	public Environment evaluate(Environment env) {
		String apiName = getApiName();
		String path = getPath();
		String method = getMethod() == null ? "" : getMethod().toUpperCase(Locale.ROOT);

		JsonObject endpoint = findEndpoint(env, apiName, path, method);
		JsonObject schema = RequestWireRegistry.resolveRequestSchema(env, endpoint);

		OneOfBranchSelector selector = new OneOfBranchSelector();
		selectBranches(selector);

		JsonElement body = null;
		if (schema != null) {
			body = buildVanilla(schema, "", selector);
		}

		// Read-and-clear up front so the next call starts fresh even if anything below throws.
		JsonObject pendingOverrides = env.getObject(ENV_REQUEST_OVERRIDES_KEY);
		if (pendingOverrides != null) {
			env.removeObject(ENV_REQUEST_OVERRIDES_KEY);
		}

		int wiresApplied = 0;
		int overridesApplied = 0;
		int semanticApplied = 0;
		if (body != null && body.isJsonObject()) {
			RequestBodyEditor editor = new RequestBodyEditor(body.getAsJsonObject());
			semanticApplied = applySemanticDefaults(env, endpoint, schema, editor);
			customize(env, editor);
			applyIdPlaceholdersToBody(env, endpoint, editor);
			wiresApplied = applyWires(env, endpoint, editor);
			overridesApplied = applyRequestOverrides(env, endpoint, schema, pendingOverrides, editor);
		} else if (pendingOverrides != null && pendingOverrides.size() > 0) {
			throw error("request_overrides were set, but endpoint has no request body schema", args(
				"api", apiName,
				"path", path,
				"method", method,
				"override_paths", pendingOverrides.keySet()
			));
		}

		String url = substitutePathParams(env, endpoint, path);

		JsonObject request = new JsonObject();
		request.addProperty("method", method);
		request.addProperty("url", url);
		if (body != null) {
			request.add("body", body);
		}
		JsonElement contentTypeEl = endpoint.get("contentType");
		if (contentTypeEl != null && contentTypeEl.isJsonPrimitive()) {
			request.addProperty("contentType", OIDFJSON.getString(contentTypeEl));
		}
		env.putObject(ENV_REQUEST_KEY, request);

		int fieldCount = (body != null && body.isJsonObject())
			? body.getAsJsonObject().size()
			: 0;

		logSuccess("Built request from spec", args(
			"method", method,
			"url", url,
			"body_field_count", fieldCount,
			"semantic_defaults_applied_count", semanticApplied,
			"wires_applied_count", wiresApplied,
			"overrides_applied_count", overridesApplied
		));

		return env;
	}

	// ---- endpoint / schema lookup ----

	private JsonObject findEndpoint(Environment env, String apiName, String path, String method) {
		JsonObject api = env.getObject(AbstractLoadSpecInEnvironment.ENV_API_KEY);
		if (api == null) {
			throw error("env.api is missing — load a spec first", args(
				"api", apiName, "path", path, "method", method
			));
		}
		JsonArray endpoints = api.getAsJsonArray(AbstractLoadSpecInEnvironment.ENDPOINTS_KEY);
		if (endpoints == null) {
			throw error("env.api.endpoints is missing", args());
		}
		for (JsonElement el : endpoints) {
			JsonObject ep = el.getAsJsonObject();
			if (apiName.equals(OIDFJSON.getString(ep.get("api")))
				&& path.equals(OIDFJSON.getString(ep.get("path")))
				&& method.equals(OIDFJSON.getString(ep.get("method")))) {
				return ep;
			}
		}
		throw error("endpoint not found in env.api", args(
			"api", apiName, "path", path, "method", method
		));
	}

	// ---- vanilla body generation ----

	private JsonElement buildVanilla(JsonObject schema, String pointer, OneOfBranchSelector selector) {
		if (schema.has(CYCLE_MARKER_KEY)) {
			return JsonNull.INSTANCE;
		}

		JsonObject pickedBranch = pickBranch(schema, pointer, selector);
		if (pickedBranch != null) {
			JsonObject merged = mergeBranchWithSiblings(schema, pickedBranch);
			return buildVanilla(merged, pointer, selector);
		}

		JsonElement allOfEl = schema.get("allOf");
		if (allOfEl != null && allOfEl.isJsonArray()) {
			JsonObject merged = mergeAllOf(schema, allOfEl.getAsJsonArray());
			return buildVanilla(merged, pointer, selector);
		}

		String type = primitiveString(schema.get("type"));
		if (type == null) {
			type = inferType(schema);
		}

		if ("object".equals(type) || schema.has("properties") || schema.has("required")) {
			return buildObject(schema, pointer, selector);
		}
		if ("array".equals(type) || schema.has("items")) {
			return buildArray(schema, pointer, selector);
		}
		return buildLeaf(schema, type);
	}

	private JsonObject buildObject(JsonObject schema, String pointer, OneOfBranchSelector selector) {
		JsonObject out = new JsonObject();
		JsonElement propsEl = schema.get("properties");
		if (propsEl == null || !propsEl.isJsonObject()) {
			return out;
		}
		JsonObject properties = propsEl.getAsJsonObject();
		Set<String> required = readRequired(schema);
		boolean allFields = buildMode() == BuildMode.ALL_FIELDS;
		for (String name : properties.keySet()) {
			if (!allFields && !required.contains(name)) {
				continue;
			}
			JsonElement childSchemaEl = properties.get(name);
			if (childSchemaEl == null || !childSchemaEl.isJsonObject()) {
				continue;
			}
			JsonElement value = buildVanilla(childSchemaEl.getAsJsonObject(), pointer + "/" + name, selector);
			if (value == null || value.isJsonNull()) {
				// Cycle markers and unbuildable subtrees: omit.
				continue;
			}
			out.add(name, value);
		}
		return out;
	}

	private JsonElement buildArray(JsonObject schema, String pointer, OneOfBranchSelector selector) {
		JsonArray out = new JsonArray();
		int minItems = schema.has("minItems") && schema.get("minItems").isJsonPrimitive()
			? OIDFJSON.getInt(schema.get("minItems"))
			: 0;
		// ALL_FIELDS materialises at least one item so nested fields exist; MANDATORY_ONLY honours minItems.
		int count = buildMode() == BuildMode.ALL_FIELDS ? Math.max(minItems, 1) : minItems;
		if (count <= 0) {
			return out;
		}
		JsonElement itemsEl = schema.get("items");
		if (itemsEl == null || !itemsEl.isJsonObject()) {
			return out;
		}
		for (int i = 0; i < count; i++) {
			JsonElement item = buildVanilla(itemsEl.getAsJsonObject(), pointer + "/" + i, selector);
			out.add(item == null ? JsonNull.INSTANCE : item);
		}
		return out;
	}

	private JsonElement buildLeaf(JsonObject schema, String type) {
		JsonElement example = schema.get("example");
		if (example != null && (example.isJsonPrimitive() || example.isJsonNull())) {
			return example.deepCopy();
		}
		JsonElement enumEl = schema.get("enum");
		if (enumEl != null && enumEl.isJsonArray() && enumEl.getAsJsonArray().size() > 0) {
			return enumEl.getAsJsonArray().get(0).deepCopy();
		}
		JsonElement defaultEl = schema.get("default");
		if (defaultEl != null) {
			return defaultEl.deepCopy();
		}
		if ("integer".equals(type)) {
			return new JsonPrimitive(0);
		}
		if ("number".equals(type)) {
			return new JsonPrimitive(0.0);
		}
		if ("boolean".equals(type)) {
			return new JsonPrimitive(false);
		}
		return new JsonPrimitive("");
	}

	private String inferType(JsonObject schema) {
		if (schema.has("properties") || schema.has("required")) {
			return "object";
		}
		if (schema.has("items")) {
			return "array";
		}
		return "string";
	}

	private Set<String> readRequired(JsonObject schema) {
		Set<String> out = new HashSet<>();
		JsonElement requiredEl = schema.get("required");
		if (requiredEl == null || !requiredEl.isJsonArray()) {
			return out;
		}
		for (JsonElement el : requiredEl.getAsJsonArray()) {
			if (el.isJsonPrimitive()) {
				out.add(OIDFJSON.getString(el));
			}
		}
		return out;
	}

	private JsonObject pickBranch(JsonObject schema, String pointer, OneOfBranchSelector selector) {
		for (String comb : List.of("oneOf", "anyOf")) {
			JsonElement combEl = schema.get(comb);
			if (combEl == null || !combEl.isJsonArray()) {
				continue;
			}
			JsonArray branches = combEl.getAsJsonArray();
			if (branches.size() == 0) {
				continue;
			}
			String pick = selector.resolve(pointer);
			int chosenIndex = 0;
			if (pick != null) {
				int byIndex = -1;
				try {
					byIndex = Integer.parseInt(pick);
				} catch (NumberFormatException ignored) {
					// not an index
				}
				int byTitle = -1;
				for (int i = 0; i < branches.size(); i++) {
					JsonElement b = branches.get(i);
					if (!b.isJsonObject()) {
						continue;
					}
					String title = primitiveString(b.getAsJsonObject().get("title"));
					if (title != null && title.equals(pick)) {
						byTitle = i;
						break;
					}
				}
				if (byTitle >= 0) {
					chosenIndex = byTitle;
				} else if (byIndex >= 0 && byIndex < branches.size()) {
					chosenIndex = byIndex;
				}
			}
			JsonElement chosen = branches.get(chosenIndex);
			if (chosen.isJsonObject()) {
				return chosen.getAsJsonObject();
			}
		}
		return null;
	}

	private JsonObject mergeBranchWithSiblings(JsonObject parent, JsonObject branch) {
		JsonObject out = new JsonObject();
		for (String key : parent.keySet()) {
			if ("oneOf".equals(key) || "anyOf".equals(key)) {
				continue;
			}
			out.add(key, parent.get(key));
		}
		// Branch wins on collisions for properties / required / type, but we do a shallow union
		// for properties + required so siblings on the parent (e.g. additionalInformation in
		// payments-v5 Schedule) survive.
		mergeProperties(out, branch);
		mergeRequired(out, branch);
		for (String key : branch.keySet()) {
			if ("properties".equals(key) || "required".equals(key)) {
				continue;
			}
			out.add(key, branch.get(key));
		}
		return out;
	}

	private JsonObject mergeAllOf(JsonObject parent, JsonArray branches) {
		JsonObject out = new JsonObject();
		for (String key : parent.keySet()) {
			if ("allOf".equals(key)) {
				continue;
			}
			out.add(key, parent.get(key));
		}
		for (JsonElement branchEl : branches) {
			if (!branchEl.isJsonObject()) {
				continue;
			}
			JsonObject branch = branchEl.getAsJsonObject();
			// If this branch is itself an allOf, flatten it first so nested allOf chains
			// contribute their properties / required to the outer merge.
			JsonElement nestedAllOf = branch.get("allOf");
			if (nestedAllOf != null && nestedAllOf.isJsonArray()) {
				branch = mergeAllOf(branch, nestedAllOf.getAsJsonArray());
			}
			mergeProperties(out, branch);
			mergeRequired(out, branch);
			for (String key : branch.keySet()) {
				if ("properties".equals(key) || "required".equals(key) || "allOf".equals(key)) {
					continue;
				}
				if (!out.has(key)) {
					out.add(key, branch.get(key));
				}
			}
		}
		return out;
	}

	private void mergeProperties(JsonObject out, JsonObject branch) {
		JsonElement bp = branch.get("properties");
		if (bp == null || !bp.isJsonObject()) {
			return;
		}
		JsonObject existing = out.has("properties") && out.get("properties").isJsonObject()
			? out.getAsJsonObject("properties").deepCopy()
			: new JsonObject();
		JsonObject branchProps = bp.getAsJsonObject();
		for (String key : branchProps.keySet()) {
			existing.add(key, branchProps.get(key));
		}
		out.add("properties", existing);
	}

	private void mergeRequired(JsonObject out, JsonObject branch) {
		JsonElement br = branch.get("required");
		if (br == null || !br.isJsonArray()) {
			return;
		}
		JsonArray combined = new JsonArray();
		Set<String> seen = new HashSet<>();
		if (out.has("required") && out.get("required").isJsonArray()) {
			for (JsonElement r : out.getAsJsonArray("required")) {
				if (r.isJsonPrimitive() && seen.add(OIDFJSON.getString(r))) {
					combined.add(r);
				}
			}
		}
		for (JsonElement r : br.getAsJsonArray()) {
			if (r.isJsonPrimitive() && seen.add(OIDFJSON.getString(r))) {
				combined.add(r);
			}
		}
		out.add("required", combined);
	}

	// ---- id-placeholder substitution ----

	private void applyIdPlaceholdersToBody(Environment env, JsonObject endpoint, RequestBodyEditor editor) {
		JsonObject placeholders = endpoint.getAsJsonObject("idPlaceholders");
		if (placeholders == null) {
			return;
		}
		for (String key : placeholders.keySet()) {
			if (key.startsWith("path:")) {
				continue;
			}
			JsonElement enumValueEl = placeholders.get(key);
			if (enumValueEl == null || !enumValueEl.isJsonPrimitive()) {
				continue;
			}
			String envVar = enumNameToEnvVar(OIDFJSON.getString(enumValueEl));
			String value = readEnvString(env, envVar);
			if (value == null) {
				continue;
			}
			// Pointer keys may include '*'. Use the editor's wildcard handling, but only if the
			// path actually exists in the body — otherwise we'd grow paths into optional regions.
			if (editor.has(key)) {
				editor.set(key, value);
			}
		}
	}

	private String substitutePathParams(Environment env, JsonObject endpoint, String path) {
		String url = path;
		JsonObject placeholders = endpoint.getAsJsonObject("idPlaceholders");
		if (placeholders == null) {
			return url;
		}
		for (String key : placeholders.keySet()) {
			if (!key.startsWith("path:")) {
				continue;
			}
			String paramName = key.substring("path:".length());
			JsonElement enumValueEl = placeholders.get(key);
			if (enumValueEl == null || !enumValueEl.isJsonPrimitive()) {
				continue;
			}
			String envVar = enumNameToEnvVar(OIDFJSON.getString(enumValueEl));
			String value = readEnvString(env, envVar);
			if (value == null) {
				continue;
			}
			url = url.replace("{" + paramName + "}", value);
		}
		return url;
	}

	// ---- wires ----

	private int applyWires(Environment env, JsonObject endpoint, RequestBodyEditor editor) {
		JsonObject all = env.getObject(RequestWireRegistry.ENV_WIRES_KEY);
		if (all == null) {
			return 0;
		}
		String key = OIDFJSON.getString(endpoint.get("method")) + " " + OIDFJSON.getString(endpoint.get("path"));
		JsonArray bucket = all.getAsJsonArray(key);
		if (bucket == null) {
			return 0;
		}
		int applied = 0;
		for (JsonElement el : bucket) {
			JsonObject wire = el.getAsJsonObject();
			String pointer = OIDFJSON.getString(wire.get("jsonPointer"));
			String envVar = OIDFJSON.getString(wire.get("envVar"));
			JsonElement value = readEnvValue(env, envVar);
			if (value == null) {
				// Lenient — user explicitly wired this. No throw.
				continue;
			}
			editor.set(pointer, value);
			applied++;
		}
		return applied;
	}

	// ---- semantic defaults ----

	protected void configureSemantics(SemanticValueRegistry registry) { }

	// Only touches leaves already materialised, so MANDATORY_ONLY detects optional semantic leaves without growing them.
	private int applySemanticDefaults(Environment env, JsonObject endpoint, JsonObject schema, RequestBodyEditor editor) {
		JsonObject semantics = endpoint.getAsJsonObject("semanticDefaults");
		if (semantics == null || schema == null || semantics.size() == 0) {
			return 0;
		}
		SemanticValueRegistry registry = semanticRegistry();
		configureSemantics(registry);
		if (registry.isGloballyDisabled(env)) {
			return 0;
		}
		int applied = 0;
		for (String pointer : semantics.keySet()) {
			JsonElement typeEl = semantics.get(pointer);
			if (typeEl == null || !typeEl.isJsonPrimitive()) {
				continue;
			}
			SemanticType type;
			try {
				type = SemanticType.valueOf(OIDFJSON.getString(typeEl));
			} catch (IllegalArgumentException e) {
				continue;
			}
			SemanticValueProvider provider = registry.get(type);
			if (provider == null) {
				continue; // per-type opt-out via configureSemantics
			}
			if (!editor.has(pointer)) {
				continue; // only fill leaves the vanilla body materialised
			}
			JsonObject leaf = SchemaWalk.schemaAt(schema, pointer);
			if (leaf == null) {
				continue;
			}
			JsonElement value = provider.resolve(env, leaf, pointer);
			if (value == null) {
				continue;
			}
			validateAgainstLeaf(env, value, leaf, pointer, type);
			editor.set(pointer, value);
			applied++;
		}
		return applied;
	}

	// A synthesised value violating the leaf is a bug and throws; a configured one only warns, so
	// drifted run-config does not newly break a build that used to pass.
	private void validateAgainstLeaf(Environment env, JsonElement value, JsonObject leaf, String pointer, SemanticType type) {
		if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
			return;
		}
		boolean configured = type.configuredValue(env) != null;
		String s = OIDFJSON.getString(value);

		JsonElement patternEl = leaf.get("pattern");
		if (patternEl != null && patternEl.isJsonPrimitive() && patternEl.getAsJsonPrimitive().isString()) {
			String pattern = OIDFJSON.getString(patternEl);
			if (!s.matches(pattern)) {
				reportSemanticViolation(configured, "does not match leaf pattern " + pattern, pointer, type, s);
			}
		}
		JsonElement maxEl = leaf.get("maxLength");
		if (maxEl != null && maxEl.isJsonPrimitive() && maxEl.getAsJsonPrimitive().isNumber() && s.length() > OIDFJSON.getInt(maxEl)) {
			reportSemanticViolation(configured, "exceeds leaf maxLength " + OIDFJSON.getInt(maxEl), pointer, type, s);
		}
		JsonElement minEl = leaf.get("minLength");
		if (minEl != null && minEl.isJsonPrimitive() && minEl.getAsJsonPrimitive().isNumber() && s.length() < OIDFJSON.getInt(minEl)) {
			reportSemanticViolation(configured, "is shorter than leaf minLength " + OIDFJSON.getInt(minEl), pointer, type, s);
		}
		JsonElement enumEl = leaf.get("enum");
		if (enumEl != null && enumEl.isJsonArray()) {
			boolean inEnum = false;
			for (JsonElement e : enumEl.getAsJsonArray()) {
				if (e.isJsonPrimitive() && e.getAsJsonPrimitive().isString() && s.equals(OIDFJSON.getString(e))) {
					inEnum = true;
					break;
				}
			}
			if (!inEnum) {
				reportSemanticViolation(configured, "is not a member of the leaf enum", pointer, type, s);
			}
		}
	}

	private void reportSemanticViolation(boolean configured, String detail, String pointer, SemanticType type, String value) {
		if (configured) {
			log("Semantic default from configured value " + detail + " — using it anyway", args(
				"pointer", pointer,
				"semanticType", type.name(),
				"value", value
			));
		} else {
			throw error("Synthesised semantic default " + detail, args(
				"pointer", pointer,
				"semanticType", type.name(),
				"value", value
			));
		}
	}

	// ---- per-call overrides ----

	// Strict entries throw on a path that does not resolve in the schema; unsafe ones grow it implicitly.
	private int applyRequestOverrides(
		Environment env,
		JsonObject endpoint,
		JsonObject schema,
		JsonObject pending,
		RequestBodyEditor editor
	) {
		if (pending == null || pending.size() == 0) {
			return 0;
		}
		String routeKey = OIDFJSON.getString(endpoint.get("method")) + " " + OIDFJSON.getString(endpoint.get("path"));
		int applied = 0;
		for (String dotPath : pending.keySet()) {
			JsonElement entryEl = pending.get(dotPath);
			if (entryEl == null || !entryEl.isJsonObject()) {
				throw error("malformed request_overrides entry", args("dotPath", dotPath, "entry", entryEl));
			}
			JsonObject entry = entryEl.getAsJsonObject();
			boolean strict = !entry.has(ENTRY_STRICT_KEY) || !entry.get(ENTRY_STRICT_KEY).isJsonPrimitive()
				|| OIDFJSON.getBoolean(entry.get(ENTRY_STRICT_KEY));

			// Computed outside the strict guard because $negative providers also need it to read the leaf schema.
			String pointer = DotPath.toPointer(dotPath);
			if (strict && !RequestWireRegistry.pointerExistsInSchema(schema, pointer)) {
				throw error("request override path does not resolve in schema; use setRequestOverrideUnsafe to bypass", args(
					"dotPath", dotPath,
					"route", routeKey
				));
			}

			// Handled before the value is read, because a remove entry carries no "value".
			String action = entry.has(ENTRY_ACTION_KEY) && entry.get(ENTRY_ACTION_KEY).isJsonPrimitive()
				? OIDFJSON.getString(entry.get(ENTRY_ACTION_KEY))
				: null;
			if (ACTION_REMOVE.equals(action)) {
				editor.remove(dotPath);
				applied++;
				continue;
			}

			JsonElement rawValue = entry.get(ENTRY_VALUE_KEY);

			// Resolved against the leaf schema at this dot-path, mirroring the $envRef deferral.
			if (NegativeProviderRegistry.isNegativeSentinel(rawValue)) {
				NegativeResult negative = applyNegative(rawValue.getAsJsonObject(), schema, pointer, dotPath, editor, env);
				if (negative.isOmit()) {
					editor.remove(negative.effectiveDotPath(dotPath));
				} else {
					editor.set(dotPath, negative.value());
				}
				applied++;
				continue;
			}

			JsonElement resolved = resolveOverrideValue(env, rawValue);
			if (resolved == null) {
				throw error("envRef for request override not found in env", args(
					"dotPath", dotPath,
					"route", routeKey,
					"envRef", rawValue
				));
			}
			editor.set(dotPath, resolved);
			applied++;
		}
		return applied;
	}

	private JsonElement resolveOverrideValue(Environment env, JsonElement raw) {
		if (raw == null) {
			return JsonNull.INSTANCE;
		}
		if (raw.isJsonObject()) {
			JsonObject obj = raw.getAsJsonObject();
			JsonElement refEl = obj.get(OVERRIDE_ENV_REF_KEY);
			if (refEl != null && refEl.isJsonPrimitive() && obj.size() == 1) {
				String key = OIDFJSON.getString(refEl);
				return readEnvValue(env, key);
			}
		}
		return raw;
	}

	// Resolves a $negative provider sentinel against the leaf schema at the bound dot-path.
	private NegativeResult applyNegative(JsonObject sentinel, JsonObject schema, String pointer,
	                                     String dotPath, RequestBodyEditor editor, Environment env) {
		NegativeValueProvider provider;
		try {
			provider = NegativeProviderRegistry.from(sentinel);
		} catch (NegativeProviderException e) {
			throw error("unknown or invalid $negative provider", e, args(
				"dotPath", dotPath,
				"sentinel", sentinel
			));
		}
		JsonObject leaf = SchemaWalk.schemaAt(schema, pointer);
		JsonElement current = editor.get(dotPath);
		try {
			return provider.produce(leaf, current, env);
		} catch (NegativeProviderException e) {
			throw error("negative provider failed to produce a value", e, args(
				"dotPath", dotPath,
				"provider", provider.id()
			));
		}
	}

	// ---- env helpers ----

	private String readEnvString(Environment env, String key) {
		return env.getString(key);
	}

	private JsonElement readEnvValue(Environment env, String key) {
		String s = env.getString(key);
		if (s != null) {
			return new JsonPrimitive(s);
		}
		JsonObject obj = env.getObject(key);
		if (obj != null) {
			return obj.deepCopy();
		}
		return null;
	}

	// ---- pointer / enum helpers ----

	private String enumNameToEnvVar(String enumName) {
		return enumName.toLowerCase(Locale.ROOT);
	}

	private String primitiveString(JsonElement el) {
		if (el == null || !el.isJsonPrimitive()) {
			return null;
		}
		return OIDFJSON.getString(el);
	}
}
