# Investimentos, câmbio, credenciamento, previdência, seguros e capitalização (Dados Abertos)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Páginas de 2026-04-17, salvo indicação. Todas sem autenticação.

## Investimentos (`/opendata-investments/v1`, 1.1.0)

Endpoints: `/funds`, `/bank-fixed-incomes`, `/credit-fixed-incomes`, `/variable-incomes`, `/treasure-titles`. Os nomes coincidem com os das APIs com consentimento; o que diferencia é o prefixo.

| Endpoint | `investmentType` |
|---|---|
| `/bank-fixed-incomes` | `CDB`, `RDB`, `LCI`, `LCA` |
| `/credit-fixed-incomes` | `DEBENTURES`, `CRI`, `CRA` |
| `/variable-incomes` | `ACOES`, `FUNDO_INDICES` |
| `/treasure-titles` | `TESOURO_DIRETO` |

- Mercado secundário não precisa ser compartilhado (`conhecimento/docs/da/da-api-investimentos/orientacoes-da-investimentos.md`).
- RV cobre ações à vista (ON, PN, UNIT) e ETFs.
- Fundos: `anbimaCategory` `RENDA_FIXA`, `ACOES`, `MULTIMERCADO`, `CAMBIAL`; `quotationTerm` e `paymentTerm` `DIAS_CORRIDOS`/`DIAS_UTEIS`; `fundQuotaType` `COTA_ABERTURA`/`COTA_FECHAMENTO`; `taxation` `CURTO_PRAZO`/`LONGO_PRAZO`/`VARIAVEL`; `performanceFee.method` `PASSIVO`/`ATIVO`/`AJUSTE`.
- Renda fixa: `redemptionTerm` `DIARIA`, `DATA_VENCIMENTO`, `DIARIA_PRAZO_CARENCIA`; `expirationPeriod` e `gracePeriod` `1_360`, `361_1080`, `1081+`.

### Distribuição das taxas
Conta por **operação** (todas entram, sem média por cliente). Faixas e mediana seguem o método geral.

| Indexador | Valor usado |
|---|---|
| CDI, DI, SELIC | percentual do indexador (RATE) |
| TR, IPCA, IGP_M, IGP_DI, INPC, BCP, TLC, OUTROS | cupom (SPREAD), só operações com 100% do indexador |
| PRE_FIXADO | cupom (ver o segundo conflito abaixo) |

**Conflito**, operação mista em CDI, DI ou SELIC (percentual mais spread): `conhecimento/docs/da/dados-abertos-da/_index.md` (2023-12-07) manda desprezar o spread **e considerar a operação**; a spec investments 1.1.0 (2026-04-17), na descrição de `indexer`, manda **ignorar a operação**. A base não diz qual prevalece.

**Conflito**, PRE_FIXADO com percentual do indexador diferente de 100%: a página geral (2023-12-07) manda, nos indexadores fora CDI, DI e SELIC, considerar o SPREAD "para operações cujo RATE = 100%" e desconsiderar as demais; o Exemplo 1 dela põe PRE_FIXADO nesse grupo (`conhecimento/assets/17367790/image-20230426-214459.png`). A spec investments 1.1.0 (2026-04-17) diz que "será utilizado apenas o cupom, mesmo que haja outro indexador misturado". A base não diz qual prevalece.

## Câmbio (`/opendata-exchange/v1`, 1.1.0)

Spec: `conhecimento/specs/exchange-1.1.0.md`. Não confundir com `exchanges` (plural, com consentimento).

### `/online-rates`
- Defasagem máxima de 5 minutos em relação aos canais digitais, para quem contrata ou informa taxa neles. As demais autorizadas podem seguir as janelas de consulta da PTAX.
- SLA de 1500 ms, frequência alta (o resto de Dados Abertos é 4000 ms).
- `disclaimer` é obrigatório: a taxa é informativa.
- `targetAudience`: `PESSOA_NATURAL`, `PESSOA_JURIDICA`, ou `PESSOA_NATURAL_JURIDICA` quando não há taxa diferenciada.

### `/vet-values`
- `rangeTransactionCategory`, em equivalente USD, com o texto literal: `0,01_200`, `200,01_500`, `500,01_1.000`, `1.000,01_3.000`, `3.000,01_10.000`, `10.000,01_30.000`, `30.000,01_100.000` (Instrução Normativa BCB 184). Vírgula decimal e ponto de milhar fazem parte do valor.
- 4 faixas por grupo; desconsiderar VET negativo; `operationRate` é percentual de operações.

