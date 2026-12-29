---
title: Personal Credit Portability v1.1.0
---

[← Credit Portability](Credit-Portability)

# Overview

Portability of personal credit without payroll deduction, which the
specification calls Crédito Pessoal Sem Consignação and its contracts
CREDITO_PESSOAL_SEM_CONSIGNACAO. The plan walks a portability request from the
consent that authorises reading the contract, through the request itself, to each
of the outcomes the status flow allows: settlement accepted, cancelled, rejected,
and the refusals that protect against a bad request.

The suite offered this version as a release candidate until 15/10/2026 and
dropped the suffix on that date. Version 1.0.0 left the suite in the same
change, so this is the only personal credit portability plan available.

# Before you start

- The test user needs at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract whose portability eligibility is DISPONIVEL with isEligible TRUE. Without it the plan cannot create a portability request and every module fails at the same step.
- Several modules need a person present. They poll for up to 10 minutes waiting for a status transition that the other side has to make, so book the time before starting rather than discovering it mid-run.
- The consent is created with the Credit Operations permission group. A consent granted with a narrower set will be refused at the first call.
- Credit Portability - Offers Counteroffer on the configuration form is a self-declaration and it is REQUIRED. Left blank, or set to anything other than true or false, the run stops with an error naming the field. Set to true, the rejected portability module runs; set to false it is skipped, because an AS (brand) that does not offer a counteroffer has no way to reach that status.

# Test plans

| Plan | Technical name | Modules | Released |
|---|---|---|---|
| Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite | credit-portability_alphanumeric-cnpj_test-plan | 1 | 30/06/2026 |
| Credit Portability API - v1.1.0 - Conformance Suite | credit-portability_test-plan_v1-1 | 17 | 28/08/2026 |

# Configuration form

The fields each plan asks for, in the order the form presents them.

<details>
<summary>Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite - 10 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl<br>server.authorisationServerId |
| Client | client.org_jwks |
| Resource | resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.client_id<br>directory.keystore |

</details>

<details>
<summary>Credit Portability API - v1.1.0 - Conformance Suite - 17 fields</summary>

| Section | Fields |
|---|---|
| Server | server.discoveryUrl |
| Client | client.client_id<br>client.jwks<br>client.org_jwks |
| TLS certificates for client (used to make MTLS connections) | mtls.cert<br>mtls.key<br>mtls.ca |
| Resource | resource.consentId<br>resource.offersCounteroffer<br>resource.consentUrl<br>resource.brazilCpf<br>resource.brazilCnpj<br>consent.productType<br>resource.brazilOrganizationId |
| Directory | directory.discoveryUrl<br>directory.client_id<br>directory.keystore |

</details>

# Version history

When each version of a plan reached the suite. The date is the day the change entered it.

<details>
<summary>Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 30/06/2026 | - | Plan made available in the suite |
| 02/12/2026 | 1.1.0 | Version made available |

</details>

<details>
<summary>Credit Portability API - v1.1.0 - Conformance Suite</summary>

| Date | Version | What happened |
|---|---|---|
| 09/05/2025 | 1.0.0 | Plan made available in the suite (on this date the plan was called credit-portability_test-plan_v1-beta.1) |
| 26/05/2025 | 1.0.0-beta.2 | Version made available |
| 27/06/2025 | 1.0.0-beta.3 | Version made available |
| 04/08/2025 | 1.0.0-rc.1 | Version made available |
| 16/10/2025 | 1.0.0 | Version made available |
| 28/08/2026 | 1.1.0-rc.1 | Version made available |
| 14/10/2026 | 1.1.0 | Version made available |

</details>

# Test modules

<details>
<summary>Credit Portability API - v1.1.0 - Alphanumeric CNPJ - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| credit-portability_api_portability-payment_core_alphanumeric_cnpj_test-module_v1-1 | Checks a portability request whose proposing institution.companyCnpj is alphanumeric is accepted, and that GET /portabilities returns the proponent CNPJ in that form. |

</details>

<details>
<summary>Credit Portability API - v1.1.0 - Conformance Suite</summary>

