# API Credit-cards-accounts - Open Finance Brasil — 2.4.0

Fonte: `conhecimento/openapi/credit-cards/2.4.0.yaml`

## Descrição geral

API de contas de pagamento pós-pagas do Open Finance Brasil – Fase 2.
API que retorna informações de contas de pagamento pós-paga mantidas nas instituições transmissoras por seus clientes, incluindo dados como denominação, produto, bandeira, limites de crédito, informações sobre transações de pagamento efetuadas e faturas.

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
Relacionamos a seguir as `permissions` necessárias para a consulta de dados em cada `endpoint` da presente API.\
### `/accounts/{creditCardAccountId}/bills`
  - description:
    - Só deve ser informada uma fatura já fechada.
    - Qualquer pagamento deve ser contado para a última fatura fechada.
### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`
  - description:
    - A lista a retornar se refere a transações após conciliado
### `/accounts/{creditCardAccountId}/transactions`
  - description:
    - A lista a retornar se refere a transações após conciliado

## Permissions necessárias para a API Credit-cards-accounts

Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:

### `/accounts`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_READ**
### `/accounts/{creditCardAccountId}`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_READ**
### `/accounts/{creditCardAccountId}/bills`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_BILLS_READ**
### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ**
### `/accounts/{creditCardAccountId}/limits`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_LIMITS_READ**
### `/accounts/{creditCardAccountId}/transactions`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**
### `/accounts/{creditCardAccountId}/transactions-current`
  - permissions:
    - GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**

## Data de imutabilidade por tipo de transação
O identificador de transações de cartão de crédito é de envio obrigatório no Open Finance Brasil. De acordo com o tipo da transação deve haver o envio de um identificador único, estável e imutável, conforme tabela abaixo.
```
  |-------------------|-------------------------|-----------------------|
  | Tipo de Transação | Data da Obrigatoriedade | Data da Imutabilidade |
  |-------------------|-------------------------|-----------------------|
  | PAGAMENTO         | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | PAGAMENTO_FATURA  | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | TARIFA            | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | OPERACOES_CRED    | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | ESTORNO           | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | CASHBACK          | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  | OUTROS            | D0                      | Fatura fechada        |
  |-------------------|-------------------------|-----------------------|
  ```

Servidores: https://api.banco.com.br/open-banking/credit-cards-accounts/v2, https://apih.banco.com.br/open-banking/credit-cards-accounts/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/accounts` | Conjunto de informações das Contas de pagamento pós paga |
| GET | `/accounts/{creditCardAccountId}` | Obtém os dados de identificação da conta identificada por creditCardAccountId. |
| GET | `/accounts/{creditCardAccountId}/bills` | Obtém a lista de faturas da conta identificada por creditCardAccountId. |
| GET | `/accounts/{creditCardAccountId}/bills/{billId}/transactions` | Obtém a lista de transações da conta identificada por creditCardAccountId e billId. |
| GET | `/accounts/{creditCardAccountId}/limits` | Obtém os limites da conta identificada por creditCardAccountId. |
| GET | `/accounts/{creditCardAccountId}/transactions` | Obtém a lista de transações da conta identificada por creditCardAccountId. |
| GET | `/accounts/{creditCardAccountId}/transactions-current` | Obtém a lista de transações recentes (últimos 7 dias) da conta identificada por creditCardAccountId. |

## GET /accounts

Método para obter a lista de contas de pagamento pós-paga mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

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

Conjunto de informações das Contas de pagamento pós paga

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Conjunto de informações de conta de pagamento pós-paga |
| `data[].creditCardAccountId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `data[].brandName` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro – o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].name` | string | sim | `maxLength=50 pattern=[\w\W\s]*` |  | Denominação/Identificação do nome da conta de pagamento pós-paga (cartão). Conforme CIRCULAR Nº 3.680,BCB, 2013: 'conta de pagamento pós-paga: destinada à execução de transações de pagamento que independem do aporte prévio de recursos |
| `data[].productType` | string | sim |  | CLASSIC_NACIONAL, CLASSIC_INTERNACIONAL, GOLD, PLATINUM, INFINITE, ELECTRON, STANDARD_NACIONAL, STANDARD_INTERNACIONAL, ELETRONIC, BLACK, REDESHOP, MAESTRO_MASTERCARD_MAESTRO, GREEN, BLUE, BLUEBOX, PROFISSIONAL_LIBERAL, CHEQUE_ELETRONICO, CORPORATIVO, EMPRESARIAL, COMPRAS, BASICO_NACIONAL, BASICO_INTERNACIONAL, NANQUIM, GRAFITE, MAIS, OUTROS | Categoria atribuída a um cartão de pagamento, sob uma certa denominação, que lhe agrega um conjunto de vantagens, diferenciando-o de acordo com o perfil do portador. |
| `data[].productAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Informações complementares se tipo de Cartão 'OUTROS' |
| `data[].creditCardNetwork` | string | sim |  | VISA, MASTERCARD, AMERICAN_EXPRESS, DINERS_CLUB, HIPERCARD, BANDEIRA_PROPRIA, CHEQUE_ELETRONICO, ELO, OUTRAS | Categoria de Bandeiras de Cartões de Crédito (Instituidor do arranjo de pagamento).<br>Bandeira é a detentora de todos os direitos e deveres da utilização da marca estampada no cartão, inclusive as bandeiras pertencentes aos emissores. |
| `data[].networkAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Texto livre para especificar categoria de bandeira marcada como 'OUTRAS' |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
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


