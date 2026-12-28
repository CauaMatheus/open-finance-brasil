# API OpenData Loans do Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/opendata-loans/1.1.0.yaml`

## Descrição geral

A API descrita neste documento é referente as API Loans da fase OpenData do Open Finance Brasil.

Servidores: http://api.banco.com.br/open-banking/opendata-loans/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personal-loans` | Obtém dados sobre empréstimos pessoa natural |
| GET | `/business-loans` | Obtém dados sobre empréstimos pessoa jurídica |

## GET /personal-loans

Obtém dados sobre empréstimos pessoa natural

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados sobre empréstimos pessoa natural obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Empréstimos. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela comercialização dos produtos e serviços |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. |
| `data[].type` | string | sim |  | EMPRESTIMO_CREDITO_PESSOAL_CONSIGNADO, EMPRESTIMO_CREDITO_PESSOAL_SEM_CONSIGNACAO, EMPRESTIMO_HOME_EQUITY, EMPRESTIMO_MICROCREDITO_PRODUTIVO_ORIENTADO, EMPRESTIMO_CHEQUE_ESPECIAL, EMPRESTIMO_CONTA_GARANTIDA | Modalidades de empréstimos ofertados para pessoa Natural, conforme Circular 4015-Bacen. Segundo cartilha do Bacen: Empréstimo é um contrato entre o cliente e uma instituição financeira (banco, cooperativa de crédito, caixa econômica) pelo qual o cliente recebe uma quantia em dinheiro que deverá ser devolvida em prazo determinado, acrescida dos juros acertados. Os recursos obtidos no empréstimo não tem destinação específica.<br>* `EMPRESTIMO_CREDITO_PESSOAL_CONSIGNADO` -  operações de crédito com retenção de parcela do salário ou benefício do tomador, para o pagamento das prestações do empréstimo – desconto em folha de pagamento – nos termos da legislação em vigor<br>* `EMPRESTIMO_CREDITO_PESSOAL_SEM_CONSIGNACAO` - operações de empréstimos às pessoa natural, sem vinculação com aquisição de bem ou serviço e sem retenção de parcela do salário ou benefício do tomador para o pagamento das prestações do empréstimo<br>* `EMPRESTIMO_HOME_EQUITY` - empréstimos pessoa natural, garantidos por hipoteca ou por alienação fiduciária de bens imóveis residenciais, sem vinculação a aquisição de bens<br>* `EMPRESTIMO_MICROCREDITO_PRODUTIVO_ORIENTADO` - segundo PNMPO é o crédito concedido para financiamento das atividades produtivas, cuja metodologia será estabelecida em regulamento, observada a preferência do relacionamento direto com os empreendedores, admitido o uso de tecnologias digitais e eletrônicas que possam substituir o contato presencial<br>* `EMPRESTIMO_CHEQUE_ESPECIAL` - operações de crédito vinculadas à conta corrente, nas quais determinado limite de crédito é disponibilizado aos clientes para utilização de acordo com suas conveniências, sem necessidade de comunicação prévia à instituição financeira<br>* `EMPRESTIMO_CONTA_GARANTIDA` - operações de crédito rotativo, nas quais determinado limite de crédito é disponibilizado para utilização pelo cliente, através da simples movimentação da conta corrente e/ou solicitação formal à instituição financeira. As operações classificadas nessa modalidade não devem ter data definida para a amortização do saldo devedor, exceto a estabelecida para vigência do contrato |
| `data[].fees` | object | não |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | não | `minItems=1 maxItems=20` |  | Lista das Tarifas cobradas sobre Serviços.<br>Para melhor entendimento da regra de envio, verificar área do desenvolvedor na página de Dados Abertos a seção: tabela verdade com instruções de envio de dados por Instituições. |
| `data[].fees.services[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nomes das Tarifas cobradas sobre Serviços relacionados à Modalidade informada do Empréstimo para pessoa natural/jurídica. |
| `data[].fees.services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Sigla de identificação do serviço relacionado à Modalidade informada de Empréstimo para pessoa natural/jurídica. |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatores geradores de cobrança que incidem sobre as Modalidades informada de Empréstimos para pessoa natural/jurídica. |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
| `data[].fees.services[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.services[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00' (representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92. O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.services[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.services[].minimum` | object | sim |  |  |  |
| `data[].fees.services[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].maximum` | object | sim |  |  |  |
| `data[].fees.services[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].interestRates` | array<object> | sim | `minItems=1 maxItems=20` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista  das faixas de cobrança da taxa efetiva aplicada pela contratação de crédito |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado.<br>Ex: 0.087000 = 8,7%. Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o Empréstimo contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o Empréstimo contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].requiredWarranties` | array<string> | sim | `minItems=1 maxItems=14` | CESSAO_DIREITOS_CREDITORIOS, CAUCAO, PENHOR, ALIENACAO_FIDUCIARIA, HIPOTECA, OPERACOES_GARANTIDAS_PELO_GOVERNO, OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS, SEGUROS_ASSEMELHADOS, GARANTIA_FIDEJUSSORIA, BENS_ARRENDADOS, GARANTIAS_INTERNACIONAIS, OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES, ACORDOS_COMPENSACAO, NAO_EXIGE_GARANTIA | Lista das garantias exigidas |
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


## GET /business-loans

Obtém dados sobre empréstimos pessoa jurídica

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados sobre empréstimos pessoa jurídica obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Empréstimos. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela comercialização dos produtos e serviços |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. |
| `data[].type` | string | sim |  | EMPRESTIMO_MICROCREDITO_PRODUTIVO_ORIENTADO, EMPRESTIMO_CHEQUE_ESPECIAL, EMPRESTIMO_CONTA_GARANTIDA, EMPRESTIMO_CAPITAL_GIRO_PRAZO_VENCIMENTO_ATE_365_DIAS, EMPRESTIMO_CAPITAL_GIRO_PRAZO_VENCIMENTO_SUPERIOR_365_DIAS, EMPRESTIMO_CAPITAL_GIRO_ROTATIVO | Modalidades de empréstimos ofertados para pessoas Jurídicas, conforme Circular 4015-Bacen. Segundo cartilha do Bacen: Empréstimo é um contrato entre o cliente e uma instituição financeira (banco, cooperativa de crédito, caixa econômica) pelo qual o cliente recebe uma quantia em dinheiro que deverá ser devolvida em prazo determinado, acrescida dos juros acertados. Os recursos obtidos no empréstimo não tem destinação específica.<br>* Empréstimo-Microcrédito Produtivo Orientado - segundo PNMPO é o crédito concedido para financiamento das atividades produtivas, cuja metodologia será estabelecida em regulamento, observada a preferência do relacionamento direto com os empreendedores, admitido o uso de tecnologias digitais e eletrônicas que possam substituir o contato presencial<br>* Empréstimo-Cheque especial - operações de crédito vinculadas à conta corrente, nas quais determinado limite de crédito é disponibilizado aos clientes para utilização de acordo com suas conveniências, sem necessidade de comunicação prévia à instituição financeira<br>* Empréstimo-Conta garantida - operações de crédito rotativo, nas quais determinado limite de crédito é disponibilizado para utilização pelo cliente, através da simples movimentação da conta corrente e/ou solicitação formal à instituição financeira. As operações classificadas nessa modalidade não devem ter data definida para a amortização do saldo devedor, exceto a estabelecida para vigência do contrato<br>* Empréstimo-Capital de giro com prazo de vencimento até 365 dias: operações de crédito voltadas para o financiamento de curto prazo (igual ou inferior a 365 dias) das pessoas jurídicas, vinculadas às necessidades de capital de giro e a um contrato específico que estabeleça prazos, taxas e garantias<br>* Empréstimo-Capital de giro com prazo vencimento superior a 365 dias: operações de crédito voltadas para o financiamento de médio e longo prazo (superior a 365 dias) das pessoas jurídicas, vinculadas às necessidades de capital de giro e a um contrato específico que estabeleça prazos, taxas e garantias<br>* Empréstimo-Capital de giro rotativo: operações de crédito voltadas para o financiamento de capital de giro, vinculadas a um contrato que estabeleça linha de crédito rotativo, de forma que, à medida que a empresa devedora amortize os empréstimos já tomados, o limite disponível para utilização seja restituído, e amortizações com datas predeterminadas, podendo ser facultado ao devedor repactuar o fluxo de pagamentos ao longo da vigência do contrato |
| `data[].fees` | object | não |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | não | `minItems=1 maxItems=20` |  | Lista das Tarifas cobradas sobre Serviços.<br>Para melhor entendimento da regra de envio, verificar área do desenvolvedor na página de Dados Abertos a seção: tabela verdade com instruções de envio de dados por Instituições. |
| `data[].fees.services[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nomes das Tarifas cobradas sobre Serviços relacionados à Modalidade informada do Empréstimo para pessoa natural/jurídica. |
| `data[].fees.services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Sigla de identificação do serviço relacionado à Modalidade informada de Empréstimo para pessoa natural/jurídica. |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatores geradores de cobrança que incidem sobre as Modalidades informada de Empréstimos para pessoa natural/jurídica. |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  |  |
| `data[].fees.services[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.services[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00' (representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92. O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.services[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.services[].minimum` | object | sim |  |  |  |
| `data[].fees.services[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].maximum` | object | sim |  |  |  |
| `data[].fees.services[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas, devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].interestRates` | array<object> | sim | `minItems=1 maxItems=20` |  | Lista que traz o conjunto de informações necessárias para demonstrar a distribuição de frequências das taxas de juros remuneratórios da Modalidade de crédito |
| `data[].interestRates[].referentialRateIndexer` | string | sim |  | SEM_INDEXADOR_TAXA, PRE_FIXADO, POS_FIXADO_TR_TBF, POS_FIXADO_TJLP, POS_FIXADO_LIBOR, POS_FIXADO_TLP, OUTRAS_TAXAS_POS_FIXADAS, FLUTUANTES_CDI, FLUTUANTES_SELIC, OUTRAS_TAXAS_FLUTUANTES, INDICES_PRECOS_IGPM, INDICES_PRECOS_IPCA, INDICES_PRECOS_IPCC, OUTROS_INDICES_PRECO, CREDITO_RURAL_TCR_PRE, CREDITO_RURAL_TCR_POS, CREDITO_RURAL_TRFC_PRE, CREDITO_RURAL_TRFC_POS, OUTROS_INDEXADORES | Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040 |
| `data[].interestRates[].rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que representa o indexador Pós selecionado. Ex: 100% da TR = 1.000000 da TR, 90% da TR = 0.9000000.<br>Em casos em que não haja indexador, deve ser selecionado Sem Indexador no campo /referentialRateIndexe e representado o rate de 0.000000 (zero).<br>Em caso em que a taxa é somente Pré fixada, o rate também deverá ser colocado como 0.000000 (zero).<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem - Ex: 0.150000 = 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista  das faixas de cobrança da taxa efetiva aplicada pela contratação de crédito |
| `data[].interestRates[].applications[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas para cobrança da taxa efetiva aplicada pela contratação do crédito, no intervalo informado: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa. Segundo Normativa nº32 de 2020: 'Distribuição de frequência relativa dos valores de tarifas e taxas de juros cobrados dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana e o percentual de clientes em cada uma dessas faixas. |
| `data[].interestRates[].applications[].indexer` | object | sim |  |  |  |
| `data[].interestRates[].applications[].indexer.rate` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual que corresponde a mediana da taxa pré fixada cobrada do cliente pela contratação do crédito, no intervalo informado.<br>Ex: 0.087000 = 8,7%. Nos casos de produtos puramente pós fixados, as faixas 1,2, 3 e 4 deverão receber o valor 0.000000 (zero).<br>Nesse caso, o customers/rate deverá ser representado com 1.000000, ou seja, 100%.<br>A apuração pode acontecer com até 6 casas decimais. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1.000000 representa 100%). |
| `data[].interestRates[].applications[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].interestRates[].applications[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].interestRates[].minimumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual mínimo cobrado (taxa efetiva) no mês de referência, para o Empréstimo contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].interestRates[].maximumRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo cobrado (taxa efetiva) no mês de referência, para o Empréstimo contratado  A apuração pode acontecer com até 4 casas decimais. O preenchimento deve respeitar as 4 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%) |
| `data[].requiredWarranties` | array<string> | sim | `minItems=1 maxItems=14` | CESSAO_DIREITOS_CREDITORIOS, CAUCAO, PENHOR, ALIENACAO_FIDUCIARIA, HIPOTECA, OPERACOES_GARANTIDAS_PELO_GOVERNO, OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS, SEGUROS_ASSEMELHADOS, GARANTIA_FIDEJUSSORIA, BENS_ARRENDADOS, GARANTIAS_INTERNACIONAIS, OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES, ACORDOS_COMPENSACAO, NAO_EXIGE_GARANTIA | Lista das garantias exigidas |
| `data[].termsConditions` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para informar as condições contratuais relativas à Modalidade de Empréstimo para pessoa jurídica informada. Pode ser informada a URL referente ao endereço onde constam as condições informadas. Endereço eletrônico de acesso ao canal. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /personal-loans 400`

### Resposta 404: igual à de `GET /personal-loans 404`

### Resposta 405: igual à de `GET /personal-loans 405`

### Resposta 429: igual à de `GET /personal-loans 429`

### Resposta 500: igual à de `GET /personal-loans 500`

### Resposta 504: igual à de `GET /personal-loans 504`

### Resposta 529: igual à de `GET /personal-loans 529`

### Resposta default: igual à de `GET /personal-loans default`