| Test module | What it does |
|---|---|
| credit-portability_api_portability-payment_core_test-module_v1-1 | Runs an unsecured contract's portability through to PORTABILITY_COMPLETED once the proposing organization has paid the settlement. |
| credit-portability_api_portability-with_warranty_test-module_v1-1 | Checks a portability over a secured contract, one carrying a warranty on GET /contracts/{contractId}/warranties, reaches PORTABILITY_COMPLETED after the settlement payment. |
| credit-portability_api_core_test-module_v1-1 | Checks a portability request over an eligible contract with no warranty is accepted, with creditor, periodicity, term and amount taken from the original contract. |
| credit-portability_api_contract-term_test-module_v1-1 | Checks a proposal is accepted when the number of instalments offered is smaller than the term left on the original contract. |
| credit-portability_api_invalid-status_test-module_v1-1 | Checks a portability request over a contract already in a portability process is refused with EM_ANDAMENTO, and over an ineligible contract with CONTRATO_NAO_ELEGIVEL. |
| credit-portability_api_invalid-contract-terms_test-module_v1-1 | Checks a proposal is refused with CAMPO_INCONSISTENTE, PERIODICIDADE_INVALIDA, PRAZO_ACIMA_LIMITE or NAO_INFORMADO when it diverges from the original contract. |
| credit-portability_api_negative_test-module_v1-1 | Checks a portability request sent without the digital signature proof is refused with SEM_EVIDENCIA_ASSINATURA. |
| credit-portability_api_accepted-settlement_test-module_v1-1 | Checks a portability accepted by the creditor leaves RECEIVED and PENDING behind and settles into ACCEPTED_SETTLEMENT_IN_PROGRESS. |
| credit-portability_api_rejected-portability_test-module_v1-1 | Checks a portability the creditor turns down, after the customer accepts its counteroffer, ends REJECTED with reason RETENCAO_DO_CLIENTE. Skipped when Offers Counteroffer is False. |
| credit-portability_api_cancelled-portability_test-module_v1-1 | Checks the customer can cancel a portability just created, leaving it CANCELLED with reason CANCELADO_PELO_CLIENTE. |
| credit-portability_api_x-fapi_test-module_v1-1 | Checks every eligibility, portability, account data and payment endpoint refuses a missing or malformed x-fapi-interaction-id and echoes a valid one back. |
| credit-portability_api_expired-consent_test-module_v1-1 | Checks a portability request is refused with 401 when it carries a token from a consent that has expired and moved to REJECTED. |
| credit-portability_api_invalid-token_test-module_v1-1 | Checks each endpoint refuses the wrong grant type, client_credentials on eligibility and creation, authorisation_code on the proposing organization's endpoints. |
| credit-portability_api_invalid-consent_test-module_v1-1 | Checks eligibility and portability creation answer 403 to a token from a customer data consent, and the proposing organization's endpoints answer 403 to its client_credentials token. |
| credit-portability_api_portability-idempotency_test-module_v1-1 | Checks a repeated x-idempotency-key with the same payload returns the same accepted result, and with a changed payload is refused with ERRO_IDEMPOTENCIA. |
| credit-portability_api_portability-invalid-payment_test-module_v1-1 | Checks a settlement paid short of the outstanding balance takes the portability to PAYMENT_ISSUE once the creditor spots the discrepancy. |
| credit-portability_api_portability-patch-unhappy_test-module_v1-1 | Checks a cancellation is refused with 422 once the portability has reached ACCEPTED_SETTLEMENT_COMPLETED. |

</details>

# Spreadsheet

[CS-Personal-Credit-Portability-v1.1.0.xlsx](uploads/1b577844350c44e7fefe22865fbb3ad3/CS-Personal-Credit-Portability-v1.1.0.xlsx)

# Change history

