package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AbstractInsertTemporizationTestValuesIntoConsentRequest;

public class InsertTemporizationTestValuesIntoConsentRequestCancAmount extends AbstractInsertTemporizationTestValuesIntoConsentRequest {

	@Override
	protected String getAmount() {
		return "12345.67";
	}
}
