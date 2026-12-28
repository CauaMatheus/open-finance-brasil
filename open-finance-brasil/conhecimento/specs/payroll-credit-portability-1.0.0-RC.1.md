# API Payroll Credit Portability - Open Finance Brasil — 1.0.0-RC.1

Fonte: `conhecimento/openapi/payroll-credit-portability/1.0.0-RC.1.yaml`

## Descrição geral

A API de Portabilidade de Crédito Consignado permite que usuários transfiram suas operações de crédito e arrendamento mercantil entre instituições financeiras em busca de melhores condições para o Open Finance Brasil.

# Orientações


## Assinatura de payloads:
  No contexto da API de Portabilidade de crédito, os payloads de mensagem que trafegam tanto por parte da instituição credora quanto por parte da instituição proponente devem estar assinados. Para o processo de assinatura destes payloads as instituições devem seguir as especificações de segurança publicadas no Portal do desenvolvedor  
    &nbsp;&nbsp;- Certificados exigidos para assinatura de mensagens: [[PT] Padrão de Certificados Open Finance Brasil 2.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/245694518)  
    &nbsp;&nbsp;- Como assinar o payload JWS: [Como Assinar o Payload](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/905740608)


## Controle de Acesso
- Os endpoints [GET] /portabilities/{portabilityId}, [GET] /portabilities/{portabilityId}/account-data, [POST] /portabilities/{portabilityId}/payment, [PATCH] / portabilities/{portabilityId}/cancel da API de Portabilidade de crédito devem utilizar o escopo client_credentials
- Os endpoints [GET] /credit-operations/{contractId}/portability-eligibility e [POST] /portabilities devem utilizar o escopo authorization_code para validar a permissions de LOANS


## Validações para Portabilidade de Crédito
**- Validações** (após o processo de DCR e obtenção de token client credential - não escopo dessa documentação):   
  &nbsp;Durante o processo de portabilidade de crédito, diferentes validações são necessárias pela instituição credora e devem ocorrer conforme a seguir:    
**- Casos de erro relacionados às permissões de segurança para acesso à API** (ex. certificado, access_token, jwt, assinatura):    
  Validação de Certificado: Valida utilização de certificado correto durante processo de DCR - HTTP Code 401 (`INVALID_CLIENT`);   
  Validação de Access_Token: Verifica se Access_Token utilizado está correto - HTTP Code 401 (`UNAUTHORIZED`);   
  Validação de assinatura da mensagem: Valida se assinatura das mensagens enviadas está correta – HTTP Code 400 (`BAD_SIGNATURE`);   
  Validação de Claims (exceto data);   
    &emsp;- Valida se dados (aud, iss, iat e jti) são válidos - HTTP status code 403 - (`INVALID_CLIENT`);  
    &emsp;- Valida reuso de jti - HTTP Code 403 (`INVALID_CLIENT`).

    
## Validações de erros sintáticos e semânticos, previstas com retorno HTTP Code 422 - Unprocessable Entity
  **- Para todos os endpoints:**   
    &nbsp;&nbsp;**Sintáticos**   
      &emsp;- Envio de campos obrigatórios: Valida se todos os campos obrigatórios são informados (`PARAMETRO_NAO_INFORMADO`);   
      &emsp;- Formatação de parâmetros: Valida se parâmetros informados obedecem a formatação especificada (`PARAMETRO_INVALIDO`).   
      &emsp;- Demais validações não explicitamente informadas (`NAO_INFORMADO`)  
      
**- Para endpoint ([POST] /portabilities):**   
    &nbsp;&nbsp;**Semânticos**   
    &emsp;- Portabilidade em andamento: Valida se já existe um pedido de portabilidade de crédito para o contrato solicitado pelo trilho do OFB ou da Registradora (`EM_ANDAMENTO`);   
    &emsp;- Prazo do empréstimo maior ao restante das parcelas a serem liquidadas no contrato original (`PRAZO_ACIMA_LIMITE`);   
    &emsp;- ID de contrato inválida (`CONTRATO_INVALIDO`);   
    &emsp;- Contrato não elegível para portabilidade dentro do trilho do OFB (`CONTRATO_NAO_ELEGIVEL`);   
    &emsp;- Idempotência: Valida se há divergência entre chave de idempotência e informações enviadas (`ERRO_IDEMPOTENCIA`);   
    &emsp;- Evidência de assinatura do contrato: Valida se o objeto de assinatura do contrato foi preenchido pela instituição proponente devidamente, em caso de ausência (`SEM_EVIDENCIA_ASSINATURA`);   
    &emsp;- Periodicidade: Valida se não houve mudança na periodicidade entre o novo contrato e o contrato original, caso tenha sido alterado a periodicidade (`PERIODICIDADE_INVALIDA`);   
    &emsp;- Campo com preenchimento incorreto: Valida se o preenchimento de alguns campos estão corretos 
    Ex.: CNPJ da instituição credora deve ser o mesmo retornado pela API de Empréstimos (`CAMPO_INCONSISTENTE`)   
    &emsp;- Saldo devedor divergente: Valida se o preenchimento do saldo da proposta é divergente (maior ou a menor) do saldo devedor, comparado com o retornado na API de Empréstimos no instante da chamada (`VALOR_DIVERGENTE`)   

**- Para endpoint ([POST] /portabilities/{portabilityId}/payment):**   
  &nbsp;&nbsp;**Semânticos**   
    &emsp;- Estado da portabilidade diferente de `ACCEPTED_SETTLEMENT_IN_PROGRESS` ou `PAYMENT_ISSUE` (`PAGAMENTO_EFETUADO_FORA_PRAZO`). Obs.: Caso o pagamento tenha sido feito por engano a Instituição Proponente deve solicitar o estorno.   

**- Para endpoint ([PATCH] /portabilities/{portabilityId}/cancel):**   
  &nbsp;&nbsp;**Semânticos**   
    &emsp;- Estado da portabilidade diferente de `RECEIVED`, `PENDING` ou `ACCEPTED_SETTLEMENT_IN_PROGRESS` (`CANCELAMENTO_NAO_EFETUADO`). Obs.: De acordo com o PRD o usuário poderá cancelar o pedido de portabilidade até a etapa de liquidação, após esta etapa não será mais permitido o cancelamento da portabilidade

**- Para endpoint ([POST] /portabilities/{portabilityId}/request_discharge):**   
  &nbsp;&nbsp;**Semânticos**   
    &emsp;-  Estado da portabilidade diferente de AWAITING_CONTRACT_DISCHARGE (SOLICITAÇÃO_NÃO_EFETUADA). Para relembrar a instituição credora que 
      o contrato ainda está pendente de desaverbação o estado da máquina deverá ser AWAITING_CONTRACT_DISCHARGE

Servidores: https://api.banco.com.br/open-banking/payroll-credit-portability/v1, https://apih.banco.com.br/open-banking/payroll-credit-portability/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/portabilities/{portabilityId}/account-data` | Obtém os dados necessários para realização do pagamento da operação via TED. |
| GET | `/credit-operations/{contractId}/portability-eligibility` | Informa se um contrato pertencente a um determinado cliente estará habilitado para a realização do pedido de portabilidade de crédito considerando a regra de só existir um pedido de portabilidade para um determinado contrato. |
| POST | `/portabilities` | Realiza pedido de portabilidade de crédito para um determinado contrato junto a instituição credora |
| GET | `/portabilities/{portabilityId}` | Consulta portabilidade de crédito através da propriedade portabilityId. |
| PATCH | `/portabilities/{portabilityId}/cancel` | Comunica a Instituição Credora a respeito do cancelamento da portabilidade de crédito. |
| GET | `/credit-operations/{contractId}/registering-entity` | Obtém os dados necessários para identificar o contrato a ser portado junto a averbadora. |
| POST | `/portabilities/{portabilityId}/payment` | Comunica a Instituição Credora a respeito da liquidação da portabilidade de crédito. |
| POST | `/portabilities/{portabilityId}/request-discharge` | Endpoint usado para relembrar a instituição credora que a desaverbação do contrato ainda está pendente. |

## GET /portabilities/{portabilityId}/account-data

