# API Exchanges - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/exchanges/1.1.0.yaml`

## Descrição geral

API de informações de operações de Câmbio Open Finance Brasil – Fase 4. 
API que retorna informações de operações de Câmbio realizadas nas instituições transmissoras por seus clientes, incluindo dados como informações da operação contratada, valor da operação em moeda nacional e moeda estrangeira, classificação da operação, forma de entrega, VET e, quando aplicável, valor a liquidar. 
Também serão compartilhados os eventos de alteração da operação, caso existam, com as informações modificadas. 
Não possui segregação entre pessoa natural e pessoa jurídica. 
Requer consentimento do cliente para todos os endpoints. 

__São escopo de compartilhamento as operações negociadas no mercado primário, pronto (inclusive espécie, cartão pré pago, cartão de débito) e futuro (inclusive ACC, ACE ou trava cambial).__

__Devem ser compartilhadas as operações contratadas e disponibilizadas nos canais eletrônicos da instituição, mesmo nas situações nas quais a operação ainda não tenha sido registrada junto ao Banco Central. Caso o evento de contratação seja anulado no Sistema de Câmbio, o que significa que a operação foi anulada, então esta operação deixa de ser escopo de exposição. Caso o registro aconteça a operação deve ser complementada com o número de operação registrado e os eventos ocorridos.__

__Eventos de vinculação de operações não são escopo de exposição.__

__A exposição se dará por cada operação de câmbio contratada pelo cliente.__

Servidores: https://api.banco.com.br/open-banking/exchanges/v1, https://apih.banco.com.br/open-banking/exchanges/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/operations` | Obtém a lista de operações de Câmbio mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento. |
| GET | `/operations/{operationId}` | Obtém os dados da operação de Câmbio identificada por operationId. |
| GET | `/operations/{operationId}/events` | Obtém os dados dos eventos da operação de Câmbio identificada por operationId. |

## GET /operations

Obtém a lista de operações de Câmbio mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, exchanges]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas.<br>A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora.<br>Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25.<br>Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros.<br>Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados de operações de câmbio da instituição obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista de operações de câmbio |
| `data[].brandName` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). Instituição autorizada a operar |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].operationId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URL da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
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


## GET /operations/{operationId}

