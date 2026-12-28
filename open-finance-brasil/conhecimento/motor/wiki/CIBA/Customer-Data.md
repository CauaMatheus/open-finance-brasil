---
title: Customer Data
---

[← CIBA](CIBA)

# Overview

Decoupled authorisation of a Customer Data consent, from client registration to a
call on a protected resource. The plan checks that the transmitting institution
publishes the backchannel capability, accepts a backchannel authorisation request
bound to an existing consent, notifies the receiver through the ping delivery
mode, and issues a token the Resources API accepts.

It covers personal and business consents, and two recoveries as well as the clean
path: the fallback to polling when the ping notification does not arrive, and the
fallback to CIBA after an authorisation that began as a redirect.

It also checks that a consent created for the Optimised Journey, sent with
isLinked, cannot be authorised through CIBA: the holder must reject it, or refuse
it at creation when it does not offer the Optimised Journey.

It does not re-validate the payload of the Consents or Resources APIs. Those are
used here only to prove the flow reached an authorised consent and a usable token.

# Breaking changes

One row per test plan a breaking change reached. Every breaking change in the suite, by product, is on [Breaking Changes](Breaking-Changes).

<details>
<summary>2 breaking changes, latest 17/11/2026</summary>

| Date | Test plan | Modules | What changed | Issue |
|---|---|---|---|---|
| 17/11/2026 | ciba_customer-data_PF-PJ_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_PF_test-module_v2-1<br>ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1<br>ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PF_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1<br>ciba_ping-to-poll-fallback_PF_test-module_v2-1<br>ciba_ping-to-poll-fallback_PJ_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 17/11/2026 | ciba_customer-data_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 30/10/2026 | ciba_customer-data_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 30/10/2026 | ciba_customer-data_PF-PJ_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |

</details>

# Before you start

- The Software Statement must carry the notification endpoint. Register software_backchannel_client_notification_endpoint in the Directory, on the software statement of the client you will use. The address to register is the one the plan's own configuration form shows beside that field, with {alias} replaced by the alias you are using. It is not repeated here because it is a test-environment address and it moves; the form is where it is current. The test reads the value from the SSA, checks that the host matches the Conformance environment and that the alias segment matches your configuration, and registers its client with it. Without it the flow cannot start. This is not software_api_webhook_uris, which is the Phase 3 webhook field and plays no part here.
- The client is created by the test. It performs a DCR call for a CIBA enabled client, with backchannel_token_delivery_mode as ping, and deletes it at the end even when the test fails.
- The notification endpoint must be mTLS protected.
- A tester must approve the consent in the decoupled channel. The suite waits up to 10 minutes and nothing is redirected to a browser. Three modules need nobody. The business consent refused for a missing requester name never reaches an approval, and in the two Optimised Journey modules the holder rejects the consent itself.
- Consents - Offers Optimised Journey is a required self-declaration on the configuration form, true or false. Left blank, the two Optimised Journey modules stop at the start with an error naming the field.
- In the ping happy path and the redirect-start fallback, personal and business, the Resources API is polled every 30 seconds for up to 5 minutes while it answers 202 and must end on 200. Then a data API the authorisation server declares in the Directory is called and must answer 200.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| CIBA - v2.1.0 - Customer Data - Conformance Suite | ciba_customer-data_PF-PJ_test-plan_v2-1 | 9 | 28/08/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>CIBA - v2.1.0 - Customer Data - Conformance Suite - 22 fields</summary>

| Section | Fields |
|---|---|
| Test Information | automated_ciba_approval_url<br>automated_ciba_approval_secret |
| Server | server.discoveryUrl<br>server.jwks |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | consent.supportedProductTypes<br>resource.offersOptimisedJourney<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.loggedUserName<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>CIBA - v2.1.0 - Customer Data - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/08/2026 | 2.1.0-beta.1 | Plan made available in the suite |
| 18/09/2026 | 2.1.0-beta.2 | Version made available |
| 18/11/2026 | 2.1.0 | Version made available |

