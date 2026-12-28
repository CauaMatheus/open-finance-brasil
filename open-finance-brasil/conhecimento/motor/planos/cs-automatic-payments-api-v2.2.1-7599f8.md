# CS-Automatic-Payments-API-v2.2.1

Fonte: `wiki/uploads/d0e4e6dac0f045f2be33e52df3853553/CS-Automatic-Payments-API-v2.2.1.xlsx`

## Catalog

| Phase 3 - Payment Initiation |  |  |  |  |  |  |

### automatic-payments_api_automatic-pix-revoked_alphanumeric_cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** automatic-payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that a scheduled payment is rejected when the consent is revoked. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

The creditor must have a CNPJ containing both letters and numbers.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST recurring-consents with automatic Pix fields, referenceStartDate as D+1, interval SEMANAL, fixed value 0.50 BRL, firstPayment 1 BRL at D+0, sending businessEntity.document.identification and creditors/cpfCnpj containing letters and numbers
  Expect 201 - Validate response, ensure status is AWAITING_AUTHORISATION
  Redirect user to authorize the consent
  Call GET recurring-consents - Expect 200, validate status is AUTHORISED, ensure businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
  Call POST recurring-payments with firstPayment info - Expect 201
  Poll GET recurring-payments {recurringPaymentId} while status is RCVD, ACCP or ACPD
  Call GET recurring-payments - Expect 200, status ACSC, verify document.identification contains letters and numbers
  Call POST recurring-payments for D+2, value 0.50 BRL, sending document.identification containing letters and numbers
  Poll GET recurring-payments while status is RCVD, ACPD or ACCP
  Call GET recurring-payments - Expect 200, status SCHD, verify document.identification contains letters and numbers
  Call PATCH recurring-consents - verify businessEntity.document.identification contains letters and numbers - Expect 200
  Call GET recurring-payments for first payment - Expect 200, status ACSC, verify document.identification contains letters and numbers
  Call GET recurring-payments for the second payment - Expect 200, status CANC with cancellation.reason CANCELADO_AGENDAMENTO, verify document.identification contains letters and numbers

**Summary (PT):**

Garanta que um pagamento agendado seja rejeitado quando o consentimento for revogado. Deve usar CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

O recebedor deve ter um CNPJ contendo letras e números.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST recurring-consents com campos de Pix automático, referenceStartDate como D+1, interval SEMANAL, valor fixo 0.50 BRL, firstPayment 1 BRL em D+0, enviando businessEntity.document.identification e creditors/cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta, garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame GET recurring-consents - Espere 200, valide que o status é AUTHORISED, garanta que businessEntity.document.identification e creditors/cpfCnpj contenham letras e números
  Chame POST recurring-payments com informações de firstPayment - Espere 201
  Consulte GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments - Espere 200, status ACSC, verifique que document.identification contenha letras e números
  Chame POST recurring-payments para D+2, valor 0.50 BRL, enviando document.identification contendo letras e números
  Consulte GET recurring-payments enquanto o status for RCVD, ACPD ou ACCP
  Chame GET recurring-payments - Espere 200, status SCHD, verifique que document.identification contém letras e números
  Chame PATCH recurring-consents - verifique que businessEntity.document.identification contenha letras e números - Espere 200
  Chame GET recurring-payments para o primeiro pagamento - Espere 200, status ACSC, verifique que document.identification contém letras e números
  Chame GET recurring-payments para o segundo pagamento - Espere 200, status CANC com cancellation.reason CANCELADO_AGENDAMENTO, verifique que document.identification contém letras e números

### automatic-payments_api_automatic-pix-semanal-core_alphanumeric_cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** automatic-payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that a weekly automatic Pix payment can be authorized, executed and subsequently cancelled successfully. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST recurring-consents with automatic Pix fields, referenceStartDate D+1, interval SEMANAL, fixed value 0.50 BRL, firstPayment 1 BRL at D+0, sending businessEntity.document.identification and creditors/cpfCnpj containing letters and numbers
  Expect 201 - Validate response, ensure status is AWAITING_AUTHORISATION
  Redirect user to authorize the consent
  Call GET recurring-consents - Expect 200, validate status is AUTHORISED, ensure businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
  Call POST recurring-payments with firstPayment info - sending document.identification containing letters and numbers - Expect 201
  Poll GET recurring-payments {recurringPaymentId} while status is RCVD, ACCP or ACPD
  Call GET recurring-payments - Expect 200, status ACSC, verify document.identification contains letters and numbers
  Call POST recurring-payments for D+2, value 0.50 BRL, sending document.identification containing letters and numbers
  Poll GET recurring-payments while status is RCVD, ACCP or ACPD
  Call GET recurring-payments - Expect 200, status SCHD, verify document.identification contains letters and numbers
  Call PATCH recurring-payments {recurringPaymentId} - Expect 200
  Call GET recurring-payments with the created recurringConsentId - Expect 200, validate both paymentIDs retrieved with correct statuses: ACSC and CANC

**Summary (PT):**

Garanta que um pagamento Pix automático semanal possa ser autorizado, executado e posteriormente cancelado com sucesso. Deve usar CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST recurring-consents com campos de Pix automático, referenceStartDate D+1, interval SEMANAL, valor fixo 0.50 BRL, firstPayment 1 BRL em D+0, enviando businessEntity.document.identification e creditors/cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta, garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame GET recurring-consents - Espere 200, valide que o status é AUTHORISED, garanta que businessEntity.document.identification e creditors/cpfCnpj contenham letras e números
  Chame POST recurring-payments com informações de firstPayment - enviando document.identification contendo letras e números - Espere 201
  Consulte GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments - Espere 200, status ACSC, verifique que document.identification contenha letras e números
  Chame POST recurring-payments para D+2, valor 0.50 BRL, enviando document.identification contendo letras e números
  Consulte GET recurring-payments enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments - Espere 200, status SCHD, verifique que document.identification contém letras e números
  Chame PATCH recurring-payments {recurringPaymentId} - Espere 200
  Chame GET recurring-payments com o recurringConsentId criado - Espere 200, valide que ambos os paymentIDs foram recuperados com os status corretos: ACSC e CANC

### automatic-payments_api_multiple-consents-core_alphanumeric_cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** automatic-payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure that an account with multiple consents requires full authorization before payment execution, using a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). This test module must only be run by institutions that support multiple account consents; if not supported, leave the multiple-consents CPF/CNPJ fields blank and the test returns SKIPPED. The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping account fields, using the Multiple Accounts CNPJ, sending businessEntity.document.identification and creditors/cpfCnpj containing letters and numbers
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response, ensure status is PARTIALLY_ACCEPTED and verify businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
  Call the POST recurring-payments endpoint sending document.identification containing letters and numbers
  Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Poll the GET recurring-consents endpoint while status is PARTIALLY_ACCEPTED
  Call the GET recurring-consents endpoint - Expect 200, status AUTHORISED, verify businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
  Call the POST recurring-payments endpoint sending document.identification containing letters and numbers
  Expect 201 - Validate Response and ensure status is RCVD or PATC
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, PATC, ACCP or ACPD
  Expect 200 - Validate Response and ensure status is ACSC

**Summary (PT):**

Garanta que uma conta com múltiplos consentimentos exija autorização completa antes da execução do pagamento, usando um CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). Este módulo de teste só deve ser executado por instituições que suportam múltiplos consentimentos de conta; se não for suportado, deixe os campos de CPF/CNPJ de múltiplos consentimentos em branco e o teste retorna SKIPPED. O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping account, usando o CNPJ de Múltiplas Contas, enviando businessEntity.document.identification e creditors/cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta, garanta que o status seja PARTIALLY_ACCEPTED e verifique que businessEntity.document.identification e creditors/cpfCnpj contenham letras e números
  Chame o endpoint POST recurring-payments enviando document.identification contendo letras e números
  Espere 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO
  Consulte o endpoint GET recurring-consents enquanto o status for PARTIALLY_ACCEPTED
  Chame o endpoint GET recurring-consents - Espere 200, status AUTHORISED, verifique que businessEntity.document.identification e creditors/cpfCnpj contenham letras e números
  Chame o endpoint POST recurring-payments enviando document.identification contendo letras e números
  Espere 201 - Valide a resposta e garanta que o status seja RCVD ou PATC
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, PATC, ACCP ou ACPD
  Espere 200 - Valide a resposta e garanta que o status seja ACSC

### automatic-payments_api_sweeping-accounts-core_alphanumeric_cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** automatic-payments_alphanumeric-cnpj_test-plan

**Summary (EN):**

Ensure a payment for sweeping accounts can be successfully authorized and executed. Afterwards, check that the consent is expired once the amount is reached. If a brazilCpf or brazilCnpj is informed in the config, these fields are used at both loggedUser/businessEntity and creditor; otherwise the institution must have an account registered with the CPF 99991111140. Must use a CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call POST recurring-consents with sweeping accounts fields, the amount value as 600.00, not sending expirationDateTime, sending businessEntity.document.identification and creditors.cpfCnpj containing letters and numbers
  Expect 201 - Validate response and ensure status is AWAITING_AUTHORISATION
  Call GET recurring-consents
  Expect 200 - Validate response, ensure status is AWAITING_AUTHORISATION and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
  Redirect the user to authorize the consent
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 - Validate response, ensure status is AUTHORISED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
  Call POST recurring-payments with the amount as 300.00 to the selected creditor, not sending ibgeTownCode, sending document.identification containing letters and numbers
  Expect 201 - Validate response
  Poll GET recurring-payments {recurringPaymentId} while status is RCVD, ACCP or ACPD
  Call GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate response, ensure status is ACSC and verify document.identification contains letters and numbers
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 - Validate response, ensure status is AUTHORISED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
  Repeat the payment process above with the amount as 300.00
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 - Validate response, ensure status is CONSUMED and verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter
  Expect 200 - Validate response, both paymentIDs are retrieved with the correct status (ACSC) and verify document.identification contains letters and numbers

**Summary (PT):**

