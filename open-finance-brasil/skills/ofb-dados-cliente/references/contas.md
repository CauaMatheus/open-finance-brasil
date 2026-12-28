# Contas (accounts 2.5.1)

Caminhos relativos à raiz do plugin. Abreviação: `DC/` = `conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/`.
Spec: `conhecimento/specs/accounts-2.5.1.md`, OpenAPI `conhecimento/openapi/accounts/2.5.1.yaml` (publicada em 10/07/2026).
Orientações: `DC/dc-api-contas/documentacao-tecnica-api-contas/orientacoes-dc-contas.md` (2026-04-24).
PRD: `DC/dc-api-contas/documentacao-negocial-api-de-contas/documento-de-requisito-do-produto-prd-api-de-contas-v2.5.0.md` (2026-04-24).

## Endpoints

Base `/open-banking/accounts/v2`. Limite = chamadas 2XX por mês (`conhecimento/docs/requisitos-nao-funcionais/referencia.md`).

| Endpoint | Permission | Limite |
|---|---|---|
| `/accounts` | `ACCOUNTS_READ` | 8 |
| `/accounts/{accountId}` | `ACCOUNTS_READ` | 8 |
| `/accounts/{accountId}/balances` | `ACCOUNTS_BALANCES_READ` | 420 |
| `/accounts/{accountId}/reserved-balances` | `ACCOUNTS_BALANCES_READ` | 420 |
| `/accounts/{accountId}/transactions` | `ACCOUNTS_TRANSACTIONS_READ` | 8 |
| `/accounts/{accountId}/transactions-current` | `ACCOUNTS_TRANSACTIONS_READ` | 240 |
| `/accounts/{accountId}/overdraft-limits` | `ACCOUNTS_OVERDRAFT_LIMITS_READ` | 420 |

Tipos: `CONTA_DEPOSITO_A_VISTA`, `CONTA_POUPANCA`, `CONTA_PAGAMENTO_PRE_PAGA`. Conta sem canal digital (ex.: conta salário) está fora do escopo (PRD). Conta aberta depois do consentimento só entra com novo consentimento (PRD).

## Identificação

- `branchCode` (`^\d{4}$`) e `checkDigit`: obrigatórios quando `type` for diferente de pré-paga. Se a pré-paga tiver dígito, enviar.
- No schema os dois são opcionais (sem `required`) desde a 2.5.x: a validação de schema passa mesmo com a regra violada.
- Não informar "NA" em `compeCode` nem em `partieCompeCode` (BCLOG-208 e 209).

## Saldos

- `availableAmount`: não considera cheque especial, investimento automático nem reserva. Aceita negativo.
- `automaticallyInvestedAmount`: aceita negativo (BCLOG-214).
- `hasReservedBalance`: `true` se houver reserva ativa, **inclusive com saldo zerado**; `false` se o cliente não possuir o produto. Obrigatório para transmissora que oferta reserva.

### `/reserved-balances`

| Situação | Resposta |
|---|---|
| Transmissora não possui o produto | 404 |
| Oferta o produto, cliente sem reserva | 200 com lista vazia |
| Reserva com saldo zero | Item com `0.00`, sem `remuneration` |
| Reserva com faixas de remuneração | Um item de `availableAmount[]` por faixa |
| Reserva ligada a investimento no CPF/CNPJ do cliente | Fora desta API: vai nas APIs de Investimentos |

As orientações condicionam o 404 também à ausência de cadastro do endpoint no diretório; a spec fala só de não possuir o produto.
`remuneration.preFixedRate` ou `remuneration.postFixedIndexerPercentage`: um é obrigatório na falta do outro (`^\d{1}\.\d{6}$`, 0.150000 = 15%).

### `/overdraft-limits`
Conta sem limite: 200 com objeto `data` vazio, sem atributos.

## Transações

| | `/transactions` | `/transactions-current` |
|---|---|---|
| Janela | 12 meses passados + 12 futuros | 7 dias (D-6) + 12 meses futuros |
| Ordem | mais recente para mais antiga | idem |

- Filtros `fromBookingDate` e `toBookingDate` vão **em par** e atuam sobre `transactionDateTime`. Sem filtro, a resposta é o dia atual; por isso lançamentos futuros não aparecem numa chamada sem datas (BCLOG-F02-221).
- 12 meses = ano civil, 365 ou 366 dias.
- Só estes dois endpoints declaram 422.
- As transações devem ser iguais às do canal digital mais completo da instituição.

### `type`
`TED`, `DOC`, `PIX`, `TRANSFERENCIA_MESMA_INSTITUICAO`, `BOLETO`, `CONVENIO_ARRECADACAO`, `PACOTE_TARIFA_SERVICOS`, `TARIFA_SERVICOS_AVULSOS`, `FOLHA_PAGAMENTO`, `DEPOSITO`, `SAQUE`, `CARTAO`, `ENCARGOS_JUROS_CHEQUE_ESPECIAL`, `RENDIMENTO_APLIC_FINANCEIRA`, `PORTABILIDADE_SALARIO`, `APLICACAO_FINANCEIRA`, `RESGATE_APLIC_FINANCEIRA`, `OPERACAO_CREDITO`, `TRANSFERENCIA_SALDO_RESERVADO`, `OUTROS`.

