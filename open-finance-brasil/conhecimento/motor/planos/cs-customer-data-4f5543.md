# CS-Customer-Data

Fonte: `wiki/uploads/b7214295dff296f00760bb51a040b0d6/CS-Customer-Data.xlsx`

## Catalog

| Phase 2 - Customer Data - API Version 3 |  |  |  |  |  |  |

### ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Ensure that a consent created for a business entity without the requester name is rejected once the CIBA authorisation is requested. Consents v3.4.0 makes loggedUser.name mandatory for a PJ client under the CIBA protocol, and without it the holder has no requester to present to the approver.

This module requires no tester interaction: nothing is ever presented for approval

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  This module deliberately omits loggedUser.name from the consent even though the test configuration carries one. That omission is the scenario, it is not a defect to be corrected
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the business permission set, carrying businessEntity with the configured CNPJ and loggedUser with the configured CPF, and omitting loggedUser.name - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Poll GET /consents/{consentId} with the saved id every 30 seconds for up to 2 minutes until the consent status is REJECTED - Expect 200, ensure that rejection.rejectedBy is present and set to ASPSP, and that rejection.reason.code is CONSENT_MISSING_INFORMATION
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Garanta que um consentimento criado para pessoa jurídica sem o nome do requisitante seja recusado assim que a autorização CIBA for pedida. Consents v3.4.0 torna loggedUser.name obrigatório para cliente PJ sob o protocolo CIBA, e sem ele a detentora não tem requisitante para apresentar a quem aprova.

