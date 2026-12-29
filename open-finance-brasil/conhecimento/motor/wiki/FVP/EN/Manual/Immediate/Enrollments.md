---
title: Enrollments
---

[← Manual FVP / Open FVP](FVP/EN/Manual/Immediate)

# Manual FVP - Enrollments

This page gathers the manual FVP plans for Enrollments. Each section describes a plan: what it verifies, what to prepare before running it, and the fields that must be filled in.

## ⚙️ 1) Enrollments API - v2.3.0 - Automatic Payments - Open FVP
Technical name: `fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3`

Validates automatic Pix payments on the Enrollments API v2.3.0 (Open FVP), covering device enrollment, recurring consent authorisation, first-payment execution, scheduling of subsequent payments and negative scenarios for the amount limit and an unsupported product.

### Before you start
**Account balance**
- D+0: minimum R$ 1.50 (mandatory) - Covers the plan's two payments: R$ 1.00 (first) and R$ 0.50 (second, scheduled).
- Execution window: Immediate plan: no restricted time window. Run at any time and keep the participant server online throughout the run.
- The creditor account CPF/CNPJ must be a CNPJ for Automatic Pix.
- loggedUserIdentification is always a CPF (11 digits), even for a PJ debtor.
- For a PJ debtor, fill businessEntityIdentification and brazilCnpj (14 digits). For a PF debtor, fill only brazilCpf (11 digits). Do not send brazilCpf and brazilCnpj at the same time.

### Configuration Form Fields
<details>
<summary>13 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| Payment consent - Creditor Account ISPB | Required | Must be filled with the ISPB (Identificador do Sistema de Pagamentos Brasileiros) of the credited account from the SPI (Sistema de Pagamentos Instantâneos). Enter only numbers, 8 digits. |
| Payment consent - Creditor Account Issuer | Required | Code of the issuing branch without the check digit. Only numbers, up to 4 digits. |
| Payment consent - Creditor Account Number | Required | Must be filled with the account number of the receiving user, including the check digit (if applicable). If there is an alphanumeric character, it should be converted to 0. Only numbers, up to 20 digits. |
| Payment consent - Creditor Account Type | Required | Types of accounts used for payment. Must follow the formats defined in the API's Swagger documentation. |
| Payment consent - Creditor Account Name | Required | Creditor Account Name. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Creditor Account CPF / CNPJ | Required | Creditor Account CPF / CNPJ. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>4 modules</summary>

| Test module | What it does |
| --- | --- |
| fvp-enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3 | Core no-redirect automatic-payment flow: the first payment settles (ACSC) and the second is scheduled (SCHD). |
| fvp-enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3 | A payment above the enrollment's per-transaction limit is rejected (LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO). |
| fvp-enrollments_api_automatic-payments_enrollment-limits_v2-3 | Executes the first payment at the per-transaction limit (settled, ACSC) and schedules the next payment (SCHD). |
| fvp-enrollments_automatic-payments_sweeping-consent-not-authorised_v2-3 | A consent carrying sweeping-accounts data is not authorised in the no-redirect flow (422 PARAMETRO_INVALIDO; rejection FLUXO_NAO_SUPORTADO_PRODUTO). |

</details>

### Notes
- In the authorised-executed-scheduled-successfully module, during the redirect step you must select an indefinite term for the test to succeed.
- This is an immediate plan (not scheduled): the modules run in a single session, with no automatically scheduled modules. Do not confuse it with the No Redirect Automatic Pix Payments Scheduling plan (long-running, with an automatic Module 2).
- For Automatic Pix, the creditor account CPF/CNPJ (Creditor Account CPF/CNPJ) must be a CNPJ.

### Version history
<details>
<summary>2 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 01/10/2026 | 2.3.0-rc.1 | Plan made available in the suite |
| 02/10/2026 | 2.3.0 | Version made available |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>5 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 01/10/2026 | The production validation journey moved to Enrollments v2.3.0. Its plans were republished against v2.3 and the modules for it were added: the payment flows, the enrolment limits with their scheduled follow-ups, and the origin and challenge checks. | No | - |  |
| 07/10/2026 | Plan documented on its own page, with summary, configuration form fields, modules and warnings. | No | - |  |
| 20/10/2026 | The plan no longer asks for the contract debtor fields. The modules fill contractDebtorName and contractDebtorIdentification themselves. | No | [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900) |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Download this plan spreadsheet](uploads/02b6c31a77a0fb1b3736492c2a2544d3/FVP-Enrollments-API-v2.3.0-Automatic-Payments-Open-FVP.xlsx)

