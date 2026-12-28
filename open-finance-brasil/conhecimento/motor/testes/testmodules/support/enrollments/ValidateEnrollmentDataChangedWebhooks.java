package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class ValidateEnrollmentDataChangedWebhooks extends AbstractValidateEnrollmentEventTypeWebhooks {

	@Override
	protected String getExpectedEventType() {
		return "DATA_CHANGED";
	}
}
