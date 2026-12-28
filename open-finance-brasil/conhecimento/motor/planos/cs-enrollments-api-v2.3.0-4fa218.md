# CS-Enrollments-API-v2.3.0

Fonte: `wiki/uploads/7f19d728173eecd167b3e452cae9337a/CS-Enrollments-API-v2.3.0.xlsx`

## Catalog

| Phase 3 - Payment Initiation |  |  |  |  |  |  |

### enrollments_api_automatic-payments_alphanumeric_cnpj_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** enrollments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that after a successful device enrollment flow, the subscription payment and weekly recurring payments for automatic Pix can be authorized and executed successfully. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain SSA from directory, check software_origin_uris, extract first URI
  Execute full enrollment flow without optional risk signals; extract enrollment ID, store the refresh_token; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1), with permissions RECURRING_PAYMENTS_INITIATE
  Call GET enrollments - Expect 200, validate status is AUTHORISED
  Call POST recurring-consents with automatic Pix fields, referenceStartDate D+1, interval SEMANAL, fixed value 0.50 BRL, firstPayment 1 BRL at D+0 - Expect 201, status AWAITING_AUTHORISATION
  Call POST sign-options with recurringConsentId - Expect 201, extract challenge
  Call POST Token with refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST recurring-consent authorize with valid payload, signing challenge with compatible private key, without optional risk signals - Expect 204
  Call GET recurring-consents - Expect 200, status AUTHORISED, verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
  Call POST recurring-payments with firstPayment info - Expect 201, verify document/identification contains letters and numbers
  Poll GET recurring-payments while status is RCVD, ACCP or ACPD
  Call GET recurring-payments - Expect 200, status ACSC, verify document/identification contains letters and numbers
  Call POST recurring-payments for D+2, value 0.50 BRL - Expect 201
  Poll GET recurring-payments while status is RCVD, ACCP or ACPD
  Call GET recurring-payments - Expect 200, status SCHD, verify document/identification contains letters and numbers

**Summary (PT):**

Garanta que, após um fluxo de enrollment de dispositivo bem-sucedido, o pagamento da assinatura e os pagamentos recorrentes semanais de Pix automático possam ser autorizados e executados com sucesso. Deve usar CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha a SSA do diretório, verifique software_origin_uris, extraia a primeira URI
  Execute o fluxo completo de enrollment sem os risk signals opcionais; extraia o enrollment ID, armazene o refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1), com as permissions RECURRING_PAYMENTS_INITIATE
  Chame GET enrollments - Espere 200, valide que o status é AUTHORISED
  Chame POST recurring-consents com campos de Pix automático, referenceStartDate D+1, interval SEMANAL, valor fixo 0.50 BRL, firstPayment 1 BRL em D+0 - Espere 201, status AWAITING_AUTHORISATION
  Chame POST sign-options com o recurringConsentId - Espere 201, extraia o challenge
  Chame POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST recurring-consent authorize com payload válido, assinando o challenge com a chave privada compatível, sem os risk signals opcionais - Espere 204
  Chame GET recurring-consents - Espere 200, status AUTHORISED, verifique que businessEntity.document.identification e creditors.cpfCnpj contenham letras e números
  Chame POST recurring-payments com informações de firstPayment - Espere 201, verifique que document/identification contém letras e números
  Consulte GET recurring-payments enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments - Espere 200, status ACSC, verifique que document/identification contém letras e números
  Chame POST recurring-payments para D+2, valor 0.50 BRL - Espere 201
  Consulte GET recurring-payments enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments - Espere 200, status SCHD, verifique que document/identification contém letras e números

### enrollments_api_core-enrollment_alphanumeric_cnpj_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** enrollments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that the device enrollment can be executed successfully. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03).

  Obtain SSA from directory, check software_origin_uris field, extract first URI from array
  Call POST enrollments sending enrollmentName as "Vinculo JSR" - Expect 201, validate status is AWAITING_RISK_SIGNALS
  Call POST Risk Signals with appropriate signals - Expect 204
  Call GET enrollments - Expect 200, validate status is AWAITING_ACCOUNT_HOLDER_VALIDATION, verify businessEntity.document.identification contains letters and numbers
  Redirect user to authorize the enrollment
  Call GET enrollments - Expect 200, validate status is AWAITING_ENROLLMENT
  Call POST fido-registration-options - Expect 201, extract challenge
  Create FIDO credentials and attestationObject
  Call POST fido-registration sending attestationObject with origin from SSA in clientDataJSON.origin - Expect 204
  Call GET enrollments - Expect 200, validate status is AUTHORISED and enrollmentName is "Vinculo JSR"

**Summary (PT):**

Garanta que o enrollment do dispositivo possa ser executado com sucesso. Deve usar CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03).

  Obtenha a SSA do diretório, verifique o campo software_origin_uris, extraia a primeira URI do array
  Chame POST enrollments enviando enrollmentName como "Vinculo JSR" - Espere 201, valide que o status é AWAITING_RISK_SIGNALS
  Chame POST Risk Signals com os sinais apropriados - Espere 204
  Chame GET enrollments - Espere 200, valide que o status é AWAITING_ACCOUNT_HOLDER_VALIDATION, verifique que businessEntity.document.identification contém letras e números
  Redirecione o usuário para autorizar o enrollment
  Chame GET enrollments - Espere 200, valide que o status é AWAITING_ENROLLMENT
  Chame POST fido-registration-options - Espere 201, extraia o challenge
  Crie as credenciais FIDO e o attestationObject
  Chame POST fido-registration enviando o attestationObject com origin da SSA em clientDataJSON.origin - Espere 204
  Chame GET enrollments - Espere 200, valide que o status é AUTHORISED e que o enrollmentName é "Vinculo JSR"

### enrollments_api_payments-core_alphanumeric_cnpj_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** enrollments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that payment reaches an accepted state when a payment without redirect is executed. This test also requires an indefinite enrollment (no expirationDateTime) to be set at user redirect time. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain SSA from directory, check software_origin_uris, extract first URI
  Execute full enrollment flow sending extracted origin, without optional risk signals (isRootedDevice, screenBrightness, elapsedTimeSinceBoot); extract enrollment ID and store the refresh_token; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call GET enrollments - Expect 200, validate status is AUTHORISED, verify expirationDateTime was not returned
  Call POST consent with localInstrument as MANU and an explicit creditor account (no proxy, no debtor account), ensure businessEntity.document.identification and creditor.cpfCnpj contain letters and numbers - Expect 201
  Call POST sign-options with consentId - Expect 201, extract challenge
  Call POST Token with refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing challenge with compatible private key, sending x-bcb-nfc header as false, without optional risk signals - Expect 204
  Call GET Consent - Expect 200, validate status is AUTHORISED
  Call POST Payments using access token with nrp-consents, authorisationFlow as FIDO_FLOW and matching consentId - Expect 201
  Poll GET Payments while status is RCVD, ACCP or ACPD
  Expected state: Accepted (ACSC) - Validate response

**Summary (PT):**

