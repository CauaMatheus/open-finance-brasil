# FVP-Credit-Portability-API-v1.1.0-Personal-Open-FVP

Fonte: `wiki/uploads/355c31d0f580b5295cc0b19c35d54928/FVP-Credit-Portability-API-v1.1.0-Personal-Open-FVP.xlsx`

## Catalog

| Production Tests - FVP |  |  |  |  |  |  |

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
