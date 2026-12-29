---
title: Phase 3 - Services
---

# Overview

Phase 3 covers payment initiation and the services built on top of it. In the
Conformance Suite the profile is still named "Phase 3 - Payment Initiation", so a
search for Payments lands here.

Three products, each on its own page because each breaks on its own schedule:
Payments v5.0.0, Automatic Payments v2.2.1, which covers sweeping and automatic
Pix, and Enrollments v2.3.0, which covers the no-redirect journey.

# Pages

| Page | Plans |
|---|---|
| [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | 8 |
| [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | 9 |
| [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | 5 |

# Spreadsheet

[CS-Phase-3-Services.xlsx](uploads/9275a89d16e42c4b20add2637b7b5101/CS-Phase-3-Services.xlsx)

# Change history

<details>
<summary>2026 - 53 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 23/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3 no longer fails a client registered beforehand with several redirect_uris. The response has to carry the same redirect_uris the test sent, instead of only the one of the run. | No | [#2946](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2946) |
| 22/12/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 02/12/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The alphanumeric CNPJ plan for this API, automatic-payments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The alphanumeric CNPJ plan for this API, enrollments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ plan for this API, payments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 01/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API v2.3.0, enrollments_api_excessive-dailyLimit-schd_test-module_v2-3: each scheduled payment is now polled while RCVD, PDNG, ACCP or ACPD before SCHD is required, and PDNG is accepted on the scheduled flow. A payment held for analysis no longer fails the module. | No | - |
| 01/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Alphanumeric CNPJ, payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5: every scheduled payment is now polled while RCVD, PDNG or ACCP, each with a fresh token, before SCHD is required. A payment still pending shortly after the POST no longer fails the module. | No | - |
| 01/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API v5.0.0 and Timezone, the recurring scheduled modules (custom, daily, weekly, monthly, large batch, patch, bulk cancel): every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending a minute after the POST no longer fails the module. | No | - |
| 10/11/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 29/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The consent edition modules for the account holder and the restrictive case were corrected, together with the automatic Pix retry path, and the token endpoint request carries the client authentication the endpoint expects. | No | - |
| 23/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The automatic Pix invalid dates later module sends referenceStartDate as D+8 instead of D+1, and the payment carries paymentReference R/D+8/P1W. A run prepared with the old dates no longer matches what the module sends. | No | [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903) |
| 23/10/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The recurring payments consent limit module builds its series to end after the scheduling limit instead of starting it hundreds of days ahead. The daily, weekly and monthly schedules changed shape, so a holder is refused on where the series finishes rather than on where it begins. | No | [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880) |
| 21/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The sweeping wrong creditor module takes the creditor identification from the configuration, so it runs with a CNPJ holder and not only a CPF. The identification travels in the proxy, not in the creditor account. | No | [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901) |
| 16/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Version 2.2.0 left the suite. Its four test plans, their modules and their swagger were removed, so there is nothing left to run on that version. Every plan that went has a v2.3.0 equivalent here, so no coverage was lost, but a run on v2.2.0 can no longer be repeated. | No | - |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments moved from v2.2.0 to v2.2.1. Every plan reads v2.2.1 in the suite and every module test name ends in v2-2-1. What the tests check did not change, but a saved configuration keyed on the old module names no longer matches and has to be updated. | No | - |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The payments pre-enrolment modules take a client credentials token for the sign options call and renew it after the wait, so a long run no longer fails on an expired token. | No | [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879) |
| 01/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Two modules were added to the automatic payments plan. They check the enrolment limits after the enrolment has been edited. | No | - |
| 11/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The payments and consents modules validate responses against the current version of the OpenAPI specification. | No | - |
| 10/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ payments module checks the DICT response for an alphanumeric CNPJ, and the payment amount it sends is the one the Central Bank defines for a DICT query. The creditor ISPB of that Pix follows the Central Bank registration. Recorded on the Alphanumeric CNPJ page when it happened. | No | [#2847](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2847) |
| 04/09/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Payments v4.0.1 left the suite, and the payment modules shared with this page moved to v5.0.0 with it. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Payments v4.0.1 left the suite, and the payment modules the enrolment plans share moved to v5.0.0 with it. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrolment modules that extract the Software Statement declare which directory fields they read, and the automatic payment limit and sign options modules were corrected at both v2.2 and v2.3. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The revoked top origin module registers the client through dynamic client management only, instead of registering it from scratch first. | No | - |
| 04/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The modules that extract the Software Statement declare which directory fields they read. | No | - |
| 04/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The three v4.0.1 plans left the suite, the core plan and the QRDN and timezone ones. Version 5.0.0 covers them and is the only Payments version selectable. | No | - |
| 03/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The modules no longer stop with Missing Resource URL when the configuration has no resource.resourceUrl: it is taken from the enrollments URL. The consent amount on these modules is 1 BRL. | No | [#2858](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2858) |
| 30/08/2026 | [Phase 3 - Services](Phase-3-Services) | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Release candidate 1 of version 2.3.0 released, with all four plans. | No | - |
| 24/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | A daily limit of zero is now rejected by the excessive daily limit test. | No | [#2832](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2832) |
| 22/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The token response scope check in both the FVP and the Conformance Suite now accepts an absent optional scope. | No | [#2614](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2614) |
| 03/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The state validation message was made clearer. | No | - |
| 30/06/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 26/06/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Ten plans built on superseded swagger versions left the suite in one clean-up: Automatic Payments v1.0.0 with its timezone and webhook plans, and the Automatic Sweeping and Automatic Pix plans at v2.1.0. All are covered by the v2.2.1 plans on this page. | No | - |
| 26/06/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Four no-redirect plans built on superseded swagger versions left the suite in one clean-up: payments and its webhook at v2.0.0 and v2.1.0. The v2.3.0 plans on this page cover them. | No | - |
| 25/05/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | A duplicate test finalisation that caused intermittent failures was removed. | No | [#2731](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2731) |
| 14/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The tests that depend on a two year window now use the agreed definition of that period. | No | - |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Payments API v5.0.0 plans reached stable. | No | - |
| 30/04/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The NFC flag is now sent as false when authorising a consent that is not NFC. | No | [#2689](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2689) |
| 24/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The server keys fetched from the organisation JWKS endpoint are now cached, so a run no longer fails with too many requests. | No | - |
| 11/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Change QRDN and Withdraw plans were added to version 5.0.0. | No | - |
| 08/04/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The x-fapi-interaction-id header was added to the modules that were missing it. | No | - |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Payments v5.0.0 plans moved to release candidate 1. | No | - |
| 25/03/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The FAPI interaction id is now handled consistently across the affected modules. | No | [#2587](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2587) |
| 16/03/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | A fresh client credentials token is now requested before polling, so a long test no longer fails on an expired token. | No | [#2542](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2542) |
| 11/03/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The expected 422 error codes were corrected in several modules. | No | [#2558](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2558) |
| 10/02/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The sweeping consent not authorised test now validates the field that says who rejected the consent. | No | - |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect journey plan reached v2.2.0 stable in the Conformance Suite. | No | - |
| 26/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrollment limits negative test now creates its own payment consent instead of reusing one. | No | [#2489](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2489) |
| 09/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Error responses are now validated against the specification rather than only by status code. | No | [#2487](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2487) |
| 09/01/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The payments consent request now sends the payment purpose field. | No | [#2483](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2483) |
| 07/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The FIDO authorize request bodies were corrected in several tests. | No | [#2481](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2481) |
| 02/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrollment test modules now validate the FIDO registration options returned by the server. | No | [#2473](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2473) |

</details>

<details>
<summary>2025 - 11 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 12/12/2025 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Version 5.0.0-beta.1 released: the core plan plus APDN, APES, QRDN and Timezone. | No | - |
| 02/10/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The automatic payments plan over an enrolment was released. | No | - |
| 02/10/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect automatic payments plan was released at v2.2.0-rc.2. | No | - |
| 27/09/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrolment plan and the payments plan were released. | No | - |
| 27/09/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments plan was released at v2.2.0-rc.2. | No | - |
| 23/08/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments webhook plan was released at v2.2. | No | - |
| 23/08/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The payments webhook plan was released. | No | - |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Version 2.2.0 released, with all eight plans: sweeping and automatic Pix, each with its core, webhook and timezone plans, plus the two retry plans. | No | - |
| 16/07/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The v1.0.0 Automatic Payments plan left the suite. v2.2.1 covers it. | No | - |
| 16/07/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The v1.3.1 no-redirect payments plan left the suite. The v2 plans cover it. | No | - |
| 14/01/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments and webhook plans were released at v2.1. | No | - |

</details>

<details>
<summary>2024 - 9 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 24/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The Automatic Pix retry plan was released at v2. | No | - |
| 23/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The retry auxiliary plan was released at v2. It leaves the consent in the state the retry plan needs. | No | - |
| 28/11/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The v2 set was completed: the core Automatic Payments plan, and the timezone and webhook plans for Automatic Pix. | No | - |
| 19/11/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Pix Payments released at v2. | No | - |
| 26/09/2024 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments webhook plan was released at v2. | No | - |
| 23/08/2024 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments plan was released at v2. | No | - |
| 16/07/2024 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The three v3 plans left the suite, the core plan and the QRDN and timezone ones. Version 4.0.1 covered them until it was retired in turn, and v5.0.0 covers them now. | No | - |
| 29/05/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The timezone plan was released at v1. | No | - |
| 26/02/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The webhook plan was released at v1. It covers the notification the receiver gets when a payment changes status. | No | - |

</details>

<details>
<summary>2023 - 5 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 08/12/2023 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The Automatic Payments plan was released at v1. | No | - |
| 24/11/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments released at v4, with the core plan and the QRDN and timezone plans. Version 4.0.1 is documented on this page under previous versions. | No | - |
| 15/09/2023 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The first no-redirect payments plan was released, at v1. | No | - |
| 01/08/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The QRDN plan was released at v3. | No | - |
| 14/07/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments released at v3, with the core plan and the timezone plan. Phase 3 had one unversioned page then, which is the address this page answers. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*Generated on 29/12/2026.*

<!-- assuretools:published 7c3b856465f03 -->
