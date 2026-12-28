# FVP-Customer-Data-APIs-v2-v3-Happy-Path-Open-FVP

Fonte: `wiki/uploads/05e61fd7de48b404ce5ea14dfe143649/FVP-Customer-Data-APIs-v2-v3-Happy-Path-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

### fvp-customer_data_unique_happy_path_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Ensure all endpoints for APIs consented and registered at the directory can be reached.

  Perform pre checks: Ensure brazilCpf is provided, make sure the provided well known is registered within the Directory, and ensure that the server has Consent and Resources APIs registered for versions 3.0.0 or higher, and fetch the information of all product APIs registered at the directory
  Call the POST Consents V3 Endpoint with all existing permissions choosing either personal or business, depending if a CPF or CNPJ was provided, and do not send the expirationDateTime
  Expect 201 - Validate Response
  Call the GET Consent V3 Endpoint
  Expect 200 - Validate Response and check if status is AWAITING_AUTHORISATION, and that expirationDateTime is not present at the response
  Redirect the user to Authorize consent
  Call the GET Consent V3 Endpoint
  Expect 200 - Validate Response and check if status is AUTHORISED. Ensure that the permissions for Credit Operations, Investments and Exchanges are kept on the Consent.
  Based on the products registered for the server on the directory and the permissions returned after the redirect, execute the following calls and validation for all Endpoints in the mentioned API:
    Call the GET Resources API Endpoint
    Expects a 200 or 202 - Validate Response
    If 202 is returned:
    Start polling up to 5 minutes until 200 status is returned
    Expect 200 - Validate Response
    Call the GET Accounts API Endpoints
    If the Authorization Server has the reserved-balances endpoint, expect 200 - Validate Response
    If the Authorization Server does not have the reserved-balances endpoint, expect 404 NOT FOUND - Validate Response
    For all other Accounts endpoints, expect 200 - Validate Response
    Call the GET Credit Card API Endpoints
    Expect 200 - Validate Response
    Call the GET Customer API Endpoints
    Expect 200 - Validate Response
    Call the GET Financings API Endpoints
    Expect 200 - Validate Response
    Call the GET Invoice Financings API Endpoints
    Expect 200 - Validate Response
    Call the GET Loans API Endpoints
    Expect 200 - Validate Response
    Call the GET Bank Fixed Incomes API Endpoints
    Expect 200 - Validate Response
    Call the GET Credit Fixed Incomes API Endpoints
    Expect 200 - Validate Response
    Call the GET Variable Incomes API Endpoints
    Expect 200 - Validate Response
    Call the GET Funds API Endpoints
    Expect 200 - Validate Response
    Call the GET Treasure Titles API Endpoints
    Expect 200 - Validate Response
    Call the GET Exchange API Endpoints
    Expect 200 - Validate Response
  Call the DELETE Consents V3 Endpoint
  Expect 204
  Log list of endpoints that are tested

**Summary (PT):**

Garanta que todos os endpoints das APIs consentidas e registradas no diretório possam ser alcançados.

  Realize as pré-verificações: garanta que o brazilCpf seja fornecido, certifique-se de que o well known fornecido está registrado no diretório, e garanta que o servidor tenha as APIs Consent e Resources registradas para as versões 3.0.0 ou superior, e busque as informações de todas as APIs de produto registradas no diretório
  Chame o endpoint POST Consents V3 com todas as permissões existentes, escolhendo personal ou business, dependendo de um CPF ou CNPJ ter sido fornecido, e não envie o expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Consent V3
  Espere 200 - Valide a resposta e verifique se o status é AWAITING_AUTHORISATION, e que o expirationDateTime não está presente na resposta
  Redirecione o usuário para Autorizar o consentimento
  Chame o endpoint GET Consent V3
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED. Garanta que as permissões para Credit Operations, Investments e Exchanges sejam mantidas no Consentimento.
  Com base nos produtos registrados para o servidor no diretório e nas permissões retornadas após o redirecionamento, execute as seguintes chamadas e validações para todos os Endpoints na API mencionada:
    Chame o endpoint GET Resources API
    Espere um 200 ou 202 - Valide a resposta
    Se um 202 for retornado:
    Comece a consultar por até 5 minutos até que o status 200 seja retornado
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Accounts
    Se o Authorization Server tiver o endpoint reserved-balances, espere 200 - Valide a resposta
    Se o Authorization Server não tiver o endpoint reserved-balances, espere 404 NOT FOUND - Valide a resposta
    Para todos os outros endpoints de Accounts, espere 200 - Valide a resposta
    Chame os endpoints da API GET Credit Card
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Customer
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Financings
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Invoice Financings
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Loans
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Bank Fixed Incomes
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Credit Fixed Incomes
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Variable Incomes
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Funds
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Treasure Titles
    Espere 200 - Valide a resposta
    Chame os endpoints da API GET Exchange
    Espere 200 - Valide a resposta
  Chame o endpoint DELETE Consents V3
  Espere 204
  Registre a lista de endpoints que são testados

### fvp-preflight-check-test-v3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Make sure the brazilCpf has been provided
  Make sure a client_id has been generated on the DCR
  Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200
  Call the Directory participants endpoint for either Sandbox or Production, depending on the used platform
  Make sure The Provided Well-Known is registered within the Directory
  Make sure that the server has registered an ApiFamilyType of value consents with ApiVersion of value “3.x.x". Return the ApiEndpoint that ends with /consents/v3/consents
  Make sure that the server has registered an ApiFamilyType of value resources with ApiVersion of value “3.x.x". Return the ApiEndpoint that ends with /resources/v3/resources

**Summary (PT):**

Garanta que o brazilCpf tenha sido fornecido
  Garanta que um client_id tenha sido gerado no DCR
  Chame o Token endpoint do servidor testado com o grant client_credentials - Garanta que o servidor retorne um 200
  Chame o endpoint diretório participants para Sandbox ou Production, dependendo da plataforma usada
  Garanta que o Well-Known fornecido esteja registrado no diretório
  Garanta que o servidor tenha registrado um ApiFamilyType de valor consents com ApiVersion de valor “3.x.x". Retorne o ApiEndpoint que termina com /consents/v3/consents
  Garanta que o servidor tenha registrado um ApiFamilyType de valor resources com ApiVersion de valor “3.x.x". Retorne o ApiEndpoint que termina com /resources/v3/resources

### accounts_api_core_consents_v3_test-module_v2-5-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validate the structure of all account API resources V2 with consents V3-3-1

  Call the POST Consents API with all of the existing permissions.
  Expects a 201 - Checks all of the fields sent on the consent API are specification compliant
  Redirect User to Authorize the Consent and obtain valid access token
  Call the GET Accounts List Endpoint
  Expects a 200 - Validate Response and extract the AccountId
  Call the GET Accounts {accountId} Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Balances Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Transactions Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Transactions Current Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} overdraft-limits Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Reserved Balances Endpoint
  If the Authorization Server has the endpoint, expect a 200 - Validate Response
  If the Authorization Server does not have the endpoint, expect a 404 NOT FOUND - Validate Response
  Call the DELETE Consents API
  Expects a 204

**Summary (PT):**

Valide a estrutura de todos os recursos da API de contas V2 com consents V3-3-1

  Chame a POST Consents API com todas as permissões existentes.
  Espere um 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Redirecione o usuário para autorizar o consentimento e obtenha um access token válido
  Chame o endpoint GET Accounts List
  Espere um 200 - Valide a resposta e extraia o AccountId
  Chame o endpoint GET Accounts {accountId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Balances
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Transactions
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Transactions Current
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} overdraft-limits
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Reserved Balances
  Se o Authorization Server tiver o endpoint, espere um 200 - Valide a resposta
  Se o Authorization Server não tiver o endpoint, espere um 404 NOT FOUND - Valide a resposta
  Chame a DELETE Consents API
  Espere um 204

### fvp-accounts_api_core_consents_all_permissions_v3-3_test-module_v2-5-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all account API resources V2 with consents V3-3-1

  Call the POST Consents API with all of the existing permissions, and do not send the expirationDateTime
  Expects a 201 - Checks all of the fields sent on the consent API are specification compliant
  Call the GET Consents API with a client_credentials issued token
  Expects a 200 - Make sure consent is “AWAITING_AUTHORISATION” - Validate response payload and ensure that Credit Operations, Investments and Exchanges Permissions are present, and that expirationDateTime is not present in the response
  Redirect User to Authorize the Consent and obtain valid access token
  Call the GET Consents API with a client_credentials issued token
  Expects a 200 - Make sure consent is “AUTHORISED” - Validate response payload and ensure that Credit Operations, Investments and Exchanges Permissions are present, and that expirationDateTime is not present in the response
  Call the GET Accounts List Endpoint
  Expects a 200 - Validate Response and extract the AccountId
  Call the GET Accounts {accountId} Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Balances Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} Transactions Endpoint
  Expects a 200 - Validate Response
  Call the GET Accounts {accountId} overdraft-limits Endpoint
  Expects a 200 - Validate Response
  Call the DELETE Consents API
  Expects a 204

**Summary (PT):**

Valide a estrutura de todos os recursos da API de contas V2 com consents V3-3-1

  Chame a API POST Consents com todas as permissões existentes, e não envie o expirationDateTime
  Espere um 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame a GET Consents API com um token emitido via client_credentials
  Espere um 200 - Certifique-se de que o consentimento está em “AWAITING_AUTHORISATION” - Valide o payload da resposta e garanta que as permissões de Credit Operations, Investments e Exchanges estão presentes, e que o expirationDateTime não está presente na resposta
  Redirecione o usuário para autorizar o consentimento e obtenha um access token válido
  Chame a GET Consents API com um token emitido via client_credentials
  Espere um 200 - Certifique-se de que o consentimento está em “AUTHORISED” - Valide o payload da resposta e garanta que as permissões de Credit Operations, Investments e Exchanges estão presentes, e que o expirationDateTime não está presente na resposta
  Chame o endpoint GET Accounts List
  Espere um 200 - Valide a resposta e extraia o AccountId
  Chame o endpoint GET Accounts {accountId}
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Balances
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} Transactions
  Espere 200 - Valide a resposta
  Chame o endpoint GET Accounts {accountId} overdraft-limits
  Espere 200 - Valide a resposta
  Chame a DELETE Consents API
  Espere um 204

### customer-business_api_core_consents_v3-3_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all business customer data API resources V2 with consents V3-3-1

  Creates a Consent with the customer business permissions ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Business Qualifications resources V2
  Expects a success 200
  Calls GET Business Identifications resources V2
  Expects a success 200
  Calls GET Business Financial Relations resources V2
  Expects a success 200
  Calls DELETE consent
  Expects a 204 without a body

**Summary (PT):**

Valide a estrutura de todos os recursos da API de dados de clientes business V2 com consents V3-3-1

  Crie um consentimento com as permissões de customer business ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame o GET Business Qualifications resources V2
  Espere sucesso 200
  Chame o GET Business Identifications resources V2
  Espere sucesso 200
  Chame o GET Business Financial Relations resources V2
  Espere sucesso 200
  Chame DELETE consent
  Espere 204 sem corpo

### credit-cards_api_core_consents_v3-3_test-module_v2-4

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all credit card API resources V2 with consents V3-3-1

  Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API V2
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts API V2 with CreditCardAccountId specified
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts Limits API V2 with CreditCardAccountId specified
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts Transactions API V2 with CreditCardAccountId specified
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts Transactions Current API V2 with CreditCardAccountId specified
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts Bills API V2 with CreditCardAccountId specified
  Expects a 200 - Validate Response
  Calls GET Credit Cards Accounts Bills Transactions V2 API with CreditCardAccountId specified
  Expects a 200 - Validate Response

**Summary (PT):**

Valide a estrutura de todos os recursos da API de cartão de crédito V2 com consents V3-3-1

  Crie um consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a GET Credit Cards Accounts API V2
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts API V2 com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts Limits API V2 com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts Transactions API V2 com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts Transactions Current API V2 com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts Bills API V2 com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta
  Chame a GET Credit Cards Accounts Bills Transactions V2 API com o CreditCardAccountId especificado
  Espere 200 - Valide a resposta

### invoice-financings_api_core_consents_v3-2_test-module_v2-4

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all discounted credit rights API resources V2 with consents V3-2

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Discounted Credit Rights  Contracts API V2
  Expects 200 - Fetches one of the IDs returned
  Calls GET Discounted Credit Rights  Contracts API with ID V2
  Expects 200
  Calls GET Discounted Credit Rights  Warranties API V2
  Expects 200
  Calls GET Discounted Credit Rights  Payments API V2
  Expects 200
  Calls GET Discounted Credit Rights  Contracts Instalments API V2
  Expects 200

**Summary (PT):**

Valide a estrutura de todos os recursos da API de direitos creditórios descontados V2 com consents V3-2

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Discounted Credit Rights Contracts API V2
  Espere 200 - Busque um dos IDs retornados
  Chame a GET Discounted Credit Rights Contracts API com ID V2
  Espere 200
  Chame a GET Discounted Credit Rights Warranties API V2
  Espere 200
  Chame a GET Discounted Credit Rights Payments API V2
  Espere 200
  Chame a GET Discounted Credit Rights Contracts Instalments API V2
  Espere 200

### financings_api_core_consents_v3-3_test-module_v2-4

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all financing API resources V2 with consents V3-3

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Financings Contracts API V2
  Expects 200 - Fetches one of the IDs returned
  Calls GET Financings Contracts API V2 with ID
  Expects 200
  Calls GET Financings Warranties API V2
  Expects 200
  Calls GET Financings Payments API V2
  Expects 200
  Calls GET Financings Contracts Instalments API V2
  Expects 200

**Summary (PT):**

Valide a estrutura de todos os recursos da API de financiamento V2 com consents V3-3

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Financings Contracts API V2
  Espere 200 - Busque um dos IDs retornados
  Chame a GET Financings Contracts API V2 com ID
  Espere 200
  Chame a GET Financings Warranties API V2
  Espere 200
  Chame a GET Financings Payments API V2
  Espere 200
  Chame a GET Financings Contracts Instalments API V2
  Espere 200

### loans_api_core_consents_v3-3_test-module_v2-7

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all loans API resources V2 with consents V3

  Creates a consent with all the permissions needed to access the Credit Operations API - V2 ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Loans Contracts API - V2
  Expects 200 and validate the presence of the x-v header with version 2.7.0 - Fetches one of the IDs returned
  Calls GET Loans Contracts/{contractId} API - V2
  Expects 200 and validate the presence of the x-v header with version 2.7.0
  Calls GET Loans Warranties API - V2
  Expects 200 and validate the presence of the x-v header with version 2.7.0
  Calls GET Loans Payments API V2
  Expects 200 and validate the presence of the x-v header with version 2.7.0
  Calls GET Loans Contracts Scheduled Instalments API - V2
  Expects 200 and validate the presence of the x-v header with version 2.7.0

**Summary (PT):**

Valide a estrutura de todos os resources da API de loans V2 com consents V3

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API - V2 ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Loans Contracts API - V2
  Espere 200 e valide a presença do header x-v com a versão 2.7.0 - Recupere um dos IDs retornados
  Chame a GET Loans Contracts/{contractId} API - V2
  Espere 200 e valide a presença do header x-v com a versão 2.7.0
  Chame a GET Loans Warranties API - V2
  Espere 200 e valide a presença do header x-v com a versão 2.7.0
  Chame a GET Loans Payments API V2
  Espere 200 e valide a presença do header x-v com a versão 2.7.0
  Chame a GET Loans Contracts Scheduled Instalments API - V2
  Espere 200 e valide a presença do header x-v com a versão 2.7.0

### customer-personal_api_core_consents_v3-3_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all personal customer data API resources V2 with consents V3-3-1

  Creates a Consent with all customer personal permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Personal Qualifications resources V2
  Expects a success 200
  Calls GET Personal Financial Relations resources V2
  Expects a success 200
  Calls GET Personal Identifications resources V2
  Expects a success 200
  Calls DELETE consent
  Expects a 204 without a body

**Summary (PT):**

Valide a estrutura de todos os recursos da API de dados de clientes personal V2 com consents V3-3-1

  Crie um Consentimento com todas as permissões personal de cliente ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os GET Personal Qualifications resources V2
  Espere sucesso 200
  Chame o GET Personal Financial Relations resources V2
  Espere sucesso 200
  Chame o GET Personal Identifications resources V2
  Espere sucesso 200
  Chame DELETE consent
  Espere 204 sem corpo

### resources_api_core_test-module_v3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all resources API V3 resources

  Call the POST Consents API with all of the existing permissions.
  Expect a 201 - Checks all of the fields sent on the consent API are specification compliant
  Call the GET Consents API with a client_credentials issued token
  Expect a 200 - Make sure consent is “AWAITING_AUTHORISATION” - Validate response payload
  Redirect User to Authorize the Consent and obtain valid access token
  Call the GET Consents API with a client_credentials issued token
  Expect a 200 - Make sure consent is “AUTHORISED” - Validate response payload
  Call the GET resources API V3 with the Polling Resources API sequence
  Expect a 200 or 202 - Validate Response - Validate the presence of the x-v header with version 3.1.0
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned
  Expect 200 - Validate Response
  Call the DELETE Consents API
  Expect a 204

**Summary (PT):**

Valide a estrutura de todos os resources da API resources V3

  Chame a POST Consents API com todas as permissões existentes.
  Espere um 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame a GET Consents API com um token emitido via client_credentials
  Espere um 200 - Garanta que o consentimento esteja em “AWAITING_AUTHORISATION” - Valide o payload da resposta
  Redirecione o usuário para autorizar o consentimento e obtenha um access token válido
  Chame a GET Consents API com um token emitido via client_credentials
  Espere um 200 - Garanta que o consentimento esteja em “AUTHORISED” - Valide o payload da resposta
  Chame a API GET resources V3 com a sequência da API Polling Resources
  Espere um 200 ou 202 - Valide a resposta - Valide a presença do header x-v com a versão 3.1.0
  Se um 202 for retornado:
  Comece a consultar por até 5 minutos até que o status 200 seja retornado
  Espere 200 - Valide a resposta
  Chame a DELETE Consents API
  Espere um 204

### unarranged-accounts-overdraft_api_core_consents_v3-3_test-module_v2-5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all unarranged overdraft API resources V2-5 with consents V3-3

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Unarranged Overdraft Contracts API V2-5
  Expects 200 - Fetches one of the IDs returned
  Calls GET Unarranged Overdraft Contracts API with ID V2-5
  Expects 200
  Calls GET Unarranged Overdraft Warranties API V2-5
  Expects 200
  Calls GET Unarranged Overdraft Payments API V2-5
  Expects 200
  Calls GET Unarranged Overdraft Contracts Instalments API V2-5
  Expects 200

**Summary (PT):**

Valide a estrutura de todos os recursos da API de cheque especial não contratado V2-5 com consents V3-3

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Unarranged Overdraft Contracts API V2-5
  Espere 200 - Busque um dos IDs retornados
  Chame a GET Unarranged Overdraft Contracts API com ID V2-5
  Espere 200
  Chame a GET Unarranged Overdraft Warranties API V2-5
  Espere 200
  Chame a GET Unarranged Overdraft Payments API V2-5
  Espere 200
  Chame a GET Unarranged Overdraft Contracts Instalments API V2-5
  Espere 200

### fvp_consents_api_core_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Customer Data APIs - v2/v3 - Happy Path - Open FVP

**Test Plan:** fvp-customer-data-happy-path_open_test-plan_v3

**Summary (EN):**

Validates the structure of all consent API resources V3-3

  Creates a Consent V3-3-1 with all of the existing permissions.
  Checks all of the fields sent on the consent API V3-3-1 are specification compliant
  Redirect the user to authorize the consent - Expect Successful Redirect
  Call the GET Consents API
  Expect a 200 - Make sure consent is "AUTHORISED" - Validate all fields of the response and ensure the presence of the x-v header with version 3.3.1

**Summary (PT):**

Valide a estrutura de todos os resources da API de consentimento V3-3

  Crie um Consent V3-3-1 com todas as permissões existentes.
  Verifique se todos os campos enviados na API de consentimento V3-3-1 estão em conformidade com a especificação
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame a GET Consents API
  Espere um 200 - Garanta que o consentimento esteja "AUTHORISED" - Valide todos os campos da resposta e garanta a presença do header x-v com a versão 3.3.1
