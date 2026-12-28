# CS-Payments-API-v5.0.0

Fonte: `wiki/uploads/0f4486369c877af95361a1f0ea64c626/CS-Payments-API-v5.0.0.xlsx`

## Catalog

| Phase 3 - Payment Initiation |  |  |  |  |  |  |

### payments_api_dict-pix-response_alphanumeric_cnpj_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure responses are valid when localInstrument is DICT. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). This test module validates whether the payment will reach the ACSC status. Set the payload as business entity if the 'Payment Consent - CNPJ' field is present. The creditor side of the consent (the alphanumeric CNPJ Pix key and its account) is fixed and resolves against the alphanumeric CNPJ entry registered in the Sandbox DICT. The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119. The payment amount is fixed at 11.11, the value the Central Bank defined for this test case.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST Consents with localInstrument as DICT, sending businessEntity and creditor/cpfCnpj containing letters and numbers
  Expect 201 - Validate response
  Redirect the user to authorize the created consent
  Call GET Consent
  Expect 200 - Validate status is AUTHORISED and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
  Call POST Payments with localInstrument as DICT
  Expect 201 - Validate response
  Poll GET Payments with the created PaymentID while status is RCVD, ACCP or ACPD
  Expect definitive state (ACSC) - Validate response

**Summary (PT):**

Garanta que as respostas sejam válidas quando localInstrument seja DICT. Deve usar um CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). Este módulo de teste valida se o pagamento alcançará o status ACSC. Defina o payload como business entity se o campo 'Payment Consent - CNPJ' estiver presente. O lado do recebedor no consentimento (a chave Pix do CNPJ alfanumérico e sua conta) é fixo e é resolvido com base na entrada de CNPJ alfanumérico registrada no DICT do Sandbox. O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119. O valor do pagamento é fixo em 11.11, o valor definido pelo Banco Central para este caso de teste.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST Consents com localInstrument como DICT, enviando businessEntity e creditor/cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide que o status é AUTHORISED e verifique que businessEntity.document.identification e creditor.cpfCnpj contenham letras e números
  Chame POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Consulte GET Payments com o PaymentID criado enquanto o status for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_multiple-consents-conditional_alphanumeric_cnpj_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

This test module must only be run by institutions that currently support multiple account consents; if the institution does not support this feature, the fields should be left blank and the test will return SKIPPED. Validates that payment reaches ACSC after multiple consents are granted. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Validate if user filled the multiple consents CNPJ field; if not, the entire test scenario must be SKIPPED
  Set payload as business entity if the PJ CNPJ field was filled; otherwise set as personal
  Create consent request body with MANU localInstrument and an explicit creditor account; no proxy and no debtor account are sent
  Call POST Consents with localInstrument as MANU, sending businessEntity.document.identification containing letters and numbers
  Expect 201 - Validate response and ensure businessEntity.document.identification contains letters and numbers
  Redirect user to authorize - Expect successful authorization
  Call GET Consents - Expect 200, verify status is PARTIALLY_ACCEPTED and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
  Call POST Payments - Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Poll GET Consents for 10 minutes while consent is PARTIALLY_ACCEPTED
  Call GET Consents - Expect 200, verify status is AUTHORISED
  Call POST Payment
  Poll GET Payments while status is RCVD, ACCP or ACPD
  Call GET Payments - Expected state: Accepted (ACSC) - Validate response

**Summary (PT):**

Este módulo de teste só deve ser executado por instituições que atualmente suportam múltiplos consentimentos de conta; se a instituição não suportar este recurso, os campos devem ser deixados em branco e o teste retornará SKIPPED. Valida que o pagamento alcança ACSC após múltiplos consentimentos serem concedidos. Deve usar um CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Valide se o usuário preencheu o campo de CNPJ de múltiplos consentimentos; se não, todo o cenário de teste deve ser SKIPPED
  Defina o payload como pessoa jurídica se o campo PJ CNPJ foi preenchido; caso contrário, defina como pessoa física
  Crie o corpo da requisição de consentimento com localInstrument MANU e uma conta de recebedor explícita; nenhum proxy e nenhuma conta de pagador são enviados
  Chame POST Consents com localInstrument como MANU, enviando businessEntity.document.identification contendo letras e números
  Espere 201 - Valide a resposta e garanta que businessEntity.document.identification contenha letras e números
  Redirecione o usuário para autorizar - Espere autorização bem-sucedida
  Chame GET Consents - Espere 200, verifique que o status é PARTIALLY_ACCEPTED e verifique que businessEntity.document.identification e creditor.cpfCnpj contenham letras e números
  Chame POST Payments - Espere 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Consulte GET Consents por 10 minutos enquanto o consentimento for PARTIALLY_ACCEPTED
  Chame GET Consents - Espere 200, verifique que o status é AUTHORISED
  Chame POST Payment
  Consulte GET Payments enquanto o status for RCVD, ACCP ou ACPD
  Chame GET Payments - Estado esperado: Accepted (ACSC) - Valide a resposta

### payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that consent for daily recurring payments can be obtained and that the payment is scheduled successfully. The logged-in user can be PF or PJ; if PJ, the conformance engine must validate that the businessEntity contains a CNPJ with both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

  Call POST Consents with schedule.daily.startDate set to D+1 and schedule.daily.quantity as 5, using MANU as the localInstrument with an explicit creditor account and no proxy, sending businessEntity.document.identification and creditor/cpfCnpj containing letters and numbers
  Expect 201 - Validate response
  Redirect user to authorize the created consent
  Call GET Consent
  Expect 200 - Validate status is AUTHORISED, and verify businessEntity.document.identification and creditor.cpfCnpj contains letters and numbers
  Call POST Payments with 5 payments using appropriate endToEndId for each
  Expect 201 - Validate response
  Poll GET Payments for each PaymentID while status is RCVD, PDNG, ACPD or ACCP
  Expect 200 - Validate response
  Call GET Payments for all 5 payments
  Expect all payments are scheduled (SCHD) - Validate response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes diários possa ser obtido e que o pagamento seja agendado com sucesso. O usuário logado pode ser PF ou PJ; se PJ, o motor de conformidade deve validar que o businessEntity contém um CNPJ com letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

  Chame POST Consents com schedule.daily.startDate definido como D+1 e schedule.daily.quantity como 5, usando MANU como localInstrument com uma conta de recebedor explícita e sem proxy, enviando businessEntity.document.identification e creditor/cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide que o status é AUTHORISED, e verifique que businessEntity.document.identification e creditor.cpfCnpj contenham letras e números
  Chame POST Payments com 5 pagamentos usando o endToEndId apropriado para cada um
  Espere 201 - Valide a resposta
  Consulte GET Payments para cada PaymentID enquanto o status for RCVD, PDNG, ACPD ou ACCP
  Espere 200 - Valide a resposta
  Chame GET Payments para todos os 5 pagamentos
  Espere que todos os pagamentos estejam agendados (SCHD) - Valide a resposta

### payments_api_apdn-good-happy-path_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APDN - Conformance Suite

**Test Plan:** payments-apdn_test-plan_v5

**Summary (EN):**

Ensure a payment reaches an accepted state using APDN with valid NFC dynamic QR and TxId length 26–35

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APDN
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, qrCode present, proxy present (Pix key) and transactionIdentification present (26–35 alphanumeric) from payload JSON from dynamic QR
  Expects 201 - Validate Response
  Poll GET /pix/payments/{paymentId} while status in RCVD/ACCP/ACPD
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "ACSC"

**Summary (PT):**

Garanta que um pagamento atinge um estado aceito usando APDN com QR dinâmico NFC válido e TxId com comprimento 26–35

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame POST Consents com payment.details.localInstrument como APDN
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APDN, qrCode presente, proxy presente (chave Pix) e transactionIdentification presente (26–35 alfanuméricos) a partir do payload JSON do QR dinâmico
  Espere 201 - Valide a resposta
  Consulte o GET /pix/payments/{paymentId} enquanto o status estiver em RCVD/ACCP/ACPD
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "ACSC"

### payments_api_apdn-mismatched-consent-payment_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APDN - Conformance Suite

**Test Plan:** payments-apdn_test-plan_v5

**Summary (EN):**

Ensure payment fails when localInstrument differs between consent (APDN) and payment (e.g., QRDN)

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APDN
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, with localInstrument as QRDN
  Expects 201 or 422– PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason PAGAMENTO_DIVERGENTE_CONSENTIMENTO

**Summary (PT):**

Garanta que o pagamento falha quando o localInstrument difere entre o consentimento (APDN) e o pagamento (ex.: QRDN)

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame POST Consents com payment.details.localInstrument como APDN
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, com localInstrument como QRDN
  Espere 201 ou 422– PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### payments_api_apdn-unhappy-path_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APDN - Conformance Suite

**Test Plan:** payments-apdn_test-plan_v5

**Summary (EN):**

Ensure APDN payments enforce TxId (mandatory, 26–35 alphanumeric characters) and require qrCode and proxy; violations must return 422 DETALHE_PAGAMENTO_INVALIDO or result in rejection (RJCT) if accepted.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APDN
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  1. 1. (Invalid TxId length - business rule not respected)
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, valid qrCode and proxy, but transactionIdentification with less or more than length of characters
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  2. 2. (Missing TxId - mandatory field not provided)
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, qrCode and proxy without transactionIdentification
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  3. 3. (Missing or invalid proxy - Pix key mandatory for APDN)
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, qrCode with transactionIdentification but without valid proxy
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  4. 4. (Missing qrCode - required field not provided for APDN)
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN but no qrCode
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO

**Summary (PT):**

Garanta que os pagamentos APDN impõem o TxId (obrigatório, 26–35 caracteres alfanuméricos) e exigem qrCode e proxy; violações devem retornar 422 DETALHE_PAGAMENTO_INVALIDO ou resultar em rejeição (RJCT) se aceitas.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame POST Consents com payment.details.localInstrument como APDN
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  1. 1. (Comprimento de TxId inválido - regra de negócio não respeitada)
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APDN, qrCode e proxy válidos, mas transactionIdentification com menos ou mais que o comprimento de caracteres
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  2. 2. (TxId ausente - campo obrigatório não fornecido)
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APDN, qrCode e proxy sem transactionIdentification
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  3. 3. (proxy ausente ou inválido - chave Pix obrigatória para APDN)
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APDN, qrCode com transactionIdentification mas sem proxy válido
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  4. 4. (qrCode ausente - campo obrigatório não fornecido para APDN)
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APDN mas sem qrCode
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO

### payments_api_apes-code-unhappy-path-required_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APES - Conformance Suite

**Test Plan:** payments-apes_test-plan_v5

**Summary (EN):**

Ensure APES payments require qrCode and proxy, enforce TxId rules (≤25 characters when present), and reject any violations with 422 DETALHE_PAGAMENTO_INVALIDO or 200 with status as RJCT and DETALHE_PAGAMENTO_INVALIDO.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  1. 1. (Missing qrCode - required field for APES not provided)
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
  localInstrument as APES without qrCode
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  2. 2. (Missing proxy - Pix key mandatory for APES)
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
  localInstrument as APES with qrCode valid but withou proxy
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  3. 3. (Invalid TxId length - exceeds 25 characters for static QR)
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
  localInstrument as APES, qrCode (with TxId), proxy and transactionIdentification with 26+ characters
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
  4. 4. (TxId sent when static QR has no TxId - rule violation)
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
  localInstrument as APES, qrCode without TxId, proxy and with transactionIdentification
  Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error response
  If 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO

**Summary (PT):**

Garanta que os pagamentos APES exigem qrCode e proxy, impõem as regras de TxId (≤25 caracteres quando presente) e rejeitam quaisquer violações com 422 DETALHE_PAGAMENTO_INVALIDO ou 200 com status como RJCT e DETALHE_PAGAMENTO_INVALIDO.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  1. 1. (qrCode ausente - campo obrigatório para APES não fornecido)
  Chame POST /pix/payments usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente,
  localInstrument como APES sem qrCode
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  2. 2. (proxy ausente - chave Pix obrigatória para APES)
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame POST /pix/payments usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente,
  localInstrument como APES com qrCode válido mas sem proxy
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  3. 3. (Comprimento de TxId inválido - excede 25 caracteres para QR estático)
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame POST /pix/payments usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente,
  localInstrument como APES, qrCode (com TxId), proxy e transactionIdentification com 26 ou mais caracteres
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO
  4. 4. (TxId enviado quando o QR estático não tem TxId - violação de regra)
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame POST /pix/payments usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente,
  localInstrument como APES, qrCode sem TxId, proxy e com transactionIdentification
  Espere 201 ou 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro
  Se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason DETALHE_PAGAMENTO_INVALIDO

### payments_api_apes-good-happy-path-with-txid_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APES - Conformance Suite

**Test Plan:** payments-apes_test-plan_v5

**Summary (EN):**

Ensure a payment reaches an accepted state using APES with static QR via NFC and TxId present (≤25)

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APES, with qrCode, valid proxy and same TxId in the consents
  Expects 201 - Validate Response
  Poll GET /pix/payments/{paymentId} while status is RCVD/ACCP/ACPD
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "ACSC"

**Summary (PT):**

Garanta que um pagamento atinge um estado aceito usando APES com QR estático via NFC e TxId presente (≤25)

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, localInstrument como APES, com qrCode, proxy válido e mesmo TxId nos consents
  Espere 201 - Valide a resposta
  Consulte GET /pix/payments/{paymentId} enquanto o status for RCVD/ACCP/ACPD
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "ACSC"

