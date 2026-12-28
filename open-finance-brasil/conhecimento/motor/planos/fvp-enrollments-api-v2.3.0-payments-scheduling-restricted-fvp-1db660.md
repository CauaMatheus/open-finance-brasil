# FVP-Enrollments-API-v2.3.0-Payments-Scheduling-Restricted-FVP

Fonte: `wiki/uploads/4fd5549fa88753c95c1ec15b538dddb6/FVP-Enrollments-API-v2.3.0-Payments-Scheduling-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

### enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no_redirect_payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure two payments are scheduled through No Redirect Journey and store information necessary for the verification test.

  GET an SSA from the Directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that dailyLimit and transactionLimit are 1 BRL
  Call the POST Consents endpoint with the schedule.daily field set quantity as 2, startDate as D+1 and amount as 1.00 BRL.
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key and sending the userHandle field as an empty string
  Expects 204
  Call GET Consent
  Expects 200 - Validate if the status is "AUTHORISED"
  Call the POST Payments Endpoint for the 2 Payments with date as D+1 and D+2, using the appropriate endToEndId and amount as 1.00 BRL, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
  Expects 201 - Validate Response
  Poll the GET Payments {PaymentID} endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 2 Payments
  Expect 200 - Validate Response and ensure status is SCHD in both of them
  Schedule enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 for this Auth Server ID, for D+3 at 5AM BRT, saving the consentID, paymentIDs and refreshToken

**Summary (PT):**

Garanta que dois pagamentos estejam agendados por meio da Jornada Sem Redirecionamento e armazene as informações necessárias para o teste de verificação.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que dailyLimit e transactionLimit sejam 1 BRL
  Chame o endpoint POST Consents com o campo schedule.daily quantity como 2, startDate como D+1 e amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível e enviando o campo userHandle como uma string vazia
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments para os 2 Pagamentos com date como D+1 e D+2, usando o endToEndId apropriado e o amount como 1.00 BRL, usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW e consentId com o ConsentID correspondente
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments {PaymentID} para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 2 Pagamentos
  Espere 200 - Valide a resposta e garanta que o status seja SCHD em ambos
  Agende o enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 para este Auth Server ID, para D+3 às 5h (horário de Brasília), salvando o consentID, os paymentIDs e o refreshToken

### enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no_redirect_payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure scheduled payments are successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
  Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.
  Call the PATCH Enrollments {EnrollmentID}
  Expects 204

**Summary (PT):**

Garanta que os pagamentos agendados sejam executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET payments/{paymentId} para os 2 pagamentos com os paymentIds armazenados e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status do pagamento seja ACSC, e a data do pagamento esteja definida para antes de hoje em ambos os pagamentos.
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204
