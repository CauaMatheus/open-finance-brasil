---
title: Credit Portability
---

# Overview

Credit portability lets a customer move an existing credit contract from one
institution to another. The proposing institution reads the contract through the
Credit Operations APIs, sends a portability request, and the two sides settle it.

The suite covers two products, and they are separate because the contracts they
act on are different: unsecured personal credit, and federal payroll credit. Each
has its own eligibility rules, its own status flow and its own data requirements,
so each has its own page.

# Pages

| Page | Plans |
|---|---|
| [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | 2 |
| [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | 1 |

# Spreadsheet

[CS-Credit-Portability.xlsx](uploads/3a75fb9088e6bf2758a5202eafa15490/CS-Credit-Portability.xlsx)

# Change history

<details>
<summary>2026 - 22 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 02/12/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The alphanumeric CNPJ plan for this API, credit-portability_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 13/11/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The module summaries were replaced with the text the Open Finance product team wrote for this version, in Portuguese and in English. What each module checks did not change. | No | - |
| 10/11/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 04/11/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The module payroll-credit-portability_api_proposer-rejected-discharge-paymentreversal_test-module_v1, which no plan offered, was removed from the suite. No plan on this page changed and nothing a participant runs is different. | No | - |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The portability payload sends an alternative phone number for the customer contact when the one on the consent cannot be used. Every module of the plan is affected, since they share the step that builds the payload. | No | - |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The rejected portability module is gated on a new configuration field, Credit Portability - Offers Counteroffer, and it is REQUIRED: left blank the run errors. Set it to true to run the module, false to have it skipped, because offering a counteroffer is not something every institution does. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The version 1.1.0 modules validate against the version 1.1.0 schemas rather than inheriting the version 1.0.0 ones. The same change moved the two FVP plans to v1.1.0, so the production tests and this plan now read the same schemas. | No | - |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Why the rejected portability module can be skipped: it polls for ten minutes waiting for the REJECTED status, and an institution that does not offer a counteroffer has no way to reach it. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 15/10/2026 | [Credit Portability](Credit-Portability) | Personal credit portability v1.0.0 left the suite and its page was retired into v1.1.0, which also dropped its release-candidate suffix. Both retired addresses redirect to the surviving page. | No | - |
| 14/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The suite dropped the release-candidate suffix and version 1.0.0 left the suite, so v1.1.0 is the only personal credit portability plan available. | No | [#2897](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2897) |
| 16/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | A loan contract whose instalment periodicity Credit Portability does not accept is now skipped when the contract is chosen. The periodicity is checked against the Credit Portability enum, which now includes DIARIO, and when the only eligible contract has one it does not accept, the module fails before POST /portabilities. | No | [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876) |
| 11/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The with-warranty module accepts any warranty type, where it previously required one specific type and refused a contract carrying another. | No | [#2874](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2874) |
| 07/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The x-fapi module no longer requires PARAMETRO_INVALIDO in errors[].code for an invalid x-fapi-interaction-id. It requires an error body that follows ResponseErrorWithAbleAdditionalProperties. | No | [#2865](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2865) |
| 01/09/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Identifiers and summaries were corrected, including the contract without signature module. | No | - |
| 01/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Identifiers and summaries were corrected across the negative and invalid status modules. | No | - |
| 30/08/2026 | [Credit Portability](Credit-Portability) | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Release candidate 1 of v1.1.0 released, with seventeen modules covering the full status flow. | No | - |
| 30/06/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 20/03/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The Payroll Credit Portability v1.0.0 beta 2 plan was added. | No | - |
| 09/03/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The scopes requested by the payroll credit portability invalid consent test were corrected. | No | [#2559](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2559) |
| 18/02/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The OAS validators now check the format of the response body, not only its schema. | No | [#2548](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2548) |

</details>

<details>
<summary>2025 - 3 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 29/11/2025 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Release candidate 1 released, with twenty-one modules. | No | - |
| 09/05/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The first credit portability plan was released, as v1.0.0-beta.1. | No | - |
| 09/05/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The v1.0.0 plan was released. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*Generated on 28/12/2026.*

<!-- assuretools:published 1f84d9a4b73e07 -->
