---
title: Phase 2
---

[← Phase 2 and 4B - Customer Data](Phase-2-and-4B-Customer-Data)

# Overview

The consent and the data a customer authorises a receiving institution to read.
Eleven plans in two layers.

Consents and Resources are the machinery: the consent that grants access, and the
resource list that says what the grant reached. Everything else depends on them,
so a failure there explains failures further down.

On top sit the data APIs: accounts, credit cards, loans, financings, invoice
financings, unarranged accounts overdraft, and the personal and business
registration data.

# Before you start

- Set up at least one personal or business account holding the product under test, and provide the user's CPF, or the CPF and CNPJ pair, in the test configuration.
- Accounts and Credit Cards test pagination. The user needs enough transactions for a second page to exist, which in practice means more than 25.
- Resources needs unavailable resources set by hand for the test user. They cannot be produced by the test.
- The operational limits modules may need two accounts under the same CPF or CPF/CNPJ pair, where the institution supports that, with 20 transactions on the current-transactions endpoint so pagination can be exercised.
- Operational limits decide what to test from what the Consents API returns. If the server answers 201 with the permissions, the resources are tested. If it does not, the modules are skipped with a warning, which reads as the institution not controlling those resources.
- Two fields on the configuration form are self-declarations and both are REQUIRED. Left blank, or set to anything other than true or false, the run stops with an error naming the field. They are Accounts - Offers Reserved Balances and Customer Personal - Receives Salary Portability.
- Accounts - Offers Reserved Balances decides which five modules run, and it decides in both directions. Set to true, the four that read a reserved balance run and the one that expects a 404 is skipped. Set to false, only the 404 module runs and the other four are skipped. Declaring true also commits you to having the reserved-balances endpoint registered in the Directory, because the first module checks for it and fails when the registration contradicts the declaration.
- Customer Personal - Receives Salary Portability runs one module when true and skips it when false. There is no second module for the false case.
- Consents v3.4.0 has a third self-declaration on its form, Consents - Offers Optimised Journey, also required. It runs one module when false, which expects every consent sent with isLinked to be refused with 422 COMBINACAO_PERMISSOES_INCORRETA, and skips it when true. The CIBA Customer Data plan reads the same field.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Accounts API - v2.5.1 - Conformance Suite | accounts_test-plan_v2-5-1 | 16 | 17/07/2026 |
| Accounts API - v2.5.1 - Alphanumeric CNPJ - Conformance Suite | accounts-alphanumeric-cnpj_test-plan_v2-5-1 | 1 | 23/12/2026 |
| Consents API - v3.3.1 - Conformance Suite | consents_test-plan_v3-3-1 | 19 | 14/11/2025 |
| Consents API - v3.4.0 - Conformance Suite | consents_test-plan_v3-4-0 | 20 | 18/09/2026 |
| Consents API - v3.4.0 - Alphanumeric CNPJ - Conformance Suite | consents-alphanumeric-cnpj_test-plan_v3-4-0 | 1 | 23/12/2026 |
| Credit Cards API - v2.4.0 - Conformance Suite | credit-cards_test-plan_v2-4 | 11 | 27/03/2026 |
| Customer Business API - v2.3.0 - Conformance Suite | customer-business_test-plan_v2-3 | 6 | 16/03/2026 |
| Customer Business API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite | customer-business-alphanumeric-cnpj_test-plan_v2-3 | 1 | 23/12/2026 |
| Customer Personal API - v2.3.0 - Conformance Suite | customer-personal_test-plan_v2-3 | 7 | 16/03/2026 |
| Customer Personal API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite | customer-personal-alphanumeric-cnpj_test-plan_v2-3 | 1 | 23/12/2026 |
| Financings API - v2.4.0 - Conformance Suite | financings_test-plan_v2-4 | 6 | 09/01/2026 |
| Invoice Financings API - v2.4.0 - Conformance Suite | invoice-financings_test-plan_v2-4 | 6 | 09/01/2026 |
| Loans API - v2.7.0 - Conformance Suite | loans_test-plan_v2-7 | 7 | 26/08/2026 |
| Loans API - v2.7.0 - Alphanumeric CNPJ - Conformance Suite | loans-alphanumeric-cnpj_test-plan_v2-7 | 1 | 23/12/2026 |
| Resources API - v3.1.0 - Conformance Suite | resources_test-plan_v3-1 | 6 | 09/01/2026 |
| Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite | unarranged-accounts-overdraft_test-plan_v2-5 | 6 | 09/01/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Accounts API - v2.5.1 - Conformance Suite - 21 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.offersReservedBalances<br>resource.brazilCpfReservedBalancesFalse<br>resource.first_account_id<br>resource.second_account_id<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Accounts API - v2.5.1 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Consents API - v3.3.1 - Conformance Suite - 24 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Second client | client2.client_id<br>client2.jwks |
| Second client TLS certificates | mtls2.cert<br>mtls2.key<br>mtls2.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Consents API - v3.4.0 - Conformance Suite - 26 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Second client | client2.client_id<br>client2.jwks |
| Second client TLS certificates | mtls2.cert<br>mtls2.key<br>mtls2.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | consent.loggedUserName<br>resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.offersOptimisedJourney<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Consents API - v3.4.0 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Credit Cards API - v2.4.0 - Conformance Suite - 19 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.first_credit_card_account_id<br>resource.second_credit_card_account_id<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Customer Business API - v2.3.0 - Conformance Suite - 17 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Customer Business API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Customer Personal API - v2.3.0 - Conformance Suite - 18 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.employerDataCpf<br>resource.receivesSalaryPortability<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Customer Personal API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Financings API - v2.4.0 - Conformance Suite - 17 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Invoice Financings API - v2.4.0 - Conformance Suite - 17 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Loans API - v2.7.0 - Conformance Suite - 18 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Conditional Resources | conditionalResources.brazilCpfCreditPortability |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Loans API - v2.7.0 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Resources API - v3.1.0 - Conformance Suite - 18 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite - 19 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.first_unarranged_account_overdraft_account_id<br>resource.second_unarranged_account_overdraft_account_id<br>resource.brazilCpfOperational<br>resource.brazilCnpjOperationalBusiness<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>Accounts API - v2.5.1 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0 | Plan made available in the suite |
| 31/01/2024 | 2.2.0 | Version made available |
| 21/05/2024 | 2.4.0 | Version made available |
| 28/06/2024 | 2.4.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 22/07/2024 | 2.4.0-rc.1 | Version made available |
| 13/09/2024 | 2.4.1 | Version made available |
| 04/06/2025 | 2.4.2 | Version made available |
| 27/03/2026 | 2.5.0-beta.2 | Version made available |
| 15/05/2026 | 2.5.0 | Version made available |
| 17/07/2026 | 2.5.1 | Version made available |

