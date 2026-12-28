# API OpenData Financings do Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/opendata-financings/1.1.0.yaml`

## Descrição geral

A API descrita neste documento é referente as API Financings da fase OpenData do Open Finance Brasil.

Servidores: http://api.banco.com.br/open-banking/opendata-financings/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personal-financings` | Obtém a lista de Financiamentos de Pessoa Natural. |
| GET | `/business-financings` | Obtém a lista de Financiamentos de Pessoa Jurídica. |

## GET /personal-financings

Obtém a lista de Financiamentos de Pessoa Natural

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de financiamentos de pessoa natural obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Financiamentos. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca selecionada pelas Organizações |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].type` | string | sim |  | FINANCIAMENTO_AQUISICAO_BENS_VEICULOS_AUTOMOTORES, FINANCIAMENTO_AQUISICAO_BENS_OUTROS_BENS, FINANCIAMENTO_MICROCREDITO, FINANCIAMENTO_RURAL_CUSTEIO, FINANCIAMENTO_RURAL_INVESTIMENTO, FINANCIAMENTO_RURAL_COMERCIALIZACAO, FINANCIAMENTO_RURAL_INDUSTRIALIZACAO, FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFH, FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFI | Modalidades de financiamentos ofertados para pessoas naturais, conforme Circular 4015-Bacen. Segundo cartilha do Bacen: Financiamento é um contrato entre o cliente e uma instituição financeira, mas com, destinação específica como para a aquisição de veículo ou de bem imóvel, que funcionam como garantia para o crédito concedido |
| `data[].fees` | object | sim |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | não | `minItems=1 maxItems=20` |  | Lista das Tarifas cobradas sobre Serviço.<br>Para melhor entendimento da regra de envio, verificar área do desenvolvedor na página de Dados Abertos a seção: tabela verdade com instruções de envio de dados por Instituições. |
| `data[].fees.services[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nomes das Tarifas cobradas sobre Serviços ofertados à Modalidade de Financiamento, para pessoa natural |
| `data[].fees.services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Sigla de identificação do serviço relacionado à Modalidade de Financiamento informada, para pessoa natural. Campo aberto |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatores geradores de cobrança que incidem sobre as Modalidades de Financiamentos, para pessoa natural. Campo Livre |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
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
| `data[].interestRates` | array<object> | sim | `minItems=1 maxItems=20` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado. Ex: 0.087000 = 8,7%.<br>Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o Financiamento contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o Financiamento contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].requiredWarranties` | array<string> | sim | `minItems=1 maxItems=14` | CESSAO_DIREITOS_CREDITORIOS, CAUCAO, PENHOR, ALIENACAO_FIDUCIARIA, HIPOTECA, OPERACOES_GARANTIDAS_PELO_GOVERNO, OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS, SEGUROS_ASSEMELHADOS, GARANTIA_FIDEJUSSORIA, BENS_ARRENDADOS, GARANTIAS_INTERNACIONAIS, OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES, ACORDOS_COMPENSACAO, NAO_EXIGE_GARANTIA | Relação de garantias exigidas, segundo documento 3040 do Bacen:<br>* `CESSAO_DIREITOS_CREDITORIOS`: o cedente transfere ao credor/cessionário a titularidade de direitos creditórios, até a liquidação da dívida. O credor/cessionário passa a recebê-los diretamente dos devedores e credita o produto da operação para o cedente na operação que originou a cessão, até a sua liquidação<br>* `CAUCAO`: garantia instituída sobre créditos do garantidor<br>* `PENHOR`: direito real que consiste na tradição de uma coisa móvel ou mobilizável, suscetível de alienação, realizada pelo devedor ou por terceiro ao credor, a fim de garantir o pagamento do débito<br>* `ALIENACAO_FIDUCIARIA`: transferência ao credor, ou fiduciário, da propriedade do bem<br>* `HIPOTECA`: direito real de garantia que afeta um bem imóvel para o cumprimento da obrigação<br>* `OPERACOES_GARANTIDAS_PELO_GOVERNO`: nas instâncias federal, estadual ou municipal<br>* `OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS`: as garantias reais não descritas como: cessão de direitos creditórios, caução, penhor, alienação fiduciária, hipoteca ou operação garantida pelo governo<br>* `SEGUROS_ASSEMELHADOS`: os seguros (e assemelhados) contratados para garantir o pagamento da operação em circunstâncias adversas<br>* `GARANTIA_FIDEJUSSORIA`: baseada na fidelidade do garantidor em cumprir as obrigações, caso o devedor não o faça<br>* `BENS_ARRENDADOS`: bem objeto do arrendamento financeiro<br>* `GARANTIAS_INTERNACIONAIS`: declarar se a garantia é mitigadora ou não, observados os critérios definidos pela Circular 3.644, de 4 de março de 2013<br>* `OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES`: declarar as garantias prestadas pelas entidades descritas no item 3. Informações de Garantias (i) do documento 3040 - Bacen<br>* `ACORDOS_COMPENSACAO`: operações que sejam abrangidas por acordos para a compensação e liquidação de obrigações no âmbito do SFN, nos termos da Resolução 3.263, de 24 de fevereiro de 2005<br>* `NAO_EXIGE_GARANTIA` |
| `data[].termsConditions` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para informar as condições contratuais relativas ao produto ou serviço informado. Pode ser informada a URL referente ao endereço onde constam as condições informadas. |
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


## GET /business-financings

Obtém a lista de Financiamentos de Pessoa Jurídica.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de financiamentos de pessoa jurídica obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Financiamentos. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca selecionada pelas Organizações |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].type` | string | sim |  | FINANCIAMENTO_AQUISICAO_BENS_VEICULOS_AUTOMOTORES, FINANCIAMENTO_AQUISICAO_BENS_OUTROS_BENS, FINANCIAMENTO_MICROCREDITO, FINANCIAMENTO_RURAL_CUSTEIO, FINANCIAMENTO_RURAL_INVESTIMENTO, FINANCIAMENTO_RURAL_COMERCIALIZACAO, FINANCIAMENTO_RURAL_INDUSTRIALIZACAO, FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFH, FINANCIAMENTO_IMOBILIARIO_SISTEMA_FINANCEIRO_HABITACAO_SFI | Modalidades de financiamentos ofertados para pessoas jurídicas, conforme Circular 4015-Bacen. Segundo cartilha do Bacen: Financiamento é um contrato entre o cliente e uma instituição financeira, mas com, destinação específica como para a aquisição de veículo ou de bem imóvel, que funcionam como garantia para o crédito concedido |
| `data[].fees` | object | sim |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | não | `minItems=1 maxItems=20` |  | Lista das Tarifas cobradas sobre Serviço.<br>Para melhor entendimento da regra de envio, verificar área do desenvolvedor na página de Dados Abertos a seção: tabela verdade com instruções de envio de dados por Instituições. |
| `data[].fees.services[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nomes das Tarifas cobradas sobre Serviços ofertados à Modalidade de Financiamento, para pessoa natural |
| `data[].fees.services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Sigla de identificação do serviço relacionado à Modalidade de Financiamento informada, para pessoa natural. Campo aberto |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatores geradores de cobrança que incidem sobre as Modalidades de Financiamentos, para pessoa natural. Campo Livre |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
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
| `data[].interestRates` | array<object> | sim | `minItems=1 maxItems=20` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado. Ex: 0.087000 = 8,7%.<br>Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o Financiamento contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o Financiamento contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].requiredWarranties` | array<string> | sim | `minItems=1 maxItems=14` | CESSAO_DIREITOS_CREDITORIOS, CAUCAO, PENHOR, ALIENACAO_FIDUCIARIA, HIPOTECA, OPERACOES_GARANTIDAS_PELO_GOVERNO, OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS, SEGUROS_ASSEMELHADOS, GARANTIA_FIDEJUSSORIA, BENS_ARRENDADOS, GARANTIAS_INTERNACIONAIS, OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES, ACORDOS_COMPENSACAO, NAO_EXIGE_GARANTIA | Relação de garantias exigidas, segundo documento 3040 do Bacen:<br>* `CESSAO_DIREITOS_CREDITORIOS`: o cedente transfere ao credor/cessionário a titularidade de direitos creditórios, até a liquidação da dívida. O credor/cessionário passa a recebê-los diretamente dos devedores e credita o produto da operação para o cedente na operação que originou a cessão, até a sua liquidação<br>* `CAUCAO`: garantia instituída sobre créditos do garantidor<br>* `PENHOR`: direito real que consiste na tradição de uma coisa móvel ou mobilizável, suscetível de alienação, realizada pelo devedor ou por terceiro ao credor, a fim de garantir o pagamento do débito<br>* `ALIENACAO_FIDUCIARIA`: transferência ao credor, ou fiduciário, da propriedade do bem<br>* `HIPOTECA`: direito real de garantia que afeta um bem imóvel para o cumprimento da obrigação<br>* `OPERACOES_GARANTIDAS_PELO_GOVERNO`: nas instâncias federal, estadual ou municipal<br>* `OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS`: as garantias reais não descritas como: cessão de direitos creditórios, caução, penhor, alienação fiduciária, hipoteca ou operação garantida pelo governo<br>* `SEGUROS_ASSEMELHADOS`: os seguros (e assemelhados) contratados para garantir o pagamento da operação em circunstâncias adversas<br>* `GARANTIA_FIDEJUSSORIA`: baseada na fidelidade do garantidor em cumprir as obrigações, caso o devedor não o faça<br>* `BENS_ARRENDADOS`: bem objeto do arrendamento financeiro<br>* `GARANTIAS_INTERNACIONAIS`: declarar se a garantia é mitigadora ou não, observados os critérios definidos pela Circular 3.644, de 4 de março de 2013<br>* `OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES`: declarar as garantias prestadas pelas entidades descritas no item 3. Informações de Garantias (i) do documento 3040 - Bacen<br>* `ACORDOS_COMPENSACAO`: operações que sejam abrangidas por acordos para a compensação e liquidação de obrigações no âmbito do SFN, nos termos da Resolução 3.263, de 24 de fevereiro de 2005<br>* `NAO_EXIGE_GARANTIA` |
| `data[].termsConditions` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para informar as condições contratuais relativas à Modalidade de Financiamentos para pessoa jurídica informada. Pode ser informada a URL referente ao endereço onde constam as condições informadas. Endereço eletrônico de acesso ao canal. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /personal-financings 400`

### Resposta 404: igual à de `GET /personal-financings 404`

### Resposta 405: igual à de `GET /personal-financings 405`

### Resposta 429: igual à de `GET /personal-financings 429`

### Resposta 500: igual à de `GET /personal-financings 500`

### Resposta 504: igual à de `GET /personal-financings 504`

### Resposta 529: igual à de `GET /personal-financings 529`

### Resposta default: igual à de `GET /personal-financings default`