</details>

# Test modules

<details>
<summary>CIBA - v2.1.0 - Customer Data - Conformance Suite - 9 modules</summary>

| Test module | What it does |
|---|---|
| ciba_consent-approval_ping_happy-path_PF_test-module_v2-1 | Checks the full CIBA ping authorisation of a personal consent, from client credentials through to resource access, with no fallback. |
| ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1 | Checks the full CIBA ping authorisation of a consent created for a business entity, from client credentials through to resource access, with no fallback. |
| ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1 | Checks a business entity consent sent without loggedUser.name is refused at the CIBA authorisation request, which Consents v3.4.0 makes mandatory for a PJ client. |
| ciba_redirect-start_ciba-fallback_PF_test-module_v2-1 | Checks an authorisation that begins as a FAPI hybrid redirect and falls back to CIBA to complete. |
| ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1 | Checks an authorisation for a business entity consent that begins as a FAPI hybrid redirect and falls back to CIBA to complete. |
| ciba_ping-to-poll-fallback_PF_test-module_v2-1 | Checks that when the ping callback keeps failing the receiver falls back to polling the consent status until the authorisation completes. |
| ciba_ping-to-poll-fallback_PJ_test-module_v2-1 | Checks the ping to poll fallback on a business entity consent: with the callback failing, the receiver polls the consent status until the authorisation completes. |
| ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1 | Checks a personal Optimised Journey consent is rejected under CIBA with CONSENT_TECHNICAL_ISSUE and yields no token, or refused with 422 where the journey is not offered. |
| ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1 | Checks a business Optimised Journey consent is rejected under CIBA with CONSENT_TECHNICAL_ISSUE and yields no token, or refused with 422 where the journey is not offered. |

</details>

# Spreadsheet

[CS-Customer-Data.xlsx](uploads/b7214295dff296f00760bb51a040b0d6/CS-Customer-Data.xlsx)

# Change history

