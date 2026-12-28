# API Unarranged-accounts-overdraft - Open Finance Brasil — 2.5.0

Fonte: `conhecimento/openapi/unarranged-accounts-overdraft/2.5.0.yaml`

## Descrição geral

API de informações de operações de adiantamento a depositantes do Open Finance Brasil –Fase 2. 
API que retorna informações de operações de crédito do tipo adiantamento a depositantes, mantidas nas instituições transmissoras por seus clientes, incluindo dados como denominação, modalidade, número do contrato, tarifas, prazo, prestações, pagamentos (ao menos para os últimos 12 meses), amortizações, garantias, encargos e taxas de juros remuneratórios.\
Não possui segregação entre pessoa natural e pessoa jurídica.\
Requer consentimento do cliente para todos os `endpoints`.

# Orientações
A `Role`  do diretório de participantes relacionada à presente API é a `DADOS`.\
Para todos os `endpoints` desta API é previsto o envio de um `token` através do header `Authorization`.\
Este token deverá estar relacionado ao consentimento (`consentId`) mantido na instituição transmissora dos dados, o qual permitirá a pesquisa e retorno, na API em questão, dos
dados relacionados ao `consentId` específico relacionado.\
Os dados serão devolvidos na consulta desde que o `consentId` relacionado corresponda a um consentimento válido e com o status `AUTHORISED`.\
É também necessário que o recurso em questão (conta, contrato, etc) esteja disponível na instituição transmissora (ou seja, sem boqueios de qualquer natureza e com todas as autorizações/consentimentos já autorizados).\
Além disso as `permissions` necessárias deverão ter sido solicitadas quando da criação do consentimento relacionado (`consentId`).\
Relacionamos a seguir as `permissions` necessárias para a consulta de dados em cada `endpoint` da presente API.

### Observação
  - No endpoint `/contracts/{contratId}/payments` a paginação ocorrerá sob os dados contidos no campo `releases` do tipo lista.

## Permissions necessárias para a API Unarranged-accounts-overdraft

Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:

### `/contracts`
  - permissions:
    - GET: **UNARRANGED_ACCOUNTS_OVERDRAFT_READ**
### `/contracts/{contractId}`
  - permissions: **UNARRANGED_ACCOUNTS_OVERDRAFT_READ**
### `/contracts/{contractId}/warranties`
  - permissions:
    - GET: **UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ**
### `/contracts/{contractId}/scheduled-instalments`
  - permissions:
    - GET: **UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ**
### `/contracts/{contractId}/payments`
  - permissions:
    - GET: **UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ**

Servidores: https://api.banco.com.br/open-banking/unarranged-accounts-overdraft/v2, https://apih.banco.com.br/open-banking/unarranged-accounts-overdraft/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/contracts` | Obtém a lista de contratos de adiantamento a depositantes consentidos pelo cliente. |
| GET | `/contracts/{contractId}` | Obtém os dados do contrato de adiantamento a depositantes identificado por contractId |
| GET | `/contracts/{contractId}/warranties` | Obtém a lista de garantias vinculadas ao contrato de adiantamento a depositantes identificado por contractId |
| GET | `/contracts/{contractId}/scheduled-instalments` | Obtém os dados do cronograma de parcelas do contrato de adiantamento a depositantes identificado por contractId |
| GET | `/contracts/{contractId}/payments` | Obtém os dados de pagamentos do contrato de adiantamento a depositantes identificado por contractId |

## GET /contracts