</details>

<details>
<summary>Consents API - v3.3.1 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 3.0.0 | Plan made available in the suite |
| 02/02/2024 | 3.0.0-rc.1 | Name corrected: the plan had been labelled with a later version |
| 26/03/2024 | 3.0.0 | Version made available |
| 16/08/2024 | 3.0.1 | Version made available |
| 04/11/2024 | 3.1.0 | Version made available |
| 04/12/2024 | 3.2.0 | Version made available |
| 14/11/2025 | 3.3.0 | Version made available |
| 12/01/2026 | 3.3.1 | Version made available |

</details>

<details>
<summary>Consents API - v3.4.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 3.0.0 | Plan made available in the suite |
| 02/02/2024 | 3.0.0-rc.1 | Name corrected: the plan had been labelled with a later version |
| 26/03/2024 | 3.0.0 | Version made available |
| 16/08/2024 | 3.0.1 | Version made available |
| 04/11/2024 | 3.1.0 | Version made available |
| 04/12/2024 | 3.2.0 | Version made available |
| 14/11/2025 | 3.3.0 | Version made available |
| 12/01/2026 | 3.3.1 | Version made available |
| 18/09/2026 | 3.4.0 | Version made available |

</details>

<details>
<summary>Credit Cards API - v2.4.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0-rc.1 | Plan made available in the suite |
| 31/01/2024 | 2.2.0 | Version made available |
| 27/05/2024 | 2.3.0 | Version made available |
| 09/09/2024 | 2.3.1 | Version made available |
| 27/03/2026 | 2.4.0-beta.2 | Version made available |
| 15/05/2026 | 2.4.0 | Version made available |

</details>

<details>
<summary>Customer Business API - v2.3.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | - | Plan made available in the suite |
| 22/05/2024 | 2.1.0 | Version made available |
| 06/06/2024 | 2.1.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 28/06/2024 | 2.1.0-beta.3 | Version made available |
| 22/07/2024 | 2.1.0-rc.2 | Version made available |
| 13/09/2024 | 2.2.0 | Version made available |
| 02/06/2025 | 2.2.1 | Version made available |
| 16/03/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Customer Personal API - v2.3.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | - | Plan made available in the suite |
| 22/05/2024 | 2.1.0 | Version made available |
| 06/06/2024 | 2.1.0-beta.2 | Name corrected: the plan had been labelled with a later version |
| 28/06/2024 | 2.1.0-beta.3 | Version made available |
| 22/07/2024 | 2.1.0-rc.2 | Version made available |
| 13/09/2024 | 2.2.0 | Version made available |
| 02/06/2025 | 2.2.1 | Version made available |
| 16/03/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Financings API - v2.4.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0-rc.1 | Plan made available in the suite |
| 31/01/2024 | 2.1.0 | Version made available |
| 05/08/2024 | 2.2.0 | Version made available |
| 03/12/2024 | 2.3.0 | Version made available |
| 09/01/2026 | 2.4.0 | Version made available |

</details>

<details>
<summary>Invoice Financings API - v2.4.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0-rc.1 | Plan made available in the suite |
| 31/01/2024 | 2.1.0 | Version made available |
| 06/08/2024 | 2.2.0 | Version made available |
| 13/12/2024 | 2.3.0 | Version made available |
| 09/01/2026 | 2.4.0 | Version made available |

