# FVP-Enrollments-API-v2.3.0-Automatic-Payments-Scheduling-Restricted-FVP

Fonte: `wiki/uploads/8e4d9e7255244db3284f97d7dbdac144/FVP-Enrollments-API-v2.3.0-Automatic-Payments-Scheduling-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

### enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure a recurring-payment is scheduled through No Redirect Journey and store information necessary for the verification test.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  GET an SSA from the Directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1) and permissions as ["RECURRING_PAYMENTS_INITIATE"]
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
  Expect 201 - Ensure status is AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST recurring-consents authorise with valid payload, signing the challenge with the compliant private key
  Expect 204
  Call the GET recurring-consents endpoint
  Expect 200 - Ensure status is AUTHORISED
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Ensure status is SCHD
  Schedule enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, enrollmentID and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment esteja agendado por meio da Jornada Sem Redirecionamento e armazene as informações necessárias para o teste de verificação.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1) e as permissions como ["RECURRING_PAYMENTS_INITIATE"]
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como FALSE, e sem enviar informações de firstPayment
  Espere 201 - Garanta que o status seja AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST recurring-consents authorise com um payload válido, assinando o challenge com a chave privada compatível
  Espere 204
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status seja AUTHORISED
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Garanta que o status seja SCHD
  Agende o enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 para este Auth Server ID, para D+3 às 21h (horário de Brasília), salvando o consentID, paymentID, enrollmentID e refresh_token utilizados

### enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

  Call the GET recurring-consents endpoint with the stored Consent ID and a client_credentials token.
  Expect a 200 response - Ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Ensure there is one payment, the status is ACSC, and the payment date is set to before today
  Call the PATCH recurring-consents endpoint with the consent ID - Revoking
  Call the PATCH enrollments endpoint with the enrollment ID
  Expect 204

**Summary (PT):**

Garanta que o recurring-payment agendado tenha sido executado, verificando que seu status é ACSC. Nenhum retry é realizado neste teste.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Garanta que o status seja "AUTHORISED", isRetryAccepted seja FALSE, nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Garanta que haja um pagamento, que o status seja ACSC e que a data do pagamento esteja definida para antes de hoje
  Chame o endpoint PATCH recurring-consents com o consent ID - Revogando
  Chame o endpoint PATCH enrollments com o enrollment ID
  Espere 204

### enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix first payment above the enrollment transaction limit is refused, and hand the run over to the follow-up test. This test requires action from the tester: the enrollment has to be authorised with a transactionLimit of exactly BRL 2.00. After the test finishes, the tester needs to raise that transactionLimit to exactly BRL 3.00 in the bank application. This test module must be started before 7PM BRT.

  GET an SSA from the directory, ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, with a transaction limit of BRL 2.00 defined by the tester during the authorisation of the enrollment, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint with the enrollment ID
  Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 2.00, failing with the value read and the value expected when it is not
  Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the enrollment transaction limit plus 1.00, and firstPayment.date as D+0
  Expect a 201 response
  Call the POST enrollments fido-sign-options endpoint, sending the recurringConsentId created above
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey
  Expect a 204 response
  Call the GET recurring-consents endpoint with the consent ID
  Expect a 200 response - Check the status is AUTHORISED
  Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
  Expect a 201 or a 422 response - When 422, validate that errors carries the code LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  When 201, call the POST Token endpoint with the refresh_token grant, then Poll the GET pix recurring-payments endpoint with the payment ID while the status is RCVD, ACCP, ACPD or PDNG for up to 5 minutes, every 30 seconds
  Expect a 200 response with status RJCT and rejectionReason.code as LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Call the POST Token endpoint with the refresh_token grant again, then call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
  Expect a 200 response
  Do not revoke the enrollment
  Schedule enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 for this Auth Server ID, for D+1 at 7PM BRT, storing the enrollment ID, the client ID, the refresh_token and the credential registered during the enrollment journey

**Summary (PT):**

Garanta que um primeiro pagamento de Pix Automático acima do limite de transação do enrollment seja recusado, e entregue a execução ao teste de continuação. Este teste requer ação do testador: o enrollment tem que ser autorizado com um transactionLimit de exatamente BRL 2.00. Depois que o teste terminar, o testador precisa elevar esse transactionLimit para exatamente BRL 3.00 no aplicativo do banco. Este módulo de teste deve ser iniciado antes das 19h (horário de Brasília).

  Obtenha uma SSA do diretório, garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, com um limite de transação de BRL 2.00 definido pelo testador durante a autorização do enrollment, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments com o enrollment ID
  Espere uma resposta 200 - Valide a resposta, verifique que o status é AUTHORISED, e verifique que o transactionLimit é 2.00, falhando com o valor lido e o valor esperado quando não for
  Chame o endpoint POST /recurring-consents com o objeto automatic de recurringConfiguration, enviando interval como SEMANAL, isRetryAccepted como false e referenceStartDate como D+1, com automatic.fixedAmount e firstPayment.amount como BRL 3.00, o limite de transação do enrollment mais 1.00, e firstPayment.date como D+0
  Espere uma resposta 201
  Chame o endpoint POST enrollments fido-sign-options, enviando o recurringConsentId criado acima
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST recurring-consents authorise, assinando o challenge com a credencial registrada durante a jornada de enrollment
  Espere uma resposta 204
  Chame o endpoint GET recurring-consents com o consent ID
  Espere uma resposta 200 - Verifique que o status é AUTHORISED
  Chame o endpoint POST /recurring-payments para o firstPayment, enviando payment.amount como BRL 3.00, data.date como D+0, paymentReference como zero, localInstrument como MANU, authorisationFlow como FIDO_FLOW e o recurringConsentId do consentimento criado acima
  Espere uma resposta 201 ou 422 - Quando 422, valide que errors carrega o código LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Quando 201, chame o endpoint POST Token com o grant refresh_token, depois consulte o endpoint GET pix recurring-payments com o payment ID enquanto o status for RCVD, ACCP, ACPD ou PDNG por até 5 minutos, a cada 30 segundos
  Espere uma resposta 200 com status RJCT e rejectionReason.code como LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Chame o endpoint POST Token com o grant refresh_token novamente, depois chame o endpoint PATCH recurring-consents com o consent ID, para revogação do consentimento
  Espere uma resposta 200
  Não revogue o enrollment
  Agende o enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 para este Auth Server ID, para D+1 às 19h (horário de Brasília), armazenando o enrollment ID, o client ID, o refresh_token e a credencial registrada durante a jornada de enrollment

### enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix first payment settles after the enrollment transaction limit has been raised to exactly BRL 3.00 and a new consent has been created. Raising that limit is done by the tester in the bank application between the two runs.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET enrollments endpoint using the stored enrollment ID and a client_credentials token with the recurring-payments scope
  Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 3.00, failing with the value read and the value expected when it is not
  Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the raised enrollment transaction limit, and firstPayment.date as D+0
  Expect a 201 response
  Call the POST enrollments fido-sign-options endpoint for the enrollment, sending the recurringConsentId created above
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST Token endpoint with the refresh_token grant, using the refresh_token stored by the head test; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey of the head test
  Expect a 204 response
  Call the GET recurring-consents endpoint with the consent ID
  Expect a 200 response - Check the status is AUTHORISED
  Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
  Expect a 201 response
  Poll the GET pix recurring-payments endpoint with the payment ID while the status is PDNG for up to 30 minutes, and while the status is RCVD, ACCP or ACPD for up to 5 minutes, every 30 seconds - Refresh Token to be called each 3 minutes
  Expect a 200 response with status ACSC
  Call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
  Expect a 200 response
  Call the PATCH enrollments endpoint with the enrollment ID, for enrollment revocation, on every outcome, including a failed run
  Expect a 204 response

**Summary (PT):**

Garanta que um primeiro pagamento de Pix Automático seja liquidado depois que o limite de transação do enrollment foi elevado para exatamente BRL 3.00 e um novo consentimento foi criado. A elevação desse limite é feita pelo testador no aplicativo do banco entre as duas execuções.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET enrollments usando o enrollment ID armazenado e um token client_credentials com o scope recurring-payments
  Espere uma resposta 200 - Valide a resposta, verifique que o status é AUTHORISED, e verifique que o transactionLimit é 3.00, falhando com o valor lido e o valor esperado quando não for
  Chame o endpoint POST /recurring-consents com o objeto automatic de recurringConfiguration, enviando interval como SEMANAL, isRetryAccepted como false e referenceStartDate como D+1, com automatic.fixedAmount e firstPayment.amount como BRL 3.00, o limite de transação elevado do enrollment, e firstPayment.date como D+0
  Espere uma resposta 201
  Chame o endpoint POST enrollments fido-sign-options para o enrollment, enviando o recurringConsentId criado acima
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh_token armazenado pelo teste inicial; se a resposta retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST recurring-consents authorise, assinando o challenge com a credencial registrada durante a jornada de enrollment do teste inicial
  Espere uma resposta 204
  Chame o endpoint GET recurring-consents com o consent ID
  Espere uma resposta 200 - Verifique que o status é AUTHORISED
  Chame o endpoint POST /recurring-payments para o firstPayment, enviando payment.amount como BRL 3.00, data.date como D+0, paymentReference como zero, localInstrument como MANU, authorisationFlow como FIDO_FLOW e o recurringConsentId do consentimento criado acima
  Espere uma resposta 201
  Consulte o endpoint GET pix recurring-payments com o payment ID enquanto o status for PDNG por até 30 minutos, e enquanto o status for RCVD, ACCP ou ACPD por até 5 minutos, a cada 30 segundos - Refresh Token a ser chamado a cada 3 minutos
  Espere uma resposta 200 com status ACSC
  Chame o endpoint PATCH recurring-consents com o consent ID, para revogação do consentimento
  Espere uma resposta 200
  Chame o endpoint PATCH enrollments com o enrollment ID, para revogação do enrollment, em qualquer desfecho, incluindo uma execução que falhou
  Espere uma resposta 204
