# CS-Credit-Portability

Fonte: `wiki/uploads/3a75fb9088e6bf2758a5202eafa15490/CS-Credit-Portability.xlsx`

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

### payroll-credit-portability_api_contract-invalid-status_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request is rejected when the contract's concurrent-management status is EM_ANDAMENTO.

This test requires the user to have at least two data.productSubTypeCategory = CONSIGNADO_SIAPE contracts, one with portability-eligibility status as 'EM_ANDAMENTO' and isEligible as 'TRUE', and another with isEligible as 'FALSE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “EM_ANDAMENTO” and isEligible as 'TRUE'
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
  Expect 422 - Validate the response and expect error code as 'EM_ANDAMENTO'
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with isEligible as 'FALSE'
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
  Expect 422 - Validate the response and expect error code as 'CONTRATO_NAO_ELEGIVEL'

**Summary (PT):**

Garanta que uma solicitação de portabilidade seja rejeitada quando o status de gestão concorrente do contrato for EM_ANDAMENTO.

[EN] This test requires the user to have at least two data.productSubTypeCategory = CONSIGNADO_SIAPE contracts, one with portability-eligibility status as 'EM_ANDAMENTO' and isEligible as 'TRUE', and another with isEligible as 'FALSE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status “EM_ANDAMENTO” e isEligible como 'TRUE'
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
  Espere 422 - Valide a resposta e espere o código de erro como 'EM_ANDAMENTO'
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com isEligible como 'FALSE'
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
  Espere 422 - Valide a resposta e espere o código de erro como 'CONTRATO_NAO_ELEGIVEL'

### payroll-credit-portability_api_contract-invalid-terms_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request is rejected when the proposed contract data is inconsistent with the original contract, such as an inconsistent creditor companyCnpj, an invalid instalment periodicity, a proposed term greater than the original, or a proposed contract amount greater than the original outstanding balance.This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found.

1 - Validate the 'CAMPO_INCONSISTENTE' scenario

  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj ≠ different from original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expected error code as 'CAMPO_INCONSISTENTE'

1.1 - Validate the 'CAMPO_INCONSISTENTE'

  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = data.institution.proposing.companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expected error code as 'CAMPO_INCONSISTENTE'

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
    proposedContract.totalNumberOfInstalments > grater then original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expected error code as 'PRAZO_ACIMA_LIMITE'

4 - Validate the 'VALOR_DIVERGENTE' scenario

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount > greater then original contractOutstandingBalance [4]
  Expect 422 - Validate the response and expected error code as 'VALOR_DIVERGENTE'

**Summary (PT):**

[EN] Ensure that a portability request is rejected when the proposed contract data is inconsistent with the original contract, such as an inconsistent creditor companyCnpj, an invalid instalment periodicity, a proposed term greater than the original, or a proposed contract amount greater than the original outstanding balance.This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status “DISPONIVEL” e isEligible como 'TRUE'.

1 - Valide o cenário 'CAMPO_INCONSISTENTE'

  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj ≠ diferente do companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e o código de erro esperado como 'CAMPO_INCONSISTENTE'

