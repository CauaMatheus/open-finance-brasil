package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureCreditorIdentificationIsCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.SetPaymentReferenceForFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToFirstPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountToFirstPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.webhook.ExtractRecurringPaymentId;

public abstract class AbstractAutomaticPaymentsAutomaticPixTestModule extends AbstractAutomaticPaymentsFunctionalTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(EnsureCreditorIdentificationIsCnpj.class);
		addLocalInstrument();
		super.onConfigure(config, baseUrl);
	}

	protected void addLocalInstrument() {
		callAndStopOnFailure(AddManuLocalInstrument.class);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
		configurePaymentDate();
		configureCreditorFields();
	}

	protected void configurePaymentDate() {
		editRecurringPaymentsBodyToSetDate();
		setPaymentReference();
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
	}

	protected void editRecurringPaymentsBodyToSetDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToFirstPaymentDate.class);
	}

	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForFirstPayment.class);
	}

	protected void configureCreditorFields() {
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class);
		editRecurringPaymentBodyToSetCreditorAccountCondition();
		callAndStopOnFailure(EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj.class);
	}

	protected void editRecurringPaymentBodyToSetCreditorAccountCondition() {
		callAndStopOnFailure(EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount.class);
	}

	protected void storeRetryInformation() {
		callAndStopOnFailure(ExtractRecurringPaymentId.class);
		String recurringConsentId = env.getString("consent_id");
		String recurringPaymentId = env.getString("payment_id");
		String refreshToken = env.getString("token_endpoint_response", "refresh_token");

		env.putString("paymentId", recurringPaymentId);
		env.putString("consent_id", recurringConsentId);
		env.putString("refresh_token", refreshToken);
	}

	@Override
	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountToFirstPaymentAmount();
	}
}
