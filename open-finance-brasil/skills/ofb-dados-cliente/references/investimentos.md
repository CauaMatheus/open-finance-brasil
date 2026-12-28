# Investimentos (bank-fixed-incomes, credit-fixed-incomes, funds, treasure-titles 1.1.0; variable-incomes 1.3.0)

Caminhos relativos à raiz do plugin. Abreviação: `INV/` = `conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-investimentos/`.
Orientações comuns: `INV/orientacoes-dc-investimentos.md` (2025-12-19).
Specs: `conhecimento/specs/bank-fixed-incomes-1.1.0.md`, `conhecimento/specs/credit-fixed-incomes-1.1.0.md`, `conhecimento/specs/funds-1.1.0.md`, `conhecimento/specs/treasure-titles-1.1.0.md`, `conhecimento/specs/variable-incomes-1.3.0.md`.

## Endpoints

Bases: `/open-banking/<api>/v1` (`bank-fixed-incomes`, `credit-fixed-incomes`, `funds`, `treasure-titles`, `variable-incomes`). O major é v1, não v2.

| Endpoint | Janela | Limite/mês | Limite/mês Renda Variável |
|---|---|---|---|
| `/investments` | - | 30 | 30 |
| `/investments/{investmentId}` | - | 8 | 8 |
| `/investments/{investmentId}/balances` | posição | 120 | 30 |
| `/investments/{investmentId}/transactions` | 12 meses | 8 | 8 |
| `/investments/{investmentId}/transactions-current` | 7 dias (D-6) | 120 | 30 |
| `/broker-notes/{brokerNoteId}` (só RV) | - | - | 30 |

Permissions: `BANK_FIXED_INCOMES_READ`, `CREDIT_FIXED_INCOMES_READ`, `FUNDS_READ`, `VARIABLE_INCOMES_READ`, `TREASURE_TITLES_READ`. Uma por API, valendo para todos os endpoints. Não aparecem nas specs dos produtos; estão em `conhecimento/openapi/consents/3.4.0.yaml`.
Filtros sempre em par: `fromTransactionDate`/`toTransactionDate`; em Fundos, `fromTransactionConversionDate`/`toTransactionConversionDate`.

## Tempestividade

- Renda Fixa Bancária, Renda Fixa Crédito, Tesouro e Fundos: até uma hora.
- Renda Variável: posição e movimentos do fechamento de D-1, podendo ainda refletir D-2 pela janela de processamento da B3.

## Regras de recurso

- `resourceId` = `investmentId`. A listagem só traz investimentos `AVAILABLE` (RN006). Status tratado por recurso (RN007).
- Ao completar 12 meses do resgate, vencimento ou transferência, passa a `UNAVAILABLE` (RN002).
- **Fundos e Renda Variável**: nova movimentação depois disso devolve o recurso a `AVAILABLE` **com o mesmo `investmentId`**. Nas demais famílias a base não prevê esse retorno.
- Investimento contratado durante a vigência entra sem novo consentimento (RN004).
- Saldo bloqueado ou dado em garantia: `AVAILABLE`. Bloqueio temporário de acesso: `TEMPORARILY_UNAVAILABLE`. Bloqueio definitivo, ou encerrado sem acesso ao canal: `UNAVAILABLE`.
- Fora do escopo: produtos com aplicação e resgate automático (ver API Contas, `automaticallyInvestedAmount`).
- Cliente sem investimento: Resources 200 com lista vazia (RN008).

### Sem posição, mas dentro dos 12 meses
`/balances` responde 200 com valores `0.00` e `referenceDateTime` igual ao momento da requisição (em Fundos e RV, só a data). Campos opcionais não são retornados.

## `type` x `transactionType`

**Conflito na base, mesma data (2025-12-19):** as orientações mapeiam `PAGAMENTO_JUROS` e `AMORTIZACAO` como `ENTRADA`; as specs de Renda Fixa Bancária, Renda Fixa Crédito e Tesouro convencionam `SAIDA`. Não dá para saber pela base qual prevalece. O texto da spec é explícito ("convencionado") e é o que acompanha o contrato da API; confirmar por ticket antes de alterar. Receptora: usar `transactionType` para classificar, não `type`.
Na Renda Variável, dividendos, JCP e aluguéis são `SAIDA`.
As orientações citam `EVENTO_PROGRAMADO` como exemplo de `transactionType`; esse valor não existe nos enums.

