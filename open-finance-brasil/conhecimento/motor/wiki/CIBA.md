---
title: CIBA
---

# Overview

CIBA (Client Initiated Backchannel Authentication) lets a receiving organization
obtain the customer's authorisation through a decoupled channel, with no browser
redirect. The customer is notified in the transmitting organization's own app,
approves there, and the receiver is told the result over the backchannel.

CIBA is tested per product, because the consent, the scopes and the protected
resources differ between them. This page is the entry point for all of them.

The test plans validate the authorisation flow itself, the delivery mode
notification, and that the resulting token is accepted at a protected endpoint.
They do not re-validate the payload of the Consents or Resources APIs, which the
dedicated plans for those APIs cover.

# Pages

| Page | Plans |
|---|---|
| [Customer Data](CIBA/Customer-Data) | 1 |

# Breaking changes

One row per test plan a breaking change reached. Every breaking change in the suite, by product, is on [Breaking Changes](Breaking-Changes).

<details>
<summary>2 breaking changes, latest 17/11/2026</summary>

| Date | Page | Test plan | Modules | What changed | Issue |
|---|---|---|---|---|---|
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_PF-PJ_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_PF_test-module_v2-1<br>ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1<br>ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PF_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1<br>ciba_ping-to-poll-fallback_PF_test-module_v2-1<br>ciba_ping-to-poll-fallback_PJ_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_PF-PJ_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |

</details>

# Spreadsheet

[CS-CIBA.xlsx](uploads/8e69ba997bb3ec3fda038bcf60f9baa4/CS-CIBA.xlsx)

# Change history

<details>
<summary>2026 - 27 changes</summary>

| Date | Page | What changed | Breaking | Issue |
|---|---|---|---|---|
| 21/12/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data: the modules check that the x-fapi-interaction-id they send is echoed back on every consent and Resources response that answers 200, and on the Resources polls that answer 202. | No | - |
| 07/12/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data, every ping module: the bc-authorize request asks only for the scopes the consent's permissions cover, plus openid, consents and resources, as the CIBA relying party guide (4.3.3) requires. A scope the consent does not grant is no longer requested. | No | [#2935](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2935) |
| 19/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: two modules added, ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1 and ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1. They create a consent for the Optimised Journey, sent with isLinked, and check it cannot be authorised through CIBA. With Consents - Offers Optimised Journey set to true, the holder must reject it with rejectedBy ASPSP and reason CONSENT_TECHNICAL_ISSUE, and the token endpoint must answer 400 access_denied with no token. Set to false, the consent must be refused at creation with 422 COMBINACAO_PERMISSOES_INCORRETA. The field is a new required self-declaration on the configuration form. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data leaves beta: the plan is now v2.1.0, ciba_customer-data_PF-PJ_test-plan_v2-1. The beta.1 plan, ciba_customer-data_test-plan_v2-1 with ciba_consent-approval_ping_happy-path_test-module_v2-1, was removed from the suite. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: after the consent is authorised, the ping happy path and the redirect-start fallback modules, PF and PJ, call a data API the authorisation server declares in the Directory and expect 200. | No | - |
| 18/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data v2.1.0: the client certificate on the ping notification must be published in the transport keys of its software statement in the Directory, and its CNPJ must match the registration number of the organisation that owns the authorisation server. | No | - |
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | Yes | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 11/11/2026 | [Customer Data](CIBA/Customer-Data) | The consents access token is refreshed before the authorised check that follows the ping, so a token that expired during the wait no longer fails the check. Seven module summaries also said the receiver's access token where the token obtained is the transmitter's. | No | [#2919](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2919) |
| 10/11/2026 | [Customer Data](CIBA/Customer-Data) | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | [Customer Data](CIBA/Customer-Data) | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | Yes | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 21/10/2026 | [Customer Data](CIBA/Customer-Data) | The ping notification check validates the client certificate the holder presents and reports the verdict, instead of accepting any certificate that completes the handshake. | No | - |
| 14/10/2026 | [Customer Data](CIBA/Customer-Data) | Both plans show two optional fields, automated_ciba_approval_url and automated_ciba_approval_secret. Left blank, the run stays on the manual approval journey. | No | - |
| 30/09/2026 | [Customer Data](CIBA/Customer-Data) | The beta.1 plan negotiates its client scopes against what the authorisation server supports, as the beta.2 plan already did, instead of asking for the full set and being refused for a scope the holder does not offer. | No | - |
| 28/09/2026 | [Customer Data](CIBA/Customer-Data) | On the beta.1 plan, the happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2884](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2884) |
| 28/09/2026 | [Customer Data](CIBA/Customer-Data) | The happy path no longer requires the Resources API to return at least one resource. It polls every 30 seconds for up to 5 minutes while the API answers 202, and expects 200. | No | [#2885](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2885) |
| 24/09/2026 | [Customer Data](CIBA/Customer-Data) | Register `software_backchannel_client_notification_endpoint` with the host in each module's setup step. It moved, and a software statement carrying the previous one receives no ping. | No | - |
| 24/09/2026 | [Customer Data](CIBA/Customer-Data) | The notification endpoint check became a check rather than a step that could alter the run, and in the sandbox it points at the mTLS host. | No | - |
| 22/09/2026 | [Customer Data](CIBA/Customer-Data) | The beta.1 plan was published again beside beta.2, in its earlier format, where the ping endpoint comes from software_api_webhook_uris. beta.2 carries all seven modules, personal and business customer, and takes the ping endpoint from backchannel_client_notification_endpoint. | No | [#2882](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2882) |
| 21/09/2026 | [Customer Data](CIBA/Customer-Data) | Corrections across all seven modules from the first round of testing against a holder. | No | - |
| 21/09/2026 | [Customer Data](CIBA/Customer-Data) | The CIBA customer data modules validate the access token's length, entropy and `expires_in` on the token response. | No | - |
| 18/09/2026 | [Customer Data](CIBA/Customer-Data) | Four modules were added for the business customer: the ping happy and unhappy paths, the fallback from ping to poll, and the fallback from a redirect start into CIBA. The unhappy path checks that a consent sent without loggedUser.name is refused, which Consents v3.4.0 makes mandatory for a PJ client under CIBA. The plan moved to v2.1.0-beta.2 with them. | No | - |
| 18/09/2026 | [Customer Data](CIBA/Customer-Data) | The client scope is negotiated against what the authorisation server supports, instead of asserting the full set and being refused for a permission the holder does not offer. | No | - |
| 11/09/2026 | [Customer Data](CIBA/Customer-Data) | The plan gained the ping-to-poll and redirect-start fallback modules. | No | - |
| 01/09/2026 | [Customer Data](CIBA/Customer-Data) | The consent takes its product type and the documents it needs from the configuration instead of assuming them, and the resource read waits for the polling to return. | No | - |
| 30/08/2026 | [CIBA](CIBA) | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | [Customer Data](CIBA/Customer-Data) | First beta released, with the ping happy path: register a CIBA enabled client, create the consent, call bc-authorize, receive the ping notification, exchange the auth_req_id for a token and reach the Resources API. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*Generated on 29/12/2026.*

<!-- assuretools:published 15ef0a4cae5417 -->
