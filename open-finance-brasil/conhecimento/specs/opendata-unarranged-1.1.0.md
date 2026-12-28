# API OpenData Unarranged Account Overdraft do Open Finance Brasil​ — 1.1.0

Fonte: `conhecimento/openapi/opendata-unarranged/1.1.0.yaml`

## Descrição geral

A API descrita neste documento é referente as API Unarranged Account Overdraft da fase OpenData do Open Finance Brasil.

Servidores: http://api.banco.com.br/open-banking/opendata-unarranged/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personal-unarranged-account-overdraft` | Obtém a lista de adiantamento de depositante de Pessoa Natural. |
| GET | `/business-unarranged-account-overdraft` | Obtém a lista de adiantamento de depositante de Pessoa Jurídica. |

## GET /personal-unarranged-account-overdraft

Obtém a lista de adiantamento de depositante de Pessoa Natural.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de adiantamento de depositante de pessoa natural obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Adiantamento a Depositantes. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].fees` | object | sim |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.priorityServices` | array<object> | não | `minItems=1 maxItems=20` |  | Lista das Tarifas cobradas sobre Serviços Prioritários |
| `data[].fees.priorityServices[].name` | string | sim | `default=CONCESSAO_ADIANTAMENTO_DEPOSITANTE` | CONCESSAO_ADIANTAMENTO_DEPOSITANTE | Nome da Tarifa cobrada sobre Serviço que incide sobre Adiantamento a depositante, para pessoa jurídica. |
| `data[].fees.priorityServices[].code` | string | sim | `default=ADIANT_DEPOSITANTE` | ADIANT_DEPOSITANTE | Sigla de identificação do serviço relacionado à Modalidade de Adiantamento a depositante, para pessoa jurídica. |
| `data[].fees.priorityServices[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fato gerador de cobrança que incide sobre a Modalidade de Adiantamento a depositante informada, para pessoa jurídica. |
| `data[].fees.priorityServices[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | lista das faixas dos  valores de tarfas cobradas |
| `data[].fees.priorityServices[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.priorityServices[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00' (representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92. O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.priorityServices[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.priorityServices[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.priorityServices[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.priorityServices[].minimum` | object | sim |  |  |  |
| `data[].fees.priorityServices[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.priorityServices[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.priorityServices[].maximum` | object | sim |  |  |  |
| `data[].fees.priorityServices[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.priorityServices[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].interestRates` | array<object> | não | `minItems=1` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista  das faixas de cobrança da taxa efetiva de remuneração. |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado. Ex: 0.087000 = 8,7%.<br>Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o crédito contratado A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o crédito contratado A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].termsConditions` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para informar as condições contratuais relativas à Modalidade de Adiantamento a depositante para pessoa natural. Pode ser informada a URL referente ao endereço onde constam as condições informadas. Endereço eletrônico de acesso ao canal. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 404

O recurso solicitado não existe ou não foi implementado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite global de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta default

\-

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /business-unarranged-account-overdraft

Obtém a lista de adiantamento de depositante de Pessoa Jurídica.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de adiantamento de depositante de pessoa jurídica obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Adiantamento a Depositantes. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].fees` | object | sim |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | não | `minItems=1 maxItems=31` |  | Lista das Tarifas cobradas sobre Serviços Prioritários |
| `data[].fees.services[].name` | string | sim | `default=CONCESSAO_ADIANTAMENTO_DEPOSITANTE` | CONCESSAO_ADIANTAMENTO_DEPOSITANTE | Nome da Tarifa cobrada sobre Serviço que incide sobre Adiantamento a depositante, para pessoa jurídica. |
| `data[].fees.services[].code` | string | sim | `default=ADIANT_DEPOSITANTE` | ADIANT_DEPOSITANTE | Sigla de identificação do serviço relacionado à Modalidade de Adiantamento a depositante, para pessoa jurídica. |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fato gerador de cobrança que incide sobre a Modalidade de Adiantamento a depositante informada, para pessoa jurídica. |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | lista das faixas dos  valores de tarfas cobradas |
| `data[].fees.services[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.services[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00' (representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92. O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.services[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.services[].minimum` | object | sim |  |  |  |
| `data[].fees.services[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].maximum` | object | sim |  |  |  |
| `data[].fees.services[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].interestRates` | array<object> | não | `minItems=1 maxItems=20` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista  das faixas de cobrança da taxa efetiva de remuneração. |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado. Ex: 0.087000 = 8,7%.<br>Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o crédito contratado A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o crédito contratado A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].termsConditions` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para informar as condições contratuais relativas à Modalidade de Adiantamento a depositante para pessoa natural. Pode ser informada a URL referente ao endereço onde constam as condições informadas. Endereço eletrônico de acesso ao canal. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /personal-unarranged-account-overdraft 400`

### Resposta 404: igual à de `GET /personal-unarranged-account-overdraft 404`

### Resposta 405: igual à de `GET /personal-unarranged-account-overdraft 405`

### Resposta 429: igual à de `GET /personal-unarranged-account-overdraft 429`

### Resposta 500: igual à de `GET /personal-unarranged-account-overdraft 500`

### Resposta 504: igual à de `GET /personal-unarranged-account-overdraft 504`

### Resposta 529: igual à de `GET /personal-unarranged-account-overdraft 529`

### Resposta default: igual à de `GET /personal-unarranged-account-overdraft default`

