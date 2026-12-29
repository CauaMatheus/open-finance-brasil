---
title: DCR
---

# Overview

DCR (Dynamic Client Registration) and DCM (Dynamic Client Management) are how a
receiving organization registers itself as a client on a transmitting
organization's authorisation server, with no manual onboarding step. The client
is created from a Software Statement Assertion issued by the Participant
Directory, and the roles carried in that assertion decide what the resulting
client may ask for.

These plans validate that side of the implementation: that a valid assertion
produces a working client, that one carrying the wrong role does not, that
another participant cannot take over a client that is not theirs, and that the
webhook endpoint declared during DCM is accepted and actually called.

They stop where a usable client exists. That is the precondition for every other
test plan in the suite, which is why a failure here usually explains failures
elsewhere.

# Before you start

- The Software Statement decides which plan you can run. The DADOS plan needs an assertion carrying the DADOS role and the PAGTO plans need PAGTO. The suite obtains the assertion from the Brazil sandbox directory using clients hardcoded into the test suite, so the role checks run against a known-good counterpart.
- The BRCAC plan takes two certificates from the configuration, one current BRCAC and one issued under the new ICP-Brasil AE profile, both from the same Software Statement. Clear any client left over from a previous run with that Software Statement, or the run starts dirty.
- The webhook endpoint must be reachable and must match the assertion. The PAGTO plans check that webhook_uris sent during DCM matches software_api_webhook_uris on the assertion, and that the endpoint is genuinely called when a payment status changes, including for scheduled payments and after a failed delivery is retried.
- One plan deliberately leaves the client registered. dcr-no-delete_test-plan registers a client with the full scope set and does not unregister it at the end. That is the point of the test, so expect the client to still be there.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| DCR - BRCAC AE 2027 - Conformance Suite | dcr-brcac-new_test-plan | 1 | 13/09/2022 |
| DCR - DADOS Role - Conformance Suite | dcr-dados_test-plan | 3 | 29/09/2022 |
| DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite | dcr-dcm-pagto_test-plan-v5 | 5 | 11/04/2026 |
| DCR - Automatic FVP Homologation - Conformance Suite | dcr-fvp-homologation_test-plan | 1 | 25/10/2022 |
| DCR - Delete Not Executed - Conformance Suite | dcr-no-delete_test-plan | 1 | 13/09/2022 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>DCR - BRCAC AE 2027 - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.scope<br>client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>DCR - DADOS Role - Conformance Suite - 13 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite - 24 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.webhookWaitTime<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.paymentAmount |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.apibase<br>directory.keystore |

</details>

<details>
<summary>DCR - Automatic FVP Homologation - Conformance Suite - 18 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.org_jwks |
| Second client TLS certificates | mtls2.cert<br>mtls2.key<br>mtls2.ca |
| Third client TLS certificates | mtls3.cert<br>mtls3.key<br>mtls3.ca |
| Resource | resource.brazilOrganizationId<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory2.client_id<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>DCR - Delete Not Executed - Conformance Suite - 13 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

# Test modules

<details>
<summary>DCR - BRCAC AE 2027 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| dcr_api_brcac-ae-support_test-module | Checks the same acceptance of the current BRCAC and an ICP-Brasil AE certificate, using the suite's own fixed pair, so the software statement must start with no registered client. |

</details>

<details>
<summary>DCR - DADOS Role - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| dcr_api_dados-happy-flow_test-module_v2 | Registers a new client from a DADOS software statement and completes an authorisation flow against it. |
| dcr_api_dados_unauthorized-client_test-module_v2 | Checks a software statement holding only the PAGTO role cannot obtain the resources scope, and that asking for it fails with invalid_scope. |
| dcr_api_dados-attempt-client-takeover_test-module_v2 | Registers a client, then attempts to take it over using valid credentials belonging to a different client, which must be refused. |

</details>

<details>
<summary>DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| dcr_api_dcm-pagto-webhook-acsc_test-module-v5 | Checks the webhook endpoint is implemented and is called when a payment status changes, for the payments v5 API. Fails if debtor and creditor share an ISPB. |
| dcr_api_dcm-pagto-webhook-schd_test-module-v5 | Checks the webhook endpoint is called when a scheduled payment moves to SCHD, for the payments v5 API. |
| dcr_api_dcm-pagto-webhook_test-module-v5 | Checks a webhook endpoint registered during client management is accepted and then called when a payment status changes, for the payments v5 API. Fails if debtor and creditor share an ISPB. |
| dcr_api_dcm-pagto-remove-webhook_test-module-v5 | Checks a client management request can remove the webhook endpoint, and that a webhook is retried after a failure response, for the payments v5 API. Fails if debtor and creditor share an ISPB. |
| dcr_api_dcm-pagto-wrong-webhook_test-module-v5 | Checks webhook_uris is validated against software_api_webhook_uris on the software statement and a mismatch is refused, for the payments v5 API. |

