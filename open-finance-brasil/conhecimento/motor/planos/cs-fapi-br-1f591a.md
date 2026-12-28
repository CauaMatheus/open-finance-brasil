# CS-FAPI-BR

Fonte: `wiki/uploads/f0bc75c98248a819e1ae69d9957695c0/CS-FAPI-BR.xlsx`

## Catalog

| FAPI-BR Tests - v2.2.1 |  |  |  |  |  |  |

### fapi-br_screen-load-no-consume_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Conformance Suite

**Test Plan:** fapi-br_test-plan_v2-2-1

**Summary (EN):**

Validate that reaching the authorization endpoint without submitting credentials does not consume the request_uri, including when two requests arrive at the same time.

[User Interaction] This test requires the tester to complete the journey normally, authenticating and authorising the Consent.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Issue two concurrent GET requests to the authorization endpoint with the same request_uri, reproducing a preload racing the real request
  Expect neither response to carry an invalid_request_uri error
  Redirect the user to authorise the Consent sending the same request_uri
  Validate the returned code and state
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is AUTHORISED
  Call the POST token endpoint sending grant_type as authorization_code and the received code
  Expect a 200 response - Validate that a valid access_token is returned, showing the concurrent pair did not consume the request_uri

**Summary (PT):**

Valide que alcançar o endpoint de autorização sem enviar credenciais não consome a request_uri, inclusive quando duas requisições chegam ao mesmo tempo.

[User Interaction] Este teste requer que o testador complete a jornada normalmente, autenticando e autorizando o Consentimento.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Emita duas requisições GET concorrentes para o endpoint de autorização com a mesma request_uri, reproduzindo um preload disputando com a requisição real
  Espere que nenhuma das respostas carregue um erro invalid_request_uri
  Redirecione o usuário para autorizar o Consentimento enviando a mesma request_uri
  Valide o code e o state retornados
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento seja AUTHORISED
  Chame o endpoint POST de token enviando grant_type como authorization_code e o code recebido
  Espere uma resposta 200 - Valide que um access_token válido é retornado, mostrando que o par concorrente não consumiu a request_uri

### fapi-br_expired-request-uri_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Conformance Suite

**Test Plan:** fapi-br_test-plan_v2-2-1

**Summary (EN):**

Validate that the request_uri is still usable shortly before the validity period the institution declared and is rejected after it, showing the declared expires_in is honoured at both ends.

[User Interaction] None. The suite performs both checks on its own.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the response and save the consentId
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  For this test purpose, fail the test if expires_in is longer than 600 seconds, reporting the value read
  Wait until 10 seconds before the declared expires_in, then issue a GET to the authorization endpoint with the request_uri
  Expect the response not to carry an invalid_request_uri error, showing the request_uri was still valid up to the declared limit
  Wait until expires_in has fully elapsed
  Issue a GET to the authorization endpoint with the same request_uri
  Expect an invalid_request_uri error, showing the request_uri stopped being valid when the institution said it would

This test may take several minutes, as it has to wait out the request_uri lifetime the participant declared.

**Summary (PT):**

Valide que a request_uri ainda é utilizável pouco antes do período de validade que a instituição declarou e é rejeitada depois dela, mostrando que o expires_in declarado é honrado nas duas pontas.

[User Interaction] Nenhuma. A suíte realiza as duas verificações por conta própria.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide a resposta e salve o consentId
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Para fins deste teste, falhe o teste se expires_in for maior que 600 segundos, reportando o valor lido
  Aguarde até faltarem 10 segundos para o fim do expires_in declarado, então emita um GET para o endpoint de autorização com a request_uri
  Espere que a resposta não carregue um erro invalid_request_uri, mostrando que a request_uri ainda era válida até o limite declarado
  Aguarde até que expires_in tenha decorrido por completo
  Emita um GET para o endpoint de autorização com a mesma request_uri
  Espere um erro invalid_request_uri, mostrando que a request_uri deixou de ser válida quando a instituição disse que deixaria

Este teste pode levar vários minutos, pois precisa esperar transcorrer o tempo de vida da request_uri que o participante declarou.

### fapi-br_minimum-validity_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Conformance Suite

**Test Plan:** fapi-br_test-plan_v2-2-1

**Summary (EN):**

Validate that the PAR endpoint returns an expires_in of at least 120 seconds and that a request_uri obtained under that minimum completes the journey.

[User Interaction] This test requires the tester to complete the journey normally, authenticating and authorising the Consent.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  Redirect the user to authorise the Consent sending the request_uri
  Validate the returned code and state
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is AUTHORISED
  Call the POST token endpoint sending grant_type as authorization_code and the received code
  Expect a 200 response - Validate that a valid access_token is returned