Este módulo não requer interação do testador: nada chega a ser apresentado para aprovação

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa jurídica, ou seja 'Suporta Contas PJ'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Este módulo omite loggedUser.name do consentimento de propósito, mesmo que o formulário de configuração traga um. A omissão é o cenário, não é um defeito a corrigir
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa jurídica, levando businessEntity com o CNPJ configurado e loggedUser com o CPF configurado, e omitindo loggedUser.name - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Consulte GET /consents/{consentId} com o id salvo a cada 30 segundos por até 2 minutos até o status do consentimento ser REJECTED - Espere 200, garanta que rejection.rejectedBy esteja presente e igual a ASPSP, e que rejection.reason.code seja CONSENT_MISSING_INFORMATION
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Ensure that a data consent created for an Optimised Journey cannot be authorised through the decoupled CIBA flow, and that an institution that does not offer the Optimised Journey refuses the consent at creation.

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call DiscoveryEndpointDiscoveryUrl (.well-known), verify that backchannel_token_delivery_modes_supported is present and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate Response
  Call POST /token (grant_type=client_credentials) to obtain the receiver access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), carrying businessEntity with the configured CNPJ, loggedUser with the configured CPF and loggedUser.name with the configured name, and sending isLinked as true
  When 'Consents - Offers Optimised Journey' is set to False, expect 422 with the error code COMBINACAO_PERMISSOES_INCORRETA, and the test ends after the registered client is deleted
  When 'Consents - Offers Optimised Journey' is set to True, expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call GET /consents/{consentId} with the saved id - Expect 200, validate that the journey object is returned with isLinked as true
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Poll GET /consents/{consentId} with the saved id every 30 seconds for up to 2 minutes until the consent status is REJECTED - Expect 200, ensure that rejection.rejectedBy is present and set to ASPSP, and that rejection.reason.code is CONSENT_TECHNICAL_ISSUE
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type - Expect 400 with error access_denied - Ensure no access_token or refresh_token is issued
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Garanta que um consentimento de dados criado para uma Jornada Otimizada não possa ser autorizado pelo fluxo desacoplado CIBA, e que uma instituição que não oferece a Jornada Otimizada recuse o consentimento na criação.

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa jurídica, ou seja 'Suporta Contas PJ'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o DiscoveryEndpointDiscoveryUrl (.well-known), verifique que backchannel_token_delivery_modes_supported esteja presente e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide a resposta
  Chame POST /token (grant_type=client_credentials) para obter o access token da receptora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto completo do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), levando businessEntity com o CNPJ configurado, loggedUser com o CPF configurado e loggedUser.name com o nome configurado, e enviando isLinked como true
  Quando 'Consents - Offers Optimised Journey' estiver definido como False, espere 422 com o código de erro COMBINACAO_PERMISSOES_INCORRETA, e o teste termina após a exclusão do cliente registrado
  Quando 'Consents - Offers Optimised Journey' estiver definido como True, espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide que o objeto journey seja retornado com isLinked como true
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Consulte GET /consents/{consentId} com o id salvo a cada 30 segundos por até 2 minutos até o status do consentimento ser REJECTED - Espere 200, garanta que rejection.rejectedBy esteja presente e igual a ASPSP, e que rejection.reason.code seja CONSENT_TECHNICAL_ISSUE
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" - Espere 400 com o erro access_denied - Garanta que nenhum access_token ou refresh_token seja emitido
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Ensure that a data consent created for an Optimised Journey cannot be authorised through the decoupled CIBA flow, and that an institution that does not offer the Optimised Journey refuses the consent at creation.

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call DiscoveryEndpointDiscoveryUrl (.well-known), verify that backchannel_token_delivery_modes_supported is present and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate Response
  Call POST /token (grant_type=client_credentials) to obtain the receiver access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), carrying loggedUser with the configured CPF and sending isLinked as true
  When 'Consents - Offers Optimised Journey' is set to False, expect 422 with the error code COMBINACAO_PERMISSOES_INCORRETA, and the test ends after the registered client is deleted
  When 'Consents - Offers Optimised Journey' is set to True, expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call GET /consents/{consentId} with the saved id - Expect 200, validate that the journey object is returned with isLinked as true
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Poll GET /consents/{consentId} with the saved id every 30 seconds for up to 2 minutes until the consent status is REJECTED - Expect 200, ensure that rejection.rejectedBy is present and set to ASPSP, and that rejection.reason.code is CONSENT_TECHNICAL_ISSUE
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type - Expect 400 with error access_denied - Ensure no access_token or refresh_token is issued
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Garanta que um consentimento de dados criado para uma Jornada Otimizada não possa ser autorizado pelo fluxo desacoplado CIBA, e que uma instituição que não oferece a Jornada Otimizada recuse o consentimento na criação.

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa física, ou seja 'Suporta Contas PF'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o DiscoveryEndpointDiscoveryUrl (.well-known), verifique que backchannel_token_delivery_modes_supported esteja presente e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide a resposta
  Chame POST /token (grant_type=client_credentials) para obter o access token da receptora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto completo do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), levando loggedUser com o CPF configurado e enviando isLinked como true
  Quando 'Consents - Offers Optimised Journey' estiver definido como False, espere 422 com o código de erro COMBINACAO_PERMISSOES_INCORRETA, e o teste termina após a exclusão do cliente registrado
  Quando 'Consents - Offers Optimised Journey' estiver definido como True, espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide que o objeto journey seja retornado com isLinked como true
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Consulte GET /consents/{consentId} com o id salvo a cada 30 segundos por até 2 minutos até o status do consentimento ser REJECTED - Espere 200, garanta que rejection.rejectedBy esteja presente e igual a ASPSP, e que rejection.reason.code seja CONSENT_TECHNICAL_ISSUE
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" - Espere 400 com o erro access_denied - Garanta que nenhum access_token ou refresh_token seja emitido
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_redirect-start_ciba-fallback_PF_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Begins as a standard redirect (FAPI hybrid) authorization and then falls back to CIBA to complete the authorization.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the personal permission set, carrying loggedUser with the configured CPF - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Redirect the user using the traditional FAPI Hybrid process
  Wait for the PAR endpoint response "expires_in" time, or the maximum of 10 minutes for this test purpose. If a callback response is received during the waiting time, this test will fail
  If no callback response is received, call GET /consents/{consentId} - Expect 200, status still AWAITING_AUTHORISATION, which confirms the hybrid attempt did not authorise it and the fallback is justified
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Conformance Suite will now wait up to 10 minutes for the user to approve the request
  Expect an incoming Ping Notification on POST /cb, which must be mTLS protected for the defined client_notification_endpoint
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Return a 204, then validate that the auth_req_id matches the one previously issued
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  Call the GET Consents API - Expect 200 and ensure the consent status is AUTHORISED
  Poll the Resources API every 30 seconds for up to 5 minutes while it answers 202 - Expect 200
  Call a data API the authorisation server declares in the Directory - Expect 200
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Começa como uma autorização por redirecionamento (FAPI hybrid) e depois cai para CIBA para concluir a autorização.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa física, ou seja 'Suporta Contas PF'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa física, levando loggedUser com o CPF configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Redirecione o usuário usando o processo FAPI Hybrid tradicional
  Aguarde o tempo de "expires_in" da resposta do PAR endpoint, ou o máximo de 10 minutos para o propósito deste teste. Se uma resposta de callback for recebida durante a espera, este teste falha
  Se nenhuma resposta de callback for recebida, chame GET /consents/{consentId} - Espere 200, status ainda AWAITING_AUTHORISATION, o que confirma que a tentativa hybrid não autorizou e o fallback se justifica
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  A Conformance Suite vai aguardar até 10 minutos para o usuário aprovar a requisição
  Espere uma Ping Notification recebida em POST /cb, que deve estar protegida por mTLS para o client_notification_endpoint definido
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  Retorne 204, depois valide que o auth_req_id corresponde ao emitido anteriormente
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Chame a API GET Consents - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Consulte a API Resources a cada 30 segundos por até 5 minutos enquanto ela responder 202 - Espere 200
  Chame uma API de dados que o servidor de autorização declara no diretório - Espere 200
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Begins as a standard redirect (FAPI hybrid) authorization for a business entity consent and then falls back to CIBA to complete the authorization.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the business permission set, carrying businessEntity with the configured CNPJ, loggedUser with the configured CPF, and loggedUser.name with the configured name - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Redirect the user using the traditional FAPI Hybrid process
  Wait for the PAR endpoint response "expires_in" time, or the maximum of 10 minutes for this test purpose. If a callback response is received during the waiting time, this test will fail
  If no callback response is received, call GET /consents/{consentId} - Expect 200, status still AWAITING_AUTHORISATION, which confirms the hybrid attempt did not authorise it and the fallback is justified
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Conformance Suite will now wait up to 10 minutes for the user to approve the request
  Expect an incoming Ping Notification on POST /cb, which must be mTLS protected for the defined client_notification_endpoint
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Return a 204, then validate that the auth_req_id matches the one previously issued
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  Call the GET Consents API - Expect 200 and ensure the consent status is AUTHORISED
  Poll the Resources API every 30 seconds for up to 5 minutes while it answers 202 - Expect 200
  Call a data API the authorisation server declares in the Directory - Expect 200
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Começa como uma autorização por redirecionamento (FAPI hybrid) de um consentimento de pessoa jurídica e depois cai para CIBA para concluir a autorização.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa jurídica, ou seja 'Suporta Contas PJ'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa jurídica, levando businessEntity com o CNPJ configurado, loggedUser com o CPF configurado, e loggedUser.name com o nome configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Redirecione o usuário usando o processo FAPI Hybrid tradicional
  Aguarde o tempo de "expires_in" da resposta do PAR endpoint, ou o máximo de 10 minutos para o propósito deste teste. Se uma resposta de callback for recebida durante a espera, este teste falha
  Se nenhuma resposta de callback for recebida, chame GET /consents/{consentId} - Espere 200, status ainda AWAITING_AUTHORISATION, o que confirma que a tentativa hybrid não autorizou e o fallback se justifica
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  A Conformance Suite vai aguardar até 10 minutos para o usuário aprovar a requisição
  Espere uma Ping Notification recebida em POST /cb, que deve estar protegida por mTLS para o client_notification_endpoint definido
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  Retorne 204, depois valide que o auth_req_id corresponde ao emitido anteriormente
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Chame a API GET Consents - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Consulte a API Resources a cada 30 segundos por até 5 minutos enquanto ela responder 202 - Espere 200
  Chame uma API de dados que o servidor de autorização declara no diretório - Espere 200
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_consent-approval_ping_happy-path_PF_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Validate the full CIBA ping authorization for a consent, from client credentials through resource access. This is the clean asynchronous flow with no fallback.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the personal permission set, carrying loggedUser with the configured CPF - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Conformance Suite will now wait up to 10 minutes for the user to approve the request
  Expect an incoming Ping Notification on POST /cb, which must be mTLS protected for the defined client_notification_endpoint
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Return a 204, then validate that the auth_req_id matches the one previously issued
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  Call the GET Consents API - Expect 200 and ensure the consent status is AUTHORISED
  Poll the Resources API every 30 seconds for up to 5 minutes while it answers 202 - Expect 200
  Call a data API the authorisation server declares in the Directory - Expect 200
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Valide a autorização CIBA ping completa de um consentimento, do client credentials até o acesso ao recurso. Este é o fluxo assíncrono limpo, sem fallback.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa física, ou seja 'Suporta Contas PF'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa física, levando loggedUser com o CPF configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  A Conformance Suite vai aguardar até 10 minutos para o usuário aprovar a requisição
  Espere uma Ping Notification recebida em POST /cb, que deve estar protegida por mTLS para o client_notification_endpoint definido
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  Retorne 204, depois valide que o auth_req_id corresponde ao emitido anteriormente
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Chame a API GET Consents - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Consulte a API Resources a cada 30 segundos por até 5 minutos enquanto ela responder 202 - Espere 200
  Chame uma API de dados que o servidor de autorização declara no diretório - Espere 200
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Validate the full CIBA ping authorization for a consent created for a business entity, from client credentials through resource access. This is the clean asynchronous flow with no fallback.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the business permission set, carrying businessEntity with the configured CNPJ, loggedUser with the configured CPF, and loggedUser.name with the configured name - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Conformance Suite will now wait up to 10 minutes for the user to approve the request
  Expect an incoming Ping Notification on POST /cb, which must be mTLS protected for the defined client_notification_endpoint
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Return a 204, then validate that the auth_req_id matches the one previously issued
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  Call the GET Consents API - Expect 200 and ensure the consent status is AUTHORISED
  Poll the Resources API every 30 seconds for up to 5 minutes while it answers 202 - Expect 200
  Call a data API the authorisation server declares in the Directory - Expect 200
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Valide a autorização CIBA ping completa de um consentimento criado para pessoa jurídica, do client credentials até o acesso ao recurso. Este é o fluxo assíncrono limpo, sem fallback.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa jurídica, ou seja 'Suporta Contas PJ'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa jurídica, levando businessEntity com o CNPJ configurado, loggedUser com o CPF configurado, e loggedUser.name com o nome configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  A Conformance Suite vai aguardar até 10 minutos para o usuário aprovar a requisição
  Espere uma Ping Notification recebida em POST /cb, que deve estar protegida por mTLS para o client_notification_endpoint definido
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  Retorne 204, depois valide que o auth_req_id corresponde ao emitido anteriormente
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Chame a API GET Consents - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Consulte a API Resources a cada 30 segundos por até 5 minutos enquanto ela responder 202 - Espere 200
  Chame uma API de dados que o servidor de autorização declara no diretório - Espere 200
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_ping-to-poll-fallback_PJ_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Validate the ping to poll fallback for a business entity consent: when the ping callback fails repeatedly, the receiver falls back to polling the consent status until authorization completes.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the business permission set, carrying businessEntity with the configured CNPJ, loggedUser with the configured CPF, and loggedUser.name with the configured name - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Expect 3 incoming Ping Notifications on POST /cb, which must be mTLS protected for the defined client_notification_endpoint. Conformance Suite will wait a maximum of 10 minutes for this test purpose
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Conformance Suite will return 529 for every call that passes these checks, simulating callback failure. If fewer than 3 calls are received, the test fails
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  After the third incoming ping notification, call GET /consents/{consentId} - Expect 200 and ensure the consent status is AUTHORISED
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Valide o fallback de ping para poll em um consentimento de pessoa jurídica: quando o callback de ping falha repetidamente, a receptora passa a consultar o status do consentimento até a autorização se completar.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa jurídica, ou seja 'Suporta Contas PJ'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa jurídica, levando businessEntity com o CNPJ configurado, loggedUser com o CPF configurado, e loggedUser.name com o nome configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  Espere 3 Ping Notifications recebidas em POST /cb, que devem estar protegidas por mTLS para o client_notification_endpoint definido. A Conformance Suite vai aguardar no máximo 10 minutos para o propósito deste teste
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  A Conformance Suite vai retornar 529 em todas as chamadas que passarem nessas verificações, simulando falha de callback. Se menos de 3 chamadas forem recebidas, o teste falha
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Após a terceira ping notification recebida, chame GET /consents/{consentId} - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Exclua o cliente registrado, mesmo em caso de falha durante o teste

