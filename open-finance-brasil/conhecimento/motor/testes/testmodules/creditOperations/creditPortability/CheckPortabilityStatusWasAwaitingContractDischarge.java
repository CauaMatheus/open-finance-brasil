package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.ContractPayrollCreditPortabilityStatusEnum;

import java.util.List;

public class CheckPortabilityStatusWasAwaitingContractDischarge extends AbstractCheckPortabilityStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			ContractPayrollCreditPortabilityStatusEnum.AWAITING_CONTRACT_DISCHARGE.toString()
		);
	}
}
