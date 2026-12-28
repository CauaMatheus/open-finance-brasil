package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

public class GetPayrollCreditPortabilityV1Endpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/payroll-credit-portability\\/v\\d+\\/portabilities)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "payroll-credit-portability";
	}

	@Override
	protected String getApiVersionRegex() {
		return  "^(1.[0-9].[0-9])$";
	}

	@Override
	protected boolean isResource() {
		return true;
	}
}

