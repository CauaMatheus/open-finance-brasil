---
title: Client Management
---

[← Manual FVP / Restricted FVP](FVP/EN/Manual/Scheduled)

# Manual FVP - Client Management

This page gathers the manual FVP plans for Client Management. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Manual Client Deletion - Restricted FVP
Technical name: `fvp-manual-client-deletion_test-plan-v1`

Validates the deletion of the pre-registered clients (payments and credit portability) from an authorisation server, removing the client through the Client Management endpoint (DELETE) and clearing the record from the database.

### Before you start
- Execution window: Both modules are immediate. They run in the same session, with no scheduling window.
- The plan asks only for the holder's CPF and the authorisationServerId. The client is looked up by that authorisationServerId together with a credential profile, and each module handles one profile only: the payments one removes the payment-pre-reg-client and the portability one removes the cp-pre-reg-client.
- Pointing the plan at the wrong authorisation server raises no error, it simply finds nothing to delete.
- Neither module can fail. If there is no pre-registered client, if the DELETE on Client Management fails, or if the database removal fails, the run ends with a Warning and a successful verdict. The answer is in the Deletion summary block at the end of the log, which names the client_id and whether the removal came back SUCCESS on the authorisation server and in the database.

### Configuration Form Fields
<details>
<summary>6 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>2 modules</summary>

| Test module | What it does |
| --- | --- |
| manual_client_deletion_payments_test-module_v1 | Deletes the pre-registered payments client via DELETE on the Client Management endpoint (if the DCM fails, the suite raises a warning and proceeds). |
| manual_client_deletion_credit-portability_test-module_v1 | Deletes the pre-registered credit-portability client via DELETE on the Client Management endpoint (if the DCM fails, the suite raises a warning and proceeds). |

</details>

### Notes
- If the Client Management (DCM) endpoint returns an error during deletion, the suite raises a Warning but continues.
- If no pre-registered client is found for the authorisationServerId and the credential profile, the module logs a Warning and finishes having deleted nothing. The verdict is still a success.

### Change history
<details>
<summary>3 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 05/03/2026 | Test plan created in FVP. | No | - |  |
| 13/07/2026 | Plan documentation restructured. | No | - | A dedicated page with summary, configuration form fields, modules, warnings and change history, in Portuguese and English. |
| 04/11/2026 | The page now explains that neither module can fail; the answer is in the log, not in the verdict. | No | - | With no pre-registered client, with a failing Client Management DELETE or with a failing database removal, the run ends with a Warning and a successful verdict. The answer is in the log's Deletion summary block, not in the verdict. The page also now explains that the lookup is by authorisationServerId together with a credential profile, one profile per module. |

</details>

[Download this plan spreadsheet](uploads/eb4f9dccf755219ee125c6503f63643f/FVP-Manual-Client-Deletion-Restricted-FVP.xlsx)

---

[↑ Restricted FVP](FVP/EN/Manual/Scheduled) · [◀ Payments](FVP/EN/Manual/Scheduled/Payments) · [Test Manager and Service Desk tickets ▶](FVP/EN/Test-Manager)

<!-- assuretools:published 4ed4e079818f8 -->