**Summary (PT):**

Valide que o endpoint PAR retorna um expires_in de pelo menos 120 segundos e que uma request_uri obtida sob esse mínimo completa a jornada.

[User Interaction] Este teste requer que o testador complete a jornada normalmente, autenticando e autorizando o Consentimento.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Redirecione o usuário para autorizar o Consentimento enviando a request_uri
  Valide o code e o state retornados
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento seja AUTHORISED
  Chame o endpoint POST de token enviando grant_type como authorization_code e o code recebido
  Espere uma resposta 200 - Valide que um access_token válido é retornado

### fapi-br_consumption-at-authentication_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Conformance Suite

**Test Plan:** fapi-br_test-plan_v2-2-1

**Summary (EN):**

Validate that the request_uri is consumed from the submission of the user credentials, so a new authorization request with the same request_uri is rejected, even when the user did not authorise the consent.

[User Interaction] This test requires the tester to open the authorization link and authenticate successfully within the stated time, then wait on the consent screen without clicking authorise or cancel.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  Offer the authorization URL with the request_uri and redirect the tester, who has 90 seconds, for this test purpose, to authenticate successfully and then wait on the consent screen without clicking authorise or cancel
  After the 90 seconds, call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is still AWAITING_AUTHORISATION, confirming the authorisation was not concluded so the rejection is attributable to the authentication
  The suite issues a new authorization request to the authorization endpoint with the same request_uri
  Expect the response to carry an invalid_request_uri error, showing the credential submission consumed the request_uri and no new journey can start with it

**Summary (PT):**

Valide que a request_uri é consumida a partir do envio das credenciais do usuário, de modo que uma nova requisição de autorização com a mesma request_uri seja rejeitada, mesmo quando o usuário não autorizou o consentimento.

[User Interaction] Este teste requer que o testador abra o link de autorização e autentique com sucesso dentro do tempo indicado, depois aguarde na tela de consentimento sem clicar em autorizar ou cancelar.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Ofereça a URL de autorização com a request_uri e redirecione o testador, que tem 90 segundos, para fins deste teste, para autenticar com sucesso e então aguardar na tela de consentimento sem clicar em autorizar ou cancelar
  Após os 90 segundos, chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento ainda seja AWAITING_AUTHORISATION, confirmando que a autorização não foi concluída, de modo que a rejeição seja atribuível à autenticação
  A suíte emite uma nova requisição de autorização para o endpoint de autorização com a mesma request_uri
  Espere que a resposta carregue um erro invalid_request_uri, mostrando que o envio das credenciais consumiu a request_uri e nenhuma nova jornada pode começar com ela

### fapi-br_screen-load-no-consume_manual_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Manual - Conformance Suite

**Test Plan:** fapi-br_manual_test-plan_v2-2-1

**Summary (EN):**

Validate that reaching the authorization endpoint without submitting credentials does not consume the request_uri, including when the tester loads the authorization screen and leaves it.

