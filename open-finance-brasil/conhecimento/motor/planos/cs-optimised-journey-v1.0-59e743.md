# CS-Optimised-Journey-v1.0

Fonte: `wiki/uploads/1d2f1693775c0d8fc0ad7dc075fa7a58/CS-Optimised-Journey-v1.0.xlsx`

## Catalog

| Optimised Journey - Version 1 |  |  |  |  |  |  |

### optimised-journey_sweeping_invalid-par_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite

**Test Plan:** optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked recurringConsentId.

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

### optimised-journey_sweeping_invalid-request_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite

**Test Plan:** optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when journey object is not sent.

  Call POST /consents with permissions
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true — Expect 201 (retrieve consentId).
  Call POST /recurring-consents without the journey object
  Expect 201 — retrieve recurringConsentId.
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o objeto journey não for enviado.

  Chame POST /consents com as permissões
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true - Espere 201 (recupere o consentId).
  Chame POST /recurring-consents sem o objeto journey
  Espere 201 - recupere o recurringConsentId.
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

### optimised-journey_sweeping_payments-core_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite

**Test Plan:** optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully with automatic payments API sweeping payment, and that account balance can be checked afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Create a Consent with the following set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
  Call GET  /accounts/{accountId}/balances specifying the accountId
  Expect a 200 response — Retrieve original availableAmount.amount
  Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
  Expect 201
  Poll the GET recurring-payments endpoint until ACSC
  Call GET  /accounts/{accountId}/balances specifying the accountId one more time, 10 minutes after the payment has been completed.
  Expect a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL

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
  Espere 200 - Garanta que o status seja AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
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
  Chame o endpoint POST recurring-payments com o amount definido como 1.00 BRL enviando as informações do recebedor conforme fornecidas na configuração do plano de teste.
  Espere 201
  Consulte o endpoint GET recurring-payments até ACSC
  Chame o GET /accounts/{accountId}/balances especificando o accountId mais uma vez, 10 minutos após o pagamento ter sido concluído.
  Espere uma resposta 200 - Valide que o novo availableAmount.amount = availableAmount.amount original - 1.00 BRL

### optimised-journey_sweeping_revoked-consent_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite

**Test Plan:** optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised recurring-consent remains authorised after the data consent is manually revoked, and that data access (balances) is blocked thereafter, while journey remains populated.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
  Expect a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it. Ensure data.number matches recurring-consents debtorAccount.number
  Call GET /accounts/{accountId}/balances — Retrieve original availableAmount.amount
  Call POST /recurring-payments with amount set to 1.00 BRL — Expect 201
  Call GET /accounts/{accountId}/balances — Validate availableAmount.amount decreased by 1.00 BRL
  Call DELETE /consents/{consentId}
  Expect 204
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = AUTHORISED and journey is present.
  Call GET /accounts/{accountId}/balances
  Expect 401 or 403

**Summary (PT):**

Valide que um recurring-consent totalmente autorizado permanece autorizado após o consentimento de dados ser revogado manualmente, e que o acesso aos dados (balances) é bloqueado a partir de então, enquanto a journey permanece preenchida.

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
  Espere 200 - Garanta que o status seja AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame o GET /accounts - Garanta que haja apenas um accountId e recupere-o. Garanta que data.number corresponde ao recurring-consents debtorAccount.number
  Chame o GET /accounts/{accountId}/balances - Recupere o availableAmount.amount original
  Chame o POST /recurring-payments com amount definido como 1.00 BRL - Espere 201
  Chame o GET /accounts/{accountId}/balances - Valide que availableAmount.amount diminuiu em 1.00 BRL
  Chame DELETE /consents/{consentId}
  Espere 204
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = AUTHORISED e que journey esteja presente.
  Chame GET /accounts/{accountId}/balances
  Espere 401 ou 403

### optimised-journey_sweeping_revoked-recurring-consent_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite

**Test Plan:** optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that revoking the payments consent updates both resources correctly while journey remains populated.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
  Espere 200 - Garanta que o status seja AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame PATCH /recurring-consents/{recurringConsentId}
  Espere 200
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey presente.

### optimised-journey_automatic-pix_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Core - Conformance Suite

**Test Plan:** optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with automatic pix payments API.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
  Expect 200 — Ensure status is REJECTED with rejectedBy as ‘DETENTORA’ and  reason is set to "FLUXO_NAO_SUPORTADO_PRODUTO".
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is REJECTED with rejectedBy as ‘ASPSP’ and  reason is set to "INTERNAL_SECURITY_REASON".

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
  Espere 200 - Garanta que o status seja REJECTED com rejectedBy como 'DETENTORA' e  reason definido como "FLUXO_NAO_SUPORTADO_PRODUTO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja REJECTED com rejectedBy como 'ASPSP' e reason definido como "INTERNAL_SECURITY_REASON".

### optimised-journey_invalid-permissions_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Core - Conformance Suite

**Test Plan:** optimised-journey_test-plan_v1

**Summary (EN):**

