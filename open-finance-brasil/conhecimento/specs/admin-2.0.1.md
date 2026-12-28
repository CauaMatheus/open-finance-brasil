# APIs Admin do Open Finance Brasil — 2.0.1

Fonte: `conhecimento/openapi/admin/2.0.1.yaml`

## Descrição geral

As API's administrativas são recursos que podem ser consumidos apenas pelo diretório para avaliação e controle da qualidade dos serviços fornecidos pelas instituições financeiras

Servidores: http://api.banco.com.br/open-banking/admin/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/metrics` | Obtém as métricas de disponibilidade das APIs |

## GET /metrics

Obtém as métricas de disponibilidade das APIs

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32​ minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32​ minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `period` | query | não | `type=string enum=['CURRENT', 'ALL']` | Período a ser consultado<br>* `CURRENT` - Métricas do dia atual.<br>* `ALL` - Métricas de todo o período disponível (últimos 7 dias). |

### Resposta 200

Dados das métricas

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  |  |
| `data[].endpoint` | string | sim | `format=uri maxLength=2000` |  | URL ou URI do endpoint |
| `data[].requestTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora que as métricas foram requisitadas. |
| `data[].availability` | object | sim |  |  |  |
| `data[].availability.uptime` | object | sim |  |  |  |
| `data[].availability.uptime.generalUptimeRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa de disponibilidade (considerando todos os serviços ativos ao mesmo tempo). |
| `data[].availability.uptime.uptimeRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa de disponibilidade do endpoint. |
| `data[].availability.downtime` | object | sim |  |  |  |
| `data[].availability.downtime.generalDowntime` | integer | sim |  |  | Quantidade de segundos de downtime (considerando qualquer api em downtime). |
| `data[].availability.downtime.scheduledOutage` | integer | sim |  |  | Quantidade de segundos de indisponibilidade agendada. |
| `data[].availability.downtime.partialDowntime` | integer | sim |  |  | Quantidade de segundos de indisponibilidade do endpoint. |
| `data[].invocations` | object | sim |  |  |  |
| `data[].invocations.currentDay` | integer | sim |  |  | Número de chamadas no dia atual. |
| `data[].invocations.previousDays` | array<integer> | sim | `maxItems=7` |  | Número de chamadas nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis.​ |
| `data[].averageResponse` | object | sim |  |  |  |
| `data[].averageResponse.currentDay` | integer | sim |  |  | Tempo médio de resposta em milissegundos para chamadas no dia atual. |
| `data[].averageResponse.previousDays` | array<integer> | sim | `maxItems=7` |  | Tempo médio de resposta em milissegundos para chamadas nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis.​ |
| `data[].averageTps` | object | sim |  |  |  |
| `data[].averageTps.currentDay` | integer | sim |  |  | Número médio de chamadas por segundo no dia. |
| `data[].averageTps.previousDays` | array<integer> | sim | `maxItems=7` |  | Número médio de chamadas por segundo nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis.​ |
| `data[].peakTps` | object | sim |  |  |  |
| `data[].peakTps.currentDay` | integer | sim |  |  | Pico de chamadas por segundo no dia. |
| `data[].peakTps.previousDays` | array<integer> | sim | `maxItems=7` |  | Pico de chamadas por segundo nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis. |
| `data[].errors` | object | sim |  |  |  |
| `data[].errors.currentDay` | integer | sim |  |  | Número de chamadas com erro no dia atual. |
| `data[].errors.previousDays` | array<integer> | sim | `maxItems=7` |  | Número de chamadas com erro nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis. |
| `data[].rejections` | object | sim |  |  |  |
| `data[].rejections.currentDay` | integer | sim |  |  | Número de chamadas rejeitadas no dia atual. |
| `data[].rejections.previousDays` | array<integer> | sim | `maxItems=7` |  | Número de chamadas rejeitadas nos dias anteriores. O primeiro item do array é referente ao dia anterior ao corrente, e assim por diante. Devem ser retornados no máximo sete dias caso estejam disponíveis.​ |
| `links` | object | sim |  |  |  |
| `links.self` | string | não | `format=url maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url maxLength=2000` |  | URL da última página de registros |
| `meta` | object | não |  |  |  |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.​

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

O recurso solicitado não existe ou não foi implementado.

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

O consumidor tentou acessar o recurso com um método não suportado.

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

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite global de requisições concorrentes foi atingido.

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

Ocorreu um erro no gateway da API ou no microsserviço.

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

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido.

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

### Resposta default

\-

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