Garanta que um pagamento para sweeping accounts possa ser autorizado e executado com sucesso. Em seguida, verifique que o consentimento expira assim que o valor é atingido. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos são usados tanto em loggedUser/businessEntity quanto em creditor; caso contrário, a instituição deve ter uma conta registrada com o CPF 99991111140. Deve usar um CNPJ contendo letras e números (ex.: PH.N4M.W03/0001-03). O iniciador do pagamento (cnpjInitiator) é o CNPJ numérico registrado 44471172000119.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame POST recurring-consents com campos de sweeping accounts, o valor de amount como 600.00, não enviando expirationDateTime, enviando businessEntity.document.identification e creditors.cpfCnpj contendo letras e números
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Chame GET recurring-consents
  Espere 200 - Valide a resposta, garanta que o status seja AWAITING_AUTHORISATION e verifique que businessEntity.document.identification e creditors.cpfCnpj contenham letras e números
  Redirecione o usuário para autorizar o consentimento
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - Valide a resposta, garanta que o status seja AUTHORISED e verifique que businessEntity.document.identification e creditors.cpfCnpj contenham letras e números
  Chame POST recurring-payments com o amount como 300.00 para o recebedor selecionado, não enviando ibgeTownCode, enviando document.identification contendo letras e números
  Espere 201 - Valide a resposta
  Consulte GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
  Chame GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta, garanta que o status seja ACSC e verifique que document.identification contém letras e números
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - Valide a resposta, garanta que o status seja AUTHORISED e verifique que businessEntity.document.identification e creditors.cpfCnpj contenham letras e números
  Repita o processo de pagamento acima com o amount como 300.00
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - Valide a resposta, garanta que o status seja CONSUMED e verifique que businessEntity.document.identification e creditors.cpfCnpj contenham letras e números
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter
  Espere 200 - Valide a resposta, ambos os paymentIDs são recuperados com o status correto (ACSC) e verifique que document.identification contenha letras e números

### automatic-payments_api_automatic-pix-anual-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure an annual payment for automatic pix can be successfully authorized, executed and cancelled afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as ANUAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento anual de pix automático possa ser autorizado, executado e cancelado com sucesso posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como ANUAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-consent-edition-account-holder_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure that consent edition can be performed by the account holder. This test requires action from the tester. It will poll for 10 minutes, waiting for the 'maximumVariableAmount' field to be defined and for changes to the 'useOverdraftLimit' setting. This test will required that the useOverdraftLimit is set as true on user redirection.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+2, expirationDateTime as D+180, interval as SEMANAL, without sending fixedAmount, maximumVariableAmount or minimumVariableAmount
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED, and check that the value of useOverdraftLimit is true
  Poll the the GET recurring-consents endpoint while the maximumVariableAmount is not sent back or for 10 minutes
  Call the GET recurring-consents endpoint
  Expect 200 - Validate response, ensure status is AUTHORISED and and ensure that fields maximumVariableAmount is defined, and that useOverdraftLimit is false, and that the field updatedAtDateTime has been updated
  Call the POST recurring-payments endpoint with amount as 1 BRL above the maximumVariableAmount, and date as D+2
  Expect 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO

**Summary (PT):**

Garanta que a edição do consentimento possa ser realizada pelo titular da conta. Este teste exige ação do testador. Ele consultará por 10 minutos, aguardando o campo 'maximumVariableAmount' ser definido e mudanças na configuração 'useOverdraftLimit'. Este teste exigirá que useOverdraftLimit seja definido como true no redirecionamento do usuário.

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+2, expirationDateTime como D+180, interval como SEMANAL, sem enviar fixedAmount, maximumVariableAmount ou minimumVariableAmount
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a Resposta e garanta que o status seja AUTHORISED, e verifique que o valor de useOverdraftLimit é true
  Consulte o endpoint GET recurring-consents enquanto o maximumVariableAmount não for retornado ou por 10 minutos
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta, garanta que o status seja AUTHORISED e garanta que o campo maximumVariableAmount esteja definido, que useOverdraftLimit seja false, e que o campo updatedAtDateTime tenha sido atualizado
  Chame o endpoint POST recurring-payments com amount como 1 BRL acima do maximumVariableAmount, e date como D+2
  Espere 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO ou 201 - Valide a Resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a Resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO

### automatic-payments_api_automatic-pix-consent-edition-negative_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure consent edition can not be applied if it goes against any of the defined business rules

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, sending the expirationDateTime as D+180, interval as SEMANAL, sending fixedAmount and not sending the maximumVariableAmount, minimumVariableAmount, and firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as D-1 and not sending the maximumVariableAmount
  Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime and sending the maximumVariableAmount as 0.30 BRL
  Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime or maximumVariableAmount, and not sending loggedUser document identification
  Expect 422 PARAMETRO_NAO_INFORMADO - Validate Response
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as D+1, not sending the maximumVariableAmount and not sending riskSignals
  Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response

**Summary (PT):**

Garanta que a edição do consentimento não possa ser aplicada se violar qualquer uma das regras de negócio definidas

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, enviando expirationDateTime como D+180, interval como SEMANAL, enviando fixedAmount e não enviando as informações de maximumVariableAmount, minimumVariableAmount e firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", expirationDateTime como D-1 e não enviando o maximumVariableAmount
  Espere 422 DETALHE_EDICAO_INVALIDO - Valide a resposta
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", não enviando o expirationDateTime e enviando o maximumVariableAmount como 0.30 BRL
  Espere 422 DETALHE_EDICAO_INVALIDO - Valide a resposta
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", não enviando o expirationDateTime ou maximumVariableAmount, e não enviando a identificação do documento do loggedUser
  Espere 422 PARAMETRO_NAO_INFORMADO - Valide a resposta
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", expirationDateTime como D+1, não enviando o maximumVariableAmount e não enviando riskSignals
  Espere 422 DETALHE_EDICAO_INVALIDO - Valide a resposta

### automatic-payments_api_automatic-pix-consent-edition-permissive_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure consent edition can be applied to make limits more permissive

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix"
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure that only the creditor name was updated, and that the field updatedAtDateTime has changed
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix" and maximumVariableAmount as 0.50 BRL
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure that only the maximumVariableAmount was updated, and that the field updatedAtDateTime has changed
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", maximumVariableAmount as 0.50 BRL, and expirationDateTime as D+2
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure that only the expirationDateTime was updated, and that the field updatedAtDateTime has changed
  Call the POST recurring-payments endpoint with amount as 0.30 BRL, and date as D+2 and paymentReference as D+1
  Expect 201 - Validate Response and extract recurringPaymentId
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD

**Summary (PT):**

Garanta que a edição do consentimento possa ser aplicada para tornar os limites mais permissivos

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, e sem enviar a informação de firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix"
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que apenas o nome do recebedor foi atualizado, e que o campo updatedAtDateTime mudou
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix" e maximumVariableAmount como 0.50 BRL
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que apenas o maximumVariableAmount foi atualizado, e que o campo updatedAtDateTime mudou
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", maximumVariableAmount como 0.50 BRL, e expirationDateTime como D+2
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que apenas o expirationDateTime foi atualizado, e que o campo updatedAtDateTime mudou
  Chame o endpoint POST recurring-payments com amount como 0.30 BRL, date como D+2 e paymentReference como D+1
  Espere 201 - Valide a resposta e extraia o recurringPaymentId
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD

### automatic-payments_api_automatic-pix-consent-edition-restrictive_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure consent edition can be applied to make more restrictive limits

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, not sending the expirationDateTime, interval as SEMANAL, a maximumVariableAmount of 0.50 BRL, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with amount as 0.30 BRL, date as D+2
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Expect 200 - Validate Response
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as D+0
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate response, ensure status is AUTHORISED and and ensure that fields are as the PATCH Request, and that the field updatedAtDateTime has been updated
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is CANC
  Call the POST recurring-payments endpoint with amount as 0.20 BRL, date as D+2
  Expect 422 FORA_PRAZO_PERMITIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is FORA_PRAZO_PERMITIDO

**Summary (PT):**

Garanta que a edição do consentimento possa ser aplicada para tornar os limites mais restritivos

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, não enviando o expirationDateTime, interval como SEMANAL, um maximumVariableAmount de 0.50 BRL, e não enviando as informações de firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com amount como 0.30 BRL, date como D+2
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Espere 200 - Valide a resposta
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", expirationDateTime como D+0
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta, garanta que o status seja AUTHORISED e garanta que os campos estão conforme a requisição PATCH e que o campo updatedAtDateTime foi atualizado
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja CANC
  Chame o endpoint POST recurring-payments com amount como 0.20 BRL, date como D+2
  Espere 422 FORA_PRAZO_PERMITIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é FORA_PRAZO_PERMITIDO

### automatic-payments_api_automatic-pix-failed-firstPayment_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment can be scheduled even when the firstPayment has failed

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.5 BRL, and sending firstPayment with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 0.5 BRL and date as D+0
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.

Expect 200 - Validate Response and that at least one paymentID is retrieved, with the correct status for it as SCHD

**Summary (PT):**

Garanta que um pagamento possa ser agendado mesmo quando o firstPayment tenha falhado

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.5 BRL, e enviando firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 0.5 BRL e date como D+0
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.

Espere 200 - Valide a resposta e que pelo menos um paymentID seja recuperado, com o status correto como SCHD

### automatic-payments_api_automatic-pix-firstPayment-invalid-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a firstPayment cannot be executed with a different account

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+1
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload, but a different creditorAccount Number
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um firstPayment não possa ser executado com uma conta diferente

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+1
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment, mas com um creditorAccount Number diferente
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_automatic-pix-fixedAmount_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if different from the fixedAmount

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload and paymentReference as 'zero'
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with an amount of 1 BRL, date as D+4 and paymentReference as D+1
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO

**Summary (PT):**

Garanta que um pagamento não possa ser executado se diferente do fixedAmount

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment e paymentReference como 'zero'
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um amount de 1 BRL, date como D+4 e paymentReference como D+1
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### automatic-payments_api_automatic-pix-invalid-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent for automatic pix cannot be created with invalid creditors fields

  Call the POST recurring-consents endpoint with automatic pix fields, sending two PJ accounts at the creditor information
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message
  Call the POST recurring-consents endpoint with automatic pix fields, sending a PF at the creditor information
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento para pix automático não possa ser criado com campos de recebedores inválidos

  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando duas contas PJ nas informações do recebedor
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando uma PF nas informações do recebedor
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### automatic-payments_api_automatic-pix-invalid-dates-later_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a Payment cannot be executed if done after D+10

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+8, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with date as D+11 and paymentReference as R/D+8/P1W
  Expect 422 FORA_PRAZO_PERMITIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is FORA_PRAZO_PERMITIDO

