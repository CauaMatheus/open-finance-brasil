---
id: "2232517099"
titulo: "Optimised Journey - v1.0 - Automatic Payments API"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2232517099/Optimised+Journey+-+v1.0+-+Automatic+Payments+API"
atualizado: "2026-11-06"
versao_pagina: 5
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução imediata"
historico: false
---

# Optimised Journey - v1.0 - Automatic Payments API

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- **Plano de teste:** Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 – Open FVP
- **Módulo de teste:** fvp-optimised-journey_sweeping_payments-balances_test-module-v1

**Escopo de validação**

O teste garante que uma jornada otimizada, com consentimento de dados e consentimento de pagamentos automáticos (sweeping) vinculados, seja executada com sucesso e que o saldo da conta reflita o pagamento feito. Cria-se o consentimento de dados (POST /consents → 201) com as permissões do grupo de contas (ACCOUNTS_READ, ACCOUNTS_BALANCES_READ, RESOURCES_READ e ACCOUNTS_OVERDRAFT_LIMITS_READ) e journey.isLinked = true. Depois cria-se o consentimento recorrente de sweeping (POST /recurring-consents → 201), também com journey.isLinked = true e journey.linkId contendo o consentId de dados (URN). O GET /recurring-consents deve retornar AWAITING_AUTHORISATION. Os dois consentimentos são enviados juntos no PAR (201, request_uri) e autorizados em um único redirecionamento, que gera o authorization code. Em seguida, o GET /recurring-consents e o GET /consents devem retornar AUTHORISED, cada um com journey.isLinked = true e journey.linkId apontando para o outro consentimento, e do recorrente extrai-se o debtorAccount.number. Com o refresh_token, chama-se o GET /resources, que pode retornar 200 ou 202 (com 202, faz-se polling de até 5 minutos), até que retorne exatamente um recurso. Após renovar o token, o GET /accounts deve trazer um único accountId, e o GET /accounts/{accountId}/balances registra o availableAmount inicial. O pagamento é então iniciado (POST /recurring-payments, R$ 1,00, credor conforme a configuração do plano → 201) e acompanhado por polling até liquidar em ACSC. Cinco minutos depois da liquidação, um novo GET /balances deve mostrar o availableAmount reduzido em exatamente R$ 1,00, e o GET /overdraft-limits deve retornar 200. Ao final, revoga-se o consentimento recorrente (PATCH /recurring-consents/{recurringConsentId} → 200, status REVOKED).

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

**Conta credora (PF e PJ)**

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| Creditor Account ISPB | Código ISPB da instituição financeira credora. | Obrigatório | 99999004 |
| Creditor Account Issuer | Emissor da conta credora: agência da instituição credora. | Obrigatório | 0001 |
| Creditor Account Number | Número da conta credora. | Obrigatório | 11188222 |
| Creditor Account Type | Tipo da conta credora. | Obrigatório | SVGS |
| Creditor Account Name | Nome do titular da conta credora (recebedor). | Obrigatório | Empresa Exemplo S.A. |

**Sobre o campo accountType**: Indica o tipo de conta bancária utilizada pelo credor (recebedor). Este campo é obrigatório e deve ser consistente com os demais dados da conta (ISPB, agência, número).

**Valores Permitidos (conforme versão 2.2.1 da API do Open Finance Brasil):**

| **Valor** | **Descrição** |
|---|---|
| CACC | Conta Corrente |
| SVGS | Conta Poupança |
| TRAN | Conta de Pagamento Pré-Paga |

**Nota**: Contas salário (SLRY) não são permitidas nessa API.

**Modelo de Configuração FVP**

![image-20261106-002016.png](../../../../../../../assets/2233466881/image-20261106-002016.png)

**Modelo JSON**

```
{
    "description": "Pode ser deixado em branco",
    "server": {
        "authorisationServerId": "ID do Servidor de Autorização da instituição | Diretório Central"
    },
    "resource": {
        "creditorAccountIspb": "Código ISPB da instituição financeira credora.",
        "creditorAccountIssuer": "Código da agência da conta do recebedor.",
        "creditorAccountNumber": "Número da conta credora.",
        "creditorAccountAccountType": "Tipo da conta credora.",
        "creditorName": "Nome do titular da conta credora (recebedor).",
        "brazilCpf": "CPF utilizado durante a autenticação.",
        "brazilCnpj": "CNPJ utilizado durante a autenticação, caso o teste seja com um usuário pessoa jurídica."
    }
}
```
