# FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Scheduling-Restricted-FVP

Fonte: `wiki/uploads/4c6c7fdc96ba1f14da4de66cbf79c027/FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Scheduling-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

### automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary for the verification test.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment esteja agendado e armazene as informações necessárias para o teste de verificação.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como FALSE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 para este Auth Server ID, para D+3 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is ACSC, and the payment date is set to before today

**Summary (PT):**

Garanta que o recurring-payment agendado tenha sido executado, verificando que seu status é ACSC. Nenhum retry é realizado neste teste.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted seja FALSE, nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja ACSC, e a data do pagamento esteja definida para antes de hoje

### automatic-payments_api_automatic-pix-scheduling-retry_1-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary to run a retry test.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as TRUE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1 for this Auth Server ID, for D+2 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment seja agendado e armazene as informações necessárias para executar um teste de retry.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como TRUE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1 para este Auth Server ID, para D+2 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
  Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
  Expect a 200 response - Validate the response and extract its fields.
  Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
  Schedule the automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que o pagamento agendado original tenha falhado e que uma nova tentativa de pagamento tenha sido agendada. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja RJCT, e a data do pagamento esteja definida para hoje. Se não houver exatamente um pagamento com status RJCT, interrompa o teste.
  Chame o endpoint GET recurring-payments {recurringPaymentId} para buscar os dados do pagamento original.
  Espere uma resposta 200 - Valide a resposta e extraia seus campos.
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh token armazenado
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste.
  Agende o automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 para o mesmo Authorization Server ID, para ser executado em D+1 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

This test ensures the new payment retry has been executed successfully. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, one of them with status RJCT, the other containing originalRecurringPaymentId equal to the first RJCT RecurringPaymentId, and its status is no longer SCHD, and the payment date is set to before today or today.
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test

**Summary (PT):**

Este teste garante que a nova tentativa de pagamento foi executada com sucesso. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, um deles com status RJCT e o outro contendo originalRecurringPaymentId igual ao RecurringPaymentId do primeiro RJCT, e que o seu status não esteja mais como SCHD, e que a data de pagamento esteja definida para antes de hoje ou para hoje.
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste

### automatic-payments_api_automatic-pix-scheduling-successful-retry_1-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary to run a retry test.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as TRUE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 for this Auth Server ID, for D+2 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment seja agendado e armazene as informações necessárias para executar um teste de retry.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como TRUE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 para este Auth Server ID, para D+2 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
  Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
  Expect a 200 response - Validate the response and extract its fields.
  Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
  Schedule the automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que o pagamento agendado original tenha falhado e que uma nova tentativa de pagamento tenha sido agendada. Este módulo de teste deve ser executado entre 21h00 e 23h59.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja RJCT, e a data do pagamento esteja definida para hoje. Se não houver exatamente um pagamento com status RJCT, interrompa o teste.
  Chame o endpoint GET recurring-payments {recurringPaymentId} para buscar os dados do pagamento original.
  Espere uma resposta 200 - Valide a resposta e extraia seus campos.
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh token armazenado
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste.
  Agende o automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 para o mesmo Authorization Server ID, para ser executado em D+1 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

This test ensures the new payment retry has been executed successfully. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, one of them with status RJCT, the other containing originalRecurringPaymentId equal to the first RJCT RecurringPaymentId, and its status is ACSC, and the payment date is set to before today or today.
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test

**Summary (PT):**

Este teste garante que a nova tentativa de pagamento foi executada com sucesso. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, um deles com status RJCT e o outro contendo originalRecurringPaymentId igual ao RecurringPaymentId do primeiro RJCT, e que o seu status esteja como ACSC, e que a data de pagamento esteja definida para antes de hoje ou para hoje.
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste
