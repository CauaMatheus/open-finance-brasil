package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum ContractCreditPortabilityEligibilityStatusEnum {
	DISPONIVEL, EM_ANDAMENTO;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
