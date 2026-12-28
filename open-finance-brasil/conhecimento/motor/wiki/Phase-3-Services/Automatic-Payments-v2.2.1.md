---
title: Automatic Payments API v2.2.1
---

[← Phase 3 - Services](Phase-3-Services)

# Overview

Recurring payments authorised once and executed repeatedly. Two arrangements,
each with its own set of plans: sweeping, which moves money between accounts the
same customer owns, and automatic Pix, which pays a third party on a schedule.

Eight plans in total. Both arrangements carry a core plan, a webhook plan for the
notification endpoint and a timezone plan for the date handling. Automatic Pix
adds two more for the retry behaviour, one of which exists to create the data the
other needs.

# Before you start

- The Software Statement registered in the Participant Directory must carry the software_origin_uris the test plan uses.
- The test user needs a valid account in the sandbox able to receive and complete a payment.
- The retry plans need a data set prepared in advance, covering both the intraday and the extraday retry scenarios. The auxiliary retry plan exists to create it. Preparing retry scenarios, below, says which auxiliary module creates which consent and with what configuration. You may build the data another way, as long as it meets what the retry modules expect.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite | automatic-payments_alphanumeric-cnpj_test-plan | 4 | 30/06/2026 |
| Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite | automatic-payments_test-plan_v2-2-1 | 17 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite | automatic-payments-timezone_test-plan_v2-2-1 | 1 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite | automatic-payments-webhook_test-plan_v2-2-1 | 4 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite | automatic-pix-payments_test-plan_v2-2-1 | 29 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite | automatic-pix-payments-retry_test-plan_v2-2-1 | 5 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite | automatic-pix-payments-retry-auxiliary_test-plan_v2-2-1 | 2 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite | automatic-pix-payments-timezone_test-plan_v2-2-1 | 3 | 05/08/2025 |
| Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite | automatic-pix-payments-webhook_test-plan_v2-2-1 | 1 | 05/08/2025 |

<details>
<summary>

# Preparing retry scenarios

</summary>
The retry modules check what happens when a payment fails and is tried again.
They cannot create that situation themselves: each needs a recurring consent
that already carries a failed payment. Run the auxiliary module named below,
then feed the consent id it produces to the retry module beside it.

The two plans are `automatic-pix-payments-retry_test-plan_v2-2-1` and
`automatic-pix-payments-retry-auxiliary_test-plan_v2-2-1`. The auxiliary plan
is not mandatory: you may produce the same data any other way, as long as it
meets what the retry modules expect.

**The consent is the same shape in every scenario.** `interval` is `MENSAL`,
or any other interval the specification allows. `expirationDateTime` is
`yyyy-mm-ddT00:00:00Z` at M+1, or any date after D+1. `firstPayment` is not
present. What changes per scenario is `referenceStartDate`, `isRetryAccepted`,
the payment date and the amount. Both dates are `yyyy-mm-dd`.

**What a filled form looks like.** The formats are not guessed: dates are ISO
with hyphens, `expirationDateTime` carries a time and a `Z`, the amount uses a
dot and two decimals, and `isRetryAccepted` is lowercase `true` or `false`.
This is one auxiliary run, the one that prepares the intraday core scenario on
22/10/2026:

```
resource.referenceStartDate      2026-10-22
resource.expirationDateTime      2026-11-22T00:00:00Z
resource.isRetryAccepted         false
resource.interval                MENSAL
resource.recurringPaymentAmount  20201.40
resource.recurringPaymentDate    2026-10-22
```

These are the six fields the auxiliary plan asks for, on its configuration
screen:

![The auxiliary plan configuration fields](uploads/ac96f86008bf5f09f1ac88a2ea9d4153/Screenshot_2026-10-22_at_09.24.52.png){width=823 height=291}

The account fields come from the plan's own configuration and do not change
between scenarios. `creditorCpfCnpj` has to be a CNPJ: the auxiliary module
runs `EnsureCreditorIdentificationIsCnpj` and stops on a CPF.

