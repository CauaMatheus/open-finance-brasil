# CS-Phase-4B

Fonte: `wiki/uploads/09e934ae088f45bb10b3961f93856054/CS-Phase-4B.xlsx`

## Catalog

| Phase 4b - Customer Data |  |  |  |  |  |  |

### bank-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** bank-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The issuer institution must also have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all investment permissions
  Call GET /bank-fixed-incomes/investments
  Expect status 200
  Validate response
  Save the investmentId values
  Call GET /bank-fixed-incomes/investments/{investmentId} with saved IDs
  Expect status 200
  Validate response - at least one record must return issuerInstitutionCnpjNumber with an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: A instituição emissora também deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de Investments
  Chame GET /bank-fixed-incomes/investments
  Espere status 200
  Valide a resposta
  Salve os valores de investmentId
  Chame GET /bank-fixed-incomes/investments/{investmentId} com os IDs salvos
  Espere status 200
  Valide a resposta - pelo menos um registro deve retornar issuerInstitutionCnpjNumber com um CNPJ alfanumérico
  Apague o client registrado

### bank-fixed-incomes_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will call all of the endpoints of the Bank Fixed Incomes Investments API, confirming that they return the expected response_body, as defined on the swaggers

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionDate equal D-360 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Bank Fixed Incomes Investments, confirmando que eles retornam o response_body esperado, conforme definido nos swaggers

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o response_body - Extraia um dos produtos de investimento compartilhados - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Envie os query Params fromTransactionDate igual a D-360 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído. Envie os query Params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_operational-limits_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.

Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request, in addition the consents scope, the Investments API scopes (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to AUTHORISED - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
  Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0 - Expect a 200 Response
  Call the GET Investments Transactions endpoint with the self Link URI 1 time - Expect a 200 Response - In the last call, ensure a next link is present and extract it
  Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
  Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Balances Endpoint 120 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Transactions-Current Endpoint 120 times with the Extracted Investment ID - Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0 - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que os limites operacionais definidos para todos os endpoints sejam respeitados. Também vai confirmar que o endpoint de transactions pode ser usado além do limite operacional, desde que a próxima página seja chamada.

O teste vai exigir que o usuário tenha configurado pelo menos um resource ACTIVE, cada um com pelo menos 26 Transactions a serem retornadas no endpoint de transactions. O resource testado precisa estar vinculado ao brazilCpf e brazilCnpj para Operational Limits

O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização, além do escopo consents, os escopos da Investments API (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como AUTHORISED - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List 30 vezes - Espere uma resposta 200 em todas - Extraia um Investment ID
  Chame o endpoint GET Investments Transactions com o Investment ID extraído 8 vezes - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0 - Espere uma resposta 200
  Chame o endpoint GET Investments Transactions com a URI do Link self 1 vez - Espere uma resposta 200 - Na última chamada, garanta que um link next esteja presente e extraia-o
  Chame o endpoint GET Investments Transactions com o next Link 1 vez - Espere um 200
  Chame o endpoint GET Investments Identification 8 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Balances 120 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Transactions-Current 120 vezes com o Investment ID extraído - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0 - Espere uma resposta 200 em todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_pagination-transaction_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will validate the pagination on the investments transactions endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions endpoint with the extracted investmentId, sending page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D+0
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response - Validate the Response_body
  Call the GET Investments Transactions endpoint with page-size equal to 25 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions endpoint with the next link returned on the previous call - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, self and next uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído, enviando page-size igual a 51 e sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, self e next sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_pagination-list-cond_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the investments list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. This is a conditional test that will be only executed if the brazilCpf/Cnpj for the Pagination List test is provided. Test will also require at least 51 investments to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Investments List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Investments List endpoint with the next link returned on the previous call
  Expects a 200 response - Validate the Response_body schema and the self link
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que as regras de paginação estejam sendo respeitadas para o endpoint Investments List, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. Este é um teste condicional que só será executado se o brazilCpf/Cnpj do teste Pagination List for fornecido. O teste também vai exigir pelo menos 51 investments retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Investments List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a "prev" não tenha sido enviada - Valide o corpo da resposta
  Chame o endpoint GET Investments List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Valide o schema do corpo da resposta e o self link
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_pagination-transactions-current_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions Current endpoint with the extracted investmentId, sending page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned  - validates that the returned transactions are in D+0
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response  - Validate the Response_body
  Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações current de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído, enviando page-size igual a 51 e sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions Current com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, next e self sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_resources_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Bank Fixed Incomes API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - BANK_FIXED_INCOME - Validate Response Body
  Call the GET Investments List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o grupo de permissões da API Bank Fixed Incomes
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame a GET Resources API
  Espere um êxito 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - BANK_FIXED_INCOME - Valide o corpo da resposta
  Chame o endpoint GET Investments List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Investments List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_transactiondate_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will confirm that the institution has correctly implemented the queryParameters fromTransactionDate and toTransactionDate for the Bank Fixed Incomes API

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_BODY
  Call the GET Investments Transactions Endpoint with the Extracted investmentId - Don't send any query parameters
  Expect a 200 - Make sure if any transactions are returned, that they are from the current date.
  Call the GET Investments Transactions Endpoint - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-180 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-360 and toTransactionDate=D-180
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above - Extract the date from one of the transactions returned on that API Call
  Call GET Investments Transactions API, send query parameters fromTransactionDate and toTransactionDate to be the transactionDate extracted on the step above
  Expect 200, make sure that the returned transactions is from exactly the date returned above and that no transactions from other dates were returned
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste confirmará que a instituição implementou corretamente os queryParameters fromTransactionDate e toTransactionDate para a API Bank Fixed Incomes

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Não envie nenhum query parameter
  Espere 200 - Garanta que, se alguma transação for retornada, ela seja da data atual.
  Chame o endpoint GET Investments Transactions - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-180 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D-180
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima - Extraia a data de uma das transações retornadas naquela chamada da API
  Chame a GET Investments Transactions API, envie os query parameters fromTransactionDate e toTransactionDate como o transactionDate extraído no passo acima
  Espere 200, garanta que as transações retornadas sejam exatamente da data retornada acima e que nenhuma transação de outras datas seja retornada
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_wrong-permissions_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an investmentId

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Investments List Endpoint
  Expects a 403 response
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai confirmar que um consentimento sem as permissões de investments não pode conceder acesso aos investments do usuário - Este teste começa exigindo que duas requisições de consentimento Sharing sejam aprovadas.

(1) - Caminho feliz para obter um investmentId

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Investments List
  Espere uma resposta 403
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### bank-fixed-incomes_api_x-fapi_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Investments Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Investments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract investmentId
  Call the GET Investments/{investmentId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Investments/{investmentId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Investments grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Investments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o investmentId
  Chame o endpoint GET Investments/{investmentId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments/{investmentId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** bank-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### bank-fixed-incomes_api_transactions-current-timezone_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** bank-fixed-incomes-timezone_test-plan_v1_1

**Summary (EN):**

Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions-Current API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-7 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction current enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions-Current API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-6 e D
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-7 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### bank-fixed-incomes_api_transactions-timezone_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Bank Fixed Incomes API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** bank-fixed-incomes-timezone_test-plan_v1_1

**Summary (EN):**

Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (bank-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-370 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (bank-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-365 e D
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-370 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### credit-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** credit-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The debtor must also have an alphanumeric CNPJ (required for CRI and CRA products).

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all investment permissions
  Call GET /credit-fixed-incomes/investments
  Expect status 200
  Validate response
  Save the investmentId values
  Call GET /credit-fixed-incomes/investments/{investmentId} with saved IDs
  Expect status 200
  Validate response - at least one record must return issuerInstitutionCnpjNumber with an alphanumeric CNPJ; for CRI and CRA products, debtorCnpjNumber must also return an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: O devedor também deve ter um CNPJ alfanumérico (obrigatório para produtos CRI e CRA).

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de Investments
  Chame GET /credit-fixed-incomes/investments
  Espere status 200
  Valide a resposta
  Salve os valores de investmentId
  Chame GET /credit-fixed-incomes/investments/{investmentId} com os IDs salvos
  Espere status 200
  Valide a resposta - pelo menos um registro deve retornar issuerInstitutionCnpjNumber com um CNPJ alfanumérico; para produtos CRI e CRA, debtorCnpjNumber também deve retornar um CNPJ alfanumérico
  Apague o client registrado

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### credit-fixed-incomes_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will call all of the endpoints of the Credit Fixed Incomes Investments API, confirming that they return the expected response_body, as defined on the swaggers

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionDate equal D-360 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Credit Fixed Incomes Investments, confirmando que eles retornam o response_body esperado, conforme definido nos swaggers

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o response_body - Extraia um dos produtos de investimento compartilhados - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Envie os query Params fromTransactionDate igual a D-360 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído. Envie os query Params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_operational-limits_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.

Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request, in addition the consents scope, the Investments API scopes (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to AUTHORISED - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
  Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0 - Expect a 200 Response
  Call the GET Investments Transactions endpoint with the self Link URI 1 times - Expect a 200 Response - In the last call, ensure a next link is present and extract it
  Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
  Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Balances Endpoint 120 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Transactions-Current Endpoint 120 times with the Extracted Investment ID - Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0 - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que os limites operacionais definidos para todos os endpoints sejam respeitados. Também vai confirmar que o endpoint de transactions pode ser usado além do limite operacional, desde que a próxima página seja chamada.

O teste vai exigir que o usuário tenha configurado pelo menos um resource ACTIVE, cada um com pelo menos 26 Transactions a serem retornadas no endpoint de transactions. O resource testado precisa estar vinculado ao brazilCpf e brazilCnpj para Operational Limits

O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização, além do escopo consents, os escopos da Investments API (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como AUTHORISED - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List 30 vezes - Espere uma resposta 200 em todas - Extraia um Investment ID
  Chame o endpoint GET Investments Transactions com o Investment ID extraído 8 vezes - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0 - Espere uma resposta 200
  Chame o endpoint GET Investments Transactions com a self Link URI 1 vez - Espere uma resposta 200 - Na última chamada, garanta que um next link esteja presente e extraia-o
  Chame o endpoint GET Investments Transactions com o next Link 1 vez - Espere um 200
  Chame o endpoint GET Investments Identification 8 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Balances 120 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Transactions-Current 120 vezes com o Investment ID extraído - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0 - Espere uma resposta 200 em todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_pagination-list-cond_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the investments list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. This is a conditional test that will be only executed if the brazilCpf/Cnpj for the Pagination List test is provided. Test will also require at least 51 investments to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Investments List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Investments List endpoint with the next link returned on the previous call
  Expects a 200 response - Validate the Response_body schema and the self link
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que as regras de paginação estejam sendo respeitadas para o endpoint Investments List, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. Este é um teste condicional que só será executado se o brazilCpf/Cnpj do teste Pagination List for fornecido. O teste também vai exigir pelo menos 51 investments retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Investments List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a "prev" não tenha sido enviada - Valide o corpo da resposta
  Chame o endpoint GET Investments List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Valide o schema do corpo da resposta e o self link
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_pagination-transaction_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will validate the pagination on the investments transactions endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 51
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned and returned transactions are in D+0
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response - Validate the Response_body
  Call the GET Investments Transactions endpoint with page-size equal to 25 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions endpoint with the next link returned on the previous call - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, self and next uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 51
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados e que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, self e next sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_pagination-transactions-current_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 51
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned and returned transactions are in D-0
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response  - Validate the Response_body
  Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações current de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 51
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados e que as transações retornadas estão em D-0
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions Current com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, next e self sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_resources_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Credit Fixed Incomes API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - CREDIT_FIXED_INCOME - Validate Response Body
  Call the GET Investments List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o grupo de permissões da API Credit Fixed Incomes
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame a GET Resources API
  Espere um êxito 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - CREDIT_FIXED_INCOME - Valide o corpo da resposta
  Chame o endpoint GET Investments List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Investments List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_transactiondate_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

This test will confirm that the institution has correctly implemented the queryParameters fromTransactionDate and toTransactionDate for the Credit Fixed Incomes API

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_BODY
  Call the GET Investments Transactions Endpoint with the Extracted investmentId - Don't send any query parameters
  Expect a 200 - Make sure if any transactions are returned, that they are from the current date.
  Call the GET Investments Transactions Endpoint - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-180 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-360 and toTransactionDate=D-180
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above - Extract the date from one of the transactions returned on that API Call
  Call GET Investments Transactions API, send query parameters fromTransactionDate and toTransactionDate to be the transactionDate extracted on the step above
  Expect 200, make sure that the returned transactions is from exactly the date returned above and that no transactions from other dates were returned
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste confirmará que a instituição implementou corretamente os queryParameters fromTransactionDate e toTransactionDate para a API Credit Fixed Incomes

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Não envie nenhum query parameter
  Espere 200 - Garanta que, se alguma transação for retornada, ela seja da data atual.
  Chame o endpoint GET Investments Transactions - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-180 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D-180
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima - Extraia a data de uma das transações retornadas naquela chamada da API
  Chame a GET Investments Transactions API, envie os query parameters fromTransactionDate e toTransactionDate como o transactionDate extraído no passo acima
  Espere 200, garanta que as transações retornadas sejam exatamente da data retornada acima e que nenhuma transação de outras datas seja retornada
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_wrong-permissions_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an investmentId

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Investments List Endpoint
  Expects a 403 response
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai confirmar que um consentimento sem as permissões de investments não pode conceder acesso aos investments do usuário - Este teste começa exigindo que duas requisições de consentimento Sharing sejam aprovadas.

(1) - Caminho feliz para obter um investmentId

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Investments List
  Espere uma resposta 403
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### credit-fixed-incomes_api_x-fapi_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Conformance Suite

**Test Plan:** credit-fixed-incomes_test-plan_v1_1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Investments Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Investments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract investmentId
  Call the GET Investments/{investmentId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Investments/{investmentId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Investments grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Investments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o investmentId
  Chame o endpoint GET Investments/{investmentId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments/{investmentId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

### credit-fixed-incomes_api_transactions-current-timezone_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** credit-fixed-incomes-timezone_test-plan_v1_1

**Summary (EN):**

Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions-Current API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-7 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction current enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions-Current API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-6 e D
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-7 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### credit-fixed-incomes_api_transactions-timezone_test-module_v1_1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Credit Fixed Incomes API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** credit-fixed-incomes-timezone_test-plan_v1_1

**Summary (EN):**

Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (credit-fixed-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-370 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (credit-fixed-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-365 e D
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-370 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### exchange_api_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** exchanges-alphanumeric-cnpj_test-plan_v1-1

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The institution authorized to operate in the foreign exchange market must have an alphanumeric CNPJ. The intermediary institution authorized to operate in the foreign exchange market must have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all exchange permissions
  Call GET /operations
  Expect status 200
  Validate response
  Save the operationId values
  Call GET /operations/{operationId} with saved IDs
  Expect status 200
  Validate response - at least one record must return authorizedInstitutionCnpjNumber and intermediaryInstitutionCnpjNumber with alphanumeric CNPJs
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: A instituição autorizada a operar no mercado de câmbio deve ter um CNPJ alfanumérico. A instituição intermediária autorizada a operar no mercado de câmbio deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de exchange
  Chame GET /operations
  Espere status 200
  Valide a resposta
  Salve os valores de operationId
  Chame GET /operations/{operationId} com os IDs salvos
  Espere status 200
  Valide a resposta - pelo menos um registro deve retornar authorizedInstitutionCnpjNumber e intermediaryInstitutionCnpjNumber com CNPJs alfanuméricos
  Apague o client registrado

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### exchange_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will call all of the endpoints of the Exchange API, confirming that they return the expected response_body, as defined on the swagger. This test will:

  Call the POST Consents endpoint with the Exchange API Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Operations Endpoint
  Expects 200  - Validate response - Extract one of the exchange operations and validate the presence of the x-v header with version 1.1.0
  Call the GET operations/{operationId} endpoint with the extracted operationId
  Expects 200  - Validate response and validate the presence of the x-v header with version 1.1.0
  Call the GET operations/{operationId}/events endpoint with the extracted operationId
  Expects 200  - Validate response and validate the presence of the x-v header with version 1.1.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Exchange, confirmando que retornam o response_body esperado, conforme definido no swagger. Este teste irá:

  Chame o endpoint POST Consents com o Exchange API grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Operations
  Espere 200 - Valide a resposta - Extraia uma das operações de câmbio e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET operations/{operationId} com o operationId extraído
  Espere 200 - Valide a resposta e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET operations/{operationId}/events com o operationId extraído
  Espere 200 - Valide a resposta e valide a presença do header x-v com a versão 1.1.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### exchange_api_operational-limits_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the events endpoint can be used beyond the operational limit, as long as the next page is called.

Test will require the user to have set at least one ACTIVE resource each with at least 26 events to be returned on the event endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Exchange API Permission Group - [EXCHANGES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (exchanges)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to "AUTHORISED" - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Operations List Endpoint once - Expect a 200 Response -Extract one Operation ID
  Call the GET Operation Events Endpoint with the Extracted operationId once - Expect a 200 Response - Ensure at least 25 events are returned
  Call the GET Operation Events Endpoint with the Extracted Operation ID one time - Send query Parameters page-size=25, page=1 - Expect a 200 Response, extract the next URI provided
  Do the following step 1 times, Call the GET Operations Events endpoint with the extracted next URI - Expect a 200 Response
  Call the GET Operations {operationId} Endpoint 8 Times with the Extracted Operation ID - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste garantirá que os limites operacionais definidos para todos os endpoints sejam respeitados. Também confirmará que o endpoint de events pode ser usado além do limite operacional, desde que a próxima página seja chamada.

O teste exigirá que o usuário tenha definido pelo menos um recurso ACTIVE, cada um com pelo menos 26 events a serem retornados no endpoint de event. O recurso testado deve estar vinculado ao brazilCpf e brazilCnpj para Operational Limits

O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da API Exchange - [EXCHANGES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (exchanges)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como "AUTHORISED" - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Operations List uma vez - Espere uma resposta 200 - Extraia um Operation ID
  Chame o endpoint GET Operation Events com o operationId extraído uma vez - Espere uma resposta 200 - Garanta que pelo menos 25 events sejam retornados
  Chame o endpoint GET Operation Events com o Operation ID extraído uma vez - Envie os Query Parameters page-size=25, page=1 - Espere uma resposta 200, extraia a próxima URI fornecida
  Faça a seguinte etapa 1 vez, Chame o endpoint GET Operations Events com a próxima URI extraída - Espere uma resposta 200
  Chame o endpoint GET Operations {operationId} 8 vezes com o Operation ID extraído - Espere uma resposta 200 todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### exchange_api_pagination-list-test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the exchange list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. Test will also require at least 51 exchange operations to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Exchange API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to "AUTHORISED"
  Call the GET exchange List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET exchange List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET exchange List endpoint with the next link returned on the previous call
  Expects a 200 response - Ensure that the number of returned records is equal to 25.  Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" has been sent, next and self uris are different and are pointing to pages 1, 2 and 3 respectively - Validate the Response_body
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste garantirá que as regras de paginação estejam sendo respeitadas para o endpoint de lista de exchange, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. O teste também exigirá que pelo menos 51 operações de exchange sejam retornadas

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da API Exchange
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está definido como "AUTHORISED"
  Chame o endpoint GET exchange List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET exchange List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Realize toda a validação de links necessária, incluindo, mas não se limitando a, garantir que a uri next seja diferente da uri self, garantir que a "prev" não tenha sido enviada - Valide o Response_body
  Chame o endpoint GET exchange List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Realize toda a validação de links necessária, incluindo, mas não se limitando a, garantir que a uri next seja diferente da uri self, garantir que a "prev" tenha sido enviada, que as uris next e self sejam diferentes e estejam apontando para as páginas 1, 2 e 3 respectivamente - Valide o Response_body
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### exchange_api_resources_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Exchange API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to "AUTHORISED"
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - EXCHANGE - Validate Response Body
  Call the GET operations List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Operations List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o Exchange API grupo de permissões
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como "AUTHORISED"
  Chame a GET Resources API
  Espere um sucesso 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - EXCHANGE - Valide o corpo da resposta
  Chame o endpoint GET operations List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Operations List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### exchange_api_wrong-permissions_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will confirm that a Consent without the Exchange permissions cannot grant access to the user information - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an operationId

  Call the POST Consents endpoint with the Exchange API Permission Group
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to "AUTHORISED"
  Call the GET Operations List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the exchange operations
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Operations List Endpoint
  Expects a 403 response
  Call the GET Operations Identification endpoint with the extracted operationId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste confirmará que um consentimento sem as permissões de Exchange não pode conceder acesso às informações do usuário - Este teste começará exigindo a aprovação de duas requisições de compartilhamento de consentimento.

(1) - Caminho feliz para obter um operationId

  Chame o endpoint POST Consents com o Exchange API grupo de permissões
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está definido como "AUTHORISED"
  Chame o endpoint GET Operations List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia uma das operações de exchange
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Operations List
  Espere uma resposta 403
  Chame o endpoint GET Operations Identification com o operationId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### exchange_api_x-fapi_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will ensure that the x-fapi-interaction-id is required at the request

  Call the POST Consents endpoint with the Exchange API Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Operations Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Operations Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message
  Call the GET Operations Endpoint with the x-fapi-interaction-id
  Expects 200 or 202 - Validate response
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned
  Expects 200 - Validate response

**Summary (PT):**

O teste vai garantir que o x-fapi-interaction-id seja obrigatório na requisição

  Chame o endpoint POST Consents com o Exchange API grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Operations sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Operations com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro
  Chame o endpoint GET Operations com o x-fapi-interaction-id
  Espere 200 ou 202 - Valide a resposta
  Se um 202 for retornado:
  Comece a consultar por até 5 minutos até que o status 200 seja retornado
  Espere 200 - Valide a resposta

### exchanges_api_pagination_events-test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Exchange API - v1.1.0 - Conformance Suite

**Test Plan:** exchanges_test-plan_v1-1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the exchange events endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. Test will also require at least 51 exchange operations events to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Exchange API Permission Group - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to "AUTHORISED"
  Call the GET exchange List endpoint
  Expects a 200 response - Validate response and extract the first operationId
  Call the GET exchange Events endpoint with page-size equal to 1000, using the extracted operationId
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Exchange Events endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Exchange Events endpoint with the next link returned on the previous call
  Expects a 200 response - Ensure that the number of returned records is equal to 25.  Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" has been sent, next and self uris are different and are pointing to pages 1, 2 and 3 respectively - Validate the Response_body
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste garantirá que as regras de paginação estejam sendo respeitadas para o endpoint de eventos de exchange, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. O teste também exigirá que pelo menos 51 eventos de operações de exchange sejam retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para a Pagination List, o grupo de permissões da API Exchange - Espere um 201 - Garanta que o status esteja em AWAITING_AUTHORISATION - Valide o corpo da resposta
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está definido como "AUTHORISED"
  Chame o endpoint GET exchange List
  Espere uma resposta 200 - Valide a resposta e extraia o primeiro operationId
  Chame o endpoint GET exchange Events com page-size igual a 1000, usando o operationId extraído
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Exchange Events com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Realize toda a validação de links necessária, incluindo, mas não se limitando a, garantir que a uri next seja diferente da uri self, garantir que a "prev" não tenha sido enviada - Valide o Response_body
  Chame o endpoint GET Exchange Events com o next link retornado na chamada anterior
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Realize toda a validação de links necessária, incluindo, mas não se limitando a, garantir que a uri next seja diferente da uri self, garantir que a "prev" tenha sido enviada, que as uris next e self sejam diferentes e estejam apontando para as páginas 1, 2 e 3 respectivamente - Valide o Response_body
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** funds-alphanumeric-cnpj_test-plan_v1-1

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The investment fund must have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all investment permissions
  Call GET /funds/investments
  Expect status 200
  Validate response
  Save the investmentId values
  Call GET /funds/investments/{investmentId} with saved IDs
  Expect status 200
  Validate response - at least one record must return cnpjNumber with an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: O fundo de investimento deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de Investments
  Chame GET /funds/investments
  Espere status 200
  Valide a resposta
  Salve os valores de investmentId
  Chame GET /funds/investments/{investmentId} com os IDs salvos
  Espere status 200
  Valide a resposta - pelo menos um registro deve retornar cnpjNumber com um CNPJ alfanumérico
  Apague o client registrado

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### funds_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Test will call all of the endpoints of the Funds Investments API, confirming that they return the expected response_body, as defined on the swaggers

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionConversionDate equal D-360 and toTransactionConversionDate equal to D+0
  Expects a 200 response - Validate the Response_body and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionConversionDate equal D-6 and toTransactionConversionDate equal to D+0
  Expects a 200 response - Validate the Response_body and validate the presence of the x-v header with version 1.1.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Funds Investments, confirmando que retornam o corpo da resposta esperado, conforme definido nos swaggers

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o Response_body - Extraia um dos produtos de investimento compartilhados e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 200 - Valide o Response_body e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 200 - Valide o Response_body e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Envie os query params fromTransactionConversionDate igual a D-360 e toTransactionConversionDate igual a D+0
  Espere uma resposta 200 - Valide o Response_body e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído. Envie os query params fromTransactionConversionDate igual a D-6 e toTransactionConversionDate igual a D+0
  Espere uma resposta 200 - Valide o Response_body e valide a presença do header x-v com a versão 1.1.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_operational-limits_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.
Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits
Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request, in addition the consents scope, the Investments API scopes (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to AUTHORISED - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
  Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionConversionDate=D-365 and toTransactionConversionDate=D+0 - Expect a 200 Response
  Call the GET Investments Transactions endpoint with the self Link URI 1 times - Expect a 200 Response - In the last call, ensure a next link is present and extract it
  Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
  Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Balances Endpoint 120 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Transactions-Current Endpoint 120 times with the Extracted Investment ID - Send query Params fromTransactionConversionDate=D-6 and toTransactionConversionDate=D+0 - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que os limites operacionais definidos para todos os endpoints sejam respeitados. Também vai confirmar que o endpoint de transactions pode ser usado além do limite operacional, desde que a próxima página seja chamada.
O teste vai exigir que o usuário tenha configurado pelo menos um resource ACTIVE, cada um com pelo menos 26 Transactions a serem retornadas no endpoint de transactions. O resource testado precisa estar vinculado ao brazilCpf e brazilCnpj para Operational Limits
O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização, além do escopo consents, os escopos da Investments API (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como AUTHORISED - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List 30 vezes - Espere uma resposta 200 em todas - Extraia um Investment ID
  Chame o endpoint GET Investments Transactions com o Investment ID extraído 8 vezes - Envie os query Params fromTransactionConversionDate=D-365 e toTransactionConversionDate=D+0 - Espere uma resposta 200
  Chame o endpoint GET Investments Transactions com a self Link URI 1 vez - Espere uma resposta 200 - Na última chamada, garanta que um next link esteja presente e extraia-o
  Chame o endpoint GET Investments Transactions com o next Link 1 vez - Espere um 200
  Chame o endpoint GET Investments Identification 8 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Balances 120 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Transactions-Current 120 vezes com o Investment ID extraído - Envie os query Params fromTransactionConversionDate=D-6 e toTransactionConversionDate=D+0 - Espere uma resposta 200 em todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_pagination-list-cond_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the investments list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. This is a conditional test that will be only executed if the brazilCpf/Cnpj for the Pagination List test is provided. Test will also require at least 51 investments to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Investments List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Investments List endpoint with the next link returned on the previous call
  Expects a 200 response - Validate the Response_body schema and the self link
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que as regras de paginação estejam sendo respeitadas para o endpoint Investments List, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. Este é um teste condicional que só será executado se o brazilCpf/Cnpj do teste Pagination List for fornecido. O teste também vai exigir pelo menos 51 investments retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Investments List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a "prev" não tenha sido enviada - Valide o corpo da resposta
  Chame o endpoint GET Investments List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Valide o schema do corpo da resposta e o self link
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_pagination-transaction_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

This test will validate the pagination on the investments transactions endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionConversionDate equal D-365 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 51
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D-0
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionConversionDate equal D-365 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response - Validate the Response_body
  Call the GET Investments Transactions endpoint with page-size equal to 25 - Send query Params fromTransactionConversionDate equal D-365 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions endpoint with the next link returned on the previous call - Send query Params fromTransactionConversionDate equal D-365 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, self and next uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionConversionDate igual a D-365 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 51
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D-0
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionConversionDate igual a D-365 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com page-size igual a 25 - Envie os query params fromTransactionConversionDate igual a D-365 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions com o next link retornado na chamada anterior - Envie os query params fromTransactionConversionDate igual a D-365 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, self e next sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_pagination-transactions-current_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionConversionDate equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 51
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D-0
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionConversionDate  equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response  - Validate the Response_body
  Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionConversionDate equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionConversionDate  equal D-6 and toTransactionConversionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações current de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionConversionDate igual a D-6 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 51
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D-0
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionConversionDate igual a D-6 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com page-size igual a 25 - Envie os query params fromTransactionConversionDate igual a D-6 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions Current com o next link retornado na chamada anterior - Envie os query params fromTransactionConversionDate igual a D-6 e toTransactionConversionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, next e self sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_resources_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Funds API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - FUND - Validate Response Body
  Call the GET Investments List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o grupo de permissões da API Funds
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame a GET Resources API
  Espere um sucesso 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - FUND - Valide o corpo da resposta
  Chame o endpoint GET Investments List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Investments List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_transactiondate_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

This test will confirm that the institution has correctly implemented the queryParameters fromTransactionConversionDate and toTransactionConversionDate for the Funds API

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_BODY
  Call the GET Investments Transactions Endpoint with the Extracted investmentId - Don't send any query parameters
  Expect a 200 - Make sure if any transactions are returned, that they are from the current date.
  Call the GET Investments Transactions Endpoint - Send query Params fromTransactionConversionDate=D-360 and toTransactionConversionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionConversionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionConversionDate=D-180 and toTransactionConversionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionConversionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionConversionDate=D-360 and toTransactionConversionDate=D-180
  Expect a 200 - Make sure at least one transaction is returned, get the transactionConversionDate of one transaction, make sure this transaction is within the range above - Extract the date from one of the transactions returned on that API Call
  Call GET Investments Transactions API, send query parameters fromTransactionConversionDate and toTransactionConversionDate to be the transactionConversionDate extracted on the step above
  Expect 200, make sure that the returned transactions is from exactly the date returned above and that no transactions from other dates were returned
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste confirmará que a instituição implementou corretamente os queryParameters fromTransactionConversionDate e toTransactionConversionDate para a API Funds

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Não envie nenhum query parameter
  Espere 200 - Garanta que, se alguma transação for retornada, ela seja da data atual.
  Chame o endpoint GET Investments Transactions - Envie os query params fromTransactionConversionDate=D-360 e toTransactionConversionDate=D+0
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionConversionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a API GET Investments Transactions - Envie os query params fromTransactionConversionDate=D-180 e toTransactionConversionDate=D+0
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionConversionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a API GET Investments Transactions - Envie os query params fromTransactionConversionDate=D-360 e toTransactionConversionDate=D-180
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionConversionDate de uma transação, garanta que esta transação esteja dentro do intervalo acima - Extraia a data de uma das transações retornadas naquela chamada de API
  Chame a API GET Investments Transactions, envie os query parameters fromTransactionConversionDate e toTransactionConversionDate como o transactionConversionDate extraído no passo acima
  Espere 200, garanta que as transações retornadas sejam exatamente da data retornada acima e que nenhuma transação de outras datas seja retornada
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_wrong-permissions_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an investmentId

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Investments List Endpoint
  Expects a 403 response
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai confirmar que um consentimento sem as permissões de investments não pode conceder acesso aos investments do usuário - Este teste começa exigindo que duas requisições de consentimento Sharing sejam aprovadas.

(1) - Caminho feliz para obter um investmentId

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Investments List
  Espere uma resposta 403
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### funds_api_x-fapi_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Conformance Suite

**Test Plan:** funds_test-plan_v1n1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Investments Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Investments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract investmentId
  Call the GET Investments/{investmentId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Investments/{investmentId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Investments grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Investments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o investmentId
  Chame o endpoint GET Investments/{investmentId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments/{investmentId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

### funds_api_transactions-current-timezone_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** funds-timezone_test_plan_v1n1

**Summary (EN):**

Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions-Current API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionConversionDate=D-6 and toTransactionConversionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionConversionDate=D-7 and toTransactionConversionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction current enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions-Current API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a API GET Investments Transactions-Current - Envie os query params fromTransactionConversionDate=D-6 e toTransactionConversionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-6 e D
  Chame a API GET Investments Transactions-Current - Envie os query params fromTransactionConversionDate=D-7 e toTransactionConversionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### funds_api_transactions-timezone_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Funds API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** funds-timezone_test_plan_v1n1

**Summary (EN):**

Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (funds)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions API -  Send query Params fromTransactionConversionDate=D-365 and toTransactionConversionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
  Call GET Investments Transactions API -  Send query Params fromTransactionConversionDate=D-370 and toTransactionConversionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (funds)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a API GET Investments Transactions - Envie os query params fromTransactionConversionDate=D-365 e toTransactionConversionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-365 e D
  Chame a API GET Investments Transactions - Envie os query params fromTransactionConversionDate=D-370 e toTransactionConversionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### treasure-title_api_operational-limits_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.

Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request, in addition the consents scope, the Investments API scopes (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to AUTHORISED - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
  Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0 - Expect a 200 Response
  Call the GET Investments Transactions endpoint with the self Link URI 1 times - Expect a 200 Response - In the last call, ensure a next link is present and extract it
  Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
  Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Balances Endpoint 120 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Transactions-Current Endpoint 120 times with the Extracted Investment ID - Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0 - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que os limites operacionais definidos para todos os endpoints sejam respeitados. Também vai confirmar que o endpoint de transactions pode ser usado além do limite operacional, desde que a próxima página seja chamada.

O teste vai exigir que o usuário tenha configurado pelo menos um resource ACTIVE, cada um com pelo menos 26 Transactions a serem retornadas no endpoint de transactions. O resource testado precisa estar vinculado ao brazilCpf e brazilCnpj para Operational Limits

O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização, além do escopo consents, os escopos da Investments API (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como AUTHORISED - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List 30 vezes - Espere uma resposta 200 em todas - Extraia um Investment ID
  Chame o endpoint GET Investments Transactions com o Investment ID extraído 8 vezes - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0 - Espere uma resposta 200
  Chame o endpoint GET Investments Transactions com a self Link URI 1 vez - Espere uma resposta 200 - Na última chamada, garanta que um next link esteja presente e extraia-o
  Chame o endpoint GET Investments Transactions com o next Link 1 vez - Espere um 200
  Chame o endpoint GET Investments Identification 8 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Balances 120 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Transactions-Current 120 vezes com o Investment ID extraído - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0 - Espere uma resposta 200 em todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Test will call all of the endpoints of the Treasure Titles Investments API, confirming that they return the expected response_body, as defined on the swaggers

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionDate equal D-360 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.1.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Treasure Titles Investments, confirmando que retornam o corpo da resposta esperado, conforme definido nos swaggers

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o response_body - Extraia um dos produtos de investimento compartilhados - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Envie os query Params fromTransactionDate igual a D-360 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído. Envie os query Params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o corpo da resposta - e valide a presença do header x-v com a versão 1.1.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_pagination-list-cond_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the investments list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. This is a conditional test that will be only executed if the brazilCpf/Cnpj for the Pagination List test is provided. Test will also require at least 51 investments to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Investments List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Investments List endpoint with the next link returned on the previous call
  Expects a 200 response - Validate the Response_body schema and the self link
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que as regras de paginação estejam sendo respeitadas para o endpoint Investments List, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. Este é um teste condicional que só será executado se o brazilCpf/Cnpj do teste Pagination List for fornecido. O teste também vai exigir pelo menos 51 investments retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Investments List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a "prev" não tenha sido enviada - Valide o corpo da resposta
  Chame o endpoint GET Investments List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Valide o schema do corpo da resposta e o self link
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_pagination-transaction_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

This test will validate the pagination on the investments transactions endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records - Validate the Response_body
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned  - validates that the returned transactions are in D+0
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response - Validate the Response_body
  Call the GET Investments Transactions endpoint with page-size equal to 25 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions endpoint with the next link returned on the previous call - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, self and next uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que haja pelo menos 25 registros - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 51 sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, self e next sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_pagination-transactions-current_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned  - validates that the returned transactions are in D+0
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response  - Validate the Response_body
  Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações current de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 51 sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions Current com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, next e self sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_resources_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Treasure Titles API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - TREASURE_TITLE - Validate Response Body
  Call the GET Investments List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o grupo de permissões da API Treasure Titles
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame a GET Resources API
  Espere um sucesso 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - TREASURE_TITLE - Valide o corpo da resposta
  Chame o endpoint GET Investments List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Investments List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_transactiondate_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

This test will confirm that the institution has correctly implemented the queryParameters fromTransactionDate and toTransactionDate for the Treasure Titles API

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_BODY
  Call the GET Investments Transactions Endpoint with the Extracted investmentId - Don't send any query parameters
  Expect a 200 - Make sure if any transactions are returned, that they are from the current date.
  Call the GET Investments Transactions Endpoint - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-180 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-360 and toTransactionDate=D-180
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above - Extract the date from one of the transactions returned on that API Call
  Call GET Investments Transactions API, send query parameters fromTransactionDate and toTransactionDate to be the transactionDate extracted on the step above
  Expect 200, make sure that the returned transactions is from exactly the date returned above and that no transactions from other dates were returned
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste confirmará que a instituição implementou corretamente os queryParameters fromTransactionDate e toTransactionDate para a API Treasure Titles

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Não envie nenhum query parameter
  Espere 200 - Garanta que, se alguma transação for retornada, ela seja da data atual.
  Chame o endpoint GET Investments Transactions - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-180 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D-180
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima - Extraia a data de uma das transações retornadas naquela chamada da API
  Chame a GET Investments Transactions API, envie os query parameters fromTransactionDate e toTransactionDate como o transactionDate extraído no passo acima
  Espere 200, garanta que as transações retornadas sejam exatamente da data retornada acima e que nenhuma transação de outras datas seja retornada
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_wrong-permissions_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an investmentId

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Investments List Endpoint
  Expects a 403 response
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai confirmar que um consentimento sem as permissões de investments não pode conceder acesso aos investments do usuário - Este teste começa exigindo que duas requisições de consentimento Sharing sejam aprovadas.

(1) - Caminho feliz para obter um investmentId

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Investments List
  Espere uma resposta 403
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### treasure-titles_api_x-fapi_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Conformance Suite

**Test Plan:** treasure-titles_test-plan_v1n1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Investments Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Investments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract investmentId
  Call the GET Investments/{investmentId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Investments/{investmentId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Investments grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Investments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o investmentId
  Chame o endpoint GET Investments/{investmentId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments/{investmentId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

### treasure-title_api_transactions-current-timezone_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** treasure-titles-timezone_test_plan_v1n1

**Summary (EN):**

Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions-Current API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-7 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction current enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions-Current API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-6 e D
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-7 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### treasure-titles_api_transactions-timezone_test-module_v1n1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Treasure Titles API - v1.1.0 - Timezone - Conformance Suite

**Test Plan:** treasure-titles-timezone_test_plan_v1n1

**Summary (EN):**

Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (treasure-titles)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-370 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (treasure-titles)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-365 e D
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-370 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### variable-incomes_api_alphanumeric_cnpj_test-module_v1-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** variable-incomes-alphanumeric-cnpj_test-plan_v1-3

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The issuer institution must also have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all investment permissions
  Call GET /variable-incomes/investments
  Expect status 200
  Validate response
  Save the investmentId values
  Call GET /variable-incomes/investments/{investmentId} with saved IDs
  Expect status 200
  Validate response - at least one record must return issuerInstitutionCnpjNumber with an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: A instituição emissora também deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de Investments
  Chame GET /variable-incomes/investments
  Espere status 200
  Valide a resposta
  Salve os valores de investmentId
  Chame GET /variable-incomes/investments/{investmentId} com os IDs salvos
  Espere status 200
  Valide a resposta - pelo menos um registro deve retornar issuerInstitutionCnpjNumber com um CNPJ alfanumérico
  Apague o client registrado

### consents_api_preflight-adv_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test confirms that the mandatory configuration fields have been provided and that all required registration has been correctly done on the participant directory.

  Extract all the organisation information for the organization_id that is provided
  Validate that the well-known provided is present on the participants API dump for the extracted organisation
  Validate that a Consents API URI is present for this well-known - Display this URI, which will be used for the tests
  Obtain a SSA with the transport certificated and the client_id provided by the organisation
  Validate that the field brazilCpf has been provided on the test configuration
  Validate that the field brazilCpf for Operational Limits has been provided on the test configuration

**Summary (PT):**

Teste confirma que os campos obrigatórios de configuração foram fornecidos e que todo o registro exigido foi feito corretamente no diretório de participantes.

  Extraia todas as informações da organização para o organization_id fornecido
  Valide que o well-known fornecido está presente no dump da API de participantes para a organisation extraída
  Valide que uma URI da Consents API está presente para este well-known - Exiba essa URI, que será usada nos testes
  Obtenha uma SSA com o certificado de transporte e o client_id fornecido pela organisation
  Valide que o campo brazilCpf foi fornecido na configuração do teste
  Valide que o campo brazilCpf para Operational Limits foi fornecido na configuração do teste

### variable-incomes_api_broker-note_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test that the institution has correctly implemented the Broker Notes endpoint.

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Validate Response_body - Extract one investmentId
  Call the GET Investments Transactions Endpoint  with the Extracted investmentId - Send page-size=1000 - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
  Expect a 200 Response - Validate all fields of the API - Make sure the field "brokerNoteId" is returned for at least one of the transactions - Extract the brokerNoteId
  Call the GET Broker Note Details Endpoint with the extracted investmentId and the extracted brokerNoteId
  Expect a 200 Response - Validate all fields of the API
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Teste que a instituição implementou corretamente o endpoint Broker Notes.

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o response_body - Extraia um investmentId
  Chame o endpoint GET Investments Transactions com o investmentId Extraído - Envie page-size=1000 - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D+0
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que o campo "brokerNoteId" seja retornado para pelo menos uma das transações - Extraia o brokerNoteId
  Chame o endpoint GET Broker Note Details com o investmentId Extraído e o brokerNoteId Extraído
  Espere uma resposta 200 - Valide todos os campos da API
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_core_test-module_v1-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test will call all of the endpoints of the Variable Incomes Investments API, confirming that they return the expected response_body, as defined on the swaggers

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products - and validate the presence of the x-v header with version 1.3.0
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.3.0
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.3.0
  Call the GET Investments Transactions endpoint with the extracted investmentId - Send query Params fromTransactionDate equal D-360 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.3.0
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId. Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0
  Expects a 200 response - Validate the Response_body - and validate the presence of the x-v header with version 1.3.0
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste chamará todos os endpoints da API Variable Incomes Investments, confirmando que eles retornam o response_body esperado, conforme definido nos swaggers

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o Response_body - Extraia um dos produtos de investimento compartilhados - e valide a presença do header x-v com a versão 1.3.0
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 200 - Valide o Response_body - e valide a presença do header x-v com a versão 1.3.0
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 200 - Valide o Response_body - e valide a presença do header x-v com a versão 1.3.0
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Envie os query Params fromTransactionDate igual a D-360 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o Response_body - e valide a presença do header x-v com a versão 1.3.0
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído. Envie os query Params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0
  Espere uma resposta 200 - Valide o Response_body - e valide a presença do header x-v com a versão 1.3.0
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_operational-limits_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test will make sure that the defined operational limits for all of the endpoints are respected. It will also confirm that the transactions endpoint can be used beyond the operational limit, as long as the next page is called.

Test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource must be set linked to the brazilCpf and brazilCnpj for Operational Limits

Test will execute a POST token with a refresh_token grant at least 60 seconds before the token is about to be expired, by working with the "expires_in" set on the token endpoint. Test will not log all the successful validations done on the endpoints due to the high number of requests, however all failures will be provided.

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Operational Limits, with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request, in addition the consents scope, the Investments API scopes (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint, confirm that the Consent is set to AUTHORISED - Expects 200 and Validate Response Body
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint 30 Times - Expect a 200 Response all times - Extract one Investment ID
  Call the GET Investments Transactions Endpoint with the Extracted Investment ID 8 time - Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0 - Expect a 200 Response
  Call the GET Investments Transactions endpoint with the self Link URI 1 times - Expect a 200 Response - In the last call, ensure a next link is present and extract it
  Call the GET Investments Transactions endpoint with the next Link 1 times - Expect a 200
  Call the GET Investments Identification Endpoint 8 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Balances Endpoint 30 times with the Extracted Investment ID - Expect a 200 Response all times
  Call the GET Investments Transactions-Current Endpoint 30 times with the Extracted Investment ID - Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0 - Expect a 200 Response all times
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que os limites operacionais definidos para todos os endpoints sejam respeitados. Também vai confirmar que o endpoint de transactions pode ser usado além do limite operacional, desde que a próxima página seja chamada.

O teste vai exigir que o usuário tenha configurado pelo menos um resource ACTIVE, cada um com pelo menos 26 Transactions a serem retornadas no endpoint de transactions. O resource testado precisa estar vinculado ao brazilCpf e brazilCnpj para Operational Limits

O teste vai executar um POST token com um grant refresh_token pelo menos 60 segundos antes de o token expirar, trabalhando com o "expires_in" definido no token endpoint. O teste não vai registrar todas as validações bem-sucedidas feitas nos endpoints devido ao alto número de requisições, porém todas as falhas serão fornecidas.

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Operational Limits, com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização, além do escopo consents, os escopos da Investments API (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents, confirme que o consentimento está como AUTHORISED - Espere 200 e valide o corpo da resposta
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List 30 vezes - Espere uma resposta 200 em todas - Extraia um Investment ID
  Chame o endpoint GET Investments Transactions com o Investment ID extraído 8 vezes - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0 - Espere uma resposta 200
  Chame o endpoint GET Investments Transactions com a self Link URI 1 vez - Espere uma resposta 200 - Na última chamada, garanta que um next link esteja presente e extraia-o
  Chame o endpoint GET Investments Transactions com o next Link 1 vez - Espere um 200
  Chame o endpoint GET Investments Identification 8 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Balances 30 vezes com o Investment ID extraído - Espere uma resposta 200 em todas as vezes
  Chame o endpoint GET Investments Transactions-Current 30 vezes com o Investment ID extraído - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0 - Espere uma resposta 200 em todas as vezes
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_pagination-list-cond_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test will make sure that the pagination rules are being respected for the investments list endpoint, by changing the page-size and the page parameter of the URI and confirming that pagination is being correctly done. This is a conditional test that will be only executed if the brazilCpf/Cnpj for the Pagination List test is provided. Test will also require at least 51 investments to be returned

  Call the POST Consents endpoint, using the brazilCpf/Cnpj for Pagination List, the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List endpoint with page-size equal to 1000
  Expects a 200 response - Ensure that the totalRecords is equal or superior to 51 - Validate the Response_body
  Call the GET Investments List endpoint  with page-size equal to 25
  Expect a 200 response - Ensure that the number of returned records is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the "prev" hasn't been sent - Validate the Response_body
  Call the GET Investments List endpoint with the next link returned on the previous call
  Expects a 200 response - Validate the Response_body schema and the self link
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai garantir que as regras de paginação estejam sendo respeitadas para o endpoint Investments List, alterando o page-size e o parâmetro page da URI e confirmando que a paginação está sendo feita corretamente. Este é um teste condicional que só será executado se o brazilCpf/Cnpj do teste Pagination List for fornecido. O teste também vai exigir pelo menos 51 investments retornados

  Chame o endpoint POST Consents, usando o brazilCpf/Cnpj para Pagination List, o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ] - Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List com page-size igual a 1000
  Espere uma resposta 200 - Garanta que o totalRecords seja igual ou superior a 51 - Valide o corpo da resposta
  Chame o endpoint GET Investments List com page-size igual a 25
  Espere uma resposta 200 - Garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a "prev" não tenha sido enviada - Valide o corpo da resposta
  Chame o endpoint GET Investments List com o next link retornado na chamada anterior
  Espere uma resposta 200 - Valide o schema do corpo da resposta e o self link
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_pagination-transaction_test-module_v1-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

This test will validate the pagination on the investments transactions endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D+0
  Call the GET Investments Transactions endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response - Validate the Response_body
  Call the GET Investments Transactions endpoint with page-size equal to 25 - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions endpoint with the next link returned on the previous call - Send query Params fromTransactionDate equal D-365 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, self and next uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 51 sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D+0
  Chame o endpoint GET Investments Transactions com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-365 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, self e next sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_pagination-transactions-current_test-module_v1-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

This test will validate the pagination on the investments transaction current endpoint. To have a successful execution, you should have at least 51 records at this endpoint.

Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the GET Investments Transactions Current endpoint with the extracted investmentId with page-size equal to 1000 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Ensure that at least 25 records are back - Validate the Response_body
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 51 and not sending fromTransactionDate and toTransactionDate
  Expects a 200 response - Validate Response and ensure that at least 25 records have been returned - validates that the returned transactions are in D-0
  Call the GET Investments Transactions Current endpoint with the extracted investmentId and send page-size equal to 1001 - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 422 response  - Validate the Response_body
  Call the GET Investments Transactions Current endpoint  with page-size equal to 25 - Send query Params fromTransactionDate equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expect a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev hasn't been sent
  Call the GET Investments Transactions Current endpoint with the next link returned on the previous call  - Send query Params fromTransactionDate  equal D-6 and toTransactionDate equal to D+0, with current date set as UTC-3
  Expects a 200 response - Validate response and ensure that the number of returned transactions is equal to 25. Perform all required links validation, including, but not limited to, ensuring the next uri is different to the self uri, ensure the prev, next and self uris are different and are pointing to pages 1, 2 and 3 respectively
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste vai validar a paginação no endpoint de transações current de investments. Para uma execução bem-sucedida, você deve ter pelo menos 51 registros neste endpoint.

Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]

  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído com page-size igual a 1000 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Garanta que pelo menos 25 registros sejam retornados - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 51 sem enviar fromTransactionDate e toTransactionDate
  Espere uma resposta 200 - Valide a resposta e garanta que pelo menos 25 registros tenham sido retornados - valide que as transações retornadas estão em D-0
  Chame o endpoint GET Investments Transactions Current com o investmentId extraído e envie page-size igual a 1001 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 422 - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions Current com page-size igual a 25 - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que a prev não tenha sido enviada
  Chame o endpoint GET Investments Transactions Current com o next link retornado na chamada anterior - Envie os query params fromTransactionDate igual a D-6 e toTransactionDate igual a D+0, com a data atual definida como UTC-3
  Espere uma resposta 200 - Valide a resposta e garanta que o número de transações retornadas seja igual a 25. Faça todas as validações de links exigidas, incluindo, mas não se limitando a, garantir que a next uri seja diferente da self uri, garantir que as uris prev, next e self sejam diferentes e apontem para as páginas 1, 2 e 3 respectivamente
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_resources_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Make sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Call the POST Consents endpoint with the Variable Incomes API Permission Group
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Resources API
  Expect a 200 success - Extract all of the AVAILABLE resources that have been returned with the tested investment API type - VARIABLE_INCOME - Validate Response Body
  Call the GET Investments List Endpoint
  Expect a 200 - Validate Response - Make sure that all the resources that were set as AVAILABLE on the Resources API are returned on the Investments List Endpoint
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Chame o endpoint POST Consents com o grupo de permissões da API Variable Incomes
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame a GET Resources API
  Espere um êxito 200 - Extraia todos os recursos AVAILABLE que foram retornados com o tipo de API de investimento testado - VARIABLE_INCOME - Valide o corpo da resposta
  Chame o endpoint GET Investments List
  Espere 200 - Valide a resposta - Garanta que todos os recursos definidos como AVAILABLE na Resources API sejam retornados no Investments List Endpoint
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_transactiondate_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

This test will confirm that the institution has correctly implemented the queryParameters fromTransactionDate and toTransactionDate for the Variable Incomes API

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_BODY
  Call the GET Investments Transactions Endpoint with the Extracted investmentId - Don't send any query parameters
  Expect a 200 - Make sure if any transactions are returned, that they are from the current date.
  Call the GET Investments Transactions Endpoint - Send query Params fromTransactionDate=D-360 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-180 and toTransactionDate=D+0
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above
  Call GET Investments Transactions API - Send query Params fromTransactionDate=D-360 and toTransactionDate=D-180
  Expect a 200 - Make sure at least one transaction is returned, get the transactionDate of one transaction, make sure this transaction is within the range above - Extract the date from one of the transactions returned on that API Call
  Call GET Investments Transactions API, send query parameters fromTransactionDate and toTransactionDate to be the transactionDate extracted on the step above
  Expect 200, make sure that the returned transactions is from exactly the date returned above and that no transactions from other dates were returned
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

Este teste confirmará que a instituição implementou corretamente os queryParameters fromTransactionDate e toTransactionDate para a API Variable Incomes

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame o endpoint GET Investments Transactions com o investmentId extraído - Não envie nenhum query parameter
  Espere 200 - Garanta que, se alguma transação for retornada, ela seja da data atual.
  Chame o endpoint GET Investments Transactions - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-180 e toTransactionDate=D+0
  Espere 200 - Garanta que pelo menos uma transação seja retornada, pegue o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-360 e toTransactionDate=D-180
  Espere um 200 - Garanta que pelo menos uma transação seja retornada, obtenha o transactionDate de uma transação, garanta que essa transação esteja dentro do intervalo acima - Extraia a data de uma das transações retornadas naquela chamada da API
  Chame a GET Investments Transactions API, envie os query parameters fromTransactionDate e toTransactionDate como o transactionDate extraído no passo acima
  Espere 200, garanta que as transações retornadas sejam exatamente da data retornada acima e que nenhuma transação de outras datas seja retornada
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_wrong-permissions_test-module_v1-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Test will confirm that a Consent without the investments permissions cannot grant access to the user investments - This test will start with requiring two Consent Sharing requests to be approved.

(1) - Happy path to obtain an investmentId

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Validate Response and confirm status is on AWAITING_AUTHORISATION
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expects a 200 response - Validate the Response_body - Extract one of the shared investment products
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  (2) - Unhappy, making sure access is not granted without proper permission group
  Call the POST Consents with either the customer business or the customer personal permissions group, depending on whether the brazilCnpj has or not been provided
  Expects a success 201 - Validate response
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Investments List Endpoint
  Expects a 403 response
  Call the GET Investments Identification endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Balance endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions endpoint with the extracted investmentId
  Expects a 403 response
  Call the GET Investments Transactions-Current endpoint with the extracted investmentId
  Expects a 403 response
  Call the DELETE Consents endpoint
  Expect a 204 without a body

**Summary (PT):**

O teste vai confirmar que um consentimento sem as permissões de investments não pode conceder acesso aos investments do usuário - Este teste começa exigindo que duas requisições de consentimento Sharing sejam aprovadas.

(1) - Caminho feliz para obter um investmentId

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Valide a resposta e confirme que o status está como AWAITING_AUTHORISATION
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Valide o corpo da resposta - Extraia um dos produtos de investimento compartilhados
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  (2) - Caminho infeliz, garantindo que o acesso não seja concedido sem o permission group apropriado
  Chame o endpoint POST Consents com o permission group customer business ou customer personal, dependendo de o brazilCnpj ter sido fornecido ou não
  Espere sucesso 201 - Valide a resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Investments List
  Espere uma resposta 403
  Chame o endpoint GET Investments Identification com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Balance com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions com o investmentId extraído
  Espere uma resposta 403
  Chame o endpoint GET Investments Transactions-Current com o investmentId extraído
  Espere uma resposta 403
  Chame os endpoints Delete Consents
  Espere 204 sem corpo

### variable-incomes_api_x-fapi_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Conformance Suite

**Test Plan:** variable-incomes_test-plan_V1-3-0

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Investments Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Investments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Investments Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract investmentId
  Call the GET Investments/{investmentId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Investments/{investmentId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET balances Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET transaction current Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Investments grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Investments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o investmentId
  Chame o endpoint GET Investments/{investmentId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Investments/{investmentId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET balances com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET transaction current com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

### variable-incomes_api_transactions-current-timezone_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Timezone - Conformance Suite

**Test Plan:** variable-incomes-timezone_test_plan_V1-3-0

**Summary (EN):**

Test the transaction current endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions-Current API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-6 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-6 and D
  Call GET Investments Transactions-Current API -  Send query Params fromTransactionDate=D-7 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction current enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions-Current API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-6 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-6 e D
  Chame a GET Investments Transactions-Current API - Envie os query Params fromTransactionDate=D-7 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste

### variable-incomes_api_transactions-timezone_test-module_v1-3-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 4b - Customer Data

**Plan Display Name:** Variable Incomes API - v1.3.0 - Timezone - Conformance Suite

**Test Plan:** variable-incomes-timezone_test_plan_V1-3-0

**Summary (EN):**

Test the transaction  endpoint by sending different parameters to the endpoint and ensuring that they are correctly returned.

To ensure that the server can process the date, which is set as UTC-3, this test must be executed between 9pm UTC-3 and 11:59pm UTC-3

  Call the POST Consents endpoint with the Investments API Permission Group - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Expect a 201 - Make sure status is on AWAITING_AUTHORISATION - Validate Response Body
  Set on the authorization request the scope of the API under test (variable-incomes)
  Redirect the user to authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and confirm that the Consent is set to AUTHORISED
  Call the POST Token Endpoint - obtain a Token with the Authorization_code grant
  Call the GET Investments List Endpoint
  Expect a 200 Response - Extract one investmentId - Validate the Response_body
  Call GET Investments Transactions API without any query parameters
  Expect a 200 Response - Validate all fields of the API - Make sure if transactions are found that they are all from the current date - Test can also expect an empty list
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-365 and toTransactionDate=D+0, with D being defined as UTC-3
  Expect a 200 Response - Validate all fields of the API - Make sure that at least one transaction is returned and that its transaction date is set between D-365 and D
  Call GET Investments Transactions API -  Send query Params fromTransactionDate=D-370 and toTransactionDate=D+0
  Expect 422 Unprocessable Entity
  Call the DELETE Consents endpoint
  Expect a 204 without a body
  Validate if the current time is set between 9pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary

**Summary (PT):**

Teste o endpoint transaction enviando diferentes parâmetros ao endpoint e garantindo que eles sejam retornados corretamente.

Para garantir que o servidor consiga processar a data, que é definida como UTC-3, este teste deve ser executado entre 21h UTC-3 e 23h59 UTC-3

  Chame o endpoint POST Consents com o grupo de permissões da Investments API - [BANK_FIXED_INCOMES_READ, CREDIT_FIXED_INCOMES_READ, FUNDS_READ, VARIABLE_INCOMES_READ, TREASURE_TITLES_READ, RESOURCES_READ]
  Espere 201 - Garanta que o status esteja como AWAITING_AUTHORISATION - Valide o corpo da resposta
  Defina na requisição de autorização o escopo da API testada (variable-incomes)
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e confirme que o consentimento está como AUTHORISED
  Chame o endpoint POST Token - obtenha um Token com o grant Authorization_code
  Chame o endpoint GET Investments List
  Espere uma resposta 200 - Extraia um investmentId - Valide o corpo da resposta
  Chame a GET Investments Transactions API sem nenhum query parameter
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que, se transações forem encontradas, elas sejam todas da data atual - O teste também pode esperar uma lista vazia
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-365 e toTransactionDate=D+0, com D definido como UTC-3
  Espere uma resposta 200 - Valide todos os campos da API - Garanta que pelo menos uma transação seja retornada e que sua data de transação esteja entre D-365 e D
  Chame a GET Investments Transactions API - Envie os query Params fromTransactionDate=D-370 e toTransactionDate=D+0
  Espere 422 Unprocessable Entity
  Chame os endpoints Delete Consents
  Espere 204 sem corpo
  Valide se o horário atual está entre 21h UTC-3 e 23h59 UTC-3 - Retorne falha caso contrário, conforme definido no resumo do teste