Garanta que o pagamento alcance um estado aceito quando um pagamento sem redirecionamento for executado. Este teste também requer que um enrollment indefinido (sem expirationDateTime) seja definido no momento do redirecionamento do usuário. Deve usar CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha a SSA do diretório, verifique software_origin_uris, extraia a primeira URI
  Execute o fluxo completo de enrollment enviando a origin extraída, sem os risk signals opcionais (isRootedDevice, screenBrightness, elapsedTimeSinceBoot); extraia o enrollment ID e armazene o refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame GET enrollments - Espere 200, valide que o status é AUTHORISED, verifique que expirationDateTime não foi retornado
  Chame POST consent com localInstrument como MANU e uma conta de recebedor explícita (sem proxy, sem conta de pagador), garanta que businessEntity.document.identification e creditor.cpfCnpj contenham letras e números - Espere 201
  Chame POST sign-options com o consentId - Espere 201, extraia o challenge
  Chame POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível, enviando o header x-bcb-nfc como false, sem risk signals opcionais - Espere 204
  Chame GET Consent - Espere 200, valide que o status é AUTHORISED
  Chame POST Payments usando o access token com nrp-consents, authorisationFlow como FIDO_FLOW e consentId correspondente - Espere 201
  Consulte GET Payments enquanto o status for RCVD, ACCP ou ACPD
  Estado esperado: Accepted (ACSC) - Valide a resposta

### enrollments_api_automatic_payments-unmatching-fields_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure Error when fields for the Fido Flow are not sent at the POST PIX Recurring Payments Endpoints

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  1. 1. Ensure recurring payment is failed when an unmatching authorisationFlow field is sent
  Call POST recurring consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET recurring consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Calls the POST Recurring Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and recurringConsentId with the corresponding recurringConsentId
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
    If response is 201:
  Call the GET recurring payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
  2. 2. Ensure recurring payment is failed when a recurringConsentId is not sent at the POST Pix Recurring Payments Endpoint
  Call POST recurring consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET recurring consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Calls the POST recurring payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the recurringConsentId field
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
    If response is 201:
  Call the GET Payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

**Summary (PT):**

Garanta o erro quando os campos do fluxo Fido não são enviados nos endpoints POST PIX Recurring Payments

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  1. 1. Garanta que o pagamento recorrente falha quando um campo authorisationFlow incompatível é enviado
  Chame POST recurring consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST recurring consent authorize com payload válido, assinando o challenge com a chave privada compatível
  Espere 204 - Valide a resposta
  Chame GET recurring consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST Recurring Payments, usando o access token com os nrp-consents, authorisationFlow como HYBRID_FLOW e recurringConsentId com o recurringConsentId correspondente
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
    Se a resposta for 201:
  Chame o endpoint GET recurring payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO
  2. 2. Garanta que o pagamento recorrente falha quando um recurringConsentId não é enviado no endpoint POST Pix Recurring Payments
  Chame POST recurring consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST recurring consent authorize com payload válido, assinando o challenge com a chave privada compatível
  Espere 204 - Valide a resposta
  Chame GET recurring consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST recurring payments, usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW e sem enviar o campo recurringConsentId
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
    Se a resposta for 201:
  Chame o endpoint GET Payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO

### enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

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
  Poll the GET /pix/recurring-payments/{recurringPaymentId} Endpoint for up to 40 seconds
  Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"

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
  Consulte o endpoint GET /pix/recurring-payments/{recurringPaymentId} por até 40 segundos
  Espere 200 com status RJCT, e rejectionReason como "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"

### enrollments_api_automatic-payment_sign-options-invalid-permission_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that fido-sign-options blocks when the enrollment lacks RECURRING_PAYMENTS_INITIATE for Automatic Pix:

  Call the POST /enrollments endpoint sending enrollmentName as "Vínculo sem permissão Recurring" permissions as ["PAYMENTS_INITIATE"]
  Expect a 201 response - Validate response: status as "AWAITING_RISK_SIGNALS" - Extract enrollmentId as enrollment_id
  Call the POST /enrollments/{enrollment_id}/risk-signals endpoint sending deviceSignals as validPayload
  Expect a 204 response
  Complete user authorisation flow (per your suite) to reach AUTHORISED
  Call the POST /recurring-consents endpoint sending automatic in the recurringConfiguration, referenceStartDate as D+1, interval as "SEMANAL"
  Expect a 201 - valid response and Extract recurringConsentId
  Call the POST /enrollments/{enrollment_id}/fido-sign-options endpoint with the recurringConsentId extracted above
  Expect a 422 - Validate response and ensure errors.code equal "PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO"

**Summary (PT):**

Garanta que fido-sign-options bloqueia quando o enrollment não tem RECURRING_PAYMENTS_INITIATE para o Pix Automático:

  Chame o endpoint POST /enrollments enviando enrollmentName como "Vínculo sem permissão Recurring" e permissões como ["PAYMENTS_INITIATE"]
  Espere uma resposta 201 - Valide a resposta: status como "AWAITING_RISK_SIGNALS" - Extraia o enrollmentId como enrollment_id
  Chame o endpoint POST /enrollments/{enrollment_id}/risk-signals enviando deviceSignals como validPayload
  Espere uma resposta 204
  Conclua o fluxo de autorização do usuário (conforme sua suíte) para chegar a AUTHORISED
  Chame o endpoint POST /recurring-consents enviando automatic na recurringConfiguration, referenceStartDate como D+1, interval como "SEMANAL"
  Espere um 201 - resposta válida e extraia o recurringConsentId
  Chame o endpoint POST /enrollments/{enrollment_id}/fido-sign-options com o recurringConsentId extraído acima
  Espere um 422 - Valide a resposta e garanta que errors.code é igual a "PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO"

### enrollments_api_automatic-payments_enrollment-limits_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET /enrollments/{enrollment_id} endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
  Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0
  Expects a 201 response
  Call the POST /sign-options
  Expect a 201 response
  Call the POST /recurring-consents/authorise
  Expect a 204 response
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
  Expect a 201 response - Validate response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate response: status as "ACSC"
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
  Expect a 201 response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate status as "SCHD"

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
  Chame o endpoint POST /recurring-payments enviando payment.amount como transactionLimit do enrollment + 1.00 BRL, date como D+2
  Espere uma resposta 201
  Consulte o endpoint GET /recurring-payments/{recurringPaymentId} enquanto o status for "RCVD", "ACCP" ou "ACPD"
  Chame o endpoint GET /recurring-payments/{recurringPaymentId}
  Espere uma resposta 200 - Valide o status como "SCHD"

### enrollments_api_debit-account-mismatch_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that an automatic Pix consent is rejected with error code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO when the debtor account provided in the consent differs from the one linked in the authorized enrollment.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST recurring-consents with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0, and providing a debtorAccount.number+1.
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the POST recurring-consents authorise endpoint with the enrollmentId linked, valid riskSignals, and FIDO assertion
  Expect 422 - Validate the business error returned with code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is REJECTED and the rejection.reason.code is CONTA_NAO_PERMITE_PAGAMENTO

