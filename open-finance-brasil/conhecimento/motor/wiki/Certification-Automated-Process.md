---
title: Certification automated process
---

# Conformance Test Plans - Open Finance Brasil

The Open Finance Brasil test plans the automated certification accepts, and the exact Service Desk option to pick for each one.

> [!important] Before you open the ticket
> 1. Open your product below and select the **Service Desk option** exactly as written, with the public link to the plan beside it.
> 2. Where a product says to send options in the same ticket, send them all. An incomplete request is rejected.
> 3. Every module must pass. Only the ones under **May be skipped** can be left unrun or end SKIPPED, and a FAILED module blocks the certification even when it is on that list.

Which APIs your organization has to certify depends on its role and on what it offers. See also:

* [Guia de Certificação de Conformidade](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/155910145/Guia+de+Certifica+o+de+Conformidade)
* [Diretrizes Gerais de Certificação de Conformidade](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/280297514/Diretrizes+Gerais+de+Certifica+o+de+Conformidade)
* [Service Desk Submission Guide](https://gitlab.com/raidiam-conformance/open-finance/certification/-/wikis/Certification-Guide)

## Test plans

<details>
<summary><b>Search all 69 options</b> by name, product or plan</summary>

```json:table
{
 "fields": [
  {"key": "option", "label": "Service Desk option", "sortable": true},
  {"key": "open", "label": "Product", "sortable": true},
  {"key": "plan", "label": "Plan"}
 ],
 "items": [
  {"option":"Customer Data - Accounts - v2.5.1 - Alphanumeric CNPJ","open":"Accounts v2.5.1","plan":"accounts-alphanumeric-cnpj_test-plan_v2-5-1"},
  {"option":"Customer Data - Accounts - v2.5.1 - Com reserved-balances","open":"Accounts v2.5.1","plan":"accounts_test-plan_v2-5-1"},
  {"option":"Customer Data - Accounts - v2.5.1 - Não reserved-balances","open":"Accounts v2.5.1","plan":"accounts_test-plan_v2-5-1"},
  {"option":"Automatic Payments - Alphanumeric CNPJ - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-payments_alphanumeric-cnpj_test-plan"},
  {"option":"Automatic Payments - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-pix-payments_test-plan_v2-2-1"},
  {"option":"Automatic Pix Payments Retry - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-pix-payments-retry_test-plan_v2-2-1"},
  {"option":"Automatic Pix Payments Timezone - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-pix-payments-timezone_test-plan_v2-2-1"},
  {"option":"Automatic Pix Payments Webhook - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-pix-payments-webhook_test-plan_v2-2-1"},
  {"option":"Automatic Sweeping Payments - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-payments_test-plan_v2-2-1"},
  {"option":"Automatic Sweeping Payments Timezone - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-payments-timezone_test-plan_v2-2-1"},
  {"option":"Automatic Sweeping Payments Webhook - v2.2.1","open":"Automatic Payments v2.2.1","plan":"automatic-payments-webhook_test-plan_v2-2-1"},
  {"option":"Customer Data - Bank Fixed Incomes - v1.1.0","open":"Bank Fixed Incomes v1.1.0","plan":"bank-fixed-incomes_test-plan_v1_1"},
  {"option":"Customer Data - Bank Fixed Incomes - v1.1.0 - Alphanumeric CNPJ","open":"Bank Fixed Incomes v1.1.0","plan":"bank-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1"},
  {"option":"Customer Data - Bank Fixed Incomes - v1.1.0 - Timezone","open":"Bank Fixed Incomes v1.1.0","plan":"bank-fixed-incomes-timezone_test-plan_v1_1"},
  {"option":"Customer Data - Business Customer Data - v2.3.0","open":"Business v2.3.0","plan":"customer-business_test-plan_v2-3"},
  {"option":"Customer Data - Business Customer Data - v2.3.0 - Alphanumeric CNPJ","open":"Business v2.3.0","plan":"customer-business-alphanumeric-cnpj_test-plan_v2-3"},
  {"option":"Customer Data - CIBA - v2.1.0 - PF","open":"CIBA v2.1.0","plan":"ciba_customer-data_PF-PJ_test-plan_v2-1"},
  {"option":"Customer Data - CIBA - v2.1.0 - PF e PJ","open":"CIBA v2.1.0","plan":"ciba_customer-data_PF-PJ_test-plan_v2-1"},
  {"option":"Customer Data - CIBA - v2.1.0 - PJ","open":"CIBA v2.1.0","plan":"ciba_customer-data_PF-PJ_test-plan_v2-1"},
  {"option":"Customer Data - Consents - v3.3.1","open":"Consents v3.3.1","plan":"consents_test-plan_v3-3-1"},
  {"option":"Customer Data - Consents - v3.4.0 - Alphanumeric CNPJ","open":"Consents v3.4.0","plan":"consents-alphanumeric-cnpj_test-plan_v3-4-0"},
  {"option":"Customer Data - Consents - v3.4.0 - Com JO","open":"Consents v3.4.0","plan":"consents_test-plan_v3-4-0"},
  {"option":"Customer Data - Consents - v3.4.0 - Sem JO","open":"Consents v3.4.0","plan":"consents_test-plan_v3-4-0"},
  {"option":"Customer Data - Credit Card - v2.4.0","open":"Credit Card v2.4.0","plan":"credit-cards_test-plan_v2-4"},
  {"option":"Customer Data - Credit Fixed Incomes - v1.1.0","open":"Credit Fixed Incomes v1.1.0","plan":"credit-fixed-incomes_test-plan_v1_1"},
  {"option":"Customer Data - Credit Fixed Incomes - v1.1.0 - Alphanumeric CNPJ","open":"Credit Fixed Incomes v1.1.0","plan":"credit-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1"},
  {"option":"Customer Data - Credit Fixed Incomes - v1.1.0 - Timezone","open":"Credit Fixed Incomes v1.1.0","plan":"credit-fixed-incomes-timezone_test-plan_v1_1"},
  {"option":"Credit Portability - CPC - Alphanumeric CNPJ - v1.1.0","open":"Credit Portability v1.1.0","plan":"credit-portability_alphanumeric-cnpj_test-plan"},
  {"option":"Credit Portability - CPC - v1.1.0","open":"Credit Portability v1.1.0","plan":"credit-portability_test-plan_v1-1"},
  {"option":"JSR - Enrollments - Alphanumeric CNPJ - v2.3.0","open":"Enrollments v2.3.0","plan":"enrollments_alphanumeric-cnpj_test-plan"},
  {"option":"JSR - Enrollments - Automatic Payments - v2.3.0","open":"Enrollments v2.3.0","plan":"no-redirect-automatic-payments_api_test-plan_v2-3"},
  {"option":"JSR - Enrollments - Payments - v2.3.0","open":"Enrollments v2.3.0","plan":"no-redirect-payments_api_test-plan_v2-3"},
  {"option":"JSR - Enrollments - v2.3.0","open":"Enrollments v2.3.0","plan":"enrollment_test-plan_v2-3"},
  {"option":"JSR - Enrollments - Webhook - v2.3.0","open":"Enrollments v2.3.0","plan":"no-redirect-payments-webhook_test-plan_v2-3"},
  {"option":"Customer Data - Exchanges - v1.1.0","open":"Exchanges v1.1.0","plan":"exchanges_test-plan_v1-1"},
  {"option":"Customer Data - Exchanges - v1.1.0 - Alphanumeric CNPJ","open":"Exchanges v1.1.0","plan":"exchanges-alphanumeric-cnpj_test-plan_v1-1"},
  {"option":"Customer Data - Financings - v2.4.0","open":"Financings v2.4.0","plan":"financings_test-plan_v2-4"},
  {"option":"Customer Data - Funds - v1.1.0","open":"Funds v1.1.0","plan":"funds_test-plan_v1n1"},
  {"option":"Customer Data - Funds - v1.1.0 - Alphanumeric CNPJ","open":"Funds v1.1.0","plan":"funds-alphanumeric-cnpj_test-plan_v1-1"},
  {"option":"Customer Data - Funds - v1.1.0 - Timezone","open":"Funds v1.1.0","plan":"funds-timezone_test_plan_v1n1"},
  {"option":"Customer Data - Invoice Financings - v2.4.0","open":"Invoice Financings v2.4.0","plan":"invoice-financings_test-plan_v2-4"},
  {"option":"Customer Data - Loans - v2.7.0","open":"Loans v2.7.0","plan":"loans_test-plan_v2-7"},
  {"option":"Customer Data - Loans - v2.7.0 - Alphanumeric CNPJ","open":"Loans v2.7.0","plan":"loans-alphanumeric-cnpj_test-plan_v2-7"},
  {"option":"Payments v5.0.0 - Alphanumeric CNPJ - Com JSR","open":"Payments v5.0.0","plan":"payments_alphanumeric-cnpj_test-plan"},
  {"option":"Payments v5.0.0 - Alphanumeric CNPJ - Não JSR","open":"Payments v5.0.0","plan":"payments_alphanumeric-cnpj_test-plan"},
  {"option":"Payments v5.0.0 - APDN - Com JSR","open":"Payments v5.0.0","plan":"payments-apdn_test-plan_v5"},
  {"option":"Payments v5.0.0 - APES - Com JSR","open":"Payments v5.0.0","plan":"payments-apes_test-plan_v5"},
  {"option":"Payments v5.0.0 - Change QRDN - Com JSR","open":"Payments v5.0.0","plan":"payments-change-qrdn_test-plan_v5"},
  {"option":"Payments v5.0.0 - Change QRDN - Não JSR","open":"Payments v5.0.0","plan":"payments-change-qrdn_test-plan_v5"},
  {"option":"Payments v5.0.0 - Com JSR","open":"Payments v5.0.0","plan":"payments_test-plan_v5"},
  {"option":"Payments v5.0.0 - Não JSR","open":"Payments v5.0.0","plan":"payments_test-plan_v5"},
  {"option":"Payments v5.0.0 - QRDN - Com JSR","open":"Payments v5.0.0","plan":"payments-qrdn_test-plan_v5"},
  {"option":"Payments v5.0.0 - QRDN - Não JSR","open":"Payments v5.0.0","plan":"payments-qrdn_test-plan_v5"},
  {"option":"Payments v5.0.0 - Timezone - Com JSR","open":"Payments v5.0.0","plan":"payments-timezone_test-plan_v5"},
  {"option":"Payments v5.0.0 - Timezone - Não JSR","open":"Payments v5.0.0","plan":"payments-timezone_test-plan_v5"},
  {"option":"Payments v5.0.0 - Webhook - Com JSR","open":"Payments v5.0.0","plan":"dcr-dcm-pagto_test-plan-v5"},
  {"option":"Payments v5.0.0 - Webhook - Não JSR","open":"Payments v5.0.0","plan":"dcr-dcm-pagto_test-plan-v5"},
  {"option":"Payments v5.0.0 - Withdraw QRES - Com JSR","open":"Payments v5.0.0","plan":"payments-withdraw_test-plan_v5"},
  {"option":"Payments v5.0.0 - Withdraw QRES - Não JSR","open":"Payments v5.0.0","plan":"payments-withdraw_test-plan_v5"},
  {"option":"Customer Data - Personal - v2.3.0 - Alphanumeric CNPJ","open":"Personal v2.3.0","plan":"customer-personal-alphanumeric-cnpj_test-plan_v2-3"},
  {"option":"Customer Data - Personal - v2.3.0 - Com Port. de Salário","open":"Personal v2.3.0","plan":"customer-personal_test-plan_v2-3"},
  {"option":"Customer Data - Personal - v2.3.0 - Não Port. de Salário","open":"Personal v2.3.0","plan":"customer-personal_test-plan_v2-3"},
  {"option":"Customer Data - Resources - v3.1.0","open":"Resources v3.1.0","plan":"resources_test-plan_v3-1"},
  {"option":"Customer Data - Treasure Titles - v1.1.0","open":"Treasure Titles v1.1.0","plan":"treasure-titles_test-plan_v1n1"},
  {"option":"Customer Data - Treasure Titles - v1.1.0 - Timezone","open":"Treasure Titles v1.1.0","plan":"treasure-titles-timezone_test_plan_v1n1"},
  {"option":"Customer Data - Unarranged Accounts Overdraft - v2.5.0","open":"Unarranged Overdraft v2.5.0","plan":"unarranged-accounts-overdraft_test-plan_v2-5"},
  {"option":"Customer Data - Variable Incomes - v1.3.0","open":"Variable Incomes v1.3.0","plan":"variable-incomes_test-plan_V1-3-0"},
  {"option":"Customer Data - Variable Incomes - v1.3.0 - Alphanumeric CNPJ","open":"Variable Incomes v1.3.0","plan":"variable-incomes-alphanumeric-cnpj_test-plan_v1-3"},
  {"option":"Customer Data - Variable Incomes - v1.3.0 - Timezone","open":"Variable Incomes v1.3.0","plan":"variable-incomes-timezone_test_plan_V1-3-0"}
 ],
 "filter": true,
 "caption": "Type part of a name to filter the list."
}
```

</details>

### Consent and access

<details>
<summary><b>CIBA v2.1.0</b> <kbd>3 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send these in the same ticket
> - One of the 3 options below
> - One option from Consents v3.4.0
>
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - CIBA - v2.1.0 - PF** | CIBA - v2.1.0 - Customer Data<br>`ciba_customer-data_PF-PJ_test-plan_v2-1` | <details><summary>5 modules</summary><ul><li>`ciba_consent-approval_ping_happy-path_PJ_test-module_v2-1`</li><li>`ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1`</li><li>`ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1`</li><li>`ciba_ping-to-poll-fallback_PJ_test-module_v2-1`</li><li>`ciba_redirect-start_ciba-fallback_PJ_test-module_v2-1`</li></ul></details> |
| **Customer Data - CIBA - v2.1.0 - PF e PJ** | CIBA - v2.1.0 - Customer Data<br>`ciba_customer-data_PF-PJ_test-plan_v2-1` | None |
| **Customer Data - CIBA - v2.1.0 - PJ** | CIBA - v2.1.0 - Customer Data<br>`ciba_customer-data_PF-PJ_test-plan_v2-1` | <details><summary>4 modules</summary><ul><li>`ciba_consent-approval_ping_happy-path_PF_test-module_v2-1`</li><li>`ciba_consent-optimised-journey_ping_rejected_PF_test-module_v2-1`</li><li>`ciba_ping-to-poll-fallback_PF_test-module_v2-1`</li><li>`ciba_redirect-start_ciba-fallback_PF_test-module_v2-1`</li></ul></details> |

</details>

<details>
<summary><b>Consents v3.3.1</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Consents - v3.3.1** | Consents API - v3.3.1<br>`consents_test-plan_v3-3-1` | <details><summary>1 module</summary><ul><li>`consents_api_multiple-consents-extension-cond_test-module_v3-3-1`</li></ul></details> |

</details>

<details>
<summary><b>Consents v3.4.0</b> <kbd>3 options</kbd> <kbd>Com JO or Sem JO</kbd> <kbd>send together</kbd></summary>

> [!note] Pick one option
> Use only the one that matches your AS (brand): **Com JO** or **Sem JO**.

> [!important] Send these in the same ticket
> - One of Customer Data - Consents - v3.4.0 - Com JO or Customer Data - Consents - v3.4.0 - Sem JO
> - One option from CIBA v2.1.0
>
> An incomplete request is rejected.
>
> **Customer Data - Consents - v3.4.0 - Alphanumeric CNPJ** is optional. If you send it, send it in this same ticket: on its own it is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Consents - v3.4.0 - Alphanumeric CNPJ** | Consents API - v3.4.0 - Alphanumeric CNPJ<br>`consents-alphanumeric-cnpj_test-plan_v3-4-0` | None |
| **Customer Data - Consents - v3.4.0 - Com JO** | Consents API - v3.4.0<br>`consents_test-plan_v3-4-0` | <details><summary>2 modules</summary><ul><li>`consents_api_multiple-consents-extension-cond_test-module_v3-4-0`</li><li>`consents_api_optimised-journey-not-offered_test-module_v3-4-0`</li></ul></details> |
| **Customer Data - Consents - v3.4.0 - Sem JO** | Consents API - v3.4.0<br>`consents_test-plan_v3-4-0` | <details><summary>1 module</summary><ul><li>`consents_api_multiple-consents-extension-cond_test-module_v3-4-0`</li></ul></details> |

</details>

<details>
<summary><b>Resources v3.1.0</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Resources - v3.1.0** | Resources API - v3.1.0<br>`resources_test-plan_v3-1` | None |

</details>

### Customer data

<details>
<summary><b>Accounts v2.5.1</b> <kbd>3 options</kbd> <kbd>Com reserved-balances or Não reserved-balances</kbd> <kbd>send together</kbd></summary>

> [!note] Pick one option
> Use only the one that matches your AS (brand): **Com reserved-balances** or **Não reserved-balances**.

> [!important] Send these in the same ticket
> - Customer Data - Accounts - v2.5.1 - Alphanumeric CNPJ
> - One of Customer Data - Accounts - v2.5.1 - Com reserved-balances or Customer Data - Accounts - v2.5.1 - Não reserved-balances
>
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Accounts - v2.5.1 - Alphanumeric CNPJ** | Accounts API - v2.5.1 - Alphanumeric CNPJ<br>`accounts-alphanumeric-cnpj_test-plan_v2-5-1` | None |
| **Customer Data - Accounts - v2.5.1 - Com reserved-balances** | Accounts API - v2.5.1<br>`accounts_test-plan_v2-5-1` | <details><summary>1 module</summary><ul><li>`accounts_api_reserved_balances_not_found_v2-5-1`</li></ul></details> |
| **Customer Data - Accounts - v2.5.1 - Não reserved-balances** | Accounts API - v2.5.1<br>`accounts_test-plan_v2-5-1` | <details><summary>4 modules</summary><ul><li>`accounts_api_reserved_balances_test-module_v2-5-1`</li><li>`accounts_api_reserved_balances_false_test-module_v2-5-1`</li><li>`accounts_api_reserved_balances_permissions_v2-5-1`</li><li>`accounts_api_reserved_balances_operations_limits_v2-5-1`</li></ul></details> |

</details>

<details>
<summary><b>Business v2.3.0</b> <kbd>2 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send both options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Business Customer Data - v2.3.0** | Customer Business API - v2.3.0<br>`customer-business_test-plan_v2-3` | None |
| **Customer Data - Business Customer Data - v2.3.0 - Alphanumeric CNPJ** | Customer Business API - v2.3.0 - Alphanumeric CNPJ<br>`customer-business-alphanumeric-cnpj_test-plan_v2-3` | None |

</details>

<details>
<summary><b>Credit Card v2.4.0</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Credit Card - v2.4.0** | Credit Cards API - v2.4.0<br>`credit-cards_test-plan_v2-4` | None |

</details>

<details>
<summary><b>Financings v2.4.0</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Financings - v2.4.0** | Financings API - v2.4.0<br>`financings_test-plan_v2-4` | None |

</details>

<details>
<summary><b>Invoice Financings v2.4.0</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Invoice Financings - v2.4.0** | Invoice Financings API - v2.4.0<br>`invoice-financings_test-plan_v2-4` | None |

</details>

<details>
<summary><b>Loans v2.7.0</b> <kbd>2 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send both options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Loans - v2.7.0** | Loans API - v2.7.0<br>`loans_test-plan_v2-7` | <details><summary>1 module</summary><ul><li>`loans_api_credit-portability_test-module_v2-7`</li></ul></details> |
| **Customer Data - Loans - v2.7.0 - Alphanumeric CNPJ** | Loans API - v2.7.0 - Alphanumeric CNPJ<br>`loans-alphanumeric-cnpj_test-plan_v2-7` | None |

</details>

<details>
<summary><b>Personal v2.3.0</b> <kbd>3 options</kbd> <kbd>Com Port. de Salário or Não Port. de Salário</kbd> <kbd>send together</kbd></summary>

> [!note] Pick one option
> Use only the one that matches your AS (brand): **Com Port. de Salário** or **Não Port. de Salário**.

> [!important] Send these in the same ticket
> - Customer Data - Personal - v2.3.0 - Alphanumeric CNPJ
> - One of Customer Data - Personal - v2.3.0 - Com Port. de Salário or Customer Data - Personal - v2.3.0 - Não Port. de Salário
>
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Personal - v2.3.0 - Alphanumeric CNPJ** | Customer Personal API - v2.3.0 - Alphanumeric CNPJ<br>`customer-personal-alphanumeric-cnpj_test-plan_v2-3` | None |
| **Customer Data - Personal - v2.3.0 - Com Port. de Salário** | Customer Personal API - v2.3.0<br>`customer-personal_test-plan_v2-3` | <details><summary>1 module</summary><ul><li>`customer-personal_api_conditional-employer-data_test-module_v2-3`</li></ul></details> |
| **Customer Data - Personal - v2.3.0 - Não Port. de Salário** | Customer Personal API - v2.3.0<br>`customer-personal_test-plan_v2-3` | <details><summary>2 modules</summary><ul><li>`customer-personal_api_conditional-employer-data_test-module_v2-3`</li><li>`customer-personal_api_portability_test-module_v2-3`</li></ul></details> |

</details>

<details>
<summary><b>Unarranged Overdraft v2.5.0</b></summary>

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Unarranged Accounts Overdraft - v2.5.0** | Unarranged Accounts Overdraft API - v2.5.0<br>`unarranged-accounts-overdraft_test-plan_v2-5` | None |

</details>

### Investments and foreign exchange

<details>
<summary><b>Bank Fixed Incomes v1.1.0</b> <kbd>3 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 3 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Bank Fixed Incomes - v1.1.0** | Bank Fixed Incomes API - v1.1.0<br>`bank-fixed-incomes_test-plan_v1_1` | <details><summary>1 module</summary><ul><li>`bank-fixed-incomes_api_pagination-list-cond_test-module_v1-1`</li></ul></details> |
| **Customer Data - Bank Fixed Incomes - v1.1.0 - Alphanumeric CNPJ** | Bank Fixed Incomes API - v1.1.0 - Alphanumeric CNPJ<br>`bank-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1` | None |
| **Customer Data - Bank Fixed Incomes - v1.1.0 - Timezone** | Bank Fixed Incomes API - v1.1.0 - Timezone<br>`bank-fixed-incomes-timezone_test-plan_v1_1` | None |

</details>

<details>
<summary><b>Credit Fixed Incomes v1.1.0</b> <kbd>3 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 3 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Credit Fixed Incomes - v1.1.0** | Credit Fixed Incomes API - v1.1.0<br>`credit-fixed-incomes_test-plan_v1_1` | <details><summary>1 module</summary><ul><li>`credit-fixed-incomes_api_pagination-list-cond_test-module_v1_1`</li></ul></details> |
| **Customer Data - Credit Fixed Incomes - v1.1.0 - Alphanumeric CNPJ** | Credit Fixed Incomes API - v1.1.0 - Alphanumeric CNPJ<br>`credit-fixed-incomes-alphanumeric-cnpj_test-plan_v1-1` | None |
| **Customer Data - Credit Fixed Incomes - v1.1.0 - Timezone** | Credit Fixed Incomes API - v1.1.0 - Timezone<br>`credit-fixed-incomes-timezone_test-plan_v1_1` | None |

</details>

<details>
<summary><b>Exchanges v1.1.0</b> <kbd>2 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send both options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Exchanges - v1.1.0** | Exchange API - v1.1.0<br>`exchanges_test-plan_v1-1` | <details><summary>2 modules</summary><ul><li>`exchange_api_pagination-list-test-module_v1-1`</li><li>`exchanges_api_pagination_events-test-module_v1-1`</li></ul></details> |
| **Customer Data - Exchanges - v1.1.0 - Alphanumeric CNPJ** | Exchange API - v1.1.0 - Alphanumeric CNPJ<br>`exchanges-alphanumeric-cnpj_test-plan_v1-1` | None |

</details>

<details>
<summary><b>Funds v1.1.0</b> <kbd>3 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 3 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Funds - v1.1.0** | Funds API - v1.1.0<br>`funds_test-plan_v1n1` | <details><summary>1 module</summary><ul><li>`funds_api_pagination-list-cond_test-module_v1n1`</li></ul></details> |
| **Customer Data - Funds - v1.1.0 - Alphanumeric CNPJ** | Funds API - v1.1.0 - Alphanumeric CNPJ<br>`funds-alphanumeric-cnpj_test-plan_v1-1` | None |
| **Customer Data - Funds - v1.1.0 - Timezone** | Funds API - v1.1.0 - Timezone<br>`funds-timezone_test_plan_v1n1` | None |

</details>

<details>
<summary><b>Treasure Titles v1.1.0</b> <kbd>2 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send both options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Treasure Titles - v1.1.0** | Treasure Titles API - v1.1.0<br>`treasure-titles_test-plan_v1n1` | <details><summary>1 module</summary><ul><li>`treasure-titles_api_pagination-list-cond_test-module_v1n1`</li></ul></details> |
| **Customer Data - Treasure Titles - v1.1.0 - Timezone** | Treasure Titles API - v1.1.0 - Timezone<br>`treasure-titles-timezone_test_plan_v1n1` | None |

</details>

<details>
<summary><b>Variable Incomes v1.3.0</b> <kbd>3 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 3 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Customer Data - Variable Incomes - v1.3.0** | Variable Incomes API - v1.3.0<br>`variable-incomes_test-plan_V1-3-0` | <details><summary>1 module</summary><ul><li>`variable-incomes_api_pagination-list-cond_test-module_v1-3-0`</li></ul></details> |
| **Customer Data - Variable Incomes - v1.3.0 - Alphanumeric CNPJ** | Variable Incomes API - v1.3.0 - Alphanumeric CNPJ<br>`variable-incomes-alphanumeric-cnpj_test-plan_v1-3` | None |
| **Customer Data - Variable Incomes - v1.3.0 - Timezone** | Variable Incomes API - v1.3.0 - Timezone<br>`variable-incomes-timezone_test_plan_V1-3-0` | None |

</details>

### Payments

<details>
<summary><b>Automatic Payments v2.2.1</b> <kbd>8 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 8 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Automatic Payments - Alphanumeric CNPJ - v2.2.1** | Automatic Payments API - v2.2.1 - Alphanumeric CNPJ<br>`automatic-payments_alphanumeric-cnpj_test-plan` | <details><summary>1 module</summary><ul><li>`automatic-payments_api_multiple-consents-core_alphanumeric_cnpj_test-module_v2-2-1`</li></ul></details> |
| **Automatic Payments - v2.2.1** | Automatic Payments API - v2.2.1 - Automatic Pix<br>`automatic-pix-payments_test-plan_v2-2-1` | None |
| **Automatic Pix Payments Retry - v2.2.1** | Automatic Payments API - v2.2.1 - Automatic Pix Retry<br>`automatic-pix-payments-retry_test-plan_v2-2-1` | None |
| **Automatic Pix Payments Timezone - v2.2.1** | Automatic Payments API - v2.2.1 - Automatic Pix Timezone<br>`automatic-pix-payments-timezone_test-plan_v2-2-1` | None |
| **Automatic Pix Payments Webhook - v2.2.1** | Automatic Payments API - v2.2.1 - Automatic Pix Webhook<br>`automatic-pix-payments-webhook_test-plan_v2-2-1` | None |
| **Automatic Sweeping Payments - v2.2.1** | Automatic Payments API - v2.2.1 - Sweeping<br>`automatic-payments_test-plan_v2-2-1` | <details><summary>3 modules</summary><ul><li>`automatic-payments_api_multiple-consents-core_test-module_v2-2-1`</li><li>`automatic-payments_api_sweeping-accounts-invalid-cnpj_test-module_v2-2-1`</li><li>`automatic-payments_api_sweeping-accounts-root-cnpj_test-module_v2-2-1`</li></ul></details> |
| **Automatic Sweeping Payments Timezone - v2.2.1** | Automatic Payments API - v2.2.1 - Sweeping Timezone<br>`automatic-payments-timezone_test-plan_v2-2-1` | None |
| **Automatic Sweeping Payments Webhook - v2.2.1** | Automatic Payments API - v2.2.1 - Sweeping Webhook<br>`automatic-payments-webhook_test-plan_v2-2-1` | <details><summary>1 module</summary><ul><li>`automatic-payments_api_webhook-multiple-consents_test-module_v2-2-1`</li></ul></details> |

</details>

<details>
<summary><b>Enrollments v2.3.0</b> <kbd>5 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send all 5 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **JSR - Enrollments - Alphanumeric CNPJ - v2.3.0** | Enrollments API - v2.3.0 - Alphanumeric CNPJ<br>`enrollments_alphanumeric-cnpj_test-plan` | None |
| **JSR - Enrollments - Automatic Payments - v2.3.0** | Enrollments API - v2.3.0 - Automatic Payments<br>`no-redirect-automatic-payments_api_test-plan_v2-3` | None |
| **JSR - Enrollments - Payments - v2.3.0** | Enrollments API - v2.3.0 - Payments<br>`no-redirect-payments_api_test-plan_v2-3` | <details><summary>1 module</summary><ul><li>`enrollments_api_multiple-consents-core_test-module_v2-3`</li></ul></details> |
| **JSR - Enrollments - v2.3.0** | Enrollments API - v2.3.0<br>`enrollment_test-plan_v2-3` | None |
| **JSR - Enrollments - Webhook - v2.3.0** | Enrollments API - v2.3.0 - Payments Webhook<br>`no-redirect-payments-webhook_test-plan_v2-3` | None |

</details>

<details>
<summary><b>Payments v5.0.0</b> <kbd>16 options</kbd> <kbd>Com JSR or Não JSR</kbd> <kbd>send together</kbd></summary>

> [!note] Pick one group
> Use only the one that matches your AS (brand): **Com JSR** or **Não JSR**.

<details>
<summary><b>Com JSR</b> <kbd>9 options</kbd></summary>

> [!important] Send all 9 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Payments v5.0.0 - Com JSR** | Payments API - v5.0.0<br>`payments_test-plan_v5` | <details><summary>4 modules</summary><ul><li>`payments_api_multiple-consents-conditional_test-module_v5`</li><li>`payments_api_multiple-consents-no-funds-conditional_test-module_v5`</li><li>`payments_api_temporization-conditional_test-module_v5`</li><li>`payments_api_canc-temporization-conditional_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - Alphanumeric CNPJ - Com JSR** | Payments API - v5.0.0 - Alphanumeric CNPJ<br>`payments_alphanumeric-cnpj_test-plan` | <details><summary>1 module</summary><ul><li>`payments_api_multiple-consents-conditional_alphanumeric_cnpj_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - APDN - Com JSR** | Payments API - v5.0.0 - APDN<br>`payments-apdn_test-plan_v5` | None |
| **Payments v5.0.0 - APES - Com JSR** | Payments API - v5.0.0 - APES<br>`payments-apes_test-plan_v5` | None |
| **Payments v5.0.0 - Change QRDN - Com JSR** | Payments API - v5.0.0 - Change QRDN<br>`payments-change-qrdn_test-plan_v5` | None |
| **Payments v5.0.0 - QRDN - Com JSR** | Payments API - v5.0.0 - QRDN<br>`payments-qrdn_test-plan_v5` | None |
| **Payments v5.0.0 - Timezone - Com JSR** | Payments API - v5.0.0 - Timezone<br>`payments-timezone_test-plan_v5` | <details><summary>1 module</summary><ul><li>`payments_api_multiple-consents-timezone-conditional_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - Webhook - Com JSR** | DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0<br>`dcr-dcm-pagto_test-plan-v5` | None |
| **Payments v5.0.0 - Withdraw QRES - Com JSR** | Payments API - v5.0.0 - Withdraw<br>`payments-withdraw_test-plan_v5` | <details><summary>1 module</summary><ul><li>`payments_api_pix-consents-multi-authorization-permission_test-module_v5`</li></ul></details> |

</details>

<details>
<summary><b>Não JSR</b> <kbd>7 options</kbd></summary>

> [!important] Send all 7 options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Payments v5.0.0 - Não JSR** | Payments API - v5.0.0<br>`payments_test-plan_v5` | <details><summary>4 modules</summary><ul><li>`payments_api_multiple-consents-conditional_test-module_v5`</li><li>`payments_api_multiple-consents-no-funds-conditional_test-module_v5`</li><li>`payments_api_temporization-conditional_test-module_v5`</li><li>`payments_api_canc-temporization-conditional_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - Alphanumeric CNPJ - Não JSR** | Payments API - v5.0.0 - Alphanumeric CNPJ<br>`payments_alphanumeric-cnpj_test-plan` | <details><summary>1 module</summary><ul><li>`payments_api_multiple-consents-conditional_alphanumeric_cnpj_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - Change QRDN - Não JSR** | Payments API - v5.0.0 - Change QRDN<br>`payments-change-qrdn_test-plan_v5` | None |
| **Payments v5.0.0 - QRDN - Não JSR** | Payments API - v5.0.0 - QRDN<br>`payments-qrdn_test-plan_v5` | None |
| **Payments v5.0.0 - Timezone - Não JSR** | Payments API - v5.0.0 - Timezone<br>`payments-timezone_test-plan_v5` | <details><summary>1 module</summary><ul><li>`payments_api_multiple-consents-timezone-conditional_test-module_v5`</li></ul></details> |
| **Payments v5.0.0 - Webhook - Não JSR** | DCR - PAGTO Role - Payments v5.0.0 - Webhook v1.3.0<br>`dcr-dcm-pagto_test-plan-v5` | None |
| **Payments v5.0.0 - Withdraw QRES - Não JSR** | Payments API - v5.0.0 - Withdraw<br>`payments-withdraw_test-plan_v5` | <details><summary>1 module</summary><ul><li>`payments_api_pix-consents-multi-authorization-permission_test-module_v5`</li></ul></details> |

</details>

</details>

### Credit portability

<details>
<summary><b>Credit Portability v1.1.0</b> <kbd>2 options</kbd> <kbd>send together</kbd></summary>

> [!important] Send both options in the same ticket
> An incomplete request is rejected.

| Service Desk option | Conformance Suite plan | May be skipped |
|---|---|---|
| **Credit Portability - CPC - Alphanumeric CNPJ - v1.1.0** | Credit Portability API - v1.1.0 - Alphanumeric CNPJ<br>`credit-portability_alphanumeric-cnpj_test-plan` | None |
| **Credit Portability - CPC - v1.1.0** | Credit Portability API - v1.1.0<br>`credit-portability_test-plan_v1-1` | <details><summary>1 module</summary><ul><li>`credit-portability_api_rejected-portability_test-module_v1-1`</li></ul></details> |

</details>

_Generated on 30/12/2026 from the automated certification list. 57 plans, 69 Service Desk options._

<!-- assuretools:published 12a4316acd2ac7 -->
