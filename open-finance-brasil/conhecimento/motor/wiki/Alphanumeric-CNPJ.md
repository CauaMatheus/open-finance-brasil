---
title: Alphanumeric CNPJ
---

# Overview

The CNPJ is becoming alphanumeric. Every place in Open Finance Brasil that
carries one has to accept the new pattern, and that is not one API but a property
of all of them.

So this is not a product. It is a cross-cutting check: one plan per area that
handles a CNPJ, each running the smallest set of modules that proves the
area accepts the new format. This page carries the Open Data plan. Every
other plan is on its product page: Customer Data on Phase 2 and Phase 4B, one
plan per API, and the rest on Payments API v5.0.0, Automatic Payments API
v2.2.1, Enrollments API v2.3.0 and Personal Credit Portability v1.1.0.

# Before you start

- The test data must carry a CNPJ in the new alphanumeric format. A run against the numeric-only data you already use for the other plans proves nothing here.
- Each plan carries the data requirements of the area it exercises. The Payments plan still needs an account able to receive a payment, the Credit Portability plan still needs an eligible contract, and so on.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Open Data - Alphanumeric CNPJ - Conformance Suite | open-data_alphanumeric-cnpj_test-plan | 2 | 30/06/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Open Data - Alphanumeric CNPJ - Conformance Suite - 3 fields</summary>

| Section | Fields |
|---|---|
| Server | server.authorisationServerId |
| Resource | resource.resourceUrl<br>resource.brazilOrganizationId |

</details>

# Test modules

<details>
<summary>Open Data - Alphanumeric CNPJ - Conformance Suite - 2 modules</summary>

| Test module | What it does |
|---|---|
| opendata-investments_api_alphanumeric_cnpj_test-module_v1-1 | Checks the unauthenticated open data endpoints return alphanumeric CNPJs in a fund's cnpjNumber, admin.cnpjNumber, fundManager.cnpjNumber and issuerInstitutionCnpjNumber. |
| opendata-insurance_api_alphanumeric_cnpj_test-module_v2-1 | Checks the unauthenticated open data personal insurance endpoint returns participant.cnpjNumber and society.cnpjNumber as alphanumeric CNPJs. |

</details>

# Spreadsheet

[CS-Alphanumeric-CNPJ.xlsx](uploads/1b65a667880d6a5cf6eed1381919b57b/CS-Alphanumeric-CNPJ.xlsx)

# Change history

<details>
<summary>2026 - 20 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 23/12/2026 | Customer Data now has one alphanumeric CNPJ plan per API, ten in all: Accounts, Consents, Customer Business, Customer Personal, Loans, Bank and Credit Fixed Incomes, Exchange, Funds and Variable Incomes. They replace customer-data_alphanumeric-cnpj_test-plan. Run the plan of the API you certify. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | The Payments, Automatic Payments, Enrollments and Credit Portability alphanumeric CNPJ plans moved to their product pages, because the suite now lists each under its product's profile. Their names and modules did not change. This page keeps Customer Data and Open Data. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 01/12/2026 | Alphanumeric CNPJ, payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5: every scheduled payment is now polled while RCVD, PDNG or ACCP, each with a fresh token, before SCHD is required. A payment still pending shortly after the POST no longer fails the module. | No | - |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 04/11/2026 | Eleven Open Data alphanumeric CNPJ modules that no plan offered were removed from the suite, among them the accounts, credit cards, loans and pension ones. No plan on this page changed and nothing a participant runs is different. | No | - |
| 30/10/2026 | The credit portability payment module for alphanumeric CNPJ validates its three responses against the version 1.1.0 schemas: the account data read, the identification patch and the payment post. | No | - |
| 06/10/2026 | Automatic Payments moved to v2.2.1, so the automatic payments plan on this page and its module names now read v2-2-1. A saved configuration keyed on the old names has to be updated. | No | - |
| 01/10/2026 | The automatic payments enrolment module for an alphanumeric CNPJ follows the enrolment limits after the enrolment has been edited, in step with the Enrollments v2.3.0 change. | No | - |
| 21/09/2026 | The consents module for an alphanumeric CNPJ was corrected, together with the operational limits modules at v3.3 and v3.4. | No | - |
| 21/09/2026 | The alphanumeric CNPJ consents module now generates a fresh x-fapi-interaction-id before the consent read, as the specification requires of every call to the consent endpoint. | No | - |
| 10/09/2026 | The payments module checks the DICT response for an alphanumeric CNPJ, and the payment amount it sends is the one the Central Bank defines for a DICT query. The creditor ISPB of that Pix follows the Central Bank registration. | No | [#2847](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2847) |
| 10/09/2026 | The consent modules were moved to the package of the version they actually target. Nothing a participant runs changed name or behaviour. | No | - |
| 04/09/2026 | Payments v4.0.1 left the suite, and the payments modules this page runs moved with it. The alphanumeric CNPJ checks now run against v5.0.0 only. | No | - |
| 04/09/2026 | The enrolment modules declare which directory fields they read when they extract the Software Statement. The alphanumeric CNPJ enrolment modules are among them. | No | - |
| 03/09/2026 | The credit portability payment module for alphanumeric CNPJ deletes its consent and unregisters its client at the end of every run, whatever error stopped it. | No | [#2859](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2859) |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 27/07/2026 | The account modules were renamed to 2.5.1 and their validators updated. | No | - |
| 22/07/2026 | The alphanumeric CNPJ tests now request the full investments grouping scope. | No | [#2827](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2827) |
| 30/06/2026 | All six Alphanumeric CNPJ plans released, one per area that handles a CNPJ. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*1 plan, 2 modules. Generated on 28/12/2026.*

<!-- assuretools:published 162158df64eee8 -->
