---
title: Credit Portability
---

[← Manual FVP / Open FVP](FVP/EN/Manual/Immediate)

# Manual FVP - Credit Portability

This page gathers the manual FVP plans for Credit Portability. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Credit Portability API - v1.1.0 - Personal - Open FVP
Technical name: `fvp-credit-portability_open_test-plan-v1-1`

Validates the personal credit portability flow on the Credit Portability API v1.1.0, covering refusals on terms diverging from the original contract, progression to the RECEIVED status with and without a linked warranty, and the grant type, x-fapi-interaction-id and idempotency validations on the portability endpoints.

### Before you start
- Execution window: The four modules in this plan are immediate and can run at any time.
- Not applicable: credit portability does not use creditor account fields.
- The contract type changed in v1.1.0. The prerequisite is now at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract linked to the configured CPF or CNPJ, with portability-eligibility DISPONIVEL and isEligible TRUE. Data prepared for v1.0.0, which asked for CREDITO_PESSOAL_CLEAN, has to be changed.
- The warranty module needs a contract that has a warranty linked to it, returned by GET /contracts/{contractId}/warranties. Without one it has nothing to run against.
- There is no account balance requirement.
- The authorizationServerId field is required; alias, description, publish and the discovery URLs are filled in automatically by the FVP from it.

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
<summary>4 modules</summary>

| Test module | What it does |
| --- | --- |
| fvp-credit-portability_api_received-portability_test-module_v1-1 | A portability over a contract with no warranty is created and reaches the RECEIVED status. |
| fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1 | A portability proposal whose term exceeds the original contract's is refused. |
| fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1 | The same flow over a contract that has a warranty linked to it, through to the RECEIVED status. |
| fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1 | Protocol errors on the portability endpoints: wrong grant type, missing or invalid x-fapi-interaction-id, and reuse of the x-idempotency-key. |

</details>

### Notes
- v1.1.0 continues v1.0.0, which is no longer offered. The history below is the same plan.
- The modules' technical names end in v1-1. A configuration saved with the v1.0.0 names no longer matches and has to be updated.
- The contract it asks for changed from CREDITO_PESSOAL_CLEAN to CREDITO_PESSOAL_SEM_CONSIGNACAO. That is the adjustment to make to the data before running.
- No creditor account is configured for this plan. Do not fill the recipient account fields.
- Fill only one identification field: brazilCpf, 11 digits, or brazilCnpj, 14.

### Version history
<details>
<summary>3 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 31/10/2025 | - | Plan made available in the suite |
| 26/06/2026 | 1.0.0 | Version began to be stated in the plan's name |
| 30/10/2026 | 1.1.0 | Version made available |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>6 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 31/10/2025 | Test plan created in FVP, at version 1.0.0. | No | - |  |
| 13/07/2026 | Plan documentation restructured. | No | - | A dedicated page with summary, configuration form fields, modules, warnings and change history, in Portuguese and English. |
| 16/09/2026 | A loan contract whose instalment periodicity the portability does not accept is now skipped when the contract is chosen. | No | [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876) | The periodicity is checked against the Credit Portability enum, which now includes DIARIO. When the only eligible contract has a periodicity it does not accept, the module fails before POST /portabilities. |
| 30/10/2026 | Plan published at version 1.1.0, replacing 1.0.0. | No | - | 1.1.0 continues 1.0.0, so the history above is the same plan. The modules' technical names now end in v1-1, and the contract it asks for changed from CREDITO_PESSOAL_CLEAN to CREDITO_PESSOAL_SEM_CONSIGNACAO. |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 13/11/2026 | Finding no portability-eligible contract is now a failure. | No | [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922) | The modules that look for a contract with status DISPONIVEL and isEligible TRUE used to end with a warning when they found none, and now fail. Prepare the data with at least one eligible contract before running. |

</details>

[Download this plan spreadsheet](uploads/355c31d0f580b5295cc0b19c35d54928/FVP-Credit-Portability-API-v1.1.0-Personal-Open-FVP.xlsx)

---

[↑ Open FVP](FVP/EN/Manual/Immediate) · [◀ Automatic Payments](FVP/EN/Manual/Immediate/Automatic-Payments) · [Customer Data ▶](FVP/EN/Manual/Immediate/Customer-Data)

<!-- assuretools:published a8936f432aef9 -->
