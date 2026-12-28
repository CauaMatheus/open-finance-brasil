---
id: "2065305609"
titulo: "Portabilidade de Crédito - Crédito Pessoal sem Consignação"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305609/Portabilidade+de+Cr+dito+-+Cr+dito+Pessoal+sem+Consigna+o"
atualizado: "2026-11-03"
versao_pagina: 8
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução imediata"
historico: false
---

# Portabilidade de Crédito - Crédito Pessoal sem Consignação

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- **Plano de teste:** Credit Portability API – v1.1.0 - Personal – Open FVP
- **Módulo de teste:** fvp-credit-portability_api_received-portability_test-module_v1-1

**Escopo de validação**

**Valida que uma solicitação de portabilidade de crédito alcança o status RECEIVED. Pré-condição:** o usuário deve possuir ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com elegibilidade de portabilidade DISPONIVEL e isEligible = TRUE.

O fluxo inicia com um POST /consents com o grupo de permissões de Operações de Crédito, retornando 201 com status AWAITING_AUTHORISATION; após a autorização do usuário (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED. Em seguida, o GET /resources retorna 200 ou 202 (neste caso, com polling de até 5 minutos até 200). O teste então descobre e valida o contrato: o GET de contratos de empréstimo retorna 200 e recupera os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]; para cada contractId, o GET /contracts/{contractId}/warranties (200) é chamado e são mantidos apenas os contratos sem garantia; em seguida, o GET /credit-operations/{contractId}/portability-eligibility é chamado até encontrar um com status DISPONIVEL e isEligible = TRUE (ou retorna estado de aviso). Do contrato selecionado, o GET /contracts/{contractId} retorna 200, valida-se que interestRates contém ao menos uma entrada com taxType = NOMINAL e taxPeriodicity = AA e ao menos uma com taxType = EFETIVA e taxPeriodicity = AA, e coleta-se a instalmentPeriodicity [2]; coletam-se ainda, via GET, os dueInstalments (scheduled-instalments) [3] e o contractOutstandingBalance (payments) [4].

Com esses dados, o POST /portabilities é enviado com creditor.companyCnpj = [1], instalmentPeriodicity = [2], proposedContract.totalNumberOfInstalments = [3] e contractAmount = [4], retornando 202. O GET /portabilities/{portabilityId} retorna 200 com data.status = RECEIVED. Em seguida, o PATCH /portabilities/{portabilityId}/cancel (com rejectedBy = USUARIO e reason.type = CANCELADO_PELO_CLIENTE) retorna 200, e um novo GET /portabilities/{portabilityId} confirma 200 com status CANCELLED e statusReason.reasonType = CANCELADO_PELO_CLIENTE. Por fim, o DELETE /consents/{consentId} retorna 204.

- **Módulo de teste:** fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1

**Escopo de validação**:

**Garante que a solicitação de portabilidade é rejeitada quando os dados enviados divergem do contrato original. Pré-condição:** o usuário deve possuir ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com elegibilidade de portabilidade DISPONIVEL e isEligible = TRUE.

O fluxo inicia com um POST /consents com o grupo de permissões de Operações de Crédito, retornando 201 com status AWAITING_AUTHORISATION; após a autorização do usuário (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED. O teste então descobre e valida o contrato: o GET de contratos de empréstimo retorna 200 e recupera os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]; para cada contractId, o GET /contracts/{contractId}/warranties (200) é chamado e são mantidos apenas os contratos sem garantia; em seguida, o GET /credit-operations/{contractId}/portability-eligibility é chamado até encontrar um com status DISPONIVEL e isEligible = TRUE (ou retorna estado de aviso). Do contrato selecionado, o GET /contracts/{contractId} retorna 200, valida-se que interestRates contém ao menos uma entrada com taxType = NOMINAL e taxPeriodicity = AA e ao menos uma com taxType = EFETIVA e taxPeriodicity = AA, e coleta-se a instalmentPeriodicity [2]; coletam-se ainda, via GET, os dueInstalments (scheduled-instalments) [3] e o contractOutstandingBalance (payments) [4].

Com esses dados, o POST /portabilities é enviado em quatro cenários. Em cada um, apenas um campo diverge do contrato original e os demais seguem [1] a [4]. Todos devem retornar 422:

1. creditor.companyCnpj diferente de [1] retorna o código CAMPO_INCONSISTENTE;
2. instalmentPeriodicity diferente de [2] retorna PERIODICIDADE_INVALIDA;
3. proposedContract.totalNumberOfInstalments maior que [3] retorna PRAZO_ACIMA_LIMITE;
4. contractAmount maior que [4] retorna NAO_INFORMADO.

- **Módulo de teste:** fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1

**Escopo de validação**:

**Valida que uma solicitação de portabilidade de crédito alcança o status RECEIVED. Pré-condição:** o usuário deve possuir ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com garantia vinculada, com elegibilidade de portabilidade DISPONIVEL e isEligible = TRUE.

O fluxo inicia com um POST /consents com o grupo de permissões de Operações de Crédito, retornando 201 com status AWAITING_AUTHORISATION; após a autorização do usuário (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED. Em seguida, o GET /resources retorna 200 ou 202 (neste caso, com polling de até 5 minutos até 200). O teste então descobre e valida o contrato: o GET de contratos de empréstimo retorna 200 e recupera os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]; para cada contractId, o GET /contracts/{contractId}/warranties (200) é chamado e são mantidos apenas os contratos com garantia vinculada; em seguida, o GET /credit-operations/{contractId}/portability-eligibility é chamado até encontrar um com status DISPONIVEL e isEligible = TRUE (ou retorna estado de aviso). Do contrato selecionado, o GET /contracts/{contractId} retorna 200, valida-se que interestRates contém ao menos uma entrada com taxType = NOMINAL e taxPeriodicity = AA e ao menos uma com taxType = EFETIVA e taxPeriodicity = AA, e coleta-se a instalmentPeriodicity [2]; coletam-se ainda, via GET, os dueInstalments (scheduled-instalments) [3] e o contractOutstandingBalance (payments) [4].

Com esses dados, o POST /portabilities é enviado com creditor.companyCnpj = [1], instalmentPeriodicity = [2], proposedContract.totalNumberOfInstalments = [3] e contractAmount = [4], retornando 202. O GET /portabilities/{portabilityId} retorna 200 com data.status = RECEIVED. Em seguida, o PATCH /portabilities/{portabilityId}/cancel (com rejectedBy = USUARIO e reason.type = CANCELADO_PELO_CLIENTE) retorna 200, e um novo GET /portabilities/{portabilityId} confirma 200 com status CANCELLED e statusReason.reasonType = CANCELADO_PELO_CLIENTE. Por fim, o DELETE /consents/{consentId} retorna 204.

- **Módulo de teste:** fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1

**Escopo de validação**:

**Garante que o x-fapi-interaction-id é obrigatório em todos os endpoints, que os endpoints de portabilidade não aceitam token com grant type incorreto e que o POST /portabilities não aceita um x-idempotency-key já utilizado.**

O fluxo inicia com um POST /consents com o grupo de permissões de Operações de Crédito, retornando 201 com status AWAITING_AUTHORISATION; após a autorização do usuário (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED.

No GET /credit-operations/{contractId}/portability-eligibility, o GET de contratos de empréstimo retorna 200 e recupera os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]. As chamadas sem x-fapi-interaction-id ou com valor inválido retornam 400, e a chamada com token client_credentials retorna 401 ou 403. Com o grant authorization_code, o endpoint é chamado para cada contractId até encontrar um com status DISPONIVEL e isEligible = TRUE. Do contrato selecionado, coletam-se, via GET, a instalmentPeriodicity [2], os dueInstalments (scheduled-instalments) [3] e o contractOutstandingBalance (payments) [4].

No POST /portabilities, as chamadas sem x-fapi-interaction-id ou com valor inválido retornam 400. O envio com institution.creditor.companyCnpj = [1], proposing.creditor.companyCnpj = CNPJ da FVP, instalmentPeriodicity = [2], proposedContract.totalNumberOfInstalments = [3] e contractAmount = [4] retorna 401 ou 403 com token client_credentials. Com x-fapi-interaction-id e grant type válidos, o mesmo envio retorna 202, e valida-se que o x-fapi-interaction-id devolvido é o mesmo enviado. Uma nova chamada com o mesmo idempotency key e payload diferente retorna 422 com o código ERRO_IDEMPOTENCIA. No GET /portabilities/{portabilityId} e no PATCH /portabilities/{portabilityId}/cancel, as chamadas sem x-fapi-interaction-id ou com valor inválido retornam 400, e as chamadas com token authorization_code retornam 401 ou 403.

No GET /portabilities/{portabilityId}/account-data, a chamada com token authorization_code retorna 401 ou 403, e as chamadas sem x-fapi-interaction-id ou com valor inválido retornam 400.

Por fim, o PATCH /portabilities/{portabilityId}/cancel (com rejectedBy = USUARIO e reason.type = CANCELADO_PELO_CLIENTE) retorna 200, e um novo GET /portabilities/{portabilityId} confirma 200 com status CANCELLED e statusReason.reasonType = CANCELADO_PELO_CLIENTE. O DELETE /consents/{consentId} retorna 204.

**Preenchimento de Campos**

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| authorizationServerId | ID do Authorization Server da instituição no Diretório. | Obrigatório | 770f6211-dbd4-4c84-b6b1-9104b4a99359 |

**Segmento Pessoa Física (PF)**

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| brazilCpf | CPF utilizado durante a autenticação. | Obrigatório | 76109277673 |

**Segmento Pessoa Jurídica (PJ)**

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| brazilCpf | CPF utilizado durante a autenticação. | Obrigatório | 76109277673 |
| brazilCnpj | CNPJ utilizado durante a autenticação, caso o teste seja com um usuário pessoa jurídica. | Obrigatório | 82799716000165 |

**Modelo de Configuração FVP**

![att_0_for_2065039903.png](../../../../../../../assets/2065305609/att_0_for_2065039903.png)

**Modelo JSON**

```
{
    "description": "Pode ser deixado em branco",
    "server": {
        "authorisationServerId": "ID do Servidor de Autorização da instituição | Diretório Central"
    },
    "resource": {
        "brazilCpf": "CPF utilizado durante a autenticação.",
        "brazilCnpj": "CNPJ utilizado durante a autenticação, caso o teste seja com um usuário pessoa jurídica."
    }
}
```
