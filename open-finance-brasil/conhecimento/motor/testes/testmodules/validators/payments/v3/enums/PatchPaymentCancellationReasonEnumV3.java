package net.openid.conformance.openbanking_brasil.testmodules.validators.payments.v3.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum PatchPaymentCancellationReasonEnumV3 {

	CANCELADO_PENDENCIA, CANCELADO_AGENDAMENTO, CANCELADO_MULTIPLAS_ALCADAS;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
