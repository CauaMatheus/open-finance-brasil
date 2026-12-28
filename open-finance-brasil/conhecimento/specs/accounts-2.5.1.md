# API Accounts - Open Finance Brasil — 2.5.1

Fonte: `conhecimento/openapi/accounts/2.5.1.yaml`

## Descrição geral

API de contas de depósito à vista, contas de poupança e contas pré-pagas do Open Finance Brasil – Fase 2.
API que retorna informações de contas de depósito à vista, contas de poupança e contas de pagamento pré-pagas mantidas nas instituições transmissoras por seus clientes,
incluindo dados de identificação da conta, saldos, limites e transações.\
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

## Permissions necessárias para a API Accounts

Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:

### `/accounts`
  - permissions:
    - GET: **ACCOUNTS_READ**
### `/accounts/{accountId}`
  - permissions:
    - GET: **ACCOUNTS_READ**
### `/accounts/{accountId}/balances`
  - permissions:
    - GET: **ACCOUNTS_BALANCES_READ**
### `/accounts/{accountId}/transactions`
  - permissions:
    - GET: **ACCOUNTS_TRANSACTIONS_READ**
### `/accounts/{accountId}/transactions-current`
  - permissions:
    - GET: **ACCOUNTS_TRANSACTIONS_READ**
### `/accounts/{accountId}/overdraft-limits`
  - permissions:
    - GET: **ACCOUNTS_OVERDRAFT_LIMITS_READ**
### `/accounts/{accountId}/reserved-balances`
  - permissions:
    - GET: **ACCOUNTS_BALANCES_READ**

## Data de imutabilidade por tipo de transação​
O identificador de transações de contas é de envio obrigatório no Open Finance Brasil. De acordo com o tipo da transação deve haver o envio de um identificador único, estável e imutável em D0 ou D+1, conforme tabela abaixo
```
|---------------------------------------|-------------------------|-----------------------|
| Tipo de Transação                     | Data da Obrigatoriedade | Data da Imutabilidade |
|---------------------------------------|-------------------------|-----------------------|
| TED                                   | DO                      | DO                    |
|---------------------------------------|-------------------------|-----------------------|
| PIX                                   | DO                      | DO                    |
|---------------------------------------|-------------------------|-----------------------|
| TRANSFERENCIA MESMA INSTITUIÇÃO (TEF) | DO                      | DO                    |
|---------------------------------------|-------------------------|-----------------------|
| TARIFA SERVIÇOS AVULSOS               | DO                      | DO                    |
|---------------------------------------|-------------------------|-----------------------|
| FOLHA DE PAGAMENTO                    | DO                      | DO                    |
|---------------------------------------|-------------------------|-----------------------|
| DOC                                   | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| BOLETO                                | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| CONVÊNIO ARRECADAÇÃO                  | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| PACOTE TARIFA SERVIÇOS                | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| DEPÓSITO                              | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| SAQUE                                 | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| CARTÃO                                | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| ENCARGOS JUROS CHEQUE ESPECIAL        | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| RENDIMENTO APLICAÇÃO FINANCEIRA       | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| PORTABILIDADE SALÁRIO                 | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| RESGATE APLICAÇÃO FINANCEIRA          | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| OPERAÇÃO DE CRÉDITO                   | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
| OUTROS                                | DO                      | D+1                   |
|---------------------------------------|-------------------------|-----------------------|
```

Para consultar as regras aplicáveis ao comportamento do transacionID de acordo com o status da transação, consultar a página [Orientações - Contas](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/193658890)

Servidores: https://api.banco.com.br/open-banking/accounts/v2, https://apih.banco.com.br/open-banking/accounts/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/accounts` | Obtém a lista de contas consentidas pelo cliente. |
| GET | `/accounts/{accountId}` | Obtém os dados de identificação da conta identificada por accountId. |
| GET | `/accounts/{accountId}/balances` | Obtém os saldos da conta identificada por accountId. |
| GET | `/accounts/{accountId}/transactions` | Obtém a lista de transações da conta identificada por accountId. |
| GET | `/accounts/{accountId}/transactions-current` | Obtém a lista de transações recentes (últimos 7 dias) da conta identificada por accountId. |
| GET | `/accounts/{accountId}/overdraft-limits` | Obtém os limites da conta identificada por accountId. |
| GET | `/accounts/{accountId}/reserved-balances` | Obtém os saldos reservados em produtos caixinhas/reserva. |