## GET /accounts/{creditCardAccountId}

Método para obter os dados de identificação da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |

### Resposta 200

Dados de identificação da conta identificada por creditCardAccountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes à identificação da conta de pagamento pós-paga. |
| `data.name` | string | sim | `maxLength=50 pattern=[\w\W\s]*` |  | Denominação/Identificação do nome da conta de pagamento pós-paga (cartão). Conforme CIRCULAR Nº 3.680,BCB, 2013: 'conta de pagamento pós-paga: destinada à execução de transações de pagamento que independem do aporte prévio de recursos'. |
| `data.productType` | string | sim |  | CLASSIC_NACIONAL, CLASSIC_INTERNACIONAL, GOLD, PLATINUM, INFINITE, ELECTRON, STANDARD_NACIONAL, STANDARD_INTERNACIONAL, ELETRONIC, BLACK, REDESHOP, MAESTRO_MASTERCARD_MAESTRO, GREEN, BLUE, BLUEBOX, PROFISSIONAL_LIBERAL, CHEQUE_ELETRONICO, CORPORATIVO, EMPRESARIAL, COMPRAS, BASICO_NACIONAL, BASICO_INTERNACIONAL, NANQUIM, GRAFITE, MAIS, OUTROS | Categoria atribuída a um cartão de pagamento, sob uma certa denominação, que lhe agrega um conjunto de vantagens, diferenciando-o de acordo com o perfil do portador. |
| `data.productAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Informações complementares se tipo de Cartão 'OUTROS' |
| `data.creditCardNetwork` | string | sim |  | VISA, MASTERCARD, AMERICAN_EXPRESS, DINERS_CLUB, HIPERCARD, BANDEIRA_PROPRIA, CHEQUE_ELETRONICO, ELO, OUTRAS | Categoria de Bandeiras de Cartões de Crédito (Instituidor do arranjo de pagamento).<br>Bandeira é a detentora de todos os direitos e deveres da utilização da marca estampada no cartão, inclusive as bandeiras pertencentes aos emissores. |
| `data.networkAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Texto livre para especificar categoria de bandeira marcada como 'OUTRAS'. |
| `data.paymentMethod` | array<object> | sim | `minItems=0` |  | Listagem dos cartões (ex.: virtual/adicional/titular) associados a conta cartão consentida, conforme disponíveis ao usuário nos canais proprietários.<br>O envio da listagem paymentMethod vazia só deve ocorrer nos seguintes cenários:<br>- Conta com pagamento ativo, mas com todos os métodos de pagamentos cancelados;<br>- Conta nova sem emissão de métodos de pagamentos;<br>- Conta com cartão no-name: entrega de cartão emergencial ao cliente sem dados do cliente no plástico;<br>- Conta bloqueada por furto, roubo ou perda: cartão está inativo e aguardando embossing de novo cartão;<br>- Conta suspensa: conta suspensa por falta de pagamento, suspensão judicial, entre outros, no entanto cartão se mantém em posse do cliente;<br>- Conta inativa: sem utilização de cartão por mais de X dias, no entanto cartão ainda está atrelado ao cliente;<br>- Conta aguardando / revisão da análise do cliente: cliente já solicitou cartão, embossing em processo, mas ainda há análises adicionais (ex.: fraude), para serem concluídas. |
| `data.paymentMethod[].identificationNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Número de identificação do cartão: corresponde aos 4 últimos dígitos do cartão para pessoa natural, ou então, preencher com um identificador para pessoa jurídica, com as características definidas para os IDs no Open Finance. |
| `data.paymentMethod[].isMultipleCreditCard` | boolean | sim |  |  | Indica se o Cartão de crédito associado à conta pagamento pós-paga é múltiplo ou não. Cartões denominados múltiplos possuem tanto a função crédito quanto a função débito, devendo o proprietário do cartão, no momento de sua utilização, informar se o pagamento é na função crédito (que leva a um pagamento futuro, por meio de uma fatura do cartão de crédito) ou na função débito. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`


