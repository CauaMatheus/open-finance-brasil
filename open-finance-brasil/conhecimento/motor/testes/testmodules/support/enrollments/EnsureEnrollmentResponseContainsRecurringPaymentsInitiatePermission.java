package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class EnsureEnrollmentResponseContainsRecurringPaymentsInitiatePermission extends AbstractEnsureEnrollmentResponseContainsPermission {

	@Override
	protected String getExpectedPermission() {
		return "RECURRING_PAYMENTS_INITIATE";
	}
}