## GET /accounts

Método para obter a lista de contas depósito à vista, poupança e pagamento pré-pagas mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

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
| `accountType` | query | não | `type=string enum=['CONTA_DEPOSITO_A_VISTA', 'CONTA_POUPANCA', 'CONTA_PAGAMENTO_PRE_PAGA']` | Tipos de contas. Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas, conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica. Vide Enum. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados de identificação das contas obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista de contas depósito à vista, poupança e pagamento pré-pagas mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento |
| `data[].brandName` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas. Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas, conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica. Vide Enum<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado<br>Conta de pagamento pré-paga: segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados' |
| `data[].compeCode` | string | sim | `maxLength=3 pattern=^\d{3}$` |  | Código identificador atribuído pelo Banco Central do Brasil às instituições participantes do STR (Sistema de Transferência de reservas).O Compe (Sistema de Compensação de Cheques e Outros Papéis) é um sistema que identifica e processa as compensações bancárias. Ele é representado por um código de três dígitos que serve como identificador de bancos, sendo assim, cada instituição bancária possui um número exclusivo |
| `data[].branchCode` | string | não | `maxLength=4 pattern=^\d{4}$` |  | Código da Agência detentora da conta. (Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória)<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo "type" for diferente de CONTA_PAGAMENTO_PRE_PAGA. |
| `data[].number` | string | sim | `maxLength=20 pattern=^\d{8,20}$` |  | Número da conta |
| `data[].checkDigit` | string | não | `maxLength=1 pattern=[\w\W\s]*` |  | Dígito da conta<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo `type` for diferente de conta pré-paga. Nos casos em que a conta pré-paga possua dígito, o envio é obrigatório. |
| `data[].accountId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única  a conta do cliente, mantendo as regras de imutabilidade dentro da instituição transmissora. |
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


## GET /accounts/{accountId}

Método para obter os dados de identificação da conta de depósito à vista, poupança ou pagamento pré-paga identificada por accountId mantida pelo cliente na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |

### Resposta 200

Dados de identificação da conta identificada por accountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto dos atributos que caracterizam as Contas de: depósito à vista, poupança e de pagamento pré-paga |
| `data.compeCode` | string | sim | `maxLength=3 pattern=^\d{3}$` |  | Código identificador atribuído pelo Banco Central do Brasil às instituições participantes do STR (Sistema de Transferência de reservas). O número-código substituiu o antigo código COMPE. Todos os participantes do STR, exceto as Infraestruturas do Mercado Financeiro (IMF) e a Secretaria do Tesouro Nacional, possuem um número-código independentemente de participarem da Centralizadora da Compensação de Cheques (Compe). |
| `data.branchCode` | string | não | `maxLength=4 pattern=^\d{4}$` |  | Código da Agência detentora da conta. (Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória)<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo "type" for diferente de conta pré-paga. |
| `data.number` | string | sim | `maxLength=20 pattern=^\d{8,20}$` |  | Número da conta |
| `data.checkDigit` | string | não | `maxLength=1 pattern=[\w\W\s]*` |  | Dígito da conta.<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo "type" for diferente de conta pré-paga. Nos casos em que a conta pré-paga possua dígito, o envio é obrigatório |
| `data.type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas. Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas, conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica. Vide Enum<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado<br>Conta de pagamento pré-paga: segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados' |
| `data.subtype` | string | sim |  | INDIVIDUAL, CONJUNTA_SIMPLES, CONJUNTA_SOLIDARIA | Subtipo de conta (vide Enum):<br>Conta individual - possui um único titular<br>Conta conjunta simples - onde as movimentações financeiras só podem serem realizadas mediante autorização de TODOS os correntistas da conta.<br>Conta conjunta solidária - é a modalidade cujos titulares podem realizar movimentações de forma isolada, isto é, sem que seja necessária a autorização dos demais titulares |
| `data.currency` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor da transação, segundo modelo ISO-4217. p.ex. 'BRL'<br>Todos os saldos informados estão representados com a moeda vigente do Brasil |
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


