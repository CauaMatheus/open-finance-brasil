# FVP-All-plans

Fonte: `wiki/uploads/509b14d8cce025f40cfb7aa1ebb2557a/FVP-All-plans.xlsx`

## Catalog

| DCR Tests \| Production Tests - FVP \| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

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
  Tente criar um payment consent agendado para um dia muito distante no futuro, com payment date de hoje + 740 dias, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como hoje D+740
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um payment consent sem o campo date, esperando o erro PARAMETRO_NAO_INFORMADO
  Crie o consentimento com o payload de requisição sem o campo date fornecido
  Chame os endpoints POST Consents
  Espere 422 com o erro PARAMETRO_NAO_INFORMADO - Valide a resposta de erro
  Apague o client criado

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

### directory_api_server-family-completeness_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the required endpoints of the API family have been registered

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, check that the FamilyComplete flag is not set to False
  For the accounts API family, do not blanket-skip: if FamilyComplete is False, confirm via the accounts swagger that the only missing endpoint is /accounts/{accountId}/reserved-balances, an optional endpoint for institutions that do not offer reserved balances (caixinhas), and fail if anything else is missing

**Summary (PT):**

Certifique-se de que os endpoints obrigatórios da API family foram registrados

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, verifique que a flag FamilyComplete não está definida como False
  Para a API family de accounts, não pule o teste em bloco: se FamilyComplete for False, confirme pelo swagger de accounts que o único endpoint ausente é /accounts/{accountId}/reserved-balances, um endpoint opcional para instituições que não oferecem saldos reservados (caixinhas), e falhe se qualquer outro estiver ausente

### directory_api_server-family-scope-coverage_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all API Family Types published by the Authorisation Server
  List all scopes supported from the well-known
  For each API Family Type published, verify that the corresponding scope is supported in the well-known
  Validate every family and report all failures together, each error naming the family and the missing scope

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os API Family Types publicados pelo Authorisation Server
  Liste todos os scopes suportados no well-known
  Para cada API Family Type publicado, verifique que o scope correspondente é suportado no well-known
  Valide todas as famílias e reporte todas as falhas juntas, cada erro nomeando a família e o scope ausente

### directory_api_server-functional-certification-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Functional Certification has been correctly registered in the Functional APIs

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, validate that the URI matches the functional submissions structure for that family and the major version declared, in accordance with the certification start date
  URI structure: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

**Summary (PT):**

Certifique-se de que a Functional Certification foi corretamente registrada nas Functional APIs

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, valide que a URI corresponde à estrutura de submissions funcionais daquela família e à major version declarada, de acordo com a data de início da certificação
  Estrutura da URI: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

### directory_api_certification-status_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the status of Api Resource Certification is correctly registered

  Obtain all the Api Resource Certifications published for the tested Authorisation Server
  Validate the Certification Status of each Api Resource

**Summary (PT):**

Certifique-se de que o status da Api Resource Certification esteja corretamente registrado

  Obtenha todas as Api Resource Certifications publicadas para o Authorisation Server testado
  Valide o Certification Status de cada Api Resource

### directory_api_server-mandatory-scopes_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that an organisation with the DADOS role declares the mandatory scopes

  Obtain the organisation Domain ROLEs from the Directory
  List all scopes supported from the well-known
  If the organisation holds the DADOS role, verify that all mandatory scopes are present

**Summary (PT):**

Certifique-se de que uma organisation com a role DADOS declara os scopes obrigatórios

  Obtenha os Domain ROLEs da organisation no diretório
  Liste todos os scopes suportados no well-known
  Se a organisation possui a role DADOS, verifique que todos os scopes obrigatórios estão presentes

### directory_api_server-pf-pj-flags_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the PF and PJ account flags declared in the Directory are coherent with the customer data the Authorisation Server offers

  Obtain the Authorisation Server from the Directory participants endpoint
  Read the Suporta Contas PF and Suporta Contas PJ flags from the Authorisation Server Flags object
  Skip this test when the Authorisation Server registers neither customers-personal nor customers-business
  Fail when customers-business is registered and Suporta Contas PJ is not declared
  Fail when customers-personal is registered and Suporta Contas PF is not declared
  Fail when only customers-personal is registered and Suporta Contas PJ is declared
  Fail when only customers-business is registered and Suporta Contas PF is declared

**Summary (PT):**

Certifique-se de que as flags de conta PF e PJ declaradas no diretório são coerentes com os dados de cliente que o Authorisation Server oferece

  Obtenha o Authorisation Server no endpoint diretório participants
  Leia as flags Suporta Contas PF e Suporta Contas PJ no objeto Flags do Authorisation Server
  Pule este teste quando o Authorisation Server não registra nem customers-personal nem customers-business
  Falhe quando customers-business está registrado e Suporta Contas PJ não está declarada
  Falhe quando customers-personal está registrado e Suporta Contas PF não está declarada
  Falhe quando apenas customers-personal está registrado e Suporta Contas PJ está declarada
  Falhe quando apenas customers-business está registrado e Suporta Contas PF está declarada

### directory_api_server-presentation-metadata_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Server has been registered with valid metadata

  Obtain the Authorisation Server from the Directory participants endpoint
  Call the registered CustomerFriendlyLogoUri
  Validate the logo in accordance with the UX Guidelines

**Summary (PT):**

Certifique-se de que o servidor foi registrado com metadados válidos

  Obtenha o Authorisation Server no endpoint diretório participants
  Chame a CustomerFriendlyLogoUri registrada
  Valide o logo de acordo com as UX Guidelines

### directory_api_server-scope-family-coverage_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all scopes supported from the well-known
  List all API Family Types published by the Authorisation Server
  For each scope supported, excluding openid and the mandatory scopes, verify that the corresponding API Family Type is published by the Authorisation Server
  Validate every scope and report all failures together, each error naming the scope and the missing API family type

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os scopes suportados no well-known
  Liste todos os API Family Types publicados pelo Authorisation Server
  Para cada scope suportado, excluindo openid e os scopes obrigatórios, verifique que o API Family Type correspondente é publicado pelo Authorisation Server
  Valide todos os scopes e reporte todas as falhas juntas, cada erro nomeando o scope e o API family type ausente

### directory_api_server-scope-role_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the correct Domain ROLEs are created, according to the scopes supported

  List all scopes supported from the well-known
  Look for the corresponding Domain ROLEs into the Directory
  For each scope supported, verify that the organisation holds the required Domain ROLE

**Summary (PT):**

Certifique-se de que os Domain ROLEs corretos foram criados, de acordo com os scopes suportados

  Liste todos os scopes suportados no well-known
  Procure os Domain ROLEs correspondentes no diretório
  Para cada scope suportado, verifique que a organisation possui o Domain ROLE exigido

### directory_api_server-security-certification_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Security Certification has been correctly added into the Authorisation Server

  Obtain the Authorisation Server from the Directory participants endpoint
  Obtain all valid Security Certifications published for the tested Authorisation Server
  Expect at least one active Security Certification within the validity window
  Validate that the required security certification BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) is present among the active certifications
  Validate that the Certification URI value has the structure (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip in accordance with the certification start date

**Summary (PT):**

Certifique-se de que a Security Certification foi corretamente adicionada ao Authorisation Server

  Obtenha o Authorisation Server no endpoint diretório participants
  Obtenha todas as Security Certifications válidas publicadas para o Authorisation Server testado
  Espere pelo menos uma Security Certification ativa dentro da janela de validade
  Valide que a security certification exigida BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) está presente entre as certifications ativas
  Valide que o valor da Certification URI tem a estrutura (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip de acordo com a data de início da certificação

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

Garanta que um status de erro seja enviado na POST Consents API em diferentes cenários inconsistentes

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
  5. 5. Garanta que o x-fapi-interaction-id seja validado e que um válido seja devolvido na resposta
  Chame o endpoint POST consents com o x-fapi-interaction-id como "123456"
  Espere 400 ou 422 PARAMETRO_INVALIDO - Valide a mensagem de erro, garanta que um x-fapi-interaction-id válido seja enviado na resposta e que seja um UUID conforme a RFC4122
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
  Apague o client criado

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
  Espere que o servidor aceite a mensagem e retorne um 201 - Valide o response_body e garanta que o JWT tenha sido corretamente assinado pela chave registrada no A.S.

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
  Chame o endpoint POST recurring-consents com os campos de pix automático, enviando minimumVariableAmount como 1 BRL e maximumVariableAmount como 0.5 BRL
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

Garanta que as validações estejam sendo executadas no endpoint POST recurring-consents e que um consentimento não possa ser criado em requisições inválidas

  Chame o endpoint POST recurring-consents sem o campo recurringConfiguration.sweeping
  Espere 422 PARAMETRO_NAO_INFORMADO ou 400 - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com a data de início como D+10 e expirationDateTime como D+5
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido
  Chame o endpoint POST recurring-consents com o x-fapi-interaction-id como '123456'
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido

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
  Espere 200 - Valide a resposta e garanta o status como REJECTED, rejectedBy como USUARIO, rejectedFrom como INICIADORA e reason.code como REJEITADO_USUARIO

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

Garanta que o endpoint POST /portabilities recuse uma requisição autorizada com um token client_credentials:

  Gere um token client-credentials com o scope consents
  Chame o endpoint POST /portabilities, enviando um payload simulado mas válido com data.institution.proposing.companyCnpj = CNPJ da FVP e enviando Authorization como um token com o grant client_credentials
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

Garanta que uma extensão não possa ser feita se o consentimento estiver no status AWAITING_AUTHORISATION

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

Garanta a falha quando o consentimento de jornada otimizada for criado com permissões incorretas.

  Este teste é ignorado quando o servidor de autorização não disponibiliza o endpoint de consentimento.
  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") enviando isLinked = true
  Espere 422 - reason = COMBINACAO_PERMISSOES_INCORRETA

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

  Obtenha todos os endpoints de URI funcional mTLS base definidos nos principais testes de fase 2 e 3 do servidor a partir do diretório, usando a API de participantes do diretório e a discoveryUrl fornecida.
  No máximo 12 endpoints funcionais devem ser obtidos: consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
  Extraia o certificado do servidor do Token Endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas
  Extraia o certificado do servidor do Registration Endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas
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

  Crie um consentimento com apenas permissões RESOURCES_READ V3-3-1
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

Valide que a API de consentimento V3-3-1 aceita todos os grupos de consentimento. O módulo de teste criará uma série de requisições de consentimento com grupos de permissão válidos e espera, para cada uma delas, que um 201 seja retornado pelo servidor contendo apenas agrupamentos completos de permissões do pedido ou, em vez disso, uma resposta de erro 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES porque o servidor não suporta o grupo enviado. Para Credit Operation, Investments e Exchange, uma resposta 201 é sempre esperada.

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

Garanta que os dados de cliente que o Authorisation Server compartilha para um titular pessoa física e para um titular pessoa jurídica correspondem às flags de conta PF e PJ declaradas no diretório

  Obtenha o Authorisation Server no endpoint diretório participants e resolva o endpoint de consents v3. Se a família não estiver registrada, pule este teste, pois não há produto para verificar
  Crie um client executando um DCR contra o servidor fornecido - Espere sucesso
  Leia as flags Suporta Contas PF e Suporta Contas PJ declaradas no diretório
  Chame o endpoint POST Consents com CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ e RESOURCES_READ, e sem businessEntity
  Chame o endpoint POST Consents com CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ e RESOURCES_READ, e com um businessEntity contendo o CNPJ 44471172000119
  Trate um 201 carregando a permissão de cliente como o tipo de titular sendo compartilhado, e um 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES como não sendo compartilhado
  Espere o tipo de titular pessoa física compartilhado quando Suporta Contas PF está declarada, e não compartilhado quando não está
  Espere o tipo de titular pessoa jurídica compartilhado quando Suporta Contas PJ está declarada, e não compartilhado quando não está
  Falhe em qualquer outra resposta, incluindo um 201 que não carrega a permissão, registrando as permissões retornadas ou o error code e o campo detail, reportando o cenário como não lido em vez de como divergência da flag
  Se a instituição retornar um 529 em vez do status esperado, aguarde 10 segundos e repita a chamada ao endpoint - Faça essa sequência 3 vezes. Retorne uma falha se as três chamadas forem 529
  Execute cada cenário até o fim, exclua cada consent criado e exclua o client criado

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

Valide que requisições com consents incompatíveis retornem HTTP 422 e requisições com x-fapi-interaction-id ausente ou inválido retornem HTTP 400

  Chame o endpoint de Token usando o escopo consents V3-3-1
  Crie um consentimento enviando permissões personal e business juntas
  Espere 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Valide a mensagem de erro
  Crie um consentimento sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi foi devolvido
  Crie um consentimento com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi válido foi devolvido

### fvp-payments_api_pixscheduling-dates-unhappy_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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
  Tente criar um payment consent agendado para um dia muito distante no futuro, com payment date de hoje + 740 dias, e espere uma resposta 422 com o erro DATA_PAGAMENTO_INVALIDA
  Crie o consentimento com o payload de requisição com o campo schedule.single.date definido como hoje D+740
  Chame os endpoints POST Consents
  Espere 422 com o erro DATA_PAGAMENTO_INVALIDA - Valide a resposta de erro
  Tente criar um payment consent sem o campo date, esperando o erro PARAMETRO_NAO_INFORMADO
  Crie o consentimento com o payload de requisição sem o campo date fornecido
  Chame os endpoints POST Consents
  Espere 422 com o erro PARAMETRO_NAO_INFORMADO - Valide a resposta de erro
  Apague o client criado

### dcr_api_fvp-no-subject-type_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  After the registration, a PUT will be made to the RFC7592 client without optional subject_type and sector_identifier_uri fields in the request_body, which must succeed.

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o directory client id fornecidos na configuração do teste)
  Registre um novo client no servidor de autorização alvo.
  Após o registro, um PUT será feito ao cliente RFC7592 sem os campos opcionais subject_type e sector_identifier_uri no request_body, o que deve ser bem-sucedido.

### dcr_api_fvp-multiple-clients_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### directory_api_server-family-completeness_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the required endpoints of the API family have been registered

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, check that the FamilyComplete flag is not set to False
  For the accounts API family, do not blanket-skip: if FamilyComplete is False, confirm via the accounts swagger that the only missing endpoint is /accounts/{accountId}/reserved-balances, an optional endpoint for institutions that do not offer reserved balances (caixinhas), and fail if anything else is missing

**Summary (PT):**

Certifique-se de que os endpoints obrigatórios da API family foram registrados

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, verifique que a flag FamilyComplete não está definida como False
  Para a API family de accounts, não pule o teste em bloco: se FamilyComplete for False, confirme pelo swagger de accounts que o único endpoint ausente é /accounts/{accountId}/reserved-balances, um endpoint opcional para instituições que não oferecem saldos reservados (caixinhas), e falhe se qualquer outro estiver ausente

### directory_api_server-family-scope-coverage_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all API Family Types published by the Authorisation Server
  List all scopes supported from the well-known
  For each API Family Type published, verify that the corresponding scope is supported in the well-known
  Validate every family and report all failures together, each error naming the family and the missing scope

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os API Family Types publicados pelo Authorisation Server
  Liste todos os scopes suportados no well-known
  Para cada API Family Type publicado, verifique que o scope correspondente é suportado no well-known
  Valide todas as famílias e reporte todas as falhas juntas, cada erro nomeando a família e o scope ausente

### directory_api_server-functional-certification-uri_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the Functional Certification has been correctly registered in the Functional APIs

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, validate that the URI matches the functional submissions structure for that family and the major version declared, in accordance with the certification start date
  URI structure: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

**Summary (PT):**

Certifique-se de que a Functional Certification foi corretamente registrada nas Functional APIs

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, valide que a URI corresponde à estrutura de submissions funcionais daquela família e à major version declarada, de acordo com a data de início da certificação
  Estrutura da URI: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

### directory_api_certification-status_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the status of Api Resource Certification is correctly registered

  Obtain all the Api Resource Certifications published for the tested Authorisation Server
  Validate the Certification Status of each Api Resource

**Summary (PT):**

Certifique-se de que o status da Api Resource Certification esteja corretamente registrado

  Obtenha todas as Api Resource Certifications publicadas para o Authorisation Server testado
  Valide o Certification Status de cada Api Resource