Método para obter a lista de contratos de adiantamento a depositantes mantidos pelo cliente na instituição transmissora e para os quais ele tenha fornecido consentimento.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, unarranged-accounts-overdraft]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Lista de contratos obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Conjunto de informações de contratos de adiantamento a depositantes mantidos pelo cliente na instituição transmissora e para os quais ele tenha fornecido consentimento |
| `data[].contractId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Um identificador único e imutável usado para identificar o contrato de uma operação de crédito. Este identificador não tem significado para o tomador do crédito |
| `data[].brandName` | string | sim | `maxLength=80 pattern=^[^\s](.*[^\s])?$` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].productType` | string | sim |  | ADIANTAMENTO_A_DEPOSITANTES | "Tipo da modalidade de crédito contratada, conforme circular 4.015 e descrição do DOC3040 do SCR). (Vide Enum)<br>Adiantamento a depositantes, Direitos creditórios descontados Empréstimos,  Financiamentos, Financiamentos rurais  e Financiamentos imobiliários" |
| `data[].productSubType` | string | sim |  | ADIANTAMENTO_A_DEPOSITANTES | "Sub tipo da modalidades de crédito contratadas, conforme  circular 4.015 e descrição do DOC3040 do SCR). (Vide Enum)<br>Adiantamento a depositantes |
| `data[].ipocCode` | string | sim | `minLength=22 maxLength=67 pattern=^[\w\W]{22,67}$` |  | "Número padronizado do contrato - IPOC (Identificação Padronizada da Operação de Crédito). Segundo DOC 3040, composta por:<br>- **CNPJ da instituição:** 8 (oito) posições iniciais;<br>- **Modalidade da operação:** 4 (quatro) posições;<br>- **Tipo do cliente:** 1 (uma) posição( 1 = pessoa natural - CPF, 2= pessoa jurídica – CNPJ, 3 = pessoa física no exterior, 4 = pessoa jurídica no exterior, 5 = pessoa natural sem CPF e 6 = pessoa jurídica sem CNPJ);<br>- **Código do cliente:** O número de posições varia conforme o tipo do cliente:<br>1. Para clientes pessoa física com CPF (tipo de cliente = 1), informar as 11 (onze) posições do CPF;<br>2. Para clientes pessoa jurídica com CNPJ (tipo de cliente = 2), informar as 8 (oito) posições iniciais do CNPJ;<br>3. Para os demais clientes (tipos de cliente 3, 4, 5 e 6), informar 14 (catorze) posições com complemento de zeros à esquerda se a identificação tiver tamanho inferior;<br>- **Código do contrato:** 1 (uma) até 40 (quarenta) posições, sem complemento de caracteres." |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |


## GET /contracts/{contractId}

