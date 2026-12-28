package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrXConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.LoadConsentsBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SaveConsentsBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.editAutomaticRecurringConfigurationObject.EditRecurringPaymentsAutomaticConsentBodyToSetFirstPaymentDateToThePast;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.editAutomaticRecurringConfigurationObject.EditRecurringPaymentsAutomaticConsentBodyToSetInvalidFixedAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.AbstractEnsureConsentResponseCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.InsertBrazilAutomaticPixPaymentRecurringConsentProdValues;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpStatus;

public abstract class AbstractFvpAutomaticPaymentsApiAutomaticPixInvalidParametersTestModule extends AbstractFvpDcrXConsentsTestModule {

	protected abstract Class<? extends Condition> postPaymentConsentErrorValidator();

	@Override
	protected Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest() {
		return SetRecurringPaymentsScopeOnTokenEndpointRequest.class;
	}

	@Override
	protected void insertConsentProdValues() {
		callAndStopOnFailure(InsertBrazilAutomaticPixPaymentRecurringConsentProdValues.class);
	}

	@Override
	protected void configureDummyData() {
		super.configureDummyData();
		callAndStopOnFailure(SaveConsentsBody.class);
	}

	@Override
	protected void runTests() {
		runTestBlock(
			", sending fixedAmount as a string \"1\"",
			EditRecurringPaymentsAutomaticConsentBodyToSetInvalidFixedAmount.class,
			EnsureConsentResponseCodeWas422.class,
			EnsureErrorResponseCodeFieldWasParametroInvalido.class
		);

		runTestBlock(
			", and firstPayment date as D-1",
			EditRecurringPaymentsAutomaticConsentBodyToSetFirstPaymentDateToThePast.class,
			EnsureConsentResponseCodeWas422.class,
			EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class
		);
	}

	protected void runTestBlock(String blockHeader,
								Class<? extends AbstractCondition> editBodyCondition,
								Class<? extends AbstractEnsureConsentResponseCode> ensureResponseCodeCondition,
								Class<? extends AbstractEnsureErrorResponseCodeFieldWas> ensureErrorResponseCondition) {
		eventLog.startBlock("Call the POST recurring-consents endpoint with automatic pix fields" + blockHeader);
		callAndStopOnFailure(LoadConsentsBody.class);
		callAndStopOnFailure(editBodyCondition);
		call(getPaymentsConsentSequence().replace(EnsureConsentResponseCodeWas201.class, condition(ensureResponseCodeCondition)));
		callAndContinueOnFailure(postPaymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
		if (OIDFJSON.getInt(env.getObject("consent_endpoint_response_full").get("status")) == HttpStatus.UNPROCESSABLE_ENTITY.value()) {
			env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
			callAndContinueOnFailure(ensureErrorResponseCondition, Condition.ConditionResult.FAILURE);
			env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		}
		eventLog.endBlock();
	}
}
