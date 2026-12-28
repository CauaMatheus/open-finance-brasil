---
id: "2065305812"
titulo: "Portabilidade de Crédito - Crédito Pessoal sem Consignação – Testes de Longa Duração"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305812/Portabilidade+de+Cr+dito+-+Cr+dito+Pessoal+sem+Consigna+o+Testes+de+Longa+Dura+o"
atualizado: "2026-11-03"
versao_pagina: 5
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução agendada – Longa Duração"
historico: false
---

# Portabilidade de Crédito - Crédito Pessoal sem Consignação – Testes de Longa Duração

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- Plano de teste: Credit Portability API – v1.1.0 - Personal Scheduling – Restricted FVP
- **Módulos de teste:**

  - **1º Módulo:** credit-portability_api_accepted_settlement_1-3_test-module_v1-1
  - **2º Módulo:** credit-portability_api_accepted_settlement_2-3_test-module_v1-1
  - **3º Módulo**: credit-portability_api_accepted_settlement_3-3_test-module_v1-1

**Escopo de validação**

- **1º Módulo**

  - **Garante que a solicitação de portabilidade alcança o status RECEIVED e armazena os dados para o teste de verificação. Pré-condição:** o usuário deve ter ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com concurrent-management DISPONIVEL e isEligible = TRUE.

    Cria-se o consentimento via POST /consents com o grupo de Operações de Crédito, retornando 201 em AWAITING_AUTHORISATION; após a autorização (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED e o GET /resources retorna 200 ou 202 (neste caso, polling de até 5 minutos até 200). O teste então descobre o contrato: o GET de contratos de empréstimo (200) retorna os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]; para cada contractId, o GET /contracts/{contractId}/warranties (200) é chamado e são mantidos apenas os contratos sem garantia; em seguida, o GET /credit-operations/{contractId}/portability-eligibility é chamado até encontrar um com status DISPONIVEL e isEligible = TRUE (ou retorna estado de aviso). Do contrato selecionado, coletam-se instalmentPeriodicity (GET /contracts/{contractId}) [2], dueInstalments (scheduled-instalments) [3] e contractOutstandingBalance (payments) [4], todos com retorno 200. Com esses dados, o POST /portabilities é enviado com creditor.companyCnpj = [1], instalmentPeriodicity = [2], proposedContract.totalNumberOfInstalments = [3] e contractAmount = [4], retornando 202; o GET /portabilities/{portabilityId} retorna 200 com data.status = RECEIVED. Ao final, o teste credit-portability_api_accepted_settlement_2-3_test-module_v1-1 é agendado para D+1 (próximo dia útil) às 10:10 (BRT), persistindo-se consentId, contractId, portabilityId, clientId, refresh_token e countIteration[1] = 0.
- **2º Módulo**

  - **Garante que a solicitação alcança ACCEPTED_SETTLEMENT_IN_PROGRESS e, então, cancela a portabilidade. Executada a partir dos dados armazenados.**

    O GET /portabilities/{portabilityId} retorna 200 com data.status igual a PENDING ou ACCEPTED_SETTLEMENT_IN_PROGRESS. Se PENDING, verifica-se countIteration[1] < 2 e reagenda-se a própria Segunda Etapa (credit-portability_api_accepted_settlement_2-3_test-module_v1-1) para D+1 (próximo dia útil), persistindo-se consentId, contractId, portabilityId, clientId, refresh_token e countIteration[1] + 1. Se ACCEPTED_SETTLEMENT_IN_PROGRESS, verifica-se countIteration[1] < 3 e prossegue-se ao cancelamento: o PATCH /portabilities/{portabilityId}/cancel (com rejectedBy = USUARIO e reason.type = CANCELADO_PELO_CLIENTE) retorna 200, e um novo GET /portabilities/{portabilityId} confirma 200 com status CANCELLED e statusReason.reasonType = CANCELADO_PELO_CLIENTE. A Terceira Etapa (credit-portability_api_accepted_settlement_3-3_test-module_v1-1) é então agendada para D+1 às 00:01 (BRT), persistindo-se consentId, contractId, portabilityId, clientId e refresh_token.
