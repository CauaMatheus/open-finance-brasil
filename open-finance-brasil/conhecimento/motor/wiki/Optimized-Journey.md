---
title: Optimised Journey v1.0
---

# Overview

The Optimised Journey lets a customer authorise a payment and a data consent in
a single pass, instead of authorising each one separately. The test plans check
that the journey is accepted where the specification allows it, refused where it
does not, and that revoking one of the two consents has the right effect on the
other.

Three plans cover it. Two are the journeys themselves, one over Automatic
Payments sweeping and one over Enrollments, which is the no-redirect flow. The
third is the core plan, whose job is the opposite: it proves the journey is
refused on the APIs that must not accept it, Payments and Automatic Pix, and
when the consent carries the wrong permissions.

# Breaking changes

One row per test plan a breaking change reached. Every breaking change in the suite, by product, is on [Breaking Changes](Breaking-Changes).

<details>
<summary>1 breaking change, latest 11/05/2026</summary>

| Date | Test plan | Modules | What changed | Issue |
|---|---|---|---|---|
| 11/05/2026 | optimised-journey_automatic-payments_test-plan_v1 | optimised-journey_sweeping_payments-core_test-module-v1 | The sweeping core module was extended: it now polls the Resources API, validates the self endpoint and checks the payment reaches ACSC, and it requires exactly one resource with status AVAILABLE. | [#2691](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2691) |

</details>

# Before you start

- The Software Statement registered in the Participant Directory must carry the software_origin_uris the test plan uses.
- The test user needs one account in the sandbox able to receive and complete a payment, the same requirement the base Payments tests set.
- The revocation modules need a consent that can be revoked by hand during the run, and they check the effect on the other consent, so the pair must be genuinely linked rather than created separately.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite | optimised-journey_automatic-payments_test-plan_v1 | 5 | 04/11/2025 |
| Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite | optimised-journey_no-redirect-payments_test-plan_v1 | 5 | 04/11/2025 |
| Optimised Journey - v1.0 - Core - Conformance Suite | optimised-journey_test-plan_v1 | 3 | 08/12/2025 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite - 25 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.creditorName<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite - 23 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.enrollmentsUrl<br>resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.apibase<br>directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Optimised Journey - v1.0 - Core - Conformance Suite - 29 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.loggedUserIdentification<br>resource.businessEntityIdentification<br>resource.debtorAccountIspb<br>resource.debtorAccountIssuer<br>resource.debtorAccountNumber<br>resource.debtorAccountType<br>resource.contractDebtorName<br>resource.contractDebtorIdentification<br>resource.creditorAccountIspb<br>resource.creditorAccountIssuer<br>resource.creditorAccountNumber<br>resource.creditorAccountAccountType<br>resource.paymentAmount<br>resource.creditorName<br>resource.creditorCpfCnpj<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 04/11/2025 | - | Plan made available in the suite |
| 26/06/2026 | 2.2.0 | Version made available |
| 06/10/2026 | 2.2.1 | Version made available |

</details>

<details>
<summary>Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 04/11/2025 | - | Plan made available in the suite |
| 26/06/2026 | 2.2.0 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

</details>

# Test modules

<details>
<summary>Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| optimised-journey_sweeping_payments-core_test-module-v1 | Runs an optimised journey end to end with an automatic payments sweeping consent, and checks account balances can still be read afterwards. Fails if debtor and creditor share an ISPB. |
| optimised-journey_sweeping_invalid-request_test-module-v1 | Checks a recurring consent sent without the journey object fails authorisation, leaving the data consent REJECTED for INTERNAL_SECURITY_REASON and the recurring one for FLUXO_NAO_SUPORTADO_PRODUTO. |
| optimised-journey_sweeping_invalid-par_test-module-v1 | Checks the pushed authorisation request is refused when it does not carry the scope for the linked recurring consent. |
| optimised-journey_sweeping_revoked-consent_test-module-v1 | Checks a fully authorised recurring consent stays authorised after the data consent is revoked, with balance access blocked afterwards and the journey link still populated. |
| optimised-journey_sweeping_revoked-recurring-consent_test-module-v1 | Checks that revoking the payments consent is reflected on both resources and leaves the journey link in place. |

</details>

<details>
<summary>Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| optimised-journey_enrollments-core_test-module-v1 | Runs an optimised journey end to end through the no-redirect enrollments flow. |
| optimised-journey_enrollments-invalid-request_test-module-v1 | Checks that an enrollment sent without the journey object fails authorisation, leaving the data consent REJECTED for INTERNAL_SECURITY_REASON and the enrollment for REJEITADO_SEGURANCA_INTERNA. |
| optimised-journey_enrollments-invalid_par_test-module-v1 | Checks the pushed authorisation request is refused when it does not carry the scope for the linked enrollment. |
| optimised-journey_enrollments_revoked-consent_test-module-v1 | Checks that revoking the data consent is reflected on the consent, on the enrollment and on access to account data. |
| optimised-journey_enrollments_revoked-enrollment_test-module-v1 | Checks that revoking the enrollment is reflected on both the enrollment and the data consent linked to it. |

</details>

<details>
<summary>Optimised Journey - v1.0 - Core - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| optimised-journey_automatic-pix_test-module-v1 | Checks an optimised journey cannot be created for automatic pix payments. |
| optimised-journey_invalid-permissions_test-module-v1 | Checks a consent asking for a permission outside the accounts group is refused with COMBINACAO_PERMISSOES_INCORRETA. |
| optimised-journey_payments_test-module-v1 | Checks an optimised journey cannot be created for the payments API. |

</details>

# Spreadsheet

[CS-Optimised-Journey-v1.0.xlsx](uploads/1d2f1693775c0d8fc0ad7dc075fa7a58/CS-Optimised-Journey-v1.0.xlsx)

# Change history

<details>
<summary>2026 - 7 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 31/08/2026 | The sweeping and enrolment modules poll the Resources API and check what it returns, so the journey is verified against the resource and not only against the payment. | No | - |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 11/05/2026 | The sweeping core module was extended: it now polls the Resources API, validates the self endpoint and checks the payment reaches ACSC, and it requires exactly one resource with status AVAILABLE. | Yes | [#2691](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2691) |
| 08/01/2026 | The Optimised Journey v1.0 plan gained the unhappy path scenarios for the no-redirect journey. | No | - |

</details>

<details>
<summary>2025 - 2 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 08/12/2025 | The core plan was released. It proves the journey is refused where the specification does not allow it: on the Payments and Automatic Pix APIs, and when the consent carries the wrong permissions. | No | - |
| 04/11/2025 | The Automatic Payments sweeping journey and the Enrollments no-redirect journey were both released, each with its core flow plus the invalid-PAR, missing-journey-object and revocation checks. | No | - |

</details>

# Notes

- The core plan is expected to fail the journey. A module there reporting a refusal is the pass condition, not a defect in your implementation.

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*3 plans, 13 modules. Generated on 29/12/2026.*

<!-- assuretools:published 1871b552c8ba64 -->
