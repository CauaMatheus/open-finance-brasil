# FVP-Enrollments-API-v2.3.0-Automatic-Payments-Open-FVP

Fonte: `wiki/uploads/02b6c31a77a0fb1b3736492c2a2544d3/FVP-Enrollments-API-v2.3.0-Automatic-Payments-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp-enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix first payment will fail if it is above the enrollment limits

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET /enrollments/{enrollment_id}
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
  Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount and firstPayment.amount as enrollment transactionLimit + 1.00 BRL, firstPayment.date as D+0
  Expect a 201 response
  Call the POST /recurring-payments endpoint sending, payment.amount as transactionLimit + 1.00 BRL, data.date as D+0
  Expect a 201 response or 422 - Validate response error.code as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  If 201
  Call the GET /pix/recurring-payments/{recurringPaymentId} Endpoint
  Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que um primeiro pagamento de Pix Automático falhe se estiver acima dos limites do enrollment

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o GET /enrollments/{enrollment_id}
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e recupere o transactionLimit
  Chame o endpoint POST /recurring-consents enviando product como "AUTOMATIC_PIX", referenceStartDate como D+1, interval como "SEMANAL", automatic.fixedAmount e firstPayment.amount como transactionLimit do enrollment + 1.00 BRL, firstPayment.date como D+0
  Espere uma resposta 201
  Chame o endpoint POST /recurring-payments enviando payment.amount como transactionLimit + 1.00 BRL, data.date como D+0
  Espere uma resposta 201 ou 422 - Valide o error.code da resposta como "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  Se 201
  Chame o endpoint GET /pix/recurring-payments/{recurringPaymentId}
  Espere 200 com status RJCT, e rejectionReason como "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_automatic-payments_enrollment-limits_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET /enrollments/{enrollment_id} endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
  Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0
  Expect a 201 response
  Call the POST /sign-options
  Expect a 201 response
  Call the POST /recurring-consents/authorise
  Expect a 204 response
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
  Expect a 201 response - Validate response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate response: status as "ACSC"
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET /recurring-payments/{recurringPaymentId}
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
  Expect a 201 response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate status as "SCHD"
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents/{recurringConsentId}
  Call the PATCH /recurring-consents/{recurringConsentId} endpoint to revoke it
  Expect a 200 response
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que um pagamento recorrente de Pix Automático possa ser executado se estiver acima dos limites do enrollment, desde que respeite os limites do consentimento

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET /enrollments/{enrollment_id}
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e recupere o transactionLimit
  Chame o endpoint POST /recurring-consents enviando product como "AUTOMATIC_PIX", referenceStartDate como D+1, interval como "SEMANAL", automatic.fixedAmount como transactionLimit do enrollment + 1.00 BRL e firstPayment.amount como transactionLimit do enrollment, firstPayment.date como D+0
  Espere uma resposta 201
  Chame o POST /sign-options
  Espere uma resposta 201
  Chame o POST /recurring-consents/authorise
  Espere uma resposta 204
  Chame o endpoint POST /recurring-payments enviando payment.amount como transactionLimit do enrollment, date como D+0
  Espere uma resposta 201 - Valide a resposta
  Consulte o endpoint GET /recurring-payments/{recurringPaymentId} enquanto o status for "RCVD", "ACCP" ou "ACPD"
  Chame o endpoint GET /recurring-payments/{recurringPaymentId}
  Espere uma resposta 200 - Valide a resposta: status como "ACSC"
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET /recurring-payments/{recurringPaymentId}
  Chame o endpoint POST /recurring-payments enviando payment.amount como transactionLimit do enrollment + 1.00 BRL, date como D+2
  Espere uma resposta 201
  Consulte o endpoint GET /recurring-payments/{recurringPaymentId} enquanto o status for "RCVD", "ACCP" ou "ACPD"
  Chame o endpoint GET /recurring-payments/{recurringPaymentId}
  Espere uma resposta 200 - Valide o status como "SCHD"
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /recurring-consents/{recurringConsentId}
  Chame o endpoint PATCH /recurring-consents/{recurringConsentId} para revogá-lo
  Espere uma resposta 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH Enrollments
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized and executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is not sent back
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant, ensuring a token with the nrp-consents, recurring-payments scope was issued
  Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key, and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Expect 204
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
  Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH recurring-consents
  Call the PATCH recurring-consents {recurringConsentId} to revoke it
  Expect 200
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que, após um fluxo de enrollment de dispositivo bem-sucedido, o pagamento de adesão e os pagamentos semanais recorrentes de Pix automático possam ser autorizados e executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extraia o ID do enrollment, e armazene o refresh_token gerado garantindo que ele tenha os scopes nrp-consents, recurring-payments e as permissões como ["RECURRING_PAYMENTS_INITIATE"]
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que o expirationDateTime não seja retornado
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token, garantindo que um token com os scopes nrp-consents, recurring-payments foi emitido
  Chame POST recurring-consent authorize com payload válido, assinando o challenge com a chave privada compatível, e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Espere 204
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET recurring-payments
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH recurring-consents
  Chame o PATCH recurring-consents {recurringConsentId} para revogá-lo
  Espere 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH Enrollments
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure a recurring consent for sweeping accounts cannot be successfully authorized.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the POST recurring-consents endpoint with sweeping accounts data
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 422 - PARAMETRO_INVALIDO
  Call GET recurring consent
  Expect 200 - Validate if status is "RJCT" and rejectionReason FLUXO_NAO_SUPORTADO_PRODUTO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que um consentimento recorrente para sweeping accounts não possa ser autorizado com sucesso.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint POST recurring-consents com os dados de sweeping accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 422 - PARAMETRO_INVALIDO
  Chame GET recurring consent
  Espere 200 - Valide se o status é "RJCT" e rejectionReason FLUXO_NAO_SUPORTADO_PRODUTO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204
