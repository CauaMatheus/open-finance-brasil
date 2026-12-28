# CS-Payroll-Credit-Portability-v1.0.0-rc.1

Fonte: `wiki/uploads/fd0aff7ed09cd2a8381f246fb83a0df5/CS-Payroll-Credit-Portability-v1.0.0-rc.1.xlsx`

## Catalog

| Credit Portability API - Version 1 |  |  |  |  |  |  |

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

Este teste requer que o usuário tenha pelo menos dois contratos data.productSubTypeCategory = CONSIGNADO_SIAPE, um com status de portability-eligibility como 'EM_ANDAMENTO' e isEligible como 'TRUE', e outro com isEligible como 'FALSE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até encontrar um com status "EM_ANDAMENTO" e isEligible como 'TRUE'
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

Garanta que uma solicitação de portabilidade seja rejeitada quando os dados do contrato proposto forem inconsistentes com o contrato original, como um companyCnpj da credora inconsistente, uma instalmentPeriodicity inválida, um prazo proposto maior que o original ou um valor de contrato proposto maior que o saldo devedor original. Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 422 - Valide a resposta e espere o código de erro como 'PRAZO_ACIMA_LIMITE'

4 - Valide o cenário 'VALOR_DIVERGENTE'

  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount > maior que o contractOutstandingBalance original [4]
  Espere 422 - Valide a resposta e o código de erro esperado como 'VALOR_DIVERGENTE'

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
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status “DISPONIVEL” e isEligible como 'TRUE'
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

Ele consultará por 10 minutos, aguardando a transição do status de portabilidade para REJECTED statusReason.reasonType como DIVERGENCIA_DE_PAGAMENTO_EFETUADO

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for RECEIVED OU PENDING OU ACCEPTED_SETTLEMENT_IN_PROGRESS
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

Garanta que a portabilidade seja rejeitada quando a credora encontrar inconsistências não relacionadas a pagamento

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status de portabilidade para REJECTED statusReason.reasonType como CLIENTE_COM_ACAO_JUDICIAL.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 200 - Valide a resposta e garanta que o status seja ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a REJECTED e statusReason.reasonType como CLIENTE_COM_ACAO_JUDICIAL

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

Garanta que uma solicitação de portabilidade não possa ser criada com sucesso com um consentimento expirado.

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 6 minutos, aguardando a transição do status do consentimento para REJECTED

  Chame o endpoint POST /consents com o(s) grupo(s) de permissão 'Credit Operations' e defina expirationDateTime para 5 minutos no futuro
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Continue consultando até que o Status do consentimento atinja o status REJECTED.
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

Garanta que o cliente não consiga realizar a portabilidade com um consentimento inválido

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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

  Crie um consentimento com todas as permissões necessárias para acessar a API Customer Personal ou Customer Business ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") ou ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Chame o endpoint GET /portabilities/{portabilityId} enviando:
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

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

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
  Espere 401 ou 403 - Valide a mensagem de erro
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    Authorization = token com grant authorization_code
  Espere 202 - Valide a resposta conforme a especificação
  Chame o endpoint GET /portabilities/{portabilityId} enviando Authorization como token com grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando o Authorization como token com grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro

3- Valide o comportamento no endpoint GET account-data

  Chame o endpoint GET portabilities/{portabilityId}/account-data enviando o Authorization como token com grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro

4- Valide o comportamento no endpoint POST payment

  Chame o POST /portabilities/{portabilityId}/payment enviando Authorization como token com grant authorization_code
  Espere 401 ou 403 - Valide a mensagem de erro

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

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para PAYMENT_ISSUE.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para PORTABILITY_COMPLETED

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status “DISPONIVEL” e isEligible como 'TRUE'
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

Este teste requer que o usuário tenha pelo menos um contrato data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com o status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para AWAITING_CONTRACT_DISCHARGE.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para PORTABILITY_COMPLETED

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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

Garanta que uma solicitação de portabilidade possa ser criada com sucesso.

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 422 - Valide a resposta e o código de erro esperado como 'ERRO_IDEMPOTENCIA'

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

Garanta que a portabilidade possa ser rejeitada pelo proponente quando o valor de liquidação do contrato estiver acima de 15% do valor original

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Chame o GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a REJECTED e data.rejection.rejectedBy como PROPONENTE e statusReason.reasonType como SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE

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

Garanta que a portabilidade seja rejeitada pelo proponente devido a inconsistências no processo de quitação

Este teste requer que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE', com status de concurrent-management como DISPONIVEL e isEligible como 'TRUE'.

Este teste também requer ação do testador:

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_IN_PROGRESS.

