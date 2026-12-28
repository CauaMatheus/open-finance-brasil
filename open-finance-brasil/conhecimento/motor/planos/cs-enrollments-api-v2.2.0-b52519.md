# CS-Enrollments-API-v2.2.0

Fonte: `wiki/uploads/2d8ee93aa63fc00e280f4c75c2dce2cd/CS-Enrollments-API-v2.2.0.xlsx`

## Catalog

| Phase 3 - Payment Initiation |  |  |  |  |  |

### enrollments_api_automatic_payments-unmatching-fields_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure Error when fields for the Fido Flow are not sent at the POST PIX Recurring Payments Endpoints
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"

1. Ensure recurring payment is failed when an unmatching authorisationFlow field is sent
• Call POST recurring consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the recurringConsentId created
• Expect 201 - Validate response and extract challenge
• Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
• Expects 201 - Validate response
• Call GET recurring consent
• Expects 200 - Validate if status is "AUTHORISED"
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Calls the POST Recurring Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and recurringConsentId with the corresponding recurringConsentId
• Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
	If response is 201:
• Call the GET recurring payments Endpoint
• Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

2. Ensure recurring payment  is failed when a recurringConsentId is not sent at the POST Pix Recurring Payments Endpoint
• Call POST recurring consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the recurringConsentId created
• Expect 201 - Validate response and extract challenge
• Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
• Expects 201 - Validate response
• Call GET recurring consent
• Expects 200 - Validate if status is "AUTHORISED"
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Calls the POST recurring payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the recurringConsentId field
• Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
	If response is 201:
• Call the GET Payments Endpoint
• Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

### enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that an Automatic Pix first payment will fail if it is above the enrollment limits
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET /enrollments/{enrollment_id}
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
• Call the POST /recurring-consents endpoint sending product as "AUTOMATIC PAYMENTS", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount and firstPayment.amount as enrollment transactionLimit + 1.00 BRL, firstPayment.date as D+0
• Expect a 201 response
• Call the POST /recurring-payments endpoint sending, payment.amount as transactionLimit  + 1.00 BRL, data.date as D+0
• Expect a 201 response or 422 - Validate response error.code as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
If 201
• Poll the GET /pix/recurring-payments/{recurringPaymentId} Endpoint for up to 40 seconds
• Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"

### enrollments_api_automatic-payment_sign-options-invalid-permission_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that fido-sign-options blocks when the enrollment lacks RECURRING_PAYMENTS_INITIATE for Automatic Pix:
• Call the POST /enrollments endpoint sending enrollmentName as "Vínculo sem permissão Recurring" permissions as ["PAYMENTS_INITIATE"]
• Expect a 201 response - Validate response: status as "AWAITING_RISK_SIGNALS" - Extract enrollmentId as enrollment_id
• Call the POST /enrollments/{enrollment_id}/risk-signals endpoint sending deviceSignals as validPayload
• Expect a 204 response
• Complete user authorisation flow (per your suite) to reach AUTHORISED
• Call the POST /recurring-consents endpoint sending automatic in the recurringConfiguration, referenceStartDate as D+1, interval as "SEMANAL"
• Expect a 201 - valid response and Extract recurringConsentId
• Call the POST /enrollments/{enrollment_id}/fido-sign-options endpoint with the recurringConsentId extracted above 
• Expect a 422 - Validate response and ensure errors.code equal "PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO"

### enrollments_api_automatic-payments_enrollment-limits_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET /enrollments/{enrollment_id} endpoint 
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
• Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0 
• Expects a 201 response
• Call the POST /sign-options
• Expect a 201 response
• Call the POST /recurring-consents/authorise 
• Expect a 204 response
• Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
• Expect a 201 response - Validate response
• Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
• Call the GET /recurring-payments/{recurringPaymentId} endpoint
• Expect a 200 response - Validate response: status as "ACSC"
• Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
• Expect a 201 response
• Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
• Call the GET /recurring-payments/{recurringPaymentId} endpoint
• Expect a 200 response - Validate status as "SCHD"