## ⚙️ 2) Enrollments API - v2.3.0 - Payments - Open FVP
Technical name: `fvp-no_redirect_payments_open_test-plan-v2-3`

Validates the No Redirect payment journey (JSR) via the Enrollments API v2.3.0, including the full FIDO flow (enrollment, sign-options, authorisation and payment), error scenarios on challenge, origin, public key, rp_id and invalid fields, and payment attempts with the enrollment in an invalid state.

### Before you start
- Execution window: Immediate plan: no time window. Run at any time and keep the server online during the run.
- The creditor account may be a CPF or a CNPJ.
- A balance sufficient for the payments-core module's R$ 0.50 payment is recommended in the debtor account.
- loggedUserIdentification is always a CPF (11 digits), regardless of whether the debtor is PF or PJ.
- For a PJ debtor, businessEntityIdentification and brazilCnpj must be a CNPJ (14 digits).
- The contractDebtorName and contractDebtorIdentification fields are not required in this plan; they are exclusive to the Automatic Payments plans.
- The organization must have a Software Statement registered in the Directory with the software_origin_uris used in the plan.
- The Software Statement must carry AT LEAST TWO entries in software_origin_uris. The second is sent as clientDataJSON.topOrigin in the cross-origin module, and without it that module fails naming the FVP Software Statement as the place to fix.
- Two modules need the enrollment transaction limit set a specific way during authorisation, and that limit is set by the tester in the bank application: above BRL 500.00 for custom-high-transaction-limit, and no limit at all for optional-limit-absence. The other modules do not depend on the value.

### Configuration Form Fields
<details>
<summary>13 fields</summary>

| Field | Requirement | Description |
| --- | --- | --- |
| Type | Optional | Execution type for this run (optional). Leave empty to run as normal. Selecting 'Test' requires a Cycle; selecting 'Retest' requires a Cycle and an SD Ticket. These values are appended to the test description. (Options: —, Test, Retest) |
| Cycle | Optional | Cycle this run belongs to. Required when a Type (Test or Retest) is selected. |
| SD Ticket | Optional | Service Desk ticket for this run. Required when the Type is 'Retest'. |
| Authorisation Server ID | Required | Authorisation Server ID is used to find both OrganisationId and OpenIDDiscoveryDocument in the /participants endpoint. |
| Payment consent - Creditor Account ISPB | Required | Must be filled with the ISPB (Identificador do Sistema de Pagamentos Brasileiros) of the credited account from the SPI (Sistema de Pagamentos Instantâneos). Enter only numbers, 8 digits. |
| Payment consent - Creditor Account Issuer | Required | Code of the issuing branch without the check digit. Only numbers, up to 4 digits. |
| Payment consent - Creditor Account Number | Required | Must be filled with the account number of the receiving user, including the check digit (if applicable). If there is an alphanumeric character, it should be converted to 0. Only numbers, up to 20 digits. |
| Payment consent - Creditor Account Type | Required | Types of accounts used for payment. Must follow the formats defined in the API's Swagger documentation. |
| Payment consent - Creditor Account Name | Required | Creditor Account Name. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| Payment consent - Creditor Account CPF / CNPJ | Required | Creditor Account CPF / CNPJ. This will be used as part of the body of the request sent to the payment consent endpoint. Those fields will be used to create the Consent Request Payload of all the test modules, except the qrdn test module and the optional test modules. |
| brazilCpf | Required | The 'CPF' value to be used in the consent creation request. It is also used as the Logged User Identification (it replaces the former loggedUser field). |
| brazilCnpj | Optional | The 'CNPJ' value to be used in the consent creation request. It is also used as the Business Entity Identification (it replaces the former businessEntity field). |
| description | Optional | Free-text description of this run. Optional; can be left blank. |

</details>

### Modules and what to expect
<details>
<summary>14 modules</summary>

