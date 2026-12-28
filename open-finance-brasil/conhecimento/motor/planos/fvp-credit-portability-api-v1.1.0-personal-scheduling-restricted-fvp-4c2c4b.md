# FVP-Credit-Portability-API-v1.1.0-Personal-Scheduling-Restricted-FVP

Fonte: `wiki/uploads/3f38c4d774732161b8e4d4728316b761/FVP-Credit-Portability-API-v1.1.0-Personal-Scheduling-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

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
