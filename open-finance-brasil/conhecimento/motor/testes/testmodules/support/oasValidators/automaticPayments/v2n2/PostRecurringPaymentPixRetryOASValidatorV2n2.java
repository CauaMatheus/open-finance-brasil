package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public class PostRecurringPaymentPixRetryOASValidatorV2n2 extends OpenApiValidator {

	@Override
	protected String getEndpointPath() {
		return "/pix/recurring-payments/{originalRecurringPaymentId}/retry";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/automatic-payments/swagger-automatic-payments-2.2.1.yml";
	}
}
