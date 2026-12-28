package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1",
	displayName = "credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1",
	summary = """
		Ensure that a contract with status equal to "DISPONIVEL" is available.

		- Call GET /credit-operations/{contractId}/portability-eligibility endpoint
		- Expect 200 - Validate the response and ensure the data.portability.status equals "DISPONIVEL" and data.portability.isEligible equals 'TRUE'
		- Call DELETE /consents/{consentId} endpoint
		- Expect 204 - Validate the response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"resource.consentUrl",
		"resource.consentId",
		"client.client_id",
		"client.jwks",
		"client.org_jwks",
		"server.discoveryUrl"
	}
)
public class CreditPortabilityWithWarrantyApiAcceptedSettlement3Of3TestModuleV1n1 extends AbstractCreditPortabilityApiAcceptedSettlement3Of3TestModuleV1n1 {

}
