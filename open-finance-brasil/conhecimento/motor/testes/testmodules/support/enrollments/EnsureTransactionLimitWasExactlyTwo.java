package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class EnsureTransactionLimitWasExactlyTwo extends AbstractEnsureTransactionLimitWasExactly {

	@Override
	protected String getExpectedTransactionLimit() {
		return "2.00";
	}
}
