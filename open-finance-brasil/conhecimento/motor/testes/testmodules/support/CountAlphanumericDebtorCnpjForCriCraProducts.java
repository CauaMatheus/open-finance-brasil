package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JWTUtil;

import java.text.ParseException;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * For each credit-fixed-incomes identification response, counts CRI/CRA products seen and, among them,
 * how many return an alphanumeric debtorCnpjNumber (debtorCnpjNumber only appears on CRI and CRA products).
 * Accumulates the totals across responses in "cri_cra_debtor_stats". Never fails.
 * Pair with {@link EnsureCriCraDebtorCnpjIsAlphanumeric} once all responses have been processed.
 */
public class CountAlphanumericDebtorCnpjForCriCraProducts extends AbstractCondition {
	private static final Pattern ALPHANUMERIC_CNPJ = Pattern.compile("^(?=[0-9A-Z]*[A-Z])[0-9A-Z]{12}[0-9]{2}$");
	private static final Set<String> CRI_CRA = Set.of("CRI", "CRA");
	public static final String STATS_ENV_KEY = "cri_cra_debtor_stats";

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(required = "cri_cra_debtor_stats")
	public Environment evaluate(Environment env) {
		JsonObject response = env.getObject("resource_endpoint_response_full");
		String bodyStr = OIDFJSON.getString(response.get("body"));

		JsonObject body;
		try {
			if (BodyExtractor.isJwt(bodyStr)) {
				body = JWTUtil.jwtStringToJsonObjectForEnvironment(bodyStr).getAsJsonObject("claims");
			} else {
				body = JsonParser.parseString(bodyStr).getAsJsonObject();
			}
		} catch (ParseException e) {
			throw error("Could not parse body", e);
		}

		JsonObject stats = env.getObject(STATS_ENV_KEY);
		if (stats == null) {
			stats = new JsonObject();
			stats.addProperty("seen", 0);
			stats.addProperty("alphanumeric", 0);
			env.putObject(STATS_ENV_KEY, stats);
		}

		JsonElement dataEl = body.get("data");
		if (dataEl != null && dataEl.isJsonObject()) {
			JsonObject data = dataEl.getAsJsonObject();
			String type = data.has("investmentType") && data.get("investmentType").isJsonPrimitive()
				? OIDFJSON.getString(data.get("investmentType")) : null;
			if (type != null && CRI_CRA.contains(type)) {
				stats.addProperty("seen", OIDFJSON.getInt(stats.get("seen")) + 1);
				if (data.has("debtorCnpjNumber") && data.get("debtorCnpjNumber").isJsonPrimitive()
					&& ALPHANUMERIC_CNPJ.matcher(OIDFJSON.getString(data.get("debtorCnpjNumber"))).matches()) {
					stats.addProperty("alphanumeric", OIDFJSON.getInt(stats.get("alphanumeric")) + 1);
				}
			}
		}

		log("Counted CRI/CRA debtorCnpjNumber", args(
			"cri_cra_products_so_far", OIDFJSON.getInt(stats.get("seen")),
			"alphanumeric_debtors_so_far", OIDFJSON.getInt(stats.get("alphanumeric"))));
		return env;
	}
}
