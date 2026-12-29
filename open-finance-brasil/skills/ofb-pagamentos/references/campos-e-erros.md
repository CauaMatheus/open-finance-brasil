# payments 5.0.0: campos, 422 e rejectionReason

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte de tudo, salvo indicação: `conhecimento/specs/payments-5.0.0.md` (YAML: `conhecimento/openapi/payments/5.0.0.yaml`).

## Headers

| Header | Regra |
|---|---|
| `x-fapi-interaction-id` | Obrigatório. Ausente: 400, com um valor gerado pela detentora. Inválido: 400 ou 422 `PARAMETRO_INVALIDO` |
| `x-idempotency-key` | Obrigatório em POST e PATCH; até 40 caracteres |

## Consentimento (POST /consents)

| Campo | Regra |
|---|---|
| `loggedUser` | Usuário logado na iniciadora |
| `businessEntity` | Obrigatório se o pagador for PJ |
| `creditor` | `personType` `PESSOA_NATURAL` ou `PESSOA_JURIDICA`; `cpfCnpj`; `name` até 150. CNPJ alfanumérico: `^[0-9A-Z]{12}[0-9]{2}$` |
| `payment.type` | `PIX` |
| `payment.purpose` | `IMMEDIATE`, `SINGLE_SCHEDULED`, `RECURRENT_SCHEDULED`, `WITHDRAW`, `CHANGE`; obrigatório para `PIX` |
| `payment.date` | Imediato; exclui `schedule` |
| `payment.currency`, `payment.amount` | `BRL`; `^((\d{1,16}\.\d{2}))$` |
| `payment.ibgeTownCode` | 7 dígitos; obrigatório para QR Code com vencimento |
| `debtorAccount` | Opcional na requisição. Na consulta, obrigatório em `AUTHORISED` e `CONSUMED`; em `REJECTED`, condicional: obrigatório nos casos em que o usuário selecionou a conta |

### schedule

| Tipo | Campos | Limites |
|---|---|---|
| `single` | `date` | De D+1 a 2 anos |
| `daily` | `startDate`, `quantity` | 2 a 60 |
| `weekly` | `dayOfWeek` (`SEGUNDA_FEIRA` ... `DOMINGO`), `startDate`, `quantity` | 2 a 60 |
| `monthly` | `dayOfMonth` (1 a 31), `startDate`, `quantity` | 2 a 24 |
| `custom` | `dates` | 2 a 60, sem repetição (`PARAMETRO_INVALIDO`) |

- `additionalInformation` (até 255) é obrigatório e fica na raiz de `schedule`.
- Mais de 60 pagamentos ou 2 anos: 422 `PARAMETRO_INVALIDO`, "Quantidade permitida de pagamentos excedida".
- Data inexistente: 422 `PARAMETRO_INVALIDO`, "Data de liquidação inválida".

### details

| Campo | Regra |
|---|---|
| `localInstrument` | `MANU`, `DICT`, `QRDN`, `QRES`, `INIC`, `APES`, `APDN` (os dois últimos são NFC) |
| `proxy` | Até 77. `MANU`: não deve ser preenchido. `INIC`, `DICT`, `APDN`, `APES`, `QRDN`, `QRES`: deve ser sempre preenchido com a chave Pix. A validação no DICT pela detentora é opcional em `INIC` |
| `qrCode` | Até 512. Obrigatório em `QRDN`, `APDN`, `QRES`, `APES` |
| `payloadJWS` | Até 16384. Obrigatório em `QRDN` e `APDN` |
| `creditorAccount` | `ispb` (8), `issuer` (obrigatório em `CACC` e `SVGS`), `number`, `accountType` (`CACC`, `SVGS`, `TRAN`) |

### expirationDateTime

| Status | Valor |
|---|---|
| `AWAITING_AUTHORISATION` | `creationDateTime` + 5 minutos |
| `AUTHORISED` | `statusUpdateDateTime` + 60 minutos |
| `PARTIALLY_ACCEPTED` | Conforme política da instituição |

