# CS-Personal-Credit-Portability-v1.1.0

Fonte: `wiki/uploads/1b577844350c44e7fefe22865fbb3ad3/CS-Personal-Credit-Portability-v1.1.0.xlsx`

## Catalog

| Credit Portability API - Version 1 |  |  |  |  |  |  |

### credit-portability_api_portability-payment_core_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** credit-portability_alphanumeric-cnpj_test-plan

**Summary (EN):**

Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

Ensure that the portability request is successfully created by the proposing institution using an alphanumeric CNPJ (containing letters and numbers).

The proposing institution's companyCnpj (an alphanumeric CNPJ) is sent by the test itself and does not require any configuration. Requires the user to hold at least one contract of type CREDITO_PESSOAL_CLEAN with isEligible = TRUE and status = DISPONIVEL.

  Perform a DCR on the provided authorization server
  Expect a successful registration which should also grant all Credit Operations scopes
  Call POST /consents with the Credit Operations permission group(s)
  Expect 201 - Validate response and ensure status is AWAITING_AUTHORISATION
  Redirect the user to authorize the consent
  Call GET /consents/{consentId} - Expect 200, validate response and ensure status is AUTHORISED
  Call GET Loans Contracts - Expect 200, retrieve all contractIds where productSubType is CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until finding one with status DISPONIVEL and isEligible TRUE - Expect 200
  Call GET Loans Contracts/{contractId} - Expect 200, retrieve instalmentPeriodicity [2]
  Call GET Loans Contracts/{contractId}/scheduled-instalments - Expect 200, retrieve dueInstalments [3]
  Call GET Loans Contracts/{contractId}/payments - Expect 200, retrieve contractOutstandingBalance [4]
  Call POST /portabilities with data.institution.creditor.companyCnpj = companyCnpj [1], instalmentPeriodicity = instalmentPeriodicity [2], contractAmount = contractOutstandingBalance [4], proposedContract.totalNumberOfInstalments = dueInstalments [3], institution.proposing.companyCnpj = a fixed alphanumeric CNPJ sent by the test
  Expect 202 - Validate response per spec (portabilityId and creationDateTime)
  Call GET /portabilities/{portabilityId} - Expect 200, validate response and ensure the proponent companyCnpj is in CNPJ format containing letters and numbers
  Delete the registered client

**Summary (PT):**

Usando um Software Statement do Open Finance Brasil - org CNPJ Test, registre um novo client no servidor de autorização alvo e realize um fluxo de autorização. Note que este teste sobrescreve o valor 'alias' na configuração, então você pode ver seu teste sendo interrompido se outros usuários estiverem testando.

Garanta que a requisição de portabilidade seja criada com êxito pela instituição proponente usando um CNPJ alfanumérico (contendo letras e números).

O companyCnpj da instituição proponente (um CNPJ alfanumérico) é enviado pelo próprio teste e não requer nenhuma configuração. Requer que o usuário possua pelo menos um contrato do tipo CREDITO_PESSOAL_CLEAN com isEligible = TRUE e status = DISPONIVEL.

  [EN] Perform a DCR on the provided authorization server
  [EN] Expect a successful registration which should also grant all Credit Operations scopes
  Chame o POST /consents com o(s) grupo(s) de permissões de Credit Operations
  Espere 201 - Valide a resposta e garanta que o status é AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame GET /consents/{consentId} - Espere 200, valide a resposta e garanta que o status é AUTHORISED
  Chame GET Loans Contracts - Espere 200, recupere todos os contractIds onde productSubType é CREDITO_PESSOAL_SEM_CONSIGNACAO e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible TRUE - Espere 200
  Chame GET Loans Contracts/{contractId} - Espere 200, recupere instalmentPeriodicity [2]
  Chame GET Loans Contracts/{contractId}/scheduled-instalments - Espere 200, recupere dueInstalments [3]
  Chame GET Loans Contracts/{contractId}/payments - Espere 200, recupere contractOutstandingBalance [4]
  Chame POST /portabilities com data.institution.creditor.companyCnpj = companyCnpj [1], instalmentPeriodicity = instalmentPeriodicity [2], contractAmount = contractOutstandingBalance [4], proposedContract.totalNumberOfInstalments = dueInstalments [3], institution.proposing.companyCnpj = um CNPJ alfanumérico fixo enviado pelo teste
  Espere 202 - Valide a resposta conforme a especificação (portabilityId e creationDateTime)
  Chame GET /portabilities/{portabilityId} - Espere 200, valide a resposta e garanta que o companyCnpj do proponente esteja no formato CNPJ contendo letras e números
  Apague o client registrado

### credit-portability_api_accepted-settlement_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request reaches status ACCEPTED_SETTLEMENT_IN_PROGRESS.

  Ensure that an unsecured personal credit portability request successfully reaches status ACCEPTED_SETTLEMENT_IN_PROGRESS after the portability is created.

Preconditions

  The system will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Retrieve created portability
    Call the GET for 10 minutes while the portability status is status = RECEIVED or PENDING
    The final state of the portability at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_IN_PROGRESS

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request reaches status ACCEPTED_SETTLEMENT_IN_PROGRESS.

  [EN] Ensure that an unsecured personal credit portability request successfully reaches status ACCEPTED_SETTLEMENT_IN_PROGRESS after the portability is created.

[EN] Preconditions

  [EN] The system will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    [EN] The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Retrieve created portability
    [EN] Call the GET for 10 minutes while the portability status is status = RECEIVED or PENDING
    [EN] The final state of the portability at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_IN_PROGRESS

### credit-portability_api_cancelled-portability_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request reaches status CANCELLED.

  Ensure that an unsecured personal credit portability request is cancelled by the user and reaches status CANCELLED with reason CANCELADO_PELO_CLIENTE.

Preconditions

  The system will poll for 10 minutes, waiting for the portability status transition to CANCELLED.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Cancel portability request
    Cancel the portability while the status is still RECEIVED or PENDING.

  Request body:

    rejectedBy = USUARIO
    reason.type = CANCELADO_PELO_CLIENTE

    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    status_code = 200