| Test module | What it does |
| --- | --- |
| fvp-enrollments_api_pre-flight_open_test-module_v2-3 | Checks the server Directory registration for the enrollments (v2), payments-consents (v4.0.0) and payments-pix (v4.0.0) families. |
| fvp-enrollments_api_payments-core_open_test-module_v2-3 | Core FIDO flow: creates the enrollment, the consent and the sign-options, and completes the payment through to settlement (ACSC). |
| fvp-enrollments_api_invalid-challenge_open_test-module_v2-3 | FIDO registration with an invalid challenge is refused (422 CHALLENGE_INVALIDO) and the enrollment is rejected for FIDO failure. |
| fvp-enrollments_api_invalid-origin_open_test-module_v2-3 | FIDO registration with an invalid origin is refused (422 ORIGEM_FIDO_INVALIDA) and the enrollment is rejected for FIDO failure. |
| fvp-enrollments_api_invalid-public-key_open_test-module_v2-3 | FIDO registration with an invalid public key is refused (422 PUBLIC_KEY_INVALIDA) and the enrollment is rejected. |
| fvp-enrollments_api_invalid-rpid_open_test-module_v2-3 | FIDO registration with an invalid rp_id is refused (422 RP_INVALIDA) and the enrollment is rejected for FIDO failure. |
| fvp-enrollments_api_invalid-status-sign-options_open_test-module_v2-3 | A sign-options call with the enrollment in an invalid status is refused (422 STATUS_VINCULO_INVALIDO). |
| fvp-enrollments_api_payments-pre-enrollment_open_test-module_v2-3 | Authorising the consent before the enrollment is complete is refused (422 STATUS_VINCULO_INVALIDO) and the consent is rejected. |
| fvp-enrollments_api_payments-unmatching-fields_open_test-module_v2-3 | Payments with mismatched fields (authorisationFlow HYBRID_FLOW or a missing consentId) are refused or rejected (DETALHE_PAGAMENTO_INVALIDO). |
| fvp-enrollments_api_payments-keys-swap_open_test-module_v2-3 | A consent signed with a key different from the one registered in the enrollment is refused (422 RISCO) and rejected. |
| fvp-enrollments_api_embedded-cross-origin-flow_open_test-module_v2-3 | The enrollment completes in a cross-origin scenario, with clientDataJSON.crossOrigin true and a registered topOrigin. |
| fvp-enrollments_api_embedded-untrusted-top-origin-rejection_open_test-module_v2-3 | The enrollment is rejected when the topOrigin sent in the FIDO ceremony is not registered in software_origin_uris. |
| fvp-enrollments_api_custom-high-transaction-limit_open_test-module_v2-3 | A transactionLimit above BRL 500.00 set by the user during authorisation is accepted and returned by the holder. |
| fvp-enrollments_api_optional-limit-absence_open_test-module_v2-3 | transactionLimit is not returned when the user sets no transaction limit during authorisation. |

</details>

### Notes
- This is an immediate plan (no scheduled tests): all modules run in the same manual session, with no specific time window.
- Only the payments-core module produces a successful payment (R$ 0.50). The error modules (invalid-challenge, invalid-origin, invalid-public-key, invalid-rpid, invalid-status-sign-options, payments-keys-swap) do not run a payment; payments-pre-enrollment and payments-unmatching-fields attempt a payment but are not expected to succeed.
- For a PJ debtor, fill businessEntityIdentification and brazilCnpj. For a PF debtor, fill brazilCpf. Never fill PF and PJ at the same time; the run may be rejected.

### Version history
<details>
<summary>4 entries</summary>

| Date | Version | What happened |
| --- | --- | --- |
| 19/11/2024 | - | Plan made available in the suite |
| 26/06/2026 | 2.2.0 | Version made available |
| 01/10/2026 | 2.3.0-rc.1 | Version made available |
| 02/10/2026 | 2.3.0 | Version made available |

_The date is the day the change reached the suite._

</details>

### Change history
<details>
<summary>6 changes</summary>

| Date | Adjustment summary | Breaking | Issue | Notes |
| --- | --- | --- | --- | --- |
| 01/10/2026 | The production validation journey moved to Enrollments v2.3.0. Its plans were republished against v2.3 and the modules for it were added: the payment flows, the enrolment limits with their scheduled follow-ups, and the origin and challenge checks. | No | - |  |
| 02/10/2026 | The pre-enrolment module takes a client credentials token for the sign options call and renews it after the wait. | No | [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879) |  |
| 07/10/2026 | Plan documented on its own page, with summary, configuration form fields, modules and warnings. | No | - |  |
| 20/10/2026 | The plan no longer asks for the contract debtor fields. The modules fill contractDebtorName and contractDebtorIdentification themselves. | No | [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900) |  |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |  |
| 22/12/2026 | Every module that expects a payment to reach ACSC: the test now fails when that payment has the debtor and creditor accounts on the same ISPB, since it could have been settled by book transfer. Run these modules with a debtor account at a different organization from the creditor's. | No | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Download this plan spreadsheet](uploads/db41194a1793ea6efe47ebb7864c0217/FVP-Enrollments-API-v2.3.0-Payments-Open-FVP.xlsx)

---

[↑ Open FVP](FVP/EN/Manual/Immediate) · [◀ Optimised Journey](FVP/EN/Manual/Immediate/Optimised-Journey) · [Automatic Payments ▶](FVP/EN/Manual/Immediate/Automatic-Payments)

<!-- assuretools:published 6c3f89b6cc3b0 -->
