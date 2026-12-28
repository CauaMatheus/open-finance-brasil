---
title: FAPI-BR
---

# Overview

FAPI-BR is the security profile every Open Finance Brasil implementation is
built on. The two plans, one automated and one manual, validate the part of it that governs the request_uri, the
reference an authorisation server hands back from the PAR endpoint and that
carries the whole authorisation request through the redirect.

Version 2.2.0 of the profile rewrote item 23 of section 5.1 to say exactly when
that reference is consumed and how long it has to remain valid. The motivation
is recorded in the specification itself: stopping a request_uri from being
invalidated by a preload or by duplicate calls. A browser, an antivirus or a
messaging app that fetches a link before the user opens it was enough to break
an authorisation that had not started yet, and the participant saw a journey
fail for no reason they could act on.

The modules here check the two halves of that rule and the two boundaries
around it: that the reference lasts at least as long as the profile demands,
that merely reaching the authorisation endpoint does not spend it, that
submitting credentials does, and that it stops working when the institution
said it would and not before.

# Before you start

- The plan runs against whichever consent family the institution has registered. Each module resolves the consent endpoint from the Directory, preferring the data consents family and falling back to payment consents, so the same plan serves a transmitter of data and one of payments with no configuration change.
- Three of the four modules need a person at the screen. Only the expiry boundary runs unattended.
- The consumption module gives the tester 90 seconds to authenticate and then deliberately waits. That window is there so the consent can be confirmed as still AWAITING_AUTHORISATION before the second request is made, because a rejection only proves the rule if the journey had not been concluded.
- The expiry module fails outright when the declared expires_in is longer than 600 seconds, and reports the value it read. It then waits the full lifetime out, so expect it to take several minutes.
- Declaring a long request_uri validity does not make this plan easier. The minimum is 120 seconds and the test that matters is the one that waits out whatever you declared.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| FAPI-BR - v2.2.1 - Manual - Conformance Suite | fapi-br_manual_test-plan_v2-2-1 | 4 | 29/10/2026 |
| FAPI-BR - v2.2.1 - Conformance Suite | fapi-br_test-plan_v2-2-1 | 4 | 28/09/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>FAPI-BR - v2.2.1 - Manual - Conformance Suite - 16 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId<br>resource.businessEntityIdentification |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>FAPI-BR - v2.2.1 - Conformance Suite - 16 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId<br>resource.businessEntityIdentification |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

# Test modules

<details>
<summary>FAPI-BR - v2.2.1 - Manual - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| fapi-br_minimum-validity_manual_test-module_v2-2-1 | Checks the PAR endpoint returns an expires_in of at least 120 seconds, and that a request_uri issued under that minimum completes the journey, on the manually driven plan. |
| fapi-br_screen-load-no-consume_manual_test-module_v2-2-1 | Checks that loading the authorization screen and leaving it without submitting credentials leaves the request_uri unconsumed, on the manually driven plan. |
| fapi-br_consumption-at-authentication_manual_test-module_v2-2-1 | Checks the request_uri is consumed from the moment the user submits credentials, so reusing it is refused even when the consent was never authorised, on the manually driven plan. |
| fapi-br_expired-request-uri_manual_test-module_v2-2-1 | Checks a request_uri still works shortly before the declared expires_in and is refused after it, so the advertised validity is honoured at both ends, on the manually driven plan. |

</details>

<details>
<summary>FAPI-BR - v2.2.1 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| fapi-br_minimum-validity_test-module_v2-2-1 | Checks the PAR endpoint returns an expires_in of at least 120 seconds, and that a request_uri issued under that minimum completes the journey. |
| fapi-br_screen-load-no-consume_test-module_v2-2-1 | Checks that reaching the authorization endpoint without submitting credentials leaves the request_uri unconsumed, including when two requests arrive at once. |
| fapi-br_consumption-at-authentication_test-module_v2-2-1 | Checks the request_uri is consumed from the moment the user submits credentials, so reusing it is refused even when the consent was never authorised. |
| fapi-br_expired-request-uri_test-module_v2-2-1 | Checks a request_uri still works shortly before the declared expires_in and is refused after it, so the validity the institution advertises is honoured at both ends. |

</details>

# Spreadsheet

[CS-FAPI-BR.xlsx](uploads/f0bc75c98248a819e1ae69d9957695c0/CS-FAPI-BR.xlsx)

# Change history

<details>
<summary>2026 - 7 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 29/10/2026 | The manual plan was released at v2.2.1, with four modules: the request URI consumed at authentication and when it has expired, the minimum validity of the authorisation request, and a screen load that must not consume it. | No | [#2902](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2902) |
| 29/10/2026 | The FAPI-BR plans take resource.businessEntityIdentification on the configuration form. A run for a personal customer validates the CPF and sets the Phase 2 product type from it. | No | - |
| 22/10/2026 | The consent takes its product type and business entity from the documents in the configuration, instead of assuming them. | No | - |
| 28/09/2026 | Page created. It carries the plans and modules read from the suite itself, and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/09/2026 | The FAPI-BR v2.2.1 plan was added, with four modules covering the request_uri rules in section 5.1 of the security profile. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*2 plans, 8 modules. Generated on 28/12/2026.*

<!-- assuretools:published 1ab8d899b8a935 -->