**Summary (PT):**

Garanta que um pagamento não possa ser executado se feito após D+10

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+8, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com date como D+11 e paymentReference como R/D+8/P1W
  Espere 422 FORA_PRAZO_PERMITIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja FORA_PRAZO_PERMITIDO

### automatic-payments_api_automatic-pix-invalid-dates-sooner_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a Payment cannot be executed if done before D+2

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with date as D+1
  Expect 422 FORA_PRAZO_PERMITIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is FORA_PRAZO_PERMITIDO

**Summary (PT):**

Garanta que um pagamento não possa ser executado se feito antes de D+2

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com date como D+1
  Espere 422 FORA_PRAZO_PERMITIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja FORA_PRAZO_PERMITIDO

### automatic-payments_api_automatic-pix-invalid-firstPayment-localInstrument_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure that a first payment cannot be executed using AUTO as the localInstrument, as only MANU is allowed when paymentReference is "zero"

  Call the POST /recurring-consents endpoint with referenceStartDate as D+1, interval as SEMANAL, fixedAmount as 0.50 BRL, firstPayment set with amount as 1.00 BRL, date as D+0
  Expect 201 and ensure status is AWAITING_AUTHORISATION
  Redirect user to authorize consent
  Call the GET /recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST /recurring-payments endpoint with amount as 1.00 BRL, date as D+0, paymentReference as "zero", localInstrument as "AUTO"
  Expect 422, validate DETALHE_PAGAMENTO_INVALIDO or 201 with DETALHE_PAGAMENTO_INVALIDO in the rejectionReason present in the GET response

**Summary (PT):**

Garanta que um primeiro pagamento não possa ser executado usando AUTO como localInstrument, pois apenas MANU é permitido quando o paymentReference é "zero"

  Chame o endpoint POST /recurring-consents com referenceStartDate como D+1, interval como SEMANAL, fixedAmount como 0.50 BRL, firstPayment definido com amount como 1.00 BRL, date como D+0
  Espere 201 e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST /recurring-payments com amount como 1.00 BRL, date como D+0, paymentReference como "zero", localInstrument como "AUTO"
  Espere 422, valide DETALHE_PAGAMENTO_INVALIDO ou 201 com DETALHE_PAGAMENTO_INVALIDO no rejectionReason presente na resposta do GET

### automatic-payments_api_automatic-pix-invalid-parameters_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent cannot be created with invalid or missing fields

  Call the POST recurring-consents endpoint with automatic pix fields, sending fixedAmount as a string "1"
  Expect 422 PARAMETRO_INVALIDO - Validate Error Message
  Call the POST recurring-consents endpoint with automatic pix fields, and firstPayment date as D-1
  Expect 422 DATA_PAGAMENTO_INVALIDA - Validate Error Message

**Summary (PT):**

Garanta que um consentimento não possa ser criado com campos inválidos ou ausentes

  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando fixedAmount como a string "1"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com os campos de pix automático e a data de firstPayment como D-1
  Espere 422 DATA_PAGAMENTO_INVALIDA - Valide a mensagem de erro

### automatic-payments_api_automatic-pix-invalid-recurring-localInstrument_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure that a scheduled recurring payment fails when using MANU as the localInstrument, since only AUTO is allowed when paymentReference is diferent of "zero"

  Call the POST /recurring-consents endpoint with referenceStartDate as D+1, interval as SEMANAL and fixedAmount as 0.50 BRL
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect user to authorize consent
  Call the GET /recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST /recurring-payments endpoint with amount as 0.50 BRL, date as D+2, paymentReference as "referenceStartDate/P1W", localInstrument as "MANU"
  Expect 422, validate DETALHE_PAGAMENTO_INVALIDO or 201 with DETALHE_PAGAMENTO_INVALIDO in the rejectionReason present in the GET response

**Summary (PT):**

Garanta que um pagamento recorrente agendado falhe ao usar MANU como localInstrument, já que apenas AUTO é permitido quando o paymentReference é diferente de "zero"

  Chame o endpoint POST /recurring-consents com referenceStartDate como D+1, interval como SEMANAL e fixedAmount como 0.50 BRL
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST /recurring-payments com amount como 0.50 BRL, date como D+2, paymentReference como "referenceStartDate/P1W", localInstrument como "MANU"
  Espere 422, valide DETALHE_PAGAMENTO_INVALIDO ou 201 com DETALHE_PAGAMENTO_INVALIDO no rejectionReason presente na resposta do GET

### automatic-payments_api_automatic-pix-maximumVariableAmount_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if higher than the maximumVariableAmount

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, minimumVariableAmount of 0.5 BRL, maximumVariableAmount as 0.8 BRL and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with an amount of 1 BRL, and date as D+4
  Expect 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO

**Summary (PT):**

Garanta que um pagamento não possa ser executado se maior que o maximumVariableAmount

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, minimumVariableAmount de 0.5 BRL, maximumVariableAmount como 0.8 BRL e enviando informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um amount de 1 BRL, e date como D+4
  Espere 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO ou 201 - Valide a Resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a Resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO

### automatic-payments_api_automatic-pix-mensal-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a monthly Payment for automatic pix can be successfully authorized, executed and cancelled afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as MENSAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento mensal de pix automático possa ser autorizado, executado e cancelado com sucesso posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como MENSAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-minimumVariableAmount_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment can be executed if lower than the minimumVariableAmount

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, not sending the maximumVariableAmount, minimumVariableAmount of 0.5 BRL and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime and sending the maximumVariableAmount as 0.3 BRL
  Expect 422 DETALHE_EDICAO_INVALIDO - Validate Response
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with an amount of 0.2 BRL, and date as D+4
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento possa ser executado se menor que o minimumVariableAmount

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, não enviando o maximumVariableAmount, minimumVariableAmount de 0.5 BRL e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o creditor name como "Openflix", não enviando a expirationDateTime e enviando o maximumVariableAmount como 0.3 BRL
  Espere 422 DETALHE_EDICAO_INVALIDO - Valide a resposta
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um amount de 0.2 BRL, e date como D+4
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-negative-consent_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent cannot be created with fields not following the business rules

  Call the POST recurring-consents endpoint with automatic pix fields, sending fixedAmount as 1 BRL and maximumVariableAmount as 1 BRL
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message
  Call the POST recurring-consents endpoint with automatic pix fields, sending minimumVariableAmount as 1 BRL and maximumVariableAmount as 0.5 BRL
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento não possa ser criado com campos que não seguem as regras de negócio

  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando fixedAmount como 1 BRL e maximumVariableAmount como 1 BRL
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando minimumVariableAmount como 1 BRL e maximumVariableAmount como 0.5 BRL
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### automatic-payments_api_automatic-pix-no-limits_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment without limits or a first payment can be created and scheduled

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+2, expirationDateTime as D+180, interval as SEMANAL, a without sending fixedAmount, maximumVariableAmount, minimumVariableAmount and firstPaymentInformation
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 1 BRL, and date as D+3
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the POST recurring-payments endpoint with the a payment for D+10, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as SCHD and SCHD

**Summary (PT):**

Garanta que um pagamento sem limites ou um primeiro pagamento possa ser criado e agendado

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+2, expirationDateTime como D+180, interval como SEMANAL, sem enviar fixedAmount, maximumVariableAmount, minimumVariableAmount e firstPaymentInformation
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1 BRL, e date como D+3
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint POST recurring-payments com um pagamento para D+10, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e ambos os paymentIDs são recuperados, com o status correto para isso, como SCHD e SCHD

### automatic-payments_api_automatic-pix-referenceStartDate_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if done before the referenceStartDate

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+5, interval as SEMANAL, minimumVariableAmount of 0.5 BRL, maximumVariableAmount as 0.8 BRL and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with an amount of 0.5 BRL, date as D+4, paymentReference as R/D+4/P1W
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO

**Summary (PT):**

Garanta que um pagamento não possa ser executado se feito antes da referenceStartDate

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+5, interval como SEMANAL, minimumVariableAmount de 0.5 BRL, maximumVariableAmount como 0.8 BRL e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um amount de 0.5 BRL, date como D+4, paymentReference como R/D+4/P1W
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### automatic-payments_api_automatic-pix-revoked_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a scheduled payment is rejected when the consent is revoked

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-consents endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments/{recurringPaymentId} for the first payment
  Expect 200 - Validate Response and ensure status is ACSC
  Call the GET recurring-payments/{recurringPaymentId} for the second payment
  Expect 200 - Validate Response and ensure status is CANC, with cancellation.reason as CANCELADO_AGENDAMENTO

**Summary (PT):**

Garanta que um pagamento agendado seja rejeitado quando o consentimento for revogado

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-consents
  Espere 200 - Valide a resposta
  Chame o GET recurring-payments/{recurringPaymentId} para o primeiro pagamento
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o GET recurring-payments/{recurringPaymentId} para o segundo pagamento
  Espere 200 - Valide a resposta e garanta que o status seja CANC, com cancellation.reason como CANCELADO_AGENDAMENTO

### automatic-payments_api_automatic-pix-scheduled-firstPayment_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a firstPayment can be scheduled to the future. Also validates if the server returns the debtorAccount after consent authorization when the debtorAccount field is not sent during recurring-consents creation.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+1 and not sending debtorAccount
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um firstPayment possa ser agendado para o futuro. Também valida se o servidor retorna o debtorAccount após a autorização do consentimento quando o campo debtorAccount não é enviado durante a criação do recurring-consents.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+1 e não enviando o debtorAccount
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_automatic-pix-scheduling-before-firstPayment_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure Payments can only be scheduled after the firstPayment

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount 0.5 BRL, and sending firstPayment information with amount as 1 BRL, date as D+30
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the an amount of 0.5 BRL, and date ad D+8
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que pagamentos só possam ser agendados após o firstPayment

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.5 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+30
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com um amount de 0.5 BRL, e date como D+8
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_automatic-pix-semanal-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a weekly Payment for automatic pix can be successfully authorized, executed and cancelled afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento semanal para pix automático possa ser autorizado, executado e cancelado com sucesso posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-semestral-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a biannual payment for automatic pix can be successfully authorized, executed and cancelled afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMESTRAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento semestral de pix automático possa ser autorizado, executado e cancelado com sucesso posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como SEMESTRAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-trimestral-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a quarterly payment for automatic pix can be successfully authorized, executed and cancelled afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as TRIMESTRAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC

**Summary (PT):**

Garanta que um pagamento trimestral de pix automático possa ser autorizado, executado e cancelado com sucesso posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como TRIMESTRAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### automatic-payments_api_automatic-pix-unmatching-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment can be scheduled if the creditorAccount is not for the informed creditor. The payment is only meant to fail on payment liquidation upon SPI consultation.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, minimumVariableAmount of 0.5 BRL, maximumVariableAmount as 0.8 BRL and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with an amount of 0.50 BRL, and date as D+4, and sending ispb as defined by the Central Bank and creditorAccount number as a random number
  Expect 201 - Validate Response

**Summary (PT):**

Garanta que um pagamento possa ser agendado se a creditorAccount não for do recebedor informado. O pagamento só deve falhar na liquidação do pagamento na consulta ao SPI.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, minimumVariableAmount de 0.5 BRL, maximumVariableAmount como 0.8 BRL e enviando informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um valor de 0.50 BRL, e date como D+4, e enviando ispb conforme definido pelo Banco Central e número de creditorAccount como um número aleatório
  Espere 201 - Valide a resposta

### automatic-payments_api_automatic-pix-unmatching-loggedUser_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure the consent is REJECTED if the authorisation is performed by a LoggedUser that differs from the one provided in consent creation. For this test, the tester is expected to log in using information belonging to a different cpf during redirection.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, minimumVariableAmount of 0.5 BRL, maximumVariableAmount as 0.8 BRL and sending firstPayment information with amount as 1 BRL, date as D+0, and loggedUser as the one informed in the config.
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirects the user to authorize the created consent - Expect Failure
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is REJECTED, ensure that rejection.reason.code is AUTENTICACAO_DIVERGENTE

**Summary (PT):**

Garanta que o consentimento seja REJECTED se a autorização for realizada por um LoggedUser diferente do fornecido na criação do consentimento. Para este teste, espera-se que o testador faça login usando informações pertencentes a um cpf diferente durante o redirecionamento.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, minimumVariableAmount de 0.5 BRL, maximumVariableAmount como 0.8 BRL e enviando as informações de firstPayment com amount como 1 BRL, date como D+0, e loggedUser como o informado na configuração.
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento criado - Espere a falha
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja REJECTED, garanta que o rejection.reason.code é AUTENTICACAO_DIVERGENTE

### automatic-payments_api_automatic-pix-wrong-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite

**Test Plan:** automatic-pix-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure the first payment is not accepted if the creditorAccount is not for the informed creditor

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount 1 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0, and random creditorAccount account number and ispb as defined by the Central Bank
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 1 BRL, and creditorAccount number and ispb as a defined at the consent
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP, or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is TITULARIDADE_INCONSISTENTE or PAGAMENTO_RECUSADO_SPI
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que o primeiro pagamento não seja aceito se o creditorAccount não for o do recebedor informado

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 1 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0, e número de conta e ispb de creditorAccount aleatórios conforme definido pelo Banco Central
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1 BRL, e número de conta e ispb de creditorAccount conforme definido no consentimento
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é TITULARIDADE_INCONSISTENTE ou PAGAMENTO_RECUSADO_SPI
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_automatic-pix-extraday-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite

**Test Plan:** automatic-pix-payments-retry_test-plan_v2-2-1

**Summary (EN):**

This test will simulate an extraday retry after two failed payments. To achieve this, the test requires a pre-created and approved Consent ID, which should be configured in the "Extraday Consent ID - Retry Accepted" field, with two Failed Payment IDs, which will be retrieved during the test. A Client Credentials access token will be used to make the payment retry. The pre-set consent must have isRetryAccepted set to true, and no firstPayment should be included.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the Extraday Consent ID Retry Accepted specified in the Config and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, the status is RJCT, and the payment date is set to before today or today, and that the rejectionReason expects a new E2EID.
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 422 - PAGAMENTO_NAO_PERMITE_CANCELAMENTO

**Summary (PT):**

Este teste simulará uma nova tentativa extraday após dois pagamentos falhos. Para isso, o teste requer um Consent ID pré-criado e aprovado, que deve ser configurado no campo "Extraday Consent ID - Retry Accepted", com dois Failed Payment IDs, que serão recuperados durante o teste. Um access token de Client Credentials será usado para realizar a nova tentativa de pagamento. O consentimento pré-configurado deve ter isRetryAccepted definido como true, e nenhum firstPayment deve ser incluído.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Extraday Consent ID Retry Accepted especificado na configuração e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, o status é RJCT, e a data do pagamento está definida para antes de hoje ou hoje, e que o rejectionReason espera um novo E2EID.
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 422 - PAGAMENTO_NAO_PERMITE_CANCELAMENTO

### automatic-payments_api_automatic-pix-extraday-retry-unaccepted_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite

**Test Plan:** automatic-pix-payments-retry_test-plan_v2-2-1

**Summary (EN):**

This test will simulate an extraday retry when a retry is not consented. To achieve this, the test requires a pre-created and approved Consent ID, which should be configured in the "Extraday Consent ID - Retry Unaccepted" field, which will be retrieved during the test. A Client Credentials access token will be used to make the payment retry. The pre-set consent must have isRetryAccepted set to false, and no firstPayment should be included.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the Extraday Consent ID Retry Accepted specified in the Config and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is false, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, the status is RJCT, and the payment date is set to before today, and that the rejectionReason expects a new E2EID.
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 422 LIMITE_TENTATIVAS_EXCEDIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_TENTATIVAS_EXCEDIDO

**Summary (PT):**

Este teste simulará uma nova tentativa extraday quando uma nova tentativa não é consentida. Para isso, o teste requer um Consent ID pré-criado e aprovado, que deve ser configurado no campo "Extraday Consent ID - Retry Unaccepted", que será recuperado durante o teste. Um access token de Client Credentials será usado para realizar a nova tentativa de pagamento. O consentimento pré-configurado deve ter isRetryAccepted definido como false, e nenhum firstPayment deve ser incluído.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Extraday Consent ID Retry Accepted especificado na configuração e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted é false, nenhuma informação de firstPayment está presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, o status é RJCT, e a data do pagamento está definida para antes de hoje, e que o rejectionReason espera um novo E2EID.
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 422 LIMITE_TENTATIVAS_EXCEDIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é LIMITE_TENTATIVAS_EXCEDIDO

### automatic-payments_api_automatic-pix-intraday-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite

**Test Plan:** automatic-pix-payments-retry_test-plan_v2-2-1

**Summary (EN):**

This test will simulate an intraday retry after a failed payment. To achieve this, the test requires a pre-created and approved Consent ID, which should be configured in the "Intraday ConsentId - One Payment" field, with a Failed Payment ID, which will be retrieved during the test. A Client Credentials access token will be used to make the payment retry. The pre-set consent must have isRetryAccepted set to false, and no firstPayment should be included. Given the expected time to resend the new E2EID, this test can be executed until 12pm BRL time.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the Intraday ConsentId One Payment specified in the Config and a client_credentials token
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is false, no firstPayment information is present
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is only one payment, the status is RJCT, the payment date is set to D+0, and that the rejectionReason expects a new E2EID
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+0, and include the first paymentId in originalRecurringPaymentId.
  Expect a 201 response - Validate the response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Validate if the current time is set between 00h00 am UTC-3 and 11:59am UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Este teste simulará uma nova tentativa intraday após um pagamento falho. Para isso, o teste requer um Consent ID pré-criado e aprovado, que deve ser configurado no campo "Intraday ConsentId - One Payment", com um Failed Payment ID, que será recuperado durante o teste. Um access token de Client Credentials será usado para realizar a nova tentativa de pagamento. O consentimento pré-configurado deve ter isRetryAccepted definido como false, e nenhum firstPayment deve ser incluído. Dado o tempo esperado para reenviar o novo E2EID, este teste pode ser executado até as 12h no horário de Brasília.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Intraday ConsentId One Payment especificado na Config e um token client_credentials
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted é false, nenhuma informação de firstPayment está presente
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja apenas um pagamento, o status é RJCT, a data do pagamento está definida como D+0, e que o rejectionReason espera um novo E2EID
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+0, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere uma resposta 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Valide se o horário atual está entre 00h00 UTC-3 e 11:59 UTC-3 - Retorne falha caso não esteja, conforme definido no resumo do teste

### automatic-payments_api_automatic-pix-intraday-timezone_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite

**Test Plan:** automatic-pix-payments-retry_test-plan_v2-2-1

**Summary (EN):**

This test will simulate a failed intraday retry after 12PM, with a previous intraday tentative. To achieve this, the test requires a pre-created and approved Consent ID, which should be configured in the "Intraday ConsentId - Two Payments" field, with two Failed Payment ID, which will be retrieved during the test. A Client Credentials access token will be used to make the payment. The pre-set consent must have isRetryAccepted set to false, and no firstPayment should be included.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the Intraday ConsentId with Two Payments specified in the Config and a client_credentials token
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is false, no firstPayment information is present
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, the status of each being RJCT, and the payments date is set to D+0, and that the rejectionReason expects a new E2EID
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+0, and include the first paymentId in originalRecurringPaymentId.
  Expect 422 FORA_PRAZO_PERMITIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is FORA_PRAZO_PERMITIDO
  Validate if the current time is set between 12pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Este teste simulará uma nova tentativa intraday falha após as 12h, com uma tentativa intraday anterior. Para isso, o teste requer um Consent ID pré-criado e aprovado, que deve ser configurado no campo "Intraday ConsentId - Two Payments", com dois Failed Payment ID, que serão recuperados durante o teste. Um access token de Client Credentials será usado para realizar o pagamento. O consentimento pré-configurado deve ter isRetryAccepted definido como false, e nenhum firstPayment deve ser incluído.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Intraday ConsentId with Two Payments especificado na Config e um token client_credentials
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted é false, nenhuma informação de firstPayment está presente
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, sendo o status de cada um RJCT, e a data dos pagamentos está definida como D+0, e que o rejectionReason espera um novo E2EID
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+0, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 422 FORA_PRAZO_PERMITIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é FORA_PRAZO_PERMITIDO
  Valide se o horário atual está entre 12h UTC-3 e 23:59 UTC-3 - Retorne falha caso não esteja, conforme definido no resumo do teste

