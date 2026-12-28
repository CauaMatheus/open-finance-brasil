# Customer Data against the Mock Bank

The Mock Bank is Raidiam's implementation of the Open Finance Brasil APIs in the sandbox. This page tells you how to share customer data with it: which test customer (persona) to log in with, what data each one holds, and what answers to expect.

Payments are on a separate page: [Payments against the Mock Bank](Payments-APIs).

[[_TOC_]]

## Before you start

| What | Value |
|---|---|
| Discovery | `https://auth.mockbank.openbankingbrasil.org.br/.well-known/openid-configuration` |
| Consents API | `https://matls-api.mockbank.openbankingbrasil.org.br/open-banking/consents/v3/consents` |
| Client registration | dynamic, see [Registering against the Mock Bank (DCR)](Registering-against-the-Mock-Bank-%28DCR%29) |
| Certificates | your own, issued in the sandbox Directory |
| Password of every persona | `P@ssword01` |

The flow is the usual one:

1. Pick a persona in the table below.
2. Create the consent with the persona's CPF in `loggedUser`. For business data, also send the CNPJ in `businessEntity`.
3. When the Mock Bank asks you to log in, use the persona's e-mail and `P@ssword01`.
4. Select the products on the consent page and confirm.

The login session lasts up to 2 hours, so you can run several requests without logging in again.

The authorisation server follows FAPI 1.0 Final. It accepts `private_key_jwt` and `tls_client_auth`, and the request object by value or through PAR.

---

## Which persona to use

