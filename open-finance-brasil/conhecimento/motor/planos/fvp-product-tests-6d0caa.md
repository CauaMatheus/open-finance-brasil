# FVP-Product-tests

Fonte: `wiki/uploads/7efdbf49fead5e2189cab7d2983b6dea/FVP-Product-tests.xlsx`

## Catalog

| DCR Tests |  |  |  |  |  |  |

### fvp-payments_api_pixscheduling-dates-unhappy_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

5 Negative Test Scenarios that change the payment date and schedule.single.date fields and expect errors on the POST Consents request

  Create a client by performing a DCR against the provided server - Expect Success
  Attempts to create a payment consent scheduled with the date element present together with schedule.single.date, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload with both the date and the schedule.single.date fields
  Call the POST Consents endpoints
  Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for today, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as today
  Call the POST Consents endpoints
  Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for a day in the past, with a payment date of yesterday, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as yesterday D-1
  Call the POST Consents endpoints
  Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent scheduled for a day too far in the future, with a payment date of today + 740 days, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
  Create consent with request payload set with schedule.single.date field defined as today D+740
  Call the POST Consents endpoints
  Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Attempts to create a payment consent without the date field, expecting error PARAMETRO_NAO_INFORMADO
  Create consent with request payload set without the date field provided
  Call the POST Consents endpoints
  Expect 422 with error PARAMETRO_NAO_INFORMADO - Validate Error response
  Delete the created client

**Summary (PT):**

5 cenários de teste negativos que alteram os campos payment date e schedule.single.date e esperam erros na requisição POST Consents

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Tente criar um payment consent agendado com o elemento date presente junto com schedule.single.date, e espera uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição contendo tanto o campo date quanto o campo schedule.single.date
  Chame os endpoints POST Consents
  [EN] Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Tente criar um payment consent agendado para hoje, e espera uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como hoje
  Chame os endpoints POST Consents
  [EN] Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Tente criar um payment consent agendado para um dia no passado, com payment date de ontem, e espera uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como ontem D-1
  Chame os endpoints POST Consents
  [EN] Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  Tente criar um consentimento de pagamento agendado para um dia muito distante no futuro, com uma data de pagamento de hoje + 740 dias, e espera uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  [EN] Create consent with request payload set with schedule.single.date field defined as today D+740
  Chame os endpoints POST Consents
  [EN] Expect 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
  [EN] Attempts to create a payment consent without the date field, expecting error PARAMETRO_NAO_INFORMADO
  Crie o consentimento com o payload de requisição sem o campo date fornecido
  Chame os endpoints POST Consents
  [EN] Expect 422 with error PARAMETRO_NAO_INFORMADO - Validate Error response
  Apague o client criado

### fvp-payments_api_consents_negative_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure an error status is sent on the POST Consents API in different inconsistent scenarios

  Create a client by performing a DCR against the provided server - Expect Success
  1. 1. Ensure error when Payment Type is "BAD"
  Calls POST Consents Endpoint with payment type as "BAD"
  Expect 422 PARAMETRO_INVALIDO - validate error message
  2. 2. Ensure error when an invalid person type is sent
  Calls POST Consents Endpoint with person type as "INVALID"
  Expect 422 PARAMETRO_INVALIDO - Validate error message
  3. 3. Ensure error when invalid currency is sent
  Calls POST Consents Endpoint with currency as "XXX"
  Expect 422 PARAMETRO_INVALIDO - Validate error message
  4. 4. Ensure error when invalid date is sent
  Calls POST Consents Endpoint with past date value
  Expect 422 DATA_PAGAMENTO_INVALIDA - Validate error message
  5. 5. Ensure x-fapi-interaction-id is validated, and a valid one is sent back in the response
  Calls POST consents Endpoint with the x-fapi-interaction-id as "123456"
  Expect 400 or 422 PARAMETRO_INVALIDO - Validate Error message, ensure a valid x-fapi-interaction-id is sent in the response and it's a UUID as RFC4122
  Delete the created client