**Summary (PT):**

Garanta que um consentimento de Pix automático é rejeitado com o código de erro CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO quando a conta de débito fornecida no consentimento difere daquela vinculada no enrollment autorizado.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um valor fixo de 0.50 BRL, e enviando a informação de firstPayment com amount como 1 BRL, date como D+0, e fornecendo um debtorAccount.number+1.
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint POST recurring-consents authorise com o enrollmentId vinculado, riskSignals válidos, e asserção FIDO
  Espere 422 - Valide o erro de negócio retornado com o código CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status é REJECTED e que o rejection.reason.code é CONTA_NAO_PERMITE_PAGAMENTO

### enrollments_api_recurring-initiate_unhappy-missing-permission_sign-options-422_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that recurring consent can't be authorised when origin can't be verified

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST recurring consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call POST recurring consent authorise with a FIDO assertion built from the sign-options response, changing only the response.clientDataJSON.origin field to "INVALID_ORIGIN"
  Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response

**Summary (PT):**

Garanta que o consentimento recorrente não pode ser autorizado quando a origem não pode ser verificada

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame POST recurring consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame POST recurring consent authorise com uma asserção FIDO construída a partir da resposta de sign-options, alterando apenas o campo response.clientDataJSON.origin para "INVALID_ORIGIN"
  Espere 422 - ORIGEM_FIDO_INVALIDA - Valide a resposta de erro

### enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized, executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Expect 204
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD

**Summary (PT):**

Garanta que, após um fluxo de enrollment de dispositivo bem-sucedido, o pagamento de adesão e os pagamentos semanais recorrentes de Pix automático possam ser autorizados e executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extraia o ID do enrollment, e armazene o refresh_token gerado garantindo que ele tenha os scopes nrp-consents, recurring-payments e as permissões como ["RECURRING_PAYMENTS_INITIATE"]
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST recurring-consent authorize com payload válido, assinando o challenge com a chave privada compatível e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Espere 204
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD

### enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite

**Test Plan:** no-redirect-automatic-payments_api_test-plan_v2-3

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
  Expects 200 - Validate if status is "REJECTED" and rejection.reason.code FLUXO_NAO_SUPORTADO_PRODUTO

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
  Espere 200 - Valide se o status é "REJECTED" e rejection.reason.code FLUXO_NAO_SUPORTADO_PRODUTO

### enrollments_api_core-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can be successfully executed:

  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED" and the enrollmentName as "Vinculo JSR"

**Summary (PT):**

Garanta que o enrollment possa ser executado com sucesso:

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR"
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED" e o enrollmentName é "Vinculo JSR"

### enrollments_api_custom-high-transaction-limit_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure a user-defined transactionLimit above 500.00 is accepted and returned correctly. This module uses isolated conditions so that only the validated limit is greater than 500.00, with no relation to payment attempts in Sandbox and Production:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment, setting a custom transactionLimit greater than 500.00
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT", and extract the transactionLimit set by the user, ensuring it is above the default 500 BRL ceiling
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint, sending the compliant attestationObject
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and verify that transactionLimit equals the value set by the user at authorization

**Summary (PT):**

Garanta que um transactionLimit definido pelo usuário acima de 500.00 é aceito e retornado corretamente. Este módulo usa condições isoladas para que apenas o limite validado seja maior que 500.00, sem relação com tentativas de pagamento em Sandbox e Produção:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment, definindo um transactionLimit personalizado maior que 500.00
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT", e extraia o transactionLimit definido pelo usuário, garantindo que está acima do teto padrão de 500 BRL
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration, enviando o attestationObject em conformidade
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e verifique que transactionLimit é igual ao valor definido pelo usuário na autorização

### enrollments_api_embedded-cross-origin-flow_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure an enrollment completes successfully in a cross-origin (iframe) scenario, where the FIDO registration carries clientDataJSON.crossOrigin true and a registered topOrigin:

  GET a SSA from the directory and ensure software_origin_uris contains, as its first entry, the origin sent as clientDataJSON.origin, and also the configured topOrigin
  Validate that the configured topOrigin is present in software_origin_uris and differs from origin
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO Credentials and create the attestationObject, with clientDataJSON.crossOrigin true, clientDataJSON.origin set to the first software_origin_uris entry and clientDataJSON.topOrigin set to the configured topOrigin
  Call the POST fido-registration endpoint, sending the compliant attestationObject
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED" and the enrollmentName as "Vinculo JSR"

**Summary (PT):**

Garanta que um enrollment se completa com sucesso em um cenário cross-origin (iframe), onde o registro FIDO leva clientDataJSON.crossOrigin true e um topOrigin registrado:

  Obtenha uma SSA do diretório e garanta que software_origin_uris contém, como primeira entrada, a origin enviada como clientDataJSON.origin, e também o topOrigin configurado
  Valide que o topOrigin configurado está presente em software_origin_uris e é diferente de origin
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR"
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as credenciais FIDO e o attestationObject, com clientDataJSON.crossOrigin true, clientDataJSON.origin apontando para a primeira entrada de software_origin_uris e clientDataJSON.topOrigin apontando para o topOrigin configurado
  Chame o endpoint POST fido-registration, enviando o attestationObject em conformidade
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED" e o enrollmentName é "Vinculo JSR"

### enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure credentials created from an ITP-allowed domain are usable only while the ITP still allows that origin.

This test requires the tester to configure the topOrigin, and the registration_client_uri and registration_access_token of the pre-registered client, in the plan config form. The origin sent as clientDataJSON.origin is derived from the first software_origin_uris entry of the SSA and is not configured. Both origin, the first entry, and the configured topOrigin must be present in software_origin_uris when the credential is created.

  Obtain an SSA from the Directory ensuring software_origin_uris contains, as its first entry, the origin sent as clientDataJSON.origin, and also the configured topOrigin
  Validate that the configured topOrigin is present in software_origin_uris and differs from origin, the first entry. If not, fail with a clear message
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint, sending a compatible attestationObject with clientDataJSON.crossOrigin = true, clientDataJSON.origin set to the first software_origin_uris entry and clientDataJSON.topOrigin set to the configured topOrigin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Pause the flow for 5 minutes for a manual action: the tester must remove the configured topOrigin value from the software statement in the Directory. The pause message names the exact topOrigin to remove. The test then runs a DCM so the updated software_origin_uris is applied
  After the DCM, re-read the SSA and validate that the configured topOrigin is no longer present in software_origin_uris. If it is still present, fail with a clear message that the configured topOrigin was not removed during the pause
  Call the POST consents endpoint (payments consent) with a valid payload
  Expect a 201 response - Validate the response
  Call the FIDO sign-options endpoint for the created consentId
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST Token endpoint with the refresh_token grant. If a scope is returned it must contain nrp-consents; an omitted scope is accepted as unchanged
  Call the consent authorise endpoint with a valid payload, signing the challenge with the compatible private key, sending the header x-bcb-nfc as false and omitting the optional risk signals isRootedDevice, screenBrightness and elapsedTimeSinceBoot
  Expect a 422 response with error ORIGEM_FIDO_INVALIDA

