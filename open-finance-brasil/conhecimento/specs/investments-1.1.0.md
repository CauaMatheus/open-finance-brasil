# API Investments - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/investments/1.1.0.yaml`

## Descrição geral

Estas APIs visam o compartilhamento de dados sobre Investimentos e suas
características entre as Instituições Financeiras participantes do Open Finance Brasil

Servidores: https://api.banco.com.br/open-banking/opendata-investments/v1, https://apih.banco.com.br/open-banking/opendata-investments/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/funds` | Conjunto de informações dos Fundos de Investimentos |
| GET | `/bank-fixed-incomes` | Conjunto de informações de produtos de Renda Fixa Bancária (CDB, RDB, LCI e LCA) |
| GET | `/credit-fixed-incomes` | Conjunto de informações de produtos de Renda Fixa Crédito (Debênture, CRI e CRA) |
| GET | `/variable-incomes` | Conjunto de informações de produtos de Renda Variável (Ações e Fundos de Índices) |
| GET | `/treasure-titles` | Conjunto de informações de Títulos do Tesouro Direto |

## GET /funds

Método para obter a lista de Fundos de Investimentos

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de fundos de investimentos obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].name` | string | sim | `maxLength=250 pattern=[\w\W\s]*` |  | Nome oficial do fundo de investimento. |
| `data[].cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do fundo de investimento. |
| `data[].isinCode` | string | não | `minLength=12 maxLength=12 pattern=^[A-Z]{2}([A-Z0-9]){9}\d{1}$` |  | Código universal que identifica cada valor mobiliário ou instrumento financeiro, conforme Norma ISO 6166.<br><br>DEFINIÇÃO&#58;O ISIN (International Securities Identification Number) é um código que identifica um valor mobiliário, conforme a norma ISO 6166.<br>ESTRUTURA<br>O ISIN é um código alfanumérico que possui 12 caracteres com a seguinte estrutura&#58;<ul><li>um prefixo, composto de 2 caracteres alfa, que identifica o código do país (Norma ISO 3166);</li><li>o número básico, composto de 9 caracteres alfabéticos ou numéricos em sua extensão;</li><li>um dígito numérico de controle.</li></ul> |
| `data[].admin` | object | sim |  |  |  |
| `data[].admin.name` | string | sim | `maxLength=100 pattern=[\w\W\s]*` |  | Razão social da pessoa jurídica autorizada pela CVM para o exercício de administrador de carteiras de valores mobiliários e responsável pela administração do fundo. |
| `data[].admin.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do administrador. |
| `data[].fundManager` | object | sim |  |  |  |
| `data[].fundManager.name` | string | sim | `maxLength=100 pattern=[\w\W\s]*` |  | Pessoa natural ou jurídica responsável pela gestão profissional dos ativos da carteira de valores mobiliários autorizado pela CVM. |
| `data[].fundManager.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do gestor do fundo de investimento. |
| `data[].anbimaCategory` | string | sim |  | RENDA_FIXA, ACOES, MULTIMERCADO, CAMBIAL | Conforme classificação ANBIMA<br>– Renda Fixa<br>– Ações<br>– Multimercado<br>– Cambial |
| `data[].fees` | object | sim |  |  |  |
| `data[].fees.maxAdminFee` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa máxima cobrada para remunerar o administrador e os demais prestadores de serviços do fundo. Caso não haja a difererença de Máximo e Mínimo, considerar a taxa de administração do fundo. |
| `data[].fees.entryFee` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa cobrada no momento da aplicação, que incide sobre o valor investido no fundo. |
| `data[].fees.performanceFee` | object | não |  |  |  |
| `data[].fees.performanceFee.method` | string | não |  | PASSIVO, ATIVO, AJUSTE | Metodologia do campo para taxa de performance.<br><ol><li>Passivo</li><li>Ativo</li><li>Ajuste</li></ol> |
| `data[].fees.performanceFee.benchmark` | string | não |  | CDI, IBOVESPA_FECHAMENTO, IBOVESPA, IMA_B, IBRX, IPCA, IMA_B_5, DOLAR_PTAX, IBRX_100, TAXA_SELIC, IMA_B_5_PLUS, IBOVESPA_MEDIO, IRF_M, IMA_GERAL, INPC, IGP_M, SMLL_SMALL_CAP, IDA_IPCA, ISE, IRF_M_1, IBRX_50, IDIV_DIVIDENDOS, IFIX, GLOBAL_BDRX, IMA_S, IDKA_IPCA_2A, IRF_M_1_PLUS, OUTROS | Índice utilizado como referência para avaliação de desempenho do fundo de investimento.<br><br>Em linha com padronização na listagem de fundos da ANBIMA, com opção “outros”, permitindo campo livre caso a opção não seja previamente fornecida. Listagem de benchmark disponível no link https://data.anbima.com.br/fundos , opção Características > Benchmark |
| `data[].fees.performanceFee.benchmarkAdditionalInfo` | string | não |  |  | Campo a ser preenchido pelas participantes quando houver ‘Outros’ no campo ‘Taxa de Performance - Benchmark’. |
| `data[].fees.performanceFee.amount` | string | não | `minLength=3 maxLength=8 pattern=^\d{1}\.\d{1,6}$` |  | Taxa cobrada do fundo em função de resultado conforme regras dispostas no regulamento do fundo. |
| `data[].fees.exitFee` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa paga pelo cotista ao resgatar recursos de um fundo. |
| `data[].generalConditions` | object | sim |  |  |  |
| `data[].generalConditions.minimumAmount` | object | sim |  |  |  |
| `data[].generalConditions.minimumAmount.value` | string | sim | `minLength=4 maxLength=19 pattern=^\d{1,16}\.\d{2}$` |  | Valor mínimo do primeiro aporte. |
| `data[].generalConditions.minimumAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].generalConditions.redemption` | object | sim |  |  |  |
| `data[].generalConditions.redemption.quotationDays` | integer | sim | `format=int32 minimum=0 maximum=2147483647` |  | Prazo máximo em dias indicado no regulamento do fundo para a conversão das cotas em dinheiro. |
| `data[].generalConditions.redemption.quotationTerm` | string | sim |  | DIAS_CORRIDOS, DIAS_UTEIS | Período em dias corridos ou dias úteis do prazo de cotização.<br><br><ol><li>Dias corridos</li><li>Dias úteis</li></ol> |
| `data[].generalConditions.redemption.paymentDays` | integer | sim | `format=int32 minimum=0 maximum=2147483647` |  | Prazo máximo em dias do efetivo pagamento, pelo fundo, do valor líquido devido ao cotista que efetuou pedido de resgate. |
| `data[].generalConditions.redemption.paymentTerm` | string | sim |  | DIAS_CORRIDOS, DIAS_UTEIS | Período em dias corridos ou dias úteis do prazo de cotização.<br><br><ol><li>Dias corridos</li><li>Dias úteis</li></ol> |
| `data[].generalConditions.redemption.graceDays` | integer | não | `format=int32 minimum=0 maximum=2147483647` |  | Estabelece um período em quantidade de dias corridos em que o investidor não pode resgatar os recursos aplicados no fundo. Caso ocorra resgate antes do período, o investidor perderá a rentabilidade do período. Caso não exista, não informe o campo. |
| `data[].generalConditions.application` | object | sim |  |  |  |
| `data[].generalConditions.application.quotationDays` | integer | sim | `format=int32 minimum=0 maximum=2147483647` |  | Prazo em dias indicado no regulamento do fundo para a conversão do dinheiro em cotas do fundo. |
| `data[].generalConditions.application.quotationTerm` | string | sim |  | DIAS_CORRIDOS, DIAS_UTEIS | Período em dias corridos ou dias úteis do prazo de cotização.<br><br><ol><li>Dias corridos</li><li>Dias úteis</li></ol> |
| `data[].generalConditions.fundQuotaType` | string | sim |  | COTA_ABERTURA, COTA_FECHAMENTO | Referente a incidência de tributos sobre o produto de investimento&#58;<br><br><ol><li>Cota de abertura</li><li>Cota de fechamento</li></ol> |
| `data[].taxation` | string | sim |  | CURTO_PRAZO, LONGO_PRAZO, VARIAVEL | Indica o tipo de tributação, podendo ser&#58;<br><ol><li>Curto prazo</li><li>Longo prazo</li><li>Variável</li></ol> |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 404

