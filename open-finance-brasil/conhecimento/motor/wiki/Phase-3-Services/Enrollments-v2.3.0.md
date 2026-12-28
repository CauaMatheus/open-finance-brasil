---
title: Enrollments API v2.3.0
---

[← Phase 3 - Services](Phase-3-Services)

# Overview

Enrollments version 2.3.0, the no-redirect journey. The customer enrols a device
once, and after that a payment is authorised on that device instead of through a
browser redirect.

Four plans: the enrolment itself, payments over an enrolment, automatic payments
over an enrolment, and the webhook that notifies the receiver of a payment status
change.

Version 2.2.0 left the suite on 16/10/2026, so this is the only version of
Enrollments available. Its page redirects here and its change history continues
below.

# Before you start

- The Software Statement registered in the Participant Directory must carry the software_origin_uris the test plan uses.
- The test user needs a valid account in the sandbox able to receive and complete a payment.
- The enrolment has to be completed before the payment plans can run.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Enrollments API - v2.3.0 - Conformance Suite | enrollment_test-plan_v2-3 | 22 | 28/08/2026 |
| Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite | enrollments_alphanumeric-cnpj_test-plan | 3 | 30/06/2026 |
| Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite | no-redirect-automatic-payments_api_test-plan_v2-3 | 8 | 28/08/2026 |
| Enrollments API - v2.3.0 - Payments - Conformance Suite | no-redirect-payments_api_test-plan_v2-3 | 11 | 28/08/2026 |
| Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite | no-redirect-payments-webhook_test-plan_v2-3 | 3 | 28/08/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Enrollments API - v2.3.0 - Conformance Suite - 26 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.registration_client_uri<br>client.registration_access_token<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.enrollmentsUrl<br>resource.topOrigin<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite - 31 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.enrollmentsUrl<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite - 32 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.enrollmentsUrl<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.paymentAmount<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments - Conformance Suite - 26 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Conditional Resources | conditionalResources.brazilCpfJointAccount<br>conditionalResources.brazilCnpjJointAccount |
| Resource | resource.enrollmentsUrl<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.paymentAmount<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite - 24 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.brazilOrganizationId<br>resource.enrollmentsUrl<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>Enrollments API - v2.3.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 27/09/2025 | 2.2.0-rc.2 | Plan made available in the suite |
| 27/11/2025 | 2.2.0-rc.3 | Version made available |
| 27/01/2026 | 2.2.0 | Version made available |
| 28/08/2026 | 2.3.0-rc.1 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 30/06/2026 | - | Plan made available in the suite |
| 02/12/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 02/10/2025 | 2.2.0-rc.2 | Plan made available in the suite |
| 27/11/2025 | 2.2.0-rc.3 | Version made available |
| 27/01/2026 | 2.2.0 | Version made available |
| 28/08/2026 | 2.3.0-rc.1 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 27/09/2025 | 2.2.0-rc.2 | Plan made available in the suite |
| 27/11/2025 | 2.2.0-rc.3 | Version made available |
| 27/01/2026 | 2.2.0 | Version made available |
| 28/08/2026 | 2.3.0-rc.1 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 26/09/2024 | 2.0.0-beta.1 | Plan made available in the suite |
| 29/10/2024 | 2.0.0 | Version made available |
| 14/01/2025 | 2.1.0 | Version made available |
| 23/08/2025 | 2.2.0 | Version made available |
| 27/09/2025 | 2.2.0-rc.2 | Name corrected: the plan had been labelled with a later version |
| 27/11/2025 | 2.2.0-rc.3 | Version made available |
| 27/01/2026 | 2.2.0 | Version made available |
| 28/08/2026 | 2.3.0-rc.1 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

</details>

# Test modules