</details>

<details>
<summary>Loans API - v2.7.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0-rc.1 | Plan made available in the suite |
| 31/01/2024 | 2.1.0 | Version made available |
| 27/05/2024 | 2.2.0 | Version made available |
| 13/09/2024 | 2.3.0 | Version made available |
| 07/02/2025 | 2.4.0 | Version made available |
| 23/05/2025 | 2.5.0 | Version made available |
| 17/04/2026 | 2.6.0 | Version made available |
| 26/08/2026 | 2.7.0 | Version made available |

</details>

<details>
<summary>Resources API - v3.1.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 3.0.0-beta.3 | Plan made available in the suite |
| 08/02/2024 | 3.0.0-rc.1 | Version made available |
| 26/03/2024 | 3.0.0 | Version made available |
| 09/01/2026 | 3.1.0 | Version made available |

</details>

<details>
<summary>Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 29/01/2024 | 2.1.0-rc.1 | Plan made available in the suite |
| 31/01/2024 | 2.1.0 | Version made available |
| 05/08/2024 | 2.2.0 | Version made available |
| 03/12/2024 | 2.3.0 | Version made available |
| 14/02/2025 | 2.4.0 | Version made available |
| 09/01/2026 | 2.5.0 | Version made available |

</details>

# Test modules

<details>
<summary>Accounts API - v2.5.1 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| accounts_api_core_test-module_v2-5-1 | Checks every accounts API resource returns a spec compliant payload under a consent holding only the accounts permissions, with the x-v header set to 2.5.1. |
| accounts_api_current-transactions_test-module_v2-5-1 | Exercises the current accounts transactions resource: today's entries, the seven day booking date window, newest first ordering, and a 422 outside the valid period. |
| accounts_api_wrong-permissions_test-module_v2-5-1 | Confirms the accounts resources answer 200 under the accounts permission group and 403 under a consent carrying only customer data permissions. |
| accounts_api_permissions-restriction_test-module_v2-5-1 | Checks that an incomplete accounts permission set reaches only what it covers, 200 on accounts and transactions, 403 on balances and overdraft limits. |
| accounts_api_ux_test-module_v2-5-1 | Covers the login, MFA and consent screens the institution presents while an accounts consent is being authorised. |
| accounts_api_page-size_test-module_v2-5-1 | Checks the paging rules on the accounts list when it is requested with page-size set to 1000. |
| accounts_api_big-page-size_test-module_v2-5-1 | Confirms a request for accounts with a page-size above 1000, here 1001, is rejected with a 422. |
| accounts_api_max-page-size_test-module_v2-5-1 | Checks the accounts list honours the institution's own maximum page-size and that the next link in the metadata returns at least one further record. |
| accounts_api_bookingdate_test-module_v2-5-1 | Checks the accounts transactions endpoint honours fromBookingDate and toBookingDate, over the last six months, over an older window, and for one exact date. |
| accounts_api_operational-limits_test-module_v2-5-1 | Confirms the accounts, balances, limits and transactions endpoints stay open under the accounts operational limits, including the transactions next link. |
| accounts_api_reserved_balances_test-module_v2-5-1 | Checks the reserved balances endpoint answers a non-empty list with meta.totalRecords above zero for an account flagged hasReservedBalance TRUE. |
| accounts_api_reserved_balances_false_test-module_v2-5-1 | Checks an account with hasReservedBalance FALSE returns an empty reserved balances list, and that the endpoint exists when the configuration says it does. |
| accounts_api_reserved_balances_permissions_v2-5-1 | Confirms balances and reserved balances both answer 403 when the consent does not carry ACCOUNTS_BALANCES_READ. |
| accounts_api_reserved_balances_operations_limits_v2-5-1 | Checks the reserved balances endpoint answers 200 across 420 consecutive calls, so the operational limits do not block it. |
| accounts_api_reserved_balances_not_found_v2-5-1 | Confirms an institution that does not offer reserved balances has not registered the endpoint and answers 404 on every account. |

</details>

<details>
<summary>Accounts API - v2.5.1 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| accounts_api_alphanumeric_cnpj_test-module_v2-5-1 | Checks both the transactions and transactions-current endpoints return a counterparty partieCnpjCpf holding an alphanumeric CNPJ. |

</details>

