package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Registers request wires that AbstractBuildRequest applies after vanilla body construction, taking
// precedence over vanilla, customize() and id-placeholder substitution. Wildcard wires
// (wireOnAllRequests) are expanded eagerly at registration, so the builder never sees wildcards.
public final class RequestWireRegistry {

	public static final String ENV_WIRES_KEY = "request_wires";

	private RequestWireRegistry() {}

	public static void wire(Environment env, String method, String path, String dotPath, String envVar) {
		registerScoped(env, method, path, dotPath, envVar);
	}

	public static void wire(Environment env, List<String> methods, List<String> paths, String dotPath, String envVar) {
		if (methods == null || methods.isEmpty()) {
			throw new IllegalArgumentException("methods list is empty");
		}
		if (paths == null || paths.isEmpty()) {
			throw new IllegalArgumentException("paths list is empty");
		}
		for (String method : methods) {
			for (String path : paths) {
				registerScoped(env, method, path, dotPath, envVar);
			}
		}
	}

	public static void wireOnAllRequests(Environment env, String dotPath, String envVar) {
		JsonArray endpoints = requireEndpoints(env);
		String pointer = DotPath.toPointer(dotPath);
		List<JsonObject> matches = new ArrayList<>();
		for (JsonElement el : endpoints) {
			JsonObject endpoint = el.getAsJsonObject();
			JsonObject schema = resolveRequestSchema(env, endpoint);
			if (schema == null) {
				continue;
			}
			if (pointerExistsInSchema(schema, pointer)) {
				matches.add(endpoint);
			}
		}
		if (matches.isEmpty()) {
			throw new IllegalStateException(
				"wireOnAllRequests matched zero endpoints for path '" + dotPath + "'"
			);
		}
		for (JsonObject endpoint : matches) {
			storeWire(env, key(endpoint), pointer, envVar);
		}
	}

	// ---- internals ----

	private static void registerScoped(Environment env, String method, String path, String dotPath, String envVar) {
		JsonArray endpoints = requireEndpoints(env);
		String upper = method == null ? "" : method.toUpperCase(Locale.ROOT);
		JsonObject endpoint = findEndpoint(endpoints, upper, path);
		if (endpoint == null) {
			throw new IllegalStateException(
				"no endpoint registered for " + upper + " " + path
			);
		}
		String pointer = DotPath.toPointer(dotPath);
		JsonObject schema = resolveRequestSchema(env, endpoint);
		if (schema == null) {
			throw new IllegalStateException(
				"endpoint " + upper + " " + path + " has no request body schema; cannot wire " + dotPath
			);
		}
		if (!pointerExistsInSchema(schema, pointer)) {
			throw new IllegalStateException(
				"path '" + dotPath + "' does not resolve in schema for " + upper + " " + path
			);
		}
		storeWire(env, key(endpoint), pointer, envVar);
	}

	private static JsonArray requireEndpoints(Environment env) {
		JsonObject api = env.getObject(AbstractLoadSpecInEnvironment.ENV_API_KEY);
		if (api == null) {
			throw new IllegalStateException("no specs loaded — env.api is missing");
		}
		JsonArray endpoints = api.getAsJsonArray(AbstractLoadSpecInEnvironment.ENDPOINTS_KEY);
		if (endpoints == null || endpoints.size() == 0) {
			throw new IllegalStateException("no endpoints loaded into env.api");
		}
		return endpoints;
	}

	private static JsonObject findEndpoint(JsonArray endpoints, String method, String path) {
		for (JsonElement el : endpoints) {
			JsonObject ep = el.getAsJsonObject();
			if (method.equals(OIDFJSON.getString(ep.get("method")))
				&& path.equals(OIDFJSON.getString(ep.get("path")))) {
				return ep;
			}
		}
		return null;
	}

	private static String key(JsonObject endpoint) {
		return OIDFJSON.getString(endpoint.get("method")) + " " + OIDFJSON.getString(endpoint.get("path"));
	}

	static JsonObject resolveRequestSchema(Environment env, JsonObject endpoint) {
		JsonElement refEl = endpoint.get("requestSchemaRef");
		if (refEl != null && refEl.isJsonPrimitive()) {
			JsonObject api = env.getObject(AbstractLoadSpecInEnvironment.ENV_API_KEY);
			JsonObject schemas = api.getAsJsonObject(AbstractLoadSpecInEnvironment.SCHEMAS_KEY);
			JsonObject entry = schemas.getAsJsonObject(OIDFJSON.getString(refEl));
			if (entry != null) {
				JsonElement schema = entry.get("schema");
				if (schema != null && schema.isJsonObject()) {
					return schema.getAsJsonObject();
				}
			}
		}
		JsonElement inline = endpoint.get("requestSchema");
		if (inline != null && inline.isJsonObject()) {
			return inline.getAsJsonObject();
		}
		return null;
	}

	// Confirms the pointer resolves in the schema. Delegates to the shared SchemaWalk traversal.
	static boolean pointerExistsInSchema(JsonObject rootSchema, String pointer) {
		return SchemaWalk.pointerExistsInSchema(rootSchema, pointer);
	}

	private static void storeWire(Environment env, String routeKey, String pointer, String envVar) {
		JsonObject all = env.getObject(ENV_WIRES_KEY);
		if (all == null) {
			all = new JsonObject();
			env.putObject(ENV_WIRES_KEY, all);
		}
		JsonArray bucket = all.getAsJsonArray(routeKey);
		if (bucket == null) {
			bucket = new JsonArray();
			all.add(routeKey, bucket);
		}
		for (JsonElement el : bucket) {
			JsonObject existing = el.getAsJsonObject();
			if (pointer.equals(OIDFJSON.getString(existing.get("jsonPointer")))) {
				throw new IllegalStateException(
					"duplicate wire for " + routeKey + " at " + pointer
				);
			}
		}
		JsonObject entry = new JsonObject();
		entry.addProperty("jsonPointer", pointer);
		entry.addProperty("envVar", envVar);
		bucket.add(entry);
	}
}
