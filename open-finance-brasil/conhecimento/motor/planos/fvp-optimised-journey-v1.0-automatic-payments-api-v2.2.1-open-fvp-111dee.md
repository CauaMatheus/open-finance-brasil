# FVP-Optimised-Journey-v1.0-Automatic-Payments-API-v2.2.1-Open-FVP

Fonte: `wiki/uploads/823a2936757806f5c408c8f4d5f9d9a7/FVP-Optimised-Journey-v1.0-Automatic-Payments-API-v2.2.1-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp-optimised-journey_sweeping_invalid-par_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when the PAR endpoint is called without the scope for the linked recurringConsentId.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
  Expect 201 — retrieve consentId
  Call POST /recurring-consents sending journey.isLinked as True
  Expect 201 — retrieve recurringConsentId
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including only consentId omitting recurringConsentId
  Expect 201 — retrieve request_uri
  Redirect the user using request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO"

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o endpoint PAR for chamado sem o scope para o recurringConsentId vinculado.

  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true
  Espere 201 - recupere o consentId
  Chame POST /recurring-consents enviando journey.isLinked como True
  Espere 201 - recupere o recurringConsentId
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo apenas o consentId, omitindo o recurringConsentId
  Espere 201 - recupere o request_uri
  Redirecione o usuário usando o request_uri
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO"

### fvp-optimised-journey_sweeping_invalid-request_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when the journey object is not sent.

  Call POST /consents with permissions
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true — Expect 201 (retrieve consentId).
  Call POST /recurring-consents without the journey object
  Expect 201 — retrieve recurringConsentId (server accepts the request at this stage).
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure: Server rejects because the recurring-consent is not linked to the data consent (no linkId), so an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o objeto journey não for enviado.

  Chame POST /consents com as permissões
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true - Espere 201 (recupere o consentId).
  Chame POST /recurring-consents sem o objeto journey
  Espere 201 - recupere o recurringConsentId (o servidor aceita a requisição nesta etapa).
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha: o servidor rejeita porque o recurring-consent não está vinculado ao data consent (sem linkId), então um authorization code não é criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

### fvp-optimised-journey_sweeping_payments-balances_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully with automatic payments API sweeping payment, and that account balance can be checked afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Creates a Consent with the following set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True and journey.linkId containing data-consent Id (URN)
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expect a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it.
  Call GET /accounts/{accountId}/balances specifying the accountId
  Expect a 200 response — Retrieve original availableAmount.amount
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
  Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
  Expect 201
  Poll the GET recurring-payments endpoint until ACSC, renewing the client_credentials token every 5 attempts
  Call the POST Token endpoint with the refresh_token grant
  POLL the GET /accounts/{accountId}/balances for up to 5 minutes until availableAmount has decreased by 1.00 BRL
  Expect a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL
  Call GET /accounts/{accountId}/overdraft-limits specifying the accountId
  Expect a 200 response
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents
  Call PATCH /recurring-consents/{recurringConsentId}
  Expect 200 — Validate status equals revoked

**Summary (PT):**

Garanta que uma jornada otimizada possa ser executada com sucesso com a API de automatic payments do tipo sweeping, e que o saldo da conta possa ser verificado posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Crie um Consentimento com o seguinte conjunto do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked como True e journey.linkId contendo o Id do data-consent (URN)
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere um 200 ou 202 - Valide a resposta
  Se um 200 for retornado, garanta que haja apenas um resource
  Se um 202 for retornado:
  Inicie a consulta por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o.
  Chame o GET /accounts/{accountId}/balances especificando o accountId
  Espere uma resposta 200 - Recupere o availableAmount.amount original
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET recurring-payments
  Chame o endpoint POST recurring-payments com o amount definido como 1.00 BRL enviando as informações do recebedor conforme fornecidas na configuração do plano de teste.
  Espere 201
  Consulte o endpoint GET recurring-payments até ACSC, renovando o token client_credentials a cada 5 tentativas
  Chame o endpoint POST Token com o grant refresh_token
  Consulte o GET /accounts/{accountId}/balances por até 5 minutos até que o availableAmount tenha diminuído em 1.00 BRL
  Espere uma resposta 200 - Valide que o novo availableAmount.amount = availableAmount.amount original - 1.00 BRL
  Chame o GET /accounts/{accountId}/overdraft-limits especificando o accountId
  Espere uma resposta 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /recurring-consents
  Chame PATCH /recurring-consents/{recurringConsentId}
  Espere 200 - Valide que o status é igual a revoked

### fvp-optimised-journey_sweeping_revoked-consent_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised recurring-consent remains authorised after the data consent is manually revoked, and that data access (balances) is blocked thereafter, while the journey remains populated. After revocation, validate that a payment can still be successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expects a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it
  Call the POST Token endpoint with the client_credentials grant to renew the consents and recurring-payments tokens
  Call DELETE /consents/{consentId}
  Expect 204
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = AUTHORISED and journey is present.
  Call GET /balances
  Expect 401 or 403
  Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
  Expect 201
  Poll the GET recurring-payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expect Accepted state (ACSC) — Validate Response

**Summary (PT):**

Valide que um recurring-consent totalmente autorizado permanece autorizado após o consentimento de dados ser revogado manualmente, e que o acesso aos dados (balances) é bloqueado a partir de então, enquanto a journey permanece preenchida. Após a revogação, valide que um pagamento ainda pode ser executado com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked como True
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o
  Chame o endpoint POST Token com o grant client_credentials para renovar os tokens de consents e de recurring-payments
  Chame DELETE /consents/{consentId}
  Espere 204
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = AUTHORISED e que journey esteja presente.
  Chame GET /balances
  Espere 401 ou 403
  Chame o endpoint POST recurring-payments com o amount definido como 1.00 BRL enviando as informações do recebedor conforme fornecidas na configuração do plano de teste.
  Espere 201
  Consulte o endpoint GET recurring-payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Aceito (ACSC) - Valide a resposta

### fvp-optimised-journey_sweeping_revoked-recurring-consent_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that revoking the payments consent updates both resources correctly while the journey remains populated.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call PATCH /recurring-consents/{recurringConsentId}
  Expect 200
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey is present.
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey is present.

**Summary (PT):**

Valide que a revogação do consentimento de payments atualize ambos os recursos corretamente enquanto a journey permanece preenchida.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame PATCH /recurring-consents/{recurringConsentId}
  Espere 200
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey presente.
