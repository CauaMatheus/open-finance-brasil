package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityAccountData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityCancelEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractInstallmentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForLoansRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountEqualToCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas401or403;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractCreditPortabilityInvalidTokenTestModule extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void requestProtectedResource() {
		if (isPayrollCreditPortability()) {
			env.putString("proposingCompanyCnpj", "98765432109876");
		}
		saveAuthorizationCode();
		checkConsentAuthorisedStatus();
		callAndStopOnFailure(PrepareUrlForLoansRoot.class);
		callGetLoansSetProductSubTypeAndValidateResponse();
		eventLog.endBlock();

		if (requiresWarrantyCheck()) {
			getAndValidateWarranties();
		}

		JsonObject wrapper = env.getObject("contractIds");
		JsonArray contractIds = wrapper.getAsJsonArray("contractIds");
		env.putString("contractId", OIDFJSON.getString(contractIds.get(0)));

		createClientCredentialsToken();

		callGetCreditPortabilityEndpoint("Calling GET /credit-operations/{contractId}/portability-eligibility using a token with client_credentials grant",
			SetProtectedResourceUrlToCreditPortabilityEligibility.class,
			EnsureResourceResponseCodeWas401or403.class
		);

		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(LoadOldAccessToken.class);
		callAndStopOnFailure(SaveAccessToken.class);
		env.unmapKey("old_access_token");

		defineExpectedEligibilityValues();
		searchForEligibleContractAndSave();

		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractInstallmentsResource.class);
		preCallProtectedResource("GET Loans Contracts/{contractId}/scheduled-instalments");
		eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId}/scheduled-instalments response");
		call(validateGetLoansContract());
		eventLog.endBlock();
		executePaymentFlowAndExtractContractOutstandingBalance();
		createClientCredentialsToken();

		callPostPatchCreditPortabilityEndpoint("Calling POST /portabilities using a token with client_credentials grant",
			true, SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint.class, getPortabilityRequestPreparer(),
			true, EnsureResourceResponseCodeWas401or403.class
		);

		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(LoadOldAccessToken.class);
		callAndStopOnFailure(SaveAccessToken.class);
		env.unmapKey("old_access_token");

		performPortabilityRequestFlow(getPortabilityRequestTitle(), true);

		callGetCreditPortabilityEndpoint("Calling GET /portabilities/{portabilityId} endpoint using a token with authorization_code grant",
			SetProtectedResourceUrlToCreditPortabilityStatus.class,
			EnsureResourceResponseCodeWas401or403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling PATCH /portabilities/{portabilityId}/cancel endpoint using a token with authorization_code grant",
			false, SetProtectedResourceUrlToCreditPortabilityCancelEndpoint.class, PreparePortabilityCancellationWithReason.class,
			true, EnsureResourceResponseCodeWas401or403.class
		);

		callGetCreditPortabilityEndpoint("Calling GET portabilities/{portabilityId}/account-data endpoint using a token with authorization_code grant",
			SetProtectedResourceUrlToCreditPortabilityAccountData.class,
			EnsureResourceResponseCodeWas401or403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling POST /portabilities/{portabilityId}/payment using a token with authorization_code grant",
			true, SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint.class, PreparePortabilityPaymentRequestWithAmountEqualToCTB.class,
			false, EnsureResourceResponseCodeWas401or403.class
		);
	}
}
