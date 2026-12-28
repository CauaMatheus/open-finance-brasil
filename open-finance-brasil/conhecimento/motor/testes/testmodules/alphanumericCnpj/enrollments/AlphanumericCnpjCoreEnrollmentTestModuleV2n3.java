package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.CheckEnrollmentNameConsistency;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "enrollments_api_core-enrollment_alphanumeric_cnpj_test-module_v2-3",
	displayName = "enrollments_api_core-enrollment_alphanumeric_cnpj_test-module_v2-3",
	summary = """
		Ensure that the device enrollment can be executed successfully. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03).

		- Obtain SSA from directory, check software_origin_uris field, extract first URI from array
		- Call POST enrollments sending enrollmentName as "Vinculo JSR" - Expect 201, validate status is AWAITING_RISK_SIGNALS
		- Call POST Risk Signals with appropriate signals - Expect 204
		- Call GET enrollments - Expect 200, validate status is AWAITING_ACCOUNT_HOLDER_VALIDATION, verify businessEntity.document.identification contains letters and numbers
		- Redirect user to authorize the enrollment
		- Call GET enrollments - Expect 200, validate status is AWAITING_ENROLLMENT
		- Call POST fido-registration-options - Expect 201, extract challenge
		- Create FIDO credentials and attestationObject
		- Call POST fido-registration sending attestationObject with origin from SSA in clientDataJSON.origin - Expect 204
		- Call GET enrollments - Expect 200, validate status is AUTHORISED and enrollmentName is "Vinculo JSR"
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"resource.consentUrl",
	"consent.productType"
})
public class AlphanumericCnpjCoreEnrollmentTestModuleV2n3 extends AbstractAlphanumericCnpjCoreEnrollmentTestModule {

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR.class));
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndStopOnFailure(CheckEnrollmentNameConsistency.class);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
	}

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return PostEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return GetEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetEnrollmentsV2Endpoint.class));
	}
}