### directory_api_server-mandatory-scopes_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that an organisation with the DADOS role declares the mandatory scopes

  Obtain the organisation Domain ROLEs from the Directory
  List all scopes supported from the well-known
  If the organisation holds the DADOS role, verify that all mandatory scopes are present

**Summary (PT):**

Certifique-se de que uma organisation com a role DADOS declara os scopes obrigatórios

  Obtenha os Domain ROLEs da organisation no diretório
  Liste todos os scopes suportados no well-known
  Se a organisation possui a role DADOS, verifique que todos os scopes obrigatórios estão presentes

### directory_api_server-pf-pj-flags_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the PF and PJ account flags declared in the Directory are coherent with the customer data the Authorisation Server offers

  Obtain the Authorisation Server from the Directory participants endpoint
  Read the Suporta Contas PF and Suporta Contas PJ flags from the Authorisation Server Flags object
  Skip this test when the Authorisation Server registers neither customers-personal nor customers-business
  Fail when customers-business is registered and Suporta Contas PJ is not declared
  Fail when customers-personal is registered and Suporta Contas PF is not declared
  Fail when only customers-personal is registered and Suporta Contas PJ is declared
  Fail when only customers-business is registered and Suporta Contas PF is declared

**Summary (PT):**

Certifique-se de que as flags de conta PF e PJ declaradas no diretório são coerentes com os dados de cliente que o Authorisation Server oferece

  Obtenha o Authorisation Server no endpoint diretório participants
  Leia as flags Suporta Contas PF e Suporta Contas PJ no objeto Flags do Authorisation Server
  Pule este teste quando o Authorisation Server não registra nem customers-personal nem customers-business
  Falhe quando customers-business está registrado e Suporta Contas PJ não está declarada
  Falhe quando customers-personal está registrado e Suporta Contas PF não está declarada
  Falhe quando apenas customers-personal está registrado e Suporta Contas PJ está declarada
  Falhe quando apenas customers-business está registrado e Suporta Contas PF está declarada

### directory_api_server-presentation-metadata_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the Server has been registered with valid metadata

  Obtain the Authorisation Server from the Directory participants endpoint
  Call the registered CustomerFriendlyLogoUri
  Validate the logo in accordance with the UX Guidelines

**Summary (PT):**

Certifique-se de que o servidor foi registrado com metadados válidos

  Obtenha o Authorisation Server no endpoint diretório participants
  Chame a CustomerFriendlyLogoUri registrada
  Valide o logo de acordo com as UX Guidelines

### directory_api_server-scope-family-coverage_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all scopes supported from the well-known
  List all API Family Types published by the Authorisation Server
  For each scope supported, excluding openid and the mandatory scopes, verify that the corresponding API Family Type is published by the Authorisation Server
  Validate every scope and report all failures together, each error naming the scope and the missing API family type

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os scopes suportados no well-known
  Liste todos os API Family Types publicados pelo Authorisation Server
  Para cada scope suportado, excluindo openid e os scopes obrigatórios, verifique que o API Family Type correspondente é publicado pelo Authorisation Server
  Valide todos os scopes e reporte todas as falhas juntas, cada erro nomeando o scope e o API family type ausente

### directory_api_server-scope-role_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the correct Domain ROLEs are created, according to the scopes supported

  List all scopes supported from the well-known
  Look for the corresponding Domain ROLEs into the Directory
  For each scope supported, verify that the organisation holds the required Domain ROLE

**Summary (PT):**

Certifique-se de que os Domain ROLEs corretos foram criados, de acordo com os scopes suportados

  Liste todos os scopes suportados no well-known
  Procure os Domain ROLEs correspondentes no diretório
  Para cada scope suportado, verifique que a organisation possui o Domain ROLE exigido

### directory_api_server-security-certification_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Certify that the Security Certification has been correctly added into the Authorisation Server

  Obtain the Authorisation Server from the Directory participants endpoint
  Obtain all valid Security Certifications published for the tested Authorisation Server
  Expect at least one active Security Certification within the validity window
  Validate that the required security certification BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) is present among the active certifications
  Validate that the Certification URI value has the structure (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip in accordance with the certification start date

**Summary (PT):**

Certifique-se de que a Security Certification foi corretamente adicionada ao Authorisation Server

  Obtenha o Authorisation Server no endpoint diretório participants
  Obtenha todas as Security Certifications válidas publicadas para o Authorisation Server testado
  Espere pelo menos uma Security Certification ativa dentro da janela de validade
  Valide que a security certification exigida BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) está presente entre as certifications ativas
  Valide que o valor da Certification URI tem a estrutura (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip de acordo com a data de início da certificação

### fvp-payments_api_consents_negative_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

Garanta que um status de erro seja enviado na POST Consents API em diferentes cenários inconsistentes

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
  5. 5. Garanta que o x-fapi-interaction-id seja validado e que um válido seja devolvido na resposta
  Chame o endpoint POST consents com o x-fapi-interaction-id como "123456"
  Espere 400 ou 422 PARAMETRO_INVALIDO - Valide a mensagem de erro, garanta que um x-fapi-interaction-id válido seja enviado na resposta e que seja um UUID conforme a RFC4122
  Apague o client criado

### fvp-payments_api_consent-purpose-validation-unhappy-path-invalid-combination_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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
  Apague o client criado

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_bad-mtls_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but presenting a TLS client certificate that should not be trusted - the server must reject the registration attempt, either by refusing the TLS negotiation or returning a valid error response. The client configuration endpoint GET and DELETE methods are called with a bad TLS certificate and must be rejected.

**Summary (PT):** Execute o fluxo de DCR, mas apresentando um certificado TLS de cliente que não deve ser confiável - o servidor deve rejeitar a tentativa de registro, seja recusando a negociação TLS ou retornando uma resposta de erro válida. Os métodos GET e DELETE do endpoint de configuração do cliente são chamados com um certificado TLS inválido e devem ser rejeitados.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-delete_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Obtain a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration), register a new client on the target authorization server then check behaviour of GET/DELETE operations after client deletion.

**Summary (PT):** Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste), registre um novo cliente no authorization server alvo e então verifique o comportamento das operações GET/DELETE após a exclusão do cliente.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow-2_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The registration request has the members of the 'scope' string in a different order to the other happy flow variant test.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  A requisição de registro tem os membros da string 'scope' em uma ordem diferente da do outro teste de variante do happy flow.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow-1_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration).
  Registers a new client on the target authorization server.
  The registration request has the members of the 'grant_types' in a different order to the normal happy flow test, and includes the optional 'scope' parameter.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste).
  Registre um novo cliente no authorization server alvo.
  A requisição de registro tem os membros do 'grant_types' em uma ordem diferente da do teste de happy flow normal, e inclui o parâmetro opcional 'scope'.

### fvp_payments_consents_api_bad-logged_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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
  Espere que o servidor aceite a mensagem e retorne um 201 - Valide o response_body e garanta que o JWT tenha sido corretamente assinado pela chave registrada no A.S.

### fvp_consents_api_bad-logged_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-jwks-value_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but passing a jwks by value - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas passando um jwks por valor - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-jwks-uri_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but requesting a jwks uri not hosted on the OB Brazil directory - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas solicitando uma jwks uri não hospedada no diretório do OB Brazil - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-redirect-uri_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but requesting a redirect uri not present in the software statement - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas solicitando uma redirect uri não presente no software statement - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-registration-accesstoken_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Obtain a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration), register a new client on the target authorization server then check behaviour of GET/DELETE operations when a bad access token is used.

**Summary (PT):** Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste), registre um novo cliente no authorization server alvo e então verifique o comportamento das operações GET/DELETE quando um access token inválido é usado.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_invalid-ss-signature_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but using a software statement where the signature has been invalidated - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas usando um software statement cuja assinatura foi invalidada - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-mtls_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but without presenting a TLS client certificate - the server must reject the registration attempt, either by refusing the TLS negotiation or returning a valid error response. The client configuration endpoint GET and DELETE methods are called without a TLS certificate and must be rejected.

**Summary (PT):** Execute o fluxo de DCR, mas sem apresentar um certificado TLS de cliente - o servidor deve rejeitar a tentativa de registro, seja recusando a negociação TLS ou retornando uma resposta de erro válida. Os métodos GET e DELETE do endpoint de configuração do cliente são chamados sem um certificado TLS e devem ser rejeitados.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-redirect-uri_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but without including a redirect uri in the request body - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas sem incluir uma redirect uri no corpo da requisição - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_no-software-statement_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Perform the DCR flow, but without including a software statement (the values in the software statement are added to the body of the request) - the server must reject the registration attempt.

**Summary (PT):** Execute o fluxo de DCR, mas sem incluir um software statement (os valores do software statement são adicionados ao corpo da requisição) - o servidor deve rejeitar a tentativa de registro.

### dcr_api_fvp-sandbox-credentials_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):** Set hardcoded credentials from Sandbox Environment and perform the DCR flow, expecting the server to not accept a DCR - 201 response as certificates are not from that environment.

**Summary (PT):** Defina credenciais fixas do Ambiente Sandbox e execute o fluxo DCR, esperando que o servidor não aceite um DCR - resposta 201, pois os certificados não são desse ambiente.

### dcr_api_fvp-unhappy-tls-client-auth_test_module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration).
  Register a new client on the target authorization server.
  The test will then use a PUT to try and change the jwks_uri to an invalid one, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtenha um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste).
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar alterar a jwks_uri para uma inválida, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config-invalid-jwks-value_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The test will then use a PUT to try and add a jwks by value, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar adicionar um jwks por valor, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config-invalid-redirect-uri_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Obtains a software statement from the Brazil directory (using the client MTLS certificate and directory client id provided in the test configuration)
  Registers a new client on the target authorization server.
  The test will then use a PUT to try and add a redirect uri not in the software statement, the server must return an 'invalid_client_metadata' error.

**Summary (PT):**

Obtém um software statement do diretório do Brasil (usando o certificado MTLS do cliente e o client id do diretório fornecidos na configuração do teste)
  Registre um novo cliente no authorization server alvo.
  O teste então usará um PUT para tentar adicionar uma redirect uri que não está no software statement, o servidor deve retornar um erro 'invalid_client_metadata'.

### dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_client-config_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### fvp_automatic-payments_api_automatic-pix-invalid-creditor_open_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### fvp_automatic-payments_api_negative-consents_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

Garanta que as validações estejam sendo executadas no endpoint POST recurring-consents e que um consentimento não possa ser criado em requisições inválidas

  Chame o endpoint POST recurring-consents sem o campo recurringConfiguration.sweeping
  Espere 422 PARAMETRO_NAO_INFORMADO ou 400 - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents com a data de início como D+10 e expirationDateTime como D+5
  Espere 422 PARAMETRO_INVALIDO - Valide a mensagem de erro
  Chame o endpoint POST recurring-consents sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido
  Chame o endpoint POST recurring-consents com o x-fapi-interaction-id como '123456'
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi-interaction-id foi devolvido

### fvp_automatic-payments_api_rejected-consent_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### fvp_automatic-payments_api_sweeping-accounts-invalid-creditor_test-module_v2-2-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Ensure a consent for sweeping accounts cannot be created with invalid creditor account fields

  Call the POST recurring-consents endpoint with sweeping accounts fields, sending the logged user as provided on the config, and the creditor as a different one
  Expect 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message

**Summary (PT):**

Garanta que um consentimento para contas de sweeping não possa ser criado com campos de conta do recebedor inválidos

  Chame o endpoint POST recurring-consents com os campos de contas de sweeping, enviando o usuário logado conforme fornecido na configuração e o recebedor como um diferente
  Espere 422 DETALHE_PAGAMENTO_INVALIDO - Valide a mensagem de erro

### fvp_credit-portability_api_invalid_token_test-module_v1-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Ensure that the POST /portabilities endpoint rejects a request authorized with a client_credentials token:

  Generate a client-credentials token with scope consents
  Call the POST /portabilities endpoint, sending a mocked but valid payload with data.institution.proposing.companyCnpj = FVP CNPJ and sending Authorization as a token with the client_credentials grant
  Expects 401 or 403 - Validate error message

**Summary (PT):**

Garanta que o endpoint POST /portabilities recuse uma requisição autorizada com um token client_credentials:

  Gere um token client-credentials com o scope consents
  Chame o endpoint POST /portabilities, enviando um payload simulado mas válido com data.institution.proposing.companyCnpj = CNPJ da FVP e enviando Authorization como um token com o grant client_credentials
  Espere 401 ou 403 - Valide a mensagem de erro

### fvp-consents_api_extension-invalid-status_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Ensure an extension cannot be done if the consent is in AWAITING_AUTHORISATION status

  Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
  Expects 201 - Validate Response
  Call the GET Consents
  Expects 200 - Validate Response and check if the status is AWAITING_AUTHORISATION
  Call the POST Extends Endpoint with expirationDateTime as D+365, and all required headers
  Expects 401 or 403 - Validate Error Message

**Summary (PT):**

Garanta que uma extensão não possa ser feita se o consentimento estiver no status AWAITING_AUTHORISATION

  Chame o endpoint POST Consents com expirationDateTime como horário atual + 5 minutos
  Espere 201 - Valide a resposta
  Chame o GET Consents
  Espere 200 - Valide a resposta e verifique se o status é AWAITING_AUTHORISATION
  Chame o endpoint POST Extends com expirationDateTime como D+365 e todos os headers obrigatórios
  Espere 401 ou 403 - Valide a mensagem de erro

### fvp-enrollments_api_invalid-parameters_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

Ensure Failure when an optimised journey consent is created with incorrect permissions.

  This test will be skipped if the authorisation server does not have a consents endpoint available.
  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") sending isLinked = true
  Expect 422 — reason = COMBINACAO_PERMISSOES_INCORRETA

**Summary (PT):**

Garanta a falha quando o consentimento de jornada otimizada for criado com permissões incorretas.

  Este teste é ignorado quando o servidor de autorização não disponibiliza o endpoint de consentimento.
  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "EXCHANGES_READ") enviando isLinked = true
  Espere 422 - reason = COMBINACAO_PERMISSOES_INCORRETA

### fvp-payments_api_recurring-payments-consent-limit_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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
  Apague o client criado

### fvp-payments_api_recurring-payments-wrong-custom-quantity_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

**Summary (EN):**

This test aims to confirm if the Certificate Used on the Server Endpoints is aligned with the Brazil Certificate Standards

  Obtain all the base mTLS functional URI endpoints set in the major phase 2 and 3 tests, from the server retrieved from the Directory using the Directory participants API and the provided discoveryUrl.
  At Most 12 Functional Endpoints are to be obtained : consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
  Extract the Token Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  Extract the Registration Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
  Extract, for all the registered functional endpoints, the Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs

**Summary (PT):**

Este teste visa confirmar se o certificado usado nos endpoints do servidor está alinhado com os padrões de certificado do Brasil

  Obtenha todos os endpoints de URI funcional mTLS base definidos nos principais testes de fase 2 e 3 do servidor a partir do diretório, usando a API de participantes do diretório e a discoveryUrl fornecida.
  No máximo 12 endpoints funcionais devem ser obtidos: consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
  Extraia o certificado do servidor do Token Endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas
  Extraia o certificado do servidor do Registration Endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas
  Extraia, para todos os endpoints funcionais registrados, o certificado do servidor do endpoint - Valide que a cadeia de certificados segue a cláusula RFC5246 - 7.4.2. Valide que o certificado folha enviado é emitido por uma das CAs OPF aceitas

### fvp-consents_api_negative_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

  Crie um consentimento com apenas permissões RESOURCES_READ V3-3-1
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

### dcr_api_fvp-brcac-ae-support-certisign_test-module

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

### fvp-consents_api_permission-groups_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

Valide que a API de consentimento V3-3-1 aceita todos os grupos de consentimento. O módulo de teste criará uma série de requisições de consentimento com grupos de permissão válidos e espera, para cada uma delas, que um 201 seja retornado pelo servidor contendo apenas agrupamentos completos de permissões do pedido ou, em vez disso, uma resposta de erro 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES porque o servidor não suporta o grupo enviado. Para Credit Operation, Investments e Exchange, uma resposta 201 é sempre esperada.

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

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