## GET /accounts/{accountId}/balances

Método para obter os saldos da conta de depósito à vista, poupança ou pagamento pré-paga identificada por accountId mantida pelo cliente na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |

### Resposta 200

Dados relativos aos saldos da conta identificada por accountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações das Contas de: depósito à vista, poupança e de pagamento pré-paga |
| `data.availableAmount` | object | sim |  |  | Saldo disponível para utilização imediata. Não considera cheque especial, investimentos automáticos atrelados a conta e nem reserva de saldo.<br>Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.availableAmount.amount` | string | sim | `format=double minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.availableAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.blockedAmount` | object | sim |  |  | Saldo bloqueado, não disponível para utilização imediata, por motivo de bloqueio apresentado para o cliente nos canais eletrônicos. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.blockedAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.blockedAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.automaticallyInvestedAmount` | object | sim |  |  | Saldo disponível com aplicação automática - corresponde a soma do saldo disponível acrescido do valor obtido a partir da aplicação automática. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.automaticallyInvestedAmount.amount` | string | sim | `format=double minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.automaticallyInvestedAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.updateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da última atualização do saldo. É esperado que a instituição informe a última vez que capturou o saldo para compartilhamento no Open Finance. Dessa forma, é possível que:<br>- Caso a instituição capture dados de forma síncrona essa informação seja de poucos momentos;<br>- Caso a instituição capture dados de forma assíncrona essa informação seja de horas ou dias no passado;<br>- Quando não existente uma data vinculada especificamente ao bloco, se assume a data e hora de atualização do cadastro como um todo.<br>De toda forma, é preciso continuar respeitando o prazo máximo de tempestividade da API de Contas. |
| `data.hasReservedBalance` | boolean | não |  |  | Informa se o cliente possui um saldo reservado. Caso o cliente possua reservas de saldo ativas, inclusive nos casos de saldo zerado, o valor enviado deve ser `TRUE`.<br>Caso o cliente não possua o produto, deve ser `FALSE`. Se o campo retornar `TRUE`, os dados do saldo reservado se encontram no endpoint `GET /accounts/{accountId}/reserved-balances`<br>[Restrição] Campo de envio obrigatório pela transmissora que oferta produtos de reservas de saldo atrelados à conta.<br>Este campo refere-se exclusivamente a saldos de reserva que não estão associados a investimentos.<br>Produtos de investimentos devem ser reportados nas APIs de Investimentos. |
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


## GET /accounts/{accountId}/transactions

