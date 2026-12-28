# CS-Phase-2-and-4B-Customer-Data

Fonte: `wiki/uploads/5f2e994f73ef14212cd74d62a3ac3adc/CS-Phase-2-and-4B-Customer-Data.xlsx`

## Catalog

| Phase 2 - Customer Data - API Version 2 \| Phase 2 - Customer Data - API Version 3 \| Phase 4b - Customer Data |  |  |  |  |  |  |

### accounts_api_alphanumeric_cnpj_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** accounts-alphanumeric-cnpj_test-plan_v2-5-1

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: At least one identified counterparty in payment transactions must have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all account permissions
  Call GET /accounts
  Expect status 200
  Validate response
  Save the listed accountId values
  Call GET /accounts/{accountId}/transactions with saved IDs
  Expect status 200
  Validate response: at least one accountId must return partieCnpjCpf with an alphanumeric CNPJ
  Call GET /accounts/{accountId}/transactions-current with saved IDs
  Expect status 200
  Validate response: at least one accountId must return partieCnpjCpf with an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: Pelo menos uma contraparte identificada nas transações de pagamento deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de contas
  Chame GET /accounts
  Espere status 200
  Valide a resposta
  Salve os valores de accountId listados
  Chame GET /accounts/{accountId}/transactions com os IDs salvos
  Espere status 200
  Valide a resposta — pelo menos um accountId deve retornar partieCnpjCpf com um CNPJ alfanumérico
  Chame GET /accounts/{accountId}/transactions-current com os IDs salvos
  Espere status 200
  Valide a resposta — pelo menos um accountId deve retornar partieCnpjCpf com um CNPJ alfanumérico
  Apague o client registrado

### accounts_api_operational-limits_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

This test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource can be sent on the field FirstAccountId (R_1) on the test configuration and on SecondAccountId (R_2), in case the company supports multiple accounts for the same user. If the server does not provide the SecondAccountId (R_2) the test will skip this part of the test

Make Sure that the fields "Client_id for Operational Limits Test" (client_id for OL), the CPF for Operational Limits (CPF for OL) and at least the FirstAccountId (R_1) have been provided

  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Accounts permission group - Expect Server to return a 201 - Save ConsentID (1)
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  With the authorized consent id (1), call the GET Accounts API with the saved Resource ID (R_1) 8 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Accounts Transactions API with the saved Resource ID (R_1) 8 Times, send query parameters fromBookingDate as D-6 and toBookingDate as Today - Expect a 200 response - Make Sure That at least 20 Transactions have been returned.
  With the authorized consent id (1), call the GET Accounts Balances API with the saved Resource ID (R_1) 420 Times  - Expect a 200 response. Every 100 calls the Access token is refreshed.
  With the authorized consent id (1), call the GET Accounts Limits API with the saved Resource ID (R_1) 420 Times  - Expect a 200 response. Every 100 calls the Access token is refreshed.
  With the authorized consent id (1), call the GET Accounts Transactions-Current API with the saved Resource ID (R_1) 239 Times  - Expect a 200 response. Every 100 calls the Access token is refreshed.
  With the authorized consent id (1), refresh Access Token using the Refresh Token
  With the authorized consent id (1), call the GET Accounts Transactions-Current API with the saved Resource ID (R_1) one more time, send query parameters fromBookingDate as D-6 and toBookingDate as Today, with page-size=25 - Expect a 200 response - Fetch the links.next URI
  Call the GET Accounts Transactions-Current API 1 more time, using the links.next returned and forcing the page-size to be equal to 25 - Expect a 200
  With the authorized consent id (1), call the GET Accounts API with the saved Resource ID (R_2) once - Expect a 200 response
  If the field SecondAccountId (R_2) has been returned, repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste exigirá que o usuário tenha definido pelo menos um recurso ACTIVE, cada um com pelo menos 26 Transações a serem retornadas no endpoint de transactions. O recurso testado pode ser enviado no campo FirstAccountId (R_1) na configuração do teste e no SecondAccountId (R_2), caso a empresa suporte múltiplas contas para o mesmo usuário. Se o servidor não fornecer o SecondAccountId (R_2), o teste irá pular esta parte do teste

Garanta que os campos "Client_id for Operational Limits Test" (client_id for OL), o CPF for Operational Limits (CPF for OL) e pelo menos o FirstAccountId (R_1) tenham sido fornecidos

  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id para OL e o CPF/CNPJ para OL informados na configuração e crie uma Solicitação de Consentimento enviando o grupo de permissões de Accounts - Espere que o Servidor retorne 201 - Salve o ConsentID (1)
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Com o consent id autorizado (1), chame a API GET Accounts com o Resource ID salvo (R_1) 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Accounts Transactions com o Resource ID salvo (R_1) 8 vezes, envie os parâmetros de consulta fromBookingDate como D-6 e toBookingDate como Hoje - Espere uma resposta 200 - Garanta que pelo menos 20 Transactions tenham sido retornadas.
  Com o consent id autorizado (1), chame a API GET Accounts Balances com o Resource ID salvo (R_1) 420 vezes - Espere uma resposta 200. A cada 100 chamadas o Access token é renovado.
  Com o consent id autorizado (1), chame a API GET Accounts Limits com o Resource ID salvo (R_1) 420 vezes - Espere uma resposta 200. A cada 100 chamadas o Access token é renovado.
  Com o consent id autorizado (1), chame a API GET Accounts Transactions-Current com o Resource ID salvo (R_1) 239 vezes - Espere uma resposta 200. A cada 100 chamadas o Access token é renovado.
  Com o consent id autorizado (1), renove o Access Token usando o Refresh Token
  Com o consent id autorizado (1), chame a API GET Accounts Transactions-Current com o Resource ID salvo (R_1) mais uma vez, envie os parâmetros de consulta fromBookingDate como D-6 e toBookingDate como Hoje, com page-size=25 - Espere uma resposta 200 - Obtenha a URI links.next
  Chame a API GET Accounts Transactions-Current mais 1 vez, usando o links.next retornado e forçando o page-size a ser igual a 25 - Espere 200
  Com o consent id autorizado (1), chame a API GET Accounts com o Resource ID salvo (R_2) uma vez - Espere uma resposta 200
  Se o campo SecondAccountId (R_2) tiver sido retornado, repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### accounts_api_reserved_balances_operations_limits_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validates operational limits for reserved balances

This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

This test requires the user to have at least one Account with hasReservedBalance. If the field is set to True but no such account is found, the test fails.

  Validates that the Authorisation Server exposes a reserved-balances endpoint - if it does not, the test fails (the field contradicts the registration)
  Call the POST Consents endpoint with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Calls the GET /accounts endpoint
  Expect 200 - Validate the response and retrieve all accountIds
  Calls the GET /accounts/{accountId}/balances endpoint for each accountId until one is found with hasReservedBalance
  Calls the GET /accounts/{accountId}/reserved-balances endpoint 420 times
  Expects a 200 response in all requests - validates the response

**Summary (PT):**

Valide os limites operacionais para saldos reservados

Este módulo só é executado quando 'Accounts - Offers Reserved Balances' está definido como True na configuração do teste; quando definido como False, ele é pulado.

Este teste requer que o usuário tenha pelo menos uma Account com hasReservedBalance. Se o campo estiver definido como True mas nenhuma conta desse tipo for encontrada, o teste falha.

  Valide que o Authorisation Server expõe um endpoint reserved-balances - se não expõe, o teste falha (o campo contradiz o registro)
  Chame o endpoint POST Consents com o grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET /accounts
  Espere 200 - Valide a resposta e recupere todos os accountIds
  Chame o endpoint GET /accounts/{accountId}/balances para cada accountId até encontrar uma com hasReservedBalance
  Chame o endpoint GET /accounts/{accountId}/reserved-balances 420 vezes
  Espere uma resposta 200 em todas as requisições - valida a resposta

### accounts_api_wrong-permissions_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

  Creates a Consent with the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_TRANSACTIONS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 200 response
  Calls GET Accounts API V2-5-1 specifying an account ID
  Expects a 200 response
  Calls GET Accounts Balances API V2-5-1 specifying an account ID
  Expects a 200 response
  Calls GET Accounts Limits API V2-5-1 specifying an account ID
  Expects a 200 response
  Calls GET Accounts Transactions API V2-5-1 specifying an account ID
  Expects a 200 response
  Creates a Consent with the customer business and personal permissions group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 403 response
  Calls GET Accounts API V2-5-1 specifying an account ID
  Expects a 403 response
  Calls GET Accounts Balances API V2-5-1 specifying an account ID
  Expects a 403 response
  Calls GET Accounts Limits API V2-5-1 specifying an account ID
  Expects a 403 response
  Calls GET Accounts Transactions API V2-5-1 specifying an account ID
  Expects a 403 response

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

  Crie um Consentimento com o grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_TRANSACTIONS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 200
  Chame GET Accounts API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Chame GET Accounts Balances API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Chame GET Accounts Limits API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Chame GET Accounts Transactions API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Crie um Consentimento com o grupo de permissões de cliente business e personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 403
  Chame GET Accounts API V2-5-1 especificando um account ID
  Espere uma resposta 403
  Chame GET Accounts Balances API V2-5-1 especificando um account ID
  Espere uma resposta 403
  Chame GET Accounts Limits API V2-5-1 especificando um account ID
  Espere uma resposta 403
  Chame GET Accounts Transactions API V2-5-1 especificando um account ID
  Espere uma resposta 403

### accounts_api_permissions-restriction_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Ensures permissions allow you to call only the correct resources - When completed, please upload a screenshot of the permissions being requested by the bank

  Creates a Consent with the incomplete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 200 response
  Calls GET Accounts API V2-5-1 specifying an account ID
  Expects a 200 response
  Calls GET Accounts Transactions API V2-5-1 specifying an account ID
  Expects a 200 response
  Calls GET Accounts Balances API V2-5-1 specifying an account ID
  Expects a 403 response
  Calls GET Accounts Limits API V2-5-1 specifying an account ID
  Expects a 403 response

**Summary (PT):**

Garanta que as permissões permitam chamar apenas os recursos corretos - Ao concluir, faça o upload de uma captura de tela das permissões sendo solicitadas pelo banco

  Crie um Consentimento com o conjunto incompleto do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 200
  Chame GET Accounts API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Chame GET Accounts Transactions API V2-5-1 especificando um account ID
  Espere uma resposta 200
  Chame GET Accounts Balances API V2-5-1 especificando um account ID
  Espere uma resposta 403
  Chame GET Accounts Limits API V2-5-1 especificando um account ID
  Espere uma resposta 403

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### accounts_api_max-page-size_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Test result set paging: Banks should configure a test accounts list that contains their maximum page-size + 1 item (maximum page-size must be between 25 and 1000). For example, if the bank supports a maximum page-size of 50, then they must set up a test resource with at least 51 items. The initial request should receive a response with 50 items. Requesting the 'next' link, found in the metadata, should receive a response with at least 1 item.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 200 response
  Calls GET Accounts API V2-5-1 with page size=1000
  Expects a 200 response and expect that the links and meta attributes display the next page
  Validates that the number of records returned is equal to page-size from "self" link
  Fetch the "next" link
  Expects a 200 response
  Validates that there is at least one record

**Summary (PT):**

Teste a paginação do conjunto de resultados: os bancos devem configurar uma lista de contas de teste que contenha seu page-size máximo + 1 item (o page-size máximo deve estar entre 25 e 1000). Por exemplo, se o banco suporta um page-size máximo de 50, então deve configurar um recurso de teste com pelo menos 51 itens. A requisição inicial deve receber uma resposta com 50 itens. Ao solicitar o link 'next', encontrado nos metadados, deve receber uma resposta com pelo menos 1 item.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 200
  Chame GET Accounts API V2-5-1 com page size=1000
  Espere uma resposta 200 e espere que os atributos links e meta exibam a próxima página
  Valide que o número de registros retornados é igual ao page-size do link "self"
  Busque o link "next"
  Espere uma resposta 200
  Valide que há pelo menos um registro

### accounts_api_current-transactions_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Test that the server has correctly implemented the current transactions resource V2-5-1

  Creates a consent with only Accounts permissions
  Expect 201 code and successful redirect
  Using the consent created, call the Accounts API V2-5-1
  Call the GET Accounts API V2-5-1
  Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Fetch the first returned account ids to be used on the transactions API Call
  Call the GET Current Accounts Transactions API V2-5-1
  Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Make sure that any transaction returned has today's date on it - Test can also expect an empty list
  Call the GET Current Accounts Transactions V2 API, send the query parameters fromBookingDate and toBookingDate using a maximum period of 7 days in the past.
  Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Make sure if transactions are found that none of them are more than 1 week older and that they are ordered from newest to oldest
  Call the GET transactions current v2 API, sending the query parameters fromBookingDate (D+50) and toBookingDate (D+150).
  Expect 200. Validate all API fields and ensure that the returned transactions are within the query time interval and ordered from newest to oldest.
  Call the GET Current Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using a period that exceeds the expected valid period
  Expect 422 Unprocessable Entity

**Summary (PT):**

Teste que o servidor implementou corretamente o resource current transactions V2-5-1

  Crie um consentimento apenas com permissões de Accounts
  Espere - código 201 e redirecionamento bem-sucedido
  Usando o consentimento criado, chame a Accounts API V2-5-1
  Chame a GET Accounts API V2-5-1
  Espere OK 200 - Valide todos os campos da API e valide a presença do header x-v com a versão 2.5.1 - Busque os primeiros account ids retornados para serem usados na chamada da transactions API
  Chame a GET Current Accounts Transactions API V2-5-1
  Espere OK 200 - Valide todos os campos da API e valide a presença do header x-v com a versão 2.5.1 - Garanta que qualquer transação retornada tenha a data de hoje - O teste também pode esperar uma lista vazia
  Chame a GET Current Accounts Transactions V2 API, envie os parâmetros de consulta fromBookingDate e toBookingDate usando um período máximo de 7 dias no passado.
  Espere OK 200 - Valide todos os campos da API e valide a presença do header x-v com a versão 2.5.1 - Se transações forem encontradas, garanta que nenhuma delas tenha mais de 1 semana e que estejam ordenadas da mais nova para a mais antiga
  Chame a GET transactions current v2 API, enviando os parâmetros de consulta fromBookingDate (D+50) e toBookingDate (D+150).
  Espere 200. Valide todos os campos da API e garanta que as transações retornadas estejam dentro do intervalo de tempo da consulta e ordenadas da mais recente para a mais antiga.
  Chame a GET Current Accounts Transactions API V2-5-1, envie os query parameters fromBookingDate e toBookingDate usando um período que exceda o período válido esperado
  Espere 422 Unprocessable Entity

### accounts_api_bookingdate_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Testing that the server is respecting the BookingDate filter rules

  Creates a consent with only ACCOUNTS permissions
  201 code and successful redirect
  Using the consent created, call the Accounts API V2-5-1
  Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using 6 months before current date (From D to D-180)
  Expect success, fetch a transaction, get the transactionDateTime, make sure this transaction is within the range above
  Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using 6 months older than current date (From D-180 to D-360)
  Expect success, fetch a transaction, get the transactionDateTime, make sure this transaction is within the range above - Save the date from one of the transactions returned on that API Call - Save its date
  Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate to be the transactionDateTime saved on the step above
  Expect success, make sure that the returned transactions are from exactly the date returned above

**Summary (PT):**

Testando se o servidor está respeitando as regras de filtro de BookingDate

  Crie um consentimento apenas com permissões de ACCOUNTS
  código 201 e redirecionamento bem-sucedido
  Usando o consentimento criado, chame a Accounts API V2-5-1
  Chame GET Accounts Transactions API V2-5-1, envie os query parameters fromBookingDate e toBookingDate usando 6 meses antes da data atual (De D a D-180)
  Espere sucesso, obtenha uma transaction, obtenha o transactionDateTime, garanta que essa transaction esteja dentro do intervalo acima
  Chame GET Accounts Transactions API V2-5-1, envie os query parameters fromBookingDate e toBookingDate usando 6 meses mais antigos que a data atual (De D-180 a D-360)
  Espere sucesso, obtenha uma transaction, obtenha o transactionDateTime, garanta que essa transaction esteja dentro do intervalo acima - Salve a data de uma das transactions retornadas naquela chamada de API - Salve a sua data
  Chame GET Accounts Transactions API V2-5-1, envie os query parameters fromBookingDate e toBookingDate como o transactionDateTime salvo no passo acima
  Espere sucesso, garanta que as transactions retornadas sejam exatamente da data retornada acima

### accounts_api_reserved_balances_permissions_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validate when there is no permission to access the reserved balance

This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

This test requires the Authorisation Server to have the /reserved-balances endpoint registered. If the field is set to True but no /reserved-balances endpoint is found, the test fails (the field contradicts the registration).

  Create a Consent with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Expect a 201 success
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Accounts V2 API
  Expect a 200 response - retrieve an accountId
  Call the GET Accounts Balances V2 API specifying the stored account ID
  Expect a 403 response
  Call the GET Accounts Reserved Balances API specifying the stored account ID
  Expect a 403 response