### enrollments_api_debit-account-mismatch_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that an automatic Pix consent is rejected with error code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO when the debtor account provided in the consent differs from the one linked in the authorized enrollment.
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call POST recurring-consents with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0, and providing a debtorAccount.number+1.
• Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
• Call the POST recurring-consents authorise endpoint with the enrollmentId linked, valid riskSignals, and FIDO assertion
• Expect 422 - Validate the business error returned with code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO
• Call the GET recurring-consents endpoint
• Expect 200 - Validate Response and ensure status is RJCT and the rejectionReason is CONTA_NAO_PERMITE_PAGAMENTO

### enrollments_api_recurring-initiate_unhappy-missing-permission_sign-options-422_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that recurring consent can't be authorised when origin can't be verified
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call POST recurring consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the recurringConsentId created
• Expect 201 - Validate response and extract challenge
• Call POST recurring consent authorise with a FIDO assertion built from the sign-options response, changing only the response.clientDataJSON.origin field to "INVALID_ORIGIN"
• Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response

### enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized, executed.
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
• Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
• Call the POST sign-options endpoint with the recurringConsentId created
• Expect 201 - Validate response and extract challenge
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
• Expect 204
• Call the GET recurring-consents endpoint
• Expect 200 - Validate Response and ensure status is AUTHORISED
• Call the POST recurring-payments endpoint with the information defined firstPayment payload
• Expect 201 - Validate Response
• Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
• Call the GET recurring-payments {recurringPaymentId}
• Expect 200 - Validate Response and ensure status is ACSC
• Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
• Expect 201 - Validate Response
• Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
• Call the GET recurring-payments {recurringPaymentId}
• Expect 200 - Validate Response and ensure status is SCHD

### enrollments_automatic-payments_sweeping-consent-not-authorised_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-2

**Summary:**

Ensure a recurring consent for sweeping accounts cannot be successfully authorized.
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call the POST recurring-consents endpoint with sweeping accounts data
• Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
• Call the GET recurring-consents endpoint
• Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
• Call the POST sign-options endpoint with the recurringConsentId created
• Expect 422 - PARAMETRO_INVALIDO
• Call GET recurring consent
• Expects 200 - Validate if status is "RJCT" and rejection.reason FLUXO_NAO_SUPORTADO_PRODUTO

### enrollments_api_core-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can be successfully executed:
• GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array• Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response and extract the challenge
• Create the FIDO Credentials and create the attestationObject
• Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the ClientDataJson.origin
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AUTHORISED" and the enrollmentName as "Vinculo JSR"

### enrollments_api_expired-postauthorisation-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment is expired in 5 minutes when status is AWAITING_ENROLLMENT
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Set the conformance Suite to sleep for 5 minutes
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_ENROLLMENT

### enrollments_api_expired-preauthorisation-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment is expired in 15 minutes when status is set as AWAITING_ACCOUNT_HOLDER_VALIDATION:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Set the conformance Suite to sleep for 15 minutes Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION

### enrollments_api_expired-prerisksignal-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment is expired in 5 minutes when status is set as AWAITING_RISK_SIGNALS:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Set the conformance Suite to sleep for 5 minutes
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS

### enrollments_api_invalid-challenge_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can't be successfully executed when a invalid challenge is sent:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response
• Create the a key pair fido compliant
• Call the POST fido-registration endpoint, sending the response.clientDataJSON.challenge field as a random string
• Expect 422 - CHALLENGE_INVALIDO - Validate Error response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

### enrollments_api_invalid-origin_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can't be successfully executed when origin can't be verified:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response and extract the challenge
• Create the a key pair fido compliant
• Call the POST fido-registration endpoint, sending the response.clientDataJSON.origin field as "INVALID_ORIGIN"
• Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