<details>
<summary>Consents API - v3.3.1 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v3 | Validates the mTLS certificate before an access token is requested with the directory client_id, generates an SSA from the directory, then checks the mandatory fields. |
| consents_api_core_test-module_v3-3-1 | Checks a consent created with every existing permission is spec compliant and reads back as AUTHORISED once the customer has authorised it. |
| consents_api_client-limits_test-module_v3-3-1 | Confirms a second client can neither read nor delete another client's consent, both answering 403, while the owning client's delete moves it to a rejected state. |
| consents_api_delete_test-module_v3-3-1 | Checks that once a consent is deleted the access token already issued answers 401 and the refresh token no longer yields a new one. |
| consents_api_revoked-aspsp_test-module_v3-3-1 | Checks a consent revoked by the customer inside the institution reaches REJECTED, with rejectedBy USER and reason CUSTOMER_MANUALLY_REVOKED. |
| consents_api_extension-invalid-status-rejected_test-module_v3-3-1 | Confirms an extension is refused once the consent has already reached REJECTED, with 401, 403 or 422 ESTADO_CONSENTIMENTO_INVALIDO. |
| consents_api_invalid-logged-user-extension_test-module_v3-3-1 | Confirms an extension carrying a logged user or businessEntity that is not registered at the account holder is refused with 401 or 403. |
| consents_api_extension-invalid-status_test-module_v3-3-1 | Confirms an extension is refused with 401 or 403 while the consent is still AWAITING_AUTHORISATION. |
| consents_api_multiple-consents-extension-cond_test-module_v3-3-1 | Confirms a consent that depends on more than one signatory cannot be extended, the request failing with 422 DEPENDE_MULTIPLA_ALCADA. |
| consents_api_extension-security_test-module_v3-3-1 | Checks an extension sent without the x-fapi-customer-ip-address header returns 400, and one presented with a client credentials token 401 or 403. |
| consents_api_extension-past-expiration_test-module_v3-3-1 | Confirms an extension asking for an expirationDateTime in the past is refused with 422 DATA_EXPIRACAO_INVALIDA. |
| consents_api_extension-core_test-module_v3-3-1 | Checks a consent can be extended, that the new expirationDateTime is reflected on both the consent and the extensions list, and that x-v reads 3.3.1. |
| consents_api_multiples-extensions_test-module_v3-3-1 | Checks a consent can be extended several times and that all three extensions come back on the list with the dates requested. |
| consents_api_negative-extensions_test-module_v3-3-1 | Checks the extension business rules, a date not later than the current one failing with 422 DATA_EXPIRACAO_INVALIDA, and the list ordered by request date, newest first. |
| consents_api_negative_test-module_v3-3-1 | Confirms incomplete or invalid permission combinations are refused with 422 COMBINACAO_PERMISSOES_INCORRETA, and a malformed or past expiry date with a 400 or 422. |
| consents_api_permission-groups_test-module_v3-3-1 | Checks each valid permission group is accepted with a 201, or refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES where the institution does not offer it. |
| consents_api_operational-limits_test-module_v3-3-1 | Checks the consents endpoint answers 200 across 600 consecutive reads of the same authorised consent, so no operational limit applies to it. |
| consents_api_expired-consent_test-module_v3-3-1 | Checks a consent reaches REJECTED with rejectedBy ASPSP and reason CONSENT_MAX_DATE_REACHED once its expiry passes, and that deleting it then returns 422. |
| consents_api_bad-consents_test-module_v3-3-1 | Confirms personal and business permissions sent together are refused with 422 PERMISSAO_PF_PJ_EM_CONJUNTO, and a missing or invalid x-fapi-interaction-id with a 400. |

</details>

<details>
<summary>Consents API - v3.4.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v3 | Validates the mTLS certificate before an access token is requested with the directory client_id, generates an SSA from the directory, then checks the mandatory fields. |
| consents_api_core_test-module_v3-4-0 | Checks a Consents v3 request carrying every permission and the optional loggedUser.name is created, authorised and returned specification compliant. |
| consents_api_client-limits_test-module_v3-4-0 | Checks a second client is refused with 403 when it reads or deletes a consent belonging to the first. |
| consents_api_delete_test-module_v3-4-0 | Checks that after a consent is deleted it reads REJECTED with rejectedBy USER, and that no further token can be issued or used. |
| consents_api_revoked-aspsp_test-module_v3-4-0 | Checks a consent the customer revokes on the holder's own platform reaches REJECTED with rejectedBy USER and reason CUSTOMER_MANUALLY_REVOKED. |
| consents_api_extension-invalid-status-rejected_test-module_v3-4-0 | Checks an extension is refused once the consent has already reached REJECTED through CONSENT_MAX_DATE_REACHED. |
| consents_api_invalid-logged-user-extension_test-module_v3-4-0 | Checks an extension carrying a logged user the account holder does not know is refused with 401 or 403. |
| consents_api_extension-invalid-status_test-module_v3-4-0 | Checks an extension is refused while the consent is still AWAITING_AUTHORISATION. |
| consents_api_multiple-consents-extension-cond_test-module_v3-4-0 | Checks a joint account consent cannot be extended. Skipped when no multiple-consents CPF or CNPJ is configured. |
| consents_api_extension-security_test-module_v3-4-0 | Checks an extension is refused when the required headers are missing. |
| consents_api_extension-past-expiration_test-module_v3-4-0 | Checks an extension carrying an expirationDateTime in the past is refused. |
| consents_api_extension-core_test-module_v3-4-0 | Checks an authorised consent can be extended, and that the response carries x-v 3.4.0 and a refresh token that is not a JWT. |
| consents_api_multiples-extensions_test-module_v3-4-0 | Checks a consent can be extended more than once. |
| consents_api_negative-extensions_test-module_v3-4-0 | Checks consent creation and extension against the business rules, refusing the combinations the specification does not allow. |
| consents_api_negative_test-module_v3-4-0 | Checks the permission combinations the specification refuses, each answering 422 COMBINACAO_PERMISSOES_INCORRETA with the matching error message. |
| consents_api_permission-groups_test-module_v3-4-0 | Checks every consent permission group is either accepted with only the complete permission groupings from the request or refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES when unsupported. |
| consents_api_operational-limits_test-module_v3-4-0 | Checks the Consents API is not rate limited, however many calls are made against it under the operational limits CPF and CNPJ. |
| consents_api_expired-consent_test-module_v3-4-0 | Checks a consent given a three minute expiry is marked REJECTED with reason CONSENT_MAX_DATE_REACHED once it passes. |
| consents_api_bad-consents_test-module_v3-4-0 | Checks incompatible consent requests answer 400 or 422, including personal and business permissions together and a missing or invalid x-fapi-interaction-id. |
| consents_api_optimised-journey-not-offered_test-module_v3-4-0 | Checks an institution that does not offer the Optimised Journey refuses a consent sent with isLinked with 422 COMBINACAO_PERMISSOES_INCORRETA, whatever the permissions. |