Comuns: `deliveryForeignCurrency` `ESPECIE`, `CARTAO_PRE_PAGO`, `TELETRANSMISSAO_SWIFT`; `transactionType` `COMPRA`, `VENDA`.
`transactionCategory`: `COMERCIO_EXTERIOR`, `TRANSPORTE`, `SEGUROS`, `VIAGENS_INTERNACIONAIS`, `TRANSFERENCIAS_UNILATERAIS`, `SERVICOS_DIVERSOS`, `RENDAS_CAPITAIS`, `CAPITAIS_BRASILEIROS`, `CAPITAIS_ESTRANGEIROS`, `PRESTACAO_SERVICO_PAGAMENTO_OU_TRANSFERENCIA_INTERNACIONAL_EFX`.

## Credenciamento (`/opendata-acquiring-services/v1`, 1.1.0)

Endpoints `/personals` e `/businesses`. `feeName` `TAXA_DESCONTO_MODALIDADE_CREDITO` com `code` `MDR_CREDITO`; `TAXA_DESCONTO_MODALIDADE_DEBITO` com `MDR_DEBITO`. O percentual de clientes se chama `customerRate` (em contas é `customers.rate`).

## Previdência, seguros e capitalização (2.1.0)

Estrutura `data[].participant` + `data[].society.products[]`: `participant` traz as informações "relativas ao participante do produto de Open Finance"; `society` "representa a empresa regulada pela SUSEP que oferta produtos definidos em OPIN". A instituição divulga o produto **mesmo quando é de empresa parceira**. A interoperabilidade com o Open Insurance (OPIN, SUSEP) decorre da Resolução Conjunta n.º 5, Art. 1º; cada página traz o de-para de campos.

| API | Prefixo | Endpoints | Equivalente OPIN | Página |
|---|---|---|---|---|
| Previdência | `/opendata-pension/v2` | `/risk-coverages` | pension-plan | `conhecimento/docs/da/v2.1.0-da-previdencia/informacoes-gerais-da-previdencia-v2.1.0.md` |
| Previdência | `/opendata-pension/v2` | `/survival-coverages` | life-pension | idem |
| Seguros | `/opendata-insurance/v2` | `/personals` | person | `conhecimento/docs/da/v2.1.0-da-seguros/informacoes-gerais-da-seguros-v2.1.0.md` |
| Capitalização | `/opendata-capitalization/v2` | `/bonds` | capitalization-title | `conhecimento/docs/da/v2.1.0-da-titulos-de-capitalizac/informacoes-gerais-da-titulos-de-capitalizac.md` |

- Previdência, `/survival-coverages`: `type` `PGBL`, `PRGP`, `PAGP`, `PRSA`, `PRI`, `PDR`, `VGBL`, `VRGP`, `VAGP`, `VRSA`, `VRI`, `VDR`, `DEMAIS_PRODUTOS_PREVIDENCIA`; `segment` `SEGURO_PESSOAS`, `PREVIDENCIA`; `modality` `CONTRIBUICAO_VARIAVEL`, `BENEFICIO_DEFINIDO`.
- Previdência, `/risk-coverages`: `modality` `FUNERAL`, `PRESTAMISTA`, `VIAGEM`, `EDUCACIONAL`, `DOTAL`, `ACIDENTES_PESSOAIS`, `VIDA`, `PERDA_CERTIFICADO_HABILITACAO_VOO`, `DOENCAS_GRAVES_DOENCA_TERMINAL`, `DESEMPREGO_PERDA_RENDA`, `EVENTOS_ALEATORIOS`, `PECULIO`, `PENSAO_PRAZO_CERTO`, `PENSAO_MENORES_21`, `PENSAO_MENORES_24`, `PENSAO_CONJUGE_VITALICIA`, `PENSAO_CONJUGE_TEMPORARIA`.
- Capitalização, `modality`: `TRADICIONAL`, `INSTRUMENTO_GARANTIA`, `COMPRA_PROGRAMADA`, `POPULAR`, `INCENTIVO`, `FILANTROPIA_PREMIAVEL`; `costType` `PAGAMENTO_UNICO`, `PAGAMENTO_MENSAL`, `PAGAMENTO_PERIODICO`.

### Literais irregulares
- Capitalização: a periodicidade usa `DIARIO`, mas `draws.timeInterval` usa `DIÁRIO`, com acento.
- Índice de preços: `IGP_M` em um campo e `IGPM` em outro, inclusive dentro da mesma API de previdência (`updateIndexes` x `premiumUpdateIndex`).
- Seguros: o campo se chama `paymentMethodAdittionalInfo`; a opção residual de frequência é `OUTRA`; `IPCA-IBGE` e `IPCA` coexistem, assim como `IGPM-FGV` e `IGP_M`.
- A página de seguros descreve `GET /personals` como "Lista de todos os títulos de capitalização de uma instituição".
- `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` lista SLA para `/automotives` e `/homes` em seguros; a spec 2.1.0 só tem `/personals`.