## GET /accounts/{creditCardAccountId}/bills

Método para obter a lista de faturas da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.\
Só deve ser informada uma fatura já fechada.\
Qualquer pagamento deve ser contado para a última fatura fechada.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromDueDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. |
| `toDueDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. |

### Resposta 200

Dados referentes à lista de faturas da conta identificada por creditCardAccountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Conjunto das informações referentes a lista de faturas associadas à conta de pagamento pós-paga |
| `data[].billId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código único e imutável que identifica a fatura. |
| `data[].dueDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de vencimento da Fatura, que aparece para pagamento pelo cliente |
| `data[].billClosingDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | data de fechamento da Fatura |
| `data[].billTotalAmount` | object | sim |  |  | Valor total da faturas.<br>O campo deve assumir valor positivo para saldo devedor e negativo para saldo credor. |
| `data[].billTotalAmount.amount` | string | sim | `format=double minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor total da faturas. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data[].billTotalAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].billMinimumAmount` | object | sim |  |  | Valor do pagamento minimo da fatura |
| `data[].billMinimumAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor do pagamento minimo da fatura |
| `data[].billMinimumAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].isInstalment` | boolean | sim |  |  | Indica se a fatura permite parcelamento (true) ou não (false). |
| `data[].financeCharges` | array<object> | não | `minItems=1` |  | Lista dos encargos cobrados na fatura |
| `data[].financeCharges[].type` | string | sim |  | JUROS_REMUNERATORIOS_ATRASO_PAGAMENTO_FATURA, MULTA_ATRASO_PAGAMENTO_FATURA, JUROS_MORA_ATRASO_PAGAMENTO_FATURA, IOF, OUTROS | Traz a denominação dos Encargos que<br>incidem na fatura da conta de pagamento pós-paga. (Vide Enum)<br>- Juros remuneratórios por atraso no pagamento da fatura<br>- Multa por atraso no pagamento da fatura<br>- Juros de mora por atraso no pagamento da fatura<br>- IOF<br>- Outros |
| `data[].financeCharges[].additionalInfo` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Campo livre, de preenchimento obrigatório se selecionado tipo de encargo 'OUTROS' |
| `data[].financeCharges[].amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor cobrado pelo encargo. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data[].financeCharges[].currency` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor cobrado pelo encargo, segundo modelo ISO-4217. p.ex. 'BRL'<br>Todos os saldos informados estão representados com a moeda vigente do Brasil. |
| `data[].payments` | array<object> | sim | `minItems=0` |  | Lista que traz os valores relativos aos pagamentos da Fatura da conta de pagamento pós-paga.<br>Pagamentos efetuados a partir do momento que uma nova fatura é fechada e exposta, devem estar listados na fatura fechada, até que haja um novo fechamento. |
| `data[].payments[].valueType` | string | sim |  | VALOR_PAGAMENTO_FATURA_PARCELADO, VALOR_PAGAMENTO_FATURA_REALIZADO, OUTRO_VALOR_PAGO_FATURA | Traz os tipos dos valores relativos aos pagamentos da fatura da conta de pagamento pós-paga: (Vide Enum)<br>- Valor de pagamento da fatura com parcelamento<br>- Valor pagamento da fatura realizado<br>- Outro Valor pago na fatura<br>VALOR_PAGAMENTO_FATURA_PARCELADO: Quando o pagamento corresponde ao fato gerador para abertura do plano de parcelamento da fatura<br>VALOR_PAGAMENTO_FATURA_REALIZADO: Quando o pagamento corresponde ao valor total da fatura<br>OUTRO_VALOR_PAGO_FATURA: Demais casos |
| `data[].payments[].paymentDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data efetiva de quando o Pagamento da fatura foi realizado |
| `data[].payments[].paymentMode` | string | sim |  | DEBITO_CONTA_CORRENTE, BOLETO_BANCARIO, AVERBACAO_FOLHA, PIX | Traz as formas de efetivação do pagamento realizado: (Vide Enum)<br>- Débito em conta corrente<br>- Boleto bancário<br>- Averbação em folha<br>- PIX |
| `data[].payments[].amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor pagamento segundo o valueType.<br>Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>O campo não pode assumir valor negativo por se tratar de um pagamento. |
| `data[].payments[].currency` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor de pagamento da fatura, segundo modelo ISO-4217. p.ex. 'BRL' Todos os valores informados estão representados com a moeda vigente do Brasil |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`


## GET /accounts/{creditCardAccountId}/bills/{billId}/transactions

