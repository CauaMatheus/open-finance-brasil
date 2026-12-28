---
id: "2084667477"
titulo: "Regras de Validação de Qualidade de Dados - EP"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2084667477/Regras+de+Valida+o+de+Qualidade+de+Dados+-+EP"
atualizado: "2026-11-17"
versao_pagina: 7
caminho: "Especificações de Integração > Plataforma de Coleta de Métricas > Especificações por domínio > Especificações por domínio - Estados de Pagamento > Regras de Validação - EP"
historico: false
---

# Regras de Validação de Qualidade de Dados - EP

v 1.0.1

**Objetivo desta página**

Demonstrar funcionalmente as regras de validação de qualidade de campos básicos e additionalInfos realizados na PCM. Estas validações são utilizadas para aberturas de tickets e monitoramento através do dashboard de Monitoramento Operacional.

**Guia de leitura**

1. Nos endpoints, a referência “v*x*” deve ser substituída pela versão da API que está sendo enviada. Por exemplo, para a versão 4 (v4) dos endpoints de pagamento, enviar “open-banking/automatic-payments/**v*****4***/recurring-consents/{recurringConsentId}”.
2. Nos endpoints, a referência % significa que vale para qualquer conteúdo antes ou depois, de acordo com o endpoint em questão. Por exemplo, “%/automatic-payments/v*x*/recurring-consents%” significa que vale para os endpoints “/open-banking/automatic-payments/v2/recurring-consents” e “/open-banking/automatic-payments/v2/recurring-consents/{recurringConsentId}”.

Dica: não existe a opção de exportar as tabelas para Excel, porém pode-se selecionar o conteúdo da página com CTRL+A, copiar e colar no Excel.

# **Pagamentos**

### Estados de Pagamento

| **Campo** | **Regra** |
|---|---|
| cancellationReason | **SE**<br>- paymentStatus = CANC<br>**ENTÃO**<br>- Se o statusReasonCode for nulo, retorna Nulo<br>- Se o statusReasonCode for vazio, retorna Vazio<br>- Se o statusReasonCode não for CANCELADO_AGENDAMENTO, CANCELADO_PENDENCIA ou CANCELADO_MULTIPLAS_ALCADAS, retorna Invalido |
| clientOrgid | - Se o clientOrgId for nulo, retorna Nulo<br>- Se o clientOrgId for vazio, retorna Vazio |
| consentId | - Se o consentId for nulo, retorna Nulo<br>- Se o consentId for vazio, retorna Vazio<br>- Se o REGEX do consentId não for ^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$, retorna Invalido |
| eventDateTime | - Se o eventDateTime for nulo, retorna Nulo<br>- Se o eventDateTime for vazio, retorna Vazio |
| paymentId | - Se o paymentId for nulo, retorna Nulo<br>- Se o paymentId for vazio, retorna Vazio<br>- Se o REGEX do paymentId não for ^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$, retorna Invalido |
| paymentStatus | - Se o paymentStatus for nulo, retorna Nulo<br>- Se o paymentStatus for vazio, retorna Vazio<br>- Se o paymentStatus não for CANC, RJCT, ACSC ou SCHD, retorna Invalido |
| paymentType | - Se o paymentType for nulo, retorna Nulo<br>- Se o paymentType for vazio, retorna Vazio<br>- Se o paymentType não for SWEEPING, IMMEDIATE, SCHEDULED, RECURRENT, AUTOMATIC, WITHDRAW ou CHANGE, retorna Invalido |
| qtd_paymentId | **SE**<br>- paymentType = RECURRENT<br>- **E** quantidade de paymentId diferentes para o mesmo consentId for maior do que 60<br>**ENTÃO**<br>- Retorna Quantidade de paymentId para o consentId maior do que 60 para pagamentos recorrentes |
| rejectionReason | **SE**<br>- paymentStatus = RJCT<br>**ENTÃO**<br>- Se o statusReasonCode for nulo, retorna Nulo<br>- Se o statusReasonCode for vazio, retorna Vazio<br>- Se o statusReasonCode não for AUTENTICACAO_DIVERGENTE, COBRANCA_INVALIDA, CONSENTIMENTO_INVALIDO, CONTA_NAO_PERMITE_PAGAMENTO, CONTAS_ORIGEM_DESTINO_IGUAIS, DETALHE_PAGAMENTO_INVALIDO, DETALHE_TENTATIVA_INVALIDO, FALHA_AGENDAMENTO_PAGAMENTOS, FALHA_INFRAESTRUTURA, FALHA_INFRAESTRUTURA_DETENTORA, FALHA_INFRAESTRUTURA_DICT, FALHA_INFRAESTRUTURA_ICP, FALHA_INFRAESTRUTURA_PSP_RECEBEDOR, FALHA_INFRAESTRUTURA_SPI, FLUXO_NAO_SUPORTADO_PRODUTO, FORA_PRAZO_PERMITIDO, LIMITE_PERIODO_QUANTIDADE_EXCEDIDO, LIMITE_PERIODO_VALOR_EXCEDIDO, LIMITE_TENTATIVAS_EXCEDIDO, LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO, LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO, NAO_INFORMADO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO, PAGAMENTO_RECUSADO_DETENTORA, PAGAMENTO_RECUSADO_SPI, QRCODE_INVALIDO, REJEITADO_USUARIO, SALDO_INSUFICIENTE, TEMPO_EXPIRADO_AUTORIZACAO, TEMPO_EXPIRADO_CONSUMO, TITULARIDADE_INCONSISTENTE, VALOR_ACIMA_LIMITE ou VALOR_INVALIDO, retorna Invalido |