The auxiliary logs the `consentID` and the `paymentIDs` it created. The consent
id is what you paste into the retry plan, one per scenario. The payment ids are
read during the run and are not typed anywhere.

**The amount is a Mock Bank trigger, not a business value.** All three reject the
payment, and what separates them is the date the mock then writes. `20201.40`
leaves the date alone, so the failure stays on the day, which is intraday.
`20201.70` writes today. `20201.60` writes D-1, and that is what produces an
extraday failure. Each one has to be used exactly as written.

**The trigger only fires on the first attempt.** The mock checks whether the
payment is a retry and leaves it alone when it is, which is what makes a retry
scenario possible at all.

**referenceStartDate is per scenario, not shared.** It is D+0 for the intraday
scenarios and D-1 for the extraday ones. A single shared value is wrong for
half of them.

**Intraday retries are time-boxed.** The second attempt's E2EID has to be set by
12:00 Brasilia time, so a run started after midday will not complete. Start the
intraday scenarios in the morning.

**Intraday and extraday differ in more than the date.** Intraday retries a
payment that failed the same day, and the failed payment id is read during the
run rather than configured. Extraday covers the seven days after the first
failure, and two failed payment ids are read during the run.

**No refresh token is needed.** The retry endpoint works on client credentials.

**Running the auxiliary plan.** Run it once per scenario, changing
`isRetryAccepted`, the payment date and the amount between runs. Everything
else stays as above.

**If a module fails.** Debug that module before rerunning the others.
Rerunning a module with the same configuration is safe as long as the consent
and the payment have not changed status. The field tooltips and the plan
summary carry the rest.

| Retry module | Needs | Auxiliary module | Configuration |
|---|---|---|---|
| automatic-pix-intraday-core | Intraday consent id, one payment | auxiliary-one-payment | referenceStartDate D+0, isRetryAccepted false, payment date D+0, amount 20201.40 |
| automatic-pix-intraday-timezone | Intraday consent id, two payments | auxiliary-two-payments | referenceStartDate D+0, isRetryAccepted false, payment date D+0, amount 20201.70 |
| automatic-pix-extraday-core | Extraday consent id, retry accepted | auxiliary-two-payments | referenceStartDate D-1, isRetryAccepted true, payment date D-1, amount 20201.60 |
| automatic-pix-extraday-retry-unaccepted | Extraday consent id, retry unaccepted | auxiliary-two-payments | referenceStartDate D-1, isRetryAccepted false, payment date D-1, amount 20201.60 |
| automatic-pix-retry-422-validation | Extraday consent id, 422 validation | auxiliary-one-payment | referenceStartDate D-1, isRetryAccepted true, payment date D-1, amount 20201.60 |

</details>

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite - 36 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.creditorAccountSweepingIspb<br>resource.creditorAccountSweepingIssuer<br>resource.creditorAccountSweepingNumber<br>resource.creditorAccountSweepingAccountType<br>resource.creditorAccountSweepingName<br>resource.creditorSweepingCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite - 27 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite - 25 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite - 28 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | resource.webhookWaitTime<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite - 28 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite - 19 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.intradayOnePaymentConsentId<br>resource.intradayTwoPaymentsConsentId<br>resource.extradayRetryAcceptedConsentId<br>resource.extradayRetryUnacceptedConsentId<br>resource.extraday422ValidationConsentId<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite - 34 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.referenceStartDate<br>resource.expirationDateTime<br>resource.isRetryAccepted<br>resource.interval<br>resource.recurringPaymentAmount<br>resource.recurringPaymentDate<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite - 28 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite - 30 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.webhookWaitTime<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 30/06/2026 | - | Plan made available in the suite |
| 02/12/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 26/06/2026 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 19/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 24/12/2024 | 2.0.0-beta.2 | Plan made available in the suite |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 23/12/2024 | 2.0.0-beta.2 | Plan made available in the suite |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 28/11/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 17/12/2024 | 2.0.0-beta.2 | Version made available |
| 25/02/2025 | 2.0.0-rc.1 | Version made available |
| 06/04/2025 | 2.0.0 | Version made available |
| 25/04/2025 | 2.1.0 | Version made available |
| 05/08/2025 | 2.2.0-rc.1 | Version made available |
| 25/09/2025 | 2.2.0-rc.2 | Version made available |
| 24/10/2025 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

