package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.AbstractEnsureContractStatusWas;

import java.util.List;

public class EnsureContractStatusWasAwaitingContractDischarge extends AbstractEnsureContractStatusWas {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(ContractPayrollCreditPortabilityStatusEnum.AWAITING_CONTRACT_DISCHARGE.toString());
	}
}