Método responsável por recuperar informações de contas  para realização do pagamento via TED.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `portabilityId` | path | sim | `type=string maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Identificador do pedido de portabilidade de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados para realização do pagamento da operação via TED.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Dados para realização do pagamento da operação via TED |
| `data.strCode` | object | sim |  |  |  |
| `data.strCode.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Número do ISPB da Instituição credora a ser usada na STR para pagamento de portabilidade de crédito exclusiva para o OFB. |
| `data.strCode.name` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do proprietário da conta a ser usada na STR para pagamento de portabilidade de crédito exclusiva para o OFB.<br>[RESTRIÇÃO] campo de preenchimento obrigatório quando campo `hasFinancialAgent` for igual a true |
| `data.strCode.companyCnpj` | string | não | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do proprietário da conta a ser usada na STR para pagamento de portabilidade de crédito exclusiva para o OFB.<br>[RESTRIÇÃO] campo de preenchimento obrigatório quando campo `hasFinancialAgent` for igual a true |
| `data.strCode.branchCode` | number | sim |  |  | Número da Agência creditada a ser usada na STR para pagamento de portabilidade de crédito exclusiva para o OFB. |
| `data.strCode.hasFinancialAgent` | boolean | sim |  |  | Instituição trabalha com agente financeiro ao invés da conta reserva? |
| `data.strCode.accountNumber` | number | não |  |  | Número da conta bancária da credora a ser usada na STR para pagamento de portabilidade de crédito exclusiva para o OFB.<br>[RESTRIÇÃO] campo de preenchimento obrigatório quando campo `hasFinancialAgent` for igual a true |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 401

Cabeçalho de autenticação ausente/inválido ou token inválido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 403

O token tem escopo incorreto ou uma política de segurança foi violada.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 404

O recurso solicitado não existe ou não foi implementado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 406

A solicitação continha um cabeçalho Accept diferente dos tipos de mídia permitidos ou um conjunto de caracteres diferente de UTF-8.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta default

Erro inesperado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |


## GET /credit-operations/{contractId}/portability-eligibility

Informa se o contrato está disponível para solicitação de portabilidade de crédito.

