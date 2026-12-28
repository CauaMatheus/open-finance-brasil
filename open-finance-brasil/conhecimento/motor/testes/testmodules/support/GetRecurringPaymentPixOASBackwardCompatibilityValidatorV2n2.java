package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import org.springframework.http.HttpMethod;

public class GetRecurringPaymentPixOASBackwardCompatibilityValidatorV2n2 extends AbstractRecurringPaymentPixOASValidatorV2n2 {

	@Override
	protected String getEndpointPath() {
		return "/pix/recurring-payments/{recurringPaymentId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
}