Garanta que os dados de cliente que o Authorisation Server compartilha para um titular pessoa física e para um titular pessoa jurídica correspondem às flags de conta PF e PJ declaradas no diretório

  Obtenha o Authorisation Server no endpoint diretório participants e resolva o endpoint de consents v3. Se a família não estiver registrada, pule este teste, pois não há produto para verificar
  Crie um client executando um DCR contra o servidor fornecido - Espere sucesso
  Leia as flags Suporta Contas PF e Suporta Contas PJ declaradas no diretório
  Chame o endpoint POST Consents com CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ e RESOURCES_READ, e sem businessEntity
  Chame o endpoint POST Consents com CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ e RESOURCES_READ, e com um businessEntity contendo o CNPJ 44471172000119
  Trate um 201 carregando a permissão de cliente como o tipo de titular sendo compartilhado, e um 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES como não sendo compartilhado
  Espere o tipo de titular pessoa física compartilhado quando Suporta Contas PF está declarada, e não compartilhado quando não está
  Espere o tipo de titular pessoa jurídica compartilhado quando Suporta Contas PJ está declarada, e não compartilhado quando não está
  Falhe em qualquer outra resposta, incluindo um 201 que não carrega a permissão, registrando as permissões retornadas ou o error code e o campo detail, reportando o cenário como não lido em vez de como divergência da flag
  Se a instituição retornar um 529 em vez do status esperado, aguarde 10 segundos e repita a chamada ao endpoint - Faça essa sequência 3 vezes. Retorne uma falha se as três chamadas forem 529
  Execute cada cenário até o fim, exclua cada consent criado e exclua o client criado

### fvp-consents_api_bad-consents_test-module_v3-3-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Automatic FVP Mirror - Open FVP

**Test Plan:** dcr-fvp-yacs_test-plan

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

Valide que requisições com consents incompatíveis retornem HTTP 422 e requisições com x-fapi-interaction-id ausente ou inválido retornem HTTP 400

  Chame o endpoint de Token usando o escopo consents V3-3-1
  Crie um consentimento enviando permissões personal e business juntas
  Espere 422 PERMISSAO_PF_PJ_EM_CONJUNTO - Valide a mensagem de erro
  Crie um consentimento sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi foi devolvido
  Crie um consentimento com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e verifique se um x-fapi válido foi devolvido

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

### fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal - Open FVP

**Test Plan:** fvp-credit-portability_open_test-plan-v1-1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is required at the request for all endpoints.

Ensure that the portabilities endpoints cannot be called using the incorrect token grant type.

Ensure that the [POST] portabilities endpoints cannot be called using x-idempotency-key already used.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

1 - Validate the Behavior in GET portability-eligibility endpoint

  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]

1.1 - Validate x-fapi-interaction-id

  Call GET /credit-operations/{contractId}/portability-eligibility without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call GET /credit-operations/{contractId}/portability-eligibility with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

1.2 - Validate Grant

  Call GET /credit-operations/{contractId}/portability-eligibility sending Authorization as token with client_credentials grant
  Expect a 401 or 403 - Validate error message

1.3 - Happy Path

  Call GET /credit-operations/{contractId}/portability-eligibility with authorization_code grant, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

2 - Validate the Behavior in POST/GET/PATCH portabilities endpoints

2.1 - Validate x-fapi-interaction-id

  Call the POST /portabilities endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the POST /portabilities endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

2.2 - Validate Grant Type

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    data.proposing.creditor.companyCnpj = FVP CNPJ
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Authorization = token with client_credentials grant
    Expects 401 or 403 - Validate error message

2.3 - Happy Path

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    data.proposing.creditor.companyCnpj = FVP CNPJ
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    valid x-fapi-interaction-id
    valid grant type
    Expect 202 - Validate the response according to the specification and ensure x-fapi-interaction-id is the same one sent back

2.4 - Validate Idempotency-Key

  Call the POST /portabilities endpoint sending the same idempotency key but different payload from previous request
  Expect 422 - Validate the response expect errors code as 'ERRO_IDEMPOTENCIA'

2.5 - Validate x-fapi-interaction-id

  Call the Get /portabilities/{portabilityId} endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the Get /portabilities/{portabilityId} endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

2.6 - Validate Grant

  Call the Get /portabilities/{portabilityId} endpoint sending Authorization as token with authorization_code grant
  Expects 401 or 403 - Validate error message
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending Authorization as token with authorization_code grant
  Expects 401 or 403 - Validate error message

3 - Validate the Behavior in GET account-data endpoint

3.1 - Validate Grant

  Call the GET portabilities/{portabilityId}/account-data endpoint sending Authorization as token with authorization_code grant
  Expects 401 or 403 - Validate error message

3.2 - Validate x-fapi-interaction-id

  Call the GET portabilities/{portabilityId}/account-data endpoint without the x-fapi-interaction-id
  Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET portabilities/{portabilityId}/account-data endpoint with an invalid x-fapi-interaction-id
  Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

4 - Cancel Portability

  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
  Call DELETE /consents/{consentId} endpoint
  Expect 204 - Validate the response

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja exigido na requisição para todos os endpoints.

Garanta que os endpoints de portabilities não possam ser chamados usando o grant type de token incorreto.

Garanta que os endpoints [POST] portabilities não possam ser chamados usando uma x-idempotency-key já utilizada.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

1 - Valide o comportamento no endpoint GET portability-eligibility

  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]

1.1 - Valide o x-fapi-interaction-id

  Chame GET /credit-operations/{contractId}/portability-eligibility sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame GET /credit-operations/{contractId}/portability-eligibility com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

1.2 - Valide o Grant

  Chame GET /credit-operations/{contractId}/portability-eligibility enviando Authorization como token com o grant client_credentials
  Espere um 401 ou 403 - Valide a mensagem de erro

1.3 - Happy Path

  Chame GET /credit-operations/{contractId}/portability-eligibility com o grant authorization_code, para cada contractId até encontrar um com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]

2 - Valide o comportamento nos endpoints POST/GET/PATCH portabilities

2.1 - Valide o x-fapi-interaction-id

  Chame o endpoint POST /portabilities sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint POST /portabilities com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

2.2 - Valide o Grant Type

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    data.proposing.creditor.companyCnpj = CNPJ da FVP
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token com o grant client_credentials
    Espere 401 ou 403 - Valide a mensagem de erro

2.3 - Happy Path

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    data.proposing.creditor.companyCnpj = CNPJ da FVP
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    x-fapi-interaction-id válido
    grant type válido
    Espere 202 - Valide a resposta conforme a especificação e garanta que o x-fapi-interaction-id devolvido seja o mesmo enviado na requisição

2.4 - Valide a Idempotency-Key

  Chame o endpoint POST /portabilities enviando a mesma idempotency key mas um payload diferente da requisição anterior
  Espere 422 - Valide a resposta e espere o código em errors como 'ERRO_IDEMPOTENCIA'

2.5 - Valide o x-fapi-interaction-id

  Chame o endpoint GET /portabilities/{portabilityId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET /portabilities/{portabilityId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

2.6 - Valide o Grant

  Chame o endpoint GET /portabilities/{portabilityId} enviando Authorization como token com o grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando Authorization como token com o grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro

3 - Valide o comportamento no endpoint GET account-data

3.1 - Valide o Grant

  Chame o endpoint GET portabilities/{portabilityId}/account-data enviando Authorization como token com o grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro

3.2 - Valide o x-fapi-interaction-id

  Chame o endpoint GET portabilities/{portabilityId}/account-data sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro e garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET portabilities/{portabilityId}/account-data com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro e garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

4 - Cancele a portabilidade

  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'
  Chame o endpoint DELETE /consents/{consentId}
  Espere 204 - Valide a resposta

### fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal - Open FVP

**Test Plan:** fvp-credit-portability_open_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request is rejected when the proposed contract data is inconsistent with the original contract, such as an inconsistent creditor companyCnpj, an invalid instalment periodicity, a proposed term greater than the original, or a proposed contract amount greater than the original outstanding balance. This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that do not have a warranty.
  Expect 200 - Validate the response
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE'.
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response, ensure interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA, and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

1 - Validate the 'CAMPO_INCONSISTENTE' scenario

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj ≠ different from original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expect error code as 'CAMPO_INCONSISTENTE'

2 - Validate the 'PERIODICIDADE_INVALIDA' scenario

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity ≠ different from original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expect error code as 'PERIODICIDADE_INVALIDA'

3 - Validate the 'PRAZO_ACIMA_LIMITE' scenario

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments > greater than original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expect error code as 'PRAZO_ACIMA_LIMITE'

4 - Validate the 'NAO_INFORMADO' scenario

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount > greater than original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expect error code as 'NAO_INFORMADO'

**Summary (PT):**

Garanta que uma solicitação de portabilidade seja recusada quando os dados do contrato proposto forem inconsistentes com o contrato original, como um companyCnpj da credora inconsistente, uma instalmentPeriodicity inválida, um prazo proposto maior que o original ou um valor de contrato proposto maior que o saldo devedor original. Este teste requer que o usuário tenha pelo menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]
  Chame o GET Loans - /contracts/{contractId}/warranties para cada contractId, salvando os contratos que não têm garantia.
  Espere 200 - Valide a resposta
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status “DISPONIVEL” e isEligible como 'TRUE'.
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta, garanta que interestRates contenha pelo menos uma entrada com taxType=NOMINAL e taxPeriodicity=AA e pelo menos uma entrada com taxType=EFETIVA e taxPeriodicity=AA, e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]

1 - Valide o cenário 'CAMPO_INCONSISTENTE'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj ≠ diferente do companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e espere o código de erro como 'CAMPO_INCONSISTENTE'

2 - Valide o cenário 'PERIODICIDADE_INVALIDA'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity ≠ diferente do instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e espere o código de erro como 'PERIODICIDADE_INVALIDA'

3 - Valide o cenário 'PRAZO_ACIMA_LIMITE'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments > maior que o dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e espere o código de erro como 'PRAZO_ACIMA_LIMITE'

4 - Valide o cenário 'NAO_INFORMADO'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount > maior que o contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e espere o código de erro como 'NAO_INFORMADO'

### fvp-credit-portability_api_received-portability_test-module_v1-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal - Open FVP

**Test Plan:** fvp-credit-portability_open_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request reaches status "RECEIVED".

This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET /resources endpoint
  Expects a 200 or 202 - Validate Response
    If 202 is returned:
      Start polling up to 5 minutes until 200 status is returned
      Expect 200 - Validate Response
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that do not have a warranty.
  Expect 200 - Validate the response
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible as 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response, ensure interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA, and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and data.status equals RECEIVED
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
  Call DELETE /consents/{consentId} endpoint
  Expect 204 - Validate the response

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja o status "RECEIVED".

Este teste requer que o usuário tenha pelo menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET /resources
  Espere um 200 ou 202 - Valide a resposta
    Se um 202 for retornado:
      Comece a consultar por até 5 minutos até que o status 200 seja retornado
      Espere 200 - Valide a resposta
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]
  Chame o GET Loans - /contracts/{contractId}/warranties para cada contractId, salvando os contratos que não têm garantia.
  Espere 200 - Valide a resposta
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status "DISPONIVEL" e isEligible como 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta, garanta que interestRates contenha pelo menos uma entrada com taxType=NOMINAL e taxPeriodicity=AA e pelo menos uma entrada com taxType=EFETIVA e taxPeriodicity=AA, e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e data.status igual a RECEIVED
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'
  Chame o endpoint DELETE /consents/{consentId}
  Espere 204 - Valide a resposta

### fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal - Open FVP

**Test Plan:** fvp-credit-portability_open_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request reaches status "RECEIVED".

This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with a linked warranty and portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET /resources endpoint
  Expects a 200 or 202 - Validate Response
    If 202 is returned:
      Start polling up to 5 minutes until 200 status is returned
      Expect 200 - Validate Response
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that have a warranty.
  Expect 200 - Validate the response and ensure the contract is linked to a warranty
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible as 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response, ensure interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA, and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and data.status equals RECEIVED
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
  Call DELETE /consents/{consentId} endpoint
  Expect 204 - Validate the response

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja o status "RECEIVED".

Este teste requer que o usuário tenha pelo menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com uma garantia vinculada e status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET /resources
  Espere um 200 ou 202 - Valide a resposta
    Se um 202 for retornado:
      Comece a consultar por até 5 minutos até que o status 200 seja retornado
      Espere 200 - Valide a resposta
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]
  Chame o GET Loans - /contracts/{contractId}/warranties para cada contractId, salvando os contratos que têm garantia.
  Espere 200 - Valide a resposta e garanta que o contrato esteja vinculado a uma garantia
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status "DISPONIVEL" e isEligible como 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta, garanta que interestRates contenha pelo menos uma entrada com taxType=NOMINAL e taxPeriodicity=AA e pelo menos uma entrada com taxType=EFETIVA e taxPeriodicity=AA, e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e data.status igual a RECEIVED
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'
  Chame o endpoint DELETE /consents/{consentId}
  Espere 204 - Valide a resposta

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

### fvp-enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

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
  Call the GET /pix/recurring-payments/{recurringPaymentId} Endpoint
  Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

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
  Chame o endpoint GET /pix/recurring-payments/{recurringPaymentId}
  Espere 200 com status RJCT, e rejectionReason como "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_automatic-payments_enrollment-limits_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET /enrollments/{enrollment_id} endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
  Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0
  Expect a 201 response
  Call the POST /sign-options
  Expect a 201 response
  Call the POST /recurring-consents/authorise
  Expect a 204 response
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
  Expect a 201 response - Validate response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate response: status as "ACSC"
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET /recurring-payments/{recurringPaymentId}
  Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
  Expect a 201 response
  Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
  Call the GET /recurring-payments/{recurringPaymentId} endpoint
  Expect a 200 response - Validate status as "SCHD"
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents/{recurringConsentId}
  Call the PATCH /recurring-consents/{recurringConsentId} endpoint to revoke it
  Expect a 200 response
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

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
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET /recurring-payments/{recurringPaymentId}
  Chame o endpoint POST /recurring-payments enviando payment.amount como transactionLimit do enrollment + 1.00 BRL, date como D+2
  Espere uma resposta 201
  Consulte o endpoint GET /recurring-payments/{recurringPaymentId} enquanto o status for "RCVD", "ACCP" ou "ACPD"
  Chame o endpoint GET /recurring-payments/{recurringPaymentId}
  Espere uma resposta 200 - Valide o status como "SCHD"
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /recurring-consents/{recurringConsentId}
  Chame o endpoint PATCH /recurring-consents/{recurringConsentId} para revogá-lo
  Espere uma resposta 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH Enrollments
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized and executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is not sent back
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant, ensuring a token with the nrp-consents, recurring-payments scope was issued
  Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key, and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Expect 204
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with the information defined firstPayment payload
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is ACSC
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
  Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH recurring-consents
  Call the PATCH recurring-consents {recurringConsentId} to revoke it
  Expect 200
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que, após um fluxo de enrollment de dispositivo bem-sucedido, o pagamento de adesão e os pagamentos semanais recorrentes de Pix automático possam ser autorizados e executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extraia o ID do enrollment, e armazene o refresh_token gerado garantindo que ele tenha os scopes nrp-consents, recurring-payments e as permissões como ["RECURRING_PAYMENTS_INITIATE"]
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que o expirationDateTime não seja retornado
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, interval como SEMANAL, um Amount fixo de 0.50 BRL, e enviando as informações de firstPayment com amount como 1 BRL, date como D+0
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token, garantindo que um token com os scopes nrp-consents, recurring-payments foi emitido
  Chame POST recurring-consent authorize com payload válido, assinando o challenge com a chave privada compatível, e não enviando os seguintes riskSignals opcionais isRootedDevice, screenBrightness, elapsedTimeSinceBoot
  Espere 204
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com as informações definidas no payload firstPayment
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD, ACCP ou ACPD
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja ACSC
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET recurring-payments
  Chame o endpoint POST recurring-payments com um pagamento para D+2, e amount como 0.5 BRL
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH recurring-consents
  Chame o PATCH recurring-consents {recurringConsentId} para revogá-lo
  Espere 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH Enrollments
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments - Open FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3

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
  Expect 200 - Validate if status is "RJCT" and rejectionReason FLUXO_NAO_SUPORTADO_PRODUTO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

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
  Espere 200 - Valide se o status é "RJCT" e rejectionReason FLUXO_NAO_SUPORTADO_PRODUTO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_custom-high-transaction-limit_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure a transactionLimit above 500.00 defined by the user during the authorisation is accepted and returned by the holder. This test requires action from the tester: the enrollment has to be authorised with a transaction limit above 500.00.

  GET an SSA from the directory and extract the first entry of software_origin_uris, which is sent as clientDataJSON.origin
  Call the POST enrollments endpoint sending enrollmentName as Vinculo JSR
  Expect a 201 response - Validate the response and check the status is AWAITING_RISK_SIGNALS
  Call the POST risk-signals endpoint sending the appropriate risk signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment, setting a transaction limit above 500.00 - Expect a successful redirect
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AWAITING_ENROLLMENT
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint sending a compatible attestationObject
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AUTHORISED and check transactionLimit is above 500.00, comparing the decimal value and never the literal, failing with the value read and the value expected when it is not
  No payment is attempted in this module
  Call the PATCH enrollments endpoint for enrollment revocation, on every outcome, including a failed run
  Expect a 204 response