<details>
<summary>Enrollments API - v2.3.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| enrollments_api_preflight_test-module_v2-3 | Validates the mTLS certificate, obtains an access token with the Directory client_id, generates an SSA and checks the mandatory fields are present. |
| enrollments_api_expired-postauthorisation-enrollment_test-module_v2-3 | Checks an enrollment left at AWAITING_ENROLLMENT expires after five minutes and is rejected with REJEITADO_TEMPO_EXPIRADO_ENROLLMENT. |
| enrollments_api_expired-preauthorisation-enrollment_test-module_v2-3 | Checks an enrollment left at AWAITING_ACCOUNT_HOLDER_VALIDATION expires after fifteen minutes and is rejected with REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION. |
| enrollments_api_expired-prerisksignal-enrollment_test-module_v2-3 | Checks an enrollment left at AWAITING_RISK_SIGNALS expires after five minutes and is rejected with REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS. |
| enrollments_api_invalid-parameters_test-module_v2-3 | Checks enrollment creation is refused when the headers, the signature or the payload are wrong, covering PARAMETRO_NAO_INFORMADO, PERMISSOES_INVALIDAS and PARAMETRO_INVALIDO. |
| enrollments_api_invalid-public-key_test-module_v2-3 | Refuses a FIDO registration whose attestation carries an invalid credentialPublicKey, returning PUBLIC_KEY_INVALIDA and leaving the enrollment REJECTED. |
| enrollments_api_invalid-status-options_test-module_v2-3 | Refuses fido-registration-options while the enrollment is still at AWAITING_ACCOUNT_HOLDER_VALIDATION, and confirms the status is unchanged afterwards. |
| enrollments_api_rejected-postauthorisation-enrollment_test-module_v2-3 | Checks the initiator can reject an enrollment at AWAITING_ENROLLMENT, giving cancelledFrom INICIADORA and REJEITADO_MANUALMENTE, after which FIDO registration is refused. |
| enrollments_api_rejected-preauthorisation-enrollment_test-module_v2-3 | Checks the initiator can reject an enrollment still at AWAITING_ACCOUNT_HOLDER_VALIDATION, with cancelledFrom INICIADORA and rejectionReason REJEITADO_MANUALMENTE. |
| enrollments_api_invalid-origin_test-module_v2-3 | Rejects a FIDO registration whose clientDataJSON.origin is not the origin registered on the software statement, with ORIGEM_FIDO_INVALIDA and REJEITADO_FALHA_FIDO. |
| enrollments_api_invalid-challenge_test-module_v2-3 | Rejects a FIDO registration built over a challenge the server never issued, returning CHALLENGE_INVALIDO and REJEITADO_FALHA_FIDO. |
| enrollments_api_core-enrollment_test-module_v2-3 | Runs the enrollment journey end to end, from creation through risk signals and FIDO registration to AUTHORISED, keeping the enrollmentName that was sent. |
| enrollments_api_invalid-rpid_test-module_v2-3 | Rejects a fido-registration-options request naming a relying party outside the registered domain, returning RP_INVALIDA and REJEITADO_FALHA_FIDO. |
| enrollments_api_risk-signals_test-module_v2-3 | Runs an enrollment carrying every risk signal and a limited expirationDateTime, then authorises a payment consent through it. |
| enrollments_api_max-challenges_test-module_v2-3 | Checks fido-registration-options reuses the same challenge under one idempotency key and returns MAXIMO_CHALLENGES_ATINGIDO when a different key asks for another. |
| enrollments_api_rejected-holder-mismatch_test-module_v2-3 | Checks the enrollment is rejected with REJEITADO_TITULARIDADE_DIVERGENTE when the account holder who authorises differs from the one it was opened for. |
| enrollments_api_missing-required-risk-signals_test-module_v2-3 | Rejects the enrollment when a mandatory risk signal is missing, returning PARAMETRO_NAO_INFORMADO and cancelledFrom DETENTORA. |
| enrollments_api_embedded-cross-origin-flow_test-module_v2-3 | Completes an enrollment from inside an iframe, with clientDataJSON.crossOrigin true and a topOrigin already registered on the software statement. |
| enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3 | Checks a credential stops being usable once its topOrigin is removed from the software statement, so consent authorisation then fails with ORIGEM_FIDO_INVALIDA. |
| enrollments_api_embedded-untrusted-top-origin-rejection_test-module_v2-3 | Rejects FIDO registration when the hosting topOrigin is not registered on the software statement, with ORIGEM_FIDO_INVALIDA and REJEITADO_FALHA_FIDO. |
| enrollments_api_optional-limit-absence_test-module_v2-3 | Confirms transactionLimit is absent from an AUTHORISED enrollment when no custom limit was set during authorisation. |
| enrollments_api_custom-high-transaction-limit_test-module_v2-3 | Checks a transactionLimit set above 500.00 during authorisation is accepted and returned unchanged on the AUTHORISED enrollment. |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| enrollments_api_core-enrollment_alphanumeric_cnpj_test-module_v2-3 | Runs a device enrollment for a legal entity whose businessEntity document identification is alphanumeric, from risk signals through FIDO registration to AUTHORISED. |
| enrollments_api_payments-core_alphanumeric_cnpj_test-module_v2-3 | Checks a no redirect payment over an enrollment with no expiry reaches ACSC, with alphanumeric CNPJs in businessEntity and creditor.cpfCnpj. Fails if debtor and creditor share an ISPB. |
| enrollments_api_automatic-payments_alphanumeric_cnpj_test-module_v2-3 | Checks a weekly automatic Pix consent signed over an enrollment, with alphanumeric CNPJs, pays to ACSC and schedules the next payment as SCHD. Fails on a shared ISPB. |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Automatic Payments - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3 | Runs automatic Pix over an enrollment, with the first payment reaching ACSC and the following weekly payment left scheduled as SCHD. Fails if debtor and creditor share an ISPB. |
| enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3 | Checks the first automatic Pix payment fails when its amount is above the enrollment transactionLimit, with LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO. |
| enrollments_api_debit-account-mismatch_test-module_v2-3 | Checks an automatic Pix consent naming a debtor account other than the enrolled one is refused with CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO. |
| enrollments_api_automatic_payments-unmatching-fields_test-module_v2-3 | Checks a recurring payment fails with DETALHE_PAGAMENTO_INVALIDO when authorisationFlow does not match the consent or recurringConsentId is left out. |
| enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3 | Refuses a sweeping recurring consent through the FIDO flow, with 422 PARAMETRO_INVALIDO at sign-options, leaving it REJECTED with rejection.reason.code FLUXO_NAO_SUPORTADO_PRODUTO. |
| enrollments_api_automatic-payments_enrollment-limits_v2-3 | Checks a recurring payment above the enrollment transactionLimit still runs while it stays within the consent limits, reaching ACSC and then SCHD. Fails if debtor and creditor share an ISPB. |
| enrollments_api_automatic-payment_sign-options-invalid-permission_test-module_v2-3 | Refuses fido-sign-options with PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO when the enrollment does not carry RECURRING_PAYMENTS_INITIATE. |
| enrollments_api_recurring-initiate_unhappy-missing-permission_sign-options-422_test-module_v2-3 | Checks a recurring consent cannot be authorised when the FIDO assertion carries an unrecognised origin, returning ORIGEM_FIDO_INVALIDA. |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| enrollments_api_invalid-status-sign-options_test-module_v2-3 | Refuses fido-sign-options for a payment consent with STATUS_VINCULO_INVALIDO while the enrollment is still at AWAITING_ENROLLMENT. |
| enrollments_api_payments-pre-account-holder-validation_test-module_v2-3 | Checks a payment consent cannot be authorised while the enrollment sits at AWAITING_ACCOUNT_HOLDER_VALIDATION, leaving it at AWAITING_AUTHORISATION. |
| enrollments_api_payments-pre-enrollment_test-module_v2-3 | Checks that while the enrollment is AWAITING_ENROLLMENT the fido-sign-options call for a payment consent is refused with 422 STATUS_VINCULO_INVALIDO, and the consent ends REJECTED as TEMPO_EXPIRADO. |
| enrollments_api_payments-core_test-module_v2-3 | Runs a payment end to end through the no-redirect flow, over a consent with no expiry, until the payment reaches ACSC. Fails if debtor and creditor share an ISPB. |
| enrollments_api_revoked-enrollment_test-module_v2-3 | Revokes an AUTHORISED enrollment, giving REVOKED with revocationReason REVOGADO_MANUALMENTE, after which fido-sign-options returns STATUS_VINCULO_INVALIDO. |
| enrollments_api_payments-keys-swap_test-module_v2-3 | Checks a consent signed with a key other than the one registered at enrollment is refused with RISCO, and cannot be authorised again with the right key. |
| enrollments_api_payments-unmatching-fields_test-module_v2-3 | Checks a payment fails with DETALHE_PAGAMENTO_INVALIDO when authorisationFlow does not match the consent or consentId is left out. |
| enrollments_api_excessive-transactionLimit_test-module_v2-3 | Refuses a payment whose amount is above the enrollment transactionLimit, returning VALOR_ACIMA_LIMITE on the request or on the payment itself. |
| enrollments_api_excessive-dailyLimit_test-module_v2-3 | Checks payments up to the enrollment dailyLimit reach ACSC, the one past it is refused with VALOR_ACIMA_LIMITE, and the consent ends CONSUMED. Fails on a shared ISPB. |
| enrollments_api_excessive-dailyLimit-schd_test-module_v2-3 | Checks today's payments up to the dailyLimit reach ACSC and payments dated for future days are still accepted beyond it as SCHD. Fails if debtor and creditor share an ISPB. |
| enrollments_api_multiple-consents-core_test-module_v2-3 | Runs a no-redirect payment over a consent that passes through PARTIALLY_ACCEPTED before AUTHORISED, until the payment reaches ACSC. Fails if debtor and creditor share an ISPB. |