### payments_api_apes-good-happy-path-without-txid_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APES - Conformance Suite

**Test Plan:** payments-apes_test-plan_v5

**Summary (EN):**

Ensure a payment reaches an accepted state using APES when the static QR has no TxId/transactionIdentification is not sent

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, with localInstrument as APES, qrCode, proxy and without transactionIdentification
  Expects 201 - Validate Response
  Poll GET /pix/payments/{paymentId} while status is RCVD/ACCP/ACPD
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "ACSC"

**Summary (PT):**

Garanta que um pagamento atinge um estado aceito usando APES quando o QR estático não tem TxId/transactionIdentification não é enviado

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST /pix/payments usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW, consentId com o ConsentID correspondente, com localInstrument como APES, qrCode, proxy e sem transactionIdentification
  Espere 201 - Valide a resposta
  Consulte GET /pix/payments/{paymentId} enquanto o status for RCVD/ACCP/ACPD
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "ACSC"

### payments_api_apes-mismatched-consent-payment_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - APES - Conformance Suite

**Test Plan:** payments-apes_test-plan_v5

**Summary (EN):**

Ensure payment fails when localInstrument differs between consent (APES) and payment (e.g., QRES)

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call POST Consents with payment.details.localInstrument as APES
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST /pix/payments with localInstrument as QRES
  Expects 201 or 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Validate Error response
  if 201
  Call GET /pix/payments/{paymentId}
  Expects 200 - Validate status is "RJCT" with rejectionReason - PAGAMENTO_DIVERGENTE_CONSENTIMENTO

**Summary (PT):**

Garanta que o pagamento falha quando o localInstrument difere entre o consentimento (APES) e o pagamento (ex.: QRES)

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o POST Consents com payment.details.localInstrument como APES
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade, e enviando o header x-bcb-nfc como true
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST /pix/payments com localInstrument como QRES
  Espere 201 ou 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Valide a resposta de erro
  se 201
  Chame GET /pix/payments/{paymentId}
  Espere 200 - Valide que o status é "RJCT" com rejectionReason - PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### payments_api_pix-change-qrdn_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Change QRDN - Conformance Suite

**Test Plan:** payments-change-qrdn_test-plan_v5

**Summary (EN):**

Ensure a Pix Troco payment reaches an accepted state when the consent payload contains a change object and the payment.amount strictly matches the sum of the purchase value + change value.

The Dynamic QRCode must be created by the organisation by using the PIX Tester environment and all the creditor details must be aligned with what is supplied on the config fields.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST Consents with user provided QRDN containing the change details
  Expects 201 - Validate Response and ensure payment.amount is strictly equal to VALOR.ORIGINAL + VALOR.RETIRADA.TROCO.VALOR (representing the sum of purchase + cash back)
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint - Create the E2EID
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP, or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Garanta que um pagamento Pix Troco atinge um estado aceito quando o payload do consentimento contém um objeto change e o payment.amount corresponde estritamente à soma do valor da compra + valor do troco.

O QRCode Dinâmico deve ser criado pela organização usando o ambiente PIX Tester e todos os detalhes do recebedor devem estar alinhados com o que é fornecido nos campos de configuração.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST Consents com o QRDN fornecido pelo usuário contendo os detalhes do troco
  Espere 201 - Valide a resposta e garanta que payment.amount seja estritamente igual a VALOR.ORIGINAL + VALOR.RETIRADA.TROCO.VALOR (representando a soma de compra + troco)
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments - Crie o E2EID
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP, ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### payments_api_pixscheduling-dates-unhappy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

5 Negative Test Scenarios that change the payment date and schedule.single.date fields and expect errors on the POST Consents request

  Attempts to create a payment consent scheduled with the date element present together with schedule.single.date, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload with both the date and the schedule.single.date fields
  Call the POST Consents endpoints
  Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for today, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as today
  Call the POST Consents endpoints
  Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for a day in the past, with a payment date of yesterday, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as yesterday D-1
  Call the POST Consents endpoints
  Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for a day too far in the future, with a payment date of today + 740 days, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as today D+740
  Call the POST Consents endpoints
  Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent wihtout the date or date scheduled fields, both which are optional, expecting error PARAMETRO_NAO_INFORMADO
  Create consent with request payload set without the date field provided
  Call the POST Consents endpoints
  Expects 422 with error PARAMETRO_NAO_INFORMADO - Validate Error response

**Summary (PT):**

5 cenários de teste negativos que alteram os campos payment date e schedule.single.date e esperam erros na requisição POST Consents

  Tente criar um payment consent agendado com o elemento date presente junto com schedule.single.date, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição contendo tanto o campo date quanto o campo schedule.single.date
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um payment consent agendado para hoje, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como hoje
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um payment consent agendado para um dia no passado, com payment date de ontem, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como ontem D-1
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um consentimento de pagamento agendado para um dia muito distante no futuro, com uma data de pagamento de hoje + 740 dias, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload da requisição definido com o campo schedule.single.date como hoje D+740
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um payment consent sem os campos date ou date scheduled, ambos opcionais, esperando o erro PARAMETRO_NAO_INFORMADO
  Crie o consentimento com o payload de requisição sem o campo date fornecido
  Chame os endpoints POST Consents
  Espere 422 com o erro PARAMETRO_NAO_INFORMADO - Valide a resposta de erro

### payments_api_nofunds_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure a payment with an amount of 9999999999.99 will lead to a RJCT Payment with SALDO_INSUFICIENTE or VALOR_ACIMA_LIMITE error

  Creates consent request_body with valid email proxy (cliente-a00001@pix.bcb.gov.br) and it’s standardized payload, however set the amount to be 9999999999.99
  Call the POST Consents API
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Failure
  Ensure an error is returned and that the authorization code was not sent back
  Call the GET Consents API
  Expects 200 - Validate response - Check if Status is REJECTED and rejectionReason is SALDO_INSUFICIENTE or VALOR_ACIMA_LIMITE

**Summary (PT):**

Garanta que um pagamento com um amount de 9999999999.99 levará a um Pagamento RJCT com erro SALDO_INSUFICIENTE ou VALOR_ACIMA_LIMITE

  Crie o request_body do consentimento com proxy de e-mail válido (cliente-a00001@pix.bcb.gov.br) e seu payload padronizado, porém define o amount como 9999999999.99
  Chame a POST Consents API
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere a falha
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame a GET Consents API
  Espere 200 - Valide a resposta - Verifique se o Status é REJECTED e o rejectionReason é SALDO_INSUFICIENTE ou VALOR_ACIMA_LIMITE

### payments_api_account-type_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure accountType SLRY can no longer be requested, and authorisationFlow can be sent as HYBRID_FLOW

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST Consent with accountType as SLRY on debtorAccount
  Expects 422 PARAMETRO_INVALIDO - Validate error message
  Call the POST Consent with accountType as CACC/SVGS/TRAN on debtorAccount, depending on what was provided on the test configuration
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with authorisationFlow as HYBRID_FLOW
  Expects 201 - Validate response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o accountType SLRY não possa mais ser solicitado, e que authorisationFlow possa ser enviado como HYBRID_FLOW

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST Consent com accountType como SLRY em debtorAccount
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o POST Consent com accountType como CACC/SVGS/TRAN em debtorAccount, dependendo do que foi fornecido na configuração do teste
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com authorisationFlow como HYBRID_FLOW
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_consents_negative_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure an error status is sent on the POST Payments API in different inconsistent scenarios

  1. Ensure error when Payment Type is "BAD"
  Calls POST Consents Endpoint with payment type as "BAD"
  Expects 422 PARAMETRO_INVALIDO - validate error message
  2. Ensure error when an invalid person type is sent
  Calls POST Consents Endpoint with person type as "INVALID"
  Expects 422 PARAMETRO_INVALIDO - Validate error message
  3. Ensure error when invalid currency is sent
  Calls POST Consents Endpoint with currency as "XXX"
  Expects 422 PARAMETRO_INVALIDO - Validate error message
  4. Ensure error when required parameter is not sent
  Calls POST Consents Endpoint without additionalInformation
  Expects 422 PARAMETRO_NAO_INFORMADO - Validate error message
  5. Ensure error when invalid date is sent
  Calls POST Consents Endpoint with past date value
  Expects 422 DATA_PAGAMENTO_INVALIDA - Validate error message
  6. Ensure x-fapi-interaction-id is validated, and sent back when not requested
  Calls POST consents Endpoint with the x-fapi-interaction-id as "123456"
  Expects 400 or 422 PARAMETRO_INVALIDO - Validate Error message, ensure a valid x-fapi-interaction-id is sent on the response and it's a UUID as RFC4122
  7. Ensure POST Consents is successful when valid payload is sent
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201 - Validate response and ensure x-fapi-interaction-id is the same as the one sent
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"

**Summary (PT):**

Garanta que um status de erro seja enviado na POST Payments API em diferentes cenários inconsistentes

  1. Garanta erro quando o Payment Type for "BAD"
  Chame o endpoint POST Consents com o payment type como "BAD"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  2. Garanta erro quando um person type inválido for enviado
  Chame o endpoint POST Consents com o person type como "INVALID"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  3. Garanta erro quando uma currency inválida for enviada
  Chame o endpoint POST Consents com currency como "XXX"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  4. Garanta o erro quando um parâmetro obrigatório não é enviado
  Chame o endpoint POST Consents sem additionalInformation
  Espere 422 PARAMETRO_NAO_INFORMADO - Valide a mensagem de erro
  5. Garanta o erro quando uma data inválida é enviada
  Chame o endpoint POST Consents com valor de data no passado
  Espere 422 DATA_PAGAMENTO_INVALIDA - Valide a mensagem de erro
  6. Garanta que o x-fapi-interaction-id seja validado, e devolvido quando não solicitado
  Chame o endpoint POST consents com o x-fapi-interaction-id como "123456"
  Espere 400 ou 422 PARAMETRO_INVALIDO - Valide a mensagem de erro, garanta que um x-fapi-interaction-id válido seja enviado na resposta e que seja um UUID conforme a RFC4122
  7. Garanta que o POST Consents seja bem-sucedido quando um payload válido é enviado
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201 - Valide a resposta e garanta que o x-fapi-interaction-id seja o mesmo que o enviado
  Redirecione o usuário para autorizar o consentimento criado
  Chame o GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"

### payments_api_real-email-invalid-creditor-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Calls POST Consents Endpoint with invalid creditor account, using DICT as the localInstrument

  Expects 201- Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments invalid creditor account
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA
  If 201 is returned:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA

**Summary (PT):**

Chame o endpoint POST Consents com conta de recebedor inválida, usando DICT como localInstrument

  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com conta de recebedor inválida
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA
  Se 201 for retornado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA

### payments_api_fake-email-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error when invalid email is sent as proxy

  Calls POST Consents Endpoint with invalid email as proxy, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with invalid email as proxy
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA
  If 201 is returned:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA

**Summary (PT):**

Garanta erro quando um e-mail inválido for enviado como proxy

  Chame o endpoint POST Consents com e-mail inválido como proxy, usando DICT como localInstrument
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com e-mail inválido como proxy
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA
  Se 201 for retornado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA

### payments_api_phone-number-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure payments flow is successful when a valid phone number proxy is sent

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with valid phone number as proxy, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with valid payload
  Expects 201 - Validate response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o fluxo de pagamentos seja bem-sucedido quando um proxy de número de telefone válido for enviado

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST Consents com número de telefone válido como proxy, usando DICT como localInstrument
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com payload válido
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_dict-pix-response_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure response are valid when localInstrument is DICT

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with localInstrument as DICT
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que as respostas sejam válidas quando localInstrument for DICT

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST Consents com localInstrument como DICT
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_consent-purpose-validation-unhappy-path-invalid-combination_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule

  Call POST Consent with data/payment/purpose as IMMEDIATE and data/payment/schedule/single as D+2
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/date as D
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/date as D
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as WITHDRAW and data/payment/schedule/single as D+2
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as CHANGE and data/payment/schedule/single as D+2
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/schedule/daily as D+1
  Expects 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/schedule/single as D+1
  Expects 422 - PROPOSITO_INVALIDO - validate error message

**Summary (PT):**

Garanta que um consentimento de pagamento não seja criado quando o propósito de pagamento fornecido for incompatível com a data ou o agendamento de pagamento

  Chame POST Consent com data/payment/purpose como IMMEDIATE e data/payment/schedule/single como D+2
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como SINGLE_SCHEDULED e data/payment/date como D
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como RECURRENT_SCHEDULED e data/payment/date como D
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como WITHDRAW e data/payment/schedule/single como D+2
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como CHANGE e data/payment/schedule/single como D+2
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como SINGLE_SCHEDULED e data/payment/schedule/daily como D+1
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro
  Chame POST Consent com data/payment/purpose como RECURRENT_SCHEDULED e data/payment/schedule/single como D+1
  Espere 422 - PROPOSITO_INVALIDO - Valide a mensagem de erro

### payments_api_qres-mismatched-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent fails when the PIX key sent on the Static QR Code differs from proxy key sent (Reference Error 2.2.2.8)

  Call POST Consent with different Pix Key on QRES and proxy key on the payload
  Expects 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error message
  If no errors are identified:
  Expects 201 - Validate response
  Redirects the user
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is QRCODE_INVALIDO

**Summary (PT):**

Garanta que o consentimento falhe quando a chave Pix enviada no QR Code Estático difere da chave proxy enviada (Reference Error 2.2.2.8)

  Chame o POST Consent com uma chave Pix diferente em QRES e na chave proxy do payload
  Espere 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro
  Se nenhum erro for identificado:
  Espere 201 - Valide a resposta
  Redirecione o usuário
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é QRCODE_INVALIDO

