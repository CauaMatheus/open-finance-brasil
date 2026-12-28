package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiInvalidParametersTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV4Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV4Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.RemoveEnrollmentsUrlFromResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.InsertBrazilEnrollmentProdValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToSetAccountTypeToSLRY;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n1.GetEnrollmentsOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n1.PostEnrollmentsOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "yacs-enrollments_api_invalid-parameters_test-module_v2",
	displayName = "yacs-enrollments_api_invalid-parameters_test-module_v2",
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
public class YACSEnrollmentsApiInvalidParametersTestModuleV2 extends AbstractEnrollmentsApiInvalidParametersTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(InsertBrazilEnrollmentProdValues.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return PostEnrollmentsOASValidatorV2n1.class;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return GetEnrollmentsOASValidatorV2n1.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetPaymentConsentsV4Endpoint.class), condition(GetPaymentV4Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(RemoveEnrollmentsUrlFromResource.class);

		call(new ValidateWellKnownUriSteps());
		call(exec().startBlock("Validating Authorisation Server has supported Endpoint"));
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		callAndContinueOnFailure(GetEnrollmentsV2Endpoint.class, Condition.ConditionResult.INFO);
		if (env.getObject("config").getAsJsonObject("resource").get("enrollmentsUrl") == null) {
			//the test will stop here
			fireTestSkipped("Skipping test as a enrollmentsUrl was not found on participants server.");
		}
		call(exec().endBlock());
		super.configureClient();
	}

	@Override
	public void cleanup() {
		//not required
	}

	@Override
	protected void executeTestSteps() {
		super.executeTestSteps();

		runInBlock("Call POST enrollments - Send the debtorAccount.accountType field as SLRY",
			this::postAndValidateEnrollmentsWithAccountTypeAsSlry);
	}

	protected void postAndValidateEnrollmentsWithAccountTypeAsSlry() {
		callAndStopOnFailure(CreateEnrollmentsRequestBodyToRequestEntityClaims.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToSetAccountTypeToSLRY.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroInvalido());
	}

	@Override
	protected void postAndValidateEnrollmentsWithoutIssuerAndAccountTypeAsCacc() {
		callAndStopOnFailure(CreateEnrollmentsRequestBodyToRequestEntityClaims.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroNaoInformado());
	}

	@Override
	protected void postAndValidateEnrollmentsWithoutAccountType() {
		callAndStopOnFailure(CreateEnrollmentsRequestBodyToRequestEntityClaims.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasParametroNaoInformado());
	}
}