**Summary (PT):**

Valide quando não há permissão para acessar o saldo reservado

Este módulo só é executado quando 'Accounts - Offers Reserved Balances' está definido como True na configuração do teste; quando definido como False, ele é pulado.

Este teste requer que o Authorisation Server tenha o endpoint /reserved-balances registrado. Se o campo estiver definido como True mas nenhum endpoint /reserved-balances for encontrado, o teste falha (o campo contradiz o registro).

  Crie um consentimento com o grupo de permissões de account ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Espere um sucesso 201
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame a GET Accounts V2 API
  Espere uma resposta 200 - recupere um accountId
  Chame a GET Accounts Balances V2 API especificando o account ID armazenado
  Espere uma resposta 403
  Chame a GET Accounts Reserved Balances API especificando o account ID armazenado
  Espere uma resposta 403

### accounts_api_reserved_balances_false_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Ensure that a Reserved Balances request for an account with no reserved balance returns an empty list.

This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

This test requires the user to have at least one Account with 'hasReservedBalance' set to 'FALSE'. If the field is set to True but no account of that kind is found, the test fails.

  Validates that the Authorisation Server exposes a reserved-balances endpoint - if it does not, the test fails (the field contradicts the registration)
  Call the POST Consents endpoint with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Expect 201 - Validate the response and ensure the status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Calls the GET /accounts endpoint
  Expect 200 - Validate the response and retrieve all accountIds
  Calls the GET accounts balances endpoint for each accountId until one is found with hasReservedBalance field set to 'FALSE'
  Calls the GET accounts reserved-balances endpoint for that accountId
  Expects a 200 response with an empty list and meta.totalRecords equal to 0

**Summary (PT):**

Garanta que uma requisição de Reserved Balances para uma conta sem saldo reservado retorne uma lista vazia.

Este módulo só é executado quando 'Accounts - Offers Reserved Balances' está definido como True na configuração do teste; quando definido como False, ele é pulado.

Este teste requer que o usuário tenha pelo menos uma Account com 'hasReservedBalance' igual a 'FALSE'. Se o campo estiver como True mas nenhuma conta desse tipo for encontrada, o teste falha.

  Valide que o Authorisation Server expõe um endpoint reserved-balances - se não expõe, o teste falha (o campo contradiz o registro)
  Chame o endpoint POST Consents com o grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET /accounts
  Espere 200 - Valide a resposta e recupere todos os accountIds
  Chame o endpoint GET accounts balances para cada accountId até encontrar um com o campo hasReservedBalance igual a 'FALSE'
  Chame o endpoint GET accounts reserved-balances para aquele accountId
  Espere uma resposta 200 com uma lista vazia e meta.totalRecords igual a 0

### accounts_api_reserved_balances_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Ensure that a Reserved Balances request can be successfully executed.

This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

This test requires the user to have at least one Account with 'hasReservedBalance' set to 'TRUE'. If the field is set to True but no account of that kind is found, the test fails.

  Validates that the Authorisation Server exposes a reserved-balances endpoint - if it does not, the test fails (the field contradicts the registration)
  Call the POST Consents endpoint with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Expect 201 - Validate the response and ensure the status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Calls the GET /accounts endpoint
  Expect 200 - Validate the response and retrieve all accountIds
  Calls the GET accounts balances endpoint for each accountId until one is found with hasReservedBalance set to 'TRUE'
  Calls the GET accounts reserved-balances endpoint for that accountId
  Expects a 200 response with a non-empty list and meta.totalRecords greater than 0

**Summary (PT):**

Garanta que uma requisição de Reserved Balances possa ser executada com sucesso.

Este módulo só é executado quando 'Accounts - Offers Reserved Balances' está definido como True na configuração do teste; quando definido como False, ele é pulado.

Este teste requer que o usuário tenha pelo menos uma Account com 'hasReservedBalance' definido como 'TRUE'. Se o campo estiver definido como True mas nenhuma conta desse tipo for encontrada, o teste falha.

  Valide que o Authorisation Server expõe um endpoint reserved-balances - se não expõe, o teste falha (o campo contradiz o registro)
  Chame o endpoint POST Consents com o grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET /accounts
  Espere 200 - Valide a resposta e recupere todos os accountIds
  Chame o endpoint GET /accounts/{accountId}/balances para cada accountId até encontrar uma com hasReservedBalance definido como 'TRUE'
  Chame o endpoint GET /accounts/{accountId}/reserved-balances
  Espere uma resposta 200 com uma lista não vazia e meta.totalRecords maior que 0

### accounts_api_reserved_balances_not_found_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validates the 404 response when the institution does not offer reserved balances.

This module runs only when 'Accounts - Offers Reserved Balances' is set to False in the test configuration; when set to True it is skipped.

  If the Authorisation Server exposes a reserved-balances endpoint, the test fails immediately at discovery (the field contradicts the registration)
  Otherwise, create a Consent with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET /accounts endpoint, expect 200 and retrieve all accountIds
  Call GET /accounts/{accountId}/reserved-balances for each accountId and expect a 404 Not Found on each

**Summary (PT):**

Valide a resposta 404 quando a instituição não oferece reserved balances.

Este módulo só é executado quando 'Accounts - Offers Reserved Balances' está definido como False na configuração do teste; quando definido como True, ele é pulado.

  Se o Authorisation Server expõe um endpoint reserved-balances, o teste falha imediatamente no discovery (o campo contradiz o registro)
  Caso contrário, crie um consentimento com o grupo de permissões de account ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET /accounts, espere 200 e recupere todos os accountIds
  Chame GET /accounts/{accountId}/reserved-balances para cada accountId e espere um 404 Not Found em cada

### accounts_api_page-size_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validate paging rules on the account API V2-5-1

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 200 response
  Calls GET Accounts API V2-5-1 with page size=1000
  Expects a 200 response - Validates that the answer is compliant with the paging rules set

**Summary (PT):**

Valide as regras de paginação na account API V2-5-1

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 200
  Chame GET Accounts API V2-5-1 com page size=1000
  Espere uma resposta 200 - Valide que a resposta está em conformidade com as regras de paginação definidas

### accounts_api_big-page-size_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validate the structure of all account API resources V2-5-1

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Accounts API V2-5-1
  Expects a 200 response
  Calls GET Accounts API V2-5-1 with page size=1001
  Expects a 422 response

**Summary (PT):**

Valide a estrutura de todos os resources da account API V2-5-1

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame GET Accounts API V2-5-1
  Espere uma resposta 200
  Chame GET Accounts API V2-5-1 com page size=1001
  Espere uma resposta 422

### accounts_api_core_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Validate the structure of all account API resources V2

  Creates Consent with only the required Permissions to access the Accounts API resources
  Validates all fields sent on the Consents API
  Calls all resources of the Accounts API V2
  Validates all fields of the Accounts API resources - validates the presence of the x-v header with version 2.5.1

**Summary (PT):**

Valide a estrutura de todos os resources da API account V2

  Crie Consent apenas com as Permissions necessárias para acessar os recursos da Accounts API
  Valide todos os campos enviados na Consents API
  Chame todos os recursos da Accounts API V2
  Valide todos os campos dos resources da Accounts API - valide a presença do header x-v com a versão 2.5.1

### accounts_api_ux_test-module_v2-5-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Accounts API - v2.5.1 - Conformance Suite

**Test Plan:** accounts_test-plan_v2-5-1

**Summary (EN):**

Verifies the screens implemented by the financial institution - Please upload screenshots of the login screen, MFA screen and consent screen when finished

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_TRANSACTIONS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Requests the user to upload a series of pictures regarding the customer authorization flow

**Summary (PT):**

Verifique as telas implementadas pela instituição financeira - Faça o upload das capturas de tela da tela de login, da tela de MFA e da tela de consentimento ao finalizar

  Crie um Consentimento com o conjunto completo do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_TRANSACTIONS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Solicite ao usuário o upload de uma série de imagens referentes ao fluxo de autorização do cliente

### credit-cards_api_operational-limits_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Credit Cards API are considered correctly and, if present, that the pagination-key parameter is correctly serving its function

This test will require the user to have set at least one ACTIVE resource each with at least 26 Transactions to be returned on the transactions endpoint. The tested resource can be sent on the field FirstCreditCardAccountId (R_1) on the test configuration and on SecondCreditCardAccountId (R_2), in case the company supports multiple accounts for the same user. If the server does not provide the SecondCreditCardAccountId (R_2) the test will skip this part of the test. This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Credit Cards API are considered correctly and, if present, that the pagination-key parameter is correctly serving its function

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL), the CPF for Operational Limits (CPF for OL) and at least the FirstCreditCardAccountId (R_1) have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Cards permission group - Expect Server to return a 201 - Save ConsentID (1)
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  With the authorized consent id (1), call the GET Credit Cards API with the saved Resource ID (R_1) 8 Times  - Expect a 200 response
  With the authorized consent id (1), call the GET Credit Cards Transactions API with the saved Resource ID (R_1) 8 Times, send query parameters fromBookingDate as D-6 and toBookingDate as Today - Expect a 200 response - On the first API Call Make Sure That at least 20 Transactions have been returned
  With the authorized consent id (1), call the GET Credit Cards Bills API with the saved Resource ID (R_1) 30 Times  - Expect a 200 response
  With the authorized consent id (1), call the GET Credit Cards Limits API with the saved Resource ID (R_1) 240 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Credit Cards Transactions-Current API with the saved Resource ID (R_1) 240 Times  - Expect a 200 response
  With the authorized consent id (1), call the GET Credit Cards Transactions-Current API with the saved Resource ID (R_1) Once, send query parameters fromBookingDate as D-6 and toBookingDate as Today, with page-size=25 - Expect a 200 response - ensure a next link is present and extract it
  Call the GET Credit Cards Transactions-Current API 1 more time, using the links.next returned and forcing the page-size to be equal to 25 - Expect a 200
  With the authorized consent id (1), call the GET Credit Cards API with the saved Resource ID (R_2) once - Expect a 200 response
  If the field SecondCreditCardAccountId (R_2) has been returned, repeat  the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste garantirá que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais para a API de Credit Cards sejam considerados corretamente e, se presente, que o parâmetro pagination-key esteja cumprindo sua função corretamente

Este teste exigirá que o usuário tenha definido pelo menos um recurso ACTIVE, cada um com pelo menos 26 Transações a serem retornadas no endpoint de transactions. O recurso testado pode ser enviado no campo FirstCreditCardAccountId (R_1) na configuração do teste e no SecondCreditCardAccountId (R_2), caso a empresa suporte múltiplas contas para o mesmo usuário. Se o servidor não fornecer o SecondCreditCardAccountId (R_2), o teste irá pular esta parte do teste. Este teste garantirá que o servidor não está bloqueando o acesso às APIs desde que os limites operacionais para a Credit Cards API sejam considerados corretamente e, se presente, que o parâmetro pagination-key esteja cumprindo corretamente a sua função

  Garanta que os campos "Client_id for Operational Limits Test" (client_id para OL), o CPF for Operational Limits (CPF para OL) e pelo menos o FirstCreditCardAccountId (R_1) tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id para OL e o CPF/CNPJ para OL informados na configuração e crie uma Solicitação de Consentimento enviando o grupo de permissões de Credit Cards - Espere que o Servidor retorne 201 - Salve o ConsentID (1)
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Com o consent id autorizado (1), chame a API GET Credit Cards com o Resource ID salvo (R_1) 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Credit Cards Transactions com o Resource ID salvo (R_1) 8 vezes, envie os parâmetros de consulta fromBookingDate como D-6 e toBookingDate como Hoje - Espere uma resposta 200 - Na primeira chamada de API garanta que pelo menos 20 Transactions tenham sido retornadas
  Com o consent id autorizado (1), chame a API GET Credit Cards Bills com o Resource ID salvo (R_1) 30 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Credit Cards Limits com o Resource ID salvo (R_1) 240 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Credit Cards Transactions-Current com o Resource ID salvo (R_1) 240 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Credit Cards Transactions-Current com o Resource ID salvo (R_1) uma vez, envie os parâmetros de consulta fromBookingDate como D-6 e toBookingDate como Hoje, com page-size=25 - Espere uma resposta 200 - garanta que um link next esteja presente e extraia-o
  Chame a API GET Credit Cards Transactions-Current mais 1 vez, usando o links.next retornado e forçando o page-size a ser igual a 25 - Espere 200
  Com o consent id autorizado (1), chame a API GET Credit Cards com o Resource ID salvo (R_2) uma vez - Espere uma resposta 200
  Se o campo SecondCreditCardAccountId (R_2) tiver sido retornado, repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### credit-cards_api_wrong-permissions_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

  Create a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API V2
  Expects a 200 response
  Calls GET Credit Cards Transactions API V2 with AccountID specified
  Expects a 200 response
  Calls GET Credit Cards Accounts Limits API V2 with AccountID specified
  Expects a 200 response
  Calls GET Credit Cards Accounts Transactions API V2 with AccountID specified
  Expects a 200 response
  Calls GET Credit Cards Accounts Bills API V2 with AccountID specified
  Expects a 200 response
  Calls GET Credit Cards Accounts Bills Transactions API V2 with AccountID specified
  Expects a 200 response
  Creates a Consent with customer business and customer personal API resources ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API
  Expects a 403 response
  Calls GET Credit Cards Accounts API with AccountID V2 specified
  Expects a 403 response
  Calls GET Credit Cards Accounts Limits API with AccountID V2 specified
  Expects a 403 response
  Calls GET Credit Cards Accounts Transactions API with AccountID V2 specified
  Expects a 403 response
  Calls GET Credit Cards Accounts Bills API with AccountID V2 specified
  Expects a 403 response
  Calls GET Credit Cards Accounts Bills Transactions API with AccountID V2 specified
  Expects a 403 response

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

  Crie um Consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a GET Credit Cards Accounts API V2
  Espere uma resposta 200
  Chame a API GET Credit Cards Transactions V2 com o AccountID especificado
  Espere uma resposta 200
  Chame a API GET Credit Cards Accounts Limits V2 com o AccountID especificado
  Espere uma resposta 200
  Chame a API GET Credit Cards Accounts Transactions V2 com o AccountID especificado
  Espere uma resposta 200
  Chame a API GET Credit Cards Accounts Bills V2 com o AccountID especificado
  Espere uma resposta 200
  Chame a API GET Credit Cards Accounts Bills Transactions V2 com o AccountID especificado
  Espere uma resposta 200
  Crie um Consentimento com os recursos das APIs de cliente business e cliente personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a API GET Credit Cards Accounts
  Espere uma resposta 403
  Chame a API GET Credit Cards Accounts com o AccountID V2 especificado
  Espere uma resposta 403
  Chame a API GET Credit Cards Accounts Limits com o AccountID V2 especificado
  Espere uma resposta 403
  Chame a API GET Credit Cards Accounts Transactions com o AccountID V2 especificado
  Espere uma resposta 403
  Chame a API GET Credit Cards Accounts Bills com o AccountID V2 especificado
  Espere uma resposta 403
  Chame a API GET Credit Cards Accounts Bills Transactions com o AccountID V2 especificado
  Espere uma resposta 403

### credit-cards_api_instalment_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Ensures the billForecastDate field is correctly populated for installment credit card transactions

Payload Restriction: This test will require a account containing transactions of paymentType "A_PRAZO"

  Create a Consent with permissions only for the Credit Cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Using the authorized Consent, call the Credit Cards APIs
  Calls GET Credit Cards Accounts API V2
  Expects a 200 response –Validate the response and retrieve all AccountIds
  Calls GET Credit Cards Accounts Transactions endpoint for each accountId until one is found that has transaction paymentType set to "A_PRAZO"
  Expects a 200 response – Ensure more than one correlated transaction is present (same transactionDateTime), billForecastDate field is present and corresponds to the next consecutive months for first installment transactions

**Summary (PT):**

Garanta que o campo billForecastDate seja corretamente preenchido para transações de cartão de crédito parceladas

Restrição de Payload: Este teste exigirá uma conta contendo transações de paymentType "A_PRAZO"

  Crie um consentimento com permissões apenas para o grupo de permissões de Credit Cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Usando o consentimento autorizado, chame as Credit Cards APIs
  Chame a GET Credit Cards Accounts API V2
  Espere uma resposta 200 – Valide a resposta e recupere todos os AccountIds
  Chame o endpoint GET Credit Cards Accounts Transactions para cada accountId até encontrar uma que tenha transação com paymentType definido como "A_PRAZO"
  Espere uma resposta 200 – Garanta que haja mais de uma transação correlacionada (mesmo transactionDateTime), que o campo billForecastDate esteja presente e corresponda aos próximos meses consecutivos para as primeiras transações de parcelas

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### credit-cards_api_max-page-size_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Test result set paging: Banks should configure a test credit card transactions list that contains their maximum page-size + 1 item (maximum page-size must be between 25 and 1000). For example, if the bank supports a maximum page-size of 50, then they must set up a test resource with at least 51 items. The initial request should receive a response with 50 items. Requesting the 'next' link, found in the metadata, should receive a response with at least 1 item

  Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET accounts endpoint
  Expects a 200 response and extracts an accountId
  Calls GET account transaction endpoint for the extracted accountId with page size=1000 from D-360 to D-0
  Expects a 200 response and expect that the links and meta attributes display the next page
  Validates that the number of records returned is equal to page-size from "self" link
  Fetch the "next" link
  Expects a 200 response
  Validate that the response has at least 1 item