[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, let the screen load and do not log in. On the second opening, complete the journey normally, authenticating and authorising the Consent. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  Redirect the tester to the authorization endpoint sending the request_uri, and wait for the first opening
  Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
  Validate the returned code and state
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is AUTHORISED
  Call the POST token endpoint sending grant_type as authorization_code and the received code
  Expect a 200 response - Validate that a valid access_token is returned, showing the first opening did not consume the request_uri
  Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
  Fail the test if the request_uri expires between the two openings

**Summary (PT):**

Valide que alcançar o endpoint de autorização sem enviar credenciais não consome a request_uri, inclusive quando o testador carrega a tela de autorização e a abandona.

[User Interaction] O testador abre o mesmo link de autorização duas vezes, cada vez pelo novo botão que a suíte apresenta. Na primeira abertura, deixe a tela carregar e não faça login. Na segunda abertura, complete a jornada normalmente, autenticando e autorizando o Consentimento. Cada abertura tem que acontecer dentro da janela que a suíte anuncia naquele passo, que é um quarto do expires_in declarado ou 60 segundos, o que for maior.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Redirecione o testador para o endpoint de autorização enviando a request_uri, e aguarde a primeira abertura
  Redirecione o testador para o endpoint de autorização enviando a mesma request_uri, e aguarde a segunda abertura
  Valide o code e o state retornados
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento seja AUTHORISED
  Chame o endpoint POST de token enviando grant_type como authorization_code e o code recebido
  Espere uma resposta 200 - Valide que um access_token válido é retornado, mostrando que a primeira abertura não consumiu a request_uri
  Falhe o teste se o testador não abrir um link dentro da janela anunciada, nomeando a abertura que faltou
  Falhe o teste se a request_uri expirar entre as duas aberturas

### fapi-br_expired-request-uri_manual_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Manual - Conformance Suite

**Test Plan:** fapi-br_manual_test-plan_v2-2-1

**Summary (EN):**

Validate that the request_uri is still accepted within the validity period the Authorization Server declared and is rejected after it, showing the declared expires_in is honoured at both ends.

[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, let the screen load and do not log in, leave it as it is. On the second opening, which the suite only offers after announcing that the request_uri expired, only open the link. The Authorization Server has to return an error to the client. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

This test takes several minutes, as the suite waits out the request_uri lifetime the Authorization Server declared.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the response and save the consentId
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  For this test purpose, fail the test if expires_in is longer than 600 seconds, reporting the value read
  Wait until half of the declared expires_in has elapsed
  Redirect the tester to the authorization endpoint sending the request_uri, and wait for the first opening
  Expect no invalid_request_uri error at the client redirect URI, showing the request_uri was still accepted at the moment the tester opened it
  Wait until expires_in has elapsed, and for at least 60 seconds after the first opening, so a late rejection can still be read against the declared validity
  Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
  Expect an invalid_request_uri error at the client redirect URI within 60 seconds, showing the request_uri stopped being valid when the Authorization Server said it would
  Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
  Fail the test if the first opening is registered after expires_in has already elapsed

**Summary (PT):**

Valide que a request_uri ainda é aceita dentro do período de validade que o Servidor de Autorização declarou e é rejeitada depois dela, mostrando que o expires_in declarado é honrado nas duas pontas.

[User Interaction] O testador abre o mesmo link de autorização duas vezes, cada vez pelo novo botão que a suíte apresenta. Na primeira abertura, deixe a tela carregar e não faça login, deixe-a como está. Na segunda abertura, que a suíte só oferece depois de anunciar que a request_uri expirou, apenas abra o link. O Servidor de Autorização tem que retornar um erro ao cliente. Cada abertura tem que acontecer dentro da janela que a suíte anuncia naquele passo, que é um quarto do expires_in declarado ou 60 segundos, o que for maior.

Este teste leva vários minutos, pois a suíte espera transcorrer o tempo de vida da request_uri que o Servidor de Autorização declarou.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide a resposta e salve o consentId
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Para fins deste teste, falhe o teste se expires_in for maior que 600 segundos, reportando o valor lido
  Aguarde até que metade do expires_in declarado tenha decorrido
  Redirecione o testador para o endpoint de autorização enviando a request_uri, e aguarde a primeira abertura
  Espere que não haja erro invalid_request_uri na URI de redirecionamento do cliente, mostrando que a request_uri ainda era aceita no momento em que o testador a abriu
  Aguarde até que expires_in tenha decorrido, e por pelo menos 60 segundos após a primeira abertura, para que uma rejeição tardia ainda possa ser avaliada em relação à validade declarada
  Redirecione o testador para o endpoint de autorização enviando a mesma request_uri, e aguarde a segunda abertura
  Espere um erro invalid_request_uri na URI de redirecionamento do cliente em até 60 segundos, mostrando que a request_uri deixou de ser válida quando o Servidor de Autorização disse que deixaria
  Falhe o teste se o testador não abrir um link dentro da janela anunciada, nomeando a abertura que faltou
  Falhe o teste se a primeira abertura for registrada depois de expires_in já ter decorrido

### fapi-br_minimum-validity_manual_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Manual - Conformance Suite

**Test Plan:** fapi-br_manual_test-plan_v2-2-1

**Summary (EN):**

Validate that the PAR endpoint returns an expires_in of at least 120 seconds and that a request_uri obtained under that minimum completes the journey.

[User Interaction] This test requires the tester to complete the journey normally, authenticating and authorising the Consent.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  Redirect the user to authorise the Consent sending the request_uri
  Validate the returned code and state
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is AUTHORISED
  Call the POST token endpoint sending grant_type as authorization_code and the received code
  Expect a 200 response - Validate that a valid access_token is returned

**Summary (PT):**

Valide que o endpoint PAR retorna um expires_in de pelo menos 120 segundos e que uma request_uri obtida sob esse mínimo completa a jornada.

[User Interaction] Este teste requer que o testador complete a jornada normalmente, autenticando e autorizando o Consentimento.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Redirecione o usuário para autorizar o Consentimento enviando a request_uri
  Valide o code e o state retornados
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento seja AUTHORISED
  Chame o endpoint POST de token enviando grant_type como authorization_code e o code recebido
  Espere uma resposta 200 - Valide que um access_token válido é retornado

### fapi-br_consumption-at-authentication_manual_test-module_v2-2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional FAPI-BR Tests - v2.2.1

**Plan Display Name:** FAPI-BR - v2.2.1 - Manual - Conformance Suite

**Test Plan:** fapi-br_manual_test-plan_v2-2-1

**Summary (EN):**

Validate that the request_uri is consumed from the submission of the user credentials, so a new authorization request with the same request_uri is rejected, even when the user did not authorise the consent.

[User Interaction] The tester opens the same authorization link twice, each time through the new button the suite presents. On the first opening, authenticate and stop on the consent screen, without clicking authorise or cancel. On the second opening, only open the link, and only after you have authenticated and reached the consent screen. The Authorization Server has to return an error to the client. Each opening has to happen within the window the suite announces at that step, which is a quarter of the declared expires_in or 60 seconds, whichever is greater.

  Validate the mTLS certificate
  Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
  Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
  Expect a 200 response - Save the access_token
  Call the POST consent endpoint resolved above
  Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
  Add the consentId to the authorization scope
  Call the POST PAR endpoint sending a signed request object
  Expect a 201 response - Validate the response and save the request_uri and the expires_in
  Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
  Redirect the tester to the authorization endpoint sending the request_uri, and wait for the first opening
  Call the GET consent endpoint with the saved consentId
  Expect a 200 response - Ensure the consent status is still AWAITING_AUTHORISATION, confirming the journey was not concluded so the rejection can be attributed to the authentication
  Redirect the tester to the authorization endpoint sending the same request_uri, and wait for the second opening
  Expect an invalid_request_uri error at the client redirect URI within 30 seconds, showing the credential submission consumed the request_uri and no new journey can start with it
  Fail the test if the tester does not open a link within the window announced, naming the opening that was missing
  Fail the test if no response reaches the client redirect URI within 30 seconds, reporting that this run cannot tell a server that failed to reject from a tester who opened the link before authenticating
  Fail the test if the second opening happens after expires_in has elapsed, since an expired request_uri cannot be told apart from a consumed one

**Summary (PT):**

Valide que a request_uri é consumida a partir do envio das credenciais do usuário, de modo que uma nova requisição de autorização com a mesma request_uri seja rejeitada, mesmo quando o usuário não autorizou o consentimento.

[User Interaction] O testador abre o mesmo link de autorização duas vezes, cada vez pelo novo botão que a suíte apresenta. Na primeira abertura, autentique e pare na tela de consentimento, sem clicar em autorizar ou cancelar. Na segunda abertura, apenas abra o link, e somente depois de ter autenticado e chegado à tela de consentimento. O Servidor de Autorização tem que retornar um erro ao cliente. Cada abertura tem que acontecer dentro da janela que a suíte anuncia naquele passo, que é um quarto do expires_in declarado ou 60 segundos, o que for maior.

  Valide o certificado mTLS
  Resolva o endpoint de consentimento a partir do diretório, usando a família de consentimentos de dados quando o participante a tem registrada e a família de consentimentos de pagamento caso contrário
  Chame o endpoint POST de token enviando grant_type como client_credentials e o scope correspondente à família resolvida
  Espere uma resposta 200 - Salve o access_token
  Chame o endpoint POST de consentimento resolvido acima
  Espere uma resposta 201 - Valide o status do consentimento como AWAITING_AUTHORISATION e salve o consentId
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Valide o status do consentimento como AWAITING_AUTHORISATION
  Adicione o consentId ao scope de autorização
  Chame o endpoint POST de PAR enviando um request object assinado
  Espere uma resposta 201 - Valide a resposta e salve a request_uri e o expires_in
  Valide que expires_in é de pelo menos 120 segundos, conforme exigido pela FAPI-BR v2.2.1 seção 5.1 item 17
  Redirecione o testador para o endpoint de autorização enviando a request_uri, e aguarde a primeira abertura
  Chame o endpoint GET de consentimento com o consentId salvo
  Espere uma resposta 200 - Garanta que o status do consentimento ainda seja AWAITING_AUTHORISATION, confirmando que a jornada não foi concluída, de modo que a rejeição possa ser atribuída à autenticação
  Redirecione o testador para o endpoint de autorização enviando a mesma request_uri, e aguarde a segunda abertura
  Espere um erro invalid_request_uri na URI de redirecionamento do cliente em até 30 segundos, mostrando que o envio das credenciais consumiu a request_uri e nenhuma nova jornada pode começar com ela
  Falhe o teste se o testador não abrir um link dentro da janela anunciada, nomeando a abertura que faltou
  Falhe o teste se nenhuma resposta chegar à URI de redirecionamento do cliente em até 30 segundos, reportando que esta execução não consegue distinguir um servidor que deixou de rejeitar de um testador que abriu o link antes de autenticar
  Falhe o teste se a segunda abertura acontecer depois de expires_in ter decorrido, já que uma request_uri expirada não pode ser distinguida de uma consumida