**Summary (PT):**

[EN] Ensure an error status is sent on the POST Consents API in different inconsistent scenarios

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  1. 1. Garanta erro quando o Payment Type for "BAD"
  Chame o endpoint POST Consents com o payment type como "BAD"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  2. 2. Garanta erro quando um person type inválido for enviado
  Chame o endpoint POST Consents com o person type como "INVALID"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  3. 3. Garanta erro quando uma currency inválida for enviada
  Chame o endpoint POST Consents com currency como "XXX"
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  4. 4. Garanta erro quando uma data inválida for enviada
  Chame o endpoint POST Consents com valor de data no passado
  Espere 422 DATA_PAGAMENTO_INVALIDA - Valide a mensagem de erro
  5. [EN] 5. Ensure x-fapi-interaction-id is validated, and a valid one is sent back in the response
  Chame o endpoint POST consents com o x-fapi-interaction-id como "123456"
  [EN] Expect 400 or 422 PARAMETRO_INVALIDO - Validate Error message, ensure a valid x-fapi-interaction-id is sent in the response and it's a UUID as RFC4122
  Apague o client criado

### fvp-payments_api_consent-purpose-validation-unhappy-path-invalid-combination_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule

  Create a client by performing a DCR against the provided server - Expect Success
  Call POST Consent with data/payment/purpose as IMMEDIATE and data/payment/schedule/single as D+2
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/date as D
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/date as D
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as WITHDRAW and data/payment/schedule/single as D+2
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as CHANGE and data/payment/schedule/single as D+2
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/schedule/daily as D+1
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/schedule/single as D+1
  Expect 422 - PROPOSITO_INVALIDO - validate error message
  Delete the created client

**Summary (PT):**

Garanta que um consentimento de pagamento não seja criado quando o propósito de pagamento fornecido for incompatível com a data ou o agendamento de pagamento

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame POST Consent com data/payment/purpose como IMMEDIATE e data/payment/schedule/single como D+2
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como SINGLE_SCHEDULED e data/payment/date como D
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como RECURRENT_SCHEDULED e data/payment/date como D
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como WITHDRAW e data/payment/schedule/single como D+2
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como CHANGE e data/payment/schedule/single como D+2
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como SINGLE_SCHEDULED e data/payment/schedule/daily como D+1
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Chame POST Consent com data/payment/purpose como RECURRENT_SCHEDULED e data/payment/schedule/single como D+1
  [EN] Expect 422 - PROPOSITO_INVALIDO - validate error message
  Apague o client criado

### fvp_payments_consents_api_bad-logged_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will try to use the recently created DCR to access a Payments Consent V5 Call with a dummy, but well-formatted payload to make sure that the server will read the request but won’t be able to process it.

  Create a client by performing a DCR against the provided server - Expect Success
  Validate that the provided URI follows the expected pattern for payments-consents V5
  Generate a token with the client_id created using client_credentials grant with payments scope
  Use the token to call the POST Payments Consents API with a pre-defined payload
  If the Institution returns a 529 instead of a 201, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529.
  Expect the server to accept the message and return a 201 - Validate the response_body and make sure the JWT has been correctly signed by the key registered on the A.S.

**Summary (PT):**

Este teste tentará usar o DCR recém-criado para acessar uma chamada Payments Consent V5 com um payload fictício, mas bem formatado, para garantir que o servidor leia a requisição mas não consiga processá-la.

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Valide que a URI fornecida segue o padrão esperado para payments-consents V5
  Gere um token com o client_id criado usando o grant client_credentials com o scope payments
  Use o token para chamar a POST Payments Consents API com um payload pré-definido
  Se a instituição retornar um 529 em vez de um 201, espere 10 segundos e tente novamente a chamada do endpoint - Faça essa sequência 3 vezes. Retorne falha se as três chamadas forem 529.
  Espere que o servidor aceite a mensagem e retorne um 201 - Valide o response_body e garanta que o JWT foi corretamente assinado pela chave registrada no A.S.