### payments_api_recurring-payments-invalid-e2eid-startDate_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is not successfully scheduled when the e2eid does not match the consent. This test cannot be executed on a Sunday.

  Call the POST Consents endpoints with the schedule.weekly.dayOfWeek field set as SEGUNDA_FEIRA, schedule.weekly.startDate field set as D+1, and schedule.weekly.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate wth the e2eid starting from D+1 with a week gap with each other, and not the correct expected date
  Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call GET Consent
  Expects 200 - Validate if status is “CONSUMED” and validate respons

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento não seja agendado com sucesso quando o e2eid não corresponde ao consentimento. Este teste não pode ser executado em um domingo.

  Chame os endpoints POST Consents com o campo schedule.weekly.dayOfWeek definido como SEGUNDA_FEIRA, o campo schedule.weekly.startDate definido como D+1, e schedule.weekly.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Payments, usando o e2eid apropriado começando a partir de D+1 com um intervalo de uma semana entre cada um, e não a data esperada correta
  Espere 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame GET Consent
  Espere 200 - Valide se o status é “CONSUMED” e valide a resposta

### payments_api_recurring-payments-monthly-core_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is successfully scheduled even when its due date is the 31st, and the dates are adjusted accordingly

  Call the POST Consents endpoints with the schedule.monthly.dayOfMonth field set as 31, schedule.monthly.startDate field set as D+1, and schedule.monthly.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endtoendID for each of them, ensuring the day for the first payment is the next day 31 and not the startDate. Additionally, when dealing with months that do not have a 31st, send the date as the next day, which is the 1st of the next month.
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento seja agendado com sucesso mesmo quando sua data de vencimento é o dia 31, e que as datas sejam ajustadas adequadamente

  Chame os endpoints POST Consents com o campo schedule.monthly.dayOfMonth definido como 31, o campo schedule.monthly.startDate definido como D+1, e schedule.monthly.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Pagamentos, usando o endtoendID apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 31 e não o startDate. Adicionalmente, ao lidar com meses que não têm dia 31, envie a date como o dia seguinte, que é o dia 1º do mês seguinte.
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta

### payments_api_recurring-payments-lower-quantity_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for recurring payments can be carried out and that the payment is not successfully scheduled when its the quantity of payments sent is below what is on the consent

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with only 4 Payments, using the appropriate endtoendID for each of them, ensuring the day for the first payment is the next day 01 and not the startDate, and skipping the last one
  Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call GET Consent
  Expects 200 - Validate if status is “CONSUMED” and validate response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes possa ser realizado e que o pagamento não seja agendado com sucesso quando a quantidade de pagamentos enviada é inferior à que consta no consentimento

  Chame o endpoint POST Consents com o campo schedule.custom.dates definido como D+1, D+7, D+32, D+129 e D+500
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com apenas 4 Pagamentos, usando o endtoendID apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 01 e não a startDate, e pulando o último
  Espere 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame GET Consent
  Espere 200 - Valide se o status é “CONSUMED” e valide a resposta

### payments_api_recurring-payments-higher-quantity_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for recurring payments can be carried out and that the payment is not successfully scheduled when its the quantity of payments sent is higher what is on the consent

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with 6 Payments, using the appropriate endtoendID for each of them, ensuring the day for the first payment is the next day 01 and not the startDate, and adding one more daily payment in sequence
  Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call GET Consent
  Expects 200 - Validate if status is “CONSUMED” and validate response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes possa ser realizado e que o pagamento não seja agendado com sucesso quando a quantidade de pagamentos enviada é superior à que consta no consentimento

  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+1 e schedule.daily.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com 6 Pagamentos, usando o endtoendID apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 01 e não a startDate, e adicionando mais um pagamento diário em sequência
  Espere 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame GET Consent
  Espere 200 - Valide se o status é “CONSUMED” e valide a resposta

### payments_api_recurring-payments-large-batch_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for recurring payments can be carried out and that the payment is successfully scheduled when a large batch of payments is sent

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 60
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 60 Payments, using the appropriate endToEndID for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each of the last 5 PaymentIDs Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes possa ser realizado e que o pagamento seja agendado com sucesso quando um grande lote de pagamentos for enviado

  Chame os endpoints POST Consents com o campo schedule.daily.startDate definido como D+1, e schedule.daily.quantity como 60
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 60 Pagamentos, usando o endToEndID apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada um dos 5 últimos PaymentIDs criados enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta

### payments_api_x-fapi_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure x-fapi-interaction-id is being required at payments endpoints

1 - Validate the Behaviour on the POST/GET Payments-Consents Endpoints

  Call the POST Consents endpoint without the x-fapi-interaction-id
  Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
  Call the POST Consents endpoint with the x-fapi-interaction-id, set date to be of a scheduled payment (D+1)
  Expects 201 - Validate response, ensure x-fapi-interaction-id is the same one sent back
  Call GET Consent without the x-fapi-interaction-id
  Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
  Call GET Consent with the x-fapi-interaction-id
  Expects 200 - Validate if status is "AWAITING_AUTHORISATION"
  Redirect the user to authorize the Consent

2 - Validate the Behaviour on the POST/GET Pix-Payments Endpoints

  Call the POST Payments without the x-fapi-interaction-id
  Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
  Call the POST Payments with the x-fapi-interaction-id
  Expects 201 - Validate response, ensure x-fapi-interaction-id is the same one sent back
  Call GET Payments without the x-fapi-interaction-id
  Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
  Call GET Payments with the x-fapi-interaction-id
  Expects 200 - Validate response, ensure x-fapi-interaction-id is the same one sent back

3 - Validate the Behaviour on the PATCH Pix-Payments Endpoints

  Call the PATCH Payments without the x-fapi-interaction-id
  Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
  Call PATCH Payments with the x-fapi-interaction-id
  Expects 200 - Validate response, ensure x-fapi-interaction-id is the same one sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id esteja sendo exigido nos endpoints de payments

1 - Valide o comportamento nos endpoints POST/GET Payments-Consents

  Chame o endpoint POST Consents sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um x-fapi-interaction-id seja enviado na resposta
  Chame o endpoint POST Consents com o x-fapi-interaction-id, defina a date como a de um pagamento agendado (D+1)
  Espere 201 - Valide a resposta, garanta que o x-fapi-interaction-id seja o mesmo que foi enviado de volta
  Chame o GET Consent sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um x-fapi-interaction-id seja enviado na resposta
  Chame o GET Consent com o x-fapi-interaction-id
  Espere 200 - Valide se o status é "AWAITING_AUTHORISATION"
  Redirecione o usuário para autorizar o consentimento

2 - Valide o comportamento nos endpoints POST/GET Pix-Payments

  Chame o POST Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um x-fapi-interaction-id seja enviado na resposta
  Chame o POST Payments com o x-fapi-interaction-id
  Espere 201 - Valide a resposta, garanta que o x-fapi-interaction-id seja o mesmo que foi enviado de volta
  Chame o GET Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um x-fapi-interaction-id seja enviado na resposta
  Chame o GET Payments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta, garanta que o x-fapi-interaction-id seja o mesmo que foi enviado de volta

3 - Valide o comportamento nos endpoints PATCH Pix-Payments

  Chame o PATCH Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um x-fapi-interaction-id seja enviado na resposta
  Chame o PATCH Payments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta, garanta que o x-fapi-interaction-id seja o mesmo que foi enviado de volta

### payments_api_pixscheduling-patch-detentora_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

PATCH Payments happy path test that will require the tester to revoke the scheduled Payment on the Financial Institution application, leading the scheduled payment to have a cancellation object set as DETENTORA

  Create consent with request payload with both the schedule.single.date field set as D+1
  Call the POST Consents endpoints
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Call the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD or ACCP
  Expect Payment Scheduled to be reached (SCHD) - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is SCHD for up to 10 minutes - Wait for the payment to reach a CANC state
  Expect 200 - Make Sure cancellation.cancelledFrom is set as "DETENTORA". Make Sure cancellation.reason is set as "CANCELADO_AGENDAMENTO" - Validate Response

**Summary (PT):**

Teste de cenário positivo do PATCH Payments que exigirá que o testador revogue o Pagamento agendado no aplicativo da Instituição Financeira, levando o pagamento agendado a ter um objeto de cancelamento definido como DETENTORA

  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+1
  Chame os endpoints POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD ou ACCP
  Espere que o pagamento agendado seja atingido (SCHD) - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for SCHD por até 10 minutos - Aguarde o pagamento atingir o estado CANC
  Espere 200 - Garanta que cancellation.cancelledFrom esteja definido como "DETENTORA". Garanta que cancellation.reason esteja definido como "CANCELADO_AGENDAMENTO" - Valide a resposta

### payments_api_pixscheduling-patch-iniciadora_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

PATCH Payments happy path test that will revoke a scheduled payment with cancellation object set as INICIADORA

  Create consent with request payload with both the schedule.single.date field set as D+1
  Call the POST Consents endpoints
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Call the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD or ACCP
  Expect Payment Scheduled to be reached (SCHD) - Validate Response
  Call the PATCH Payments Endpoint - cancelledBy must match the loggedUser object
  Expect 200 - Make Sure cancellation.cancelledFrom is set as "INICIADORA". Make Sure cancellation.reason is set as "CANCELADO_AGENDAMENTO" - Validate Response

**Summary (PT):**

Teste de cenário positivo do PATCH Payments que revogará um pagamento agendado com o objeto de cancelamento definido como INICIADORA

  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+1
  Chame os endpoints POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD ou ACCP
  Espere que o pagamento agendado seja atingido (SCHD) - Valide a resposta
  Chame o endpoint PATCH Payments - cancelledBy deve corresponder ao objeto loggedUser
  Espere 200 - Garanta que cancellation.cancelledFrom esteja definido como "INICIADORA". Garanta que cancellation.reason esteja definido como "CANCELADO_AGENDAMENTO" - Valide a resposta

### payments_api_consumed-consent_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  1. 1. Ensure an error is sent when consent is reused at a failed payment flow
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201
  Call GET Consent
  Expects 200 - Validate if status is "AWAITING_AUTHORISATION"
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint without the endToEndId field
  Expects 422 PARAMETRO_NAO_INFORMADO
  Call GET Consent
  Expects 200 - Validate if status is "CONSUMED"
  Calls the POST Payments with the endToEndId field
  Expects 422 CONSENTIMENTO_INVALIDO - Validate error message
  2. 2. Ensure an error is sent when consent is reused at a success payment flow
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201 - Validate if status is "AWAITING_AUTHORISATION"
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with valid payload
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response
  Call GET Consent
  Expects 200 - Validate if status is "CONSUMED"
  Calls the POST Payments with the same consent and payload, but different idempotency key
  Expects 422 CONSENTIMENTO_INVALIDO - Validate error message

**Summary (PT):**

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  1. 1. Garanta que um erro seja enviado quando o consentimento for reutilizado em um fluxo de pagamento que falhou
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201
  Chame GET Consent
  Espere 200 - Valide se o status é "AWAITING_AUTHORISATION"
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments sem o campo endToEndId
  Espere 422 PARAMETRO_NAO_INFORMADO
  Chame GET Consent
  Espere 200 - Valide se o status é "CONSUMED"
  Chame o POST Payments com o campo endToEndId
  Espere 422 CONSENTIMENTO_INVALIDO - Valide a mensagem de erro
  2. 2. Garanta que um erro seja enviado quando o consentimento for reutilizado em um fluxo de pagamento bem-sucedido
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201 - Valide se o status é "AWAITING_AUTHORISATION"
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com payload válido
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta
  Chame GET Consent
  Espere 200 - Valide se o status é "CONSUMED"
  Chame o POST Payments com o mesmo consentimento e payload, mas com uma chave de idempotência diferente
  Espere 422 CONSENTIMENTO_INVALIDO - Valide a mensagem de erro

### payments_api_e2eid_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Validate that the server is correctly validating if a correct E2EID field is being sent before accepting the PIX Payments requests

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST Consent API with DICT initiation type using a valid e-mail proxy key
  Expects 201 - Validate Response
  Redirect the user to authorize the Consent
  Call GET Consent, with the same idempotency id used at POST Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments without sending an E2EID
  Expects 400 in JSON or a 422 JWT. For a 422 returned code must be set to "PARAMETRO_NAO_INFORMADO"
  Call the POST Consents API
  Redirect the user to authorize the Consent
  Calls the POST Payments API with a bad E2EID which sets the month field to 13
  Expects a 400 in JSON or a 422 JWT. For a 422 returned code must be set to "PARAMETRO_INVALIDO"
  Call the POST Consents API
  Redirect the user to authorize the Consent
  Calls the POST Payments API with a valid E2EID
  Expects a success 201
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) with matching E2EID - Validate Response

**Summary (PT):**

Valide que o servidor está validando corretamente se um campo E2EID correto está sendo enviado antes de aceitar as requisições de Pagamentos PIX

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame a API POST Consent com tipo de iniciação DICT usando uma chave proxy de e-mail válida
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame GET Consent, com o mesmo idempotency id usado no POST Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments sem enviar um E2EID
  Espere 400 em JSON ou 422 JWT. Para um 422 o código retornado deve estar definido como "PARAMETRO_NAO_INFORMADO"
  Chame a POST Consents API
  Redirecione o usuário para autorizar o consentimento
  Chame a API POST Payments com um E2EID inválido que define o campo do mês como 13
  Espere um 400 em JSON ou 422 JWT. Para um 422 o código retornado deve estar definido como "PARAMETRO_INVALIDO"
  Chame a POST Consents API
  Redirecione o usuário para autorizar o consentimento
  Chame a API POST Payments com um E2EID válido
  Espere sucesso 201
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) com E2EID correspondente - Valide a resposta

### payments_api_multiple-consents-conditional_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test module should be executed only by institutions that currently support consents with multiple accounts, in case the institution does not support this feature the ‘Payment consent - Logged User CPF - Multiple Consents Test' and 'Payment consent - Business Entity CNPJ - Multiple Consents Test’ should be left empty, which in turn will make the test return a SKIPPED

This test module validates that the payment will reach an ACSC state after multiple consents are granted

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Validates if the user has provided the field "Payment consent - Logged User CPF - Multiple Consents Test". If field is not provided the whole test scenario must be SKIPPED
  Set the payload to be customer business if Payment consent - Business Entity CNPJ - Multiple Consents Test was provided. If left blank, it should be customer personal
  Creates consent request_body with valid email proxy (cliente-a00001@pix.bcb.gov.br) and its standardized payload, set the 'Payment consent - Logged User CPF - Multiple Consents Test' on the loggedUser identification field, Debtor account should not be sent
  Call the POST Consents API
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Successful Authorization
  Calls the GET Consents Endpoint
  Expects 200 - Check the status is “PARTIALLY_ACCEPTED” and validate the response
  Calls the POST Payments Endpoint
  Expects 422 - CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Poll the GET Consents endpoint for 10 minutes with the ConsentID created while consent is "PARTIALLY_ACCEPTED"
  Call the POST Payment Endpoint
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Call the GET Payments Endpoint
  Expected Accepted state (ACSC) - Validate the Response

**Summary (PT):**

Este módulo de teste deve ser executado apenas por instituições que atualmente suportam consentimentos com múltiplas contas; caso a instituição não suporte essa funcionalidade, os campos 'Payment consent - Logged User CPF - Multiple Consents Test' e 'Payment consent - Business Entity CNPJ - Multiple Consents Test' devem ser deixados vazios, o que por sua vez fará com que o teste retorne SKIPPED

Este módulo de teste valida que o pagamento atingirá um estado ACSC após múltiplos consentimentos serem concedidos

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Valide se o usuário forneceu o campo "Payment consent - Logged User CPF - Multiple Consents Test". Se o campo não for fornecido, todo o cenário de teste deve ser SKIPPED
  Defina o payload como customer business se o teste Payment consent - Business Entity CNPJ - Multiple Consents Test foi fornecido. Se deixado em branco, deve ser customer personal
  Crie o request_body do consentimento com proxy de e-mail válido (cliente-a00001@pix.bcb.gov.br) e seu payload padronizado, defina o 'Payment consent - Logged User CPF - Multiple Consents Test' no campo de identificação loggedUser, a conta do Debtor não deve ser enviada
  Chame a POST Consents API
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere autorização bem-sucedida
  Chame o endpoint GET Consents
  Espere 200 - Verifique se o status é “PARTIALLY_ACCEPTED” e valide a resposta
  Chame o endpoint POST Payments
  Espere 422 - CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Consulte o endpoint GET Consents por 10 minutos com o ConsentID criado enquanto o consentimento for "PARTIALLY_ACCEPTED"
  Chame o endpoint POST Payment
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Chame o endpoint GET Payments
  Estado Aceito esperado (ACSC) - Valide a resposta

### payments_api_multiple-consents-no-funds-conditional_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test module should be executed only by institutions that currently support consents with multiple accounts, in case the institution does not support this feature the ‘Payment consent - Logged User CPF - Multiple Consents Test' and 'Payment consent - Business Entity CNPJ - Multiple Consents Test’ should be left empty, which in turn will make the test return a SKIPPED

This test module validates that the payment will reach a RJCT for payments without limit

  Validates if the user has provided the field “Payment consent - Logged User CPF - Multiple Consents Test”. If field is not provided the whole test scenario must be SKIPPED
  Set the payload to be customer business if Payment consent - Business Entity CNPJ - Multiple Consents Test was provided. If left blank, it should be customer personal
  Creates consent request_body with valid email proxy (cliente-a00001@pix.bcb.gov.br) and its standardized payload, set the Payment consent - Logged User CPF - Multiple Consents Test” on the loggedUser identification field, and the amount to be 9999999999.99, Debtor account should not be sent
  Call the POST Consents API
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Failure
  Ensure an error is returned and that the authorization code was not sent back
  Call the GET Consents API
  Expects 200 - Validate response - Check if Status is REJECTED and rejectionReason is SALDO_INSUFICIENTE or VALOR_ACIMA_LIMITE

**Summary (PT):**

Este módulo de teste deve ser executado apenas por instituições que atualmente suportam consentimentos com múltiplas contas; caso a instituição não suporte essa funcionalidade, os campos 'Payment consent - Logged User CPF - Multiple Consents Test' e 'Payment consent - Business Entity CNPJ - Multiple Consents Test' devem ser deixados vazios, o que por sua vez fará com que o teste retorne SKIPPED

Este módulo de teste valida que o pagamento atingirá um RJCT para pagamentos sem limite

  Valide se o usuário forneceu o campo "Payment consent - Logged User CPF - Multiple Consents Test". Se o campo não for fornecido, todo o cenário de teste deve ser SKIPPED
  Defina o payload como customer business se o teste Payment consent - Business Entity CNPJ - Multiple Consents Test foi fornecido. Se deixado em branco, deve ser customer personal
  Crie o request_body do consentimento com proxy de e-mail válido (cliente-a00001@pix.bcb.gov.br) e seu payload padronizado, defina o "Payment consent - Logged User CPF - Multiple Consents Test" no campo de identificação do loggedUser, e o amount como 9999999999.99, a conta do Debtor não deve ser enviada
  Chame a POST Consents API
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere a falha
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame a GET Consents API
  Espere 200 - Valide a resposta - Verifique se o Status é REJECTED e o rejectionReason é SALDO_INSUFICIENTE ou VALOR_ACIMA_LIMITE

### payments_api_qres-with-transaction-identifier_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensures that a payment consent created with a QRES and a transaction identifier is rejected

  Call POST Consents with localInstrument as QRES
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call POST Payment Endpoint with a transactionIdentification
  Expects 422 DETALHE_PAGAMENTO_INVALIDO
  Validate Error Message
  If no errors are identified:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects a payment with the definitive state (RJCT) status and rejectionReason equal to DETALHE_PAGAMENTO_INVALIDO
  Validate Error message

**Summary (PT):**

Garanta que um consentimento de pagamento criado com um QRES e um identificador de transação seja rejeitado

  Chame o POST Consents com localInstrument como QRES
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payment com um transactionIdentification
  Espere 422 DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro
  Se nenhum erro for identificado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere um pagamento com o status de estado definitivo (RJCT) e rejectionReason igual a DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro

### payments_api_pixscheduling-patch-unhappy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  1. 1. PATCH Payments unhappy path test that will revoke a scheduled payment with invalid request_body
  Create consent with request payload with the schedule.single.date field set as D+1
  Call the POST Consents endpoints
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Call the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD or ACCP
  Expect Payment Scheduled to be reached (SCHD) - Validate Response
  Call the PATCH Payments Endpoint - cancelledBy must have the same document as the loggedUser however the field rel will be set to "XXX"
  Expect 422 with error set as PAGAMENTO_NAO_PERMITE_CANCELAMENTO
  2. 2. Ensure error when PATCH payments endpoint is called in a state different from SCHD/PDNG/PATC
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint
  Expects 201
  Calls the PATCH Payments Endpoint
  Expects 422 - PAGAMENTO_NAO_PERMITE_CANCELAMENTO
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  1. 1. Teste de cenário negativo do PATCH Payments que revogará um pagamento agendado com request_body inválido
  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+1
  Chame os endpoints POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD ou ACCP
  Espere que o pagamento agendado seja atingido (SCHD) - Valide a resposta
  Chame o endpoint PATCH Payments - cancelledBy deve ter o mesmo documento que o loggedUser, porém o campo rel será definido como "XXX"
  Espere 422 com o erro definido como PAGAMENTO_NAO_PERMITE_CANCELAMENTO
  2. 2. Garanta o erro quando o endpoint PATCH payments for chamado em um estado diferente de SCHD/PDNG/PATC
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments
  Espere 201
  Chame o endpoint PATCH Payments
  Espere 422 - PAGAMENTO_NAO_PERMITE_CANCELAMENTO
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_incorrect-cpf-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error when invalid CPF is sent on the proxy

  Calls POST Consents Endpoint with invalid CPF at the proxy, using DICT as the localInstrument
  Expects 201- Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments invalid proxy, as CPF account
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA
  If 201 is returned:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA

**Summary (PT):**

Garanta o erro quando um CPF inválido for enviado no proxy

  Chame o endpoint POST Consents com CPF inválido no proxy, usando DICT como localInstrument
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com proxy inválido, como conta CPF
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA
  Se 201 for retornado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA

### payments_api_pixscheduling-schd-accepted_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test is the core happy path scheduled payments test, creating a scheduled payment and waiting for this payment to reach a SCHD state. The test will require the user to provide a screen capture showing the scheduled date on it's screen.

  Create consent with request payload with both the  schedule.single.date field set as D+350
  Call the POST Consents endpoints
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  User must upload a screen capture showing the payment screen with scheduled date for +350 days
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Calls the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD or ACCP
  Expect Payment Scheduled to be reached (SCHD) - Validate Response

**Summary (PT):**

Este teste é o teste principal de cenário positivo de pagamentos agendados, criando um pagamento agendado e aguardando esse pagamento atingir um estado SCHD. O teste exigirá que o usuário forneça uma captura de tela mostrando a data agendada em sua tela.

  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+350
  Chame os endpoints POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  O usuário deve enviar uma captura de tela mostrando a tela de pagamento com a data agendada para +350 dias
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD ou ACCP
  Espere que o pagamento agendado seja atingido (SCHD) - Valide a resposta

### payments_api_inic-pix-response_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure response are valid when localInstrument is INIC

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with localInstrument as INIC
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as INIC, with a transactionIdentification on the payload
  Expects 201 - Validate response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que as respostas sejam válidas quando localInstrument for INIC

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST Consents com localInstrument como INIC
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como INIC, com um transactionIdentification no payload
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_manu-pix-response_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure response are valid when localInstrument is MANU

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with localInstrument as MANU, and no proxy or qrcode provided
  Expects 201
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as MANU
  Expects 201 - Validate response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que as respostas sejam válidas quando localInstrument for MANU

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST Consents com localInstrument como MANU, e sem proxy ou qrcode fornecido
  Espere 201
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como MANU
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_idempotency_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure Error when payment request is sent with reused invalid iss and idempotency key

  Calls POST Consents Endpoint
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent, with the same idempotency id used at POST Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call the POST Payments with an invalid iss
  Expect 403 - Validate Error Message
  Calls the POST Payments, with the same idempotency key used at POST Consent
  Expects 201 - Validate Response
  Call the POST Payments with the same idempotency key but a different payload
  Expect 422 ERRO_IDEMPOTENCIA - Validate Error Message
  Call the POST Payments, with the same payload as the previous request but a different idempotency id
  Expects 422 - CONSENTIMENTO_INVALIDO
  Poll the GET /pix/payments/{paymentId} while the status is RCVD or ACPD
  Expects 200 - Validate the response and check if the status is SCHD or PDNG
  Call PATCH with x-idempotency-key
  Expects 200 - Validate payment status is "CANC"
  Call PATCH again with the same x-idempotency-key but a different payload
  Expects 422 ERRO_IDEMPOTENCIA
  Call PATCH with x-idempotency-key and the same valid payload after CANC
  Expects 200 - Validate payment status remains "CANC"

**Summary (PT):**

Garanta o Erro quando a requisição de pagamento for enviada com iss e chave de idempotência inválidos reutilizados

  Chame o endpoint POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent, com o mesmo idempotency id usado no POST Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com um iss inválido
  Espere 403 - Valide a mensagem de erro
  Chame o POST Payments, com a mesma chave de idempotência usada no POST Consent
  Espere 201 - Valide a resposta
  Chame o POST Payments com a mesma chave de idempotência mas um payload diferente
  Espere 422 ERRO_IDEMPOTENCIA - Valide a mensagem de erro
  Chame o POST Payments, com o mesmo payload da requisição anterior mas um id de idempotência diferente
  Espere 422 - CONSENTIMENTO_INVALIDO
  Consulte o GET /pix/payments/{paymentId} enquanto o status for RCVD ou ACPD
  Espere 200 - Valide a resposta e verifique se o status é SCHD ou PDNG
  Chame PATCH com x-idempotency-key
  Espere 200 - Valide que o status do pagamento é "CANC"
  Chame PATCH novamente com a mesma x-idempotency-key mas um payload diferente
  Espere 422 ERRO_IDEMPOTENCIA
  Chame PATCH com x-idempotency-key e o mesmo payload válido após CANC
  Espere 200 - Valide que o status do pagamento permanece "CANC"

### payments_api_recurring-payments-daily-core_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for daily recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endtoendID for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes diários possa ser realizado e que o pagamento seja agendado com sucesso

  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+1 e schedule.daily.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Pagamentos, usando o endtoendID apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta

### payments_api_no-debtor-account_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure the user is asked to select a debtor account when not provided in the request.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with no debtor account information, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments
  Expects 201 - Validate message
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

