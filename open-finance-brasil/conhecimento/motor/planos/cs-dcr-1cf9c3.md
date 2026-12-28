# CS-DCR

Fonte: `wiki/uploads/1f569dde34a009d3f81cdc056774d1ee/CS-DCR.xlsx`

## Catalog

| DCR Tests |  |  |  |  |  |  |

### dcr_api_fvp-brcac-ae-support_test-module

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - Automatic FVP Homologation - Conformance Suite

**Test Plan:** dcr-fvp-homologation_test-plan

**Summary (EN):**

This test uses two certificates provided in the test configuration, both issued from the same Software Statement, one of the current BRCAC format and one of the ICP-Brasil AE family. Make sure that there isn't already a registered client for that Software Statement before executing the test.

This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement

Test Behaviour:

  Perform a DCR against the target Server using the current BRCAC
  Expect a success 201 - First client_id (1) created for this set of credentials
  Request an access token with the first client_id (1) using the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
  Using the current BRCAC obtain a new SSA from the participant directory
  Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA - Expect a success
  Unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
  Perform a DCR against the target Server using the AE BRCAC
  Expect a success 201 - Second client_id (2) created
  Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Unregister the second client_id (2) - Expect a success
  If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning

**Summary (PT):**

Este teste usa dois certificados fornecidos na configuração do teste, ambos emitidos a partir do mesmo Software Statement, um no formato BRCAC atual e um da família ICP-Brasil AE. Garanta que já não exista um cliente registrado para esse Software Statement antes de executar o teste

Este teste garantirá que o servidor testado aceite tanto o BRCAC atual quanto o BRCAC emitido sob o novo perfil ICP-Brasil AE, ambos emitidos para o mesmo Software Statement

Comportamento do teste:

  Execute um DCR contra o servidor alvo usando o BRCAC atual
  Espere um sucesso 201 - Primeiro client_id (1) criado para este conjunto de credenciais
  Solicite um access token com o primeiro client_id (1) usando o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, chame a Registration API com GET para o primeiro client_id (1) - Espere um sucesso e valide a resposta
  Usando o BRCAC atual, obtenha uma nova SSA do diretório de participantes
  Usando o BRCAC AE, chame a Registration API com PUT para o primeiro client_id (1), enviando a nova SSA - Espere um sucesso
  Cancele o registro do primeiro client_id (1), deixando o Software Statement sem cliente registrado - Espere um sucesso
  Execute um DCR contra o servidor alvo usando o BRCAC AE
  Espere um sucesso 201 - Segundo client_id (2) criado
  Solicite um access token com o segundo client_id (2) usando o BRCAC AE e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Cancele o registro do segundo client_id (2) - Espere um sucesso
  Se o cancelamento do registro de um cliente com o BRCAC AE falhar, cancele o registro novamente usando o BRCAC atual para que nenhum cliente fique registrado - a falha com o AE continua sendo reportada, e uma nova falha é reportada como aviso

### dcr_api_brcac-ae-support_test-module

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - BRCAC AE 2027 - Conformance Suite

**Test Plan:** dcr-brcac-new_test-plan

**Summary (EN):**

This test uses two hardcoded certificates issued from the Software Statement with ID 10120340-3318-4baf-99e2-0b56729c4ab2, one of the current BRCAC format and one of the ICP-Brasil AE family. As this Software is used on other tests, make sure that there isn't already a registered client for this software before executing the test.

This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement

Test Behaviour:

  Perform a DCR against the target Server using the current BRCAC
  Expect a success 201 - First client_id (1) created for this set of credentials
  Request an access token with the first client_id (1) using the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
  Using the AE BRCAC obtain a new SSA from the participant directory
  Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA - Expect a success
  Unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
  Perform a DCR against the target Server using the AE BRCAC
  Expect a success 201 - Second client_id (2) created
  Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Unregister the second client_id (2) - Expect a success

**Summary (PT):**

Este teste usa dois certificados fixos no código emitidos a partir do Software Statement com ID 10120340-3318-4baf-99e2-0b56729c4ab2, um no formato BRCAC atual e um da família ICP-Brasil AE. Como este Software é usado em outros testes, garanta que já não exista um cliente registrado para este software antes de executar o teste

Este teste garantirá que o servidor testado aceite tanto o BRCAC atual quanto o BRCAC emitido sob o novo perfil ICP-Brasil AE, ambos emitidos para o mesmo Software Statement