1.1 - Valide o 'CAMPO_INCONSISTENTE'

  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = data.institution.proposing.companyCnpj [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e o código de erro esperado como 'CAMPO_INCONSISTENTE'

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
  Espere 422 - Valide a resposta e o código de erro esperado como 'PRAZO_ACIMA_LIMITE'

4 - Valide o cenário 'VALOR_DIVERGENTE'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount > maior que o contractOutstandingBalance original [4]
  [EN] Expect 422 - Validate the response and expected error code as 'VALOR_DIVERGENTE'

### payroll-credit-portability_api_contract-no-sign_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request is rejected if required request parameters are missing or sent incorrectly.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible is 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Not including /data/proposedContract/digitalSignatureProof field
  Expect 422 - Validate the response and expect error code as SEM_EVIDENCIA_ASSINATURA

**Summary (PT):**

Garanta que uma solicitação de portabilidade seja rejeitada se parâmetros obrigatórios da requisição estiverem faltando ou forem enviados incorretamente.

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  [EN] Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible is 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere o instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Não incluir o campo /data/proposedContract/digitalSignatureProof
  Espere 422 - Valide a resposta e espere o código de erro como SEM_EVIDENCIA_ASSINATURA

### payroll-credit-portability_api_creditor-rejected-payment-error_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portability is rejected by the creditor if the incorrect payment is not corrected.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to PAYMENT_ISSUE

It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount > original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status is PAYMENT_ISSUE
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is PAYMENT_ISSUE
  Expect 200 - Validate the response and ensure the status field is equal to REJECTED and statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO

**Summary (PT):**

Garanta que a portabilidade seja rejeitada pela credora se o pagamento incorreto não for corrigido.

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status de portabilidade para PAYMENT_ISSUE

[EN] It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount > contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status é PAYMENT_ISSUE
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for PAYMENT_ISSUE
  Espere 200 - Valide a resposta e garanta que o campo status é igual a REJECTED e statusReason.reasonType como DIVERGENCIA_DE_PAGAMENTO_EFETUADO

### payroll-credit-portability_api_creditor-rejected-payment-nofound_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portability is rejected by the creditor due to lack of payment

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as DECURSO_DO_PRAZO_PARA_PAGAMENTO

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING or ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status field is equal to REJECTED and statusReason.reasonType as DECURSO_DO_PRAZO_PARA_PAGAMENTO

**Summary (PT):**

Garanta que a portabilidade seja rejeitada pela credora por falta de pagamento

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status de portabilidade para REJECTED statusReason.reasonType como DECURSO_DO_PRAZO_PARA_PAGAMENTO

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  [EN] POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING or ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o campo status é igual a REJECTED e statusReason.reasonType como DECURSO_DO_PRAZO_PARA_PAGAMENTO

### payroll-credit-portability_api_creditor-rejected-portability_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portability is rejected when the creditor finds inconsistencies not related to payment

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as CLIENTE_COM_ACAO_JUDICIAL.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status field is equal to REJECTED and statusReason.reasonType as CLIENTE_COM_ACAO_JUDICIAL

**Summary (PT):**

Garanta que a portabilidade seja rejeitada quando a credora encontra inconsistências não relacionadas a pagamento

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status de portabilidade para REJECTED statusReason.reasonType como CLIENTE_COM_ACAO_JUDICIAL.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o campo status é igual a REJECTED e statusReason.reasonType como CLIENTE_COM_ACAO_JUDICIAL

### payroll-credit-portability_api_expired-consent_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request cannot be successfully created with an expired consent.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 6 minutes, waiting the consent status transition to REJECTED

  Call the POST /consents endpoint with 'Credit Operations' permission group(s) and set expirationDateTime to 5 minutes in the future
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'.
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  POLL the GET consents API for 6 minutes, one call every 30 seconds.
  Continue Polling until the Consent Status reaches status REJECTED.
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Authorization = token associated with the expired consent
  Expect 401 - Validate the response

**Summary (PT):**

Garanta que uma requisição de portabilidade não possa ser criada com êxito com um consentimento expirado.

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

[EN] It will poll for 6 minutes, waiting the consent status transition to REJECTED

  Chame o endpoint POST /consents com o(s) grupo(s) de permissão 'Credit Operations' e defina expirationDateTime para 5 minutos no futuro
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'.
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Consulte a API GET consents por 6 minutos, uma chamada a cada 30 segundos.
  Continue consultando até que o Status do Consent atinja o status REJECTED.
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token associado ao consentimento expirado
  Espere 401 - Valide a resposta

### payroll-credit-portability_api_invalid-consent_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the customer is unable to perform portability with an invalid consent

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility with valid x-fapi-interaction-id, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint, using the following values from the original contract:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response

1- Validate different permissions error in GET portability-eligibility endpoint

  Create a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call GET /credit-operations/{contractId}/portability-eligibility endpoint sending:
    Authorization = token linked to the consent with customer permissions
  Expect a 403 - Validate error message

2- Validate the Behavior in POST/GET/PATCH portabilities endpoints

  Call the POST /portabilities endpoint using token linked to the consent with customer permissions and sending:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Authorization = token linked to the consent with customer permissions
  Expect a 403 - Validate error message
  Call the GET /portabilities/{portabilityId} endpoint sending:
    Authorization = token linked to the consent with customer permissions
  Expect 403 - Validate error message
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending:
    Authorization = token linked to the consent with customer permissions
  Expect 403 - Validate error message

3- Validate the Behavior in GET account-data endpoint

  Call the GET portabilities/{portabilityId}/account-data sending:
    Authorization = token linked to the consent with customer permissions
  Expect 403 - Validate error message

4- Validate the Behavior in POST payment endpoint

  Call the POST /portabilities/{portabilityId}/payment endpoint sending:
    Authorization = token linked to the consent with customer permissions
  Expect 403 - Validate error message

**Summary (PT):**

Garanta que o cliente não consegue realizar a portabilidade com um consentimento inválido

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility com x-fapi-interaction-id válido, para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities, usando os seguintes valores do contrato original:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta

1- Valide o erro de permissões diferentes no endpoint GET portability-eligibility

  [EN] Create a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET /credit-operations/{contractId}/portability-eligibility enviando:
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere um 403 - Valide a mensagem de erro

2- Valide o comportamento nos endpoints POST/GET/PATCH portabilities

  Chame o endpoint POST /portabilities usando o token vinculado ao consentimento com permissões de cliente e enviando:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere um 403 - Valide a mensagem de erro
  [EN] Call the GET /portabilities/{portabilityId} endpoint sending:
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere 403 - Valide a mensagem de erro
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando:
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere 403 - Valide a mensagem de erro

3- Valide o comportamento no endpoint GET account-data

  Chame o GET portabilities/{portabilityId}/account-data enviando:
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere 403 - Valide a mensagem de erro

4- Valide o comportamento no endpoint POST payment

  Chame o endpoint POST /portabilities/{portabilityId}/payment enviando:
    Authorization = token vinculado ao consentimento com permissões do cliente
  Espere 403 - Valide a mensagem de erro

### payroll-credit-portability_api_invalid-token_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portabilities endpoints cannot be called using the incorrect token grant type.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

1- Validate the Behavior in GET portability-eligibility endpoint

  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility sending Authorization as token with client_credentials grant
  Expect a 401 or 403 - Validate error message
  Call GET /credit-operations/{contractId}/portability-eligibility with authorization_code grant, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

2- Validate the Behavior in POST/GET/PATCH portabilities endpoints

  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Authorization = token with client_credentials grant
  Expect 401 or 403 - Validate error message
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    Authorization = token with authorization_code grant
  Expect 202 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint sending Authorization as token with authorization_code grant
  Expect 401 or 403 - Validate error message
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending Authorization as token with authorization_code grant
  Expect 401 or 403 - Validate error message

3- Validate the Behavior in GET account-data endpoint

  Call the GET portabilities/{portabilityId}/account-data endpoint sending Authorization as token with authorization_code grant
  Expect 401 or 403 - Validate error message

4- Validate the Behavior in POST payment endpoint

  Call the POST /portabilities/{portabilityId}/payment sending Authorization as token with authorization_code grant
  Expect 401 or 403 - Validate error message

**Summary (PT):**

Garanta que os endpoints de portabilities não possam ser chamados usando o tipo de grant de token incorreto.

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED

1- Valide o comportamento no endpoint GET portability-eligibility

  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility enviando o Authorization como token com grant client_credentials
  Espere um 401 ou 403 - Valide a mensagem de erro
  Chame GET /credit-operations/{contractId}/portability-eligibility com grant authorization_code, para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]

2- Valide o comportamento nos endpoints POST/GET/PATCH portabilities

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token com grant client_credentials
  [EN] Expect 401 or 403 - Validate error message
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token com grant authorization_code
  Espere 202 - Valide a resposta conforme a especificação
  [EN] Call the GET /portabilities/{portabilityId} endpoint sending Authorization as token with authorization_code grant
  [EN] Expect 401 or 403 - Validate error message
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando o Authorization como token com grant authorization_code
  [EN] Expect 401 or 403 - Validate error message

3- Valide o comportamento no endpoint GET account-data

  Chame o endpoint GET portabilities/{portabilityId}/account-data enviando o Authorization como token com grant authorization_code
  [EN] Expect 401 or 403 - Validate error message

4- Valide o comportamento no endpoint POST payment

  Chame o POST /portabilities/{portabilityId}/payment enviando Authorization como token com grant authorization_code
  [EN] Expect 401 or 403 - Validate error message

### payroll-credit-portability_api_payment-issue-completed_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure the success of the credit portability journey with adjusted payment.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to PAYMENT_ISSUE.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to PORTABILITY_COMPLETED

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible is 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response retrieve instalmentPeriodicity [2]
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
  POLL the GET /portabilities/{portabilityId} for up to 2 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount greater than original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status is PAYMENT_ISSUE
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount equal to original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 3 minutes while the status is PAYMENT_ISSUE
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 9 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status is AWAITING_CONTRACT_DISCHARGE
  POLL the GET /portabilities/{portabilityId} for up to 9 minutes while the status is AWAITING_CONTRACT_DISCHARGE
  Expect 200 - Validate the response and ensure the status field is equal to PORTABILITY_COMPLETED

**Summary (PT):**

Garanta o êxito da jornada de portabilidade de crédito com pagamento ajustado.

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ela consultará por 10 minutos, aguardando a transição do status da portabilidade para PAYMENT_ISSUE.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para PORTABILITY_COMPLETED

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  [EN] Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible is 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere o instalmentPeriodicity [2]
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
  Consulte o GET /portabilities/{portabilityId} por até 2 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount maior que o contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 4 minutos enquanto o status for ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 4 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status é PAYMENT_ISSUE
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount igual ao contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 3 minutos enquanto o status for PAYMENT_ISSUE
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 9 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status é AWAITING_CONTRACT_DISCHARGE
  Consulte o GET /portabilities/{portabilityId} por até 9 minutos enquanto o status for AWAITING_CONTRACT_DISCHARGE
  Espere 200 - Valide a resposta e garanta que o campo status é igual a PORTABILITY_COMPLETED

### payroll-credit-portability_api_portability_completed_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure the success of the credit portability journey

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to AWAITING_CONTRACT_DISCHARGE.

It will poll for 10 minutes, waiting for the portability status transition to PORTABILITY_COMPLETED

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the GET /credit-operations/{contractId}/registering-entity
  Expect 200 - Validate the response - validate if the field payrollContractNumber is returning in the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
    Ensure the portability will be completed following all other statuses
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status is AWAITING_CONTRACT_DISCHARGE
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is AWAITING_CONTRACT_DISCHARGE
  Expect 200 - Validate the response and ensure the status field is equal to PORTABILITY_COMPLETED

**Summary (PT):**

Garanta o êxito da jornada de portabilidade de crédito

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para AWAITING_CONTRACT_DISCHARGE.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para PORTABILITY_COMPLETED

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o GET /credit-operations/{contractId}/registering-entity
  Espere 200 - Valide a resposta - valide se o campo payrollContractNumber está retornando na resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
    Garanta que a portabilidade será concluída seguindo todos os demais status
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status é AWAITING_CONTRACT_DISCHARGE
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for AWAITING_CONTRACT_DISCHARGE
  Espere 200 - Valide a resposta e garanta que o campo status é igual a PORTABILITY_COMPLETED

### payroll-credit-portability_api_portability-idempotency_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request request can be successfully created.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found.
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values from the original contract:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response
  Call the POST /portabilities endpoint with same x-idempotency-key and payload as previous request
  Expect 202 - Validate the response
  Call the POST /portabilities endpoint with same x-idempotency-key but different payload from previous request
  Expect 422 - Validate the response expect error code as 'ERRO_IDEMPOTENCIA'

**Summary (PT):**

[EN] Ensure that a portability request request can be successfully created.

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status “DISPONIVEL” e isEligible como 'TRUE'.
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores do contrato original:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta
  Chame o endpoint POST /portabilities com a mesma x-idempotency-key e o mesmo payload da requisição anterior
  Espere 202 - Valide a resposta
  Chame o endpoint POST /portabilities com a mesma x-idempotency-key mas com payload diferente da requisição anterior
  Espere 422 - Valide a resposta e espere o código de erro como 'ERRO_IDEMPOTENCIA'

### payroll-credit-portability_api_proposer-rejected_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portability can be rejected by the proponent when the contract settlement amount is above 15% of the original value

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as PROPONENTE and reason.type as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId}
  Expect 200 - Validate the response and ensure the status field is equal to REJECTED and data.rejection.rejectedBy as PROPONENTE and statusReason.reasonType as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE

**Summary (PT):**

Garanta que a portabilidade pode ser rejeitada pela proponente quando o valor de liquidação do contrato está acima de 15% do valor original

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como PROPONENTE e reason.type como SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE
  Espere 200 - Valide a resposta de acordo com a especificação
  [EN] Call the GET /portabilities/{portabilityId}
  [EN] Expect 200 - Validate the response and ensure the status field is equal to REJECTED and data.rejection.rejectedBy as PROPONENTE and statusReason.reasonType as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE

### payroll-credit-portability_api_proposer-rejected-discharged_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the portability is rejected by the proposer due to inconsistencies in the discharge process

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

It will poll for 10 minutes, waiting for the portability status transition to AWAITING_CONTRACT_DISCHARGE.

It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as RESERVA_DA_MARGEM

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
  Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
  Expect 200 - Validate the response and ensure the status is AWAITING_CONTRACT_DISCHARGE
  Call the POST /portabilities/{portabilityId}/request-discharge
  Expect 202 - Validate the response
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is AWAITING_CONTRACT_DISCHARGE
  Expect 200 - Validate the response and ensure the status field is equal to REJECTED and data.rejection.rejectedBy as PROPONENTE and statusReason.reasonType as RESERVA_DA_MARGEM

**Summary (PT):**

[EN] Ensure that the portability is rejected by the proposer due to inconsistencies in the discharge process

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para AWAITING_CONTRACT_DISCHARGE.

[EN] It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as RESERVA_DA_MARGEM

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status DISPONIVEL e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_IN_PROGRESS
  Espere 200 - Valide a resposta e garanta que o status é ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status é AWAITING_CONTRACT_DISCHARGE
  Chame o POST /portabilities/{portabilityId}/request-discharge
  Espere 202 - Valide a resposta
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for AWAITING_CONTRACT_DISCHARGE
  [EN] Expect 200 - Validate the response and ensure the status field is equal to REJECTED and data.rejection.rejectedBy as PROPONENTE and statusReason.reasonType as RESERVA_DA_MARGEM

### payroll-credit-portability_api_user-accepted-counteroffer_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request reaches status "REJECTED".

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester. It will poll for 10 minutes, waiting for the portability status transition to "PENDING".

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'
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
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED
  Expect 200 - Validate the response according to the specification and check data.status equals one of PENDING
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is PENDING
  Expect 200 - Validate the response and ensure the status field is equal to "REJECTED" and data.rejection.rejectedBy as 'CREDORA' and statusReason.reasonType is 'RETENCAO_DO_CLIENTE'

**Summary (PT):**

Garanta que uma solicitação de portabilidade atinja o status "REJECTED".

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador. Ela consultará por 10 minutos, aguardando a transição do status da portabilidade para "PENDING".

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  [EN] Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'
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
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED
  Espere 200 - Valide a resposta conforme a especificação e verifique se data.status é igual a um dos valores PENDING
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for PENDING
  Espere 200 - Valide a resposta e garanta que o campo status é igual a "REJECTED" e data.rejection.rejectedBy como 'CREDORA' e statusReason.reasonType é 'RETENCAO_DO_CLIENTE'

### payroll-credit-portability_api_user-cancelled-counteroffer_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request can be successfully created. This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found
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
  Expect 202 - Validate the response
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is 'RECEIVED'
  Expect 200 - Validate the response according to the specification and check data.status equals one of 'PENDING'
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification'
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to 'CANCELLED' and data.rejection.rejectedBy as 'USUARIO' and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'

**Summary (PT):**

[EN] Ensure that a portability request can be successfully created. This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status “DISPONIVEL” e isEligible como 'TRUE'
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
  Espere 202 - Valide a resposta
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for 'RECEIVED'
  Espere 200 - Valide a resposta conforme a especificação e verifique se data.status é igual a um dos valores 'PENDING'
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta de acordo com a especificação'
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status é igual a 'CANCELLED' e data.rejection.rejectedBy como 'USUARIO' e statusReason.reasonType é 'CANCELADO_PELO_CLIENTE'

### payroll-credit-portability_api_user-cancelled-counteroffer-progress_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request can be successfully created. This test requires the user to have at least one CONSIGNADO_SIAPE contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found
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
  Expect 202 - Validate the response
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is 'RECEIVED' or 'PENDING'
  Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS'
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification'
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to 'CANCELLED' and data.rejection.rejectedBy as 'USUARIO' and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'

