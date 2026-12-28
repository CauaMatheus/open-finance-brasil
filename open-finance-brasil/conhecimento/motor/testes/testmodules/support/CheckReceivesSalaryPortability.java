package net.openid.conformance.openbanking_brasil.testmodules.support;

public class CheckReceivesSalaryPortability extends AbstractProductOfferedGate {

	@Override
	protected String getConfigField() {
		return "resource.receivesSalaryPortability";
	}

	@Override
	protected String getFieldLabel() {
		return "Customer Personal - Receives Salary Portability";
	}
}
