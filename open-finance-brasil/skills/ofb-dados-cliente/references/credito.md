# Operações de Crédito (loans 2.7.0, financings 2.4.0, invoice-financings 2.4.0, unarranged-accounts-overdraft 2.5.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Orientações comuns: `conhecimento/docs/dc/dc-apis-operacoes-de-credito/orientacoes-dc-operacoes-de-credito.md` (2025-09-25, **anteriores** à loans 2.6.0 e 2.7.0).
Specs: `conhecimento/specs/loans-2.7.0.md`, `conhecimento/specs/financings-2.4.0.md`, `conhecimento/specs/invoice-financings-2.4.0.md`, `conhecimento/specs/unarranged-accounts-overdraft-2.5.0.md`.

## Endpoints e permissions

As quatro APIs têm a mesma estrutura, em `/open-banking/<api>/v2`.

| Endpoint | Sufixo da permission | Limite/mês loans | Limite/mês demais |
|---|---|---|---|
| `/contracts` | `_READ` | 30 | 30 |
| `/contracts/{contractId}` | `_READ` | 30 | 8 |
| `/contracts/{contractId}/warranties` | `_WARRANTIES_READ` | 8 | 8 |
| `/contracts/{contractId}/scheduled-instalments` | `_SCHEDULED_INSTALMENTS_READ` | 30 | 30 |
| `/contracts/{contractId}/payments` | `_PAYMENTS_READ` | 120 | 30 |

Prefixos: `LOANS`, `FINANCINGS`, `INVOICE_FINANCINGS`, `UNARRANGED_ACCOUNTS_OVERDRAFT`. Limites em `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`.
O teto de 120 em `/payments` de loans existe para o fluxo de portabilidade; fora dele, as orientações consideram suficiente uma consulta diária.

## Qual API para qual produto

| DOC 3040 | API | `productSubType` |
|---|---|---|
| 01.01 | unarranged | `ADIANTAMENTO_A_DEPOSITANTES` |
| 02.02 / 02.03 | loans | `CREDITO_PESSOAL_COM_CONSIGNACAO` / `CREDITO_PESSOAL_SEM_CONSIGNACAO` |
| 02.11 / 02.12 | loans | `HOME_EQUITY` / `MICROCREDITO_PRODUTIVO_ORIENTADO` |
| 02.13 / 02.14 | loans | `CHEQUE_ESPECIAL` / `CONTA_GARANTIDA` |
| 02.15 / 02.16 / 02.17 | loans | `CAPITAL_GIRO_PRAZO_VENCIMENTO_ATE_365_DIAS` / `CAPITAL_GIRO_PRAZO_VENCIMENTO_SUPERIOR_365_DIAS` / `CAPITAL_GIRO_TETO_ROTATIVO` |
| 03.01 / 03.02 / 03.03 | invoice-financings | `DESCONTO_DUPLICATAS` / `DESCONTO_CHEQUES` / `ANTECIPACAO_FATURA_CARTAO_CREDITO` |
| 03.98 / 03.99 | invoice-financings | `OUTROS_DIREITOS_CREDITORIOS_DESCONTADOS` / `OUTROS_TITULOS_DESCONTADOS` |
| 04.01 / 04.02 / 04.03 | financings | `AQUISICAO_BENS_VEICULOS_AUTOMOTORES` / `AQUISICAO_BENS_OUTROS_BENS` / `MICROCREDITO` |
| 08.01 a 08.04 | financings | `CUSTEIO` / `INVESTIMENTO` / `COMERCIALIZACAO` / `INDUSTRIALIZACAO` |
| 09.01 / 09.02 | financings | `FINANCIAMENTO_HABITACIONAL_SFH` / `FINANCIAMENTO_HABITACIONAL_EXCETO_SFH` |

`productType` em financings: `FINANCIAMENTOS`, `FINANCIAMENTOS_RURAIS`, `FINANCIAMENTOS_IMOBILIARIOS`; em loans: `EMPRESTIMOS`.
O consentimento é por agrupamento: o cliente compartilha todas as modalidades, não uma a uma.

## Situação do contrato

| Situação | Resources | Listagem | `/{contractId}` |
|---|---|---|---|
| Ativo, ou liquidado há menos de 12 meses | `AVAILABLE` | aparece | 200 |
| Liquidado há mais de 12 meses, já compartilhado | `UNAVAILABLE` | não aparece | 403 |
| Liquidado há mais de 12 meses, nunca compartilhado | não aparece | não aparece | 403 |
| Cancelado, em perda ou portado, já compartilhado | `UNAVAILABLE` | não aparece | 403 |
| Cancelado, em perda ou portado, consentimento novo | não é escopo de exposição | não é escopo de exposição | as orientações não dizem o retorno |
| Bloqueio temporário | `TEMPORARILY_UNAVAILABLE` | não aparece | 403 |
| Pendente de múltipla alçada | `PENDING_AUTHORISATION` | não aparece | 403 |
| Inexistente | não aparece | não aparece | 403 `RESOURCE_FORBIDDEN` |

