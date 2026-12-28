package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureAvailableAmountDecreasedByOne;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.ExtractAvailableAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.AvailableAmountUpdatePollingTimeout;
import net.openid.conformance.openbanking_brasil.testmodules.v2.GenerateRefreshAccessTokenSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.variant.ClientAuthType;

public abstract class AbstractFvpOptimisedJourneyEnrollmentsBalancesTestModule extends AbstractFvpOptimisedJourneyEnrollmentsPaymentTestModule {

	@Override
	protected void requestAuthorizationCode() {
		super.requestAuthorizationCode();
		saveAuthorizationCode();
	}

	@Override
	protected void preparePaymentConsentRequest() {
		env.putString("consent_id", env.getString("data_consent_id"));
	}

	@Override
	protected void executeTestSteps() {
		super.executeTestSteps();
		makeRefreshTokenCall();

		// Fetch accounts + initial balance under the refresh-token-derived access_token —
		// must happen after the enrollment is AUTHORISED and the consent is AUTHORISED,
		// and before the payment consent is created.
		userAuthorisationCodeAccessToken();
		JsonObject savedOldToken = env.getObject("old_access_token");
		env.removeObject("old_access_token");
		performResourcesApiV3Polling();
		makeRefreshTokenCall();
		env.putObject("refresh_token_access_token", env.getObject("access_token"));
		callAndStopOnFailure(GetAccountsV2Endpoint.class);
		fetchAccountsAndSelectAccount();
		fetchAccountBalance("Fetch initial account balance");
		callAndStopOnFailure(ExtractAvailableAmount.class);
		if (savedOldToken != null) {
			env.putObject("old_access_token", savedOldToken);
		}

		// Save accounts URL before payment flow overwrites it
		String accountsUrl = OIDFJSON.getString(env.getElementFromObject("config", "resource.resourceUrl"));

		executePaymentFlow();

		// Restore accounts URL for balance check
		JsonObject resource = env.getObject("config").getAsJsonObject("resource");
		resource.addProperty("resourceUrl", accountsUrl);

		// Poll balance until decreased by 1.00 BRL — remove old_access_token to prevent
		// forceGetCallToUseClientCredentialsToken() from intercepting GET calls
		userAuthorisationCodeAccessToken();
		savedOldToken = env.getObject("old_access_token");
		env.removeObject("old_access_token");
		pollBalanceUntilDecreased();
		fetchOverdraftLimits();
		if (savedOldToken != null) {
			env.putObject("old_access_token", savedOldToken);
		}

		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		patchEnrollment();
	}

	protected void pollBalanceUntilDecreased() {
		eventLog.startBlock("POLL GET accounts/{accountId}/balances for up to 10 minutes while the available amount is updated");
		repeatSequence(this::getPollingBalanceWithValidationSequence)
			.untilTrue("available_amount_update_check")
			.trailingPause(30)
			.times(21)
			.refreshSequence(() -> new GenerateRefreshAccessTokenSteps(getVariant(ClientAuthType.class)), 5)
			.onTimeout(sequenceOf(
				condition(AvailableAmountUpdatePollingTimeout.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();
	}

	protected ConditionSequence getPollingBalanceWithValidationSequence() {
		return getAccountBalanceSequence()
			.then(condition(EnsureAvailableAmountDecreasedByOne.class));
	}

	@Override
	protected boolean shouldCallRefreshToken() {
		return false;
	}

	@Override
	protected void postConsentAuthorise() {
		env.putObject("access_token", env.getObject("refresh_token_access_token"));
		super.postConsentAuthorise();
	}

}
