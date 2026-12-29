---
title: Automatic FVP
---

[← FVP](FVP/EN)

# Automatic FVP

The Automatic FVP runs Monday to Friday against the Authorisation Servers registered in the Directory, except those listed in the general guidelines, starting at 04:00 Z (01:00 BRT), and covers the checks that do not depend on a user journey, such as Dynamic Client Registration (DCR), FAPI conformance, functional tests and Directory registration. In other words, it is made up of test modules that do not reach the redirect step. When a server fails a check, a ticket is opened in the participant's Service Desk. The modules are organised into three categories, listed below.

- [General guidelines: run, clients, tickets and exceptions](FVP/EN/Automatic/General-Guidelines)

## Categories
- [DCR tests](FVP/EN/Automatic/DCR)
- [Directory tests](FVP/EN/Automatic/Directory)
- [Product tests](FVP/EN/Automatic/Product)

## Spreadsheet
[Download the spreadsheet with all automatic modules](uploads/2d129f18898c9dc19045c2d724fc3ba1/FVP-Automatic-tests.xlsx)

## Change history

<details>
<summary>2026 - 37 changes</summary>

**22 Dec · Plans** - New DCR module with the BRCAC issued by Soluti under the AE profile

The dcr_api_fvp-brcac-ae-support-soluti_test-module module joined the plan. It does what the Certisign and Serpro ones do, with the AE certificate issued by Soluti: it registers a client with the current BRCAC, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one.

**18 Dec · Plans** - The DCR module with Sandbox credentials is back in the plan

The dcr_api_fvp-sandbox-credentials_test-module module is back in the DCR plan. It attempts a registration with Sandbox certificates and expects the production server to refuse it, with a 4xx answer or a failed TLS handshake. As the registration is refused, it leaves no client behind.

**14 Dec · Plans** - New DCR module with the BRCAC issued by Serpro under the AE profile

The dcr_api_fvp-brcac-ae-support-serpro_test-module module joined the plan. It does what the Certisign one does, with the AE certificate issued by Serpro: it registers a client with the current BRCAC, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one.

**14 Dec · Behaviour** - The AE BRCAC DCR modules no longer leave a client registered

The modules using the AE profile BRCAC obtain the new SSA from the Directory with the current BRCAC. If removing a client with the AE BRCAC fails, the module tries again with the current one, so that no client is left registered. The AE failure is still reported, and a retry that also fails shows as a warning.

**09 Dec · Plans** - The DCR module with Sandbox credentials left the plan

The dcr_api_fvp-sandbox-credentials_test-module module, which attempted a registration with Sandbox certificates and expected it to be refused, was removed from the suite and left the DCR plan.

**04 Dec · Behaviour** - The Certisign DCR module left maintenance [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931)

The dcr_api_fvp-brcac-ae-support-certisign_test-module module, added on 27/11 and put under maintenance the same day, counts again: a failure of it opens and keeps the Automatic FVP DCR ticket like any other module's.

**27 Nov · Plans** - New DCR module with the BRCAC issued by Certisign under the AE profile

A new module checks the server accepts, for the same Software Statement, both the current BRCAC and the one issued by Certisign under the ICP-Brasil AE profile: it registers a client with the current one, reads, updates and removes that client with the AE one, then registers and removes a second client with the AE one. The certificates are FVP's own.

**25 Nov · Behaviour** - Permission groups: unsupported products may leave the consent [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926)

In the permission groups module, a 201 may return only the complete permission groupings of the request that the AS (brand) supports, removing whole the products it does not offer. Before, every requested permission had to come back. Credit Operations, Investments and Exchanges still require a 201 with every permission.

**12 Nov · Behaviour** - Retry and clean-up in the two modules on support for personal and business accounts

The consents module now waits 10 seconds before retrying a call only when it receives 529, deletes the consent an interrupted scenario would leave behind, and reports an unexpected response as not read instead of ending in an internal error. Both summaries changed too: the consents module's was reordered to follow the order the test runs in, and the Directory flags module's no longer lists the well-known scopes. What each one checks did not change.