| API | `transactionType` |
|---|---|
| bank-fixed-incomes | `APLICACAO`, `RESGATE`, `CANCELAMENTO`, `VENCIMENTO`, `PAGAMENTO_JUROS`, `AMORTIZACAO`, `TRANSFERENCIA_TITULARIDADE`, `TRANSFERENCIA_CUSTODIA`, `OUTROS` |
| credit-fixed-incomes | `COMPRA`, `VENDA`, `CANCELAMENTO`, `VENCIMENTO`, `PAGAMENTO_JUROS`, `AMORTIZACAO`, `PREMIO`, `TRANSFERENCIA_TITULARIDADE`, `TRANSFERENCIA_CUSTODIA`, `MULTA`, `MORA`, `OUTROS` |
| treasure-titles | `COMPRA`, `VENDA`, `CANCELAMENTO`, `VENCIMENTO`, `PAGAMENTO_JUROS`, `AMORTIZACAO`, `TRANSFERENCIA_TITULARIDADE`, `TRANSFERENCIA_CUSTODIA`, `OUTROS` |
| funds | `AMORTIZACAO`, `TRANSFERENCIA_COTAS`, `APLICACAO`, `RESGATE`, `COME_COTAS`, `OUTROS` |
| variable-incomes | `COMPRA`, `VENDA`, `DIVIDENDOS`, `JCP`, `ALUGUEIS`, `TRANSFERENCIA_CUSTODIA`, `TRANSFERENCIA_TITULARIDADE`, `OUTROS` |

- `OUTROS` exige `transactionTypeAdditionalInfo`.
- `CANCELAMENTO` usa o `type` contrário ao da movimentação cancelada.
- `TRANSFERENCIA_CUSTODIA` sem PU da instituição de origem: informar o PU marcado na data da transferência.

## Remuneração

- Produto **híbrido**: `preFixedRate` e `postFixedIndexerPercentage` são ambos obrigatórios a partir da 1.1.0. Não é preciso reprocessar contratos com posição zero.
- `indexer`: `CDI`, `DI`, `TR`, `IPCA`, `IGP_M`, `IGP_DI`, `INPC`, `BCP`, `TLC`, `SELIC`, `PRE_FIXADO`, `OUTROS`.

## Por família

**Renda Fixa Bancária**: `remunerationTransactionRate` e `indexerPercentage` obrigatórios em `ENTRADA`, conforme o produto seja pré, pós ou híbrido. IR e IOF em `SAIDA`, só para produtos em que incidem. Quantidade e PU com até 10 casas decimais.

**Renda Fixa Crédito**: `isinCode` ou `clearingCode` (um deles); dados do devedor para CRI/CRA; `taxExemptProduct` `SIM`/`NAO`; `voucherPaymentPeriodicity` quando o indicador for `SIM`; `transactionQuantity` obrigatória em compra, venda, vencimento e transferências.

**Fundos**: `anbimaCategory` `RENDA_FIXA`, `ACOES`, `MULTIMERCADO`, `CAMBIAL`. IR, IOF, `transactionExitFee` e `transactionNetValue` obrigatórios em `SAIDA`.

**Tesouro Direto**: `isinCode` obrigatório; `voucherPaymentIndicator` `SIM`/`NAO`.

**Renda Variável**
- `/balances`: `data` passou de array para **objeto** na 1.3.0. Quebra o parser de quem consumia a 1.2.1. Isso resolve o problema conhecido BCLOG-F04-001.
- `transactionUnitPrice`, `transactionQuantity` e `brokerNoteId` obrigatórios em `COMPRA` e `VENDA`.
- `brokerNoteId` é o identificador gerado pela transmissora, um para cada `brokerNoteNumber`; `brokerNoteNumber` não deve ser usado como chave. `investmentId` e `brokerNoteId` têm relação N:N.
- `issuerInstitutionCnpjNumber`: opcional no schema, obrigatório se a transmissora possuir.
- `priceFactor`: a descrição diz "maior que zero", mas a regra de posição zerada manda `0.00`. Tratar o zero como caso especial.

## Mudanças da última versão

- `INV/dc-api-investimentos-renda-fixa-bancaria/v1.1.0-dc-renda-fixa-bancaria/changelog-dc-renda-fixa-bancaria-v1.1.0-v1.0.4.md`
- `INV/dc-api-investimentos-renda-fixa-credito/v1.1.0-dc-renda-fixa-credito/changelog-dc-renda-fixa-credito-v1.1.0-v1.0.3.md`
- `INV/dc-api-investimentos-fundos-de-investimento/v1.1.0-dc-fundos-de-investimento/changelog-dc-fundos-de-investimento-v1.1.0-v1.0.2.md`
- `INV/dc-api-investimentos-titulos-do-tesouro-diret/v1.1.0-dc-titulos-do-tesouro-direto/changelog-dc-titulos-do-tesouro-direto-v1.1.0-v1.0.2.md`
- `INV/dc-api-investimentos-renda-variavel/v1.3.0-dc-renda-variavel/changelog-dc-renda-variavel-v1.3.0-v1.2.1.md`

Datas (só títulos de informe, em `conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`): estáveis em 19/12/2025, "Marco 100%" em 02/03/2026, go live comunicado em 13/03/2026.
