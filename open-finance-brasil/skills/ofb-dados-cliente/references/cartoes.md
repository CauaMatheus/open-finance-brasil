# Cartão de Crédito (credit-cards 2.4.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Spec: `conhecimento/specs/credit-cards-2.4.0.md`, OpenAPI `conhecimento/openapi/credit-cards/2.4.0.yaml`.
Orientações: `conhecimento/docs/dc/documentacao-tecnica-api-cartao/orientacoes-dc-cartao-de-credito.md` (2026-04-24).
PRD: `conhecimento/docs/dc/documentacao-negocial-api-de-car/documento-de-requisito-do-produto-prd-api-de.md`.

## Endpoints

Base `/open-banking/credit-cards-accounts/v2` (não é `credit-cards`). Tipo em Resources: `CREDIT_CARD_ACCOUNT`.

| Endpoint | Permission | Limite/mês |
|---|---|---|
| `/accounts` | `CREDIT_CARDS_ACCOUNTS_READ` | 8 |
| `/accounts/{creditCardAccountId}` | `CREDIT_CARDS_ACCOUNTS_READ` | 120 |
| `/accounts/{creditCardAccountId}/bills` | `CREDIT_CARDS_ACCOUNTS_BILLS_READ` | 30 |
| `/accounts/{creditCardAccountId}/bills/{billId}/transactions` | `CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ` | 30 |
| `/accounts/{creditCardAccountId}/limits` | `CREDIT_CARDS_ACCOUNTS_LIMITS_READ` | 240 |
| `/accounts/{creditCardAccountId}/transactions` | `CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ` | 8 |
| `/accounts/{creditCardAccountId}/transactions-current` | `CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ` | 240 |

422: a spec o declara nos sete endpoints. As orientações mandam usá-lo em bills, bills/transactions, transactions e transactions-current, "quando algum parâmetro da consulta for enviado semanticamente incorreto, ou seja, desrespeitando uma regra de negócio".

## O que entra em cada endpoint

| Endpoint | Conteúdo | Sem filtro de data |
|---|---|---|
| `/bills` | Só faturas **fechadas**; filtros `fromDueDate`/`toDueDate` | ver spec |
| `/bills/{billId}/transactions` | Conciliadas e já faturadas | todas da fatura |
| `/transactions` | Conciliadas, últimos 12 meses, da mais recente para a mais antiga | dia atual |
| `/transactions-current` | Conciliadas dos últimos 7 dias, mesma ordem | ver spec |

`fromTransactionDate`/`toTransactionDate` vão em par e filtram por `transactionDateTime`. Há informe de 22/07/2026 com esclarecimento sobre filtros de data em faturas, mas a base só tem o título.

## Transação x fatura

| Situação | `billId` | `billPostDate` | `billForecastDate` |
|---|---|---|---|
| Faturada | sim | data real | mês/ano da fatura |
| Fatura aberta | ver conflito abaixo | data de inserção, ou `0001-01-01` se ainda não houver | mês/ano previsto |
| Futura/agendada | não | `0001-01-01` | mês/ano futuro |

- `billForecastDate` (AAAA-MM) é obrigatório em `/transactions` e `/transactions-current` e **não existe** em `/bills/{billId}/transactions`. As orientações dão o formato 'AAAA-MM', mas trazem exemplos sem hífen ('2021 01'); o pattern da spec é `^(\d{4})-(1[0-2]|0?[1-9])$`.
- **Conflito** no `billId` em fatura aberta. Orientações (2026-04-24): "Sim (quando atribuído)" e "billId pode estar presente mesmo em fatura aberta". Spec 2.4.0 (24/04/2026): "Preencher apenas para casos de transação em fatura fechada, ou seja, este campo não é esperado em casos de transação em fatura aberta". A base não diz qual prevalece.
- Compra parcelada: `transactionDateTime` idêntico em todas as parcelas; `amount` e `brazilianAmount` são o valor **da parcela**.
- `transactionId` obrigatório em D0 e imutável, conforme a tabela da spec, a partir da **fatura fechada**. A descrição do campo diz: "Só devem ser compartilhadas transações após conciliação, fazendo com que o `transactionId` seja imutável."
- `transactionDateTime` reflete o canal digital com data, hora e minuto; segundos e milissegundos podem ser zero.

### Enums
- `transactionType`: `PAGAMENTO`, `PAGAMENTO_FATURA`, `TARIFA`, `OPERACOES_CREDITO_CONTRATADAS_CARTAO`, `ESTORNO`, `CASHBACK`, `OUTROS`.
- `PAGAMENTO` exige `paymentType` (`A_VISTA`, `A_PRAZO`) e `payeeMCC`; `A_PRAZO` exige `chargeIdentificator`.
- `TARIFA` exige `feeType`: `ANUIDADE`, `SAQUE_CARTAO_BRASIL`, `SAQUE_CARTAO_EXTERIOR`, `AVALIACAO_EMERGENCIAL_CREDITO`, `EMISSAO_SEGUNDA_VIA`, `TARIFA_PAGAMENTO_CONTAS`, `SMS`, `OUTRA`.
- `OPERACOES_CREDITO_CONTRATADAS_CARTAO` exige `otherCreditsType`: `CREDITO_ROTATIVO`, `PARCELAMENTO_FATURA`, `EMPRESTIMO`, `OUTROS`.
- `PAGAMENTO_FATURA` "deve ser utilizado para pagamentos parciais (liberação de limite ou pagamento mínimo, por exemplo) ou total de fatura".