Método para obter os dados do contrato de adiantamento a depositantes identificado por contractId mantido pelo cliente na instituição transmissora

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, unarranged-accounts-overdraft]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados do contrato de adiantamento a depositantes identificado por contractId

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes à identificação da operação de crédito de adiantamento a depositantes |
| `data.contractNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[\w\W]{1,100}$` |  | Número do contrato dado pela instituição contratante. |
| `data.ipocCode` | string | sim | `minLength=22 maxLength=67 pattern=^[\w\W]{22,67}$` |  | Número padronizado do contrato - IPOC (Identificação Padronizada da Operação de Crédito). Segundo DOC 3040, composta por:<br>- **CNPJ da instituição:** 8 (oito) posições iniciais;<br>- **Modalidade da operação:** 4 (quatro) posições;<br>- **Tipo do cliente:** 1 (uma) posição( 1 = pessoa natural - CPF, 2= pessoa jurídica – CNPJ, 3 = pessoa física no exterior, 4 = pessoa jurídica no exterior, 5 = pessoa natural sem CPF e 6 = pessoa jurídica sem CNPJ);<br>- **Código do cliente:** O número de posições varia conforme o tipo do cliente:<br>1. Para clientes pessoa física com CPF (tipo de cliente = 1), informar as 11 (onze) posições do CPF;<br>2. Para clientes pessoa jurídica com CNPJ (tipo de cliente = 2), informar as 8 (oito) posições iniciais do CNPJ;<br>3. Para os demais clientes (tipos de cliente 3, 4, 5 e 6), informar 14 (catorze) posições com complemento de zeros à esquerda se a identificação tiver tamanho inferior;<br>- **Código do contrato:** 1 (uma) até 40 (quarenta) posições, sem complemento de caracteres. |
| `data.productName` | string | sim | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Denominação/Identificação do nome da Modalidade da Operação de Crédito divulgado ao cliente |
| `data.productType` | string | sim |  | ADIANTAMENTO_A_DEPOSITANTES | "Tipo da modalidade de crédito contratada, conforme circular 4.015 e descrição do DOC3040 do SCR). (Vide Enum)<br>Adiantamento a depositantes, Direitos creditórios descontados Empréstimos,  Financiamentos, Financiamentos rurais  e Financiamentos imobiliários" |
| `data.productSubType` | string | sim |  | ADIANTAMENTO_A_DEPOSITANTES | "Sub tipo da modalidades de crédito contratadas, conforme  circular 4.015 e descrição do DOC3040 do SCR). (Vide Enum)<br>Adiantamento a depositantes |
| `data.contractDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de contratação da operação de crédito. Especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339).<br>Para operações em que o adiantamento a depositantes é disponibilizado ao cliente desde a abertura da conta, utilizar a data de abertura da conta como data de contratação. |
| `data.disbursementDates` | array<string> | não | `minItems=1 item.format=date item.maxLength=10 item.pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Lista que traz as Datas de Desembolso do valor contratado. |
| `data.settlementDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de liquidação da operação. |
| `data.contractAmount` | string | sim | `minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor contratado da operação. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. Nos casos em que não houver este valor explícito no contrato do produto, enviar como 0.00. |
| `data.currency` | string | não | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor da garantia, segundo modelo ISO-4217. p.ex. 'BRL'<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil |
| `data.dueDate` | string | não | `format=date minLength=2 maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de vencimento Final da operação. Especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339).<br>Não aplicável para contratos ativos / Informar data do cancelamento para contratos cancelados. |
| `data.instalmentPeriodicity` | string | sim |  | SEM_PERIODICIDADE_REGULAR, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, SEMESTRAL, ANUAL, OUTROS | "Informação relativa à periodicidade regular das parcelas. (Vide Enum)<br>sem periodicidade regular, semanal, quinzenal, mensal, bimestral, trimestral, semestral, anual" |
| `data.instalmentPeriodicityAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Campo para complementar a informação relativa à periodicidade de pagamento regular.<br>[Restrição] Obrigatório quando o campo `instalmentPeriodicity` for igual a `OUTROS`. |
| `data.firstInstalmentDueDate` | string | não | `format=date minLength=2 maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de vencimento primeira parcela do principal |
| `data.CET` | string | não | `format=double minLength=8 maxLength=13 pattern=^\d{1,6}\.\d{6}$` |  | CET – Custo Efetivo Total deve ser expresso na forma de taxa percentual anual e incorpora todos os encargos e despesas incidentes nas operações de crédito (taxa de juro, mas também tarifas, tributos, seguros e outras despesas cobradas).<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. sEste valor representa 15%. O valor 1 representa 100%). |
| `data.amortizationScheduled` | string | sim |  | SAC, PRICE, SAM, SEM_SISTEMA_AMORTIZACAO, OUTROS | Sistema de amortização (Vide Enum):<br>- SAC (Sistema de Amortização Constante) - É aquele em que o valor da amortização permanece igual até o final. Os juros cobrados sobre o parcelamento não entram nesta conta.<br>- PRICE (Sistema Francês de Amortização) - As parcelas são fixas do início ao fim do contrato. Ou seja, todas as parcelas terão o mesmo valor, desde a primeira até a última. Nos primeiros pagamentos, a maior parte do valor da prestação corresponde aos juros. Ao longo do tempo, a taxa de juros vai decrescendo. Como o valor da prestação é fixo, com o passar das parcelas, o valor de amortização vai aumentando.<br>- SAM (Sistema de Amortização Misto) - Cada prestação (pagamento) é a média aritmética das prestações respectivas no Sistemas Price e no Sistema de Amortização Constante (SAC).<br>- SEM SISTEMA DE AMORTIZAÇÃO |
| `data.amortizationScheduledAdditionalInfo` | string | não | `maxLength=200 pattern=[\w\W\s]*` |  | Campo para complementar a informação relativa à amortização.<br>[Restrição] Obrigatório quando o campo `amortizationScheduled` for igual a `OUTROS`. |
| `data.interestRates` | array<object> | sim | `minItems=0` |  | Objeto que traz o conjunto de informações necessárias para demonstrar a composição das taxas de juros remuneratórios da Modalidade de crédito.<br>Caso o contrato não possua taxas de juros, deve ser compartilhada uma lista vazia. Caso o contrato possua uma taxa de juros com valor 0, deve ser compartilhado um objeto com o valor 0 de forma explícita. |
| `data.interestRates[].taxType` | string | sim |  | NOMINAL, EFETIVA | "Tipo de Taxa (vide  Enum)<br>- NOMINAL (taxa nominal é uma taxa de juros em que a unidade referencial não coincide com a unidade de tempo da capitalização. Ela é sempre fornecida em termos anuais, e seus períodos de capitalização podem ser diários, mensais, trimestrais ou semestrais. p.ex. Uma taxa de 12% ao ano com capitalização mensal)<br>- EFETIVA (É a taxa de juros em que a unidade referencial coincide com a unidade de tempo da capitalização. Como as unidades de medida de tempo da taxa de juros e dos períodos de capitalização são iguais, usa-se exemplos simples como 1% ao mês, 60% ao ano)" |
| `data.interestRates[].interestRateType` | string | sim |  | SIMPLES, COMPOSTO | "Tipo de Juros  (vide  Enum)<br>- SIMPLES (aplicada/cobrada sempre sobre o capital inicial, que é o valor emprestado/investido. Não há cobrança de juros sobre juros acumulados no(s) período(s) anterior(es). Exemplo: em um empréstimo de R$1.000, com taxa de juros simples de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano e R$ 80 no segundo ano. Ao final do contrato, o tomador irá devolver o principal e os juros simples de cada ano: R$1.000+R$80+R$80=R$1.160)<br>- COMPOSTO (para cada período do contrato (diário, mensal, anual etc.), há um “novo capital” para a cobrança da taxa de juros contratada. Esse “novo capital” é a soma do capital e do juro cobrado no período anterior. Exemplo: em um empréstimo de R$1.000, com taxa de juros composta de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano. No segundo ano, os juros vão ser somados ao capital (R$1.000 + R$ 80 = R$ 1.080), resultando em juros de R$ 86 (8%de R$ 1.080))" |
| `data.interestRates[].taxPeriodicity` | string | sim |  | AM, AA | "Periodicidade da taxa. (Vide  Enum)<br>a.m - ao mês<br>a.a. - ao ano" |
| `data.interestRates[].calculation` | string | sim |  | 21/252, 30/360, 30/365 | Base de cálculo |
| `data.interestRates[].referentialRateIndexerType` | string | sim |  | SEM_TIPO_INDEXADOR, PRE_FIXADO, POS_FIXADO, FLUTUANTES, INDICES_PRECOS, CREDITO_RURAL, OUTROS_INDEXADORES | "Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.interestRates[].referentialRateIndexerSubType` | string | não |  | SEM_SUB_TIPO_INDEXADOR, PRE_FIXADO, TR_TBF, TJLP, LIBOR, TLP, OUTRAS_TAXAS_POS_FIXADAS, CDI, SELIC, OUTRAS_TAXAS_FLUTUANTES, IGPM, IPCA, IPCC, OUTROS_INDICES_PRECO, TCR_PRE, TCR_POS, TRFC_PRE, TRFC_POS, OUTROS_INDEXADORES | "Sub tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.interestRates[].referentialRateIndexerAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Campo livre para complementar a informação relativa ao Tipo de taxa referencial ou indexador.<br>[Restrição] Obrigatório para complementar a informação relativa ao Tipo de taxa referencial ou indexador, quando selecionada o tipo ou subtipo OUTRO. |
| `data.interestRates[].preFixedRate` | string | não | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pré-fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.014500. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%).<br>[Restrição] Este campo é de envio obrigatório caso não seja enviado o campo `postFixedRate`. |
| `data.interestRates[].postFixedRate` | string | não | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pós-fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.0045. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%).<br>[Restrição] Este campo é de envio obrigatório caso não seja enviado o campo `preFixedRate`. |
| `data.interestRates[].additionalInfo` | string | não | `maxLength=1200 pattern=^[^\s](.*[^\s])?$` |  | Texto com informações adicionais sobre a composição das taxas de juros pactuadas.<br>[Restrição] Caso a instituição possua a informação para compartilhamento, esta deverá ser informada. |
| `data.contractedFees` | array<object> | sim | `minItems=0` |  | Lista que traz as informações das tarifas pactuadas no contrato. |
| `data.contractedFees[].feeName` | string | sim | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Denominação da Tarifa pactuada |
| `data.contractedFees[].feeCode` | string | sim | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Sigla identificadora da tarifa pactuada |
| `data.contractedFees[].feeChargeType` | string | sim |  | UNICA, POR_PARCELA | Tipo de cobrança para a tarifa pactuada no contrato. |
| `data.contractedFees[].feeCharge` | string | sim |  | MINIMO, MAXIMO, FIXO, PERCENTUAL | "Forma de cobrança relativa a tarifa pactuada no contrato. (Vide Enum)<br>- Mínimo<br>- Máximo<br>- Fixo<br>- Percentual" |
| `data.contractedFees[].feeAmount` | string | não | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor monetário da tarifa pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for diferente de Percentual. |
| `data.contractedFees[].feeRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | É o valor da tarifa em percentual pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for Percentual. |
| `data.contractedFinanceCharges` | array<object> | sim | `minItems=0` |  | Lista que traz os encargos pactuados no contrato |
| `data.contractedFinanceCharges[].chargeType` | string | sim |  | JUROS_REMUNERATORIOS_POR_ATRASO, MULTA_ATRASO_PAGAMENTO, JUROS_MORA_ATRASO, IOF_CONTRATACAO, IOF_POR_ATRASO, SEM_ENCARGO, OUTROS | Tipo de encargo pactuado no contrato. |
| `data.contractedFinanceCharges[].chargeAdditionalInfo` | string | não | `pattern=^[^\s](.*[^\s])?$` |  | Campo para informações adicionais.<br>[Restrição] Obrigatório se selecionada a opção 'OUTROS' em Tipo de encargo pactuado no contrato. |
| `data.contractedFinanceCharges[].chargeRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Representa o valor do encargo em percentual pactuado no contrato.<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). |
| `data.hasInsuranceContracted` | boolean | não |  |  | Campo que identifica se existe seguro contratado para o Adiantamento a Depositante, onde seguro contratado é true e não contratado é false. O não envio do campo significa que a instituição não oferece este produto. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /contracts 400`

### Resposta 401: igual à de `GET /contracts 401`

### Resposta 403: igual à de `GET /contracts 403`

### Resposta 404: igual à de `GET /contracts 404`

### Resposta 405: igual à de `GET /contracts 405`

### Resposta 406: igual à de `GET /contracts 406`

### Resposta 422: igual à de `GET /contracts 422`

### Resposta 423: igual à de `GET /contracts 423`

### Resposta 429: igual à de `GET /contracts 429`

### Resposta 500: igual à de `GET /contracts 500`

### Resposta 504: igual à de `GET /contracts 504`

### Resposta 529: igual à de `GET /contracts 529`

### Resposta default: igual à de `GET /contracts default`


## GET /contracts/{contractId}/warranties

Método para obter a lista de garantias vinculadas ao contrato de adiantamento a depositantes identificado por contractId mantido pelo cliente na instituição transmissora. Para os produtos que não possuam garantias deve-se retornar HTTP Status 200 com o objeto “data” vazio, sem nenhum atributo interno.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, unarranged-accounts-overdraft]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Lista de garantias vinculadas ao contrato de adiantamento a depositantes identificado por contractId

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Conjunto de informações referentes às garantias que avalizam a operação de crédito de adiantamento a depositantes |
| `data[].currency` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor da garantia, segundo modelo ISO-4217. p.ex. 'BRL'. Todos os valores monetários informados estão representados com a moeda vigente do Brasil |
| `data[].warrantyType` | string | sim |  | CESSAO_DIREITOS_CREDITORIOS, CAUCAO, PENHOR, ALIENACAO_FIDUCIARIA, HIPOTECA, OPERACOES_GARANTIDAS_PELO_GOVERNO, OUTRAS_GARANTIAS_NAO_FIDEJUSSORIAS, SEGUROS_ASSEMELHADOS, GARANTIA_FIDEJUSSORIA, BENS_ARRENDADOS, GARANTIAS_INTERNACIONAIS, OPERACOES_GARANTIDAS_OUTRAS_ENTIDADES, ACORDOS_COMPENSACAO | Denominação/Identificação do tipo da garantia que avaliza a Modalidade da Operação de Crédito contratada  (Doc 3040, Anexo 12) |
| `data[].warrantySubType` | string | sim |  | ACOES_DEBENTURES, ACORDOS_COMPENSACAO_LIQUIDACAO_OBRIGACOES, APLICACOES_FINANCEIRAS_RENDA_FIXA, APLICACOES_FINANCEIRAS_RENDA_VARIAVEL, APOLICES_CREDITO_EXPORTACAO, CCR_CONVENIO_CREDITOS_RECIPROCOS, CHEQUES, CIVIL, DIREITOS_SOBRE_ALUGUEIS, DEPOSITOS_A_VISTA_A_PRAZO_POUPANCA_OURO_TITULOS_PUBLICOS_FEDERAIS_ART_36, DEPOSITO_TITULOS_EMITIDOS_ENTIDADES_ART_23, DUPLICATAS, EMD_ENTIDADES_MULTILATERAIS_DESENVOLVIMENTO_ART_37, EQUIPAMENTOS, ESTADUAL_OU_DISTRITAL, FATURA_CARTAO_CREDITO, FEDERAL, FCVS_FUNDO_COMPENSACAO_VARIACOES_SALARIAIS, FGI_FUNDO_GARANTIDOR_INVESTIMENTOS, FGPC_FUNDO_GARANTIA_PROMOCAO_COMPETIT, FGTS_FUNDO_GARANTIA_TEMPO_SERVICO, FUNDO_GARANTIDOR_AVAL, GARANTIA_PRESTADA_FGPC_LEI_9531_ART_37, GARANTIA_PRESTADA_FUNDOS_QUAISQUER_OUTROS_MECANISMOS_COBERTURA_RISCO_CREDITO_ART_37, GARANTIA_PRESTADA_TESOURO_NACIONAL_OU_BACEN_ART_37_BENS_DIREITOS_INTEGRANTES_PATRIMONIO_AFETACAO, IMOVEIS, IMOVEIS_RESIDENCIAIS, MITIGADORAS, MUNICIPAL, NAO_MITIGADORAS, NOTAS_PROMISSORIAS_OUTROS_DIREITOS_CREDITO, OUTRAS, OUTROS, OUTROS_BENS, OUTROS_GRAUS, OUTROS_IMOVEIS, OUTROS_SEGUROS_ASSEMELHADOS, PESSOA_FISICA, PESSOA_FISICA_EXTERIOR, PESSOA_JURIDICA, PESSOA_JURIDICA_EXTERIOR, PRIMEIRO_GRAU_BENS_DIREITOS_INTEGRANTES_PATRIMONIO_AFETACAO, PRIMEIRO_GRAU_IMOVEIS_RESIDENCIAIS, PRIMEIRO_GRAU_OUTROS, PROAGRO, PRODUTOS_AGROPECUARIOS_COM_WARRANT, PRODUTOS_AGROPECUARIOS_SEM_WARRANT, SBCE_SOCIEDADE_BRASILEIRA_CREDITO_EXPORTAÇÃO, SEGURO_RURAL, SEM_SUB_TIPO_GARANTIA, TRIBUTOS_RECEITAS_ORCAMENTARIAS, VEICULOS, VEICULOS_AUTOMOTORES | Denominação/Identificação do sub tipo da garantia que avaliza a Modalidade da Operação de Crédito contratada (Doc 3040, Anexo 12). |
| `data[].warrantyAmount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor original da garantia. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>[Restrição] Para casos em que warrantyType for igual a "GARANTIA_FIDEJUSSORIA" o valor da garantia corresponde a uma porcentagem do total garantido.<br>Dessa forma, os casos de garantia fidejussória para os quais não é possível determinar um valor monetário para a garantia devem ser preenchidos com 0.00. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /contracts 400`

### Resposta 401: igual à de `GET /contracts 401`

### Resposta 403: igual à de `GET /contracts 403`

### Resposta 404: igual à de `GET /contracts 404`

### Resposta 405: igual à de `GET /contracts 405`

### Resposta 406: igual à de `GET /contracts 406`

### Resposta 422: igual à de `GET /contracts 422`

### Resposta 423: igual à de `GET /contracts 423`

### Resposta 429: igual à de `GET /contracts 429`

### Resposta 500: igual à de `GET /contracts 500`

### Resposta 504: igual à de `GET /contracts 504`

### Resposta 529: igual à de `GET /contracts 529`

### Resposta default: igual à de `GET /contracts default`


## GET /contracts/{contractId}/scheduled-instalments

Método para obter os dados do cronograma de parcelas do contrato de adiantamento a depositantes identificado por contractId mantido pelo cliente na instituição transmissora

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, unarranged-accounts-overdraft]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados do cronograma de parcelas do contrato de adiantamento a depositantes identificado por contractId

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes ao prazo remanescente e às parcelas de uma operação de crédito de adiantamento a depositante |
| `data.typeNumberOfInstalments` | string | sim |  | DIA, SEMANA, MES, ANO, SEM_PRAZO_TOTAL | Tipo de prazo total do contrato referente à modalidade de crédito informada. |
| `data.totalNumberOfInstalments` | number | não | `maximum=999999` |  | Prazo Total segundo o tipo (dia, semana, mês, ano) referente à Modalidade de Crédito informada.<br>[Restrição] Obrigatoriamente deve ser preenchido caso o typeNumberOfInstalments seja diferente de SEM_PRAZO_TOTAL. |
| `data.typeContractRemaining` | string | sim |  | DIA, SEMANA, MES, ANO, SEM_PRAZO_REMANESCENTE | Tipo de prazo remanescente do contrato referente à modalidade de crédito informada. |
| `data.contractRemainingNumber` | number | não | `maximum=999999` |  | Prazo Remanescente segundo o tipo (dia, semana, mês, ano) referente à Modalidade de Crédito informada.<br>[Restrição] Obrigatoriamente deve ser preenchido caso o typeContractRemaining seja diferente de SEM_PRAZO_REMANESCENTE. |
| `data.paidInstalments` | number | sim | `maximum=999999` |  | Quantidade de prestações pagas. (No caso de modalidades que não possuam parcelas, o número de prestações é igual a zero) |
| `data.dueInstalments` | number | sim | `maximum=999999` |  | Quantidade de prestações a vencer.(No caso de modalidades que não possuam parcelas, o número de prestações é igual a zero) |
| `data.pastDueInstalments` | number | sim | `maximum=999999` |  | Quantidade de prestações vencidas. (No caso de modalidades que não possuam parcelas, o número de prestações é igual a zero) |
| `data.balloonPayments` | array<object> | não | `minItems=1` |  | Lista que traz as datas de vencimento e valor das parcelas não regulares do contrato da modalidade de crédito consultada |
| `data.balloonPayments[].dueDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de vencimento da parcela não regular  a vencer do contrato da modalidade de crédito consultada, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339). p.ex. 2014-03-19 |
| `data.balloonPayments[].amount` | object | sim |  |  | Valor monetário da parcela não regular a vencer. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.balloonPayments[].amount.amount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  |  |
| `data.balloonPayments[].amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /contracts 400`

