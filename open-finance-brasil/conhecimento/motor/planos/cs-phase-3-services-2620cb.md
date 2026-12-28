# CS-Phase-3-Services

Fonte: `wiki/uploads/9275a89d16e42c4b20add2637b7b5101/CS-Phase-3-Services.xlsx`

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
