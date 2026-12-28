# Webhook 1.3.0

Caminhos relativos à raiz do plugin. Fontes: `conhecimento/specs/webhook-1.3.0.md`; `conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/endpoints-suportados-webhook-v1.3.0/pagamentos-webhook-v1.3.0.md`; `conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/endpoints-suportados-webhook-v1.3.0/pagamentos-automaticos-webhook-v1.3.0.md`; `conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/endpoints-suportados-webhook-v1.3.0/pagamentos-sem-redirecionamento-webhook-v1.3.0.md`; `conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/registro-do-webhook-webhook-v1.3.0.md`.

A detentora chama a iniciadora. Obrigatório para a detentora, opcional para a iniciadora. A notificação não traz o status: a iniciadora consulta o recurso.

## Endpoints e eventos

Base: `/open-banking/webhook/v1`. `versionApi` é a versão da API notificada. Resposta esperada: 202.

| POST | Notificar quando |
|---|---|
| `/payments/{versionApi}/consents/{consentId}` | `REJECTED`, `CONSUMED`; `AUTHORISED` só é obrigatório se veio de `PARTIALLY_ACCEPTED` |
| `/payments/{versionApi}/pix/payments/{paymentId}` | `ACSC`, `RJCT`, `CANC`, `PDNG`, `SCHD` |
| `/automatic-payments/{versionApi}/recurring-consents/{recurringConsentId}` | `REJECTED`, `REVOKED`, `CONSUMED`; `AUTHORISED` na mesma condição; edição do consentimento |
| `/automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId}` | `ACSC`, `PDNG`, `SCHD`, `RJCT`, `CANC` |
| `/enrollments/{versionApi}/enrollments/{enrollmentId}` | `REJECTED`, `REVOKED`; edição de `expirationDateTime`, `transactionLimit`, `dailyLimit` |

## Mensagem

- `data.timestamp`: obrigatório.
- `data.eventType`: obrigatório em enrollments e recurring-consents. Enum na especificação: `STATE_CHANGED`, `DATA_CHANGED`. Se uma página trouxer outra grafia, vale a especificação.
- Header `x-webhook-interaction-id`: obrigatório; não reaproveitar em retentativa. A página de pagamentos traz a grafia truncada `x-webhook-interaction-i`.
- Em enrollments, a especificação também exige `x-authorization-server-id`.
- Segurança só por mTLS; não há scopes.

## Tentativas

| Tentativa | Prazo |
|---|---|
| 1ª | Até 1,5 segundo após o evento |
| 2ª | 10 segundos após a falha da primeira |
| 3ª | 60 segundos após a falha da segunda |

Redirecionamento (HTTP 3XX) é erro. Quem recebe não deve processar nem validar de forma síncrona antes de responder.

## Ordem

- A notificação pode chegar antes da resposta do POST: a iniciadora pode guardá-la por alguns segundos, ou descartá-la e usar polling.
- Não há ordem garantida entre consentimento e pagamento.

## Registro

- Cadastrar as URIs no diretório; elas aparecem no SSA em `software_api_webhook_uris` e são enviadas no DCR/DCM em `webhook_uris`.
- As notificações começam em até 10 minutos após o DCR/DCM.
- A URL cadastrada é a base; o caminho segue `/open-banking/webhook/...` (`conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/versionamento-webhook-v1.3.0.md`).
