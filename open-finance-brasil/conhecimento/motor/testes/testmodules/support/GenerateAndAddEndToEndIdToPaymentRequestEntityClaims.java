package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;
import org.apache.commons.lang3.RandomStringUtils;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class GenerateAndAddEndToEndIdToPaymentRequestEntityClaims extends AbstractCondition {
	private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
	@Override
	@PreEnvironment(required = "resource_request_entity_claims")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		String ispb = DictHomologKeys.PROXY_CNPJ_INITIATOR.substring(0, 8);
		OffsetDateTime currentDateTime = OffsetDateTime.now(ZoneOffset.UTC);
		String formattedCurrentDateTime = currentDateTime.format(formatter);
		String randomString = RandomStringUtils.randomAlphanumeric(11);
		String endToEndId = String.format("E%s%s%s", ispb, formattedCurrentDateTime, randomString);
		env.putString("endToEndId", endToEndId);
		env.putString("ispb", ispb);

		JsonObject o = env.getObject("resource_request_entity_claims");
		env.putString("resource_request_entity_claims", "data.endToEndId", endToEndId);

		logSuccess("Added endToEndId to payment request", args("resource_request_entity_claims", o));

		return env;
	}
}
