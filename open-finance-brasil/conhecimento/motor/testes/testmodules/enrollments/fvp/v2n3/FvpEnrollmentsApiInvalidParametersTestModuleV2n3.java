package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.AbstractFvpEnrollmentsApiInvalidParametersTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.InsertBrazilEnrollmentWithDebtorAccountProdValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToSetAccountTypeToSLRY;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-enrollments_api_invalid-parameters_test-module_v2-3",
	displayName = "fvp-enrollments_api_invalid-parameters_test-module_v2-3",
	summary = """
		Ensure that enrollment can't be requested if request parameters are sent wrongly

		- Call the POST enrollments endpoint, don't send an x-fapi-interaction-id on the header
		- Expect a 400 response
		- Call the POST enrollments endpoint, sign the message with an incorrect private key
		- Expect a 400 response
		- Call the POST enrollments endpoint without sending the issuer field, but with accountType as CACC
		- Expect a 422 response - Validate Code PARAMETRO_NAO_INFORMADO
		- Call the POST enrollments endpoint without sending the debtorAccount.accountType field
		- Expect a 422 response - With Code PARAMETRO_NAO_INFORMADO
		- Call the POST enrollments endpoint and send an invalid permission value
		- Expect a 422 response - With Code PERMISSOES_INVALIDAS
		- Call the POST enrollments endpoint sending the debtorAccount.accountType field as SLRY
		- Expect a 422 response - With Code PARAMETRO_INVALIDO
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca"
	}
)
public class FvpEnrollmentsApiInvalidParametersTestModuleV2n3 extends AbstractFvpEnrollmentsApiInvalidParametersTestModule {

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getEnrollmentEndpoint() {
		return GetEnrollmentsV2Endpoint.class;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return PostEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected void runTests() {
		super.runTests();
		eventLog.startBlock("Call POST enrollments - Send the debtorAccount.accountType field as SLRY");
		postAndValidateEnrollmentsWithAccountTypeAsSlry();
		eventLog.endBlock();
	}

	protected void postAndValidateEnrollmentsWithAccountTypeAsSlry() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToSetAccountTypeToSLRY.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroInvalido());
	}

	@Override
	protected void postAndValidateEnrollmentsWithoutIssuerAndAccountTypeAsCacc() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroNaoInformado());
	}

	@Override
	protected void postAndValidateEnrollmentsWithoutAccountType() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroNaoInformado());
	}
}
