# API Credit Fixed Incomes - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/credit-fixed-incomes/1.1.0.yaml`

## Descrição geral

API de informações de operações de Renda Fixa Crédito do Open Finance Brasil – Fase 4. API que retorna informações de operações de investimento do tipo Renda Fixa Crédito (Debêntures, CRI/CRA) mantidas nas instituições transmissoras por seus clientes, incluindo dados como denominação do produto, rentabilidade, quantidade, prazos, saldos em posição do cliente e movimentações financeiras.
Não possui segregação entre pessoa natural e pessoa jurídica. Requer consentimento do cliente para todos os endpoints. A exposição se dará por cada operação de renda fixa contratada pelo cliente.

Servidores: https://api.banco.com.br/open-banking/credit-fixed-incomes/v1, https://apih.banco.com.br/open-banking/credit-fixed-incomes/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/investments` | Obtém a lista de operações de Renda Fixa Crédito mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento. |
| GET | `/investments/{investmentId}` | Obtém os dados da operação de Renda Fixa Crédito identificada por investmentId. |
| GET | `/investments/{investmentId}/balances` | Obtém a posição da operação de Renda Fixa Crédito identificada por investmentId. |
| GET | `/investments/{investmentId}/transactions` | Obtém as movimentações históricas (últimos 12 meses) da operação de Renda Fixa Crédito identificada por investmentId. |
| GET | `/investments/{investmentId}/transactions-current` | Obtém as movimentações recentes da operação de Renda Fixa Crédito identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6). |

## GET /investments