Segurança: OAuth2AuthorizationCodeLoans [openId, consent:consentId, loans]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Payload com os dados do pedido de portabilidade de crédito.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações de contratos de empréstimos/financiamentos mantidos pelo cliente na instituição credora e para os quais ele tenha fornecido consentimento |
| `data.contractId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única o contrato da operação de crédito do cliente, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `data.portability` | object | sim |  |  |  |
| `data.portability.isEligible` | boolean | sim |  |  | Sinaliza se as características do contrato é elegível para pedido de portabilidade de crédito via OFB (sem considerar a disponibilidade da portabilidade de crédito) |
| `data.portability.ineligible` | object | não |  |  | Objeto para auxiliar a Instituição Proponente a entender o porque um contrato está inelegivel para pedido de portabilidade de crédito<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `isEligible` for igual a `FALSE` |
| `data.portability.ineligible.reasonType` | string | sim |  | CONTRATO_LIQUIDADO, CLIENTE_COM_ACAO_JUDICIAL, MODALIDADE_OPERACAO_INCOMPATIVEL, FLUXO_COM_PARCELA_IRREGULAR, TIPO_PESSOA_INVALIDO, OUTROS | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito<br>Informação sobre o motivo de inelegibilidade<br>-`CONTRATO_LIQUIDADO`: Contrato liquidado pelo cliente.<br>-`CLIENTE_COM_ACAO_JUDICIAL`: Cliente possui ação judicial<br>-`MODALIDADE_OPERACAO_INCOMPATIVEL`: Caso o contrato tenha uma modalidade diferente do praticado no escopo de modalidades disponiveis para portabilidade de crédito<br>-`FLUXO_COM_PARCELA_IRREGULAR`: Empréstimos com fluxo de pagamento irregular<br>-`TIPO_PESSOA_INVALIDO`: Empréstimo pertence a um tipo de pessoa diferente de pessoa natural<br>-`OUTROS`: Caso exista algum motivo de recusa que não se encaixa nas opções disponiveis de `reasonType`, o campo `reasonTypeAdditionalInfo` deverá ser preenchido com o motivo da inelegibilidade. |
| `data.portability.ineligible.reasonTypeAdditionalInfo` | string | não |  |  | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito. Deve ser preenchido como uma proposta para inclusão nas definições, exemplo `MOTIVO_NAO_MAPEADO`: descrição de usar esse motivo específico. Ao utilizar essa opção, é obrigatório enviar um ticket para a estrutura open finance para mapeamento em futuras versões.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `reasonType` for igual a `OUTROS`. |
| `data.portability.status` | string | não |  | DISPONIVEL, EM_ANDAMENTO | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `isEligible` for igual a `TRUE` |
| `data.portability.statusUpdateDateTime` | string | não | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o contrato teve o status atualizado. Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC(UTC time format).<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `isEligible` for igual a `TRUE` |
| `data.portability.channel` | string | não |  | OFB, REGISTRADORA | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `status` for igual a `EM_ANDAMENTO` |
| `data.portability.companyName` | string | não | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição Proponente responsável pelo pedido de portabilidade de credito anterior a atual consulta p.ex.Empresa A.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `status` for igual a `EM_ANDAMENTO` |
| `data.portability.companyCnpj` | string | não | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição<br>O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas números do CNPJ, sem máscara<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando o campo `status` for igual a `EM_ANDAMENTO` |
| `links` | object | não |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | não |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422: igual à de `GET /portabilities/{portabilityId}/account-data 422`

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## POST /portabilities

Solicitação de portabilidade de crédito via OFB.

Segurança: OAuth2AuthorizationCodeLoans [openId, consent:consentId, loans]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes à Proposta de Portabilidade de Crédito da Proponente para a Credora |
| `data.customerContact` | array<object> | sim | `minItems=0` |  | Dados de contato do cliente |
| `data.customerContact[].type` | string | sim |  | TELEFONE, EMAIL | Tipo do contato do cliente. |
| `data.customerContact[].value` | string | sim | `pattern=^([1-9]{2}(?:[2-8]\|9[0-9])[0-9]{3}[0-9]{4})\|([a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,})$` |  |  |
| `data.institution` | object | sim |  |  | Informações sobre proponente e credora participantes do presente pedido de portabilidade de crédito |
| `data.institution.creditor` | object | sim |  |  | Informações sobre a instituição credora |
| `data.institution.creditor.companyName` | string | sim | `maxLength=80 pattern=^[^\s](?:.*[^\s])?$` |  | Nome da Instituição Credora. |
| `data.institution.creditor.companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data.institution.proposing` | object | sim |  |  | Informações sobre a instituição proponente |
| `data.institution.proposing.companyName` | string | sim | `maxLength=80 pattern=^[^\s](?:.*[^\s])?$` |  | Nome da Instituição Proponente |
| `data.institution.proposing.companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data.institution.proposing.contact` | array<object> | não | `minItems=1` |  |  |
| `data.institution.proposing.contact[].type` | string | não |  | EMAIL, TELEFONE | Tipo do contato da Instituição Proponente. |
| `data.institution.proposing.contact[].value` | string | não | `pattern=^([1-9]{2}(?:[2-8]\|9[0-9])[0-9]{3}[0-9]{4})\|([a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,})$` |  |  |
| `data.contractIdentification` | object | sim |  |  |  |
| `data.contractIdentification.contractId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única o contrato da operação de crédito do cliente, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `data.contractIdentification.contractNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[\w\W]{1,100}$` |  | Número do contrato dado pela instituição contratante. |
| `data.contractIdentification.ipocCode` | string | sim | `minLength=22 maxLength=67 pattern=^[\w\W]{22,67}$` |  | Número padronizado do contrato - IPOC (Identificação Padronizada da Operação de Crédito). Segundo DOC 3040, composta por:<br>CNPJ da instituição: 8 (oito) posições iniciais;<br>Modalidade da operação: 4 (quatro) posições;<br>Tipo do cliente: 1 (uma) posição( 1 = pessoa natural - CPF, 2= pessoa jurídica<br>– CNPJ, 3 = pessoa física no exterior, 4 = pessoa jurídica no exterior, 5 = pessoa natural sem CPF e 6 = pessoa jurídica sem CNPJ);<br>- Código do cliente: O número de posições varia conforme o tipo do cliente:<br>Para clientes pessoa física com CPF (tipo de cliente = 1), informar as 11 (onze) posições do CPF;<br>Para clientes pessoa jurídica com CNPJ (tipo de cliente = 2), informar as 8 (oito) posições iniciais do CNPJ;<br>Para os demais clientes (tipos de cliente 3, 4, 5 e 6), informar 14 (catorze) posições com complemento de zeros à esquerda se a identificação tiver tamanho inferior;<br>- Código do contrato: 1 (uma) até 40 (quarenta) posições, sem complemento de caracteres |
| `data.proposedContract` | object | sim | `minItems=1` |  | Proposta da Proponente para Portabilidade de Crédito |
| `data.proposedContract.interestRates` | array<object> | sim | `minItems=0` |  | Objeto que traz o conjunto de informações necessárias para demonstrar a composição das taxas de juros remuneratórios da Modalidade de crédito.<br>Caso o contrato não possua taxas de juros, deve ser compartilhada uma lista vazia. Caso o contrato possua uma taxa de juros com valor 0, deve ser compartilhado um objeto com o valor 0 de forma explícita. |
| `data.proposedContract.interestRates[].taxType` | string | sim |  | NOMINAL, EFETIVA | "Tipo de Taxa (vide  Enum)<br>- NOMINAL (taxa nominal é uma taxa de juros em que a unidade referencial não coincide com a unidade de tempo da capitalização. Ela é sempre fornecida em termos anuais, e seus períodos de capitalização podem ser diários, mensais, trimestrais ou semestrais. p.ex. Uma taxa de 12% ao ano com capitalização mensal)<br>- EFETIVA (É a taxa de juros em que a unidade referencial coincide com a unidade de tempo da capitalização. Como as unidades de medida de tempo da taxa de juros e dos períodos de capitalização são iguais, usa-se exemplos simples como 1% ao mês, 60% ao ano)" |
| `data.proposedContract.interestRates[].interestRateType` | string | sim |  | SIMPLES, COMPOSTO | "Tipo de Juros  (vide  Enum)<br>- SIMPLES (aplicada/cobrada sempre sobre o capital inicial, que é o valor emprestado/investido. Não há cobrança de juros sobre juros acumulados no(s) período(s) anterior(es). Exemplo: em um empréstimo de R$1.000, com taxa de juros simples de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano e R$ 80 no segundo ano. Ao final do contrato, o tomador irá devolver o principal e os juros simples de cada ano: R$1.000+R$80+R$80=R$1.160)<br>- COMPOSTO (para cada período do contrato (diário, mensal, anual etc.), há um “novo capital” para a cobrança da taxa de juros contratada. Esse “novo capital” é a soma do capital e do juro cobrado no período anterior. Exemplo: em um empréstimo de R$1.000, com taxa de juros composta de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano. No segundo ano, os juros vão ser somados ao capital (R$1.000 + R$ 80 = R$ 1.080), resultando em juros de R$ 86 (8%de R$ 1.080))" |
| `data.proposedContract.interestRates[].referentialRateIndexerSubType` | string | não |  | SEM_SUB_TIPO_INDEXADOR, PRE_FIXADO, TR_TBF, TJLP, LIBOR, TLP, OUTRAS_TAXAS_POS_FIXADAS, CDI, SELIC, OUTRAS_TAXAS_FLUTUANTES, IGPM, IPCA, IPCC, OUTROS_INDICES_PRECO, TCR_PRE, TCR_POS, TRFC_PRE, TRFC_POS, OUTROS_INDEXADORES | "Sub tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.proposedContract.interestRates[].taxPeriodicity` | string | sim |  | AM, AA | "Periodicidade da taxa . (Vide  Enum)<br>a.m - ao mês<br>a.a. - ao ano" |
| `data.proposedContract.interestRates[].calculation` | string | sim |  | 21/252, 30/360, 30/365 | Base de cálculo |
| `data.proposedContract.interestRates[].referentialRateIndexerType` | string | sim |  | SEM_TIPO_INDEXADOR, PRE_FIXADO, POS_FIXADO, FLUTUANTES, INDICES_PRECOS, CREDITO_RURAL, OUTROS_INDEXADORES | "Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.proposedContract.interestRates[].referentialRateIndexerAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Campo livre para complementar a informação relativa ao Tipo de taxa referencial ou indexador.<br>[Restrição] Obrigatório para complementar a informação relativa ao Tipo de taxa referencial ou indexador, quando selecionado o tipo ou subtipo `OUTRO`. |
| `data.proposedContract.interestRates[].preFixedRate` | string | sim | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pré fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.014500. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). Preencher o campo não aplicável ao contrato com zeros, seguindo o pattern (0.000000). |
| `data.proposedContract.interestRates[].postFixedRate` | string | sim | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pós fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.0045 .O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%). Preencher o campo não aplicável ao contrato com zeros, seguindo o pattern (0.000000) |
| `data.proposedContract.interestRates[].additionalInfo` | string | não | `maxLength=1200 pattern=^[^\s](?:.*[^\s])?$` |  | Texto com informações adicionais sobre a composição das taxas de juros pactuadas.<br>[Restrição] Caso a instituição possua a informação para compartilhamento, esta deverá ser informada. |
| `data.proposedContract.contractedFees` | array<object> | sim | `minItems=0` |  | Lista que traz as informações das tarifas pactuadas no contrato. |
| `data.proposedContract.contractedFees[].feeName` | string | sim | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Denominação da Tarifa pactuada |
| `data.proposedContract.contractedFees[].feeCode` | string | sim | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Sigla identificadora da tarifa pactuada |
| `data.proposedContract.contractedFees[].feeChargeType` | string | sim |  | UNICA, POR_PARCELA | Tipo de cobrança para a tarifa pactuada no contrato. |
| `data.proposedContract.contractedFees[].feeCharge` | string | sim |  | MINIMO, MAXIMO, FIXO, PERCENTUAL | "Forma de cobrança relativa a tarifa pactuada no contrato. (Vide Enum)<br>- Mínimo<br>- Máximo<br>- Fixo<br>- Percentual" |
| `data.proposedContract.contractedFees[].feeAmount` | object | não | `minItems=1` |  | Objeto para representar o valor monetário da tarifa pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for diferente de Percentual. |
| `data.proposedContract.contractedFees[].feeAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor monetário da tarifa pactuada no contrato. |
| `data.proposedContract.contractedFees[].feeAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.proposedContract.contractedFees[].feeRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | É o valor da tarifa em percentual pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for Percentual. |
| `data.proposedContract.contractedFinanceCharges` | array<object> | sim | `minItems=0` |  | Lista que traz os encargos pactuados no contrato |
| `data.proposedContract.contractedFinanceCharges[].chargeType` | string | sim |  | JUROS_REMUNERATORIOS_POR_ATRASO, MULTA_ATRASO_PAGAMENTO, JUROS_MORA_ATRASO, IOF_CONTRATACAO, IOF_POR_ATRASO, SEM_ENCARGO, OUTROS | Tipo de encargo pactuado no contrato. |
| `data.proposedContract.contractedFinanceCharges[].chargeAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Campo para informações adicionais.<br>[Restrição] Obrigatório se selecionada a opção 'OUTROS' em Tipo de encargo pactuado no contrato. |
| `data.proposedContract.contractedFinanceCharges[].chargeRate` | string | sim | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Representa o valor do encargo em percentual pactuado no contrato.<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). |
| `data.proposedContract.digitalSignatureProof` | object | sim |  |  |  |
| `data.proposedContract.digitalSignatureProof.documentId` | string | sim | `minLength=1 maxLength=100 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do Documento assinado na instituição proponente. |
| `data.proposedContract.digitalSignatureProof.signatureDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o contrato foi assinado pelo cliente  no canal digital da Instituição Proponente |
| `data.proposedContract.CET` | string | sim | `minLength=8 maxLength=13 pattern=^\d{1,6}\.\d{6}$` |  | CET – Custo Efetivo Total deve ser expresso na forma de taxa percentual anual e incorpora todos os encargos e despesas incidentes nas operações de crédito (taxa de juro, mas também tarifas, tributos, seguros e outras despesas cobradas). O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). Para o público PF (pessoa física) o campo é de envio obrigatório para contratos firmados a partir de 2008, conforme Resolução CMN 3.517. Para o público PJ (pessoa jurídica) o campo é de envio obrigatório para contratos firmados a partir de 2011, conforme Resolução CMN 3.909. O campo poderá ser preenchido com 0.00 em cenários nos quais a casa não tenha a informação de CET (Custo efetivo total) apenas para as exceções listadas abaixo:<br>- Em contratos anteriores a 2008 (para o público PF);<br>- Em contratos anteriores a 2011 (para o público PJ);<br>- Público PJ de médio ou grande porte. |
| `data.proposedContract.amortizationScheduled` | string | sim |  | SAC, PRICE, SAM, SEM_SISTEMA_AMORTIZACAO, OUTROS | Sistema de amortização (Vide Enum):<br>- SAC (Sistema de Amortização Constante): É aquele em que o valor da amortização permanece igual até o final. Os juros cobrados sobre o parcelamento não entram nesta conta.<br>- PRICE (Sistema Francês de Amortização): As parcelas são fixas do início ao fim do contrato. Ou seja, todas as parcelas terão o mesmo valor, desde a primeira até a última. Nos primeiros pagamentos, a maior parte do valor da prestação corresponde aos juros. Ao longo do tempo, a taxa de juros vai decrescendo. Como o valor da prestação é fixo, com o passar das parcelas, o valor de amortização vai aumentando.<br>- SAM (Sistema de Amortização Misto): Cada prestação (pagamento) é a média aritmética das prestações<br>respectivas no Sistemas Price e no Sistema de Amortização Constante (SAC).<br>- SEM SISTEMA DE AMORTIZAÇÃO |
| `data.proposedContract.amortizationScheduledAdditionalInfo` | string | não | `maxLength=200 pattern=^[^\s](?:.*[^\s])?$` |  | Informação relativa ao complemento da amortização<br>[Restrição] Campo de preenchimento obrigatório quando o campo amortizationScheduled for igual `OUTROS` |
| `data.proposedContract.instalmentPeriodicity` | string | sim |  | SEM_PERIODICIDADE_REGULAR, DIARIO, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, SEMESTRAL, ANUAL | Informação relativa à periodicidade regular das parcelas. (Vide Enum) sem periodicidade regular, diário, semanal, quinzenal, mensal, bimestral, trimestral, semestral, anual. |
| `data.proposedContract.totalNumberOfInstalments` | number | sim | `maximum=999999999` |  | Total de parcelas, segundo a periodicidade regular das parcelas referente à Modalidade de Crédito informada. |
| `data.proposedContract.instalmentAmount` | object | sim | `minItems=1` |  | Objeto para representar o Valor da parcela regular da operação após portabilidade. |
| `data.proposedContract.instalmentAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor da parcela regular da operação após portabilidade. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.proposedContract.instalmentAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.proposedContract.dueDate` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Prazo (data de vencimento final) da operação. Especificação RFC-3339. |
| `data.proposedContract.contractAmount` | object | sim |  |  | Valor do saldo remanescente do contrato de empréstimo original utilizado para compor a proposta. |
| `data.proposedContract.contractAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor do saldo remanescente do contrato de empréstimo original utilizado para compor a proposta. |
| `data.proposedContract.contractAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217 |
| `data.creationDateTime` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que a Proponente registrou a presente proposta (chamada ao POST /portabilities).<br>Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC-0 (UTC time format). |

### Resposta 202

Dados da solicitação de portabilidade de crédito.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim | `minItems=0` |  | Conjunto de informações de contratos de empréstimos/financiamentos mantidos pelo cliente na instituição credora e para os quais ele tenha fornecido consentimento |
| `data.portabilityId` | string | sim | `minLength=36 maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do pedido de portabilidade realizado. |
| `data.status` | string | sim |  | RECEIVED, PENDING, CANCELLED | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito |
| `data.creationDateTime` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que a Proponente registrou a presente proposta (chamada ao POST /portabilities).<br>Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC-0 (UTC time format). |
| `meta` | object | não |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim |  | EM_ANDAMENTO, PRAZO_ACIMA_LIMITE, CONTRATO_INVALIDO, CONTRATO_NAO_ELEGIVEL, ERRO_IDEMPOTENCIA, SEM_EVIDENCIA_ASSINATURA, PERIODICIDADE_INVALIDA, CAMPO_INCONSISTENTE, VALOR_DIVERGENTE, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, NAO_INFORMADO | Códigos de erros previstos na criação da iniciação de pagamento:<br>- EM_ANDAMENTO: Valida se já existe um pedido de portabilidade de crédito para o contrato solicitado pelo trilho do OFB ou da Registradora.<br>- PRAZO_ACIMA_LIMITE: Prazo do empréstimo maior ao restante das parcelas a serem liquidadas no contrato original.<br>- CONTRATO_INVALIDO: ID de contrato inválida.<br>- ERRO_IDEMPOTENCIA: Valida se há divergência entre chave de idempotência e informações enviadas.<br>- SEM_EVIDENCIA_ASSINATURA – Valida se o objeto de assinatura do contrato foi preenchido pela instituição proponente devidamente, em caso de ausência.<br>- CONTRATO_NAO_ELEGIVEL: Contrato não elegível para portabilidade dentro do trilho do OFB.<br>- PERIODICIDADE_INVALIDA: Valida se não houve mudança na periodicidade entre o novo contrato e o contrato original, caso tenha sido alterado a periodicidade.<br>- CAMPO_INCONSISTENTE: Valida se o preenchimento de alguns campos estão corretos Ex.: CNPJ da instituição credora deve ser o mesmo retornado pela API de Empréstimos.<br>- VALOR_DIVERGENTE: Valor da proposta para quitar o saldo remanescente é inconsistente, podendo ser a maior ou a menor.<br>- PARAMETRO_NAO_INFORMADO: Valida se todos os campos obrigatórios são informados.<br>- PARAMETRO_INVALIDO: Valida se parâmetros informados obedecem a formatação especificada.<br>- NAO_INFORMADO: Demais validações não explicitamente informadas. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## GET /portabilities/{portabilityId}