## Faturas

- `billClosingDate` é obrigatório na 2.4.0.
- `billTotalAmount` positivo = saldo devedor; negativo = saldo credor.
- `financeCharges[].type`: `JUROS_REMUNERATORIOS_ATRASO_PAGAMENTO_FATURA`, `MULTA_ATRASO_PAGAMENTO_FATURA`, `JUROS_MORA_ATRASO_PAGAMENTO_FATURA`, `IOF`, `OUTROS`.
- `payments[].valueType`: `VALOR_PAGAMENTO_FATURA_PARCELADO`, `VALOR_PAGAMENTO_FATURA_REALIZADO`, `OUTRO_VALOR_PAGO_FATURA`. `paymentMode`: `DEBITO_CONTA_CORRENTE`, `BOLETO_BANCARIO`, `AVERBACAO_FOLHA`, `PIX`. Valor nunca negativo.

**Conflito: a qual fatura o pagamento pertence e onde aparece.** A base traz três textos e não diz qual prevalece.

- Spec 2.4.0 (24/04/2026), `/bills`: "Qualquer pagamento deve ser contado para a última fatura fechada."
- Orientações (2026-04-24), envio e compartilhamento de dados: pagamento feito depois que a fatura é fechada e exposta fica atrelado a ela em `/bills`, "até que haja um novo fechamento de fatura. Exceto para pagamentos de faturas realizados para liberação de limite ou pagamentos adiantados, estes devem ser reportados na próxima fatura subsequente quando for efetivamente fechada". Enquanto não fecha, são reportados só em `/transactions` e `/transactions-current`.
- Orientações (2026-04-24), casos de uso: pagamento de fatura "pertence sempre a uma fatura e aparece somente em /bills (payments[])".

Exemplo do segundo texto: na fatura que fecha em 15/05/2025 constam o avulso de 30/04 e o total de 20/05; na que fecha em 15/06/2025, o avulso de 28/05 e o mínimo de 20/06.

## Limites

- Lista vazia = ausência da informação; limite zero = registro explícito com `limitAmountReason`.
- `isLimitFlexible` true = cartão "sem limite"; com false, `limitAmount` e `availableAmount` são obrigatórios.
- `creditLineLimitType`: `LIMITE_CREDITO_TOTAL`, `LIMITE_CREDITO_MODALIDADE_OPERACAO`. `consolidationType`: `CONSOLIDADO` (compartilhado entre os cartões) ou `INDIVIDUAL` (segregado por cartão).
- `lineName`: `CREDITO_A_VISTA`, `CREDITO_PARCELADO`, `SAQUE_CREDITO_BRASIL`, `SAQUE_CREDITO_EXTERIOR`, `EMPRESTIMO_CARTAO_CONSIGNADO`, `OUTROS`. A restrição de `lineNameAdditionalInfo` cita 'OUTRAS', valor que não existe no enum.
- `usedAmount` pode exceder o limite (limites extras são somados nele).
- `customizedLimitAmount` é obrigatório quando a instituição permite ao cliente ajustar o limite.
- Só cartões ativos; virtuais só se tiverem limite segregado; conta cancelada: lista vazia.
- Não usar `pagination-key` em `/limits` (BCLOG-207).

## Conta e plásticos

- `paymentMethod[]`: cartões ativos (físicos e virtuais, titular e adicionais) são obrigatórios; excluídos, opcionais. A lista pode ser vazia (minItems 0 desde a 2.4.0) apenas nos cenários enumerados na descrição do campo na spec.
- `identificationNumber`: 4 últimos dígitos para PF ou identificador para PJ. Transações de cartão excluído continuam trazendo o número.
- `creditCardNetwork`: `VISA`, `MASTERCARD`, `AMERICAN_EXPRESS`, `DINERS_CLUB`, `HIPERCARD`, `BANDEIRA_PROPRIA`, `CHEQUE_ELETRONICO`, `ELO`, `OUTRAS`. Na troca de bandeira, `name` e `creditCardNetwork` podem divergir (BCLOG-230).

| Situação da conta | Status em Resources |
|---|---|
| Plástico bloqueado | não afeta a conta |
| Encerrada há menos de 12 meses | `AVAILABLE` |
| Encerrada há mais de 12 meses, já compartilhada | `UNAVAILABLE` |
| Encerrada há mais de 12 meses, nunca compartilhada | não aparece |
| Encerrada, cliente sem mais acesso aos canais eletrônicos | `UNAVAILABLE` |
| Bloqueio temporário, cliente sem acesso aos detalhes nos canais eletrônicos | `TEMPORARILY_UNAVAILABLE` |
| Bloqueio definitivo, cliente sem acesso nos canais eletrônicos | `UNAVAILABLE` |
| Conta dormente | não é compartilhada |

## Mudanças da 2.4.0

`billClosingDate`, `billForecastDate`, `PAGAMENTO_FATURA`, `paymentMethod` podendo ser vazio, CNPJ alfanumérico, `x-v`. Na wiki, o changelog publicado compara com o beta.2: `conhecimento/docs/dc/documentacao-tecnica-api-cartao/changelog-dc-cartao-de-credito-v2.4.0-v2.4.0.md`.