**Summary (PT):**

[EN] Ensure that a portability request can be successfully created. This test requires the user to have at least one CONSIGNADO_SIAPE contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status “DISPONIVEL” e isEligible como 'TRUE'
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
  Espere 202 - Valide a resposta
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for 'RECEIVED' ou 'PENDING'
  Espere 200 - Valide a resposta e garanta que o campo status é igual a ACCEPTED_SETTLEMENT_IN_PROGRESS'
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta de acordo com a especificação'
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status é igual a 'CANCELLED' e data.rejection.rejectedBy como 'USUARIO' e statusReason.reasonType é 'CANCELADO_PELO_CLIENTE'

### payroll-credit-portability_api_user-cancelled-portability_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability is canceled by the customer after it has been created.

This test requires the user to have at least one CONSIGNADO_SIAPE contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'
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
  Expect 200 - Validate the response and ensure the status field is equal to "RECEIVED"
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
  Expect 200 - Validate the response according to the specification
  Call the GET /portabilities/{portabilityId} endpoint
  Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'

**Summary (PT):**

Garanta que uma portabilidade é cancelada pelo cliente após ter sido criada.

Este teste requer que o usuário tenha pelo menos um contrato CONSIGNADO_SIAPE com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  [EN] Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'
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
  Espere 200 - Valide a resposta e garanta que o campo status é igual a "RECEIVED"
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO' e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta de acordo com a especificação
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "CANCELLED" e que statusReason.reasonType seja 'CANCELADO_PELO_CLIENTE'

### payroll-credit-portability_api_user-cancelled-settlement-completed_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request cannot be canceled once it reaches the "ACCEPTED_SETTLEMENT_COMPLETED" status.

This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

This test also requires action from the tester:

It will poll for 10 minutes, waiting for the portability status transition to "ACCEPTED_SETTLEMENT_IN_PROGRESS".

It will poll for 10 minutes, waiting for the portability status transition to "ACCEPTED_SETTLEMENT_COMPLETED".

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts API
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
  Call the POST /portabilities endpoint using the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
  Expect 200 - Validate the response and ensure the status field is equal to “ACCEPTED_SETTLEMENT_IN_PROGRESS”
  Call the GET /portabilities/{portabilityId}/account-data endpoint
  Expect 200 - Validate the response
  Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
    paymentAmount = original contractOutstandingBalance [4]
  Expect 202 - Validate the response according to the specification
  POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is “ACCEPTED_SETTLEMENT_IN_PROGRESS”
  Expect 200 - Validate the response and ensure the status is "ACCEPTED_SETTLEMENT_COMPLETED"
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as USUARIO and reason.type as CANCELADO_PELO_CLIENTE
  Expect 422 - Validate the response and expect error code as CANCELAMENTO_NAO_EFETUADO

**Summary (PT):**

Garanta que uma solicitação de portabilidade não possa ser cancelada depois de atingir o status "ACCEPTED_SETTLEMENT_COMPLETED".

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ela consultará por 10 minutos, aguardando a transição do status da portabilidade para "ACCEPTED_SETTLEMENT_IN_PROGRESS".

Ela consultará por 10 minutos, aguardando a transição do status da portabilidade para "ACCEPTED_SETTLEMENT_COMPLETED".

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame a GET Loans Contracts API
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]
  Chame o endpoint POST /portabilities usando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED ou PENDING
  Espere 200 - Valide a resposta e garanta que o campo status é igual a "ACCEPTED_SETTLEMENT_IN_PROGRESS"
  Chame o endpoint GET /portabilities/{portabilityId}/account-data
  Espere 200 - Valide a resposta
  Chame o endpoint POST /portabilities/{portabilityId}/payment, incluindo os detalhes do pagamento e definindo:
    paymentAmount = contractOutstandingBalance original [4]
  Espere 202 - Valide a resposta conforme a especificação
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for “ACCEPTED_SETTLEMENT_IN_PROGRESS”
  Espere 200 - Valide a resposta e garanta que o status é "ACCEPTED_SETTLEMENT_COMPLETED"
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como USUARIO e reason.type como CANCELADO_PELO_CLIENTE
  Espere 422 - Valide a resposta e espere o código de erro como CANCELAMENTO_NAO_EFETUADO

