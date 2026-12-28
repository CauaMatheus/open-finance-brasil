package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.ContractPayrollCreditPortabilityStatusEnum;

import java.util.List;

public class CheckPortabilityStatusWasPending extends AbstractCheckPortabilityStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			ContractPayrollCreditPortabilityStatusEnum.PENDING.toString()
		);
	}
}
