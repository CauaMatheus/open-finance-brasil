# FVP-Enrollments-API-v2.3.0-Payments-Open-FVP

Fonte: `wiki/uploads/db41194a1793ea6efe47ebb7864c0217/FVP-Enrollments-API-v2.3.0-Payments-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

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