### ciba_ping-to-poll-fallback_PF_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3

**Plan Display Name:** CIBA - v2.1.0 - Customer Data - Conformance Suite

**Test Plan:** ciba_customer-data_PF-PJ_test-plan_v2-1

**Summary (EN):**

Validate the ping to poll fallback: when the ping callback fails repeatedly, the receiver falls back to polling the consent status until authorization completes.

[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

  [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
  This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
  Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
  Obtain a SSA from the Directory
  Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
  Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
  Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
  Call POST /consents to create a consent with the personal permission set, carrying loggedUser with the configured CPF - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
  Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
  Expect 3 incoming Ping Notifications on POST /cb, which must be mTLS protected for the defined client_notification_endpoint. Conformance Suite will wait a maximum of 10 minutes for this test purpose
  Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
  Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
  Conformance Suite will return 529 for every call that passes these checks, simulating callback failure. If fewer than 3 calls are received, the test fails
  Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
  After the third incoming ping notification, call GET /consents/{consentId} - Expect 200 and ensure the consent status is AUTHORISED
  Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
  Delete the registered client, even in case of failure during the test

**Summary (PT):**

Valide o fallback de ping para poll: quando o callback de ping falha repetidamente, a receptora passa a consultar o status do consentimento até a autorização se completar.

[User Interaction] Este teste requer que o testador acesse e aprove o consentimento por um fluxo desacoplado (CIBA)

  [Setup] Antes de iniciar este teste, registre no diretório, no software statement do cliente que você vai usar, o campo software_backchannel_client_notification_endpoint com o valor https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, onde {alias} é o valor do campo alias no formulário de configuração
  Este módulo roda quando o formulário de configuração e o registro do servidor de autorização no diretório incluem produtos de pessoa física, ou seja 'Suporta Contas PF'. Ele é ignorado quando ambos excluem, e a execução falha no início quando os dois discordam
  Chame o Discovery Endpoint (.well-known), verifique que grant_types_supported contenha o grant type CIBA, que backchannel_token_delivery_modes_supported traga ping e nenhum outro modo, que backchannel_user_code_parameter_supported não seja true, que backchannel_authentication_request_signing_alg_values_supported contenha PS256 e que mtls_endpoint_aliases traga backchannel_authentication_endpoint, e obtenha backchannel_authentication_endpoint
  Obtenha uma SSA do diretório
  Leia software_backchannel_client_notification_endpoint da SSA e valide: o host deve corresponder ao ambiente da Conformance e o segmento de alias deve corresponder ao campo alias no formulário de configuração. Use esse valor como backchannel_client_notification_endpoint ao registrar o cliente
  Chame o Registration Endpoint para criar um cliente habilitado para CIBA, enviando backchannel_client_notification_endpoint como o endpoint de notificação, backchannel_token_delivery_mode como 'ping', backchannel_authentication_request_signing_alg como 'PS256', backchannel_user_code_parameter como false, id_token_encrypted_response_alg como 'RSA-OAEP', id_token_encrypted_response_enc como 'A256GCM' e grant_types incluindo "urn:openid:params:grant-type:ciba" - Espere 201 - Valide que a resposta retorne o grant type CIBA, e que o modo de entrega, o endpoint de notificação, o algoritmo de assinatura e backchannel_user_code_parameter, quando retornados, correspondam ao que foi enviado
  Chame POST /token (grant_type=client_credentials) para obter o access token da transmissora - Espere 200, salve o access_token
  Chame POST /consents para criar um consentimento com o conjunto de permissões de pessoa física, levando loggedUser com o CPF configurado - Espere 201, valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame POST /bc-authorize enviando os escopos incluindo consent:{consentId}, 'login_hint' como o consentId e um client_notification_token - Espere 200 - verifique que a resposta contenha um auth_req_id válido e o campo obrigatório expires_in, mais um campo interval opcional que assume 5 segundos quando ausente
  Chame GET /consents/{consentId} com o id salvo - Espere 200, valide o status do consentimento como AWAITING_AUTHORISATION
  Espere 3 Ping Notifications recebidas em POST /cb, que devem estar protegidas por mTLS para o client_notification_endpoint definido. A Conformance Suite vai aguardar no máximo 10 minutos para o propósito deste teste
  Valide o certificado de cliente apresentado com o ping: ele deve estar dentro do período de validade, encadear até uma raiz publicada pelo diretório, seguir o perfil de certificados do Open Finance Brasil e pertencer à organização do servidor de autorização sob teste - Retorne 403 e falhe o teste caso contrário
  Valide que o header Authorization carrega o client_notification_token como bearer token - Retorne 401 e falhe o teste caso contrário
  A Conformance Suite vai retornar 529 em todas as chamadas que passarem nessas verificações, simulando falha de callback. Se menos de 3 chamadas forem recebidas, o teste falha
  Chame POST /token (grant_type=client_credentials) de novo com o escopo consents para obter um novo access token da transmissora antes de ler o status do consentimento - Espere 200, salve o access_token
  Após a terceira ping notification recebida, chame GET /consents/{consentId} - Espere 200 e garanta que o status do consentimento seja AUTHORISED
  Chame o Token endpoint enviando o auth_req_id e o grant type "urn:openid:params:grant-type:ciba" para obter o access_token, o refresh_token e o id_token - Espere 200 - Valide que o access_token expire entre 300 e 900 segundos - Decifre o id_token com a chave de criptografia registrada e valide sua assinatura, algoritmo de assinatura, emissor, audiência, validade e o claim acr
  Exclua o cliente registrado, mesmo em caso de falha durante o teste