- `OUTROS` só quando nada mais serve; preencher `typeAdditionalInfo`.
- `PORTABILIDADE_SALARIO`: só entre conglomerados distintos.
- `APLICACAO_FINANCEIRA` e `TRANSFERENCIA_SALDO_RESERVADO` são novos na 2.5.0.

### `transactionId` e status

`completedAuthorisedPaymentType`:

| Valor | Significado para o id |
|---|---|
| `TRANSACAO_EFETIVADA` | id imutável |
| `LANCAMENTO_FUTURO` | id pode mudar; hora `00:00:00.000` |
| `TRANSACAO_PROCESSANDO` | id pode mudar |

`transactionId` é obrigatório já em D0 para todos os tipos. Prazo de **imutabilidade** (tabela das orientações):

- **D0**: TED, PIX, TEF (`TRANSFERENCIA_MESMA_INSTITUICAO`), tarifa de serviços avulsos, folha de pagamento.
- **D+1**: DOC, boleto, convênio, pacote de tarifa, depósito, saque, cartão, encargos, rendimento, portabilidade de salário, resgate, operação de crédito, outros.
- `APLICACAO_FINANCEIRA` e `TRANSFERENCIA_SALDO_RESERVADO` não constam da tabela: a base não define.
- "D+1" é dia calendário em geral, e não janela de 24 horas; as orientações abrem exceção para transações D+1 com status `TRANSACAO_EFETIVADA`, em que D+1 são dias úteis.

Regras de consolidação: não expor o provisório e o definitivo ao mesmo tempo; o mesmo id não coexiste em status diferentes; na passagem D0 para D+1 não pode haver duplicidade; data e valor podem mudar; tarifa avulsa de D0 pode ser eliminada em D+1.
Transação ainda não efetivada e sem id próprio **deve** usar `0000000000` (outro trecho das mesmas orientações cita `9999999` só como exemplo). Esse id pode se repetir entre transações em `TRANSACAO_PROCESSANDO` e `LANCAMENTO_FUTURO`: a receptora não pode usá-lo como chave única.

### Contraparte (IN BCB nº 371, desde 02/05/23)

S = enviar, N = não exigido, R = em avaliação pelo Banco Central.

| Tipo | Crédito | Débito |
|---|---|---|
| TED, PIX, TEF | S | S |
| DOC | N | N |
| Boleto, Convênio | R | S |
| Folha de pagamento | S | R |
| Depósito | S, só acima de R$ 2.000 (Circular 3978/2020) | N |
| Cartão | S só para pagamento de fatura; demais N | N |
| Saque, pacote de tarifa, tarifa avulsa | N | N |
| Demais | N | N |
| Outros | N (preencher se houver) | N (preencher se houver) |

- Lote PJ: sem contraparte individual.
- Exceções listadas nas orientações: STR0004, STR0051R2, STR0025, convênio com banco correspondente, cheque, crédito por rejeição de Pix.
- `partieCnpjCpf` em `FOLHA_PAGAMENTO`: CNPJ/CPF do empregador, quando a transmissora é o banco-folha, para transações a partir de 15/08/2024.
- `codeISPB` (2.5.0, `^[0-9A-Z]{8}$`): em crédito, ISPB de origem; em débito, de destino. Obrigatório quando há contraparte, só para transações posteriores ao go-live da 2.5.0; o mesmo corte vale para `partieCompeCode`. O sentido vem de `creditDebitType` (`CREDITO`, `DEBITO`).

## Situação da conta e recurso

- Conta fora do consentimento ou inexistente: 403 `RESOURCE_FORBIDDEN` (BCLOG-F02-210).
- Conta encerrada: a tabela de status diz `UNAVAILABLE` com 403, mas os casos de uso das orientações tratam encerrada há menos de 12 meses com acesso ao canal como `AVAILABLE`. Seguir o caso de uso, que é o mais específico, e confirmar.
- O code de indisponibilidade temporária está grafado `STATUS_RESOURCE_TEMPORARY_UNAVAILABLE` nesta família; cartão, investimentos e câmbio usam `TEMPORARILY`.

## Mudanças

- 2.5.1 x 2.5.0: apenas a descrição de `/reserved-balances` (`DC/dc-api-contas/documentacao-tecnica-api-contas/changelog-dc-contas-v2.5.1-v2.5.0.md`).
- 2.5.x x 2.4.2: `/reserved-balances` e `hasReservedBalance`; `codeISPB`; `typeAdditionalInfo`; CNPJ alfanumérico; `checkDigit` deixou de ser required; ordenação das transações; `transactionDateTime` detalhado.
- O PRD ainda é o da 2.5.0; continua útil porque a 2.5.1 só mudou descrição.
