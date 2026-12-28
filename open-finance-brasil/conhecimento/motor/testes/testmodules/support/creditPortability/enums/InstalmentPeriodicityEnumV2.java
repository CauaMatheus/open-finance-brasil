package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum InstalmentPeriodicityEnumV2 {

	SEM_PERIODICIDADE_REGULAR,
	DIARIO,
	SEMANAL,
	QUINZENAL,
	MENSAL,
	BIMESTRAL,
	TRIMESTRAL,
	SEMESTRAL,
	ANUAL;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