Os 12 meses são contados da **data da consulta** da receptora.
Grafias divergentes nas orientações: `STATUS_RESOURCE_PEDING_AUTHORISATION` e `STATUS_RESOURCE_TEMPORARY_UNAVAILABLE`; as orientações de cartão, investimentos e câmbio usam `STATUS_RESOURCE_PENDING_AUTHORISATION` e `STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE`. A tabela de crédito também escreve o prefixo como `status_RESOURCE_`. O BCLOG-F02-215 manda "Utilizar o formato com letras maiúsculas", mas a coluna de API dele lista só Accounts, Customers e Credit-card-accounts.

## Regras de preenchimento comuns

- `contractAmount`: sem taxas, tarifas, encargos e seguros (texto de loans); `0.00` se o contrato não traz o valor.
- `CET`: obrigatório para PF em contratos a partir de 2008 (Resolução CMN 3.517), PJ a partir de 2011 (CMN 3.909) e rural a partir de 2019 (CMN 4.699, em financings). "O campo poderá ser preenchido com 0.00 em cenários nos quais a casa não tenha a informação de CET (Custo efetivo total) apenas para as exceções": contratos anteriores a 2008 (PF), anteriores a 2011 (PJ), público PJ de médio ou grande porte e, em financings, rural anterior a 2019. Esses textos estão em loans, financings e invoice-financings. `^\d{1,6}\.\d{6}$`, 0.150000 = 15%. É required no schema de loans, financings e invoice-financings; opcional em unarranged.
- `interestRates`: lista vazia = contrato sem taxa; taxa zero = objeto explícito com zero. Em renegociação, manter a taxa vigente até o fim do processo (loans).
- `preFixedRate` e `postFixedRate` (loans): cada um é obrigatório na falta do outro. O BCLOG-F02-217 (2024-06-03) orientava, "até publicação do ajuste", preencher o campo não aplicável ao contrato com zeros (`0.000000`).
- `contractedFees`: `feeCharge` = `PERCENTUAL` exige `feeRate` (`^\d{1}\.\d{6}$`); `MINIMO`, `MAXIMO`, `FIXO` exigem `feeAmount`. `feeChargeType`: `UNICA`, `POR_PARCELA`.
- `taxType`: `NOMINAL`, `EFETIVA`. `taxPeriodicity`: `AM`, `AA`. `calculation`: `21/252`, `30/360`, `30/365`.
- `instalmentPeriodicity`: `SEM_PERIODICIDADE_REGULAR`, `SEMANAL`, `QUINZENAL`, `MENSAL`, `BIMESTRAL`, `TRIMESTRAL`, `SEMESTRAL`, `ANUAL`, `OUTROS` (este exige `instalmentPeriodicityAdditionalInfo`).
- `ipocCode` `^[\w\W]{22,67}$`; `contractNumber` `^[\w\W]{1,100}$`.
- `disbursementDates`: liberação feita em D0 com referência retroativa D-1 usa D-1.
- `/warranties` sem garantia: 200 com `data` vazio (BCLOG-231, que manda desconsiderar o 222). `GARANTIA_FIDEJUSSORIA` sem valor: `warrantyAmount` `0.00`.
- `/scheduled-instalments`: `totalNumberOfInstalments` obrigatório se `typeNumberOfInstalments` for diferente de `SEM_PRAZO_TOTAL`. Modalidade sem parcelas: `paidInstalments` igual a 0 nas quatro APIs; `dueInstalments` e `pastDueInstalments` iguais a 0 em loans, invoice-financings e unarranged. Em financings esses dois estão fora de `required`, com "[Restrição] Obrigatório para modalidades que possuam parcelas."
- `/payments`: `instalmentId` obrigatório quando `isOverParcelPayment` for false. `paymentId` é required em loans, financings e unarranged e opcional em invoice-financings.
- `chargeType`: `JUROS_REMUNERATORIOS_POR_ATRASO`, `MULTA_ATRASO_PAGAMENTO`, `JUROS_MORA_ATRASO`, `IOF_CONTRATACAO`, `IOF_POR_ATRASO`, `SEM_ENCARGO`, `OUTROS`.
- `/payments` e `/scheduled-instalments` não são paginados em financings, invoice-financings e unarranged nas versões atuais.

### Produtos rotativos

Para `CHEQUE_ESPECIAL` e `CONTA_GARANTIDA` (loans): `contractDate` é a última data disponível quando há várias contratações; `dueDate` é a data fim da renovação ou a do cancelamento.

`/payments` de cheque especial, conta garantida e adiantamento a depositantes:

| Campo | Preenchimento |
|---|---|
| `contractOutstandingBalance` | saldo devedor (utilizado) |
| `paidInstalments`, `instalmentId`, `totalRemainingAmount` | não enviar |
| data/hora de atualização do saldo | não enviar |
| `isOverParcelPayment` | true |
| `paymentId` | identificador do pagamento |
| `paidDate` | data do débito do encargo, tarifa ou multa |
| `currency` | BRL |
| `paidAmount` | soma dos encargos e tarifas listados |
| `overParcel.fees` / `overParcel.charges` | conforme o débito seja tarifa ou encargo |

## Empréstimos (loans)

### Portabilidade: campos condicionados

Na 2.7.0, passam a ser obrigatórios quando `productSubType` = `CREDITO_PESSOAL_SEM_CONSIGNACAO`:

- em `/contracts/{contractId}`: `hasInsuranceContracted`, `nextInstalmentAmount` (valor de face; contrato liquidado: zero) e, em `interestRates`, a taxa nominal **e** a efetiva anual;
- em `/contracts/{contractId}/payments`: `totalRemainingAmount`, `lastUpdatedContractOutstandingBalance`.

Na 2.6.0 o gatilho era `productSubTypeCategory` igual a `CREDITO_PESSOAL_CLEAN` ou `CONSIGNADO_SIAPE`. Na 2.7.0 o consignado deixou de acionar a obrigatoriedade.

No schema, `interestRates` está em `required`; os outros quatro campos não estão.
Contratos já liquidados no go-live da 2.5.0: envio opcional desses quatro campos (orientações).

- `contractOutstandingBalance` é o saldo do DDC. A transmissora ajusta o valor do dia **até as 10:00 do mesmo dia**; a receptora proponente usa esse número para pagar a credora.
- `totalRemainingAmount`: soma de todas as parcelas vencidas e a vencer com encargos; em pós-fixado, considerar só a parte pré-fixada.
- `totalNumberOfInstalments` = `paidInstalments` + `pastDueInstalments` + `dueInstalments`.
- `cnpjConsignor`: só para `CREDITO_PESSOAL_COM_CONSIGNACAO` e só enquanto a consignação estiver ativa.

### Versões

| Mudança | Fonte |
|---|---|
| 2.7.0 x 2.6.0: removido `productSubTypeCategory`; gatilho da obrigatoriedade passou a ser `productSubType` | `conhecimento/docs/dc/v2.7.0-dc-emprestimos/changelog-dc-emprestimos-v2.7.0-2.6.0.md` |
| 2.6.0 x 2.5.0: `cnpjConsignee` virou `cnpjConsignor`; `CONSIGNADO_SIAPE`; regra de soma das parcelas | `conhecimento/docs/dc/v2.6.0-dc-emprestimos/changelog-dc-emprestimos-v2.6.0-2.5.0.md` |

Cuidado: as orientações (2025-09-25) dizem que, "para os contratos já liquidados até a entrada em produção - Go Live - do versionamento 2.5.0", o campo `productSubtypeCategory` "poderá ser enviado" com a opção `OUTRO`. O changelog da 2.7.0 traz `productSubTypeCategory` como "Removido". O changelog 2.7.0 também cita o campo antigo na linha de `totalRemainingAmount`; o YAML usa `productSubType`.
A tabela de rotativos cita `lastUpdatedcontractOutstandingBalanceDateTime`; o nome na spec é `lastUpdatedContractOutstandingBalance`.

Go live: a loans 2.7.0 foi publicada como estável em 01/10/2026. O informe de 30/10/2026 lembra do go live junto com a Portabilidade v1.1.0, e a data 03/11/2026 está em `conhecimento/docs/ops/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.md` (referente à portabilidade).

## Financiamentos, Direitos Creditórios e Adiantamento

- `hasInsuranceContracted`: não enviar significa que a instituição não oferece o produto. Consentimento anterior à publicação da versão: opcional para contrato antigo, exigido para contrato novo. Consentimento posterior: exigido em todos.
- Mudanças da última versão (2.4.0 / 2.4.0 / 2.5.0): CNPJ alfanumérico; paginação removida de `/payments` e `/scheduled-instalments`; `feeRate` em `^\d{1}\.\d{6}$`; `hasInsuranceContracted`.
- `releases[].overParcel.fees[].feeAmount` aceita negativo nas quatro APIs; `contractedFees[].feeAmount` não.
- Unarranged 2.5.0: `contractAmount` não aceita negativo; `CET` opcional; `instalmentPeriodicityAdditionalInfo` e `amortizationScheduledAdditionalInfo` já são opcionais. Não mandar string vazia, como dizia o BCLOG-218.
- Changelogs: `conhecimento/docs/dc/v2.4.0-dc-financiamento/changelog-dc-financiamento-v2.4.0-v2.3.0.md`, `conhecimento/docs/dc/v2.4.0-dc-direitos-creditorios-d/changelog-dc-direitos-creditorios-descontado.md`, `conhecimento/docs/dc/v2.5.0-dc-adiantamento-a-deposit/changelog-dc-adiantamento-a-depositantes-v2.md`.