## Pagamento (POST /pix/payments)

| Campo | Regra |
|---|---|
| `data` | Array: um item por pagamento |
| `endToEndId` | 32 caracteres, `ExxxxxxxxyyyyMMddHHmmkkkkkkkkkkk`, UTC, tolerância de 12 horas |
| `cnpjInitiator` | Obrigatório |
| `transactionIdentification` | `MANU` e `DICT`: não preencher. `INIC`: obrigatório, até 25. `QRES` e `APES`: condicional, até 25. `QRDN` e `APDN`: obrigatório, 26 a 35 |
| `authorisationFlow` | `HYBRID_FLOW`, `CIBA_FLOW`, `FIDO_FLOW`; ausente equivale a `HYBRID_FLOW`; obrigatório para CIBA e FIDO |
| `consentId` | Obrigatório se `FIDO_FLOW` |
| `remittanceInformation` | Até 140 |

## Segurança (todos os endpoints)

| HTTP | Código | Causa |
|---|---|---|
| 401 | `INVALID_CLIENT` | Certificado |
| 401 | `UNAUTHORIZED` | Token |
| 400 | `BAD_SIGNATURE` | Assinatura |
| 403 | `INVALID_CLIENT` | Claims `aud`, `iss`, `iat`, `jti`, ou reuso de `jti` |

## 422 por endpoint

| Endpoint | Códigos |
|---|---|
| POST `/consents` | `FORMA_PAGAMENTO_INVALIDA`, `DATA_PAGAMENTO_INVALIDA`, `DETALHE_PAGAMENTO_INVALIDO`, `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `ERRO_IDEMPOTENCIA`, `NAO_INFORMADO`, `PROPOSITO_INVALIDO` |
| POST `/pix/payments` | `SALDO_INSUFICIENTE`, `VALOR_ACIMA_LIMITE`, `VALOR_INVALIDO`, `COBRANCA_INVALIDA`, `CONSENTIMENTO_INVALIDO`, `CONSENTIMENTO_PENDENTE_AUTORIZACAO`, `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `NAO_INFORMADO`, `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`, `DETALHE_PAGAMENTO_INVALIDO`, `PAGAMENTO_RECUSADO_DETENTORA`, `PAGAMENTO_RECUSADO_SPI`, `ERRO_IDEMPOTENCIA`, `CONTA_NAO_PERMITE_PAGAMENTO`, `QRCODE_INVALIDO` |
| PATCH (ambos) | `PAGAMENTO_NAO_PERMITE_CANCELAMENTO`, `ERRO_IDEMPOTENCIA` |

## rejectionReason do consentimento

`AUTENTICACAO_DIVERGENTE`, `VALOR_INVALIDO`, `NAO_INFORMADO`, `FALHA_INFRAESTRUTURA`, `TEMPO_EXPIRADO_AUTORIZACAO`, `TEMPO_EXPIRADO_CONSUMO`, `REJEITADO_USUARIO`, `CONTAS_ORIGEM_DESTINO_IGUAIS`, `CONTA_NAO_PERMITE_PAGAMENTO`, `SALDO_INSUFICIENTE` (não em agendado), `VALOR_ACIMA_LIMITE`, `QRCODE_INVALIDO`, `PERMISSAO_INSUFICIENTE` (Saque e Troco).

Prioridade quando há mais de um motivo (seção 5.2 da descrição da API):