**Summary (PT):**

Garanta que um transactionLimit acima de 500.00 definido pelo usuário durante a autorização seja aceito e retornado pelo detentor. Este teste requer ação do testador: o enrollment tem que ser autorizado com um limite de transação acima de 500.00.

  Obtenha uma SSA do diretório e extraia a primeira entrada de software_origin_uris, que é enviada como clientDataJSON.origin
  Chame o endpoint POST enrollments enviando enrollmentName como Vinculo JSR
  Espere uma resposta 201 - Valide a resposta e verifique que o status é AWAITING_RISK_SIGNALS
  Chame o endpoint POST risk-signals enviando os risk signals apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique que o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment, definindo um limite de transação acima de 500.00 - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AWAITING_ENROLLMENT
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration enviando um attestationObject compatível
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AUTHORISED e verifique que transactionLimit está acima de 500.00, comparando o valor decimal e nunca o literal, falhando com o valor lido e o valor esperado quando não for
  Nenhum pagamento é tentado neste módulo
  Chame o endpoint PATCH enrollments para a revogação do enrollment, em qualquer desfecho, inclusive numa execução com falha
  Espere uma resposta 204

### fvp-enrollments_api_embedded-cross-origin-flow_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure the enrollment can be completed successfully in a cross-origin scenario, with clientDataJSON.crossOrigin true and a registered topOrigin.

  GET an SSA from the directory and ensure the field software_origin_uris carries at least two entries. The first is sent as clientDataJSON.origin, as in every other module, and the second is sent as clientDataJSON.topOrigin
  Validate that the two values differ. If the second entry is absent, fail with a message naming the software statement of the FVP as the place to fix
  Call the POST enrollments endpoint sending enrollmentName as Vinculo JSR
  Expect a 201 response - Validate the response and check the status is AWAITING_RISK_SIGNALS
  Call the POST risk-signals endpoint sending the appropriate risk signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment - Expect a successful redirect
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AWAITING_ENROLLMENT
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint sending a compatible attestationObject with clientDataJSON.crossOrigin as true, clientDataJSON.origin as the first software_origin_uris entry and clientDataJSON.topOrigin as the second
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AUTHORISED
  Call the PATCH enrollments endpoint for enrollment revocation, on every outcome, including a failed run
  Expect a 204 response

**Summary (PT):**

Garanta que o enrollment possa ser completado com sucesso em um cenário cross-origin, com clientDataJSON.crossOrigin true e um topOrigin registrado.

  Obtenha uma SSA do diretório e garanta que o campo software_origin_uris carregue pelo menos duas entradas. A primeira é enviada como clientDataJSON.origin, como em todos os outros módulos, e a segunda é enviada como clientDataJSON.topOrigin
  Valide que os dois valores diferem. Se a segunda entrada estiver ausente, falhe com uma mensagem nomeando o software statement da FVP como o lugar a corrigir
  Chame o endpoint POST enrollments enviando enrollmentName como Vinculo JSR
  Espere uma resposta 201 - Valide a resposta e verifique que o status é AWAITING_RISK_SIGNALS
  Chame o endpoint POST risk-signals enviando os risk signals apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique que o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AWAITING_ENROLLMENT
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration enviando um attestationObject compatível com clientDataJSON.crossOrigin como true, clientDataJSON.origin como a primeira entrada de software_origin_uris e clientDataJSON.topOrigin como a segunda
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AUTHORISED
  Chame o endpoint PATCH enrollments para a revogação do enrollment, em qualquer desfecho, inclusive numa execução com falha
  Espere uma resposta 204

### fvp-enrollments_api_embedded-untrusted-top-origin-rejection_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure the enrollment is rejected when the topOrigin sent in the FIDO ceremony is not registered in software_origin_uris.

  GET an SSA from the directory and extract the first entry of software_origin_uris, which is sent as clientDataJSON.origin
  Call the POST enrollments endpoint sending enrollmentName as Vinculo JSR
  Expect a 201 response - Validate the response and check the status is AWAITING_RISK_SIGNALS
  Call the POST risk-signals endpoint sending the appropriate risk signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment - Expect a successful redirect
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AWAITING_ENROLLMENT
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Create the FIDO credentials and the attestationObject with clientDataJSON.crossOrigin as true, clientDataJSON.origin as the first software_origin_uris entry, and clientDataJSON.topOrigin as a fixed origin generated by the suite and guaranteed absent from software_origin_uris
  Call the POST fido-registration endpoint
  Expect a 422 response with the error ORIGEM_FIDO_INVALIDA
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is REJECTED and the rejectionReason is REJEITADO_FALHA_FIDO

**Summary (PT):**

Garanta que o enrollment seja rejeitado quando o topOrigin enviado na cerimônia FIDO não estiver registrado em software_origin_uris.

  Obtenha uma SSA do diretório e extraia a primeira entrada de software_origin_uris, que é enviada como clientDataJSON.origin
  Chame o endpoint POST enrollments enviando enrollmentName como Vinculo JSR
  Espere uma resposta 201 - Valide a resposta e verifique que o status é AWAITING_RISK_SIGNALS
  Chame o endpoint POST risk-signals enviando os risk signals apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique que o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AWAITING_ENROLLMENT
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Crie as credenciais FIDO e o attestationObject com clientDataJSON.crossOrigin como true, clientDataJSON.origin como a primeira entrada de software_origin_uris, e clientDataJSON.topOrigin como uma origin fixa gerada pela suíte e garantidamente ausente de software_origin_uris
  Chame o endpoint POST fido-registration
  Espere uma resposta 422 com o erro ORIGEM_FIDO_INVALIDA
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é REJECTED e o rejectionReason é REJEITADO_FALHA_FIDO

### fvp-enrollments_api_invalid-challenge_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when an invalid challenge is sent:

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array and the software_client_name
  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response, and ensure the value of data.rp.name matches the field software_client_name in the SSA
  Create a key pair fido compliant
  Call the POST fido-registration endpoint, sending the response.clientDataJSON.challenge field as a random string
  Expect 422 - CHALLENGE_INVALIDO - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando um challenge inválido for enviado:

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array e o software_client_name
  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta, e garanta que o valor de data.rp.name corresponde ao campo software_client_name na SSA
  Crie um par de chaves em conformidade com FIDO
  Chame o endpoint POST fido-registration, enviando o campo response.clientDataJSON.challenge como uma string aleatória
  Espere 422 - CHALLENGE_INVALIDO - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_invalid-origin_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when origin can't be verified:

  Call the POST enrollments endpoint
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
  Create a key pair fido compliant
  Call the POST fido-registration endpoint, sending the response.clientDataJSON.origin field as "INVALID_ORIGIN"
  Expect 422 - ORIGEM_FIDO_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando a origin não puder ser verificada:

  Chame o endpoint POST enrollments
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
  Crie um par de chaves em conformidade com FIDO
  Chame o endpoint POST fido-registration, enviando o campo response.clientDataJSON.origin como "INVALID_ORIGIN"
  Espere 422 - ORIGEM_FIDO_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_invalid-public-key_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that enrollment can't be successfully executed when an Invalid Public key is sent:

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint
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
  Call the POST fido-registration endpoint, sending the attestationObject with the credentialPublicKey as "INVALID_PUBLIC_KEY"
  Expect 422 - PUBLIC_KEY_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que o enrollment não possa ser executado com sucesso quando uma chave pública inválida for enviada:

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments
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
  Chame o endpoint POST fido-registration, enviando o attestationObject com o credentialPublicKey como "INVALID_PUBLIC_KEY"
  Espere 422 - PUBLIC_KEY_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_invalid-rpid_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure that enrollment cannot be created if rp_id is invalid:

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
  Call the POST fido-registration-options endpoint with the rp field as "www.fakedomain.com"
  Expect 422 - RP_INVALIDA - Validate Error response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is REJECTED, validate if rejectionReason is REJEITADO_FALHA_FIDO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que o enrollment não possa ser criado se o rp_id for inválido:

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT"
  Chame o endpoint POST fido-registration-options com o campo rp como "www.fakedomain.com"
  Espere 422 - RP_INVALIDA - Valide a resposta de erro
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é REJECTED, valide se rejectionReason é REJEITADO_FALHA_FIDO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_invalid-status-sign-options_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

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
  Expect 201 - Validate response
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

### fvp-enrollments_api_optional-limit-absence_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure transactionLimit is not returned when the user sets no transaction limit during the authorisation. This test requires action from the tester: the enrollment has to be authorised without setting any transaction limit.

  GET an SSA from the directory and extract the first entry of software_origin_uris, which is sent as clientDataJSON.origin
  Call the POST enrollments endpoint sending enrollmentName as Vinculo JSR
  Expect a 201 response - Validate the response and check the status is AWAITING_RISK_SIGNALS
  Call the POST risk-signals endpoint sending the appropriate risk signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirect the user to authorize the enrollment without setting a transaction limit - Expect a successful redirect
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AWAITING_ENROLLMENT
  Call the POST fido-registration-options endpoint
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST fido-registration endpoint sending a compatible attestationObject
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Check the status is AUTHORISED and check that transactionLimit is not present in the response
  Call the PATCH enrollments endpoint for enrollment revocation, on every outcome, including a failed run
  Expect a 204 response

**Summary (PT):**

Garanta que transactionLimit não seja retornado quando o usuário não definir nenhum limite de transação durante a autorização. Este teste requer ação do testador: o enrollment tem que ser autorizado sem definir nenhum limite de transação.

  Obtenha uma SSA do diretório e extraia a primeira entrada de software_origin_uris, que é enviada como clientDataJSON.origin
  Chame o endpoint POST enrollments enviando enrollmentName como Vinculo JSR
  Espere uma resposta 201 - Valide a resposta e verifique que o status é AWAITING_RISK_SIGNALS
  Chame o endpoint POST risk-signals enviando os risk signals apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique que o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Redirecione o usuário para autorizar o enrollment sem definir um limite de transação - Espere um redirecionamento bem-sucedido
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AWAITING_ENROLLMENT
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST fido-registration enviando um attestationObject compatível
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique que o status é AUTHORISED e verifique que transactionLimit não está presente na resposta
  Chame o endpoint PATCH enrollments para a revogação do enrollment, em qualquer desfecho, inclusive numa execução com falha
  Espere uma resposta 204

### fvp-enrollments_api_payments-core_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure payment reaches an accepted state when a payment without redirect is executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expects a 200 response - Validate the response and check if the status is "AUTHORISED", and that dailyLimit and transactionLimit are 1 BRL
  Call POST consent with valid payload, and amount of 0.5 BRL
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expects 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key and sending the userHandle field as an empty string
  Expects 204
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID, and amount of 0.5 BRL
  Expects 201 - Validate Response
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expects Accepted state (ACSC) - Validate Response
  Call the PATCH Enrollments {EnrollmentID}
  Expects 204

**Summary (PT):**

Garanta que o pagamento atinja um estado aceito quando um pagamento sem redirecionamento for executado.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que dailyLimit e transactionLimit sejam 1 BRL
  Chame o POST consent com payload válido e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível e enviando o campo userHandle como uma string vazia
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments, usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW e consentId com o ConsentID correspondente, e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Accepted (ACSC) - Valide a resposta
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_payments-keys-swap_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure a consent is not authorized if the message is signed with a different private key

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expects a 200 response - Validate the response and check if the status is "AUTHORISED", and that dailyLimit and transactionLimit are 1 BRL
  Call POST consent with valid payload, and amount of 0.5 BRL
  Expects 201 - Validate response
  Call POST consent authorise with valid payload, signing the challenge with a private key not related to the public key registered during the enrollment process
  Expects 422 RISCO - Validate error response
  Call GET Consent
  Expects 200 - Validate if status is REJECTED, and rejectionReason is NAO_INFORMADO
  Call the PATCH Enrollments {EnrollmentID}
  Expects 204

**Summary (PT):**

Garanta que um consentimento não seja autorizado se a mensagem for assinada com uma chave privada diferente

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que dailyLimit e transactionLimit sejam 1 BRL
  Chame o POST consent com payload válido e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Chame POST consent authorise com payload válido, assinando o challenge com uma chave privada não relacionada à chave pública registrada durante o processo de enrollment
  Espere 422 RISCO - Valide a resposta de erro
  Chame GET Consent
  Espere 200 - Valide se o status é REJECTED e rejectionReason é NAO_INFORMADO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_payments-pre-enrollment_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure payment without redirect cannot be executed if Enrollment status is "AWAITING_ENROLLMENT".

  Call the POST enrollments endpoint
  Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirect the user to authorize the enrollment
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT", and that dailyLimit and transactionLimit are 1 BRL
  Call POST consent with valid payload, and amount of 0.5 BRL
  Expects 201 - Validate response
  Call the POST /fido-sign-options endpoint with the consentId created previously
  Expect a 422 response - STATUS_VINCULO_INVALIDO and validate the error response
  Wait 5 minutes
  Call GET Consent
  Expect a 200 response - Validate if the status is REJECTED and if rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO
  Call the PATCH Enrollments {EnrollmentID}
  Expect 204

**Summary (PT):**

Garanta que o pagamento sem redirecionamento não possa ser executado se o status do enrollment for "AWAITING_ENROLLMENT".

  Chame o endpoint POST enrollments
  Espere uma resposta 201 - Valide a resposta e verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ACCOUNT_HOLDER_VALIDATION"
  Redirecione o usuário para autorizar o enrollment
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AWAITING_ENROLLMENT", e que dailyLimit e transactionLimit são 1 BRL
  Chame o POST consent com payload válido e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Chame o endpoint POST /fido-sign-options com o consentId criado anteriormente
  Espere uma resposta 422 - STATUS_VINCULO_INVALIDO e valide a resposta de erro
  Aguarde 5 minutos
  Chame GET Consent
  Espere uma resposta 200 - Valide se o status é REJECTED e se rejectionReason é TEMPO_EXPIRADO_AUTORIZACAO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_payments-unmatching-fields_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):**

Ensure Error when fields for the Fido Flow are not sent to the POST PIX Payments Endpoints

  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expects a 200 response - Validate the response and check if the status is "AUTHORISED", and that dailyLimit and transactionLimit are 1 BRL
  1. 1. Ensure payment is failed when an unmatching authorisationFlow field is sent
  Call POST consent with valid payload, and amount of 0.5 BRL
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expects 201 - Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and consentId with the corresponding ConsentID, and amount of 0.5 BRL
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
  If response is 201:
  Call the GET Payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
  2. 2. Ensure payment is failed when a consentID is not sent to the POST Pix Payments Endpoint
  Call POST consent with valid payload, and amount of 0.5 BRL
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expects 201 - Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key
  Expects 204 - Validate response
  Call GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the consentId field, and amount of 0.5 BRL
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
  If response is 201:
  Call the GET Payments Endpoint
  Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
  Call the PATCH Enrollments {EnrollmentID}
  Expects 204

