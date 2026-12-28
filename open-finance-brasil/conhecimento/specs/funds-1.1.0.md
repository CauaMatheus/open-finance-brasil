# API Funds - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/funds/1.1.0.yaml`

## Descrição geral

API de informações de operações de Fundos de Investimento Open Finance Brasil – Fase 4. 
API que retorna informações de operações de investimento do tipo Fundos de Investimento mantidas nas instituições transmissoras por seus clientes, incluindo dados como informações do produto, quantidade, saldos em posição do cliente e movimentações financeiras. 
Não possui segregação entre pessoa natural e pessoa jurídica. Requer consentimento do cliente para todos os endpoints. 
Devem ser considerados como escopo de exposição todos os fundos de investimento classificados como: Renda Fixa, Ações, Multimercado e Cambial. 
Para identificação do produto e posição do cliente, a exposição será de forma consolidada por Fundo de Investimento. 
Para movimentações, a exposição se dará pela Ordem do Cliente, por exemplo, uma Ordem de Resgate é compartilhada como uma única movimentação, mesmo que esteja associada a diferentes Certificados (Cautelas).

As instituições podem apresentar cenários distintos no que diz respeito ao sincronismo entre posição `/balances` e movimentação `/transactions` e `/transactions-current` da API:

- Algumas instituições refletem movimentações ainda não convertidas na posição do cliente em seus canais eletrônicos. Isso implica que pode ocorrer compartilhamento de posição atualizada, cujas movimentações relacionadas serão expostas no ecossistema apenas após a conversão das mesmas;

- Outras instituições refletem na posição apenas movimentações convertidas nos seus canais eletrônicos. Isso implica que o compartilhamento da posição em relação às movimentações é feito de forma sincronizada no ecossistema.

Para o identificador do investimento (investmentId) deve ser adotado o seguinte comportamento:

- Após 12 meses sem movimentações e com quantidade de ativos zerada, o resourceId correspondente ao investmentId em questão deve passar ao status UNAVAILABLE (considerando consentimento válido);

- Nas situações em que o cliente compre novamente o ativo após um período de 12 meses sem movimentação e com quantidade de ativos zerada, o mesmo identificador (investmentId) deve ser utilizado. Especificamente para tais produtos, o status do recurso na resources deve passar de UNAVAILABLE para AVAILABLE.

Servidores: https://api.banco.com.br/open-banking/funds/v1, https://apih.banco.com.br/open-banking/funds/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/investments` | Obtém a lista de operações de Fundos de Investimento mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento. |
| GET | `/investments/{investmentId}` | Obtém os dados da operação de Fundos de Investimento identificada por investmentId. |
| GET | `/investments/{investmentId}/balances` | Obtém a posição da operação de Fundos de Investimento identificada por investmentId. |
| GET | `/investments/{investmentId}/transactions` | Obtém as movimentações históricas (últimos 12 meses) da operação de Fundos de Investimento identificada por investmentId. |
| GET | `/investments/{investmentId}/transactions-current` | Obtém as movimentações recentes da operação de Fundos de Investimento identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6). |

## GET /investments

Obtém a lista de operações de Fundos de Investimento mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, funds]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response.<br>Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser "espelhado" pela transmissora (server) no cabeçalho de resposta.<br>Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400.<br>A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados obtidos com sucesso

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista de fundos de investimento mantidos pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento. |
| `data[].brandName` | string | sim | `maxLength=80 pattern=^[^\s](.*[^\s])?$` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].anbimaCategory` | string | não |  | RENDA_FIXA, ACOES, MULTIMERCADO, CAMBIAL | Conforme classificação ANBIMA, que segue a deliberação 77 da ANBIMA.<br>– Renda Fixa<br>– Ações<br>– Multimercado<br>– Cambial<br>https://www.anbima.com.br/data/files/5A/44/2C/B7/8411B510CD3B4DA568A80AC2/DeliberacaoN77-Diretriz-de-Classificacao-de-Fundos.pdf |
| `data[].anbimaClass` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo necessário para aderência a Resolução CVM175. Aguardando definições de mercado. Deve se tratar de campo do tipo enum. |
| `data[].anbimaSubclass` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo necessário para aderência a Resolução CVM175. Aguardando definições de mercado. Deve se tratar de campo do tipo enum. |
| `data[].investmentId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única o relacionamento do cliente com o produto, mantendo as regras de imutabilidade dentro da instituição transmissora. Nos casos em que o cliente, após completar 12 meses da última movimentação e com quantidade de ativos zerada (cliente não tem mais posse do produto sob custódia da transmissora), compre novamente o ativo que já investiu em períodos passados, manter o mesmo investmentId anteriormente utilizado. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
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

