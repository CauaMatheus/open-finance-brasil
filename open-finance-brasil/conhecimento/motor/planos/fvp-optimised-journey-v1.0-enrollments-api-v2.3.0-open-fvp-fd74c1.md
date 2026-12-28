# FVP-Optimised-Journey-v1.0-Enrollments-API-v2.3.0-Open-FVP

Fonte: `wiki/uploads/524d98a4a5d4b5535d43cc488dc08b6d/FVP-Optimised-Journey-v1.0-Enrollments-API-v2.3.0-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp-optimised-journey_enrollments_revoked-consent_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised data consent can be manually revoked by the customer and that post-revocation effects are correctly enforced across consents, enrollments, and account data access. After revocation, validate that a payment can still be successfully executed via the enrollment.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint — Expect 200, status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId — Expect 201
  Redirect the user to authorize the Consent
  Call GET /enrollments/{enrollmentId} — Expect 200, status is AWAITING_ENROLLMENT, journey present
  Call the POST fido-registration-options endpoint — Expect 201
  Call the POST fido-registration endpoint — Expect 204
  Call the GET enrollments endpoint — Expect 200, status is "AUTHORISED"
  Call the GET /consents endpoint — Expect 200, status is AUTHORISED, journey present
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expects a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call the POST Token endpoint with the client_credentials grant to renew the consents and payments tokens
  Call GET /accounts — Ensure there is only one accountId and retrieve it
  Call DELETE /consents/{consentId} — Expect 204
  Call GET /consents — Expect 200, status = REJECTED, journey remains populated
  Call GET /enrollments/{enrollmentId} — Expect 200, status = AUTHORISED, journey present
  Call GET /balances — Expect 401 or 403
  Call POST consent with valid payload — Expect 201
  Call the POST sign-options endpoint — Expect 201
  Call the POST Token endpoint with the refresh_token grant
  Call POST consent authorize with FIDO signing, x-bcb-nfc as false — Expect 204
  Call GET Consent — Expect 200, status is "AUTHORISED"
  Call the POST pix/payments Endpoint with FIDO_FLOW — Expect 201
  Poll the GET Payments endpoint until ACSC

**Summary (PT):**

Valide que um consentimento de dados totalmente autorizado pode ser revogado manualmente pelo cliente e que os efeitos pós-revogação são corretamente aplicados em consents, enrollments e acesso aos dados da conta. Após a revogação, valide que um pagamento ainda pode ser executado com sucesso via enrollment.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments - Espere 200, status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId - Espere 201
  Redirecione o usuário para autorizar o consentimento
  Chame GET /enrollments/{enrollmentId} - Espere 200, status é AWAITING_ENROLLMENT, journey presente
  Chame o endpoint POST fido-registration-options - Espere 201
  Chame o endpoint POST fido-registration - Espere 204
  Chame o endpoint GET enrollments - Espere 200, status é "AUTHORISED"
  Chame o endpoint GET /consents - Espere 200, status é AUTHORISED, journey presente
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame o endpoint POST Token com o grant client_credentials para renovar os tokens de consents e de payments
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o
  Chame DELETE /consents/{consentId} - Espere 204
  Chame GET /consents - Espere 200, status = REJECTED, journey permanece preenchida
  Chame GET /enrollments/{enrollmentId} - Espere 200, status = AUTHORISED, journey presente
  Chame GET /balances - Espere 401 ou 403
  Chame POST consent com payload válido - Espere 201
  Chame o endpoint POST sign-options - Espere 201
  Chame o endpoint POST Token com o grant refresh_token
  Chame POST consent authorize com assinatura FIDO, x-bcb-nfc como false - Espere 204
  Chame GET Consent - Espere 200, status é "AUTHORISED"
  Chame o endpoint POST pix/payments com FIDO_FLOW - Espere 201
  Consulte o endpoint GET Payments até ACSC

### fvp-optimised-journey_enrollments_revoked-enrollment_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised payments enrollment can be manually revoked by the user/TPP and that post-revocation effects are correctly reflected on both the enrollment and the linked data consent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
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
  Espere 200 - Garanta que o status é AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame PATCH /enrollments/{enrollmentId}
  Espere 204
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" e journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.

### fvp-optimised-journey_enrollments-balances_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully via the no-redirect journey API, with a full payment cycle and balance validation.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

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
  Call the POST fido-registration endpoint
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
  Call GET /accounts — Ensure there is only one accountId and retrieve it.
  Call GET /accounts/{accountId}/balances — Retrieve original availableAmount.amount
  Call POST consent with valid payload
  Expect 201 — Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 — Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, sending x-bcb-nfc as false
  Expect 204
  Call GET Consent — Expect 200, status is "AUTHORISED"
  Call the POST pix/payments Endpoint with authorisationFlow as FIDO_FLOW
  Expect 201 — Validate Response
  Poll the GET Payments endpoint until ACSC
  POLL the GET /accounts/{accountId}/balances for up to 10 minutes until availableAmount has decreased by 1.00 BRL
  Call GET /accounts/{accountId}/overdraft-limits — Expect 200
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /enrollments
  Call PATCH /enrollments/{enrollmentId} — Expect 204

**Summary (PT):**

Garanta que uma jornada otimizada possa ser executada com sucesso por meio da API de jornada sem redirecionamento, com um ciclo de pagamento completo e validação de saldo.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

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
  Chame o endpoint POST fido-registration
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere um 200 ou 202 - Valide a resposta
  Se um 200 for retornado, garanta que haja apenas um resource
  Se um 202 for retornado:
  Inicie a consulta por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o.
  Chame o GET /accounts/{accountId}/balances - Recupere o availableAmount.amount original
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível, enviando x-bcb-nfc como false
  Espere 204
  Chame GET Consent - Espere 200, status é "AUTHORISED"
  Chame o endpoint POST pix/payments com authorisationFlow como FIDO_FLOW
  Espere 201 - Valide a resposta
  Consulte o endpoint GET Payments até ACSC
  Consulte o GET /accounts/{accountId}/balances por até 10 minutos até que o availableAmount tenha diminuído em 1.00 BRL
  Chame o GET /accounts/{accountId}/overdraft-limits - Espere 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /enrollments
  Chame PATCH /enrollments/{enrollmentId} - Espere 204

### fvp-optimised-journey_enrollments-invalid_par_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked enrollmentId.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
  Expect 201 — retrieve consentId
  Call POST /enrollments sending journey.isLinked as True
  Expect 201 — retrieve enrollmentId; status = AWAITING_RISK_SIGNALS
  Call POST /risk-signals with appropriate payload
  Expect 204 (no content)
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
  Chame POST /risk-signals com o payload apropriado
  Espere 204 (no content)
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

### fvp-optimised-journey_enrollments-invalid-request_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when journey object is not sent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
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