**Summary (PT):**

Teste a paginação do conjunto de resultados: os bancos devem configurar uma lista de transactions de cartão de crédito de teste que contenha seu page-size máximo + 1 item (o page-size máximo deve estar entre 25 e 1000). Por exemplo, se o banco suporta um page-size máximo de 50, então deve configurar um recurso de teste com pelo menos 51 itens. A requisição inicial deve receber uma resposta com 50 itens. Ao solicitar o link 'next', encontrado nos metadados, deve receber uma resposta com pelo menos 1 item

  Crie um consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame o endpoint GET accounts
  Espere uma resposta 200 e extraia um accountId
  Chame o endpoint GET account transaction para o accountId extraído com page size=1000 de D-360 até D-0
  Espere uma resposta 200 e espere que os atributos links e meta exibam a próxima página
  Valide que o número de registros retornados é igual ao page-size do link "self"
  Busque o link "next"
  Espere uma resposta 200
  Valide que a resposta tem pelo menos 1 item

### credit-cards_api_transactions-current_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Test that the server has correctly implemented the current transactions resource

  Creates a consent with only Credit Cards permissions
  Expect 201 code and successful redirect
  Using the consent created, call the Credit Cards API
  Call the GET Credit Cards Accounts API V2
  Expect OK 200 - Validate all fields of the API - Fetch the first returned account ids to be used on the transactions API Call
  Call the GET Current Credit Cards Transactions API V2
  Expect OK 200 - Validate all fields of the API - Make sure if one transaction is found it has today’s date on it
  Call the GET Current Credit Cards Transactions API V2, send query parameters fromTransactionDate and toTransactionDate using the max 7 day period
  Expect OK 200 - Validate all fields of the API - Make sure if transactions are found that none of them are more than 1 week older  and that they are ordered from newest to oldest
  Call the GET Current Credit Cards Transactions API V2, send query parameters fromTransactionDate and toTransactionDate using a period that exceeds the expected valid period
  Expect 422 Unprocessable Entity

**Summary (PT):**

Teste se o servidor implementou corretamente o recurso de transactions atuais

  Crie um consentimento apenas com permissões de Credit Cards
  Espere - código 201 e redirecionamento bem-sucedido
  Usando o consentimento criado, chame a API Credit Cards
  Chame a API GET Credit Cards Accounts V2
  Espere OK 200 - Valide todos os campos da API - Busque os primeiros account ids retornados para serem usados na chamada da API de transactions
  Chame a API GET Current Credit Cards Transactions V2
  Espere OK 200 - Valide todos os campos da API - Garanta que, se uma transaction for encontrada, ela tenha a data de hoje
  Chame a API GET Current Credit Cards Transactions V2, envie os parâmetros de consulta fromTransactionDate e toTransactionDate usando o período máximo de 7 dias
  Espere OK 200 - Valide todos os campos da API - Garanta que, se houver transações, nenhuma delas tenha mais de 1 semana e que estejam ordenadas da mais recente para a mais antiga
  Chame a API GET Current Credit Cards Transactions V2, envie os parâmetros de consulta fromTransactionDate e toTransactionDate usando um período que ultrapasse o período válido esperado
  Espere 422 Unprocessable Entity

### credit-cards_api_validate_billForecastDate_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Check if the service is correctly populated in the billForecastDate field. For test execution, endpoint transactions must return in your list of installment purchases. Therefore, we suggest using a specific data set for this scenario.

  Create a consent with permissions only for Credit Cards
  Expected code 201 and successful redirection
  Using the authorized consent, call the Credit Cards API
  Call the Credit Card Accounts V2 GET API
  Expected OK 200 - Validate all API fields - Search for account ID that has installment purchases to be used in the transaction API call
  Call the Credit Card Transactions V2 GET API
  Expected OK 200 - Validate all API fields - Ensure that a installment purchase is returned, paymentType A_PRAZO, and that the billForecastDate field is filled following the pattern and value between installments is different.

**Summary (PT):**

Verifique se o serviço está corretamente preenchido no campo billForecastDate. Para a execução do teste, o endpoint transactions deve retornar em sua lista de compras parceladas. Portanto, sugerimos usar um conjunto de dados específico para este cenário.

  Crie um consentimento com permissões apenas para Credit Cards
  Esperado - código 201 e redirecionamento bem-sucedido
  Usando o consentimento autorizado, chame a Credit Cards API
  Chame a Credit Card Accounts V2 GET API
  Esperado OK 200 - Valide todos os campos da API - Procure por um account ID que tenha compras parceladas para ser usado na chamada da transaction API
  Chame a Credit Card Transactions V2 GET API
  Esperado OK 200 - Valide todos os campos da API - Garanta que uma compra parcelada seja retornada, paymentType A_PRAZO, e que o campo billForecastDate esteja preenchido seguindo o padrão e que o valor entre parcelas seja diferente.

### credit-cards_api_core_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Validates the structure of all credit card API resources

  Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API V2
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0
  Calls GET Credit Cards Accounts API V2 with AccountID specified
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0
  Calls GET Credit Cards Accounts Limits API V2 with AccountID specified
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0
  Calls GET Credit Cards Accounts Transactions API V2 with AccountID specified
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0
  Calls GET Credit Cards Accounts Bills API V2 with AccountID specified
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0
  Calls GET Credit Cards Accounts Bills Transactions V2 API with AccountID specified
  Expects a 200 response - and validate the presence of the x-v header with version 2.4.0

**Summary (PT):**

Valide a estrutura de todos os recursos da API de credit card

  Crie um consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a GET Credit Cards Accounts API V2
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0
  Chame a API GET Credit Cards Accounts V2 com o AccountID especificado
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0
  Chame a API GET Credit Cards Accounts Limits V2 com o AccountID especificado
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0
  Chame a API GET Credit Cards Accounts Transactions V2 com o AccountID especificado
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0
  Chame a API GET Credit Cards Accounts Bills V2 com o AccountID especificado
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0
  Chame a API GET Credit Cards Accounts Bills Transactions V2 com o AccountID especificado
  Espere uma resposta 200 - e valide a presença do header x-v com a versão 2.4.0

### credit-cards_api_resources_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Create a consent with all the permissions needed to access the tested API
  Expects server to create the consent with 201
  Redirect the user to authorize at the financial institution
  Call the tested resource API V2
  Expect a success - Validate the fields of the response and Make sure that an id is returned - Fetch the id provided by this API
  Call the resources API V2
  Expect a success - Validate the fields of the response that are marked as AVAILABLE are exactly the ones that have been returned by the tested API

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estejam retornando os mesmos IDs disponíveis

  Crie um consentimento com todas as permissões necessárias para acessar a API testada
  Espere que o servidor crie o consentimento com 201
  Redirecione o usuário para autorizar na instituição financeira
  Chame a API de resource testada V2
  Espere sucesso - Valide os campos da resposta e garanta que um id é retornado - Busque o id fornecido por esta API
  Chame a API resources V2
  Espere sucesso - Valide que os campos marcados como AVAILABLE são exatamente os que foram retornados pela API testada

### credit-cards_api_big-page-size_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Validates that a request for Credit Card Accounts with page-size > 1000 returns HTTP 422

  Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API V2
  Expects a 200 response
  Calls GET Credit Cards Transactions API V2 with page size=1001
  Expects a 422 response

**Summary (PT):**

Valide que uma requisição de Credit Card Accounts com page-size > 1000 retorne HTTP 422

  Crie um consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a GET Credit Cards Accounts API V2
  Espere uma resposta 200
  Chame a API GET Credit Cards Transactions V2 com page size=1001
  Espere uma resposta 422

### credit-cards_api_page-size_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Credit Cards API - v2.4.0 - Conformance Suite

**Test Plan:** credit-cards_test-plan_v2-4

**Summary (EN):**

Validates that we can request credit card accounts with a page-size specified

  Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Credit Cards Accounts API V2
  Expects a 200 response
  Calls GET Credit Cards Transactions API V2 with page size=1000
  Expects a 200 response - Validates that the answer is compliant with the paging rules set

**Summary (PT):**