Endpoint responsável por consultar pedidos de portabilidade de crédito.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `portabilityId` | path | sim | `type=string maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Identificador do pedido de portabilidade de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados dos contratos de empréstimo obtidos com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações referentes à Proposta de Portabilidade de Crédito da Proponente para a Credora |
| `data.portabilityId` | string | sim | `minLength=36 maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do pedido de portabilidade realizado. |
| `data.customerContact` | array<object> | sim | `minItems=0` |  | Dados de contato do cliente. |
| `data.customerContact[].type` | string | sim |  | TELEFONE, EMAIL | Tipo do contato do cliente. |
| `data.customerContact[].value` | string | sim | `pattern=^([1-9]{2}(?:[2-8]\|9[0-9])[0-9]{3}[0-9]{4})\|([a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,})$` |  |  |
| `data.institution` | object | sim |  |  | Informações sobre proponente e credora participantes do presente pedido de portabilidade de crédito. |
| `data.institution.creditor` | object | sim |  |  | Informações sobre a instituição credora. |
| `data.institution.creditor.companyName` | string | sim | `maxLength=80 pattern=^[^\s](?:.*[^\s])?$` |  | Nome da Instituição Credora. |
| `data.institution.creditor.companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data.institution.proposing` | object | sim |  |  | Informações sobre a instituição proponente |
| `data.institution.proposing.companyName` | string | sim | `maxLength=80 pattern=^[^\s](?:.*[^\s])?$` |  | Nome da Instituição Proponente |
| `data.institution.proposing.companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data.institution.proposing.contact` | array<object> | não | `minItems=1` |  |  |
| `data.institution.proposing.contact[].type` | string | não |  | EMAIL, TELEFONE | Tipo do contato da Instituição Proponente. |
| `data.institution.proposing.contact[].value` | string | não | `pattern=^([1-9]{2}(?:[2-8]\|9[0-9])[0-9]{3}[0-9]{4})\|([a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,})$` |  |  |
| `data.contractIdentification` | object | sim |  |  |  |
| `data.contractIdentification.contractId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Identifica de forma única o contrato da operação de crédito do cliente, mantendo as regras de imutabilidade dentro da instituição transmissora. |
| `data.contractIdentification.contractNumber` | string | sim | `minLength=1 maxLength=100 pattern=^[\w\W]{1,100}$` |  | Número do contrato dado pela instituição contratante. |
| `data.contractIdentification.ipocCode` | string | sim | `minLength=22 maxLength=67 pattern=^[\w\W]{22,67}$` |  | Número padronizado do contrato - IPOC (Identificação Padronizada da Operação de Crédito). Segundo DOC 3040, composta por:<br>CNPJ da instituição: 8 (oito) posições iniciais;<br>Modalidade da operação: 4 (quatro) posições;<br>Tipo do cliente: 1 (uma) posição( 1 = pessoa natural - CPF, 2= pessoa jurídica<br>– CNPJ, 3 = pessoa física no exterior, 4 = pessoa jurídica no exterior, 5 = pessoa natural sem CPF e 6 = pessoa jurídica sem CNPJ);<br>- Código do cliente: O número de posições varia conforme o tipo do cliente:<br>Para clientes pessoa física com CPF (tipo de cliente = 1), informar as 11 (onze) posições do CPF;<br>Para clientes pessoa jurídica com CNPJ (tipo de cliente = 2), informar as 8 (oito) posições iniciais do CNPJ;<br>Para os demais clientes (tipos de cliente 3, 4, 5 e 6), informar 14 (catorze) posições com complemento de zeros à esquerda se a identificação tiver tamanho inferior;<br>- Código do contrato: 1 (uma) até 40 (quarenta) posições, sem complemento de caracteres. |
| `data.proposedContract` | object | sim | `minItems=1` |  | Proposta da Proponente para Portabilidade de Crédito. |
| `data.proposedContract.CET` | string | sim | `minLength=8 maxLength=13 pattern=^\d{1,6}\.\d{6}$` |  | CET – Custo Efetivo Total deve ser expresso na forma de taxa percentual anual e incorpora todos os encargos e despesas incidentes nas operações de crédito (taxa de juro, mas também tarifas, tributos, seguros e outras despesas cobradas).<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%).<br>Para o público PF (pessoa física) o campo é de envio obrigatório para contratos firmados a partir de 2008, conforme Resolução CMN 3.517. Para o público PJ (pessoa jurídica) o campo é de envio obrigatório para contratos firmados a partir de 2011, conforme Resolução CMN 3.909. O campo poderá ser preenchido com 0.00 em cenários nos quais a casa não tenha a informação de CET (Custo efetivo total) apenas para as exceções listadas abaixo:<br>- Em contratos anteriores a 2008 (para o público PF);<br>- Em contratos anteriores a 2011 (para o público PJ);<br>- Público PJ de médio ou grande porte. |
| `data.proposedContract.amortizationScheduled` | string | sim |  | SAC, PRICE, SAM, SEM_SISTEMA_AMORTIZACAO, OUTROS | Sistema de amortização (Vide Enum):<br>- SAC (Sistema de Amortização Constante) - É aquele em que o valor da amortização permanece igual até o final. Os juros cobrados sobre o parcelamento não entram nesta conta.<br>- PRICE (Sistema Francês de Amortização) - As parcelas são fixas do início ao fim do contrato. Ou seja, todas as parcelas terão o mesmo valor, desde a primeira até a última. Nos primeiros pagamentos, a maior parte do valor da prestação corresponde aos juros. Ao longo do tempo, a taxa de juros vai decrescendo. Como o valor da prestação é fixo, com o passar das parcelas, o valor de amortização vai aumentando.<br>- SAM (Sistema de Amortização Misto) - Cada prestação (pagamento) é a média aritmética das prestações respectivas no Sistemas Price e no Sistema de Amortização Constante (SAC).<br>- SEM SISTEMA DE AMORTIZAÇÃO |
| `data.proposedContract.amortizationScheduledAdditionalInfo` | string | não | `maxLength=200 pattern=^[^\s](?:.*[^\s])?$` |  | Informação relativa ao complemento da amortização<br>[Restrição] Campo de preenchimento obrigatório quando o campo amortizationScheduled for igual `OUTROS` |
| `data.proposedContract.interestRates` | array<object> | sim | `minItems=0` |  | Objeto que traz o conjunto de informações necessárias para demonstrar a composição das taxas de juros remuneratórios da Modalidade de crédito.<br>Caso o contrato não possua taxas de juros, deve ser compartilhada uma lista vazia. Caso o contrato possua uma taxa de juros com valor 0, deve ser compartilhado um objeto com o valor 0 de forma explícita. |
| `data.proposedContract.interestRates[].taxType` | string | sim |  | NOMINAL, EFETIVA | "Tipo de Taxa (vide  Enum)<br>- NOMINAL (taxa nominal é uma taxa de juros em que a unidade referencial não coincide com a unidade de tempo da capitalização. Ela é sempre fornecida em termos anuais, e seus períodos de capitalização podem ser diários, mensais, trimestrais ou semestrais. p.ex. Uma taxa de 12% ao ano com capitalização mensal)<br>- EFETIVA (É a taxa de juros em que a unidade referencial coincide com a unidade de tempo da capitalização. Como as unidades de medida de tempo da taxa de juros e dos períodos de capitalização são iguais, usa-se exemplos simples como 1% ao mês, 60% ao ano)" |
| `data.proposedContract.interestRates[].interestRateType` | string | sim |  | SIMPLES, COMPOSTO | "Tipo de Juros  (vide  Enum)<br>- SIMPLES (aplicada/cobrada sempre sobre o capital inicial, que é o valor emprestado/investido. Não há cobrança de juros sobre juros acumulados no(s) período(s) anterior(es). Exemplo: em um empréstimo de R$1.000, com taxa de juros simples de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano e R$ 80 no segundo ano. Ao final do contrato, o tomador irá devolver o principal e os juros simples de cada ano: R$1.000+R$80+R$80=R$1.160)<br>- COMPOSTO (para cada período do contrato (diário, mensal, anual etc.), há um “novo capital” para a cobrança da taxa de juros contratada. Esse “novo capital” é a soma do capital e do juro cobrado no período anterior. Exemplo: em um empréstimo de R$1.000, com taxa de juros composta de 8% a.a., com duração de 2 anos, o total de juros será R$80 no primeiro ano. No segundo ano, os juros vão ser somados ao capital (R$1.000 + R$ 80 = R$ 1.080), resultando em juros de R$ 86 (8%de R$ 1.080))" |
| `data.proposedContract.interestRates[].referentialRateIndexerSubType` | string | não |  | SEM_SUB_TIPO_INDEXADOR, PRE_FIXADO, TR_TBF, TJLP, LIBOR, TLP, OUTRAS_TAXAS_POS_FIXADAS, CDI, SELIC, OUTRAS_TAXAS_FLUTUANTES, IGPM, IPCA, IPCC, OUTROS_INDICES_PRECO, TCR_PRE, TCR_POS, TRFC_PRE, TRFC_POS, OUTROS_INDEXADORES | "Sub tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.proposedContract.interestRates[].taxPeriodicity` | string | sim |  | AM, AA | "Periodicidade da taxa . (Vide  Enum)<br>a.m - ao mês<br>a.a. - ao ano" |
| `data.proposedContract.interestRates[].calculation` | string | sim |  | 21/252, 30/360, 30/365 | Base de cálculo |
| `data.proposedContract.interestRates[].referentialRateIndexerType` | string | sim |  | SEM_TIPO_INDEXADOR, PRE_FIXADO, POS_FIXADO, FLUTUANTES, INDICES_PRECOS, CREDITO_RURAL, OUTROS_INDEXADORES | "Tipos de taxas referenciais ou indexadores, conforme Anexo 5: Taxa referencial ou Indexador (Indx), do Documento 3040" |
| `data.proposedContract.interestRates[].referentialRateIndexerAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Campo livre para complementar a informação relativa ao Tipo de taxa referencial ou indexador.<br>[Restrição] Obrigatório para complementar a informação relativa ao Tipo de taxa referencial ou indexador, quando selecionado o tipo ou subtipo `OUTRO`. |
| `data.proposedContract.interestRates[].preFixedRate` | string | sim | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pré fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.014500. O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). Preencher o campo não aplicável ao contrato com zeros, seguindo o pattern (0.000000). |
| `data.proposedContract.interestRates[].postFixedRate` | string | sim | `format=double minLength=8 maxLength=9 pattern=^\d{1,2}\.\d{6}$` |  | Taxa pós fixada aplicada sob o contrato da modalidade crédito. p.ex. 0.0045 .O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros (representação de porcentagem p.ex: 0.1500. Este valor representa 15%. O valor 1 representa 100%). Preencher o campo não aplicável ao contrato com zeros, seguindo o pattern (0.000000) |
| `data.proposedContract.interestRates[].additionalInfo` | string | não | `maxLength=1200 pattern=^[^\s](?:.*[^\s])?$` |  | Texto com informações adicionais sobre a composição das taxas de juros pactuadas.<br>[Restrição] Caso a instituição possua a informação para compartilhamento, esta deverá ser informada. |
| `data.proposedContract.contractedFees` | array<object> | sim | `minItems=0` |  | Lista que traz as informações das tarifas pactuadas no contrato. |
| `data.proposedContract.contractedFees[].feeName` | string | sim | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Denominação da Tarifa pactuada |
| `data.proposedContract.contractedFees[].feeCode` | string | sim | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Sigla identificadora da tarifa pactuada |
| `data.proposedContract.contractedFees[].feeChargeType` | string | sim |  | UNICA, POR_PARCELA | Tipo de cobrança para a tarifa pactuada no contrato. |
| `data.proposedContract.contractedFees[].feeCharge` | string | sim |  | MINIMO, MAXIMO, FIXO, PERCENTUAL | "Forma de cobrança relativa a tarifa pactuada no contrato. (Vide Enum)<br>- Mínimo<br>- Máximo<br>- Fixo<br>- Percentual" |
| `data.proposedContract.contractedFees[].feeAmount` | object | não | `minItems=1` |  | Objeto para representar o valor monetário da tarifa pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for diferente de Percentual. |
| `data.proposedContract.contractedFees[].feeAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor monetário da tarifa pactuada no contrato. |
| `data.proposedContract.contractedFees[].feeAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.proposedContract.contractedFees[].feeRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | É o valor da tarifa em percentual pactuada no contrato.<br>[Restrição] Preenchimento obrigatório quando a forma de cobrança for Percentual. |
| `data.proposedContract.contractedFinanceCharges` | array<object> | sim | `minItems=0` |  | Lista que traz os encargos pactuados no contrato |
| `data.proposedContract.contractedFinanceCharges[].chargeType` | string | sim |  | JUROS_REMUNERATORIOS_POR_ATRASO, MULTA_ATRASO_PAGAMENTO, JUROS_MORA_ATRASO, IOF_CONTRATACAO, IOF_POR_ATRASO, SEM_ENCARGO, OUTROS | Tipo de encargo pactuado no contrato. |
| `data.proposedContract.contractedFinanceCharges[].chargeAdditionalInfo` | string | não | `maxLength=140 pattern=^[^\s](?:.*[^\s])?$` |  | Campo para informações adicionais.<br>[Restrição] Obrigatório se selecionada a opção 'OUTROS' em Tipo de encargo pactuado no contrato. |
| `data.proposedContract.contractedFinanceCharges[].chargeRate` | string | não | `format=double minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Representa o valor do encargo em percentual pactuado no contrato.<br>O preenchimento deve respeitar as 6 casas decimais, mesmo que venham preenchidas com zeros(representação de porcentagem p.ex: 0.150000. Este valor representa 15%. O valor 1 representa 100%). |
| `data.proposedContract.digitalSignatureProof` | object | sim |  |  |  |
| `data.proposedContract.digitalSignatureProof.documentId` | string | sim | `minLength=1 maxLength=100 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do Documento assinado na instituição proponente. |
| `data.proposedContract.digitalSignatureProof.signatureDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o contrato foi assinado pelo cliente  no canal digital da Instituição Proponente |
| `data.proposedContract.totalNumberOfInstalments` | number | sim |  |  | total de parcelas, segundo a periodicidade regular das parcelas referente à Modalidade de Crédito informada. |
| `data.proposedContract.instalmentPeriodicity` | string | sim |  | SEM_PERIODICIDADE_REGULAR, DIARIO, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, SEMESTRAL, ANUAL | Informação relativa à periodicidade regular das parcelas. (Vide Enum) sem periodicidade regular, diario, semanal, quinzenal, mensal, bimestral, trimestral, semestral, anual. |
| `data.proposedContract.instalmentAmount` | object | não | `minItems=1` |  | Objeto para representar o Valor da parcela regular da operação após portabilidade. |
| `data.proposedContract.instalmentAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor da parcela regular da operação após portabilidade. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais. |
| `data.proposedContract.instalmentAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.proposedContract.dueDate` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Prazo (data de vencimento final) da operação. Especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339) |
| `data.proposedContract.contractAmount` | object | sim |  |  | Valor do saldo remanescente do contrato de empréstimo original utilizado para compor a proposta. |
| `data.proposedContract.contractAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor do saldo remanescente do contrato de empréstimo original utilizado para compor a proposta. |
| `data.proposedContract.contractAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217 |
| `data.status` | string | sim |  | RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, AWAITING_CONTRACT_DISCHARGE, PORTABILITY_COMPLETED, REJECTED, CANCELLED, PAYMENT_ISSUE | Informação sobre o status de um pedido de portabilidade de crédito, onde:<br>- `RECEIVED`: Estado inicial. Indica que o pedido de portabilidade foi solicitado junto a instituição credora. O pedido deve permanecer neste estado até que o próximo dia útil (D+1) aonde começará a contar o prazo de 3 dias úteis para a etapa de contraproposta e o pedido de portabilidade deverá ser movido para PENDING<br>- `PENDING`: Indica que o pedido de portabilidade de crédito está na fase de contraproposta, onde a instituição credora poderá enviar uma contraproposta ou não para o cliente por qualquer canal (email, telefone, etc.) porém o aceite só deverá ser valido se o cliente aprovar no canal digital da instituição credora<br>- `ACCEPTED_SETTLEMENT_IN_PROGRESS`: Indica que a contraproposta não foi aceita pelo cliente e a instituição proponente terá que quitar o valor do contrato no mesmo dia em que o estado foi ativado<br>- `ACCEPTED_SETTLEMENT_COMPLETED`: Indica que a instituição proponente já liquidou o contrato e comunicou a respeito a credora que está validando os dados do contratos bem como valores recebidos para a quitação do mesmo (nesta etapa a instituição credora tem 2 dias úteis para fornecer a confirmação e o recibo de quitação do contrato de empréstimo)<br>- `AWAITING_CONTRACT_DISCHARGE`: Indica que a instituição credora finalizou a portabilidade de crédito fornecendo as informações referente a quitação do contrato original, ficando pendente a solicitação de desaverbação junto a averbadora do contrato consignado para a transferência da margem consignada<br>- `PORTABILITY_COMPLETED`: Indica que o pedido de portabilidade foi concluído com sucesso<br>- `REJECTED`: Indica que o pedido de portabilidade de crédito foi rejeitado, seja porque o cliente aceitou a contraproposta, ou porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades<br>- `CANCELLED`: Indica que o cliente cancelou o pedido de portabilidade de crédito<br>- `PAYMENT_ISSUE`: Indica que a Instituição Credora encontrou alguma inconsistência na liquidação efetuada e que a Instituição Proponente deverá realizar ajustes conforme sugerido pela Instituição Credora para solucionar a pendencia antes do cancelamento do pedido de portabilidade de crédito |
| `data.statusUpdateDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o contrato teve o status atualizado. Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC(UTC time format). |
| `data.statusReason` | object | não |  |  | Motivo de recusa do pedido de portabilidade<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando campo `status` for igual a `REJECTED` ou `CANCELLED` ou `PAYMENT_ISSUE` |
| `data.statusReason.reasonType` | string | não |  | CANCELADO_PELO_CLIENTE, SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE, POLITICA_DE_CREDITO, RETENCAO_DO_CLIENTE, CONTRATO_JA_LIQUIDADO, DIVERGENCIA_DE_PAGAMENTO_EFETUADO, DECURSO_DO_PRAZO_PARA_PAGAMENTO, PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO, PORTABILIDADE_EM_ANDAMENTO, CLIENTE_COM_ACAO_JUDICIAL, MODALIDADE_DA_OPERACAO_INCOMPATIVEL, RESERVA_DA_MARGEM, OUTROS | Motivo de recusa do pedido de portabilidade, onde:<br>`CANCELADO_PELO_CLIENTE` - Cliente desiste do pedido da portabilidade<br>`SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE` - Saldo devedor atualizado divergente (superior a 15%) do informado inicialmente<br>`POLITICA_DE_CREDITO` - Proponente desiste da oferta ao cliente por políticas internas<br>`RETENCAO_DO_CLIENTE` - Cliente aceitou contraproposta da instituição credora (dentro do prazo)<br>`CONTRATO_JA_LIQUIDADO` - Contrato liquidado pelo cliente.<br>`DIVERGENCIA_DE_PAGAMENTO_EFETUADO` - Proponente realizou a liquidação com valor divergente<br>`DECURSO_DO_PRAZO_PARA_PAGAMENTO` - Proponente realizou a liquidação fora do prazo<br>`PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO` - Proponente não realizou a liquidação do contrato<br>`PORTABILIDADE_EM_ANDAMENTO` - Posteriormente à efetivação do pedido de portabilidade, a IF credora identificou que o cliente já possui outro pedido de portabilidade em andamento para o mesmo contrato.<br>`CLIENTE_COM_ACAO_JUDICIAL` - Possui ação judicial<br>`MODALIDADE_DA_OPERACAO_INCOMPATIVEL` - Modalidade divergente da indicada pela instituição proponente<br>`RESERVA_DA_MARGEM` - Não foi possível realizar a reserva da margem consignada pela instituição proponente.<br>`OUTROS` - Motivo da rejeição não se encaixa nas opções disponíveis |
| `data.statusReason.reasonTypeAdditionalInfo` | string | não | `maxLength=144 pattern=^[^\s](?:.*[^\s])?$` |  | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito.<br>Ao utilizar essa opção, é fortemente recomendável enviar um ticket como sugestão da estrutura Open Finance<br>para discussão e mapeamento em futuras versões.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando campo `reasonType` for igual `OUTROS` |
| `data.statusReason.digitalSignatureProof` | object | não |  |  | Comprovante de assinatura da contraproposta<br>[RESTRIÇÃO] Objeto de preenchimento obrigatório quando campo `reasonType` for igual a `RETENCAO_DO_CLIENTE` |
| `data.statusReason.digitalSignatureProof.documentId` | string | sim | `minLength=1 maxLength=100 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do Documento assinado na instituição proponente. |
| `data.statusReason.digitalSignatureProof.signatureDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o contrato foi assinado pelo cliente  no canal digital da Instituição Proponente |
| `data.creationDateTime` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que a Proponente registrou a presente proposta (chamada ao POST /portabilities).<br>Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC-0 (UTC time format). |
| `data.rejection` | object | não |  |  | Objeto contendo detalhes do cancelamento do pedido de portabilidade de crédito junto a Instituição Credora.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando `status` for igual a `REJECTED` ou `CANCELLED` |
| `data.rejection.rejectedBy` | string | sim |  | PROPONENTE, USUARIO, CREDORA | Informar usuário responsável pela rejeição da proposta, onde:<br>PROPONENTE - Indica que o pedido de portabilidade de crédito foi rejeitado pela proponente, seja porque a<br>proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades.<br>USUARIO - Indica que o cliente cancelou o pedido de portabilidade de crédito.<br>CREDORA- Indica que a Instituição Credora cancelou o contrato por retenção do cliente ou outros motivos<br>conforme motivo de recusa. |
| `data.rejection.reason` | object | sim |  |  | Motivo de recusa do pedido de portabilidade de crédito. |
| `data.rejection.reason.type` | string | sim |  | CANCELADO_PELO_CLIENTE, SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE, POLITICA_DE_CREDITO, RETENCAO_DO_CLIENTE, CONTRATO_JA_LIQUIDADO, DIVERGENCIA_DE_PAGAMENTO_EFETUADO, DECURSO_DO_PRAZO_PARA_PAGAMENTO, PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO, PORTABILIDADE_EM_ANDAMENTO, CLIENTE_COM_ACAO_JUDICIAL, MODALIDADE_DA_OPERACAO_INCOMPATIVEL, RESERVA_DA_MARGEM, OUTROS | Motivo de recusa do pedido de portabilidade, onde:<br>CANCELADO_PELO_CLIENTE - Cliente desiste do pedido da portabilidade;<br>SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE - Saldo devedor atualizado divergente (superior a 15%) do informado inicialmente;<br>POLITICA_DE_CREDITO - Proponente desiste da oferta ao cliente por políticas internas;<br>RETENCAO_DO_CLIENTE - Cliente aceitou contraproposta da instituição credora (dentro do prazo);<br>CONTRATO_JA_LIQUIDADO - Contrato liquidado pelo cliente;<br>DIVERGENCIA_DE_PAGAMENTO_EFETUADO - Proponente realizou a liquidação com valor divergente;<br>DECURSO_DO_PRAZO_PARA_PAGAMENTO - Proponente realizou a liquidação fora do prazo;<br>PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO - Proponente não realizou a liquidação da Portabilidade;<br>PORTABILIDADE_EM_ANDAMENTO - Posteriormente à efetivação do pedido de portabilidade, a IF credora identificou que o cliente já possui outro pedido de portabilidade em andamento para o mesmo contrato;<br>CLIENTE_COM_ACAO_JUDICIAL - Possui ação judicial;<br>MODALIDADE_DA_OPERACAO_INCOMPATIVEL - Modalidade divergente da indicada pela instituição proponente;<br>RESERVA_DA_MARGEM - Não foi possível realizar a reserva da margem consignada pela instituição proponente;<br>OUTROS - Motivo da rejeição não se encaixa nas opções disponíveis. |
| `data.rejection.reason.typeAdditionalInfo` | string | não | `maxLength=144 pattern=^[^\s](?:.*[^\s])?$` |  | Informação sobre a disponibilidade ou não de um contrato para a portabilidade de crédito.<br>Ao utilizar essa opção, é fortemente recomendável enviar um ticket como sugestão da estrutura Open Finance para discussão e mapeamento em futuras versões.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando campo type for igual a OUTROS. |
| `data.loanSettlementInstruction` | object | não |  |  | Objeto contendo o recibo de quitação do contrato original de empréstimo após finalizado o<br>pedido de portabilidade de crédito com sucesso junto a Instituição Credora.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando `status` for igual a `PORTABILITY_COMPLETED` ou `AWAITING_CONTRACT_DISCHARGE` |
| `data.loanSettlementInstruction.settlementDateTime` | string | sim | `minLength=20 maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que a instituição credora realizou a quitação do contrato de empréstimo. |
| `data.loanSettlementInstruction.settlementAmount` | object | sim | `minItems=1` |  | Objeto para representar o valor pago para liquidação do contrato de empréstimo. |
| `data.loanSettlementInstruction.settlementAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor pago para liquidação do contrato de empréstimo. |
| `data.loanSettlementInstruction.settlementAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.loanSettlementInstruction.transactionId` | string | sim | `minLength=1 maxLength=20 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{1,20}$` |  | Identificador da transação utilizada para proponente liquidar a portabilidade de crédito com a credora.<br>No contexto da STR0052, utilizar o valor do campo de retorno NumCtrlSTR (Numero de Controle da STR) |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422: igual à de `GET /portabilities/{portabilityId}/account-data 422`

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## PATCH /portabilities/{portabilityId}/cancel