Obtém os dados da operação de Câmbio identificada por operationId. As alterações efetuadas na operação original devem ser representadas através de eventos. A operação original não é atualizada para refletir eventuais eventos de alteração. Somente os campos `/operationOutstandingBalance` e `/dueDate` devem ser atualizados

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, exchanges]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `operationId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados de operações de câmbio da instituição obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Detalhes da operação de câmbio. |
| `data.authorizedInstitutionCnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da instituição autorizada a operar no mercado de câmbio. |
| `data.authorizedInstitutionName` | string | sim | `maxLength=250 pattern=[\w\W\s]*` |  | Nome da Instituição Financeira no Brasil. |
| `data.intermediaryInstitutionCnpjNumber` | string | não | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da instituição intermediadora autorizada a operar no mercado de câmbio.<br>Campo de envio obrigatório nos casos em que houver instituição intermediadora. |
| `data.intermediaryInstitutionName` | string | não | `maxLength=250 pattern=[\w\W\s]*` |  | Nome da corretora interveniente autorizada a operar no mercado de câmbio.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'intermediaryInstitutionCnpjNumber' for informado. |
| `data.operationNumber` | string | não | `maxLength=12 pattern=^\d{12}$` |  | Número do registro da operação no Bacen. Deve ser preenchido no compartilhamento, após registro no Sistema de Câmbio e número disponível na transmissora/detentora. |
| `data.operationType` | string | sim |  | COMPRA, VENDA | Compra ou venda de moeda estrangeira. |
| `data.operationDate` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data do fechamento do contrato de câmbio. |
| `data.dueDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data em que a operação (compra ou venda) está prevista para ser liquidada. |
| `data.localCurrencyOperationTax` | object | sim |  |  | Valor da taxa de câmbio aplicada a este contrato, em moeda nacional. |
| `data.localCurrencyOperationTax.amount` | string | sim | `format=double maxLength=31 pattern=^\d{1,15}\.\d{1,15}$` |  | Valor relacionado ao objeto. |
| `data.localCurrencyOperationTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.localCurrencyOperationValue` | object | sim |  |  | Valor negociado em moeda nacional. |
| `data.localCurrencyOperationValue.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data.localCurrencyOperationValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.foreignOperationValue` | object | sim |  |  | Valor da operação em moeda estrangeira. |
| `data.foreignOperationValue.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data.foreignOperationValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.operationOutstandingBalance` | object | não |  |  | Valor do saldo da operação a liquidar em moeda estrangeira. Objeto de envio obrigatório nos casos de operações de câmbio com liquidação futura. |
| `data.operationOutstandingBalance.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data.operationOutstandingBalance.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.vetAmount` | object | não |  |  | Representa o custo de uma operação de câmbio em reais por moeda estrangeira, englobando a taxa de câmbio, as tarifas e tributos incidentes sobre essa operação. Campo de envio obrigatório nas operações de câmbio pronto que atingirem até o limite de US$100.000 ou equivalente em outras moedas. |
| `data.vetAmount.amount` | string | sim | `format=double maxLength=31 pattern=\d{1,15}\.\d{1,15}$` |  | Valor relacionado ao objeto. |
| `data.vetAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.localCurrencyAdvancePercentage` | string | não | `minLength=3 maxLength=8 pattern=^\d{1}\.\d{1,6}$` |  | Percentual do valor de moeda estrangeira concedido ao cliente antecipadamente. p.ex. 0.014500.<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). Campos de envio obrigatório no caso de operações de câmbio com liquidação futura. |
| `data.deliveryForeignCurrency` | string | sim |  | CONTA_DEPOSITO_MOEDA_ESTRANGEIRA_PAIS, CONTA_DEPOSITO_OU_PAGAMENTO_EXPORTADOR_INSTITUICAO_EXTERIOR, ESPECIE_CHEQUES_VIAGEM, CARTAO_PREPAGO, TELETRANSMISSAO, SEM_MOVIMENTACAO_VALORES, DEMAIS, CARTA_CREDITO_A_VISTA, CARTA_CREDITO_A_PRAZO, CONTA_DEPOSITO, CHEQUE, TITULOS_VALORES, SIMBOLICA, CONTA_DEPOSITO_EXPORTADOR_MANTIDA_NO_EXTERIOR, CONVENIO_PAGAMENTOS_E_CREDITOS_RECIPROCOS, OUTRO_NAO_MAPEADO_OFB | Forma de entrega da moeda estrangeira.<br>```<br>\|--------\|-------------------------------------------------------------\|<br>\| Código \| ENUM                                                        \|<br>\|--------\|-------------------------------------------------------------\|<br>\|   10   \| CARTA_CREDITO_A_VISTA                                       \|<br>\|   15   \| CARTA_CREDITO_A_PRAZO                                       \|<br>\|   20   \| CONTA_DEPOSITO                                              \|<br>\|   21   \| CONTA_DEPOSITO_MOEDA_ESTRANGEIRA_PAIS                       \|<br>\|   22   \| CONTA_DEPOSITO_EXPORTADOR_MANTIDA_NO_EXTERIOR               \|<br>\|   23   \| CONTA_DEPOSITO_OU_PAGAMENTO_EXPORTADOR_INSTITUICAO_EXTERIOR \|<br>\|   25   \| CONVENIO_PAGAMENTOS_E_CREDITOS_RECIPROCOS                   \|<br>\|   30   \| CHEQUE                                                      \|<br>\|   50   \| ESPECIE_CHEQUES_VIAGEM                                      \|<br>\|   55   \| CARTAO_PREPAGO                                              \|<br>\|   65   \| TELETRANSMISSAO                                             \|<br>\|   75   \| TITULOS_VALORES                                             \|<br>\|   90   \| SIMBOLICA                                                   \|<br>\|   91   \| SEM_MOVIMENTACAO_VALORES                                    \|<br>\|   99   \| DEMAIS                                                      \|<br>\|   N/A  \| OUTRO_NAO_MAPEADO_OFB                                       \|<br>\|--------\|-------------------------------------------------------------\|<br>``` |
| `data.operationCategoryCode` | string | sim | `maxLength=5 pattern=^\d{5}$` |  | Código da natureza fato do fechamento da operação. Deve respeitar os códigos de natureza referenciados na resolução 277 ou na Circular 3690, conforme se aplicar ao contrato de câmbio. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /operations 400`

### Resposta 401: igual à de `GET /operations 401`

### Resposta 403: igual à de `GET /operations 403`

### Resposta 404: igual à de `GET /operations 404`

### Resposta 405: igual à de `GET /operations 405`

### Resposta 406: igual à de `GET /operations 406`