Comportamento do teste:

  Execute um DCR contra o servidor alvo usando o BRCAC atual
  Espere um sucesso 201 - Primeiro client_id (1) criado para este conjunto de credenciais
  Solicite um access token com o primeiro client_id (1) usando o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, chame a Registration API com GET para o primeiro client_id (1) - Espere um sucesso e valide a resposta
  Usando o BRCAC AE, obtenha uma nova SSA do diretório de participantes
  Usando o BRCAC AE, chame a Registration API com PUT para o primeiro client_id (1), enviando a nova SSA - Espere um sucesso
  Cancele o registro do primeiro client_id (1), deixando o Software Statement sem cliente registrado - Espere um sucesso
  Execute um DCR contra o servidor alvo usando o BRCAC AE
  Espere um sucesso 201 - Segundo client_id (2) criado
  Solicite um access token com o segundo client_id (2) usando o BRCAC AE e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Cancele o registro do segundo client_id (2) - Espere um sucesso

### dcr_api_dados_unauthorized-client_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - DADOS Role - Conformance Suite

**Test Plan:** dcr-dados_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil sandbox directory (using a hardcoded client that has the PAGTO role), verifies (in several different ways) that it is not possible to obtain a client with the 'resources' scope granted and that a client credentials grant requesting the 'resources' scope fails with an 'invalid_scope' error. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing. Note also that the Brazil DCR spec says the PAGTO role should get access to the resources role; this is incorrect as per https://github.com/OpenBanking-Brasil/specs-seguranca/issues/212

  Using a hardcoded client with only the PAGTO role, retrieves from the directory its SSA
  Performs a DCR on the provided authorization server passing the parameter dados related scopes -> Can either expect a 400 or, if it resulted in a client being created, make sure that the server did not grant the resources scope.
  Performs a DCR on the provided authorization server without providing the scope parameter -> Make sure that the server did not grant any dados scope.
  Performs a PUT on the registration endpoint trying to add the resources scope -> Can either expect a success, making sure that the server did not grant the resources scope.
  Or a 400 error.
  Tries using client credentials grant to obtain an access token with dados scope -> expects a 400 return
  DELETEs the registered client from the authorization server

**Summary (PT):**

Obtenha um software statement do diretório do sandbox do Brasil (usando um cliente fixo no código que possui o papel PAGTO), verifique (de várias formas diferentes) que não é possível obter um cliente com o escopo 'resources' concedido e que um grant client credentials solicitando o escopo 'resources' falha com um erro 'invalid_scope'. Observe que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando. Observe também que a especificação DCR do Brasil diz que o papel PAGTO deveria ter acesso ao papel resources; isso está incorreto conforme https://github.com/OpenBanking-Brasil/specs-seguranca/issues/212

  Usando um cliente fixo no código com apenas o papel PAGTO, recupere do diretório sua SSA
  Execute um DCR no authorization server fornecido passando o parâmetro com escopos relacionados a dados -> Pode esperar um 400 ou, caso resulte na criação de um cliente, garantir que o servidor não tenha concedido o escopo resources.
  Execute um DCR no authorization server fornecido sem fornecer o parâmetro scope -> Garanta que o servidor não tenha concedido nenhum escopo dados.
  Execute um PUT no endpoint de registro tentando adicionar o escopo resources -> Pode esperar um sucesso, garantindo que o servidor não tenha concedido o escopo resources.
  Ou um erro 400.
  Tente usar o grant client credentials para obter um access token com escopo dados -> espera um retorno 400
  Faça DELETE do cliente registrado no servidor de autorização

### dcr_api_dados-attempt-client-takeover_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - DADOS Role - Conformance Suite

