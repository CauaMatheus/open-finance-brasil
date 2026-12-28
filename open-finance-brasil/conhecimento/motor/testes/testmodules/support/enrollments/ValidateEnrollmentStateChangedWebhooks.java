package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class ValidateEnrollmentStateChangedWebhooks extends AbstractValidateEnrollmentEventTypeWebhooks {

	@Override
	protected String getExpectedEventType() {
		return "STATE_CHANGED";
	}
}

