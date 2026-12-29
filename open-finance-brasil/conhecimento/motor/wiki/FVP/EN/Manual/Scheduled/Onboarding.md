---
title: Onboarding
---

[← Manual FVP / Restricted FVP](FVP/EN/Manual/Scheduled)

# Manual FVP - Onboarding

This page gathers the manual FVP plans for Onboarding. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) New Testers Onboarding - Account Enablement
Technical name: `fvp-onboarding_restricted_test-plan-v1`

Confirms the account used for testing is enabled, before the participant starts the production plans. It tries the customer data flow first and, when the AS (brand) does not offer that API, falls back to the payment initiation flow.

### Before you start
- Execution window: The module is immediate and can run at any time.
- The creditor account fields under Conditional resources are only used when the run falls back to the payment flow, which happens when the customer data API is not registered in the Directory.
- This is the first plan to run. It confirms the account answers before you spend time on the production plans.
- The FVP looks up the consents and payments-consents endpoints of the AS (brand) in the Directory. If neither is registered the run fails there, and what needs fixing is the Directory registration.
- On the data flow the consent it creates is deleted at the end. On the payment flow no payment is completed: the authorised consent is left to expire.
- Fill brazilCpf for a personal customer or brazilCnpj for a business one. The plan picks the permission set from what you provide.

### Configuration Form Fields
<details>
<summary>13 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| Payment consent - Creditor Account ISPB | Optional | Must be filled with the ISPB (Identificador do Sistema de Pagamentos Brasileiros) of the credited account from the SPI (Sistema de Pagamentos Instantâneos). Enter only numbers, 8 digits. Asked again under Conditional resources, for the second creditor the plan needs. |
| Payment consent - Creditor Account Issuer | Optional | Code of the issuing branch without the check digit. Only numbers, up to 4 digits. Asked again under Conditional resources, for the second creditor the plan needs. |
| Payment consent - Creditor Account Number | Optional | Must be filled with the account number of the receiving user, including the check digit (if applicable). If there is an alphanumeric character, it should be converted to 0. Only numbers, up to 20 digits. Asked again under Conditional resources, for the second creditor the plan needs. |
| Payment consent - Creditor Account Type | Optional | Types of accounts used for payment. Must follow the formats defined in the API's Swagger documentation. Asked again under Conditional resources, for the second creditor the plan needs. |
| Payment consent - Creditor Account Name | Optional | Creditor Account Name. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. Asked again under Conditional resources, for the second creditor the plan needs. |
| Payment consent - Creditor Account CPF / CNPJ | Optional | Creditor Account CPF / CNPJ. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. Asked again under Conditional resources, for the second creditor the plan needs. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>1 module</summary>

| Test module | What it does |
| --- | --- |
| fvp_onboarding_account-enablement_test-module_v1 | Creates a data consent with no expiry date, confirms it reaches AUTHORISED once authorised, and deletes it. With no data API, it repeats the path through a payment consent and reports the debtor account. |

</details>

### Notes
- The plan exists to say whether the account is usable before the production plans.
- The commonest failure is not the account: it is the AS (brand) having registered neither the consents nor the payments-consents endpoint in the Directory.
- Fill only one identification field: brazilCpf, 11 digits, or brazilCnpj, 14.
- The creditor account fields are only read on the payment flow. If the AS (brand) offers the customer data API, they can be left blank.

### Change history
<details>
<summary>5 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 22/10/2026 | Plan published on the Restricted FVP. | No | - | Confirms the account used for testing is enabled before the participant starts the production plans. |
| 04/11/2026 | Plan documented with a page of its own. | No | - | A summary, what to prepare beforehand, the configuration form fields, modules and warnings, in Portuguese and English. The page leads the Restricted FVP branch, which is where the plan is run first. |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 17/11/2026 | Page wording revised; the plan did not change. | No | - |  |
| 20/11/2026 | On the data flow, the account enablement module no longer calls the Resources and Accounts APIs: the account counts as enabled once the consent reaches AUTHORISED. | No | [#2915](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2915) | The consent is created with no expiry date and deleted afterwards. The payment flow did not change. |

</details>

[Download this plan spreadsheet](uploads/bef75cd06cb12ced32ff2ef30ad01f71/FVP-New-Testers-Onboarding-Account-Enablement.xlsx)

---

[↑ Restricted FVP](FVP/EN/Manual/Scheduled) · [◀ Restricted FVP](FVP/EN/Manual/Scheduled) · [Enrollments ▶](FVP/EN/Manual/Scheduled/Enrollments)

<!-- assuretools:published 96db5a0b86b0d -->
