package net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum PaymentConsentStatusEnum {
	AWAITING_AUTHORISATION, AUTHORISED, REJECTED, CONSUMED, PARTIALLY_ACCEPTED;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
