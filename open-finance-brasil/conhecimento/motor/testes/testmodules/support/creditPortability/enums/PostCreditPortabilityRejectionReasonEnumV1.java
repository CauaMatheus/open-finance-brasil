package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum PostCreditPortabilityRejectionReasonEnumV1 {

	RETENCAO_DO_CLIENTE,
	CANCELADO_PELO_CLIENTE,
	SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE,
	POLITICA_DE_CREDITO,
	CONTRATO_JA_LIQUIDADO,
	DIVERGENCIA_DE_PAGAMENTO_EFETUADO,
	DECURSO_DO_PRAZO_PARA_PAGAMENTO,
	PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO,
	PORTABILIDADE_EM_ANDAMENTO,
	CLIENTE_COM_ACAO_JUDICIAL,
	MODALIDADE_DA_OPERACAO_INCOMPATIVEL,
	OUTROS;

	public static Set<String> toSet(){
		return Stream.of(values())
			.map(Enum::name)
			.collect(Collectors.toSet());
	}
}
