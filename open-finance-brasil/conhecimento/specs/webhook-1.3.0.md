# API Webhook - Open Finance Brasil — 1.3.0

Fonte: `conhecimento/openapi/webhook/1.3.0.yaml`

## Descrição geral

API de Webhook é responsável por notificar eventos definidos em cada uma das APIs que possuem a funcionalidade no Open Finance Brasil.   

Informações sobre endpoints suportados e funcionamento podem ser encontrados na página <a href="https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/105021661/Conven+o+de+Webhook">Convenção de Webhook</a>, disponível no portal do desenvolvedor do Open Finance Brasil.

Servidores: https://api.banco.com.br/open-banking/webhook/v1, https://apih.banco.com.br/open-banking/webhook/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| POST | `/payments/{versionApi}/consents/{consentId}` | Notificações de mudanças de estados de consentimentos da API de Iniciação de Pagamentos. |
| POST | `/payments/{versionApi}/pix/payments/{paymentId}` | Notificações de mudanças de estados do pagamento: Arranjo Pix da API de Iniciação de Pagamentos. |
| POST | `/enrollments/{versionApi}/enrollments/{enrollmentId}` | Mudanças de estado ou dados no vínculo de conta da API - Pagamentos sem Redirecionamento. |
| POST | `/automatic-payments/{versionApi}/recurring-consents/{recurringConsentId}` | Notificações de mudanças da entidade de consentimentos da API de Pagamentos automáticos. |
| POST | `/automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId}` | Notificações de mudanças da entidade de pagamentos da API de Pagamentos automáticos. |

## POST /payments/{versionApi}/consents/{consentId}

Notificações de mudanças de estados de consentimentos da API de Iniciação de Pagamentos.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `versionApi` | path | sim | `type=string maxLength=256 pattern=^v([1-9][0-9]?\|10)$` | Identifica a versão da API que deverá ser utilizada para recebimento da notificação via webhook |
| `x-webhook-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único para cada tentativa de notificação realizada. O identificador deverá seguir o padrão UID [RFC4122](https://tools.ietf.org/html/rfc4122). |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações referentes à chamada realizada. |
| `data.timestamp` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que ocorreu o evento responsável pelo disparo da notificação via webhook, conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |

### Resposta 202

Requisição aceita para processamento posterior.


## POST /payments/{versionApi}/pix/payments/{paymentId}

Notificações de mudanças de estados do pagamento: Arranjo Pix da API de Iniciação de Pagamentos.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `paymentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da operação de pagamento. |
| `versionApi` | path | sim | `type=string maxLength=256 pattern=^v([1-9][0-9]?\|10)$` | Identifica a versão da API que deverá ser utilizada para recebimento da notificação via webhook |
| `x-webhook-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único para cada tentativa de notificação realizada. O identificador deverá seguir o padrão UID [RFC4122](https://tools.ietf.org/html/rfc4122). |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações referentes à chamada realizada. |
| `data.timestamp` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que ocorreu o evento responsável pelo disparo da notificação via webhook, conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |

### Resposta 202: igual à de `POST /payments/{versionApi}/consents/{consentId} 202`


## POST /enrollments/{versionApi}/enrollments/{enrollmentId}

Notificações de mudanças de estados ou limites no vínculo de conta da API - Pagamentos sem Redirecionamento.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name. Um URN, conforme definido na [RFC8141](https://datatracker.ietf.org/doc/html/rfc8141) é um Uniform Resource Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN seja um identificador de recurso persistente e independente da localização. |
| `versionApi` | path | sim | `type=string maxLength=256 pattern=^v([1-9][0-9]?\|10)$` | Identifica a versão da API que deverá ser utilizada para recebimento da notificação via webhook |
| `x-webhook-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único para cada tentativa de notificação realizada. Caso haja retentativas de notificação para o mesmo evento, este identificador não poderá ser reaproveitado da notificação anterior. O identificador deverá seguir o padrão UUID [RFC4122](https://tools.ietf.org/html/rfc4122). |
| `x-authorization-server-id` | header | sim | `type=string` | Identificador único do Authorization Server. |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações referentes à chamada realizada. |
| `data.timestamp` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que ocorreu o evento responsável pelo disparo da notificação via webhook, conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.eventType` | string | sim |  | STATE_CHANGED, DATA_CHANGED | Tipo de evento que disparou a notificação via webhook.<br>- STATE_CHANGED: Indica que o estado do consentimento, do pagamento ou do vínculo de dispositivo foi alterado.<br>- DATA_CHANGED: Indica que dados do consentimento ou do vínculo de dispositivo foram alterados. |

### Resposta 202: igual à de `POST /payments/{versionApi}/consents/{consentId} 202`


## POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId}

Notificações de mudanças da entidade de consentimentos da API de Pagamentos automáticos.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `recurringConsentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O recurringConsentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://datatracker.ietf.org/doc/html/rfc8141) é um Uniform Resource Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para recurringConsentId temos:<br>- o namespace(urn).<br>- o identificador associado ao namespace da instituição transnmissora (bancoex).<br>- o identificador específico dentro do namespace (C1DD33123). Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://datatracker.ietf.org/doc/html/rfc8141). |
| `versionApi` | path | sim | `type=string maxLength=256 pattern=^v([1-9][0-9]?\|10)$` | Identifica a versão da API que deverá ser utilizada para recebimento da notificação via webhook |
| `x-webhook-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único para cada tentativa de notificação realizada. O identificador deverá seguir o padrão UID [RFC4122](https://tools.ietf.org/html/rfc4122). |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações referentes à chamada realizada. |
| `data.timestamp` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que ocorreu o evento responsável pelo disparo da notificação via webhook, conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.eventType` | string | sim |  | STATE_CHANGED, DATA_CHANGED | Tipo de evento que disparou a notificação via webhook.<br>- STATE_CHANGED: Indica que o estado do consentimento, do pagamento ou do vínculo de dispositivo foi alterado.<br>- DATA_CHANGED: Indica que dados do consentimento ou do vínculo de dispositivo foram alterados. |

### Resposta 202

Requisição aceita para processamento posterior.


## POST /automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId}

Notificações de mudanças da entidade de pagamentos da API de Pagamentos automáticos.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `recurringPaymentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da operação de pagamento. |
| `versionApi` | path | sim | `type=string maxLength=256 pattern=^v([1-9][0-9]?\|10)$` | Identifica a versão da API que deverá ser utilizada para recebimento da notificação via webhook |
| `x-webhook-interaction-id` | header | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador único para cada tentativa de notificação realizada. O identificador deverá seguir o padrão UID [RFC4122](https://tools.ietf.org/html/rfc4122). |

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Informações referentes à chamada realizada. |
| `data.timestamp` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que ocorreu o evento responsável pelo disparo da notificação via webhook, conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |

### Resposta 202: igual à de `POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId} 202`

