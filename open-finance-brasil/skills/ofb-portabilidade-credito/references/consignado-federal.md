# Consignado federal: diferenças em relação ao crédito pessoal

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes:
- IDX-CF: `conhecimento/docs/pc/pc-api-credito-consignado-federa/_index.md` (30/11/2026)
- PRD-CF: `conhecimento/docs/pc/documentacao-negocial-cf/documento-de-requisitos-do-produto-prd-cf.md` (06/05/2026)
- ME-CF: `conhecimento/docs/pc/documentacao-tecnica-cf/maquina-de-estados-v1.0.0-rc.1-pc-portabilid.md` (06/05/2026)
- TEC-CF: `conhecimento/docs/pc/documentacao-tecnica-cf/_index.md` (01/12/2025, anterior à RC.1)
- FICHA-CF: `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md`

**Situação: cronograma suspenso (IDX-CF).** Não há data de entrada em produção na base.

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
1. `GET .../registering-entity` (client_credentials), "momentos antes da consulta da proposta do cliente para validar se o cliente deu o consentimento para aquele contrato". Devolve `payrollData.payrollContractNumber`, `relatedPayrollContractNumbers` e `registeringEntity`.
2. Cliente autoriza no SouGov.
3. Fluxo comum até ACCEPTED_SETTLEMENT_IN_PROGRESS.
4. A proponente **reserva a margem** na averbadora depois de ACCEPTED_SETTLEMENT_IN_PROGRESS e **antes** da STR0052 (PRD-CF). Se não conseguir, cancela com `RESERVA_DA_MARGEM`.
5. STR0052 e `POST .../payment`.
6. Credora valida o pagamento e vai para AWAITING_CONTRACT_DISCHARGE.
7. `POST .../request-discharge` (202) com `transactionId` e `payrollData` (`contractId`, `registeringEntity`), "usado para relembrar a instituição credora que a desaverbação do contrato ainda está pendente". O estado deve ser AWAITING_CONTRACT_DISCHARGE; em outro, 422 `SOLICITAÇÃO_NÃO_EFETUADA`.
8. Credora desaverba em até 2 dias úteis e conclui em PORTABILITY_COMPLETED.
9. Sem desaverbação em 10 dias corridos: STR0010 motivo 85 e REJECTED.

`loanSettlementInstruction` é obrigatório em PORTABILITY_COMPLETED e também em AWAITING_CONTRACT_DISCHARGE.

## Conflitos dentro da documentação CF

| Tema | Documento A | Documento B |
|---|---|---|
| Início dos 10 dias | TEC-CF (01/12/2025): da criação da solicitação da reserva da margem | FICHA-CF (30/04/2026): da comunicação do pagamento em `POST .../payment`; ME-CF (06/05/2026): do envio da STR0052 |
| Motivo por falta de desaverbação | ME-CF (06/05/2026): `DESAVERBACAO_NAO_REALIZADA` | FICHA-CF (30/04/2026): o enum não tem o valor |
| Motivo de margem | FICHA-CF (30/04/2026): enum `RESERVA_DA_MARGEM`; descrição de `typeAdditionalInfo` no `/cancel`: `RESERVA_DE_MARGEM` | ME-CF (06/05/2026): `RESERVA_MARGEM` (CREDORA); cenário 13 (01/12/2025): `RESERVA_DE_MARGEM` (PROPONENTE); PRD-CF (06/05/2026): "Reserva da margem", entre os motivos de cancelamento pela proponente |
| `/payment-reversal` e `/request-discharge` | TEC-CF (01/12/2025): `/payment-reversal`, "Solicita o estorno da STR efetuada para liquidar o contrato consignado" | FICHA-CF (30/04/2026): não tem `/payment-reversal`; tem `/request-discharge`, "usado para relembrar a instituição credora que a desaverbação do contrato ainda está pendente" |
| Rejeição após PAYMENT_ISSUE | ME-CF (06/05/2026): `DECURSO_DO_PRAZO_PARA_PAGAMENTO` | cenário 12 (01/12/2025): `DIVERGENCIA_DE_PAGAMENTO_EFETUADO` |

A base não diz qual prevalece.

O histórico das betas está em `conhecimento/docs/hist/pc/historico-das-especificacoes-pc/`.