A screenshot should be uploaded showing the user is presented with an option to select an account.

**Summary (PT):**

Garanta que o usuário seja solicitado a selecionar uma conta de débito quando não for fornecida na requisição.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST Consents sem informação de conta de débito, usando DICT como localInstrument
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments
  Espere 201 - Valide a mensagem
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

Uma captura de tela deve ser enviada mostrando que é exibida ao usuário uma opção para selecionar uma conta.

### payments_api_recurring_payments_weekly_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for weekly recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.weekly.dayOfWeek field set as SEGUNDA_FEIRA, schedule.weekly.startDate field set as D+1, and schedule.weekly.quantity as 5, additionalInformation as "string"
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndID for each of them, ensuring the day for the first payment is the next SEGUNDA_FEIRA, and not the startDate
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes semanais possa ser realizado e que o pagamento seja agendado com sucesso

  Chame os endpoints POST Consents com o campo schedule.weekly.dayOfWeek definido como SEGUNDA_FEIRA, o campo schedule.weekly.startDate definido como D+1, e schedule.weekly.quantity como 5, additionalInformation como "string"
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 pagamentos, usando o endToEndID apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja a próxima SEGUNDA_FEIRA, e não o startDate
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta

### payments_api_temporization-conditional_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test module is optional and should be executed only by institutions that wish to test the different flows for a payment that will fall into a PDNG state, meaning it was halted for additional verification. The test will only be executed if the "Payment consent - Logged User CPF - Temporization Test" is provided on the test configuration.

The test modules validate if the payment will reach a final state is reached after a PDNG status

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Validates if the user has provided the field “Payment consent - Logged User CPF - Temporization”. If field is not provided the whole test scenario must be SKIPPED
  Set the payload to be customer business if Payment consent - Business Entity CNPJ - Temporization was provided. If left blank, it should be customer personal
  Creates consent request_body with valid email proxy specific for this test (cliente-a00002@pix.bcb.gov.br), localInstrument as DICT, Payment consent - Logged User CPF - Temporization” on the loggedUser identification field, Value as 12345.00, and IBGE Town Code as 1400704 (Uiramutã), Debtor account should not be sent
  Call the POST Consents API
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Successful Authorization
  Calls the POST Payments Endpoint
  Expects a 201 with status set as either PDNG or RCVD - Validate response_body
  Poll the Get Payments endpoint - End Polling when payment response returns a PDNG status
  Poll the Get Payments endpoint with the PaymentID Created while payment status is PDNG - Wait for user to provide approval
  Expect 200 with either:
  Rejected State (RJCT) - Confirm that rejectionReason equal to NAO_INFORMADO is returned
  Accepted State (ACSC)

**Summary (PT):**

Este módulo de teste é opcional e deve ser executado apenas por instituições que desejam testar os diferentes fluxos de um pagamento que cairá em um estado PDNG, significando que foi interrompido para verificação adicional. O teste só será executado se o "Payment consent - Logged User CPF - Temporization Test" for fornecido na configuração do teste.

Os módulos de teste validam se o pagamento atingirá um estado final após um status PDNG

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Valide se o usuário forneceu o campo “Payment consent - Logged User CPF - Temporization”. Se o campo não for fornecido, todo o cenário de teste deve ser SKIPPED
  Defina o payload como customer business se Payment consent - Business Entity CNPJ - Temporization tiver sido fornecido. Se deixado em branco, deve ser customer personal
  Crie o request_body do consentimento com proxy de e-mail válido específico para este teste (cliente-a00002@pix.bcb.gov.br), localInstrument como DICT, "Payment consent - Logged User CPF - Temporization" no campo de identificação do loggedUser, Value como 12345.00, e IBGE Town Code como 1400704 (Uiramutã), a conta do Debtor não deve ser enviada
  Chame a POST Consents API
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere autorização bem-sucedida
  Chame o endpoint POST Payments
  Espere um 201 com o status definido como PDNG ou RCVD - Valide o response_body
  Consulte o endpoint Get Payments - Encerre a consulta quando a resposta do pagamento retornar um status PDNG
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for PDNG - Aguarde o usuário fornecer a aprovação
  Espere 200 com:
  Estado Rejeitado (RJCT) - Confirme que rejectionReason igual a NAO_INFORMADO é retornado
  Estado Aceito (ACSC)

### payments_api_canc-temporization-conditional_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test module is optional and should be executed only by institutions that wish to test the different flows for a payment that will fall into a PDNG state, meaning it was halted for additional verification. The test will only be executed if the "Payment consent - Logged User CPF - Temporization" is provided on the test configuration.

The test modules validates is a CANC state is reached when the payment is deleted while at PDNG status

  Validates if the user has provided the field “Payment consent - Logged User CPF - Temporization”. If field is not provided the whole test scenario must be SKIPPED
  Set the payload to be customer business if Payment consent - Business Entity CNPJ - Temporization was provided. If left blank, it should be customer personal
  Creates consent request_body with valid email proxy specific for this test (cliente-a00002@pix.bcb.gov.br), localInstrument as DICT, Payment consent - Logged User CPF - Temporization” on the loggedUser identification field, Value as 12445,67, and IBGE Town Code as 1400704 (Uiramutã), Debtor account should not be sent
  Call the POST Consents API
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Successful Authorization
  Calls the POST Payments Endpoint
  Expects a 201 with status set as either PDNG or RCVD - Validate response_body
  Poll the Get Payments endpoint
  End Polling when payment response returns a PDNG status
  Call the PATCH Payments Endpoint
  Expect a 200 to be returned
  Call the Get Payments endpoint
  Expect 200 on Canceled State (CANC) - Confirm that cancellation.cancelledFrom:"INICIADORA" and cancellation.reason:"CANCELADO_PENDENCIA"

**Summary (PT):**

Este módulo de teste é opcional e deve ser executado apenas por instituições que desejam testar os diferentes fluxos de um pagamento que cairá em um estado PDNG, significando que foi interrompido para verificação adicional. O teste só será executado se o "Payment consent - Logged User CPF - Temporization" for fornecido na configuração do teste.

Os módulos de teste validam se um estado CANC é atingido quando o pagamento é excluído enquanto está no status PDNG

  Valide se o usuário forneceu o campo “Payment consent - Logged User CPF - Temporization”. Se o campo não for fornecido, todo o cenário de teste deve ser SKIPPED
  Defina o payload como customer business se Payment consent - Business Entity CNPJ - Temporization tiver sido fornecido. Se deixado em branco, deve ser customer personal
  Crie o request_body do consentimento com proxy de e-mail válido específico para este teste (cliente-a00002@pix.bcb.gov.br), localInstrument como DICT, "Payment consent - Logged User CPF - Temporization" no campo de identificação do loggedUser, Value como 12445.67, e IBGE Town Code como 1400704 (Uiramutã), a conta do Debtor não deve ser enviada
  Chame a POST Consents API
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere autorização bem-sucedida
  Chame o endpoint POST Payments
  Espere um 201 com o status definido como PDNG ou RCVD - Valide o response_body
  Consulte o endpoint Get Payments
  Encerre a consulta quando a resposta do pagamento retornar um status PDNG
  Chame o endpoint PATCH Payments
  Espere que um 200 seja retornado
  Chame o endpoint Get Payments
  Espere 200 no Estado Cancelado (CANC) - Confirme que cancellation.cancelledFrom:"INICIADORA" e cancellation.reason:"CANCELADO_PENDENCIA"

### payments_api_invalid-token_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test is a PIX Payments that aims to test if the institution accepts the correct type of Token for each different API method

  Create consent with request payload with both the schedule.single.date field set as D+1
  Call the POST Consents endpoints using token issued via client_credentials grant
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent using token issued via client_credentials grant
  Expects 200 - Validate if status is "AUTHORISED" and validate the response
  Call the POST Payments Endpoint with a token issued via client_credentials grant
  Expect either a 401 to be returned
  Call the POST Payments Endpoint using a token issued via authorization_code grant
  Expects 201 - Validate Response
  Call the GET Payments endpoint using a token issued via authorization_code grant
  Expect either a 401 to be returned
  Call the PATCH Payments endpoint using a token issued via authorization_code grant
  Expect either a 401 to be returned
  Call the POST Consents endpoint using a token issued via authorization_code grant
  Expect either a 401 to be returned

**Summary (PT):**

Este é um Pagamento PIX que visa testar se a instituição aceita o tipo correto de Token para cada método de API diferente

  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+1
  Chame os endpoints POST Consents usando o token emitido via grant client_credentials
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame o GET Consent usando um token emitido via grant client_credentials
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com um token emitido via grant client_credentials
  Espere que um 401 seja retornado
  Chame o endpoint POST Payments usando um token emitido via grant authorization_code
  Espere 201 - Valide a resposta
  Chame o endpoint GET Payments usando um token emitido via grant authorization_code
  Espere que um 401 seja retornado
  Chame o endpoint PATCH Payments usando um token emitido via grant authorization_code
  Espere que um 401 seja retornado
  Chame o endpoint POST Consents usando um token emitido via grant authorization_code
  Espere que um 401 seja retornado

### payments_api_contenttype-jwt-refreshtoken_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test is a PIX Payments current date test that aims to test both the refresh token rotation expected behavior and also how the institution must handles the accept header when it's not sent as application/jwt

  Call POST token endpoint using client-credentials grant, however request the scopes="payments" and "openid"
  Expect 200 - Make sure token has been issued with only payments scope, ignoring the openid additional scope, and returning the scope optional object in line with https://www.rfc-editor.org/rfc/rfc6749#section-3.3
  Create consent with valid e-mail payload, localInstrument to be set to DICT
  Call the POST Consents endpoints, set header "accept": "*/*"
  Expects 201 - Make sure a JWT is returned - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Call the POST token endpoint with refresh token grant
  Expect a new access token to be generated - Make sure the refresh token hasn’t been rotated
  Call the POST Payments Endpoint with the token obtained from the refresh token grant, set header "accept": "*/*"
  Expects 201 - Make sure a JWT is returned - Validate response
  Call the GET Payments endpoint with token issued with client_credentials grant, set header "accept": "*/*"
  Expects either a 200 - make sure response is JWT
  Call the GET Payments endpoint with token issued with client_credentials grant, set header "accept": "application/json"
  Expects either a 200 or a 406 response - If 200 make sure response is JWT
  Call the GET Consents endpoint with token issued with client_credentials grant, set header "accept": "*/*"
  Expects either a 200 - make sure response is JWT - Make sure that the self link returned is exactly equal to the requested URI
  Call the GET Consents endpoint with token issued with client_credentials grant, set header "accept": "application/json"
  Expects either a 200 or a 406 response - If 200 make sure response is JWT

**Summary (PT):**

Este teste é um teste de PIX Payments com data atual que visa testar tanto o comportamento esperado de rotação de refresh token quanto como a instituição deve tratar o header accept quando ele não é enviado como application/jwt

  Chame o endpoint POST token usando grant client-credentials, porém solicite os scopes="payments" e "openid"
  Espere 200 - Garanta que o token tenha sido emitido apenas com o scope payments, ignorando o scope openid adicional, e retornando o objeto scope opcional em conformidade com https://www.rfc-editor.org/rfc/rfc6749#section-3.3
  Crie o consentimento com payload de e-mail válido, localInstrument deve ser definido como DICT
  Chame os endpoints POST Consents, defina o header "accept": "*/*"
  Espere 201 - Garanta que um JWT seja retornado - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST token com grant refresh token
  Espere que um novo access token seja gerado - Garanta que o refresh token não tenha sido rotacionado
  Chame o endpoint POST Payments com o token obtido a partir do grant refresh token, defina o header "accept": "*/*"
  Espere 201 - Garanta que um JWT seja retornado - Valide a resposta
  Chame o endpoint GET Payments com um token emitido com grant client_credentials, defina o header "accept": "*/*"
  Espere um 200 - garanta que a resposta seja um JWT
  Chame o endpoint GET Payments com um token emitido com grant client_credentials, defina o header "accept": "application/json"
  Espere uma resposta 200 ou 406 - Se 200, garanta que a resposta seja JWT
  Chame o endpoint GET Consents com um token emitido com grant client_credentials, defina o header "accept": "*/*"
  Espere um 200 - garanta que a resposta seja um JWT - Garanta que o link self retornado seja exatamente igual à URI solicitada
  Chame o endpoint GET Consents com um token emitido com grant client_credentials, defina o header "accept": "application/json"
  Espere uma resposta 200 ou 406 - Se 200, garanta que a resposta seja JWT

### payments_api_force-check-signature_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error when sending consent endpoint request with a bad signature

  Calls POST Consents Endpoint random times with valid signature
  Expects 201 - Validate Response
  Calls POST Consents Endpoint with badly signed request
  Expects 400 - Validate error message

**Summary (PT):**

Garanta erro ao enviar a requisição do endpoint de consent com uma assinatura inválida

  Chame o endpoint POST Consents um número aleatório de vezes com assinatura válida
  Espere 201 - Valide a resposta
  Chame o endpoint POST Consents com a requisição mal assinada
  Espere 400 - Valide a mensagem de erro