### enrollments_api_invalid-parameters_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can't be requested if request parameters are sent wrongly
• Call the POST enrollments endpoint, don't send an x-fapi-interaction-id on the header
• Expect a 400 response
• Call the POST enrollments endpoint, sign the message with an incorrect private key
• Expect a 400 response
• Call the POST enrollments endpoint without sending the issuer field, but with accountType as CACC
• Expect a 422 response - Validate Code PARAMETRO_NAO_INFORMADO
• Call the POST enrollments endpoint without sending the debtorAccount.accountType field
• Expect a 422 response - With Code PARAMETRO_NAO_INFORMADO
• Call the POST enrollments endpoint and send an invalid permission value
• Expect a 422 response - With Code PERMISSOES_INVALIDAS
• Call the POST enrollments endpoint sending the debtorAccount.accountType field as SLRY
• Expect a 422 response - With Code PARAMETRO_INVALIDO

### enrollments_api_invalid-public-key_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can't be successfully executed when a Invalid Public key is sent:
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response and extract the challenge
• Call the POST fido-registration endpoint, sending the attestationObject with a the credentialPublicKey as "INVALID_PUBLIC_KEY"
• Expect 422 - PUBLIC_KEY_INVALIDA - Validate Error response Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is REJECTED

### enrollments_api_invalid-rpid_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment cannot be created if rp_id is invalid:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint with the rp field as "www.fakedomain.com"
• Expect 422 - RP_INVALIDA - Validate Error response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

### enrollments_api_invalid-status-options_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment-options cannot be created if enrollment status is AWAITING_ACCOUNT_HOLDER_VALIDATION:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Call the POST fido-registration-options endpoint with client_credentials token
• Expect 401 - Validate Error response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION

### enrollments_api_max-challenges_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that the API returns a 422 MAXIMO_CHALLENGES_ATINGIDO error when multiple calls to POST /enrollments/{enrollmentId}/fido-registration-options are made with different idempotency keys for the same enrollmentId
• Call the POST enrollments endpoint
• Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect 200 - Validate Response and ensure status as AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect 200 - Validate Response and ensure status as AWAITING_ENROLLMENT
• Call the POST fido-registration-options endpoint
• Expect 201 - Validate Response
• Call the POST fido-registration-options endpoint with the same idempotency key
• Expect 201 - Validate Response and ensure challenge has the same value as the previous request
• Call the POST fido-registration-options endpoint with a different idempotency key
• Expect 422 - Validate Response and ensure errors code as MAXIMO_CHALLENGES_ATINGIDO
• Call the GET enrollments endpoint
• Expect 200 - Validate Response and ensure status as REJECTED

### enrollments_api_missing-required-risk-signals_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollments are rejected when a mandatory risk signal is not are sent.
• Call the POST enrollments endpoint sending the enrollmentName as "Falha Risk Signals"
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending riskSignals without deviceId field
• Expect a 422 response - PARAMETRO_NAO_INFORMADO
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is REJECTED, and cancelledFrom as DETENTORA

### enrollments_api_rejected-holder-mismatch_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment is rejected when account holder information sent during redirection diverges from the one registered at the ASPSP, returning the rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE.
On this test, during redirection, it is expected that the user logs in with credentials for the account holder different from the one informed in the configuration
• Call the POST enrollments endpoint
• Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment, the user must use a different document than from the one informed in the configuration - Expect Failure
• Call the GET enrollments endpoint
• Expect 200 - Validate Response and ensure status as REJECTED, and ensure cancelledFrom as DETENTORA, and ensure rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE

### enrollments_api_rejected-postauthorisation-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can be successfully rejected when status is AWAITING_ENROLLMENT:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the PATCH enrollments endpoint Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE
• Call the POST fido-registration-options endpoint
• Expect a 422 STATUS_VINCULO_INVALIDO or 401 - Validate error message