### fvp_consents_api_bad-logged_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will try to use the recently created DCR to access a Consent v3-3-1 Call with a dummy, but well-formatted payload to make sure that the server will read the request but won’t be able to process it.

  Validate that the server contains the consents v3 endpoint published in the directory
  Create a client by performing a DCR against the provided server - Expect Success
  Generate a token with the client_id created using client_credentials grant with consents
  Use the token to call the POST Consents v3-3-1 API with a pre-defined payload
  If the Institution returns a 529 instead of a 201, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529.
  Expect the server to accept the message and return a 201 - Validate the response_body

**Summary (PT):**

Este teste tentará usar o DCR recém-criado para acessar uma chamada Consent v3-3-1 com um payload fictício, mas bem formatado, para garantir que o servidor leia a requisição mas não consiga processá-la.

  Valide que o servidor contém o endpoint consents v3 publicado no diretório
  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Gere um token com o client_id criado usando o grant client_credentials com consents
  Use o token para chamar a API POST Consents v3-3-1 com um payload pré-definido
  Se a instituição retornar um 529 em vez de um 201, espere 10 segundos e tente novamente a chamada do endpoint - Faça essa sequência 3 vezes. Retorne falha se as três chamadas forem 529.
  Espere que o servidor aceite a mensagem e retorne um 201 - Valide o response_body

### fvp_automatic-payments_api_automatic-pix-invalid-creditor_open_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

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

### fvp_automatic-payments_api_automatic-pix-invalid-parameters_open_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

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

### fvp_automatic-payments_api_automatic-pix-negative-consent_open_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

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
  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando minimumVariableAmount como 1 BRL e maximumVariableAmount como 0,5 BRL
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### fvp_automatic-payments_api_negative-consents_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure validations are being executed at the POST recurring-consents endpoint, and a consent cannot be created in unhappy requests

  Call the POST recurring-consents endpoint without the recurringConfiguration.sweeping field
  Expect 422 PARAMETRO_NAO_INFORMADO or 400 - Validate Error Message
  Call the POST recurring-consents endpoint with the start date time as D+10 and expirationDateTime as D+5
  Expect 422 PARAMETRO_INVALIDO - Validate Error Message
  Call the POST recurring-consents endpoint without the x-fapi-interaction-id
  Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back
  Call the POST recurring-consents endpoint with the x-fapi-interaction-id as '123456'
  Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back

**Summary (PT):**

[EN] Ensure validations are being executed at the POST recurring-consents endpoint, and a consent cannot be created in unhappy requests

  Chame o endpoint POST recurring-consents sem o campo recurringConfiguration.sweeping
  Espere 422 PARAMETRO_NAO_INFORMADO ou 400 - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com a data de início como D+10 e expirationDateTime como D+5
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back
  Chame o endpoint POST recurring-consents com o x-fapi-interaction-id como '123456'
  [EN] Expect 400 - Validate Error Message and check if an x-fapi-interaction-id has been sent back

### fvp_automatic-payments_api_rejected-consent_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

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
  [EN] Expect 200 - Validate Response and ensure status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO

### fvp_automatic-payments_api_sweeping-accounts-invalid-creditor_test-module_v2-2-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure a consent for sweeping accounts cannot be created with invalid creditor account fields

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the logged user as provided on the config, and the creditor as a different one
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento para contas de sweeping não possa ser criado com campos de conta do recebedor inválidos

  Chame o endpoint POST recurring-consents com os campos de contas de sweeping, enviando o usuário logado conforme fornecido na configuração e o recebedor como um diferente
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### fvp_credit-portability_api_invalid_token_test-module_v1-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure that the POST /portabilities endpoint rejects a request authorized with a client_credentials token:

  Generate a client-credentials token with scope consents
  Call the POST /portabilities endpoint, sending a mocked but valid payload with data.institution.proposing.companyCnpj = FVP CNPJ and sending Authorization as a token with the client_credentials grant
  Expects 401 or 403 - Validate error message

