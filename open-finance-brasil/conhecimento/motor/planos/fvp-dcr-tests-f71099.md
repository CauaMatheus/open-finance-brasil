# FVP-DCR-tests

Fonte: `wiki/uploads/ba97fa86a1a4e5463f44ae4799fc4a0e/FVP-DCR-tests.xlsx`

## Catalog

| DCR Tests |  |  |  |  |  |  |

### dcr_api_fvp-no-subject-type_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  After the registration, a PUT will be made to the RFC7592 client without optional subject_type and sector_identifier_uri fields in the request_body, which must succeed.

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o directory client id fornecidos na configuração do teste)
  Registre um novo client no servidor de autorização alvo.
  Após o registro, um PUT será feito ao cliente RFC7592 sem os campos opcionais subject_type e sector_identifier_uri no request_body, o que deve ser bem-sucedido.

### dcr_api_fvp-multiple-clients_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will make sure that the server does not allow multiple clients to be created with the same set of credentials

Test Behaviour:

  Perform a DCR against the target Server
  Expect a success 201 - First client_id created for this set of credentials
  Perform a second DCR against the target Server
  Expect a failure 400 - The second client_id should not be created for this DCR
  Unregister all clients → This step should be done if one or both clients have been created

**Summary (PT):**

Este teste garantirá que o servidor não permita que múltiplos clientes sejam criados com o mesmo conjunto de credenciais

Comportamento do teste:

  Execute um DCR contra o Servidor alvo
  Espere um êxito 201 - Primeiro client_id criado para este conjunto de credenciais
  Execute um segundo DCR contra o Servidor alvo
  Espere uma falha 400 - O segundo client_id não deve ser criado para este DCR
  Cancele o registro de todos os clientes → Esta etapa deve ser feita se um ou ambos os clientes tiverem sido criados

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_bad-mtls_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but presenting a TLS client certificate that should not be trusted - the server must reject the registration attempt, either by refusing the TLS negotiation or returning a valid error response. The client configuration endpoint GET and DELETE methods are called with a bad TLS certificate and must be rejected.

**Summary (PT):** Execute o fluxo de DCR, mas apresentando um certificado TLS de cliente que não deve ser confiável - o servidor deve rejeitar a tentativa de registro, seja recusando a negociação TLS ou retornando uma resposta de erro válida. Os métodos GET e DELETE do endpoint de configuração do cliente são chamados com um certificado TLS inválido e devem ser rejeitados.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-delete_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Obtain a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration), register a new client on the target authorization server then check behaviour of GET/DELETE operations after client deletion.

**Summary (PT):** Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste), registre um novo cliente no authorization server alvo e então verifique o comportamento das operações GET/DELETE após a exclusão do cliente.

### dcr_api_fvp-revoked-certificate_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but presenting a revoked certificate. The server must reject the registration attempt, returning a 400 to the request

**Summary (PT):** Execute o fluxo DCR, mas apresentando um certificado revogado. O servidor deve rejeitar a tentativa de registro e retornar um 400 à requisição

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow-2_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The registration request has the members of the 'scope' string in a different order to the other happy flow variant test.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  A requisição de registro tem os membros da string 'scope' em uma ordem diferente da do outro teste de variante do happy flow.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow-1_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration).
  Registers a new client on the target authorization server.
  The registration request has the members of the 'grant_types' in a different order to the normal happy flow test, and includes the optional 'scope' parameter.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste).
  Registre um novo cliente no authorization server alvo.
  A requisição de registro tem os membros do 'grant_types' em uma ordem diferente da do teste de happy flow normal, e inclui o parâmetro opcional 'scope'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration).
  Registers a new client on the target authorization server.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste).
  Registre um novo cliente no authorization server alvo.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-jwks-value_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but passing a jwks by value - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas passando um jwks por valor - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-jwks-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but requesting a jwks uri not hosted on the OB Brazil directory - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas solicitando uma jwks uri não hospedada no diretório do OB Brazil - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-redirect-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but requesting a redirect uri not present in the software statement - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas solicitando uma redirect uri não presente no software statement - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-registration-accesstoken_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Obtain a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration), register a new client on the target authorization server then check behaviour of GET/DELETE operations when a bad access token is used.

