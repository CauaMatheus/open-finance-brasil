# FVP-Optimised-Journey-v1.0-Core-Open-FVP

Fonte: `wiki/uploads/19fd9565306bd424d00c55438e3e7c3a/FVP-Optimised-Journey-v1.0-Core-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp-optimised-journey_automatic-pix_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Core - Open FVP

**Test Plan:** fvp-optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with automatic pix payments API.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with automatic pix fields sending journey.isLinked as True
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'DETENTORA' and reason is set to "FLUXO_NAO_SUPORTADO_PRODUTO".
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".

**Summary (PT):**

Garanta que uma jornada otimizada não possa ser executada com a API de pix automático.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de pix automático enviando journey.isLinked como True
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'DETENTORA' e reason definido como "FLUXO_NAO_SUPORTADO_PRODUTO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'ASPSP' e o motivo definido como "INTERNAL_SECURITY_REASON".

### fvp-optimised-journey_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Core - Open FVP

**Test Plan:** fvp-optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with payments API.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST payments consents endpoint
  Expect 201
  Call the GET payments consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and the payments consent ID
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Set the conformance Suite to sleep for 5 minutes
  Call the GET payments consents endpoint
  Expect 200 — Ensure status is REJECTED with reason set to "TEMPO_EXPIRADO_AUTORIZACAO".
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".

**Summary (PT):**

Garanta que uma jornada otimizada não possa ser executada com a API de payments.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST payments consents
  Espere 201
  Chame o endpoint GET payments consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e o ID do payments consent
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Configure a Conformance Suite para aguardar por 5 minutos
  Chame o endpoint GET payments consents
  Espere 200 - Garanta que o status é REJECTED com reason definido como "TEMPO_EXPIRADO_AUTORIZACAO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'ASPSP' e o motivo definido como "INTERNAL_SECURITY_REASON".
