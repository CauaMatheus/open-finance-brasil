package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.client.EnsureContentTypeApplicationJwt;
import net.openid.conformance.condition.client.ExtractSignedJwtFromResourceResponse;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseSigningAlg;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseTyp;
import net.openid.conformance.condition.client.ValidateResourceResponseJwtClaims;
import net.openid.conformance.condition.client.ValidateResourceResponseSignature;
import net.openid.conformance.openbanking_brasil.condition.CachedFetchServerKeys;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToPatchConsentPaymentsRequest;

public class CallPatchConsentsV5EmptyResponseSequence extends CallPatchAutomaticPaymentsConsentsEndpointSequence {

	public CallPatchConsentsV5EmptyResponseSequence() {
		String skipMessage = "There is no response body for the v5 202 consent cancellation";
		skip(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class, "The patch payload was already created");
		replace(PrepareToPatchConsentRequest.class, condition(PrepareToPatchConsentPaymentsRequest.class));
		replace(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class,
			condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse.class));
		replace(EnsureConsentResponseCodeWas200.class, condition(EnsureConsentResponseCodeWas202.class));
		skip(EnsureContentTypeApplicationJwt.class, skipMessage);
		skip(ExtractSignedJwtFromResourceResponse.class, skipMessage);
		skip(FAPIBrazilValidateResourceResponseSigningAlg.class, skipMessage);
		skip(FAPIBrazilValidateResourceResponseTyp.class, skipMessage);
		skip(CachedFetchServerKeys.class, skipMessage);
		skip(ValidateResourceResponseSignature.class, skipMessage);
		skip(ValidateResourceResponseJwtClaims.class, skipMessage);
	}
}