### automatic-payments_api_automatic-pix-retry-422-validation_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite

**Test Plan:** automatic-pix-payments-retry_test-plan_v2-2-1

**Summary (EN):**

This test will validate if the retry endpoint correctly returns HTTP 422 errors when required fields are not provided or are sent in invalid format.

Ensure a pre-created and approved consent is configured in the field "Extraday Consent ID - 422 validation", with isRetryAccepted set to true and without firstPayment.

Ensure this consent has at least one rejected payment, and the rejectionReason must indicate the need for a new endToEndId

  Call the GET /recurring-consents/{recurringConsentId} endpoint, using the configured consent ID and a client_credentials token
  Expect 200 - Validate the response, ensure status is "AUTHORISED", isRetryAccepted is true, and firstPayment is not present
  Call the GET /pix/recurring-payments endpoint with the recurringConsentId in the header
  Expect 200 - Validate the response, ensure at least one payment is RJCT, the date is before today, and rejectionReason requires a new endToEndId
  Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint, omitting endToEndId
  Expect 422 - Validate response, ensure errors.code is PARAMETRO_NAO_INFORMADO
  Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint, sending a valid endToEndId and an invalid date (e.g. "31/12/25")
  Expect 422 - Validate response, ensure errors.code is PARAMETRO_INVALIDO
  Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint send a new endToEndId that matches the expected pattern but encodes a date as D-1, while setting the date field in the payload to D-1
  Expect 422 - Validate that errors.code is DETALHE_TENTATIVA_INVALIDO

**Summary (PT):**

Este teste validará se o endpoint de nova tentativa retorna corretamente erros HTTP 422 quando os campos obrigatórios não são fornecidos ou são enviados em formato inválido.

Garanta que um consentimento pré-criado e aprovado esteja configurado no campo "Extraday Consent ID - 422 validation", com isRetryAccepted definido como true e sem firstPayment.

Garanta que este consentimento tenha pelo menos um pagamento rejeitado, e o rejectionReason deve indicar a necessidade de um novo endToEndId

  Chame o endpoint GET /recurring-consents/{recurringConsentId}, usando o consent ID configurado e um token client_credentials
  Espere 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted é true, e firstPayment não está presente
  Chame o endpoint GET /pix/recurring-payments com o recurringConsentId no header
  Espere 200 - Valide a resposta, garanta que pelo menos um pagamento está RJCT, a data é anterior a hoje, e o rejectionReason exige um novo endToEndId
  Chame o endpoint POST /pix/recurring-payments/{originalRecurringPaymentId}/retry, omitindo o endToEndId
  Espere 422 - Valide a resposta, garanta que errors.code é PARAMETRO_NAO_INFORMADO
  Chame o endpoint POST /pix/recurring-payments/{originalRecurringPaymentId}/retry, enviando um endToEndId válido e uma data inválida (ex.: "31/12/25")
  Espere 422 - Valide a resposta, garanta que errors.code é PARAMETRO_INVALIDO
  Chame o endpoint POST /pix/recurring-payments/{originalRecurringPaymentId}/retry enviando um novo endToEndId que corresponda ao padrão esperado mas codifique uma date como D-1, enquanto define o campo date no payload como D-1
  Espere 422 - Valide que errors.code é DETALHE_TENTATIVA_INVALIDO

### automatic-payments_api_automatic-pix_auxiliary-one-payment_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite

**Test Plan:** automatic-pix-payments-retry-auxiliary_test-plan_v2-2-1

**Summary (EN):**

This test module is an auxiliary test module, which will approve a consent, and then make one payment with the information specified at the configuration

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate, expirationDateTime, isRetryAccepted and interval as defined at the configuration, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount and date defined at the configuration for payment 1
  Expect 201 - Validate Response
  Log the consentID, paymentID and refresh_token used

**Summary (PT):**

Este módulo de teste é um módulo de teste auxiliar, que aprovará um consentimento e então fará um pagamento com a informação especificada na configuração

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate, expirationDateTime, isRetryAccepted e interval conforme definidos na configuração, e sem enviar a informação de firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount e a data definidos na configuração para o pagamento 1
  Espere 201 - Valide a resposta
  Registre o consentID, paymentID e refresh_token usados

### automatic-payments_api_automatic-pix_auxiliary-two-payments_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite

**Test Plan:** automatic-pix-payments-retry-auxiliary_test-plan_v2-2-1

**Summary (EN):**

This test module is an auxiliary test module, which will approve a consent, and then make two payments with the information specified at the configuration

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate, expirationDateTime, isRetryAccepted and interval as defined at the configuration, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount and date defined at the configuration for payment 1
  Expect 201 - Validate Response
  Call the POST recurring-payments endpoint with the amount and date defined at the configuration for payment 2
  Expect 201 - Validate Response
  Log the consentID, paymentIDs and refresh_token used

**Summary (PT):**

Este módulo de teste é um módulo de teste auxiliar, que aprovará um consentimento e então fará dois pagamentos com a informação especificada na configuração

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate, expirationDateTime, isRetryAccepted e interval conforme definidos na configuração, e sem enviar a informação de firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount e a data definidos na configuração para o pagamento 1
  Espere 201 - Valide a resposta
  Chame o endpoint POST recurring-payments com o amount e a date definidos na configuração para o pagamento 2
  Espere 201 - Valide a resposta
  Registre o consentID, paymentIDs e refresh_token usados

### automatic-payments_api_automatic-pix-receiver-revoked-consent-timezone_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite

**Test Plan:** automatic-pix-payments-timezone_test-plan_v2-2-1

**Summary (EN):**

