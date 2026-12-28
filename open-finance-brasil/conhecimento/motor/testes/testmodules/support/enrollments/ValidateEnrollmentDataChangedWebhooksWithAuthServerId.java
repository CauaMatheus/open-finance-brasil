package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class ValidateEnrollmentDataChangedWebhooksWithAuthServerId extends AbstractValidateEnrollmentEventTypeWebhooks {

	@Override
	protected String getExpectedEventType() {
		return "DATA_CHANGED";
	}

	@Override
	protected boolean shouldValidateAuthServerId() {
		return true;
	}
}