**Summary (PT):** Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste), registre um novo cliente no authorization server alvo e então verifique o comportamento das operações GET/DELETE quando um access token inválido é usado.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-ss-signature_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but using a software statement where the signature has been invalidated - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas usando um software statement cuja assinatura foi invalidada - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-mtls_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but without presenting a TLS client certificate - the server must reject the registration attempt, either by refusing the TLS negotiation or returning a valid error response. The client configuration endpoint GET and DELETE methods are called without a TLS certificate and must be rejected.

**Summary (PT):** Execute o fluxo de DCR, mas sem apresentar um certificado TLS de cliente - o servidor deve rejeitar a tentativa de registro, seja recusando a negociação TLS ou retornando uma resposta de erro válida. Os métodos GET e DELETE do endpoint de configuração do cliente são chamados sem um certificado TLS e devem ser rejeitados.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-redirect-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but without including a redirect uri in the request body - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas sem incluir uma redirect uri no corpo da requisição - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-software-statement_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Perform the DCR flow, but without including a software statement (the values in the software statement are added to the body of the request) - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas sem incluir um software statement (os valores do software statement são adicionados ao corpo da requisição) - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-sandbox-credentials_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):** Set hardcoded credentials from Sandbox Environment and perform the DCR flow, expecting the server to not accept a DCR - 201 response as certificates are not from that environment.

**Summary (PT):** Defina credenciais fixas do Ambiente Sandbox e execute o fluxo DCR, esperando que o servidor não aceite um DCR - resposta 201, pois os certificados não são desse ambiente.

### dcr_api_fvp-unhappy-tls-client-auth_test_module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Try to register a new client on the target authorization server with 'token_endpoint_auth_method':'tls_client_auth'
  The server must either reject the registration attempt returning a HTTP 400 status code, or return a HTTP 201 status code
  If the server returns a 201 - Validate the response was updated by changing the 'token_endpoint_auth_method':'private_key_jwt' in line with RFC 7591

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Tente registrar um novo cliente no authorization server alvo com 'token_endpoint_auth_method':'tls_client_auth'
  O servidor deve rejeitar a tentativa de registro retornando um código de status HTTP 400, ou retornar um código de status HTTP 201
  Se o servidor retornar um 201 - Valide que a resposta foi atualizada alterando o 'token_endpoint_auth_method':'private_key_jwt' em conformidade com a RFC 7591

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client_config-bad-jwks-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration).
  Register a new client on the target authorization server.
  The test will then use a PUT to try and change the jwks_uri to an invalid one, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste).
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar alterar a jwks_uri para uma inválida, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config-invalid-jwks-value_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The test will then use a PUT to try and add a jwks by value, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar adicionar um jwks por valor, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config-invalid-redirect-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The test will then use a PUT to try and add a redirect uri not in the software statement, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar adicionar uma redirect uri que não está no software statement, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  After the registration, a PUT will be made to the RFC7592 client to change the redirect uri (both redirect uris must be present in the software on the Brazil directory), which must succeed.
  The contents of the 'PUT' are the dynamic registration response the server supplied, so any problems with the PUT request are due to errors in the DCR response. PUTs to the client config url to change the redirect_uri with various bad authentication will then be tried, which should all be rejected. The test will then verify the redirect uri wasn't changed.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  Após o registro, um PUT será feito no cliente RFC7592 para alterar a redirect uri (ambas as redirect uris devem estar presentes no software no diretório do Brasil), o que deve ter sucesso.
  O conteúdo do 'PUT' é a resposta de registro dinâmico fornecida pelo servidor, então quaisquer problemas com a requisição PUT se devem a erros na resposta do DCR. Em seguida serão tentados PUTs na url de configuração do cliente para alterar a redirect_uri com várias autenticações inválidas, que devem todos ser rejeitados. O teste então verificará que a redirect uri não foi alterada.