O recurso solicitado não existe ou não foi implementado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /bank-fixed-incomes

Método para obter a lista de produtos de Renda Fixa Bancária (CDB, RDB, LCI e LCA)

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de produtos de renda fixa bancária obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].issuerInstitutionCnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da instituição emissora. |
| `data[].issuerInstitutionName` | string | sim | `minLength=1 maxLength=250 pattern=\w+\W*` |  | Nome da instituição emissora. |
| `data[].investmentType` | string | sim |  | CDB, RDB, LCI, LCA | Especificação do ativo em questão.<br><ol><li>CDB</li><li>RDB</li><li>LCI</li><li>LCA</li></ol> |
| `data[].index` | object | sim |  |  |  |
| `data[].index.indexer` | string | sim |  | CDI, DI, TR, IPCA, IGP_M, IGP_DI, INPC, BCP, TLC, SELIC, PRE_FIXADO, OUTROS | – Qualquer operação com taxa mista em CDI, DI, SELIC deverá ser ignorada - serão consideradas apenas taxas sem cupom<br>– No caso do pré-fixado será utilizado apenas o cupom, mesmo que haja outro indexador misturado<br>– No caso de TR, IPCA, IGP_M, IGP_DI, INPC, BCP, TLC E OUTROS, o cálculo será feito em cima do cupom (mesmo que ele seja zero), desconsiderando as operações que tenham indexador diferente de 100%<br>Regras de cálculo por indexador<br>▪ CDI = % DO CDI<br>▪ DI = % DO DI<br>▪ TR = TR + CUPOM<br>▪ IPCA = IPCA + CUPOM<br>▪ IGP_M = IGP_M + CUPOM<br>▪ IGP_DI = IGP_DI + CUPOM<br>▪ INPC = INPC + CUPOM<br>▪ BCP = BCP + CUPOM<br>▪ TLC = TLC + CUPOM<br>▪ SELIC = % DO SELIC<br>▪ PRE_FIXADO = CUPOM<br>▪ OUTROS = Indexador + Cupom |
| `data[].index.indexerAdditionalInfo` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Campo livre para preenchimento das informações adicionais referente ao encargo.<br>[Restrição] Obrigatório quando "indexer" for igual 'OUTROS'. |
| `data[].index.issueRemunerationRate` | object | sim |  |  | Distribuição por frequência. |
| `data[].index.issueRemunerationRate.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].index.issueRemunerationRate.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].index.issueRemunerationRate.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].index.issueRemunerationRate.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].index.issueRemunerationRate.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].index.issueRemunerationRate.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].investmentConditions` | object | sim |  |  |  |
| `data[].investmentConditions.minimumAmount` | string | sim | `minLength=4 maxLength=19 pattern=^\d{1,16}\.\d{2}$` |  | Valor mínimo de aplicação no ativo. |
| `data[].investmentConditions.redemptionTerm` | string | sim |  | DIARIA, DATA_VENCIMENTO, DIARIA_PRAZO_CARENCIA | Capacidade de conversão do título em dinheiro (resgate ou recompra).<br><br><ol><li>diária</li><li>na data de vencimento</li><li>diária após prazo de carência</li></ol> |
| `data[].investmentConditions.expirationPeriod` | string | sim |  | 1_360, 361_1080, 1081+ | Faixa de valores para prazos de vencimento e carência. |
| `data[].investmentConditions.gracePeriod` | string | sim |  | 1_360, 361_1080, 1081+ | Faixa de valores para prazos de vencimento e carência. |
| `data[].targetAudience` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Público alvo (PESSOA_NATURAL ou PESSOA_JURIDICA). |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /funds 400`

### Resposta 404: igual à de `GET /funds 404`

### Resposta 405: igual à de `GET /funds 405`

### Resposta 429: igual à de `GET /funds 429`

### Resposta 500: igual à de `GET /funds 500`

### Resposta 529: igual à de `GET /funds 529`


## GET /credit-fixed-incomes

Método para obter a lista de produtos de Renda Fixa Crédito (Debênture, CRI e CRA)

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de produtos de renda fixa crédito obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].investmentType` | string | sim |  | DEBENTURES, CRI, CRA | Especifica o tipo de ativo negociado&#58;<br><br><ol><li>Debêntures</li><li>CRI</li><li>CRA</li></ol> |
| `data[].custodyFee` | object | sim |  |  | Distribuição por frequência. |
| `data[].custodyFee.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].custodyFee.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].custodyFee.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].custodyFee.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].custodyFee.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].custodyFee.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].loadingRate` | object | sim |  |  | Distribuição por frequência. |
| `data[].loadingRate.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].loadingRate.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].loadingRate.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].loadingRate.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].loadingRate.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].loadingRate.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].targetAudience` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Público alvo (PESSOA_NATURAL ou PESSOA_JURIDICA). |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /funds 400`

### Resposta 404: igual à de `GET /funds 404`

### Resposta 405: igual à de `GET /funds 405`

### Resposta 429: igual à de `GET /funds 429`

### Resposta 500: igual à de `GET /funds 500`

### Resposta 529: igual à de `GET /funds 529`


## GET /variable-incomes

Método para obter a lista de informações de produtos de Renda Variável (Ações e Fundos de Índices)

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de produtos de renda variável obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].investmentType` | string | sim |  | ACOES, FUNDO_INDICES | Especifica o tipo de ativo negociado&#58;<br><br><ol><li>Ações</li><li>Fundo de índices</li></ol> |
| `data[].custodyFee` | object | sim |  |  | Distribuição por frequência. |
| `data[].custodyFee.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].custodyFee.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].custodyFee.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].custodyFee.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].custodyFee.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].custodyFee.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].loadingRate` | object | sim |  |  | Distribuição por frequência. |
| `data[].loadingRate.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].loadingRate.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].loadingRate.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].loadingRate.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].loadingRate.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].loadingRate.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].targetAudience` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Público alvo (PESSOA_NATURAL ou PESSOA_JURIDICA). |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /funds 400`

### Resposta 404: igual à de `GET /funds 404`

### Resposta 405: igual à de `GET /funds 405`

### Resposta 429: igual à de `GET /funds 429`

### Resposta 500: igual à de `GET /funds 500`

### Resposta 529: igual à de `GET /funds 529`


## GET /treasure-titles

Método para obter informações de Títulos do Tesouro Direto

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de títulos do tesouro direto obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].investmentType` | string | sim |  | TESOURO_DIRETO | Especifica o tipo de ativo negociado&#58;<br><br><ol><li>Tesouro direto</li></ol> |
| `data[].custodyFee` | object | sim |  |  | Distribuição por frequência. |
| `data[].custodyFee.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].custodyFee.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].custodyFee.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].custodyFee.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].custodyFee.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].custodyFee.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `data[].loadingRate` | object | sim |  |  | Distribuição por frequência. |
| `data[].loadingRate.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].loadingRate.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].loadingRate.prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana. |
| `data[].loadingRate.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de operação. |
| `data[].loadingRate.minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo. |
| `data[].loadingRate.maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /funds 400`

### Resposta 404: igual à de `GET /funds 404`

### Resposta 405: igual à de `GET /funds 405`

### Resposta 429: igual à de `GET /funds 429`

### Resposta 500: igual à de `GET /funds 500`

### Resposta 529: igual à de `GET /funds 529`