### payroll-credit-portability_api_user-create-portability_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that a portability request can be successfully created. This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED
  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found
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
  Expect 202 - Validate the response

**Summary (PT):**

[EN] Ensure that a portability request can be successfully created. This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame o GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status “DISPONIVEL” e isEligible como 'TRUE'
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
  Espere 202 - Valide a resposta

### payroll-credit-portability_api_x-fapi_test-module_v1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests for Credit Portability API - Version 1

**Plan Display Name:** Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite

**Test Plan:** payroll-credit-portability_test-plan_v1

**Summary (EN):**

Ensure that the x-fapi-interaction-id is correctly sent at the request for all endpoints.

  Call the POST /consents endpoint with 'Credit Operations' permission group(s)
  Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
  Redirect the user to authorize consent
  Call the GET /consents/{consentId} endpoint
  Expect 200 - Validate Response and ensure status is AUTHORISED

1- Validate the Behavior in GET portability-eligibility endpoint

  Call the GET Loans Contracts endpoint
  Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
  Call GET /credit-operations/{contractId}/portability-eligibility without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call GET /credit-operations/{contractId}/portability-eligibility with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call GET /credit-operations/{contractId}/portability-eligibility with valid x-fapi-interaction-id, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
  Call the GET Loans Contracts/{contractId} endpoint
  Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
  Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
  Expect 200 - Validate the response and retrieve dueInstalments [3]
  Call the GET Loans Contracts/{contractId}/payments endpoint
  Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

2- Validate the Behavior in POST/GET/PATCH portabilities endpoints

  Call the POST /portabilities endpoint without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the POST /portabilities endpoint with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the POST /portabilities endpoint, sending the following values:
    data.institution.creditor.companyCnpj = original companyCnpj [1]
    instalmentPeriodicity = original instalmentPeriodicity [2]
    proposedContract.totalNumberOfInstalments = original dueInstalments [3]
    contractAmount = original contractOutstandingBalance [4]
    valid x-fapi-interaction-id
  Expect 202 - Validate the response according to the specification ensure x-fapi-interaction-id is the same one sent back
  Call the GET /portabilities/{portabilityId} endpoint without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET /portabilities/{portabilityId} endpoint with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the PATCH /portabilities/{portabilityId}/cancel endpoint with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

3- Validate the Behavior in GET account-data endpoint

  Call the GET portabilities/{portabilityId}/account-data endpoint without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the GET portabilities/{portabilityId}/account-data endpoint with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

4- Validate the Behavior in POST payment endpoint

  Call the POST /portabilities/{portabilityId}/payment without the x-fapi-interaction-id
  Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Call the POST /portabilities/{portabilityId}/payment with an invalid x-fapi-interaction-id
  Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

**Summary (PT):**

Garanta que o x-fapi-interaction-id seja enviado corretamente na requisição para todos os endpoints.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status é AUTHORISED

1- Valide o comportamento no endpoint GET portability-eligibility

  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Chame GET /credit-operations/{contractId}/portability-eligibility com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Chame GET /credit-operations/{contractId}/portability-eligibility com x-fapi-interaction-id válido, para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]

2- Valide o comportamento nos endpoints POST/GET/PATCH portabilities

  Chame o endpoint POST /portabilities sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Chame o endpoint POST /portabilities com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    x-fapi-interaction-id válido
  Espere 202 - Valide a resposta de acordo com a especificação e garanta que o x-fapi-interaction-id retornado é o mesmo que foi enviado
  [EN] Call the GET /portabilities/{portabilityId} endpoint without the x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  [EN] Call the GET /portabilities/{portabilityId} endpoint with an invalid x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

3- Valide o comportamento no endpoint GET account-data

  Chame o endpoint GET portabilities/{portabilityId}/account-data sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Chame o endpoint GET portabilities/{portabilityId}/account-data com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

4- Valide o comportamento no endpoint POST payment

  Chame o POST /portabilities/{portabilityId}/payment sem o x-fapi-interaction-id
  [EN] Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
  Chame o POST /portabilities/{portabilityId}/payment com um x-fapi-interaction-id inválido
  [EN] Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
