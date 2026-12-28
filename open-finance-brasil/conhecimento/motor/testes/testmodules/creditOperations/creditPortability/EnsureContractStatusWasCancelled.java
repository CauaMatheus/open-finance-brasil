package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.List;

public class EnsureContractStatusWasCancelled extends AbstractEnsureContractStatusWas {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(ContractCreditPortabilityStatusEnum.CANCELLED.toString());
	}
}