# Test modules

<details>
<summary>Automatic Payments API - v2.2.1 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix-semanal-core_alphanumeric_cnpj_test-module_v2-2-1 | Checks a weekly automatic Pix consent with alphanumeric CNPJs pays to ACSC and cancels its scheduled payment. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-revoked_alphanumeric_cnpj_test-module_v2-2-1 | Checks revoking a weekly automatic Pix consent under an alphanumeric CNPJ leaves the scheduled payment CANC, CANCELADO_AGENDAMENTO. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_multiple-consents-core_alphanumeric_cnpj_test-module_v2-2-1 | Checks an automatic Pix payment under an alphanumeric CNPJ is refused with CONSENTIMENTO_PENDENTE_AUTORIZACAO while PARTIALLY_ACCEPTED, then reaches ACSC. Fails on a shared ISPB. |
| automatic-payments_api_sweeping-accounts-core_alphanumeric_cnpj_test-module_v2-2-1 | Checks a sweeping accounts consent with alphanumeric CNPJs funds two payments against its 600.00 limit, then moves to CONSUMED. Fails if debtor and creditor share an ISPB. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_expirationDateTime_test-module_v2-2-1 | Checks a consent stops accepting payments once its expirationDateTime is reached. |
| automatic-payments_api_invalid-scope_test-module_v2-2-1 | Checks the scope validation on POST recurring-payments, refusing a payment created outside the scope the consent was authorised under. |
| automatic-payments_api_multiple-consents-core_test-module_v2-2-1 | Checks a multiple consents account refuses payment while partially authorised, and pays it to ACSC once every holder has authorised. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_negative-consents_test-module_v2-2-1 | Checks the validations on POST recurring-consents, refusing a consent with no sweeping configuration or with startDateTime after expirationDateTime. |
| automatic-payments_api_rejected-consent_test-module_v2-2-1 | Checks a consent patched before approval reaches REJECTED. |
| automatic-payments_api_revoked-consent_test-module_v2-2-1 | Checks a consent patched after approval reaches REVOKED. |
| automatic-payments_api_startDateTime_test-module_v2-2-1 | Checks a payment sent before the consent's startDateTime is refused. |
| automatic-payments_api_sweeping-accounts-consent-edition_test-module_v2-2-1 | Checks that a sweeping accounts consent cannot be edited. |
| automatic-payments_api_sweeping-accounts-consents-core_test-module_v2-2-1 | Checks a sweeping accounts consent with every periodic limit filled is created and authorised, and does not expire while AWAITING_AUTHORISATION for five minutes. |
| automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1 | Checks a sweeping accounts payment is authorised and executed, and the consent moves to CONSUMED once its amount is reached. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_sweeping-accounts-invalid-cnpj_test-module_v2-2-1 | Checks a sweeping accounts consent naming two creditors from different companies is refused with 422 DETALHE_PAGAMENTO_INVALIDO. |
| automatic-payments_api_sweeping-accounts-invalid-creditor_test-module_v2-2-1 | Checks a sweeping accounts consent whose creditor account does not belong to the logged user is refused with 422 DETALHE_PAGAMENTO_INVALIDO. |
| automatic-payments_api_sweeping-accounts-limits_test-module_v2-2-1 | Checks a sweeping accounts payment above the periodic limits the consent declares is refused, across the several limit scenarios. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_sweeping-accounts-root-cnpj_test-module_v2-2-1 | Checks a sweeping accounts payment is executed when every creditor belongs to the same company, using the root CNPJ 98380199000125. |
| automatic-payments_api_sweeping-accounts-totalAllowedAmount_test-module_v2-2-1 | Checks a sweeping accounts payment above the consent's totalAllowedAmount is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_sweeping-accounts-wrong-creditor_test-module_v2-2-1 | Checks a sweeping accounts payment to a creditor other than the one the consent registered is refused. |
| automatic-payments_api_negative-payment_test-module_v2-2-1 | Checks the validations on POST recurring-payments for a sweeping consent, refusing the requests the specification does not allow. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Timezone - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_timezone_test-module_v2-2-1 | Checks a sweeping accounts payment run between 21:00 and 23:59 in UTC-3 reaches an accepted state, so the Brazilian date is handled. Fails if debtor and creditor share an ISPB. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Sweeping Webhook - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_webhook-acsc_test-module_v2-2-1 | Checks the webhook endpoint is called when a payment reaches ACSC and the consent reaches CONSUMED. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_webhook-multiple-consents_test-module_v2-2-1 | Checks the webhook endpoint is called when a multiple consents account reaches AUTHORISED, and the payment then reaches ACSC. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_webhook-rejected_test-module_v2-2-1 | Checks the webhook endpoint is called when a consent reaches REJECTED. |
| automatic-payments_api_webhook-revoked_test-module_v2-2-1 | Checks the webhook endpoint is called when a consent reaches REVOKED. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix-invalid-creditor_test-module_v2-2-1 | Checks an automatic Pix consent naming two PJ creditors, or a PF creditor, is refused with 422 DETALHE_PAGAMENTO_INVALIDO. |
| automatic-payments_api_automatic-pix-invalid-parameters_test-module_v2-2-1 | Checks an automatic Pix consent with fixedAmount as a string, or a firstPayment dated D-1, is refused with 422 PARAMETRO_INVALIDO or DATA_PAGAMENTO_INVALIDA. |
| automatic-payments_api_automatic-pix-negative-consent_test-module_v2-2-1 | Checks an automatic Pix consent whose amount limits contradict each other is refused with 422 DETALHE_PAGAMENTO_INVALIDO. |
| automatic-payments_api_automatic-pix-semanal-core_test-module_v2-2-1 | Checks a weekly automatic Pix payment is authorised, executed and then cancelled. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-mensal-core_test-module_v2-2-1 | Checks a monthly automatic Pix payment is authorised, executed and then cancelled. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-trimestral-core_test-module_v2-2-1 | Checks a quarterly automatic Pix payment is authorised, executed and then cancelled. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-semestral-core_test-module_v2-2-1 | Checks a biannual automatic Pix payment is authorised, executed and then cancelled. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-anual-core_test-module_v2-2-1 | Checks an annual automatic Pix payment is authorised, executed and then cancelled. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-no-limits_test-module_v2-2-1 | Checks an automatic Pix consent carrying no amount limits and no firstPayment can still be created and its payment scheduled. |
| automatic-payments_api_automatic-pix-revoked_test-module_v2-2-1 | Checks that revoking an automatic Pix consent leaves the already scheduled payment rejected. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-failed-firstPayment_test-module_v2-2-1 | Checks a recurring payment is still scheduled when the firstPayment failed. |
| automatic-payments_api_automatic-pix-wrong-creditor_test-module_v2-2-1 | Checks the firstPayment is refused when the creditorAccount does not belong to the creditor the consent names. |
| automatic-payments_api_automatic-pix-firstPayment-invalid-creditor_test-module_v2-2-1 | Checks a firstPayment sent from an account other than the one the consent registered is refused. |
| automatic-payments_api_automatic-pix-scheduled-firstPayment_test-module_v2-2-1 | Checks a firstPayment can be scheduled for a future date, and that the holder returns the debtorAccount after authorisation when the consent did not carry one. |
| automatic-payments_api_automatic-pix-invalid-dates-sooner_test-module_v2-2-1 | Checks an automatic Pix payment sent earlier than D+2 is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-invalid-firstPayment-localInstrument_test-module_v2-2-1 | Checks a firstPayment using localInstrument AUTO is refused, since only MANU is allowed while paymentReference is zero. |
| automatic-payments_api_automatic-pix-invalid-recurring-localInstrument_test-module_v2-2-1 | Checks a scheduled recurring payment using localInstrument MANU is refused, since only AUTO is allowed once paymentReference is not zero. |
| automatic-payments_api_automatic-pix-invalid-dates-later_test-module_v2-2-1 | Checks an automatic Pix payment sent later than D+10 is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-fixedAmount_test-module_v2-2-1 | Checks a payment whose amount differs from the consent's fixedAmount is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-minimumVariableAmount_test-module_v2-2-1 | Checks a payment below the consent's minimumVariableAmount is accepted. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-maximumVariableAmount_test-module_v2-2-1 | Checks a payment above the consent's maximumVariableAmount is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-referenceStartDate_test-module_v2-2-1 | Checks a payment sent before the consent's referenceStartDate is refused. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-unmatching-creditor_test-module_v2-2-1 | Checks a payment is still scheduled when the creditorAccount does not match the creditor, since the mismatch is only caught at settlement by the SPI. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-scheduling-before-firstPayment_test-module_v2-2-1 | Checks a payment cannot be scheduled for a date before the consent's firstPayment. |
| automatic-payments_api_automatic-pix-consent-edition-permissive_test-module_v2-2-1 | Checks a consent edition that widens the amount limits is accepted. |
| automatic-payments_api_automatic-pix-consent-edition-restrictive_test-module_v2-2-1 | Checks a consent edition that narrows the amount limits is accepted. |
| automatic-payments_api_automatic-pix-consent-edition-account-holder_test-module_v2-2-1 | Checks a consent edition performed by the account holder, polling for the maximumVariableAmount to be set and for useOverDraftLimit to change. |
| automatic-payments_api_automatic-pix-consent-edition-negative_test-module_v2-2-1 | Checks a consent edition that breaks a business rule is refused. |
| automatic-payments_api_automatic-pix-unmatching-loggedUser_test-module_v2-2-1 | Checks a consent is REJECTED when the authorisation is performed by a logged user other than the one the consent named. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix-intraday-core_test-module_v2-2-1 | Checks an intraday retry of a failed automatic Pix payment, against a consent configured with isRetryAccepted true. |
| automatic-payments_api_automatic-pix-intraday-timezone_test-module_v2-2-1 | Checks an intraday retry sent after noon is refused when an earlier intraday attempt was already made the same day. |
| automatic-payments_api_automatic-pix-extraday-core_test-module_v2-2-1 | Checks an extraday retry after two failed automatic Pix payments, against a consent configured with isRetryAccepted true. |
| automatic-payments_api_automatic-pix-extraday-retry-unaccepted_test-module_v2-2-1 | Checks an extraday retry is refused when the consent carries isRetryAccepted false. |
| automatic-payments_api_automatic-pix-retry-422-validation_test-module_v2-2-1 | Checks the retry endpoint answers 422 when a required field is missing or sent in an invalid format. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Retry Auxiliary - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix_auxiliary-one-payment_test-module_v2-2-1 | Auxiliary module. Approves an automatic Pix consent and makes one payment with the values set in the configuration, to prepare a retry scenario. |
| automatic-payments_api_automatic-pix_auxiliary-two-payments_test-module_v2-2-1 | Auxiliary module. Approves an automatic Pix consent and makes two payments with the values set in the configuration, to prepare a retry scenario. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Timezone - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix-scheduled-firstPayment-timezone_test-module_v2-2-1 | Checks a scheduled firstPayment reaches an accepted state when it runs between 21:00 and 23:59 in UTC-3. Fails if debtor and creditor share an ISPB. |
| automatic-payments_api_automatic-pix-receiver-revoked-consent-timezone_test-module_v2-2-1 | Checks that a consent the receiver revokes between 22:00 and 23:59 cancels the payments scheduled from 00:00 on D+2. |
| automatic-payments_api_automatic-pix-user-revoked-consent-timezone_test-module_v2-2-1 | Checks that a consent the user revokes between 22:00 and 23:59 cancels the payments scheduled from 00:00 on D+2. |