Método para obter a lista de transações da conta de depósito à vista, poupança ou pagamento pré-paga, identificada por accountId mantida pelo cliente na instituição transmissora. É permitida uma consulta máxima que se estenda em 12 meses no passado mais 12 meses no futuro. A lista deve ser ordenada da transação mais recente para a mais antiga.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `fromBookingDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. [Restrição] Deve obrigatoriamente ser enviado caso o campo toBookingDate seja informado. Caso não seja informado, deve ser assumido o dia atual. |
| `toBookingDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. [Restrição] Deve obrigatoriamente ser enviado caso o campo fromBookingDate seja informado. Caso não seja informado, deve ser assumido o dia atual. |
| `creditDebitIndicator` | query | não | `type=string enum=['CREDITO', 'DEBITO']` | Indicador do tipo de lançamento |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados da lista de transações da conta identificada por accountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista dos lançamentos referentes às transações realizadas e de lançamentos futuros para as contas de: depósito à vista, poupança e de pagamento pré-paga |
| `data[].transactionId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Código ou identificador único prestado pela instituição que mantém a conta para representar a transação individual.<br>O ideal é que o `transactionId` seja imutável.<br>No entanto, o `transactionId` deve obedecer, no mínimo, as regras de imutabilidade propostas conforme tabela “Data de imutabilidade por tipo de transação” presente nas orientações desta API. |
| `data[].completedAuthorisedPaymentType` | string | sim |  | TRANSACAO_EFETIVADA, LANCAMENTO_FUTURO, TRANSACAO_PROCESSANDO | Indicador da transação:<br>- Transação efetivada: a transação atinge esse status quando o `transactionId` torna-se imutável;<br>- Lançamento futuro: a transação será efetivada em momento futuro, ou seja, o `transactionId` pode mudar;<br>- Transação processando: a transação está em processamento, ou seja, o `transactionId` pode mudar. |
| `data[].creditDebitType` | string | sim |  | CREDITO, DEBITO | Indicador do tipo de lançamento:<br>Débito (no extrato) Em um extrato bancário, os débitos, marcados com a letra “D” ao lado do valor registrado, informam as saídas de dinheiro na conta-corrente.<br>Crédito (no extrato) Em um extrato bancário, os créditos, marcados com a letra “C” ao lado do valor registrado, informam as entradas de dinheiro na conta-corrente. |
| `data[].transactionName` | string | sim | `maxLength=200 pattern=[\w\W\s]*` |  | Literal usada na instituição financeira para identificar a transação.<br>A informação apresentada precisa ser a mesma utilizada nos canais digitais da instituição (assim como o histórico de transações apresentado na tela do aplicativo ou do navegador).<br>Caso a instituição possua mais de um canal digital, a informação compartilhada deve ser a do canal que apresenta a descrição mais completa possível da transação.<br>Em casos onde a descrição da transação é apresentada com múltiplas linhas, todas as linhas devem ser enviadas (concatenadas) neste atributo, não sendo obrigatória a concatenação das informações já enviadas em outros atributos (ex: valor, data) do mesmo endpoint.<br>Adicionalmente, o Banco Central pode determinar o formato de compartilhamento a ser adotado por uma instituição participante específica. |
| `data[].type` | string | sim |  | TED, DOC, PIX, TRANSFERENCIA_MESMA_INSTITUICAO, BOLETO, CONVENIO_ARRECADACAO, PACOTE_TARIFA_SERVICOS, TARIFA_SERVICOS_AVULSOS, FOLHA_PAGAMENTO, DEPOSITO, SAQUE, CARTAO, ENCARGOS_JUROS_CHEQUE_ESPECIAL, RENDIMENTO_APLIC_FINANCEIRA, PORTABILIDADE_SALARIO, APLICACAO_FINANCEIRA, RESGATE_APLIC_FINANCEIRA, OPERACAO_CREDITO, TRANSFERENCIA_SALDO_RESERVADO, OUTROS | O campo deve classificar a transação em um dos tipos descritos.<br>O transmissor deve classificar as transações disponíveis associando-a a um dos itens do Enum listado neste campo.<br>A opção OUTROS só deve ser utilizada para os casos em que de fato a transação compartilhada não possa ser classificada como um dos itens deste Enum.<br>Por exemplo no caso de recebimento de pensão alimentícia. |
| `data[].typeAdditionalInfo` | string | não | `maxLength=144 pattern=[\w\W\s]*` |  | Informações complementares para tipo de transação.<br>[Restrição] Este campo é de envio obrigatório caso o campo `type` seja definido como `OUTROS`. |
| `data[].transactionAmount` | object | sim |  |  | Valor da transação. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data[].transactionAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].transactionAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].transactionDateTime` | string | sim | `maxLength=24 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)\.(?:[0-9]){3}Z$)` |  | Data e hora original da transação que é informada nos canais digitais. Para lançamentos Futuros a data informada deve ser a data prevista de efetivação informada nos canais digitais. Caso a instituição não saiba o horário certo da efetivação, os valores hora, minuto, segundo e milissegundo, podem ser preenchidos com zero. Após a efetivação da transação, o campo deve ser preenchido com a data e a hora da efetivação da transação. |
| `data[].partieCnpjCpf` | string | não | `maxLength=14 pattern=^([0-9]{11}\|[0-9A-Z]{12}[0-9]{2})$` |  | Identificação da pessoa envolvida na transação: pagador ou recebedor (Preencher com o CPF ou CNPJ, sem formatação). Com a IN BCB nº 371, a partir de 02/05/23, o envio das informações de identificação de contraparte tornou-se obrigatória para transações de pagamento. Para maiores detalhes, favor consultar a página `Orientações - Contas`.<br>[Restrição] Quando o "type“ for preenchido com valor FOLHA_PAGAMENTO e a transmissora for a responsável pelo pagamento de salário (banco-folha), o partieCnpjCpf informado deve ser do empregador relacionado. |
| `data[].partiePersonType` | string | não |  | PESSOA_NATURAL, PESSOA_JURIDICA | Identificação do Tipo de Pessoa da pessoa envolvida na transação.<br>Pessoa Natural - Informar CPF no campo “partieCnpjCpf”.<br>Pessoa Jurídica - Informar CNPJ no campo “partieCnpjCpf”. |
| `data[].partieCompeCode` | string | não | `maxLength=3 pattern=^\d{3}$` |  | Código identificador atribuído pelo Banco Central do Brasil às instituições participantes do STR (Sistema de Transferência de reservas) referente à pessoa envolvida na transação. O número-código substituiu o antigo código COMPE. Todos os participantes do STR, exceto as Infraestruturas do Mercado Financeiro (IMF) e a Secretaria do Tesouro Nacional, possuem um número-código independentemente de participarem da Centralizadora da Compensação de Cheques (Compe).<br>[RESTRIÇÃO] É de preenchimento obrigatório quando a instituição possuir o número-código. |
| `data[].partieBranchCode` | string | não | `maxLength=4 pattern=^\d{4}$` |  | Código da Agência detentora da conta da pessoa envolvida na transação. (Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória) |
| `data[].partieNumber` | string | não | `maxLength=20 pattern=^\d{8,20}$` |  | Número da conta da pessoa envolvida na transação |
| `data[].partieCheckDigit` | string | não | `maxLength=1 pattern=[\w\W\s]*` |  | Dígito da conta da pessoa envolvida na transação |
| `data[].codeISPB` | string | não | `pattern=^[0-9A-Z]{8}$` |  | Código único atribuído pelo Banco Central do Brasil a cada instituição participante do Sistema de Pagamentos.<br>Este campo identifica o ISPB da instituição contraparte da transação e deve ser preenchido de acordo com o atributo que indica o sentido financeiro da transação, de acordo com o campo `creditDebitType`:<br>- Para transações de `CREDITO` (entrada de recursos na conta): informar o ISPB da instituição de origem dos recursos.<br>- Para transações de `DEBITO` (saída de recursos na conta): informar o ISPB da instituição de destino dos recursos. [RESTRIÇÃO] É de preenchimento   obrigatório quando existir informação de contraparte. |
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