<details>
<summary>2026 - 18 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 02/12/2026 | The alphanumeric CNPJ plan for this API, credit-portability_alphanumeric-cnpj_test-plan, moved here from the Alphanumeric CNPJ page. The suite now lists it under this product's profile. Its name and modules did not change. | No | [#2928](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2928) |
| 13/11/2026 | The module summaries were replaced with the text the Open Finance product team wrote for this version, in Portuguese and in English. What each module checks did not change. | No | - |
| 10/11/2026 | The module summaries were rewritten in markdown, so the step list in the spreadsheet reads as a list. No module was added or removed and no plan changed. | No | - |
| 06/11/2026 | The module summary is now published in Portuguese as well. The certification suite ships a pt-BR version of every summary from this date, and the English wording was corrected in the same change. What the module checks is unchanged. | No | - |
| 30/10/2026 | Why the rejected portability module can be skipped: it polls for ten minutes waiting for the REJECTED status, and an AS (brand) that does not offer a counteroffer has no way to reach it. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 30/10/2026 | The version 1.1.0 modules validate against the version 1.1.0 schemas rather than inheriting the version 1.0.0 ones. The same change moved the two FVP plans to v1.1.0, so the production tests and this plan now read the same schemas. | No | - |
| 30/10/2026 | The portability payload sends an alternative phone number for the customer contact when the one on the consent cannot be used. Every module of the plan is affected, since they share the step that builds the payload. | No | - |
| 30/10/2026 | The rejected portability module is gated on a new configuration field, Credit Portability - Offers Counteroffer, and it is REQUIRED: left blank the run errors. Set it to true to run the module, false to have it skipped, because offering a counteroffer is not something every AS (brand) does. | No | [#2913](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2913) |
| 15/10/2026 | This page took the v1.1.0 address, and the two retired addresses redirect here: the release-candidate one and the v1.0.0 page. | No | - |
| 14/10/2026 | The suite dropped the release-candidate suffix and version 1.0.0 left the suite, so v1.1.0 is the only personal credit portability plan available. | No | [#2897](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2897) |
| 16/09/2026 | A loan contract whose instalment periodicity Credit Portability does not accept is now skipped when the contract is chosen. The periodicity is checked against the Credit Portability enum, which now includes DIARIO, and when the only eligible contract has one it does not accept, the module fails before POST /portabilities. | No | [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876) |
| 11/09/2026 | The with-warranty module accepts any warranty type, where it previously required one specific type and refused a contract carrying another. | No | [#2874](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2874) |
| 07/09/2026 | The x-fapi module no longer requires PARAMETRO_INVALIDO in errors[].code for an invalid x-fapi-interaction-id. It requires an error body that follows ResponseErrorWithAbleAdditionalProperties. | No | [#2865](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2865) |
| 01/09/2026 | Identifiers and summaries were corrected across the negative and invalid status modules. | No | - |
| 30/08/2026 | Page restructured. It now carries the plans and modules read from the suite itself and a change history. Every change to any plan on this page is recorded here from this date. | No | - |
| 28/08/2026 | Release candidate 1 of v1.1.0 released, with seventeen modules covering the full status flow. | No | - |
| 30/06/2026 | The alphanumeric CNPJ plan for this API was released, together with the other five alphanumeric CNPJ plans, on the Alphanumeric CNPJ page. | No | - |
| 18/02/2026 | The OAS validators now check the format of the response body, not only its schema. | No | [#2548](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2548) |

</details>

<details>
<summary>2025 - 2 changes</summary>

| Date | What changed | Breaking | Issue |
|---|---|---|---|
| 09/05/2025 | The first credit portability plan was released, as v1.0.0-beta.1. | No | - |
| 09/05/2025 | The v1.0.0 plan was released. | No | - |

</details>

# Notes

- The contract type this version requires is named CREDITO_PESSOAL_SEM_CONSIGNACAO. Version 1.0.0 asked for CREDITO_PESSOAL_CLEAN, so test data prepared for it has to be changed before running this plan.

If a test exercises behaviour the specification does not define, or the specification itself is unclear, open a [GitLab issue](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues) so the engineering team can evaluate it.

*2 plans, 18 modules. Generated on 29/12/2026.*

<!-- assuretools:published 369a48f10e5c7 -->
