package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AuthServerApiResourceSupport;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class SelectCibaDataApiEndpoint extends AbstractCondition {

	public static final String PROTECTED_RESOURCE_URL_ENV_KEY = "protected_resource_url";
	public static final String UNGRANTED_DATA_API_FAMILIES_ENV_KEY = "ciba_ungranted_data_api_families";

	private static final DataApi PERSONAL_CUSTOMERS = new DataApi("customers-personal", OPFScopesEnum.CUSTOMERS, "customers/v(\\d+)/personal/identifications");
	private static final DataApi BUSINESS_CUSTOMERS = new DataApi("customers-business", OPFScopesEnum.CUSTOMERS, "customers/v(\\d+)/business/identifications");

	private static final List<DataApi> SHARED_DATA_APIS = List.of(
		new DataApi("accounts", OPFScopesEnum.ACCOUNTS, "accounts/v(\\d+)/accounts"),
		new DataApi("credit-cards-accounts", OPFScopesEnum.CREDIT_CARDS_ACCOUNTS, "credit-cards-accounts/v(\\d+)/accounts"),
		new DataApi("loans", OPFScopesEnum.LOANS, "loans/v(\\d+)/contracts"),
		new DataApi("financings", OPFScopesEnum.FINANCINGS, "financings/v(\\d+)/contracts"),
		new DataApi("invoice-financings", OPFScopesEnum.INVOICE_FINANCINGS, "invoice-financings/v(\\d+)/contracts"),
		new DataApi("unarranged-accounts-overdraft", OPFScopesEnum.UNARRANGED_ACCOUNTS_OVERDRAFT, "unarranged-accounts-overdraft/v(\\d+)/contracts"),
		new DataApi("bank-fixed-incomes", OPFScopesEnum.BANK_FIXED_INCOMES, "bank-fixed-incomes/v(\\d+)/investments"),
		new DataApi("credit-fixed-incomes", OPFScopesEnum.CREDIT_FIXED_INCOMES, "credit-fixed-incomes/v(\\d+)/investments"),
		new DataApi("variable-incomes", OPFScopesEnum.VARIABLE_INCOMES, "variable-incomes/v(\\d+)/investments"),
		new DataApi("treasure-titles", OPFScopesEnum.TREASURE_TITLES, "treasure-titles/v(\\d+)/investments"),
		new DataApi("funds", OPFScopesEnum.FUNDS, "funds/v(\\d+)/investments"),
		new DataApi("exchanges", OPFScopesEnum.EXCHANGES, "exchanges/v(\\d+)/operations"));

	@Override
	@PreEnvironment(required = {"authorisation_server", "config"}, strings = CibaProductType.ENV_KEY)
	@PostEnvironment(strings = {PROTECTED_RESOURCE_URL_ENV_KEY, UNGRANTED_DATA_API_FAMILIES_ENV_KEY})
	public Environment evaluate(Environment env) {
		CibaProductType productType = CibaProductType.declared(env)
			.orElseThrow(() -> error(CibaProductType.UNDECLARED_ERROR));
		String grantedScope = getStringFromEnvironment(env, "config",
			SetCibaCustomerDataClientScope.CLIENT_SCOPE_CONFIG_FIELD, "client scope granted at dynamic client registration");
		Set<String> grantedScopes = Set.of(grantedScope.trim().split("\\s+"));
		List<JsonObject> apiResources = apiResources(env);
		List<DataApi> candidates = candidates(productType);

		List<Selection> declared = candidates.stream()
			.flatMap(candidate -> declaredListEndpoint(candidate, apiResources).stream())
			.toList();
		Selection selection = declared.stream()
			.filter(candidate -> grantedScopes.contains(candidate.scope()))
			.findFirst()
			.orElseThrow(() -> error(notDeclaredMessage(productType),
				args(CibaProductType.LOG_KEY, productType.label(),
					"accepted_api_families", candidates.stream().map(DataApi::family).toList(),
					"declared_api_families", declaredFamilies(apiResources),
					"granted_scope", grantedScope)));
		List<String> skipped = declared.stream()
			.takeWhile(candidate -> !candidate.equals(selection))
			.map(Selection::family)
			.toList();

		env.putString(PROTECTED_RESOURCE_URL_ENV_KEY, selection.url());
		env.putString(UNGRANTED_DATA_API_FAMILIES_ENV_KEY, String.join(" ", skipped));
		logSuccess("Selected a data API the Directory declares for this authorisation server",
			args(CibaProductType.LOG_KEY, productType.label(),
				"api_family_type", selection.family(),
				"api_version", selection.version(),
				"url", selection.url(),
				"skipped_for_ungranted_scope", skipped));
		return env;
	}

	private List<DataApi> candidates(CibaProductType productType) {
		DataApi customers = productType == CibaProductType.BUSINESS ? BUSINESS_CUSTOMERS : PERSONAL_CUSTOMERS;
		return Stream.concat(Stream.of(customers), SHARED_DATA_APIS.stream()).toList();
	}

	private Optional<Selection> declaredListEndpoint(DataApi candidate, List<JsonObject> apiResources) {
		return apiResources.stream()
			.filter(apiResource -> candidate.family().equals(AuthServerApiResourceSupport.getApiFamilyType(apiResource)))
			.flatMap(apiResource -> endpointUrls(apiResource).stream()
				.filter(candidate::matches)
				.map(url -> new Selection(candidate.family(), candidate.scope(), apiVersion(apiResource), url)))
			.max(Comparator.comparing(selection -> candidate.majorVersion(selection.url())));
	}

	private List<JsonObject> apiResources(Environment env) {
		return objects(env.getObject("authorisation_server").get("ApiResources"));
	}

	private List<String> endpointUrls(JsonObject apiResource) {
		return objects(apiResource.get("ApiDiscoveryEndpoints")).stream()
			.map(endpoint -> endpoint.get("ApiEndpoint"))
			.filter(this::isString)
			.map(OIDFJSON::getString)
			.toList();
	}

	private List<JsonObject> objects(JsonElement array) {
		if (array == null || !array.isJsonArray()) {
			return List.of();
		}
		return array.getAsJsonArray().asList().stream()
			.filter(JsonElement::isJsonObject)
			.map(JsonElement::getAsJsonObject)
			.toList();
	}

	private String apiVersion(JsonObject apiResource) {
		JsonElement version = apiResource.get("ApiVersion");
		return isString(version) ? OIDFJSON.getString(version) : "unknown";
	}

	private boolean isString(JsonElement element) {
		return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
	}

	private List<String> declaredFamilies(List<JsonObject> apiResources) {
		return apiResources.stream()
			.map(AuthServerApiResourceSupport::getApiFamilyType)
			.filter(Objects::nonNull)
			.distinct()
			.toList();
	}

	private String notDeclaredMessage(CibaProductType productType) {
		return "The Directory does not declare, for this authorisation server, a data API that a "
			+ productType.label().toLowerCase(Locale.ROOT) + " consent can read and whose scope was granted at "
			+ "dynamic client registration. Register at least one of the accepted API families, with its list "
			+ "endpoint, on this authorisation server in the Directory, make sure its scope is granted to the client, "
			+ "and retry - the suite caches the Directory participants list for up to 10 minutes.";
	}

	private record DataApi(String family, String scope, Pattern pattern) {

		DataApi(String family, OPFScopesEnum scope, String path) {
			this(family, scope.getScope(), Pattern.compile("^https://.+/open-banking/" + path + "$"));
		}

		boolean matches(String url) {
			return pattern.matcher(url).matches();
		}

		BigInteger majorVersion(String url) {
			Matcher matcher = pattern.matcher(url);
			matcher.matches();
			return new BigInteger(matcher.group(1));
		}
	}

	private record Selection(String family, String scope, String version, String url) {
	}
}