</details>

<details>
<summary>Enrollments API - v2.3.0 - Payments Webhook - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| enrollments_api_webhook-rejected_test-module_v2-3 | Confirms the webhook endpoint is called over mTLS when an enrollment is rejected before the account holder has authorised it. |
| enrollments_api_webhook-revoked_test-module_v2-3 | Confirms the webhook endpoint is called with eventType STATE_CHANGED when an already AUTHORISED enrollment is revoked. |
| enrollments_api_webhook_event-type_test-module_v2-3 | Checks a webhook with eventType DATA_CHANGED is sent when transactionLimit, dailyLimit or expirationDateTime changes on an AUTHORISED enrollment. |

</details>

# Spreadsheet

[CS-Enrollments-API-v2.3.0.xlsx](uploads/7f19d728173eecd167b3e452cae9337a/CS-Enrollments-API-v2.3.0.xlsx)

# Change history

<details>
<summary>2026 - 31 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 23/12/2026 | enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3 no longer fails a client registered beforehand with several redirect_uris. The response has to carry the same redirect_uris the test sent, instead of only the one of the run. | No | [#2946](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2946) |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different institution from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 02/12/2026 | The alphanumeric CNPJ plan for this API, enrollments_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 01/12/2026 | Enrollments API v2.3.0, enrollments_api_excessive-dailyLimit-schd_test-module_v2-3: each scheduled payment is now polled while RCVD, PDNG, ACCP or ACPD before SCHD is required, and PDNG is accepted on the scheduled flow. A payment held for analysis no longer fails the module. | No | - |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 16/10/2026 | The v2.2.0 page was retired into this one. Its address redirects here and the change history of v2.2.0 continues in this table. | No | - |
| 16/10/2026 | Version 2.2.0 left the suite. Its four test plans, their modules and their swagger were removed, so there is nothing left to run on that version. Every plan that went has a v2.3.0 equivalent here, so no coverage was lost, but a run on v2.2.0 can no longer be repeated. | No | - |
| 02/10/2026 | The payments pre-enrolment modules take a client credentials token for the sign options call and renew it after the wait, so a long run no longer fails on an expired token. | No | [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879) |
| 01/10/2026 | Two modules were added to the automatic payments plan. They check the enrolment limits after the enrolment has been edited. | No | - |
| 04/09/2026 | Payments v4.0.1 left the suite, and the payment modules the enrolment plans share moved to v5.0.0 with it. | No | - |
| 04/09/2026 | The enrolment modules that extract the Software Statement declare which directory fields they read, and the automatic payment limit and sign options modules were corrected at both v2.2 and v2.3. | No | - |
| 04/09/2026 | The revoked top origin module registers the client through dynamic client management only, instead of registering it from scratch first. | No | - |
| 03/09/2026 | The modules no longer stop with Missing Resource URL when the configuration has no resource.resourceUrl: it is taken from the enrollments URL. The consent amount on these modules is 1 BRL. | No | [#2858](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2858) |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | Release candidate 1 of version 2.3.0 released, with all four plans. | No | - |
| 24/07/2026 | A daily limit of zero is now rejected by the excessive daily limit test. | No | [#2832](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2832) |
| 22/07/2026 | The token response scope check in both the FVP and the Conformance Suite now accepts an absent optional scope. | No | [#2614](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2614) |
| 03/07/2026 | The state validation message was made clearer. | No | - |
| 30/06/2026 | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 26/06/2026 | Four no-redirect plans built on superseded swagger versions left the suite in one clean-up: payments and its webhook at v2.0.0 and v2.1.0. The v2.3.0 plans on this page cover them. | No | - |
| 25/05/2026 | A duplicate test finalisation that caused intermittent failures was removed. | No | [#2731](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2731) |
| 30/04/2026 | The NFC flag is now sent as false when authorising a consent that is not NFC. | No | [#2689](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2689) |
| 08/04/2026 | The x-fapi-interaction-id header was added to the modules that were missing it. | No | - |
| 11/03/2026 | The expected 422 error codes were corrected in several modules. | No | [#2558](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2558) |
| 10/02/2026 | The sweeping consent not authorised test now validates the field that says who rejected the consent. | No | - |
| 27/01/2026 | The no-redirect journey plan reached v2.2.0 stable in the Conformance Suite. | No | - |
| 26/01/2026 | The enrollment limits negative test now creates its own payment consent instead of reusing one. | No | [#2489](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2489) |
| 09/01/2026 | Error responses are now validated against the specification rather than only by status code. | No | [#2487](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2487) |
| 07/01/2026 | The FIDO authorize request bodies were corrected in several tests. | No | [#2481](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2481) |
| 02/01/2026 | The enrollment test modules now validate the FIDO registration options returned by the server. | No | [#2473](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2473) |

</details>

<details>
<summary>2025 - 8 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 02/10/2025 | The no-redirect automatic payments plan was released at v2.2.0-rc.2. | No | - |
| 02/10/2025 | The automatic payments plan over an enrolment was released. | No | - |
| 27/09/2025 | The no-redirect payments plan was released at v2.2.0-rc.2. | No | - |
| 27/09/2025 | The enrolment plan and the payments plan were released. | No | - |
| 23/08/2025 | The no-redirect payments webhook plan was released at v2.2. | No | - |
| 23/08/2025 | The payments webhook plan was released. | No | - |
| 16/07/2025 | The v1.3.1 no-redirect payments plan left the suite. The v2 plans cover it. | No | - |
| 14/01/2025 | The no-redirect payments and webhook plans were released at v2.1. | No | - |

</details>

<details>
<summary>2024 - 2 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 26/09/2024 | The no-redirect payments webhook plan was released at v2. | No | - |
| 23/08/2024 | The no-redirect payments plan was released at v2. | No | - |

</details>

<details>
<summary>2023 - 1 change</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 15/09/2023 | The first no-redirect payments plan was released, at v1. | No | - |

</details>

# Previous versions

These versions no longer run in the suite. Their test plans were removed.

| Version | Retired | Test plans |
|---|---|---|
| v2.2.0 | 16/10/2026 | [Spreadsheet](uploads/2d8ee93aa63fc00e280f4c75c2dce2cd/CS-Enrollments-API-v2.2.0.xlsx) |

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*5 plans, 47 modules. Generated on 28/12/2026.*

<!-- assuretools:published 136d986dad6bd5 -->
