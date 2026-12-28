package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public final class AccountsApiSwaggerEndpoints {

	public static final String RESERVED_BALANCES = "/accounts/{accountId}/reserved-balances";

	public static final String SWAGGER_RESOURCE = "swagger/openBanking/accounts/swagger-accounts-2.5.1.yml";

	private static final String PATHS_KEY = "paths";

	private static final String ACCOUNTS_BASE = "(https:\\/\\/)(.*?)(\\/open-banking\\/accounts\\/v\\d+)";

	private static List<String> cachedPaths;

	private AccountsApiSwaggerEndpoints() {
	}

	public static synchronized List<String> paths() {
		if (cachedPaths == null) {
			cachedPaths = loadPaths();
		}
		return cachedPaths;
	}

	public static Map<String, String> endpointRegexByPath() {
		Map<String, String> regexByPath = new LinkedHashMap<>();
		for (String path : paths()) {
			regexByPath.put(path, toEndpointRegex(path));
		}
		return regexByPath;
	}

	public static String toEndpointRegex(String swaggerPath) {
		StringBuilder tail = new StringBuilder();
		for (String segment : swaggerPath.split("/")) {
			if (segment.isEmpty()) {
				continue;
			}
			tail.append("\\/");
			if (segment.startsWith("{") && segment.endsWith("}")) {
				tail.append("[^\\/]+");
			} else {
				tail.append(Pattern.quote(segment));
			}
		}
		return "^" + ACCOUNTS_BASE + "(" + tail + ")$";
	}

	private static List<String> loadPaths() {
		InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(SWAGGER_RESOURCE);
		if (in == null) {
			return Collections.emptyList();
		}
		Map<String, Object> spec = new Yaml().load(in);
		if (spec == null) {
			return Collections.emptyList();
		}
		Object paths = spec.get(PATHS_KEY);
		if (!(paths instanceof Map)) {
			return Collections.emptyList();
		}
		List<String> loaded = new ArrayList<>();
		for (Object key : ((Map<?, ?>) paths).keySet()) {
			loaded.add(String.valueOf(key));
		}
		return List.copyOf(loaded);
	}
}