## GET /accounts/{accountId}/transactions-current

Método para obter a lista de transações da conta de depósito à vista, poupança ou pagamento pré-paga, identificada por accountId mantida pelo cliente na instituição transmissora. É permitida uma consulta máxima que se estenda em 7 dias no passado mais 12 meses no futuro. A lista deve ser ordenada da transação mais recente para a mais antiga.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `fromBookingDate` | query | não | `type=string format=date maxLength=10` | Data inicial de filtragem. O período máximo utilizado no filtro é de 7 dias no passado, inclusive (D-6), e 12 meses no futuro. A filtragem deve ser feita utilizando o campo `transactionDateTime`.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo toBookingDate seja informado. Caso não seja informado, deve ser assumido o dia atual. |
| `toBookingDate` | query | não | `type=string format=date maxLength=10` | Data final de filtragem. O período máximo utilizado no filtro é de 7 dias no passado, inclusive (D-6), e 12 meses no futuro. A filtragem deve ser feita utilizando o campo `transactionDateTime`.<br>[Restrição] Deve obrigatoriamente ser enviado caso o campo fromBookingDate seja informado. Caso não seja informado, deve ser assumido o dia atual. |
| `creditDebitIndicator` | query | não | `type=string enum=['CREDITO', 'DEBITO']` | Indicador do tipo de lançamento |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200: igual à de `GET /accounts/{accountId}/transactions 200`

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


## GET /accounts/{accountId}/overdraft-limits