11. Retrieve cancelled portability
    Call the GET for 10 minutes while the portability status is status = RECEIVED or PENDING
    The final state of the portability at this step must be status = CANCELLED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = CANCELLED
    statusReason.reasonType = CANCELADO_PELO_CLIENTE
    rejection.rejectedBy = USUARIO
    rejection.reason.type = CANCELADO_PELO_CLIENTE

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request reaches status CANCELLED.

  [EN] Ensure that an unsecured personal credit portability request is cancelled by the user and reaches status CANCELLED with reason CANCELADO_PELO_CLIENTE.

[EN] Preconditions

  [EN] The system will poll for 10 minutes, waiting for the portability status transition to CANCELLED.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    [EN] The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Cancel portability request
    [EN] Cancel the portability while the status is still RECEIVED or PENDING.

  [EN] Request body:

    [EN] rejectedBy = USUARIO
    [EN] reason.type = CANCELADO_PELO_CLIENTE

    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] status_code = 200

[EN] 11. Retrieve cancelled portability
    [EN] Call the GET for 10 minutes while the portability status is status = RECEIVED or PENDING
    [EN] The final state of the portability at this step must be status = CANCELLED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = CANCELLED
    [EN] statusReason.reasonType = CANCELADO_PELO_CLIENTE
    [EN] rejection.rejectedBy = USUARIO
    [EN] rejection.reason.type = CANCELADO_PELO_CLIENTE

### credit-portability_api_contract-term_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request is accepted when the proposed term is less than the original contract term.

  Ensure that an unsecured personal credit portability request is successfully created when the proposed totalNumberOfInstalments is less than the dueInstalments of the original contract.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request with a term shorter than the original
    The totalNumberOfInstalments field must be sent with a value lower than the dueInstalments of the original contract.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments < dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request is accepted when the proposed term is less than the original contract term.

  [EN] Ensure that an unsecured personal credit portability request is successfully created when the proposed totalNumberOfInstalments is less than the dueInstalments of the original contract.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    [EN] The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request with a term shorter than the original
    [EN] The totalNumberOfInstalments field must be sent with a value lower than the dueInstalments of the original contract.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments < dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

### credit-portability_api_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request is created successfully.

  Ensure that an unsecured personal credit portability request is created successfully, returning HTTP 202 after the POST /portabilities.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link on the /warranties endpoint
  At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request is created successfully.

  [EN] Ensure that an unsecured personal credit portability request is created successfully, returning HTTP 202 after the POST /portabilities.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link on the /warranties endpoint
  [EN] At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    [EN] The contract without a warranty must be the same one that will be used to start the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

### credit-portability_api_expired-consent_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request cannot be created with an expired consent.

  Ensure that the POST /portabilities endpoint rejects the request with HTTP 401 when the token used is associated with an expired consent.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link on the /warranties endpoint
  At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent with a 5-minute expiration
    The consent must be created with expirationDateTime set to 5 minutes in the future.

  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user cpf
    loggedUser.document.rel = "CPF"
    expirationDateTime = now + 5 minutes

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION

  Store:

    consentId
    token associated with the consent

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Wait for consent expiration via polling
    Call GET /consents every 30 seconds for up to 6 minutes until the consent status is REJECTED.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = REJECTED

10. Attempt to create portability with the expired consent token
    Use the token associated with the expired consent to attempt to create the portability.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    Authorization = expired consent token

    POST /portabilities

  Expected result:

    HTTP Status = 401

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request cannot be created with an expired consent.

  [EN] Ensure that the POST /portabilities endpoint rejects the request with HTTP 401 when the token used is associated with an expired consent.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link on the /warranties endpoint
  [EN] At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent with a 5-minute expiration
    [EN] The consent must be created with expirationDateTime set to 5 minutes in the future.

  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user cpf
    [EN] loggedUser.document.rel = "CPF"
    [EN] expirationDateTime = now + 5 minutes

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION

  [EN] Store:

    [EN] consentId
    [EN] token associated with the consent

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Wait for consent expiration via polling
    [EN] Call GET /consents every 30 seconds for up to 6 minutes until the consent status is REJECTED.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = REJECTED

[EN] 10. Attempt to create portability with the expired consent token
    [EN] Use the token associated with the expired consent to attempt to create the portability.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] Authorization = expired consent token

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 401

### credit-portability_api_invalid-consent_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that the portability endpoints cannot be called with a permission different than Loans.

  Ensure that all portabilities API endpoints reject requests made with tokens associated with consents that do not have the Loans (Credit Operations) permission.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link on the /warranties endpoint
  At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent with Credit Operations permission
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200

  Store:

    All contracts without warranties

5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj
    instalmentPeriodicity
    dueInstalments
    contractOutstandingBalance
    portabilityId (created earlier for the validations below)

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability with the correct permission to obtain portabilityId
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Create consent with Customers permissions (without Loans)
    Create a consent with Customer Personal or Customer Business permissions, without the Loans permission.

  Request body:

    permissions = ["CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ"]

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION

  Store:

    consentIdCustomer
    tokenCustomer
    clientCredentialsToken

11. Authorize Customers consent
    GET /consents/{consentIdCustomer}

  Expected result:

    status_code = 200
    status = AUTHORISED

12. Validate error on GET /portability-eligibility with Customers token
    Use the token associated with the consent with Customers permissions.

  Permission groups:

    Authorization = tokenCustomer

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    HTTP Status = 403

13. Validate error on POST /portabilities with Customers token
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    Authorization = tokenCustomer

    POST /portabilities

  Expected result:

    HTTP Status = 403

14. Validate error on GET /portabilities/{portabilityId} with Customers client_credentials
    Use the client_credentials token used to create the Customers consent.

  Permission groups:

    Authorization = clientCredentialsToken

    GET /portabilities/{portabilityId}

  Expected result:

    HTTP Status = 403

15. Validate error on PATCH /portabilities/{portabilityId}/cancel with Customers client_credentials
  Permission groups:

    Authorization = clientCredentialsToken

    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    HTTP Status = 403

16. Validate error on GET /portabilities/{portabilityId}/account-data with Customers client_credentials
  Permission groups:

    Authorization = clientCredentialsToken

    GET /portabilities/{portabilityId}/account-data

  Expected result:

    HTTP Status = 403