### enrollments_api_rejected-preauthorisation-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure that enrollment can be successfully rejected when status is AWAITING_ACCOUNT_HOLDER_VALIDATION:
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Call the PATCH enrollments endpoint
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE
• Call the POST fido-registration-options endpoint using client_credentials token
• Expect a 401 - Validate error response

### enrollments_api_risk-signals_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:**

Ensure an enrollment request and further consent authorization can happen when all risk signals are sent. This test will require an expirationDateTime to be limited.
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1). At the risk-signals request, send all the risk signals in the payload.
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is sent back.
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call POST consent authorize with valid payload, signing the challenge with the compliant private key, sending the x-bcb-nfc header as false, and sending all the risk signals, as sent at the POST risk signal request
• Expects 204 or 422 RISCO - Validate Response

### enrollments_api_preflight_test-module_v2n2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-2

**Summary:** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally a check of mandatory fields will be made

### enrollments_api_excessive-dailyLimit_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure consequent payments cannot be executed if the amount is over the expected dailyLimits
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit and dailyLimit sent
• Execute full payments for today using no redirect flows with the transactionLimit sent, until the dailyLimit is exceed

In the last flow, execute the below:
• Call the POST Payments Consents V5 Endpoint, with the amount as with the transactionLimit sent, with the payment.date for today
• Expect 201 - Validate Response
• Call the POST Fido Sign Options Endpoint
• Expect 204
• Call the POST Consent Authorise Endpoint
• Expect 204
• Call POST Pix Payment Endpoint
• Expect 201 or 422 VALOR_ACIMA_LIMITE - Validate response

If response is 201:
• Poll GET Payments Endpoint while status is RCVD, ACCP or ACPD
• Call Get Pix Payment Endpoint
• Expect 201 - Validate response and check payment status is RJCT and rejectionReason is VALOR_ACIMA_LIMITE
• Call the GET Payments Consents Endpoint
• Expect 200 - Validate response and ensure status of the consent is CONSUMED

### enrollments_api_excessive-dailyLimit-schd_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure payments are scheduled even if the amount is over the expected dailyLimits
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit and dailyLimit sent
• Execute full payments for today using no redirect flows with the transactionLimit sent, until the daily Limit is exceed without sending the debtorAccount field at the POST Consents

In the last flow, execute the below:
• Call the POST Payments Consents V5 Endpoint, with the amount as with the transactionLimit sent, with the payment.date 5 daily payments starting at D+1
• Expect 201 - Validate Response
• Call the POST Fido Sign Options Endpoint
• Expect 204
• Call the POST Consent Authorise Endpoint
• Expect 204
• Call POST Pix Payment Endpoint
• Expect 201 - Validate Response
• Poll GET Payments Endpoint while status is RCVD, ACCP or ACPD
• Call Get Pix Payment {ConsentId}  Endpoint
• Expect 201 - Validate response and check all payments status is SCHD

### enrollments_api_excessive-transactionLimit_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure payment cannot be executed if the amount is over the expected transactionLimit
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit sent
• Call POST consent with the amount as transactionLimit+1
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Call POST consent authorise, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as false, and sending the userHandle field as an empty string
• Expect 204
• Call POST Pix Payment Endpoint
• Expect 201 or 422 VALOR_ACIMA_LIMITE - Validate response

If response is 201:
• Poll GET Payments Endpoint while status is RCVD, ACCP or ACPD
• Call Get Pix Payment Endpoint
• Expect 201 - Validate response and check payment status is RJCT and rejectionReason is VALOR_ACIMA_LIMITE

### enrollments_api_invalid-status-sign-options_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure that the fido-sign-options cannot be requested if enrollment status is AWAITING_ENROLLMENT
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created Expect 422 STATUS_VINCULO_INVALIDO - Validate error message

