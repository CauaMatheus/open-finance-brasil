package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1;

import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1",
	displayName = "credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1",
	summary = """
		Ensure that a portability request successfully reaches status "ACCEPTED_SETTLEMENT_IN_PROGRESS".

		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response according to the specification and check data.status equals one of PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS
		- **IF data.status equals PENDING:**
		  - check countIteration[1] less than 2
		  - schedule credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day), saving the consentID, contractID, portabilityID, clientId, refresh_token used, and countIteration[1] + 1
		- **IF data.status equals ACCEPTED_SETTLEMENT_IN_PROGRESS:**
		  - check countIteration[1] less than 3
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
		- Expect 200 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
		- Schedule credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1 for this Auth Server ID, for D+1 at 00:01 A.M BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used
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
@ScheduleTestModule(targetTestModule = CreditPortabilityWithWarrantyApiAcceptedSettlement3Of3TestModuleV1n1.class, scheduleGroup = EnumScheduleGroup.CREDIT_PORTABILITY_WITH_WARRANTY_API_ACCEPTED_SETTLEMENT, maxSelfSchedules = 2, selfScheduleDescription = "aguardando status PENDING passar para ACCEPTED_SETTLEMENT_IN_PROGRESS")
public class CreditPortabilityWithWarrantyApiAcceptedSettlement2Of3TestModuleV1n1 extends AbstractCreditPortabilityApiAcceptedSettlement2Of3TestModuleV1n1 {

}