**Summary (PT):**

Garanta o erro quando os campos para o Fido Flow não forem enviados nos endpoints POST PIX Payments

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que dailyLimit e transactionLimit sejam 1 BRL
  1. 1. Garanta que o pagamento falhe quando um campo authorisationFlow incompatível for enviado
  Chame o POST consent com payload válido e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade
  Espere 204 - Valide a resposta
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST Payments, usando o access token com os nrp-consents, authorisationFlow como HYBRID_FLOW e consentId com o ConsentID correspondente, e amount de 0.5 BRL
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
  Se a resposta for 201:
  Chame o endpoint GET Payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO
  2. 2. Garanta que o pagamento falhe quando um consentID não for enviado no endpoint POST Pix Payments
  Chame o POST consent com payload válido e amount de 0.5 BRL
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o POST consent authorize com payload válido, assinando o challenge com a chave privada em conformidade
  Espere 204 - Valide a resposta
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST Payments, usando o access token com os nrp-consents, authorisationFlow como FIDO_FLOW e sem enviar o campo consentId, e amount de 0.5 BRL
  Espere 201 ou 422 DETALHE_PAGAMENTO_INVALIDO - Valide a resposta de erro
  Se a resposta for 201:
  Chame o endpoint GET Payments
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### fvp-enrollments_api_pre-flight_open_test-module_v2-3

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Enrollments API - v2.3.0 - Payments - Open FVP

**Test Plan:** fvp-no_redirect_payments_open_test-plan-v2-3

**Summary (EN):** Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200 Call the Directory participants endpoint for either Sandbox or Production, depending on the platform used Make sure the provided Well-Known is registered within the Directory Make sure that the server has registered an ApiFamilyType of value enrollments. Return the ApiEndpoint that ends with enrollments/v2/enrollments Make sure that the server has registered an ApiFamilyType of value payments-consents with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/consents Make sure that the server has registered an ApiFamilyType of value payments-pix with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/pix/payments

**Summary (PT):** Chame o Token endpoint do servidor testado com o grant client_credentials - Garanta que o servidor retorne um 200 Chame o endpoint diretório participants para Sandbox ou Production, dependendo da plataforma usada Garanta que o Well-Known fornecido esteja registrado no diretório Certifique-se de que o servidor registrou um ApiFamilyType com valor enrollments. Retorne o ApiEndpoint que termina com enrollments/v2/enrollments Certifique-se de que o servidor registrou um ApiFamilyType com valor payments-consents com ApiVersion de valor "5.0.0". Retorne o ApiEndpoint que termina com payments/v5/consents Garanta que o servidor tenha registrado um ApiFamilyType de valor payments-pix com ApiVersion de valor "5.0.0". Retorne o ApiEndpoint que termina com payments/v5/pix/payments

### fvp-optimised-journey_sweeping_invalid-par_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when the PAR endpoint is called without the scope for the linked recurringConsentId.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
  Expect 201 — retrieve consentId
  Call POST /recurring-consents sending journey.isLinked as True
  Expect 201 — retrieve recurringConsentId
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including only consentId omitting recurringConsentId
  Expect 201 — retrieve request_uri
  Redirect the user using request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO"

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o endpoint PAR for chamado sem o scope para o recurringConsentId vinculado.

  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true
  Espere 201 - recupere o consentId
  Chame POST /recurring-consents enviando journey.isLinked como True
  Espere 201 - recupere o recurringConsentId
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo apenas o consentId, omitindo o recurringConsentId
  Espere 201 - recupere o request_uri
  Redirecione o usuário usando o request_uri
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO"

### fvp-optimised-journey_sweeping_invalid-request_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when the journey object is not sent.

  Call POST /consents with permissions
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true — Expect 201 (retrieve consentId).
  Call POST /recurring-consents without the journey object
  Expect 201 — retrieve recurringConsentId (server accepts the request at this stage).
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure: Server rejects because the recurring-consent is not linked to the data consent (no linkId), so an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o objeto journey não for enviado.

  Chame POST /consents com as permissões
  ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true - Espere 201 (recupere o consentId).
  Chame POST /recurring-consents sem o objeto journey
  Espere 201 - recupere o recurringConsentId (o servidor aceita a requisição nesta etapa).
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha: o servidor rejeita porque o recurring-consent não está vinculado ao data consent (sem linkId), então um authorization code não é criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON".
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO".

### fvp-optimised-journey_sweeping_payments-balances_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully with automatic payments API sweeping payment, and that account balance can be checked afterwards.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Creates a Consent with the following set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True and journey.linkId containing data-consent Id (URN)
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expect a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it.
  Call GET /accounts/{accountId}/balances specifying the accountId
  Expect a 200 response — Retrieve original availableAmount.amount
  Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
  Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
  Expect 201
  Poll the GET recurring-payments endpoint until ACSC, renewing the client_credentials token every 5 attempts
  Call the POST Token endpoint with the refresh_token grant
  POLL the GET /accounts/{accountId}/balances for up to 5 minutes until availableAmount has decreased by 1.00 BRL
  Expect a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL
  Call GET /accounts/{accountId}/overdraft-limits specifying the accountId
  Expect a 200 response
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents
  Call PATCH /recurring-consents/{recurringConsentId}
  Expect 200 — Validate status equals revoked

**Summary (PT):**

Garanta que uma jornada otimizada possa ser executada com sucesso com a API de automatic payments do tipo sweeping, e que o saldo da conta possa ser verificado posteriormente.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Crie um Consentimento com o seguinte conjunto do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked como True e journey.linkId contendo o Id do data-consent (URN)
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere um 200 ou 202 - Valide a resposta
  Se um 200 for retornado, garanta que haja apenas um resource
  Se um 202 for retornado:
  Inicie a consulta por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o.
  Chame o GET /accounts/{accountId}/balances especificando o accountId
  Espere uma resposta 200 - Recupere o availableAmount.amount original
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no GET recurring-payments
  Chame o endpoint POST recurring-payments com o amount definido como 1.00 BRL enviando as informações do recebedor conforme fornecidas na configuração do plano de teste.
  Espere 201
  Consulte o endpoint GET recurring-payments até ACSC, renovando o token client_credentials a cada 5 tentativas
  Chame o endpoint POST Token com o grant refresh_token
  Consulte o GET /accounts/{accountId}/balances por até 5 minutos até que o availableAmount tenha diminuído em 1.00 BRL
  Espere uma resposta 200 - Valide que o novo availableAmount.amount = availableAmount.amount original - 1.00 BRL
  Chame o GET /accounts/{accountId}/overdraft-limits especificando o accountId
  Espere uma resposta 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /recurring-consents
  Chame PATCH /recurring-consents/{recurringConsentId}
  Espere 200 - Valide que o status é igual a revoked

### fvp-optimised-journey_sweeping_revoked-consent_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised recurring-consent remains authorised after the data consent is manually revoked, and that data access (balances) is blocked thereafter, while the journey remains populated. After revocation, validate that a payment can still be successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expects a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it
  Call the POST Token endpoint with the client_credentials grant to renew the consents and recurring-payments tokens
  Call DELETE /consents/{consentId}
  Expect 204
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = AUTHORISED and journey is present.
  Call GET /balances
  Expect 401 or 403
  Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
  Expect 201
  Poll the GET recurring-payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
  Expect Accepted state (ACSC) — Validate Response

**Summary (PT):**

Valide que um recurring-consent totalmente autorizado permanece autorizado após o consentimento de dados ser revogado manualmente, e que o acesso aos dados (balances) é bloqueado a partir de então, enquanto a journey permanece preenchida. Após a revogação, valide que um pagamento ainda pode ser executado com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked como True
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o
  Chame o endpoint POST Token com o grant client_credentials para renovar os tokens de consents e de recurring-payments
  Chame DELETE /consents/{consentId}
  Espere 204
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = AUTHORISED e que journey esteja presente.
  Chame GET /balances
  Espere 401 ou 403
  Chame o endpoint POST recurring-payments com o amount definido como 1.00 BRL enviando as informações do recebedor conforme fornecidas na configuração do plano de teste.
  Espere 201
  Consulte o endpoint GET recurring-payments com o PaymentID criado enquanto o status do pagamento for RCVD, ACCP ou ACPD
  Espere o estado Aceito (ACSC) - Valide a resposta

### fvp-optimised-journey_sweeping_revoked-recurring-consent_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP

**Test Plan:** fvp-optimised-journey_automatic-payments_test-plan_v1

**Summary (EN):**

Validate that revoking the payments consent updates both resources correctly while the journey remains populated.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is AUTHORISED
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
  Call GET /recurring-consents/{recurringConsentId}.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
  Call PATCH /recurring-consents/{recurringConsentId}
  Expect 200
  Call GET /recurring-consents/{recurringConsentId}
  Expect 200 — ensure status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey is present.
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey is present.

**Summary (PT):**

Valide que a revogação do consentimento de payments atualize ambos os recursos corretamente enquanto a journey permanece preenchida.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de sweeping accounts enviando journey.isLinked
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é AUTHORISED
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o recurring-consents Id (URN)
  Chame GET /recurring-consents/{recurringConsentId}.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN), recupere debtorAccount.number
  Chame PATCH /recurring-consents/{recurringConsentId}
  Espere 200
  Chame GET /recurring-consents/{recurringConsentId}
  Espere 200 - garanta que status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey presente.

### fvp-optimised-journey_automatic-pix_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Core - Open FVP

**Test Plan:** fvp-optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with automatic pix payments API.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST recurring-consents endpoint with automatic pix fields sending journey.isLinked as True
  Expect 201
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and recurringConsentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Call the GET recurring-consents endpoint
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'DETENTORA' and reason is set to "FLUXO_NAO_SUPORTADO_PRODUTO".
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".

**Summary (PT):**

Garanta que uma jornada otimizada não possa ser executada com a API de pix automático.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST recurring-consents com os campos de pix automático enviando journey.isLinked como True
  Espere 201
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e recurringConsentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'DETENTORA' e reason definido como "FLUXO_NAO_SUPORTADO_PRODUTO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'ASPSP' e o motivo definido como "INTERNAL_SECURITY_REASON".

### fvp-optimised-journey_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Core - Open FVP

**Test Plan:** fvp-optimised-journey_test-plan_v1

**Summary (EN):**

Ensure an optimised journey cannot be executed with payments API.

  Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
  Expect 201 — Validate the response and retrieve consentId.
  Call the POST payments consents endpoint
  Expect 201
  Call the GET payments consents endpoint
  Expect 200 — Ensure status as AWAITING_AUTHORISATION
  Call PAR endpoint including consentId and the payments consent ID
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Set the conformance Suite to sleep for 5 minutes
  Call the GET payments consents endpoint
  Expect 200 — Ensure status is REJECTED with reason set to "TEMPO_EXPIRADO_AUTORIZACAO".
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".

**Summary (PT):**

Garanta que uma jornada otimizada não possa ser executada com a API de payments.

  Crie um consentimento com o conjunto completo do grupo de permissões de accounts ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina journey.isLinked como true.
  Espere 201 - Valide a resposta e recupere o consentId.
  Chame o endpoint POST payments consents
  Espere 201
  Chame o endpoint GET payments consents
  Espere 200 - Garanta o status como AWAITING_AUTHORISATION
  Chame o endpoint PAR incluindo consentId e o ID do payments consent
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Configure a Conformance Suite para aguardar por 5 minutos
  Chame o endpoint GET payments consents
  Espere 200 - Garanta que o status é REJECTED com reason definido como "TEMPO_EXPIRADO_AUTORIZACAO".
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é REJECTED com rejectedBy como 'ASPSP' e o motivo definido como "INTERNAL_SECURITY_REASON".

### fvp-optimised-journey_enrollments_revoked-consent_payments_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised data consent can be manually revoked by the customer and that post-revocation effects are correctly enforced across consents, enrollments, and account data access. After revocation, validate that a payment can still be successfully executed via the enrollment.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint — Expect 200, status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId — Expect 201
  Redirect the user to authorize the Consent
  Call GET /enrollments/{enrollmentId} — Expect 200, status is AWAITING_ENROLLMENT, journey present
  Call the POST fido-registration-options endpoint — Expect 201
  Call the POST fido-registration endpoint — Expect 204
  Call the GET enrollments endpoint — Expect 200, status is "AUTHORISED"
  Call the GET /consents endpoint — Expect 200, status is AUTHORISED, journey present
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expects a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call the POST Token endpoint with the client_credentials grant to renew the consents and payments tokens
  Call GET /accounts — Ensure there is only one accountId and retrieve it
  Call DELETE /consents/{consentId} — Expect 204
  Call GET /consents — Expect 200, status = REJECTED, journey remains populated
  Call GET /enrollments/{enrollmentId} — Expect 200, status = AUTHORISED, journey present
  Call GET /balances — Expect 401 or 403
  Call POST consent with valid payload — Expect 201
  Call the POST sign-options endpoint — Expect 201
  Call the POST Token endpoint with the refresh_token grant
  Call POST consent authorize with FIDO signing, x-bcb-nfc as false — Expect 204
  Call GET Consent — Expect 200, status is "AUTHORISED"
  Call the POST pix/payments Endpoint with FIDO_FLOW — Expect 201
  Poll the GET Payments endpoint until ACSC

**Summary (PT):**

Valide que um consentimento de dados totalmente autorizado pode ser revogado manualmente pelo cliente e que os efeitos pós-revogação são corretamente aplicados em consents, enrollments e acesso aos dados da conta. Após a revogação, valide que um pagamento ainda pode ser executado com sucesso via enrollment.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments - Espere 200, status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId - Espere 201
  Redirecione o usuário para autorizar o consentimento
  Chame GET /enrollments/{enrollmentId} - Espere 200, status é AWAITING_ENROLLMENT, journey presente
  Chame o endpoint POST fido-registration-options - Espere 201
  Chame o endpoint POST fido-registration - Espere 204
  Chame o endpoint GET enrollments - Espere 200, status é "AUTHORISED"
  Chame o endpoint GET /consents - Espere 200, status é AUTHORISED, journey presente
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere uma resposta 200 ou 202 - Valide a resposta
  Se 200 for retornado, garanta que haja apenas um resource
  Se 202 for retornado:
  Inicie o polling por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame o endpoint POST Token com o grant client_credentials para renovar os tokens de consents e de payments
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o
  Chame DELETE /consents/{consentId} - Espere 204
  Chame GET /consents - Espere 200, status = REJECTED, journey permanece preenchida
  Chame GET /enrollments/{enrollmentId} - Espere 200, status = AUTHORISED, journey presente
  Chame GET /balances - Espere 401 ou 403
  Chame POST consent com payload válido - Espere 201
  Chame o endpoint POST sign-options - Espere 201
  Chame o endpoint POST Token com o grant refresh_token
  Chame POST consent authorize com assinatura FIDO, x-bcb-nfc como false - Espere 204
  Chame GET Consent - Espere 200, status é "AUTHORISED"
  Chame o endpoint POST pix/payments com FIDO_FLOW - Espere 201
  Consulte o endpoint GET Payments até ACSC

### fvp-optimised-journey_enrollments_revoked-enrollment_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Validate that a fully authorised payments enrollment can be manually revoked by the user/TPP and that post-revocation effects are correctly reflected on both the enrollment and the linked data consent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", “RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
  Call the POST fido-registration-options endpoint
  Expect a 201 response — Extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is "AUTHORISED"
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
  Call PATCH /enrollments/{enrollmentId}
  Expect 204
  Call GET /enrollments/{enrollmentId}
  Expect 200 — ensure status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" and journey is present.
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.

**Summary (PT):**

Valide que um enrollment de payments totalmente autorizado possa ser revogado manualmente pelo usuário/TPP e que os efeitos pós-revogação sejam refletidos corretamente tanto no enrollment quanto no consentimento de dados vinculado.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que o status é AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration, enviando o attestationObject compatível, com a origin extraída na SSA no clientDataJSON.origin
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status é AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame PATCH /enrollments/{enrollmentId}
  Espere 204
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = REVOKED, revocationReason = REVOGADO_MANUALMENTE, cancelledFrom = "INICIADORA" e journey presente.
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" e que journey esteja presente.

