package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum ContractCreditPortabilityStatusEnum {
	RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, PORTABILITY_COMPLETED, REJECTED, CANCELLED, PAYMENT_ISSUE;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}


