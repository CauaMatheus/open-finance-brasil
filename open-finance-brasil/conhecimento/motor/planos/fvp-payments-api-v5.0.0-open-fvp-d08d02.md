# FVP-Payments-API-v5.0.0-Open-FVP

Fonte: `wiki/uploads/1696eaf169959004f68f2e945835cdfa/FVP-Payments-API-v5.0.0-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### payments_api_fake-email-proxy_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure error when invalid email is sent as proxy

  Calls POST Consents Endpoint with invalid email as proxy, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Calls GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with invalid email as proxy
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA
  If 201 is returned:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP or ACPD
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
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP ou ACPD
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA

### fvp-payments_api_recurring-payments-custom-core_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH {consentId}
  Expects 202
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados possa ser realizado e que o pagamento seja agendado com sucesso

  Chame o endpoint POST Consents com o campo schedule.custom.dates definido como D+1, D+7, D+32, D+129 e D+500
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o PATCH {consentId}
  Espere 202
  Apague o client criado

### fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1 and D+2
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 2 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 2 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados possa ser realizado e que o pagamento seja agendado com sucesso

  Chame os endpoints POST Consents com o campo schedule.custom.dates definido como D+1 e D+2
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 2 Pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 2 Pagamentos
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Apague o client criado

### fvp-payments_api_recurring-payments-monthly-core_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is successfully scheduled even when its due date is the 31st, and the dates are adjusted accordingly

  Call the POST Consents endpoints with the schedule.monthly.dayOfMonth field set as 31, schedule.monthly.startDate field set as D+1, and schedule.monthly.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them, ensuring the day for the first payment is the next day 31 and not the startDate. Additionally, when dealing with months that do not have a 31st, send the date as the next day, which is the 1st of the next month.
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH {consentId}
  Expects 202
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento seja agendado com sucesso mesmo quando sua data de vencimento é o dia 31, e que as datas sejam ajustadas adequadamente

  Chame os endpoints POST Consents com o campo schedule.monthly.dayOfMonth definido como 31, o campo schedule.monthly.startDate definido como D+1, e schedule.monthly.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Payments, usando o endToEndId apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 31 e não a startDate. Além disso, ao lidar com meses que não têm dia 31, envie a date como o próximo dia, que é o dia 1º do mês seguinte.
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o PATCH {consentId}
  Espere 202
  Apague o client criado

### fvp-payments_api_recurring-payments-patch_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that the PATCH endpoints can successfully cancel payments, depending on the type of cancellation being executed

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expect 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expect 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expect 201 - Validate Response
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
  Delete the created client

**Summary (PT):**

Garanta que os endpoints PATCH possam cancelar pagamentos com sucesso, dependendo do tipo de cancelamento sendo executado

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
  Apague o client criado

### payments_api_no-debtor-account_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure the user is asked to select a debtor account when not provided in the request.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with no debtor account information, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Calls GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments
  Expects 201 - Validate message
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP or ACPD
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
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

Uma captura de tela deve ser enviada mostrando que é exibida ao usuário uma opção para selecionar uma conta.

### fvp-preflight-cert-check-payments-test-v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Make sure the brazilCpf has been provided
  Make sure a client_id has been generated on the DCR
  Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200
  Call the Directory participants endpoint for either Sandbox or Production, depending on the used platform
  Make sure The Provided Well-Known is registered within the Directory
  Make sure that the server has registered an ApiFamilyType of value payments-consents with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/consents
  Make sure that the server has registered an ApiFamilyType of value payments-pix with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/pix/payments

**Summary (PT):**

Garanta que o brazilCpf tenha sido fornecido
  Garanta que um client_id tenha sido gerado no DCR
  Chame o Token endpoint do servidor testado com o grant client_credentials - Garanta que o servidor retorne um 200
  Chame o endpoint diretório participants para Sandbox ou Production, dependendo da plataforma usada
  Garanta que o Well-Known fornecido esteja registrado no diretório
  Garanta que o servidor tenha registrado um ApiFamilyType de valor payments-consents com ApiVersion de valor “5.0.0". Retorne o ApiEndpoint que termina com payments/v5/consents
  Garanta que o servidor tenha registrado um ApiFamilyType de valor payments-pix com ApiVersion de valor “5.0.0". Retorne o ApiEndpoint que termina com payments/v5/pix/payments