17. Validate error on POST /portabilities/{portabilityId}/payment with Customers client_credentials
  Permission groups:

    Authorization = clientCredentialsToken

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 403

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that the portability endpoints cannot be called with a permission different than Loans.

  [EN] Ensure that all portabilities API endpoints reject requests made with tokens associated with consents that do not have the Loans (Credit Operations) permission.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link on the /warranties endpoint
  [EN] At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent with Credit Operations permission
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Fetch a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj
    [EN] instalmentPeriodicity
    [EN] dueInstalments
    [EN] contractOutstandingBalance
    [EN] portabilityId (created earlier for the validations below)

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability with the correct permission to obtain portabilityId
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Create consent with Customers permissions (without Loans)
    [EN] Create a consent with Customer Personal or Customer Business permissions, without the Loans permission.

  [EN] Request body:

    [EN] permissions = ["CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ"]

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION

  [EN] Store:

    [EN] consentIdCustomer
    [EN] tokenCustomer
    [EN] clientCredentialsToken

[EN] 11. Authorize Customers consent
    GET /consents/{consentIdCustomer}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 12. Validate error on GET /portability-eligibility with Customers token
    [EN] Use the token associated with the consent with Customers permissions.

  [EN] Permission groups:

    [EN] Authorization = tokenCustomer

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] HTTP Status = 403

[EN] 13. Validate error on POST /portabilities with Customers token
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] Authorization = tokenCustomer

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 403

[EN] 14. Validate error on GET /portabilities/{portabilityId} with Customers client_credentials
    [EN] Use the client_credentials token used to create the Customers consent.

  [EN] Permission groups:

    [EN] Authorization = clientCredentialsToken

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] HTTP Status = 403

[EN] 15. Validate error on PATCH /portabilities/{portabilityId}/cancel with Customers client_credentials
  [EN] Permission groups:

    [EN] Authorization = clientCredentialsToken

    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] HTTP Status = 403

[EN] 16. Validate error on GET /portabilities/{portabilityId}/account-data with Customers client_credentials
  [EN] Permission groups:

    [EN] Authorization = clientCredentialsToken

    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] HTTP Status = 403

[EN] 17. Validate error on POST /portabilities/{portabilityId}/payment with Customers client_credentials
  [EN] Permission groups:

    [EN] Authorization = clientCredentialsToken

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 403

### credit-portability_api_invalid-contract-terms_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request is rejected when the proposed contract terms are invalid.

  Ensure that the POST /portabilities endpoint returns HTTP 422 for the CAMPO_INCONSISTENTE, PERIODICIDADE_INVALIDA, PRAZO_ACIMA_LIMITE and NAO_INFORMADO scenarios.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty on the /warranties endpoint
  At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Validate CAMPO_INCONSISTENTE error — creditor CNPJ different from the original
    Send the companyCnpj different from the one returned by the loans API.

  Request body:

    institution.creditor.companyCnpj ≠ companyCnpj of the original contract
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = CAMPO_INCONSISTENTE

10. Validate PERIODICIDADE_INVALIDA error — periodicity different from the original
    Send instalmentPeriodicity different from the periodicity of the original contract.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity ≠ instalmentPeriodicity of the original contract
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = PERIODICIDADE_INVALIDA

11. Validate PRAZO_ACIMA_LIMITE error — term greater than the original
    Send totalNumberOfInstalments greater than the dueInstalments of the original contract.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments > dueInstalments of the original contract
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = PRAZO_ACIMA_LIMITE

12. Validate NAO_INFORMADO error — contractAmount greater than the outstanding balance
    Send contractAmount greater than the contractOutstandingBalance of the original contract.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount > contractOutstandingBalance of the original contract

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = NAO_INFORMADO

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request is rejected when the proposed contract terms are invalid.

  [EN] Ensure that the POST /portabilities endpoint returns HTTP 422 for the CAMPO_INCONSISTENTE, PERIODICIDADE_INVALIDA, PRAZO_ACIMA_LIMITE and NAO_INFORMADO scenarios.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty on the /warranties endpoint
  [EN] At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Validate CAMPO_INCONSISTENTE error — creditor CNPJ different from the original
    [EN] Send the companyCnpj different from the one returned by the loans API.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj ≠ companyCnpj of the original contract
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = CAMPO_INCONSISTENTE

[EN] 10. Validate PERIODICIDADE_INVALIDA error — periodicity different from the original
    [EN] Send instalmentPeriodicity different from the periodicity of the original contract.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity ≠ instalmentPeriodicity of the original contract
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = PERIODICIDADE_INVALIDA

[EN] 11. Validate PRAZO_ACIMA_LIMITE error — term greater than the original
    [EN] Send totalNumberOfInstalments greater than the dueInstalments of the original contract.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments > dueInstalments of the original contract
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = PRAZO_ACIMA_LIMITE

[EN] 12. Validate NAO_INFORMADO error — contractAmount greater than the outstanding balance
    [EN] Send contractAmount greater than the contractOutstandingBalance of the original contract.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount > contractOutstandingBalance of the original contract

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = NAO_INFORMADO

### credit-portability_api_invalid-status_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request is rejected when the contract has status EM_ANDAMENTO or is not eligible.

  Ensure that the POST /portabilities endpoint returns HTTP 422 with the errors EM_ANDAMENTO and CONTRATO_NAO_ELEGIVEL when the contract already has a portability in progress or is not eligible for portability.

Preconditions

  This test requires the user to have at least two contracts of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  One contract with portability-eligibility status=EM_ANDAMENTO and isEligible=TRUE
  Another contract with isEligible=FALSE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve contract with status EM_ANDAMENTO and isEligible=TRUE
    Iterate through the contracts until finding one with status=EM_ANDAMENTO and isEligible=TRUE.

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    isEligible = TRUE
    status = EM_ANDAMENTO

  Store:

    contractIdEmAndamento
    companyCnpj

6. Retrieve details of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity

7. Retrieve scheduled instalments of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Validate EM_ANDAMENTO error when attempting to create portability
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = EM_ANDAMENTO

10. Retrieve contract with isEligible=FALSE
    Iterate through the contracts until finding one with isEligible=FALSE.

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    isEligible = FALSE

  Store:

    contractIdInelegivel

11. Retrieve details of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

12. Retrieve scheduled instalments of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

13. Retrieve payment information of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

14. Validate CONTRATO_NAO_ELEGIVEL error when attempting to create portability
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = CONTRATO_NAO_ELEGIVEL

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request is rejected when the contract has status EM_ANDAMENTO or is not eligible.

  [EN] Ensure that the POST /portabilities endpoint returns HTTP 422 with the errors EM_ANDAMENTO and CONTRATO_NAO_ELEGIVEL when the contract already has a portability in progress or is not eligible for portability.

[EN] Preconditions

  [EN] This test requires the user to have at least two contracts of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] One contract with portability-eligibility status=EM_ANDAMENTO and isEligible=TRUE
  [EN] Another contract with isEligible=FALSE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve contract with status EM_ANDAMENTO and isEligible=TRUE
    [EN] Iterate through the contracts until finding one with status=EM_ANDAMENTO and isEligible=TRUE.

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] isEligible = TRUE
    [EN] status = EM_ANDAMENTO

  [EN] Store:

    [EN] contractIdEmAndamento
    [EN] companyCnpj

[EN] 6. Retrieve details of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity

[EN] 7. Retrieve scheduled instalments of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information of the EM_ANDAMENTO contract
    GET /loans/contracts/{contractIdEmAndamento}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Validate EM_ANDAMENTO error when attempting to create portability
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = EM_ANDAMENTO

[EN] 10. Retrieve contract with isEligible=FALSE
    [EN] Iterate through the contracts until finding one with isEligible=FALSE.

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] isEligible = FALSE

  [EN] Store:

    [EN] contractIdInelegivel

[EN] 11. Retrieve details of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 12. Retrieve scheduled instalments of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 13. Retrieve payment information of the ineligible contract
    GET /loans/contracts/{contractIdInelegivel}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 14. Validate CONTRATO_NAO_ELEGIVEL error when attempting to create portability
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = CONTRATO_NAO_ELEGIVEL

### credit-portability_api_invalid-token_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that the portability endpoints cannot be called with the incorrect grant type.

  Ensure that all portability API endpoints reject requests made with the wrong grant type, validating that endpoints requiring authorization_code reject client_credentials and vice versa.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty on the /warranties endpoint
  At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200

  Store:

    All contracts without warranties

5. Validate error on GET /portability-eligibility with client_credentials token
    The /portability-eligibility endpoint requires authorization_code. Sending with client_credentials must be rejected.

  Permission groups:

    Authorization = token with client_credentials grant

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    HTTP Status = 401 or 403

6. Retrieve eligible contract with the correct authorization_code token
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

7. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

8. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

9. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

10. Validate error on POST /portabilities with client_credentials token
    The POST /portabilities endpoint requires authorization_code. Sending with client_credentials must be rejected.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    Authorization = token with client_credentials grant

    POST /portabilities

  Expected result:

    HTTP Status = 401 or 403

11. Create portability with the correct authorization_code token
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    Authorization = token with authorization_code grant

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

12. Validate error on GET /portabilities/{portabilityId} with authorization_code token
    The GET /portabilities/{portabilityId} endpoint requires client_credentials. Sending with authorization_code must be rejected.

  Permission groups:

    Authorization = token with authorization_code grant

    GET /portabilities/{portabilityId}

  Expected result:

    HTTP Status = 401 or 403

13. Validate error on PATCH /portabilities/{portabilityId}/cancel with authorization_code token
  Permission groups:

    Authorization = token with authorization_code grant

    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    HTTP Status = 401 or 403

14. Validate error on GET /portabilities/{portabilityId}/account-data with authorization_code token
  Permission groups:

    Authorization = token with authorization_code grant

    GET /portabilities/{portabilityId}/account-data

  Expected result:

    HTTP Status = 401 or 403

15. Validate error on POST /portabilities/{portabilityId}/payment with authorization_code token
  Permission groups:

    Authorization = token with authorization_code grant

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 401 or 403

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that the portability endpoints cannot be called with the incorrect grant type.

  [EN] Ensure that all portability API endpoints reject requests made with the wrong grant type, validating that endpoints requiring authorization_code reject client_credentials and vice versa.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty on the /warranties endpoint
  [EN] At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Validate error on GET /portability-eligibility with client_credentials token
    [EN] The /portability-eligibility endpoint requires authorization_code. Sending with client_credentials must be rejected.

  [EN] Permission groups:

    Authorization = token com grant client_credentials

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

[EN] 6. Retrieve eligible contract with the correct authorization_code token
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 7. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 8. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 9. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 10. Validate error on POST /portabilities with client_credentials token
    [EN] The POST /portabilities endpoint requires authorization_code. Sending with client_credentials must be rejected.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    Authorization = token com grant client_credentials

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

[EN] 11. Create portability with the correct authorization_code token
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    Authorization = token com grant authorization_code

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 12. Validate error on GET /portabilities/{portabilityId} with authorization_code token
    [EN] The GET /portabilities/{portabilityId} endpoint requires client_credentials. Sending with authorization_code must be rejected.

  [EN] Permission groups:

    Authorization = token com grant authorization_code

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

[EN] 13. Validate error on PATCH /portabilities/{portabilityId}/cancel with authorization_code token
  [EN] Permission groups:

    Authorization = token com grant authorization_code

    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

[EN] 14. Validate error on GET /portabilities/{portabilityId}/account-data with authorization_code token
  [EN] Permission groups:

    Authorization = token com grant authorization_code

    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

[EN] 15. Validate error on POST /portabilities/{portabilityId}/payment with authorization_code token
  [EN] Permission groups:

    Authorization = token com grant authorization_code

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 401 or 403

### credit-portability_api_negative_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request is rejected when required parameters are missing or sent incorrectly.

  Ensure the POST /portabilities endpoint returns HTTP 422 with the SEM_EVIDENCIA_ASSINATURA code when the digitalSignatureProof field is not sent in the request.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Validate SEM_EVIDENCIA_ASSINATURA error — digitalSignatureProof missing
    Send the payload without the data/proposedContract/digitalSignatureProof field.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    proposedContract.digitalSignatureProof = not provided

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = SEM_EVIDENCIA_ASSINATURA

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request is rejected when required parameters are missing or sent incorrectly.

  [EN] Ensure the POST /portabilities endpoint returns HTTP 422 with the SEM_EVIDENCIA_ASSINATURA code when the digitalSignatureProof field is not sent in the request.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Validate SEM_EVIDENCIA_ASSINATURA error — digitalSignatureProof missing
    [EN] Send the payload without the data/proposedContract/digitalSignatureProof field.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] proposedContract.digitalSignatureProof = not provided

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = SEM_EVIDENCIA_ASSINATURA