</details>

<details>
<summary>Consents API - v3.4.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_alphanumeric_cnpj_test-module_v3-4-0 | Checks a consent created for a legal entity whose businessEntity CNPJ is alphanumeric can be authorised and then extended. Stops at the start if the configured CNPJ is not alphanumeric. |

</details>

<details>
<summary>Credit Cards API - v2.4.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| credit-cards_api_transactions-current_test-module_v2-4 | Exercises the current credit card transactions resource: today's entries, the seven day transaction date window, newest first ordering, and a 422 beyond that period. |
| credit-cards_api_core_test-module_v2-4 | Checks every credit card resource, accounts, limits, transactions, bills and bill transactions, returns a spec compliant payload with x-v set to 2.4.0. |
| credit-cards_api_wrong-permissions_test-module_v2-4 | Confirms the credit card resources answer 200 under the credit cards permission group and 403 under a consent carrying only customer data permissions. |
| credit-cards_api_page-size_test-module_v2-4 | Checks credit card accounts can be requested with page-size set to 1000 and that the response follows the paging rules. |
| credit-cards_api_big-page-size_test-module_v2-4 | Confirms a request for credit card accounts with a page-size above 1000 is rejected with a 422. |
| credit-cards_api_max-page-size_test-module_v2-4 | Checks the credit card transactions list honours the institution's own maximum page-size and that the next link returns at least one further record. |
| credit-cards_api_resources_test-module_v2-4 | Compares the ids returned by the credit cards API with those the resources API reports as AVAILABLE, and expects them to match. |
| credit-cards_api_operational-limits_test-module_v2-4 | Confirms the credit card accounts, bills, limits and transactions endpoints stay open under the operational limits, and that the pagination key still works. |
| credit-cards_api_instalment_test-module_v2-4 | Checks billForecastDate is present on correlated A_PRAZO instalment transactions and falls on the next consecutive months. |
| credit-cards_api_validate_billForecastDate_test-module_v2-4 | Checks billForecastDate on an A_PRAZO instalment purchase follows the expected pattern and differs from one instalment to the next. |

</details>

<details>
<summary>Customer Business API - v2.3.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| customer_api_preflight_test-module_v2 | Runs the pre-flight checks: the mTLS certificate, an access token issued with the directory client_id, an SSA from the directory, and the mandatory fields. |
| customer-business_api_businessentity-personal-permissions_test-module_v2-3 | Confirms a consent request that carries businessEntity together with personal customer data permissions is refused by the server. |
| customer-business_api_core_test-module_v2-3 | Checks the business customer data resources return a spec compliant payload under the customer business permissions, with x-v set to 2.3.0. |
| customer-business_api_wrong-permissions_test-module_v2-3 | Confirms the business qualifications and financial relations resources answer 403 under a consent holding every permission except the customer ones. |
| customer-business_api_operational-limits_test-module_v2-3 | Checks the business identifications, qualifications and financial relations endpoints stay open across repeated calls under the operational limits. |
| customer-business_api_x-fapi_test-module_v2-3 | Checks the business identifications endpoint refuses a missing or invalid x-fapi-interaction-id with a 400, and honours the 202 polling path when it is valid. |

</details>

<details>
<summary>Customer Business API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| customer-business_api_alphanumeric_cnpj_test-module_v2-3 | Checks business customer data returns alphanumeric CNPJs in cnpjNumber, in parties.documentNumber for involved parties, and in procurators.cnpjCpfNumber. |

</details>

