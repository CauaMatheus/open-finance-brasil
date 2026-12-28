package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2;

public class SetPaymentReferenceForSemanalPaymentV2n2 extends AbstractSetPaymentReferenceV2n2 {

	@Override
	protected String getPaymentReference(String referenceStartDate) {
		return "R/" + referenceStartDate + "/P1W";
	}
}
