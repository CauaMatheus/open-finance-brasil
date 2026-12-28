package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.AbstractCreatePatchRecurringConsentsForEditionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyExpirationTomorrowNoAmountNoRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyExpirationYesterdayNoAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationAmount30Cents;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmountNoLoggedUserId;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalFixedAmountWithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasDetalheEdicaoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-consent-edition-negative_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-consent-edition-negative_test-module_v2-2-1",
	summary = """
		Ensure consent edition can not be applied if it goes against any of the defined business rules

		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, sending the expirationDateTime as D+180, interval as SEMANAL, sending fixedAmount and not sending the maximumVariableAmount, minimumVariableAmount, and firstPayment information
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as D-1 and not sending the maximumVariableAmount
		- Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime and sending the maximumVariableAmount as 0.30 BRL
		- Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime or maximumVariableAmount, and not sending loggedUser document identification
		- Expect 422 PARAMETRO_NAO_INFORMADO - Validate Response
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as D+1, not sending the maximumVariableAmount and not sending riskSignals
		- Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
public class AutomaticPaymentsApiAutomaticPixConsentEditionNegativeTestModuleV2n2 extends AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule {

	@Override
	protected boolean isHappyPath() {
		return false;
	}

	@Override
	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForSemanalPaymentV2n2.class);
	}

	@Override
	protected AbstractCreatePatchRecurringConsentsForEditionRequestBody createPatchRequestCondition() {
		return null;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalFixedAmountWithoutFirstPayment();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		env.unmapKey("access_token");
		validateGetConsentResponse();
		makePatchConsentsRequest();
		onPostAuthorizationFlowComplete();
	}

	protected void runPatchConsentRequestExpectingFailure(
		AbstractCreatePatchRecurringConsentsForEditionRequestBody createRequestBodyCondition,
		AbstractEnsureErrorResponseCodeFieldWas errorResponseCodeCondition,
		String headerText
	) {
		runInBlock(String.format("Call PATCH consents %s", headerText), () -> {
			call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
				.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
					condition(createRequestBodyCondition.getClass()))
				.replace(EnsureConsentResponseCodeWas200.class, condition(EnsureConsentResponseCodeWas422.class))
			);
			callAndContinueOnFailure(patchPaymentConsentValidator(), Condition.ConditionResult.FAILURE);
			env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
			callAndContinueOnFailure(errorResponseCodeCondition.getClass(), Condition.ConditionResult.FAILURE);
			env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		});
	}

	@Override
	protected Class<? extends Condition> patchPaymentConsentValidator() {
		return PatchRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}

	@Override
	protected void makePatchConsentsRequest() {
		runPatchConsentRequestExpectingFailure(
			new CreatePatchRecurringConsentsForEditionRequestBodyExpirationYesterdayNoAmount(),
			new EnsureErrorResponseCodeFieldWasDetalheEdicaoInvalido(),
			"sending expirationDateTime as D-1 - Expects 422 DETALHE_EDICAO_INVALIDO"
		);
		runPatchConsentRequestExpectingFailure(
			new CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationAmount30Cents(),
			new EnsureErrorResponseCodeFieldWasDetalheEdicaoInvalido(),
			"not sending the expirationDateTime and sending the maximumVariableAmount as 0.30 BRL - Expects 422 DETALHE_EDICAO_INVALIDO"
		);
		runPatchConsentRequestExpectingFailure(
			new CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmountNoLoggedUserId(),
			new EnsureErrorResponseCodeFieldWasParametroNaoInformado(),
			"not sending the expirationDateTime or maximumVariableAmount, and not sending loggedUser document identification - Expects 422 PARAMETRO_NAO_INFORMADO"
		);
		runPatchConsentRequestExpectingFailure(
			new CreatePatchRecurringConsentsForEditionRequestBodyExpirationTomorrowNoAmountNoRiskSignals(),
			new EnsureErrorResponseCodeFieldWasDetalheEdicaoInvalido(),
			"without sending riskSignals - Expects 422 DETALHE_EDICAO_INVALIDO"
		);
	}
}
