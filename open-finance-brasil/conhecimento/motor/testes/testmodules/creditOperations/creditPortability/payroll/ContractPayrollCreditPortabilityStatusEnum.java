package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum ContractPayrollCreditPortabilityStatusEnum {
	RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, AWAITING_CONTRACT_DISCHARGE, PORTABILITY_COMPLETED, REJECTED, CANCELLED, PAYMENT_ISSUE;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