**Summary (PT):**

Garanta que credenciais criadas a partir de um domínio permitido pelo ITP só são utilizáveis enquanto o ITP ainda permitir aquela origin.

Este teste requer que o testador configure o topOrigin, e o registration_client_uri e o registration_access_token do cliente pré-registrado, no formulário de configuração do plano. A origin enviada como clientDataJSON.origin vem da primeira entrada de software_origin_uris da SSA e não é configurada. Tanto a origin, a primeira entrada, quanto o topOrigin configurado devem estar presentes em software_origin_uris quando a credencial é criada.

  Obtenha uma SSA do diretório garantindo que software_origin_uris contém, como primeira entrada, a origin enviada como clientDataJSON.origin, e também o topOrigin configurado
  Valide que o topOrigin configurado está presente em software_origin_uris e é diferente de origin, a primeira entrada. Se não estiver, falhe com uma mensagem clara
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR"
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration, enviando um attestationObject compatível com clientDataJSON.crossOrigin = true, clientDataJSON.origin apontando para a primeira entrada de software_origin_uris e clientDataJSON.topOrigin apontando para o topOrigin configurado
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Pause o fluxo por 5 minutos para uma ação manual: o testador deve remover o valor de topOrigin configurado do software statement no diretório. A mensagem da pausa nomeia o topOrigin exato a remover. O teste então roda um DCM para que o software_origin_uris atualizado passe a valer
  Depois do DCM, releia a SSA e valide que o topOrigin configurado não está mais presente em software_origin_uris. Se ainda estiver, falhe com uma mensagem clara de que o topOrigin configurado não foi removido durante a pausa
  Chame o endpoint POST consents (consentimento de pagamento) com um payload válido
  Espere uma resposta 201 - Valide a resposta
  Chame o endpoint FIDO sign-options para o consentId criado
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token. Se um scope for retornado ele deve conter nrp-consents; um scope omitido é aceito como inalterado
  Chame o endpoint de autorização do consentimento com um payload válido, assinando o challenge com a chave privada compatível, enviando o header x-bcb-nfc como false e omitindo os risk signals opcionais isRootedDevice, screenBrightness e elapsedTimeSinceBoot
  Espere uma resposta 422 com o erro ORIGEM_FIDO_INVALIDA

### enrollments_api_embedded-untrusted-top-origin-rejection_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure the enrollment is rejected when the hosting site (topOrigin) is not trusted:

  GET a SSA from the directory where the first software_origin_uris entry, sent as clientDataJSON.origin, is registered
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO credentials and the attestationObject, with clientDataJSON.crossOrigin = true, clientDataJSON.origin set to the first software_origin_uris entry and clientDataJSON.topOrigin set to a fixed non-registered origin generated by the suite - this module does not read the topOrigin config field
  Call the POST fido-registration endpoint
  Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

**Summary (PT):**

Garanta que o enrollment é recusado quando o site hospedeiro (topOrigin) não é confiável:

  Obtenha uma SSA do diretório onde a primeira entrada de software_origin_uris, enviada como clientDataJSON.origin, está registrada
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR"
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as credenciais FIDO e o attestationObject, com clientDataJSON.crossOrigin = true, clientDataJSON.origin apontando para a primeira entrada de software_origin_uris e clientDataJSON.topOrigin apontando para uma origin fixa não registrada gerada pela suite - este módulo não lê o campo de configuração topOrigin
  Chame o endpoint POST fido-registration
  Espere 422 - ORIGEM_FIDO_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO

### enrollments_api_expired-postauthorisation-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment is expired in 5 minutes when status is AWAITING_ENROLLMENT

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Set the conformance Suite to sleep for 5 minutes
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_ENROLLMENT

**Summary (PT):**

Garanta que o enrollment expire em 5 minutos quando o status é AWAITING_ENROLLMENT

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Configure a Conformance Suite para aguardar por 5 minutos
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é DETENTORA, e rejectionReason é REJEITADO_TEMPO_EXPIRADO_ENROLLMENT

### enrollments_api_expired-preauthorisation-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment is expired in 15 minutes when status is set as AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Set the conformance Suite to sleep for 15 minutes
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION

**Summary (PT):**

Garanta que o enrollment expire em 15 minutos quando o status estiver definido como AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Coloque a Conformance Suite para aguardar por 15 minutos
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é DETENTORA, e rejectionReason é REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION

### enrollments_api_expired-prerisksignal-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment is expired in 5 minutes when status is set as AWAITING_RISK_SIGNALS:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Set the conformance Suite to sleep for 5 minutes
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS

**Summary (PT):**

Garanta que o enrollment expire em 5 minutos quando o status estiver definido como AWAITING_RISK_SIGNALS:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Configure a Conformance Suite para aguardar por 5 minutos
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é DETENTORA, e rejectionReason é REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS

### enrollments_api_invalid-challenge_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when an invalid challenge is sent:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response
  Create a key pair fido compliant
  Call the POST fido-registration endpoint, sending the response.clientDataJSON.challenge field as a random string
  Expect 422 - CHALLENGE_INVALIDO - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando um challenge inválido for enviado:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta
  Crie um par de chaves em conformidade com FIDO
  Chame o endpoint POST fido-registration, enviando o campo response.clientDataJSON.challenge como uma string aleatória
  Espere 422 - CHALLENGE_INVALIDO - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO

### enrollments_api_invalid-origin_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when origin can't be verified:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create a key pair fido compliant
  Call the POST fido-registration endpoint, sending the response.clientDataJSON.origin field as "INVALID_ORIGIN"
  Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando a origin não puder ser verificada:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie um par de chaves em conformidade com FIDO
  Chame o endpoint POST fido-registration, enviando o campo response.clientDataJSON.origin como "INVALID_ORIGIN"
  Espere 422 - ORIGEM_FIDO_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO

### enrollments_api_invalid-parameters_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can't be requested if request parameters are sent wrongly

  Call the POST enrollments endpoint, don't send an x-fapi-interaction-id on the header
  Expect a 400 response
  Call the POST enrollments endpoint, sign the message with an incorrect private key
  Expect a 400 response
  Call the POST enrollments endpoint without sending the issuer field, but with accountType as CACC
  Expect a 422 response - Validate Code PARAMETRO_NAO_INFORMADO
  Call the POST enrollments endpoint without sending the debtorAccount.accountType field
  Expect a 422 response - With Code PARAMETRO_NAO_INFORMADO
  Call the POST enrollments endpoint and send an invalid permission value
  Expect a 422 response - With Code PERMISSOES_INVALIDAS
  Call the POST enrollments endpoint sending the debtorAccount.accountType field as SLRY
  Expect a 422 response - With Code PARAMETRO_INVALIDO

**Summary (PT):**

