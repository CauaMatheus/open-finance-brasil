package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.error.YAMLException;

import java.io.InputStream;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public abstract class AbstractLoadSpecInEnvironment extends AbstractCondition {

	public static final String ENV_API_KEY = "api";
	public static final String ENDPOINTS_KEY = "endpoints";
	public static final String SCHEMAS_KEY = "schemas";
	public static final String SECURITY_SCHEMES_KEY = "securitySchemes";
	public static final String SOURCES_KEY = "sources";

	private static final int MAX_REF_DEPTH = 64;
	private static final String REF_KEY = "$ref";
	private static final String CYCLE_MARKER_KEY = "x-ref-cycle";

	private static final String JWT_CONTENT_TYPE = "application/jwt";
	private static final String JSON_CONTENT_TYPE = "application/json";

	private static final List<String> HTTP_METHODS = List.of(
		"get", "put", "post", "delete", "patch", "options", "head", "trace"
	);

	protected abstract String getSpecResourcePath();

	protected abstract String getApiName();

	@Override
	@PostEnvironment(required = ENV_API_KEY)
	public Environment evaluate(Environment env) {
		String resourcePath = getSpecResourcePath();
		String apiName = getApiName();

		JsonObject spec = loadSpec(resourcePath);
		String version = readVersion(spec, resourcePath);

		JsonObject apiEnv = env.getObject(ENV_API_KEY);
		if (apiEnv == null) {
			apiEnv = emptyApiEnv();
			env.putObject(ENV_API_KEY, apiEnv);
		}

		if (isApiAlreadyLoaded(apiEnv, apiName)) {
			throw error("API already loaded into environment", args(
				"api", apiName,
				"resource", resourcePath
			));
		}

		String schemaKeyPrefix = apiName + "@" + version + "/";
		JsonArray endpoints = apiEnv.getAsJsonArray(ENDPOINTS_KEY);
		JsonObject schemas = apiEnv.getAsJsonObject(SCHEMAS_KEY);
		JsonObject securitySchemes = apiEnv.getAsJsonObject(SECURITY_SCHEMES_KEY);
		JsonArray sources = apiEnv.getAsJsonArray(SOURCES_KEY);

		registerSchemas(spec, schemas, schemaKeyPrefix, apiName, version, resourcePath);
		registerSecuritySchemes(spec, securitySchemes);
		JsonArray operations = registerEndpoints(spec, endpoints, schemas, schemaKeyPrefix, apiName, version);

		JsonObject source = new JsonObject();
		source.addProperty("path", resourcePath);
		source.addProperty("api", apiName);
		source.addProperty("version", version);
		source.addProperty("loadedAt", Instant.now().toString());
		source.add("operations", operations);
		sources.add(source);

		logSuccess("Loaded OpenAPI spec into environment", args(
			"api", apiName,
			"version", version,
			"endpoint_count", operations.size(),
			"schema_count", schemas.size(),
			"sources_count", sources.size(),
			"resource", resourcePath
		));

		return env;
	}

	private JsonObject emptyApiEnv() {
		JsonObject apiEnv = new JsonObject();
		apiEnv.add(ENDPOINTS_KEY, new JsonArray());
		apiEnv.add(SCHEMAS_KEY, new JsonObject());
		apiEnv.add(SECURITY_SCHEMES_KEY, new JsonObject());
		apiEnv.add(SOURCES_KEY, new JsonArray());
		return apiEnv;
	}

	private boolean isApiAlreadyLoaded(JsonObject apiEnv, String apiName) {
		JsonArray sources = apiEnv.getAsJsonArray(SOURCES_KEY);
		if (sources == null) {
			return false;
		}
		for (JsonElement el : sources) {
			if (!el.isJsonObject()) {
				continue;
			}
			JsonElement apiEl = el.getAsJsonObject().get("api");
			if (apiEl != null && apiEl.isJsonPrimitive() && apiName.equals(OIDFJSON.getString(apiEl))) {
				return true;
			}
		}
		return false;
	}

	private JsonObject loadSpec(String resourcePath) {
		InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath);
		if (in == null) {
			throw error("OpenAPI spec not found on classpath", args("resource", resourcePath));
		}
		Object raw;
		try {
			raw = new Yaml().load(in);
		} catch (YAMLException e) {
			throw error("Failed to parse OpenAPI YAML", e, args("resource", resourcePath));
		}
		if (!(raw instanceof Map)) {
			throw error("OpenAPI spec root is not a mapping", args("resource", resourcePath));
		}
		JsonElement converted = toJson(raw);
		if (!converted.isJsonObject()) {
			throw error("OpenAPI spec root did not convert to an object", args("resource", resourcePath));
		}
		return converted.getAsJsonObject();
	}

	private String readVersion(JsonObject spec, String resourcePath) {
		JsonElement info = spec.get("info");
		if (info == null || !info.isJsonObject()) {
			throw error("OpenAPI spec is missing info block", args("resource", resourcePath));
		}
		JsonElement version = info.getAsJsonObject().get("version");
		if (version == null || !version.isJsonPrimitive()) {
			throw error("OpenAPI spec is missing info.version", args("resource", resourcePath));
		}
		return OIDFJSON.getString(version);
	}

	private void registerSchemas(JsonObject spec, JsonObject schemas, String keyPrefix, String apiName, String version, String resourcePath) {
		JsonObject components = asObjectOrNull(spec.get("components"));
		if (components == null) {
			return;
		}
		JsonObject componentSchemas = asObjectOrNull(components.get("schemas"));
		if (componentSchemas == null) {
			return;
		}
		for (String name : componentSchemas.keySet()) {
			JsonElement rawSchema = componentSchemas.get(name);
			JsonElement inlined = inlineRefs(rawSchema, spec, new ArrayDeque<>(), 0);
			JsonObject wrapper = new JsonObject();
			wrapper.addProperty("sourceApi", apiName);
			wrapper.addProperty("sourceVersion", version);
			wrapper.addProperty("sourcePath", resourcePath);
			wrapper.add("schema", inlined);
			schemas.add(keyPrefix + name, wrapper);
		}
	}

	private void registerSecuritySchemes(JsonObject spec, JsonObject securitySchemes) {
		JsonObject components = asObjectOrNull(spec.get("components"));
		if (components == null) {
			return;
		}
		JsonObject specSchemes = asObjectOrNull(components.get("securitySchemes"));
		if (specSchemes == null) {
			return;
		}
		for (String name : specSchemes.keySet()) {
			JsonElement existing = securitySchemes.get(name);
			JsonElement inlined = inlineRefs(specSchemes.get(name), spec, new ArrayDeque<>(), 0);
			if (existing != null && !existing.equals(inlined)) {
				throw error("Conflicting security scheme across loaded specs", args(
					"scheme", name
				));
			}
			securitySchemes.add(name, inlined);
		}
	}

	private JsonArray registerEndpoints(JsonObject spec, JsonArray endpoints, JsonObject schemas, String schemaKeyPrefix, String apiName, String version) {
		JsonArray operationList = new JsonArray();
		JsonObject paths = asObjectOrNull(spec.get("paths"));
		if (paths == null) {
			return operationList;
		}
		for (String path : paths.keySet()) {
			JsonObject pathItem = asObjectOrNull(paths.get(path));
			if (pathItem == null) {
				continue;
			}
			JsonArray pathLevelParameters = extractParametersArray(pathItem, spec);
			for (String method : HTTP_METHODS) {
				JsonElement operationEl = pathItem.get(method);
				if (operationEl == null || !operationEl.isJsonObject()) {
					continue;
				}
				JsonObject operation = operationEl.getAsJsonObject();
				JsonObject endpoint = buildEndpoint(
					path, method, operation, pathLevelParameters, spec, schemas, schemaKeyPrefix, apiName, version
				);
				endpoints.add(endpoint);
				operationList.add(method.toUpperCase(Locale.ROOT) + " " + path);
			}
		}
		return operationList;
	}

	private JsonObject buildEndpoint(String path, String method, JsonObject operation, JsonArray pathLevelParameters,
	                                 JsonObject spec, JsonObject schemas, String schemaKeyPrefix,
	                                 String apiName, String version) {
		JsonObject endpoint = new JsonObject();
		endpoint.addProperty("api", apiName);
		endpoint.addProperty("version", version);
		endpoint.addProperty("path", path);
		endpoint.addProperty("method", method.toUpperCase(Locale.ROOT));

		JsonElement operationId = operation.get("operationId");
		if (operationId != null && operationId.isJsonPrimitive()) {
			endpoint.add("operationId", operationId);
		}

		JsonObject parameters = buildParameters(pathLevelParameters, operation, spec);
		endpoint.add("parameters", parameters);

		attachRequestBody(endpoint, operation, spec, schemas, schemaKeyPrefix);
		endpoint.add("responses", buildResponses(operation, spec, schemas, schemaKeyPrefix));
		endpoint.add("security", buildSecurity(operation));
		endpoint.add("idPlaceholders", detectIdPlaceholders(endpoint, parameters, schemas));
		endpoint.add("semanticDefaults", detectSemanticDefaults(endpoint, schemas));

		return endpoint;
	}

	private JsonArray extractParametersArray(JsonObject holder, JsonObject spec) {
		JsonArray out = new JsonArray();
		if (holder == null) {
			return out;
		}
		JsonElement paramsEl = holder.get("parameters");
		if (paramsEl == null || !paramsEl.isJsonArray()) {
			return out;
		}
		for (JsonElement el : paramsEl.getAsJsonArray()) {
			JsonElement resolved = inlineRefs(el, spec, new ArrayDeque<>(), 0);
			if (resolved.isJsonObject()) {
				out.add(resolved);
			}
		}
		return out;
	}

	private JsonObject buildParameters(JsonArray pathLevelParameters, JsonObject operation, JsonObject spec) {
		JsonObject byLocation = new JsonObject();
		byLocation.add("header", new JsonArray());
		byLocation.add("path", new JsonArray());
		byLocation.add("query", new JsonArray());
		byLocation.add("cookie", new JsonArray());

		addParameters(byLocation, pathLevelParameters);
		addParameters(byLocation, extractParametersArray(operation, spec));

		return byLocation;
	}

	private void addParameters(JsonObject byLocation, JsonArray params) {
		for (JsonElement paramEl : params) {
			if (!paramEl.isJsonObject()) {
				continue;
			}
			JsonObject param = paramEl.getAsJsonObject();
			JsonElement inEl = param.get("in");
			if (inEl == null || !inEl.isJsonPrimitive()) {
				continue;
			}
			String location = OIDFJSON.getString(inEl);
			JsonArray bucket = byLocation.getAsJsonArray(location);
			if (bucket == null) {
				bucket = new JsonArray();
				byLocation.add(location, bucket);
			}
			JsonObject entry = new JsonObject();
			entry.add("name", param.get("name"));
			boolean required = param.has("required") && param.get("required").isJsonPrimitive()
				&& OIDFJSON.getBoolean(param.get("required"));
			entry.addProperty("required", required);
			if (param.has("schema")) {
				entry.add("schema", param.get("schema"));
			}
			bucket.add(entry);
		}
	}

	private void attachRequestBody(JsonObject endpoint, JsonObject operation, JsonObject spec,
	                               JsonObject schemas, String schemaKeyPrefix) {
		JsonElement requestBodyEl = operation.get("requestBody");
		if (requestBodyEl == null) {
			return;
		}
		// Resolve requestBody's top-level $ref only (e.g. to components/requestBodies/*),
		// but keep media-type schema $refs intact so we can register them as named refs.
		JsonObject requestBody = resolveTopLevelRef(requestBodyEl, spec);
		if (requestBody == null) {
			return;
		}
		JsonObject content = asObjectOrNull(requestBody.get("content"));
		if (content == null || content.size() == 0) {
			return;
		}
		String contentType = pickContentType(content);
		JsonObject mediaType = asObjectOrNull(content.get(contentType));
		if (mediaType == null) {
			return;
		}
		endpoint.addProperty("contentType", contentType);
		JsonElement schema = mediaType.get("schema");
		if (schema == null) {
			return;
		}
		String schemaRef = findNamedSchemaRef(schema, schemaKeyPrefix, schemas);
		if (schemaRef != null) {
			endpoint.addProperty("requestSchemaRef", schemaRef);
			return;
		}
		// Anonymous schema: inline under requestSchema.
		endpoint.add("requestSchema", inlineRefs(schema, spec, new ArrayDeque<>(), 0));
	}

	private JsonObject buildResponses(JsonObject operation, JsonObject spec, JsonObject schemas, String schemaKeyPrefix) {
		JsonObject out = new JsonObject();
		JsonObject responses = asObjectOrNull(operation.get("responses"));
		if (responses == null) {
			return out;
		}
		for (String status : responses.keySet()) {
			JsonElement responseEl = responses.get(status);
			JsonObject response = resolveTopLevelRef(responseEl, spec);
			if (response == null) {
				continue;
			}
			JsonObject entry = new JsonObject();
			JsonObject content = asObjectOrNull(response.get("content"));
			if (content != null && content.size() > 0) {
				String contentType = pickContentType(content);
				JsonObject mediaType = asObjectOrNull(content.get(contentType));
				entry.addProperty("contentType", contentType);
				if (mediaType != null) {
					JsonElement schema = mediaType.get("schema");
					if (schema != null) {
						String schemaRef = findNamedSchemaRef(schema, schemaKeyPrefix, schemas);
						if (schemaRef != null) {
							entry.addProperty("schemaRef", schemaRef);
						} else {
							entry.add("schema", inlineRefs(schema, spec, new ArrayDeque<>(), 0));
						}
					}
				}
			}
			out.add(status, entry);
		}
		return out;
	}

	// Resolves a chain of top-level $refs without descending into the node's contents.
	// Used for OpenAPI wrappers (requestBody, response) where we want the resolved wrapper
	// but still want the media-type schema $refs to remain so we can link named schemas.
	private JsonObject resolveTopLevelRef(JsonElement node, JsonObject spec) {
		JsonElement cursor = node;
		int depth = 0;
		while (cursor != null && cursor.isJsonObject()) {
			JsonObject obj = cursor.getAsJsonObject();
			JsonElement refEl = obj.get(REF_KEY);
			if (refEl == null || !refEl.isJsonPrimitive() || obj.size() != 1) {
				break;
			}
			if (depth > MAX_REF_DEPTH) {
				throw error("Exceeded max $ref depth while resolving wrapper ref", args(
					"max_depth", MAX_REF_DEPTH
				));
			}
			depth++;
			cursor = resolveRef(spec, OIDFJSON.getString(refEl));
		}
		if (cursor == null || !cursor.isJsonObject()) {
			return null;
		}
		return cursor.getAsJsonObject();
	}

	private JsonArray buildSecurity(JsonObject operation) {
		JsonArray out = new JsonArray();
		JsonElement securityEl = operation.get("security");
		if (securityEl == null || !securityEl.isJsonArray()) {
			return out;
		}
		for (JsonElement requirement : securityEl.getAsJsonArray()) {
			if (!requirement.isJsonObject()) {
				continue;
			}
			JsonObject requirementObj = requirement.getAsJsonObject();
			for (String scheme : requirementObj.keySet()) {
				JsonObject entry = new JsonObject();
				entry.addProperty("scheme", scheme);
				JsonArray scopes = new JsonArray();
				JsonElement scopesEl = requirementObj.get(scheme);
				if (scopesEl != null && scopesEl.isJsonArray()) {
					for (JsonElement s : scopesEl.getAsJsonArray()) {
						scopes.add(s);
					}
				}
				entry.add("scopes", scopes);
				out.add(entry);
			}
		}
		return out;
	}

	// Pointer format: RFC 6901-ish. Leading '/', segments separated by '/'.
	// For arrays, '*' stands for "every item". Path parameters get "path:<name>" keys.
	private JsonObject detectIdPlaceholders(JsonObject endpoint, JsonObject parameters, JsonObject schemas) {
		JsonObject placeholders = new JsonObject();
		JsonArray pathParams = parameters.getAsJsonArray("path");
		if (pathParams != null) {
			for (JsonElement el : pathParams) {
				if (!el.isJsonObject()) {
					continue;
				}
				JsonElement nameEl = el.getAsJsonObject().get("name");
				if (nameEl == null || !nameEl.isJsonPrimitive()) {
					continue;
				}
				String name = OIDFJSON.getString(nameEl);
				IdPlaceholder placeholder = IdPlaceholder.forFieldName(name);
				if (placeholder != null) {
					placeholders.addProperty("path:" + name, placeholder.name());
				}
			}
		}
		JsonElement requestSchema = endpoint.get("requestSchema");
		if (requestSchema != null && requestSchema.isJsonObject()) {
			scanSchemaForIds(requestSchema, "", placeholders);
			return placeholders;
		}
		JsonElement requestSchemaRef = endpoint.get("requestSchemaRef");
		if (requestSchemaRef != null && requestSchemaRef.isJsonPrimitive()) {
			JsonObject entry = schemas.getAsJsonObject(OIDFJSON.getString(requestSchemaRef));
			if (entry != null) {
				JsonElement inlined = entry.get("schema");
				if (inlined != null && inlined.isJsonObject()) {
					scanSchemaForIds(inlined, "", placeholders);
				}
			}
		}
		return placeholders;
	}

	private void scanSchemaForIds(JsonElement node, String pointer, JsonObject placeholders) {
		if (node == null || !node.isJsonObject()) {
			return;
		}
		JsonObject obj = node.getAsJsonObject();
		JsonElement propertiesEl = obj.get("properties");
		if (propertiesEl != null && propertiesEl.isJsonObject()) {
			JsonObject properties = propertiesEl.getAsJsonObject();
			for (String name : properties.keySet()) {
				IdPlaceholder placeholder = IdPlaceholder.forFieldName(name);
				String childPointer = pointer + "/" + name;
				if (placeholder != null) {
					placeholders.addProperty(childPointer, placeholder.name());
				}
				scanSchemaForIds(properties.get(name), childPointer, placeholders);
			}
		}
		JsonElement itemsEl = obj.get("items");
		if (itemsEl != null && itemsEl.isJsonObject()) {
			scanSchemaForIds(itemsEl, pointer + "/*", placeholders);
		}
		for (String combinator : List.of("oneOf", "anyOf", "allOf")) {
			JsonElement combEl = obj.get(combinator);
			if (combEl != null && combEl.isJsonArray()) {
				for (JsonElement c : combEl.getAsJsonArray()) {
					scanSchemaForIds(c, pointer, placeholders);
				}
			}
		}
	}

	// Detects request-body leaves that carry a recognised semantic type (cpf, ispb, ibgeTownCode,
	// currency, amount, ...) and records pointer -> SemanticType.name() on the endpoint, mirroring
	// detectIdPlaceholders. The build-time semantic-default pass consults this map.
	private JsonObject detectSemanticDefaults(JsonObject endpoint, JsonObject schemas) {
		JsonObject semantics = new JsonObject();
		JsonElement requestSchema = endpoint.get("requestSchema");
		if (requestSchema != null && requestSchema.isJsonObject()) {
			scanSchemaForSemantics(requestSchema, "", null, semantics);
			return semantics;
		}
		JsonElement requestSchemaRef = endpoint.get("requestSchemaRef");
		if (requestSchemaRef != null && requestSchemaRef.isJsonPrimitive()) {
			JsonObject entry = schemas.getAsJsonObject(OIDFJSON.getString(requestSchemaRef));
			if (entry != null) {
				JsonElement inlined = entry.get("schema");
				if (inlined != null && inlined.isJsonObject()) {
					scanSchemaForSemantics(inlined, "", null, semantics);
				}
			}
		}
		return semantics;
	}

	// Mirrors scanSchemaForIds, but threads the parent property name (so CPF can be scoped to
	// document.identification) and classifies the child leaf NODE (so it can read type/maxLength).
	private void scanSchemaForSemantics(JsonElement node, String pointer, String parentField, JsonObject semantics) {
		if (node == null || !node.isJsonObject()) {
			return;
		}
		JsonObject obj = node.getAsJsonObject();
		JsonElement propertiesEl = obj.get("properties");
		if (propertiesEl != null && propertiesEl.isJsonObject()) {
			JsonObject properties = propertiesEl.getAsJsonObject();
			for (String name : properties.keySet()) {
				JsonElement childEl = properties.get(name);
				String childPointer = pointer + "/" + name;
				if (childEl != null && childEl.isJsonObject()) {
					SemanticType type = SemanticType.classify(name, parentField, childEl.getAsJsonObject());
					if (type != null) {
						semantics.addProperty(childPointer, type.name());
					}
					scanSchemaForSemantics(childEl, childPointer, name, semantics);
				}
			}
		}
		JsonElement itemsEl = obj.get("items");
		if (itemsEl != null && itemsEl.isJsonObject()) {
			scanSchemaForSemantics(itemsEl, pointer + "/*", parentField, semantics);
		}
		for (String combinator : List.of("oneOf", "anyOf", "allOf")) {
			JsonElement combEl = obj.get(combinator);
			if (combEl != null && combEl.isJsonArray()) {
				for (JsonElement c : combEl.getAsJsonArray()) {
					scanSchemaForSemantics(c, pointer, parentField, semantics);
				}
			}
		}
	}

	private String findNamedSchemaRef(JsonElement schema, String schemaKeyPrefix, JsonObject schemas) {
		if (schema == null || !schema.isJsonObject()) {
			return null;
		}
		JsonElement refEl = schema.getAsJsonObject().get(REF_KEY);
		if (refEl == null || !refEl.isJsonPrimitive()) {
			return null;
		}
		String ref = OIDFJSON.getString(refEl);
		String prefix = "#/components/schemas/";
		if (!ref.startsWith(prefix)) {
			return null;
		}
		String name = ref.substring(prefix.length());
		String key = schemaKeyPrefix + name;
		if (!schemas.has(key)) {
			throw error("Request/response schema references unknown component schema", args(
				"ref", ref,
				"expected_key", key
			));
		}
		return key;
	}

	private String pickContentType(JsonObject content) {
		for (String ct : content.keySet()) {
			if (ct.equals(JWT_CONTENT_TYPE)) {
				return ct;
			}
		}
		for (String ct : content.keySet()) {
			if (ct.equals(JSON_CONTENT_TYPE)) {
				return ct;
			}
		}
		for (String ct : content.keySet()) {
			if (ct.startsWith(JSON_CONTENT_TYPE)) {
				return ct;
			}
		}
		return content.keySet().iterator().next();
	}

	private JsonObject asObjectOrNull(JsonElement el) {
		if (el == null || !el.isJsonObject()) {
			return null;
		}
		return el.getAsJsonObject();
	}

	// ---- $ref resolution ----

	private JsonElement inlineRefs(JsonElement node, JsonObject spec, Deque<String> stack, int depth) {
		if (node == null || node.isJsonNull()) {
			return JsonNull.INSTANCE;
		}
		if (depth > MAX_REF_DEPTH) {
			throw error("Exceeded max $ref depth while inlining", args(
				"max_depth", MAX_REF_DEPTH,
				"stack", String.join(" -> ", stack)
			));
		}
		if (node.isJsonPrimitive()) {
			return node.deepCopy();
		}
		if (node.isJsonArray()) {
			JsonArray out = new JsonArray();
			for (JsonElement item : node.getAsJsonArray()) {
				out.add(inlineRefs(item, spec, stack, depth + 1));
			}
			return out;
		}
		JsonObject obj = node.getAsJsonObject();
		JsonElement refEl = obj.get(REF_KEY);
		if (refEl != null && refEl.isJsonPrimitive() && obj.size() == 1) {
			String ref = OIDFJSON.getString(refEl);
			if (stack.contains(ref)) {
				JsonObject marker = new JsonObject();
				marker.addProperty(CYCLE_MARKER_KEY, ref);
				return marker;
			}
			JsonElement target = resolveRef(spec, ref);
			stack.push(ref);
			try {
				return inlineRefs(target, spec, stack, depth + 1);
			} finally {
				stack.pop();
			}
		}
		JsonObject out = new JsonObject();
		for (String key : obj.keySet()) {
			if (REF_KEY.equals(key)) {
				// OpenAPI 3.0 disallows $ref siblings, but if they appear we merge the
				// resolved target underneath, preserving sibling keys on collision.
				String ref = OIDFJSON.getString(obj.get(key));
				if (stack.contains(ref)) {
					out.addProperty(CYCLE_MARKER_KEY, ref);
					continue;
				}
				JsonElement target = resolveRef(spec, ref);
				stack.push(ref);
				try {
					JsonElement inlinedTarget = inlineRefs(target, spec, stack, depth + 1);
					if (inlinedTarget.isJsonObject()) {
						JsonObject targetObj = inlinedTarget.getAsJsonObject();
						for (String tKey : targetObj.keySet()) {
							if (!out.has(tKey)) {
								out.add(tKey, targetObj.get(tKey));
							}
						}
					}
				} finally {
					stack.pop();
				}
			} else {
				out.add(key, inlineRefs(obj.get(key), spec, stack, depth + 1));
			}
		}
		return out;
	}

	private JsonElement resolveRef(JsonObject spec, String ref) {
		if (!ref.startsWith("#/")) {
			throw error("Only local $refs are supported", args("ref", ref));
		}
		String[] segments = ref.substring(2).split("/");
		JsonElement cursor = spec;
		for (String rawSegment : segments) {
			String segment = rawSegment.replace("~1", "/").replace("~0", "~");
			if (cursor == null || !cursor.isJsonObject()) {
				throw error("Unresolvable $ref", args("ref", ref, "failed_segment", segment));
			}
			cursor = cursor.getAsJsonObject().get(segment);
			if (cursor == null) {
				throw error("Unresolvable $ref", args("ref", ref, "failed_segment", segment));
			}
		}
		return cursor;
	}

	// ---- YAML -> JSON conversion ----

	@SuppressWarnings("unchecked")
	private JsonElement toJson(Object raw) {
		if (raw == null) {
			return JsonNull.INSTANCE;
		}
		if (raw instanceof Map) {
			// SnakeYAML returns LinkedHashMap, so iteration order mirrors document order.
			Map<Object, Object> map = (Map<Object, Object>) raw;
			JsonObject out = new JsonObject();
			for (Map.Entry<Object, Object> entry : map.entrySet()) {
				out.add(String.valueOf(entry.getKey()), toJson(entry.getValue()));
			}
			return out;
		}
		if (raw instanceof List) {
			JsonArray out = new JsonArray();
			for (Object item : (List<Object>) raw) {
				out.add(toJson(item));
			}
			return out;
		}
		if (raw instanceof String) {
			return new JsonPrimitive((String) raw);
		}
		if (raw instanceof Boolean) {
			return new JsonPrimitive((Boolean) raw);
		}
		if (raw instanceof Number) {
			return new JsonPrimitive((Number) raw);
		}
		// Dates, timestamps, enums, etc. — render as strings.
		return new JsonPrimitive(raw.toString());
	}
}