### payments_api_negative_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure an error status in sent on different inconsistent scenarios (Reference Error 2.2.2.5/2.2.2.6)

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  1. 1. Ensure error when currency is different between consents and payment
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201 - Validate Error
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with a different currency
  Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Validate error message
  If no errors are found:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  2. 2. Ensure error when the amount is different between consent and payment
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with different amount
  Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Validate error message
  If no errors are found:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  3. 3. Ensure POST payments can only be called with authorization code flow
  Calls POST Consents Endpoint with valid payload
  Expects 201 - Validate Response
  Calls the POST Payments Endpoint with client_credentials token
  Expects 401
  Validate error message
  4. 4. Ensure POST payment is successful when valid payload is sent
  Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
  Expects 201
  Redirects the user to authorize the consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with valid payload
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (ACSC) - Validate Response

**Summary (PT):**

Garanta que um status de erro seja enviado em diferentes cenários inconsistentes (Reference Error 2.2.2.5/2.2.2.6)

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  1. 1. Garanta o erro quando a moeda for diferente entre os consentimentos e o pagamento
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201 - Valide o erro
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com uma moeda diferente
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Valide a mensagem de erro
  Se nenhum erro for encontrado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (RJCT) com rejectionReason como PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  2. 2. Garanta o erro quando o amount for diferente entre o consentimento e o pagamento
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com um amount diferente
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Valide a mensagem de erro
  Se nenhum erro for encontrado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (RJCT) com rejectionReason como PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  3. 3. Garanta que o POST payments só possa ser chamado com fluxo authorization code
  Chame o endpoint POST Consents com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST Payments com token client_credentials
  Espere 401
  Valide a mensagem de erro
  4. 4. Garanta que o POST payment seja bem-sucedido quando um payload válido for enviado
  Chame o endpoint POST Consents com payload válido, usando DICT como localInstrument
  Espere 201
  Redirecione o usuário para autorizar o consentimento
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com payload válido
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

### payments_api_dict_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error when localInstrument is DICT and QRCode is sent (Ref Error 2.2.2.8)

  Calls POST Consents Endpoint with localInstrument as DICT and QRCode on the payload
  Expects 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta erro quando localInstrument for DICT e o QRCode for enviado (Ref Error 2.2.2.8)

  Chame o endpoint POST Consents com localInstrument como DICT e o QRCode no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### payments_api_manu-fail_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error if a proxy or qrcode is sent when localInstrument is MANU (Ref Error 2.2.2.8)

  Calls POST Consents Endpoint with localInstrument as MANU and QRCode with email on the payload
  Expects 422 DETALHE_PAGAMENTO_INVALIDO - validate error message
  Calls POST Consents Endpoint with localInstrument as MANU and proxy with email on the payload
  Expects 422 DETALHE_PAGAMENTO_INVALIDO - validate error message

**Summary (PT):**

Garanta o erro se um proxy ou qrcode for enviado quando localInstrument for MANU (Ref Error 2.2.2.8)

  Chame o endpoint POST Consents com localInstrument como MANU e QRCode com e-mail no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST Consents com localInstrument como MANU e proxy com e-mail no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### payments_api_qres-wrong-amount-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent fails when the amount sent on the Static QR Code differs from the payload (Reference Error 4.1.3)

  Call POST Consent with different amount values on QRES and the payload
  Expects 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error message
  If no errors are identified:
  Expects 201 - Validate response
  Redirects the user
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is VALOR_INVALIDO

**Summary (PT):**

Garanta que o consentimento falhe quando o amount enviado no QR Code Estático difere do payload (Reference Error 4.1.3)

  Chame o POST Consent com valores de amount diferentes em QRES e no payload
  Espere 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro
  Se nenhum erro for identificado:
  Espere 201 - Valide a resposta
  Redirecione o usuário
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é VALOR_INVALIDO

### payments_api_qres-good-email-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure payment reaches an accepted state when a valid email proxy key is sent, using a static QRCODE

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST consent with valid email proxy (cliente-a00001@pix.bcb.gov.br) and QRES
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando uma chave proxy de e-mail válida for enviada, usando um QRCODE estático

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST consent com proxy de e-mail válido (cliente-a00001@pix.bcb.gov.br) e QRES
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### payments_api_qres-mismatched-consent-payment_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure payment fails when the payment QR code differs from the consented one (Reference Error 2.2.2.6)

  Call POST Consent with valid QRES
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with a different city on the qrcode
  Expects 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Validate Error message
  If no errors are found:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Definitive state (RJCT) with rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO

**Summary (PT):**

Garanta que o pagamento falhe quando o QR code do pagamento difere do consentido (Reference Error 2.2.2.6)

  Chame o POST Consent com QRES válido
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com uma cidade diferente no qrcode
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Valide a mensagem de erro
  Se nenhum erro for encontrado:
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado definitivo (RJCT) com rejectionReason como PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### payments_api_qres-good-phone-number-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure payment reaches an accepted state when a valid phone number proxy key is sent, using a static QRCODE

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST consent with valid phone number as proxy and QRES
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando uma chave proxy de número de telefone válida for enviada, usando um QRCODE estático

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST consent com número de telefone válido como proxy e QRES
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### payments_api_qres-code-enforcement_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure a QR code is required when the local instrument is QRES

  Create consent with “localInstrument” as QRES, but no “qrcode” in the payload
  Expects 422 PARAMETRO_NAO_INFORMADO
  Validate Error response

**Summary (PT):**

Garanta que um QR code seja obrigatório quando o local instrument for QRES

  Crie o consentimento com "localInstrument" como QRES, mas sem "qrcode" no payload
  Espere 422 PARAMETRO_NAO_INFORMADO
  Valide a resposta de erro

### payments_api_jti-reuse_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure error when reusing a JSON Token Identifier

  Calls POST Consents Endpoint with valid payload
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Calls GET Consents Endpoint with valid payload
  Expects 200 - Validate Response
  Calls POST Consents Endpoint reusing the jti claim
  Expects 403 - Validate error message

**Summary (PT):**

Garanta o erro ao reutilizar um JSON Token Identifier

  Chame o endpoint POST Consents com payload válido
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame o endpoint GET Consents com payload válido
  Espere 200 - Valide a resposta
  Chame o endpoint POST Consents reutilizando a claim jti
  Espere 403 - Valide a mensagem de erro

### payments_api_json-accept-header-jwt-returned_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure a JWT is returned when a JSON accept header is sent

  Calls POST Consents Endpoint
  Expects 201 - Validate Response
  Calls GET Consents Endpoint with a JSON accept header
  Expects 200 or 406
  If a 200 is returned, ensure it is a JWT

**Summary (PT):**

Garanta que um JWT seja retornado quando um header accept JSON for enviado

  Chame o endpoint POST Consents
  Espere 201 - Valide a resposta
  Chame o endpoint GET Consents com um accept header JSON
  Espere 200 ou 406
  Se um 200 for retornado, garanta que seja um JWT

### payments_api_consents_rejection-reason_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure the correct rejectionReason is returned whe the consent is rejected in different scenarios

  1. 1. Ensure consent is rejected when the same account is sent on creditor and debtor account
  Call POST consent with the same info on creditorAccount and debtorAccount
  Call the POST Consents endpoints using token issued via client_credentials grant
  Expects 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message
  If no errors are found:
  Expects 201 - Validate response
  Redirects the user
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is CONTAS_ORIGEM_DESTINO_IGUAIS
  2. 2. Ensure consent is rejected when the user rejects it manually
  Call POST consent with valid payload
  Expects 201 - Validate response
  Redirects the user to reject the consent
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is REJEITADO_USUARIO
  3. 3. Ensure consent is rejected when the authorization time expires. This step will take 5 minutes to run.
  Call POST consent with the expirationDateTime as creationDateTime + 5 minutes
  Expects 201 - Validate response
  Set the conformance suite to wait 5 minutes
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO

**Summary (PT):**

Garanta que o rejectionReason correto seja retornado quando o consentimento for rejeitado em diferentes cenários

  1. 1. Garanta que o consentimento seja rejeitado quando a mesma conta for enviada na conta do recebedor e na conta do pagador
  Chame o POST consent com a mesma informação em creditorAccount e debtorAccount
  Chame os endpoints POST Consents usando o token emitido via grant client_credentials
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Se nenhum erro for encontrado:
  Espere 201 - Valide a resposta
  Redirecione o usuário
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é CONTAS_ORIGEM_DESTINO_IGUAIS
  2. 2. Garanta que o consentimento seja rejeitado quando o usuário o rejeitar manualmente
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Redirecione o usuário para rejeitar o consentimento
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é REJEITADO_USUARIO
  3. 3. Garanta que o consentimento seja rejeitado quando o tempo de autorização expirar. Esta etapa levará 5 minutos para ser executada.
  Chame o POST consent com a expirationDateTime como creationDateTime + 5 minutos
  Espere 201 - Valide a resposta
  Configure o conformance suite para aguardar 5 minutos
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é TEMPO_EXPIRADO_AUTORIZACAO

### payments_api_recurring-payments-consent-limit_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for recurring payments cannot be created if it exceeds the consent limit rules

  Calculate the maximum allowed payment date as D + 2 calendar years
  Call the POST Consents endpoints with schedule.daily.quantity set as 5 and schedule.daily.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Expects 422 - DATA_PAGAMENTO_INVALIDA
  Call the POST Consents endpoints with schedule.weekly.dayOfWeek set as SEGUNDA_FEIRA, schedule.weekly.quantity set as 5 and schedule.weekly.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Expects 422 - DATA_PAGAMENTO_INVALIDA
  Call the POST Consents endpoints with schedule.monthly.dayOfMonth set as 01, schedule.monthly.quantity set as 3 and schedule.monthly.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Expects 422 - DATA_PAGAMENTO_INVALIDA
  Call the POST Consents endpoints with schedule.custom.dates containing one valid date and another date after D + 2 years
  Expects 422 - DATA_PAGAMENTO_INVALIDA
  Call the POST Consents endpoints with 2 identical items at schedule.custom.dates field, set as D+1 and D+1
  Expects 422 - PARAMETRO_INVALIDO
  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+10 and schedule.daily.quantity as 61
  Expects 422 - PARAMETRO_INVALIDO
  Call the POST Consents endpoints with the schedule.weekly.dayOfWeek field set as SEGUNDA_FEIRA, schedule.weekly.startDate field set as D+10 and schedule.weekly.quantity as 61
  Expects 422 - PARAMETRO_INVALIDO

**Summary (PT):**

Garanta que o consentimento de recurring payments não possa ser criado se exceder as regras de limite do consentimento

  Calcule a data máxima permitida para pagamento como D + 2 anos corridos
  Chame o endpoint POST Consents com schedule.daily.quantity definido como 5 e schedule.daily.startDate calculado de forma que o último pagamento agendado ocorra após D + 2 anos
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  Chame o endpoint POST Consents com schedule.weekly.dayOfWeek definido como SEGUNDA_FEIRA, schedule.weekly.quantity definido como 5 e schedule.weekly.startDate calculado de forma que o último pagamento agendado ocorra após D + 2 anos
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  Chame o endpoint POST Consents com schedule.monthly.dayOfMonth definido como 01, schedule.monthly.quantity definido como 3 e schedule.monthly.startDate calculado de forma que o último pagamento agendado ocorra após D + 2 anos
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  Chame o endpoint POST Consents com schedule.custom.dates contendo uma data válida e outra data após D + 2 anos
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  Chame o endpoint POST Consents com 2 itens idênticos no campo schedule.custom.dates, definidos como D+1 e D+1
  Espere 422 - PARAMETRO_INVALIDO
  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+10 e schedule.daily.quantity como 61
  Espere 422 - PARAMETRO_INVALIDO
  Chame o endpoint POST Consents com o campo schedule.weekly.dayOfWeek definido como SEGUNDA_FEIRA, o campo schedule.weekly.startDate definido como D+10 e schedule.weekly.quantity como 61
  Espere 422 - PARAMETRO_INVALIDO

### payments_api_recurring-payments-custom-core_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
  Expects 201 - Validate response and ensure presence of the x-v header with version 5.0.0
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call GET /pix/payments/{paymentId}
  Expect Payment Scheduled (SCHD) - Validate Response
  Call GET /consents/{consentId}/pix/payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados possa ser realizado e que o pagamento seja agendado com sucesso

  Chame o endpoint POST Consents com o campo schedule.custom.dates definido como D+1, D+7, D+32, D+129 e D+500
  Espere 201 - Valide a resposta e garanta a presença do header x-v com a versão 5.0.0
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame GET /pix/payments/{paymentId}
  Espere Pagamento Agendado (SCHD) - Valide a resposta
  Chame GET /consents/{consentId}/pix/payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta

### payments_api_recurring-payments-unhappy-date-adjustment_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is not successfully scheduled when its due date is the 31st, and the dates are not adjusted accordingly

  Call the POST Consents endpoints with the schedule.monthly.dayOfMonth field set as 31, schedule.monthly.startDate field set as D+1, and schedule.monthly.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them, ensuring the day for the first payment is the next day 31 and not the startDate. When dealing with months that do not have a 31st, send the date as the previous day.
  Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call GET Consent
  Expects 200 - Validate if status is "CONSUMED" and validate response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento não seja agendado com sucesso quando sua data de vencimento for o dia 31, e as datas não forem ajustadas adequadamente

  Chame os endpoints POST Consents com o campo schedule.monthly.dayOfMonth definido como 31, o campo schedule.monthly.startDate definido como D+1, e schedule.monthly.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Pagamentos, usando o endToEndId apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 31 e não a startDate. Ao lidar com meses que não têm um dia 31, envie a date como o dia anterior.
  Espere 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame GET Consent
  Espere 200 - Valide se o status é "CONSUMED" e valide a resposta

