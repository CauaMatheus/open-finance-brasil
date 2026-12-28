package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;


public class PostEnrollmentsOASValidatorV2n3 extends AbstractEnrollmentsOASValidatorV2n3 {

	@Override
	protected String getEndpointPathSuffix() {
		return "";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonObject data = body.getAsJsonObject("data");
		assertDebtorAccountIssuerConstraint(data);
		assertCreationAndStatusUpdateDateTime(data);
	}
}