<details>
<summary>Customer Personal API - v2.3.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| customer_api_preflight_test-module_v2 | Runs the pre-flight checks: the mTLS certificate, an access token issued with the directory client_id, an SSA from the directory, and the mandatory fields. |
| customer-personal_api_core_test-module_v2-3 | Checks the personal customer data resources return a spec compliant payload under the customer personal permissions, with x-v set to 2.3.0. |
| customer-personal_api_wrong-permissions_test-module_v2-3 | Confirms the personal qualifications and financial relations resources answer 403 under a consent holding every permission except the customer ones. |
| customer-personal_api_operational-limits_test-module_v2-3 | Checks the personal identifications, qualifications and financial relations endpoints stay open across repeated calls under the operational limits. |
| customer-personal_api_portability_test-module_v2-3 | Checks the personal financial relations resource carries portabilitiesReceived, for an institution that offers salary portability. |
| customer-personal_api_conditional-employer-data_test-module_v2-3 | Checks the personal financial relations resource carries paychecksBankLink, for an institution that receives employer data through a salary account. |
| customer-personal_api_x-fapi_test-module_v2-3 | Checks the personal identifications endpoint refuses a missing or invalid x-fapi-interaction-id with a 400, and honours the 202 polling path when it is valid. |

</details>

<details>
<summary>Customer Personal API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| customer-personal_api_alphanumeric_cnpj_test-module_v2-3 | Checks personal customer data returns alphanumeric CNPJs in employers.cnpjCpf, employerCnpjCpf and paycheckBankCnpj. |

</details>

<details>
<summary>Financings API - v2.4.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| financings_api_core_test-module_v2-4 | Checks every financings resource, contracts, warranties, payments and scheduled instalments, returns a spec compliant payload with x-v set to 2.4.0. |
| financings_api_wrong-permissions_test-module_v2-4 | Confirms the financings resources answer 200 under the credit operations permission group and 403 under a customer data consent. |
| financings_api_resources_test-module_v2-4 | Compares the ids returned by the financings API with those the resources API reports as AVAILABLE, and expects them to match. |
| financings_api_operational-limits_test-module_v2-4 | Confirms the financings contract, warranties, scheduled instalments and payments endpoints stay open under the operational limits, across two active contracts. |
| financings_api_x-fapi_test-module_v2-4 | Checks every financings endpoint refuses a missing or malformed x-fapi-interaction-id with a 400 and echoes a valid one back. |

</details>

<details>
<summary>Invoice Financings API - v2.4.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| invoice-financings_api_core_test-module_v2-4 | Checks every discounted credit rights resource, contracts, warranties, payments and scheduled instalments, returns a spec compliant payload with x-v set to 2.4.0. |
| invoice-financings_api_wrong-permissions_test-module_v2-4 | Confirms the discounted credit rights resources answer 200 under the credit operations permission group and 403 under a customer data consent. |
| invoice-financings_api_resources_test-module_v2-4 | Compares the ids returned by the discounted credit rights API with those the resources API reports as AVAILABLE, and expects them to match. |
| invoice-financings_api_operational-limits_test-module_v2-4 | Confirms the invoice financings contract, warranties, scheduled instalments and payments endpoints stay open under the operational limits, across two active contracts. |
| invoice-financings_api_x-fapi_test-module_v2-4 | Checks every discounted credit rights endpoint refuses a missing or malformed x-fapi-interaction-id with a 400 and echoes a valid one back. |

</details>

<details>
<summary>Loans API - v2.7.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| loans_api_core_test-module_v2-7 | Checks every loans resource, contracts, warranties, payments and scheduled instalments, returns a spec compliant payload with x-v set to 2.7.0. |
| loans_api_wrong-permissions_test-module_v2-7 | Confirms the loans 2.7.0 resources answer 200 under the credit operations permission group and 403 under a customer data consent. |
| loans_api_resources_test-module_v2-7 | Compares the ids returned by the loans 2.7.0 API with those the resources API reports as AVAILABLE, and expects them to match. |
| loans_api_operational-limits_test-module_v2-7 | Confirms the loans 2.7.0 contract, warranties, scheduled instalments and payments endpoints stay open under the operational limits, across two active contracts. |
| loans_api_x-fapi_test-module_v2-7 | Checks every loans 2.7.0 endpoint refuses a missing or malformed x-fapi-interaction-id with a 400 and echoes a valid one back. |
| loans_api_credit-portability_test-module_v2-7 | Checks a CREDITO_PESSOAL_SEM_CONSIGNACAO loan carries every field credit portability needs, and that interestRates holds at least one entry. |

</details>

<details>
<summary>Loans API - v2.7.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| loans_api_alphanumeric_cnpj_test-module_v2-7 | Checks a loan contract returns the consignor's cnpjConsignor as an alphanumeric CNPJ, for CREDITO_PESSOAL_COM_CONSIGNACAO contracts. |

</details>

