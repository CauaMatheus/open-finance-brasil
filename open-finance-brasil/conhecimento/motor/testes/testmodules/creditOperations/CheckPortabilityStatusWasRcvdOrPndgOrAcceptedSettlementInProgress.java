package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.List;

public class CheckPortabilityStatusWasRcvdOrPndgOrAcceptedSettlementInProgress extends AbstractCheckPortabilityStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			ContractCreditPortabilityStatusEnum.RECEIVED.toString(),
			ContractCreditPortabilityStatusEnum.PENDING.toString(),
			ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_IN_PROGRESS.toString()
		);
	}
}