### dcr_api_fvp-brcac-ae-support-certisign_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the ICP-Brasil AE profile, both issued for the same Software Statement

This test uses two certificates provided in the test configuration and issued for the same Software Statement, one of the current BRCAC format and one issued under the ICP-Brasil AE profile by Certisign

Test Behaviour:

  Perform a DCR against the target Server using the current BRCAC - Expect a success 201, first client_id (1) created
  Request an access token with the first client_id (1) using the current BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
  Using the current BRCAC obtain a new SSA from the participant directory
  Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA and the tls_client_auth_subject_dn of the AE certificate - Expect a success
  Using the AE BRCAC unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
  Perform a DCR against the target Server using the AE BRCAC - Expect a success 201, second client_id (2) created
  Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC unregister the second client_id (2) - Expect a success
  If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning

**Summary (PT):**

Este teste garantirá que o servidor testado aceite tanto o BRCAC atual quanto o BRCAC emitido sob o perfil ICP-Brasil AE, ambos emitidos para o mesmo Software Statement

Este teste usa dois certificados fornecidos na configuração do teste e emitidos para o mesmo Software Statement, um no formato BRCAC atual e um emitido sob o perfil ICP-Brasil AE pela Certisign

Comportamento do teste:

  Execute um DCR contra o servidor alvo usando o BRCAC atual - Espere um sucesso 201, primeiro client_id (1) criado
  Solicite um access token com o primeiro client_id (1) usando o BRCAC atual e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, chame a Registration API com GET para o primeiro client_id (1) - Espere um sucesso e valide a resposta
  Usando o BRCAC atual, obtenha uma nova SSA do diretório de participantes
  Usando o BRCAC AE, chame a Registration API com PUT para o primeiro client_id (1), enviando a nova SSA e o tls_client_auth_subject_dn do certificado AE - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do primeiro client_id (1), deixando o Software Statement sem cliente registrado - Espere um sucesso
  Execute um DCR contra o servidor alvo usando o BRCAC AE - Espere um sucesso 201, segundo client_id (2) criado
  Solicite um access token com o segundo client_id (2) usando o BRCAC AE e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do segundo client_id (2) - Espere um sucesso
  Se o cancelamento do registro de um cliente com o BRCAC AE falhar, cancele o registro novamente usando o BRCAC atual para que nenhum cliente fique registrado - a falha com o AE continua sendo reportada, e uma nova falha é reportada como aviso

### dcr_api_fvp-brcac-ae-support-serpro_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the ICP-Brasil AE profile, both issued for the same Software Statement

This test uses two certificates provided in the test configuration and issued for the same Software Statement, one of the current BRCAC format and one issued under the ICP-Brasil AE profile by Serpro

Test Behaviour:

  Perform a DCR against the target Server using the current BRCAC - Expect a success 201, first client_id (1) created
  Request an access token with the first client_id (1) using the current BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
  Using the current BRCAC obtain a new SSA from the participant directory
  Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA and the tls_client_auth_subject_dn of the AE certificate - Expect a success
  Using the AE BRCAC unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
  Perform a DCR against the target Server using the AE BRCAC - Expect a success 201, second client_id (2) created
  Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC unregister the second client_id (2) - Expect a success
  If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning

**Summary (PT):**

Este teste garantirá que o servidor testado aceite tanto o BRCAC atual quanto o BRCAC emitido sob o perfil ICP-Brasil AE, ambos emitidos para o mesmo Software Statement

Este teste usa dois certificados fornecidos na configuração do teste e emitidos para o mesmo Software Statement, um no formato BRCAC atual e um emitido sob o perfil ICP-Brasil AE pelo Serpro

