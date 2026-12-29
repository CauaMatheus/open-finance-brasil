# Produtos bancários e tarifas (opendata-accounts, creditcards, loans, financings, invoicefinancings, unarranged 1.1.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Método de cálculo: `conhecimento/docs/da/dados-abertos-da/_index.md` (2023-12-07). Tarifas: `conhecimento/docs/da/dados-abertos-da/tabela-verdade-para-envio-de-informacoes-rel.md` (2023-11-28).

## Endpoints

| API | Prefixo | Endpoints |
|---|---|---|
| Contas | `/opendata-accounts/v1` | `/personal-accounts`, `/business-accounts` |
| Cartão de Crédito | `/opendata-creditcards/v1` | `/personal-credit-cards`, `/business-credit-cards` |
| Empréstimos | `/opendata-loans/v1` | `/personal-loans`, `/business-loans` |
| Financiamentos | `/opendata-financings/v1` | `/personal-financings`, `/business-financings` |
| Direitos Creditórios | `/opendata-invoicefinancings/v1` | `/personal-invoice-financings`, `/business-invoice-financings` |
| Adiantamento a Depositantes | `/opendata-unarranged/v1` | `/personal-unarranged-account-overdraft`, `/business-unarranged-account-overdraft` |

Substituem a antiga `products-services` (ver SKILL.md).

## Distribuição de frequência

Base: Circular nº 4.015, art. 3º, e Instrução Normativa nº 32 BCB, art. 6º.

São **10 valores** por serviço ou modalidade: mínimo e máximo do universo, 4 medianas e 4 percentuais de clientes, um por faixa. Segmentar por pessoa natural e jurídica, e por indexador nas operações pós-fixadas.

Cálculo:
1. Período: mês fechado anterior (M-1). Atualização mensal admitida, divulgada no décimo dia útil.
2. Cliente com mais de um evento do mesmo serviço: usar **um** valor, a média aritmética dos dele.
3. Ordenar os valores e achar menor e maior.
4. Largura da faixa = (Maior - Menor) / 4. Se Menor = Maior, (Maior - 0) / 4.
5. Mediana dos valores dentro de cada faixa.
6. Percentual de clientes em cada faixa; a soma é 100%.

As faixas têm **igual amplitude de valor**.

- Tarifas: só avulsas, fora de pacote; as de valor zero ou isentas entram na conta.
- Juros: só operações **concedidas** em M-1, por modalidade, indexador e percentual aplicado.
- Investimentos e câmbio contam por **operação**, sem média por cliente: ver `references/investimentos-cambio-credenciamento-seguros.md`.

No payload: array de exatamente 4 itens, `interval` = `1_FAIXA`, `2_FAIXA`, `3_FAIXA`, `4_FAIXA`; `value` é a mediana; `customers.rate` o percentual; `minimum` e `maximum` à parte.

Faixa vazia e mês sem ocorrência, pelas imagens de exemplo da página (2023-12-07):
- Faixa sem nenhum cliente: valor `0` e `customers/rate` `0`, em tarifas (`conhecimento/assets/17367790/image-20210901-192907.png`) e em taxas remuneratórias (`conhecimento/assets/17367790/exemplo-taxas_remuneratorias-distribuicao_de_fre-01d4c6.png`). No exemplo de VET, faixa sem operação também aparece com mediana `0` e `OperationRate` `0` (`conhecimento/assets/17367790/image-20230426-215424.png` e `conhecimento/assets/17367790/image-20230426-215455.png`).
- **Conflito**, mês sem nenhuma ocorrência: as duas primeiras imagens trazem `NA` em mínimo, máximo, valores e percentuais, e as de VET, `N/A` no grupo sem operação. `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md` (2023-11-28) diz que é "vetado" o uso de "NA". A base não diz qual prevalece.
- Produtos puramente pós-fixados: loans, financings, invoicefinancings e unarranged mandam, em `interestRates[].applications[].indexer.rate`, `0.000000` nas faixas 1 a 4 e, nesse caso, `customers/rate` `1.000000`.

## Tarifas de contas: o que enviar

| Situação | Preenchimento |
|---|---|
| Serviço prioritário cobrado | tudo preenchido |
| Serviço prioritário isento | preenchido, valores `0.00` |
| Possui outros serviços, com cobrança | `otherServices` preenchido |
| Possui outros serviços, isentos | `otherServices` preenchido, valores `0.00` |
| Não possui outros serviços | não enviar `otherServices` |

Pacotes (`serviceBundles`), pela tabela-verdade (2023-11-28):

| Produto | Enviar? |
|---|---|
| Conta corrente | sim |
| Poupança sem pacote / com pacote | não / sim |
| Pré-paga sem pacote / com pacote | não / sim |

**Conflito**: a restrição na spec de opendata-accounts 1.1.0 (2026-04-17) trata `serviceBundles` como obrigatório também para poupança; a tabela-verdade (2023-11-28) diz "Não Envia" para poupança sem pacote. No schema, o campo não é required. A base não diz qual prevalece.
Na tabela-verdade dos demais produtos, com tarifa isenta, `fees/services/minimum/value` consta como "preenchido" e `fees/services/minimum/currency` como "preenchido com 0.00".