<details>
<summary>Resources API - v3.1.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v3 | Validates the mTLS certificate before an access token is requested with the directory client_id, generates an SSA from the directory, then checks the mandatory fields. |
| resources_api_core_test-module_v3-1 | Checks the resources API returns a spec compliant payload with x-v 3.1.0 under a consent holding every permission, including the 202 polling path. |
| resources_api_200-customer-data_test-module_v3-1 | Checks the resources API returns 200 with an empty data object when the consent carries only customer data permissions. |
| resources_api_x-fapi_test-module_v3-1 | Checks the resources endpoint refuses a missing or invalid x-fapi-interaction-id with a 400, and honours the 202 polling path when it is valid. |
| resources_api_unavailable_test-module_v3-1 | Checks a resource reported as TEMPORARILY_UNAVAILABLE or UNAVAILABLE is left out of the list endpoints and answers 403 with the matching error code. |
| resources_api_operational-limits_test-module_v3-1 | Checks the resources endpoint answers 200 across 450 calls for each of three separate consents, so no operational limit applies to it. |

</details>

<details>
<summary>Unarranged Accounts Overdraft API - v2.5.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| consents_api_preflight_test-module_v2 | Validates the mTLS certificate, takes an access token with the directory client_id, generates an SSA from the Open Finance Brasil directory and checks the mandatory fields. |
| unarranged-accounts-overdraft_api_core_test-module_V2-5 | Checks every unarranged overdraft resource, contracts, warranties, payments and scheduled instalments, returns a spec compliant payload with x-v set to 2.5.0. |
| unarranged-accounts-overdraft_api_operational-limits_test-module_V2-5 | Confirms the unarranged overdraft contract, warranties, scheduled instalments and payments endpoints stay open under the operational limits, across two active contracts. |
| unarranged-accounts-overdraft_api_resources_test-module_V2-5 | Compares the ids returned by the unarranged overdraft API with those the resources API reports as AVAILABLE, and expects them to match. |
| unarranged-accounts-overdraft_api_wrong-permissions_test-module_V2-5 | Confirms the unarranged overdraft resources answer 200 under the credit operations permission group and 403 under a customer data consent. |
| unarranged-accounts-overdraft_api_x-fapi_test-module_v2-5 | Checks every unarranged overdraft endpoint refuses a missing or malformed x-fapi-interaction-id with a 400 and echoes a valid one back. |

</details>

# Spreadsheet

[CS-Phase-2.xlsx](uploads/296992c64ccd537fc35acc40255b8db9/CS-Phase-2.xlsx)

# Change history

