# Overview

[Open Finance Brazil](https://openfinancebrasil.org.br/) and [Open Insurance Brazil](https://opinbrasil.com.br/) have released in the Fourth Quarter of 2023 an Update on the Ecosystem [FAPI Security Profile](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/82083996/EN+Open+Finance+Brasil+Financial-grade+API+Security+Profile+1.0+Implementers+Draft+3), currently based on [FAPI 1.0 Advanced](https://openid.net/specs/openid-financial-api-part-2-1_0.html), aiming to better standardize the registration journey by reducing the number of choices that a Server may chose to respond when communicating with an Application.

In order to enable testing by the Ecosystem for the New Profile, the Mock Bank will be updated, in the first moment, to optionally support the New Profile, and, in the second moment, to only support the new Profile. This document aims to explain how this can be configured so the Mock Bank can be used for testing.

Details on when Open Finance Expects timelines around when this change is expected to take place should be consulted directly on the [Open Finance Brazil Calendar Page](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/calendars)

# Release Dates

- 27/11/23 - Update the Mock Bank to Optionally Support the New Profile
- TBD - Update the Mock Bank to Only Support the New Profile

# Changes Implemented With the New Profile

When executing the Mock Bank on the New Profile, the Following List of Changes will be enforced, on top of the already required definitions of the First Version of the FAPI Profile :

| Attribute                           | Enforced Behaviour                                                                                                |
| ----------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| response_type                       | code id_token                                                                                                     |
| id_token claims                     | shall include an acr claim on the id_token, either "urn:brasil:openbanking:loa2" or "urn:brasil:openbanking:loa3" |
| id_token encryption                 | shall encrypt the id_token using RSA-OAEP with A256GCM                                                            |
| Client Authentication Type          | private_key_jwt                                                                                                   |
| Pushed Authorization Requests (PAR) | Mandatory                                                                                                         |
| subject_type                        | public                                                                                                            |
| response_mode                       | fragment                                                                                                          |

# Enabling the New Profile on the Mock Bank - Optionality Period

To Enable the Mock Bank to be executed with the New Profile the existing client registered within the Mock Bank must be updated to support the Behaviours highlighted above.

To toggle this configuration the client configuration must be updated while the field software_policy_uri, set within the Software Statement on the Sandbox Directory, is set as "software_policy_uri": "https://www.fapi.new". This means that a DCR or DCM must be executed right after this field is updated on the Directory, as the Mock Bank Server will obtain this information only once the registered SSA is updated.

An Example Collection on PostMan which includes the Call to the Sandbox Directory Assertion Endpoint, the Registration Request, as well as the mTLS certificates can be found below :

- [Mock_Bank_-_DCR.postman_collection.json](uploads/3cc027918bf9a4076dc828c9b91e371c/Mock_Bank_-_DCR.postman_collection.json)
- Use your own transport certificate and its private key, issued in the sandbox Directory.

# Mock Bank and the OIDF FAPI-OP Tests

The Mock Bank can also be used against the [OIDF Conformance Suite](https://www.certification.openid.net/login.html) to evaluate the updated tests for the FAPI Unique Profile. For this, the following configuration file can be used, which relies on Sofware Statement 10120340-3318-4baf-99e2-0b56729c4ab2 (Client_1) and 9e357995-a191-4860-9db7-ceda3692a8c9 ( Client_2), both from Organization with ID 74e929d9-33b6-4d85-8ba7-c146c867a817 : 

<details>
<summary>Example of Configuration with the Mock Bank for the Updated FAPI-OP Test</summary>

```
{
    "consent": {
        "productType": "personal"
    },
    "alias": "obbsb",
    "description": "Mock Bank Phase 2 Testing",
    "publish": "everything",
    "server": {
        "discoveryUrl": "https://auth.mockbank.poc.raidiam.io/.well-known/openid-configuration"
    },
    "client": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "client_id": "En6fJZdp4YlBqFV9R5zqp",
        "scope": "openid accounts resources",
        "org_jwks": "<insert your own organisation JWKS, including the private key>"
    },
    "mtls": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "client2": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "client_id": "R0MeRnrJCTIClaKaOq5-M",
        "scope": "openid accounts resources",
        "org_jwks": "<insert your own organisation JWKS, including the private key>"
    },
    "mtls2": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    },
    "resource": {
        "consentUrl": "https://matls-api.mockbank.poc.raidiam.io/open-banking/consents/v2/consents",
        "brazilCpf": "76109277673",
        "brazilOrganizationId": "74e929d9-33b6-4d85-8ba7-c146c867a817",
        "resourceUrl": "https://matls-api.mockbank.poc.raidiam.io/open-banking/resources/v2/resources"
    },
    "directory": {
        "client_id": "QjRzruzFWi_U_tMahlz01",
        "discoveryUrl": "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration",
        "participants": "https://data.sandbox.directory.openbankingbrasil.org.br/participants",
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br"
    }
}
```

</details>

The Certificates on the Configuration File Above are set to expire on - 2024-08-24 16:37:00 

Past successful executions can be seen on:

| Test Name                      | Test Results |
| ------------------------------ | ------------ |
| fapi1-advanced-final-test-plan | [30/11/23](https://demo.certification.openid.net/plan-detail.html?plan=bTiKj2eO4ot3d&public=true)     |