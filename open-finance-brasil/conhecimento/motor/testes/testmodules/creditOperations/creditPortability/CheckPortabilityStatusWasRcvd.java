package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.List;

public class CheckPortabilityStatusWasRcvd extends AbstractCheckPortabilityStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			ContractCreditPortabilityStatusEnum.RECEIVED.toString());
	}
}
