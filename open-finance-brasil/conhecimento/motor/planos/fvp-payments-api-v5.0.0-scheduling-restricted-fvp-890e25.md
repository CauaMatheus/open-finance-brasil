# FVP-Payments-API-v5.0.0-Scheduling-Restricted-FVP

Fonte: `wiki/uploads/c757e526e5bd8b8b2b7df6444cfd2c10/FVP-Payments-API-v5.0.0-Scheduling-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

### payments_api_scheduled-pix-verification_1-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Payments API - v5.0.0 - Scheduling - Restricted FVP

**Test Plan:** fvp-payments-e2e_restricted_test-plan-v5

**Summary (EN):**

Ensure two payments are scheduled and store information necessary for the verification test.

  Call the POST Consents endpoint with the schedule.daily field set quantity as 2, startDate as D+1 and amount as 1.00 BRL.
  Expects 201 - Validate response
  Redirect the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if the status is "AUTHORISED" and validate response
  Call the POST Payments Endpoint for the 2 Payments with date as D+1 and D+2, using the appropriate endToEndId and amount as 1.00 BRL.
  Expects 201 - Validate Response
  Poll the GET Payments {PaymentID} endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Expect 200 - Validate Response and ensure status is SCHD in both of them
  Schedule payments_api_scheduled-pix-verification_2-2_test-module_v5 for this Auth Server ID, for D+3 at 5AM BRT, saving the consentID, paymentIDs and refreshToken

**Summary (PT):**

Garanta que dois pagamentos estejam agendados e armazene as informações necessárias para o teste de verificação.

  Chame o endpoint POST Consents com o campo schedule.daily quantity como 2, startDate como D+1 e amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments para os 2 Pagamentos com date como D+1 e D+2, usando o endToEndId apropriado e o amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments {PaymentID} para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Espere 200 - Valide a resposta e garanta que o status seja SCHD em ambos
  Agende payments_api_scheduled-pix-verification_2-2_test-module_v5 para este Auth Server ID, para D+3 às 5h (horário de Brasília), salvando o consentID, os paymentIDs e o refreshToken

### payments_api_scheduled-pix-verification_2-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Payments API - v5.0.0 - Scheduling - Restricted FVP

**Test Plan:** fvp-payments-e2e_restricted_test-plan-v5

**Summary (EN):**

Ensure scheduled payments are successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
  Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.

**Summary (PT):**

Garanta que os pagamentos agendados sejam executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET payments/{paymentId} para os 2 pagamentos com os paymentIds armazenados e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status do pagamento seja ACSC, e a data do pagamento esteja definida para antes de hoje em ambos os pagamentos.