### Contas (opendata-accounts)
- `type`: `CONTA_DEPOSITO_A_VISTA`, `CONTA_POUPANCA`, `CONTA_PAGAMENTO_PRE_PAGA`.
- PF: `fees.priorityServices` obrigatório para conta à vista e poupança; `fees.otherServices` de 1 a 100 itens. PJ: `fees.services` de 1 a 200.
- Quantidade ilimitada em pacote: `999999`.
- `openingClosingChannels` com `OUTROS` exige a informação adicional.
- `incomeRate.savingAccount` obrigatório para poupança.

### Cartão (opendata-creditcards)
- Taxas: várias descrições (também nos mínimos e máximos de loans, financings e invoicefinancings) mandam "respeitar as 4 casas decimais" (ex.: `0.1500`); nos mesmos campos o pattern é `^\d{1}\.\d{6}$`, com 6 casas. A base não diz qual prevalece.
- `otherCredits`: `SAQUE_A_CREDITO`, `PAGAMENTOS_CONTAS`, `OUTROS`.
- `rewardProgramInfo` só quando `hasRewardProgram` for true.
- Bandeira fora da lista: o enum é `OUTRAS`, embora a restrição escreva "OUTROS".

### Modalidades de crédito

| API | `type` |
|---|---|
| loans PF | `EMPRESTIMO_CREDITO_PESSOAL_CONSIGNADO`, `EMPRESTIMO_CREDITO_PESSOAL_SEM_CONSIGNACAO`, `EMPRESTIMO_HOME_EQUITY`, `EMPRESTIMO_MICROCREDITO_PRODUTIVO_ORIENTADO`, `EMPRESTIMO_CHEQUE_ESPECIAL`, `EMPRESTIMO_CONTA_GARANTIDA` |
| loans PJ | `EMPRESTIMO_MICROCREDITO_PRODUTIVO_ORIENTADO`, `EMPRESTIMO_CHEQUE_ESPECIAL`, `EMPRESTIMO_CONTA_GARANTIDA`, `EMPRESTIMO_CAPITAL_GIRO_PRAZO_VENCIMENTO_ATE_365_DIAS`, `EMPRESTIMO_CAPITAL_GIRO_PRAZO_VENCIMENTO_SUPERIOR_365_DIAS`, `EMPRESTIMO_CAPITAL_GIRO_ROTATIVO` |
| financings | `FINANCIAMENTO_AQUISICAO_BENS_VEICULOS_AUTOMOTORES`, `FINANCIAMENTO_AQUISICAO_BENS_OUTROS_BENS`, `FINANCIAMENTO_MICROCREDITO`, `FINANCIAMENTO_RURAL_CUSTEIO`, `FINANCIAMENTO_RURAL_INVESTIMENTO`, `FINANCIAMENTO_RURAL_COMERCIALIZACAO`, `FINANCIAMENTO_RURAL_INDUSTRIALIZACAO`, `FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFH`, `FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFI` |
| invoicefinancings | `DESCONTO_DUPLICATAS`, `DESCONTO_CHEQUES`, `ANTECIPACAO_FATURA_CARTAO_CREDITO`, `OUTROS_DIREITOS_CREDITORIOS_DESCONTADOS`, `OUTROS_TITULOS_DESCONTADOS` |

Os nomes diferem dos `productSubType` de Dados do Cliente (`CREDITO_PESSOAL_COM_CONSIGNACAO` lá, `EMPRESTIMO_CREDITO_PESSOAL_CONSIGNADO` aqui).

`requiredWarranties`: `CESSAO_DIREITOS_CREDITORIOS`, `CAUCAO`, `PENHOR`, `ALIENACAO_FIDUCIARIA`, `HIPOTECA`, `OPERACOES_GARANTIDAS_PELO_GOVERNO`, `OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS`, `SEGUROS_ASSEMELHADOS`, `GARANTIA_FIDEJUSSORIA`, `BENS_ARRENDADOS`, `GARANTIAS_INTERNACIONAIS`, `OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES`, `ACORDOS_COMPENSACAO`, `NAO_EXIGE_GARANTIA`.
`interestRates`: de 1 a 20 itens em loans, financings e invoicefinancings; opcional em unarranged.

## Campos regulatórios

Cada API de produto tem página com os campos exigidos pela regulação, por exemplo `conhecimento/docs/da/da-api-contas/campos-regulatorios-da-contas.md`, `conhecimento/docs/da/da-api-cartao-de-credito/campos-regulatorios-da-cartao-de-credito.md`, `conhecimento/docs/da/da-api-emprestimos/campos-regulatorios-da-emprestimos.md`, `conhecimento/docs/da/da-api-financiamentos/campos-regulatorios-da-financiamentos.md`.
"Regulatório" e "required no swagger" são coisas distintas: ver `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md`.