**Summary (PT):**

[EN] Ensure that the POST /portabilities endpoint rejects a request authorized with a client_credentials token:

  Gere um token client-credentials com escopo consents
  Chame o endpoint POST /portabilities, enviando um payload simulado mas válido com data.institution.proposing.companyCnpj = FVP CNPJ e enviando Authorization como um token com o grant client_credentials
  Espere 401 ou 403 - Valide a mensagem de erro

### fvp-consents_api_extension-invalid-status_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure an extension cannot be done if the consent is in AWAITING_AUTHORISATION status

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AWAITING_AUTHORISATION
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 401 or 403 - Validate Error Message

**Summary (PT):**

[EN] Ensure an extension cannot be done if the consent is in AWAITING_AUTHORISATION status

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AWAITING_AUTHORISATION
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401 ou 403 - Valide a mensagem de erro

### fvp-enrollments_api_invalid-parameters_test-module_v2-3

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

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

### fvp-optimised-journey_invalid-permissions_test-module-v1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure Failure when an optimised journey consent is created with incorrect permissions.

  This test will be skipped if the authorisation server does not have a consents endpoint available.
  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") sending isLinked = true
  Expect 422 — reason = COMBINACAO_PERMISSOES_INCORRETA

**Summary (PT):**

[EN] Ensure Failure when an optimised journey consent is created with incorrect permissions.

  [EN] This test will be skipped if the authorisation server does not have a consents endpoint available.
  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") enviando isLinked = true
  Espere 422 — reason = COMBINACAO_PERMISSOES_INCORRETA

### fvp-payments_api_recurring-payments-consent-limit_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure that consent for recurring payments cannot be created if it exceeds the consent limit rules

  Create a client by performing a DCR against the provided server - Expect Success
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
  Delete the created client

**Summary (PT):**

Garanta que o consentimento de recurring payments não possa ser criado se exceder as regras de limite do consentimento

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  [EN] Calculate the maximum allowed payment date as D + 2 calendar years
  [EN] Call the POST Consents endpoints with schedule.daily.quantity set as 5 and schedule.daily.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  [EN] Call the POST Consents endpoints with schedule.weekly.dayOfWeek set as SEGUNDA_FEIRA, schedule.weekly.quantity set as 5 and schedule.weekly.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  [EN] Call the POST Consents endpoints with schedule.monthly.dayOfMonth set as 01, schedule.monthly.quantity set as 3 and schedule.monthly.startDate calculated so that the last scheduled payment occurs after D + 2 years
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  [EN] Call the POST Consents endpoints with schedule.custom.dates containing one valid date and another date after D + 2 years
  Espere 422 - DATA_PAGAMENTO_INVALIDA
  Chame o endpoint POST Consents com 2 itens idênticos no campo schedule.custom.dates, definidos como D+1 e D+1
  Espere 422 - PARAMETRO_INVALIDO
  Chame o endpoint POST Consents com o campo schedule.daily.startDate definido como D+10 e schedule.daily.quantity como 61
  Espere 422 - PARAMETRO_INVALIDO
  Chame o endpoint POST Consents com o campo schedule.weekly.dayOfWeek definido como SEGUNDA_FEIRA, o campo schedule.weekly.startDate definido como D+10 e schedule.weekly.quantity como 61
  Espere 422 - PARAMETRO_INVALIDO
  Apague o client criado