Garanta que o enrollment não possa ser solicitado se os parâmetros da requisição forem enviados incorretamente

  Chame o endpoint POST enrollments, não envie um x-fapi-interaction-id no header
  Espere uma resposta 400
  Chame o endpoint POST enrollments, assine a mensagem com uma chave privada incorreta
  Espere uma resposta 400
  Chame o endpoint POST enrollments sem enviar o campo issuer, mas com accountType como CACC
  Espere uma resposta 422 - Valide o código PARAMETRO_NAO_INFORMADO
  Chame o endpoint POST enrollments sem enviar o campo debtorAccount.accountType
  Espere uma resposta 422 - Com o código PARAMETRO_NAO_INFORMADO
  Chame o endpoint POST enrollments e envie um valor de permission inválido
  Espere uma resposta 422 - Com o código PERMISSOES_INVALIDAS
  Chame o endpoint POST enrollments enviando o campo debtorAccount.accountType como SLRY
  Espere uma resposta 422 - Com o código PARAMETRO_INVALIDO

### enrollments_api_invalid-public-key_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when an Invalid Public key is sent:

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint, sending the attestationObject with the credentialPublicKey as "INVALID_PUBLIC_KEY"
  Expect 422 - PUBLIC_KEY_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando uma chave pública inválida for enviada:

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration, enviando o attestationObject com o credentialPublicKey como "INVALID_PUBLIC_KEY"
  Espere 422 - PUBLIC_KEY_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED

### enrollments_api_invalid-rpid_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment cannot be created if rp_id is invalid:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint with the rp field as "www.fakedomain.com"
  Expect 422 - RP_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO

**Summary (PT):**

Garanta que o enrollment não possa ser criado se o rp_id for inválido:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options com o campo rp como "www.fakedomain.com"
  Espere 422 - RP_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO

### enrollments_api_invalid-status-options_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment-options cannot be created if enrollment status is AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call the POST fido-registration-options endpoint with client_credentials token
  Expect 401 - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION

**Summary (PT):**

Garanta que enrollment-options não possam ser criados se o status do enrollment for AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint POST fido-registration-options com token client_credentials
  Espere 401 - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION

### enrollments_api_max-challenges_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that the API returns a 422 MAXIMO_CHALLENGES_ATINGIDO error when multiple calls to POST /enrollments/{enrollmentId}/fido-registration-options are made with different idempotency keys for the same enrollmentId

  Call the POST enrollments endpoint
  Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_ENROLLMENT
  Call the POST fido-registration-options endpoint
  Expect 201 - Validate Response
  Call the POST fido-registration-options endpoint with the same idempotency key
  Expect 201 - Validate Response and ensure challenge has the same value as the previous request
  Call the POST fido-registration-options endpoint with a different idempotency key
  Expect 422 - Validate Response and ensure errors code as MAXIMO_CHALLENGES_ATINGIDO
  Call the GET enrollments endpoint
  Expect 200 - Validate Response and ensure status as REJECTED

**Summary (PT):**

Garanta que a API retorna um erro 422 MAXIMO_CHALLENGES_ATINGIDO quando múltiplas chamadas ao POST /enrollments/{enrollmentId}/fido-registration-options são feitas com diferentes chaves de idempotência para o mesmo enrollmentId

  Chame o endpoint POST enrollments
  Espere 201 - Valide a resposta e garanta o status como AWAITING_RISK_SIGNALS
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere 200 - Valide a resposta e garanta o status como AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere 200 - Valide a resposta e garanta o status como AWAITING_ENROLLMENT
  Chame o endpoint POST fido-registration-options
  Espere 201 - Valide a resposta
  Chame o endpoint POST fido-registration-options com a mesma chave de idempotência
  Espere 201 - Valide a resposta e garanta que o challenge tem o mesmo valor da requisição anterior
  Chame o endpoint POST fido-registration-options com uma chave de idempotência diferente
  Espere 422 - Valide a resposta e garanta o código de errors como MAXIMO_CHALLENGES_ATINGIDO
  Chame o endpoint GET enrollments
  Espere 200 - Valide a resposta e garanta o status como REJECTED

### enrollments_api_missing-required-risk-signals_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollments are rejected when a mandatory risk signal is not sent.

  Call the POST enrollments endpoint sending the enrollmentName as "Falha Risk Signals"
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending riskSignals without deviceId field
  Expect a 422 response - PARAMETRO_NAO_INFORMADO
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, and cancelledFrom as DETENTORA

**Summary (PT):**

Garanta que os enrollments são rejeitados quando um sinal de risco obrigatório não é enviado.

  Chame o endpoint POST enrollments enviando o enrollmentName como "Falha Risk Signals"
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando riskSignals sem o campo deviceId
  Espere uma resposta 422 - PARAMETRO_NAO_INFORMADO
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, e cancelledFrom como DETENTORA

### enrollments_api_optional-limit-absence_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure transactionLimit is absent when the user sets no custom limit:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment at the detentora without setting a transactional limit
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint, sending the compliant attestationObject
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and verify that transactionLimit is not returned by the detentora in the response

**Summary (PT):**

Garanta que transactionLimit está ausente quando o usuário não define um limite personalizado:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment na detentora sem definir um limite transacional
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration, enviando o attestationObject em conformidade
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e verifique que transactionLimit não é retornado pela detentora na resposta

### enrollments_api_rejected-holder-mismatch_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment is rejected when account holder information sent during redirection diverges from the one registered at the ASPSP, returning the rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE.

On this test, during redirection, it is expected that the user logs in with credentials for the account holder different from the one informed in the configuration

  Call the POST enrollments endpoint
  Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment, the user must use a different document than from the one informed in the configuration - Expect Failure
  Call the GET enrollments endpoint
  Expect 200 - Validate Response and ensure status as REJECTED, and ensure cancelledFrom as DETENTORA, and ensure rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE

**Summary (PT):**

Garanta que o enrollment é rejeitado quando as informações do titular da conta enviadas durante o redirecionamento divergem das registradas no ASPSP, retornando o rejectionReason como REJEITADO_TITULARIDADE_DIVERGENTE.

Neste teste, durante o redirecionamento, o usuário deve fazer login com credenciais do titular da conta diferente daquele informado na configuração

  Chame o endpoint POST enrollments
  Espere 201 - Valide a resposta e garanta o status como AWAITING_RISK_SIGNALS
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment, o usuário deve usar um documento diferente daquele informado na configuração - Espere Falha
  Chame o endpoint GET enrollments
  Espere 200 - Valide a resposta e garanta o status como REJECTED, e garanta cancelledFrom como DETENTORA, e garanta o rejectionReason como REJEITADO_TITULARIDADE_DIVERGENTE

### enrollments_api_rejected-postauthorisation-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can be successfully rejected when status is AWAITING_ENROLLMENT:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the PATCH enrollments endpoint
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE
  Call the POST fido-registration-options endpoint
  Expect a 422 STATUS_VINCULO_INVALIDO or 401 - Validate error message

**Summary (PT):**

Garanta que o enrollment possa ser rejeitado com sucesso quando o status é AWAITING_ENROLLMENT:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint PATCH enrollments
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é INICIADORA e rejectionReason é REJEITADO_MANUALMENTE
  Chame o endpoint POST fido-registration-options
  Espere um 422 STATUS_VINCULO_INVALIDO ou 401 - Valide a mensagem de erro