### credit-portability_api_portability-idempotency_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that the POST /portabilities endpoint honours idempotency through the x-idempotency-key.

  Ensure that the same idempotency key with the same payload returns the original response, and that the same key with a different payload is rejected with the ERRO_IDEMPOTENCIA code.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request with x-idempotency-key
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    x-idempotency-key = chaveIdempotencia

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId
    chaveIdempotencia

10. Repeat the call with the same key and the same payload
    Reuse exactly the same x-idempotency-key and the same payload from the previous step.

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    x-idempotency-key = chaveIdempotencia (same as the previous step)

    POST /portabilities

  Expected result:

    HTTP Status = 202
    portabilityId = portabilityId (same as the original response)

11. Repeat the call with the same key and a different payload
    Reuse the same x-idempotency-key but with a different payload (e.g. a different contractAmount).

  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount ≠ original contractOutstandingBalance
    x-idempotency-key = chaveIdempotencia (same as the previous steps)

    POST /portabilities

  Expected result:

    HTTP Status = 422
    errors[0].code = ERRO_IDEMPOTENCIA

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that the POST /portabilities endpoint honours idempotency through the x-idempotency-key.

  [EN] Ensure that the same idempotency key with the same payload returns the original response, and that the same key with a different payload is rejected with the ERRO_IDEMPOTENCIA code.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request with x-idempotency-key
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] x-idempotency-key = chaveIdempotencia

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId
    [EN] chaveIdempotencia

[EN] 10. Repeat the call with the same key and the same payload
    [EN] Reuse exactly the same x-idempotency-key and the same payload from the previous step.

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] x-idempotency-key = chaveIdempotencia (same as the previous step)

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202
    [EN] portabilityId = portabilityId (same as the original response)

[EN] 11. Repeat the call with the same key and a different payload
    [EN] Reuse the same x-idempotency-key but with a different payload (e.g. a different contractAmount).

  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount ≠ original contractOutstandingBalance
    [EN] x-idempotency-key = chaveIdempotencia (same as the previous steps)

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = ERRO_IDEMPOTENCIA

### credit-portability_api_portability-invalid-payment_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request reaches the PAYMENT_ISSUE status when a payment discrepancy is identified by the creditor institution.

  Ensure that, when a payment is informed with a value lower than the contract's outstanding balance, the portability transitions to the PAYMENT_ISSUE status after the creditor identifies the inconsistency.

Preconditions

  The system will poll for 10 minutes waiting for the status transitions: ACCEPTED_SETTLEMENT_IN_PROGRESS → ACCEPTED_SETTLEMENT_COMPLETED → PAYMENT_ISSUE.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize the consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Fetch available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Wait for the portability to reach ACCEPTED_SETTLEMENT_IN_PROGRESS
    Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    The final state in this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_IN_PROGRESS

11. Fetch bank data for settlement
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    status_code = 200

  Store:

    ispb
    branchCode
    hasFinancialAgent

12. Inform a payment with a value lower than the outstanding balance
    Send a paymentAmount lower than the contractOutstandingBalance to simulate a payment discrepancy.

  Request body:

    paymentAmount < contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 202

13. Wait for the transition to ACCEPTED_SETTLEMENT_COMPLETED
    Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    The final state in this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_COMPLETED

14. Wait for the transition to PAYMENT_ISSUE
    Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_COMPLETED
    The final state in this step must be status = PAYMENT_ISSUE

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = PAYMENT_ISSUE

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request reaches the PAYMENT_ISSUE status when a payment discrepancy is identified by the creditor institution.

  [EN] Ensure that, when a payment is informed with a value lower than the contract's outstanding balance, the portability transitions to the PAYMENT_ISSUE status after the creditor identifies the inconsistency.

[EN] Preconditions

  [EN] The system will poll for 10 minutes waiting for the status transitions: ACCEPTED_SETTLEMENT_IN_PROGRESS → ACCEPTED_SETTLEMENT_COMPLETED → PAYMENT_ISSUE.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    Redirecione o usuário para autorizar o consentimento.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Fetch available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Fetch warranties of each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Find a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Fetch details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Fetch scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Fetch payments information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Wait for the portability to reach ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    [EN] The final state in this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_IN_PROGRESS

[EN] 11. Fetch bank data for settlement
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] ispb
    [EN] branchCode
    [EN] hasFinancialAgent

[EN] 12. Inform a payment with a value lower than the outstanding balance
    [EN] Send a paymentAmount lower than the contractOutstandingBalance to simulate a payment discrepancy.

  [EN] Request body:

    [EN] paymentAmount < contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 202

[EN] 13. Wait for the transition to ACCEPTED_SETTLEMENT_COMPLETED
    [EN] Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] The final state in this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_COMPLETED

[EN] 14. Wait for the transition to PAYMENT_ISSUE
    [EN] Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_COMPLETED
    [EN] The final state in this step must be status = PAYMENT_ISSUE

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = PAYMENT_ISSUE

### credit-portability_api_portability-patch-unhappy_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request cannot be canceled once it reaches the ACCEPTED_SETTLEMENT_COMPLETED status.

  Ensure that the PATCH /portabilities/{portabilityId}/cancel endpoint returns HTTP 422 when the portability has already reached the ACCEPTED_SETTLEMENT_COMPLETED status, since cancellation is only allowed up to the settlement stage.

Preconditions

  The system will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link in the /warranties endpoint
  At least one eligible and available contract in the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Wait for the portability to reach ACCEPTED_SETTLEMENT_IN_PROGRESS
    Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    The final state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_IN_PROGRESS

11. Retrieve bank data for settlement
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    status_code = 200

  Store:

    ispb
    branchCode
    hasFinancialAgent

12. Inform contract settlement
  Request body:

    paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 202

13. Wait for the portability to reach ACCEPTED_SETTLEMENT_COMPLETED
    Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    The final state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_COMPLETED