Obtém os dados da operação de Fundos de Investimento identificada por investmentId.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, funds]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única o relacionamento do cliente com o fundo, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response.<br>Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser "espelhado" pela transmissora (server) no cabeçalho de resposta.<br>Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400.<br>A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados de fundos de investimentos obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações do produto de fundo de investimento a que se refere investmentId. |
| `data.name` | string | sim | `maxLength=250` |  | Nome oficial do fundo de investimento conforme exibido para os clientes nos canais eletrônicos. |
| `data.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do fundo de investimento. |
| `data.isinCode` | string | não | `minLength=12 maxLength=12 pattern=^[A-Z]{2}([A-Z0-9]){9}\d{1}$` |  | Código universal que identifica cada valor mobiliário ou instrumento financeiro, conforme Norma ISO 6166.<br>DEFINIÇÃO: O ISIN (International Securities Identification Number) é um código que identifica um valor mobiliário, conforme a norma ISO 6166.<br>ESTRUTURA: O ISIN é um código alfanumérico que possui 12 caracteres com a seguinte estrutura:<br>- Um prefixo, composto de 2 caracteres alfa, que identifica o código do país (Norma ISO 3166);<br>- O número básico, composto de 9 caracteres alfabéticos ou numéricos em sua extensão;<br>- Um dígito numérico de controle. |
| `data.anbimaCategory` | string | não |  | RENDA_FIXA, ACOES, MULTIMERCADO, CAMBIAL | Conforme classificação ANBIMA, que segue a deliberação 77 da ANBIMA.<br>– Renda Fixa<br>– Ações<br>– Multimercado<br>– Cambial<br>https://www.anbima.com.br/data/files/5A/44/2C/B7/8411B510CD3B4DA568A80AC2/DeliberacaoN77-Diretriz-de-Classificacao-de-Fundos.pdf |
| `data.anbimaClass` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo necessário para aderência a Resolução CVM175. Aguardando definições de mercado. Deve se tratar de campo do tipo enum. |
| `data.anbimaSubclass` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo necessário para aderência a Resolução CVM175. Aguardando definições de mercado. Deve se tratar de campo do tipo enum. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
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

Obtém a posição da operação de Fundos de Investimento identificada por investmentId.

Nos casos em que não houver posição para o investimento, ou seja, quantidade de ativos e valores monetários zerados, mas o mesmo ainda estiver no prazo de exposição (até 12 meses após a última movimentação), deve se retornar status code 200 e para o payload de retorno considerar os valores abaixo. Campos não obrigatórios não devem ser retornados: 

- Valores monetários: 0.00
- Quantidade de ativos: 0.00
- Data da última posição: mesmo conteúdo (data) do campo requestDateTime, com exceção da fração correspondente ao horário

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, funds]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única o relacionamento do cliente com o fundo, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response.<br>Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser "espelhado" pela transmissora (server) no cabeçalho de resposta.<br>Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400.<br>A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados obtidos com sucesso

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações da posição do fundo de investimento a que se refere investmentId. |
| `data.referenceDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da última posição consolidada disponível a que se referem os dados transacionais do cliente disponíveis nos canais eletrônicos. |
| `data.grossAmount` | object | sim |  |  | Valor do investimento que se refere a quantidade da cota x valor da cota, atualizado na data de referência. |
| `data.grossAmount.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.grossAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.netAmount` | object | sim |  |  | Valor do investimento atualizado na data de referência, posterior a dedução de impostos (IOF e IR) e taxa de saída, caso a instituição considere este valor na composição do saldo líquido. Este valor considera o valor bloqueado (blockedAmount). |
| `data.netAmount.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.netAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.incomeTaxProvision` | object | sim |  |  | Valor do imposto de renda provisionado considerando a alíquota vigente na data de referência. |
| `data.incomeTaxProvision.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.incomeTaxProvision.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.financialTransactionTaxProvision` | object | sim |  |  | Valor do imposto considerando a alíquota vigente na data de referência. |
| `data.financialTransactionTaxProvision.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.financialTransactionTaxProvision.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.blockedAmount` | object | sim |  |  | Valor não disponível para movimentação naquele momento por qualquer motivo (bloqueio judicial, bloqueio em garantia, entre outros). Prazo de carência não é considerado como bloqueio. |
| `data.blockedAmount.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.blockedAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.quotaQuantity` | string | sim | `format=double maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Quantidade de cotas detidas em posição do cliente . |
| `data.quotaGrossPriceValue` | object | sim |  |  | Valor bruto da cota atualizado na data de referência. |
| `data.quotaGrossPriceValue.amount` | string | sim | `format=double maxLength=25 pattern=^-?\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data.quotaGrossPriceValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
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