### enrollments_api_multiple-consents-core_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure multiple consents payment reaches an accepted state when a payment without redirect is executed. This test will use the CPF/CNPJ on the config for "Payment consent - XXX - Multiple Consents Test", or Skipped if the field is not filled
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call POST consent authorize with valid payload, signing the challenge with the compliant private key
• Expects 204
• Call GET Consent
• Expects 200 - Validate if status is "PARTIALLY_ACCEPTED"
• Poll the GET consents endpoint while status is "PARTIALLY_ACCEPTED"
• Call the GET consents endpoint
• Expect 200 - Validate Response and ensure status is "AUTHORISED"
• Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
• Expects 201 - Validate Response
• Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
• Expects Accepted state (ACSC) - Validate Response

### enrollments_api_payments-core_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure payment reaches an accepted state when a payment without redirect is executed. This test will also require that a indefinite term consent is set at the user redirection
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is not sent back
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as false and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
• Expects 204
• Call GET Consent
• Expects 200 - Validate if status is "AUTHORISED"
• Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
• Expects 201 - Validate Response
• Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
• Expects Accepted state (ACSC) - Validate Response

### enrollments_api_payments-keys-swap_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure a consent is not authorized if the message is signed with a different private key
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1) ensuring the extensions are validated when sent by the server
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge, ensuring the extensions are validated when sent by the Server
• Call POST consent authorise with valid payload, signing the challenge with a private key not related to the public key registered during the enrollment process
• Expects 422 RISCO - Validate error response
• Call GET Consent Endpoint
• Expects 200 - Validate if status is REJECTED, and rejectionReason is NAO_INFORMADO
• Call POST consent authorise with valid payload, signing the challenge with the matching compliant private key
• Expects 422 STATUS_CONSENTIMENTO_INVALIDO - Validate error response
• Call GET Consent Endpoint
• Expects 200 - Validate if status is REJECTED, and rejectionReason is NAO_INFORMADO

### enrollments_api_payments-pre-account-holder-validation_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure payment without redirect cannot be executed if Enrollment status is "AWAITING_ACCOUNT_HOLDER_VALIDATION".
• Call the POST Enrollments Endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Call POST consents with valid payload, sending the correct EnrollmentID
• Expects 201 - Validate response
• Call POST Consents Authorize With Mocked Payload on the FidoAssertion using the client_credentials token
• Expects 401 or 403
• Call the GET consents endpoint
• Expects 200 - Validate if status is AWAITING_AUTHORISATION

### enrollments_api_payments-pre-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure payment without redirect cannot be executed if Enrollment status is "AWAITING_ENROLLMENT".
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST /fido-sign-options endpoint with the consentId created previously
• Expect a 422 response - STATUS_VINCULO_INVALIDO and validate the error response
• Wait 5 minutes
• Call GET Consent
• Expect a 200 response - Validate if the status is REJECTED and if rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO

### enrollments_api_payments-unmatching-fields_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure Error when fields for the Fido Flow are not sent at the POST PIX Payments Endpoints
• GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AUTHORISED"

1. Ensure payment is failed when an unmatching authorisationFlow field is sent
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Call POST consent authorize with valid payload, signing the challenge with the compliant private key
• Expects 201 - Validate response
• Call GET Consent
• Expects 200 - Validate if status is "AUTHORISED"
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and consentId with the corresponding ConsentID
• Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
If response is 201:
• Call the GET Payments Endpoint
• Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

2. Ensure payment is failed when a consentID is not sent at the POST Pix Payments Endpoint
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created
• Expect 201 - Validate response and extract challenge
• Call POST consent authorize with valid payload, signing the challenge with the compliant private key
• Expects 201 - Validate response
• Call GET Consent
• Expects 200 - Validate if status is "AUTHORISED"
• Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
• Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the consentId field
• Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
If response is 201:
• Call the GET Payments Endpoint
• Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

### enrollments_api_revoked-enrollment_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-2

**Summary:**