Valide que podemos solicitar credit card accounts com um page-size especificado

  Crie um consentimento com o conjunto completo do grupo de permissões de credit cards (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a GET Credit Cards Accounts API V2
  Espere uma resposta 200
  Chame a API GET Credit Cards Transactions V2 com page size=1000
  Espere uma resposta 200 - Valide que a resposta está em conformidade com as regras de paginação definidas

### customer-business_api_alphanumeric_cnpj_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** customer-business-alphanumeric-cnpj_test-plan_v2-3

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: PJ client with an alphanumeric CNPJ containing both letters and numbers. Must list at least one involved party (partner and/or administrator) with an alphanumeric CNPJ. Must list at least one representative with an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with business permissions (CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, RESOURCES_READ)
  Expect status 201
  Call GET /business/identifications
  Expect status 200
  Validate response: cnpjNumber must return an alphanumeric CNPJ, and parties/documentNumber must return an alphanumeric CNPJ when the involved party documentType is CNPJ
  Call GET /business/financial-relations
  Expect status 200
  Validate response: procurators/cnpjCpfNumber field must return an alphanumeric CNPJ
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: cliente PJ com um CNPJ alfanumérico contendo letras e números. Deve listar pelo menos uma parte envolvida (sócio e/ou administrador) com um CNPJ alfanumérico. Deve listar pelo menos um representante com um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com permissões de pessoa jurídica (CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, RESOURCES_READ)
  Espere status 201
  Chame GET /business/identifications
  Espere status 200
  Valide a resposta — cnpjNumber deve retornar um CNPJ alfanumérico, e parties/documentNumber deve retornar um CNPJ alfanumérico quando o documentType da parte envolvida for CNPJ
  Chame GET /business/financial-relations
  Espere status 200
  Valide a resposta — o campo procurators/cnpjCpfNumber deve retornar um CNPJ alfanumérico
  Apague o client registrado

### customer-business_api_x-fapi_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):**

Test will ensure that the x-fapi-interaction-id is required at the request

  Call the POST Consents endpoint with the Customer Business API Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Identifications Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Identifications Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message
  Call the GET Identifications Endpoint with the x-fapi-interaction-id
  Expects 200 or 202 - Validate response
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned
  Expects 200 - Validate response

**Summary (PT):**

O teste vai garantir que o x-fapi-interaction-id seja obrigatório na requisição

  Chame o endpoint POST Consents com o grupo de permissões da API Customer Business
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Identifications sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Identifications com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro
  Chame o endpoint GET Identifications com o x-fapi-interaction-id
  Espere 200 ou 202 - Valide a resposta
  Se um 202 for retornado:
  Comece a consultar por até 5 minutos até que o status 200 seja retornado
  Espere 200 - Valide a resposta

### customer-business_api_wrong-permissions_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

  Creates a Consent with the customer business permissions ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Business Qualifications resource V2s
  Expects a success 200
  Creates a Consent with all the permissions but the Customer Personal and Business ones - ( "ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ")
  If the Consent Creation leads to a "422 Unprocessable Entity" meaning the server only shares customer data, test will return a WARNING and the test will end.
  Calls the GET Customer Business Qualification Resource V2
  Expects a 403
  Calls the GET Customer Business Financial Relations Resource V2
  Expects a 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

  Crie um consentimento com as permissões de customer business ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os recursos GET Business Qualifications V2
  Espere sucesso 200
  Crie um Consentimento com todas as permissões exceto as de Customer Personal e Business - ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ")
  Se a Criação do Consentimento levar a um "422 Unprocessable Entity", significando que o servidor compartilha apenas dados de cliente, o teste retornará um WARNING e será encerrado.
  Chame o Recurso GET Customer Business Qualification V2
  Espere um 403
  Chame o Recurso GET Customer Business Financial Relations V2
  Espere um 403

### customer-business_api_operational-limits_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):**

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Customer Business API are considered correctly.

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Customer Business permission group - Expect Server to return a 201 - Save ConsentID (1)
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  With the authorized consent id (1), call the GET Customer Business Identifications API 8 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Customer Business Qualifications 8 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Customer Business Financial Relations 8 Times - Expect a 200 response

**Summary (PT):**

Este teste garantirá que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais para a API de Customer Business sejam considerados corretamente.

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id para OL e o CPF/CNPJ para OL informados na configuração e crie uma Solicitação de Consentimento enviando o grupo de permissões de Customer Business - Espere que o Servidor retorne 201 - Salve o ConsentID (1)
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Com o consent id autorizado (1), chame a API GET Customer Business Identifications 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a GET Customer Business Qualifications 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a GET Customer Business Financial Relations 8 vezes - Espere uma resposta 200

### customer_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### customer-business_api_core_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):**

Validates the structure of all business customer data API resources V2

  Creates a Consent with the customer business permissions ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Business Qualifications resources V2 and validate the presence of the x-v header with version 2.3.0
  Expects a success 200

**Summary (PT):**

Valide a estrutura de todos os recursos da API de dados de cliente business V2

  Crie um consentimento com as permissões de customer business ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ","CUSTOMERS_BUSINESS_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os recursos GET Business Qualifications V2 e valide a presença do header x-v com a versão 2.3.0
  Espere sucesso 200

### customer-business_api_businessentity-personal-permissions_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Business API - v2.3.0 - Conformance Suite

**Test Plan:** customer-business_test-plan_v2-3

**Summary (EN):**

This test makes sure that if businessEntity is sent on the consent creation together with personal customer data permission the server will reject the request

  Make sure that the user has sent a data Payload that contains a businessEntity
  Make a consent request with all the permissions but the Customer Business ones

**Summary (PT):**

Este teste garante que, se businessEntity for enviado na criação do consentimento junto com a permissão de dados de cliente personal, o servidor rejeitará a requisição

  Garanta que o usuário tenha enviado um Payload de dados que contenha um businessEntity
  Faça uma solicitação de consentimento com todas as permissões exceto as de Customer Business

### customer-personal_api_alphanumeric_cnpj_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** customer-personal-alphanumeric-cnpj_test-plan_v2-3

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: Must return at least one employer linked to the customer with an alphanumeric CNPJ. Must list at least one alphanumeric CNPJ of an employer received through salary portability requested by the customer. Must have an alphanumeric CNPJ for the paycheck bank (banco-folha).

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with personal permissions (CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, RESOURCES_READ)
  Expect status 201
  Call GET /personal/qualifications
  Expect status 200
  Validate response: employers/cnpjCpf field must return alphanumeric CNPJ
  Call GET /personal/financial-relations
  Expect status 200
  Validate response: employerCnpjCpf and paycheckBankCnpj fields must return alphanumeric CNPJs
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: Deve retornar pelo menos um empregador vinculado ao cliente com um CNPJ alfanumérico. Deve listar pelo menos um CNPJ alfanumérico de um empregador recebido por meio de portabilidade salarial solicitada pelo cliente. Deve ter um CNPJ alfanumérico para o banco-folha.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com permissões de pessoa física (CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, RESOURCES_READ)
  Espere status 201
  Chame GET /personal/qualifications
  Espere status 200
  Valide a resposta — o campo employers/cnpjCpf deve retornar CNPJ alfanumérico
  Chame GET /personal/financial-relations
  Espere status 200
  Valide a resposta — os campos employerCnpjCpf e paycheckBankCnpj devem retornar CNPJs alfanuméricos
  Apague o client registrado

### customer-personal_api_x-fapi_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

Test will ensure that the x-fapi-interaction-id is required at the request

  Call the POST Consents endpoint with the Customer Personal API Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Identifications Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Identifications Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message
  Call the GET Identifications Endpoint with the x-fapi-interaction-id
  Expects 200 or 202 - Validate response
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned
  Expects 200 - Validate response

**Summary (PT):**

O teste vai garantir que o x-fapi-interaction-id seja obrigatório na requisição

  Chame o endpoint POST Consents com o grupo de permissões da API Customer Personal
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Identifications sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Identifications com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro
  Chame o endpoint GET Identifications com o x-fapi-interaction-id
  Espere 200 ou 202 - Valide a resposta
  Se um 202 for retornado:
  Comece a consultar por até 5 minutos até que o status 200 seja retornado
  Espere 200 - Valide a resposta

### customer-personal_api_wrong-permissions_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

  Creates a Consent with the customer personal permissions ( "CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Checks all of the fields sent on the consent API are specification compliant
  Calls GET Personal Qualifications resources V2
  Expects a success 200
  Creates a Consent with all the permissions but the Customer Personal and Business ones - ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ",  "ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ")
  If the Consent Creation leads to a "422 Unprocessable Entity" meaning the server only shares customer data, test will return a WARNING and the test will end
  Calls the GET Customer Personal Qualification Resource V2
  Expects a 403
  Calls the GET Customer Personal Financial Relations Resource V2
  Expects a 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

  Crie um Consentimento com as permissões de cliente personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere um sucesso 201 - Verifique se todos os campos enviados na API de consentimento estão em conformidade com a especificação
  Chame os GET Personal Qualifications resources V2
  Espere sucesso 200
  Crie um Consentimento com todas as permissões exceto as de Customer Personal e Business - ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ")
  Se a Criação do Consentimento levar a um "422 Unprocessable Entity", significando que o servidor compartilha apenas dados de cliente, o teste retornará um WARNING e será encerrado
  Chame o Recurso GET Customer Personal Qualification V2
  Espere um 403
  Chame o Recurso GET Customer Personal Financial Relations V2
  Espere um 403

### customer-personal_api_operational-limits_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Customer Personal API are considered correctly

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Customer Personal permission group - Expect Server to return a 201 - Save ConsentID (1)
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test
  With the authorized consent id (1), call the GET Customer Personal Identifications API 8 times - Expect a 200 response
  With the authorized consent id (1), call the GET Customer Personal Qualifications 8 times - Expect a 200 response
  With the authorized consent id (1), call the GET Customer Personal Financial Relations 8 times - Expect a 200 response

**Summary (PT):**

Este teste garantirá que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais para a API de Customer Personal sejam considerados corretamente

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id para OL e o CPF/CNPJ para OL informados na configuração e crie uma Solicitação de Consentimento enviando o grupo de permissões de Customer Personal - Espere que o Servidor retorne 201 - Salve o ConsentID (1)
  Retorne um Sucesso se a Resposta do Consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne um Warning e encerre o teste se a solicitação de consentimento retornar um 422 ou um 201 sem Permissão para este teste específico
  Com o consent id autorizado (1), chame a API GET Customer Personal Identifications 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a GET Customer Personal Qualifications 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a GET Customer Personal Financial Relations 8 vezes - Espere uma resposta 200

### customer_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### customer-personal_api_core_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

Validates the structure of all personal customer data API resources

  Creates a Consent with the customer personal permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Personal Qualifications resources V2 and validate the presence of the x-v header with version 2.3.0
  Expects a success 200

**Summary (PT):**

Valide a estrutura de todos os recursos da API de dados de cliente personal

  Crie um consentimento com as permissões de customer personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os recursos GET Personal Qualifications V2 e valide a presença do header x-v com a versão 2.3.0
  Espere sucesso 200

### customer-personal_api_portability_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

Validates the structure of all personal Customer Data API Endpoints. This test will simulate that the bank has received a portability, therefore, will need to share the employee data at the portabilitiesReceived object. This test module will be skipped if the institution does not have salary portability as a product in the configuration form.

  Creates a Consent with the customer personal permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Personal Qualifications resources V2
  Expects a success 200
  Calls GET Personal financial relations resources V2
  Expects a success 200 - Ensure portabilitiesReceived field is included in response and validate response
  Calls GET Personal identifications relations resources V2
  Expects a success 200

**Summary (PT):**

Valide a estrutura de todos os Endpoints da personal Customer Data API. Este teste simulará que o banco recebeu uma portabilidade, portanto precisará compartilhar os dados do funcionário no objeto portabilitiesReceived. Este módulo de teste será pulado se a instituição não tiver portabilidade de salário como produto no formulário de configuração.

  Crie um consentimento com as permissões de customer personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os GET Personal Qualifications resources V2
  Espere sucesso 200
  Chame os resources GET Personal financial relations V2
  Espere um sucesso 200 - Garanta que o campo portabilitiesReceived esteja incluído na resposta e valide a resposta
  Chame os resources GET Personal identifications relations V2
  Espere sucesso 200

### customer-personal_api_conditional-employer-data_test-module_v2-3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Customer Personal API - v2.3.0 - Conformance Suite

**Test Plan:** customer-personal_test-plan_v2-3

**Summary (EN):**

Validates the structure of all personal Customer Data API Endpoints. This test will simulate that the bank is receiving employer data through a salary account and sharing it at the paychecksBankLink object. This test is conditional for institutions that support Salary Account, and will only be executed if the field "brazilCpf for Employer Data tests" is filled at the config, otherwise it will be skipped.

  Creates a Consent with the customer personal permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
  Calls GET Personal Qualifications resources V2
  Expects a success 200
  Calls GET Personal financial relations resources V2
  Expects a success 200 - Ensure paychecksBankLink field is included in response and validate response
  Calls GET Personal identifications relations resources V2
  Expects a success 200

**Summary (PT):**

Valide a estrutura de todos os Endpoints da API de Dados de cliente personal. Este teste simulará que o banco está recebendo dados do empregador por meio de uma conta salário e os compartilhando no objeto paychecksBankLink. Este teste é condicional para instituições que suportam Conta Salário, e só será executado se o campo "brazilCpf for Employer Data tests" estiver preenchido na configuração, caso contrário será ignorado.

  Crie um consentimento com as permissões de customer personal ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
  Espere sucesso 201 - Verifique se todos os campos enviados na API de consent estão em conformidade com a especificação
  Chame os GET Personal Qualifications resources V2
  Espere sucesso 200
  Chame os resources GET Personal financial relations V2
  Espere um sucesso 200 - Garanta que o campo paychecksBankLink esteja incluído na resposta e valide a resposta
  Chame os resources GET Personal identifications relations V2
  Espere sucesso 200

### financings_api_x-fapi_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Credit Operations Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Contracts Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract contractId
  Call the GET contracts/{contractId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET contracts/{contractId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint with an invalid the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Credit Operations grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Contracts sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o contractId
  Chame o endpoint GET contracts/{contractId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET contracts/{contractId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido

### financings_api_wrong-permissions_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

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
  Creates a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Financings Contracts API V2
  Expects 403
  Calls GET Financings Contracts API with ID V2
  Expects 403
  Calls GET Financings Warranties API V2
  Expects 403
  Calls GET Financings Payments API V2
  Expects 403
  Calls GET Financings Contracts Instalments API V2
  Expects 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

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
  Crie um consentimento com todas as permissões necessárias para acessar a API Customer Personal ou Customer Business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Financings Contracts API V2
  Espere 403
  Chame a API GET Financings Contracts com ID V2
  Espere 403
  Chame a GET Financings Warranties API V2
  Espere 403
  Chame a GET Financings Payments API V2
  Espere 403
  Chame a GET Financings Contracts Instalments API V2
  Espere 403

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### financings_api_operational-limits_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):**

This test will require the user to have set at least two ACTIVE resources on the Financings API.

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Financings API are considered correctly.

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Operations permission group
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  Redirect User to authorize the Created Consent - Expect a successful authorization
  With the authorized consent id (1), call the GET Financings List API Once - Expect a 200 - Save the first returned ACTIVE resource id (R_1) and the second saved returned active resource id (R_2)
  With the authorized consent id (1), call the GET Financings  API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Financings Warranties API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Financings Scheduled Instalments API with the saved Resource ID (R_1) 30 times - Expect a 200
  With the authorized consent id (1), call the GET Financings Payments API with the saved Resource ID (R_1) 30 times - Expect a 200
  Repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste requer que o usuário tenha definido pelo menos dois resources ACTIVE na API de Financings.

Este teste vai garantir que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais da API de Financings sejam considerados corretamente.

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id de OL e o CPF/CNPJ de OL passados na configuração e crie um consentimento Request enviando o grupo de permissões de Credit Operations
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Redirecione o usuário para autorizar o consentimento criado - Espere uma autorização bem-sucedida
  Com o consent id autorizado (1), chame a API GET Financings List uma vez - Espere um 200 - Salve o primeiro resource id ACTIVE retornado (R_1) e o segundo resource id ativo retornado salvo (R_2)
  Com o consent id autorizado (1), chame a API GET Financings com o Resource ID salvo (R_1) 8 vezes - Espere 200
  Com o consent id autorizado (1), chame a API GET Financings Warranties com o Resource ID salvo (R_1) 8 vezes - Espere 200
  Com o consent id autorizado (1), chame a API GET Financings Scheduled Instalments com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Com o consent id autorizado (1), chame a API GET Financings Payments com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### financings_api_core_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):**

Validates the structure of all financing API resources V2

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Financings Contracts API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0 - Fetches one of the IDs returned
  Calls GET Financings Contracts API V2 with ID
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Financings Warranties API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Financings Payments API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Financings Contracts Instalments API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0

**Summary (PT):**

Valide a estrutura de todos os resources da API financing V2

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Financings Contracts API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0 - Obtenha um dos IDs retornados
  Chame a GET Financings Contracts API V2 com ID
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Financings Warranties API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Financings Payments API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Financings Contracts Instalments API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0

### financings_api_resources_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Financings API - v2.4.0 - Conformance Suite

**Test Plan:** financings_test-plan_v2-4

**Summary (EN):**

Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Create a consent with all the permissions needed to access the tested API
  Expects server to create the consent with 201
  Redirect the user to authorize at the financial institution
  Call the tested resource API
  Expect a success - Validate the fields of the response and Make sure that an id is returned - Fetch the id provided by this API
  Call the resources API
  Expect a success - Validate the fields of the response that are marked as AVAILABLE are exactly the ones that have been returned by the tested API

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estão retornando os mesmos IDs disponíveis

  Crie um consentimento com todas as permissões necessárias para acessar a API testada
  Espere que o servidor crie o consentimento com 201
  Redirecione o usuário para autorizar na instituição financeira
  Chame a API do recurso testado
  Espere sucesso - Valide os campos da resposta e garanta que um id é retornado - Busque o id fornecido por esta API
  Chame a resources API
  Espere sucesso - Valide que os campos marcados como AVAILABLE são exatamente os que foram retornados pela API testada

### invoice-financings_api_x-fapi_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Credit Operations Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Contracts Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract contractId
  Call the GET contracts/{contractId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET contracts/{contractId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint with an invalid the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Credit Operations grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Contracts sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o contractId
  Chame o endpoint GET contracts/{contractId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET contracts/{contractId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido

### invoice-financings_api_wrong-permissions_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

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
  Creates a consent with all the permissions needed to access the Customer Personal and Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Discounted Credit Rights  Contracts API V2
  Expects 403
  Calls GET Discounted Credit Rights  Contracts API with ID V2
  Expects 403
  Calls GET Discounted Credit Rights  Warranties API V2
  Expects 403
  Calls GET Discounted Credit Rights  Payments API V2
  Expects 403
  Calls GET Discounted Credit Rights  Contracts Instalments API V2
  Expects 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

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
  Crie um consentimento com todas as permissões necessárias para acessar as APIs Customer Personal e Customer Business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Discounted Credit Rights Contracts API V2
  Espere 403
  Chame a GET Discounted Credit Rights Contracts API com ID V2
  Espere 403
  Chame a GET Discounted Credit Rights Warranties API V2
  Espere 403
  Chame a GET Discounted Credit Rights Payments API V2
  Espere 403
  Chame a GET Discounted Credit Rights Contracts Instalments API V2
  Espere 403

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### invoice-financings_api_operational-limits_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):**

This test will require the user to have set at least two ACTIVE resources on the Invoice Financings API.

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Invoice Financings API are considered correctly.

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Operations permission group
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  Redirect User to authorize the Created Consent - Expect a successful authorization
  With the authorized consent id (1), call the GET Invoice Financings List API Once - Expect a 200 - Save the first returned ACTIVE resource id (R_1) and the second saved returned active resource id (R_2)
  With the authorized consent id (1), call the GET Invoice Financings  API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Invoice Financings Warranties API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Invoice Financings Scheduled Instalments API with the saved Resource ID (R_1) 30 times - Expect a 200
  With the authorized consent id (1), call the GET Invoice Financings Payments API with the saved Resource ID (R_1) 30 times - Expect a 200
  Repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste requer que o usuário tenha definido pelo menos dois resources ACTIVE na API de Invoice Financings.

Este teste vai garantir que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais da API de Invoice Financings sejam considerados corretamente.

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id de OL e o CPF/CNPJ de OL passados na configuração e crie um consentimento Request enviando o grupo de permissões de Credit Operations
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Redirecione o usuário para autorizar o consentimento criado - Espere uma autorização bem-sucedida
  Com o consent id autorizado (1), chame a API GET Invoice Financings List uma vez - Espere um 200 - Salve o primeiro resource id ACTIVE retornado (R_1) e o segundo resource id ativo retornado salvo (R_2)
  Com o consent id autorizado (1), chame a API GET Invoice Financings com o Resource ID salvo (R_1) 8 vezes - Espere 200
  Com o consent id autorizado (1), chame a API GET Invoice Financings Warranties com o Resource ID salvo (R_1) 8 vezes - Espere 200
  Com o consent id autorizado (1), chame a API GET Invoice Financings Scheduled Instalments com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Com o consent id autorizado (1), chame a API GET Invoice Financings Payments com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### invoice-financings_api_core_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):**

Validates the structure of all discounted credit rights API resources V2

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Discounted Credit Rights  Contracts API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0 - Fetches one of the IDs returned
  Calls GET Discounted Credit Rights  Contracts API with ID V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Discounted Credit Rights  Warranties API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Discounted Credit Rights  Payments API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0
  Calls GET Discounted Credit Rights  Contracts Instalments API V2
  Expects 200 and validate the presence of the x-v header with version 2.4.0

**Summary (PT):**

Valide a estrutura de todos os resources da API discounted credit rights V2

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Discounted Credit Rights Contracts API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0 - Obtenha um dos IDs retornados
  Chame a GET Discounted Credit Rights Contracts API com ID V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Discounted Credit Rights Warranties API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Discounted Credit Rights Payments API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0
  Chame a GET Discounted Credit Rights Contracts Instalments API V2
  Espere 200 e valide a presença do header x-v com a versão 2.4.0

### invoice-financings_api_resources_test-module_v2-4

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Invoice Financings API - v2.4.0 - Conformance Suite

**Test Plan:** invoice-financings_test-plan_v2-4

**Summary (EN):**

Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Create a consent with all the permissions needed to access the tested API
  Expects server to create the consent with 201
  Redirect the user to authorize at the financial institution
  Call the tested resource API
  Expect a success - Validate the fields of the response and Make sure that an id is returned - Fetch the id provided by this API
  Call the resources API
  Expect a success - Validate the fields of the response that are marked as AVAILABLE are exactly the ones that have been returned by the tested API

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estão retornando os mesmos IDs disponíveis

  Crie um consentimento com todas as permissões necessárias para acessar a API testada
  Espere que o servidor crie o consentimento com 201
  Redirecione o usuário para autorizar na instituição financeira
  Chame a API do recurso testado
  Espere sucesso - Valide os campos da resposta e garanta que um id é retornado - Busque o id fornecido por esta API
  Chame a resources API
  Espere sucesso - Valide que os campos marcados como AVAILABLE são exatamente os que foram retornados pela API testada

### loans_api_alphanumeric_cnpj_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** loans-alphanumeric-cnpj_test-plan_v2-7

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Prerequisites: The consignor must also have an alphanumeric CNPJ.

  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Create a consent with all credit operations permissions
  Call GET /loans/contracts
  Expect status 200
  Save the listed contractId values
  Call GET /loans/contracts/{contractId} with saved IDs
  Expect status 200
  Validate response: at least one query must return cnpjConsignor with an alphanumeric CNPJ (returned only for CREDITO_PESSOAL_COM_CONSIGNACAO contracts)
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Pré-requisitos: O consignante também deve ter um CNPJ alfanumérico.

  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Crie um consentimento com todas as permissões de credit operations
  Chame GET /loans/contracts
  Espere status 200
  Salve os valores de contractId listados
  Chame GET /loans/contracts/{contractId} com os IDs salvos
  Espere status 200
  Valide a resposta — pelo menos uma consulta deve retornar cnpjConsignor com um CNPJ alfanumérico (retornado apenas para contratos CREDITO_PESSOAL_COM_CONSIGNACAO)
  Apague o client registrado

### loans_api_x-fapi_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Credit Operations Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Contracts Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract contractId
  Call the GET contracts/{contractId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET contracts/{contractId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint with an invalid the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Credit Operations grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Contracts sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o contractId
  Chame o endpoint GET contracts/{contractId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET contracts/{contractId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido

### loans_api_wrong-permissions_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Loans Contracts API - V2
  Expects 200 - Fetches one of the IDs returned
  Calls GET Loans Contracts/{contractId} API - V2
  Expects 200
  Calls GET Loans Payments API - V2
  Expects 200
  Calls GET Loans Warranties API - V2
  Expects 200
  Calls GET Loans Contracts Scheduled Instalments API - V2
  Expects 200
  Creates a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Loans Contracts API - V2
  Expects 403
  Calls GET Loans Contracts API - V2
  Expects 403
  Calls GET Loans Payments API - V2
  Expects 403
  Calls GET Loans Warranties API - V2
  Expects 403
  Calls GET Loans Contract Scheduled Instalments API - V2
  Expects 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Loans Contracts API - V2
  Espere 200 - Busque um dos IDs retornados
  Chame a GET Loans Contracts/{contractId} API - V2
  Espere 200
  Chame a GET Loans Payments API - V2
  Espere 200
  Chame a GET Loans Warranties API - V2
  Espere 200
  Chame a GET Loans Contracts Scheduled Instalments API - V2
  Espere 200
  Crie um consentimento com todas as permissões necessárias para acessar a API Customer Personal ou Customer Business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Loans Contracts API - V2
  Espere 403
  Chame a GET Loans Contracts API - V2
  Espere 403
  Chame a GET Loans Payments API - V2
  Espere 403
  Chame a GET Loans Warranties API - V2
  Espere 403
  Chame a GET Loans Contract Scheduled Instalments API - V2
  Espere 403

### loans_api_credit-portability_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

Ensures data sharing needed for credit portability is correctly implemented.

  Requires at least one contract with productSubType set as CREDITO_PESSOAL_SEM_CONSIGNACAO
  Creates a consent with all the permissions needed to access the Credit Operations API ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects success on redirect - Validates all fields sent on the consent API
  Calls GET Loans Contracts API - V2
  Expects 200 - Validates the response - Ensures at least one contract has productSubType set as CREDITO_PESSOAL_SEM_CONSIGNACAO and stores the contractId
  Calls GET Loans Contracts/{contractId} API - V2 with the stored contractId
  Expects 200 - Validates the response, expects that all the CREDITO_PESSOAL_SEM_CONSIGNACAO required fields are present, and that interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA.
  Calls GET Loans Payments API - V2 with the stored contractId
  Expects 200 - Validates the response, expects that all the CREDITO_PESSOAL_SEM_CONSIGNACAO required fields are present.

**Summary (PT):**

Garanta que o compartilhamento de dados necessário para a portabilidade de crédito esteja corretamente implementado.

  Requer pelo menos um contrato com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO
  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere o sucesso no redirecionamento - Valide todos os campos enviados na API consent
  Chame a GET Loans Contracts API - V2
  Espere 200 - Valide a resposta - Garanta que pelo menos um contrato tenha productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e armazene o contractId
  Chame a API GET Loans Contracts/{contractId} - V2 com o contractId armazenado
  Espere 200 - Valide a resposta, espere que todos os campos obrigatórios de CREDITO_PESSOAL_SEM_CONSIGNACAO estejam presentes, e que interestRates contenha pelo menos uma entrada com taxType=NOMINAL e taxPeriodicity=AA e pelo menos uma entrada com taxType=EFETIVA e taxPeriodicity=AA.
  Chame a API GET Loans Payments - V2 com o contractId armazenado
  Espere 200 - Valide a resposta, espere que todos os campos obrigatórios de CREDITO_PESSOAL_SEM_CONSIGNACAO estejam presentes.

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### loans_api_operational-limits_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

This test will require the user to have set at least two ACTIVE resources on the Loans API.

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Loans API are considered correctly.

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Operations permission group - Expect Server to return a 201
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  Redirect User to authorize the Created Consent - Expect a successful authorization
  With the authorized consent id (1), call the GET Loans List API 30 Times - Expect a 200 - Save the first returned ACTIVE resource id (R_1) and the second saved returned active resource id (R_2)
  With the authorized consent id (1), call the GET Loans Identification API with the saved Resource ID (R_1) 30 Times
  With the authorized consent id (1), call the GET Loans Warranties API with the saved Resource ID (R_1) 8 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Loans Scheduled Instalments API with the saved Resource ID (R_1) 30 Times - Expect a 200 response
  With the authorized consent id (1), call the GET Loans Payments API with the saved Resource ID (R_1) 120 Times - Expect a 200 response
  Repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste requer que o usuário tenha definido pelo menos dois resources ACTIVE na API de Loans.

Este teste vai garantir que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais da API de Loans sejam considerados corretamente.

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id para OL e o CPF/CNPJ para OL passados na configuração e crie uma consentimento Request enviando o grupo de permissões de Credit Operations - Espere que o servidor retorne um 201
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Redirecione o usuário para autorizar o consentimento criado - Espere uma autorização bem-sucedida
  Com o consent id autorizado (1), chame a API GET Loans List 30 vezes - Espere 200 - Salve o primeiro resource id ACTIVE retornado (R_1) e o segundo resource id ativo retornado salvo (R_2)
  Com o consent id autorizado (1), chame a API GET Loans Identification com o Resource ID salvo (R_1) 30 vezes
  Com o consent id autorizado (1), chame a API GET Loans Warranties com o Resource ID salvo (R_1) 8 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Loans Scheduled Instalments com o Resource ID salvo (R_1) 30 vezes - Espere uma resposta 200
  Com o consent id autorizado (1), chame a API GET Loans Payments com o Resource ID salvo (R_1) 120 vezes - Espere uma resposta 200
  Repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### loans_api_core_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

Validates the structure of all loans API resources - V2

  Creates a consent with all the permissions needed to access the Credit Operations API  - V2 ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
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

Valide a estrutura de todos os resources da API de loans - V2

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

### loans_api_resources_test-module_v2-7

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Loans API - v2.7.0 - Conformance Suite

**Test Plan:** loans_test-plan_v2-7

**Summary (EN):**

Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Create a consent with all the permissions needed to access the tested API
  Expects server to create the consent with 201
  Redirect the user to authorize at the financial institution
  Call the tested resource API
  Expect a success - Validate the fields of the response and Make sure that an id is returned - Fetch the id provided by this API
  Call the resources API
  Expect a success - Validate the fields of the response that are marked as AVAILABLE are exactly the ones that have been returned by the tested API

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estão retornando os mesmos IDs disponíveis

  Crie um consentimento com todas as permissões necessárias para acessar a API testada
  Espere que o servidor crie o consentimento com 201
  Redirecione o usuário para autorizar na instituição financeira
  Chame a API do recurso testado
  Espere sucesso - Valide os campos da resposta e garanta que um id é retornado - Busque o id fornecido por esta API
  Chame a resources API
  Espere sucesso - Valide que os campos marcados como AVAILABLE são exatamente os que foram retornados pela API testada

### unarranged-accounts-overdraft_api_x-fapi_test-module_v2-5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints

  Call the POST Consents endpoint with the Credit Operations Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Contracts Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Contracts Endpoint with the x-fapi-interaction-id
  Expects 200 - Validate response and extract contractId
  Call the GET contracts/{contractId} Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET contracts/{contractId} Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Warranties Endpoint with invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Scheduled Instalments Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Payments Endpoint with an invalid the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints

  Chame o endpoint POST Consents com o Credit Operations grupo de permissões
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Contracts sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Contracts com o x-fapi-interaction-id
  Espere 200 - Valide a resposta e extraia o contractId
  Chame o endpoint GET contracts/{contractId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET contracts/{contractId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Warranties com x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Scheduled Instalments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET Payments com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido

### unarranged-accounts-overdraft_api_wrong-permissions_test-module_V2-5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):**

Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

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
  Creates a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Unarranged Overdraft Contracts API V2-5
  Expects 403
  Calls GET Unarranged Overdraft Contracts API with ID V2-5
  Expects 403
  Calls GET Unarranged Overdraft Warranties API V2-5
  Expects 403
  Calls GET Unarranged Overdraft Payments API V2-5
  Expects 403
  Calls GET Unarranged Overdraft Contracts Instalments API V2-5
  Expects 403

**Summary (PT):**

Garanta que a API de recurso não possa ser chamada com permissões erradas - haverá duas interações de navegador neste teste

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
  Crie um consentimento com todas as permissões necessárias para acessar a API Customer Personal ou Customer Business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Unarranged Overdraft Contracts API V2-5
  Espere 403
  Chame a GET Unarranged Overdraft Contracts API com ID V2-5
  Espere 403
  Chame a GET Unarranged Overdraft Warranties API V2-5
  Espere 403
  Chame a GET Unarranged Overdraft Payments API V2-5
  Espere 403
  Chame a GET Unarranged Overdraft Contracts Instalments API V2-5
  Espere 403

### consents_api_preflight_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### unarranged-accounts-overdraft_api_operational-limits_test-module_V2-5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):**

This test will require the user to have set at least two ACTIVE resources on the Unarranged Accounts Overdrafts  API.

This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Unarranged Accounts Overdrafts  API are considered correctly.

  Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
  Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Operations permission group
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  Redirect User to authorize the Created Consent - Expect a successful authorization
  With the authorized consent id (1), call the GET Unarranged Accounts List API Once - Expect a 200 - Save the first returned ACTIVE resource id (R_1) and the second saved returned active resource id (R_2)
  With the authorized consent id (1), call the GET Unarranged Accounts  API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Unarranged Accounts Warranties API with the saved Resource ID (R_1) 8 times - Expect a 200
  With the authorized consent id (1), call the GET Unarranged Accounts Scheduled Instalments API with the saved Resource ID (R_1) 30 times - Expect a 200
  With the authorized consent id (1), call the GET Unarranged Accounts Payments API with the saved Resource ID (R_1) 30 times - Expect a 200
  Repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)

**Summary (PT):**

Este teste exigirá que o usuário tenha configurado pelo menos dois recursos ACTIVE na API Unarranged Accounts Overdrafts.

Este teste irá garantir que o servidor não esteja bloqueando o acesso às APIs desde que os limites operacionais para a API Unarranged Accounts Overdrafts sejam considerados corretamente.

  Garanta que os campos “Client_id for Operational Limits Test” (client_id for OL) e pelo menos o CPF for Operational Limits (CPF for OL) do teste tenham sido fornecidos
  Usando os clientes HardCoded fornecidos no link do resumo do teste, use o client_id de OL e o CPF/CNPJ de OL passados na configuração e crie um consentimento Request enviando o grupo de permissões de Credit Operations
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Redirecione o usuário para autorizar o consentimento criado - Espere uma autorização bem-sucedida
  Com o consent id autorizado (1), chame a GET Unarranged Accounts List API uma vez - Espere um 200 - Salve o primeiro resource id ACTIVE retornado (R_1) e o segundo resource id ativo retornado salvo (R_2)
  Com o consent id autorizado (1), chame a GET Unarranged Accounts API com o Resource ID salvo (R_1) 8 vezes - Espere um 200
  Com o consent id autorizado (1), chame a GET Unarranged Accounts Warranties API com o Resource ID salvo (R_1) 8 vezes - Espere um 200
  Com o consent id autorizado (1), chame a GET Unarranged Accounts Scheduled Instalments API com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Com o consent id autorizado (1), chame a GET Unarranged Accounts Payments API com o Resource ID salvo (R_1) 30 vezes - Espere um 200
  Repita exatamente o mesmo processo feito com o primeiro recurso testado (R_1), mas agora execute-o contra o segundo Resource retornado (R_2)

### unarranged-accounts-overdraft_api_core_test-module_V2-5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):**

Validates the structure of all unarranged overdraft API resources V2-5

  Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
  Calls GET Unarranged Overdraft Contracts API V2-5
  Expects 200 and validate the presence of the x-v header with version 2.5.0 - Fetches one of the IDs returned
  Calls GET Unarranged Overdraft Contracts API with ID V2-5
  Expects 200 and validate the presence of the x-v header with version 2.5.0
  Calls GET Unarranged Overdraft Warranties API V2-5
  Expects 200 and validate the presence of the x-v header with version 2.5.0
  Calls GET Unarranged Overdraft Payments API V2-5
  Expects 200 and validate the presence of the x-v header with version 2.5.0
  Calls GET Unarranged Overdraft Contracts Instalments API V2-5
  Expects 200 and validate the presence of the x-v header with version 2.5.0

**Summary (PT):**

Valide a estrutura de todos os recursos da API de unarranged overdraft V2-5

  Crie um consentimento com todas as permissões necessárias para acessar a Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere 201 - Espere sucesso no redirecionamento - Valide todos os campos enviados na Consents API
  Chame a GET Unarranged Overdraft Contracts API V2-5
  Espere 200 e valide a presença do header x-v com a versão 2.5.0 - Recupere um dos IDs retornados
  Chame a GET Unarranged Overdraft Contracts API com ID V2-5
  Espere 200 e valide a presença do header x-v com a versão 2.5.0
  Chame a GET Unarranged Overdraft Warranties API V2-5
  Espere 200 e valide a presença do header x-v com a versão 2.5.0
  Chame a GET Unarranged Overdraft Payments API V2-5
  Espere 200 e valide a presença do header x-v com a versão 2.5.0
  Chame a GET Unarranged Overdraft Contracts Instalments API V2-5
  Espere 200 e valide a presença do header x-v com a versão 2.5.0

### unarranged-accounts-overdraft_api_resources_test-module_V2-5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2

**Plan Display Name:** Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite

**Test Plan:** unarranged-accounts-overdraft_test-plan_v2-5

**Summary (EN):**

Makes sure that the Resource API and the API that is the scope of this test plan are returning the same available IDs

  Create a consent with all the permissions needed to access the tested API
  Expects server to create the consent with 201
  Redirect the user to authorize at the financial institution
  Call the tested resource API
  Expect a success - Validate the fields of the response and Make sure that an id is returned - Fetch the id provided by this API
  Call the resources API
  Expect a success - Validate the fields of the response that are marked as AVAILABLE are exactly the ones that have been returned by the tested API

**Summary (PT):**

Garanta que a Resource API e a API que é o escopo deste plano de teste estão retornando os mesmos IDs disponíveis

  Crie um consentimento com todas as permissões necessárias para acessar a API testada
  Espere que o servidor crie o consentimento com 201
  Redirecione o usuário para autorizar na instituição financeira
  Chame a API do recurso testado
  Espere sucesso - Valide os campos da resposta e garanta que um id é retornado - Busque o id fornecido por esta API
  Chame a resources API
  Espere sucesso - Valide que os campos marcados como AVAILABLE são exatamente os que foram retornados pela API testada

### consents_api_operational-limits_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

This test will make sure that the server will not limit access to Consents API V3-3 regardless of the number of calls done against it.

  Create a consent using the CPF and CNPJ provided for the Operational Limits tests. Send the permissions for either customer business or customer personal data, based on what has been provided on the test configuration
  Redirect the user to authorise the Consent with the customer and the created consent scopes- Expect a success on the redirect
  Call the GET Consents API 600 Times using the Authorized ConsentID
  Expect every one of the 600 calls to return a 200 - the response body is only validated on the first call

**Summary (PT):**

Este teste garantirá que o servidor não limitará o acesso à Consents API V3-3 independentemente do número de chamadas feitas a ela.

  Crie um consentimento usando o CPF e o CNPJ fornecidos para os testes de Operational Limits. Envie as permissões de customer business ou customer personal data, com base no que foi fornecido na configuração do teste
  Redirecione o usuário para autorizar o consentimento com o customer e os scopes do consentimento criado - Espere o sucesso no redirecionamento
  Chame a API GET Consents 600 vezes usando o ConsentID autorizado
  Espere que cada uma das 600 chamadas retorne 200 - o corpo da resposta só é validado na primeira chamada

### consents_api_extension-core_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure a consent can be extended after it is created

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response - Validate the presence of the x-v header with version 3.3.1
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
  Expects 201 - Validate Response and check if statusUpdateDateTime is after the POST Extends request, and if expirationDateTime has been updated to the same expirationDateTime sent on the request - Validate the presence of the x-v header with version 3.3.1
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there is only one item on the data object  and that the expirationDateTime is as requested previously and if totalPages and totalRecords are being sent - Validate the presence of the x-v header with version 3.3.1
  Call the GET Consents Endpoint
  Expects 200 - Validate if the expirationDateTime is equal to D+365
  Set the Test to wait for 120 seconds
  Call the GET Resources Endpoint with the initially obtained Refresh Token
  Expects 200
  Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent
  Expects a 204 - Validate the presence of the x-v header with version 3.3.1

**Summary (PT):**

Garanta que um consentimento possa ser estendido após ser criado

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta - Valide a presença do header x-v com a versão 3.3.1
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 201 - Valide a resposta e verifique se statusUpdateDateTime é posterior à requisição POST Extends, e se expirationDateTime foi atualizado para o mesmo expirationDateTime enviado na requisição - Valide a presença do header x-v com a versão 3.3.1
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há apenas um item no objeto data e se o expirationDateTime é o solicitado anteriormente e se totalPages e totalRecords estão sendo enviados - Valide a presença do header x-v com a versão 3.3.1
  Chame o endpoint GET Consents
  Espere 200 - Valide se o expirationDateTime é igual a D+365
  Defina o teste para aguardar por 120 segundos
  Chame o endpoint GET Resources com o Refresh Token obtido inicialmente
  Espere 200
  Chame a DELETE Consents API. Chame a Consents API com o consentimento inicialmente autorizado
  Espere um 204 - Valide a presença do header x-v com a versão 3.3.1

### consents_api_extension-invalid-status_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure an extension cannot be done if consent is at AWAITING_AUTHORISATION status

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AWAITING_AUTHORISATION
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 401 or 403

**Summary (PT):**

Garanta que uma extensão não possa ser feita se o consentimento estiver no status AWAITING_AUTHORISATION

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AWAITING_AUTHORISATION
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401 ou 403

### consents_api_extension-invalid-status-rejected_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure an extension cannot be done if consent is at REJECTED status

  Call the POST Consents Endpoint with expirationDateTime as current time + 2 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Set the Conformance Suite sleep for two minutes
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is REJECTED, and reason is CONSENT_MAX_DATE_REACHED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
  Expects 401, 403 or 422 ESTADO_CONSENTIMENTO_INVALIDO - If 422, validate Error Message

**Summary (PT):**

Garanta que uma extensão não possa ser feita se o consentimento estiver no status REJECTED

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 2 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Defina a Conformance Suite para aguardar por dois minutos
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é REJECTED, e o reason é CONSENT_MAX_DATE_REACHED
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401, 403 ou 422 ESTADO_CONSENTIMENTO_INVALIDO - Se 422, valide a Mensagem de Erro

### consents_api_extension-past-expiration_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure a consent extension cannot be done with a past date

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D-365,
  Expects 422  DATA_EXPIRACAO_INVALIDA - Validate Error Message

**Summary (PT):**

Garanta que uma extensão de consentimento não possa ser feita com uma data no passado

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D-365,
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro

### consents_api_extension-security_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure a consent cannot be extended if required headers are not sent

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and do not send the x-fapi-customer-ip-address header
  Expects 400 - Validate Error Message
  Call the POST Extends Endpoint with a Client Credentials Token
  Expects 401 or 403

**Summary (PT):**

Garanta que um consentimento não possa ser estendido se os headers obrigatórios não forem enviados

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365, e não envie o header x-fapi-customer-ip-address
  Espere 400 - Valide a mensagem de erro
  Chame o endpoint POST Extends com um Client Credentials Token
  Espere 401 ou 403

### consents_api_invalid-logged-user-extension_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure an extension cannot be done if a random logged user, which is not registered at the account holder, is sent on the consent extension

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and send the logged user or businessEntity field with a random value
  Expects 401 or 403

**Summary (PT):**

Garanta que uma extensão não possa ser feita se um usuário logado aleatório, que não está registrado no titular da conta, for enviado na extensão do consentimento

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365, e envie o campo logged user ou businessEntity com um valor aleatório
  Espere 401 ou 403

### consents_api_multiple-consents-extension-cond_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure a joint account cannot have consents extensions done. This test will only be executed if the field  Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents  is presented, otherwise it will be SKIPPED.

  Check if the fields Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents are present. If it is not the test should be SKIPPED, otherwise it will run other steps
  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 422 DEPENDE_MULTIPLA_ALCADA - Validate Error Message

**Summary (PT):**

Garanta que uma conta conjunta não possa ter extensões de consentimento. Este teste só será executado se o campo  Consent - Logged User CPF - Multiple Consents ou  Consent - Business Entity CNPJ - Multiple Consents  estiver presente, caso contrário será SKIPPED.

  Verifique se os campos Consent - Logged User CPF - Multiple Consents ou Consent - Business Entity CNPJ - Multiple Consents estão presentes. Se não estiverem, o teste deve ser SKIPPED, caso contrário ele executará as outras etapas
  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 422 DEPENDE_MULTIPLA_ALCADA - Valide a mensagem de erro

### consents_api_multiples-extensions_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure a consent can be extended multiple times

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+90, and all required headers
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as  D+180, and all required headers
  Expects 201 - Validate Response
  Call the POST Extends Endpoint without the expirationDateTime field
  Expects 201 - Validate Response
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there are three items on the data object and that the expirationDateTime for them are as requested previously and if totalPages and totalRecords are being sent

**Summary (PT):**

Garanta que um consentimento possa ser estendido múltiplas vezes

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+90, e todos os headers obrigatórios
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+180, e todos os headers obrigatórios
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends sem o campo expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há três itens no objeto data e que o expirationDateTime de cada um esteja conforme solicitado anteriormente e se totalPages e totalRecords estão sendo enviados

### consents_api_negative-extensions_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Ensure consent creation and extension follow business rules

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the GET Extends Endpoint
  Expects 200 - Validate Response and ensure an empty array is returned
  Call the POST Extends Endpoint with expirationDateTime as D+180
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as D+90
  Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
  Call the POST Extends Endpoint with expirationDateTime as D+180
  Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
  Call the POST Extends Endpoint with expirationDateTime as D+365
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as D+730
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as 2300-01-01T00:00:00Z
  Expects 201 - Validate Response
  Call the POST Extends Endpoint without expirationDateTime
  Expects 201 - Validate Response
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there are five items on the data object and that the expirationDateTime for them are as requested previously at the success responses, and that they are ordered in descending order by the request date (data[].requestDateTime). Therefore, the first item on the list will have the same expiration date as the current consent because it was the last renewal made.

**Summary (PT):**

Garanta que a criação e a extensão do consentimento sigam as regras de negócio

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta e garanta que um array vazio seja retornado
  Chame o endpoint POST Extends com expirationDateTime como D+180
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+90
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro
  Chame o endpoint POST Extends com expirationDateTime como D+180
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro
  Chame o endpoint POST Extends com expirationDateTime como D+365
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+730
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como 2300-01-01T00:00:00Z
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends sem o expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há cinco itens no objeto data e se o expirationDateTime para eles é o solicitado anteriormente nas respostas de sucesso, e se estão ordenados em ordem decrescente pela data da requisição (data[].requestDateTime). Portanto, o primeiro item da lista terá a mesma data de expiração do consentimento atual porque foi a última renovação feita.

### consents_api_delete_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Make sure that after consent has been deleted, no more tokens can be used or issued using a refresh token

  Creates a Consent with all of the existing permissions not sending the expirationDateTime Field
  Redirects the user
  Calls the Token endpoint using the authorization code flow
  Makes sure a valid access token has been created
  Calls the Protected Resource endpoint to make sure a valid access token has been created
  Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent - Expects a 204
  Calls the Consents API - Make sure Status is set to REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"
  Call the protected resource with the access token previously issued - expects a 401
  Call the token endpoint to issue a new access token using the refresh token - expects a 400

**Summary (PT):**

Garanta que, após o consentimento ser excluído, nenhum token possa mais ser usado ou emitido usando um refresh_token

  Crie um consentimento com todas as permissões existentes sem enviar o campo expirationDateTime
  Redirecione o usuário
  Chame o endpoint de Token usando o fluxo authorization_code
  Garanta que um token de acesso válido tenha sido criado
  Chame o endpoint de Protected Resource para garantir que um token de acesso válido tenha sido criado
  Chame a API DELETE Consents. Chame a API Consents com o consentimento inicialmente autorizado - Espere um 204
  Chame a API Consents - Garanta que o Status esteja definido como REJECTED. Garanta que rejectedBy esteja definido como USER. Garanta que Reason esteja definido como "CUSTOMER_MANUALLY_REVOKED"
  Chame o protected resource com o token de acesso emitido anteriormente - espere um 401
  Chame o endpoint de token para emitir um novo token de acesso usando o refresh_token - espere um 400

### consents_api_preflight_test-module_v3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### consents_api_negative_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Runs various negative tests

  Creates a Consent with only RESOURCES_READ permissions V3-3
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with only customers identification permission group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete credit card permission group ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 1 ("ACCOUNTS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete Limits & Credit Operations Contract Data permissions group ("ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with non-existent permission group 2 ("BAD_PERMISSION")
  Expects failure with a 400 Error
  Creates consent api V3-3 request for DateTime in the past
  Expects failure with a 422 - DATA_EXPIRACAO_INVALIDA Error
  Creates consent api V3-3 request for DateTime poorly formed.
  Expects failure with a 400 Error

**Summary (PT):**

Execute diversos testes negativos

  Crie um consentimento apenas com permissões RESOURCES_READ V3-3
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento apenas com o grupo de permissões de identificação de customers ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de credit card incompleto ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 1 ("ACCOUNTS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de Limits & Credit Operations Contract Data incompleto ("ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com um grupo de permissões inexistente 2 ("BAD_PERMISSION")
  Espere falha com um erro 400
  Crie uma requisição da consent api V3-3 para DateTime no passado
  Espere falha com um erro 422 - DATA_EXPIRACAO_INVALIDA
  Crie uma requisição da consent api V3-3 para DateTime mal formado.
  Espere falha com um erro 400

### consents_api_client-limits_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Validates that clients cannot obtain one another's consents

  Creates a Consent V3-3 with all of the existing permissions
  Calls the GET Consents V3-3 with the Consent ID that has been created
  Checks all of the fields sent on the consent API V3-3 are specification compliant
  Calls the Token endpoint using the 2nd client provided on the configuration file
  Calls the GET Consents V3-3 with the first Consent ID created
  Expects the test to return a 403 - Forbidden
  Calls the DELETE Consents V3-3 with the first Consent ID created, using the 2nd client
  Expects the test to return a 403 - Forbidden
  Calls the DELETE Consents V3-3 with the first Consent ID created, using the 1st client
  Expects success on the Delete 20x
  Calls the GET Consents V3-3 with the 1st Consent ID created
  Confirms that the Consent has been sent to a Rejected state

**Summary (PT):**

Valide que clientes não conseguem obter os consentimentos uns dos outros

  Crie um Consent V3-3 com todas as permissões existentes
  Chame a GET Consents V3-3 com o Consent ID que foi criado
  Verifique se todos os campos enviados na consent API V3-3 estão em conformidade com a especificação
  Chame o endpoint de Token usando o 2º cliente informado no arquivo de configuração
  Chame a GET Consents V3-3 com o primeiro Consent ID criado
  Espere que o teste retorne um 403 - Forbidden
  Chame a DELETE Consents V3-3 com o primeiro Consent ID criado, usando o 2º client
  Espere que o teste retorne um 403 - Forbidden
  Chame a DELETE Consents V3-3 com o primeiro Consent ID criado, usando o 1º client
  Espere êxito no Delete 20x
  Chame a GET Consents V3-3 com o 1º Consent ID criado
  Confirme que o consentimento foi enviado para o estado Rejected

### consents_api_permission-groups_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Validates that consent API V3-3 accepts all the consent groups. The test module will create a series of consent requests with valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

  Validates consent API V3-3 request for 'Personal Registration Data' permission group(s)
  Validates consent API V3-3 request for 'Personal Additional Information' permission group(s)
  Validates consent API V3-3 request for 'Business Registration Data' permission group(s)
  Validates consent API V3-3 request for 'Business Additional Information' permission group(s)
  Validates consent API V3-3 request for 'Accounts Balances' permission group(s)
  Validates consent API V3-3 request for 'Accounts Limits' permission group(s)
  Validates consent API V3-3 request for 'Credit Card Invoices' permission group(s)
  Validates consent API V3-3 request for 'Credit Operations' permission group(s)
  Validates consent API V3-3 request for 'Balances & Credit Card Limits' permission group(s)
  Validates consent API V3-3 request for 'Accounts Transactions' permission group(s)
  Validates consent API V3-3 request for 'Credit Card Limits' permission group(s)
  Validates consent API V3-3 request for 'Credit Card Transactions' permission group(s)
  Validates consent API V3-3 request for 'Investments' permission group(s)
  Validates consent API V3-3 request for 'Exchanges' permission group(s)

**Summary (PT):**

Valide que a consent API V3-3 aceita todos os grupos de consentimento. O módulo de teste criará uma série de requisições de consentimento com grupos de permissões válidos e espera, para cada uma delas, que um 201 seja retornado pelo servidor contendo apenas agrupamentos completos de permissões do pedido ou, em vez disso, uma resposta de erro 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES porque o servidor não suporta o grupo enviado. Para Credit Operation, Investments e Exchange, uma resposta 201 é sempre esperada.

  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Personal Registration Data'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Personal Additional Information'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Business Registration Data'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Business Additional Information'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Accounts Balances'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Accounts Limits'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Credit Card Invoices'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Credit Operations'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Balances & Credit Card Limits'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Accounts Transactions'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Credit Card Limits'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Credit Card Transactions'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Investments'
  Valide a requisição da consent API V3-3 para o(s) grupo(s) de permissão 'Exchanges'

### consents_api_expired-consent_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Consent will be created with a 3-minute expiry. The user will be sent to the authorization endpoint before the consent has expired. Conformance Suite will call the Consents API after the consent has expired to make sure the consent is marked as CONSENT_MAX_DATE_REACHED.

  Creates a Consent with all of the existing permissions and set expiration to be of 3 minutes
  Checks all of the fields sent on the consent API are specification compliant
  Expects a valid consent creation 201
  Redirect the User - He should accept the Consent
  Conformance Suite will be set to sleep for 3 minutes
  Call the Consents API for the authorized ConsentID
  Expect a success 200 - Make sure Status is set to REJECTED. Make sure rejectedBy is set to ASPSP. Make sure Reason is set to "CONSENT_MAX_DATE_REACHED"
  Calls the DELETE Consents Endpoints
  Expects 422 CONSENTIMENTO_EM_STATUS_REJEITADO - Validate Error Message

**Summary (PT):**

O consentimento será criado com expiração de 3 minutos. O usuário será enviado ao endpoint de autorização antes de o consentimento expirar. A Conformance Suite chamará a API Consents após o consentimento expirar para garantir que o consentimento esteja marcado como CONSENT_MAX_DATE_REACHED.

  Crie um consentimento com todas as permissões existentes e defina a expiração para 3 minutos
  Verifique se todos os campos enviados na API de consentimento estão em conformidade com a especificação
  Espere uma criação de consentimento válida 201
  Redirecione o usuário - Ele deve aceitar o consentimento
  A Conformance Suite será colocada para aguardar por 3 minutos
  Chame a API Consents para o ConsentID autorizado
  Espere um êxito 200 - Garanta que o Status esteja definido como REJECTED. Garanta que rejectedBy esteja definido como ASPSP. Garanta que Reason esteja definido como "CONSENT_MAX_DATE_REACHED"
  Chame os endpoints DELETE Consents
  Espere 422 CONSENTIMENTO_EM_STATUS_REJEITADO - Valide a mensagem de erro

### consents_api_bad-consents_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Validate that requests with incompatible consents return HTTP 400

  Calls the Token Endpoint using the consents scope v3
  Creates a Consent sending personal and business permissions together
  Expect 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Validate error message
  Creates a Consent without the x-fapi-interaction-id
  Expects 400 - Validate error message and verify that an x-fapi was sent back
  Creates a Consent with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message and verify that a valid x-fapi was sent back

**Summary (PT):**

Valide que requisições com consents incompatíveis retornem HTTP 400

  Chame o endpoint de Token usando o escopo consents v3
  Crie um consentimento enviando permissões personal e business juntas
  Espere 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Valide a mensagem de erro
  Crie um consentimento sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi foi devolvido
  Crie um consentimento com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi válido foi devolvido

### consents_api_revoked-aspsp_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Makes sure that the user can revoke its created consent inside the ASPSP.

  For this test, the Tester will have to manually revoke the created consent on the ASPSP platform while the server is set to poll the consent API.
  Creates a Consent with all of the existing permissions
  Expects a success - 201
  Redirect the user to authorize the consent
  Call the GET Consents API
  POLL the GET Consents API for 10 minutes, one call every 60 seconds.
  Continue Polling until the Consent Status reaches status REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"

**Summary (PT):**

Garanta que o usuário possa revogar o consentimento que criou dentro do ASPSP.

  Para este teste, o Testador terá que revogar manualmente o consentimento criado na plataforma do ASPSP enquanto o servidor estiver configurado para consultar a API Consents.
  Crie um consentimento com todas as permissões existentes
  Espere um êxito - 201
  Redirecione o usuário para autorizar o consentimento
  Chame a GET Consents API
  Consulte a API GET Consents por 10 minutos, uma chamada a cada 60 segundos.
  Continue consultando até que o Status do consentimento atinja o status REJECTED. Garanta que rejectedBy esteja definido como USER. Garanta que Reason esteja definido como "CUSTOMER_MANUALLY_REVOKED"

### consents_api_core_test-module_v3-3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.3.1 - Conformance Suite

**Test Plan:** consents_test-plan_v3-3-1

**Summary (EN):**

Validates the structure of all consent API resources V3-3

  Creates a Consent V3-3-1 with all of the existing permissions.
  Checks all of the fields sent on the consent API V3-3-1 are specification compliant
  Redirect the user to authorize the consent - Expect Successful Redirect
  Call the GET Consents API
  Expect a 200 - Make sure Consent is “AUTHORISED” - Validate all fields of the response

**Summary (PT):**

Valide a estrutura de todos os resources da API de consentimento V3-3

  Crie um Consent V3-3-1 com todas as permissões existentes.
  Verifique se todos os campos enviados na API de consentimento V3-3-1 estão em conformidade com a especificação
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame a GET Consents API
  Espere um 200 - Garanta que o consentimento esteja "AUTHORISED" - Valide todos os campos da resposta

### consents_api_alphanumeric_cnpj_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** consents-alphanumeric-cnpj_test-plan_v3-4-0

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

The account holder must be a legal entity (PJ) with an alphanumeric CNPJ containing both letters and numbers.

  Check that the brazilCnpj in the test configuration is an alphanumeric CNPJ: 12 characters that are digits or uppercase letters, with at least one letter, followed by 2 numeric check digits. Stop the test if it is missing, has numbers only or does not follow this pattern
  Perform a DCR on the provided authorization server
  Expect a successful registration granting the requested scopes
  Call POST /consents with the CNPJ configured in businessEntity and a determinate expirationDateTime
  Expect status 201
  Save the generated consentId
  Validate response
  Redirect the user to authorize the consent
  Call GET /consents/{consentId} with the saved consentId
  Expect status 200
  Validate the response and check if the status is AUTHORISED
  Call POST /consents/{consentId}/extends with the saved consentId, extending the consent to a later determinate expiration date
  Expect status 201
  Validate response
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

O titular da conta deve ser uma pessoa jurídica (PJ) com um CNPJ alfanumérico contendo letras e números.

  Verifique se o brazilCnpj da configuração do teste é um CNPJ alfanumérico: 12 caracteres que são dígitos ou letras maiúsculas, com pelo menos uma letra, seguidos de 2 dígitos verificadores numéricos. Interrompa o teste se ele estiver ausente, tiver apenas números ou não seguir esse padrão
  Realize um DCR no servidor de autorização fornecido
  Espere um registro bem-sucedido concedendo os scopes solicitados
  Chame POST /consents com o CNPJ configurado em businessEntity e uma expirationDateTime determinada
  Espere status 201
  Salve o consentId gerado
  Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame GET /consents/{consentId} com o consentId salvo
  Espere status 200
  Valide a resposta e verifique se o status é AUTHORISED
  Chame POST /consents/{consentId}/extends com o consentId salvo, estendendo o consentimento para uma data de expiração posterior determinada
  Espere status 201
  Valide a resposta
  Apague o client registrado

### consents_api_operational-limits_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

This test will make sure that the server will not limit access to Consents API V3 regardless of the number of calls done against it.

  Create a consent using the CPF and CNPJ provided for the Operational Limits tests. Send the permissions for either customer business or customer personal data, based on what has been provided on the test configuration
  Redirect the user to authorise the Consent with the customer and the created consent scopes- Expect a success on the redirect
  Call the GET Consents API 600 Times using the Authorized ConsentID
  Expect every one of the 600 calls to return a 200 - the response body is only validated on the first call

**Summary (PT):**

Este teste garantirá que o servidor não limitará o acesso à Consents API V3 independentemente do número de chamadas feitas contra ela.

  Crie um consentimento usando o CPF e o CNPJ fornecidos para os testes de Operational Limits. Envie as permissões de customer business ou customer personal data, com base no que foi fornecido na configuração do teste
  Redirecione o usuário para autorizar o consentimento com o customer e os scopes do consentimento criado - Espere o sucesso no redirecionamento
  Chame a API GET Consents 600 vezes usando o ConsentID autorizado
  Espere que cada uma das 600 chamadas retorne 200 - o corpo da resposta só é validado na primeira chamada

### consents_api_extension-core_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure a consent can be extended after it is created

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response - Validate the presence of the x-v header with version 3.4.0
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED - Validate the presence of the x-v header with version 3.4.0
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
  Expects 201 - Validate Response and check if statusUpdateDateTime is after the POST Extends request, and if expirationDateTime has been updated to the same expirationDateTime sent on the request - Validate the presence of the x-v header with version 3.4.0
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there is only one item on the data object  and that the expirationDateTime is as requested previously and if totalPages and totalRecords are being sent - Validate the presence of the x-v header with version 3.4.0
  Call the GET Consents Endpoint
  Expects 200 - Validate if the expirationDateTime is equal to D+365 - Validate the presence of the x-v header with version 3.4.0
  Set the Test to wait for 120 seconds
  Call the GET Resources Endpoint with the initially obtained Refresh Token
  Expects 200
  Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent
  Expects a 204 - Validate the presence of the x-v header with version 3.4.0

**Summary (PT):**

Garanta que um consentimento possa ser estendido após ser criado

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta - Valide a presença do header x-v com a versão 3.4.0
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED - Valide a presença do header x-v com a versão 3.4.0
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 201 - Valide a resposta e verifique se statusUpdateDateTime é posterior à requisição POST Extends, e se expirationDateTime foi atualizado para o mesmo expirationDateTime enviado na requisição - Valide a presença do header x-v com a versão 3.4.0
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há apenas um item no objeto data  e se o expirationDateTime é o solicitado anteriormente e se totalPages e totalRecords estão sendo enviados - Valide a presença do header x-v com a versão 3.4.0
  Chame o endpoint GET Consents
  Espere 200 - Valide se o expirationDateTime é igual a D+365 - Valide a presença do header x-v com a versão 3.4.0
  Defina o teste para aguardar por 120 segundos
  Chame o endpoint GET Resources com o Refresh Token obtido inicialmente
  Espere 200
  Chame a DELETE Consents API. Chame a Consents API com o consentimento inicialmente autorizado
  Espere 204 - Valide a presença do header x-v com a versão 3.4.0

### consents_api_extension-invalid-status_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure an extension cannot be done if consent is at AWAITING_AUTHORISATION status

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AWAITING_AUTHORISATION
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 401 or 403

**Summary (PT):**

Garanta que uma extensão não possa ser feita se o consentimento estiver no status AWAITING_AUTHORISATION

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AWAITING_AUTHORISATION
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401 ou 403

### consents_api_extension-invalid-status-rejected_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure an extension cannot be done if consent is at REJECTED status

  Call the POST Consents Endpoint with expirationDateTime as current time + 2 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Set the Conformance Suite sleep for two minutes
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is REJECTED, and reason is CONSENT_MAX_DATE_REACHED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
  Expects 401, 403 or 422 ESTADO_CONSENTIMENTO_INVALIDO - If 422, validate Error Message

**Summary (PT):**

Garanta que uma extensão não possa ser feita se o consentimento estiver no status REJECTED

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 2 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Defina a Conformance Suite para aguardar por dois minutos
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é REJECTED, e o reason é CONSENT_MAX_DATE_REACHED
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401, 403 ou 422 ESTADO_CONSENTIMENTO_INVALIDO - Se 422, valide a Mensagem de Erro

### consents_api_extension-past-expiration_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure a consent extension cannot be done with a past date

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D-365,
  Expects 422  DATA_EXPIRACAO_INVALIDA - Validate Error Message

**Summary (PT):**

Garanta que uma extensão de consentimento não possa ser feita com uma data no passado

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D-365,
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro

### consents_api_extension-security_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure a consent cannot be extended if required headers are not sent

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and do not send the x-fapi-customer-ip-address header
  Expects 400 - Validate Error Message
  Call the POST Extends Endpoint with a Client Credentials Token
  Expects 401 or 403

**Summary (PT):**

Garanta que um consentimento não possa ser estendido se os headers obrigatórios não forem enviados

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365, e não envie o header x-fapi-customer-ip-address
  Espere 400 - Valide a mensagem de erro
  Chame o endpoint POST Extends com um Client Credentials Token
  Espere 401 ou 403

### consents_api_invalid-logged-user-extension_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure an extension cannot be done if a random logged user, which is not registered at the account holder, is sent on the consent extension

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+365, and send the logged user or businessEntity field with a random value
  Expects 401 or 403

**Summary (PT):**

Garanta que uma extensão não possa ser feita se um usuário logado aleatório, que não está registrado no titular da conta, for enviado na extensão do consentimento

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365, e envie o campo logged user ou businessEntity com um valor aleatório
  Espere 401 ou 403

### consents_api_multiple-consents-extension-cond_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure a joint account cannot have consents extensions done. This test will only be executed if the field  Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents  is presented, otherwise it will be SKIPPED.

  Check if the fields Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents are present. If it is not the test should be SKIPPED, otherwise it will run other steps
  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 422 DEPENDE_MULTIPLA_ALCADA - Validate Error Message

**Summary (PT):**

Garanta que uma conta conjunta não possa ter extensões de consentimento. Este teste só será executado se o campo  Consent - Logged User CPF - Multiple Consents ou  Consent - Business Entity CNPJ - Multiple Consents  estiver presente, caso contrário será SKIPPED.

  Verifique se os campos Consent - Logged User CPF - Multiple Consents ou Consent - Business Entity CNPJ - Multiple Consents estão presentes. Se não estiverem, o teste deve ser SKIPPED, caso contrário ele executará as outras etapas
  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 422 DEPENDE_MULTIPLA_ALCADA - Valide a mensagem de erro

### consents_api_multiples-extensions_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure a consent can be extended multiple times

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the POST Extends Endpoint with expirationDateTime as  D+90, and all required headers
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as  D+180, and all required headers
  Expects 201 - Validate Response
  Call the POST Extends Endpoint without the expirationDateTime field
  Expects 201 - Validate Response
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there are three items on the data object and that the expirationDateTime for them are as requested previously and if totalPages and totalRecords are being sent

**Summary (PT):**

Garanta que um consentimento possa ser estendido múltiplas vezes

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint POST Extends com expirationDateTime como D+90, e todos os headers obrigatórios
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+180, e todos os headers obrigatórios
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends sem o campo expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há três itens no objeto data e que o expirationDateTime de cada um esteja conforme solicitado anteriormente e se totalPages e totalRecords estão sendo enviados

### consents_api_negative-extensions_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure consent creation and extension follow business rules

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Redirect the user to authorize the consent
  Call the POST Token Endpoint Using the Authorization Code Grant
  Expects 200 - Validate if the refresh token sent back is not JWT
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AUTHORISED
  Call the GET Extends Endpoint
  Expects 200 - Validate Response and ensure an empty array is returned
  Call the POST Extends Endpoint with expirationDateTime as D+180
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as D+90
  Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
  Call the POST Extends Endpoint with expirationDateTime as D+180
  Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
  Call the POST Extends Endpoint with expirationDateTime as D+365
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as D+730
  Expects 201 - Validate Response
  Call the POST Extends Endpoint with expirationDateTime as 2300-01-01T00:00:00Z
  Expects 201 - Validate Response
  Call the POST Extends Endpoint without expirationDateTime
  Expects 201 - Validate Response
  Call the GET Extends Endpoint
  Expects 200 - Validate Response, check if there are five items on the data object and that the expirationDateTime for them are as requested previously at the success responses, and that they are ordered in descending order by the request date (data[].requestDateTime). Therefore, the first item on the list will have the same expiration date as the current consent because it was the last renewal made.

**Summary (PT):**

Garanta que a criação e a extensão do consentimento sigam as regras de negócio

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint POST Token usando o grant Authorization Code
  Espere 200 - Valide se o refresh token devolvido não é JWT
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AUTHORISED
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta e garanta que um array vazio seja retornado
  Chame o endpoint POST Extends com expirationDateTime como D+180
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+90
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro
  Chame o endpoint POST Extends com expirationDateTime como D+180
  Espere 422 DATA_EXPIRACAO_INVALIDA - Valide a mensagem de erro
  Chame o endpoint POST Extends com expirationDateTime como D+365
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como D+730
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends com expirationDateTime como 2300-01-01T00:00:00Z
  Espere 201 - Valide a resposta
  Chame o endpoint POST Extends sem o expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Extends
  Espere 200 - Valide a resposta, verifique se há cinco itens no objeto data e se o expirationDateTime para eles é o solicitado anteriormente nas respostas de sucesso, e se estão ordenados em ordem decrescente pela data da requisição (data[].requestDateTime). Portanto, o primeiro item da lista terá a mesma data de expiração do consentimento atual porque foi a última renovação feita.

### consents_api_optimised-journey-not-offered_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Ensure that an institution that does not offer the Optimised Journey refuses any consent carrying isLinked = true, whatever the permission set.

  This module runs when 'Consents - Offers Optimised Journey' is set to False on the test configuration. It is skipped when the field is set to True
  Call POST /consents with a permission set that is valid for a consent but not for the Optimised Journey ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ"), sending isLinked = true
  Expect 422 - reason = COMBINACAO_PERMISSOES_INCORRETA
  Call POST /consents with the complete set of the accounts permission group, which is the valid set for the Optimised Journey ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), sending isLinked = true
  Expect 422 - reason = COMBINACAO_PERMISSOES_INCORRETA

**Summary (PT):**

Garanta que uma instituição que não oferece a Jornada Otimizada recuse qualquer consentimento com isLinked = true, qualquer que seja o conjunto de permissões.

  Este módulo roda quando 'Consents - Offers Optimised Journey' estiver definido como False no formulário de configuração. Ele é ignorado quando o campo estiver definido como True
  Chame POST /consents com um conjunto de permissões válido para um consentimento, mas não para a Jornada Otimizada ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ"), enviando isLinked = true
  Espere 422 - reason = COMBINACAO_PERMISSOES_INCORRETA
  Chame POST /consents com o conjunto completo do grupo de permissões de contas, que é o conjunto válido para a Jornada Otimizada ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), enviando isLinked = true
  Espere 422 - reason = COMBINACAO_PERMISSOES_INCORRETA

### consents_api_delete_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Make sure that after consent has been deleted, no more tokens can be used or issued using a refresh token

  Creates a Consent with all of the existing permissions not sending the expirationDateTime Field
  Redirects the user
  Calls the Token endpoint using the authorization code flow
  Makes sure a valid access token has been created
  Calls the Protected Resource endpoint to make sure a valid access token has been created
  Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent - Expects a 204
  Calls the Consents API - Make sure Status is set to REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"
  Call the protected resource with the access token previously issued - expects a 401
  Call the token endpoint to issue a new access token using the refresh token - expects a 400

**Summary (PT):**

Garanta que, após o consentimento ser excluído, nenhum token possa mais ser usado ou emitido usando um refresh_token

  Crie um consentimento com todas as permissões existentes sem enviar o campo expirationDateTime
  Redirecione o usuário
  Chame o endpoint de Token usando o fluxo authorization_code
  Garanta que um token de acesso válido tenha sido criado
  Chame o endpoint de Protected Resource para garantir que um token de acesso válido tenha sido criado
  Chame a API DELETE Consents. Chame a API Consents com o consentimento inicialmente autorizado - Espere um 204
  Chame a API Consents - Garanta que o Status esteja definido como REJECTED. Garanta que rejectedBy esteja definido como USER. Garanta que Reason esteja definido como "CUSTOMER_MANUALLY_REVOKED"
  Chame o protected resource com o token de acesso emitido anteriormente - espere um 401
  Chame o endpoint de token para emitir um novo token de acesso usando o refresh_token - espere um 400

### consents_api_preflight_test-module_v3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### consents_api_negative_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Runs various negative tests

  Creates a Consent with only RESOURCES_READ permissions V3
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with only customers identification permission group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete credit card permission group ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 1 ("ACCOUNTS_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete account permission group 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with incomplete Limits & Credit Operations Contract Data permissions group ("ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
  Creates consent with non-existent permission group 2 ("BAD_PERMISSION")
  Expects failure with a 400 Error
  Creates consent api V3 request for DateTime in the past
  Expects failure with a 422 - DATA_EXPIRACAO_INVALIDA Error
  Creates consent api V3 request for DateTime poorly formed.
  Expects failure with a 400 Error

**Summary (PT):**

Execute diversos testes negativos

  Crie um consentimento apenas com permissões RESOURCES_READ V3
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento apenas com o grupo de permissões de identificação de customers ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de credit card incompleto ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 1 ("ACCOUNTS_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de account incompleto 2 ("ACCOUNTS_READ","RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com o grupo de permissões de Limits & Credit Operations Contract Data incompleto ("ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
  Espere falha com 422 COMBINACAO_PERMISSOES_INCORRETA - Valide a mensagem de erro
  Crie o consentimento com um grupo de permissões inexistente 2 ("BAD_PERMISSION")
  Espere falha com um erro 400
  Crie uma requisição da consent api V3 para DateTime no passado
  Espere falha com um erro 422 - DATA_EXPIRACAO_INVALIDA
  Crie uma requisição da consent api V3 para DateTime mal formado.
  Espere falha com um erro 400

### consents_api_client-limits_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Validates that clients cannot obtain one another's consents

  Creates a Consent V3 with all of the existing permissions
  Calls the GET Consents V3 with the Consent ID that has been created
  Checks all of the fields sent on the consent API V3 are specification compliant
  Calls the Token endpoint using the 2nd client provided on the configuration file
  Calls the GET Consents V3 with the first Consent ID created
  Expects the test to return a 403 - Forbidden
  Calls the DELETE Consents V3 with the first Consent ID created, using the 2nd client
  Expects the test to return a 403 - Forbidden
  Calls the DELETE Consents V3 with the first Consent ID created, using the 1st client
  Expects success on the Delete 20x
  Calls the GET Consents V3 with the 1st Consent ID created
  Confirms that the Consent has been sent to a Rejected state

**Summary (PT):**

Valide que clientes não conseguem obter os consentimentos uns dos outros

  Crie um Consent V3 com todas as permissões existentes
  Chame a GET Consents V3 com o Consent ID que foi criado
  Verifique se todos os campos enviados na API de consentimento V3 estão em conformidade com a especificação
  Chame o endpoint de Token usando o 2º cliente informado no arquivo de configuração
  Chame a GET Consents V3 com o primeiro Consent ID criado
  Espere que o teste retorne um 403 - Forbidden
  Chame o DELETE Consents V3 com o primeiro Consent ID criado, usando o 2º client
  Espere que o teste retorne um 403 - Forbidden
  Chame o DELETE Consents V3 com o primeiro Consent ID criado, usando o 1º client
  Espere êxito no Delete 20x
  Chame a GET Consents V3 com o 1º Consent ID criado
  Confirme que o consentimento foi enviado para o estado Rejected

### consents_api_permission-groups_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Validates that consent API V3 accepts all the consent groups. The test module will create a series of consent requests with valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

  Validates consent API V3 request for 'Personal Registration Data' permission group(s)
  Validates consent API V3 request for 'Personal Additional Information' permission group(s)
  Validates consent API V3 request for 'Business Registration Data' permission group(s)
  Validates consent API V3 request for 'Business Additional Information' permission group(s)
  Validates consent API V3 request for 'Accounts Balances' permission group(s)
  Validates consent API V3 request for 'Accounts Limits' permission group(s)
  Validates consent API V3 request for 'Credit Card Invoices' permission group(s)
  Validates consent API V3 request for 'Credit Operations' permission group(s)
  Validates consent API V3 request for 'Balances & Credit Card Limits' permission group(s)
  Validates consent API V3 request for 'Accounts Transactions' permission group(s)
  Validates consent API V3 request for 'Credit Card Limits' permission group(s)
  Validates consent API V3 request for 'Credit Card Transactions' permission group(s)
  Validates consent API V3 request for 'Investments' permission group(s)
  Validates consent API V3 request for 'Exchanges' permission group(s)

**Summary (PT):**

Valide que a consent API V3 aceita todos os grupos de consentimento. O módulo de teste criará uma série de requisições de consentimento com grupos de permissões válidos e espera, para cada uma delas, que um 201 seja retornado pelo servidor contendo apenas agrupamentos completos de permissões do pedido ou, em vez disso, uma resposta de erro 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES porque o servidor não suporta o grupo enviado. Para Credit Operation, Investments e Exchange, uma resposta 201 é sempre esperada.

  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Personal Registration Data'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Personal Additional Information'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Business Registration Data'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Business Additional Information'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Accounts Balances'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Accounts Limits'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Credit Card Invoices'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Credit Operations'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Balances & Credit Card Limits'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Accounts Transactions'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Credit Card Limits'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Credit Card Transactions'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Investments'
  Valide a requisição da consent API V3 para o(s) grupo(s) de permissão 'Exchanges'

### consents_api_expired-consent_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Consent will be created with a 3-minute expiry. The user will be sent to the authorization endpoint before the consent has expired. Conformance Suite will call the Consents API after the consent has expired to make sure the consent is marked as CONSENT_MAX_DATE_REACHED.

  Creates a Consent with all of the existing permissions and set expiration to be of 3 minutes
  Checks all of the fields sent on the consent API are specification compliant
  Expects a valid consent creation 201
  Redirect the User - He should accept the Consent
  Conformance Suite will be set to sleep for 3 minutes
  Call the Consents API for the authorized ConsentID
  Expect a success 200 - Make sure Status is set to REJECTED. Make sure rejectedBy is set to ASPSP. Make sure Reason is set to "CONSENT_MAX_DATE_REACHED"
  Calls the DELETE Consents Endpoints
  Expects 422 CONSENTIMENTO_EM_STATUS_REJEITADO - Validate Error Message

**Summary (PT):**

O consentimento será criado com expiração de 3 minutos. O usuário será enviado ao endpoint de autorização antes de o consentimento expirar. A Conformance Suite chamará a API Consents após o consentimento expirar para garantir que o consentimento esteja marcado como CONSENT_MAX_DATE_REACHED.

  Crie um consentimento com todas as permissões existentes e defina a expiração para 3 minutos
  Verifique se todos os campos enviados na API de consentimento estão em conformidade com a especificação
  Espere uma criação de consentimento válida 201
  Redirecione o usuário - Ele deve aceitar o consentimento
  A Conformance Suite será colocada para aguardar por 3 minutos
  Chame a API Consents para o ConsentID autorizado
  Espere um êxito 200 - Garanta que o Status esteja definido como REJECTED. Garanta que rejectedBy esteja definido como ASPSP. Garanta que Reason esteja definido como "CONSENT_MAX_DATE_REACHED"
  Chame os endpoints DELETE Consents
  Espere 422 CONSENTIMENTO_EM_STATUS_REJEITADO - Valide a mensagem de erro

### consents_api_bad-consents_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Validate that requests with incompatible consents return HTTP 400

  Calls the Token Endpoint using the consents scope v3
  Creates a Consent sending personal and business permissions together
  Expect 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Validate error message
  Creates a Consent without the x-fapi-interaction-id
  Expects 400 - Validate error message and verify that an x-fapi was sent back
  Creates a Consent with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message and verify that a valid x-fapi was sent back

**Summary (PT):**

Valide que requisições com consents incompatíveis retornem HTTP 400

  Chame o endpoint de Token usando o escopo consents v3
  Crie um consentimento enviando permissões personal e business juntas
  Espere 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Valide a mensagem de erro
  Crie um consentimento sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi foi devolvido
  Crie um consentimento com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi válido foi devolvido

### consents_api_revoked-aspsp_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Makes sure that the user can revoke its created consent inside the ASPSP.

  For this test, the Tester will have to manually revoke the created consent on the ASPSP platform while the server is set to poll the consent API.
  Creates a Consent with all of the existing permissions
  Expects a success - 201
  Redirect the user to authorize the consent
  Call the GET Consents API
  POLL the GET Consents API for 10 minutes, one call every 60 seconds.
  Continue Polling until the Consent Status reaches status REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"

**Summary (PT):**

Garanta que o usuário possa revogar o consentimento que criou dentro do ASPSP.

  Para este teste, o Testador terá que revogar manualmente o consentimento criado na plataforma do ASPSP enquanto o servidor estiver configurado para consultar a API Consents.
  Crie um consentimento com todas as permissões existentes
  Espere um êxito - 201
  Redirecione o usuário para autorizar o consentimento
  Chame a GET Consents API
  Consulte a API GET Consents por 10 minutos, uma chamada a cada 60 segundos.
  Continue consultando até que o Status do consentimento atinja o status REJECTED. Garanta que rejectedBy esteja definido como USER. Garanta que Reason esteja definido como "CUSTOMER_MANUALLY_REVOKED"

### consents_api_core_test-module_v3-4-0

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Consents API - v3.4.0 - Conformance Suite

**Test Plan:** consents_test-plan_v3-4-0

**Summary (EN):**

Validates the structure of all consent API resources V3

  Creates a Consent V3 with all of the existing permissions, sending the optional loggedUser.name field with the value provided in the test configuration.
  Expects a 201 - the consent must be created with the optional field present in the request
  Checks all of the fields sent on the consent API V3 are specification compliant
  Redirect the user to authorize the consent - Expect Successful Redirect
  Call the GET Consents API
  Expect a 200 - Make sure Consent is “AUTHORISED” - Validate all fields of the response

**Summary (PT):**

Valide a estrutura de todos os recursos da consent API V3

  Crie um Consent V3 com todas as permissões existentes, enviando o campo opcional loggedUser.name com o valor informado no formulário de configuração.
  Espere 201 - o consentimento deve ser criado com o campo opcional presente na requisição
  Verifique se todos os campos enviados na API de consentimento V3 estão em conformidade com a especificação
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame a GET Consents API
  Espere um 200 - Garanta que o consentimento esteja "AUTHORISED" - Valide todos os campos da resposta

### consents_api_preflight_test-module_v3

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

**Summary (EN):** Pre-flight checks will validate the mTLS certificate before requesting an access token using the Directory client_id provided in the test configuration. An SSA will be generated using the Open Banking Brasil Directory. Finally, a check of mandatory fields will be made

**Summary (PT):** As verificações de pre-flight vão validar o certificado mTLS antes de solicitar um access token usando o client_id do diretório fornecido na configuração do teste. Uma SSA será gerada usando o diretório do Open Banking Brasil. Por fim, será feita uma verificação dos campos obrigatórios

### resources_api_operational-limits_test-module_v3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

**Summary (EN):**

This test will generate two different consent requests and call the resources API 450 times for each created consent

  Make sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test has been provided
  Using the client_id for OL and the CPF/CNPJ for OL create a Consent Request sending either business or customer permissions, depending on what has been provided on the test plan configuration - Expect Server to return a 201 - Save ConsentID (1)
  Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
  With the authorized consent id (1), call the GET Resources once - Expect a 200 or 202. If the response was 202, the resource will polled again (maximum 4 times) after 30 second pause until receiving 200
  With the authorized consent id (1), call the GET Resources API 449 Times - Expect a 200 on all requests
  Using the client_id for OL and the CPF/CNPJ for OL create a Consent Request sending either business or customer permissions, depending on what has been provided on the test plan configuration - Expect Server to return a 201 - Save ConsentID (2)
  Redirect User to authorize the Created Consent - Expect a successful authorization
  With the authorized consent id (2), call the GET Resources once - Expect a 200 or 202. If the response was 202, the resource will polled again (maximum 4 times) after 30 second pause until receiving 200
  With the authorized consent id (2), call the GET Resources API 449 Times - Expect a 200 on all requests

**Summary (PT):**

Este teste gerará duas solicitações de consentimento diferentes e chamará a API de resources 450 vezes para cada consentimento criado

  Garanta que os campos "Client_id for Operational Limits Test" (client_id para OL) e pelo menos o CPF for Operational Limits (CPF para OL) tenham sido fornecidos
  Usando o client_id para OL e o CPF/CNPJ para OL, crie uma Solicitação de Consentimento enviando permissões business ou customer, dependendo do que foi fornecido na configuração do plano de teste - Espere que o Servidor retorne 201 - Salve o ConsentID (1)
  Retorne sucesso se a resposta do consentimento for um 201 contendo todas as permissões exigidas no escopo do teste. Retorne aviso e encerre o teste se a requisição de consentimento retornar um 422 ou um 201 sem Permission para este teste específico.
  Com o consent id autorizado (1), chame a GET Resources uma vez - Espere 200 ou 202. Se a resposta foi 202, o resource será consultado novamente (no máximo 4 vezes) após uma pausa de 30 segundos até receber 200
  Com o consent id autorizado (1), chame a API GET Resources 449 vezes - Espere 200 em todas as requisições
  Usando o client_id para OL e o CPF/CNPJ para OL, crie uma Solicitação de Consentimento enviando permissões business ou customer, dependendo do que foi fornecido na configuração do plano de teste - Espere que o Servidor retorne 201 - Salve o ConsentID (2)
  Redirecione o usuário para autorizar o consentimento criado - Espere uma autorização bem-sucedida
  Com o consent id autorizado (2), chame a GET Resources uma vez - Espere 200 ou 202. Se a resposta foi 202, o resource será consultado novamente (no máximo 4 vezes) após uma pausa de 30 segundos até receber 200
  Com o consent id autorizado (2), chame a API GET Resources 449 vezes - Espere 200 em todas as requisições

### resources_api_200-customer-data_test-module_v3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

**Summary (EN):**

Validates correct response when only requesting customer data permissions

  Creates a Consent with either the customer personal or business permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Expects a success 201 - Expects a success on Redirect as well
  Calls GET Resources API V3
  Expects a 200 response with empty data object

**Summary (PT):**

Valide a resposta correta ao solicitar apenas permissões de dados de cliente

  Crie um Consentimento com as permissões de cliente personal ou business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere sucesso 201 - Espere sucesso no redirecionamento também
  Chame a API GET Resources V3
  Espere uma resposta 200 com objeto data vazio

### resources_api_core_test-module_v3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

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

### resources_api_x-fapi_test-module_v3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

**Summary (EN):**

Test will ensure that the x-fapi-interaction-id is required at the request

  Call the POST Consents endpoint with the Customers API Permission Group
  Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to Authorize the Consent - Expect a successful redirect
  Call the GET Consents endpoint
  Expects 200 - Validate response and ensure status is AUTHORISED
  Call the GET Resources Endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET Resources Endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message
  Call the GET Resources Endpoint with the x-fapi-interaction-id
  Expects 200 or 202 - Validate response
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned
  Expects 200 - Validate response

**Summary (PT):**

O teste vai garantir que o x-fapi-interaction-id seja obrigatório na requisição

  Chame o endpoint POST Consents com o grupo de permissões da API Customers
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET Consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o Endpoint GET Resources sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o Endpoint GET Resources com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro
  Chame o Endpoint GET Resources com o x-fapi-interaction-id
  Espere 200 ou 202 - Valide a resposta
  Se um 202 for retornado:
  Comece a consultar por até 5 minutos até que o status 200 seja retornado
  Espere 200 - Valide a resposta

### resources_api_unavailable_test-module_v3-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** Resources API - v3.1.0 - Conformance Suite

**Test Plan:** resources_test-plan_v3-1

**Summary (EN):**

Validates that the server has correctly implemented the expected behaviour for temporarily blocked resources

  Creates a CONSENT with all the existing permissions including either business or personal data, depending on what has been provided on the test configuration
  Expects a Success 201
  Redirect the user to authorize the CONSENT - Redirect URI must contain all phase 2 scopes
  Expect a Successful authorization with an authorization code created
  POLL the GET RESOURCES API with the authorized consent for 10 minutes - Refresh Token to be called each 3 minutes
  Continue pooling until AT LEAST one Resource returned and is on the state TEMPORARILY_UNAVAILABLE/UNAVAILABLE
  Evaluate which Resource is on the TEMPORARILY_UNAVAILABLE/UNAVAILABLE state, fetch the resource id, create the base request URI for said resource
  Call either the CONTRACTS or the ACCOUNTS list API for this Resource
  Expect a 200 - Make sure the Server returns a 200 without that TEMPORARILY_UNAVAILABLE/UNAVAILABLE resource on it's list
  Depending on the unavailable resource, call one of the following APIs depending: (1) /contracts/{contractId}/warranties for credit operations, (2) /accounts/{creditCardAccountId}/bills for credit cards, or (3) /accounts/{accountId}/balances for accounts
  Expect a 403 - Validate that the field response.errors.code is STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE/STATUS_RESOURCE_UNAVAILABLE

**Summary (PT):**

Valide que o servidor implementou corretamente o comportamento esperado para recursos temporariamente bloqueados

  Crie um consentimento com todas as permissões existentes incluindo dados business ou personal, dependendo do que foi fornecido na configuração do teste
  Espere um Sucesso 201
  Redirecione o usuário para autorizar o consentimento - A URI de redirecionamento deve conter todos os scopes da fase 2
  Espere uma autorização bem-sucedida com um authorization code criado
  Consulte a API GET RESOURCES com o consentimento autorizado por 10 minutos - O Refresh Token deve ser chamado a cada 3 minutos
  Continue consultando até que PELO MENOS um Resource seja retornado e esteja no estado TEMPORARILY_UNAVAILABLE/UNAVAILABLE
  Avalie qual Resource está no estado TEMPORARILY_UNAVAILABLE/UNAVAILABLE, obtenha o resource id, crie a URI base da requisição para o referido resource
  Chame a API de lista de CONTRACTS ou de ACCOUNTS para este Resource
  Espere 200 - Garanta que o Servidor retorne 200 sem aquele resource TEMPORARILY_UNAVAILABLE/UNAVAILABLE em sua lista
  Dependendo do resource indisponível, chame uma das seguintes APIs: (1) /contracts/{contractId}/warranties para operações de crédito, (2) /accounts/{creditCardAccountId}/bills para cartões de crédito, ou (3) /accounts/{accountId}/balances para contas
  Espere 403 - Valide que o campo response.errors.code é STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE/STATUS_RESOURCE_UNAVAILABLE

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