14. Attempt to cancel the portability after ACCEPTED_SETTLEMENT_COMPLETED
    Cancellation is not allowed after the settlement stage. The request must be rejected.

    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    HTTP Status = 422
    errors[0].code = CANCELAMENTO_NAO_EFETUADO

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request cannot be canceled once it reaches the ACCEPTED_SETTLEMENT_COMPLETED status.

  [EN] Ensure that the PATCH /portabilities/{portabilityId}/cancel endpoint returns HTTP 422 when the portability has already reached the ACCEPTED_SETTLEMENT_COMPLETED status, since cancellation is only allowed up to the settlement stage.

[EN] Preconditions

  [EN] The system will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link in the /warranties endpoint
  [EN] At least one eligible and available contract in the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Wait for the portability to reach ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    [EN] The final state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_IN_PROGRESS

[EN] 11. Retrieve bank data for settlement
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] ispb
    [EN] branchCode
    [EN] hasFinancialAgent

[EN] 12. Inform contract settlement
  [EN] Request body:

    [EN] paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 202

[EN] 13. Wait for the portability to reach ACCEPTED_SETTLEMENT_COMPLETED
    [EN] Call the GET for 10 minutes while the status is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] The final state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_COMPLETED

[EN] 14. Attempt to cancel the portability after ACCEPTED_SETTLEMENT_COMPLETED
    [EN] Cancellation is not allowed after the settlement stage. The request must be rejected.

    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] HTTP Status = 422
    [EN] errors[0].code = CANCELAMENTO_NAO_EFETUADO

### credit-portability_api_portability-payment_core_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that an unsecured portability successfully completes after settlement.

  Ensure that an unsecured personal credit portability request successfully reaches the 'PORTABILITY_COMPLETED' status after the settlement payment.

Preconditions

  The system will poll for 10 minutes, waiting for the portability status transition first to ACCEPTED_SETTLEMENT_IN_PROGRESS and finally to PORTABILITY_COMPLETED.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty link in the /warranties endpoint
  At least one eligible and available contract in the /portability-eligibility endpoint Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    The contract without a warranty must be the same one used to initiate the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve the Details of the Contract eligible for portability
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve Scheduled Instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve Payment Information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create Portability Request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Retrieve the created portability
    Call the GET for 10 minutes while the contract state is status = RECEIVED or PENDING
    The final contract state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_IN_PROGRESS

11. Retrieve details to settle the contract via STR
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    status_code = 200

  Store:

    ispb
    branchCode
    hasFinancialAgent

12. Inform contract settlement
  Request body:

    paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 202

13. Retrieve portability
    Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    The final contract state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_COMPLETED

14. Retrieve portability
    Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_COMPLETED
    The final contract state at this step must be status = PORTABILITY_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = PORTABILITY_COMPLETED
    loanSettlementInstruction.settlementDateTime = present
    loanSettlementInstruction.settlementAmount.amount = present
    loanSettlementInstruction.settlementAmount.currency = present
    loanSettlementInstruction.transactionId = present

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that an unsecured portability successfully completes after settlement.

  [EN] Ensure that an unsecured personal credit portability request successfully reaches the 'PORTABILITY_COMPLETED' status after the settlement payment.

[EN] Preconditions

  [EN] The system will poll for 10 minutes, waiting for the portability status transition first to ACCEPTED_SETTLEMENT_IN_PROGRESS and finally to PORTABILITY_COMPLETED.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty link in the /warranties endpoint
  [EN] At least one eligible and available contract in the /portability-eligibility endpoint Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    [EN] The contract without a warranty must be the same one used to initiate the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve the Details of the Contract eligible for portability
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve Scheduled Instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve Payment Information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create Portability Request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Retrieve the created portability
    [EN] Call the GET for 10 minutes while the contract state is status = RECEIVED or PENDING
    [EN] The final contract state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_IN_PROGRESS

[EN] 11. Retrieve details to settle the contract via STR
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] ispb
    [EN] branchCode
    [EN] hasFinancialAgent

[EN] 12. Inform contract settlement
  [EN] Request body:

    [EN] paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 202

[EN] 13. Retrieve portability
    [EN] Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] The final contract state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_COMPLETED

[EN] 14. Retrieve portability
    [EN] Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_COMPLETED
    [EN] The final contract state at this step must be status = PORTABILITY_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = PORTABILITY_COMPLETED
    [EN] loanSettlementInstruction.settlementDateTime = present
    [EN] loanSettlementInstruction.settlementAmount.amount = present
    [EN] loanSettlementInstruction.settlementAmount.currency = present
    [EN] loanSettlementInstruction.transactionId = present

### credit-portability_api_portability-with_warranty_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability with a warranty successfully completes after settlement.

  Ensure that a portability request with a warranty successfully reaches the 'PORTABILITY_COMPLETED' status after the settlement payment.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract linked to a warranty in the /warranties endpoint
  At least one eligible and available contract in the /portability-eligibility endpoint Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
    The consent must be created with the required permissions.
    The consent must be authorized before initiating the portability.

  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

  Request:

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    The contract with a warranty must be the same one used to initiate the portability.

    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    The contract with a warranty must be the same one used to initiate the portability.

    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts with warranties

  Store:

    All contracts with warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve the Details of the Contract eligible for portability
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve Scheduled Instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve Payment Information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create Portability Request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Retrieve the created portability
    Call the GET for 10 minutes while the contract state is status = RECEIVED or PENDING
    The final contract state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_IN_PROGRESS

11. Retrieve details for payment
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    status_code = 200

  Store:

    ispb
    branchCode
    hasFinancialAgent

12. Inform contract settlement
  Request body:

    paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 202

13. Retrieve portability
    Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    The final contract state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = ACCEPTED_SETTLEMENT_COMPLETED