Ensure that enrollment can be successfully revoked after creating, and a payment cannot be executed afterward:
• GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response and extract the challenge
• Create the FIDO Credentials and create the attestationObject
• Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the ClientDataJson.origin
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AUTHORISED"
• Call the PATCH enrollments endpoint
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "REVOKED", cancelledFrom is INICIADORA and revocationReason is REVOGADO_MANUALMENTE
• Call POST consent with valid payload
• Expects 201 - Validate response
• Call the POST sign-options endpoint with the consentID created Expect 422 - STATUS_VINCULO_INVALIDO - Validate Error response

### enrollments_api_webhook_event-type_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-2

**Summary:**

Ensure that when the account holder edits transactionLimit, dailyLimit or expirationDateTime on an AUTHORISED enrollment, a webhook is triggered to the ITP containing eventType DATA_CHANGED. This Test module will fetch the information required for the test based on the Auth Server ID from the Test Plan Configuration.
For this test the institution will need to register on it's software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>
• Obtain a SSA from the Directory
• Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
• Ensure the field software_origin_uris is present in the SSA and extract the first uri from the array
• Fetch endpoints based on the Auth Server ID from the Test Plan Configuration
• Call the Registration Endpoint, also sending the field "webhook_uris":["https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>"]
• Expect 201 - Validate Response
• Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
• Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response and extract the challenge
• Create the FIDO Credentials and create the attestationObject
• Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the ClientDataJson.origin
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AUTHORISED"
• At this point, the value of the any of the fields transactionLimit, dailyLimit or expirationDateTime must be modified within the account holder's system ("detentora"), and after that, the following notification must be sent.
• Expect an incoming webhook message for enrollments up to 10 minutes, which must be mtls protected
• Return 202 - Validate Response and ensure eventType as DATA_CHANGED, ensure x-webhook-interaction-id has value, ensure header x-authorization-server-id is present, and with the same value as defined at the test plan configuration, and ensure timestamp is within test time window
• Call the GET /enrollments/{enrollmentId} endpoint
• Expect 200 - Validate Response and ensure any of the fields transactionLimit, dailyLimit or expirationDateTime are different from the value sent on previous steps

### enrollments_api_webhook-rejected_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-2

**Summary:**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when an enrollment is rejected.
For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>
• Obtain a SSA from the Directory
• Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
• Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
• Expect a 201 - Validate Response
• Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
• Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Call the PATCH enrollments endpoint
• Expect a 204 response
• Expect an incoming message for enrollments, which must be mtls protected - Wait 60 seconds for both messages to be returned
• Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is within now and the start of the test
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE

### enrollments_api_webhook-revoked_test-module_v2-2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.2.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-2

**Summary:**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a enrollment is revoked. 
For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>
• Obtain a SSA from the Directory
• Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration. Also, extract the value of software_client_name.
• Ensure the field software_origin_uris is present in the SSA and extract the first uri from the array
• Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
• Expect a 201 - Validate Response
• Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
• Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
• Call the POST enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
• Call the POST Risk Signals endpoint sending the appropriate signals
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
• Redirect the user to authorize the enrollment
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
• Call the POST fido-registration-options endpoint
• Expect a 201 response - Validate the response, extract the challenge, and ensure the value of data.rp.name matches the field software_client_name at the SSA.
• Create the FIDO Credentials and create the attestationObject
• Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the ClientDataJson.origin
• Expect a 204 response
• Call the GET enrollments endpoint
• Expect a 201 response - Validate the response and check if the status is "AUTHORISED"
• Call the PATCH enrollments endpoint
• Expect a 204 response
• Expect an incoming message for enrollments, which must be mtls protected - Wait 60 seconds for both messages to be returned
• Return a 202 - Validate the contents of the incoming message, ensure eventType as STATE_CHANGED, including the presence of the x-webhook-interaction-id header and that the timestamp value is within now and the start of the test
• Call the GET enrollments endpoint
• Expect a 200 response - Validate the response and check if the status is "REVOKED", cancelledFrom is INICIADORA and revocationReason is REVOGADO_MANUALMENTE