Comunica a Instituição Credora a respeito do cancelamento da portabilidade de crédito.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `portabilityId` | path | sim | `type=string maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Identificador do pedido de portabilidade de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto para notificar a respeito da liquidação efetuada pela proponente a Credora. |
| `data.rejectedBy` | string | sim |  | PROPONENTE, USUARIO | Informar usuário responsável pela rejeição da proposta, onde:<br>`PROPONENTE ` - Indica que o pedido de portabilidade de crédito foi rejeitado pela proponente, seja porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades.<br>`USUARIO` - Indica que o cliente cancelou o pedido de portabilidade de crédito. |
| `data.reason` | object | sim |  |  | Motivo de recusa do pedido de portabilidade |
| `data.reason.type` | string | sim |  | CANCELADO_PELO_CLIENTE, SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE, POLITICA_DE_CREDITO, RESERVA_DA_MARGEM, OUTROS | Motivo de recusa do pedido de portabilidade, onde:<br>`CANCELADO_PELO_CLIENTE` - Cliente desiste do pedido da portabilidade<br>`SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE` - Saldo devedor atualizado divergente (superior a 15%) do informado inicialmente<br>`POLITICA_DE_CREDITO` - Proponente desiste da oferta ao cliente por políticas internas<br>`RESERVA_DA_MARGEM` - Problemas relacionado a liberação/reserva da margem solicitada pela proponente<br>`OUTROS` - Motivo da rejeição não se encaixa nas opções disponíveis |
| `data.reason.typeAdditionalInfo` | string | não | `maxLength=144 pattern=^[^\s](?:.*[^\s])?$` |  | Informação adicional sobre rejeição de portabilidade de crédito.<br>Ao utilizar essa opção, é fortemente recomendável enviar um ticket para o GT de Portabilidade de Crédito como sugestão para estrutura Open Finance para discussão e mapeamento em futuras versões.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando campo `type` for igual a `OUTROS` ou quando o campo `type` for igual a `RESERVA_DE_MARGEM`. |

### Resposta 200

Dados da confirmação do cancelamento da portabilidade de crédito.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto para notificar a respeito da liquidação efetuada pela proponente a Credora. |
| `data.rejectedBy` | string | sim |  | PROPONENTE, USUARIO | Informar usuário responsável pela rejeição da proposta, onde:<br>`PROPONENTE ` - Indica que o pedido de portabilidade de crédito foi rejeitado pela proponente, seja porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades.<br>`USUARIO` - Indica que o cliente cancelou o pedido de portabilidade de crédito. |
| `data.reason` | object | sim |  |  | Motivo de recusa do pedido de portabilidade |
| `data.reason.type` | string | sim |  | CANCELADO_PELO_CLIENTE, SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE, POLITICA_DE_CREDITO, RESERVA_DA_MARGEM, OUTROS | Motivo de recusa do pedido de portabilidade, onde:<br>`CANCELADO_PELO_CLIENTE` - Cliente desiste do pedido da portabilidade<br>`SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE` - Saldo devedor atualizado divergente (superior a 15%) do informado inicialmente<br>`POLITICA_DE_CREDITO` - Proponente desiste da oferta ao cliente por políticas internas<br>`RESERVA_DA_MARGEM` - Problemas relacionado a liberação/reserva da margem solicitada pela proponente<br>`OUTROS` - Motivo da rejeição não se encaixa nas opções disponíveis |
| `data.reason.typeAdditionalInfo` | string | não | `maxLength=144 pattern=^[^\s](?:.*[^\s])?$` |  | Informação adicional sobre rejeição de portabilidade de crédito.<br>Ao utilizar essa opção, é fortemente recomendável enviar um ticket para o GT de Portabilidade de Crédito como sugestão para estrutura Open Finance para discussão e mapeamento em futuras versões.<br>[RESTRIÇÃO] Campo de preenchimento obrigatório quando campo `type` for igual a `OUTROS` ou quando o campo `type` for igual a `RESERVA_DE_MARGEM`. |
| `meta` | object | não |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim |  | CANCELAMENTO_NAO_EFETUADO | Códigos de erros previstos para portabilidade de crédito:<br>- CANCELAMENTO_NAO_EFETUADO: Estado da portabilidade diferente de RECEIVED, PENDING ou ACCEPTED_SETTLEMENT_IN_PROGRESS. Obs.: De acordo com o PRD o usuário poderá cancelar o pedido de portabilidade até a etapa de liquidação, após esta etapa não será mais permitido o cancelamento da portabilidade. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## GET /credit-operations/{contractId}/registering-entity

Obtém os dados necessários para identificar o contrato a ser portado junto a averbadora. Obs.: Este endpoint deverá ser utilizado momentos antes da consulta da proposta do cliente para validar se o cliente deu o consentimento para aquele contrato.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `contractId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` | Identificador do contrato para todos os tipos de operação de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados para auxiliar a identificação do contrato a ser portado junto a averbadora.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Dados para identificação do contrato a ser portado junto a averbadora |
| `data.payrollData` | object | sim |  |  | Dados do contrato de empréstimo consignado. |
| `data.payrollData.payrollContractNumber` | string | sim | `minLength=1 maxLength=20 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,19}$` |  | Número do contrato dado pela instituição contratante no sistema da averbadora. |
| `data.payrollData.relatedPayrollContractNumbers` | array<string> | não | `minItems=0 item.maxLength=20 item.pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,19}$` |  | Lista de números de contratos relacionados ao contrato principal na averbadora. Este campo deve ser utilizado quando um único contrato na instituição credora estiver associado a múltiplos códigos de averbação junto à averbadora. |
| `data.payrollData.registeringEntity` | string | sim |  | SERPRO | Nome da averbadora do empréstimo consignado. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422: igual à de `GET /portabilities/{portabilityId}/account-data 422`

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## POST /portabilities/{portabilityId}/payment

Comunica a Instituição Credora a respeito da liquidação da portabilidade de crédito.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `portabilityId` | path | sim | `type=string maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Identificador do pedido de portabilidade de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto para notificar a respeito da liquidação efetuada pela proponente a credora |
| `data.paymentDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o pagamento à instituição credora foi realizado pela instituição proponente.<br>Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC-0 (UTC time format) |
| `data.paymentAmount` | object | sim | `minItems=1` |  | Objeto para representar o valor pago para liquidação do contrato de empréstimo. |
| `data.paymentAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor pago para liquidação do contrato de empréstimo. |
| `data.paymentAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.transactionId` | string | sim | `minLength=1 maxLength=20 pattern=^[^\s](?:.*[^\s])?$` |  | Identificador da transação utilizada para proponente liquidar a portabilidade de crédito com a credora.<br>No contexto da STR0052, utilizar o valor do campo de retorno NumCtrlSTR (Numero de Controle da STR) |

