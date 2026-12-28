# automatic-payments 2.2.1: campos e códigos

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte: `conhecimento/specs/automatic-payments-2.2.1.md` (YAML: `conhecimento/openapi/automatic-payments/2.2.1.yaml`).

## Consentimento

| Campo | Regra |
|---|---|
| `creditors[]` | Ver SKILL.md; `name` até 120 |
| `expirationDateTime` | Opcional; ausente é indeterminado. Pix Automático: 23:59:59 UTC |
| `additionalInformation` | Até 140 |
| `debtorAccount` | Na consulta, obrigatório a partir de `AUTHORISED` |
| `approvalDueDate` | Prazo das alçadas |
| `journey` | `isLinked`, `linkId`: Jornada Otimizada (skill ofb-jsr) |

### recurringConfiguration.automatic

| Campo | Regra |
|---|---|
| `contractId` | Obrigatório, até 35 |
| `fixedAmount` ou `maximumVariableAmount` | Exclusivos |
| `minimumVariableAmount` | Não enviar com `fixedAmount` |
| `interval` | `SEMANAL`, `MENSAL`, `ANUAL`, `SEMESTRAL`, `TRIMESTRAL` |
| `contractDebtor` | Devedor do contrato; pode ser diferente do pagador |
| `firstPayment` | Pagamento inicial: `type`, `date`, `currency`, `amount`, `remittanceInformation`, `creditorAccount` |
| `isRetryAccepted` | Obrigatório; aceita tentativas extradia |
| `referenceStartDate` | Obrigatório; horário de Brasília; base dos ciclos |
| `useOverdraftLimit` | Devolvido pela detentora |

### recurringConfiguration.sweeping

`totalAllowedAmount`, `transactionLimit`, `periodicLimits` (`day`, `week`, `month`, `year`, cada um com `quantityLimit` e `transactionLimit`), `startDateTime`, `useOverdraftLimit`.

## Pagamento

| Campo | Regra |
|---|---|
| `localInstrument` | `MANU`, `DICT`, `INIC`, `AUTO`. Pix Automático: `MANU` se `paymentReference` = `zero`; senão, `AUTO` |
| `proxy` | Obrigatório em `DICT` e `INIC`; não enviar em `MANU` |
| `transactionIdentification` | Só `INIC`, até 25 |
| `creditorAccount` | Com `paymentReference` = `zero`, igual ao de `firstPayment` |
| `paymentReference` | `zero` ou `R/<início>/<duração>`; durações `P1W`, `P1M`, `P3M`, `P6M`, `P1Y` |
| `authorisationFlow`, `recurringConsentId` | `recurringConsentId` é obrigatório se `FIDO_FLOW` |
| `riskSignals` | Obrigatório em sweeping. `manual`: usuário presente. `automatic`: `lastLoginDateTime`; e `pixKeyRegistrationDateTime` se `DICT` ou `INIC` |

Retry: o corpo leva só `data.endToEndId` e `data.date`.

## 422 por endpoint

| Endpoint | Códigos |
|---|---|
| POST `/recurring-consents` | `DATA_PAGAMENTO_INVALIDA`, `DETALHE_PAGAMENTO_INVALIDO`, `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `ERRO_IDEMPOTENCIA`, `NAO_INFORMADO`, `FUNCIONALIDADE_NAO_HABILITADA` |
| PATCH `/recurring-consents/{recurringConsentId}` | `CONSENTIMENTO_NAO_PERMITE_CANCELAMENTO`, `CAMPO_NAO_PERMITIDO`, `PERMISSAO_INSUFICIENTE`, `DETALHE_EDICAO_INVALIDO`, `FALTAM_SINAIS_OBRIGATORIOS_PLATAFORMA`, `PARAMETRO_INVALIDO`, `PARAMETRO_NAO_INFORMADO` |
| POST `/pix/recurring-payments` | `SALDO_INSUFICIENTE`, `VALOR_ACIMA_LIMITE`, `VALOR_INVALIDO`, `LIMITE_PERIODO_VALOR_EXCEDIDO`, `LIMITE_PERIODO_QUANTIDADE_EXCEDIDO`, `CONSENTIMENTO_INVALIDO`, `CONSENTIMENTO_PENDENTE_AUTORIZACAO`, `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `NAO_INFORMADO`, `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`, `DETALHE_PAGAMENTO_INVALIDO`, `PAGAMENTO_RECUSADO_DETENTORA`, `PAGAMENTO_RECUSADO_SPI`, `ERRO_IDEMPOTENCIA`, `LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO`, `LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO`, `FORA_PRAZO_PERMITIDO` |
| POST `.../retry` | `ERRO_IDEMPOTENCIA`, `CONSENTIMENTO_INVALIDO`, `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `PAGAMENTO_RECUSADO_DETENTORA`, `LIMITE_TENTATIVAS_EXCEDIDO`, `FORA_PRAZO_PERMITIDO`, `FALHA_INFRAESTRUTURA_DETENTORA`, `DETALHE_TENTATIVA_INVALIDO`, `NAO_PERMITIDO` |
| PATCH `/pix/recurring-payments/{recurringPaymentId}` | `PAGAMENTO_NAO_PERMITE_CANCELAMENTO`, `CANCELAMENTO_FORA_PERIODO_PERMITIDO`, `PARAMETRO_INVALIDO`, `PARAMETRO_NAO_INFORMADO` |

O enum do PATCH de consentimento não traz `ERRO_IDEMPOTENCIA`.

## Motivos do consentimento

| Tipo | Códigos |
|---|---|
| Rejeição | `NAO_INFORMADO`, `FALHA_INFRAESTRUTURA`, `TEMPO_EXPIRADO_AUTORIZACAO`, `REJEITADO_USUARIO`, `CONTAS_ORIGEM_DESTINO_IGUAIS`, `CONTA_NAO_PERMITE_PAGAMENTO`, `AUTENTICACAO_DIVERGENTE`, `FLUXO_NAO_SUPORTADO_PRODUTO` |
| Revogação | `NAO_INFORMADO`, `REVOGADO_USUARIO`, `REVOGADO_RECEBEDOR` (não se aplica a TI) |

## rejectionReason do pagamento

`SALDO_INSUFICIENTE`, `VALOR_ACIMA_LIMITE`, `VALOR_INVALIDO`, `NAO_INFORMADO`, `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`, `PAGAMENTO_RECUSADO_DETENTORA`, `PAGAMENTO_RECUSADO_SPI`, `CONSENTIMENTO_INVALIDO`, `FALHA_INFRAESTRUTURA_SPI`, `FALHA_INFRAESTRUTURA_ICP`, `FALHA_INFRAESTRUTURA_PSP_RECEBEDOR`, `FALHA_INFRAESTRUTURA_DETENTORA`, `LIMITE_PERIODO_VALOR_EXCEDIDO`, `LIMITE_PERIODO_QUANTIDADE_EXCEDIDO`, `TITULARIDADE_INCONSISTENTE`, `LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO`, `LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO`, `LIMITE_TENTATIVAS_EXCEDIDO`, `FORA_PRAZO_PERMITIDO`, `DETALHE_TENTATIVA_INVALIDO`, `DETALHE_PAGAMENTO_INVALIDO`.

`cancellation.reason`: `CANCELADO_PENDENCIA`, `CANCELADO_AGENDAMENTO`.
