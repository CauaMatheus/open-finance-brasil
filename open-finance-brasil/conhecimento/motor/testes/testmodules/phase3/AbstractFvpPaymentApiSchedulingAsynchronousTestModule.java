package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfigOpenFvp;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnforceAbsenceOfDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountTo1BRLOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountTo1BRLOnPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EditPaymentConsentRequestBodyToIncludeDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EditPaymentConsentRequestBodyToIncludeDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EditPaymentConsentRequestBodyToIncludeDefinedProxyIfPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractTwoLastPaymentIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.StorePaymentIdsInEnvironment;

public abstract class AbstractFvpPaymentApiSchedulingAsynchronousTestModule extends AbstractFvpPaymentApiSchedulingTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class);
		callAndStopOnFailure(EditPaymentConsentRequestBodyToIncludeDefinedCreditorAccount.class);
		callAndStopOnFailure(EditPaymentConsentRequestBodyToIncludeDefinedCreditor.class);
		callAndStopOnFailure(EditPaymentConsentRequestBodyToIncludeDefinedProxyIfPresent.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(EnforceAbsenceOfDebtorAccount.class);
	}


	@Override
	protected void setPaymentAmountOnConsent() {
		callAndStopOnFailure(SetPaymentAmountTo1BRLOnConsent.class);
	}

	@Override
	protected void setPaymentAmountOnPayment() {
		callAndStopOnFailure(SetPaymentAmountTo1BRLOnPayment.class);
	}

	@Override
	protected void extractNPaymentIds() {
		callAndStopOnFailure(ExtractTwoLastPaymentIds.class);
		callAndStopOnFailure(StorePaymentIdsInEnvironment.class);
	}

	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddPaymentConsentRequestBodyToConfigOpenFvp.class;
	}

	@Override
	public void testCleanup() {
		// intentional no-op: payments must remain active for the 2-2 verification test
	}

}