**Test Plan:** dcr-dados_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using a client hardcoded into the test suite), registers a new client on the target authorization server then, using valid keys/SSA/etc from a different valid client, attempts to take over the original client. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

  Using a hardcoded client with only the DADOS role, retrieves from the directory its SSA
  Performs a DCR on the provided authorization server -> Expects a success
  Performs a PUT on the registration endpoint with the same configuration -> Expects a success
  Changes the certificates used to the second set of certificates that do not belong to the DADOS client created but to a client with a DADOS role from a different organization
  Attempts 'GET' on client configuration endpoint using MTLS certificate for the second client -> Expects Success
  Using the second client with only the DADOS role, retrieves from the directory its SSA
  Performs a DCR on the provided authorization server with the second client -> Expects a success
  Performs a PUT on the registration endpoint using the SSA from the second client with the certificate from the first client -> Expects a failure
  Performs a PUT on the registration endpoint using the SSA from the second client with the certificate from the second client -> Expects a success
  DELETEs the second registered client from the authorization server
  DELETEs the first registered client from the authorization server

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando um cliente fixo na suíte de testes), registre um novo cliente no authorization server alvo e então, usando chaves/SSA/etc válidos de um cliente válido diferente, tente assumir o controle do cliente original. Observe que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

  Usando um cliente fixo apenas com a role DADOS, recupere do diretório a sua SSA
  Execute um DCR no authorization server fornecido -> Espere um sucesso
  Execute um PUT no endpoint de registro com a mesma configuração -> Espere um sucesso
  Altere os certificados usados para o segundo conjunto de certificados que não pertencem ao cliente DADOS criado, mas a um cliente com papel DADOS de uma organização diferente
  Tente um 'GET' no endpoint de configuração do cliente usando o certificado MTLS do segundo cliente -> Espere sucesso
  Usando o segundo cliente com apenas o papel DADOS, recupere do diretório sua SSA
  Execute um DCR no authorization server fornecido com o segundo cliente -> Espere um sucesso
  Execute um PUT no endpoint de registro usando a SSA do segundo cliente com o certificado do primeiro cliente -> Espere uma falha
  Execute um PUT no endpoint de registro usando a SSA do segundo cliente com o certificado do segundo cliente -> Espere um sucesso
  Exclua (DELETE) o segundo cliente registrado do authorization server
  Exclua (DELETE) o primeiro cliente registrado do authorization server

### dcr_api_dados-happy-flow_test-module_v2

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - DADOS Role - Conformance Suite

**Test Plan:** dcr-dados_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil sandbox directory (using a hardcoded client with the DADOS role), registers a new client on the target authorization server and performs an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

  Using a hardcoded client with only the DADOS role, retrieves from the directory its SSA
  Performs a DCR on the provided authorization server -> Expects a successful registration which should also grant all Phase 2 scopes
  Performs a POST on the open-banking/consents/v1/consents endpoint -> Expects a successful creation of the consent request
  DELETEs the registered client from the authorization server

**Summary (PT):**

Obtenha um software statement do diretório do sandbox do Brasil (usando um cliente fixo no código com o papel DADOS), registre um novo cliente no authorization server alvo e executa um fluxo de autorização. Observe que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

  Usando um cliente fixo apenas com a role DADOS, recupere do diretório a sua SSA
  Execute um DCR no authorization server fornecido -> Espere um registro bem-sucedido que também deve conceder todos os escopos da Fase 2
  Execute um POST no endpoint open-banking/consents/v1/consents -> Espere uma criação bem-sucedida da requisição de consentimento
  Faça DELETE do cliente registrado no servidor de autorização

### dcr_api_all-scopes-no-unregistration_test-module

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - Delete Not Executed - Conformance Suite

**Test Plan:** dcr-no-delete_test-plan

**Summary (EN):**

Dynamic Client Registration with the full set of scopes without unregistering the client after the test completion.

  Using the client provided in the configuration retrieves from the directory its SSA
  Performs a DCR on the authorization server provided on the configuration using all the existing Phase 2 and 3 scopes
  Displays 'client_id' and does not unregister the client after the test completion

**Summary (PT):**

Dynamic Client Registration com o conjunto completo de escopos sem desregistrar o cliente após a conclusão do teste.

  Usando o cliente fornecido na configuração, recupere do diretório sua SSA
  Execute um DCR no authorization server fornecido na configuração usando todos os escopos existentes da Fase 2 e 3
  Exibe o 'client_id' e não desregistra o cliente após a conclusão do teste

### dcr_api_dcm-pagto-remove-webhook_test-module-v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite

**Test Plan:** dcr-dcm-pagto_test-plan-v5

**Summary (EN):**

Ensure that the tested institution accepts a DCM request to remove the webhook notification endpoint. This test also ensures that a webhook is retried after a failure message is sent.