### payments_api_recurring-payments-wrong-amount_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is not successfully scheduled when the amount from one of the payments does not match the consent.

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate wth the e2eid but onf of the payments with a different amount
  Expects 201 or 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  If 201 is returned:
    Poll the Get Payments endpoint with one of the PaymentID Created while payment status is RCVD
    Expects 200 with a RJCT status, and rejectionReason as PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call GET Consent
  Expects 200 - Validate if status is "CONSUMED" and validate response

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento não seja agendado com sucesso quando o amount de um dos pagamentos não corresponder ao consentimento.

  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+1 e schedule.daily.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Pagamentos, usando o e2eid apropriado mas com um dos pagamentos com um amount diferente
  Espere 201 ou 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Se 201 for retornado:
    Consulte o endpoint Get Payments com um dos PaymentID criados enquanto o status do pagamento for RCVD
    Espere 200 com um status RJCT, e rejectionReason como PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame GET Consent
  Espere 200 - Valide se o status é "CONSUMED" e valide a resposta

### payments_api_recurring-payments-wrong-custom-quantity_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure that consent for custom recurring payments can't be carried out is the number of payments is lower than permitted

  Call the POST Consents endpoints with 1 item at schedule.custom.dates field set as D+1
  Expects 422 - PARAMETRO_INVALIDO

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados não possa ser realizado se o número de pagamentos for inferior ao permitido

  Chame o endpoint POST Consents com 1 item no campo schedule.custom.dates definido como D+1
  Espere 422 - PARAMETRO_INVALIDO

### payments_api_unmatching-loggedUser_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

Ensure the consent is REJECTED if the authorisation is performed by a LoggedUser that differs from the one provided in consent creation.

For this test, the tester is expected to log in using information belonging to a different cpf during redirection.

  Call the POST consents endpoint with loggedUser as the one informed in the config.
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirects the user to authorize the created consent - Expect Failure
  Call the GET consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is REJECTED, ensure that rejectionReason.code is AUTENTICACAO_DIVERGENTE

**Summary (PT):**

Garanta que o consentimento seja REJECTED se a autorização for realizada por um LoggedUser diferente do fornecido na criação do consentimento.

Para este teste, espera-se que o testador faça login usando informações pertencentes a um cpf diferente durante o redirecionamento.

  Chame o endpoint POST consents com loggedUser como o informado na configuração.
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento criado - Espere a falha
  Chame o endpoint GET consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja REJECTED, garanta que o rejectionReason.code seja AUTENTICACAO_DIVERGENTE

### payments_api_preflight_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):** Pre-flight checks will validate the consentUrl along with the loggedUser and debtorAccount, the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. Then, an SSA will be generated using the Open Banking Brasil Directory. Finally, it will verify if the consent version on configuration is set to v5.

**Summary (PT):** As verificações de pre-flight validarão a consentUrl junto com o loggedUser e o debtorAccount, o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Em seguida, uma SSA será gerada usando o diretório Open Banking Brasil. Por fim, verificará se a versão do consentimento na configuração está definida como v5.

### payments_api_pixscheduling-endtoend-unhappy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Conformance Suite

**Test Plan:** payments_test-plan_v5

**Summary (EN):**

This test is scheduled payments test, which will break the defined rules for the EndToEndID field, which should be sent with a time on the day of the payment and an hour value equal to 15 UTC

  Create consent with request payload with both the schedule.single.date field set as D+1
  Call the POST Consents endpoints
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED" and validate response
  Calls the POST Payments Endpoint with E2EID set for future date but with hour as 01 instead of 15
  Expects 422 - with error PARAMETRO_INVALIDO - Validate Response

**Summary (PT):**

Este é um teste de pagamentos agendados, que quebrará as regras definidas para o campo EndToEndID, que deve ser enviado com um horário no dia do pagamento e um valor de hora igual a 15 UTC

  Crie o consentimento com o payload da requisição com o campo schedule.single.date definido como D+1
  Chame os endpoints POST Consents
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com E2EID definido para data futura mas com a hora como 01 em vez de 15
  Espere 422 - com o erro PARAMETRO_INVALIDO - Valide a resposta

### payments_api_qrdn-with-qres-code_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - QRDN - Conformance Suite

**Test Plan:** payments-qrdn_test-plan_v5

**Summary (EN):**

Ensure that payment fails when the localInstrument is QRDN but the qrcode is a QRES (Reference Error 2.2.2.8)

  Call POST Consent with localInstrument as QRDN but the “qrcode” field with a valid static QRcode
  Expects 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error message
  If no errors are identified:
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if Status is REJECTED and rejectionReason is QRCODE_INVALIDO

**Summary (PT):**

Garanta que o pagamento falhe quando o localInstrument é QRDN mas o qrcode é um QRES (Erro de Referência 2.2.2.8)

  Chame POST Consent com localInstrument como QRDN mas o campo "qrcode" com um QRcode estático válido
  Espere 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro
  Se nenhum erro for identificado:
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o Status é REJECTED e rejectionReason é QRCODE_INVALIDO

### payments_api_qrdn-code-enforcement_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - QRDN - Conformance Suite

**Test Plan:** payments-qrdn_test-plan_v5

**Summary (EN):**

Ensure a QR code is required when the local instrument is QRDN

  Create consent with “localInstrument” as QRDN, but no “qrcode” in the payload
  Expects 422 PARAMETRO_NAO_INFORMADO
  Validate Error response
  Ensure ibgeTownCode is mandatory for QRDN with COBV.
  Call the POST Consents with localInstrument = QRDN and a qrCode URL representing a COBV, but omitting the field /data/payment/ibgeTownCode
  Expects 422 DETALHE_PAGAMENTO_INVALIDO
  Validate Error response

**Summary (PT):**

Garanta que um QR code seja exigido quando o local instrument é QRDN

  Crie o consentimento com "localInstrument" como QRDN, mas sem "qrcode" no payload
  Espere 422 PARAMETRO_NAO_INFORMADO
  Valide a resposta de erro
  Garanta que ibgeTownCode seja obrigatório para QRDN com COBV.
  Chame o POST Consents com localInstrument = QRDN e uma URL de qrCode representando um COBV, mas omitindo o campo /data/payment/ibgeTownCode
  Espere 422 DETALHE_PAGAMENTO_INVALIDO
  Valide a resposta de erro

### payments_api_qrdn-good-proxy_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - QRDN - Conformance Suite

**Test Plan:** payments-qrdn_test-plan_v5

**Summary (EN):**

Ensures payment reaches an accepted state when a valid QRDN is sent. Additionally, checks if POST consent is Rejected when QRDN is reused.

The Dynamic QRCode must be created by the organisation by using the PIX Tester environment and all the creditor details must be aligned with what is supplied on the config fields.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST Consents with user provided QRDN
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint - Send the CNPJ Initiator provided by the user and Create the E2EID using the CNPJ Initiator
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP, or ACPD (Validate only the first call)
  Expects Accepted state (ACSC) - Validate Response
  Call POST Consent with the same QRDN
  Expects 422 - DETALHE_PAGAMENTO_INVALIDO
  Validate Error message
  If no errors are identified:
  Expects 201 - Validate response
  Redirects the user
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is QRCODE_INVALIDO

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando um QRDN válido é enviado. Adicionalmente, verifica se o POST consent é Rejeitado quando o QRDN é reutilizado.

O QRCode Dinâmico deve ser criado pela organização usando o ambiente PIX Tester e todos os detalhes do recebedor devem estar alinhados com o que é fornecido nos campos de configuração.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST Consents com o QRDN fornecido pelo usuário
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o Endpoint POST Payments - Envie o CNPJ do Iniciador fornecido pelo usuário e Crie o E2EID usando o CNPJ do Iniciador
  Espere 201 - Valide a resposta
  Consulte o endpoint GET Payments com o PaymentID Criado enquanto o status do pagamento for RCVD, ACCP ou ACPD (Valide apenas a primeira chamada)
  Espere o estado Accepted (ACSC) - Valide a resposta
  Chame POST Consent com o mesmo QRDN
  Espere 422 - DETALHE_PAGAMENTO_INVALIDO
  Valide a mensagem de erro
  Se nenhum erro for identificado:
  Espere 201 - Valide a resposta
  Redirecione o usuário
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é QRCODE_INVALIDO

### payments_api_timezone_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Timezone - Conformance Suite

**Test Plan:** payments-timezone_test-plan_v5

**Summary (EN):**

Ensure payment reaches an accepted state when executed between 9pm UTC-3 and 11:59pm UTC-3. To ensure that the server can process the the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST consent with valid payload
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with a valid EndToEndID
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando executado entre 21h UTC-3 e 23:59 UTC-3. Para garantir que o servidor possa processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23:59 UTC-3

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com um EndToEndID válido
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### payments_api_consent-bulk-cancel_negative_timezone_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Timezone - Conformance Suite

**Test Plan:** payments-timezone_test-plan_v5

**Summary (EN):**

Ensure the bulk-cancel endpoint accepts requests that do not violate the SCHD-only rule or the time window, returns 202, and does cancel four out of five payment.

Timezone Scenario: This test needs to be executed after 22:00 (UTC-3)

  Call POST /consents with schedule.daily.startDate as D+1 and schedule.daily.quantity as 5
  Expects 201 - Validate response
  Redirect the user to authorize the created consent
  Call GET /consents/{consentId}
  Expects 200 - Validate status is "AUTHORISED"
  Call POST /pix/payments once, sending a batch array (data[]) with 5 items, all referencing the same consentId, each with a distinct endToEndId
  Expects 201 - Validate response
  Poll GET /pix/payments/{paymentId} for all 5 payments while status is RCVD/PDNG/ACCP
  Call GET /consents/{consentId}/pix/payments sending required query parameters startDate and endDate
  Expects 200 - Validate no item changed to CANC; all 5 remain SCHD
  Call PATCH /consents/{consentId}/pix/payments (bulk cancel)
  Expects 202 - no body
  Poll GET /consents/{consentId}/pix/payments (required query parameters; inclusive startDate/endDate) for up to 5 minutes while the response is 200 and more than one payment status is SCHD
  Expects 200 - Validate that the payment for D+1 remained as SCHD; all others four payments(D+2…D+5) must be with status = "CANC"

**Summary (PT):**

Garanta que o endpoint de cancelamento em massa aceita requisições que não violam a regra de apenas SCHD nem a janela de tempo, retorna 202, e de fato cancela quatro de cinco pagamentos.

Cenário de Fuso Horário: Este teste precisa ser executado após as 22:00 (UTC-3)

  Chame POST /consents com schedule.daily.startDate como D+1 e schedule.daily.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET /consents/{consentId}
  Espere 200 - Valide que o status é "AUTHORISED"
  Chame POST /pix/payments uma vez, enviando um array de lote (data[]) com 5 itens, todos referenciando o mesmo consentId, cada um com um endToEndId distinto
  Espere 201 - Valide a resposta
  Consulte GET /pix/payments/{paymentId} para todos os 5 pagamentos enquanto o status for RCVD/PDNG/ACCP
  Chame GET /consents/{consentId}/pix/payments enviando os parâmetros de query obrigatórios startDate e endDate
  Espere 200 - Valide que nenhum item mudou para CANC; todos os 5 permanecem SCHD
  Chame PATCH /consents/{consentId}/pix/payments (cancelamento em massa)
  Espere 202 - sem corpo
  Consulte GET /consents/{consentId}/pix/payments (parâmetros de query obrigatórios; startDate/endDate inclusivos) por até 5 minutos enquanto a resposta for 200 e mais de um pagamento tiver status SCHD
  Espere 200 - Valide que o pagamento de D+1 permaneceu como SCHD; todos os outros quatro pagamentos (D+2…D+5) devem estar com status = "CANC"

### payments_api_multiple-consents-timezone-conditional_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Timezone - Conformance Suite

**Test Plan:** payments-timezone_test-plan_v5

**Summary (EN):**

This test module should be executed only by institutions that currently support consents with multiple accounts, in case the institution does not support this feature the ‘Payment consent - Logged User CPF - Multiple Consents Test' and 'Payment consent - Business Entity CNPJ - Multiple Consents Test’ should be left empty, which in turn will make the test return a SKIPPED

This test module will evaluate if the consent for multiple consents is rejected when not approved by the end of the day.

  Validates if the user has provided the field "Payment consent - Logged User CPF - Multiple Consents Test". If field is not provided the whole test scenario must be SKIPPED
  Set the payload to be customer business if Payment consent - Business Entity CNPJ - Multiple Consents Test was provided. If left blank, it should be customer personal
  Creates consent request_body with valid email proxy (cliente-a00001@pix.bcb.gov.br) and its standardized payload, set the 'Payment consent - Logged User CPF - Multiple Consents Test' on the loggedUser identification field, Debtor account should not be sent
  Call the POST Consents API, sending the schedule.single.date as D+1
  Expects 201 - Validate that the response_body is in line with the specifications
  Redirects the user to authorize the created consent - Expect Successful Authorization
  Calls the GET Consents Endpoint
  Expects 200 - Check the status is “PARTIALLY_ACCEPTED” and validate the response
  Check if localTime is between 23h30 and 23h59, if not the test should fail
  Set the conformance suite to sleep until 00:00
  Calls the GET Consents Endpoint
  Expects 200 - Validate response - Check if Status is REJECTED and rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO

**Summary (PT):**

Este módulo de teste deve ser executado apenas por instituições que atualmente suportam consentimentos com múltiplas contas; caso a instituição não suporte essa funcionalidade, os campos 'Payment consent - Logged User CPF - Multiple Consents Test' e 'Payment consent - Business Entity CNPJ - Multiple Consents Test' devem ser deixados vazios, o que por sua vez fará com que o teste retorne SKIPPED

