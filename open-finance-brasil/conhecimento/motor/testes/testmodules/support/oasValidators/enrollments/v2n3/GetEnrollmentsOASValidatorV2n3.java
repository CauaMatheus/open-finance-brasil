package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetEnrollmentsOASValidatorV2n3 extends AbstractEnrollmentsOASValidatorV2n3 {

	@Override
	protected String getEndpointPathSuffix() {
		return "/{enrollmentId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonObject data = body.getAsJsonObject("data");
		assertDebtorAccountIssuerConstraint(data);
		assertCreationAndStatusUpdateDateTime(data);
		assertDebtorAccountConstraint(data);
	}

	protected void assertDebtorAccountConstraint(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"debtorAccount",
			"status",
			List.of("AWAITING_ENROLLMENT", "AUTHORISED", "REVOKED")
		);
	}
}