### Resposta 401: igual à de `GET /contracts 401`

### Resposta 403: igual à de `GET /contracts 403`

### Resposta 404: igual à de `GET /contracts 404`

### Resposta 405: igual à de `GET /contracts 405`

### Resposta 406: igual à de `GET /contracts 406`

### Resposta 422: igual à de `GET /contracts 422`

### Resposta 423: igual à de `GET /contracts 423`

### Resposta 429: igual à de `GET /contracts 429`

### Resposta 500: igual à de `GET /contracts 500`

### Resposta 504: igual à de `GET /contracts 504`

### Resposta 529: igual à de `GET /contracts 529`

### Resposta default: igual à de `GET /contracts default`


## GET /contracts/{contractId}/payments

Método para obter os dados de pagamentos do contrato de adiantamento a depositantes identificado por contractId mantido pelo cliente na instituição transmissora

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, unarranged-accounts-overdraft]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados de pagamentos do contrato de adiantamento a depositantes identificado por contractId

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes aos pagamentos realizados de uma operação de crédito de adiantamento a depositantes |
| `data.paidInstalments` | number | não | `maximum=999` |  | Quantidade total de parcelas pagas do contrato referente à Modalidade de Crédito informada. |
| `data.contractOutstandingBalance` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor necessário para o cliente liquidar a dívida, ou seja, este campo deve ser preenchido com o saldo devedor atualizado descrito no DDC (Documento Descritivo de Crédito). |
| `data.releases` | array<object> | sim | `minItems=0` |  | Lista dos pagamentos realizados no período |
| `data.releases[].paymentId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição para representar o pagamento individual. |
| `data.releases[].isOverParcelPayment` | boolean | sim |  |  | Identifica se é um pagamento pactuado (false) ou avulso (true). |
| `data.releases[].instalmentId` | string | não | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identificador de parcela, de responsabilidade de cada Instituição transmissora.<br>[Restrição] Informação de envio obrigatório quando isOverParcelPayment tiver o valor FALSE. |
| `data.releases[].paidDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data efetiva do pagamento referente ao contrato da modalidade de crédito consultada, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339). p.ex. 2014-03-19 |
| `data.releases[].currency` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor monetário informado, segundo modelo ISO-4217. p.ex. 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.releases[].paidAmount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor do pagamento referente ao  contrato da modalidade de crédito consultada.<br>Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.releases[].overParcel` | object | não |  |  | Objeto das tarifas e encargos que foram pagos fora da parcela.<br>[Restrição] Informação deve ser enviada caso ela exista. |
| `data.releases[].overParcel.fees` | array<object> | sim | `minItems=0` |  | Lista das tarifas que foram pagas fora da parcela, só para pagamento avulso. |
| `data.releases[].overParcel.fees[].feeName` | string | sim | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Denominação da Tarifa pactuada. |
| `data.releases[].overParcel.fees[].feeCode` | string | sim | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Sigla identificadora da tarifa pactuada. |
| `data.releases[].overParcel.fees[].feeAmount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor monetário da tarifa pactuada no contrato.<br>Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.releases[].overParcel.charges` | array<object> | sim | `minItems=0` |  | Lista dos encargos que foram pagos fora da parcela. |
| `data.releases[].overParcel.charges[].chargeType` | string | sim |  | JUROS_REMUNERATORIOS_POR_ATRASO, MULTA_ATRASO_PAGAMENTO, JUROS_MORA_ATRASO, IOF_CONTRATACAO, IOF_POR_ATRASO, SEM_ENCARGO, OUTROS | Tipo de encargo pactuado no contrato. |
| `data.releases[].overParcel.charges[].chargeAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Campo livre para preenchimento das informações adicionais referente ao encargo.<br>[Restrição] Obrigatório quando chargeType for igual 'OUTROS'. |
| `data.releases[].overParcel.charges[].chargeAmount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor do pagamento do encargo pago fora da parcela. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /contracts 400`

### Resposta 401: igual à de `GET /contracts 401`

### Resposta 403: igual à de `GET /contracts 403`

### Resposta 404: igual à de `GET /contracts 404`

### Resposta 405: igual à de `GET /contracts 405`

### Resposta 406: igual à de `GET /contracts 406`

### Resposta 422: igual à de `GET /contracts 422`

### Resposta 423: igual à de `GET /contracts 423`

### Resposta 429: igual à de `GET /contracts 429`

### Resposta 500: igual à de `GET /contracts 500`

### Resposta 504: igual à de `GET /contracts 504`

### Resposta 529: igual à de `GET /contracts 529`

### Resposta default: igual à de `GET /contracts default`