| Etapa | Ordem |
|---|---|
| Início da autenticação | 1 `TEMPO_EXPIRADO_AUTORIZACAO`; 2 `FALHA_INFRAESTRUTURA`; 3 `NAO_INFORMADO` |
| Conclusão da autenticação | 1 `TEMPO_EXPIRADO_AUTORIZACAO`; 2 `REJEITADO_USUARIO`; 3 `FALHA_INFRAESTRUTURA`; 4 `NAO_INFORMADO` |
| Autorização do cliente | 1 `AUTENTICACAO_DIVERGENTE`; 2 `CONTA_NAO_PERMITE_PAGAMENTO`; 3 `CONTAS_ORIGEM_DESTINO_IGUAIS`; 4 `VALOR_INVALIDO`; 5 `QRCODE_INVALIDO`; 6 `VALOR_ACIMA_LIMITE`; 7 `SALDO_INSUFICIENTE`; 8 `FALHA_INFRAESTRUTURA`; 9 `NAO_INFORMADO` |
| Authorisation code emitido | 1 `FALHA_INFRAESTRUTURA`; 2 `NAO_INFORMADO`; 3 `TEMPO_EXPIRADO_CONSUMO` |

Na etapa "Autorização do cliente", a ficha (5.0.0, de 2026-05-05) traz `AUTENTICACAO_DIVERGENTE` com prioridade 1. `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos/diagrama-de-sequencia-v5.0.0-sv-pagamentos.md` (2026-05-05) não traz esse código e começa em `CONTA_NAO_PERMITE_PAGAMENTO` com prioridade 1. A base não diz qual prevalece.

Em JSR (seção 5.3), a rejeição do consentimento só usa `TEMPO_EXPIRADO_AUTORIZACAO`, `TEMPO_EXPIRADO_CONSUMO` e `FALHA_INFRAESTRUTURA`; as demais validações ficam para o pagamento. A API enrollments também manda usar `CONTA_NAO_PERMITE_PAGAMENTO` quando a conta diverge do vínculo: ver a skill ofb-jsr.

## rejectionReason do pagamento

| Código | Observação |
|---|---|
| `SALDO_INSUFICIENTE` | Em agendado, só na liquidação |
| `VALOR_ACIMA_LIMITE`, `VALOR_INVALIDO`, `COBRANCA_INVALIDA`, `QRCODE_INVALIDO` | |
| `NAO_INFORMADO` | Inclui suspeita de fraude |
| `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`, `DETALHE_PAGAMENTO_INVALIDO` | |
| `PAGAMENTO_RECUSADO_DETENTORA`, `CONTA_NAO_PERMITE_PAGAMENTO` | |
| `PAGAMENTO_RECUSADO_SPI` | `detail` com o código da PACS.002 |
| `FALHA_INFRAESTRUTURA_SPI`, `FALHA_INFRAESTRUTURA_DICT`, `FALHA_INFRAESTRUTURA_ICP`, `FALHA_INFRAESTRUTURA_PSP_RECEBEDOR`, `FALHA_INFRAESTRUTURA_DETENTORA` | |
| `FALHA_INFRAESTRUTURA`, `CONTAS_ORIGEM_DESTINO_IGUAIS` | "não serão excluídos, apenas deixaram de ser utilizados" |
| `FALHA_AGENDAMENTO_PAGAMENTOS` | Agendamento recorrente; ausente do enum do 201 do POST |
| `CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO` | Reconsulta ao DICT antes da liquidação |

## Cancelamento

- Requisição: `status` = `CANC` e `cancellation.cancelledBy` (CPF).
- `cancellation.reason`: `CANCELADO_PENDENCIA`, `CANCELADO_AGENDAMENTO`, `CANCELADO_MULTIPLAS_ALCADAS`. `cancelledFrom`: `INICIADORA`, `DETENTORA`.

## Recurso da v4 consultado na v5

Fonte: `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos/adaptacoes-para-consultas-de-recursos-na-api.md` (2026-06-08).

| Campo | Como preencher |
|---|---|
| `purpose` | `date` -> `IMMEDIATE`; `single` -> `SINGLE_SCHEDULED`; demais -> `RECURRENT_SCHEDULED` |
| `payloadJWS` | `inexistente.inexistente.inexistente` |
| `additionalInformation` | `Informação não disponível para consentimentos originados em versão anterior`; em `custom`, usar o valor original |
