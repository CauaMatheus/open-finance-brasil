---
title: Automatic FVP Mirror
---

[← Manual FVP / Open FVP](FVP/EN/Manual/Immediate)

# Manual FVP - Automatic FVP Mirror

This page gathers the manual FVP plans for Automatic FVP Mirror. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Automatic FVP Mirror - Open FVP
Technical name: `dcr-fvp-yacs_test-plan`

Runs, on demand and on the Manual FVP, the same set of modules the Automatic FVP runs Monday to Friday: dynamic client registration, Directory reads and the functional product tests. It is there to repeat in production a check that failed on the automatic cycle, or to confirm a fix without waiting for the next run.

### Before you start
- Execution window: Immediate plan: all modules run in the same session, with no night-time window. Keep the participant server online during the run.
- This is the longest form on the Manual FVP, at eighteen fields. It asks for the full debtor and creditor accounts because the set includes the functional product tests, which initiate payment consents.
- Leave Type, Cycle and SD Ticket empty. Those fields belong to the Open Finance structure's monitoring runs, and a run of this plan never opens, updates or closes an Automatic FVP ticket.

### Configuration Form Fields
<details>
<summary>19 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| Payment consent - Debtor Account ISPB | Required | Debtor Account ISPB. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Debtor Account Issuer | Required | Debtor Account Issuer. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Debtor Account Number | Required | Debtor Account Number. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Debtor Account Type | Required | Debtor Account Type. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Recurring Payment consent - Contract Debtor Name | Required | Contract Debtor Name. This will be used as part of the body of the request sent to the recurring payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules that send firstPayment field. |
| Recurring Payment consent - Contract Debtor Identification | Required | Contract Debtor Identification. This will be used as part of the body of the request sent to the recurring payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules that send firstPayment field. |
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
This plan runs the same 60 modules as the Automatic FVP. Each one is described on the section pages, so there are never two lists to drift apart:

- [DCR tests](FVP/EN/Automatic/DCR)
- [Directory tests](FVP/EN/Automatic/Directory)
- [Product tests](FVP/EN/Automatic/Product)

### Notes
- The set mirrors the Automatic FVP but does not replace it. A successful run here does not change the automatic cycle's result or what it reported.
- It is 55 modules against the automatic cycle's 57. Two DCR modules exist only there, so a case in those cannot be reproduced through this plan.

### Change history
<details>
<summary>15 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 08/04/2026 | The x-fapi-interaction-id header was added to the modules that were missing it. | No | - |  |
| 28/04/2026 | The reference start date of recurring payments is now read in the local timezone. | No | [#2611](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2611) |  |
| 14/10/2026 | Plan documented under the Manual FVP, with a summary, the configuration form fields and warnings. | No | - | The plan was already offered on the Open FVP; what changed is that it now has a page. Its modules remain described on the Automatic FVP sections, which are the same ones. |
| 23/10/2026 | The recurring payments consent limit module builds each series so its last payment falls just after the two-year scheduling limit, and expects 422 DATA_PAGAMENTO_INVALIDA. | No | [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880) |  |
| 29/10/2026 | The DCR modules that expect a connection without, or with a wrong, client certificate to be refused accept a connection closed without a response as that refusal, and no longer count a connection refused outright as one. | No | [#2895](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2895) | An interrupted run still unregisters its client. |
| 30/10/2026 | The Credit Portability probe moved to version 1.1.0. | No | - | The plan no longer runs fvp_credit-portability_api_invalid_token_test-module_v1 and runs _v1-1 instead. What the module checks did not change and the plan still holds 55 modules. |
| 06/11/2026 | Two new modules, on support for personal and business accounts. | No | - | The plan went from 55 to 57 modules. One checks that the Suporta Contas PF and PJ flags declared in the Directory agree with the data families the server registers; the other checks the same on the consent. |
| 25/11/2026 | In the permission groups module, a 201 may return only the complete groupings of the request that the institution supports. | No | [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926) |  |
| 27/11/2026 | New DCR module that checks the BRCAC issued by Certisign under the ICP-Brasil AE profile. | No | - | The plan went from 57 to 58 modules. |
| 03/12/2026 | The form guidance now asks to leave Type, Cycle and SD Ticket blank. Those fields belong to the monitoring runs, and a run of this plan does not change an Automatic FVP ticket. | No | - |  |
| 07/12/2026 | Automatic FVP Mirror: the configuration form asks again for the CPF and the CNPJ, which the Certisign module added on 27/11 had hidden for the whole plan. The internal homologation plan is unchanged. | No | [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936) |  |
| 09/12/2026 | Automatic FVP and its Mirror, DCR: the module that tried a registration with Sandbox certificates left the plan on 09/12, and the Serpro AE profile BRCAC module, dcr_api_fvp-brcac-ae-support-serpro_test-module, joined it on 14/12. | No | - |  |
| 14/12/2026 | DCR modules with an AE profile BRCAC: the new SSA is obtained with the current BRCAC, and a client the AE BRCAC fails to unregister is unregistered again with the current one, so none is left registered. The AE failure is still reported; a failed retry shows as a warning. | No | [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931) |  |
| 18/12/2026 | Automatic FVP and its Mirror, DCR: the module that registers a client with Sandbox credentials is back in both plans. It expects the production server to refuse the registration, with a 4xx answer or a failed TLS handshake. | No | - |  |
| 22/12/2026 | The dcr_api_fvp-brcac-ae-support-soluti_test-module module joined, doing what the Certisign and Serpro ones do with the BRCAC issued by Soluti under the AE profile. The plan now has 60 modules. | No | - |  |

</details>

[Download this plan spreadsheet](uploads/231f6e7af0d01b8113320a02a12de7f4/FVP-Automatic-FVP-Mirror-Open-FVP.xlsx)

---

[↑ Open FVP](FVP/EN/Manual/Immediate) · [◀ Open FVP](FVP/EN/Manual/Immediate) · [Optimised Journey ▶](FVP/EN/Manual/Immediate/Optimised-Journey)

<!-- assuretools:published bf128b8292b27 -->