</details>

<details>
<summary>Automatic Payments API - v2.2.1 - Automatic Pix Webhook - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| automatic-payments_api_automatic-pix-webhook_test-module_v2-2-1 | Checks the webhook endpoint is called when an automatic Pix payment reaches SCHD. Fails if debtor and creditor share an ISPB. |

</details>

# Spreadsheet

[CS-Automatic-Payments-API-v2.2.1.xlsx](uploads/d0e4e6dac0f045f2be33e52df3853553/CS-Automatic-Payments-API-v2.2.1.xlsx)

# Change history

<details>
<summary>2026 - 12 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different institution from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 02/12/2026 | The alphanumeric CNPJ plan for this API, automatic-payments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 29/10/2026 | The consent edition modules for the account holder and the restrictive case were corrected, together with the automatic Pix retry path, and the token endpoint request carries the client authentication the endpoint expects. | No | - |
| 23/10/2026 | The automatic Pix invalid dates later module sends referenceStartDate as D+8 instead of D+1, and the payment carries paymentReference R/D+8/P1W. A run prepared with the old dates no longer matches what the module sends. | No | [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903) |
| 21/10/2026 | The sweeping wrong creditor module takes the creditor identification from the configuration, so it runs with a CNPJ holder and not only a CPF. The identification travels in the proxy, not in the creditor account. | No | [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901) |
| 06/10/2026 | Automatic Payments moved from v2.2.0 to v2.2.1. Every plan reads v2.2.1 in the suite and every module test name ends in v2-2-1. What the tests check did not change, but a saved configuration keyed on the old module names no longer matches and has to be updated. | No | - |
| 04/09/2026 | Payments v4.0.1 left the suite, and the payment modules shared with this page moved to v5.0.0 with it. | No | - |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 30/06/2026 | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 26/06/2026 | Ten plans built on superseded swagger versions left the suite in one clean-up: Automatic Payments v1.0.0 with its timezone and webhook plans, and the Automatic Sweeping and Automatic Pix plans at v2.1.0. All are covered by the v2.2.1 plans on this page. | No | - |