Obtém a lista de operações de Renda Fixa Crédito mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.        -

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, credit-fixed-incomes]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista de títulos de renda fixa crédito mantidos pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento |
| `data[].brandName` | string | sim | `maxLength=80 pattern=^[^\s](.*[^\s])?$` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara |
| `data[].investmentType` | string | sim |  | DEBENTURES, CRI, CRA | Especificação do ativo em questão (Debêntures, CRI ou CRA). |
| `data[].investmentId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URL da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta. |
| `meta` | object | sim |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 401

Cabeçalho de autenticação ausente/inválido ou token inválido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 403

O token tem escopo incorreto ou uma política de segurança foi violada

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 406

A solicitação continha um cabeçalho Accept diferente dos tipos de mídia permitidos ou um conjunto de caracteres diferente de UTF-8

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 422

A sintaxe da requisição esta correta, mas não foi possível processar as instruções presentes.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 423

Locked

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite global de requisições concorrentes foi atingido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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

### Resposta default

Erro inesperado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /investments/{investmentId}

Obtém os dados da operação de Renda Fixa Crédito identificada por investmentId.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, credit-fixed-incomes]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.issuerInstitutionCnpjNumber` | string | não | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da instituição emissora.<br>Caso a instituição tenha a informação, o envio será obrigatório. |
| `data.isinCode` | string | não | `maxLength=12 pattern=^[A-Z]{2}([A-Z0-9]){9}\d{1}$` |  | Código ISIN é um código universal que identifica cada valor mobiliário ou instrumento financeiro, conforme Norma ISO 6166. Caso a transmissora possua a informação o envio deste campo é obrigatório.<br>[Restrição] Deve ser preenchido nos casos em que o 'clearingCode' não seja preenchido. |
| `data.investmentType` | string | sim |  | DEBENTURES, CRI, CRA | Especificação do ativo em questão (Debêntures, CRI ou CRA). |
| `data.debtorCnpjNumber` | string | não | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do devedor. Caso a transmissora possua a informação para os produtos CRI e CRA, o envio deste campo é obrigatório. |
| `data.debtorName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome do devedor. Caso a transmissora possua a informação para os produtos CRI e CRA, o envio deste campo é obrigatório. |
| `data.taxExemptProduct` | string | sim |  | SIM, NAO | Indicador de um produto incentivado |
| `data.remuneration` | object | sim |  |  |  |
| `data.remuneration.preFixedRate` | string | não | `maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Valor da taxa de emissão do contrato.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver 'PRE_FIXADO' no campo 'indexer' ou quando se tratar de produto com remuneração híbrida. |
| `data.remuneration.postFixedIndexerPercentage` | string | não | `maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Percentual do indexador de emissão do contrato.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'indexer' for preenchido de forma diferente de 'PRE_FIXADO' ou quando se tratar de produto com remuneração híbrida. |
| `data.remuneration.rateType` | string | não |  | LINEAR, EXPONENCIAL | Tipo da taxa de remuneração<br>1. LINEAR<br>2. EXPONENCIAL<br>Caso a instituição tenha a informação, o envio será obrigatório. |
| `data.remuneration.ratePeriodicity` | string | não |  | MENSAL, ANUAL, DIARIO, SEMESTRAL | Periodicidade da taxa de remuneração (mensal, anual, diário, semestral).<br>Caso a instituição tenha a informação, o envio será obrigatório. |
| `data.remuneration.calculation` | string | não |  | DIAS_UTEIS, DIAS_CORRIDOS | Base de cálculo (dias úteis ou dias corridos).<br>1. dias úteis<br>2. dias corridos.<br>Caso a instituição tenha a informação, o envio será obrigatório. |
| `data.remuneration.indexer` | string | sim |  | CDI, DI, TR, IPCA, IGP_M, IGP_DI, INPC, BCP, TLC, SELIC, PRE_FIXADO, OUTROS | Índice utilizado como referência para a correção da rentabilidade e/ou rendimentos do ativo<br>1. CDI<br>2. DI<br>3. TR<br>4. IPCA<br>5. IGP_M<br>6. IGP_DI<br>7. INPC<br>8. BCP<br>10. TLC<br>11. SELIC<br>12. PRE_FIXADO<br>13. OUTROS |
| `data.remuneration.indexerAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Informações adicionais do indexador<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver 'Outros' no campo 'indexer'. |
| `data.issueUnitPrice` | object | sim |  |  |  |
| `data.issueUnitPrice.amount` | string | sim | `maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data.issueUnitPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.issueDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de emissão do título |
| `data.dueDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de vencimento do título |
| `data.voucherPaymentIndicator` | string | sim |  | SIM, NAO | Indicativo se há pagamento de cupom<br>1. Sim<br>2. Nao |
| `data.voucherPaymentPeriodicity` | string | não |  | MENSAL, TRIMESTRAL, SEMESTRAL, ANUAL, IRREGULAR, OUTROS | Em caso de haver pagamento de cupom, descrever a periodicidade (mensal, trimestral, semestral, anual, irregular e outros)<br>1. Mensal<br>2. Trimestral<br>3. Semestral<br>4. Anual<br>5. Irregular<br>6. Outros<br>[Restrição] Campo de preenchimento obrigatório pelos participantes quando houver 'SIM' no campo indicativo de pagamento de cupom 'voucherPaymentIndicator'. |
| `data.voucherPaymentPeriodicityAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Informações adicionais da periodicidade de pagamento de cupom<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver 'Outros' no campo 'voucherPaymentPeriodicity'. |
| `data.clearingCode` | string | não | `maxLength=30 pattern=[\w\W-]*` |  | Código de registro do ativo na Clearing. Caso a transmissora possua a informação o envio deste campo é obrigatório.<br>[Restrição] Deve ser preenchido nos casos em que o 'isinCode' não seja preenchido. |
| `data.purchaseDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de aquisição do cliente |
| `data.gracePeriodDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data até a qual o cliente não poderá resgatar antecipadamente seu investimento.<br>Caso a instituição tenha a informação, o envio será obrigatório. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URL da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /investments 400`

### Resposta 401: igual à de `GET /investments 401`

### Resposta 403: igual à de `GET /investments 403`

### Resposta 404: igual à de `GET /investments 404`

### Resposta 405: igual à de `GET /investments 405`

### Resposta 406: igual à de `GET /investments 406`

### Resposta 422: igual à de `GET /investments 422`

### Resposta 423: igual à de `GET /investments 423`

### Resposta 429: igual à de `GET /investments 429`

### Resposta 500: igual à de `GET /investments 500`

### Resposta 504: igual à de `GET /investments 504`

### Resposta 529: igual à de `GET /investments 529`

### Resposta default: igual à de `GET /investments default`


## GET /investments/{investmentId}/balances

Obtém a posição da operação de Renda Fixa Crédito identificada por investmentId.