Obtém as movimentações históricas (últimos 12 meses) da operação de Fundos de Investimento identificada por investmentId.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, funds]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única o relacionamento do cliente com o fundo, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response.<br>Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser "espelhado" pela transmissora (server) no cabeçalho de resposta.<br>Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400.<br>A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionConversionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem.<br>[Restrição]  Deve obrigatoriamente sempre ser enviado em conjunto com o campo `toTransactionConversionDate`.<br>Caso os campo `fromTransactionConversionDate` e `toTransactionConversionDate` não sejam enviados, deve ser assumido o dia atual como data padrão. |
| `toTransactionConversionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem.<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo `fromTransactionConversionDate`.<br>Caso os campo `fromTransactionConversionDate`  e `toTransactionConversionDate` não sejam enviados, deve ser assumido o dia atual como data padrão. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Informações da posição do fundo de investimento a que se refere investmentId. |
| `data[].transactionId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição que mantém a representação individual do movimento na posição do fundo. |
| `data[].type` | string | sim |  | ENTRADA, SAIDA | Tipo de movimentação (Entrada ou Saída).<br>ENTRADA: APLICACAO, TRANSFERENCIA_COTAS,  OUTROS.<br>SAIDA: RESGATE, COME_COTAS, TRANSFERENCIA_COTAS, AMORTIZACAO, OUTROS. |
| `data[].transactionType` | string | sim |  | AMORTIZACAO, TRANSFERENCIA_COTAS, APLICACAO, RESGATE, COME_COTAS, OUTROS | O campo deve classificar a transação de movimentação de investimento em um dos tipos descritos (amortização, transferência de cotas, aplicação, resgate ou come-cotas).<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum, e nesse caso deve-se preencher informações adicionais. |
| `data[].transactionTypeAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Informação adicional do tipo do motivo, para preenchimento no caso de movimentações não delimitadas no domínio.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'transactionType' for preenchido com o valor 'OUTROS'. |
| `data[].transactionConversionDate` | string | sim | `format=date minLength=10 maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da conversão da transação de movimentação do fundo de investimento. |
| `data[].transactionQuotaPrice` | object | sim |  |  | É o valor da cota utilizada na conversão para a realização da movimentação do cliente no fundo, conforme a regra prevista em regulamento - valor pode ser negativo. |
| `data[].transactionQuotaPrice.amount` | string | sim | `format=double maxLength=25 pattern=^-?\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data[].transactionQuotaPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionQuotaQuantity` | string | sim | `format=double maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Número de cotas convertidas na data da movimentação. |
| `data[].transactionValue` | object | sim |  |  | Valor solicitado pelo cliente. |
| `data[].transactionValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionGrossValue` | object | sim |  |  | Valor da movimentação que se refere a quantidade da cota x valor da cota da movimentação.<br>Nos casos em que não houver movimentação de cotas, por exemplo: amortização, não considerar a regra descrita. |
| `data[].transactionGrossValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionGrossValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].incomeTax` | object | não |  |  | Valor do Imposto de Renda (IR) retido na fonte considerando a alíquota vigente na data da movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].incomeTax.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].incomeTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].financialTransactionTax` | object | não |  |  | Valor do Imposto sobre Operações Financeiras (IOF) retido na fonte considerando a alíquota vigente na data da movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].financialTransactionTax.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].financialTransactionTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionExitFee` | object | não |  |  | Valor da taxa de saída considerado na movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].transactionExitFee.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionExitFee.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionNetValue` | object | não |  |  | Valor líquido da movimentação posterior à dedução de impostos (IOF e IR) e taxa de saída.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].transactionNetValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionNetValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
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

