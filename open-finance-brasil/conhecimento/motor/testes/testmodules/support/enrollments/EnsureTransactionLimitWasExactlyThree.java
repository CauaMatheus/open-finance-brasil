package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class EnsureTransactionLimitWasExactlyThree extends AbstractEnsureTransactionLimitWasExactly {

	@Override
	protected String getExpectedTransactionLimit() {
		return "3.00";
	}
}
