# API Acquiring Services - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/acquiring-services/1.1.0.yaml`

## Descrição geral

API de Credenciamento do Open Finance Brasil – Fase 4.
API que retorna informações de Credenciamento.

Servidores: https://api.banco.com.br/open-banking/opendata-acquiring-services/v1, https://apih.banco.com.br/open-banking/opendata-acquiring-services/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personals` | Conjunto de informações de Credenciamento para Pessoa Física. |
| GET | `/businesses` | Conjunto de informações de Credenciamento para Pessoa Jurídica. |

## GET /personals

Método para disponibilizar as taxas e tarifas por serviços.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de operações de credenciamento obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  | Conjunto de informações referentes às informações de credenciamento |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(https?:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].feeName` | string | sim |  | TAXA_DESCONTO_MODALIDADE_CREDITO, TAXA_DESCONTO_MODALIDADE_DEBITO | Nome da tarifa cobrada sobre o serviço de credenciamento, para pessoa física/jurídica.<br>1. Taxa de Desconto na Modalidade Crédito<br>2. Taxa de Desconto na Modalidade Débito |
| `data[].code` | string | sim |  | MDR_CREDITO, MDR_DEBITO | Sigla da Tarifa cobrada sobre o Serviço de Credenciamento informado. |
| `data[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | 4 Faixas de igual tamanho, com suas respectivas medianas e percentuais de clientes. |
| `data[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Identificação do intervalo a ser exibido. |
| `data[].prices[].value` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Mediana referente a taxa de desconto de débito ou crédito a cada intervalo. |
| `data[].prices[].customerRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de cliente em cada intervalo. |
| `data[].chargingTriggerInfo` | string | sim | `minLength=1 maxLength=200` |  | Descrição do Fator gerador de cobrança que incide sobre o serviço de credenciamento. |
| `data[].minimum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor mínimo |
| `data[].maximum` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Valor máximo |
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


## GET /businesses

Método para disponibilizar as taxas e tarifas por serviços.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200: igual à de `GET /personals 200`

### Resposta 400: igual à de `GET /personals 400`

### Resposta 404: igual à de `GET /personals 404`

### Resposta 405: igual à de `GET /personals 405`

### Resposta 429: igual à de `GET /personals 429`

### Resposta 500: igual à de `GET /personals 500`

### Resposta 529: igual à de `GET /personals 529`