Nos casos em que não houver posição para o investimento, ou seja, quantidade de ativos e valores monetários zerados, mas o mesmo ainda estiver no prazo de exposição (até 12 meses após a última movimentação), deve se retornar status code 200 e para o payload de retorno considerar os valores abaixo. Campos não obrigatórios não devem ser retornados: 

- Valores monetários: 0.00
- Quantidade de ativos: 0.00
- Data e hora da última posição: mesmo conteúdo do campo requestDateTime

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, credit-fixed-incomes]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.referenceDateTime` | string | sim | `format=date-time maxLength=20 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$)` |  | data e hora da última posição consolidada disponível a que se referem os dados transacionais do cliente disponíveis nos canais eletrônicos; Na representação data deve se considerar os minutos e segundos como zero (00:00:00Z) |
| `data.updatedUnitPrice` | object | sim |  |  | valor bruto unitário atualizado na data de referência; |
| `data.updatedUnitPrice.amount` | string | sim | `format=double minLength=4 maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data.updatedUnitPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.quantity` | string | sim | `format=double minLength=4 maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | quantidade de títulos detidos na data da posição do cliente |
| `data.grossAmount` | object | sim |  |  | valor do investimento que se refere a quantidade x PU atualizado na data de referência |
| `data.grossAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.grossAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.netAmount` | object | sim |  |  | valor do investimento atualizado na data de referência, posterior a dedução de impostos (IOF e IR) |
| `data.netAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.netAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.incomeTax` | object | sim |  |  | Valor do imposto de renda provisionado considerando a alíquota vigente na data de referência. |
| `data.incomeTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.incomeTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.financialTransactionTax` | object | sim |  |  | Valor do imposto (IOF) provisionado considerando a alíquota vigente na data de referência. |
| `data.financialTransactionTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.financialTransactionTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.blockedBalance` | object | sim |  |  | Valor não disponível para movimentação naquele momento por qualquer motivo (bloqueio judicial, bloqueio em garantia, entre outros). Prazo de carência não é considerado como bloqueio. |
| `data.blockedBalance.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.blockedBalance.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.purchaseUnitPrice` | object | sim |  |  | valor unitário negociado com o cliente na data de aquisição |
| `data.purchaseUnitPrice.amount` | string | sim | `format=double minLength=4 maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data.purchaseUnitPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.preFixedRate` | string | não | `minLength=8 maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Taxa de remuneração acordada com o cliente na contratação. Em casos de produtos progressivos, considerar a taxa máxima contratada.<br>É esperado que o preenchimento deste campo pelas participantes seja enviado conforme foi acordado no momento da contratação. |
| `data.postFixedIndexerPercentage` | string | não | `minLength=8 maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Percentual do indexador acordado com o cliente na contratação. Em casos de produtos progressivos, considerar a taxa máxima contratada.<br>É esperado que o preenchimento deste campo pelas participantes seja enviado conforme foi acordado no momento da contratação. |
| `data.fine` | object | não |  |  | Valor de multa devido ao atraso do pagamento acordado em contrato.<br>Caso a transmissora possua a informação, o envio deste campo é obrigatório. |
| `data.fine.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.fine.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.latePayment` | object | não |  |  | Valor de mora devido ao atraso do pagamento acordado em contrato.<br>Caso a transmissora possua a informação, o envio deste campo é obrigatório. |
| `data.latePayment.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.latePayment.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URL da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /investments 400`

### Resposta 401: igual à de `GET /investments 401`

### Resposta 403: igual à de `GET /investments 403`

### Resposta 404: igual à de `GET /investments 404`

### Resposta 405: igual à de `GET /investments 405`

### Resposta 406: igual à de `GET /investments 406`

### Resposta 422: igual à de `GET /investments 422`

### Resposta 423: igual à de `GET /investments 423`

### Resposta 429: igual à de `GET /investments 429`

### Resposta 500: igual à de `GET /investments 500`

### Resposta 504: igual à de `GET /investments 504`

### Resposta 529: igual à de `GET /investments 529`

### Resposta default: igual à de `GET /investments default`


## GET /investments/{investmentId}/transactions