For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Calls POST Consents Endpoint with localInstrument set as DICT
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Set the payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} where the alias is to be obtained from the field alias on the test configuration
  Set the consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId} where the alias is to be obtained from the field alias on the test configuration
  Expect an incoming message, for at most 60 seconds,which must be mtls protected, to be received on the webhook endpoint set for this test
  Return a 503 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Expect an incoming message, for at most 60 seconds, which must be mtls protected, to be received on the webhook endpoint set for this test
  Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Get Payments endpoint with the PaymentID
  Expects status returned to be (ACSC) - Validate Response
  Call the PUT Registration Endpoint without sending the field "webhook_uris"
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Calls POST Consents Endpoint with localInstrument set as DICT
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Validate that no webhook is called on the payments webhook endpoints
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada aceite uma requisição DCM para remover o endpoint de notificação webhook. Este teste também garante que um webhook seja reenviado após o envio de uma mensagem de falha.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Chame o endpoint POST Consents com localInstrument definido como DICT
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação webhook de payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Defina o endpoint de notificação webhook de consents como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Espere uma mensagem de entrada, por no máximo 60 segundos, que deve ser protegida por mtls, a ser recebida no endpoint webhook definido para este teste
  Retorne um 503 - Valide o conteúdo da mensagem de entrada, incluindo a presença do header x-webhook-interaction-id e que o valor do timestamp esteja entre agora e o início do teste
  Espere uma mensagem de entrada, por no máximo 60 segundos, que deve ser protegida por mtls, a ser recebida no endpoint webhook definido para este teste
  Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Get Payments com o PaymentID
  Espere que o status retornado seja (ACSC) - Valide a resposta
  Chame o endpoint PUT Registration sem enviar o campo "webhook_uris"
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Chame o endpoint POST Consents com localInstrument definido como DICT
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Valide que nenhum webhook seja chamado nos endpoints webhook de payments
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### dcr_api_dcm-pagto-webhook_test-module-v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite

**Test Plan:** dcr-dcm-pagto_test-plan-v5

**Summary (EN):**

Ensure that the tested institution is able to correctly accept the request of a webhook notification endpoint when it is done during the DCM and that this endpoint is correctly called when a payment status is updated.

For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint without sending the “webhook_uris” field.
  Expect a 201 - Ensure that the “webhook_uris” is not returned on the response body
  Call the PUT Registration Endpoint sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, where the alias is to be obtained from the field alias on the test configuration
  Calls POST Consents Endpoint with localInstrument set as DICT
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Set the payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} where the alias is to be obtained from the field alias on the test configuration
  Expect an incoming message, one for each defined endpoint, payments and consents, both which  must be mtls protected and can be received on any endpoint at any order - Wait 60 seconds for both messages to be returned
  For both webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Get Payments endpoint with the PaymentID
  Expects status returned to be (ACSC) - Validate Response
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada seja capaz de aceitar corretamente a requisição de um endpoint de notificação webhook quando feita durante o DCM e que esse endpoint seja corretamente chamado quando o status de um pagamento for atualizado.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration sem enviar o campo “webhook_uris”.
  Espere um 201 - Garanta que o “webhook_uris” não seja retornado no corpo da resposta
  Chame o endpoint PUT Registration enviando o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação webhook de consents como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST Consents com localInstrument definido como DICT
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação webhook de payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Espere uma mensagem recebida, uma para cada endpoint definido, payments e consents, e ambas devem ser protegidas por mtls e podem ser recebidas em qualquer endpoint em qualquer ordem - Espere 60 segundos para que ambas as mensagens sejam retornadas
  Para ambas as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Get Payments com o PaymentID
  Espere que o status retornado seja (ACSC) - Valide a resposta
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### dcr_api_dcm-pagto-webhook-acsc_test-module-v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite

**Test Plan:** dcr-dcm-pagto_test-plan-v5

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a payment status is updated.

For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, where the alias is to be obtained from the field alias on the test configuration
  Calls POST Consents Endpoint with localInstrument set as DICT
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Set the payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} where the alias is to be obtained from the field alias on the test configuration
  Expect an incoming message, one for each defined endpoint, payments and consents, both which  must be mtls protected and can be received on any endpoint at any order - Wait 60 seconds for both messages to be returned
  For both webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Get Payments endpoint with the PaymentID
  Expects status returned to be (ACSC) - Validate Response
  Call the Delete Registration Endpoint
  Expect a 204 - No Content

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja corretamente chamado quando o status de um pagamento for atualizado.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação webhook de consents como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST Consents com localInstrument definido como DICT
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação webhook de payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Espere uma mensagem recebida, uma para cada endpoint definido, payments e consents, e ambas devem ser protegidas por mtls e podem ser recebidas em qualquer endpoint em qualquer ordem - Espere 60 segundos para que ambas as mensagens sejam retornadas
  Para ambas as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Get Payments com o PaymentID
  Espere que o status retornado seja (ACSC) - Valide a resposta
  Chame o endpoint Delete Registration
  Espere 204 - No Content

### dcr_api_dcm-pagto-webhook-schd_test-module-v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite

**Test Plan:** dcr-dcm-pagto_test-plan-v5

**Summary (EN):**

Ensure that the tested institution has correctly implemented the webhook notification endpoint and that this endpoint is correctly called when a scheduled payment changes to a SCHD state.

For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, also sending the field "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Expect a 201 - Validate Response
  Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
  Set the consents webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, where the alias is to be obtained from the field alias on the test configuration
  Calls POST Consents Endpoint with localInstrument set as DICT and set the payment.schedule.single.date to D+1
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with localInstrument as DICT
  Expects 201 - Validate response
  Set the payments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} where the alias is to be obtained from the field alias on the test configuration
  Expect an incoming message, one for each defined endpoint, payments and consents, both which  must be mtls protected and can be received on any endpoint at any order - Wait 60 seconds for both messages to be returned
  For both webhook calls - Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Get Payments endpoint with the PaymentID
  Expects status returned to be (SCHD) - Validate Response
  Call the Patch Payments endpoint with the PaymentID
  Expect an incoming message for the payments webhook endpoint - Wait at most 60 seconds for the endpoint to be called
  Return a 202 - Validate the contents of the incoming message, including the presence of the x-webhook-interaction-id header and that the timestamp value is between now and the start of the test
  Call the Get Payments endpoint with the PaymentID
  Expects status returned to be (CANC) - Validate Response

**Summary (PT):**

Garanta que a instituição testada tenha implementado corretamente o endpoint de notificação webhook e que esse endpoint seja corretamente chamado quando um pagamento agendado mudar para um estado SCHD.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, enviando também o campo "webhook_uris":[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>”]
  Espere 201 - Valide a resposta
  Configure o teste para aguardar X segundos, onde X é o tempo em segundos fornecido na configuração do teste no atributo webhookWaitTime. Se nenhum tempo for fornecido, X assume o padrão de 600 segundos
  Defina o endpoint de notificação webhook de consents como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/consents/{consentId}, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint POST Consents com localInstrument definido como DICT e define o payment.schedule.single.date como D+1
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o POST Payments com localInstrument como DICT
  Espere 201 - Valide a resposta
  Defina o endpoint de notificação webhook de payments como igual a https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1/payments/v5/pix/payments/{paymentId} onde o alias deve ser obtido do campo alias na configuração do teste
  Espere uma mensagem recebida, uma para cada endpoint definido, payments e consents, e ambas devem ser protegidas por mtls e podem ser recebidas em qualquer endpoint em qualquer ordem - Espere 60 segundos para que ambas as mensagens sejam retornadas
  Para ambas as chamadas de webhook - Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Get Payments com o PaymentID
  Espere que o status retornado seja (SCHD) - Valide a resposta
  Chame o endpoint Patch Payments com o PaymentID
  Espere uma mensagem de entrada para o endpoint webhook de payments - Aguarde no máximo 60 segundos para que o endpoint seja chamado
  Retorne um 202 - Valide o conteúdo da mensagem recebida, incluindo a presença do header x-webhook-interaction-id e que o valor de timestamp esteja entre agora e o início do teste
  Chame o endpoint Get Payments com o PaymentID
  Espere que o status retornado seja (CANC) - Valide a resposta

### dcr_api_dcm-pagto-wrong-webhook_test-module-v5

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite

**Test Plan:** dcr-dcm-pagto_test-plan-v5

**Summary (EN):**

Ensure that the tested institution validates the field webhook_uris matches the software_api_webhook_uris on the SSA and correctly returns an error if this is not working as expected.

For this test the institution will need to register on its software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtain a SSA from the Directory
  Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, where the alias is to be obtained from the field alias on the test configuration
  Call the Registration Endpoint, but send the field "webhook_uris" equal to:[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1”]
  Expect a 400 error - Validate institution returns error field as “invalid_webhook_uris”

**Summary (PT):**

Garanta que a instituição testada valide que o campo webhook_uris corresponde ao software_api_webhook_uris na SSA e retorne corretamente um erro se isso não estiver funcionando conforme esperado.

Para este teste a instituição precisará registrar no seu software statement um webhook no seguinte formato - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>

  Obtenha uma SSA do diretório
  Garanta que na SSA o atributo software_api_webhook_uris contenha a URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>, onde o alias deve ser obtido do campo alias na configuração do teste
  Chame o endpoint Registration, mas envie o campo "webhook_uris" igual a:[“https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/<alias>/open-banking/webhook/v1”]
  Espere um erro 400 - Valide que a instituição retorna o campo de erro como “invalid_webhook_uris”