Método para obter a lista de transações da conta de pagamento pós-paga identificada por creditCardAccountId e billId mantida pelo cliente na instituição transmissora. 
A lista a retornar se refere a transações após conciliado.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |
| `billId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da fatura. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `toTransactionDate` seja informado.<br>Caso não seja informado os campos de filtro deve se retornar todas as transações correspondentes a fatura.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `toTransactionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `fromTransactionDate` seja informado.<br>Caso não seja informado os campos de filtro deve se retornar todas as transações correspondentes a fatura.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `transactionType` | query | não | `type=string enum=['PAGAMENTO', 'PAGAMENTO_FATURA', 'TARIFA', 'OPERACOES_CREDITO_CONTRATADAS_CARTAO', 'ESTORNO', 'CASHBACK', 'OUTROS']` | Traz os tipos de Transação |
| `payeeMCC` | query | não | `type=number format=int32 maximum=9999` | MCC é o Merchant Category Code, ou o código da categoria do estabelecimento comercial. Os MCCs são agrupados segundo suas similaridades |

### Resposta 200

Dados das lista de transações da conta identificada obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista que traz os valores relativos aos saldos do Limite de crédito total da conta de pagamento pós-paga |
| `data[].transactionId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição que mantém a conta para representar a transação individual.<br>É esperado que o `transactionId` seja único, imutável e estável. |
| `data[].identificationNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Número de identificação do cartão: corresponde aos 4 últimos dígitos do cartão para PF, ou então, preencher com um identificador para PJ, com as caracteristicas definidas para os IDs no Open Finance. |
| `data[].transactionName` | string | sim | `maxLength=200 pattern=[\w\W\s]*` |  | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato e fatura). |
| `data[].billId` | string | não | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código único e imutável que identifica a fatura onde consta a transação informada. |
| `data[].creditDebitType` | string | sim |  | CREDITO, DEBITO | Indicador do tipo de lançamento:<br>Débito (no extrato) Em um extrato bancário, os débitos, marcados com a letra “D” ao lado do valor registrado, informam as saídas de dinheiro na conta-corrente.<br>Crédito (no extrato) Em um extrato bancário, os créditos, marcados com a letra “C” ao lado do valor registrado, informam as entradas de dinheiro na conta-corrente. |
| `data[].transactionType` | string | sim |  | PAGAMENTO, PAGAMENTO_FATURA, TARIFA, OPERACOES_CREDITO_CONTRATADAS_CARTAO, ESTORNO, CASHBACK, OUTROS | Traz os tipos de transações. O tipo `PAGAMENTO_FATURA` deve ser utilizado para pagamentos parciais (liberação de limite ou pagamento mínimo, por exemplo) ou total de fatura. |
| `data[].transactionalAdditionalInfo` | string | não | `maxLength=140 pattern=^\S[\s\S]*$` |  | Campo livre, de preenchimento obrigatório quando selecionado tipo de transação "OUTROS" |
| `data[].paymentType` | string | não |  | A_VISTA, A_PRAZO | Traz os tipos de pagamento.<br>[Restrição] Preenchimento obrigatório se Tipo de Transação selecionada for 'PAGAMENTO'. |
| `data[].feeType` | string | não |  | ANUIDADE, SAQUE_CARTAO_BRASIL, SAQUE_CARTAO_EXTERIOR, AVALIACAO_EMERGENCIAL_CREDITO, EMISSAO_SEGUNDA_VIA, TARIFA_PAGAMENTO_CONTAS, SMS, OUTRA | Traz os tipos de Tarifas: (Vide Enum) Anuidade, Saque com cartão no Brasil, Saque com cartão no exterior, Avaliação emergencial de crédito, Emissão segunda via, Tarifa pagamento de contas, SMS, OUTRA.<br>[Restrição] Preenchimento obrigatório se Tipo de Transação selecionada for 'TARIFA'. |
| `data[].feeTypeAdditionalInfo` | string | não | `maxLength=140 pattern=^\S[\s\S]*$` |  | Campo livre, de preenchimento obrigatório quando selecionada tipo de tarifa "OUTRA" |
| `data[].otherCreditsType` | string | não |  | CREDITO_ROTATIVO, PARCELAMENTO_FATURA, EMPRESTIMO, OUTROS | Traz outros tipos de crédito contratados no cartão.<br>[Restrição] Preenchimento obrigatório se o tipo transação selecionado for 'OPERACOES_CREDITO_CONTRATADAS_CARTAO'. |
| `data[].otherCreditsAdditionalInfo` | string | não | `maxLength=50 pattern=^\S[\s\S]*$` |  | Campo livre para preenchimento de dados adicionais de outros tipos de crédito contratados no cartão.<br>[Restrição] Preenchimento obrigatório quando selecionado no campo outros tipos de crédito "OUTROS". |
| `data[].chargeIdentificator` | number | não | `format=integer minimum=1 maximum=999` |  | Número da parcela que está sendo informada.<br>[Restrição] Preenchimento obrigatório se Tipo de Pagamento (paymentType) selecionada for 'A_PRAZO'. |
| `data[].chargeNumber` | number | não | `format=integer maximum=999` |  | Quantidade de parcelas.<br>[Restrição] O campo deve ser preenchido quando houverem parcelas relacionadas a transação. |
| `data[].brazilianAmount` | object | sim |  |  | Valor da transação expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais, em moeda corrente do Brasil. Deve ser o valor de amount convertido para BRL (em caso de compra internacional) ou o mesmo valor de amount (em caso de compra nacional). |
| `data[].brazilianAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].brazilianAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].amount` | object | sim |  |  | Valor original da transação. Expresso em valor monetário com no mínimo 2 casas decimais e no máximo 4 casas decimais. Deve ser sempre preenchido com o valor original da transação independente da nacionalidade, sem convertê-lo. |
| `data[].amount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionDateTime` | string | sim | `format=date-time maxLength=24 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)\.(?:[0-9]){3}Z$)` |  | Data e hora da transação.<br>Nas compras parceladas, o `transactionDateTime` deve ser idêntico em todas as parcelas. O campo deve obrigatoriamente refletir a informação exibida ao cliente nos canais digitais da instituição, com precisão de data, hora e minuto — mesmo que a instituição não exiba esse nível de granularidade em seus canais. Nesses casos, os segundos e milissegundos podem ser preenchidos com zero (0). Exemplo: 2024-01-29T11:15:00.000Z. |
| `data[].billPostDate` | string | sim | `format=date maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data em que a transação foi inserida na fatura. |
| `data[].payeeMCC` | number | não | `format=integer maximum=2147483647` |  | O MCC ou o código da categoria do estabelecimento comercial. Os MCCs são agrupados segundo suas similaridades. O MCC é usado para classificar o negócio pelo tipo fornecido de bens ou serviços. Os MCCs são atribuídos por tipo de comerciante (por exemplo, um para hotéis, um para lojas de materiais de escritório, etc.) ou por nome de comerciante (por exemplo, 3000 para a United Airlines).<br>[Restrição] Informação de envio obrigatório quando o valor do campo transactionType for igual a PAGAMENTO. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`