### Resposta 202

Payload com os dadosda comunicação do pagamento efetuado a instituição credora.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim | `minItems=0` |  | Objeto para notificar a respeito da liquidação efetuada pela proponente a credora |
| `data.paymentDateTime` | string | sim | `maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o pagamento à instituição credora foi realizado pela instituição proponente.<br>Uma string com data e hora conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), sempre com a utilização de timezone UTC-0 (UTC time format) |
| `data.paymentAmount` | object | sim | `minItems=1` |  | Objeto para representar o valor pago para liquidação do contrato de empréstimo. |
| `data.paymentAmount.amount` | string | sim | `format=double minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor pago para liquidação do contrato de empréstimo. |
| `data.paymentAmount.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referenciada ao campo `amount`, segundo modelo ISO-4217. |
| `data.transactionId` | string | sim | `minLength=1 maxLength=20 pattern=^[^\s](?:.*[^\s])?$` |  | Identificador da transação utilizada para proponente liquidar a portabilidade de crédito com a credora.<br>No contexto da STR0052, utilizar o valor do campo de retorno NumCtrlSTR (Numero de Controle da STR) |
| `meta` | object | não |  |  | Meta informações referentes à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim |  | PAGAMENTO_EFETUADO_FORA_PRAZO | Códigos de erros previstos para portabilidade de crédito:<br>- PAGAMENTO_EFETUADO_FORA_PRAZO: Estado da portabilidade diferente de ACCEPTED_SETTLEMENT_IN_PROGRESS ou PAYMENT_ISSUE. Obs.: Caso o pagamento tenha sido feito por engano a Instituição Proponente deve solicitar o estorno. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`