Ele consultará por 10 minutos, aguardando a transição do status da portability para ACCEPTED_SETTLEMENT_COMPLETED.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para AWAITING_CONTRACT_DISCHARGE.

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para REJECTED statusReason.reasonType como RESERVA_DA_MARGEM

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 200 - Valide a resposta e garanta que o status seja ACCEPTED_SETTLEMENT_COMPLETED
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for ACCEPTED_SETTLEMENT_COMPLETED
  Espere 200 - Valide a resposta e garanta que o status seja AWAITING_CONTRACT_DISCHARGE
  Chame o POST /portabilities/{portabilityId}/request-discharge
  Espere 202 - Valide a resposta
  Consulte o GET /portabilities/{portabilityId} por até 10 minutos enquanto o status for AWAITING_CONTRACT_DISCHARGE
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a REJECTED e data.rejection.rejectedBy como PROPONENTE e statusReason.reasonType como RESERVA_DA_MARGEM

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

Este teste também requer ação do testador. Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para "PENDING".

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible como 'TRUE'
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

Garanta que uma solicitação de portabilidade possa ser criada com sucesso. Este teste exige que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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

Garanta que uma solicitação de portabilidade possa ser criada com sucesso. Este teste requer que o usuário tenha pelo menos um contrato CONSIGNADO_SIAPE com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a ACCEPTED_SETTLEMENT_IN_PROGRESS'
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel enviando rejectedBy como 'USUARIO e reason.type como 'CANCELADO_PELO_CLIENTE'
  Espere 200 - Valide a resposta de acordo com a especificação'
  Chame o endpoint GET /portabilities/{portabilityId}
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a 'CANCELLED' e data.rejection.rejectedBy como 'USUARIO' e statusReason.reasonType é 'CANCELADO_PELO_CLIENTE'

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

Garanta que uma portabilidade seja cancelada pelo cliente após ter sido criada.

Este teste requer que o usuário tenha pelo menos um contrato CONSIGNADO_SIAPE com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible como 'TRUE'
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
  Espere 200 - Valide a resposta e garanta que o campo status seja igual a "RECEIVED"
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

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para "ACCEPTED_SETTLEMENT_IN_PROGRESS".

Ele consultará por 10 minutos, aguardando a transição do status da portabilidade para "ACCEPTED_SETTLEMENT_COMPLETED".

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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

Garanta que uma solicitação de portabilidade possa ser criada com sucesso. Este teste exige que o usuário tenha pelo menos um contrato com data.productSubTypeCategory = 'CONSIGNADO_SIAPE' com status de portability-eligibility como DISPONIVEL e isEligible como 'TRUE'.

  Chame o endpoint POST /consents com o(s) permission group(s) 'Credit Operations'
  Espere 201 - Valide a resposta e garanta o status como AWAITING_AUTHORISATION
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET /consents/{consentId}
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED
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
  Espere 200 - Valide a resposta e garanta que o status seja AUTHORISED

1- Valide o comportamento no endpoint GET portability-eligibility

  Chame o endpoint GET Loans Contracts
  Espere 200 - Valide a resposta e recupere todos os contractIds com productSubTypeCategory como CONSIGNADO_SIAPE e companyCnpj [1]
  Chame GET /credit-operations/{contractId}/portability-eligibility sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame GET /credit-operations/{contractId}/portability-eligibility com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame GET /credit-operations/{contractId}/portability-eligibility com x-fapi-interaction-id válido, para cada contractId até que um seja encontrado com status "DISPONIVEL" e isEligible igual a 'TRUE'
  Chame o endpoint GET Loans Contracts/{contractId}
  Espere 200 - Valide a resposta e recupere instalmentPeriodicity [2]
  Chame o endpoint GET Loans Contracts/{contractId}/scheduled-instalments
  Espere 200 - Valide a resposta e recupere dueInstalments [3]
  Chame o endpoint GET Loans Contracts/{contractId}/payments
  Espere 200 - Valide a resposta e recupere contractOutstandingBalance [4]

2- Valide o comportamento nos endpoints POST/GET/PATCH portabilities

  Chame o endpoint POST /portabilities sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint POST /portabilities com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint POST /portabilities, enviando os seguintes valores:
    data.institution.creditor.companyCnpj = companyCnpj original [1]
    instalmentPeriodicity = instalmentPeriodicity original [2]
    proposedContract.totalNumberOfInstalments = dueInstalments original [3]
    contractAmount = contractOutstandingBalance original [4]
    x-fapi-interaction-id válido
  Espere 202 - Valide a resposta de acordo com a especificação e garanta que o x-fapi-interaction-id retornado seja o mesmo que foi enviado
  Chame o endpoint GET /portabilities/{portabilityId} sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET /portabilities/{portabilityId} com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint PATCH /portabilities/{portabilityId}/cancel com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

3- Valide o comportamento no endpoint GET account-data

  Chame o endpoint GET portabilities/{portabilityId}/account-data sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o endpoint GET portabilities/{portabilityId}/account-data com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido

4- Valide o comportamento no endpoint POST payment

  Chame o POST /portabilities/{portabilityId}/payment sem o x-fapi-interaction-id
  Espere 400 - Valide a mensagem de erro, garanta que um valor de x-fapi-interaction-id tenha sido devolvido
  Chame o POST /portabilities/{portabilityId}/payment com um x-fapi-interaction-id inválido
  Espere 400 - Valide a mensagem de erro, garanta que um valor válido de x-fapi-interaction-id tenha sido devolvido