</details>

<details>
<summary>2025 - 2 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 05/08/2025 | Version 2.2.0 released, with all eight plans: sweeping and automatic Pix, each with its core, webhook and timezone plans, plus the two retry plans. | No | - |
| 16/07/2025 | The v1.0.0 Automatic Payments plan left the suite. v2.2.1 covers it. | No | - |

</details>

<details>
<summary>2024 - 6 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 24/12/2024 | The Automatic Pix retry plan was released at v2. | No | - |
| 23/12/2024 | The retry auxiliary plan was released at v2. It leaves the consent in the state the retry plan needs. | No | - |
| 28/11/2024 | The v2 set was completed: the core Automatic Payments plan, and the timezone and webhook plans for Automatic Pix. | No | - |
| 19/11/2024 | Automatic Pix Payments released at v2. | No | - |
| 29/05/2024 | The timezone plan was released at v1. | No | - |
| 26/02/2024 | The webhook plan was released at v1. It covers the notification the receiver gets when a payment changes status. | No | - |

</details>

<details>
<summary>2023 - 1 change</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 08/12/2023 | The Automatic Payments plan was released at v1. | No | - |

</details>

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*9 plans, 66 modules. Generated on 28/12/2026.*

<!-- assuretools:published 12c591395a08a5 -->
