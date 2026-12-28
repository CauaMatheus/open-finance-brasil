package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.RememberOriginalScopes;
import net.openid.conformance.openbanking_brasil.testmodules.ResetScopesToConfigured;

public abstract class AbstractCreditPortabilityInvalidConsentTestModule extends AbstractCreditPortabilityCorePathTestModule {

	private boolean isFirstConsent = true;
	private boolean preFetched = false;
	private boolean preFetchResources = false;

	protected abstract void prepareIncorrectPermissions();

	protected abstract void requestResourcesWithIncorrectPermissions();

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(RememberOriginalScopes.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void performPreAuthorizationSteps() {
		if (!isFirstConsent) {
			cleanup();
		} else {
			isFirstConsent = false;
		}
		super.performPreAuthorizationSteps();
	}

	@Override
	protected void requestProtectedResource() {
		if(!preFetchResources) {
			preFetchResources = true;
			super.requestProtectedResource();
			callAndStopOnFailure(ResetScopesToConfigured.class);
			prepareIncorrectPermissions();
			performAuthorizationFlow();
			eventLog.endBlock();
		}
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if(!preFetched) {
			preFetched = true;
			return;
		}
		requestResourcesWithIncorrectPermissions();

		fireTestFinished();
	}
}