Obtém as movimentações recentes da operação de Fundos de Investimento identificada por investmentId. O período a ser considerado para apresentação de movimentações será de até 7 dias - 7 dias anteriores da consulta, incluindo o dia da consulta (D-6).

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, funds]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `investmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identifica de forma única o relacionamento do cliente com o fundo, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a RFC7231. Exemplo: Sun, 10 Sep 2017 19:43:31 UTC. |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response.<br>Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser "espelhado" pela transmissora (server) no cabeçalho de resposta.<br>Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400.<br>A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |
| `fromTransactionConversionDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição]  Deve obrigatoriamente sempre ser enviado em conjunto com o campo `toTransactionConversionDate`.<br>Caso os campo `fromTransactionConversionDate` e `toTransactionConversionDate` não sejam enviados, deve ser assumido o dia atual como data padrão. |
| `toTransactionConversionDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. O período máximo utilizado no filtro é de 7 dias inclusive (D-6).<br>[Restrição] Deve obrigatoriamente sempre ser enviado em conjunto com o campo `fromTransactionConversionDate`.<br>Caso os campo `fromTransactionConversionDate`  e `toTransactionConversionDate` não sejam enviados, deve ser assumido o dia atual como data padrão. |

### Resposta 200

Dados obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Informações da posição do fundo de investimento a que se refere investmentId. |
| `data[].transactionId` | string | sim | `maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição que mantém a representação individual do movimento na posição do fundo. |
| `data[].type` | string | sim |  | ENTRADA, SAIDA | Tipo de movimentação (Entrada ou Saída).<br>ENTRADA: APLICACAO, TRANSFERENCIA_COTAS,  OUTROS.<br>SAIDA: RESGATE, COME_COTAS, TRANSFERENCIA_COTAS, AMORTIZACAO, OUTROS. |
| `data[].transactionType` | string | sim |  | AMORTIZACAO, TRANSFERENCIA_COTAS, APLICACAO, RESGATE, COME_COTAS, OUTROS | O campo deve classificar a transação de movimentação de investimento em um dos tipos descritos (amortização, transferência de cotas, aplicação, resgate ou come-cotas).<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum, e nesse caso deve-se preencher informações adicionais. |
| `data[].transactionTypeAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Informação adicional do tipo do motivo, para preenchimento no caso de movimentações não delimitadas no domínio.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'transactionType' for preenchido com o valor 'OUTROS'. |
| `data[].transactionConversionDate` | string | sim | `format=date minLength=10 maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da conversão da transação de movimentação do fundo de investimento. |
| `data[].transactionQuotaPrice` | object | sim |  |  | É o valor da cota utilizada na conversão para a realização da movimentação do cliente no fundo, conforme a regra prevista em regulamento - valor pode ser negativo. |
| `data[].transactionQuotaPrice.amount` | string | sim | `format=double maxLength=25 pattern=^-?\d{1,15}\.\d{2,8}$` |  | Valor relacionado ao objeto. |
| `data[].transactionQuotaPrice.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionQuotaQuantity` | string | sim | `format=double maxLength=24 pattern=^\d{1,15}\.\d{2,8}$` |  | Número de cotas convertidas na data da movimentação. |
| `data[].transactionValue` | object | sim |  |  | Valor solicitado pelo cliente. |
| `data[].transactionValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionGrossValue` | object | sim |  |  | Valor da movimentação que se refere a quantidade da cota x valor da cota da movimentação.<br>Nos casos em que não houver movimentação de cotas, por exemplo: amortização, não considerar a regra descrita. |
| `data[].transactionGrossValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionGrossValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].incomeTax` | object | não |  |  | Valor do Imposto de Renda (IR) retido na fonte considerando a alíquota vigente na data da movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].incomeTax.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].incomeTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].financialTransactionTax` | object | não |  |  | Valor do Imposto sobre Operações Financeiras (IOF) retido na fonte considerando a alíquota vigente na data da movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].financialTransactionTax.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].financialTransactionTax.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionExitFee` | object | não |  |  | Valor da taxa de saída considerado na movimentação.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].transactionExitFee.amount` | string | sim | `format=double maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionExitFee.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionNetValue` | object | não |  |  | Valor líquido da movimentação posterior à dedução de impostos (IOF e IR) e taxa de saída.<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando o campo 'type' for preenchido com o valor 'SAIDA'. |
| `data[].transactionNetValue.amount` | string | sim | `format=double maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionNetValue.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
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