- **3º Módulo**

  - **Garante que o contrato retorna ao status DISPONIVEL. Executada a partir dos dados armazenados.**

    O GET /credit-operations/{contractId}/portability-eligibility retorna 200 com data.portability.status = DISPONIVEL e data.portability.isEligible = TRUE. Por fim, o DELETE /consents/{consentId} retorna 204.

- **Módulos de teste:**

  - **1º Módulo:** credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1
  - **2º Módulo:** credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1
  - **3º Módulo**: credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1

- **1º Módulo**

  - **Garante que a solicitação de portabilidade alcança o status RECEIVED e armazena os dados para o teste de verificação. Pré-condição:** o usuário deve ter ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO com garantia, com concurrent-management DISPONIVEL e isEligible = TRUE.

    Cria-se o consentimento via POST /consents com o grupo de Operações de Crédito, retornando 201 em AWAITING_AUTHORISATION; após a autorização (redirect), o GET /consents/{consentId} retorna 200 em AUTHORISED e o GET /resources retorna 200 ou 202 (neste caso, polling de até 5 minutos até 200). O teste então descobre o contrato: o GET de contratos de empréstimo (200) retorna os contractId com productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO e o companyCnpj [1]; para cada contractId, o GET /contracts/{contractId}/warranties (200) é chamado e são mantidos apenas os contratos com garantia, validando-se que existe ao menos um; em seguida, o GET /credit-operations/{contractId}/portability-eligibility é chamado até encontrar um com status DISPONIVEL e isEligible = TRUE (ou retorna estado de aviso). Do contrato selecionado, coletam-se instalmentPeriodicity (GET /contracts/{contractId}) [2], dueInstalments (scheduled-instalments) [3] e contractOutstandingBalance (payments) [4], todos com retorno 200. Com esses dados, o POST /portabilities é enviado com creditor.companyCnpj = [1], instalmentPeriodicity = [2], proposedContract.totalNumberOfInstalments = [3] e contractAmount = [4], retornando 202; o GET /portabilities/{portabilityId} retorna 200 com data.status = RECEIVED. Ao final, a Segunda Etapa (credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1) é agendada para D+1 (próximo dia útil) às 10:10 (BRT), persistindo-se consentId, contractId, portabilityId, clientId, refresh_token e countIteration[1] = 0.
- **2º Módulo**

  - **Garante que a solicitação alcança ACCEPTED_SETTLEMENT_IN_PROGRESS e, então, cancela a portabilidade. Executada a partir dos dados armazenados.**

    O GET /portabilities/{portabilityId} retorna 200 com data.status igual a PENDING ou ACCEPTED_SETTLEMENT_IN_PROGRESS. Se PENDING, verifica-se countIteration[1] < 2 e reagenda-se a própria Segunda Etapa (credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1) para D+1 (próximo dia útil), persistindo-se consentId, contractId, portabilityId, clientId, refresh_token e countIteration[1] + 1. Se ACCEPTED_SETTLEMENT_IN_PROGRESS, verifica-se countIteration[1] < 3 e prossegue-se ao cancelamento: o PATCH /portabilities/{portabilityId}/cancel (com rejectedBy = USUARIO e reason.type = CANCELADO_PELO_CLIENTE) retorna 200, e um novo GET /portabilities/{portabilityId} confirma 200 com status CANCELLED e statusReason.reasonType = CANCELADO_PELO_CLIENTE. A Terceira Etapa (credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1) é então agendada para D+1 às 00:01 (BRT), persistindo-se consentId, contractId, portabilityId, clientId e refresh_token.

    O fluxo é o mesmo do módulo sem garantia. Só mudam os nomes dos módulos agendados, que agora são os de with_warranty.

- **3° Módulo**

  - **Garante que o contrato retorna ao status DISPONIVEL. Executada a partir dos dados armazenados.**

    O GET /credit-operations/{contractId}/portability-eligibility retorna 200 com data.portability.status = DISPONIVEL e data.portability.isEligible = TRUE. Por fim, o DELETE /consents/{consentId} retorna 204.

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

![att_0_for_2065040035.png](../../../../../../../assets/2065305812/att_0_for_2065040035.png)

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
