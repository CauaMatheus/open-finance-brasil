---
title: Credit Portability on Mock Bank
---
# Testing Credit Portability Against Mock Bank

The Raidiam Services Ltd. Mock Bank — hereafter referred to as Mock Bank or MB —  is an implementation of several Open Finance Brasil APIs, including the Loans API and the Credit Portability API. Hosted on Raidiam servers, it provides a controlled environment for testing and conformance validation. MB replicates the behavior of the APIs but is not connected to real financial systems — for example, credit portability flows are fully simulated and do not result in actual transfers between institutions.

The Credit Portability API is fully implemented and functional in the Mock Bank, in accordance with the latest version of the [Open Finance Brazil Credit Portability API](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/905740587/PC+API+-+Portabilidade+de+Cr+dito+-+CPC). 

As the Mock Bank is continuously evolving to support the latest versions of the Open Finance Brasil APIs, institutions may encounter issues when executing tests. These issues can be related to both dubious specifications or because a Mock Bank behaviour is not in line with the defined specifications. In either case, we require institutions to open a [GitLab issue ticket](https://gitlab.com/obb1/certification/-/issues) so we can have it evaluated by our engineering team. Be sure to include:
- A brief description of the issue
- The test environment used (e.g. Conformance Suite)
- The `x-fapi-interaction-id` from the response, if available

# Example of Valid Test Configuration

The following JSON object should be placed in the JSON Configuration field in the Conformance Suite configuration page:

<details>
<summary>JSON Configuration for Credit Portability</summary>

```
{
    "alias": "obbsb",
    "description": "Credit Portability",
    "server": {
        "discoveryUrl": "https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration"
    },
    "directory": {
        "keystore": "https://keystore.sandbox.directory.openbankingbrasil.org.br/",
        "client_id": "984e85a9-9001-40eb-97b3-194f5afbd956"
    },
    "resource": {
        "consentUrl": "https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/consents/v3/consents",
        "brazilCpf": "76109277673",
        "brazilOrganizationId": "b961c4eb-509d-4edf-afeb-35642b38185d"
    },
    "consent": {},
    "browser": [
        {
            "match": "https://auth.mockbank.openbankingbrasil.org.br/auth*",
            "tasks": [
                {
                    "task": "Login",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "text",
                            "name",
                            "login",
                            "ralph.bragg@gmail.com",
                            "optional"
                        ],
                        [
                            "text",
                            "name",
                            "password",
                            "P@ssword01",
                            "optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//button[contains(text(),\"Sign in\")]",
                            "optional"
                        ]
                    ]
                },
                {
                    "task": "Consent",
                    "optional": true,
                    "match": "https://auth.mockbank.openbankingbrasil.org.br/interaction*",
                    "commands": [
                        [
                            "wait",
                            "xpath",
                            "//*",
                            60,
                            ".*Before proceeding, we need to confirm some information:*",
                            "update-image-placeholder-optional"
                        ],
                        [
                            "click",
                            "xpath",
                            "//input[@id='consent-toggle']/following-sibling::div[1]"
                        ],
                        [
                            "click",
                            "id",
                            "continue-button"
                        ]
                    ]
                },
                {
                    "task": "Verify Complete",
                    "match": "*/test/*/callback*",
                    "commands": [
                        [
                            "wait",
                            "id",
                            "submission_complete",
                            10
                        ]
                    ]
                }
            ]
        }
    ],
    "client": {
        "jwks": "<insert your own client JWKS, including the private signing key>",
        "org_jwks": "<insert your own organisation JWKS, including the private key>",
        "client_id": "Jj-hosRwYqvtnQZNph2Ah"
    },
    "mtls": {
        "cert": "<insert your own transport certificate (PEM), issued in the sandbox Directory>",
        "key": "<insert the private key of your own transport certificate (PEM)>",
        "ca": "<insert the sandbox Directory CA chain (PEM)>"
    }
}
```

</details>