# FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Open-FVP

Fonte: `wiki/uploads/9231e17e2eca4aa9ec8b869dfbb2ca13/FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp_automatic-payments_api_automatic-pix-consent-edition-negative_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure consent edition cannot be applied if it goes against any of the defined business rules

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

### fvp_automatic-payments_api_automatic-pix-consent-edition-permissive_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure consent edition can be applied to make limits more permissive

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, a maximumVariableAmount of 0.25 BRL, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", not sending the expirationDateTime field, and maximumVariableAmount as 0.5 BRL
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET recurring-consents endpoint
  Expect 200 - Validate response, ensure status is AUTHORISED and ensure that fields are as the PATCH Request, and that the field updatedAtDateTime has been updated
  Call the POST recurring-payments endpoint with amount as 0.3 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD

**Summary (PT):**

Garanta que a edição do consentimento possa ser aplicada para tornar os limites mais permissivos

  Chame o endpoint POST recurring-consents com os campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, um maximumVariableAmount de 0.25 BRL, e não enviando as informações de firstPayment
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint PATCH recurring-consents com edição de consentimento, enviando o nome do recebedor como "Openflix", não enviando o campo expirationDateTime, e maximumVariableAmount como 0.5 BRL
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta, garanta que o status seja AUTHORISED e garanta que os campos estão conforme a requisição PATCH e que o campo updatedAtDateTime tenha sido atualizado
  Chame o endpoint POST recurring-payments com amount como 0.3 BRL, e date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD

### fvp_automatic-payments_api_automatic-pix-failed-firstPayment_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a payment can be scheduled even when the firstPayment has failed

  Call the POST recurring-consents endpoint with automatic pix fields, with startDateTime as D+1, interval as SEMANAL, a fixed Amount of 0.5 BRL, and sending firstPayment with amount as 1 BRL, date as D+0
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
  Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the GET recurring-payments sending the recurringConsentId on the header

Expect 200 - Validate Response and that at least one paymentID is retrieved, with the correct status for it as SCHD

**Summary (PT):**

Garanta que um pagamento possa ser agendado mesmo quando o firstPayment tenha falhado

  Chame o endpoint POST recurring-consents com campos de pix automático, com startDateTime como D+1, interval como SEMANAL, um Amount fixo de 0.5 BRL, e enviando firstPayment com amount como 1 BRL, date como D+0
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
  Chame o GET recurring-payments enviando o recurringConsentId no header

Espere 200 - Valide a resposta e que pelo menos um paymentID seja recuperado, com o status correto como SCHD

### fvp_automatic-payments_api_automatic-pix-firstPayment-invalid-creditor_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_automatic-pix-fixedAmount_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if different from the fixedAmount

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
  Call the POST recurring-payments endpoint with an amount of 1 BRL, and date as D+4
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
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com um amount de 1 BRL, e date como D+4
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### fvp_automatic-payments_api_automatic-pix-invalid-dates-later_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_automatic-pix-invalid-dates-sooner_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_automatic-pix-maximumVariableAmount_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_automatic-pix-no-limits_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a payment without limits or a first payment can be created and scheduled

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+2, expirationDateTime as D+180, interval as SEMANAL, without sending fixedAmount, maximumVariableAmount, minimumVariableAmount and firstPaymentInformation
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as 1 BRL, and date as D+3
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the POST recurring-payments endpoint with a payment for D+10, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the GET recurring-payments sending the recurringConsentId on the header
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
  Chame o GET recurring-payments enviando o recurringConsentId no header
  Espere 200 - Valide a resposta e ambos os paymentIDs são recuperados, com o status correto para isso, como SCHD e SCHD

### fvp_automatic-payments_api_automatic-pix-referenceStartDate_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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
  Call the POST recurring-payments endpoint with an amount of 0.5 BRL, date as D+4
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
  Chame o endpoint POST recurring-payments com um amount de 0.5 BRL, date como D+4
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO

### fvp_automatic-payments_api_automatic-pix-revoked_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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
  Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-consents endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments sending the recurringConsentId on the header
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as ACSC for the first payment and CANC or RJCT, with rejectionReason as CONSENTIMENTO_REVOGADO for the second payment.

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
  Chame o GET recurring-payments enviando o recurringConsentId no header
  Espere 200 - Valide a Resposta e ambos os paymentIDs são recuperados, com o status correto para cada um, como ACSC para o primeiro pagamento e CANC ou RJCT, com rejectionReason como CONSENTIMENTO_REVOGADO para o segundo pagamento.

### fvp_automatic-payments_api_automatic-pix-scheduled-firstPayment_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a firstPayment can be scheduled for the future. Also validate that the server returns the debtorAccount after consent authorization when the debtorAccount field is not sent during recurring-consents creation.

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

Garanta que um firstPayment possa ser agendado para o futuro. Também valide se o servidor retorna o debtorAccount após a autorização do consentimento quando o campo debtorAccount não é enviado durante a criação do recurring-consents.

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

### fvp_automatic-payments_api_automatic-pix-scheduling-before-firstPayment_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure Payments can only be scheduled after the firstPayment

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.5 BRL, and sending firstPayment information with amount as 1 BRL, date as D+30
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with an amount of 0.5 BRL, and date as D+8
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
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### fvp_automatic-payments_api_automatic-pix-semanal-core_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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
  Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the PATCH recurring-payments {recurringPaymentId} endpoint
  Expect 200 - Validate Response
  Call the GET recurring-payments sending the recurringConsentId on the header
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
  Chame o GET recurring-payments enviando o recurringConsentId no header
  Espere 200 - Valide a resposta e que ambos os paymentIDs sejam recuperados, com o status correto para cada um, como ACSC e CANC

### fvp_automatic-payments_api_automatic-pix-unmatching-creditor_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP

**Test Plan:** fvp-automatic-pix-payments_open_test-plan-v2-2-1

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
