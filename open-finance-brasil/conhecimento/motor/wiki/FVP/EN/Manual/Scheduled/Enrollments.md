---
title: Enrollments
---

[← Manual FVP / Restricted FVP](FVP/EN/Manual/Scheduled)

# Manual FVP - Enrollments

This page gathers the manual FVP plans for Enrollments. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP
Technical name: `fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3`

Validates automatic Pix payment scheduling via the No Redirect journey (JSR), covering the full flow of enrollment, recurring consent creation and authorisation, payment triggering and scheduled-status (SCHD) verification, followed by revocation of the consent and the enrollment.

### Before you start
**Account balance**
- D+0: any R$ 0.00 - A minimum balance of R$ 1.00 is recommended to start the test.
- D+1: any R$ 0.00
- D+2: minimum R$ 1.00 (mandatory)
- D+3: any R$ 0.00
- Execution window: Module 1 can run at any time. Module 2 runs automatically at 21:00 BRT on D+3.
- The creditor account CPF/CNPJ (recipient) must be a CNPJ for Automatic Pix.
- D+N refers to N calendar days after Module 1 runs.
- Maximum full-cycle duration: 3 calendar days (including non-business days).
- The two limits-after-edition modules are a sequence and need action between them: authorise the enrollment with a transactionLimit of exactly BRL 2.00, run the first, raise the limit to exactly BRL 3.00 in the bank application, and only then run the second.
- Start the first module of that sequence before 7PM BRT.

### Configuration Form Fields
<details>
<summary>13 fields</summary>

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
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>4 modules</summary>

| Test module | What it does |
| --- | --- |
| enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3 | Creates the enrollment and recurring consent, authorises and schedules the payment (SCHD) for later verification. |
| enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 | Verifies the scheduled payment settled (ACSC) and revokes the consent and the enrollment (204). |
| enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3 | An Automatic Pix first payment above the enrollment transaction limit is refused, and the run is handed to the follow-up module. Start before 7PM BRT. |
| enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 | Follows the previous module: with the limit raised to BRL 3.00 and a new consent created, the payment settles. |

</details>

### Notes
- Module 2 is scheduled automatically by the suite for D+3 at 21:00 BRT, using the consentId, paymentId, clientId and refresh_token saved by Module 1; do not run it manually.
- Running Module 2 manually opens an incorrect ticket against the institution, with a wrong Test Manager link.
- The participant server must be online and responsive from 21:00 BRT on D+3; if it is offline during the window, Module 2 fails and the run must restart from Module 1.
- For Automatic Pix, the creditor account CPF/CNPJ (Creditor Account CPF/CNPJ) must be a CNPJ.

### Version history
<details>
<summary>2 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 01/10/2026 | 2.3.0-rc.1 | Plan made available in the suite |
| 02/10/2026 | 2.3.0 | Version made available |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>5 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 01/10/2026 | The production validation journey moved to Enrollments v2.3.0. Its plans were republished against v2.3 and the modules for it were added: the payment flows, the enrolment limits with their scheduled follow-ups, and the origin and challenge checks. | No | - |  |
| 07/10/2026 | Plan documented on its own page, with summary, configuration form fields, modules and warnings. | No | - |  |
| 20/10/2026 | The plan no longer asks for the contract debtor fields. The modules fill contractDebtorName and contractDebtorIdentification themselves. | No | [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900) |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different institution from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Download this plan spreadsheet](uploads/8e4d9e7255244db3284f97d7dbdac144/FVP-Enrollments-API-v2.3.0-Automatic-Payments-Scheduling-Restricted-FVP.xlsx)

## ⚙️ 2) Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP
Technical name: `fvp-no_redirect_payments_restricted_test-plan-v2-3`

Validates Pix payment scheduling and settlement via the No Redirect journey (Enrollments API v2.3.0): consent creation with daily scheduling, FIDO authorisation, payments issued on D+1 and D+2, and settlement confirmation (ACSC) in a later scheduled run.

### Before you start
**Account balance**
- D+0: any - A minimum balance of R$ 2.00 is recommended to start the test.
- D+1: minimum R$ 1.00 (mandatory)
- D+2: minimum R$ 1.00 (mandatory)
- D+3: any
- Execution window: Module 1 can run at any time. Module 2 runs automatically at 05:00 BRT on D+3.
- The creditor account may be a CPF or a CNPJ.
- The consent, payment and enrollment data are persisted automatically by the suite between Modules 1 and 2.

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
<summary>2 modules</summary>

| Test module | What it does |
| --- | --- |
| enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5 | Creates the FIDO enrollment and schedules two daily Pix payments (D+1 and D+2), which reach Scheduled (SCHD). |
| enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 | Verifies that both scheduled payments settled (ACSC). |

</details>

### Notes
- Module 2 is scheduled automatically by the Conformance Suite after Module 1 completes successfully; do not run it directly (that opens an incorrect ticket against the institution, with a wrong Test Manager link).
- Make sure the participant server is online and responsive at the scheduled time (05:00 BRT on D+3); if it is offline, Module 2 fails.
- D+N refers to N calendar days after Module 1 runs (not business days).

### Version history
<details>
<summary>2 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 01/10/2026 | 2.3.0-rc.1 | Plan made available in the suite |
| 02/10/2026 | 2.3.0 | Version made available |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>5 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 01/10/2026 | The production validation journey moved to Enrollments v2.3.0. Its plans were republished against v2.3 and the modules for it were added: the payment flows, the enrolment limits with their scheduled follow-ups, and the origin and challenge checks. | No | - |  |
| 07/10/2026 | Plan documented on its own page, with summary, configuration form fields, modules and warnings. | No | - |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 01/12/2026 | Enrollments API v2.3.0 Payments Scheduling Restricted FVP, enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5: every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending shortly after the POST no longer fails the module. | No | - |  |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different institution from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Download this plan spreadsheet](uploads/4fd5549fa88753c95c1ec15b538dddb6/FVP-Enrollments-API-v2.3.0-Payments-Scheduling-Restricted-FVP.xlsx)

---

[↑ Restricted FVP](FVP/EN/Manual/Scheduled) · [◀ Onboarding](FVP/EN/Manual/Scheduled/Onboarding) · [Automatic Payments ▶](FVP/EN/Manual/Scheduled/Automatic-Payments)

<!-- assuretools:published 1c7005fbc4de2f -->
