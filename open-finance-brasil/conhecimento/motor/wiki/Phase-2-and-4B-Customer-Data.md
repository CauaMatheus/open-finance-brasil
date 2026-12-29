---
title: Phase 2 and 4B - Customer Data
---

# Overview

Customer Data is what a customer authorises a receiving organization to read:
their registration data, their accounts and cards, their credit operations, and
their investments. It spans two phases of the Open Finance Brasil programme, and
the suite groups them here because a participant certifies them through the same
consent flow.

Phase 2 carries the consent and resource machinery plus the account and credit
APIs. Phase 4B carries the investment APIs. They release on their own schedules,
so each has its own page.

# Pages

| Page | Plans |
|---|---|
| [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | 16 |
| [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | 16 |

# Spreadsheet

[CS-Phase-2-and-4B-Customer-Data.xlsx](uploads/5f2e994f73ef14212cd74d62a3ac3adc/CS-Phase-2-and-4B-Customer-Data.xlsx)

# Change history

<details>
<summary>2026 - 35 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 23/12/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Customer Data now has one alphanumeric CNPJ plan per API, ten in all: Accounts, Consents, Customer Business, Customer Personal, Loans, Bank and Credit Fixed Incomes, Exchange, Funds and Variable Incomes. They replace customer-data_alphanumeric-cnpj_test-plan. Run the plan of the API you certify. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 23/12/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The alphanumeric CNPJ consents module moved from v3.3.1 to v3.4.0. It now stops at the start when the CNPJ in the configuration is missing, has only digits or does not follow the alphanumeric pattern, so fill it in before the run. | No | - |
| 25/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API v3.3.1 and v3.4.0, consents_api_permission-groups_test-module_v3-3-1 and _v3-4-0: outside Credit Operations, Investments and Exchanges, a 201 may now return only the complete groupings of the request the AS (brand) supports, with unsupported products removed whole. Before, every requested permission had to come back. | No | [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926) |
| 19/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API v3.4.0: module added, consents_api_optimised-journey-not-offered_test-module_v3-4-0. It runs when the new required field Consents - Offers Optimised Journey is set to false, and expects every consent sent with isLinked to be refused with 422 COMBINACAO_PERMISSOES_INCORRETA, both with permissions outside the Optimised Journey set and with the accounts group the journey uses. It is skipped when the field is true. | No | - |
| 11/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consents permission-groups modules now require three groups to be accepted: Credit Operations, Investments and Exchanges must answer 201. The other groups may still be refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES, as before. The Exchanges group was also logged under the Credit Operations name and now carries its own. | No | - |
| 10/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 06/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The resources unavailable module validates the Loans warranties response against the 2.7.0 schema, where it used 2.5.0. It moved with the Loans version; what the module checks is otherwise unchanged. | No | - |
| 04/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Two modules that no plan offered were removed from the suite: preflight-check-operational-test-v2 and consents_api_client-limits_test-module_v3. No plan on this page changed and nothing a participant runs is different. | No | - |
| 04/11/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The earlier versions of the Investments and Exchange modules, which no plan offered any more, were removed from the suite. The plans on this page and the modules they run did not change. | No | - |
| 30/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans moved to version 2.7.0. The v2.6.0 test plan left the suite and the customer data happy path runs the 2.7.0 consents module in place of the 2.6.0 one. The response fixtures moved with it, so a 2.6.0 payload is no longer validated anywhere. | No | - |
| 23/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents v3.4.0 validates against the stable specification, and the extension module reads the consent with the version header the endpoint expects. | No | - |
| 07/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent extension blocks that used 2300-01-01 are named Definite Expiration, which is what they check. The date itself did not change. | No | - |
| 21/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The operational limits modules for Consents v3.3.1 and v3.4.0 had a published step that read "Expect every single call to return a 600 times". It now reads that every one of the 600 calls must return 200, and that the response body is validated only on the first. The test always behaved that way. | No | - |
| 18/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents released at v3.4.0, with nineteen modules, the preflight check included: the consent lifecycle, the extension journey and the ways it is refused, expiry, access from a different client, deletion, operational limits, permission groups and revocation by the holder. | No | - |
| 18/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent read inside the revoked by holder and operational limits modules now carries an x-fapi-interaction-id, which the specification requires of every call to the consent endpoint. | No | - |
| 10/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent modules were moved to the package of the version they actually target. Nothing a participant runs changed name or behaviour. | No | - |
| 10/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The negative extensions module fails with a clear message when the extension response omits expirationDateTime, instead of stopping with an internal error. The response must return the expirationDateTime the request set. | No | [#2869](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2869) |
| 04/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | A module was added to Accounts v2.5.1 covering a balances response that reports no reserved amount. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 04/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.1 plan now asks for a second set of user credentials in its configuration. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 30/08/2026 | [Phase 2 and 4B - Customer Data](Phase-2-and-4B-Customer-Data) | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 26/08/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.7.0. The v2.6.0 plan is still published, so both are selectable in the suite. | No | - |
| 27/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.0 plan left the suite. v2.5.1 replaces it and is the only Accounts plan selectable from here. | No | - |
| 17/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | A test module can now be switched on by a boolean field in the configuration form. | No | - |
| 17/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts released at v2.5.1. | No | - |
| 26/06/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Seventeen plans built on superseded swagger versions left the suite in one clean-up: Accounts 2.4.2, Credit Cards 2.3.1, Customer Personal and Business 2.2.1, Financings and Invoice Financings 2.2.0 and 2.3.0, Loans 2.3.0 to 2.5.0, Unarranged Accounts Overdraft 2.2.0 to 2.4.0, and Resources 3.0.0. Each has a later version on this page. A certification already issued is unaffected, a new run has to use the current plan. | No | - |
| 26/06/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Seventeen plans built on superseded swagger versions left the suite in one clean-up, covering the five investment APIs and their timezone plans at the versions they ran on before v1. Each has a later version on this page. | No | - |
| 15/05/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.0 and Credit Cards v2.4.0 plans reached stable. | No | - |
| 17/04/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.6.0. | No | - |
| 27/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards v2.4.0-beta.2 and Accounts v2.5.0-beta.2 were released. | No | - |
| 16/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal and Customer Business released at v2.3.0. | No | - |
| 16/03/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Exchange moved to v1.1.0, and the plan that runs it was replaced. | No | - |
| 13/03/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Timezone plans added for funds, treasure titles and variable incomes. | No | - |
| 13/02/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five investment APIs were released: bank fixed incomes, credit fixed incomes, funds, treasure titles and variable incomes, with the timezone plans for the first two. | No | - |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources v3.1.0 released, together with financings, invoice financings and unarranged accounts overdraft at v2.4 and v2.5. | No | - |

</details>

<details>
<summary>2025 - 7 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 14/11/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents v3.3.0 released as a beta. The plan has since moved to v3.3.1. | No | - |
| 14/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft released at v2.4. | No | - |
| 07/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.4. | No | - |
| 22/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Timezone plans added for Bank Fixed Incomes and Credit Fixed Incomes at v1. | No | - |
| 17/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Variable Incomes released at v1.2.1, with its timezone plan and twelve modules covering the broker note and the operational limits. | No | - |
| 13/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Credit Fixed Incomes released at v1, with nine modules. | No | - |
| 09/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Bank Fixed Incomes released at v1, with ten modules. | No | - |

</details>

<details>
<summary>2024 - 8 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 13/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings released at v2.3. | No | - |
| 03/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft and Financings released at v2.3. | No | - |
| 04/11/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents released at v3.1. | No | - |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The v1 plans for Customer Personal and Customer Business left the suite. Both are covered at v2.1 here. | No | - |
| 19/07/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The v1 plans for Accounts, Loans, Financings and Invoice Financings left the suite. Each has a v2 equivalent on this page, so nothing stopped being testable, but a run on the v1 plan can no longer be repeated. | No | - |
| 16/07/2024 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The v2.1.0 consents and resources plans left the suite, with the two Phase 4b consent modules only those plans used. The v2 plans cover the same ground. | No | - |
| 22/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal and Customer Business released at v2.1. | No | - |
| 21/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts released at v2.4. | No | - |

</details>

<details>
<summary>2023 - 11 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 23/12/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The Exchange API test plan was released. | No | - |
| 16/12/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources released at v3, and the consents plan gained a preflight module that checks the consent is usable before the rest of the plan runs. | No | - |
| 15/12/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consent extensions released at v3. | No | - |
| 23/10/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The JWT consent extensions plan was released at v2, alongside the existing one. A participant that signs its extension request runs this one. | No | - |
| 06/10/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent extensions plan was released at v2. | No | - |
| 30/08/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Test plans for Accounts, Credit Cards, Loans, Financings, Invoice Financings and Unarranged Accounts Overdraft released at version 2.1. | No | - |
| 18/08/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five Investments APIs were updated to v1.0.0. | No | - |
| 21/07/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The timezone test modules were moved into separate test plans. | No | - |
| 21/06/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five Investments APIs were updated to v1.0.0-rc2.0. | No | - |
| 21/06/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The Phase 4b consents and resources plans were released at v2. | No | - |
| 31/05/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The first five Investments API test plans were released at v1.0.0-rc1.0: bank fixed incomes, credit fixed incomes, variable incomes, funds and treasure titles. | No | - |

</details>

<details>
<summary>2022 - 3 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 29/09/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Certification opened for the Phase 2 v2 APIs, with requests accepted on the Open Finance Service Desk. | No | - |
| 02/08/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Tests released in a Beta version, based on version 2.0.1 of the APIs. | No | - |
| 22/07/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Tests released in an Alpha version, based on version 2.0.0 of the APIs. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*Generated on 29/12/2026.*

<!-- assuretools:published b58070e22e855 -->
