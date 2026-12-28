---
title: Release Notes
---

# Overview

Every change recorded on the Conformance Suite pages, in one place, newest
first. Each row links to the page the change was made on, where the same entry
sits alongside the plans and modules it affected.

This page is built from those pages rather than written separately, so it
cannot say something they do not.

Breaking changes are listed by product, with the test plans and modules each one reached, on [Breaking Changes](Breaking-Changes).

# Every change


<details>
<summary>2026 - 175 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 23/12/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Customer Data now has one alphanumeric CNPJ plan per API, ten in all: Accounts, Consents, Customer Business, Customer Personal, Loans, Bank and Credit Fixed Incomes, Exchange, Funds and Variable Incomes. They replace customer-data_alphanumeric-cnpj_test-plan. Run the plan of the API you certify. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 23/12/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The alphanumeric CNPJ consents module moved from v3.3.1 to v3.4.0. It now stops at the start when the CNPJ in the configuration is missing, has only digits or does not follow the alphanumeric pattern, so fill it in before the run. | No | - |
| 23/12/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Seven Open Data plans of Exchange and Investments v1.1.0 have a new display name, in the same form as the others, for example Investments - Funds API - v1.1.0 - Conformance Suite. Look for that name when you create the plan. The technical names and the modules are the same. | No | - |
| 23/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3 no longer fails a client registered beforehand with several redirect_uris. The response has to carry the same redirect_uris the test sent, instead of only the one of the run. | No | [#2946](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2946) |
| 22/12/2026 | [DCR](DCR), [Optimised Journey v1.0](Optimized-Journey), [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different institution from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 21/12/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data: the modules check that the x-fapi-interaction-id they send is echoed back on every consent and Resources response that answers 200, and on the Resources polls that answer 202. | No | - |
| 14/12/2026 | [DCR](DCR) | DCR modules with an AE profile BRCAC: the new SSA is obtained with the current BRCAC, and a client the AE BRCAC fails to unregister is unregistered again with the current one, so none is left registered. The AE failure is still reported; a failed retry shows as a warning. | No | [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931) |
| 07/12/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data, every ping module: the bc-authorize request asks only for the scopes the consent's permissions cover, plus openid, consents and resources, as the CIBA relying party guide (4.3.3) requires. A scope the consent does not grant is no longer requested. | No | [#2935](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2935) |
| 07/12/2026 | [DCR](DCR) | Automatic FVP Mirror: the configuration form asks again for the CPF and the CNPJ, which the Certisign module added on 27/11 had hidden for the whole plan. The internal homologation plan is unchanged. | No | [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936) |
| 02/12/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The Payments, Automatic Payments, Enrollments and Credit Portability alphanumeric CNPJ plans moved to their product pages, because the suite now lists each under its product's profile. Their names and modules did not change. This page keeps Customer Data and Open Data. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The alphanumeric CNPJ plan for this API, credit-portability_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The alphanumeric CNPJ plan for this API, automatic-payments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The alphanumeric CNPJ plan for this API, enrollments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 02/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ plan for this API, payments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 01/12/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Alphanumeric CNPJ, payments_api_recurring-payments-daily-core_alphanumeric_cnpj_test-module_v5: every scheduled payment is now polled while RCVD, PDNG or ACCP, each with a fresh token, before SCHD is required. A payment still pending shortly after the POST no longer fails the module. | No | - |
| 01/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API v2.3.0, enrollments_api_excessive-dailyLimit-schd_test-module_v2-3: each scheduled payment is now polled while RCVD, PDNG, ACCP or ACPD before SCHD is required, and PDNG is accepted on the scheduled flow. A payment held for analysis no longer fails the module. | No | - |
| 01/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API v5.0.0 and Timezone, the recurring scheduled modules (custom, daily, weekly, monthly, large batch, patch, bulk cancel): every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending a minute after the POST no longer fails the module. | No | - |
| 25/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API v3.3.1 and v3.4.0, consents_api_permission-groups_test-module_v3-3-1 and _v3-4-0: outside Credit Operations, Investments and Exchanges, a 201 may now return only the complete groupings of the request the institution supports, with unsupported products removed whole. Before, every requested permission had to come back. | No | [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926) |
| 19/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: two modules added, ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1 and ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1. They create a consent for the Optimised Journey, sent with isLinked, and check it cannot be authorised through CIBA. With Consents - Offers Optimised Journey set to true, the holder must reject it with rejectedBy ASPSP and reason CONSENT_TECHNICAL_ISSUE, and the token endpoint must answer 400 access_denied with no token. Set to false, the consent must be refused at creation with 422 COMBINACAO_PERMISSOES_INCORRETA. The field is a new required self-declaration on the configuration form. | No | - |
| 19/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API v3.4.0: module added, consents_api_optimised-journey-not-offered_test-module_v3-4-0. It runs when the new required field Consents - Offers Optimised Journey is set to false, and expects every consent sent with isLinked to be refused with 422 COMBINACAO_PERMISSOES_INCORRETA, both with permissions outside the Optimised Journey set and with the accounts group the journey uses. It is skipped when the field is true. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data leaves beta: the plan is now v2.1.0, ciba_customer-data_PF-PJ_test-plan_v2-1. The beta.1 plan, ciba_customer-data_test-plan_v2-1 with ciba_consent-approval_ping_happy-path_test-module_v2-1, was removed from the suite. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: after the consent is authorised, the ping happy path and the redirect-start fallback modules, PF and PJ, call a data API the authorisation server declares in the Directory and expect 200. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: the client certificate on the ping notification must be published in the transport keys of its software statement in the Directory, and its CNPJ must match the registration number of the organisation that owns the authorisation server. | No | - |
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | Yes | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 13/11/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The module summaries were replaced with the text the Open Finance product team wrote for this version, in Portuguese and in English. What each module checks did not change. | No | - |
| 11/11/2026 | [Customer Data](CIBA/Customer-Data) | The consents access token is refreshed before the authorised check that follows the ping, so a token that expired during the wait no longer fails the check. Seven module summaries also said the receiver's access token where the token obtained is the transmitter's. | No | [#2919](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2919) |
| 11/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consents permission-groups modules now require three groups to be accepted: Credit Operations, Investments and Exchanges must answer 201. The other groups may still be refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES, as before. The Exchanges group was also logged under the Credit Operations name and now carries its own. | No | - |
| 10/11/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [Customer Data](CIBA/Customer-Data), [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0), [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B), [DCR](DCR), [FAPI-BR](FAPI-BR), [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data), [Optimised Journey v1.0](Optimized-Journey), [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [Customer Data](CIBA/Customer-Data), [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0), [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B), [DCR](DCR), [FAPI-BR](FAPI-BR), [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data), [Optimised Journey v1.0](Optimized-Journey), [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 06/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The resources unavailable module validates the Loans warranties response against the 2.7.0 schema, where it used 2.5.0. It moved with the Loans version; what the module checks is otherwise unchanged. | No | - |
| 04/11/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | Eleven Open Data alphanumeric CNPJ modules that no plan offered were removed from the suite, among them the accounts, credit cards, loans and pension ones. No plan on this page changed and nothing a participant runs is different. | No | - |
| 04/11/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The module payroll-credit-portability_api_proposer-rejected-discharge-paymentreversal_test-module_v1, which no plan offered, was removed from the suite. No plan on this page changed and nothing a participant runs is different. | No | - |
| 04/11/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Two modules that no plan offered were removed from the suite: preflight-check-operational-test-v2 and consents_api_client-limits_test-module_v3. No plan on this page changed and nothing a participant runs is different. | No | - |
| 04/11/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The earlier versions of the Investments and Exchange modules, which no plan offered any more, were removed from the suite. The plans on this page and the modules they run did not change. | No | - |
| 04/11/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Three modules that no plan offered were removed from the suite: dcr-subjectdn, dcr-test-attempt-client-takeover and payments_api_preflight_test-module. No plan on this page changed and nothing a participant runs is different. | No | - |
| 30/10/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The credit portability payment module for alphanumeric CNPJ validates its three responses against the version 1.1.0 schemas: the account data read, the identification patch and the payment post. | No | - |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | Yes | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The portability payload sends an alternative phone number for the customer contact when the one on the consent cannot be used. Every module of the plan is affected, since they share the step that builds the payload. | No | - |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The rejected portability module is gated on a new configuration field, Credit Portability - Offers Counteroffer, and it is REQUIRED: left blank the run errors. Set it to true to run the module, false to have it skipped, because offering a counteroffer is not something every institution does. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The version 1.1.0 modules validate against the version 1.1.0 schemas rather than inheriting the version 1.0.0 ones. The same change moved the two FVP plans to v1.1.0, so the production tests and this plan now read the same schemas. | No | - |
| 30/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Why the rejected portability module can be skipped: it polls for ten minutes waiting for the REJECTED status, and an institution that does not offer a counteroffer has no way to reach it. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 30/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans moved to version 2.7.0. The v2.6.0 test plan left the suite and the customer data happy path runs the 2.7.0 consents module in place of the 2.6.0 one. The response fixtures moved with it, so a 2.6.0 payload is no longer validated anywhere. | No | - |
| 30/10/2026 | [DCR](DCR) | The BRCAC plan is now DCR - BRCAC AE 2027 and takes two certificates from the configuration, one current BRCAC and one issued under the new ICP-Brasil AE profile, both from the same Software Statement. It no longer uses a hardcoded certificate. | No | - |
| 30/10/2026 | [DCR](DCR) | The module is now called dcr_api_brcac-ae-support_test-module, where it was dcr_api_brcac2022-support_test-module. It registers the Software Statement twice and removes each client before the next step, so the Software Statement must have no registered client when it starts. The payments consents module left the homologation plan, which runs the BRCAC module alone. | No | - |
| 29/10/2026 | [FAPI-BR](FAPI-BR) | The FAPI-BR plans take resource.businessEntityIdentification on the configuration form. A run for a personal customer validates the CPF and sets the Phase 2 product type from it. | No | - |
| 29/10/2026 | [FAPI-BR](FAPI-BR) | The manual plan was released at v2.2.1, with four modules: the request URI consumed at authentication and when it has expired, the minimum validity of the authorisation request, and a screen load that must not consume it. | No | [#2902](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2902) |
| 29/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The consent edition modules for the account holder and the restrictive case were corrected, together with the automatic Pix retry path, and the token endpoint request carries the client authentication the endpoint expects. | No | - |
| 23/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents v3.4.0 validates against the stable specification, and the extension module reads the consent with the version header the endpoint expects. | No | - |
| 23/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The automatic Pix invalid dates later module sends referenceStartDate as D+8 instead of D+1, and the payment carries paymentReference R/D+8/P1W. A run prepared with the old dates no longer matches what the module sends. | No | [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903) |
| 23/10/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The recurring payments consent limit module builds its series to end after the scheduling limit instead of starting it hundreds of days ahead. The daily, weekly and monthly schedules changed shape, so a holder is refused on where the series finishes rather than on where it begins. | No | [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880) |
| 22/10/2026 | [FAPI-BR](FAPI-BR) | The consent takes its product type and business entity from the documents in the configuration, instead of assuming them. | No | - |
| 21/10/2026 | [Customer Data](CIBA/Customer-Data) | The ping notification check validates the client certificate the holder presents and reports the verdict, instead of accepting any certificate that completes the handshake. | No | - |
| 21/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The sweeping wrong creditor module takes the creditor identification from the configuration, so it runs with a CNPJ holder and not only a CPF. The identification travels in the proxy, not in the creditor account. | No | [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901) |
| 16/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The v2.2.0 page was retired into this one. Its address redirects here and the change history of v2.2.0 continues in this table. | No | - |
| 16/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Version 2.2.0 left the suite. Its four test plans, their modules and their swagger were removed, so there is nothing left to run on that version. Every plan that went has a v2.3.0 equivalent here, so no coverage was lost, but a run on v2.2.0 can no longer be repeated. | No | - |
| 15/10/2026 | [Credit Portability](Credit-Portability) | Personal credit portability v1.0.0 left the suite and its page was retired into v1.1.0, which also dropped its release-candidate suffix. Both retired addresses redirect to the surviving page. | No | - |
| 15/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | This page took the v1.1.0 address, and the two retired addresses redirect here: the release-candidate one and the v1.0.0 page. | No | - |
| 14/10/2026 | [Customer Data](CIBA/Customer-Data) | Both plans show two optional fields, automated_ciba_approval_url and automated_ciba_approval_secret. Left blank, the run stays on the manual approval journey. | No | - |
| 14/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The suite dropped the release-candidate suffix and version 1.0.0 left the suite, so v1.1.0 is the only personal credit portability plan available. | No | [#2897](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2897) |
| 07/10/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent extension blocks that used 2300-01-01 are named Definite Expiration, which is what they check. The date itself did not change. | No | - |
| 06/10/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | Automatic Payments moved to v2.2.1, so the automatic payments plan on this page and its module names now read v2-2-1. A saved configuration keyed on the old names has to be updated. | No | - |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments moved from v2.2.0 to v2.2.1. Every plan reads v2.2.1 in the suite and every module test name ends in v2-2-1. What the tests check did not change, but a saved configuration keyed on the old module names no longer matches and has to be updated. | No | - |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The payments pre-enrolment modules take a client credentials token for the sign options call and renew it after the wait, so a long run no longer fails on an expired token. | No | [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879) |
| 01/10/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The automatic payments enrolment module for an alphanumeric CNPJ follows the enrolment limits after the enrolment has been edited, in step with the Enrollments v2.3.0 change. | No | - |
| 01/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Two modules were added to the automatic payments plan. They check the enrolment limits after the enrolment has been edited. | No | - |
| 30/09/2026 | [Customer Data](CIBA/Customer-Data) | The beta.1 plan negotiates its client scopes against what the authorisation server supports, as the beta.2 plan already did, instead of asking for the full set and being refused for a scope the holder does not offer. | No | - |
| 28/09/2026 | [Customer Data](CIBA/Customer-Data) | On the beta.1 plan, the happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2884](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2884) |
| 28/09/2026 | [Customer Data](CIBA/Customer-Data) | The happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2885](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2885) |
| 28/09/2026 | [FAPI-BR](FAPI-BR) | Page created. It carries the plans and modules read from the suite itself, and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/09/2026 | [FAPI-BR](FAPI-BR) | The FAPI-BR v2.2.1 plan was added, with four modules covering the request_uri rules in section 5.1 of the security profile. | No | - |
| 24/09/2026 | [Customer Data](CIBA/Customer-Data) | Register `software_backchannel_client_notification_endpoint` with the host in each module's setup step. It moved, and a software statement carrying the previous one receives no ping. | No | - |
| 24/09/2026 | [Customer Data](CIBA/Customer-Data) | The notification endpoint check became a check rather than a step that could alter the run, and in the sandbox it points at the mTLS host. | No | - |
| 22/09/2026 | [Customer Data](CIBA/Customer-Data) | The beta.1 plan was published again beside beta.2, in its earlier format, where the ping endpoint comes from software_api_webhook_uris. beta.2 carries all seven modules, personal and business customer, and takes the ping endpoint from backchannel_client_notification_endpoint. | No | [#2882](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2882) |
| 21/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The alphanumeric CNPJ consents module now generates a fresh x-fapi-interaction-id before the consent read, as the specification requires of every call to the consent endpoint. | No | - |
| 21/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The consents module for an alphanumeric CNPJ was corrected, together with the operational limits modules at v3.3 and v3.4. | No | - |
| 21/09/2026 | [Customer Data](CIBA/Customer-Data) | Corrections across all seven modules from the first round of testing against a holder. | No | - |
| 21/09/2026 | [Customer Data](CIBA/Customer-Data) | The CIBA customer data modules validate the access token's length, entropy and `expires_in` on the token response. | No | - |
| 21/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The operational limits modules for Consents v3.3.1 and v3.4.0 had a published step that read "Expect every single call to return a 600 times". It now reads that every one of the 600 calls must return 200, and that the response body is validated only on the first. The test always behaved that way. | No | - |
| 18/09/2026 | [Customer Data](CIBA/Customer-Data) | Four modules were added for the business customer: the ping happy and unhappy paths, the fallback from ping to poll, and the fallback from a redirect start into CIBA. The unhappy path checks that a consent sent without loggedUser.name is refused, which Consents v3.4.0 makes mandatory for a PJ client under CIBA. The plan moved to v2.1.0-beta.2 with them. | No | - |
| 18/09/2026 | [Customer Data](CIBA/Customer-Data) | The client scope is negotiated against what the authorisation server supports, instead of asserting the full set and being refused for a permission the holder does not offer. | No | - |
| 18/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents released at v3.4.0, with nineteen modules, the preflight check included: the consent lifecycle, the extension journey and the ways it is refused, expiry, access from a different client, deletion, operational limits, permission groups and revocation by the holder. | No | - |
| 18/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent read inside the revoked by holder and operational limits modules now carries an x-fapi-interaction-id, which the specification requires of every call to the consent endpoint. | No | - |
| 16/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | A loan contract whose instalment periodicity Credit Portability does not accept is now skipped when the contract is chosen. The periodicity is checked against the Credit Portability enum, which now includes DIARIO, and when the only eligible contract has one it does not accept, the module fails before POST /portabilities. | No | [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876) |
| 14/09/2026 | [DCR](DCR) | The single directory server registration test was retired from both DCR plans. Everything it checked is covered by the focused directory modules that replaced it, each of which names the check that failed instead of reporting one pass or fail for the whole registration. | No | [#2838](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2838) |
| 11/09/2026 | [Customer Data](CIBA/Customer-Data) | The plan gained the ping-to-poll and redirect-start fallback modules. | No | - |
| 11/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The with-warranty module accepts any warranty type, where it previously required one specific type and refused a contract carrying another. | No | [#2874](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2874) |
| 11/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The payments and consents modules validate responses against the current version of the OpenAPI specification. | No | - |
| 10/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent modules were moved to the package of the version they actually target. Nothing a participant runs changed name or behaviour. | No | - |
| 10/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The payments module checks the DICT response for an alphanumeric CNPJ, and the payment amount it sends is the one the Central Bank defines for a DICT query. The creditor ISPB of that Pix follows the Central Bank registration. | No | [#2847](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2847) |
| 10/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The negative extensions module fails with a clear message when the extension response omits expirationDateTime, instead of stopping with an internal error. The response must return the expirationDateTime the request set. | No | [#2869](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2869) |
| 10/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ payments module checks the DICT response for an alphanumeric CNPJ, and the payment amount it sends is the one the Central Bank defines for a DICT query. The creditor ISPB of that Pix follows the Central Bank registration. Recorded on the Alphanumeric CNPJ page when it happened. | No | [#2847](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2847) |
| 07/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The x-fapi module no longer requires PARAMETRO_INVALIDO in errors[].code for an invalid x-fapi-interaction-id. It requires an error body that follows ResponseErrorWithAbleAdditionalProperties. | No | [#2865](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2865) |
| 04/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | Payments v4.0.1 left the suite, and the payments modules this page runs moved with it. The alphanumeric CNPJ checks now run against v5.0.0 only. | No | - |
| 04/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The enrolment modules declare which directory fields they read when they extract the Software Statement. The alphanumeric CNPJ enrolment modules are among them. | No | - |
| 04/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | A module was added to Accounts v2.5.1 covering a balances response that reports no reserved amount. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 04/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.1 plan now asks for a second set of user credentials in its configuration. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 04/09/2026 | [DCR](DCR) | The PAGTO role plan for Payments v4.0.1 with Webhook v1.0.0 left the suite, following Payments v4.0.1 itself. The equivalent plan for Payments v5.0.0 with Webhook v1.3.0 is the one to run. | No | - |
| 04/09/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Payments v4.0.1 left the suite, and the payment modules shared with this page moved to v5.0.0 with it. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Payments v4.0.1 left the suite, and the payment modules the enrolment plans share moved to v5.0.0 with it. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrolment modules that extract the Software Statement declare which directory fields they read, and the automatic payment limit and sign options modules were corrected at both v2.2 and v2.3. | No | - |
| 04/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The revoked top origin module registers the client through dynamic client management only, instead of registering it from scratch first. | No | - |
| 04/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The modules that extract the Software Statement declare which directory fields they read. | No | - |
| 04/09/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The three v4.0.1 plans left the suite, the core plan and the QRDN and timezone ones. Version 5.0.0 covers them and is the only Payments version selectable. | No | - |
| 03/09/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The credit portability payment module for alphanumeric CNPJ deletes its consent and unregisters its client at the end of every run, whatever error stopped it. | No | [#2859](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2859) |
| 03/09/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The modules no longer stop with Missing Resource URL when the configuration has no resource.resourceUrl: it is taken from the enrollments URL. The consent amount on these modules is 1 BRL. | No | [#2858](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2858) |
| 01/09/2026 | [Customer Data](CIBA/Customer-Data) | The consent takes its product type and the documents it needs from the configuration instead of assuming them, and the resource read waits for the polling to return. | No | - |
| 01/09/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Identifiers and summaries were corrected, including the contract without signature module. | No | - |
| 01/09/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Identifiers and summaries were corrected across the negative and invalid status modules. | No | - |
| 31/08/2026 | [Optimised Journey v1.0](Optimized-Journey) | The sweeping and enrolment modules poll the Resources API and check what it returns, so the journey is verified against the resource and not only against the payment. | No | - |
| 30/08/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ), [CIBA](CIBA), [Customer Data](CIBA/Customer-Data), [Credit Portability](Credit-Portability), [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0), [Phase 2 and 4B - Customer Data](Phase-2-and-4B-Customer-Data), [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2), [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B), [DCR](DCR), [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data), [Optimised Journey v1.0](Optimized-Journey), [Phase 3 - Services](Phase-3-Services), [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | [Customer Data](CIBA/Customer-Data) | First beta released, with the ping happy path: register a CIBA enabled client, create the consent, call bc-authorize, receive the ping notification, exchange the auth_req_id for a token and reach the Resources API. | No | - |
| 28/08/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Release candidate 1 of v1.1.0 released, with seventeen modules covering the full status flow. | No | - |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Release candidate 1 of version 2.3.0 released, with all four plans. | No | - |
| 26/08/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.7.0. The v2.6.0 plan is still published, so both are selectable in the suite. | No | - |
| 27/07/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The account modules were renamed to 2.5.1 and their validators updated. | No | - |
| 27/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.0 plan left the suite. v2.5.1 replaces it and is the only Accounts plan selectable from here. | No | - |
| 24/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | A daily limit of zero is now rejected by the excessive daily limit test. | No | [#2832](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2832) |
| 22/07/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | The alphanumeric CNPJ tests now request the full investments grouping scope. | No | [#2827](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2827) |
| 22/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The token response scope check in both the FVP and the Conformance Suite now accepts an absent optional scope. | No | [#2614](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2614) |
| 17/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | A test module can now be switched on by a boolean field in the configuration form. | No | - |
| 17/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts released at v2.5.1. | No | - |
| 03/07/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The state validation message was made clearer. | No | - |
| 30/06/2026 | [Alphanumeric CNPJ](Alphanumeric-CNPJ) | All six Alphanumeric CNPJ plans released, one per area that handles a CNPJ. | No | - |
| 30/06/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0), [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1), [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0), [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 26/06/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Seventeen plans built on superseded swagger versions left the suite in one clean-up: Accounts 2.4.2, Credit Cards 2.3.1, Customer Personal and Business 2.2.1, Financings and Invoice Financings 2.2.0 and 2.3.0, Loans 2.3.0 to 2.5.0, Unarranged Accounts Overdraft 2.2.0 to 2.4.0, and Resources 3.0.0. Each has a later version on this page. A certification already issued is unaffected, a new run has to use the current plan. | No | - |
| 26/06/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Seventeen plans built on superseded swagger versions left the suite in one clean-up, covering the five investment APIs and their timezone plans at the versions they ran on before v1. Each has a later version on this page. | No | - |
| 26/06/2026 | [DCR](DCR) | The DCM PAGTO role webhook plan built on webhook swagger 1.0.0 left the suite in the clean-up of superseded versions. The v1.3.0 plan covers it. | No | - |
| 26/06/2026 | - | The sweeping transaction limit used by the tests was lowered. | No | [#2719](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2719) |
| 26/06/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Thirty-three plans built on superseded swagger versions left the suite in one clean-up, spanning Channels, Products and Services, Acquiring Services, Capitalization Bonds, Directory Registration, Exchange, Insurance, Investments and the Pension coverages. Each has a later version on this page. | No | - |
| 26/06/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Ten plans built on superseded swagger versions left the suite in one clean-up: Automatic Payments v1.0.0 with its timezone and webhook plans, and the Automatic Sweeping and Automatic Pix plans at v2.1.0. All are covered by the v2.2.1 plans on this page. | No | - |
| 26/06/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Four no-redirect plans built on superseded swagger versions left the suite in one clean-up: payments and its webhook at v2.0.0 and v2.1.0. The v2.3.0 plans on this page cover them. | No | - |
| 17/06/2026 | - | The payment polling sequence now accepts the ACPD status. | No | [#2686](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2686) |
| 25/05/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | A duplicate test finalisation that caused intermittent failures was removed. | No | [#2731](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2731) |
| 15/05/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The Accounts v2.5.0 and Credit Cards v2.4.0 plans reached stable. | No | - |
| 14/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The tests that depend on a two year window now use the agreed definition of that period. | No | - |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Payments API v5.0.0 plans reached stable. | No | - |
| 11/05/2026 | [Optimised Journey v1.0](Optimized-Journey) | The sweeping core module was extended: it now polls the Resources API, validates the self endpoint and checks the payment reaches ACSC, and it requires exactly one resource with status AVAILABLE. | Yes | [#2691](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2691) |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Capitalization bonds and the two pension coverage plans were released. | No | - |
| 30/04/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The NFC flag is now sent as false when authorising a consent that is not NFC. | No | [#2689](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2689) |
| 28/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The accounts and credit card plans were reissued for the personal and the business customer, and the v1.1.0 credit card and financings plans they replace left the suite. | No | - |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The CNPJ pattern in the Open Data specifications was updated to accept the alphanumeric format. | No | - |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Twenty-seven plans released together: the personal and business product APIs at v1.1.0, the five channel APIs at v2.1.0, and the opendata APIs for insurance, acquiring services and exchange. | No | - |
| 24/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The server keys fetched from the organisation JWKS endpoint are now cached, so a run no longer fails with too many requests. | No | - |
| 23/04/2026 | - | The customer data tests no longer send a duplicate consent scope in the pushed authorization request. | No | [#2628](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2628) |
| 17/04/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.6.0. | No | - |
| 11/04/2026 | [DCR](DCR) | The PAGTO role plan for Payments v5.0.0 with Webhook v1.3.0 was released. It runs the same five checks as the v4.0.1 plan against the newer versions. | No | - |
| 11/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Change QRDN and Withdraw plans were added to version 5.0.0. | No | - |
| 09/04/2026 | - | The credit cards page size modules were corrected. | No | - |
| 08/04/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The x-fapi-interaction-id header was added to the modules that were missing it. | No | - |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The Payments v5.0.0 plans moved to release candidate 1. | No | - |
| 30/03/2026 | - | The scheduled Pix verification test in enrollments was corrected. | No | - |
| 27/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards v2.4.0-beta.2 and Accounts v2.5.0-beta.2 were released. | No | - |
| 25/03/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The FAPI interaction id is now handled consistently across the affected modules. | No | [#2587](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2587) |
| 20/03/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The Payroll Credit Portability v1.0.0 beta 2 plan was added. | No | - |
| 16/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal and Customer Business released at v2.3.0. | No | - |
| 16/03/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Exchange moved to v1.1.0, and the plan that runs it was replaced. | No | - |
| 16/03/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | A fresh client credentials token is now requested before polling, so a long test no longer fails on an expired token. | No | [#2542](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2542) |
| 13/03/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Timezone plans added for funds, treasure titles and variable incomes. | No | - |
| 11/03/2026 | - | An intermittent failure caused by a test trying to finish more than once was fixed. | No | - |
| 11/03/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The expected 422 error codes were corrected in several modules. | No | [#2558](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2558) |
| 09/03/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | The scopes requested by the payroll credit portability invalid consent test were corrected. | No | [#2559](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2559) |
| 18/02/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1), [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The OAS validators now check the format of the response body, not only its schema. | No | [#2548](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2548) |
| 13/02/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five investment APIs were released: bank fixed incomes, credit fixed incomes, funds, treasure titles and variable incomes, with the timezone plans for the first two. | No | - |
| 12/02/2026 | - | The credit portability payment reversal test was removed. | No | - |
| 10/02/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The sweeping consent not authorised test now validates the field that says who rejected the consent. | No | - |
| 30/01/2026 | - | The automatic Pix scheduling retry test now follows the retry window defined by the specification. | No | [#2511](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2511) |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect journey plan reached v2.2.0 stable in the Conformance Suite. | No | - |
| 26/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrollment limits negative test now creates its own payment consent instead of reusing one. | No | [#2489](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2489) |
| 22/01/2026 | - | The business entity permissions module was corrected to request the permissions the endpoint requires. | No | [#2484](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2484) |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources v3.1.0 released, together with financings, invoice financings and unarranged accounts overdraft at v2.4 and v2.5. | No | - |
| 09/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Error responses are now validated against the specification rather than only by status code. | No | [#2487](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2487) |
| 09/01/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The payments consent request now sends the payment purpose field. | No | [#2483](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2483) |
| 08/01/2026 | [Optimised Journey v1.0](Optimized-Journey) | The Optimised Journey v1.0 plan gained the unhappy path scenarios for the no-redirect journey. | No | - |
| 07/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The FIDO authorize request bodies were corrected in several tests. | No | [#2481](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2481) |
| 02/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrollment test modules now validate the FIDO registration options returned by the server. | No | [#2473](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2473) |

</details>

<details>
<summary>2025 - 23 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 12/12/2025 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Version 5.0.0-beta.1 released: the core plan plus APDN, APES, QRDN and Timezone. | No | - |
| 08/12/2025 | [Optimised Journey v1.0](Optimized-Journey) | The core plan was released. It proves the journey is refused where the specification does not allow it: on the Payments and Automatic Pix APIs, and when the consent carries the wrong permissions. | No | - |
| 29/11/2025 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Release candidate 1 released, with twenty-one modules. | No | - |
| 14/11/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents v3.3.0 released as a beta. The plan has since moved to v3.3.1. | No | - |
| 04/11/2025 | [Optimised Journey v1.0](Optimized-Journey) | The Automatic Payments sweeping journey and the Enrollments no-redirect journey were both released, each with its core flow plus the invalid-PAR, missing-journey-object and revocation checks. | No | - |
| 02/10/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The automatic payments plan over an enrolment was released. | No | - |
| 02/10/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect automatic payments plan was released at v2.2.0-rc.2. | No | - |
| 27/09/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The enrolment plan and the payments plan were released. | No | - |
| 27/09/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments plan was released at v2.2.0-rc.2. | No | - |
| 23/08/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments webhook plan was released at v2.2. | No | - |
| 23/08/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The payments webhook plan was released. | No | - |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Version 2.2.0 released, with all eight plans: sweeping and automatic Pix, each with its core, webhook and timezone plans, plus the two retry plans. | No | - |
| 16/07/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The v1.0.0 Automatic Payments plan left the suite. v2.2.1 covers it. | No | - |
| 16/07/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The v1.3.1 no-redirect payments plan left the suite. The v2 plans cover it. | No | - |
| 09/05/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The first credit portability plan was released, as v1.0.0-beta.1. | No | - |
| 09/05/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | The v1.0.0 plan was released. | No | - |
| 14/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft released at v2.4. | No | - |
| 07/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans released at v2.4. | No | - |
| 22/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Timezone plans added for Bank Fixed Incomes and Credit Fixed Incomes at v1. | No | - |
| 17/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Variable Incomes released at v1.2.1, with its timezone plan and twelve modules covering the broker note and the operational limits. | No | - |
| 14/01/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments and webhook plans were released at v2.1. | No | - |
| 13/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Credit Fixed Incomes released at v1, with nine modules. | No | - |
| 09/01/2025 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Bank Fixed Incomes released at v1, with ten modules. | No | - |

</details>

<details>
<summary>2024 - 23 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 24/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The Automatic Pix retry plan was released at v2. | No | - |
| 23/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The retry auxiliary plan was released at v2. It leaves the consent in the state the retry plan needs. | No | - |
| 13/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings released at v2.3. | No | - |
| 03/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft and Financings released at v2.3. | No | - |
| 28/11/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The v2 set was completed: the core Automatic Payments plan, and the timezone and webhook plans for Automatic Pix. | No | - |
| 19/11/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Pix Payments released at v2. | No | - |
| 04/11/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents released at v3.1. | No | - |
| 26/09/2024 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments webhook plan was released at v2. | No | - |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The v1 plans for Customer Personal and Customer Business left the suite. Both are covered at v2.1 here. | No | - |
| 23/08/2024 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The no-redirect payments plan was released at v2. | No | - |
| 19/07/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The v1 plans for Accounts, Loans, Financings and Invoice Financings left the suite. Each has a v2 equivalent on this page, so nothing stopped being testable, but a run on the v1 plan can no longer be repeated. | No | - |
| 19/07/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Twenty-one plans on the first swagger versions left the suite: the five Channels plans, the twelve Products and Services plans, Capitalization Bonds, Personal Insurance and the two Pension coverages. Each has a later version on this page. | No | - |
| 16/07/2024 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The v2.1.0 consents and resources plans left the suite, with the two Phase 4b consent modules only those plans used. The v2 plans cover the same ground. | No | - |
| 16/07/2024 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The three v3 plans left the suite, the core plan and the QRDN and timezone ones. Version 4.0.1 covered them until it was retired in turn, and v5.0.0 covers them now. | No | - |
| 11/07/2024 | [DCR](DCR) | The DCM DADOS role plan left the suite, with its subject DN module. | No | - |
| 29/05/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The timezone plan was released at v1. | No | - |
| 22/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal and Customer Business released at v2.1. | No | - |
| 21/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts released at v2.4. | No | - |
| 22/04/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The Personal Insurance plan was released at v2. | No | - |
| 02/04/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Capitalization Bonds and the two Pension coverage plans, risk and survival, were released at v2. | No | - |
| 26/02/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The webhook plan was released at v1. It covers the notification the receiver gets when a payment changes status. | No | - |
| 29/01/2024 | [DCR](DCR) | The PAGTO role plan built on the v2 payments modules left the suite, with the forty-four modules only it used. The DCR plans that remain cover the role against the current payments versions. | No | - |
| 29/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The Admin API plan was released. | No | - |

</details>

<details>
<summary>2023 - 20 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 23/12/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The Exchange API test plan was released. | No | - |
| 16/12/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources released at v3, and the consents plan gained a preflight module that checks the consent is usable before the rest of the plan runs. | No | - |
| 15/12/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consent extensions released at v3. | No | - |
| 08/12/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The five Channels plans were released at v2: banking agents, branches, electronic channels, phone channels and shared automated teller machines. | No | - |
| 08/12/2023 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | The Automatic Payments plan was released at v1. | No | - |
| 24/11/2023 | [DCR](DCR) | The PAGTO role plan for Payments v4.0.1 with Webhook v1.0.0 was released, covering webhook registration, removal, retry after a failed delivery, and delivery on both immediate and scheduled payment status changes. | No | - |
| 24/11/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments released at v4, with the core plan and the QRDN and timezone plans. Version 4.0.1 is documented on this page under previous versions. | No | - |
| 16/11/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Twelve Products and Services plans were released at v1, one per product for the personal and the business customer: accounts, credit cards, financings, invoice financings, loans and unarranged account overdraft. | No | - |
| 23/10/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The JWT consent extensions plan was released at v2, alongside the existing one. A participant that signs its extension request runs this one. | No | - |
| 06/10/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | The consent extensions plan was released at v2. | No | - |
| 15/09/2023 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | The first no-redirect payments plan was released, at v1. | No | - |
| 30/08/2023 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Test plans for Accounts, Credit Cards, Loans, Financings, Invoice Financings and Unarranged Accounts Overdraft released at version 2.1. | No | - |
| 18/08/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five Investments APIs were updated to v1.0.0. | No | - |
| 01/08/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | The QRDN plan was released at v3. | No | - |
| 21/07/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The timezone test modules were moved into separate test plans. | No | - |
| 14/07/2023 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments released at v3, with the core plan and the timezone plan. Phase 3 had one unversioned page then, which is the address this page answers. | No | - |
| 29/06/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The Directory Registration plan was released. | No | - |
| 21/06/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The five Investments APIs were updated to v1.0.0-rc2.0. | No | - |
| 21/06/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The Phase 4b consents and resources plans were released at v2. | No | - |
| 31/05/2023 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | The first five Investments API test plans were released at v1.0.0-rc1.0: bank fixed incomes, credit fixed incomes, variable incomes, funds and treasure titles. | No | - |

</details>

<details>
<summary>2022 - 7 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 25/10/2022 | [DCR](DCR) | The FVP homologation plan was released. | No | - |
| 29/09/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Certification opened for the Phase 2 v2 APIs, with requests accepted on the Open Finance Service Desk. | No | - |
| 29/09/2022 | [DCR](DCR) | The DADOS role plan was released, covering the happy path, an attempted takeover of a client belonging to another participant, and the refusal of the resources scope to an assertion that does not carry the role. | No | - |
| 13/09/2022 | [DCR](DCR) | First DCR plans released: registration with a certificate in the new BRCAC format, and a registration with the full scope set that deliberately leaves the client in place. | No | - |
| 02/08/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Tests released in a Beta version, based on version 2.0.1 of the APIs. | No | - |
| 22/07/2022 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Tests released in an Alpha version, based on version 2.0.0 of the APIs. | No | - |
| 04/01/2022 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | The common Status and Outages plans were released. | No | - |

</details>

# Version changes

Every time a plan's version moved in the suite, read from the plan's own name. The same rows are in the Version history of each page.

<details>
<summary>2026 - 90 changes</summary>

| Date | Page | Test plan | Version | What happened |
|---|---|---|---|---|
| 02/12/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite | 2.2.1 | Version made available |
| 02/12/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite | 1.1.0 | Version made available |
| 02/12/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite | 2.3.0 | Version made available |
| 02/12/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Alphanumeric CNPJ - Conformance Suite | 5.0.0 | Version made available |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA - v2.1.0 - Customer Data - Conformance Suite | 2.1.0 | Version made available |
| 14/10/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.2.1 | Version made available |
| 06/10/2026 | [Optimised Journey v1.0](Optimized-Journey) | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite | 2.2.1 | Version made available |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite | 2.3.0 | Version made available |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Conformance Suite | 2.3.0 | Version made available |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments - Conformance Suite | 2.3.0 | Version made available |
| 02/10/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.3.0 | Version made available |
| 02/10/2026 | [Optimised Journey v1.0](Optimized-Journey) | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite | 2.3.0 | Version made available |
| 18/09/2026 | [Customer Data](CIBA/Customer-Data) | CIBA - v2.1.0 - Customer Data - Conformance Suite | 2.1.0-beta.2 | Version made available |
| 18/09/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.4.0 | Version made available |
| 28/08/2026 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.1.0-rc.1 | Version made available |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite | 2.3.0-rc.1 | Version made available |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Conformance Suite | 2.3.0-rc.1 | Version made available |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments - Conformance Suite | 2.3.0-rc.1 | Version made available |
| 28/08/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.3.0-rc.1 | Version made available |
| 26/08/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.7.0 | Version made available |
| 17/07/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.5.1 | Version made available |
| 26/06/2026 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.2.0 | Version made available |
| 26/06/2026 | [Optimised Journey v1.0](Optimized-Journey) | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite | 2.2.0 | Version made available |
| 26/06/2026 | [Optimised Journey v1.0](Optimized-Journey) | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite | 2.2.0 | Version made available |
| 22/05/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite | 1.0.0-rc.1 | Version made available |
| 15/05/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.5.0 | Version made available |
| 15/05/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards API - v2.4.0 - Conformance Suite | 2.4.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - APDN - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - APES - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Change QRDN - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - QRDN - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Timezone - Conformance Suite | 5.0.0 | Version made available |
| 12/05/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Withdraw - Conformance Suite | 5.0.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Capitalization Bonds API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Investments - Bank Fixed Income API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Investments - Credit Fixed Incomes API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Investments - Funds API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Investments - Treasure Titles API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Investments - Variable Incomes API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Risk Coverages API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 05/05/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Survival Coverages API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Accounts API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Credit Card API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Financings API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Invoice Financings API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Loans API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Insurance - Personal Insurance API - v2.1.0 - Conformance Suite | 2.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Accounts API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Credit Card API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Financings API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Invoice Financings API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Loans API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Unarranged Account Business Overdraft API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 24/04/2026 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Unarranged Account Personal Overdraft API - v1.1.0 - Conformance Suite | 1.1.0 | Version made available |
| 17/04/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.6.0 | Version made available |
| 07/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - QRDN - Conformance Suite | 5.0.0-rc.1 | Version made available |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - APDN - Conformance Suite | 5.0.0-rc.1 | Version made available |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - APES - Conformance Suite | 5.0.0-rc.1 | Version made available |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Conformance Suite | 5.0.0-rc.1 | Version made available |
| 06/04/2026 | [Payments API v5.0.0](Phase-3-Services/Payments-v5.0.0) | Payments API - v5.0.0 - Timezone - Conformance Suite | 5.0.0-rc.1 | Version made available |
| 27/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.5.0-beta.2 | Version made available |
| 27/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards API - v2.4.0 - Conformance Suite | 2.4.0-beta.2 | Version made available |
| 20/03/2026 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 16/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.3.0 | Version made available |
| 16/03/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.3.0 | Version made available |
| 13/02/2026 | [Phase 4B](Phase-2-and-4B-Customer-Data/Phase-4B) | Variable Incomes API - v1.3.0 - Conformance Suite | 1.3.0 | Version made available |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite | 2.2.0 | Version made available |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Conformance Suite | 2.2.0 | Version made available |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments - Conformance Suite | 2.2.0 | Version made available |
| 27/01/2026 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.2.0 | Version made available |
| 12/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.3.1 | Version made available |
| 12/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.3.1 | Version made available |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Financings API - v2.4.0 - Conformance Suite | 2.4.0 | Version made available |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings API - v2.4.0 - Conformance Suite | 2.4.0 | Version made available |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources API - v3.1.0 - Conformance Suite | 3.1.0 | Version made available |
| 09/01/2026 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | 2.5.0 | Version made available |

</details>

<details>
<summary>2025 - 67 changes</summary>

| Date | Page | Test plan | Version | What happened |
|---|---|---|---|---|
| 01/12/2025 | [Payroll Credit Portability v1.0.0-rc.1](Credit-Portability/Payroll-v1.0.0-rc.1) | Payroll Credit Portability API - v1.0.0-rc.1 - Conformance Suite | 1.0.0-beta.1 | Name corrected: the plan had been labelled with a later version |
| 27/11/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite | 2.2.0-rc.3 | Version made available |
| 27/11/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Conformance Suite | 2.2.0-rc.3 | Version made available |
| 27/11/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments - Conformance Suite | 2.2.0-rc.3 | Version made available |
| 27/11/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.2.0-rc.3 | Version made available |
| 14/11/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.3.0 | Version made available |
| 14/11/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.3.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.2.0 | Version made available |
| 24/10/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.2.0 | Version made available |
| 16/10/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 27/09/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.2.0-rc.2 | Name corrected: the plan had been labelled with a later version |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 25/09/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.2.0-rc.2 | Version made available |
| 23/08/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.2.0 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 05/08/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.2.0-rc.1 | Version made available |
| 04/08/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.0.0-rc.1 | Version made available |
| 27/06/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.0.0-beta.3 | Version made available |
| 04/06/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.4.2 | Version made available |
| 02/06/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.2.1 | Version made available |
| 02/06/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.2.1 | Version made available |
| 26/05/2025 | [Personal Credit Portability v1.1.0](Credit-Portability/Personal-v1.1.0) | Credit Portability API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 23/05/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.5.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.1.0 | Version made available |
| 25/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.1.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.0.0 | Version made available |
| 06/04/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.0.0 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/02/2025 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 14/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | 2.4.0 | Version made available |
| 07/02/2025 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.4.0 | Version made available |
| 14/01/2025 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.1.0 | Version made available |

</details>

<details>
<summary>2024 - 122 changes</summary>

| Date | Page | Test plan | Version | What happened |
|---|---|---|---|---|
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 17/12/2024 | [Automatic Payments API v2.2.1](Phase-3-Services/Automatic-Payments-v2.2.1) | Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 13/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings API - v2.4.0 - Conformance Suite | 2.3.0 | Version made available |
| 04/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.2.0 | Version made available |
| 04/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.2.0 | Version made available |
| 03/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Financings API - v2.4.0 - Conformance Suite | 2.3.0 | Version made available |
| 03/12/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | 2.3.0 | Version made available |
| 04/11/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.1.0 | Version made available |
| 04/11/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.1.0 | Version made available |
| 29/10/2024 | [Enrollments API v2.3.0](Phase-3-Services/Enrollments-v2.3.0) | Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | 2.0.0 | Version made available |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.4.1 | Version made available |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.2.0 | Version made available |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.2.0 | Version made available |
| 13/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.3.0 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Accounts API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Credit Card API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Financings API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Loans API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.0.1 | Version made available |
| 09/09/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards API - v2.4.0 - Conformance Suite | 2.3.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Accounts API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Credit Card API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Financings API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Loans API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 09/09/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Unarranged Account Personal Overdraft API - v1.1.0 - Conformance Suite | 1.0.1 | Version made available |
| 16/08/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.0.1 | Version made available |
| 16/08/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.0.1 | Version made available |
| 06/08/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings API - v2.4.0 - Conformance Suite | 2.2.0 | Version made available |
| 05/08/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Financings API - v2.4.0 - Conformance Suite | 2.2.0 | Version made available |
| 05/08/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | 2.2.0 | Version made available |
| 22/07/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.4.0-rc.1 | Version made available |
| 22/07/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.1.0-rc.2 | Version made available |
| 22/07/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.1.0-rc.2 | Version made available |
| 28/06/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.4.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 28/06/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.1.0-beta.3 | Version made available |
| 28/06/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.1.0-beta.3 | Version made available |
| 06/06/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.1.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 06/06/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.1.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 31/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Admin API - v2.0.1 - Conformance Suite | 2.0.1 | Version made available |
| 31/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Outages API - v2.0.1 - Conformance Suite | 2.0.1 | Version made available |
| 31/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Status API - v2.0.1 - Conformance Suite | 2.0.1 | Version made available |
| 27/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards API - v2.4.0 - Conformance Suite | 2.3.0 | Version made available |
| 27/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.2.0 | Version made available |
| 23/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Capitalization Bonds API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 23/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Insurance - Personal Insurance API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 23/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Risk Coverages API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 23/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Survival Coverages API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 22/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Business API - v2.3.0 - Conformance Suite | 2.1.0 | Version made available |
| 22/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Customer Personal API - v2.3.0 - Conformance Suite | 2.1.0 | Version made available |
| 21/05/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.4.0 | Version made available |
| 03/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Capitalization Bonds API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 03/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Insurance - Personal Insurance API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 03/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Risk Coverages API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 03/05/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Pension - Survival Coverages API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 26/03/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.0.0 | Version made available |
| 26/03/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.0.0 | Version made available |
| 26/03/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources API - v3.1.0 - Conformance Suite | 3.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Accounts API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Credit Card API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Financings API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Loans API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Outages API - v2.0.1 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Status API - v2.0.1 - Conformance Suite | 2.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Accounts API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Credit Card API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Financings API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Loans API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 05/03/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Unarranged Account Personal Overdraft API - v1.1.0 - Conformance Suite | 1.0.0 | Version made available |
| 09/02/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.0.0-rc.2 | Version made available |
| 09/02/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.0.0-rc.2 | Version made available |
| 09/02/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.0.0-rc.2 | Version made available |
| 09/02/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.0.0-rc.2 | Version made available |
| 09/02/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.0.0-rc.2 | Version made available |
| 08/02/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Resources API - v3.1.0 - Conformance Suite | 3.0.0-rc.1 | Version made available |
| 02/02/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.3.1 - Conformance Suite | 3.0.0-rc.1 | Name corrected: the plan had been labelled with a later version |
| 02/02/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Consents API - v3.4.0 - Conformance Suite | 3.0.0-rc.1 | Name corrected: the plan had been labelled with a later version |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Accounts API - v2.5.1 - Conformance Suite | 2.2.0 | Version made available |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Credit Cards API - v2.4.0 - Conformance Suite | 2.2.0 | Version made available |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Financings API - v2.4.0 - Conformance Suite | 2.1.0 | Version made available |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Invoice Financings API - v2.4.0 - Conformance Suite | 2.1.0 | Version made available |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Loans API - v2.7.0 - Conformance Suite | 2.1.0 | Version made available |
| 31/01/2024 | [Phase 2](Phase-2-and-4B-Customer-Data/Phase-2) | Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | 2.1.0 | Version made available |
| 25/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 25/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.0.0-rc.1 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Accounts API - v1.1.0 - Conformance Suite | 1.0.0-rc.1 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Banking Agents API - v2.1.0 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Branches API - v2.1.0 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Electronic Channels API - v2.1.0 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Phone Channels API - v2.1.0 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Channels - Shared Automated Teller Machines API - v2.1.0 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 23/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Accounts API - v1.1.0 - Conformance Suite | 1.0.0-rc.1 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Accounts API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Credit Card API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Financings API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Business Loans API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Accounts API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Credit Card API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Financings API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Invoice Financings API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Personal Loans API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |
| 05/01/2024 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Unarranged Account Personal Overdraft API - v1.1.0 - Conformance Suite | 1.0.0-beta.2 | Version made available |

</details>

<details>
<summary>2023 - 4 changes</summary>

| Date | Page | Test plan | Version | What happened |
|---|---|---|---|---|
| 22/12/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Outages API - v2.0.1 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 22/12/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Status API - v2.0.1 - Conformance Suite | 2.0.0-beta.2 | Version made available |
| 18/09/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Outages API - v2.0.1 - Conformance Suite | 2.0.0-beta.1 | Version made available |
| 18/09/2023 | [Phase 1 and 4A - Open Data](Phase-1-4A-Open-Data) | Common - Status API - v2.0.1 - Conformance Suite | 2.0.0-beta.1 | Version made available |

</details>

_Generated on 28/12/2026 from the change history of every page._

<!-- assuretools:published 1497dd6308af51 -->
