package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody;

public class EditEnrollmentsRequestBodyToAddEnrollmentNameFalhaRiskSignals extends AbstractEditEnrollmentsRequestBodyToAddEnrollmentName {

	@Override
	protected String enrollmentNameValue() {
		return "Falha Risk Signals";
	}
}