### Resposta 422: igual à de `GET /operations 422`

### Resposta 423: igual à de `GET /operations 423`

### Resposta 429: igual à de `GET /operations 429`

### Resposta 500: igual à de `GET /operations 500`

### Resposta 504: igual à de `GET /operations 504`

### Resposta 529: igual à de `GET /operations 529`

### Resposta default: igual à de `GET /operations default`


## GET /operations/{operationId}/events

Obtém os dados dos eventos da operação de Câmbio identificada por operationId.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, exchanges]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `operationId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única  o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas.<br>A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora.<br>Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25.<br>Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros.<br>Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados de operações de câmbio da instituição obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Detalhes dos eventos da operação de câmbio. |
| `data[].eventSequenceNumber` | string | sim | `maxLength=12 pattern=^\d{12}$` |  | Número sequência do registro do evento de câmbio no Bacen. |
| `data[].eventType` | string | sim |  | 1, 2, 3, 4, 5, 6, 9 | Para o campo domínio:<br>1 - Contratação no Mercado Primário.<br>2 - Alteração de Operação Cambial no Mercado Primário.<br>3 - Cancelamento de Operação Cambial no Mercado Primário.<br>4 - Liquidação de Operação Cambial no Mercado Primário.<br>5 - Baixa de Valor a Liquidar de Operação Cambial no Mercado Primário.<br>6 - Restabelecimento de Baixa de Valor a Liquidar de Operação Cambial no Mercado Primário.<br>9 - Anulação de Operação Cambial no Mercado Primário (utilizado, por exemplo, na anulação de um evento de liquidação/cancelamento).<br>Obs.: Códigos seguem o layout de mensageria enviada pelas instituições ao Banco Central.<br>O evento está relacionado ao tipo de contratação. |
| `data[].eventDate` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data do evento relacionado com a operação. |
| `data[].dueDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data em que a operação (compra ou venda), após evento, está prevista para ser liquidada. |
| `data[].localCurrencyOperationTax` | object | não |  |  | Valor da taxa de câmbio aplicada à operação, em moeda nacional. |
| `data[].localCurrencyOperationTax.amount` | string | sim | `format=double maxLength=31 pattern=^\d{1,15}\.\d{1,15}$` |  | Valor relacionado ao objeto. |
| `data[].localCurrencyOperationTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].localCurrencyOperationValue` | object | não |  |  | Valor negociado em moeda nacional. |
| `data[].localCurrencyOperationValue.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data[].localCurrencyOperationValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].foreignOperationValue` | object | não |  |  | Valor da operação em moeda estrangeira. |
| `data[].foreignOperationValue.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data[].foreignOperationValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].operationOutstandingBalance` | object | não |  |  | Valor do saldo da operação a liquidar em moeda estrangeira. Objeto de envio obrigatório para eventos criados (eventDate) a partir de 15/04/2024 nos casos de operações de câmbio com liquidação futura. |
| `data[].operationOutstandingBalance.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,17}\.\d{2}$` |  | Valor relacionado ao objeto. |
| `data[].operationOutstandingBalance.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].vetAmount` | object | não |  |  | Representa o custo de uma operação de câmbio em reais por moeda estrangeira, englobando a taxa de câmbio, as tarifas e tributos incidentes sobre essa operação. Campo de envio obrigatório nas operações de câmbio pronto que atingirem até o limite de US$100.000 ou equivalente em outras moedas. |
| `data[].vetAmount.amount` | string | sim | `format=double maxLength=31 pattern=\d{1,15}\.\d{1,15}$` |  | Valor relacionado ao objeto. |
| `data[].vetAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].localCurrencyAdvancePercentage` | string | não | `minLength=3 maxLength=8 pattern=^\d{1}\.\d{1,6}$` |  | Percentual do valor de moeda estrangeira concedido ao cliente antecipadamente. p.ex. 0.014500.<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). Campos de envio obrigatório no caso de operações de câmbio com liquidação futura. |
| `data[].deliveryForeignCurrency` | string | não |  | CONTA_DEPOSITO_MOEDA_ESTRANGEIRA_PAIS, CONTA_DEPOSITO_OU_PAGAMENTO_EXPORTADOR_INSTITUICAO_EXTERIOR, ESPECIE_CHEQUES_VIAGEM, CARTAO_PREPAGO, TELETRANSMISSAO, SEM_MOVIMENTACAO_VALORES, DEMAIS, CARTA_CREDITO_A_VISTA, CARTA_CREDITO_A_PRAZO, CONTA_DEPOSITO, CHEQUE, TITULOS_VALORES, SIMBOLICA, CONTA_DEPOSITO_EXPORTADOR_MANTIDA_NO_EXTERIOR, CONVENIO_PAGAMENTOS_E_CREDITOS_RECIPROCOS, OUTRO_NAO_MAPEADO_OFB | Forma de entrega da moeda estrangeira.<br>```<br>\|--------\|-------------------------------------------------------------\|<br>\| Código \| ENUM                                                        \|<br>\|--------\|-------------------------------------------------------------\|<br>\|   10   \| CARTA_CREDITO_A_VISTA                                       \|<br>\|   15   \| CARTA_CREDITO_A_PRAZO                                       \|<br>\|   20   \| CONTA_DEPOSITO                                              \|<br>\|   21   \| CONTA_DEPOSITO_MOEDA_ESTRANGEIRA_PAIS                       \|<br>\|   22   \| CONTA_DEPOSITO_EXPORTADOR_MANTIDA_NO_EXTERIOR               \|<br>\|   23   \| CONTA_DEPOSITO_OU_PAGAMENTO_EXPORTADOR_INSTITUICAO_EXTERIOR \|<br>\|   25   \| CONVENIO_PAGAMENTOS_E_CREDITOS_RECIPROCOS                   \|<br>\|   30   \| CHEQUE                                                      \|<br>\|   50   \| ESPECIE_CHEQUES_VIAGEM                                      \|<br>\|   55   \| CARTAO_PREPAGO                                              \|<br>\|   65   \| TELETRANSMISSAO                                             \|<br>\|   75   \| TITULOS_VALORES                                             \|<br>\|   90   \| SIMBOLICA                                                   \|<br>\|   91   \| SEM_MOVIMENTACAO_VALORES                                    \|<br>\|   99   \| DEMAIS                                                      \|<br>\|   N/A  \| OUTRO_NAO_MAPEADO_OFB                                       \|<br>\|--------\|-------------------------------------------------------------\|<br>``` |
| `data[].operationCategoryCode` | string | não | `maxLength=5 pattern=^\d{5}$` |  | Código da natureza fato do fechamento da operação. Deve respeitar os códigos de natureza referenciados na resolução 277 ou na Circular 3690, conforme se aplicar ao contrato de câmbio. |
| `data[].foreignPartie` | object | não |  |  | Lista para envio de informações de parte envolvida.<br>[Restrição] Lista de preenchimento opcional pelas participantes quando:<br>- O campo `deliveryForeignCurrency` for igual a ESPECIE_CHEQUES_VIAGEM ou CARTAO_PREPAGO.<br>- O campo `eventType` for diferente de "4 - Liquidação de Operação Cambial no Mercado Primário."<br>Caso a instituição possua a informação, ela é de envio obrigatório. Caso a informação seja atualizada<br>posteriormente à contratação, ela deve ser enviada através de eventos. |
| `data[].foreignPartie.relationshipCode` | string | sim | `maxLength=2 pattern=^\d{2}$` |  | Código de Relação de vínculo entre o Cliente e o Pagador/Recebedor no Exterior. Deve respeitar os códigos de vínculo referenciados na resolução 277 ou na Circular 3690, conforme se aplicar ao contrato de câmbio. |
| `data[].foreignPartie.foreignPartieName` | string | sim | `maxLength=120 pattern=[\w\W\s]*` |  | Nome do pagador ou recebedor no exterior. |
| `data[].foreignPartie.foreignPartieCountryCode` | string | sim | `maxLength=2 pattern=^[A-Z]{2}$` |  | País do pagador ou recebedor. Código do país segundo a norma ISO 3166-1. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URL completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URL da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URL da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URL da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URL da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /operations 400`

### Resposta 401: igual à de `GET /operations 401`

### Resposta 403: igual à de `GET /operations 403`

### Resposta 404: igual à de `GET /operations 404`

### Resposta 405: igual à de `GET /operations 405`

### Resposta 406: igual à de `GET /operations 406`

### Resposta 422: igual à de `GET /operations 422`

### Resposta 423: igual à de `GET /operations 423`

### Resposta 429: igual à de `GET /operations 429`

### Resposta 500: igual à de `GET /operations 500`

### Resposta 504: igual à de `GET /operations 504`

### Resposta 529: igual à de `GET /operations 529`

### Resposta default: igual à de `GET /operations default`