<details>
<summary>2026 - 30 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 23/12/2026 | Customer Data now has one alphanumeric CNPJ plan per API, ten in all: Accounts, Consents, Customer Business, Customer Personal, Loans, Bank and Credit Fixed Incomes, Exchange, Funds and Variable Incomes. They replace customer-data_alphanumeric-cnpj_test-plan. Run the plan of the API you certify. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 23/12/2026 | The alphanumeric CNPJ consents module moved from v3.3.1 to v3.4.0. It now stops at the start when the CNPJ in the configuration is missing, has only digits or does not follow the alphanumeric pattern, so fill it in before the run. | No | - |
| 25/11/2026 | Consents API v3.3.1 and v3.4.0, consents_api_permission-groups_test-module_v3-3-1 and _v3-4-0: outside Credit Operations, Investments and Exchanges, a 201 may now return only the complete groupings of the request the institution supports, with unsupported products removed whole. Before, every requested permission had to come back. | No | [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926) |
| 19/11/2026 | Consents API v3.4.0: module added, consents_api_optimised-journey-not-offered_test-module_v3-4-0. It runs when the new required field Consents - Offers Optimised Journey is set to false, and expects every consent sent with isLinked to be refused with 422 COMBINACAO_PERMISSOES_INCORRETA, both with permissions outside the Optimised Journey set and with the accounts group the journey uses. It is skipped when the field is true. | No | - |
| 11/11/2026 | The consents permission-groups modules now require three groups to be accepted: Credit Operations, Investments and Exchanges must answer 201. The other groups may still be refused with 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES, as before. The Exchanges group was also logged under the Credit Operations name and now carries its own. | No | - |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 06/11/2026 | The resources unavailable module validates the Loans warranties response against the 2.7.0 schema, where it used 2.5.0. It moved with the Loans version; what the module checks is otherwise unchanged. | No | - |
| 04/11/2026 | Two modules that no plan offered were removed from the suite: preflight-check-operational-test-v2 and consents_api_client-limits_test-module_v3. No plan on this page changed and nothing a participant runs is different. | No | - |
| 30/10/2026 | Loans moved to version 2.7.0. The v2.6.0 test plan left the suite and the customer data happy path runs the 2.7.0 consents module in place of the 2.6.0 one. The response fixtures moved with it, so a 2.6.0 payload is no longer validated anywhere. | No | - |
| 23/10/2026 | Consents v3.4.0 validates against the stable specification, and the extension module reads the consent with the version header the endpoint expects. | No | - |
| 07/10/2026 | The consent extension blocks that used 2300-01-01 are named Definite Expiration, which is what they check. The date itself did not change. | No | - |
| 21/09/2026 | The operational limits modules for Consents v3.3.1 and v3.4.0 had a published step that read "Expect every single call to return a 600 times". It now reads that every one of the 600 calls must return 200, and that the response body is validated only on the first. The test always behaved that way. | No | - |
| 18/09/2026 | Consents released at v3.4.0, with nineteen modules, the preflight check included: the consent lifecycle, the extension journey and the ways it is refused, expiry, access from a different client, deletion, operational limits, permission groups and revocation by the holder. | No | - |
| 18/09/2026 | The consent read inside the revoked by holder and operational limits modules now carries an x-fapi-interaction-id, which the specification requires of every call to the consent endpoint. | No | - |
| 10/09/2026 | The negative extensions module fails with a clear message when the extension response omits expirationDateTime, instead of stopping with an internal error. The response must return the expirationDateTime the request set. | No | [#2869](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2869) |
| 10/09/2026 | The consent modules were moved to the package of the version they actually target. Nothing a participant runs changed name or behaviour. | No | - |
| 04/09/2026 | A module was added to Accounts v2.5.1 covering a balances response that reports no reserved amount. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 04/09/2026 | The Accounts v2.5.1 plan now asks for a second set of user credentials in its configuration. | No | [#2823](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2823) |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 26/08/2026 | Loans released at v2.7.0. The v2.6.0 plan is still published, so both are selectable in the suite. | No | - |
| 27/07/2026 | The Accounts v2.5.0 plan left the suite. v2.5.1 replaces it and is the only Accounts plan selectable from here. | No | - |
| 17/07/2026 | Accounts released at v2.5.1. | No | - |
| 17/07/2026 | A test module can now be switched on by a boolean field in the configuration form. | No | - |
| 26/06/2026 | Seventeen plans built on superseded swagger versions left the suite in one clean-up: Accounts 2.4.2, Credit Cards 2.3.1, Customer Personal and Business 2.2.1, Financings and Invoice Financings 2.2.0 and 2.3.0, Loans 2.3.0 to 2.5.0, Unarranged Accounts Overdraft 2.2.0 to 2.4.0, and Resources 3.0.0. Each has a later version on this page. A certification already issued is unaffected, a new run has to use the current plan. | No | - |
| 15/05/2026 | The Accounts v2.5.0 and Credit Cards v2.4.0 plans reached stable. | No | - |
| 17/04/2026 | Loans released at v2.6.0. | No | - |
| 27/03/2026 | Credit Cards v2.4.0-beta.2 and Accounts v2.5.0-beta.2 were released. | No | - |
| 16/03/2026 | Customer Personal and Customer Business released at v2.3.0. | No | - |
| 09/01/2026 | Resources v3.1.0 released, together with financings, invoice financings and unarranged accounts overdraft at v2.4 and v2.5. | No | - |

</details>

<details>
<summary>2025 - 3 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 14/11/2025 | Consents v3.3.0 released as a beta. The plan has since moved to v3.3.1. | No | - |
| 14/02/2025 | Unarranged Accounts Overdraft released at v2.4. | No | - |
| 07/02/2025 | Loans released at v2.4. | No | - |

</details>

<details>
<summary>2024 - 7 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 13/12/2024 | Invoice Financings released at v2.3. | No | - |
| 03/12/2024 | Unarranged Accounts Overdraft and Financings released at v2.3. | No | - |
| 04/11/2024 | Consents released at v3.1. | No | - |
| 13/09/2024 | The v1 plans for Customer Personal and Customer Business left the suite. Both are covered at v2.1 here. | No | - |
| 19/07/2024 | The v1 plans for Accounts, Loans, Financings and Invoice Financings left the suite. Each has a v2 equivalent on this page, so nothing stopped being testable, but a run on the v1 plan can no longer be repeated. | No | - |
| 22/05/2024 | Customer Personal and Customer Business released at v2.1. | No | - |
| 21/05/2024 | Accounts released at v2.4. | No | - |

</details>

<details>
<summary>2023 - 5 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 16/12/2023 | Resources released at v3, and the consents plan gained a preflight module that checks the consent is usable before the rest of the plan runs. | No | - |
| 15/12/2023 | Consent extensions released at v3. | No | - |
| 23/10/2023 | The JWT consent extensions plan was released at v2, alongside the existing one. A participant that signs its extension request runs this one. | No | - |
| 06/10/2023 | The consent extensions plan was released at v2. | No | - |
| 30/08/2023 | Test plans for Accounts, Credit Cards, Loans, Financings, Invoice Financings and Unarranged Accounts Overdraft released at version 2.1. | No | - |

</details>

<details>
<summary>2022 - 3 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 29/09/2022 | Certification opened for the Phase 2 v2 APIs, with requests accepted on the Open Finance Service Desk. | No | - |
| 02/08/2022 | Tests released in a Beta version, based on version 2.0.1 of the APIs. | No | - |
| 22/07/2022 | Tests released in an Alpha version, based on version 2.0.0 of the APIs. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*16 plans, 115 modules. Generated on 28/12/2026.*

<!-- assuretools:published bebb0b7665b14 -->
