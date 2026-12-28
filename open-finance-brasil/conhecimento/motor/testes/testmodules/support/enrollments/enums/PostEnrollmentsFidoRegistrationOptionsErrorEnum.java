package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum PostEnrollmentsFidoRegistrationOptionsErrorEnum {
    RP_INVALIDA, STATUS_VINCULO_INVALIDO, MAXIMO_CHALLENGES_ATINGIDO;

    public static Set<String> toSet(){
        return Stream.of(values())
            .map(Enum::name)
            .collect(Collectors.toSet());
    }
}
