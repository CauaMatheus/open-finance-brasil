package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum CreatePaymentErrorEnumV2 {
	SALDO_INSUFICIENTE,
	BENEFICIARIO_INCOMPATIVEL,
	VALOR_INCOMPATIVEL,
	VALOR_ACIMA_LIMITE,
	VALOR_INVALIDO,
	COBRANCA_INVALIDA,
	CONSENTIMENTO_INVALIDO,
	JANELA_OPER_INVALIDA,
	PARAMETRO_NAO_INFORMADO,
	PARAMETRO_INVALIDO,
	NAO_INFORMADO,
	PAGAMENTO_DIVERGENTE_CONSENTIMENTO,
	DETALHE_PAGAMENTO_INVALIDO,
	PAGAMENTO_RECUSADO_DETENTORA,
	PAGAMENTO_RECUSADO_SPI,
	ERRO_IDEMPOTENCIA,
	PAGAMENTO_NAO_PERMITE_CANCELAMENTO;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
