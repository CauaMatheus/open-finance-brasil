package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckContractHasWarranty;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1",
	displayName = "credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1",
	summary = """
		Ensure that a portability request successfully reaches status "RECEIVED" and store the information necessary for the verification test.

		- This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO with warranty contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.
		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET /resources endpoint
		- Expect a 200 or 202 - Validate Response
		  - If 202 is returned:
		    - Start polling up to 5 minutes until 200 status is returned
		    - Expect 200 - Validate Response
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that have a warranty.
		- Expect 200 - Validate the response and make sure there's at least one contract with a warranty
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'.
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response according to the specification and ensure data.status equals "RECEIVED"
		- Schedule credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day) at 10:10 A.M. BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used and countIteration[1] = 0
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
@ScheduleTestModule(targetTestModule = CreditPortabilityWithWarrantyApiAcceptedSettlement2Of3TestModuleV1n1.class, scheduleGroup = EnumScheduleGroup.CREDIT_PORTABILITY_WITH_WARRANTY_API_ACCEPTED_SETTLEMENT)
public class CreditPortabilityWithWarrantyApiAcceptedSettlement1Of3TestModuleV1n1 extends AbstractCreditPortabilityApiAcceptedSettlement1Of3TestModuleV1n1 {

	@Override
	protected Class<? extends Condition> validateContractWarranty() {
		return CheckContractHasWarranty.class;
	}
}