Obtém as movimentações históricas (últimos 12 meses) da operação de Renda Fixa Crédito identificada por investmentId.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, credit-fixed-incomes]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem.<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo toTransactionDate. Caso os campo fromTransactionDate  e toTransactionDate não sejam enviados, deve ser assumido o dia atual como data padrão. |
| `toTransactionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem.<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo fromTransactionDate . Caso os campo fromTransactionDate  e toTransactionDate não sejam enviados, deve ser assumido o dia atual como data padrão. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  |  |
| `data[].type` | string | sim |  | ENTRADA, SAIDA | Tipo de movimentação na visão de investimento​:<br>ENTRADA: COMPRA, CANCELAMENTO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, OUTROS​.<br>SAIDA: VENDA, CANCELAMENTO, VENCIMENTO, PAGAMENTO_JUROS, AMORTIZACAO, PREMIO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, MULTA, MORA, OUTROS. ​<br>Por exemplo, para movimentação de CANCELAMENTO, tipicamente, será o type contrário ao evento originário. Ou seja, para cancelamento de COMPRA, considera-se type SAIDA; para cancelamento de VENDA, considera-se type ENTRADA. |
| `data[].transactionType` | string | sim |  | COMPRA, VENDA, CANCELAMENTO, VENCIMENTO, PAGAMENTO_JUROS, AMORTIZACAO, PREMIO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, MULTA, MORA, OUTROS | Compra, venda, cancelamento, vencimento, pagamento de juros, amortização, prêmio, transferência de titularidade, transferência de custódia, multa, mora e outros. Para movimentos de transferência (titularidade ou custódia) deve ser considerado o preço unitário (transactionUnitPrice) da aquisição do título. |
| `data[].transactionTypeAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Informação adicional do tipo de movimentação, para preenchimento no caso de movimentações não delimitadas no domínio<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver 'OUTROS' no campo 'transactionType'. |
| `data[].transactionDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da movimentação |
| `data[].transactionUnitPrice` | object | não |  |  | Valor unitário negociado com o cliente na data de aquisição. Em transferências de custódia, quando o PU original (da instituição de origem) não estiver disponível para a transmissora, deve ser informado o PU marcado pela instituição na data de transferência.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo `transactionType` for preenchido com os valores `COMPRA`, `VENDA` ou `VENCIMENTO`. |
| `data[].transactionUnitPrice.amount` | string | sim | `format=double minLength=4 maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data[].transactionUnitPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionQuantity` | string | não | `maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Quantidade de títulos envolvidos na movimentação<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'transactionType' for preenchido com os valores 'COMPRA', 'VENDA', 'VENCIMENTO', 'TRANSFERENCIA_TITULARIDADE' ou 'TRANSFERENCIA_CUSTODIA'. |
| `data[].transactionGrossValue` | object | sim |  |  | Valor bruto da transação (Preço unitário da movimentação x Quantidade) |
| `data[].transactionGrossValue.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionGrossValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].incomeTax` | object | não |  |  | Valor do imposto de renda recolhido na transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].incomeTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].incomeTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].financialTransactionTax` | object | não |  |  | Valor do IOF recolhido na transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].financialTransactionTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].financialTransactionTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionNetValue` | object | sim |  |  | Valor líquido da transação |
| `data[].transactionNetValue.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionNetValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].remunerationTransactionRate` | string | não | `minLength=8 maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Taxa de remuneração acordada com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto prefixado ou híbrido. |
| `data[].indexerPercentage` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo do indexador na transação acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto pós-fixado ou híbrido. |
| `data[].transactionId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição para individualizar o movimento. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /investments 400`

### Resposta 401: igual à de `GET /investments 401`

### Resposta 403: igual à de `GET /investments 403`

### Resposta 404: igual à de `GET /investments 404`

### Resposta 405: igual à de `GET /investments 405`

### Resposta 406: igual à de `GET /investments 406`

### Resposta 422: igual à de `GET /investments 422`

### Resposta 423: igual à de `GET /investments 423`

### Resposta 429: igual à de `GET /investments 429`

### Resposta 500: igual à de `GET /investments 500`

### Resposta 504: igual à de `GET /investments 504`

### Resposta 529: igual à de `GET /investments 529`

### Resposta default: igual à de `GET /investments default`


## GET /investments/{investmentId}/transactions-current

Obtém as movimentações recentes da operação de Renda Fixa Crédito identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6).

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, credit-fixed-incomes]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo toTransactionDate. Caso os campo fromTransactionDate  e toTransactionDate não sejam enviados, deve ser assumido o dia atual como data padrão. |
| `toTransactionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo fromTransactionDate . Caso os campo fromTransactionDate  e toTransactionDate não sejam enviados, deve ser assumido o dia atual como data padrão. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  |  |
| `data[].type` | string | sim |  | ENTRADA, SAIDA | Tipo de movimentação na visão de investimento​:<br>ENTRADA: COMPRA, CANCELAMENTO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, OUTROS​.<br>SAIDA: VENDA, CANCELAMENTO, VENCIMENTO, PAGAMENTO_JUROS, AMORTIZACAO, PREMIO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, MULTA, MORA, OUTROS. ​<br>Por exemplo, para movimentação de CANCELAMENTO, tipicamente, será o type contrário ao evento originário. Ou seja, para cancelamento de COMPRA, considera-se type SAIDA; para cancelamento de VENDA, considera-se type ENTRADA. |
| `data[].transactionType` | string | sim |  | COMPRA, VENDA, CANCELAMENTO, VENCIMENTO, PAGAMENTO_JUROS, AMORTIZACAO, PREMIO, TRANSFERENCIA_TITULARIDADE, TRANSFERENCIA_CUSTODIA, MULTA, MORA, OUTROS | Compra, venda, cancelamento, vencimento, pagamento de juros, amortização, prêmio, transferência de titularidade, transferência de custódia, multa, mora e outros. Para movimentos de transferência (titularidade ou custódia) deve ser considerado o preço unitário (transactionUnitPrice) da aquisição do título. |
| `data[].transactionTypeAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Informação adicional do tipo de movimentação, para preenchimento no caso de movimentações não delimitadas no domínio.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver 'OUTROS' no campo 'transactionType'. |
| `data[].transactionDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da movimentação |
| `data[].transactionUnitPrice` | object | não |  |  | Valor unitário negociado com o cliente na data de aquisição. Em transferências de custódia, quando o PU original (da instituição de origem) não estiver disponível para a transmissora, deve ser informado o PU marcado pela instituição na data de transferência.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo `transactionType` for preenchido com os valores `COMPRA`, `VENDA` ou `VENCIMENTO`. |
| `data[].transactionUnitPrice.amount` | string | sim | `format=double minLength=4 maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data[].transactionUnitPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionQuantity` | string | não | `maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Quantidade de títulos envolvidos na movimentação<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'transactionType' for preenchido com os valores 'COMPRA', 'VENDA', 'VENCIMENTO', 'TRANSFERENCIA_TITULARIDADE' ou 'TRANSFERENCIA_CUSTODIA'. |
| `data[].transactionGrossValue` | object | sim |  |  | Valor bruto da transação (Preço unitário da movimentação x Quantidade) |
| `data[].transactionGrossValue.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionGrossValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].incomeTax` | object | não |  |  | Valor do imposto de renda recolhido na transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].incomeTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].incomeTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].financialTransactionTax` | object | não |  |  | Valor do IOF recolhido na transação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].financialTransactionTax.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].financialTransactionTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionNetValue` | object | sim |  |  | Valor líquido da transação |
| `data[].transactionNetValue.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionNetValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].remunerationTransactionRate` | string | não | `minLength=8 maxLength=9 pattern=^-?\d{1}\.\d{6}$` |  | Taxa de remuneração acordada com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto prefixado ou híbrido. |
| `data[].indexerPercentage` | string | não | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual máximo do indexador na transação acordado com o cliente na contratação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'ENTRADA' e se tratar de produto pós-fixado ou híbrido. |
| `data[].transactionId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição para individualizar o movimento. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /investments 400`

### Resposta 401: igual à de `GET /investments 401`

### Resposta 403: igual à de `GET /investments 403`

### Resposta 404: igual à de `GET /investments 404`

### Resposta 405: igual à de `GET /investments 405`

### Resposta 406: igual à de `GET /investments 406`

### Resposta 422: igual à de `GET /investments 422`

### Resposta 423: igual à de `GET /investments 423`

### Resposta 429: igual à de `GET /investments 429`

### Resposta 500: igual à de `GET /investments 500`

### Resposta 504: igual à de `GET /investments 504`

### Resposta 529: igual à de `GET /investments 529`

### Resposta default: igual à de `GET /investments default`

