---
title: Breaking Changes
---

# Overview

Every breaking change to the Conformance Suite, grouped by product, newest first. Each row names the date of the change, the test plan, the modules it reached, what changed, and the GitLab issue where it is discussed.

The same list is at the end of this page as JSON, for anyone reading it through the GitLab API.

# By product

<details>
<summary>CIBA - 2 breaking changes</summary>

Product page: [CIBA](CIBA)

| Date | Page | Test plan | Modules | What changed | Issue |
|---|---|---|---|---|---|
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_PF-PJ_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_PF_test-module_v2-1<br>ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1<br>ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PF_test-module_v2-1<br>ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1<br>ciba_ping-to-poll-fallback_PF_test-module_v2-1<br>ciba_ping-to-poll-fallback_PJ_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 17/11/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_test-plan_v2-1 | ciba_consent-approval_ping_happy-path_test-module_v2-1 | CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr. | [#2916](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916) |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |
| 30/10/2026 | [Customer Data](CIBA/Customer-Data) | ciba_customer-data_PF-PJ_test-plan_v2-1 | All modules | The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start. | [#2914](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914) |

</details>

<details>
<summary>Optimised Journey v1.0 - 1 breaking change</summary>

Product page: [Optimised Journey v1.0](Optimized-Journey)

| Date | Page | Test plan | Modules | What changed | Issue |
|---|---|---|---|---|---|
| 11/05/2026 | [Optimised Journey v1.0](Optimized-Journey) | optimised-journey_automatic-payments_test-plan_v1 | optimised-journey_sweeping_payments-core_test-module-v1 | The sweeping core module was extended: it now polls the Resources API, validates the self endpoint and checks the payment reaches ACSC, and it requires exactly one resource with status AVAILABLE. | [#2691](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2691) |

</details>

# Data

Format `breaking-changes/v1`. Dates are ISO, plans and modules are their technical names, and `allModules` is true where a change was stated for every module of the plan.

<details>
<summary>JSON</summary>

```json
{
  "format": "breaking-changes/v1",
  "generatedOn": "2026-12-30",
  "products": [
    {
      "product": "CIBA",
      "path": "CIBA",
      "changes": [
        {
          "date": "2026-11-17",
          "page": {
            "title": "Customer Data",
            "path": "CIBA/Customer-Data"
          },
          "change": "CIBA Customer Data, beta.1 and beta.2: discovery must advertise ping only, no user code, PS256 and the backchannel endpoint in mtls_endpoint_aliases. Registration asks for an encrypted ID token, so the configured client jwks needs an encryption key, and must return the CIBA values requested. The ID token must be encrypted (RSA-OAEP, A256GCM, with kid), signed with PS256 and carry a permitted acr.",
          "issue": {
            "number": 2916,
            "url": "https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2916"
          },
          "plans": [
            {
              "name": "ciba_customer-data_PF-PJ_test-plan_v2-1",
              "displayName": "CIBA - v2.1.0 - Customer Data - Conformance Suite",
              "allModules": false,
              "modules": [
                "ciba_consent-approval_ping_happy-path_PF_test-module_v2-1",
                "ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1",
                "ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1",
                "ciba_redirect-start_ciba-fallback_PF_test-module_v2-1",
                "ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1",
                "ciba_ping-to-poll-fallback_PF_test-module_v2-1",
                "ciba_ping-to-poll-fallback_PJ_test-module_v2-1"
              ]
            },
            {
              "name": "ciba_customer-data_test-plan_v2-1",
              "displayName": "ciba_customer-data_test-plan_v2-1",
              "allModules": false,
              "modules": [
                "ciba_consent-approval_ping_happy-path_test-module_v2-1"
              ]
            }
          ]
        },
        {
          "date": "2026-10-30",
          "page": {
            "title": "Customer Data",
            "path": "CIBA/Customer-Data"
          },
          "change": "The client registration now sends backchannel_authentication_request_signing_alg as PS256 and backchannel_user_code_parameter as false, and checks that the configured signing key uses PS256. The specification makes the signing algorithm mandatory once the grant types include the CIBA grant, so a server that enforces it refused the registration with 400 and the plan could not start.",
          "issue": {
            "number": 2914,
            "url": "https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2914"
          },
          "plans": [
            {
              "name": "ciba_customer-data_test-plan_v2-1",
              "displayName": "ciba_customer-data_test-plan_v2-1",
              "allModules": true,
              "modules": []
            },
            {
              "name": "ciba_customer-data_PF-PJ_test-plan_v2-1",
              "displayName": "CIBA - v2.1.0 - Customer Data - Conformance Suite",
              "allModules": true,
              "modules": []
            }
          ]
        }
      ]
    },
    {
      "product": "Optimised Journey v1.0",
      "path": "Optimized-Journey",
      "changes": [
        {
          "date": "2026-05-11",
          "page": {
            "title": "Optimised Journey v1.0",
            "path": "Optimized-Journey"
          },
          "change": "The sweeping core module was extended: it now polls the Resources API, validates the self endpoint and checks the payment reaches ACSC, and it requires exactly one resource with status AVAILABLE.",
          "issue": {
            "number": 2691,
            "url": "https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2691"
          },
          "plans": [
            {
              "name": "optimised-journey_automatic-payments_test-plan_v1",
              "displayName": "Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite",
              "allModules": false,
              "modules": [
                "optimised-journey_sweeping_payments-core_test-module-v1"
              ]
            }
          ]
        }
      ]
    }
  ]
}
```

</details>

*Generated on 30/12/2026 from the change history of every page.*

<!-- assuretools:published 1a642b05ca1553 -->
