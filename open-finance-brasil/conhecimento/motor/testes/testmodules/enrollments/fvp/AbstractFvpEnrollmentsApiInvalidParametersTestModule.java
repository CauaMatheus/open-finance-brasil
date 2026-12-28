package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.ValidateOrganizationJWKsPrivatePart;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrXConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CopyClientJwksToClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.PreparePermissionsForEnrollmentsTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.RemoveEnrollmentsUrlFromResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequestWithInvalidPrivateKey;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.InsertBrazilEnrollmentProdValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.InsertBrazilEnrollmentWithDebtorAccountProdValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddInvalidPermissionsAndAddAccountTypeField;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasContaInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasPermissoesInvalidas;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas400;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractFvpEnrollmentsApiInvalidParametersTestModule extends AbstractFvpDcrXConsentsTestModule {

	protected abstract Class<? extends AbstractGetXFromAuthServer> getEnrollmentEndpoint();
	protected abstract Class<? extends Condition> postEnrollmentsValidator();

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return null;
	}

	@Override
	protected Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest() {
		return null;
	}

	@Override
	protected void prepareToRunTests() {
		eventLog.startBlock("Configuring dummy data");
		configureDummyData();
		eventLog.endBlock();
	}

	@Override
	protected void checkConsentURL() {
		eventLog.startBlock("Validating Authorisation Server has supported Endpoint consentURL");
		callAndStopOnFailure(RemoveEnrollmentsUrlFromResource.class);
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		callAndContinueOnFailure(getEnrollmentEndpoint(), Condition.ConditionResult.INFO);
		String enrollmentUrl = env.getString("config", "resource.enrollmentsUrl");
		if (Strings.isNullOrEmpty(enrollmentUrl)) {
			fireTestSkipped("Skipping test as a enrollmentsUrl was not found on participants server.");
		}
		eventLog.endBlock();
	}

	@Override
	protected void insertConsentProdValues() {
		callAndStopOnFailure(PreparePermissionsForEnrollmentsTest.class);
		callAndStopOnFailure(InsertBrazilEnrollmentProdValues.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	protected void runTests() {
		eventLog.startBlock("Call POST enrollments - Don't send an x-fapi-interaction-id - Expects 400");
		postAndValidateEnrollmentsWithoutInteractionId();
		eventLog.endBlock();

		eventLog.startBlock("Call POST enrollments - Sign the message with an incorrect private key - Expects 400");
		postAndValidateEnrollmentsSignedWithInvalidKey();
		eventLog.endBlock();

		eventLog.startBlock("Call POST enrollments - Send payload without the issuer field and accountType as CACC - Expects 422");
		postAndValidateEnrollmentsWithoutIssuerAndAccountTypeAsCacc();
		eventLog.endBlock();

		eventLog.startBlock("Call POST enrollments - Send payload without the debtorAccount.accountType field - Expects 422");
		postAndValidateEnrollmentsWithoutAccountType();
		eventLog.endBlock();

		eventLog.startBlock("Call POST enrollments - Send payload with an invalid permission value - Expects 422");
		postAndValidateEnrollmentsWithInvalidPermission();
		eventLog.endBlock();
	}

	protected void postAndValidateEnrollmentsWithoutInteractionId() {
		call(createPostEnrollmentsSteps()
			.skip(CreateRandomFAPIInteractionId.class, "FAPI interaction ID will not be created")
			.skip(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI interaction ID will not be created")
		);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas400.class, Condition.ConditionResult.FAILURE);
	}

	protected void postAndValidateEnrollmentsSignedWithInvalidKey() {
		call(createPostEnrollmentsSteps()
			.replace(SignEnrollmentsRequest.class, condition(SignEnrollmentsRequestWithInvalidPrivateKey.class))
		);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas400.class, Condition.ConditionResult.FAILURE);
	}

	protected void postAndValidateEnrollmentsWithoutIssuerAndAccountTypeAsCacc() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveIssuerFieldAndSetAccountToCACC.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasContaInvalida());
	}

	protected void postAndValidateEnrollmentsWithoutAccountType() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToRemoveDebtorAccountAccountTypeField.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasContaInvalida());
	}

	protected void postAndValidateEnrollmentsWithInvalidPermission() {
		callAndStopOnFailure(InsertBrazilEnrollmentWithDebtorAccountProdValues.class);
		call(createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToAddInvalidPermissionsAndAddAccountTypeField.class))
		);
		validate422Response(new EnsureErrorResponseCodeFieldWasPermissoesInvalidas());
	}

	protected ConditionSequence createPostEnrollmentsSteps() {
		return new PostEnrollmentsSteps(addTokenEndpointClientAuthentication, true)
			.insertBefore(ValidateOrganizationJWKsPrivatePart.class, condition(CopyClientJwksToClient.class));
	}

	protected void validate422Response(AbstractEnsureErrorResponseCodeFieldWas errorResponseCodeFieldWas) {
		callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(postEnrollmentsValidator(), Condition.ConditionResult.FAILURE);
		env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
		callAndContinueOnFailure(errorResponseCodeFieldWas.getClass(), Condition.ConditionResult.FAILURE);
		env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
	}
}