14. Retrieve portability
    Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_COMPLETED
    The final contract state at this step must be status = PORTABILITY_COMPLETED

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = PORTABILITY_COMPLETED
    loanSettlementInstruction.settlementDateTime = present
    loanSettlementInstruction.settlementAmount.amount = present
    loanSettlementInstruction.settlementAmount.currency = present
    loanSettlementInstruction.transactionId = present

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability with a warranty successfully completes after settlement.

  [EN] Ensure that a portability request with a warranty successfully reaches the 'PORTABILITY_COMPLETED' status after the settlement payment.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract linked to a warranty in the /warranties endpoint
  [EN] At least one eligible and available contract in the /portability-eligibility endpoint Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
    [EN] The consent must be created with the required permissions.
    [EN] The consent must be authorized before initiating the portability.

  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

  [EN] Request:

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    [EN] The contract with a warranty must be the same one used to initiate the portability.

    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    [EN] The contract with a warranty must be the same one used to initiate the portability.

    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts with warranties

  [EN] Store:

    [EN] All contracts with warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve the Details of the Contract eligible for portability
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve Scheduled Instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve Payment Information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create Portability Request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Retrieve the created portability
    [EN] Call the GET for 10 minutes while the contract state is status = RECEIVED or PENDING
    [EN] The final contract state at this step must be status = ACCEPTED_SETTLEMENT_IN_PROGRESS

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_IN_PROGRESS

[EN] 11. Retrieve details for payment
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] ispb
    [EN] branchCode
    [EN] hasFinancialAgent

[EN] 12. Inform contract settlement
  [EN] Request body:

    [EN] paymentAmount = contractOutstandingBalance

    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 202

[EN] 13. Retrieve portability
    [EN] Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_IN_PROGRESS
    [EN] The final contract state at this step must be status = ACCEPTED_SETTLEMENT_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = ACCEPTED_SETTLEMENT_COMPLETED

[EN] 14. Retrieve portability
    [EN] Call the GET for 10 minutes while the contract state is status = ACCEPTED_SETTLEMENT_COMPLETED
    [EN] The final contract state at this step must be status = PORTABILITY_COMPLETED

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = PORTABILITY_COMPLETED
    [EN] loanSettlementInstruction.settlementDateTime = present
    [EN] loanSettlementInstruction.settlementAmount.amount = present
    [EN] loanSettlementInstruction.settlementAmount.currency = present
    [EN] loanSettlementInstruction.transactionId = present

### credit-portability_api_rejected-portability_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that a portability request reaches status REJECTED.

  Ensure that an unsecured personal credit portability request reaches status REJECTED with reason RETENCAO_DO_CLIENTE, indicating that the customer accepted the creditor institution's counteroffer.

Preconditions

  The system will poll for 10 minutes, waiting for the portability status transition to REJECTED.
  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    permissions=[required permissions]
    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION
    businessEntity = not present in the response

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200
    Validate that it contains contracts without warranties

  Store:

    All contracts without warranties

5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

9. Create portability request
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 202

  Store:

    portabilityId

10. Wait for the portability to reach status REJECTED
    Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    The final state in this step must be status = REJECTED with reason RETENCAO_DO_CLIENTE

    GET /portabilities/{portabilityId}

  Expected result:

    status_code = 200
    status = REJECTED
    statusReason.reasonType = RETENCAO_DO_CLIENTE
    rejection.rejectedBy = CREDORA
    rejection.reason.type = RETENCAO_DO_CLIENTE

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that a portability request reaches status REJECTED.

  [EN] Ensure that an unsecured personal credit portability request reaches status REJECTED with reason RETENCAO_DO_CLIENTE, indicating that the customer accepted the creditor institution's counteroffer.

[EN] Preconditions

  [EN] The system will poll for 10 minutes, waiting for the portability status transition to REJECTED.
  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] permissions=[required permissions]
    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION
    [EN] businessEntity = not present in the response

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that it contains contracts without warranties

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Retrieve a contract eligible for portability
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 6. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 7. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 8. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 9. Create portability request
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202

  [EN] Store:

    [EN] portabilityId

[EN] 10. Wait for the portability to reach status REJECTED
    [EN] Call the GET for 10 minutes while the status is status = RECEIVED or PENDING
    [EN] The final state in this step must be status = REJECTED with reason RETENCAO_DO_CLIENTE

    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = REJECTED
    [EN] statusReason.reasonType = RETENCAO_DO_CLIENTE
    [EN] rejection.rejectedBy = CREDORA
    [EN] rejection.reason.type = RETENCAO_DO_CLIENTE

### credit-portability_api_x-fapi_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Credit Portability API - v1.1.0 - Conformance Suite

**Test Plan:** credit-portability_test-plan_v1-1

**Summary (EN):**

Versioning

  produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

Scenario: Ensure that the x-fapi-interaction-id is correctly sent at the requests for all endpoints.

  Ensure that all portability API endpoints return HTTP 400 when the x-fapi-interaction-id is absent or invalid, and that the value sent is returned in the response when valid.

Preconditions

  This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  At least one contract without a warranty at the /warranties endpoint
  At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

Test Flow

1. Create Consent
  Permission groups:

    Credit Operations

  Request body:

    loggedUser.document.identification = user's cpf
    loggedUser.document.rel = "CPF"

    POST /consents

  Expected result:

    HTTP Status = 201
    status = AWAITING_AUTHORISATION

  Store:

    consentId

2. Authorize Consent
    Redirect the user to authorize consent.

    GET /consents/{consentId}

  Expected result:

    status_code = 200
    status = AUTHORISED

3. Retrieve available contracts
    GET /loans/contracts

  Expected result:

    status_code = 200

  Store:

    All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  Expected result:

    status_code = 200

  Store:

    All contracts without warranties

5. Validate error on GET /portability-eligibility without x-fapi-interaction-id
    Make the call without the x-fapi-interaction-id header.

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

6. Validate error on GET /portability-eligibility with invalid x-fapi-interaction-id
    Make the call with an invalid value in the x-fapi-interaction-id header.

    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

7. Retrieve eligible contract with valid x-fapi-interaction-id
    GET /credit-operations/{contractId}/portability-eligibility

  Expected result:

    status_code = 200
    Find a contract with status=DISPONIVEL and isEligible=TRUE

  Store:

    contractId
    companyCnpj

8. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  Expected result:

    status_code = 200
    Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  Store:

    instalmentPeriodicity
    companyCnpj

9. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  Expected result:

    status_code = 200

  Store:

    dueInstalments

10. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  Expected result:

    status_code = 200

  Store:

    contractOutstandingBalance

11. Validate error on POST /portabilities without x-fapi-interaction-id
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

12. Validate error on POST /portabilities with invalid x-fapi-interaction-id
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance

    POST /portabilities

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