## POST /portabilities/{portabilityId}/request-discharge

Relembra a instituição credora que a desaverbação do contrato junto a averbadora inda está pendente.

Segurança: OAuth2ClientCredentials [payroll-credit-portability]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `portabilityId` | path | sim | `type=string maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Identificador do pedido de portabilidade de crédito. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado. |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela IF Proponente (client) e o seu valor deve ser “espelhado” pela IF Credora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a IF Credora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A IF Proponente deve acatar o valor recebido da IF Credora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto para notificar a respeito da solicita o estorno da STR efetuada para liquidar o contrato consignado. |
| `data.transactionId` | string | sim | `minLength=1 maxLength=20 pattern=^[^\s](?:.*[^\s])?$` |  | Identificador da transação utilizada para proponente liquidar a portabilidade de crédito com a credora.<br>No contexto da STR0052, utilizar o valor do campo de retorno NumCtrlSTR (Numero de Controle da STR) |
| `data.payrollData` | object | sim |  |  | Dados do contrato de empréstimo consignado. |
| `data.payrollData.contractId` | string | sim | `minLength=1 maxLength=20 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,19}$` |  | Número do contrato dado pela instituição contratante no sistema da averbadora. |
| `data.payrollData.registeringEntity` | string | sim |  | SERPRO | Nome da averbadora do empréstimo consignado. |

### Resposta 202

Dados da solicita o estorno da STR efetuada para liquidar o contrato consignado.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim | `minItems=0` |  | Objeto para notificar a respeito da solicita o estorno da STR efetuada para liquidar o contrato consignado. |
| `data.payrollData` | object | sim |  |  | Dados do contrato de empréstimo consignado. |
| `data.payrollData.contractId` | string | sim | `minLength=1 maxLength=20 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,19}$` |  | Número do contrato dado pela instituição contratante no sistema da averbadora. |
| `data.payrollData.registeringEntity` | string | sim |  | SERPRO | Nome da averbadora do empréstimo consignado. |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 400: igual à de `GET /portabilities/{portabilityId}/account-data 400`

### Resposta 401: igual à de `GET /portabilities/{portabilityId}/account-data 401`

### Resposta 403: igual à de `GET /portabilities/{portabilityId}/account-data 403`

### Resposta 404: igual à de `GET /portabilities/{portabilityId}/account-data 404`

### Resposta 405: igual à de `GET /portabilities/{portabilityId}/account-data 405`

### Resposta 406: igual à de `GET /portabilities/{portabilityId}/account-data 406`

### Resposta 422

A sintaxe da requisição está correta, mas não foi possível processar as instruções presentes.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=0 maxItems=13` |  |  |
| `errors[].code` | string | sim |  | SOLICITAÇÃO_NÃO_EFETUADA, CAMPO_INCONSISTENTE | Códigos de erros previstos para portabilidade de crédito:<br>-  SOLICITAÇÃO_NÃO_EFETUADA: A Instituição credora tem um SLA de 10 dias contados apartir da comunicação do pagamento através do endpoint [POST] /portabilities/{portabilityId}/payment para realizar desaverbar o contrato consignado de empréstimo junto ao SERPRO.<br>- CAMPO_INCONSISTENTE: CNPJ da instituição proponente não pode ser igual ao CNPJ da instituição credora. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  |  |
| `meta.requestDateTime` | string | não | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação [RFC-3339](https://datatracker.ietf.org/doc/html/rfc3339), formato UTC. |

### Resposta 500: igual à de `GET /portabilities/{portabilityId}/account-data 500`

### Resposta 504: igual à de `GET /portabilities/{portabilityId}/account-data 504`

### Resposta 529: igual à de `GET /portabilities/{portabilityId}/account-data 529`

### Resposta default: igual à de `GET /portabilities/{portabilityId}/account-data default`