### fvp-payments_api_recurring-payments-wrong-custom-quantity_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure that consent for custom recurring payments can't be carried out if the number of payments is lower than permitted

  Create a client by performing a DCR against the provided server - Expect Success
  Call the POST Consents endpoints with 1 item at schedule.custom.dates field set as D+1
  Expects 422 - PARAMETRO_INVALIDO
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados não possa ser realizado se o número de pagamentos for menor que o permitido

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame o endpoint POST Consents com 1 item no campo schedule.custom.dates definido como D+1
  Espere 422 - PARAMETRO_INVALIDO
  Apague o client criado

### fvp-payments_api_force-check-signature_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure error when sending consent endpoint request with a bad signature

  Create a client by performing a DCR against the provided server - Expect Success
  Calls POST Consents Endpoint random times with valid signature
  Expect 201 - Validate Response
  Calls POST Consents Endpoint with badly signed request
  Expect 400 - Validate error message
  Delete the created client

**Summary (PT):**

Garanta erro ao enviar a requisição do endpoint de consent com uma assinatura inválida

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame o endpoint POST Consents um número aleatório de vezes com assinatura válida
  Espere 201 - Valide a resposta
  Chame o endpoint POST Consents com a requisição mal assinada
  Espere 400 - Valide a mensagem de erro
  Apague o client criado

### fvp-payments_api_dict_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure error when localInstrument is DICT and QRCode is sent (Ref Error 2.2.2.8)

  Create a client by performing a DCR against the provided server - Expect Success
  Calls POST Consents Endpoint with localInstrument as DICT and QRCode on the payload
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message
  Delete the created client

**Summary (PT):**

Garanta erro quando localInstrument for DICT e o QRCode for enviado (Ref Error 2.2.2.8)

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame o endpoint POST Consents com localInstrument como DICT e o QRCode no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Apague o client criado

### fvp-payments_api_manu-fail_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure error if a proxy or qrcode is sent when localInstrument is MANU (Ref Error 2.2.2.8)

  Create a client by performing a DCR against the provided server - Expect Success
  Calls POST Consents Endpoint with localInstrument as MANU and QRCode with email on the payload
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - validate error message
  Calls POST Consents Endpoint with localInstrument as MANU and proxy with email on the payload
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - validate error message
  Delete the created client

**Summary (PT):**

Garanta o erro caso um proxy ou qrcode seja enviado quando localInstrument for MANU (Ref Erro 2.2.2.8)

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame o endpoint POST Consents com localInstrument como MANU e QRCode com e-mail no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST Consents com localInstrument como MANU e proxy com e-mail no payload
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro
  Apague o client criado

### fvp-payments_api_qres-code-enforcement_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure a QR code is required when the local instrument is QRES

  Create a client by performing a DCR against the provided server - Expect Success
  Create consent with "localInstrument" as QRES, but no “qrcode” in the payload
  Expects 422 PARAMETRO_NAO_INFORMADO
  Validate Error response
  Delete the created client

**Summary (PT):**

Garanta que um QR code seja obrigatório quando o local instrument for QRES

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Crie o consentimento com "localInstrument" como QRES, mas sem “qrcode” no payload
  Espere 422 PARAMETRO_NAO_INFORMADO
  Valide a resposta de erro
  Apague o client criado

### fvp-payments_api_json-accept-header-jwt-returned_test-module_v5

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure a JWT is returned when a JSON accept header is sent

  Create a client by performing a DCR against the provided server - Expect Success
  Calls POST Consents Endpoint
  Expect 201 - Validate Response
  Calls GET Consents Endpoint with a JSON accept header
  Expects 200 or 406
  If a 200 is returned, ensure it is a JWT
  Delete the created client

**Summary (PT):**

Garanta que um JWT seja retornado quando um accept header JSON for enviado

  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  Chame o endpoint POST Consents
  Espere 201 - Valide a resposta
  Chame o endpoint GET Consents com um accept header JSON
  Espere 200 ou 406
  Se um 200 for retornado, garanta que seja um JWT
  Apague o client criado

