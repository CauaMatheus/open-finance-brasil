# FVP-Automatic-Payments-API-v2.2.1-Sweeping-Open-FVP

Fonte: `wiki/uploads/a1c2bff30f9dbe8777ce54b6e5bd092f/FVP-Automatic-Payments-API-v2.2.1-Sweeping-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp_automatic-payments_api_expirationDateTime_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a consent is expired after the expirationDateTime is reached, and that payments can no longer be executed.

  Call the POST recurring-consents endpoint without sending any limits in sweeping accounts fields, not sending the startDateTime, and expirationDateTime as now + 2 minutes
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

### fvp_automatic-payments_api_invalid-scope_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure scope validations are being executed on the POST recurring-payments endpoint, and a payment cannot be created in unhappy requests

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

### fvp_automatic-payments_api_revoked-consent_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_startDateTime_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed if it's sent prior to startDateTime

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

### fvp_automatic-payments_api_sweeping-accounts-consent-edition_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure consent edition cannot be executed on a sweeping accounts consent

  Call the POST recurring-consents endpoint with sweeping Accounts fields, with expirationDateTime as D+180
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the PATCH recurring-consents endpoint with consent edition, with expirationDateTime as D+270
  Expect 422 CAMPO_NAO_PERMITIDO - Validate Response
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure the fields have not been updated as sent in the PATCH request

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

### fvp_automatic-payments_api_sweeping-accounts-consents-core_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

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

### fvp_automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a Payment for sweeping accounts can be successfully authorized and executed. Afterwards, check that a consent is expired if the amount is reached. If a brazilCpf or brazilCnpj is informed in the config, these fields will be used for both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, the amount value as 1.00, not sending the field expirationDateTime
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as a random value between 0.10 and 0.49 BRL to the selected creditor, not sending the field ibgeTownCode
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate response and ensure status is AUTHORISED
  Repeat the Payment Process as mentioned above, with the amount as 1.00 BRL minus the amount of the first payment
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate response and ensure status is CONSUMED
  Call the GET recurring-payments sending the recurringConsentId on the header
  Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it (ACSC)

**Summary (PT):**

Garanta que um pagamento para sweeping accounts possa ser autorizado e executado com sucesso. Em seguida, verifique que um consentimento expira se o valor for atingido. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos serão usados tanto no loggedUser/businessEntity quanto no recebedor. Caso contrário, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com os campos de sweeping accounts, o valor de amount como 1.00, não enviando o campo expirationDateTime
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como um valor aleatório entre 0.10 e 0.49 BRL para o recebedor selecionado, não enviando o campo ibgeTownCode
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Repita o Processo de Pagamento como mencionado acima, com o amount como 1.00 BRL menos o valor do primeiro pagamento
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja CONSUMED
  Chame o GET recurring-payments enviando o recurringConsentId no header
  Espere 200 - Valide a resposta e ambos os paymentIDs são recuperados, com o status correto para isso (ACSC)

### fvp_automatic-payments_api_sweeping-accounts-totalAllowedAmount_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a Payment for sweeping accounts cannot be executed if it's above the amount defined on consent creation. If a brazilCpf or brazilCnpj is informed in the config, these fields will be used for both the loggedUser/businessEntity and Creditor. If not, the institution will be required to have an account registered with the CPF 99991111140.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST recurring-consents endpoint with sweeping accounts fields, the amount value as 1.00, not sending the field startDateTime or any other limits
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the amount as a random value between 0.10 and 0.49 BRL to the selected creditor
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST recurring-payments endpoint with the amount as 1.10 BRL minus the amount of the first payment
  Expect 422 LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
  If a 201 is returned:
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO
  Call the GET {recurringConsentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

**Summary (PT):**

Garanta que um pagamento para sweeping accounts não possa ser executado se estiver acima do amount definido na criação do consentimento. Se um brazilCpf ou brazilCnpj for informado na configuração, esses campos serão usados tanto no loggedUser/businessEntity quanto no recebedor. Se não, a instituição precisará ter uma conta registrada com o CPF 99991111140.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint POST recurring-consents com campos de sweeping accounts, o valor de amount como 1.00, não enviando o campo startDateTime ou quaisquer outros limites
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como um valor aleatório entre 0.10 e 0.49 BRL para o recebedor selecionado
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST recurring-payments com o amount como 1.10 BRL menos o amount do primeiro pagamento
  Espere 422 LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que o rejectionReason.code seja LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO
  Chame o endpoint GET {recurringConsentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

### fvp_automatic-payments_api_sweeping-accounts-wrong-creditor_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic Payments API - v2.2.1 - Sweeping - Open FVP

**Test Plan:** fvp-automatic-sweeping-payments_open_test-plan-v2-2-1

**Summary (EN):**

Ensure a payment cannot be executed for a creditor different from the one registered in the consent

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the proxy as the brazilCpf or brazilCnpj informed in the config, the amount value as 600.00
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
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas com um proxy de recebedor diferente, mas a informação correta de creditorAccount
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas com uma informação de creditorAccount diferente, mas o proxy correto
  Espere 422 PAGAMENTO_DIVERGENTE_CONSENTIMENTO ou 201 - Valide a resposta
  Se um 201 for retornado:
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja RJCT, garanta que rejectionReason.code seja PAGAMENTO_DIVERGENTE_CONSENTIMENTO
  Chame o endpoint POST recurring-payments com o amount como 300.00, mas sem enviar a informação de creditorAccount
  Espere 422 PARAMETRO_NAO_INFORMADO - Valide a mensagem de erro
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