13. Create portability with valid x-fapi-interaction-id
  Request body:

    institution.creditor.companyCnpj = companyCnpj
    instalmentPeriodicity = instalmentPeriodicity
    proposedContract.totalNumberOfInstalments = dueInstalments
    contractAmount = contractOutstandingBalance
    x-fapi-interaction-id = valid uuid

    POST /portabilities

  Expected result:

    HTTP Status = 202
    x-fapi-interaction-id in the response = same value sent

  Store:

    portabilityId

14. Validate error on GET /portabilities/{portabilityId} without x-fapi-interaction-id
    GET /portabilities/{portabilityId}

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

15. Validate error on GET /portabilities/{portabilityId} with invalid x-fapi-interaction-id
    GET /portabilities/{portabilityId}

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

16. Validate error on PATCH /portabilities/{portabilityId}/cancel without x-fapi-interaction-id
    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

17. Validate error on PATCH /portabilities/{portabilityId}/cancel with invalid x-fapi-interaction-id
    PATCH /portabilities/{portabilityId}/cancel

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

18. Validate error on GET /portabilities/{portabilityId}/account-data without x-fapi-interaction-id
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

19. Validate error on GET /portabilities/{portabilityId}/account-data with invalid x-fapi-interaction-id
    GET /portabilities/{portabilityId}/account-data

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

20. Validate error on POST /portabilities/{portabilityId}/payment without x-fapi-interaction-id
    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 400
    x-fapi-interaction-id present in the response

21. Validate error on POST /portabilities/{portabilityId}/payment with invalid x-fapi-interaction-id
    POST /portabilities/{portabilityId}/payment

  Expected result:

    HTTP Status = 400
    valid x-fapi-interaction-id present in the response

**Summary (PT):**

[EN] Versioning

  [EN] produtos\portabilidadeDeCredito\creditoPessoalSemConsignacao\swaggers\1.1.0-rc.1.yaml

[EN] Scenario: Ensure that the x-fapi-interaction-id is correctly sent at the requests for all endpoints.

  [EN] Ensure that all portability API endpoints return HTTP 400 when the x-fapi-interaction-id is absent or invalid, and that the value sent is returned in the response when valid.

[EN] Preconditions

  [EN] This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
  [EN] At least one contract without a warranty at the /warranties endpoint
  [EN] At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

[EN] Test Flow

[EN] 1. Create Consent
  [EN] Permission groups:

    [EN] Credit Operations

  [EN] Request body:

    [EN] loggedUser.document.identification = user's cpf
    [EN] loggedUser.document.rel = "CPF"

    POST /consents

  [EN] Expected result:

    [EN] HTTP Status = 201
    [EN] status = AWAITING_AUTHORISATION

  [EN] Store:

    [EN] consentId

[EN] 2. Authorize Consent
    [EN] Redirect the user to authorize consent.

    GET /consents/{consentId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] status = AUTHORISED

[EN] 3. Retrieve available contracts
    GET /loans/contracts

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO

[EN] 4. Retrieve warranties for each contract
    GET /contracts/{contractId}/warranties

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] All contracts without warranties

[EN] 5. Validate error on GET /portability-eligibility without x-fapi-interaction-id
    [EN] Make the call without the x-fapi-interaction-id header.

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 6. Validate error on GET /portability-eligibility with invalid x-fapi-interaction-id
    [EN] Make the call with an invalid value in the x-fapi-interaction-id header.

    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response

[EN] 7. Retrieve eligible contract with valid x-fapi-interaction-id
    GET /credit-operations/{contractId}/portability-eligibility

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Find a contract with status=DISPONIVEL and isEligible=TRUE

  [EN] Store:

    [EN] contractId
    [EN] companyCnpj

[EN] 8. Retrieve details of the eligible contract
    GET /loans/contracts/{contractId}

  [EN] Expected result:

    [EN] status_code = 200
    [EN] Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA
    [EN] Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA

  [EN] Store:

    [EN] instalmentPeriodicity
    [EN] companyCnpj

[EN] 9. Retrieve scheduled instalments
    GET /loans/contracts/{contractId}/scheduled-instalments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] dueInstalments

[EN] 10. Retrieve payment information
    GET /loans/contracts/{contractId}/payments

  [EN] Expected result:

    [EN] status_code = 200

  [EN] Store:

    [EN] contractOutstandingBalance

[EN] 11. Validate error on POST /portabilities without x-fapi-interaction-id
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 12. Validate error on POST /portabilities with invalid x-fapi-interaction-id
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response

[EN] 13. Create portability with valid x-fapi-interaction-id
  [EN] Request body:

    [EN] institution.creditor.companyCnpj = companyCnpj
    [EN] instalmentPeriodicity = instalmentPeriodicity
    [EN] proposedContract.totalNumberOfInstalments = dueInstalments
    [EN] contractAmount = contractOutstandingBalance
    [EN] x-fapi-interaction-id = valid uuid

    POST /portabilities

  [EN] Expected result:

    [EN] HTTP Status = 202
    [EN] x-fapi-interaction-id in the response = same value sent

  [EN] Store:

    [EN] portabilityId

[EN] 14. Validate error on GET /portabilities/{portabilityId} without x-fapi-interaction-id
    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 15. Validate error on GET /portabilities/{portabilityId} with invalid x-fapi-interaction-id
    GET /portabilities/{portabilityId}

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response

[EN] 16. Validate error on PATCH /portabilities/{portabilityId}/cancel without x-fapi-interaction-id
    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 17. Validate error on PATCH /portabilities/{portabilityId}/cancel with invalid x-fapi-interaction-id
    PATCH /portabilities/{portabilityId}/cancel

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response

[EN] 18. Validate error on GET /portabilities/{portabilityId}/account-data without x-fapi-interaction-id
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 19. Validate error on GET /portabilities/{portabilityId}/account-data with invalid x-fapi-interaction-id
    GET /portabilities/{portabilityId}/account-data

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response

[EN] 20. Validate error on POST /portabilities/{portabilityId}/payment without x-fapi-interaction-id
    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] x-fapi-interaction-id present in the response

[EN] 21. Validate error on POST /portabilities/{portabilityId}/payment with invalid x-fapi-interaction-id
    POST /portabilities/{portabilityId}/payment

  [EN] Expected result:

    [EN] HTTP Status = 400
    [EN] valid x-fapi-interaction-id present in the response