Comportamento do teste:

  Execute um DCR contra o servidor alvo usando o BRCAC atual - Espere um sucesso 201, primeiro client_id (1) criado
  Solicite um access token com o primeiro client_id (1) usando o BRCAC atual e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, chame a Registration API com GET para o primeiro client_id (1) - Espere um sucesso e valide a resposta
  Usando o BRCAC atual, obtenha uma nova SSA do diretório de participantes
  Usando o BRCAC AE, chame a Registration API com PUT para o primeiro client_id (1), enviando a nova SSA e o tls_client_auth_subject_dn do certificado AE - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do primeiro client_id (1), deixando o Software Statement sem cliente registrado - Espere um sucesso
  Execute um DCR contra o servidor alvo usando o BRCAC AE - Espere um sucesso 201, segundo client_id (2) criado
  Solicite um access token com o segundo client_id (2) usando o BRCAC AE e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do segundo client_id (2) - Espere um sucesso
  Se o cancelamento do registro de um cliente com o BRCAC AE falhar, cancele o registro novamente usando o BRCAC atual para que nenhum cliente fique registrado - a falha com o AE continua sendo reportada, e uma nova falha é reportada como aviso

### dcr_api_fvp-brcac-ae-support-soluti_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the ICP-Brasil AE profile, both issued for the same Software Statement

This test uses two certificates provided in the test configuration and issued for the same Software Statement, one of the current BRCAC format and one issued under the ICP-Brasil AE profile by Soluti

Test Behaviour:

  Perform a DCR against the target Server using the current BRCAC - Expect a success 201, first client_id (1) created
  Request an access token with the first client_id (1) using the current BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
  Using the current BRCAC obtain a new SSA from the participant directory
  Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA and the tls_client_auth_subject_dn of the AE certificate - Expect a success
  Using the AE BRCAC unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
  Perform a DCR against the target Server using the AE BRCAC - Expect a success 201, second client_id (2) created
  Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
  Using the AE BRCAC unregister the second client_id (2) - Expect a success
  If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning

**Summary (PT):**

Este teste garantirá que o servidor testado aceite tanto o BRCAC atual quanto o BRCAC emitido sob o perfil ICP-Brasil AE, ambos emitidos para o mesmo Software Statement

Este teste usa dois certificados fornecidos na configuração do teste e emitidos para o mesmo Software Statement, um no formato BRCAC atual e um emitido sob o perfil ICP-Brasil AE pela Soluti

Comportamento do teste:

  Execute um DCR contra o servidor alvo usando o BRCAC atual - Espere um sucesso 201, primeiro client_id (1) criado
  Solicite um access token com o primeiro client_id (1) usando o BRCAC atual e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, chame a Registration API com GET para o primeiro client_id (1) - Espere um sucesso e valide a resposta
  Usando o BRCAC atual, obtenha uma nova SSA do diretório de participantes
  Usando o BRCAC AE, chame a Registration API com PUT para o primeiro client_id (1), enviando a nova SSA e o tls_client_auth_subject_dn do certificado AE - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do primeiro client_id (1), deixando o Software Statement sem cliente registrado - Espere um sucesso
  Execute um DCR contra o servidor alvo usando o BRCAC AE - Espere um sucesso 201, segundo client_id (2) criado
  Solicite um access token com o segundo client_id (2) usando o BRCAC AE e o grant client_credentials pedindo o escopo payments ou consents (dependendo da configuração do cliente) - Espere um sucesso
  Usando o BRCAC AE, cancele o registro do segundo client_id (2) - Espere um sucesso
  Se o cancelamento do registro de um cliente com o BRCAC AE falhar, cancele o registro novamente usando o BRCAC atual para que nenhum cliente fique registrado - a falha com o AE continua sendo reportada, e uma nova falha é reportada como aviso
