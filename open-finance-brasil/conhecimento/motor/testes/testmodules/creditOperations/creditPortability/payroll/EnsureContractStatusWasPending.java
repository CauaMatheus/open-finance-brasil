package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.AbstractEnsureContractStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;

import java.util.List;

public class EnsureContractStatusWasPending extends AbstractEnsureContractStatusWas {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(ContractCreditPortabilityStatusEnum.PENDING.toString());
	}
}
