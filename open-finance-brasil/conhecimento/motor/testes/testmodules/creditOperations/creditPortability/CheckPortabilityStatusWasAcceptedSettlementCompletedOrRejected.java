package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.List;

public class CheckPortabilityStatusWasAcceptedSettlementCompletedOrRejected extends AbstractCheckPortabilityStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_COMPLETED.toString(),
			ContractCreditPortabilityStatusEnum.REJECTED.toString()
		);
	}
}