Método para obter os limites da conta de depósito à vista, poupança ou pagamento pré-paga identificada por accountId mantida pelo cliente na instituição transmissora. Para as instituições financeiras transmissoras que possuam contas sem limites associados devem retornar HTTP Status 200 com o objeto “data” vazio, sem nenhum atributo interno.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |

### Resposta 200

Dados de limites da conta identificada por accountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações da Conta de: depósito à vista |
| `data.overdraftContractedLimit` | object | não |  |  | Valor do limite contratado do cheque especial. |
| `data.overdraftContractedLimit.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.overdraftContractedLimit.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.overdraftUsedLimit` | object | não |  |  | Valor utilizado total do limite do cheque especial e o adiantamento a depositante. |
| `data.overdraftUsedLimit.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.overdraftUsedLimit.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.unarrangedOverdraftAmount` | object | não |  |  | Valor de operação contratada em caráter emergencial para cobertura de saldo devedor em conta de depósitos à vista e de excesso sobre o limite pactuado de cheque especial. |
| `data.unarrangedOverdraftAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data.unarrangedOverdraftAmount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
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


## GET /accounts/{accountId}/reserved-balances

Método para obter os saldos reservados em produtos caixinhas/reserva.

[RESTRIÇÃO] Está no escopo de compartilhamento da API Contas: Reservas sem rendimento, como forma se separar dinheiro para gasto futuro, e Reservas com rendimento, mas não atreladas a um investimento associado ao CPF/CNPJ do cliente.

Nos casos em que o produto é ofertado pela transmissora mas o cliente não possui reserva de saldo, a listagem do endpoint reserved-balances deve vir vazia, com status code 200.

Para instituições que não possuam o produto reserva de saldo, deve ser retornado o HTTP Status Code 404 – Not Found, seguindo os padrões de response para as APIs do ecossistema.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, accounts]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `accountId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da conta de depósito à vista, de poupança ou de pagamento pré-paga. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados relativos aos saldos da conta identificada por accountId obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  | Lista de caixinhas/reservas |
| `data[].reservedName` | string | não | `minLength=5 maxLength=248 pattern=^[^\s][\w\W\s]*[^\s]$` |  | Nome dado pelo usuário para a reserva |
| `data[].reservedIdentification` | string | sim | `format=uuid minLength=1 maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único da reserva |
| `data[].availableAmount` | array<object> | sim | `minLength=1` |  | Saldo que se encontra disponível na reserva |
| `data[].availableAmount[].amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor relacionado ao objeto. |
| `data[].availableAmount[].currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].availableAmount[].remuneration` | object | não |  |  | Remuneração aplicada a reserva |
| `data[].availableAmount[].remuneration.preFixedRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Taxa de remuneração pré fixada para a reserva de saldo. p.ex. 0.014500. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%).<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando campo `postFixedIndexerPercentage` não for preenchido |
| `data[].availableAmount[].remuneration.postFixedIndexerPercentage` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual do indexador pós fixado para a reserva de saldo. p.ex. 0.014500. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%).<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando campo `preFixedRate` não for preenchido |
| `data[].availableAmount[].remuneration.rateType` | string | sim |  | LINEAR, EXPONENCIAL | Tipo da taxa de remuneração (linear ou exponencial) |
| `data[].availableAmount[].remuneration.indexer` | string | sim |  | CDI, DI, TR, IPCA, IGP_M, IGP_DI, INPC, BCP, TLC, SELIC, PRE_FIXADO, OUTROS | Índice utilizado como referência para remuneração da reserva |
| `data[].availableAmount[].remuneration.calculation` | string | sim |  | DIAS_UTEIS, DIAS_CORRIDOS | Base de cálculo (dias úteis ou dias corridos) |
| `data[].availableAmount[].remuneration.ratePeriodicity` | string | sim |  | MENSAL, ANUAL, DIARIO, SEMESTRAL | Periodicidade da taxa de remuneração (mensal, anual, diário, semestral) |
| `data[].availableAmount[].remuneration.indexerAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Informações adicionais do indexador<br>[Restrição] Campo de preenchimento obrigatório pelas participantes quando houver `Outros` no campo `indexer` |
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