Ensure Failure when optimised journey consent is created with incorrect permissions.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") sending journey.isLinked = true
  Expect 422 — reason = COMBINACAO_PERMISSOES_INCORRETA

**Summary (PT):**

Garanta a falha quando o consentimento de jornada otimizada for criado com permissões incorretas.

  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") enviando journey.isLinked = true
  Espere 422 - reason = COMBINACAO_PERMISSOES_INCORRETA

### optimised-journey_payments_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Core - Conformance Suite

**Test Plan:** optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with payments API.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
  Expect 200 — Ensure status is REJECTED with rejectedBy as ‘ASPSP’ and  reason is set to "INTERNAL_SECURITY_REASON".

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
  Espere 200 - Garanta que o status seja REJECTED com reason definido como "TEMPO_EXPIRADO_AUTORIZACAO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja REJECTED com rejectedBy como 'ASPSP' e reason definido como "INTERNAL_SECURITY_REASON".

### optimised-journey_enrollments_revoked-consent_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised data consent can be manually revoked by the customer and that post-revocation effects are correctly enforced across consents, enrollments, and account data access.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ”) Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
  Call the POST fido-registration-options endpoint
  Expect a 201 response — Extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is "AUTHORISED"
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expect a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it
  Call DELETE /consents/{consentId}
  Expect 204
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey remains populated
  Call GET /enrollments/{enrollmentId}
  Expect 200 — ensure status = AUTHORISED and journey is present
  Call GET /accounts/{accountId}/balances
  Expect 401 or 403

**Summary (PT):**

Valide que um consentimento de dados totalmente autorizado pode ser revogado manualmente pelo cliente e que os efeitos pós-revogação são corretamente aplicados em consents, enrollments e no acesso aos dados da conta.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que o status seja AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame o GET /accounts - Garanta que haja apenas um accountId e recupere-o
  Chame DELETE /consents/{consentId}
  Espere 204
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey permanece preenchida
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = AUTHORISED e journey esteja presente
  Chame GET /accounts/{accountId}/balances
  Espere 401 ou 403

### optimised-journey_enrollments_revoked-enrollment_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised payments enrollment can be manually revoked by the user/TPP and that post-revocation effects are correctly reflected on both the enrollment and the linked data consent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ”) Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
  Call the POST fido-registration-options endpoint
  Expect a 201 response — Extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is "AUTHORISED"
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
  Call PATCH /enrollments/{enrollmentId}
  Expect 204
  Call GET /enrollments/{enrollmentId}
  Expect 200 — ensure status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" and journey is present.
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.

**Summary (PT):**

Valide que um enrollment de payments totalmente autorizado possa ser revogado manualmente pelo usuário/TPP e que os efeitos pós-revogação sejam refletidos corretamente tanto no enrollment quanto no consentimento de dados vinculado.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que o status seja AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame PATCH /enrollments/{enrollmentId}
  Espere 204
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" e journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.

### optimised-journey_enrollments-core_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully for no redirect journey API.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set isLinked to true.
  Expect 201 response — Retrieve consentId.
  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True and linkId containing data-consent Id (URN)
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
  Call the POST fido-registration-options endpoint
  Expect a 201 response — Extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is "AUTHORISED"
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)

**Summary (PT):**

Garanta que uma jornada otimizada possa ser executada com sucesso para a API de jornada sem redirect.

  Crie um Consentimento com o conjunto completo do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina isLinked como true.
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True e linkId contendo o Id do data-consent (URN)
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que o status seja AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)

### optimised-journey_enrollments-invalid_par_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked enrollmentId.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
  Expect 201 — retrieve consentId
  Call POST /enrollments sending journey.isLinked as True
  Expect 201 — retrieve enrollmentId; status = AWAITING_RISK_SIGNALS
  Call POST /enrollments/{enrollmentId}/risk-signals with appropriate payload
  Expect 204
  Call GET /enrollments/{enrollmentId}
  Expect 200 — status = AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including only consentId (omit enrollmentId)
  Expect 201 — retrieve request_uri
  Redirect the user using request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Call GET /enrollments/{enrollmentId}
  Expect 200 — ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o endpoint PAR for chamado sem o scope para o enrollmentId vinculado.

  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true
  Espere 201 - recupere o consentId
  Chame POST /enrollments enviando journey.isLinked como True
  Espere 201 - recupere o enrollmentId; status = AWAITING_RISK_SIGNALS
  Chame POST /enrollments/{enrollmentId}/risk-signals com o payload apropriado
  Espere 204
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - status = AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo apenas o consentId (omita o enrollmentId)
  Espere 201 - recupere o request_uri
  Redirecione o usuário usando o request_uri
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"

### optimised-journey_enrollments-invalid-request_test-module-v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Optimised Journey - Version 1

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when journey object is not sent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ”) Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and not sending journey
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy=ASPSP, reason="INTERNAL_SECURITY_REASON".
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom="DETENTORA".

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o objeto journey não for enviado.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e não enviando journey
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy=ASPSP, reason="INTERNAL_SECURITY_REASON".
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom="DETENTORA".
