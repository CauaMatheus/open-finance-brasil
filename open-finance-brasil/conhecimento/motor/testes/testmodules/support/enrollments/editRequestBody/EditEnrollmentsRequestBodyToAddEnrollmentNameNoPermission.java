package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody;

public class EditEnrollmentsRequestBodyToAddEnrollmentNameNoPermission extends AbstractEditEnrollmentsRequestBodyToAddEnrollmentName {

	@Override
	protected String enrollmentNameValue() {
		return "Vínculo sem permissão Recurring";
	}
}