## GET /accounts/{creditCardAccountId}/limits

Método para obter os limites da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |

### Resposta 200

Dados dos limites da conta identificada por creditCardAccountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | [Restrição] O envio dos dados de limites deve seguir as seguintes orientações:<br>- A lista vazia deve ser interpretada como a ausência da informação;<br>- Cenário de limite com valor zerado, deve ter um registro explícito informando o valor como zero;<br>- Cenário de "cartão sem limite", isto é, cartões em que o uso do limite é flexível, deve ser informado em um registro explícito com isLimitFlexible como true;<br>- Os limites globais devem ser compartilhados na lista de limites, definidos pelo enum CONSOLIDADO, no campo consolidationType. Limites já incluídos no global não devem ser compartilhados, para não ocorrer redundância de informações;<br>- Limites segregados, que não fazem parte do global, devem ser compartilhados pelo enum INDIVIDUAL, no campo consolidationType.<br>- Cartões virtuais, só devem ter seu limite listado caso o limite do mesmo for segregado do global, assim, devem ser compartilhados pelo enum INDIVIDUAL, no campo consolidationType.<br>- Só devem ser compartilhados limites de cartões ativos. Exclusivamente no caso de contas cartões canceladas, enviar lista vazia. |
| `data[].creditLineLimitType` | string | sim |  | LIMITE_CREDITO_TOTAL, LIMITE_CREDITO_MODALIDADE_OPERACAO | Indicador do tipo de limite<br>LIMITE_CREDITO_TOTAL: Limite de crédito total aplicado a conta cartão.<br>LIMITE_CREDITO_MODALIDADE_OPERACAO: Limite de crédito por modalidade desse conta cartão (observar lineName e listar os aplicáveis da instituição). |
| `data[].consolidationType` | string | sim |  | CONSOLIDADO, INDIVIDUAL | Indicador que permite informar se o valor do limite é consolidado ou individual.<br>CONSOLIDADO: utilizado quando o limite da conta cartão é compartilhado entre todos os métodos de pagamento (paymentMethod) atrelados a conta.<br>INDIVIDUAL: Utilizado quando cada método de pagamento (paymentMethod) possui seu limite segregado. |
| `data[].identificationNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Número de identificação do cartão: corresponde aos 4 últimos dígitos do cartão para PF, ou então, preencher com um identificador para PJ, com as caracteristicas definidas para os IDs no Open Finance. |
| `data[].lineName` | string | não |  | CREDITO_A_VISTA, CREDITO_PARCELADO, SAQUE_CREDITO_BRASIL, SAQUE_CREDITO_EXTERIOR, EMPRESTIMO_CARTAO_CONSIGNADO, OUTROS |  |
| `data[].lineNameAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Campo de preenchimento obrigatório se selecionada a opção 'OUTRAS' em lineName. |
| `data[].isLimitFlexible` | boolean | sim |  |  | True= Indica que a conta cartão possui limite total flexível ou “sem limite”. False = Indica que a conta cartão possui limite predeterminado exibido no canal para o cliente. |
| `data[].limitAmount` | object | não |  |  | Valor total do limite concedido. |
| `data[].limitAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor total do limite informado expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>[Restrição] O campo é obrigatório caso isLimitFlexible for igual a false. |
| `data[].limitAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao limite informado, segundo modelo ISO-4217. p.ex. 'BRL.'<br>Todos os limite informados estão representados com a moeda vigente do Brasil.<br>[Restrição] O campo é obrigatório caso isLimitFlexible for igual a false. |
| `data[].limitAmount.limitAmountReason` | string | não | `maxLength=200 pattern=[\w\W\s]*` |  | Razão pela qual o valor total do limite informado está igual a zero.<br>[Restrição] Campo de preenchimento obrigatório quando limitAmount for igual a 0.00. |
| `data[].usedAmount` | object | sim |  |  | Valor utilizado do limite informado.<br>Limites extras fornecidos ou contratados e usados pelo cliente devem ser somados neste campo.<br>Assim, se o valor deste campo for maior que o limite do cliente, significa o uso e contratação de limites extras no cartão. |
| `data[].usedAmount.amount` | string | sim | `format=double minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor utilizado do limite informado expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data[].usedAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao limite informado, segundo modelo ISO-4217. p.ex. 'BRL.'<br>Todos os saldos informados estão representados com a moeda vigente do Brasil. |
| `data[].availableAmount` | object | não |  |  | Valor disponível do limite informado |
| `data[].availableAmount.amount` | string | não | `format=double minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor disponível do limite informado expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>[Restrição] O campo é obrigatório caso isLimitFlexible for igual a false. |
| `data[].availableAmount.currency` | string | não | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao limite informado, segundo modelo ISO-4217. p.ex. 'BRL.'<br>Todos os saldos informados estão representados com a moeda vigente do Brasil.<br>[Restrição] O campo é obrigatório caso isLimitFlexible for igual a false. |
| `data[].customizedLimitAmount` | object | não |  |  | Valor total do limite customizado pelo cliente nos canais eletrônicos da instituição. Esse objeto é de envio obrigatório nos casos em que a instituição permita ao cliente alterar o seu limite. |
| `data[].customizedLimitAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor total do limite informado expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data[].customizedLimitAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao limite informado, segundo modelo ISO-4217. p.ex. 'BRL.' Todos os limite informados estão representados com a moeda vigente do Brasil. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`