</details>

<details>
<summary>DCR - Automatic FVP Homologation - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| dcr_api_fvp-brcac-ae-support_test-module | Checks the server accepts both the current BRCAC and one issued under the ICP-Brasil AE profile for the same software statement, with the certificates taken from the test configuration. |

</details>

<details>
<summary>DCR - Delete Not Executed - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| dcr_api_all-scopes-no-unregistration_test-module | Registers a client carrying every phase 2 and 3 scope and leaves it in place, returning its client_id for use by other tests. |

</details>

# Spreadsheet

[CS-DCR.xlsx](uploads/1f569dde34a009d3f81cdc056774d1ee/CS-DCR.xlsx)

# Change history

<details>
<summary>2026 - 12 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 14/12/2026 | DCR modules with an AE profile BRCAC: the new SSA is obtained with the current BRCAC, and a client the AE BRCAC fails to unregister is unregistered again with the current one, so none is left registered. The AE failure is still reported; a failed retry shows as a warning. | No | [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931) |
| 07/12/2026 | Automatic FVP Mirror: the configuration form asks again for the CPF and the CNPJ, which the Certisign module added on 27/11 had hidden for the whole plan. The internal homologation plan is unchanged. | No | [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936) |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 30/10/2026 | The module is now called dcr_api_brcac-ae-support_test-module, where it was dcr_api_brcac2022-support_test-module. It registers the Software Statement twice and removes each client before the next step, so the Software Statement must have no registered client when it starts. The payments consents module left the homologation plan, which runs the BRCAC module alone. | No | - |
| 30/10/2026 | The BRCAC plan is now DCR - BRCAC AE 2027 and takes two certificates from the configuration, one current BRCAC and one issued under the new ICP-Brasil AE profile, both from the same Software Statement. It no longer uses a hardcoded certificate. | No | - |
| 14/09/2026 | The single directory server registration test was retired from both DCR plans. Everything it checked is covered by the focused directory modules that replaced it, each of which names the check that failed instead of reporting one pass or fail for the whole registration. | No | [#2838](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2838) |
| 04/09/2026 | The PAGTO role plan for Payments v4.0.1 with Webhook v1.0.0 left the suite, following Payments v4.0.1 itself. The equivalent plan for Payments v5.0.0 with Webhook v1.3.0 is the one to run. | No | - |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 26/06/2026 | The DCM PAGTO role webhook plan built on webhook swagger 1.0.0 left the suite in the clean-up of superseded versions. The v1.3.0 plan covers it. | No | - |
| 11/04/2026 | The PAGTO role plan for Payments v5.0.0 with Webhook v1.3.0 was released. It runs the same five checks as the v4.0.1 plan against the newer versions. | No | - |

</details>

<details>
<summary>2024 - 2 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 11/07/2024 | The DCM DADOS role plan left the suite, with its subject DN module. | No | - |
| 29/01/2024 | The PAGTO role plan built on the v2 payments modules left the suite, with the forty-four modules only it used. The DCR plans that remain cover the role against the current payments versions. | No | - |

</details>

<details>
<summary>2023 - 1 change</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 24/11/2023 | The PAGTO role plan for Payments v4.0.1 with Webhook v1.0.0 was released, covering webhook registration, removal, retry after a failed delivery, and delivery on both immediate and scheduled payment status changes. | No | - |

</details>

<details>
<summary>2022 - 3 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 25/10/2022 | The FVP homologation plan was released. | No | - |
| 29/09/2022 | The DADOS role plan was released, covering the happy path, an attempted takeover of a client belonging to another participant, and the refusal of the resources scope to an assertion that does not carry the role. | No | - |
| 13/09/2022 | First DCR plans released: registration with a certificate in the new BRCAC format, and a registration with the full scope set that deliberately leaves the client in place. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*5 plans, 11 modules. Generated on 29/12/2026.*

<!-- assuretools:published 229bee5418ba8 -->