### enrollments_api_rejected-preauthorisation-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can be successfully rejected when status is AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call the PATCH enrollments endpoint
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE
  Call the POST fido-registration-options endpoint using client_credentials token
  Expect a 401 - Validate error response

**Summary (PT):**

Garanta que o enrollment possa ser rejeitado com sucesso quando o status é AWAITING_ACCOUNT_HOLDER_VALIDATION:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PATCH enrollments
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é INICIADORA e rejectionReason é REJEITADO_MANUALMENTE
  Chame o endpoint POST fido-registration-options usando token client_credentials
  Espere um 401 - Valide a resposta de erro

### enrollments_api_risk-signals_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):**

Ensure an enrollment request and further consent authorization can happen when all risk signals are sent. This test will require an expirationDateTime to be limited.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1). At the risk-signals request, send all the risk signals in the payload.
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is sent back.
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, sending the x-bcb-nfc header as false, and sending all the risk signals, as sent at the POST risk signal request
  Expects 204 or 422 RISCO - Validate Response

**Summary (PT):**

Garanta que uma requisição de enrollment e a posterior autorização de consentimento possam acontecer quando todos os risk signals são enviados. Este teste exigirá que um expirationDateTime seja limitado.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1). Na requisição de risk-signals, envie todos os risk signals no payload.
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que o expirationDateTime seja enviado de volta.
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, enviando o header x-bcb-nfc como false, e enviando todos os risk signals, conforme enviados na requisição POST risk signal
  Espere 204 ou 422 RISCO - Valide a resposta

### enrollments_api_preflight_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Conformance Suite

**Test Plan:** enrollment_test-plan_v2-3

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### enrollments_api_excessive-dailyLimit_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure consequent payments cannot be executed if the amount is over the expected dailyLimits

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit and dailyLimit sent
  Execute full payments for today using no redirect flows with the transactionLimit sent, until the dailyLimit is exceed
  Expects Definitive state (ACSC) for each of these payments - Validate Response
  In the last flow, execute the below:
  Call the POST Payments Consents V5 Endpoint, with the amount as with the transactionLimit sent, with the payment.date for today
  Expect 201 - Validate Response
  Call the POST Fido Sign Options Endpoint
  Expect 204
  Call the POST Consent Authorise Endpoint
  Expect 204
  Call POST Pix Payment Endpoint
  Expect 201 or 422 VALOR_ACIMA_LIMITE - Validate response
  If response is 201:
  Poll GET Payments Endpoint while status is RCVD, ACCP or ACPD
  Call Get Pix Payment Endpoint
  Expect 200 - Validate response and check payment status is RJCT and rejectionReason is VALOR_ACIMA_LIMITE
  Call the GET Payments Consents Endpoint
  Expect 200 - Validate response and ensure status of the consent is CONSUMED

**Summary (PT):**

Garanta que pagamentos consecutivos não possam ser executados se o amount for acima dos dailyLimits esperados

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e extraia o transactionLimit e o dailyLimit enviados
  Execute pagamentos completos para hoje sem usar fluxos de redirecionamento com o transactionLimit enviado, até que o dailyLimit seja excedido
  Espere o estado definitivo (ACSC) para cada um desses pagamentos - Valide a resposta
  No último fluxo, execute o seguinte:
  Chame o endpoint POST Payments Consents V5, com o amount igual ao transactionLimit enviado, com o payment.date para hoje
  Espere 201 - Valide a resposta
  Chame o endpoint POST Fido Sign Options
  Espere 204
  Chame o endpoint POST Consent Authorise
  Espere 204
  Chame o endpoint POST Pix Payment
  Espere 201 ou 422 VALOR_ACIMA_LIMITE - Valide a resposta
  Se a resposta for 201:
  Consulte o endpoint GET Payments enquanto o status for RCVD, ACCP ou ACPD
  Chame o endpoint Get Pix Payment
  Espere 200 - Valide a resposta e verifique que o status do pagamento é RJCT e o rejectionReason é VALOR_ACIMA_LIMITE
  Chame o endpoint GET Payments Consents
  Espere 200 - Valide a resposta e garanta que o status do consentimento é CONSUMED

### enrollments_api_excessive-dailyLimit-schd_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure payments are scheduled even if the amount is over the expected dailyLimits

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit and dailyLimit sent
  Execute full payments for today using no redirect flows with the transactionLimit sent, until the daily Limit is exceed without sending the debtorAccount field at the POST Consents
  Expects Definitive state (ACSC) for each of these payments - Validate Response
  In the last flow, execute the below:
  Call the POST Payments Consents V5 Endpoint, with the amount as with the transactionLimit sent, with the payment.date 5 daily payments starting at D+1
  Expect 201 - Validate Response
  Call the POST Fido Sign Options Endpoint
  Expect 204
  Call the POST Consent Authorise Endpoint
  Expect 204
  Call POST Pix Payment Endpoint
  Expect 201 - Validate Response
  Poll GET Payments Endpoint for each PaymentID while status is RCVD, PDNG, ACCP or ACPD
  Call Get Pix Payment {ConsentId} Endpoint
  Expect 200 - Validate response and check all payments status is SCHD

**Summary (PT):**

Garanta que pagamentos sejam agendados mesmo se o amount for acima dos dailyLimits esperados

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e extraia o transactionLimit e o dailyLimit enviados
  Execute pagamentos completos para hoje sem usar fluxos de redirecionamento com o transactionLimit enviado, até que o daily Limit seja excedido sem enviar o campo debtorAccount no POST Consents
  Espere o estado definitivo (ACSC) para cada um desses pagamentos - Valide a resposta
  No último fluxo, execute o seguinte:
  Chame o endpoint POST Payments Consents V5, com o amount igual ao transactionLimit enviado, com o payment.date em 5 pagamentos diários a partir de D+1
  Espere 201 - Valide a resposta
  Chame o endpoint POST Fido Sign Options
  Espere 204
  Chame o endpoint POST Consent Authorise
  Espere 204
  Chame o endpoint POST Pix Payment
  Espere 201 - Valide a resposta
  Consulte o endpoint GET Payments para cada PaymentID enquanto o status for RCVD, PDNG, ACCP ou ACPD
  Chame o endpoint Get Pix Payment {ConsentId}
  Espere 200 - Valide a resposta e verifique que o status de todos os pagamentos é SCHD

### enrollments_api_excessive-transactionLimit_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure payment cannot be executed if the amount is over the expected transactionLimit

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and extract the transactionLimit sent
  Call POST consent with the amount as transactionLimit+1
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Call POST consent authorise, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as false, and sending the userHandle field as an empty string
  Expect 204
  Call POST Pix Payment Endpoint
  Expect 201 or 422 VALOR_ACIMA_LIMITE - Validate response
  If response is 201:
  Poll GET Payments Endpoint while status is RCVD, ACCP or ACPD
  Call Get Pix Payment Endpoint
  Expect 200 - Validate response and check payment status is RJCT and rejectionReason is VALOR_ACIMA_LIMITE

