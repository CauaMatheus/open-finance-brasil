package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import org.springframework.http.HttpMethod;

public class PostPayrollCreditPortabilityRequestDischargeOASValidatorV1 extends AbstractPayrollCreditPortabilityOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities/{portabilityId}/request-discharge";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}
}