### fvp-optimised-journey_enrollments-balances_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure an optimised journey can be executed successfully via the no-redirect journey API, with a full payment cycle and balance validation.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set isLinked to true.
  Expect 201 response — Retrieve consentId.
  GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True and linkId containing data-consent Id (URN)
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect a Successful authorization with an authorization code created
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
  Call the POST fido-registration-options endpoint
  Expect a 201 response — Extract the challenge
  Create the FIDO Credentials and create the attestationObject
  Call the POST fido-registration endpoint
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is "AUTHORISED"
  Call the GET /consents endpoint.
  Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
  Call the POST Token endpoint with the refresh_token grant
  Call the GET /resources endpoint using the refresh_token
  Expect a 200 or 202 - Validate Response
  If 200 is returned, ensure there is only one resource
  If 202 is returned:
  Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
  Renew the refresh_token
  Call GET /accounts — Ensure there is only one accountId and retrieve it.
  Call GET /accounts/{accountId}/balances — Retrieve original availableAmount.amount
  Call POST consent with valid payload
  Expect 201 — Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 — Validate response and extract challenge
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key, sending x-bcb-nfc as false
  Expect 204
  Call GET Consent — Expect 200, status is "AUTHORISED"
  Call the POST pix/payments Endpoint with authorisationFlow as FIDO_FLOW
  Expect 201 — Validate Response
  Poll the GET Payments endpoint until ACSC
  POLL the GET /accounts/{accountId}/balances for up to 10 minutes until availableAmount has decreased by 1.00 BRL
  Call GET /accounts/{accountId}/overdraft-limits — Expect 200
  Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /enrollments
  Call PATCH /enrollments/{enrollmentId} — Expect 204

**Summary (PT):**

Garanta que uma jornada otimizada possa ser executada com sucesso por meio da API de jornada sem redirecionamento, com um ciclo de pagamento completo e validação de saldo.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Crie um Consentimento com o conjunto completo do grupo de permissões de contas ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), e defina isLinked como true.
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e enviando journey.isLinked como True e linkId contendo o Id do data-consent (URN)
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere uma autorização bem-sucedida com um authorization code criado
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que o status seja AWAITING_ENROLLMENT, que journey.isLinked esteja definido como True e que journey.linkId contenha o data-consent Id (URN)
  Chame o endpoint POST fido-registration-options
  Espere uma resposta 201 - Extraia o challenge
  Crie as FIDO Credentials e crie o attestationObject
  Chame o endpoint POST fido-registration
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é "AUTHORISED"
  Chame o endpoint GET /consents.
  Espere 200 - Garanta que o status seja AUTHORISED, que journey.isLinked esteja definido como True e que journey.linkId contenha o enrollment Id (URN)
  Chame o endpoint POST Token com o grant refresh_token
  Chame o endpoint GET /resources usando o refresh_token
  Espere um 200 ou 202 - Valide a resposta
  Se um 200 for retornado, garanta que haja apenas um resource
  Se um 202 for retornado:
  Inicie a consulta por até 5 minutos até que o status 200 seja retornado - Garanta que haja apenas um resource
  Renove o refresh_token
  Chame GET /accounts - Garanta que haja apenas um accountId e recupere-o.
  Chame o GET /accounts/{accountId}/balances - Recupere o availableAmount.amount original
  Chame o POST consent com payload válido
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível, enviando x-bcb-nfc como false
  Espere 204
  Chame GET Consent - Espere 200, status é "AUTHORISED"
  Chame o endpoint POST pix/payments com authorisationFlow como FIDO_FLOW
  Espere 201 - Valide a resposta
  Consulte o endpoint GET Payments até ACSC
  Consulte o GET /accounts/{accountId}/balances por até 10 minutos até que o availableAmount tenha diminuído em 1.00 BRL
  Chame o GET /accounts/{accountId}/overdraft-limits - Espere 200
  Chame o endpoint POST Token com o grant client_credentials para renovar o token usado no PATCH /enrollments
  Chame PATCH /enrollments/{enrollmentId} - Espere 204

### fvp-optimised-journey_enrollments-invalid_par_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked enrollmentId.

  Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
  Expect 201 — retrieve consentId
  Call POST /enrollments sending journey.isLinked as True
  Expect 201 — retrieve enrollmentId; status = AWAITING_RISK_SIGNALS
  Call POST /risk-signals with appropriate payload
  Expect 204 (no content)
  Call GET /enrollments/{enrollmentId}
  Expect 200 — status = AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including only consentId (omit enrollmentId)
  Expect 201 — retrieve request_uri
  Redirect the user using request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Call GET /enrollments/{enrollmentId}
  Expect 200 — ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o endpoint PAR for chamado sem o scope para o enrollmentId vinculado.

  Chame POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") enviando journey.isLinked = true
  Espere 201 - recupere o consentId
  Chame POST /enrollments enviando journey.isLinked como True
  Espere 201 - recupere o enrollmentId; status = AWAITING_RISK_SIGNALS
  Chame POST /risk-signals com o payload apropriado
  Espere 204 (no content)
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - status = AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo apenas o consentId (omita o enrollmentId)
  Espere 201 - recupere o request_uri
  Redirecione o usuário usando o request_uri
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
  Chame GET /enrollments/{enrollmentId}
  Espere 200 - garanta que status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"

### fvp-optimised-journey_enrollments-invalid-request_test-module-v1

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP

**Test Plan:** fvp-optimised-journey_no-redirect-payments_test-plan_v1

**Summary (EN):**

Ensure Optimised Journey fails when journey object is not sent.

  Call the POST /consents with ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") Permissions, sending journey.isLinked = true
  Expect 201 response — Retrieve consentId.
  GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
  Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and not sending journey
  Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
  Call the POST Risk Signals endpoint sending the appropriate signals
  Expect a 204 response
  Call the GET enrollments endpoint
  Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
  Call PAR endpoint including consentId and enrollmentId
  Expect 201 — Retrieve request_uri
  Redirect the user to authorize the Consent using the provided request_uri
  Expect failure and an authorization code is not created
  Call GET /consents
  Expect 200 — ensure status = REJECTED, rejectedBy=ASPSP, reason="INTERNAL_SECURITY_REASON".
  Call GET /enrollments/{enrollmentId}.
  Expect 200 — Ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom="DETENTORA".

**Summary (PT):**

Garanta que a Jornada Otimizada falhe quando o objeto journey não for enviado.

  Chame o POST /consents com as permissões ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"), enviando journey.isLinked = true
  Espere uma resposta 201 - Recupere o consentId.
  Faça um GET de uma SSA no diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Chame o endpoint POST enrollments enviando o enrollmentName como "Vinculo JSR" e não enviando journey
  Espere uma resposta 201 - Verifique se o status é "AWAITING_RISK_SIGNALS"
  Chame o endpoint POST Risk Signals enviando os sinais apropriados
  Espere uma resposta 204
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Verifique se o status é AWAITING_ACCOUNT_HOLDER_VALIDATION
  Chame o endpoint PAR incluindo consentId e enrollmentId
  Espere 201 - Recupere request_uri
  Redirecione o usuário para autorizar o consentimento usando o request_uri fornecido
  Espere falha e que um authorization code não seja criado
  Chame GET /consents
  Espere 200 - garanta que status = REJECTED, rejectedBy=ASPSP, reason="INTERNAL_SECURITY_REASON".
  Chame GET /enrollments/{enrollmentId}.
  Espere 200 - Garanta que status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom="DETENTORA".

### payments_api_fake-email-proxy_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure error when invalid email is sent as proxy

  Calls POST Consents Endpoint with invalid email as proxy, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Calls GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments with invalid email as proxy
  Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO or PAGAMENTO_RECUSADO_DETENTORA
  If 201 is returned:
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP or ACPD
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
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP ou ACPD
  Espere 200 com status RJCT e rejectionReason como DETALHE_PAGAMENTO_INVALIDO ou PAGAMENTO_RECUSADO_DETENTORA

### fvp-payments_api_recurring-payments-custom-core_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH {consentId}
  Expects 202
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados possa ser realizado e que o pagamento seja agendado com sucesso

  Chame o endpoint POST Consents com o campo schedule.custom.dates definido como D+1, D+7, D+32, D+129 e D+500
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o PATCH {consentId}
  Espere 202
  Apague o client criado

### fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

  Call the POST Consents endpoints with the schedule.custom.dates field set as D+1 and D+2
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 2 Payments, using the appropriate endToEndId for each of them
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 2 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes personalizados possa ser realizado e que o pagamento seja agendado com sucesso

  Chame os endpoints POST Consents com o campo schedule.custom.dates definido como D+1 e D+2
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 2 Pagamentos, usando o endToEndId apropriado para cada um deles
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 2 Pagamentos
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Apague o client criado

### fvp-payments_api_recurring-payments-monthly-core_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that consent for monthly recurring payments can be carried out and that the payment is successfully scheduled even when its due date is the 31st, and the dates are adjusted accordingly

  Call the POST Consents endpoints with the schedule.monthly.dayOfMonth field set as 31, schedule.monthly.startDate field set as D+1, and schedule.monthly.quantity as 5
  Expects 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them, ensuring the day for the first payment is the next day 31 and not the startDate. Additionally, when dealing with months that do not have a 31st, send the date as the next day, which is the 1st of the next month.
  Expects 201 - Validate Response
  Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 5 Payments
  Expects Payment Scheduled in all of them (SCHD) - Validate Response
  Call the PATCH {consentId}
  Expects 202
  Delete the created client

**Summary (PT):**

Garanta que o consentimento para pagamentos recorrentes mensais possa ser realizado e que o pagamento seja agendado com sucesso mesmo quando sua data de vencimento é o dia 31, e que as datas sejam ajustadas adequadamente

  Chame os endpoints POST Consents com o campo schedule.monthly.dayOfMonth definido como 31, o campo schedule.monthly.startDate definido como D+1, e schedule.monthly.quantity como 5
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments com os 5 Payments, usando o endToEndId apropriado para cada um deles, garantindo que o dia do primeiro pagamento seja o próximo dia 31 e não a startDate. Além disso, ao lidar com meses que não têm dia 31, envie a date como o próximo dia, que é o dia 1º do mês seguinte.
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 5 Payments
  Espere todos eles como Payment Scheduled (SCHD) - Valide a resposta
  Chame o PATCH {consentId}
  Espere 202
  Apague o client criado

### fvp-payments_api_recurring-payments-patch_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure that the PATCH endpoints can successfully cancel payments, depending on the type of cancellation being executed

  Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
  Expect 201 - Validate response
  Redirects the user to authorize the created consent
  Call GET Consent
  Expect 200 - Validate if status is “AUTHORISED” and validate response
  Call the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
  Expect 201 - Validate Response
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
  Delete the created client

**Summary (PT):**

Garanta que os endpoints PATCH possam cancelar pagamentos com sucesso, dependendo do tipo de cancelamento sendo executado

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
  Apague o client criado

### payments_api_no-debtor-account_open_test-module_v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Ensure the user is asked to select a debtor account when not provided in the request.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Calls POST Consents Endpoint with no debtor account information, using DICT as the localInstrument
  Expects 201 - Validate Response
  Redirects the user to authorize the created consent
  Calls GET Consent
  Expects 200 - Validate if status is "AUTHORISED"
  Calls the POST Payments
  Expects 201 - Validate message
  Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, PDNG, ACCP or ACPD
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
  Consulte o endpoint Get Payments com o PaymentID criado enquanto o status do pagamento for RCVD, PDNG, ACCP ou ACPD
  Espere o estado definitivo (ACSC) - Valide a resposta

Uma captura de tela deve ser enviada mostrando que é exibida ao usuário uma opção para selecionar uma conta.

### fvp-preflight-cert-check-payments-test-v5

**Tool:** Open Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP

**Plan Display Name:** Payments API - v5.0.0 - Open FVP

**Test Plan:** fvp-payments-e2e_open_test-plan-v5

**Summary (EN):**

Make sure the brazilCpf has been provided
  Make sure a client_id has been generated on the DCR
  Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200
  Call the Directory participants endpoint for either Sandbox or Production, depending on the used platform
  Make sure The Provided Well-Known is registered within the Directory
  Make sure that the server has registered an ApiFamilyType of value payments-consents with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/consents
  Make sure that the server has registered an ApiFamilyType of value payments-pix with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/pix/payments

**Summary (PT):**

Garanta que o brazilCpf tenha sido fornecido
  Garanta que um client_id tenha sido gerado no DCR
  Chame o Token endpoint do servidor testado com o grant client_credentials - Garanta que o servidor retorne um 200
  Chame o endpoint diretório participants para Sandbox ou Production, dependendo da plataforma usada
  Garanta que o Well-Known fornecido esteja registrado no diretório
  Garanta que o servidor tenha registrado um ApiFamilyType de valor payments-consents com ApiVersion de valor “5.0.0". Retorne o ApiEndpoint que termina com payments/v5/consents
  Garanta que o servidor tenha registrado um ApiFamilyType de valor payments-pix com ApiVersion de valor “5.0.0". Retorne o ApiEndpoint que termina com payments/v5/pix/payments

### automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary for the verification test.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment esteja agendado e armazene as informações necessárias para o teste de verificação.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como FALSE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 para este Auth Server ID, para D+3 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is ACSC, and the payment date is set to before today

**Summary (PT):**

Garanta que o recurring-payment agendado tenha sido executado, verificando que seu status é ACSC. Nenhum retry é realizado neste teste.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", isRetryAccepted seja FALSE, nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja ACSC, e a data do pagamento esteja definida para antes de hoje

### automatic-payments_api_automatic-pix-scheduling-retry_1-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary to run a retry test.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as TRUE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1 for this Auth Server ID, for D+2 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment seja agendado e armazene as informações necessárias para executar um teste de retry.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como TRUE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1 para este Auth Server ID, para D+2 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
  Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
  Expect a 200 response - Validate the response and extract its fields.
  Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
  Schedule the automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que o pagamento agendado original tenha falhado e que uma nova tentativa de pagamento tenha sido agendada. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja RJCT, e a data do pagamento esteja definida para hoje. Se não houver exatamente um pagamento com status RJCT, interrompa o teste.
  Chame o endpoint GET recurring-payments {recurringPaymentId} para buscar os dados do pagamento original.
  Espere uma resposta 200 - Valide a resposta e extraia seus campos.
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh token armazenado
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste.
  Agende o automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 para o mesmo Authorization Server ID, para ser executado em D+1 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

This test ensures the new payment retry has been executed successfully. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, one of them with status RJCT, the other containing originalRecurringPaymentId equal to the first RJCT RecurringPaymentId, and its status is no longer SCHD, and the payment date is set to before today or today.
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test

**Summary (PT):**

Este teste garante que a nova tentativa de pagamento foi executada com sucesso. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, um deles com status RJCT e o outro contendo originalRecurringPaymentId igual ao RecurringPaymentId do primeiro RJCT, e que o seu status não esteja mais como SCHD, e que a data de pagamento esteja definida para antes de hoje ou para hoje.
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste

### automatic-payments_api_automatic-pix-scheduling-successful-retry_1-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure a recurring-payment is scheduled and store information necessary to run a retry test.

  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as TRUE, and not sending firstPayment information
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET recurring-consents endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Schedule automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 for this Auth Server ID, for D+2 at 9PM BRT, saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment seja agendado e armazene as informações necessárias para executar um teste de retry.

  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como TRUE, e sem enviar informações de firstPayment
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET recurring-consents
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Agende o automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 para este Auth Server ID, para D+2 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
  Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
  Expect a 200 response - Validate the response and extract its fields.
  Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
  Expect 201 - Validate Response
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Validate Response and ensure status is SCHD
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
  Schedule the automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used

**Summary (PT):**