**Summary (PT):**

Garanta que o pagamento não possa ser executado se o amount for acima do transactionLimit esperado

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e extraia o transactionLimit enviado
  Chame POST consent com o amount como transactionLimit+1
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame POST consent authorise, assinando o challenge com a chave privada compatível, e enviando o header x-bcb-nfc como false, e enviando o campo userHandle como uma string vazia
  Espere 204
  Chame o endpoint POST Pix Payment
  Espere 201 ou 422 VALOR_ACIMA_LIMITE - Valide a resposta
  Se a resposta for 201:
  Consulte o endpoint GET Payments enquanto o status for RCVD, ACCP ou ACPD
  Chame o endpoint Get Pix Payment
  Espere 200 - Valide a resposta e verifique que o status do pagamento é RJCT e o rejectionReason é VALOR_ACIMA_LIMITE

### enrollments_api_invalid-status-sign-options_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that the fido-sign-options cannot be requested if enrollment status is AWAITING_ENROLLMENT

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 422 STATUS_VINCULO_INVALIDO - Validate error message

**Summary (PT):**

Garanta que o fido-sign-options não possa ser solicitado se o status do enrollment for AWAITING_ENROLLMENT

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 422 STATUS_VINCULO_INVALIDO - Valide a mensagem de erro

### enrollments_api_multiple-consents-core_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure multiple consents payment reaches an accepted state when a payment without redirect is executed. This test will use the CPF/CNPJ on the config for "Payment consent - XXX - Multiple Consents Test", or Skipped if the field is not filled

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "PARTIALLY_ACCEPTED"
  Poll the GET consents endpoint while status is "PARTIALLY_ACCEPTED"
  Call the GET consents endpoint
  Expect 200 - Validate Response and ensure status is "AUTHORISED"
  Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o pagamento de múltiplos consentimentos atinja um estado aceito quando um pagamento sem redirecionamento for executado. Este teste usará o CPF/CNPJ na configuração para "Payment consent - XXX - Multiple Consents Test", ou será pulado se o campo não estiver preenchido

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "PARTIALLY_ACCEPTED"
  Consulte o endpoint GET consents enquanto o status for "PARTIALLY_ACCEPTED"
  Chame o endpoint GET consents
  Espere 200 - Valide a resposta e garanta que o status seja "AUTHORISED"
  Chame o endpoint POST Payments, usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW e consentId com o ConsentID correspondente
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### enrollments_api_payments-core_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure payment reaches an accepted state when a payment without redirect is executed. This test will also require that a indefinite term consent is set at the user redirection

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is not sent back
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as false and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando um pagamento sem redirecionamento for executado. Este teste também exigirá que um consentimento de prazo indefinido seja definido no redirecionamento do usuário

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que o expirationDateTime não seja retornado
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível, e enviando o header x-bcb-nfc como false e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments, usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW e consentId com o ConsentID correspondente
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### enrollments_api_payments-keys-swap_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure a consent is not authorized if the message is signed with a different private key

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1) ensuring the extensions are validated when sent by the server
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge, ensuring the extensions are validated when sent by the Server
  Call POST consent authorise with valid payload, signing the challenge with a private key not related to the public key registered during the enrollment process
  Expects 422 RISCO - Validate error response
  Call GET Consent Endpoint
  Expects 200 - Validate if status is REJECTED, and rejectionReason is NAO_INFORMADO
  Call POST consent authorise with valid payload, signing the challenge with the matching compliant private key
  Expects 422 STATUS_CONSENTIMENTO_INVALIDO - Validate error response
  Call GET Consent Endpoint
  Expects 200 - Validate if status is REJECTED, and rejectionReason is NAO_INFORMADO

**Summary (PT):**

Garanta que um consentimento não seja autorizado se a mensagem for assinada com uma chave privada diferente

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1), garantindo que as extensions sejam validadas quando enviadas pelo servidor
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge, garantindo que as extensões sejam validadas quando enviadas pelo Servidor
  Chame POST consent authorise com payload válido, assinando o challenge com uma chave privada não relacionada à chave pública registrada durante o processo de enrollment
  Espere 422 RISCO - Valide a resposta de erro
  Chame o endpoint GET Consent
  Espere 200 - Valide se o status é REJECTED e rejectionReason é NAO_INFORMADO
  Chame POST consent authorise com payload válido, assinando o challenge com a chave privada correspondente em conformidade
  Espere 422 STATUS_CONSENTIMENTO_INVALIDO - Valide a resposta de erro
  Chame o endpoint GET Consent
  Espere 200 - Valide se o status é REJECTED e rejectionReason é NAO_INFORMADO

### enrollments_api_payments-pre-account-holder-validation_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure payment without redirect cannot be executed if Enrollment status is "AWAITING_ACCOUNT_HOLDER_VALIDATION".

  Call the POST Enrollments Endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call POST consents with valid payload, sending the correct EnrollmentID
  Expects 201 - Validate response
  Call POST Consents Authorize With Mocked Payload on the FidoAssertion using the client_credentials token
  Expects 401 or 403
  Call the GET consents endpoint
  Expects 200 - Validate if status is AWAITING_AUTHORISATION

**Summary (PT):**

Garanta que o pagamento sem redirecionamento não possa ser executado se o status do Enrollment for "AWAITING_ACCOUNT_HOLDER_VALIDATION".

  Chame o endpoint POST Enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame POST consents com payload válido, enviando o EnrollmentID correto
  Espere 201 - Valide a resposta
  Chame POST Consents Authorize com payload simulado no FidoAssertion usando o token client_credentials
  Espere 401 ou 403
  Chame o endpoint GET consents
  Espere 200 - Valide se o status é AWAITING_AUTHORISATION

### enrollments_api_payments-pre-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure payment without redirect cannot be executed if Enrollment status is "AWAITING_ENROLLMENT".

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST /fido-sign-options endpoint with the consentId created previously
  Expect a 422 response - STATUS_VINCULO_INVALIDO and validate the error response
  Wait 5 minutes
  Call GET Consent
  Expect a 200 response - Validate if the status is REJECTED and if rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO

**Summary (PT):**

Garanta que o pagamento sem redirecionamento não possa ser executado se o status do enrollment for "AWAITING_ENROLLMENT".

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST /fido-sign-options com o consentId criado anteriormente
  Espere uma resposta 422 - STATUS_VINCULO_INVALIDO e valide a resposta de erro
  Aguarde 5 minutos
  Chame GET Consent
  Espere uma resposta 200 - Valide se o status é REJECTED e se rejectionReason é TEMPO_EXPIRADO_AUTORIZACAO

### enrollments_api_payments-unmatching-fields_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure Error when fields for the Fido Flow are not sent at the POST PIX Payments Endpoints

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  1. 1. Ensure payment is failed when an unmatching authorisationFlow field is sent
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and consentId with the corresponding ConsentID
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
  If response is 201:
  Call the GET Payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
  2. 2. Ensure payment is failed when a consentID is not sent at the POST Pix Payments Endpoint
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Calls the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the consentId field
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
  If response is 201:
  Call the GET Payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO

