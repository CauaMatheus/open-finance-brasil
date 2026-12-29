---
title: Payments
---

[← Manual FVP / Open FVP](FVP/EN/Manual/Immediate)

# Manual FVP - Payments

This page gathers the manual FVP plans for Payments. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Payments API - v5.0.0 - Open FVP
Technical name: `fvp-payments-e2e_open_test-plan-v5`

Validates the full Pix payment flow (E2E) in production on the v5 API, from the server-configuration pre-flight through debtor-account selection, an invalid proxy and recurring payments in the custom, daily and monthly formats, with creation, authorisation, scheduling and cancellation of consents and payments.

### Before you start
- The creditor account may be a CPF or a CNPJ.
- Every module runs in the same execution. The recurring payments end scheduled (SCHD); the plan does not wait for them to settle.
- The module with no debtor account settles a real Pix (ACSC), so the account used needs a balance for it.

### Configuration Form Fields
<details>
<summary>14 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| Payment consent - Creditor Account ISPB | Required | Must be filled with the ISPB (Identificador do Sistema de Pagamentos Brasileiros) of the credited account from the SPI (Sistema de Pagamentos Instantâneos). Enter only numbers, 8 digits. |
| Payment consent - Creditor Account Issuer | Required | Code of the issuing branch without the check digit. Only numbers, up to 4 digits. |
| Payment consent - Creditor Account Number | Required | Must be filled with the account number of the receiving user, including the check digit (if applicable). If there is an alphanumeric character, it should be converted to 0. Only numbers, up to 20 digits. |
| Payment consent - Creditor Account Type | Required | Types of accounts used for payment. Must follow the formats defined in the API's Swagger documentation. |
| Payment consent - Creditor Account Name | Required | Creditor Account Name. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Creditor Account CPF / CNPJ | Required | Creditor Account CPF / CNPJ. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Creditor Account Proxy | Required | Creditor Account Proxy. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>7 modules</summary>

| Test module | What it does |
| --- | --- |
| fvp-preflight-cert-check-payments-test-v5 | Checks, before the flow, that the server has published the v5.0.0 payment endpoints in the Directory. |
| payments_api_no-debtor-account_open_test-module_v5 | Pays a Pix without providing the debtor account in the request, leaving the choice to the holder; the payment settles normally (ACSC). |
| payments_api_fake-email-proxy_open_test-module_v5 | A payment with an invalid email as the proxy key is rejected (RJCT) or refused outright (422 DETALHE_PAGAMENTO_INVALIDO / PAGAMENTO_RECUSADO_DETENTORA). |
| fvp-payments_api_recurring-payments-custom-core_open_test-module_v5 | Creates a custom recurring consent (5 dates) and confirms the 5 scheduled payments (SCHD). |
| fvp-payments_api_recurring-payments-patch_open_test-module_v5 | Creates a recurring consent of 5 daily payments and validates cancellation by the initiator, first of a single payment and then of all. |
| fvp-payments_api_recurring-payments-monthly-core_open_test-module_v5 | Creates a monthly recurring consent (day 31, adjusted for shorter months) and confirms the 5 scheduled payments (SCHD). |
| fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5 | Creates a custom recurring consent of 2 payments and confirms both stay scheduled (SCHD). |

</details>

### Version history
<details>
<summary>2 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 03/07/2026 | - | Plan made available in the suite |
| 09/07/2026 | 5.0.0 | Version began to be stated in the plan's name |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>7 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 03/07/2026 | Test plan created in FVP. | No | - |  |
| 13/07/2026 | Plan documentation restructured. | No | - | A dedicated page with summary, configuration form fields, modules, warnings and change history, in Portuguese and English. |
| 11/09/2026 | The payments and consents modules now validate responses against the current version of the OpenAPI specification. | No | - |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 17/11/2026 | Removed the scheduling instructions, which belong to the Restricted plan. | No | - | The Open plan runs in a single execution: the recurring payments end scheduled and there are no follow-up modules. |
| 01/12/2026 | Payments API v5.0.0 Open FVP, the recurring custom, custom-not-cancelled, monthly and patch modules: every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending shortly after the POST no longer fails the module. | No | - |  |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Download this plan spreadsheet](uploads/1696eaf169959004f68f2e945835cdfa/FVP-Payments-API-v5.0.0-Open-FVP.xlsx)

---

[↑ Open FVP](FVP/EN/Manual/Immediate) · [◀ Customer Data](FVP/EN/Manual/Immediate/Customer-Data) · [Restricted FVP ▶](FVP/EN/Manual/Scheduled)

<!-- assuretools:published 11db5a932ca01d -->
