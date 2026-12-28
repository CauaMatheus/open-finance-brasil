---
title: Customer Data
---

[← Manual FVP / Open FVP](FVP/EN/Manual/Immediate)

# Manual FVP - Customer Data

This page gathers the manual FVP plans for Customer Data. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Customer Data APIs - v2/v3 - Happy Path - Open FVP
Technical name: `fvp-customer-data-happy-path_open_test-plan_v3`

Validates the structural conformance of the customer data APIs (consents, resources, accounts, credit cards, financings, loans, unarranged overdraft, and personal and business registration data) in their V2/V3 versions, covering the full flow from consent creation and authorisation through to the GET calls on every endpoint registered in the Directory.

### Before you start
- Execution window: Immediate plan: no execution window, it can run at any time.
- There is no account balance requirement: the modules validate the response structure of the data APIs and no payment is initiated.
- There is no creditor account: this plan has no payment flow.
- Before running, make sure the test user (CPF provided in brazilCpf) has at least one active account for each product under test (Accounts, Credit Cards, Loans, Financings, Invoice Financings, Unarranged Overdraft, Customer Personal/Business).
- The Resources module may require unavailable resources to be configured manually for the test user before running.

### Configuration Form Fields
<details>
<summary>7 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>13 modules</summary>

| Test module | What it does |
| --- | --- |
| fvp-preflight-check-test-v3 | Checks the pre-conditions: the token returns 200, the server is registered in the Directory and the consents v3 and resources v3 families are published. |
| fvp_consents_api_core_test-module_v3-3-1 | Creates and authorises a data consent and confirms GET Consents (200, x-v 3.3.1). |
| resources_api_core_test-module_v3-1 | Authorises the consent and validates GET Resources (200, polling until 200), closing with DELETE Consents (204). |
| accounts_api_core_consents_v3_test-module_v2-5-1 | Validates the Accounts API endpoints (list, account, balances, transactions, limits and reserved balances), all returning 200. |
| credit-cards_api_core_consents_v3-3_test-module_v2-4 | Validates the Credit Cards API endpoints (accounts, limits, transactions and bills), all returning 200. |
| financings_api_core_consents_v3-3_test-module_v2-4 | Validates the Financings API endpoints (contracts, warranties, payments and instalments), all returning 200. |
| customer-business_api_core_consents_v3-3_test-module_v2-3 | Validates the business customer-data endpoints (qualifications, identifications and financial relations) and closes the consent (204). |
| customer-personal_api_core_consents_v3-3_test-module_v2-3 | Validates the personal customer-data endpoints (qualifications, identifications and financial relations) and closes the consent (204). |
| invoice-financings_api_core_consents_v3-2_test-module_v2-4 | Validates the Invoice Financings API endpoints (contracts, warranties, payments and instalments), all returning 200. |
| loans_api_core_consents_v3-3_test-module_v2-7 | Validates the Loans API endpoints (contracts, warranties, payments and instalments), all returning 200 (x-v 2.7.0). |
| unarranged-accounts-overdraft_api_core_consents_v3-3_test-module_v2-5 | Validates the Unarranged Accounts Overdraft API endpoints (contracts, warranties, payments and instalments), all returning 200. |
| fvp-accounts_api_core_consents_all_permissions_v3-3_test-module_v2-5-1 | Creates a consent with no expiry and all permissions, validates the Accounts API endpoints (200) and closes with DELETE (204). |
| fvp-customer_data_unique_happy_path_test-module | Single customer-data flow: with one consent without expiry, runs GET on every registered API endpoint (all 200) and closes with DELETE (204). |

</details>

### Notes
- This is an immediate plan (not scheduled): all modules run in the same session, with no dependency on dates or BRT windows. There are no payments, so no minimum balance is required.
- If brazilCnpj is provided, select "Business Personal Permission" in the FVP form; otherwise use "Customer Personal Permission". Provide only one option (CPF, or CPF+CNPJ): sending both without selecting the correct profile can cause the consent to fail.
- Operational Limits checks permissions through the Consents API: if the server returns the permissions with 201, the resources are tested; if it does not, the test is skipped with a WARNING (the institution does not control those resources).

### Change history
<details>
<summary>14 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 18/10/2024 | Test plan created in FVP. | No | - |  |
| 27/02/2025 | Consents 3.1 and four other APIs updated. | No | - | Consents 3.1, loans 2.4, financings 2.3, discounted credit rights 2.3 and unarranged accounts overdraft 2.4. |
| 02/09/2025 | Loans updated to 2.5. | No | - |  |
| 02/12/2025 | Consents updated to 3.3. | No | - |  |
| 12/01/2026 | Consents now require the x-v header. | No | - | In addition to the response structure, the module now checks for the x-v header with version 3.3.1. |
| 29/01/2026 | Discounted credit rights 2.4 and three other APIs updated. | No | - | Discounted credit rights 2.4, financings 2.4, resources 3.1 and unarranged accounts overdraft 2.5. |
| 30/04/2026 | Customer data updated to 2.3. | No | - | Personal and business. |
| 26/05/2026 | Loans updated to 2.6. | No | - |  |
| 08/06/2026 | Accounts 2.5 and credit cards 2.4. | No | - |  |
| 13/07/2026 | Plan documentation restructured. | No | - | A dedicated page with summary, configuration form fields, modules, warnings and change history, in Portuguese and English. |
| 27/07/2026 | Accounts updated to 2.5.1. | No | - |  |
| 11/09/2026 | The payments and consents modules now validate responses against the current version of the OpenAPI specification. | No | - |  |
| 30/10/2026 | Loans updated to 2.7.0. | No | - | The plan now runs the loans consents module at version 2.7.0 in place of 2.6.0, and the x-v header expected on the Loans calls is 2.7.0. The 2.6.0 test plan left the suite. |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |

</details>

[Download this plan spreadsheet](uploads/05e61fd7de48b404ce5ea14dfe143649/FVP-Customer-Data-APIs-v2-v3-Happy-Path-Open-FVP.xlsx)

---

[↑ Open FVP](FVP/EN/Manual/Immediate) · [◀ Credit Portability](FVP/EN/Manual/Immediate/Credit-Portability) · [Payments ▶](FVP/EN/Manual/Immediate/Payments)

<!-- assuretools:published 1bfe71098aad58 -->
