# API Consents - Open Finance Brasil — 3.4.0

Fonte: `conhecimento/openapi/consents/3.4.0.yaml`

## Descrição geral

API que trata da criação, consulta, renovação e revogação de consentimentos para o Open Finance Brasil Dados cadastrais e transacionais - customer-data.  
Não possui segregação entre pessoa natural e pessoa jurídica.    

# Orientações importantes
A API Consents trata exclusivamente dos consentimentos para Dados Cadastrais e Transacionais do Open Finance Brasil.
- A API consents é composta de endpoints que permitem:
  - Pedido de criação do consentimento pela receptora: `POST /consents`
  - Devolução do pedido de criação pela transmissora: `GET /consents/{consentId}`
  - Pedido de renovação de consentimento do cliente pela receptora: `POST /consents/{consentId}/extends`
  - Devolução de lista com histórico de renovações efetuadas: `GET /consents/{consentId}/extensions`
  - Pedido de revogação do consentimento: `DELETE /consents/{consentId}`
- Recomenda-se fortemente a leitura das seções: [Documento de Requisitos do Produto](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2122743837) e [Orientações - [DC] Consentimento](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/219480491) para maiores detalhes, regras e restrições referente aos endpoints da API Consents
- As informações da instituição receptora não trafegam na API Consents – a autenticação da receptora se dá através do [DCR](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17378307/Dynamic+Client+Registration).
- Na chamada para a criação, consulta e revogação do consentimento deve-se utilizar um token gerado via `client_credentials`. Na chamada para renovação do consentimento deve-se utilizar um token gerado via `authorization_code`.
- Após o `POST` de criação do consentimento, o `STATUS` devolvido na resposta deverá ser `AWAITING_AUTHORISATION`.
- O `STATUS` será alterado para `AUTHORISED` somente após autenticação e confirmação por parte do usuário na instituição transmissora dos dados.
- Caso não haja confirmação por parte do usuário na transmissora, o status do consentimento deve ser alterado de `AWAITING_AUTHORISATION` para `REJECTED` após 60 minutos.
- Todas as datas trafegadas nesta API seguem o padrão da [RFC3339](https://tools.ietf.org/html/rfc3339) e formato "zulu".
- A descrição do fluxo de consentimento encontra-se disponível no [Portal do desenvolvedor](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17369300/Dados+Cadastrais+e+Transacionais#Fluxo-b%C3%A1sico-de-consentimento).
- O arquivo com o mapeamento completo entre `Roles`, `scopes` e `permissions` está disponibilizado no Portal do desenvolvedor, no mesmo item acima - descrição do fluxo de consentimento.
- A receptora deve enviar obrigatoriamente, no pedido de criação de consentimento, todas as permissions dos agrupamentos de dados as quais ela deseja consentimento, conforme tabela abaixo:

  ```
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  | ROLE  | CATEGORIA DE DADOS   | AGRUPAMENTO                   | PERMISSIONS                                              | SCOPE OAUTH 2.0               |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ                  | customers                     |
  |       | Cadastro             | Dados Cadastrais PF           |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           | resources                     |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CUSTOMERS_PERSONAL_ADITTIONALINFO_READ                   | customers                     |
  |       | Cadastro             | Informações complementares PF |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           | resources                     |
  | DADOS |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ                  | customers                     |
  |       | Cadastro             | Dados Cadastrais PJ           |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           | resources                     |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CUSTOMERS_BUSINESS_ADITTIONALINFO_READ                   | customers                     |
  |       | Cadastro             | Informações complementares PJ |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           | resources                     |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | ACCOUNTS_READ                                            |                               |
  |       |                      |                               |----------------------------------------------------------| accounts                      |
  |       | Contas               | Saldos                        | ACCOUNTS_BALANCES_READ                                   |                               |
  |       |                      |                               |----------------------------------------------------------| resources                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | ACCOUNTS_READ                                            |                               |
  |       |                      |                               |----------------------------------------------------------| accounts                      |
  | DADOS | Contas               | Limites                       | ACCOUNTS_OVERDRAFT_LIMITS_READ                           |                               |
  |       |                      |                               |----------------------------------------------------------| resources                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | ACCOUNTS_READ                                            |                               |
  |       |                      |                               |----------------------------------------------------------| accounts                      |
  |       | Contas               | Extratos                      | ACCOUNTS_TRANSACTIONS_READ                               |                               |
  |       |                      |                               |----------------------------------------------------------| resources                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CREDIT_CARDS_ACCOUNTS_READ                               |                               |
  |       |                      |                               |----------------------------------------------------------| credit-cards-accounts         |
  |       | Cartão de Crédito    | Limites                       | CREDIT_CARDS_ACCOUNTS_LIMITS_READ                        |                               |
  |       |                      |                               |----------------------------------------------------------| resources                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CREDIT_CARDS_ACCOUNTS_READ                               |                               |
  |       |                      |                               |----------------------------------------------------------| credit-cards-accounts         |
  |       | Cartão de Crédito    | Transações                    | CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ                  |                               |
  | DADOS |                      |                               |----------------------------------------------------------| resources                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |       |----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | CREDIT_CARDS_ACCOUNTS_READ                               |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | CREDIT_CARDS_ACCOUNTS_BILLS_READ                         | credit-cards-accounts         |
  |       | Cartão de Crédito    | Faturas                       |----------------------------------------------------------|                               |
  |       |                      |                               | CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ            | resources                     |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | LOANS_READ                                               |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | LOANS_WARRANTIES_READ                                    |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | LOANS_SCHEDULED_INSTALMENTS_READ                         |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | LOANS_PAYMENTS_READ                                      |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | FINANCINGS_READ                                          |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | FINANCINGS_WARRANTIES_READ                               |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | FINANCINGS_SCHEDULED_INSTALMENTS_READ                    | loans                         |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | FINANCINGS_PAYMENTS_READ                                 | financings                    |
  |       |                      |                               |----------------------------------------------------------|                               |
  | DADOS | Operações de Crédito | Dados do Contrato             | UNARRANGED_ACCOUNTS_OVERDRAFT_READ                       | unarranged-accounts-overdraft |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ            | invoice-financings            |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ | resources                     |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ              |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | INVOICE_FINANCINGS_READ                                  |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | INVOICE_FINANCINGS_WARRANTIES_READ                       |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ            |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | INVOICE_FINANCINGS_PAYMENTS_READ                         |                               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | BANK_FIXED_INCOMES_READ                                  | bank-fixed-incomes            |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | CREDIT_FIXED_INCOMES_READ                                | credit-fixed-incomes          |
  |       |                      |                               |----------------------------------------------------------|                               |
  | DADOS | Investimento         | Dados da Operação             | FUNDS_READ                                               | variable-incomes              |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | VARIABLE_INCOMES_READ                                    | treasure-titles               |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | TREASURE_TITLES_READ                                     | funds                         |
  |       |                      |                               |----------------------------------------------------------|                               |
  |       |                      |                               | RESOURCES_READ                                           | resources                     |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  |       |                      |                               | EXCHANGES_READ                                           |                               |
  | DADOS | Câmbio               | Dados da Operação             |----------------------------------------------------------| exchanges                     |
  |       |                      |                               | RESOURCES_READ                                           |                               |
  |-------|----------------------|-------------------------------|----------------------------------------------------------|-------------------------------|
  
  ```
- A instituição transmissora deve validar o preenchimento correto dos agrupamentos acima no momento da geração do consentimento.
- Caso a instiuição receptora envie permissões não existentes nos agrupamentos especificados na tabela, a transmissora deve rejeitar o pedido da receptora dando retorno HTTP Status Code 400.
- A transmissora deve retornar, da lista de permissions requisitadas, apenas o subconjunto de permissions por ela suportada, removendo da lista as permissions de produtos não suportados e retornando HTTP Status Code 201. A única exceção a este comportamento são os casos de produtos agrupados, como Operações de Crédito, Investimentos e Câmbio, para os quais todas as permissões do agrupamento devem ser mantidas. Caso não restem permissões funcionais, a instituição transmissora deve retornar o erro HTTP Code "422 Unprocessable Entity".
- A renovação de consentimento não pode ser efetuada em situações determinadas. É esperado status 401 ou 403 para situações em que o erro for tratado na camada de segurança. Para erros tratados em camada de negócio, a transmissora deve retornar 422 conforme mensagens especificadas na página [Documento de Requisitos do Produto](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2122743837)
- Caso o método `DELETE` seja chamado para um consentimento que já se encontra no `STATUS REJECTED` deve se retornar o STATUS CODE 422.
- Pedidos de renovação de consentimento somente podem alterar a data de validade (conforme as regras definidas em [Documento de Requisitos do Produto](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2122743837)) e a finalidade do consentimento, e aplica-se somente a consentimentos ativos (status `AUTHORISED`).
- No caso de criação ou renovação de consentimentos com prazo indeterminado, a receptora não deve enviar o atributo expirationDateTime. Para prazos determinados o campo deve ser enviado.
- A renovação de consentimento (`POST /consents/{consentId}/extends`) deve ser possível por apenas um cliente logado. 
Isso implica que qualquer usuário (`loggedUser`) com permissão para o consentimento Pessoa Jurídica deve ser capaz de finalizar o fluxo de renovação sem redirecionamento. Para consentimentos Pessoa Natural apenas o `loggedUser` criador do consentimento consegue renovar sem redirecionamento.

Servidores: https://api.banco.com.br/open-banking/consents/v3, https://apih.banco.com.br/open-banking/consents/v3

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| POST | `/consents` | Criar novo pedido de consentimento. |
| GET | `/consents/{consentId}` | Obter detalhes do consentimento identificado por consentId. |
| DELETE | `/consents/{consentId}` | Deletar / Revogar o consentimento identificado por consentId. |
| GET | `/consents/{consentId}/extensions` | Obter detalhes de extensões feitas no consentimento identificado por consentId. |
| POST | `/consents/{consentId}/extends` | Renovar consentimento identificado por consentId. |

## POST /consents

Método para a criação de um novo consentimento.

Segurança: OAuth2Security [consents]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=255 pattern=^[^\s](.*[^\s])?$` | Indica o user-agent que o usuário utiliza. |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição receptora e que iniciará o processo de consentimento para compartilhamento de dados.<br>É obrigatório que o número do documento utilizado seja um número válido e pertencente ao usuário logado. A transmissora pode utilizar algoritmos de validação de documento para garantir que se trata de um documento válido, como por exemplo: Cálculo de DV módulo 11 para o CPF. |
| `data.loggedUser.name` | string | não | `maxLength=50 pattern=^[\w\W\s]*` |  | Nome do usuário que solicitou o compartilhamento de dados na instituição receptora.<br>[RESTRIÇÃO] Obrigatório via `protocolo CIBA` ou quando houver a intenção de fluxo `fallback CIBA` para clientes `PJ` identificado via campo `businessEntity` |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Titular, pessoa jurídica a quem se referem os dados que são objeto de compartilhamento.<br>É obrigatório que o número do CNPJ utilizado seja um número válido. A transmissora pode utilizar algoritmos de validação de documento para garantir que se trata de um documento válido, como por exemplo: Cálculo de DV módulo 11 para o CNPJ. |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.permissions` | array<string> | sim | `minItems=1` | ACCOUNTS_READ, ACCOUNTS_BALANCES_READ, ACCOUNTS_TRANSACTIONS_READ, ACCOUNTS_OVERDRAFT_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ, CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, FINANCINGS_READ, FINANCINGS_SCHEDULED_INSTALMENTS_READ, FINANCINGS_PAYMENTS_READ, FINANCINGS_WARRANTIES_READ, INVOICE_FINANCINGS_READ, INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ, INVOICE_FINANCINGS_PAYMENTS_READ, INVOICE_FINANCINGS_WARRANTIES_READ, LOANS_READ, LOANS_SCHEDULED_INSTALMENTS_READ, LOANS_PAYMENTS_READ, LOANS_WARRANTIES_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ, RESOURCES_READ, BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, EXCHANGES_READ | Especifica os tipos de permissões de acesso às APIs no escopo do Open Finance Brasil - Dados cadastrais e transacionais, de acordo com os blocos de consentimento fornecidos pelo usuário e necessários ao acesso a cada endpoint das APIs. Esse array não deve ter duplicidade de itens. |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de consentimento com prazo indeterminado o campo não deve ser enviado. |
| `data.isLinked` | boolean | não |  |  | Campo para identificação de consentimento iniciado em Jornada Otimizada. [RESTRIÇÃO] Campo de preenchimento obrigatório para todo consentimento iniciado a partir da jornada otimizada, independente do status do consentimento. |

### Resposta 201

Consentimento criado com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.status` | string | sim |  | AUTHORISED, AWAITING_AUTHORISATION, REJECTED | Estado atual do consentimento cadastrado. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi atualizado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.permissions` | array<string> | sim | `minItems=1` | ACCOUNTS_READ, ACCOUNTS_BALANCES_READ, ACCOUNTS_TRANSACTIONS_READ, ACCOUNTS_OVERDRAFT_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ, CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, FINANCINGS_READ, FINANCINGS_SCHEDULED_INSTALMENTS_READ, FINANCINGS_PAYMENTS_READ, FINANCINGS_WARRANTIES_READ, INVOICE_FINANCINGS_READ, INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ, INVOICE_FINANCINGS_PAYMENTS_READ, INVOICE_FINANCINGS_WARRANTIES_READ, LOANS_READ, LOANS_SCHEDULED_INSTALMENTS_READ, LOANS_PAYMENTS_READ, LOANS_WARRANTIES_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ, RESOURCES_READ, BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, EXCHANGES_READ | Especifica os tipos de permissões de acesso às APIs no escopo do Open Finance Brasil - Dados cadastrais e transacionais, de acordo com os blocos de consentimento fornecidos pelo usuário e necessários ao acesso a cada endpoint das APIs. Esse array não deve ter duplicidade de itens. |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de consentimento com prazo indeterminado o campo não deve ser enviado. |
| `links` | object | não |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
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

### Resposta 415

O formato do payload não é um formato suportado.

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
| `errors[].code` | string | sim |  | SEM_PERMISSOES_FUNCIONAIS_RESTANTES, INFORMACOES_PJ_NAO_INFORMADAS, PERMISSOES_PJ_INCORRETAS, PERMISSAO_PF_PJ_EM_CONJUNTO, COMBINACAO_PERMISSOES_INCORRETA, DATA_EXPIRACAO_INVALIDA, ERRO_NAO_MAPEADO | Código que identifica de forma específica o motivo pelo qual a requisição não pôde ser processada. A instituição deve utilizar o código correspondente à causa efetivamente identificada, conforme as opções abaixo:<br>• `SEM_PERMISSOES_FUNCIONAIS_RESTANTES`: indica que a receptora enviou uma solicitação de consentimento contendo apenas permissões relativas a produtos de seleção individual (como Contas de Depósito/Cartão de Crédito) que a Transmissora não oferece no seu portfólio, incluindo casos onde são solicitadas permissões PF onde só suportam contas PJ e vice versa;<br>• `INFORMACOES_PJ_NAO_INFORMADAS`: indica foi solicitado permissões exclusivas do segmento Pessoa Jurídica (agrupamentos de permissões `CUSTOMERS_BUSINESS` / Dados Cadastrais PJ), mas a Receptora não enviou o bloco de dados ou identificação do titular PJ (`businessEntity`) na requisição<br>• `PERMISSOES_PJ_INCORRETAS` Ocorre quando a Receptora inclui o bloco de identificação de Pessoa Jurídica (`businessEntity`), porém solicita permissões exclusivas de cadastro de Pessoa Física (agrupamentos `CUSTOMERS_PERSONAL`)<br>• `PERMISSAO_PF_PJ_EM_CONJUNTO`: Ocorre quando a Receptora envia no mesmo payload de consentimento permissões de dados cadastrais de Pessoa Física (`CUSTOMERS_PERSONAL`) e de Pessoa Jurídica (`CUSTOMERS_BUSINESS`) misturadas<br>• `COMBINACAO_PERMISSOES_INCORRETA`: Ocorre quando a Receptora envia uma combinação ou agrupamento de permissões (*permissions*) desalinhado com a matriz oficial de agrupamentos mínimos de produtos exigida pelas especificações do Open Finance Brasil<br>• `DATA_EXPIRACAO_INVALIDA`: Ocorre quando a data limite de expiração (`expirationDateTime`) informada no pedido de criação ou renovação do consentimento é inválida, estando situada no passado, sendo menor ou igual à expiração atual, ou ultrapassando o limite máximo permitido pelas regras vigentes (ex.: superior a 1 ano quando não for prazo indeterminado)<br>• `ERRO_NAO_MAPEADO`: deve ser utilizado exclusivamente quando a causa do erro não possuir um código específico previamente mapeado entre as opções disponíveis. A instituição não deve utilizar este código quando houver uma opção específica aplicável ao erro identificado. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico. |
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
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta default

Erro inesperado.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /consents/{consentId}

Método para obter detalhes do consentimento identificado por consentId.

Segurança: OAuth2Security [consents]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=255 pattern=^[^\s](.*[^\s])?$` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Consentimento consultado com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.status` | string | sim |  | AUTHORISED, AWAITING_AUTHORISATION, REJECTED | Estado atual do consentimento cadastrado. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi atualizado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.permissions` | array<string> | sim | `minItems=1` | ACCOUNTS_READ, ACCOUNTS_BALANCES_READ, ACCOUNTS_TRANSACTIONS_READ, ACCOUNTS_OVERDRAFT_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ, CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, FINANCINGS_READ, FINANCINGS_SCHEDULED_INSTALMENTS_READ, FINANCINGS_PAYMENTS_READ, FINANCINGS_WARRANTIES_READ, INVOICE_FINANCINGS_READ, INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ, INVOICE_FINANCINGS_PAYMENTS_READ, INVOICE_FINANCINGS_WARRANTIES_READ, LOANS_READ, LOANS_SCHEDULED_INSTALMENTS_READ, LOANS_PAYMENTS_READ, LOANS_WARRANTIES_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ, RESOURCES_READ, BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, EXCHANGES_READ | Especifica os tipos de permissões de acesso às APIs no escopo do Open Finance Brasil - Dados cadastrais e transacionais, de acordo com os blocos de consentimento fornecidos pelo usuário e necessários ao acesso a cada endpoint das APIs. Esse array não deve ter duplicidade de itens. |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada. Em casos de consentimento com prazo indeterminado o campo não deve ser preenchido. |
| `data.rejection` | object | não |  |  | Objeto a ser retornado caso o consentimento seja rejeitado. |
| `data.rejection.rejectedBy` | string | sim |  | USER, ASPSP, TPP | Informar usuário responsável pela rejeição.<br>1. USER usuário<br>2. ASPSP instituição transmissora<br>3. TPP instituição receptora |
| `data.rejection.reason` | object | sim |  |  | Define a razão pela qual o consentimento foi rejeitado. |
| `data.rejection.reason.code` | string | sim |  | CONSENT_EXPIRED, CUSTOMER_MANUALLY_REJECTED, CUSTOMER_MANUALLY_REVOKED, CONSENT_MAX_DATE_REACHED, CONSENT_TECHNICAL_ISSUE, INTERNAL_SECURITY_REASON, CONSENT_MISSING_INFORMATION | Define o código da razão pela qual o consentimento foi rejeitado.<br>- CONSENT_EXPIRED – consentimento que ultrapassou o tempo limite para autorização.<br>- CUSTOMER_MANUALLY_REJECTED – cliente efetuou a rejeição do consentimento manualmente através de interação nas instituições participantes.<br>- CUSTOMER_MANUALLY_REVOKED – cliente efetuou a revogação após a autorização do consentimento.<br>- CONSENT_MAX_DATE_REACHED – consentimento que ultrapassou o tempo limite de compartilhamento.<br>- CONSENT_TECHNICAL_ISSUE – consentimento que foi rejeitado devido a um problema técnico que impossibilita seu uso pela instituição receptora, por exemplo: falha associada a troca do AuthCode pelo AccessToken, durante o processo de Hybrid Flow.<br>- INTERNAL_SECURITY_REASON – consentimento que foi rejeitado devido as políticas de segurança aplicada pela instituição transmissora.<br>- CONSENT_MISSING_INFORMATION - rejeição por falta do nome do usuário PJ no CIBA.​ |
| `data.rejection.reason.additionalInformation` | string | não | `maxLength=140 pattern=^[^\s](.*[^\s])?$` |  | Contém informações adicionais a critério da transmissora. |
| `data.journey` | object | não |  |  | Informações adicionais sobre o contexto de Jornada Otimizada. [RESTRIÇÃO] Objeto de envio obrigatório quando o usuário manifestar consentimento para compartilhamento de saldo  através da Jornada Otimizada. |
| `data.journey.isLinked` | boolean | não |  |  | Campo para identificação de consentimento iniciado em Jornada Otimizada. [RESTRIÇÃO] Campo de preenchimento obrigatório para todo consentimento iniciado a partir da jornada otimizada, independente do status do consentimento. |
| `data.journey.linkId` | string | não | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador do consentimento de pagamento/vínculo ao qual este consentimento está vinculado. [RESTRIÇÃO] Esse campo será preenchido caso o consentimento tenha sido autorizado ou rejeitado por ação do cliente. |
| `links` | object | não |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `POST /consents 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 429: igual à de `POST /consents 429`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## DELETE /consents/{consentId}

Método para deletar / revogar o consentimento identificado por consentId.

Segurança: OAuth2Security [consents]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=255 pattern=^[^\s](.*[^\s])?$` | Indica o user-agent que o usuário utiliza. |

### Resposta 204

Consentimento revogado com sucesso.

### Resposta 400: igual à de `POST /consents 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 422

A sintaxe da requisição esta correta, mas não foi possível processar as instruções presentes.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim |  | CONSENTIMENTO_EM_STATUS_REJEITADO | Código de erro específico de negócio retornado no status HTTP 422 durante a tentativa de exclusão ou revogação do consentimento (DELETE /consents/{consentId}) no Open Finance Brasil.<br>Valores possíveis e seus contextos de ocorrência:<br>• `CONSENTIMENTO_EM_STATUS_REJEITADO`: Ocorre quando a Instituição Receptora dispara uma requisição de exclusão/revogação para um consentimento que já se encontra no estado final `REJECTED`.<br>Como o estado `REJECTED` é um estado terminal e imutável na máquina de estados do Open Finance Brasil, nenhuma transição ou alteração adicional é permitida, resultando na rejeição da requisição com erro funcional HTTP 422. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429: igual à de `POST /consents 429`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## GET /consents/{consentId}/extensions

Método para obter histórico de extensões de consentimento identificado por consentId.

IMPORTANTE: A lista do payload de resposta deve ser entregue em ordem decrescente pela data de requisição (`data[].requestDateTime`). 
Dessa forma, o primeiro item da lista apresentará a mesma data de expiração do consentimento vigente, pois foi a última renovação feita.

Segurança: OAuth2Security [consents]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[^\s][\w\W\s][^\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=255 pattern=^[^\s](.*[^\s])?$` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=25 maximum=1000 default=25` | Quantidade total de registros por páginas. A transmissora deve considerar entrada como 25, caso seja informado algum valor menor pela receptora. Enquanto houver mais que 25 registros a enviar, a transmissora deve considerar o mínimo por página como 25. Somente a última página retornada (ou primeira, no caso de página única) pode conter menos de 25 registros. Mais informações, acesse Especificações de APIs > Padrões > Paginação. |

### Resposta 200

Renovações de consentimento consultado com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=0` |  |  |
| `data[].expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$)` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format), utilizado apenas para consulta de alterações históricas de extensão do consentimento.<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de consentimento com prazo indeterminada o campo não deve ser preenchido. |
| `data[].loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição receptora e que iniciará o processo de consentimento para compartilhamento de dados.<br>Deve ser armazenado como novo usuário logado responsável pela renovação do consentimento atual. |
| `data[].loggedUser.document` | object | sim |  |  |  |
| `data[].loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data[].loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data[].requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora em que o recurso foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data[].previousExpirationDateTime` | string | não | `format=date-time maxLength=20 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$)` |  | Data e hora de expiração anteriores a renovação. Reflete a data limite anterior de validade do consentimento. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada. Em casos de consentimento com prazo indeterminado, ou renovações feitas com a v2.2.0 em que não exista persistência dessa informação, o campo não deve ser preenchido. |
| `data[].xFapiCustomerIpAddress` | string | não | `minLength=1 maxLength=100 pattern=^[^\s](.*[^\s])?$` |  | O endereço IP do usuário logado com o receptor que solicitou a renovação sem redirecionamento.<br>[Restrição] De preenchimento obrigatório a partir da v3.0.0. Opcional para renovações feitas com a v2.2.0 quando não existir persistência dessa informação. |
| `data[].xCustomerUserAgent` | string | não | `minLength=1 maxLength=255 pattern=^[^\s](.*[^\s])?$` |  | Indica o user-agent que o usuário utilizou quando solicitou a renovação sem redirecionamento.<br>[Restrição] De preenchimento obrigatório a partir da v3.0.0. Opcional para renovações feitas com a v2.2.0 quando não existir persistência dessa informação. |
| `links` | object | não |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `POST /consents 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 429: igual à de `POST /consents 429`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## POST /consents/{consentId}/extends

Método utilizado para renovação de consentimento do cliente. O consentimento só pode ser renovado caso esteja ativo (status AUTHORISED) e tenha alçada simples de aprovação (não dependa de múltiplos aprovadores).  A alteração de data efetuada pela renovação deve ser refletida também na consulta do método _GET/consents/{consentId}_.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[^\s][\w\W\s][^\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | sim | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID RFC4122 usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | sim | `type=string maxLength=255 pattern=^[^\s](.*[^\s])?$` | Indica o user-agent que o usuário utiliza. |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$)` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de consentimento com prazo indeterminado o campo não deve ser enviado. |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição receptora e que iniciará o processo de consentimento para compartilhamento de dados.<br>Deve ser armazenado como novo usuário logado responsável pela renovação do consentimento atual. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Titular, pessoa jurídica a quem se referem os dados que são objeto de compartilhamento.<br>Deve ser informado apenas para casos de consentimento pessoa jurídica.<br>Não precisa ser armazenado separadamente. Para fins de renovação de consentimento, será utilizado apenas para verificação do consentimento vigente, pois é um atributo imutável. |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |

### Resposta 201

Renovação do consentimento finalizada com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora em que o recurso foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.status` | string | sim |  | AUTHORISED, AWAITING_AUTHORISATION, REJECTED | Estado atual do consentimento cadastrado. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora em que o recurso foi atualizado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.permissions` | array<string> | sim | `minItems=1` | ACCOUNTS_READ, ACCOUNTS_BALANCES_READ, ACCOUNTS_TRANSACTIONS_READ, ACCOUNTS_OVERDRAFT_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ, CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, FINANCINGS_READ, FINANCINGS_SCHEDULED_INSTALMENTS_READ, FINANCINGS_PAYMENTS_READ, FINANCINGS_WARRANTIES_READ, INVOICE_FINANCINGS_READ, INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ, INVOICE_FINANCINGS_PAYMENTS_READ, INVOICE_FINANCINGS_WARRANTIES_READ, LOANS_READ, LOANS_SCHEDULED_INSTALMENTS_READ, LOANS_PAYMENTS_READ, LOANS_WARRANTIES_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ, UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ, RESOURCES_READ, BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ | Especifica os tipos de permissões de acesso às APIs no escopo do Open Finance Brasil - Dados cadastrais e transacionais, de acordo com os blocos de consentimento fornecidos pelo usuário e necessários ao acesso a cada endpoint das APIs. Esse array não deve ter duplicidade de itens. |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do consentimento.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de consentimento com prazo indeterminado o campo não deve ser enviado. |
| `links` | object | não |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `POST /consents 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 415: igual à de `POST /consents 415`

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=3` |  |  |
| `errors[].code` | string | sim |  | DEPENDE_MULTIPLA_ALCADA, ESTADO_CONSENTIMENTO_INVALIDO, DATA_EXPIRACAO_INVALIDA, ERRO_NAO_MAPEADO | Código de erro específico de negócio retornado no status HTTP 422 durante o processo de renovação simplificada / extensão do consentimento (POST /consents/{consentId}/extends) no Open Finance Brasil. Valores possíveis e seus contextos de ocorrência:<br>• `DEPENDE_MULTIPLA_ALCADA`: Ocorre quando é solicitada a extensão do consentimento de um cliente Pessoa Jurídica (PJ) que exige alçadas de aprovação ou assinaturas de múltiplos representantes legais/sócios na instituição transmissora. Como a renovação simplificada é executada exclusivamente via backend (sem redirecionamento do usuário ao canal da transmissora), a extensão direta não é permitida para este perfil, devendo a criação de um novo consentimento com redirecionamento ou via protocolo desacoplado (CIBA).<br>• `ESTADO_CONSENTIMENTO_INVALIDO`: Ocorre na tentativa de estender a validade de um consentimento que não se encontra ativo no status `AUTHORISED` (por exemplo, quando o consentimento já está em um estado final como `REJECTED`, expirado ou revogado pelo cliente).<br>• `DATA_EXPIRACAO_INVALIDA`: Ocorre quando o parâmetro de nova data de expiração (`expirationDateTime`) fornecido na requisição é semanticamente inválido — por estar situado no passado em relação à data atual da requisição (`currentDateTime`), por ser menor ou igual à data de expiração atual do consentimento, ou por não seguir as especificações formais do perfil FAPI .<br>• `ERRO_NAO_MAPEADO`: Código reservado e utilizado exclusivamente como fallback para indicar cenários de falhas de validação semântica ou funcional no HTTP 422 durante o processo de extensão que ainda não possuam um código específico formalmente enum-mapeado nesta versão da especificação (não devendo ser utilizado para mascarar erros de segurança HTTP 401/403 ou erros de transporte). |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- DEPENDE_MULTIPLA_ALCADA: Necessário aprovação de múltipla alçada.<br>- ESTADO_CONSENTIMENTO_INVALIDO: Estado inválido do consentimento.<br>- DATA_EXPIRACAO_INVALIDA: Nova data para expiração do consentimento é inválida.<br>- ERRO_NAO_MAPEADO: Utilizado quando não houver um code de erro definido. O texto deve deixar claro o motivo do erro ocorrido. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- DEPENDE_MULTIPLA_ALCADA: O consentimento informado não pode ser renovado sem redirecionamento porque depende de múltipla alçada para aprovação.<br>- ESTADO_CONSENTIMENTO_INVALIDO: O consentimento informado não pode ser renovado sem redirecionamento porque está em um estado que não permite a renovação.<br>- DATA_EXPIRACAO_INVALIDA: O consentimento informado não pode ser renovado pois a nova data de expiração não segue a convenção do ecossistema.<br>- ERRO_NAO_MAPEADO: Utilizado quando não houver um code de erro definido. O texto deve deixar claro o motivo do erro ocorrido. |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429: igual à de `POST /consents 429`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`