**11 Nov · Behaviour** - One organization is left out of the automatic runs until 28/02/2027 [#2917](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2917)

One organization with a Central Bank waiver is left out of the automatic runs until 28/02/2027, at its request. It is tested again from 01/03/2027.

**11 Nov · Behaviour** - Consents: permission groups, URL and clean-up

Three permission groups must now be accepted with 201: Credit Operations, Investments and Exchanges. The others may still be refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES. In the consents v3 modules, a consents URL outside the https://.../open-banking/consents/vN/consents shape now skips the test instead of running against it. The extension invalid-status module now deletes the consent it creates and expects 204. And the optimised journey incorrect-permissions module is now skipped when the authorisation server offers no consents endpoint; where one is offered, the call still expects 422 COMBINACAO_PERMISSOES_INCORRETA.

**06 Nov · Plans** - Two modules on support for personal and business accounts [#2765](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2765)

The Automatic FVP gained two modules that compare the Suporta Contas PF and PJ flags in the Directory against the customer data the server actually offers. Each is skipped when the matching family is not registered, so a server that offers neither is not failed for it. The plan went from 57 to 59 modules. A failure in either does not open a Service Desk ticket.

**30 Oct · Plans** - The Credit Portability probe moved to version 1.1.0

The module that checks whether the POST /portabilities endpoint answers in the Directory is no longer fvp_credit-portability_api_invalid_token_test-module_v1 but _v1-1, following the Credit Portability plans to version 1.1.0. What it checks did not change: it still generates a client_credentials token and expects 401 or 403. The set still holds 57 modules.

**29 Oct · Behaviour** - DCR without a client certificate, or with the wrong one: a closed connection counts as the refusal [#2895](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2895)

The DCR modules that expect a connection without, or with a wrong, client certificate to be refused accept a connection closed without a response as that refusal, and no longer count a connection refused outright as one. An interrupted run still unregisters its client.

**23 Oct · Behaviour** - The recurring consent scheduling limit is now calculated [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880)

The recurring consent limit module builds its series to end beyond two calendar years, instead of using fixed start dates such as D+729 and D+702. The refusal is now about where the series finishes, not where it begins.

**21 Oct · Behaviour** - Request object signed with a freshly generated key

The request object is signed with a freshly generated key again, instead of reusing the kid and algorithm from the client's registered org_jwks. The change unblocked the sweeping invalid creditor module, which was failing in the Automatic FVP.

**20 Oct · Behaviour** - The DCR happy flow opens tickets again [#2893](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2893)

The dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module left the exception list: a failure in it opens or keeps a Service Desk ticket again.

**14 Oct · Behaviour** - One organization is left out of the automatic runs until 31/03/2027 [#2898](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2898)

One organization with a Central Bank waiver, in both its personal and business segments, is left out of the automatic runs until 31/03/2027, at its request. It is tested again after that date.

**06 Oct · Plans** - Automatic payments modules renumbered to 2.2.1

The six recurring-consent modules now identify themselves as 2.2.1. What each one checks has not changed; if you keep a module name anywhere, it needs updating.

**01 Oct · Plans** - Enrollments invalid parameters on version 2.3

The fvp-enrollments_api_invalid-parameters_test-module moved from version 2.2 to 2.3, following the no-redirect journey. What it checks did not change.

**14 Sep · Plans** - Automatic payment consent tests no longer run on version 2

The six automatic payment consent scenarios that ran twice, once on version 2 and once on version 2.2, now run only on 2.2: invalid creditor on Automatic Pix, invalid parameters, consent outside the business rules, recurring consent POST validations, consent rejected before approval and invalid creditor on account sweeping. Coverage did not change, what went away was the duplication on version 2. The 2.2 modules took over the names the version 2 ones had, so anyone following the result by module name now sees fvp_automatic-payments_api_ instead of fvp_dcr_automatic-payments_api_.

**14 Sep · Plans** - Single Directory registration module retired

The directory_api_server-registration_test_module_v2 left the plan. Everything it checked is covered by the eight Directory modules of 07/08/2026, which name the check that failed instead of reporting one result.

**21 Aug · Plans** - Payments v4 is no longer executed in the Automatic FVP

The ten payments scenarios that ran twice, once on version 4 and once on version 5, now run only on version 5: bad-logged user consent, scheduling dates, recurring consent limit, mismatched custom quantity, DICT, MANU, QRES, signature check, negative consent and JWT in the accept header. Coverage did not change, what went away was the duplication on version 4.

**20 Aug · Behaviour** - A ticket left only with tolerated failures is closed

When every failure left for a server is in a module on the exception list, its existing Service Desk ticket is closed, instead of staying open over something the organization does not have to fix.

**14 Aug · Behaviour** - Modules that do not open a ticket

The Automatic FVP gained an exception list: a failure in one of its modules does not open a Service Desk ticket. It started with the DCR happy flow, the Directory server registration v2 and the Directory scope family coverage.

**13 Aug · Plans** - Credit portability invalid token module renamed

The credit portability invalid token module is now called fvp_credit-portability_api_invalid_token_test-module_v1. The previous name ended in v3-3 and did not match the API version the module tests.

**07 Aug · Plans** - Eight new Directory checks in the Automatic FVP [#2840](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2840)

The automatic plan now runs eight Directory modules, each checking something that was not reported separately before: API family completeness, scope and family coverage in both directions, functional certification URI, mandatory scopes, presentation metadata, scope role and security certification. The result stops being one pass or fail and now points at which check failed.

**29 Jul · Behaviour** - Optimised Journey skipped when the consents endpoint is absent

The Optimised Journey invalid permissions module is skipped when the holder does not publish the data consents endpoint.

**23 Jul · Behaviour** - Credit portability skipped when the holder does not offer the product

The credit portability invalid token module is skipped before dynamic registration when the holder has no portability endpoint registered.

**13 Jul · Documentation** - FVP documentation restructured

The FVP documentation was reorganized into per-plan pages, in Portuguese and English, with one spreadsheet per plan.

**10 Jul · Plans** - Automatic payments v1 bad logged user module removed

The automatic payments v1 bad logged user module left the plan.

**25 May · Plans** - Optimised Journey in the Automatic FVP

Added fvp-optimised-journey_invalid-permissions_test-module-v1, which verifies that an optimised journey consent created with an incorrect permission combination is rejected.

**21 May · Plans** - Payments v5 modules in the Automatic FVP

Eleven payments v5 modules joined the automatic plan alongside their v4 counterparts: negative consent, DICT, MANU, QRES, scheduling dates, recurring payment limits, bad signature, JSON/JWT accept header, consent purpose validation and bad logged user.

**08 Apr · Plans** - Duplicated automatic payments modules removed

Three automatic payments v1 modules that were duplicated in the plan were removed, keeping only the current versions.

**20 Feb · Plans** - Automatic payments updated to version 2.2

The automatic payments module family moved to version 2.2, replacing the previous one: invalid creditor in Automatic Pix, invalid parameters, negative consent, negative consents, rejected consent and invalid creditor in sweeping.

**05 Feb · Plans** - Enrollments invalid parameters on version 2.2

Added fvp-enrollments_api_invalid-parameters_test-module_v2-2, which verifies that an enrollment with an invalid header, signature or fields is rejected. The v1 and v2 modules left the plan the next day.

**14 Jan · Plans** - Credit Portability in the Automatic FVP

Added fvp_credit-portability_api_invalid_token_test-module_v3-3, which verifies that the portabilities endpoint responds in the Directory and rejects a client_credentials token.

</details>

<details>
<summary>2025 - 5 changes</summary>

**29 Oct · Plans** - Automatic payments modules on version 2.2

Six automatic payments version 2.2 modules joined the plan, alongside the version 2 ones: invalid creditor and invalid parameters on Automatic Pix, negative consent, negative consents, rejected consent and invalid creditor on sweeping.

**10 Oct · Plans** - BRCAC 2022 support module removed

The dcr-brcac2022-support-fvp module left the plan.

**22 May · Plans** - Enrollments invalid parameters modules updated

The enrollments invalid parameters modules v1 and v2 were updated and renamed, with no change to what they verify.

**27 Mar · Plans** - Automatic payments v2.0.0-rc.1

Six automatic payments v2.0.0-rc.1 modules joined the plan, covering invalid creditor and invalid parameters in Automatic Pix, negative and rejected consent, and invalid creditor in sweeping.

**27 Feb · Plans** - Consents updated to version 3.2

The four consent modules moved to version 3.2: incompatible consents, extension with invalid status, negative scenarios and permission groups.

</details>

<details>
<summary>2024 - 13 changes</summary>

**12 Nov · Plans** - Enrollments 2.0.0

Added the enrollments invalid parameters module on version 2, following the 2.0.0 API release.

**04 Oct · Plans** - Enrollments modules moved to the Manual FVP

Three enrollments modules that depend on the user journey left the automatic plan and now run only in the Manual FVP: invalid status options, payment keys swap and unmatching payment fields.

**27 Sep · Plans** - Automatic plan expanded

The plan nearly doubled in size, from 25 to 46 modules. It gained the consent v3 modules, the payments v4 ones (DICT, MANU, QRES, scheduling, recurrence limits, signature and accept header), the automatic payments v1 ones, DCR with tls_client_auth and the certification status check.

**24 Aug · Plans** - Enrollments in the Automatic FVP

The first enrollments modules started running in the Automatic FVP, covering invalid parameters and invalid status options.

**02 Aug · Plans** - Directory registration updated to version 2

The Directory registration module moved to directory_api_server-registration_test_module_v2, replacing the previous version.

**19 Jun · Plans** - New payments v3 scenarios

Added payments v3 test modules to the execution plan: fvp-payments_api_dict_test-module_v3, fvp-payments_api_manu-fail_test-module_v3, fvp-payments_api_pixscheduling-dates-unhappy_test-module_v3 and fvp-payments_api_qres-code-enforcement_test-module_v3.

**23 May · Frequency** - Daily execution

The execution routine changed to run daily, with tickets updated accordingly.

**15 May · Plans** - Happy consent scenarios

Added a happy scenario for consents v2 and v3, payments v3 and v4 and automatic payments v1; the modules run the DCR flow and a POST to the respective APIs: fvp_consents_api_bad-logged_test-module_v2, fvp_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v4 and fvp_automatic_payments_consents_api_bad-logged_test-module_v1.

**16 Apr · Certificates** - Signing certificate updated

Updated the signing certificate used by the tool for the private_key_jwt authentication method and the phase 3 flow.

**15 Apr · Behaviour** - FAPI Unique and new DCR scenario

All servers are now tested using only private_key_jwt when verifying the well-known, regardless of support. Added dcr_api_fvp-unhappy-tls-client-auth_test_module, which attempts a DCR using tls_client_auth and expects the server to reject it.

**25 Mar · Behaviour** - DCR with private_key_jwt for all

The DCR tests now use private_key_jwt for all servers regardless of support, plus execution with tls_client_auth for those that support that method.

**22 Jan · Plans** - Negative payments consent v3 scenarios

Added payments_api_consents_negative_no_redirect_test-module_v3, which runs 5 negative payments-consent v3 scenarios and 1 positive scenario.

**11 Jan · Plans** - Revoked-certificate test re-added

The dcr_api_fvp-revoked-certificate_test-module was added back to the execution and to organization notifications.

</details>

<details>
<summary>2023 - 16 changes</summary>

**20 Sep · Plans** - Negative payments consent v2 scenarios

Added payments_api_consents_negative_no_redirect_test-module_v2, which runs 5 negative payments-consent scenarios and 1 positive scenario.

**12 Sep · Plans** - Certification-status check

Added directory_api_certification-status_test-module, which verifies each API's certification status after the weekly automatic certification.

**08 Sep · Plans** - Revoked-certificate test removed

Removed dcr_api_fvp-revoked-certificate_test-module from the execution, at the Security WG's request.

**31 Aug · Behaviour** - Server-selection criterion

The routine now includes all published Authorization Servers with a correctly formatted well-known, including duplicated well-knowns; previously only one server per well-known was tested.

**31 Aug · Certificates** - Happy DCR certificate updated (SERPRO)

The dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module now uses a BRCAC issued by CA SERPRO SSLv1, ensuring organizations accept this new certificate type.

**15 Aug · Certificates** - Revoked certificate and SERASA update

Added dcr_api_fvp-revoked-certificate_test-module, which runs the DCR flow presenting a revoked certificate and expects the server to reject it. The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SERASA SSL EV V4.

**13 Jul · Plans** - Directory registration test and new ticket

Added directory_api_server-registration_test-module, which checks that organizations registered their servers correctly per the Directory Operation Guide (security and functional certifications present and valid metadata). A dedicated ticket now opens for failures in this test, for two possible tickets per server: one for the DCR tests and one for the Directory registration.

**06 Jul · Plans** - Server endpoint certificate test

Added fvp-payments-consents-server-certificate-v2, which confirms the certificate used on the server endpoints is aligned with the Brazilian certificate standards.

**29 Jun · Certificates** - Certificate update (SOLUTI G4)

The FAPI-DCR tests now use a BRCAC issued by CA SOLUTI SSL EV G4, ensuring organizations accept this new certificate type.

**15 Jun · Behaviour** - x-fapi-interaction-id header in consents

Added the x-fapi-interaction-id header to the POST payments-consents request.

**01 Jun · Platform** - Log zip download on the result page

A button was added to the page sent to organizations when they fail the tests, allowing them to download logs as on the regular Conformance Suite.

**10 Mar · Messages** - Error details on the Service Desk ticket

The Service Desk notification now includes, alongside the failed tests, the identified failure hypothesis for the test.

**09 Mar · Behaviour** - Server-selection criterion

The routine now includes all published Authorization Servers with a correctly formatted well-known; previously only servers with published consents or payments-consents endpoints were tested.

**02 Feb · Certificates** - Certificate update (SOLUTI G3)

The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SOLUTI SSL EV G3.

**13 Jan · Certificates** - Certificate update (SERASA V3)

The dcm-subject-dn-test-fvp and dcr-brcac2022-support-fvp tests now use a BRCAC issued by CA SERASA SSL EV V3.

**12 Jan · Plans** - Three new DCR scenarios

Added the modules dcr-subjectdn-fvp (checks tls_subject_dn parsing across formats), dcr-brcac2022-support-fvp (acceptance of the new and old Brazilian transport certificate formats) and dcm-subject-dn-test-fvp (acceptance of a PUT that changes tls_subject_dn to a new certificate).

</details>

<details>
<summary>2022 - 8 changes</summary>

**22 Dec · Behaviour** - Multiple-clients test

The dcr-multiple-clients module now returns a failure, instead of a warning, when the server accepts a DCR with a client_id already created for the same Software Statement.

**30 Nov · Behaviour** - DCR delete test behaviour

The fapi1-advanced-final-brazildcr-client-delete-no-authorization-flow test now waits 1 minute between deleting the client and issuing a token.

**15 Nov · Platform** - Multiple servers support and mtls.ca fix

Fixed the issue, introduced in the 2022-11-08 release, where the leaf certificate was being sent in the intermediate CA chain. Implemented the ability to test multiple servers from the same organization registered in the Directory.

**08 Nov · Certificates** - mtls.ca chain adjusted

The intermediate certificate chain now sends only the intermediate and root certificates, removing unrelated intermediates, per RFC 5246.

**25 Oct · Platform** - Support for additional CAs

Implemented the ability to use multiple certificates in the same test plan, enabling tests that require more than one issued certificate.

**16 Aug · Platform** - New optional test and results page

Added dcr-test-multiple-clients (returns a warning if the server supports more than one client per server, during the adaptation period). Implemented the results page, with a unique link per organization to access results after the weekly execution.

**04 Aug · Plans** - Phase 3 tests support and removals

consents-bad-logged now calls both the payments-consents (phase 3) and consents (phase 2) endpoints. Removed dcr-subjectdn and dcr-test-attempt-client-takeover at the Security WG's request. The routine now obtains the payments-consents endpoint in addition to the phase 2 consents endpoint.

**01 Jul · Platform** - Platform release

Platform created with 23 test plans, including the 18 original FAPI-DCR tests and 5 specific functional tests (consents-bad-logged, dcr-test-sandbox-credentials, dcr_no_subject_type, dcr-subjectdn and dcr-test-attempt-client-takeover). Communication with organizations moved to the Service Desk (SysAid), with results delivered in a .zip file.

</details>

---

[↑ FVP](FVP/EN) · [◀ How the tool works](FVP/EN/How-it-works) · [Automatic FVP - General Guidelines ▶](FVP/EN/Automatic/General-Guidelines)

<!-- assuretools:published 143fa395323b69 -->