**Summary (PT):**

Garanta o erro quando os campos para o Fido Flow não forem enviados nos endpoints POST PIX Payments

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  1. 1. Garanta que o pagamento falhe quando um campo authorisationFlow incompatível for enviado
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade
  Espere 204 - Valide a resposta
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST Payments, usando o token de acesso com nrp-consents, authorisationFlow como HYBRID_FLOW e consentId com o ConsentID correspondente
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
  Se a resposta for 201:
  Chame o endpoint GET Payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO
  2. 2. Garanta que o pagamento falhe quando um consentID não for enviado no endpoint POST Pix Payments
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade
  Espere 204 - Valide a resposta
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST Payments, usando o token de acesso com nrp-consents, authorisationFlow como FIDO_FLOW e sem enviar o campo consentId
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
  Se a resposta for 201:
  Chame o endpoint GET Payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO

### enrollments_api_revoked-enrollment_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Conformance Suite

**Test Plan:** no-redirect-payments_api_test-plan_v2-3

**Summary (EN):**

Ensure that enrollment can be successfully revoked after creating, and a payment cannot be executed afterward:

  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the PATCH enrollments endpoint
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REVOKED", cancelledFrom is INICIADORA and revocationReason is REVOGADO_MANUALMENTE
  Call POST consent with valid payload
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 422 - STATUS_VINCULO_INVALIDO - Validate Error response

**Summary (PT):**

Garanta que o enrollment possa ser revogado com sucesso após a criação, e que um pagamento não possa ser executado posteriormente:

  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint PATCH enrollments
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REVOKED", cancelledFrom é INICIADORA e revocationReason é REVOGADO_MANUALMENTE
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 422 - STATUS_VINCULO_INVALIDO - Valide a resposta de erro

### enrollments_api_webhook_event-type_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-3

**Summary (EN):**

Ensure that when the account holder edits transactionLimit, dailyLimit or expirationDateTime on an AUTHORISED enrollment, a webhook is triggered to the ITP containing eventType DATA_CHANGED. This Test module will fetch the information required for the test based on the Auth Server ID from the Test Plan Configuration.

For this test the institution will need to register on it's software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Ensure the field software_origin_uris is present in the SSA and extract the first uri from the array
  Fetch endpoints based on the Auth Server ID from the Test Plan Configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":["https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>"]
  Expect 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  At this point, the value of the any of the fields transactionLimit, dailyLimit or expirationDateTime must be modified within the account holder's system ("detentora"), and after that, the following notification must be sent.
  Expect an incoming webhook message for enrollments up to 10 minutes, which must be mtls protected
  Return 202 - Validate Response and ensure eventType as DATA_CHANGED, ensure x-webhook-interaction-id has value, ensure header x-authorization-server-id is present, and with the same value as defined at the test plan configuration, and ensure timestamp is within test time window
  Call the GET /enrollments/{enrollmentId} endpoint
  Expect 200 - Validate Response and ensure any of the fields transactionLimit, dailyLimit or expirationDateTime are different from the value sent on previous steps

**Summary (PT):**

Garanta que, quando o titular da conta editar transactionLimit, dailyLimit ou expirationDateTime em um enrollment AUTHORISED, um webhook é disparado para o ITP contendo eventType DATA_CHANGED. Este módulo de teste buscará as informações necessárias para o teste com base no Auth Server ID da Configuração do Plano de Teste.

Para este teste, a instituição precisará registrar em seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Garanta que o campo software_origin_uris esteja presente na SSA e extraia a primeira uri do array
  Busque os endpoints com base no Auth Server ID da Configuração do Plano de Teste
  Chame o Registration Endpoint, enviando também o campo "webhook_uris":["https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>"]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos enrollments como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Neste ponto, o valor de qualquer um dos campos transactionLimit, dailyLimit ou expirationDateTime deve ser modificado dentro do sistema do titular da conta ("detentora"), e depois disso, a seguinte notificação deve ser enviada.
  Espere uma mensagem de webhook recebida para enrollments em até 10 minutos, que deve ser protegida por mtls
  Retorne 202 - Valide a resposta e garanta eventType como DATA_CHANGED, garanta que x-webhook-interaction-id tenha valor, garanta que o header x-authorization-server-id esteja presente, e com o mesmo valor definido na configuração do plano de teste, e garanta que o timestamp esteja dentro da janela de tempo do teste
  Chame o endpoint GET /enrollments/{enrollmentId}
  Espere 200 - Valide a resposta e garanta que qualquer um dos campos transactionLimit, dailyLimit ou expirationDateTime seja diferente do valor enviado nas etapas anteriores

### enrollments_api_webhook-rejected_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-3

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when an enrollment is rejected.

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call the PATCH enrollments endpoint
  Expect a 204 response
  Expect an incoming message for enrollments, which must be mtls protected - Wait 60 seconds for both messages to be returned
  Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is INICIADORA and rejectionReason is REJEITADO_MANUALMENTE

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um enrollment é rejeitado.

Para este teste, a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o Registration Endpoint, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos enrollments como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PATCH enrollments
  Espere uma resposta 204
  Espere uma mensagem recebida para enrollments, que deve ser protegida por mtls - Espere 60 segundos para que ambas as mensagens sejam retornadas
  Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REJECTED", cancelledFrom é INICIADORA e rejectionReason é REJEITADO_MANUALMENTE

### enrollments_api_webhook-revoked_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite

**Test Plan:** no-redirect-payments-webhook_test-plan_v2-3

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a enrollment is revoked.

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration. Also, extract the value of software_client_name.
  Ensure the field software_origin_uris is present in the SSA and extract the first uri from the array
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response, extract the challenge, and ensure the value of data.rp.name matches the field software_client_name at the SSA.
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the PATCH enrollments endpoint
  Expect a 204 response
  Expect an incoming message for enrollments, which must be mtls protected - Wait 60 seconds for both messages to be returned
  Return a 202 - Validate the contents of the incoming message, ensure eventType as STATE_CHANGED, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "REVOKED", cancelledFrom is INICIADORA and revocationReason is REVOGADO_MANUALMENTE

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um enrollment é revogado.

Para este teste, a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que, na SSA, o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste. Além disso, extraia o valor de software_client_name.
  Garanta que o campo software_origin_uris esteja presente na SSA e extraia a primeira uri do array
  Chame o Registration Endpoint, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos enrollments como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/enrollments/v2/enrollments/{enrollmentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta, extraia o challenge, e garanta que o valor de data.rp.name corresponde ao campo software_client_name na SSA.
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint PATCH enrollments
  Espere uma resposta 204
  Espere uma mensagem recebida para enrollments, que deve ser protegida por mtls - Espere 60 segundos para que ambas as mensagens sejam retornadas
  Retorne um 202 - Valide o conteúdo da mensagem recebida, garanta eventType como STATE_CHANGED, incluindo a presença do header x-webhook-interaction-id e que o valor do timestamp está entre agora e o início do teste
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "REVOKED", cancelledFrom é INICIADORA e revocationReason é REVOGADO_MANUALMENTE
