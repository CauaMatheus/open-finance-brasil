package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.List;

public class EnsureContractStatusWasRejected extends AbstractEnsureContractStatusWas {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(ContractCreditPortabilityStatusEnum.REJECTED.toString());
	}
}