Este módulo de teste avaliará se o consentimento para múltiplos consentimentos é rejeitado quando não for aprovado até o final do dia.

  Valide se o usuário forneceu o campo "Payment consent - Logged User CPF - Multiple Consents Test". Se o campo não for fornecido, todo o cenário de teste deve ser SKIPPED
  Defina o payload como customer business se o teste Payment consent - Business Entity CNPJ - Multiple Consents Test foi fornecido. Se deixado em branco, deve ser customer personal
  Crie o request_body do consentimento com proxy de e-mail válido (cliente-a00001@pix.bcb.gov.br) e seu payload padronizado, defina o 'Payment consent - Logged User CPF - Multiple Consents Test' no campo de identificação loggedUser, a conta do Debtor não deve ser enviada
  Chame a API POST Consents, enviando a schedule.single.date como D+1
  Espere 201 - Valide que o corpo da resposta está de acordo com as especificações
  Redirecione o usuário para autorizar o consentimento criado - Espere autorização bem-sucedida
  Chame o endpoint GET Consents
  Espere 200 - Verifique se o status é “PARTIALLY_ACCEPTED” e valide a resposta
  Verifique se o localTime está entre 23h30 e 23h59, caso não esteja o teste deve falhar
  Configure o conformance suite para aguardar até 00:00
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta - Verifique se o Status é REJECTED e rejectionReason é TEMPO_EXPIRADO_AUTORIZACAO

### payments_api_recurring-payments-patch_timezone_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Timezone - Conformance Suite

**Test Plan:** payments-timezone_test-plan_v5

**Summary (EN):**

Ensure that the PATCH endpoints can successfully cancel payments, depending on the type of cancellation being executed

Timezone Scenario: This test needs to be executed before 22:00 (UTC-3).

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expect Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH PaymentId Endpoint with the first PaymentID
  Expect 200 - Check if status is CANC, and cancellation reason is CANCELADO_AGENDAMENTO. Check if cancelledFrom is INICIADORA
  Call the GET Payments for the 4 Payments left
  Expect Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH /consents/{consentId}/pix/payments Endpoint
  Expect 202
  Call the GET Payments for the 5 Payments
  Expect Payment Cancelled in all of them (CANC) - Validate Response

**Summary (PT):**

Garanta que os endpoints PATCH possam cancelar pagamentos com sucesso, dependendo do tipo de cancelamento sendo executado

Cenário de Fuso Horário: Este teste precisa ser executado antes das 22:00 (UTC-3).

  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+1 e schedule.daily.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o endpoint PATCH PaymentId com o primeiro PaymentID
  Espere 200 - Verifique se o status é CANC, e o motivo do cancelamento é CANCELADO_AGENDAMENTO. Verifique se cancelledFrom é INICIADORA
  Chame o GET Payments para os 4 Pagamentos restantes
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o endpoint PATCH /consents/{consentId}/pix/payments
  Espere 202
  Chame o GET Payments para os 5 Payments
  Espere Pagamento Cancelado em todos eles (CANC) - Valide a resposta

### payments_api_pix-consents-multi-authorization-permission_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Withdraw - Conformance Suite

**Test Plan:** payments-withdraw_test-plan_v5

**Summary (EN):**

This test requires a static QR code generated by Pix Tester, which MUST contain an FSS and a value, and may or may not contain a txId.

This test module should be executed only by institutions that currently support account consents with multiple authorization levels. In case the institution does not support this feature, the 'Payment consent - Logged User CPF - Multiple Consents Test' and 'Payment consent - Business Entity CNPJ - Multiple Consents Test' fields should be left empty, which in turn will make the test return a SKIPPED.

This test module validates that the consent is rejected with PERMISSAO_INSUFICIENTE when an account that requires full approval powers for consent authorization is used.

Validates if the user has provided the field 'Payment consent - Logged User CPF - Multiple Consents Test' or 'Payment consent - Business Entity CNPJ - Multiple Consents Test'. If neither field is provided the whole test scenario must be SKIPPED

  Set the payload loggedUser/businessEntity using the provided multiple consents CPF/CNPJ
  Call POST /consents with purpose = WITHDRAW
  Expects 201
  Redirects the user to authorize the created consent
  Call the GET Consents endpoint with the consentId created - Expects 200
  If the status is REJECTED, check rejectionReason.code "PERMISSAO_INSUFICIENTE" and validate the response
  If the status is PARTIALLY_ACCEPTED, poll the GET Consents endpoint with the same consentId, waiting for the status to be changed to REJECTED with rejectionReason.code "PERMISSAO_INSUFICIENTE". Validate the response

**Summary (PT):**

Este teste requer um QR code estático gerado pelo Pix Tester, que DEVE conter um FSS e um valor, e pode ou não conter um txId.

Este módulo de teste deve ser executado apenas por instituições que atualmente suportam consentimentos de conta com múltiplos níveis de autorização. Caso a instituição não suporte esse recurso, os campos 'Payment consent - Logged User CPF - Multiple Consents Test' e 'Payment consent - Business Entity CNPJ - Multiple Consents Test' devem ser deixados vazios, o que por sua vez fará o teste retornar SKIPPED.

Este módulo de teste valida que o consentimento é rejeitado com PERMISSAO_INSUFICIENTE quando uma conta que requer poderes de aprovação total para autorização de consentimento é usada.

Valide se o usuário forneceu o campo 'Payment consent - Logged User CPF - Multiple Consents Test' ou 'Payment consent - Business Entity CNPJ - Multiple Consents Test'. Se nenhum dos campos for fornecido, todo o cenário de teste deve ser SKIPPED

  Defina o payload loggedUser/businessEntity usando o CPF/CNPJ de múltiplos consentimentos fornecido
  Chame POST /consents com purpose = WITHDRAW
  Espere 201
  Redirecione o usuário para autorizar o consentimento criado
  Chame o endpoint GET Consents com o consentId criado - Espere 200
  Se o status for REJECTED, verifique rejectionReason.code "PERMISSAO_INSUFICIENTE" e valide a resposta
  Se o status for PARTIALLY_ACCEPTED, consulte o endpoint GET Consents com o mesmo consentId, aguardando o status mudar para REJECTED com rejectionReason.code "PERMISSAO_INSUFICIENTE". Valide a resposta

### payments_api_pix-withdraw-qres_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Withdraw - Conformance Suite

**Test Plan:** payments-withdraw_test-plan_v5

**Summary (EN):**

This test requires a static QR code generated by Pix Tester, which MUST contain an FSS and a value, and may or may not contain a txId.

Ensure a Pix Saque payment reaches an accepted state when the consent payload contains a withdraw object and the payment.amount strictly matches the withdraw value.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST Consents with user provided QRES containing the withdraw details
  Expects 201 - Validate Response is status "AWAITING_AUTHORISATION"
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments Endpoint with user provided QRES containing the withdraw details
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP, or ACPD
  Expects Accepted state (ACSC) - Validate Response

**Summary (PT):**

Este teste requer um QR code estático gerado pelo Pix Tester, que DEVE conter um FSS e um valor, e pode ou não conter um txId.

Garanta que um pagamento Pix Saque atinge um estado aceito quando o payload do consentimento contém um objeto withdraw e o payment.amount corresponde estritamente ao valor do saque.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST Consents com o QRES fornecido pelo usuário contendo os detalhes do saque
  Espere 201 - Valide que a resposta tem status "AWAITING_AUTHORISATION"
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments com o QRES fornecido pelo usuário contendo os detalhes do saque
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP, ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta

### payments_api_pix-withdraw-invalid-amount_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Withdraw - Conformance Suite

**Test Plan:** payments-withdraw_test-plan_v5

**Summary (EN):**

Ensure POST Consent is rejected when payment.amount is not equal to the withdraw value, violating the strict Pix Saque business rule where the total payment amount must consist exclusively of the withdraw value.

This test requires a static QR code generated by Pix Tester, which MUST contain an FSS and a value, and may or may not contain a txId.

  Call POST Consents with the QRES configured for Pix Saque, but sending a payment.amount equals the QR code value + 1
  Expects 201 or 422
  If 422 - Validate Error message - DETALHE_PAGAMENTO_INVALIDO
  If 201 - Validate Response
  Redirects the user
  Ensure an error is returned and that the authorization code was not sent back
  Call GET Consent
  Expects 200 - Validate if status is "REJECTED" and rejectionReason is VALOR_INVALIDO

**Summary (PT):**

Garanta que o POST Consent seja rejeitado quando payment.amount não é igual ao valor do saque, violando a regra de negócio estrita de Pix Saque onde o valor total do pagamento deve consistir exclusivamente no valor do saque.

Este teste requer um QR code estático gerado pelo Pix Tester, que DEVE conter um FSS e um valor, e pode ou não conter um txId.

  Chame POST Consents com o QRES configurado para Pix Saque, mas enviando um payment.amount igual ao valor do QR code + 1
  Espere 201 ou 422
  Se 422 - Valide a mensagem de erro - DETALHE_PAGAMENTO_INVALIDO
  Se 201 - Valide a resposta
  Redirecione o usuário
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET Consent
  Espere 200 - Valide se o status é "REJECTED" e rejectionReason é VALOR_INVALIDO

### payments_api_pix-withdraw-change-invalid-date_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Withdraw - Conformance Suite

**Test Plan:** payments-withdraw_test-plan_v5

**Summary (EN):**

This test requires a static QR code generated by Pix Tester, which MUST contain an FSS and a value, and may or may not contain a txId.

Ensure an error is returned when creating a Pix Saque consent with a payment date of D+1 (Scheduling not allowed).

  Create consent for withdraw with date D+1
  Call POST Consents with user provided QRES containing the withdraw object and a payment date set to D+1
  Expects 422 - DATA_PAGAMENTO_INVALIDA - Validate Response

**Summary (PT):**

Este teste requer um QR code estático gerado pelo Pix Tester, que DEVE conter um FSS e um valor, e pode ou não conter um txId.

Garanta que um erro seja retornado ao criar um consentimento de Pix Saque com data de pagamento D+1 (Agendamento não permitido).

  Crie consentimento para saque com data D+1
  Chame POST Consents com o QRES fornecido pelo usuário contendo o objeto withdraw e uma data de pagamento definida como D+1
  Espere 422 - DATA_PAGAMENTO_INVALIDA - Valide a resposta

### payments_api_pix-withdraw-exceeds-limit_test-module_v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Payments API - v5.0.0 - Withdraw - Conformance Suite

**Test Plan:** payments-withdraw_test-plan_v5

**Summary (EN):**

Test must be executed from 06am to 8pm.

Ensure that the payment authorization is rejected by the Payer's PSP when the requested withdrawal amount exceeds the regulatory operational limits for Pix withdrawals (R$ 3,000.00 during the day, R$ 1,000.00 at night) and allow the amount to be changed when the QR Code supports it.

This test requires two dynamic QR Code generated by Pix Tester and configured with valor.retirada.saque.modalidadeAlteracao = 1 and having the same value for FSS claim ("prestadorDoServicoDeSaque").

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Using one of the provided QRDN, Call POST /consents with purpose = WITHDRAW and payment.amount = BRL 1500
  Expect 201 - Validate status = AWAITING_AUTHORISATION
  Redirect the user to authorise the consent
  Call GET /consents - Expect 200 - Validate Status = AUTHORISED
  Call POST /pix/payments with the same QRDN sent at previous consent request and setting the payment.amount = 1500 - Expect 201
  Poll the GET /pix/payments/{paymentId} while payment status in RCVD,PDNG,ACCP,ACPD - Expect ACSC
  Using the other QRDN, Call POST /consents with purpose = WITHDRAW and payment.amount = BRL 1501
  Expect 201 - Validate status = AWAITING_AUTHORISATION
  Redirect the user to authorise the consent
  Ensure an error is returned and that the authorization code was not sent back
  Call GET /consents - Expect 200 - Validate Status = REJECTED and rejectionReason.code = VALOR_ACIMA_LIMITE

**Summary (PT):**

O teste deve ser executado das 06h às 20h.

Garanta que a autorização de pagamento seja rejeitada pelo PSP do Pagador quando o valor de saque solicitado excede os limites operacionais regulatórios para saques Pix (R$ 3.000.00 durante o dia, R$ 1.000.00 à noite) e permita que o valor seja alterado quando o QR Code suportar.

Este teste requer dois QR Code dinâmicos gerados pelo Pix Tester e configurados com valor.retirada.saque.modalidadeAlteracao = 1 e tendo o mesmo valor para a claim FSS ("prestadorDoServicoDeSaque").

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Usando um dos QRDN fornecidos, chame POST /consents com purpose = WITHDRAW e payment.amount = BRL 1500
  Espere 201 - Valide o status = AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame GET /consents - Espere 200 - Valide Status = AUTHORISED
  Chame POST /pix/payments com o mesmo QRDN enviado na requisição de consentimento anterior e definindo payment.amount = 1500 - Espere 201
  Consulte o GET /pix/payments/{paymentId} enquanto o status do pagamento estiver em RCVD,PDNG,ACCP,ACPD - Espere ACSC
  Usando o outro QRDN, chame POST /consents com purpose = WITHDRAW e payment.amount = BRL 1501
  Espere 201 - Valide o status = AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Garanta que um erro seja retornado e que o authorization code não tenha sido devolvido
  Chame GET /consents - Espere 200 - Valide Status = REJECTED e rejectionReason.code = VALOR_ACIMA_LIMITE
