---
title: Release Notes
---

[← FVP](FVP/EN)

# FVP - Tool Release Notes

This page gathers the FVP release notes, recording the relevant changes to the tool and to the test plans. Entries are grouped by year, most recent first; each year is collapsed and opens when clicked.

<details>
<summary>2026 - 107 changes</summary>

**24 Dec · Behaviour** - An open test finds its ticket even when the module's version changes

The Manual FVP looked for the ticket by the module's full name, and every version change lost the ticket. The fvp prefix and the version at the end of the name no longer count, so tickets opened for an earlier version get the note and are closed again. Scheduled tests did not change. The criteria are on the Test Manager page.

**23 Dec · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP and 3 more** - When the authorization returns empty, seven modules now say whether your login to the tool was still valid at that moment: the six Optimised Journey ones that expect a refusal and the invalid scope one of Automatic Payments v2.2.1. They used to show a generic login message even when it was. [#2945](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2945)

**23 Dec · Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP** - Automatic Pix scheduling, modules retry_2-3 and successful-retry_2-3: the test now stops when today does not have exactly one payment with status RJCT, instead of sending the retry anyway. Run them only after the original payment is rejected. [#2941](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2941)

**22 Dec · Automatic FVP** - New DCR module with the BRCAC issued by Soluti under the AE profile

The dcr_api_fvp-brcac-ae-support-soluti_test-module module joined the plan. It does what the Certisign and Serpro ones do, with the AE certificate issued by Soluti: it registers a client with the current BRCAC, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one.

**22 Dec · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP and 10 more** - Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939)

**22 Dec · Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP** - Optimised Journey v1.0, Enrollments, Open FVP, the balances and revoked-consent modules: the client_credentials token is renewed after the long waits, so a token lifetime of 300s at the AS (brand) no longer fails the enrollment revocation or the calls after the Resources poll with 401. [#2944](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2944)

**18 Dec · Automatic FVP** - The DCR module with Sandbox credentials is back in the plan

The dcr_api_fvp-sandbox-credentials_test-module module is back in the DCR plan. It attempts a registration with Sandbox certificates and expects the production server to refuse it, with a 4xx answer or a failed TLS handshake. As the registration is refused, it leaves no client behind.

**14 Dec · Automatic FVP** - New DCR module with the BRCAC issued by Serpro under the AE profile

The dcr_api_fvp-brcac-ae-support-serpro_test-module module joined the plan. It does what the Certisign one does, with the AE certificate issued by Serpro: it registers a client with the current BRCAC, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one.

**14 Dec · Automatic FVP** - The AE BRCAC DCR modules no longer leave a client registered

The modules using the AE profile BRCAC obtain the new SSA from the Directory with the current BRCAC. If removing a client with the AE BRCAC fails, the module tries again with the current one, so that no client is left registered. The AE failure is still reported, and a retry that also fails shows as a warning.

**09 Dec · Automatic FVP** - The DCR module with Sandbox credentials left the plan

The dcr_api_fvp-sandbox-credentials_test-module module, which attempted a registration with Sandbox certificates and expected it to be refused, was removed from the suite and left the DCR plan.

**07 Dec · Automatic FVP Mirror - Open FVP** - Automatic FVP Mirror: the configuration form asks again for the CPF and the CNPJ, which the Certisign module added on 27/11 had hidden for the whole plan. The internal homologation plan is unchanged. [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936)

**04 Dec · Automatic FVP** - The Certisign DCR module left maintenance [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931)

The dcr_api_fvp-brcac-ae-support-certisign_test-module module, added on 27/11 and put under maintenance the same day, counts again: a failure of it opens and keeps the Automatic FVP DCR ticket like any other module's.

**03 Dec · Automatic FVP Mirror - Open FVP** - The form guidance now asks to leave Type, Cycle and SD Ticket blank. Those fields belong to the monitoring runs, and a run of this plan does not change an Automatic FVP ticket.

**01 Dec · Payments API - v5.0.0 - Open FVP** - Payments API v5.0.0 Open FVP, the recurring custom, custom-not-cancelled, monthly and patch modules: every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending shortly after the POST no longer fails the module.

**01 Dec · Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP** - Enrollments API v2.3.0 Payments Scheduling Restricted FVP, enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5: every scheduled payment is now polled while RCVD, PDNG or ACCP before SCHD is required. A payment still pending shortly after the POST no longer fails the module.

**27 Nov · Automatic FVP** - New DCR module with the BRCAC issued by Certisign under the AE profile

A new module checks the server accepts, for the same Software Statement, both the current BRCAC and the one issued by Certisign under the ICP-Brasil AE profile: it registers a client with the current one, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one. The certificates are FVP's own.

**25 Nov · Automatic FVP** - Permission groups: unsupported products may leave the consent [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926)

In the permission groups module, a 201 may return only the complete permission groupings of the request that the AS (brand) supports, removing whole the products it does not offer. Before, every requested permission had to come back. Credit Operations, Investments and Exchanges still require a 201 with every permission.

**20 Nov · New Testers Onboarding - Account Enablement** - On the data flow, the account enablement module no longer calls the Resources and Accounts APIs: the account counts as enabled once the consent reaches AUTHORISED. [#2915](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2915)

The consent is created with no expiry date and deleted afterwards. The payment flow did not change.

**17 Nov · Payments API - v5.0.0 - Open FVP** - Removed the scheduling instructions, which belong to the Restricted plan.

The Open plan runs in a single execution: the recurring payments end scheduled and there are no follow-up modules.

**17 Nov · New Testers Onboarding - Account Enablement** - Page wording revised; the plan did not change.

**17 Nov · Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP** - Removed the scheduling and retry instructions, which belong to the Restricted plan.

The Open plan has no follow-up modules, so the per-day balances and the night window do not apply.

**13 Nov · Credit Portability API - v1.1.0 - Personal - Open FVP and 1 more** - Finding no portability-eligible contract is now a failure. [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922)

The modules that look for a contract with status DISPONIVEL and isEligible TRUE used to end with a warning when they found none, and now fail. Prepare the data with at least one eligible contract before running.

**12 Nov · Automatic FVP** - Retry and clean-up in the two modules on support for personal and business accounts

The consents module now waits 10 seconds before retrying a call only when it receives 529, deletes the consent an interrupted scenario would leave behind, and reports an unexpected response as not read instead of ending in an internal error. Both summaries changed too: the consents module's was reordered to follow the order the test runs in, and the Directory flags module's no longer lists the well-known scopes. What each one checks did not change.

**11 Nov · Automatic FVP** - One organization is left out of the automatic runs until 28/02/2027 [#2917](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2917)

One organization with a Central Bank waiver is left out of the automatic runs until 28/02/2027, at its request. It is tested again from 01/03/2027.

**11 Nov · Automatic FVP** - Consents: permission groups, URL and clean-up

Three permission groups must now be accepted with 201: Credit Operations, Investments and Exchanges. The others may still be refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES. In the consents v3 modules, a consents URL outside the https://.../open-banking/consents/vN/consents shape now skips the test instead of running against it. The extension invalid-status module now deletes the consent it creates and expects 204. And the optimised journey incorrect-permissions module is now skipped when the authorisation server offers no consents endpoint; where one is offered, the call still expects 422 COMBINACAO_PERMISSOES_INCORRETA.

**10 Nov · Documentation** - The module summaries were rewritten in markdown

The step list now reads as a list in each plan's spreadsheet. No module was added or removed and no plan changed.

**06 Nov · Automatic FVP** - Two modules on support for personal and business accounts [#2765](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2765)

The Automatic FVP gained two modules that compare the Suporta Contas PF and PJ flags in the Directory against the customer data the server actually offers. Each is skipped when the matching family is not registered, so a server that offers neither is not failed for it. The plan went from 57 to 59 modules. A failure in either does not open a Service Desk ticket.

**06 Nov · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP and 16 more** - The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged.

**04 Nov · New Testers Onboarding - Account Enablement** - Plan documented with a page of its own.

A summary, what to prepare beforehand, the configuration form fields, modules and warnings, in Portuguese and English. The page leads the Restricted FVP branch, which is where the plan is run first.

**04 Nov · Manual Client Deletion - Restricted FVP** - The page now explains that neither module can fail; the answer is in the log, not in the verdict.

With no pre-registered client, with a failing Client Management DELETE or with a failing database removal, the run ends with a Warning and a successful verdict. The answer is in the log's Deletion summary block, not in the verdict. The page also now explains that the lookup is by authorisationServerId together with a credential profile, one profile per module.

**30 Oct · Plans** - Credit Portability at version 1.1.0

Both personal Credit Portability plans moved to version 1.1.0, on the Open and the Restricted FVP, and the 1.0.0 ones left. It is the same plan one version on: the modules' technical names now end in v1-1 and the contract it asks for changed from CREDITO_PESSOAL_CLEAN to CREDITO_PESSOAL_SEM_CONSIGNACAO, so data prepared for 1.0.0 has to be changed.

**30 Oct · Automatic FVP** - The Credit Portability probe moved to version 1.1.0

The module that checks whether the POST /portabilities endpoint answers in the Directory is no longer fvp_credit-portability_api_invalid_token_test-module_v1 but _v1-1, following the Credit Portability plans to version 1.1.0. What it checks did not change: it still generates a client_credentials token and expects 401 or 403. The set still holds 57 modules.

**30 Oct · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Loans updated to 2.7.0.

The plan now runs the loans consents module at version 2.7.0 in place of 2.6.0, and the x-v header expected on the Loans calls is 2.7.0. The 2.6.0 test plan left the suite.

**30 Oct · Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP** - The same three-module settlement path now exists for a contract that has a warranty linked to it, scheduled the same way. Prepare a contract whose GET /contracts/{contractId}/warranties returns at least one warranty, or the three modules have nothing to run on.

**30 Oct · Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP** - Portability settlement is three chained modules, no longer one. The first reaches RECEIVED and schedules the second for the next working day at 10:10 BRT; the second confirms ACCEPTED_SETTLEMENT_IN_PROGRESS and schedules the third for 00:01 BRT the day after. While PENDING it reschedules itself: allow more than a day.

**29 Oct · Automatic FVP** - DCR without a client certificate, or with the wrong one: a closed connection counts as the refusal [#2895](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2895)

The DCR modules that expect a connection without, or with a wrong, client certificate to be refused accept a connection closed without a response as that refusal, and no longer count a connection refused outright as one. An interrupted run still unregisters its client.

**26 Oct · Behaviour** - Open tests now update Service Desk tickets

A test run outside a schedule now updates and closes the Service Desk tickets that already exist for it, as the Test Manager's scheduled flows already did. It never opens a ticket. How this works is on the Test Manager and Service Desk tickets page.

**23 Oct · Automatic FVP** - The recurring consent scheduling limit is now calculated [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880)

The recurring consent limit module builds its series to end beyond two calendar years, instead of using fixed start dates such as D+729 and D+702. The refusal is now about where the series finishes, not where it begins.

**23 Oct · Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP** - The automatic pix invalid dates later module sends referenceStartDate as D+8 instead of D+1, and the payment now carries paymentReference R/D+8/P1W. A run prepared with the old dates no longer matches what the module sends. [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903)

**22 Oct · New Testers Onboarding - Account Enablement** - Plan published on the Restricted FVP.

Confirms the account used for testing is enabled before the participant starts the production plans.

**21 Oct · Automatic FVP** - Request object signed with a freshly generated key

The request object is signed with a freshly generated key again, instead of reusing the kid and algorithm from the client's registered org_jwks. The change unblocked the sweeping invalid creditor module, which was failing in the Automatic FVP.

**21 Oct · Automatic Payments API - v2.2.1 - Sweeping - Open FVP** - The sweeping wrong creditor module takes the creditor identification from the configuration, so it can run with a CNPJ holder and not only a CPF. Its summary was corrected: the identification travels in the proxy, not in the creditor account. [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901)

**20 Oct · Automatic FVP** - The DCR happy flow opens tickets again [#2893](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2893)

The dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module left the exception list: a failure in it opens or keeps a Service Desk ticket again.

**20 Oct · Optimised Journey - v1.0 - Core - Open FVP and 3 more** - The plan no longer asks for the contract debtor fields. The modules fill contractDebtorName and contractDebtorIdentification themselves. [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900)

**16 Oct · Payments API - v5.0.0 - Scheduling - Restricted FVP** - The scheduled payment verification modules poll each payment until it leaves RCVD, PDNG or ACCP, instead of reading the status once. A holder that takes longer to settle used to fail here.

**14 Oct · Documentation** - Automatic FVP Mirror now has a page

The Automatic FVP Mirror plan, which runs on the Open FVP the same set of modules as the Automatic FVP, now has its own documentation page, with a summary, what to prepare beforehand and the configuration form fields. The plan itself did not change; what changed is that until now it was described nowhere.

**14 Oct · Automatic FVP** - One organization is left out of the automatic runs until 31/03/2027 [#2898](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2898)

One organization with a Central Bank waiver, in both its personal and business segments, is left out of the automatic runs until 31/03/2027, at its request. It is tested again after that date.

**13 Oct · Behaviour** - Return by state on a single redirect_uri, shipped switched off [#2899](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2899)

The FVP can return from the authorisation server to the right test by its state, on one fixed redirect_uri. It shipped switched off and will be switched on later, once the infrastructure has been scaled for parallel runs. Until then nothing changes for a run.

**07 Oct · Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP and 3 more** - Plan documented on its own page, with summary, configuration form fields, modules and warnings.

**06 Oct · Plans** - Automatic payments revised to version 2.2.1

The sweeping and automatic Pix plans are now offered in version 2.2.1, in both Open and Restricted modes. The 2.2.0 equivalents are no longer offered. What the modules check did not change, but their technical names now end in v2-2-1, so a saved configuration keyed on the old names has to be updated.

**06 Oct · Automatic FVP** - Automatic payments modules renumbered to 2.2.1

The six recurring-consent modules now identify themselves as 2.2.1. What each one checks has not changed; if you keep a module name anywhere, it needs updating.

**06 Oct · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP** - The plan moved to Automatic Payments API v2.2.1, and its modules' technical names now end in v2-2-1.

**02 Oct · Enrollments API - v2.3.0 - Payments - Open FVP** - The pre-enrolment module takes a client credentials token for the sign options call and renews it after the wait. [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879)

**01 Oct · Plans** - No-redirect journey on v2.2 retired

The no-redirect payments and automatic Pix plans are no longer offered in version 2.2, in either Open or Restricted mode. Use the version 2.3 equivalents, available in both.

**01 Oct · Automatic FVP** - Enrollments invalid parameters on version 2.3

The fvp-enrollments_api_invalid-parameters_test-module moved from version 2.2 to 2.3, following the no-redirect journey. What it checks did not change.

**01 Oct · Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP** - The plan moved to Enrollments API v2.3.0.

**01 Oct · Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP and 3 more** - The production validation journey moved to Enrollments v2.3.0. Its plans were republished against v2.3 and the modules for it were added: the payment flows, the enrolment limits with their scheduled follow-ups, and the origin and challenge checks.

**16 Sep · Credit Portability API - v1.1.0 - Personal - Open FVP and 1 more** - A loan contract whose instalment periodicity the portability does not accept is now skipped when the contract is chosen. [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876)

The periodicity is checked against the Credit Portability enum, which now includes DIARIO. When the only eligible contract has a periodicity it does not accept, the module fails before POST /portabilities.

**14 Sep · Automatic FVP** - Automatic payment consent tests no longer run on version 2

The six automatic payment consent scenarios that ran twice, once on version 2 and once on version 2.2, now run only on 2.2: invalid creditor on Automatic Pix, invalid parameters, consent outside the business rules, recurring consent POST validations, consent rejected before approval and invalid creditor on account sweeping. Coverage did not change, what went away was the duplication on version 2. The 2.2 modules took over the names the version 2 ones had, so anyone following the result by module name now sees fvp_automatic-payments_api_ instead of fvp_dcr_automatic-payments_api_.

**14 Sep · Automatic FVP** - Single Directory registration module retired

The directory_api_server-registration_test_module_v2 left the plan. Everything it checked is covered by the eight Directory modules of 07/08/2026, which name the check that failed instead of reporting one result.

**11 Sep · Customer Data APIs - v2/v3 - Happy Path - Open FVP and 1 more** - The payments and consents modules now validate responses against the current version of the OpenAPI specification.

**04 Sep · Enrollments API - v2.2.0 - Payments Scheduling - Restricted FVP** - Payments v4 was removed from the Conformance Suite and from the FVP. Its test plans and modules are no longer available, and payments certification now runs on v5.

**21 Aug · Plans** - Open payments end-to-end plan v4 retired

The end-to-end payments plan in Open mode is no longer offered in version 4. With Restricted retired earlier in August, version 4 is no longer offered in either mode; version 5 remains available in both.

**21 Aug · Plans** - No-redirect scheduling now validates Payments v5

In the no-redirect payments scheduling plan (Enrollments v2.2.0, Restricted), both modules now check the consent and the payment against version 5 of the Payments API, and their names end in v5.

**21 Aug · Automatic FVP** - Payments v4 is no longer executed in the Automatic FVP

The ten payments scenarios that ran twice, once on version 4 and once on version 5, now run only on version 5: bad-logged user consent, scheduling dates, recurring consent limit, mismatched custom quantity, DICT, MANU, QRES, signature check, negative consent and JWT in the accept header. Coverage did not change, what went away was the duplication on version 4.

**20 Aug · Automatic FVP** - A ticket left only with tolerated failures is closed

When every failure left for a server is in a module on the exception list, its existing Service Desk ticket is closed, instead of staying open over something the organization does not have to fix.

**14 Aug · Automatic FVP** - Modules that do not open a ticket

The Automatic FVP gained an exception list: a failure in one of its modules does not open a Service Desk ticket. It started with the DCR happy flow, the Directory server registration v2 and the Directory scope family coverage.

**13 Aug · Behaviour** - A failure to fetch the Directory roots is reported as a Directory problem

In the certificate chain validation, when the Directory roots cannot be fetched the test fails pointing at the Directory. The roots are read once and reused throughout the run.

**13 Aug · Automatic FVP** - Credit portability invalid token module renamed

The credit portability invalid token module is now called fvp_credit-portability_api_invalid_token_test-module_v1. The previous name ended in v3-3 and did not match the API version the module tests.

**07 Aug · Automatic FVP** - Eight new Directory checks in the Automatic FVP [#2840](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2840)

The automatic plan now runs eight Directory modules, each checking something that was not reported separately before: API family completeness, scope and family coverage in both directions, functional certification URI, mandatory scopes, presentation metadata, scope role and security certification. The result stops being one pass or fail and now points at which check failed.

**04 Aug · Plans** - Restricted payments end-to-end plan v4 retired

The end-to-end payments plan in Restricted mode is no longer offered in version 4. Version 5 remains available in both modes, and version 4 remains available in Open mode.

**04 Aug · Logs** - Service Desk block in the test log

Each run now carries its own Service Desk block in the test log. It shows the ticket lookup, how many candidates it returned, which belong to the same Authorisation Server and which survived the executed-module, segment and status filters; every call made to the Service Desk, with method, address, body, status code and response time; and the outcome, with the number of the request opened, updated or closed. The last line summarises the run as Authorisation Server, brand, module, segment, time and action taken. When a run moves no ticket, that line says why, and the block only appears when there was contact with the Service Desk. The same day, long-duration tests started opening a ticket that describes what they are waiting for.

**29 Jul · Automatic FVP** - Optimised Journey skipped when the consents endpoint is absent

The Optimised Journey invalid permissions module is skipped when the holder does not publish the data consents endpoint.

**27 Jul · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Accounts updated to 2.5.1.

**23 Jul · Automatic FVP** - Credit portability skipped when the holder does not offer the product

The credit portability invalid token module is skipped before dynamic registration when the holder has no portability endpoint registered.

**16 Jul · Messages** - More tolerant reading of the Directory roots

The certificate chain validation now accepts the Directory roots response in list form and ends the module with a clear message when the response cannot be parsed.

**13 Jul · Documentation** - FVP documentation restructured

The FVP documentation was reorganised into per-plan pages, in Portuguese and English, with one spreadsheet per plan.

**10 Jul · Automatic FVP** - Automatic payments v1 bad logged user module removed

The automatic payments v1 bad logged user module left the plan.

**09 Jul · Form** - Simplified configuration form

The plans' configuration form stopped showing the fields that FVP does not use or fills on its own (logged-user and business-entity identification, Directory discovery and base, keystore, publish and alias), leaving only the fields the participant actually fills in. The CPF and CNPJ help texts were also revised.

**09 Jul · Plans** - Two legacy plans removed

Production Functional Tests for Consents and Resources API - API Version 3 and Functional Tests with General Scope - DCR and Consents left. The current customer data and DCR plans remain available.

**03 Jul · Plans** - Payments E2E plans v5

The end-to-end payments plans gained a version 5, in the Open (Immediate) and Restricted (Scheduled) modes, with the corresponding modules. The legacy Production Functional Tests for Payments API - API Version 4 plan left.

**03 Jul · Interface** - Manually ending a test as failed

The tool now offers a control to manually end a test as failed, useful when the holder's environment has a problem that does not return an error to FVP.

**30 Jun · Behaviour** - Scheduled modules restricted to their schedule

The asynchronous modules of the Restricted Manual FVP now run only on their schedule; manual execution was blocked, preventing triggers outside the multi-day flow.

**26 Jun · Form** - New run fields in the configuration form

The manual plans' configuration form gained the run fields Type, Cycle and Service Desk Ticket, used to identify test and retest runs.

**26 Jun · Plans** - Standardised plan display names

The Manual FVP plan display names were standardised into the Open (Immediate) and Restricted (Scheduled) modes, making the list clearer.

**08 Jun · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Accounts 2.5 and credit cards 2.4.

**26 May · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Loans updated to 2.6.

**25 May · Automatic FVP** - Optimised Journey in the Automatic FVP

Added fvp-optimised-journey_invalid-permissions_test-module-v1, which verifies that an optimised journey consent created with an incorrect permission combination is rejected.

**21 May · Automatic FVP** - Payments v5 modules in the Automatic FVP

Eleven payments v5 modules joined the automatic plan alongside their v4 counterparts: negative consent, DICT, MANU, QRES, scheduling dates, recurring payment limits, bad signature, JSON/JWT accept header, consent purpose validation and bad logged user.

**14 May · DCR - Automatic FVP Mirror - Conformance Suite** - The tests that depend on a two year window now use the agreed definition of that period.

**30 Apr · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Customer data updated to 2.3.

Personal and business.

**28 Apr · Automatic FVP Mirror - Open FVP and 4 more** - The reference start date of recurring payments is now read in the local timezone. [#2611](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2611)

**24 Apr · Plans** - Duplicated plans removed

Two plans that repeated others left: fvp-customer-data-happy-path_test-plan_v3, for customer data, and fvp-payments-e2e_test-plan-v4, for the payments v4 end-to-end journey. The equivalent plans, in Open and Restricted mode, remained available.

**20 Apr · Plans** - Optimised Journey

The Optimised Journey was added to FVP, with the corresponding payments and enrollments plans.

**08 Apr · Automatic FVP** - Duplicated automatic payments modules removed

Three automatic payments v1 modules that were duplicated in the plan were removed, keeping only the current versions.

**08 Apr · Automatic FVP Mirror - Open FVP** - The x-fapi-interaction-id header was added to the modules that were missing it.

**13 Mar · Credit Portability API - v1.0.0 - Personal Scheduling - Restricted FVP** - A runtime error in the FVP credit portability settlement test was fixed. [#2581](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2581)

**05 Mar · Plans** - Client deletion plan

Manual FVP now offers the client deletion plan, in Scheduled mode, covering the termination of the client registration with the holder.

**20 Feb · Automatic FVP** - Automatic payments updated to version 2.2

The automatic payments module family moved to version 2.2, replacing the previous one: invalid creditor in Automatic Pix, invalid parameters, negative consent, negative consents, rejected consent and invalid creditor in sweeping.

**18 Feb · Credit Portability API - v1.0.0 - Personal - Open FVP** - The OAS validators now check the format of the response body, not only its schema. [#2548](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2548)

**05 Feb · Plans** - No-redirect journey plans

Four Enrollments API v2.2.0 plans covering the no-redirect journey were added: payments and automatic payments, each in Open (Immediate) and Restricted (Scheduled) mode. The two no-redirect payments plans on v2.1 left.

**05 Feb · Automatic FVP** - Enrollments invalid parameters on version 2.2

Added fvp-enrollments_api_invalid-parameters_test-module_v2-2, which verifies that an enrollment with an invalid header, signature or fields is rejected. The v1 and v2 modules left the plan the next day.

**29 Jan · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Discounted credit rights 2.4 and three other APIs updated.

Discounted credit rights 2.4, financings 2.4, resources 3.1 and unarranged accounts overdraft 2.5.

**22 Jan · Credit Portability API - v1.0.0 - Personal - Open FVP** - The FVP credit portability tests now use the FVP CNPJ as the proposing company. [#2514](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2514)

**14 Jan · Automatic FVP** - Credit Portability in the Automatic FVP

Added fvp_credit-portability_api_invalid_token_test-module_v3-3, which verifies that the portabilities endpoint responds in the Directory and rejects a client_credentials token.

**12 Jan · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consents now require the x-v header.

In addition to the response structure, the module now checks for the x-v header with version 3.3.1.

**09 Jan · Automatic Payments API - v2.2.0 - Automatic Pix Scheduling - Restricted FVP** - The scheduled test groups were renamed so the group a module belongs to matches the journey it exercises. [#2482](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2482)

</details>

<details>
<summary>2025 - 10 changes</summary>

**02 Dec · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consents updated to 3.3.

**31 Oct · Credit Portability API - v1.1.0 - Personal - Open FVP and 3 more** - Test plan created in FVP, at version 1.0.0.

**29 Oct · Automatic FVP** - Automatic payments modules on version 2.2

Six automatic payments version 2.2 modules joined the plan, alongside the version 2 ones: invalid creditor and invalid parameters on Automatic Pix, negative consent, negative consents, rejected consent and invalid creditor on sweeping.

**29 Oct · Automatic Payments API - v2.2.0 - Sweeping - Open FVP and 2 more** - Test plan created in FVP.

**10 Oct · Automatic FVP** - BRCAC 2022 support module removed

The dcr-brcac2022-support-fvp module left the plan.

**02 Sep · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Loans updated to 2.5.

**22 May · Automatic FVP** - Enrollments invalid parameters modules updated

The enrollments invalid parameters modules v1 and v2 were updated and renamed, with no change to what they verify.

**27 Mar · Automatic FVP** - Automatic payments v2.0.0-rc.1

Six automatic payments v2.0.0-rc.1 modules joined the plan, covering invalid creditor and invalid parameters in Automatic Pix, negative and rejected consent, and invalid creditor in sweeping.

**27 Feb · Automatic FVP** - Consents updated to version 3.2

The four consent modules moved to version 3.2: incompatible consents, extension with invalid status, negative scenarios and permission groups.

**27 Feb · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consents 3.1 and four other APIs updated.

Consents 3.1, loans 2.4, financings 2.3, discounted credit rights 2.3 and unarranged accounts overdraft 2.4.

</details>

<details>
<summary>2024 - 14 changes</summary>

**12 Nov · Automatic FVP** - Enrollments 2.0.0

Added the enrollments invalid parameters module on version 2, following the 2.0.0 API release.

**18 Oct · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Test plan created in FVP.

**04 Oct · Automatic FVP** - Enrollments modules moved to the Manual FVP

Three enrollments modules that depend on the user journey left the automatic plan and now run only in the Manual FVP: invalid status options, payment keys swap and unmatching payment fields.

**27 Sep · Automatic FVP** - Automatic plan expanded

The plan nearly doubled in size, from 25 to 46 modules. It gained the consent v3 modules, the payments v4 ones (DICT, MANU, QRES, scheduling, recurrence limits, signature and accept header), the automatic payments v1 ones, DCR with tls_client_auth and the certification status check.

**24 Aug · Automatic FVP** - Enrollments in the Automatic FVP

The first enrollments modules started running in the Automatic FVP, covering invalid parameters and invalid status options.

**02 Aug · Automatic FVP** - Directory registration updated to version 2

The Directory registration module moved to directory_api_server-registration_test_module_v2, replacing the previous version.

**19 Jun · Automatic FVP** - New payments v3 scenarios

Added payments v3 test modules to the execution plan: fvp-payments_api_dict_test-module_v3, fvp-payments_api_manu-fail_test-module_v3, fvp-payments_api_pixscheduling-dates-unhappy_test-module_v3 and fvp-payments_api_qres-code-enforcement_test-module_v3.

**23 May · Automatic FVP** - Daily execution

The execution routine changed to run daily, with tickets updated accordingly.

**15 May · Automatic FVP** - Happy consent scenarios

Added a happy scenario for consents v2 and v3, payments v3 and v4 and automatic payments v1; the modules run the DCR flow and a POST to the respective APIs: fvp_consents_api_bad-logged_test-module_v2, fvp_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v4 and fvp_automatic_payments_consents_api_bad-logged_test-module_v1.

**16 Apr · Automatic FVP** - Signing certificate updated

Updated the signing certificate used by the tool for the private_key_jwt authentication method and the phase 3 flow.

**15 Apr · Automatic FVP** - FAPI Unique and new DCR scenario

All servers are now tested using only private_key_jwt when verifying the well-known, regardless of support. Added dcr_api_fvp-unhappy-tls-client-auth_test_module, which attempts a DCR using tls_client_auth and expects the server to reject it.

**25 Mar · Automatic FVP** - DCR with private_key_jwt for all

The DCR tests now use private_key_jwt for all servers regardless of support, plus execution with tls_client_auth for those that support that method.

**22 Jan · Automatic FVP** - Negative payments consent v3 scenarios

Added payments_api_consents_negative_no_redirect_test-module_v3, which runs 5 negative payments-consent v3 scenarios and 1 positive scenario.

**11 Jan · Automatic FVP** - Revoked-certificate test re-added

The dcr_api_fvp-revoked-certificate_test-module was added back to the execution and to organization notifications.

</details>

<details>
<summary>2023 - 16 changes</summary>

**20 Sep · Automatic FVP** - Negative payments consent v2 scenarios

Added payments_api_consents_negative_no_redirect_test-module_v2, which runs 5 negative payments-consent scenarios and 1 positive scenario.

**12 Sep · Automatic FVP** - Certification-status check

Added directory_api_certification-status_test-module, which verifies each API's certification status after the weekly automatic certification.

**08 Sep · Automatic FVP** - Revoked-certificate test removed

Removed dcr_api_fvp-revoked-certificate_test-module from the execution, at the Security WG's request.

**31 Aug · Automatic FVP** - Server-selection criterion

The routine now includes all published Authorization Servers with a correctly formatted well-known, including duplicated well-knowns; previously only one server per well-known was tested.

**31 Aug · Automatic FVP** - Happy DCR certificate updated (SERPRO)

The dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module now uses a BRCAC issued by CA SERPRO SSLv1, ensuring organizations accept this new certificate type.

**15 Aug · Automatic FVP** - Revoked certificate and SERASA update

Added dcr_api_fvp-revoked-certificate_test-module, which runs the DCR flow presenting a revoked certificate and expects the server to reject it. The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SERASA SSL EV V4.

**13 Jul · Automatic FVP** - Directory registration test and new ticket

Added directory_api_server-registration_test-module, which checks that organizations registered their servers correctly per the Directory Operation Guide (security and functional certifications present and valid metadata). A dedicated ticket now opens for failures in this test, for two possible tickets per server: one for the DCR tests and one for the Directory registration.

**06 Jul · Automatic FVP** - Server endpoint certificate test

Added fvp-payments-consents-server-certificate-v2, which confirms the certificate used on the server endpoints is aligned with the Brazilian certificate standards.

**29 Jun · Automatic FVP** - Certificate update (SOLUTI G4)

The FAPI-DCR tests now use a BRCAC issued by CA SOLUTI SSL EV G4, ensuring organizations accept this new certificate type.

**15 Jun · Automatic FVP** - x-fapi-interaction-id header in consents

Added the x-fapi-interaction-id header to the POST payments-consents request.

**01 Jun · Automatic FVP** - Log zip download on the result page

A button was added to the page sent to organizations when they fail the tests, allowing them to download logs as on the regular Conformance Suite.

**10 Mar · Automatic FVP** - Error details on the Service Desk ticket

The Service Desk notification now includes, alongside the failed tests, the identified failure hypothesis for the test.

**09 Mar · Automatic FVP** - Server-selection criterion

The routine now includes all published Authorization Servers with a correctly formatted well-known; previously only servers with published consents or payments-consents endpoints were tested.

**02 Feb · Automatic FVP** - Certificate update (SOLUTI G3)

The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SOLUTI SSL EV G3.

**13 Jan · Automatic FVP** - Certificate update (SERASA V3)

The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SERASA SSL EV V3.

**12 Jan · Automatic FVP** - Three new DCR scenarios

Added the modules dcr-subjectdn-fvp (checks tls_subject_dn parsing across formats), dcr-brcac2022-support-fvp (acceptance of the new and old Brazilian transport certificate formats) and dcm-subject-dn-test-fvp (acceptance of a PUT that changes tls_subject_dn to a new certificate).

</details>

<details>
<summary>2022 - 8 changes</summary>

**22 Dec · Automatic FVP** - Multiple-clients test

The dcr-multiple-clients module now returns a failure, instead of a warning, when the server accepts a DCR with a client_id already created for the same Software Statement.

**30 Nov · Automatic FVP** - DCR delete test behaviour

The fapi1-advanced-final-brazildcr-client-delete-no-authorization-flow test now waits 1 minute between deleting the client and issuing a token.

**15 Nov · Automatic FVP** - Multiple servers support and mtls.ca fix

Fixed the issue, introduced in the 2022-11-08 release, where the leaf certificate was being sent in the intermediate CA chain. Implemented the ability to test multiple servers from the same organization registered in the Directory.

**08 Nov · Automatic FVP** - mtls.ca chain adjusted

The intermediate certificate chain now sends only the intermediate and root certificates, removing unrelated intermediates, per RFC 5246.

**25 Oct · Automatic FVP** - Support for additional CAs

Implemented the ability to use multiple certificates in the same test plan, enabling tests that require more than one issued certificate.

**16 Aug · Automatic FVP** - New optional test and results page

Added dcr-test-multiple-clients (returns a warning if the server supports more than one client per server, during the adaptation period). Implemented the results page, with a unique link per organization to access results after the weekly execution.

**04 Aug · Automatic FVP** - Phase 3 tests support and removals

consents-bad-logged now calls both the payments-consents (phase 3) and consents (phase 2) endpoints. Removed dcr-subjectdn and dcr-test-attempt-client-takeover at the Security WG's request. The routine now obtains the payments-consents endpoint in addition to the phase 2 consents endpoint.

**01 Jul · Automatic FVP** - Platform release

Platform created with 23 test plans, including the 18 original FAPI-DCR tests and 5 specific functional tests (consents-bad-logged, dcr-test-sandbox-credentials, dcr_no_subject_type, dcr-subjectdn and dcr-test-attempt-client-takeover). Communication with organizations moved to the Service Desk (SysAid), with results delivered in a .zip file.

</details>

# Plan version changes

Every time a plan's version moved in the suite, read from the plan's own name. The same rows are in each plan's version history.

<details>
<summary>2026 - 18 changes</summary>

| Date | Plan | Version | What happened |
| --- | --- | --- | --- |
| 30/10/2026 | Credit Portability API - v1.1.0 - Personal - Open FVP | 1.1.0 | Version made available |
| 30/10/2026 | Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP | 1.1.0 | Version made available |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP | 2.2.1 | Version made available |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP | 2.2.1 | Version made available |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Sweeping - Open FVP | 2.2.1 | Version made available |
| 06/10/2026 | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP | 2.2.1 | Version made available |
| 02/10/2026 | Enrollments API - v2.3.0 - Automatic Payments - Open FVP | 2.3.0 | Version made available |
| 02/10/2026 | Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP | 2.3.0 | Version made available |
| 02/10/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.3.0 | Version made available |
| 02/10/2026 | Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP | 2.3.0 | Version made available |
| 02/10/2026 | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP | 2.3.0 | Version made available |
| 01/10/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.3.0-rc.1 | Version made available |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP | 2.2.0 | Version made available |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP | 2.2.0 | Version made available |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Sweeping - Open FVP | 2.2.0 | Version made available |
| 26/06/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.2.0 | Version made available |
| 26/06/2026 | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP | 2.2.0 | Version made available |
| 26/06/2026 | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP | 2.2.0 | Version made available |

</details>

---

[↑ FVP](FVP/EN) · [◀ Test Manager and Service Desk tickets](FVP/EN/Test-Manager) · [FAQ ▶](FVP/EN/FAQ)

<!-- assuretools:published edbe394e60263 -->