Garanta que o pagamento agendado original tenha falhado e que uma nova tentativa de pagamento tenha sido agendada. Este módulo de teste deve ser executado entre 21h00 e 23h59.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja um pagamento, o status seja RJCT, e a data do pagamento esteja definida para hoje. Se não houver exatamente um pagamento com status RJCT, interrompa o teste.
  Chame o endpoint GET recurring-payments {recurringPaymentId} para buscar os dados do pagamento original.
  Espere uma resposta 200 - Valide a resposta e extraia seus campos.
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh token armazenado
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments/{originalRecurringPaymentId}/retry, usando um access token client credentials. Envie um novo E2EID, date como D+1, e inclua o primeiro paymentId em originalRecurringPaymentId.
  Espere 201 - Valide a resposta
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Valide a resposta e garanta que o status seja SCHD
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste.
  Agende o automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 para o mesmo Authorization Server ID, para ser executado em D+1 às 21h (horário de Brasília), salvando o consentID, paymentID, clientId e refresh_token utilizados

### automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP

**Test Plan:** fvp-automatic-pix-payments_restricted_test-plan-v2-2-1

**Summary (EN):**

This test ensures the new payment retry has been executed successfully. This test module should be executed between 09h00pm and 11h59pm.

  Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
  Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Validate the response, ensure there are two payments, one of them with status RJCT, the other containing originalRecurringPaymentId equal to the first RJCT RecurringPaymentId, and its status is ACSC, and the payment date is set to before today or today.
  Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test

**Summary (PT):**

Este teste garante que a nova tentativa de pagamento foi executada com sucesso. Este módulo de teste deve ser executado entre 21h00 e 23h59.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status seja "AUTHORISED", que isRetryAccepted seja true e que nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Valide a resposta, garanta que haja dois pagamentos, um deles com status RJCT e o outro contendo originalRecurringPaymentId igual ao RecurringPaymentId do primeiro RJCT, e que o seu status esteja como ACSC, e que a data de pagamento esteja definida para antes de hoje ou para hoje.
  Verifique se o horário atual está entre 21h00 e 23h59 (BRT). Se não, interrompa o teste

### credit-portability_api_accepted_settlement_1-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request successfully reaches status "RECEIVED" and store the information necessary for the verification test.

  This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.
  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET /resources endpoint
  Expect a 200 or 202 - Validate Response
    If 202 is returned:
      Start polling up to 5 minutes until 200 status is returned
      Expect 200 - Validate Response
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that do not have a warranty.
  Expect 200 - Validate the response
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'.
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and ensure data.status equals "RECEIVED"
  Schedule credit-portability_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day) at 10:10 A.M. BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used and countIteration[1] = 0

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja com sucesso o status "RECEIVED" e armazene as informações necessárias para o teste de verificação.

  Este teste requer que o usuário tenha pelo menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.
  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET /resources
  Espere um 200 ou 202 - Valide a resposta
    Se um 202 for retornado:
      Comece a consultar por até 5 minutos até que o status 200 seja retornado
      Espere 200 - Valide a resposta
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]
  Chame o GET Loans - /contracts/{contractId}/warranties para cada contractId, salvando os contratos que não têm garantia.
  Espere 200 - Valide a resposta
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status "DISPONIVEL" e isEligible como 'TRUE'.
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e garanta que data.status seja igual a "RECEIVED"
  Agende o credit-portability_api_accepted_settlement_2-3_test-module_v1-1 para este Auth Server ID, para D+1 (o próximo dia útil) às 10h10 (horário de Brasília), salvando o consentID, contractID, portabilityID, clientId e refresh_token utilizados e countIteration[1] = 0

### credit-portability_api_accepted_settlement_2-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request successfully reaches status "ACCEPTED_SETTLEMENT_IN_PROGRESS".

  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and check data.status equals one of PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS
  IF data.status equals PENDING:
    check countIteration[1] less than 2
    schedule credit-portability_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day), saving the consentID, contractID, portabilityID, clientId, refresh_token used, and countIteration[1] + 1
  IF data.status equals ACCEPTED_SETTLEMENT_IN_PROGRESS:
    check countIteration[1] less than 3
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
  Schedule credit-portability_api_accepted_settlement_3-3_test-module_v1-1 for this Auth Server ID, for D+1 at 00:01 A.M BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja com sucesso o status "ACCEPTED_SETTLEMENT_IN_PROGRESS".

  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e verifique que data.status é igual a um de PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS
  SE data.status for igual a PENDING:
    verifique countIteration[1] menor que 2
    agende o credit-portability_api_accepted_settlement_2-3_test-module_v1-1 para este Auth Server ID, para D+1 (o próximo dia útil), salvando o consentID, contractID, portabilityID, clientId, refresh_token utilizados, e countIteration[1] + 1
  SE data.status for igual a ACCEPTED_SETTLEMENT_IN_PROGRESS:
    verifique countIteration[1] menor que 3
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'
  Agende o credit-portability_api_accepted_settlement_3-3_test-module_v1-1 para este Auth Server ID, para D+1 às 00h01 (horário de Brasília), salvando o consentID, contractID, portabilityID, clientId e refresh_token utilizados

### credit-portability_api_accepted_settlement_3-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a contract with status equal to "DISPONIVEL" is available.

  Call GET /credit-operations/{contractId}/portability-eligibility endpoint
  Expect 200 - Validate the response and ensure the data.portability.status equals "DISPONIVEL" and data.portability.isEligible equals 'TRUE'
  Call DELETE /consents/{consentId} endpoint
  Expect 204 - Validate the response

**Summary (PT):**

Garanta que um contrato com status igual a "DISPONIVEL" esteja disponível.

  Chame o endpoint GET /credit-operations/{contractId}/portability-eligibility
  Espere 200 - Valide a resposta e garanta que data.portability.status é igual a "DISPONIVEL" e data.portability.isEligible é igual a 'TRUE'
  Chame o endpoint DELETE /consents/{consentId}
  Espere 204 - Valide a resposta

### credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request successfully reaches status "RECEIVED" and store the information necessary for the verification test.

  This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO with warranty contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.
  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET /resources endpoint
  Expect a 200 or 202 - Validate Response
    If 202 is returned:
      Start polling up to 5 minutes until 200 status is returned
      Expect 200 - Validate Response
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that have a warranty.
  Expect 200 - Validate the response and make sure there's at least one contract with a warranty
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'.
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and ensure data.status equals "RECEIVED"
  Schedule credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day) at 10:10 A.M. BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used and countIteration[1] = 0

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja com sucesso o status "RECEIVED" e armazene as informações necessárias para o teste de verificação.

  Este teste requer que o usuário tenha pelo menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com garantia com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.
  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta que o status seja AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET /resources
  Espere um 200 ou 202 - Valide a resposta
    Se um 202 for retornado:
      Comece a consultar por até 5 minutos até que o status 200 seja retornado
      Espere 200 - Valide a resposta
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubType como CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]
  Chame o GET Loans - /contracts/{contractId}/warranties para cada contractId, salvando os contratos que têm garantia.
  Espere 200 - Valide a resposta e certifique-se de que há pelo menos um contrato com garantia
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status "DISPONIVEL" e isEligible como 'TRUE'.
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e garanta que data.status seja igual a "RECEIVED"
  Agende o credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 para este Auth Server ID, para D+1 (o próximo dia útil) às 10h10 (horário de Brasília), salvando o consentID, contractID, portabilityID, clientId e refresh_token utilizados e countIteration[1] = 0

### credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a portability request successfully reaches status "ACCEPTED_SETTLEMENT_IN_PROGRESS".

  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response according to the specification and check data.status equals one of PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS
  IF data.status equals PENDING:
    check countIteration[1] less than 2
    schedule credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 for this Auth Server ID, for D+1 (the next working day), saving the consentID, contractID, portabilityID, clientId, refresh_token used, and countIteration[1] + 1
  IF data.status equals ACCEPTED_SETTLEMENT_IN_PROGRESS:
    check countIteration[1] less than 3
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
  Schedule credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1 for this Auth Server ID, for D+1 at 00:01 A.M BRT, saving the consentID, contractID, portabilityID, clientId and refresh_token used

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja com sucesso o status "ACCEPTED_SETTLEMENT_IN_PROGRESS".

  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta conforme a especificação e verifique que data.status é igual a um de PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS
  SE data.status for igual a PENDING:
    verifique countIteration[1] menor que 2
    agende o credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 para este Auth Server ID, para D+1 (o próximo dia útil), salvando o consentID, contractID, portabilityID, clientId, refresh_token utilizados, e countIteration[1] + 1
  SE data.status for igual a ACCEPTED_SETTLEMENT_IN_PROGRESS:
    verifique countIteration[1] menor que 3
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'
  Agende o credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1 para este Auth Server ID, para D+1 às 00h01 (horário de Brasília), salvando o consentID, contractID, portabilityID, clientId e refresh_token utilizados

### credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP

**Test Plan:** fvp-credit-portability_restricted_test-plan-v1-1

**Summary (EN):**

Ensure that a contract with status equal to "DISPONIVEL" is available.

  Call GET /credit-operations/{contractId}/portability-eligibility endpoint
  Expect 200 - Validate the response and ensure the data.portability.status equals "DISPONIVEL" and data.portability.isEligible equals 'TRUE'
  Call DELETE /consents/{consentId} endpoint
  Expect 204 - Validate the response

**Summary (PT):**

Garanta que um contrato com status igual a "DISPONIVEL" esteja disponível.

  Chame o endpoint GET /credit-operations/{contractId}/portability-eligibility
  Espere 200 - Valide a resposta e garanta que data.portability.status é igual a "DISPONIVEL" e data.portability.isEligible é igual a 'TRUE'
  Chame o endpoint DELETE /consents/{consentId}
  Espere 204 - Valide a resposta

### enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure a recurring-payment is scheduled through No Redirect Journey and store information necessary for the verification test.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

  GET an SSA from the Directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1) and permissions as ["RECURRING_PAYMENTS_INITIATE"]
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
  Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
  Expect 201 - Ensure status is AWAITING_AUTHORISATION
  Call the POST sign-options endpoint with the recurringConsentId created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST recurring-consents authorise with valid payload, signing the challenge with the compliant private key
  Expect 204
  Call the GET recurring-consents endpoint
  Expect 200 - Ensure status is AUTHORISED
  Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
  Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
  Expect 201
  Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
  Call the GET recurring-payments {recurringPaymentId}
  Expect 200 - Ensure status is SCHD
  Schedule enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, enrollmentID and refresh_token used

**Summary (PT):**

Garanta que um recurring-payment esteja agendado por meio da Jornada Sem Redirecionamento e armazene as informações necessárias para o teste de verificação.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se a conta do recebedor tiver o mesmo ISPB da conta de débito do consentimento autorizado, o teste falha antes de criar o pagamento.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1) e as permissions como ["RECURRING_PAYMENTS_INITIATE"]
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED"
  Chame o endpoint POST recurring-consents com campos de pix automático, com referenceStartDate como D+1, expirationDateTime como D+180, interval como SEMANAL, isRetryAccepted como FALSE, e sem enviar informações de firstPayment
  Espere 201 - Garanta que o status seja AWAITING_AUTHORISATION
  Chame o endpoint POST sign-options com o recurringConsentId criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o POST recurring-consents authorise com um payload válido, assinando o challenge com a chave privada compatível
  Espere 204
  Chame o endpoint GET recurring-consents
  Espere 200 - Garanta que o status seja AUTHORISED
  Garanta que o ISPB da conta do recebedor seja diferente do ISPB da conta de débito do consentimento autorizado
  Chame o endpoint POST recurring-payments com o amount como 1.00 BRL, e a date como D+2
  Espere 201
  Consulte o GET recurring-payments {recurringPaymentId} enquanto o Status for RCVD ou ACCP
  Chame o GET recurring-payments {recurringPaymentId}
  Espere 200 - Garanta que o status seja SCHD
  Agende o enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 para este Auth Server ID, para D+3 às 21h (horário de Brasília), salvando o consentID, paymentID, enrollmentID e refresh_token utilizados

### enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

  Call the GET recurring-consents endpoint with the stored Consent ID and a client_credentials token.
  Expect a 200 response - Ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
  Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
  Expect a 200 response - Ensure there is one payment, the status is ACSC, and the payment date is set to before today
  Call the PATCH recurring-consents endpoint with the consent ID - Revoking
  Call the PATCH enrollments endpoint with the enrollment ID
  Expect 204

**Summary (PT):**

Garanta que o recurring-payment agendado tenha sido executado, verificando que seu status é ACSC. Nenhum retry é realizado neste teste.

  Chame o endpoint GET recurring-consents {recurringConsentId}, usando o Consent ID armazenado e um token client_credentials.
  Espere uma resposta 200 - Garanta que o status seja "AUTHORISED", isRetryAccepted seja FALSE, nenhuma informação de firstPayment esteja presente.
  Chame o endpoint GET recurring-payments com o recurringConsentId enviado como query parameter.
  Espere uma resposta 200 - Garanta que haja um pagamento, que o status seja ACSC e que a data do pagamento esteja definida para antes de hoje
  Chame o endpoint PATCH recurring-consents com o consent ID - Revogando
  Chame o endpoint PATCH enrollments com o enrollment ID
  Espere 204

### enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix first payment above the enrollment transaction limit is refused, and hand the run over to the follow-up test. This test requires action from the tester: the enrollment has to be authorised with a transactionLimit of exactly BRL 2.00. After the test finishes, the tester needs to raise that transactionLimit to exactly BRL 3.00 in the bank application. This test module must be started before 7PM BRT.

  GET an SSA from the directory, ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, with a transaction limit of BRL 2.00 defined by the tester during the authorisation of the enrollment, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint with the enrollment ID
  Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 2.00, failing with the value read and the value expected when it is not
  Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the enrollment transaction limit plus 1.00, and firstPayment.date as D+0
  Expect a 201 response
  Call the POST enrollments fido-sign-options endpoint, sending the recurringConsentId created above
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey
  Expect a 204 response
  Call the GET recurring-consents endpoint with the consent ID
  Expect a 200 response - Check the status is AUTHORISED
  Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
  Expect a 201 or a 422 response - When 422, validate that errors carries the code LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  When 201, call the POST Token endpoint with the refresh_token grant, then Poll the GET pix recurring-payments endpoint with the payment ID while the status is RCVD, ACCP, ACPD or PDNG for up to 5 minutes, every 30 seconds
  Expect a 200 response with status RJCT and rejectionReason.code as LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Call the POST Token endpoint with the refresh_token grant again, then call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
  Expect a 200 response
  Do not revoke the enrollment
  Schedule enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 for this Auth Server ID, for D+1 at 7PM BRT, storing the enrollment ID, the client ID, the refresh_token and the credential registered during the enrollment journey

**Summary (PT):**

Garanta que um primeiro pagamento de Pix Automático acima do limite de transação do enrollment seja recusado, e entregue a execução ao teste de continuação. Este teste requer ação do testador: o enrollment tem que ser autorizado com um transactionLimit de exatamente BRL 2.00. Depois que o teste terminar, o testador precisa elevar esse transactionLimit para exatamente BRL 3.00 no aplicativo do banco. Este módulo de teste deve ser iniciado antes das 19h (horário de Brasília).

  Obtenha uma SSA do diretório, garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, com um limite de transação de BRL 2.00 definido pelo testador durante a autorização do enrollment, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments com o enrollment ID
  Espere uma resposta 200 - Valide a resposta, verifique que o status é AUTHORISED, e verifique que o transactionLimit é 2.00, falhando com o valor lido e o valor esperado quando não for
  Chame o endpoint POST /recurring-consents com o objeto automatic de recurringConfiguration, enviando interval como SEMANAL, isRetryAccepted como false e referenceStartDate como D+1, com automatic.fixedAmount e firstPayment.amount como BRL 3.00, o limite de transação do enrollment mais 1.00, e firstPayment.date como D+0
  Espere uma resposta 201
  Chame o endpoint POST enrollments fido-sign-options, enviando o recurringConsentId criado acima
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST recurring-consents authorise, assinando o challenge com a credencial registrada durante a jornada de enrollment
  Espere uma resposta 204
  Chame o endpoint GET recurring-consents com o consent ID
  Espere uma resposta 200 - Verifique que o status é AUTHORISED
  Chame o endpoint POST /recurring-payments para o firstPayment, enviando payment.amount como BRL 3.00, data.date como D+0, paymentReference como zero, localInstrument como MANU, authorisationFlow como FIDO_FLOW e o recurringConsentId do consentimento criado acima
  Espere uma resposta 201 ou 422 - Quando 422, valide que errors carrega o código LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Quando 201, chame o endpoint POST Token com o grant refresh_token, depois consulte o endpoint GET pix recurring-payments com o payment ID enquanto o status for RCVD, ACCP, ACPD ou PDNG por até 5 minutos, a cada 30 segundos
  Espere uma resposta 200 com status RJCT e rejectionReason.code como LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
  Chame o endpoint POST Token com o grant refresh_token novamente, depois chame o endpoint PATCH recurring-consents com o consent ID, para revogação do consentimento
  Espere uma resposta 200
  Não revogue o enrollment
  Agende o enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 para este Auth Server ID, para D+1 às 19h (horário de Brasília), armazenando o enrollment ID, o client ID, o refresh_token e a credencial registrada durante a jornada de enrollment

### enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure that an Automatic Pix first payment settles after the enrollment transaction limit has been raised to exactly BRL 3.00 and a new consent has been created. Raising that limit is done by the tester in the bank application between the two runs.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET enrollments endpoint using the stored enrollment ID and a client_credentials token with the recurring-payments scope
  Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 3.00, failing with the value read and the value expected when it is not
  Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the raised enrollment transaction limit, and firstPayment.date as D+0
  Expect a 201 response
  Call the POST enrollments fido-sign-options endpoint for the enrollment, sending the recurringConsentId created above
  Expect a 201 response - Validate the response and extract the challenge
  Call the POST Token endpoint with the refresh_token grant, using the refresh_token stored by the head test; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey of the head test
  Expect a 204 response
  Call the GET recurring-consents endpoint with the consent ID
  Expect a 200 response - Check the status is AUTHORISED
  Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
  Expect a 201 response
  Poll the GET pix recurring-payments endpoint with the payment ID while the status is PDNG for up to 30 minutes, and while the status is RCVD, ACCP or ACPD for up to 5 minutes, every 30 seconds - Refresh Token to be called each 3 minutes
  Expect a 200 response with status ACSC
  Call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
  Expect a 200 response
  Call the PATCH enrollments endpoint with the enrollment ID, for enrollment revocation, on every outcome, including a failed run
  Expect a 204 response

**Summary (PT):**

Garanta que um primeiro pagamento de Pix Automático seja liquidado depois que o limite de transação do enrollment foi elevado para exatamente BRL 3.00 e um novo consentimento foi criado. A elevação desse limite é feita pelo testador no aplicativo do banco entre as duas execuções.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET enrollments usando o enrollment ID armazenado e um token client_credentials com o scope recurring-payments
  Espere uma resposta 200 - Valide a resposta, verifique que o status é AUTHORISED, e verifique que o transactionLimit é 3.00, falhando com o valor lido e o valor esperado quando não for
  Chame o endpoint POST /recurring-consents com o objeto automatic de recurringConfiguration, enviando interval como SEMANAL, isRetryAccepted como false e referenceStartDate como D+1, com automatic.fixedAmount e firstPayment.amount como BRL 3.00, o limite de transação elevado do enrollment, e firstPayment.date como D+0
  Espere uma resposta 201
  Chame o endpoint POST enrollments fido-sign-options para o enrollment, enviando o recurringConsentId criado acima
  Espere uma resposta 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token, usando o refresh_token armazenado pelo teste inicial; se a resposta retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint POST recurring-consents authorise, assinando o challenge com a credencial registrada durante a jornada de enrollment do teste inicial
  Espere uma resposta 204
  Chame o endpoint GET recurring-consents com o consent ID
  Espere uma resposta 200 - Verifique que o status é AUTHORISED
  Chame o endpoint POST /recurring-payments para o firstPayment, enviando payment.amount como BRL 3.00, data.date como D+0, paymentReference como zero, localInstrument como MANU, authorisationFlow como FIDO_FLOW e o recurringConsentId do consentimento criado acima
  Espere uma resposta 201
  Consulte o endpoint GET pix recurring-payments com o payment ID enquanto o status for PDNG por até 30 minutos, e enquanto o status for RCVD, ACCP ou ACPD por até 5 minutos, a cada 30 segundos - Refresh Token a ser chamado a cada 3 minutos
  Espere uma resposta 200 com status ACSC
  Chame o endpoint PATCH recurring-consents com o consent ID, para revogação do consentimento
  Espere uma resposta 200
  Chame o endpoint PATCH enrollments com o enrollment ID, para revogação do enrollment, em qualquer desfecho, incluindo uma execução que falhou
  Espere uma resposta 204

### enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no_redirect_payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure two payments are scheduled through No Redirect Journey and store information necessary for the verification test.

  GET an SSA from the Directory and ensure the field software_origin_uris, and extract the first uri from the array
  Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call the GET enrollments endpoint
  Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that dailyLimit and transactionLimit are 1 BRL
  Call the POST Consents endpoint with the schedule.daily field set quantity as 2, startDate as D+1 and amount as 1.00 BRL.
  Expects 201 - Validate response
  Call the POST sign-options endpoint with the consentID created
  Expect 201 - Validate response and extract challenge
  Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
  Call POST consent authorize with valid payload, signing the challenge with the compliant private key and sending the userHandle field as an empty string
  Expects 204
  Call GET Consent
  Expects 200 - Validate if the status is "AUTHORISED"
  Call the POST Payments Endpoint for the 2 Payments with date as D+1 and D+2, using the appropriate endToEndId and amount as 1.00 BRL, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and consentId with the corresponding ConsentID
  Expects 201 - Validate Response
  Poll the GET Payments {PaymentID} endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Call the GET Payments for the 2 Payments
  Expect 200 - Validate Response and ensure status is SCHD in both of them
  Schedule enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 for this Auth Server ID, for D+3 at 5AM BRT, saving the consentID, paymentIDs and refreshToken

**Summary (PT):**

Garanta que dois pagamentos estejam agendados por meio da Jornada Sem Redirecionamento e armazene as informações necessárias para o teste de verificação.

  Obtenha uma SSA do diretório e garanta o campo software_origin_uris, e extraia a primeira uri do array
  Execute uma jornada completa de enrollment enviando a origin extraída acima, extraia o enrollment ID e armazene o refresh_token gerado; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame o endpoint GET enrollments
  Espere uma resposta 200 - Valide a resposta e verifique se o status é "AUTHORISED", e que dailyLimit e transactionLimit sejam 1 BRL
  Chame o endpoint POST Consents com o campo schedule.daily quantity como 2, startDate como D+1 e amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Chame o endpoint POST sign-options com o consentID criado
  Espere 201 - Valide a resposta e extraia o challenge
  Chame o endpoint POST Token com o grant refresh_token; se a resposta do token retornar um campo scope, ele deve conter nrp-consents (um scope omitido é aceito como inalterado, conforme RFC 6749 §5.1)
  Chame POST consent authorize com payload válido, assinando o challenge com a chave privada compatível e enviando o campo userHandle como uma string vazia
  Espere 204
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED"
  Chame o endpoint POST Payments para os 2 Pagamentos com date como D+1 e D+2, usando o endToEndId apropriado e o amount como 1.00 BRL, usando o access token com o nrp-consents, authorisationFlow como FIDO_FLOW e consentId com o ConsentID correspondente
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments {PaymentID} para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Chame o GET Payments para os 2 Pagamentos
  Espere 200 - Valide a resposta e garanta que o status seja SCHD em ambos
  Agende o enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 para este Auth Server ID, para D+3 às 5h (horário de Brasília), salvando o consentID, os paymentIDs e o refreshToken

### enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP

**Test Plan:** fvp-no_redirect_payments_restricted_test-plan-v2-3

**Summary (EN):**

Ensure scheduled payments are successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
  Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.
  Call the PATCH Enrollments {EnrollmentID}
  Expects 204

**Summary (PT):**

Garanta que os pagamentos agendados sejam executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET payments/{paymentId} para os 2 pagamentos com os paymentIds armazenados e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status do pagamento seja ACSC, e a data do pagamento esteja definida para antes de hoje em ambos os pagamentos.
  Chame o PATCH Enrollments {EnrollmentID}
  Espere 204

### manual_client_deletion_credit-portability_test-module_v1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Manual Client Deletion - Restricted FVP

**Test Plan:** fvp-manual-client-deletion_test-plan-v1

**Summary (EN):**

Deletes the pre-registered credit portability client for a given authorisation server.

  Looks up the client in the database by authorisationServerId and credential profile (cp-pre-reg-client)
  Calls Client Management endpoint using DELETE method
  If the DCM deletion returns an error, the test throws a Warning but proceeds
  Deletes the client from the database

**Summary (PT):**

Exclua o cliente de portabilidade de crédito pré-cadastrado para um determinado authorisation server.

  Busque o cliente no banco de dados pelo authorisationServerId e perfil de credencial (cp-pre-reg-client)
  Chame o endpoint Client Management usando o método DELETE
  Se a exclusão do DCM retornar um erro, o teste lança um aviso mas prossegue
  Exclua o cliente do banco de dados

### manual_client_deletion_payments_test-module_v1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Manual Client Deletion - Restricted FVP

**Test Plan:** fvp-manual-client-deletion_test-plan-v1

**Summary (EN):**

Deletes the pre-registered payments client for a given authorisation server.

  Looks up the client in the database by authorisationServerId and credential profile (payment-pre-reg-client)
  Calls Client Management endpoint using DELETE method
  If the DCM deletion returns an error, the test throws a Warning but proceeds
  Deletes the client from the database

**Summary (PT):**

Exclua o cliente de payments pré-cadastrado para um determinado authorisation server.

  Busque o cliente no banco de dados pelo authorisationServerId e perfil de credencial (payment-pre-reg-client)
  Chame o endpoint Client Management usando o método DELETE
  Se a exclusão do DCM retornar um erro, o teste lança um aviso mas prossegue
  Exclua o cliente do banco de dados

### fvp_onboarding_account-enablement_test-module_v1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** New Testers Onboarding - Account Enablement

**Test Plan:** fvp-onboarding_restricted_test-plan-v1

**Summary (EN):**

Validate that the tested account is enabled, on the customer data flow or, when that API is absent, on the payment initiation flow

  Obtain the consents and the payments-consents endpoints for the server from the directory using the directory participants API
  Expect a failure when neither of the two endpoints is registered
  Call the POST Consents V3 Endpoint with all existing permissions choosing either personal or business, depending if a CPF or CNPJ was provided, and do not send the expirationDateTime
  Expect 201 - Validate Response
  Call the GET Consent V3 Endpoint
  Expect 200 - Validate Response and check status is AWAITING_AUTHORISATION, and that expirationDateTime is not present in the response
  Redirect the user to authorize the consent
  Call the GET Consent V3 Endpoint
  Expect 200 - Validate Response and check status is AUTHORISED
  Delete the created consent
  If the consent creation was skipped:
    Call the POST Payments Consents V5 Endpoint with the provided CPF and, if provided, CNPJ, and with no debtor account information
    Expect 201 - Validate Response and check status is AWAITING_AUTHORISATION
    Redirect the user to authorize the consent
    Call the GET Payments Consents V5 Endpoint
    Expect 200 - Validate Response, check status is AUTHORISED and report the debtorAccount returned
    A payment won't be concluded, leaving the AUTHORISED consent to be expired

**Summary (PT):**

Valide que a conta testada está habilitada, no fluxo de dados do cliente ou, quando essa API estiver ausente, no fluxo de iniciação de pagamento

  Obtenha os endpoints de consents e de payments-consents do servidor a partir do diretório usando a API participants do diretório
  Espere uma falha quando nenhum dos dois endpoints estiver registrado
  Chame o POST Consents V3 Endpoint com todas as permissões existentes escolhendo entre pessoa física ou pessoa jurídica, dependendo se um CPF ou CNPJ foi fornecido, e não envie o expirationDateTime
  Espere 201 - Valide a resposta
  Chame o GET Consent V3 Endpoint
  Espere 200 - Valide a resposta e verifique que o status é AWAITING_AUTHORISATION, e que o expirationDateTime não está presente na resposta
  Redirecione o usuário para autorizar o consentimento
  Chame o GET Consent V3 Endpoint
  Espere 200 - Valide a resposta e verifique que o status é AUTHORISED
  Exclua o consentimento criado
  Se a criação do consentimento foi pulada:
    Chame o POST Payments Consents V5 Endpoint com o CPF fornecido e, se fornecido, o CNPJ, e sem informações de conta do devedor
    Espere 201 - Valide a resposta e verifique que o status é AWAITING_AUTHORISATION
    Redirecione o usuário para autorizar o consentimento
    Chame o GET Payments Consents V5 Endpoint
    Espere 200 - Valide a resposta, verifique que o status é AUTHORISED e reporte a debtorAccount retornada
    Um pagamento não será concluído, deixando o consentimento AUTHORISED para expirar

### payments_api_scheduled-pix-verification_1-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Payments API - v5.0.0 - Scheduling - Restricted FVP

**Test Plan:** fvp-payments-e2e_restricted_test-plan-v5

**Summary (EN):**

Ensure two payments are scheduled and store information necessary for the verification test.

  Call the POST Consents endpoint with the schedule.daily field set quantity as 2, startDate as D+1 and amount as 1.00 BRL.
  Expects 201 - Validate response
  Redirect the user to authorize the created consent
  Call GET Consent
  Expects 200 - Validate if the status is "AUTHORISED" and validate response
  Call the POST Payments Endpoint for the 2 Payments with date as D+1 and D+2, using the appropriate endToEndId and amount as 1.00 BRL.
  Expects 201 - Validate Response
  Poll the GET Payments {PaymentID} endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
  Expect 200 - Validate Response and ensure status is SCHD in both of them
  Schedule payments_api_scheduled-pix-verification_2-2_test-module_v5 for this Auth Server ID, for D+3 at 5AM BRT, saving the consentID, paymentIDs and refreshToken

**Summary (PT):**

Garanta que dois pagamentos estejam agendados e armazene as informações necessárias para o teste de verificação.

  Chame o endpoint POST Consents com o campo schedule.daily quantity como 2, startDate como D+1 e amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Redirecione o usuário para autorizar o consentimento criado
  Chame GET Consent
  Espere 200 - Valide se o status é "AUTHORISED" e valide a resposta
  Chame o endpoint POST Payments para os 2 Pagamentos com date como D+1 e D+2, usando o endToEndId apropriado e o amount como 1.00 BRL.
  Espere 201 - Valide a resposta
  Consulte o endpoint Get Payments {PaymentID} para cada PaymentID criado enquanto o status do pagamento for RCVD, PDNG ou ACCP
  Espere 200 - Valide a resposta e garanta que o status seja SCHD em ambos
  Agende payments_api_scheduled-pix-verification_2-2_test-module_v5 para este Auth Server ID, para D+3 às 5h (horário de Brasília), salvando o consentID, os paymentIDs e o refreshToken

### payments_api_scheduled-pix-verification_2-2_test-module_v5

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Payments API - v5.0.0 - Scheduling - Restricted FVP

**Test Plan:** fvp-payments-e2e_restricted_test-plan-v5

**Summary (EN):**

Ensure scheduled payments are successfully executed.

This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

  Call the GET payments/{paymentId} endpoint for the 2 Payments with the stored paymentIds and a client_credentials token.
  Expect a 200 response - Validate the response, ensure payment status is ACSC, and the payment date is set to before today for both payments.

**Summary (PT):**

Garanta que os pagamentos agendados sejam executados com sucesso.

Este teste requer que a conta de débito e a conta do recebedor sejam de instituições diferentes, portanto o ISPB das duas DEVE ser diferente. Um pagamento entre contas da mesma instituição pode ser liquidado por book transfer dentro da detentora, por isso, se um pagamento chegar a ACSC com o mesmo ISPB nas duas contas, o teste falha.

  Chame o endpoint GET payments/{paymentId} para os 2 pagamentos com os paymentIds armazenados e um token client_credentials.
  Espere uma resposta 200 - Valide a resposta, garanta que o status do pagamento seja ACSC, e a data do pagamento esteja definida para antes de hoje em ambos os pagamentos.