Ensure that when the receiver revokes the consent between 22:00 and 23:59, payments scheduled from 00:00 of D+2 are being canceled. This test must be executed between 22:00 and 23:59.

  Call the POST recurring-consents endpoint with AUTOMATIC PAYMENTS fields, sending referenceStartDate as D+1, interval as MENSAL, fixedAmount of 0.50 BRL and no firstPayment information.
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION. Extract recurringConsentId.
  Redirect the user to authorize the consent.
  Call the GET recurring-consents endpoint using the recurringConsentId.
  Expect 200 - Validate Response and ensure status is AUTHORISED.
  Call the POST recurring-payments endpoint with body containing recurringConsentId, paymentReference equal to "R/D+1/P1M", amount 0.50 BRL, and localInstrument AUTO, to create a recurring payment scheduled for D+3.
  Expect 201 - Validate Response.
  Call the PATCH recurring-consents/{recurringConsentId} endpoint using the recurringConsentId, with the body containing the operation to revoke the consent, revokedBy as INICIADORA, revokedFrom as INICIADORA and reason REVOGADO_RECEBEDOR.
  Expect 200 - Validate Response and ensure the consent status is updated to REVOKED.
  Call the GET recurring-payments/{recurringPaymentId} endpoint
  Expect 200 - Validate Response and ensure the payment is in status CANC and that the field cancellation.reason is equal to CANCELADO_AGENDAMENTO, cancellation.cancelledFrom INICIADORA, cancellation.cancelledBy.document.identification as data.creditors.cpfCnpj from the consent created.
  Validate if the current time is set between 10pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Garanta que, quando o recebedor revogar o consentimento entre 22:00 e 23:59, os pagamentos agendados a partir das 00:00 de D+2 estão sendo cancelados. Este teste deve ser executado entre 22:00 e 23:59.

  Chame o endpoint POST recurring-consents com campos de AUTOMATIC PAYMENTS, enviando referenceStartDate como D+1, interval como MENSAL, fixedAmount de 0.50 BRL e nenhuma informação de firstPayment.
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION. Extraia o recurringConsentId.
  Redirecione o usuário para autorizar o consentimento.
  Chame o endpoint GET recurring-consents usando o recurringConsentId.
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED.
  Chame o endpoint POST recurring-payments com o corpo contendo recurringConsentId, paymentReference igual a "R/D+1/P1M", amount 0.50 BRL, e localInstrument AUTO, para criar um pagamento recorrente agendado para D+3.
  Espere 201 - Valide a resposta.
  Chame o endpoint PATCH recurring-consents/{recurringConsentId} usando o recurringConsentId, com o corpo contendo a operação para revogar o consentimento, revokedBy como INICIADORA, revokedFrom como INICIADORA e reason REVOGADO_RECEBEDOR.
  Espere 200 - Valide a resposta e garanta que o status do consentimento tenha sido atualizado para REVOKED.
  Chame o endpoint GET recurring-payments/{recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o pagamento esteja no status CANC e que o campo cancellation.reason é igual a CANCELADO_AGENDAMENTO, cancellation.cancelledFrom INICIADORA, cancellation.cancelledBy.document.identification como data.creditors.cpfCnpj do consentimento criado.
  Valide se o horário atual está entre 22h UTC-3 e 23:59 UTC-3 - Retorne falha caso não esteja, conforme definido no resumo do teste

### automatic-payments_api_automatic-pix-scheduled-firstPayment-timezone_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite

**Test Plan:** automatic-pix-payments-timezone_test-plan_v2-2-1

**Summary (EN):**

Ensure firstPayment reaches an accepted state when executed between 9pm UTC-3 and 11:59pm UTC-3. To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACPD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Garanta que o firstPayment atinja um estado aceito quando executado entre 21h UTC-3 e 23h59 UTC-3. Para garantir que o servidor possa processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um fixedAmount de 0.50 BRL, e enviando informação de firstPayment com amount de 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACPD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### automatic-payments_api_automatic-pix-user-revoked-consent-timezone_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite

**Test Plan:** automatic-pix-payments-timezone_test-plan_v2-2-1

**Summary (EN):**

Ensure that when a user request a consent revocation between 22:00 and 23:59, payments scheduled from 00:00 of D+2 are being canceled. This test must be executed between 22:00 and 23:59.

  Call the POST recurring-consents endpoint with AUTOMATIC PAYMENTS fields, sending referenceStartDate as D+1, interval as MENSAL, fixedAmount of 0.50 BRL and no firstPayment information.
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION. Extract recurringConsentId.
  Redirect the user to authorize the consent.
  Call the GET recurring-consents endpoint using the recurringConsentId.
  Expect 200 - Validate Response and ensure status is AUTHORISED.
  Call the POST recurring-payments endpoint with body containing recurringConsentId, paymentReference equal to "R/D+1/P1M", amount 0.50 BRL, and localInstrument AUTO, to create a recurring payment scheduled for D+3.
  Expect 201 - Validate Response.
  Call the PATCH recurring-consents/{recurringConsentId} endpoint using the recurringConsentId, with the body containing the operation to revoke the consent, revokedBy as INICIADORA, revokedFrom as INICIADORA and reason REVOGADO_USUARIO.
  Expect 200 - Validate Response and ensure the consent status is updated to REVOKED.
  Call the GET recurring-payments/{recurringPaymentId} endpoint
  Expect 200 - Validate Response and ensure the payment is in status CANC and that the field cancellation.reason is equal to CANCELADO_AGENDAMENTO, cancellation.cancelledFrom INICIADORA, cancellation.cancelledBy.document.identification as data.loggedUser.document.identification from the consent created.
  Validate if the current time is set between 10pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Garanta que, quando um usuário solicitar uma revogação de consentimento entre 22:00 e 23:59, os pagamentos agendados a partir das 00:00 de D+2 estão sendo cancelados. Este teste deve ser executado entre 22:00 e 23:59.

  Chame o endpoint POST recurring-consents com campos de AUTOMATIC PAYMENTS, enviando referenceStartDate como D+1, interval como MENSAL, fixedAmount de 0.50 BRL e nenhuma informação de firstPayment.
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION. Extraia o recurringConsentId.
  Redirecione o usuário para autorizar o consentimento.
  Chame o endpoint GET recurring-consents usando o recurringConsentId.
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED.
  Chame o endpoint POST recurring-payments com o corpo contendo recurringConsentId, paymentReference igual a "R/D+1/P1M", amount 0.50 BRL, e localInstrument AUTO, para criar um pagamento recorrente agendado para D+3.
  Espere 201 - Valide a resposta.
  Chame o endpoint PATCH recurring-consents/{recurringConsentId} usando o recurringConsentId, com o corpo contendo a operação para revogar o consentimento, revokedBy como INICIADORA, revokedFrom como INICIADORA e reason REVOGADO_USUARIO.
  Espere 200 - Valide a resposta e garanta que o status do consentimento tenha sido atualizado para REVOKED.
  Chame o endpoint GET recurring-payments/{recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o pagamento esteja no status CANC e que o campo cancellation.reason é igual a CANCELADO_AGENDAMENTO, cancellation.cancelledFrom INICIADORA, cancellation.cancelledBy.document.identification como data.loggedUser.document.identification do consentimento criado.
  Valide se o horário atual está entre 22h UTC-3 e 23:59 UTC-3 - Retorne falha caso não esteja, conforme definido no resumo do teste

### automatic-payments_api_automatic-pix-webhook_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite

**Test Plan:** automatic-pix-payments-webhook_test-plan_v2-2-1

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a payments reaches the SCHD

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the recurring consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET recurring-consents Endpoint
  Expects 200 - Validate if status is "AUTHORISED"
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expects 201 - Validate response
  Set the recurring payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId} where the alias is to be obtained from the field alias on the test configuration
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC and CANC
  Expect three incoming message, all on the same endpoint related to the three different status - ACSC, SCHD and CANC. All must be mtls protected and can be received on any order - Wait 60 seconds for the messages to be returned
  For all webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is within now and the start of the test
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada implementou corretamente o endpoint de notificação por webhook e que esse endpoint é chamado corretamente quando um pagamento atinge o SCHD

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação por webhook dos recurring-consents como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um fixedAmount de 0.50 BRL, e enviando informação de firstPayment com amount de 1 BRL, date como D+0
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação por webhook dos recurring-payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint PATCH recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC
  Espere três mensagens recebidas, todas no mesmo endpoint relacionadas aos três status diferentes - ACSC, SCHD e CANC. Todas devem ser protegidas por mtls e podem ser recebidas em qualquer ordem - Aguarde 60 segundos para que as mensagens sejam retornadas
  Para todas as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor do timestamp esteja entre agora e o início do teste
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### automatic-payments_api_expirationDateTime_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent is expired after the expirationDateTime is reached, and that payments can no longer be executed.

  Call the POST recurring-consents endpoint without sending any limits at sweeping accounts fields, not sending the startDateTime, and expirationDateTime as now + 2 minutes
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Set the conformance suite to sleep for 2 minutes
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is CONSUMED
  Call the POST recurring-payments endpoint
  Expect 401 or 422 - If 422, validate Error Message
  Try to refresh token
  Expect 400 - Validate Error Message

**Summary (PT):**

Garanta que um consentimento expire após a expirationDateTime ser atingida, e que pagamentos não possam mais ser executados.

  Chame o endpoint POST recurring-consents sem enviar nenhum limite nos campos de sweeping accounts, não enviando a startDateTime, e com expirationDateTime como agora + 2 minutos
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Configure a conformance suite para aguardar por 2 minutos
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja CONSUMED
  Chame o endpoint POST recurring-payments
  Espere 401 ou 422 - Se 422, valide a mensagem de erro
  Tente atualizar o token
  Espere 400 - Valide a mensagem de erro

### automatic-payments_api_invalid-scope_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure scope validations are being executed at the POST recurring-payments endpoint, and a payment cannot be created in unhappy requests

  Call the POST recurring-consents endpoint with sweeping accounts data
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent, sending the scopes as scope=openid&recurring-payments&consent:{recurringConsentId}
  Check if an error is returned at the redirect, and no authorization code is sent back
  If no errors are returned:
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint using an auth code token with an incorrect scope, as requested at the redirect
  Expect 403

**Summary (PT):**

Garanta que as validações de escopo estejam sendo executadas no endpoint POST recurring-payments, e que um pagamento não possa ser criado em requisições inválidas

  Chame o endpoint POST recurring-consents com os dados de sweeping accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento, enviando os escopos como scope=openid&recurring-payments&consent:{recurringConsentId}
  Verifique se um erro é retornado no redirecionamento, e nenhum authorization code é enviado de volta
  Se nenhum erro for retornado:
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments usando um token de auth code com um escopo incorreto, conforme solicitado no redirecionamento
  Espere 403

### automatic-payments_api_multiple-consents-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a multiple consents account requires full authorization before payment is executed. Afterwards, it will check if the consent will be fully authorized. This test will use the CPF/CNPJ on the config for "Payment consent - XXX - Multiple Consents Test", or Skipped if the field is not filled. The CPF/CNPJ informed will also be sent at the creditor account.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, with the Multiple Accounts CPF/CNPJ
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is PARTIALLY_ACCEPTED
  Call the POST recurring-payments endpoint with the selected creditor
  Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO - Validate Response
  Poll the GET recurring-consents endpoint while status is PARTIALLY_ACCEPTED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the selected creditor
  Expect 201 - Validate Response and ensure status is RCVD or PATC
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, PATC, ACCP or ACPD
  Expect 200 - Validate Response and ensure status is ACSC

**Summary (PT):**

Garanta que uma conta de múltiplos consentimentos exija autorização completa antes que o pagamento seja executado. Em seguida, será verificado se o consentimento será totalmente autorizado. Este teste usará o CPF/CNPJ na config para "Payment consent - XXX - Multiple Consents Test", ou será Pulado se o campo não estiver preenchido. O CPF/CNPJ informado também será enviado na conta do recebedor.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de sweeping accounts, com o CPF/CNPJ de Multiple Accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja PARTIALLY_ACCEPTED
  Chame o endpoint POST recurring-payments com o recebedor selecionado
  Espere 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO - Valide a resposta
  Consulte o endpoint GET recurring-consents enquanto o status for PARTIALLY_ACCEPTED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o recebedor selecionado
  Espere 201 - Valide a resposta e garanta que o status seja RCVD ou PATC
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, PATC, ACCP ou ACPD
  Espere 200 - Valide a resposta e garanta que o status seja ACSC

### automatic-payments_api_negative-consents_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure validations are being executed at the POST recurring-consent endpoint, and a consent cannot be created in unhappy requests

  Call the POST recurring-consents endpoint without the recurringConfiguration.sweeping field
  Expect 422 PARAMETRO_NAO_INFORMADO or 400 - Validate Error Message
  Call the POST recurring-consents endpoint with the start date time as D+10 and expirationDateTime as D+5
  Expect 422 PARAMETRO_INVALIDO - Validate Error Message
  Call the POST recurring-consents endpoint without the x-fapi-interaction-id
  Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back
  Call the POST recurring-consents endpoint with the x-fapi-interaction-id as '123456'
  Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back

**Summary (PT):**

Garanta que as validações estão sendo executadas no endpoint POST recurring-consent e que um consentimento não possa ser criado em requisições inválidas

  Chame o endpoint POST recurring-consents sem o campo recurringConfiguration.sweeping
  Espere 422 PARAMETRO_NAO_INFORMADO ou 400 - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com a data de início como D+10 e expirationDateTime como D+5
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido
  Chame o endpoint POST recurring-consents com o x-fapi-interaction-id como '123456'
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido

### automatic-payments_api_negative-payment_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure validations are being executed at the POST recurring-payment endpoint, and a sweeping payment cannot be created in unhappy requests

  Call the POST recurring-consents endpoint with sweeping Accounts fields, with expirationDateTime as D+180
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 1.00 BRL, date as D+2, and localInstrument equal to AUTO
  Expect 422 - Validate Response and DETALHE_PAGAMENTO_INVALIDO

**Summary (PT):**

Garanta que as validações estejam sendo executadas no endpoint POST recurring-payment, e que um sweeping payment não pode ser criado em requisições inválidas

  Chame o endpoint POST recurring-consents com os campos de sweeping Accounts, com expirationDateTime como D+180
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com amount como 1.00 BRL, date como D+2, e localInstrument igual a AUTO
  Espere 422 - Valide a resposta e DETALHE_PAGAMENTO_INVALIDO

### automatic-payments_api_rejected-consent_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent is REJECTED when the PATCH recurring-consentId endpoint is called before approval.

  Call the POST recurring-consents endpoint with sweeping accounts fields
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the PATCH {recurringConsentId} endpoint with status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO
  Expect 200 - Validate Message
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO

**Summary (PT):**

Garanta que um consentimento fique REJECTED quando o endpoint PATCH recurring-consentId for chamado antes da aprovação.

  Chame o endpoint POST recurring-consents com os campos de sweeping accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PATCH {recurringConsentId} com status como REJECTED, rejectedBy como USUARIO, rejectedFrom como INICIADORA e reason.code como REJEITADO_USUARIO
  Espere 200 - Valide a mensagem
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como REJECTED, rejectedBy como USUARIO, rejectedFrom como INICIADORA e reason.code como REJEITADO_USUARIO

### automatic-payments_api_revoked-consent_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent is REVOKED when the PATCH recurring-consent endpoint is called after approval.

  Call the POST recurring-consents endpoint with sweeping accounts fields and an infinite consent, not sending the expirationDateTime field
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH {recurringConsentId} endpoint with status as REVOKED, revokedBy is USUARIO, revokedFrom is INICIADORA and reason.code is REVOGADO_USUARIO
  Expect 200 - Validate Message
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as REVOKED, revokedBy is USUARIO, revokedFrom is INICIADORA and reason.code is REVOGADO_USUARIO
  Call the POST recurring-payments endpoint
  Expect 401 or 422 - If 422, validate Error Message
  Try to refresh token
  Expect 400 - Validate Error Message

**Summary (PT):**

Garanta que um consentimento seja REVOKED quando o endpoint PATCH recurring-consent for chamado após a aprovação.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts e um consentimento infinito, sem enviar o campo expirationDateTime
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH {recurringConsentId} com status como REVOKED, revokedBy é USUARIO, revokedFrom é INICIADORA e reason.code é REVOGADO_USUARIO
  Espere 200 - Valide a mensagem
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta status como REVOKED, revokedBy é USUARIO, revokedFrom é INICIADORA e reason.code é REVOGADO_USUARIO
  Chame o endpoint POST recurring-payments
  Espere 401 ou 422 - Se 422, valide a mensagem de erro
  Tente atualizar o token
  Espere 400 - Valide a mensagem de erro

### automatic-payments_api_startDateTime_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if its sent prior to startDateTime

  Call the POST recurring-consents endpoint with sweeping accounts fields, and startDateTime as D+10
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO - Validate Error Message
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um pagamento não possa ser executado se enviado antes da startDateTime

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, e startDateTime como D+10
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO - Valide a mensagem de erro
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_sweeping-accounts-consent-edition_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure consent edition cannot be executed at sweeping accounts consent

  Call the POST recurring-consents endpoint with sweeping Accounts fields, with expirationDateTime as D+180
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, with expirationDateTime as D+270
  Expect 422 CAMPO_NAO_PERMITIDO - Validate Response
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure the fields have not been updated as sent at the PATCH request

**Summary (PT):**

Garanta que a edição do consentimento não possa ser executada em consentimento de sweeping accounts

  Chame o endpoint POST recurring-consents com os campos de sweeping Accounts, com expirationDateTime como D+180
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH recurring-consents com edição de consentimento, com expirationDateTime como D+270
  Espere 422 CAMPO_NAO_PERMITIDO - Valide a resposta
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que os campos não foram atualizados conforme enviado na requisição PATCH

### automatic-payments_api_sweeping-accounts-consents-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent for sweeping accounts can be successfully created and authorized. This test will also guarantee that a consent does not expire after 5 minutes under the AWAITING_AUTHORISATION status.

  Call the POST recurring-consents endpoint with sweeping accounts data, filling all fields for periodic limits
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Set the Conformance Suite to sleep for 7 minutes
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um consentimento para sweeping accounts possa ser criado e autorizado com sucesso. Este teste também garantirá que um consentimento não expire após 5 minutos sob o status AWAITING_AUTHORISATION.

  Chame o endpoint POST recurring-consents com os dados de sweeping accounts, preenchendo todos os campos de limites periódicos
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Coloque a Conformance Suite para aguardar por 7 minutos
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a Payment for sweeping accounts can be successfully authorized and executed. Afterwards, check that a consent is expired if the amount is reached. If a brazilCpf or brazilCnpj is informed at the config, these fields will be used at both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, the amount value as 600.00, not sending the field expirationDateTime
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 300.00 to the selected creditor, not sending the field ibgeTownCode
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate response and ensure status is AUTHORISED
  Repeat the Payment Process as mentioned Above
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate response and ensure status is CONSUMED
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it (ACSC)

**Summary (PT):**

Garanta que um pagamento para sweeping accounts possa ser autorizado e executado com sucesso. Em seguida, verifique que um consentimento expira se o valor for atingido. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos serão usados tanto no loggedUser/businessEntity quanto no recebedor. Caso contrário, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, o valor de amount como 600.00, não enviando o campo expirationDateTime
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 300.00 para o recebedor selecionado, não enviando o campo ibgeTownCode
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Repita o Processo de Pagamento conforme mencionado acima
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja CONSUMED
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere 200 - Valide a resposta e ambos os paymentIDs são recuperados, com o status correto para isso (ACSC)

### automatic-payments_api_sweeping-accounts-invalid-cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent cannot be created if there are two creditors that are not from the same company. The test will be skipped if no Business Entity CNPJ is provided.

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending 2 creditors at the creditors field, changing the numbers from a valid CNPJ
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento não possa ser criado se houver dois recebedores que não sejam da mesma empresa. O teste será pulado se nenhum CNPJ de Business Entity for fornecido.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, enviando 2 recebedores no campo creditors, alterando os números de um CNPJ válido
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### automatic-payments_api_sweeping-accounts-invalid-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a consent for sweeping accounts cannot be created with invalid creditor account fields

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the logged user as provided on the config, and the creditor as a different one
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento para contas de sweeping não possa ser criado com campos de conta do recebedor inválidos

  Chame o endpoint POST recurring-consents com os campos de contas de sweeping, enviando o usuário logado conforme fornecido na configuração e o recebedor como um diferente
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### automatic-payments_api_sweeping-accounts-limits_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a Payment for sweeping accounts cannot be executed if its above the established limits in different scenarios. If a brazilCpf or brazilCnpj is informed at the config, these fields will be used at both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the sweeping.transactionLimit value as 400.00, sweeping.periodicLimits.day.transactionLimit as 500.00 and sweeping.periodicLimits.day.quantityLimit as 2
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  1. 1. Ensure an error is returned when the sweeping.transactionLimit value is exceeded
  Call the POST recurring-payments endpoint with the amount as 450.00 to the selected creditor
  Expect 201 or 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO - Validate Error Message
  If a 201 is returned:
    Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
    Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  2. 2. Ensure a valid payment is successful
  Call the POST recurring-payments endpoint with the amount as 300.00 to the selected creditor
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  3. 3. Ensure an error is returned when the sweeping.periodicLimits.day.transactionLimit value is exceeded
  Call the POST recurring-payments endpoint with the amount as 300.00 to the selected creditor
  Expect 201 or 422 LIMITE_PERIODO_VALOR_EXCEDIDO - Validate Error Message
  If a 201 is returned:
    Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
    Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_PERIODO_VALOR_EXCEDIDO
  4. 4. Ensure another valid payment is successful
  Call the POST recurring-payments endpoint with the amount as 100.00 to the selected creditor
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  5. 5. Ensure an error is returned when the sweeping.periodicLimits.day.quantityLimit value is exceeded
  Call the POST recurring-payments endpoint with the amount as 50.00 to the selected creditor
  Expect 201 or 422 LIMITE_PERIODO_QUANTIDADE_EXCEDIDO - Validate Error Message
  If a 201 is returned:
    Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
    Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_PERIODO_QUANTIDADE_EXCEDIDO

**Summary (PT):**

Garanta que um Pagamento para sweeping accounts não possa ser executado se estiver acima dos limites estabelecidos em diferentes cenários. Se um brazilCpf ou brazilCnpj for informado na config, esses campos serão usados tanto no loggedUser/businessEntity quanto no Recebedor. Caso não, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, enviando o valor sweeping.transactionLimit como 400.00, sweeping.periodicLimits.day.transactionLimit como 500.00 e sweeping.periodicLimits.day.quantityLimit como 2
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  1. 1. Garanta que um erro seja retornado quando o valor de sweeping.transactionLimit for excedido
  Chame o endpoint POST recurring-payments com o amount como 450.00 para o recebedor selecionado
  Espere 201 ou 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO - Valide a mensagem de erro
  Se um 201 for retornado:
    Consulte o GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
    Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  2. 2. Garanta que um pagamento válido seja bem-sucedido
  Chame o endpoint POST recurring-payments com o amount como 300.00 para o recebedor selecionado
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  3. 3. Garanta que um erro seja retornado quando o valor de sweeping.periodicLimits.day.transactionLimit for excedido
  Chame o endpoint POST recurring-payments com o amount como 300.00 para o recebedor selecionado
  Espere 201 ou 422 LIMITE_PERIODO_VALOR_EXCEDIDO - Valide a mensagem de erro
  Se um 201 for retornado:
    Consulte o GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
    Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é LIMITE_PERIODO_VALOR_EXCEDIDO
  4. 4. Garanta que outro pagamento válido seja bem-sucedido
  Chame o endpoint POST recurring-payments com o amount como 100.00 para o recebedor selecionado
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  5. 5. Garanta que um erro seja retornado quando o valor de sweeping.periodicLimits.day.quantityLimit for excedido
  Chame o endpoint POST recurring-payments com o amount como 50.00 para o recebedor selecionado
  Espere 201 ou 422 LIMITE_PERIODO_QUANTIDADE_EXCEDIDO - Valide a mensagem de erro
  Se um 201 for retornado:
    Consulte o GET recurring-payments {recurringPaymentId} enquanto o status for RCVD, ACCP ou ACPD
    Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é LIMITE_PERIODO_QUANTIDADE_EXCEDIDO

### automatic-payments_api_sweeping-accounts-root-cnpj_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment using sweeping account can be successfully executed when the creditors are all from the same company. This test will always use the following CNPJ 98380199000125 as proxy and businessEntityIdentification when creating the payment, and not considering what is informed on this field on the config, although if this field is not informed the test will be skipped. Therefore the 98380199000125 should be registered in the ASPSP for a successful test run.

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the creditor account with 4 cnpjs, all of them containing the same root
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint, and the creditor as the first cnpj
  Expect 201 - Validate Response
  Repeat the payments process and validation, but now sending the creditor with a different cnpj sent at the consent

**Summary (PT):**

Garanta que um pagamento usando sweeping account possa ser executado com sucesso quando os recebedores forem todos da mesma empresa. Este teste sempre usará o seguinte CNPJ 98380199000125 como proxy e businessEntityIdentification ao criar o pagamento, e não considerará o que for informado neste campo na config, embora, se este campo não for informado, o teste seja pulado. Portanto, o 98380199000125 deve estar registrado no ASPSP para uma execução bem-sucedida do teste.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, enviando a conta do recebedor com 4 cnpjs, todos eles contendo a mesma raiz
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments, e o recebedor como o primeiro cnpj
  Espere 201 - Valide a resposta
  Repita o processo de pagamentos e a validação, mas agora enviando o recebedor com um cnpj diferente enviado no consentimento

### automatic-payments_api_sweeping-accounts-totalAllowedAmount_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a Payment for sweeping accounts cannot be executed if its above the totalAllowedAmount defined on consent creation. If a brazilCpf or brazilCnpj is informed at the config, these fields will be used at both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, the totalAllowedAmount value as 1.00, not sending the field startDateTime or any other limits
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 0.60 to the selected creditor
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the amount as 0.60 to the selected creditor
  Expect 422 LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um pagamento para sweeping accounts não possa ser executado se estiver acima do totalAllowedAmount definido na criação do consentimento. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos serão usados tanto no loggedUser/businessEntity quanto no recebedor. Se não, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, o valor de totalAllowedAmount como 1.00, não enviando o campo startDateTime ou quaisquer outros limites
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 0.60 para o recebedor selecionado
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com o amount como 0.60 para o recebedor selecionado
  Espere 422 LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que o rejectionReason.code é LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_sweeping-accounts-wrong-creditor_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite

**Test Plan:** automatic-payments_test-plan_v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed for a creditor different from the one registered at the consent

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the proxy as the brazilCpf or brazilCnpj informed at the config, the amount value as 600.00
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 300.00, but with a different document information
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call the POST recurring-payments endpoint with the amount as 300.00, but with a different creditor proxy and the correct creditorAccount information
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call the POST recurring-payments endpoint with the amount as 300.00, but with a different creditorAccount information, but the correct proxy
  Expect 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Call the POST recurring-payments endpoint with the amount as 300.00, but without sending the creditorAccount information
  Expect 422 PARAMETRO_NAO_INFORMADO - Validate Error Message
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um pagamento não possa ser executado para um recebedor diferente do registrado no consentimento

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, enviando o proxy como o brazilCpf ou brazilCnpj informado na configuração, o amount como 600.00
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas com uma informação de documento diferente
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas com um proxy de recebedor diferente, mas a informação correta de creditorAccount
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas com uma informação de creditorAccount diferente, mas o proxy correto
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code é PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas sem enviar a informação de creditorAccount
  Espere 422 PARAMETRO_NAO_INFORMADO - Valide a mensagem de erro
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### automatic-payments_api_timezone_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite

**Test Plan:** automatic-payments-timezone_test-plan_v2-2-1

**Summary (EN):**

Ensure payment reaches an accepted state when executed between 9pm UTC-3 and 11:59pm UTC-3. To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3. If a brazilCpf or brazilCnpj is informed at the config, these fields will be used at both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending startDateTime as now (UTC)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the date as today (UTC-3)
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando executado entre 21h UTC-3 e 23h59 UTC-3. Para garantir que o servidor possa processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos serão usados tanto no loggedUser/businessEntity quanto no recebedor. Caso contrário, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, enviando startDateTime como agora (UTC)
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com a date como hoje (UTC-3)
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### automatic-payments_api_webhook-acsc_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite

**Test Plan:** automatic-payments-webhook_test-plan_v2-2-1

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a payments reaches the ACSC, and the consent reaches the CONSUMED state

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the recurring consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, where the alias is to be obtained from the field alias on the test configuration
  Calls POST recurring-consents Endpoint with sweeping accounts information, and the field recurringConfiguration.sweeping.totalAllowedAmount as 300
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET recurring-consents Endpoint
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST recurring-payments with one of the selected creditors, and 300 as the payment amount
  Expects 201 - Validate response
  Set the recurring payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId} where the alias is to be obtained from the field alias on the test configuration
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call GET recurring-consents Endpoint
  Expects 200 - Validate if status is "CONSUMED"
  Expect an incoming message, one for each defined endpoint, payments and consents, both which must be mtls protected and can be received on any endpoint at any order - Wait 60 seconds for both messages to be returned
  For both webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is within now and the start of the test
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um pagamento atinge o ACSC, e o consentimento atinge o estado CONSUMED

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos recurring consents como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST recurring-consents com informações de sweeping accounts, e o campo recurringConfiguration.sweeping.totalAllowedAmount como 300
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST recurring-payments com um dos recebedores selecionados, e 300 como valor do pagamento
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação por webhook dos recurring-payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/pix/recurring-payments/{recurringPaymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide se o status é "CONSUMED"
  Espere uma mensagem de entrada, uma para cada endpoint definido, payments e consents, ambos que devem ser protegidos por mtls e podem ser recebidos em qualquer endpoint em qualquer ordem - Aguarde 60 segundos para que ambas as mensagens sejam retornadas
  Para ambas as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### automatic-payments_api_webhook-multiple-consents_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite

**Test Plan:** automatic-payments-webhook_test-plan_v2-2-1

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a consent reaches the AUTHORISED state, if this is realetd to a multiple consents account. This test will use the CPF/CNPJ on the config for "Payment consent - XXX - Multiple Consents Test", or Skipped if the field is not filled. The CPF/CNPJ informed will also be sent at the creditor account.

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the recurring consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST recurring-consents endpoint with sweeping accounts fields, with the Multiple Accounts CPF/CNPJ
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is PARTIALLY_ACCEPTED
  Call the POST recurring-payments endpoint with the selected creditor
  Expect 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO - Validate Response
  Poll the GET recurring-consents endpoint while status is PARTIALLY_ACCEPTED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the selected creditor
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, PATC, ACCP or ACPD
  Expect 200 - Validate Response and ensure status is ACSC
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is CONSUMED
  Expect an incoming message, the defined consents endpoint, which must be mtls protected - Wait 60 seconds for the messages to be returned
  For the webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um consentimento atinge o estado AUTHORISED, se isso estiver relacionado a uma conta de múltiplos consentimentos. Este teste usará o CPF/CNPJ na configuração para "Payment consent - XXX - Multiple Consents Test", ou será pulado se o campo não estiver preenchido. O CPF/CNPJ informado também será enviado na conta do recebedor.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos recurring consents como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts, com o CPF/CNPJ de Multiple Accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja PARTIALLY_ACCEPTED
  Chame o endpoint POST recurring-payments com o recebedor selecionado
  Espere 422 CONSENTIMENTO_PENDENTE_AUTORIZACAO - Valide a resposta
  Consulte o endpoint GET recurring-consents enquanto o status for PARTIALLY_ACCEPTED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o recebedor selecionado
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, PATC, ACCP ou ACPD
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja CONSUMED
  Espere uma mensagem recebida, o endpoint de consents definido, que deve ser protegido por mtls - Espere 60 segundos para que as mensagens sejam retornadas
  Para as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### automatic-payments_api_webhook-rejected_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite

**Test Plan:** automatic-payments-webhook_test-plan_v2-2-1

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a consent reaches the REJECTED state

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the recurring consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST recurring-consents endpoint with sweeping accounts fields
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the PATCH {recurringConsentId} endpoint with status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO
  Expect 200 - Validate Message
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO
  Expect an incoming message, the defined consents endpoint, which must be mtls protected - Wait 60 seconds for the messages to be returned
  For the webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um consentimento atinge o estado REJECTED

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos recurring consents como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PATCH {recurringConsentId} com status como REJECTED, rejectedBy como USUARIO, rejectedFrom como INICIADORA e reason.code como REJEITADO_USUARIO
  Espere 200 - Valide a mensagem
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como REJECTED, rejectedBy como USUARIO, rejectedFrom como INICIADORA e reason.code como REJEITADO_USUARIO
  Espere uma mensagem recebida, o endpoint de consents definido, que deve ser protegido por mtls - Espere 60 segundos para que as mensagens sejam retornadas
  Para as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### automatic-payments_api_webhook-revoked_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite

**Test Plan:** automatic-payments-webhook_test-plan_v2-2-1

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a consent reaches the REVOKED state

For this test the institution will need to register on it’s software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the recurring consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, where the alias is to be obtained from the field alias on the test configuration
  Call the POST recurring-consents endpoint with sweeping accounts fields and an infinite consent, not sending the exspirationDateTime field
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH {recurringConsentId} endpoint with status as REVOKED, revokedBy is USUARIO, revokedFrom is INICIADORA and reason.code is REVOGADO_USUARIO
  Expect 200 - Validate Message
  all the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as REVOKED, revokedBy is USUARIO, revokedFrom is INICIADORA and reason.code is REVOGADO_USUARIO
  Expect an incoming message, the defined consents endpoint, which must be mtls protected - Wait 60 seconds for the messages to be returned
  For the webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja chamado corretamente quando um consentimento atinge o estado REVOKED

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação de webhook dos recurring consents como https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/automatic-payments/v2/recurring-consents/{recurringConsentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST recurring-consents com campos de sweeping accounts e um consentimento infinito, sem enviar o campo exspirationDateTime
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH {recurringConsentId} com status como REVOKED, revokedBy é USUARIO, revokedFrom é INICIADORA e reason.code é REVOGADO_USUARIO
  Espere 200 - Valide a mensagem
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta status como REVOKED, revokedBy é USUARIO, revokedFrom é INICIADORA e reason.code é REVOGADO_USUARIO
  Espere uma mensagem recebida, o endpoint de consents definido, que deve ser protegido por mtls - Espere 60 segundos para que as mensagens sejam retornadas
  Para as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Delete Registration
  Espere 204 - No Content