| You want to test | Persona |
|---|---|
| Any data API, with every product filled in | [Ralph Bragg](#ralph-bragg) or any persona in [All products](#all-products) |
| Paging (many transactions or contracts) | [Janice Santana Matos](#janice-santana-matos) |
| A resource that is `UNAVAILABLE` or `TEMPORARILY_UNAVAILABLE` | [Ralph Bragg](#ralph-bragg) or [Janice Santana Matos](#janice-santana-matos) |
| Business customer data | [Lilian Psicologia Familiar](#lilian-psicologia-familiar), or any persona with a CNPJ |
| Alphanumeric CNPJ | [Alice Silva](#alice-silva) |
| An account that needs more than one approval (joint account) | [Gabriel Nunes](#gabriel-nunes-multiple-approval) |
| A company account that is `UNAVAILABLE` as soon as the consent is authorised, with no wait (single approver) | [Bruno Souza](#bruno-souza-company-with-a-single-approver) |
| A credit portability that ends `REJECTED` | [Gabriel Nunes](#gabriel-nunes-multiple-approval), see [Mockbank Portability](Mockbank-Portability---Status-Transitions) |

---

## Personas

All logins use the password `P@ssword01`.

| Persona | Login | CPF | CNPJ for business data |
|---|---|---|---|
| Ralph Bragg | ralph.bragg@gmail.com | 76109277673 | 50685362006773 |
| Janice Santana Matos | janice.matos@email.com | 96644087000 | |
| Lilian Psicologia Familiar | lilian.psicologia@email.com | 37964623168 | 43053510000130 |
| Alice Silva | alice.silva@email.com | 08116143018 | 5W685362006744 |
| Gabriel Nunes | gabriel.nunes@email.com | 87517400444 | 097BRLY8000188 or RD091DAT000176 |
| Bruno Souza | bruno.souza@email.com | 21858449030 | 50685362006773, or RW2WA76G000120 for [his own company](#bruno-souza-company-with-a-single-approver) |
| Carolina Oliveira | carolina.oliveira@email.com | 61932335048 | 50685362006773 |
| Diego Santos | diego.santos@email.com | 50681017023 | 50685362006773 |
| Fernanda Lima | fernanda.lima@hotmail.com | 66564659008 | 50685362006773 |
| Gustavo Ferreira | gustavo.ferreira@email.com | 45789141005 | 50685362006773 |
| Helena Costa | helena.costa@yahoo.com | 14072766038 | 50685362006773 |
| Igor Rodrigues | igor.rodrigues@email.com | 77039495074 | 50685362006773 |
| Juliana Alves | juliana.alves@email.com | 49765577079 | 50685362006773 |
| Lucas Pereira | lucas.pereira@email.com | 57541317047 | 50685362006773 |

---

### Ralph Bragg

The default persona: every product, and the one used in the reference configurations at the end of this page.

<details>
<summary>What Ralph holds</summary>

| Product | What is there |
|---|---|
| Accounts | 94088392 (checking) and 11188222 (savings) |
| Credit cards | 1 |
| Loans | 12: 10 `AVAILABLE`, 1 `UNAVAILABLE`, 1 `TEMPORARILY_UNAVAILABLE` |
| Financings | 3: 2 `AVAILABLE`, 1 `UNAVAILABLE` |
| Invoice financings | 2 |
| Unarranged overdraft | 2 |
| Exchanges | yes |
| Investments | bank fixed income, credit fixed income, funds, treasury titles, variable income |
| Business data | CNPJ 50685362006773 |

The loans are set up for the credit portability tests (monthly instalments).

</details>

---

### All products

Nine personas with the same set of products. Use any of them when you need a customer other than Ralph, for example to run tests in parallel.

<details>
<summary>What each of them holds</summary>

| Product | What is there |
|---|---|
| Accounts | 2: a checking account and a savings account, numbers below |
| Credit cards | 1 |
| Loans | 3: 2 `AVAILABLE`, 1 `UNAVAILABLE` |
| Financings | 2 |
| Invoice financings | 2 |
| Unarranged overdraft | 2 |
| Exchanges | 2 |
| Investments | bank fixed income, credit fixed income, funds, treasury titles, variable income |
| Business data | CNPJ 50685362006773 |

| Persona | Checking account | Savings account |
|---|---|---|
| Bruno Souza | 48392057 | 48392058 |
| Carolina Oliveira | 59384720 | 59384721 |
| Diego Santos | 67392058 | 67392059 |
| Fernanda Lima | 75938204 | 75938205 |
| Gustavo Ferreira | 83920475 | 83920476 |
| Helena Costa | 92038475 | 92038476 |
| Igor Rodrigues | 38475029 | 38475030 |
| Juliana Alves | 49582037 | 49582038 |
| Lucas Pereira | 57392084 | 57392085 |

</details>

---

### Janice Santana Matos

Built for paging tests.

<details>
<summary>What Janice holds</summary>

| Product | What is there |
|---|---|
| Account | 85215959, with more than 50 transactions |
| Credit card | 1, with more than 50 transactions |
| Invoice financings | 20 |
| Loans | 2: 1 `AVAILABLE`, 1 `TEMPORARILY_UNAVAILABLE` |
| Financings | 1 |

</details>

---

### Lilian Psicologia Familiar

A company (CNPJ 43053510000130) for business customer data. Log in as Lilian and send her CPF in `loggedUser` and the CNPJ in `businessEntity`.

<details>
<summary>What Lilian holds</summary>

| Product | What is there |
|---|---|
| Account | 43567324 (savings) |
| Loans | 1 |
| Business data | identification, qualification and financial relations of the company, with its partners and legal representatives |

Four other partners also have a login. They hold no products: the account and the loan are Lilian's, so only her login can share them.

| Partner | Login | CPF |
|---|---|---|
| Bruno | bruno.psicologia@email.com | 74930176972 |
| Carlos | carlos.psicologia@email.com | 85631619709 |
| Lucas | lucas.psicologia@email.com | 07423913537 |
| Jorge | jorge.psicologia@email.com | 36095824990 |

</details>

---

### Alice Silva

Every product, with alphanumeric CNPJs (letters and numbers). Use her for the alphanumeric CNPJ test plans, see [Alphanumeric CNPJ](Alphanumeric-CNPJ).

<details>
<summary>What Alice holds</summary>

| Product | What is there |
|---|---|
| Accounts | 38294750 (checking) and 38294751 (savings) |
| Credit cards | 1 |
| Loans | 3: 2 `AVAILABLE`, 1 `UNAVAILABLE` |
| Financings, invoice financings, unarranged overdraft | 1 each |
| Exchanges | yes |
| Investments | bank fixed income, credit fixed income, funds, treasury titles, variable income |
| Business data | CNPJ 5W685362006744 |

</details>

---

### Gabriel Nunes (multiple approval)

Gabriel simulates an account that needs more than one approval before its data can be shared. He has his own account and is a partner of two companies. The CNPJ you send in `businessEntity` when creating the consent decides which of them the consent is for.

| `businessEntity` | The consent is for | What happens |
|---|---|---|
| none, or a CNPJ that is not one of his companies | Gabriel himself | his account stays `PENDING_AUTHORISATION`, always |
| 097BRLY8000188 | Nunes Tecnologia Ltda, account 94088401 | the other approver approves 2 minutes after the consent was created |
| RD091DAT000176 | Nunes Consultoria Ltda, account 94088402 | the other approver refuses 2 minutes after the consent was created |

In every case:

- `loggedUser` is Gabriel's CPF, 87517400444. A company CNPJ in `loggedUser` returns 400.
- The consent itself goes to `AUTHORISED` when Gabriel confirms it.
- Extending the consent returns 422 `DEPENDE_MULTIPLA_ALCADA`.

For the joint account fields of the Conformance Suite, fill `brazilCpfJointAccount` with 87517400444. To run the company flow as well, fill `brazilCnpjJointAccount` with 097BRLY8000188.

```mermaid
flowchart LR
    A["Data consent with<br/>loggedUser 87517400444"] --> B{"businessEntity"}
    B -->|"none or another CNPJ"| C["Gabriel's account<br/>always PENDING_AUTHORISATION"]
    B -->|"097BRLY8000188"| D["Company account<br/>PENDING_AUTHORISATION"]
    B -->|"RD091DAT000176"| E["Company account<br/>PENDING_AUTHORISATION"]
    D -->|"2 min after the consent"| F["AVAILABLE"]
    E -->|"2 min after the consent"| G["UNAVAILABLE, final"]
```

<details>
<summary>Gabriel's own account (no CNPJ)</summary>

The consent page lists Gabriel's own products. His account 94088393 never leaves `PENDING_AUTHORISATION`:

| Request | Answer |
|---|---|
| `GET /resources/v3/resources` | 200, the account `PENDING_AUTHORISATION` |
| `GET /accounts/v2/accounts` | 403 `STATUS_RESOURCE_PENDING_AUTHORISATION` |
| `GET /accounts/v2/accounts/{accountId}` | 403 `STATUS_RESOURCE_PENDING_AUTHORISATION` |

He also holds 2 loans, 2 credit cards, an exchange operation and investments. His companies are not offered on this consent.

</details>

<details>
<summary>Company whose other approver approves (097BRLY8000188)</summary>

The consent page lists only the company's account. The clock starts when the consent is created:

| Request | Less than 2 minutes | 2 minutes or more |
|---|---|---|
| `GET /resources/v3/resources` | 200, the account `PENDING_AUTHORISATION` | 200, the account `AVAILABLE` |
| `GET /accounts/v2/accounts` | 200, empty list | 200, with the account |
| `GET /accounts/v2/accounts/{accountId}` and its balances, transactions and limits | 403 `STATUS_RESOURCE_PENDING_AUTHORISATION` | 200 |

This is the flow the `accounts_api_multiple-consents` test module expects: it polls the Resources API until the account becomes `AVAILABLE`.

</details>

<details>
<summary>Company whose other approver refuses (RD091DAT000176)</summary>

The consent page lists only the company's account. The clock starts when the consent is created:

| Request | Less than 2 minutes | 2 minutes or more |
|---|---|---|
| `GET /resources/v3/resources` | 200, the account `PENDING_AUTHORISATION` | 200, the account `UNAVAILABLE` |
| `GET /accounts/v2/accounts` | 200, empty list | 200, empty list |
| `GET /accounts/v2/accounts/{accountId}` and its balances, transactions and limits | 403 `STATUS_RESOURCE_PENDING_AUTHORISATION` | 403 `STATUS_RESOURCE_UNAVAILABLE` |

`UNAVAILABLE` is final: the account does not come back.

</details>

<details>
<summary>Business customer data of the companies</summary>

With either CNPJ, the business Customer APIs return only that company's data, at any time:

- identification: the company, with two partners (Gabriel and Marina Alves);
- qualification: economic activity 6201501;
- financial relations: the company's account.

</details>

Payments with Gabriel (Pix, recurring and enrollments) wait for the other approver too. See [Multiple approval](Payments-APIs#d-multiple-approval-gabriel-nunes) on the payments page.

---

### Bruno Souza (company with a single approver)

Bruno is in the [All products](#all-products) group, and he is also the only approver of his own company, Souza Comercio Ltda (CNPJ RW2WA76G000120, account 94088403). The company's account is never made available for data sharing, so use it to test how your client handles a company account that comes back `UNAVAILABLE`.

Create the consent with `loggedUser` 21858449030 and `businessEntity` RW2WA76G000120. The consent page lists only the company's account. There is no wait: the outcome depends only on what Bruno does on the consent page.

| On the consent page | Consent | Then |
|---|---|---|
| Bruno approves | `AUTHORISED` | the company's account is `UNAVAILABLE`, and it does not come back |
| Bruno refuses | `REJECTED`, reason `CUSTOMER_MANUALLY_REJECTED` | the redirect back to your client carries `error=access_denied` |

```mermaid
flowchart LR
    A["Data consent with<br/>loggedUser 21858449030<br/>businessEntity RW2WA76G000120"] --> B{"Bruno on the<br/>consent page"}
    B -->|"approves"| C["Consent AUTHORISED"]
    C --> D["Company account<br/>UNAVAILABLE, final"]
    B -->|"refuses"| E["Consent REJECTED<br/>CUSTOMER_MANUALLY_REJECTED"]
```

With any other CNPJ, or none, Bruno behaves like the rest of the [All products](#all-products) group.

<details>
<summary>After Bruno approves (RW2WA76G000120)</summary>

| Request | Answer |
|---|---|
| `GET /resources/v3/resources` | 200, the account `UNAVAILABLE` |
| `GET /accounts/v2/accounts` | 200, empty list |
| `GET /accounts/v2/accounts/{accountId}` and its balances, transactions and limits | 403 `STATUS_RESOURCE_UNAVAILABLE` |
| Business Customer APIs | 200, only the company's data |

The business customer data has:

- identification: the company, with Bruno as its only partner;
- qualification: economic activity 4789099;
- financial relations: the company's account.

</details>

Payments are not affected. Pix and recurring consents with `businessEntity` RW2WA76G000120 respond to the [trigger amounts](Payments-APIs#how-to-force-an-outcome) like any other user's, and debit the company's account 94088403.

---

## API paths and versions

The paths on this page start with `/open-banking`, under `https://matls-api.mockbank.openbankingbrasil.org.br`. The Mock Bank serves the Phase 2 and Phase 4B data APIs, including consent extension. The versions each test plan expects are on the [Phase 2 and 4B Customer Data](Phase-2-and-4B-Customer-Data/Phase-2) pages.

---

## Data reset

All the data above is restored to its original state whenever the Mock Bank is deployed. Anything you change, such as a consent you revoked or a payment you made, is gone after that.

---

## Reference configurations

Conformance Suite configurations for Phase 2 against the Mock Bank, with Ralph Bragg. Replace the placeholders with your own client keys and certificates.

<details>
<summary>Phase 2</summary>

```json
{
    "alias": "obbsb",
    "description": "Phase 2 - v2",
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

<details>
<summary>Phase 2, with the login and consent automated</summary>

The `browser` block logs in as Ralph and confirms the consent for you.

```json
{
    "alias": "obbsb",
    "description": "Phase 2 - MockBank",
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

---

## Questions and problems

If the Mock Bank answers something this page does not describe, open an issue on the [certification project](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) with the consent id and the time of the request.