<details>
<summary>2026 - 27 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 21/12/2026 | CIBA Customer Data: the modules check that the x-fapi-interaction-id they send is echoed back on every consent and Resources response that answers 200, and on the Resources polls that answer 202. | No | - |
| 07/12/2026 | CIBA Customer Data, every ping module: the bc-authorize request asks only for the scopes the consent's permissions cover, plus openid, consents and resources, as the CIBA relying party guide (4.3.3) requires. A scope the consent does not grant is no longer requested. | No | [#2935](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2935) |
| 19/11/2026 | CIBA Customer Data v2.1.0: two modules added, ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1 and ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1. They create a consent for the Optimised Journey, sent with isLinked, and check it cannot be authorised through CIBA. With Consents - Offers Optimised Journey set to true, the holder must reject it with rejectedBy ASPSP and reason CONSENT_TECHNICAL_ISSUE, and the token endpoint must answer 400 access_denied with no token. Set to false, the consent must be refused at creation with 422 COMBINACAO_PERMISSOES_INCORRETA. The field is a new required self-declaration on the configuration form. | No | - |
| 18/11/2026 | CIBA Customer Data v2.1.0: after the consent is authorised, the ping happy path and the redirect-start fallback modules, PF and PJ, call a data API the authorisation server declares in the Directory and expect 200. | No | - |
| 18/11/2026 | CIBA Customer Data v2.1.0: the client certificate on the ping notification must be published in the transport keys of its software statement in the Directory, and its CNPJ must match the registration number of the organisation that owns the authorisation server. | No | - |
| 18/11/2026 | CIBA Customer Data leaves beta: the plan is now v2.1.0, ciba_customer-data_PF-PJ_test-plan_v2-1. The beta.1 plan, ciba_customer-data_test-plan_v2-1 with ciba_consent-approval_ping_happy-path_test-module_v2-1, was removed from the suite. | No | - |
| 17/11/2026 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | Yes | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 11/11/2026 | The consents access token is refreshed before the authorised check that follows the ping, so a token that expired during the wait no longer fails the check. Seven module summaries also said the receiver's access token where the token obtained is the transmitter's. | No | [#2919](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2919) |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 30/10/2026 | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | Yes | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 21/10/2026 | The ping notification check validates the client certificate the holder presents and reports the verdict, instead of accepting any certificate that completes the handshake. | No | - |
| 14/10/2026 | Both plans show two optional fields, automated_ciba_approval_url and automated_ciba_approval_secret. Left blank, the run stays on the manual approval journey. | No | - |
| 30/09/2026 | The beta.1 plan negotiates its client scopes against what the authorisation server supports, as the beta.2 plan already did, instead of asking for the full set and being refused for a scope the holder does not offer. | No | - |
| 28/09/2026 | The happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2885](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2885) |
| 28/09/2026 | On the beta.1 plan, the happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2884](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2884) |
| 24/09/2026 | The notification endpoint check became a check rather than a step that could alter the run, and in the sandbox it points at the mTLS host. | No | - |
| 24/09/2026 | Register `software_backchannel_client_notification_endpoint` with the host in each module's setup step. It moved, and a software statement carrying the previous one receives no ping. | No | - |
| 22/09/2026 | The beta.1 plan was published again beside beta.2, in its earlier format, where the ping endpoint comes from software_api_webhook_uris. beta.2 carries all seven modules, personal and business customer, and takes the ping endpoint from backchannel_client_notification_endpoint. | No | [#2882](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2882) |
| 21/09/2026 | Corrections across all seven modules from the first round of testing against a holder. | No | - |
| 21/09/2026 | The CIBA customer data modules validate the access token's length, entropy and `expires_in` on the token response. | No | - |
| 18/09/2026 | Four modules were added for the business customer: the ping happy and unhappy paths, the fallback from ping to poll, and the fallback from a redirect start into CIBA. The unhappy path checks that a consent sent without loggedUser.name is refused, which Consents v3.4.0 makes mandatory for a PJ client under CIBA. The plan moved to v2.1.0-beta.2 with them. | No | - |
| 18/09/2026 | The client scope is negotiated against what the authorisation server supports, instead of asserting the full set and being refused for a permission the holder does not offer. | No | - |
| 11/09/2026 | The plan gained the ping-to-poll and redirect-start fallback modules. | No | - |
| 01/09/2026 | The consent takes its product type and the documents it needs from the configuration instead of assuming them, and the resource read waits for the polling to return. | No | - |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | First beta released, with the ping happy path: register a CIBA enabled client, create the consent, call bc-authorize, receive the ping notification, exchange the auth_req_id for a token and reach the Resources API. | No | - |

</details>

# Notes

- Which modules run is decided by the product types, not by a fallback switch. The personal modules run when consent.supportedProductTypes on the form and the authorisation server's Directory record both include personal products, and the business ones when both include business products. A module is skipped when both exclude its product type, and the run fails at the start when the form and the Directory disagree, because one of the two is wrong and guessing which would certify against the wrong configuration.
- Consents - Offers Optimised Journey decides what the two Optimised Journey modules expect, not whether they run; the product types decide that. Set to true, the consent sent with isLinked must be created and read back with journey.isLinked true, the holder must reject it, polled for up to 2 minutes, with rejectedBy ASPSP and reason CONSENT_TECHNICAL_ISSUE, and the token endpoint must answer 400 access_denied with no token. Set to false, the consent must be refused at creation with 422 COMBINACAO_PERMISSOES_INCORRETA. The same field decides whether the Consents v3.4.0 module for an institution that does not offer the journey runs.
- consent.loggedUserName is load-bearing for the business modules. Consents v3.4.0 makes loggedUser.name mandatory for a PJ client under CIBA, and one module exists to confirm that a consent without it is refused.

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*1 plan, 9 modules. Generated on 28/12/2026.*

<!-- assuretools:published 21af010e89462 -->