### fvp-payments-consents-server-certificate-v2

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test aims to confirm if the Certificate Used on the Server Endpoints is aligned with the Brazil Certificate Standards

  Obtain all the base mTLS functional URI endpoints set in the major phase 2 and 3 tests, from the server retrieved from the Directory using the Directory participants API and the provided discoveryUrl.
  At Most 12 Functional Endpoints are to be obtained : consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
  Extract the Token Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  Extract the Registration Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  Extract, for all the registered functional endpoints, the Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs

**Summary (PT):**

Este teste visa confirmar se o certificado usado nos endpoints do servidor está alinhado com os padrões de certificado do Brasil

  [EN] Obtain all the base mTLS functional URI endpoints set in the major phase 2 and 3 tests, from the server retrieved from the Directory using the Directory participants API and the provided discoveryUrl.
  No máximo 12 endpoints funcionais devem ser obtidos: consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
  [EN] Extract the Token Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  [EN] Extract the Registration Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  Extraia, para todos os endpoints funcionais registrados, o certificado do servidor do endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas

### fvp-consents_api_negative_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Runs various negative tests

  Creates a Consent with only RESOURCES_READ permissions V3-3-1
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with only customers identification permission group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete credit card permission group ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 1 ("ACCOUNTS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete Limits & Credit Operations Contract Data permissions group ("RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with non-existent permission group 2 ("BAD_PERMISSION")
  Expects failure with a 400 Error
  Creates consent api V3-3-1 request for DateTime in the past
  Expects failure with a 422 - DATA_EXPIRACAO_INVALIDA Error
  Creates consent api V3-3-1 request for DateTime poorly formed.
  Expects failure with a 400 Error

**Summary (PT):**

Execute diversos testes negativos

  Crie um Consent com apenas permissões RESOURCES_READ V3-3-1
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento apenas com o grupo de permissões de identificação de customers ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de credit card incompleto ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 1 ("ACCOUNTS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de Limits & Credit Operations Contract Data incompleto ("RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com um grupo de permissões inexistente 2 ("BAD_PERMISSION")
  Espere falha com um erro 400
  Crie uma requisição da API de consentimento V3-3-1 para DateTime no passado
  Espere falha com um erro 422 - DATA_EXPIRACAO_INVALIDA
  Crie uma requisição da API de consentimento V3-3-1 para DateTime mal formado.
  Espere falha com um erro 400

### fvp-consents_api_permission-groups_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Validates that consent API V3-3-1 accepts all the consent groups. The test module will create a series of consent requests with a valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because the server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

  Validates consent API V3-3-1 request for 'Personal Registration Data' permission group(s)
  Validates consent API V3-3-1 request for 'Personal Additional Information' permission group(s)
  Validates consent API V3-3-1 request for 'Business Registration Data' permission group(s)
  Validates consent API V3-3-1 request for 'Business Additional Information' permission group(s)
  Validates consent API V3-3-1 request for 'Accounts Balances' permission group(s)
  Validates consent API V3-3-1 request for 'Accounts Limits' permission group(s)
  Validates consent API V3-3-1 request for 'Credit Card Invoices' permission group(s)
  Validates consent API V3-3-1 request for 'Credit Operations' permission group(s)
  Validates consent API V3-3-1 request for 'Balances & Credit Card Limits' permission group(s)
  Validates consent API V3-3-1 request for 'Accounts Transactions' permission group(s)
  Validates consent API V3-3-1 request for 'Credit Card Limits' permission group(s)
  Validates consent API V3-3-1 request for 'Credit Card Transactions' permission group(s)
  Validates consent API V3-3-1 request for 'Investments' permission group(s)
  Validates consent API V3-3-1 request for 'Exchanges' permission group(s)

**Summary (PT):**

[EN] Validates that consent API V3-3-1 accepts all the consent groups. The test module will create a series of consent requests with a valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because the server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Personal Registration Data'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Personal Additional Information'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Business Registration Data'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Business Additional Information'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Accounts Balances'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Accounts Limits'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Credit Card Invoices'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Credit Operations'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Balances & Credit Card Limits'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Accounts Transactions'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Credit Card Limits'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Credit Card Transactions'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Investments'
  Valide a requisição da API de consentimento V3-3-1 para o(s) grupo(s) de permissão 'Exchanges'

### fvp-consents_api_pf-pj-support_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Ensure that the customer data the Authorisation Server shares for a personal and for a business holder matches the PF and PJ account flags declared in the Directory

  Obtain the Authorisation Server from the Directory participants endpoint and resolve the consents v3 endpoint. If the family is not registered, skip this test, as there is no product to assert against
  Create a client by performing a DCR against the provided server - Expect Success
  Read the Suporta Contas PF and Suporta Contas PJ flags declared in the Directory
  Call the POST Consents endpoint with CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ and RESOURCES_READ, and no businessEntity
  Call the POST Consents endpoint with CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ and RESOURCES_READ, and a businessEntity carrying the CNPJ 44471172000119
  Treat a 201 carrying the customer permission as the holder type being shared, and a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES as it not being shared
  Expect the personal holder type shared when Suporta Contas PF is declared, and not shared when it is not
  Expect the business holder type shared when Suporta Contas PJ is declared, and not shared when it is not
  Fail on any other response, including a 201 that does not carry the permission, recording the returned permissions or the error code and the detail field, reporting the scenario as not read rather than as a divergence of the flag
  If the Institution returns a 529 instead of the expected status, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529
  Run every scenario to the end, delete every consent created and delete the created client

**Summary (PT):**

[EN] Ensure that the customer data the Authorisation Server shares for a personal and for a business holder matches the PF and PJ account flags declared in the Directory

  [EN] Obtain the Authorisation Server from the Directory participants endpoint and resolve the consents v3 endpoint. If the family is not registered, skip this test, as there is no product to assert against
  Crie um client realizando um DCR contra o servidor fornecido - Espere sucesso
  [EN] Read the Suporta Contas PF and Suporta Contas PJ flags declared in the Directory
  [EN] Call the POST Consents endpoint with CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ and RESOURCES_READ, and no businessEntity
  [EN] Call the POST Consents endpoint with CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ and RESOURCES_READ, and a businessEntity carrying the CNPJ 44471172000119
  [EN] Treat a 201 carrying the customer permission as the holder type being shared, and a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES as it not being shared
  [EN] Expect the personal holder type shared when Suporta Contas PF is declared, and not shared when it is not
  [EN] Expect the business holder type shared when Suporta Contas PJ is declared, and not shared when it is not
  [EN] Fail on any other response, including a 201 that does not carry the permission, recording the returned permissions or the error code and the detail field, reporting the scenario as not read rather than as a divergence of the flag
  [EN] If the Institution returns a 529 instead of the expected status, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529
  [EN] Run every scenario to the end, delete every consent created and delete the created client

### fvp-consents_api_bad-consents_test-module_v3-3-1

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Validate that requests with incompatible consents return HTTP 422 and requests with a missing or invalid x-fapi-interaction-id return HTTP 400

  Calls the Token Endpoint using the consents scope V3-3-1
  Creates a Consent sending personal and business permissions together
  Expect 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Validate error message
  Creates a Consent without the x-fapi-interaction-id
  Expect 400 - Validate error message and verify that an x-fapi was sent back
  Creates a Consent with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message and verify that a valid x-fapi was sent back

**Summary (PT):**

[EN] Validate that requests with incompatible consents return HTTP 422 and requests with a missing or invalid x-fapi-interaction-id return HTTP 400

  Chame o endpoint de Token usando o escopo consents V3-3-1
  Crie um consentimento enviando permissões personal e business juntas
  Espere 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Valide a mensagem de erro
  Crie um consentimento sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message and verify that an x-fapi was sent back
  Crie um consentimento com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message and verify that a valid x-fapi was sent back
