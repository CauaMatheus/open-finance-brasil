---
title: Credit Portability
---

[← Manual FVP / Restricted FVP](FVP/EN/Manual/Scheduled)

# Manual FVP - Credit Portability

This page gathers the manual FVP plans for Credit Portability. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP
Technical name: `fvp-credit-portability_restricted_test-plan-v1-1`

Validates the full personal credit portability flow on the Credit Portability API v1.1.0, in the Restricted profile, covering the portability submission, reaching the ACCEPTED_SETTLEMENT_IN_PROGRESS status and checking the contract's eligibility afterwards, across scheduled days. The same path is covered twice, for a contract with no warranty and for one with a warranty linked to it.

### Before you start
- Execution window: The 1 of 3 module can run at any time. It schedules the 2 of 3 for the next working day at 10:10 BRT, and the 2 of 3 schedules the 3 of 3 for the following day at 00:01 BRT. If the portability is still PENDING when the 2 of 3 runs, it reschedules itself for the next working day, so the path can take more than three days.
- Not applicable: credit portability does not use creditor account fields.
- The contract type changed in v1.1.0. The prerequisite is now at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract linked to the configured CPF or CNPJ, with concurrent-management DISPONIVEL and isEligible TRUE. Data prepared for v1.0.0, which asked for CREDITO_PESSOAL_CLEAN, has to be changed.
- There are two independent paths of three modules each. The warranty path needs a contract that has a warranty linked to it, returned by GET /contracts/{contractId}/warranties.
- There is no account balance requirement.
- Fill only one identification field: brazilCpf, 11 digits, or brazilCnpj, 14.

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
<summary>6 modules</summary>

| Test module | What it does |
| --- | --- |
| credit-portability_api_accepted_settlement_1-3_test-module_v1-1 | Submits the portability over a contract with no warranty through to the RECEIVED status and stores what the next two modules need. |
| credit-portability_api_accepted_settlement_2-3_test-module_v1-1 | Checks the portability reached ACCEPTED_SETTLEMENT_IN_PROGRESS. Still PENDING, it reschedules itself for the next working day. |
| credit-portability_api_accepted_settlement_3-3_test-module_v1-1 | Checks that the contract is reported as DISPONIVEL again by the eligibility endpoint. |
| credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1 | The same path over a contract that has a warranty linked to it, through to the RECEIVED status. |
| credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 | The same for the contract with a warranty, including the reschedule while the status is PENDING. |
| credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1 | Checks that the contract with a warranty is reported as DISPONIVEL again by the eligibility endpoint. |

</details>

### Notes
- v1.1.0 continues v1.0.0, which is no longer offered. The history below is the same plan.
- The modules' technical names end in v1-1. A configuration saved with the v1.0.0 names no longer matches and has to be updated.
- The contract it asks for changed from CREDITO_PESSOAL_CLEAN to CREDITO_PESSOAL_SEM_CONSIGNACAO. That is the adjustment to make to the data before running.
- Each path takes at least three days: the 2 of 3 runs on the next working day at 10:10 and the 3 of 3 the day after at 00:01, Brasilia time. While the portability is PENDING the 2 of 3 reschedules itself, so it can take longer.
- No creditor account is configured for this plan. Do not fill the recipient account fields.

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
<summary>7 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 31/10/2025 | Test plan created in FVP, at version 1.0.0. | No | - |  |
| 13/07/2026 | Plan documentation restructured. | No | - | A dedicated page with summary, configuration form fields, modules, warnings and change history, in Portuguese and English. |
| 30/10/2026 | Plan published at version 1.1.0, replacing 1.0.0. | No | - | 1.1.0 continues 1.0.0, so the history above is the same plan. The modules' technical names now end in v1-1, and the contract it asks for changed from CREDITO_PESSOAL_CLEAN to CREDITO_PESSOAL_SEM_CONSIGNACAO. |
| 30/10/2026 | The same three-module settlement path now exists for a contract that has a warranty linked to it, scheduled the same way. Prepare a contract whose GET /contracts/{contractId}/warranties returns at least one warranty, or the three modules have nothing to run on. | No | - |  |
| 30/10/2026 | Portability settlement is three chained modules, no longer one. The first reaches RECEIVED and schedules the second for the next working day at 10:10 BRT; the second confirms ACCEPTED_SETTLEMENT_IN_PROGRESS and schedules the third for 00:01 BRT the day after. While PENDING it reschedules itself: allow more than a day. | No | - |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 13/11/2026 | Finding no portability-eligible contract is now a failure. | No | [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922) | The modules that look for a contract with status DISPONIVEL and isEligible TRUE used to end with a warning when they found none, and now fail. Prepare the data with at least one eligible contract before running. |

</details>

[Download this plan spreadsheet](uploads/3f38c4d774732161b8e4d4728316b761/FVP-Credit-Portability-API-v1.1.0-Personal-Scheduling-Restricted-FVP.xlsx)

---

[↑ Restricted FVP](FVP/EN/Manual/Scheduled) · [◀ Automatic Payments](FVP/EN/Manual/Scheduled/Automatic-Payments) · [Payments ▶](FVP/EN/Manual/Scheduled/Payments)

<!-- assuretools:published 14446633c88734 -->