## GET /accounts/{creditCardAccountId}/transactions

Método para obter a lista de transações histórica (últimos 12 meses, ou recorte desse período) da conta de pagamento pós-paga identificada por `creditCardAccountId` mantida pelo cliente na instituição transmissora. 
A lista a retornar se refere a transações após conciliado. A lista deve ser ordenada da transação mais recente para a mais antiga.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `toTransactionDate` seja informado.<br>Caso não seja informado, deve ser assumido o dia atual.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `toTransactionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `fromTransactionDate` seja informado.<br>Caso não seja informado, deve ser assumido o dia atual.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `transactionType` | query | não | `type=string enum=['PAGAMENTO', 'PAGAMENTO_FATURA', 'TARIFA', 'OPERACOES_CREDITO_CONTRATADAS_CARTAO', 'ESTORNO', 'CASHBACK', 'OUTROS']` | Traz os tipos de Transação |
| `payeeMCC` | query | não | `type=number format=int32 maximum=9999` | MCC é o Merchant Category Code, ou o código da categoria do estabelecimento comercial. Os MCCs são agrupados segundo suas similaridades |

### Resposta 200

Dados das lista de transações da conta identificada obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista que traz os valores relativos aos saldos do Limite de crédito total da conta de pagamento pós-paga |
| `data[].transactionId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único e imutável prestado pela instituição que mantém a conta para representar a transação individual.<br>Só devem ser compartilhadas transações após conciliação, fazendo com que o `transactionId` seja imutável. |
| `data[].identificationNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Número de identificação do cartão: corresponde aos 4 últimos dígitos do cartão para PF, ou então, preencher com um identificador para PJ, com as caracteristicas definidas para os IDs no Open Finance. |
| `data[].transactionName` | string | sim | `maxLength=200 pattern=[\w\W\s]*` |  | Literal usada na instituição financeira para identificar a transação. A informação apresentada precisa ser a mesma utilizada nos canais eletrônicos da instituição (extrato e fatura). |
| `data[].billId` | string | não | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código único e imutável que identifica a fatura onde consta a transação informada.<br>Preencher apenas para casos de transação em fatura fechada, ou seja, este campo não é esperado em casos de transação em fatura aberta. |
| `data[].creditDebitType` | string | sim |  | CREDITO, DEBITO | Indicador do tipo de lançamento:<br>Débito (no extrato) Em um extrato bancário, os débitos, marcados com a letra “D” ao lado do valor registrado, informam as saídas de dinheiro na conta-corrente.<br>Crédito (no extrato) Em um extrato bancário, os créditos, marcados com a letra “C” ao lado do valor registrado, informam as entradas de dinheiro na conta-corrente. |
| `data[].transactionType` | string | sim |  | PAGAMENTO, PAGAMENTO_FATURA, TARIFA, OPERACOES_CREDITO_CONTRATADAS_CARTAO, ESTORNO, CASHBACK, OUTROS | Traz os tipos de transações. O tipo `PAGAMENTO_FATURA` deve ser utilizado para pagamentos parciais (liberação de limite ou pagamento mínimo, por exemplo) ou total de fatura. |
| `data[].transactionalAdditionalInfo` | string | não | `maxLength=140 pattern=^\S[\s\S]*$` |  | Campo livre, de preenchimento obrigatório quando selecionado tipo de transação "OUTROS" |
| `data[].paymentType` | string | não |  | A_VISTA, A_PRAZO | Traz os tipos de pagamento.<br>[Restrição] Preenchimento obrigatório se Tipo de Transação selecionada for 'PAGAMENTO'. |
| `data[].feeType` | string | não |  | ANUIDADE, SAQUE_CARTAO_BRASIL, SAQUE_CARTAO_EXTERIOR, AVALIACAO_EMERGENCIAL_CREDITO, EMISSAO_SEGUNDA_VIA, TARIFA_PAGAMENTO_CONTAS, SMS, OUTRA | Traz os tipos de Tarifas: (Vide Enum) Anuidade, Saque com cartão no Brasil, Saque com cartão no exterior, Avaliação emergencial de crédito, Emissão segunda via, Tarifa pagamento de contas, SMS, OUTRA.<br>[Restrição] Preenchimento obrigatório se Tipo de Transação selecionada for 'TARIFA'. |
| `data[].feeTypeAdditionalInfo` | string | não | `maxLength=140 pattern=^\S[\s\S]*$` |  | Campo livre, de preenchimento obrigatório quando selecionada tipo de tarifa "OUTRA" |
| `data[].otherCreditsType` | string | não |  | CREDITO_ROTATIVO, PARCELAMENTO_FATURA, EMPRESTIMO, OUTROS | Traz outros tipos de crédito contratados no cartão.<br>[Restrição] Preenchimento obrigatório se o tipo transação selecionado for 'OPERACOES_CREDITO_CONTRATADAS_CARTAO'. |
| `data[].otherCreditsAdditionalInfo` | string | não | `maxLength=50 pattern=^\S[\s\S]*$` |  | Campo livre para preenchimento de dados adicionais de outros tipos de crédito contratados no cartão.<br>[Restrição] Preenchimento obrigatório quando selecionado no campo outros tipos de crédito "OUTROS". |
| `data[].chargeIdentificator` | number | não | `format=integer minimum=1 maximum=999` |  | Número da parcela que está sendo informada.<br>[Restrição] Preenchimento obrigatório se Tipo de Pagamento (paymentType) selecionada for 'A_PRAZO'. |
| `data[].chargeNumber` | number | não | `format=integer maximum=999` |  | Quantidade de parcelas.<br>[Restrição] O campo deve ser preenchido quando houverem parcelas relacionadas a transação. |
| `data[].brazilianAmount` | object | sim |  |  | Valor da transação expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais, em moeda corrente do Brasil.<br>Deve ser o valor de amount convertido para BRL (em caso de compra internacional) ou o mesmo valor de amount (em caso de compra nacional).<br>Para compras parceladas o valor do campo deve corresponder ao valor da parcela. |
| `data[].brazilianAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].brazilianAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].amount` | object | sim |  |  | Valor original da transação. Expresso em valor monetário com no mínimo 2 casas decimais e no máximo 4 casas decimais.<br>Deve ser sempre preenchido com o valor original da transação independente da nacionalidade, sem convertê-lo.<br>Para compras parceladas o valor do campo deve corresponder ao valor da parcela. |
| `data[].amount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionDateTime` | string | sim | `format=date-time maxLength=24 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)\.(?:[0-9]){3}Z$)` |  | Data e hora da transação.<br>Nas compras parceladas, o `transactionDateTime` deve ser idêntico em todas as parcelas. O campo deve obrigatoriamente refletir a informação exibida ao cliente nos canais digitais da instituição, com precisão de data, hora e minuto — mesmo que a instituição não exiba esse nível de granularidade em seus canais. Nesses casos, os segundos e milissegundos podem ser preenchidos com zero (0). Exemplo: 2024-01-29T11:15:00.000Z. |
| `data[].billPostDate` | string | sim | `format=date maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data em que a transação foi inserida na fatura.<br>Preencher o campo com a data dummy: 0001-01-01, apenas para os casos nos quais ainda não houver a data de inserção na fatura. |
| `data[].billForecastDate` | string | sim | `pattern=^(\d{4})-(1[0-2]\|0?[1-9])$` |  | Mês e ano em que a transação/parcela será faturada, podendo ser uma fatura aberta, futura ou fechada.<br>- Caso seja uma transação futura, essa data poderá ser ajustada conforme o cliente altere os ciclos de sua fatura. Independentemente disso, o mês e o ano devem corresponder exatamente à previsão de cobrança dessa parcela.<br>- Todas as transações devem ser refletidas de forma idêntica aos canais digitais, e, caso não estejam nos canais, devem ser apresentadas conforme a previsão de cobrança da casa. |
| `data[].payeeMCC` | number | não | `format=integer maximum=2147483647` |  | O MCC ou o código da categoria do estabelecimento comercial. Os MCCs são agrupados segundo suas similaridades. O MCC é usado para classificar o negócio pelo tipo fornecido de bens ou serviços. Os MCCs são atribuídos por tipo de comerciante (por exemplo, um para hotéis, um para lojas de materiais de escritório, etc.) ou por nome de comerciante (por exemplo, 3000 para a United Airlines).<br>[Restrição] Informação de envio obrigatório quando o valor do campo transactionType for igual a PAGAMENTO. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`


## GET /accounts/{creditCardAccountId}/transactions-current

Método para obter a lista de transações recentes (últimos 7 dias) da conta de pagamento pós-paga identificada por `creditCardAccountId` mantida pelo cliente na instituição transmissora. 
A lista a retornar se refere a transações após conciliado. A lista deve ser ordenada a partir da transação mais recente para a mais antiga.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, credit-cards-accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `creditCardAccountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única a conta pagamento pós-paga do cliente, mantendo as regras de imutabilidade detro da instituição transmissora |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `toTransactionDate` seja informado.<br>Caso não seja informado, deve ser assumido o dia atual.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `toTransactionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo `fromTransactionDate` seja informado.<br>Caso não seja informado, deve ser assumido o dia atual.<br>A filtragem deve ser feita utilizando o campo `transactionDateTime`. |
| `transactionType` | query | não | `type=string enum=['PAGAMENTO', 'PAGAMENTO_FATURA', 'TARIFA', 'OPERACOES_CREDITO_CONTRATADAS_CARTAO', 'ESTORNO', 'CASHBACK', 'OUTROS']` | Traz os tipos de Transação |
| `payeeMCC` | query | não | `type=number format=int32 maximum=9999` | MCC é o Merchant Category Code, ou o código da categoria do estabelecimento comercial. Os MCCs são agrupados segundo suas similaridades |

### Resposta 200: igual à de `GET /accounts/{creditCardAccountId}/transactions 200`

### Resposta 400: igual à de `GET /accounts 400`

### Resposta 401: igual à de `GET /accounts 401`

### Resposta 403: igual à de `GET /accounts 403`

### Resposta 404: igual à de `GET /accounts 404`

### Resposta 405: igual à de `GET /accounts 405`

### Resposta 406: igual à de `GET /accounts 406`

### Resposta 422: igual à de `GET /accounts 422`

### Resposta 423: igual à de `GET /accounts 423`

### Resposta 429: igual à de `GET /accounts 429`

### Resposta 500: igual à de `GET /accounts 500`

### Resposta 504: igual à de `GET /accounts 504`

### Resposta 529: igual à de `GET /accounts 529`

### Resposta default: igual à de `GET /accounts default`

