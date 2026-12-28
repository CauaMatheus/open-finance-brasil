# FVP-New-Testers-Onboarding-Account-Enablement

Fonte: `wiki/uploads/bef75cd06cb12ced32ff2ef30ad01f71/FVP-New-Testers-Onboarding-Account-Enablement.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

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

[EN] Validate that the tested account is enabled, on the customer data flow or, when that API is absent, on the payment initiation flow

  [EN] Obtain the consents and the payments-consents endpoints for the server from the directory using the directory participants API
  [EN] Expect a failure when neither of the two endpoints is registered
  [EN] Call the POST Consents V3 Endpoint with all existing permissions choosing either personal or business, depending if a CPF or CNPJ was provided, and do not send the expirationDateTime
  Espere 201 - Valide a resposta
  Chame o endpoint GET Consent V3
  [EN] Expect 200 - Validate Response and check status is AWAITING_AUTHORISATION, and that expirationDateTime is not present in the response
  Redirecione o usuário para autorizar o consentimento
  Chame o endpoint GET Consent V3
  [EN] Expect 200 - Validate Response and check status is AUTHORISED
  [EN] Delete the created consent
  [EN] If the consent creation was skipped:
    [EN] Call the POST Payments Consents V5 Endpoint with the provided CPF and, if provided, CNPJ, and with no debtor account information
    [EN] Expect 201 - Validate Response and check status is AWAITING_AUTHORISATION
    Redirecione o usuário para autorizar o consentimento
    Chame o endpoint GET Payments Consents V5
    [EN] Expect 200 - Validate Response, check status is AUTHORISED and report the debtorAccount returned
    [EN] A payment won't be concluded, leaving the AUTHORISED consent to be expired
