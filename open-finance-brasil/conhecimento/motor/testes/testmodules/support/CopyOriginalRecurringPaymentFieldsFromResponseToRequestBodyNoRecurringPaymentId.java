package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

public class CopyOriginalRecurringPaymentFieldsFromResponseToRequestBodyNoRecurringPaymentId extends CopyOriginalRecurringPaymentFieldsFromResponseToRequestBody {

	@Override
	protected boolean shouldAddOriginalRecurringPaymentId() {
		return false;
	}
}
