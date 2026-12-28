# Consignado federal: diferenças em relação ao crédito pessoal

Caminhos relativos à raiz do plugin. Fontes:
- IDX-CF: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/_index.md` (30/11/2026)
- PRD-CF: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-negocial-cf/documento-de-requisitos-do-produto-prd-cf.md` (06/05/2026)
- ME-CF: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/maquina-de-estados-v1.0.0-rc.1-pc-portabilidade-de-credito-cf.md` (06/05/2026)
- TEC-CF: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/_index.md` (01/12/2025, anterior à RC.1)
- FICHA-CF: `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md`

**Situação: cronograma suspenso (IDX-CF).** Trate a RC.1 como especificação em preparação. Não há data de entrada em produção na base.

## Papéis extras
- **Averbadora** (SIAPE, operado pelo SERPRO): controla a margem consignável. `registeringEntity` = `SERPRO`.
- **SouGov**: onde o servidor autoriza a operação. Após uma retenção, a credora atualiza o contrato ali (PRD-CF).

## Diferenças

| Tema | Crédito pessoal 1.1.0 | Consignado federal RC.1 |
|---|---|---|
| Base | `/open-banking/credit-portability/v1` | `/open-banking/payroll-credit-portability/v1` |
| Escopo client_credentials | `credit-portability` | `payroll-credit-portability` |
| Endpoints só do CF | não há | `GET /credit-operations/{contractId}/registering-entity`, `POST /portabilities/{portabilityId}/request-discharge` |
| Estado extra | não há | `AWAITING_CONTRACT_DISCHARGE` |
| Inelegibilidade extra | não há | `FLUXO_COM_PARCELA_IRREGULAR`, `TIPO_PESSOA_INVALIDO` |
| Motivo extra | não há | `RESERVA_DA_MARGEM` |
| 422 extra no POST | não há | `VALOR_DIVERGENTE` |
| `status` na resposta 202 | opcional | obrigatório |
| Corpo de `/payment` | tem `data.portabilityId` | sem `data.portabilityId` |
| Dias úteis | exclui feriados nacionais | exclui feriados bancários |
| Validação inicial da liquidação | sem horário definido | até 10:00 do mesmo dia útil |

## Sequência própria do CF
1. `GET .../registering-entity` (client_credentials), pouco antes da consulta da proposta na averbadora. Devolve `payrollData.payrollContractNumber`, `relatedPayrollContractNumbers` e `registeringEntity`.
2. Cliente autoriza no SouGov.
3. Fluxo comum até ACCEPTED_SETTLEMENT_IN_PROGRESS.
4. A proponente **reserva a margem** na averbadora depois de ACCEPTED_SETTLEMENT_IN_PROGRESS e **antes** da STR0052 (PRD-CF). Se não conseguir, cancela com `RESERVA_DA_MARGEM`.
5. STR0052 e `POST .../payment`.
6. `POST .../request-discharge` (202) com `transactionId` e `payrollData` (`contractId`, `registeringEntity`), pedindo a desaverbação.
7. Credora valida o pagamento e vai para AWAITING_CONTRACT_DISCHARGE.
8. Credora desaverba em até 2 dias úteis e conclui em PORTABILITY_COMPLETED.
9. Sem desaverbação em 10 dias corridos: STR0010 motivo 85 e REJECTED.

`loanSettlementInstruction` é obrigatório em PORTABILITY_COMPLETED e também em AWAITING_CONTRACT_DISCHARGE.

## Conflitos dentro da documentação CF

| Tema | Documento A | Documento B | Como agir |
|---|---|---|---|
| Início dos 10 dias | TEC-CF: da reserva da margem | FICHA-CF: da comunicação do pagamento; ME-CF: do envio da STR0052 | TEC-CF é anterior à RC.1. Entre os outros dois a base não decide; o envio da STR0052 é o marco mais cedo |
| Motivo por falta de desaverbação | ME-CF: `DESAVERBACAO_NAO_REALIZADA` | enum da RC.1 não tem o valor | abrir dúvida à governança; o schema só aceita o enum |
| Motivo de margem | enum: `RESERVA_DA_MARGEM` | ME-CF: `RESERVA_MARGEM` (CREDORA); cenário 13: `RESERVA_DE_MARGEM` (PROPONENTE) | usar o enum; o PRD-CF atribui o motivo à proponente |
| Endpoint de desaverbação | TEC-CF: `/payment-reversal` | FICHA-CF: `/request-discharge` | usar a RC.1 |
| Rejeição após PAYMENT_ISSUE | ME-CF: `DECURSO_DO_PRAZO_PARA_PAGAMENTO` | cenário 12: `DIVERGENCIA_DE_PAGAMENTO_EFETUADO` | a base não decide; o ambiente de teste segue o cenário |

O histórico das betas está em `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/historico-das-especificacoes-pc-portabilidade/`.
