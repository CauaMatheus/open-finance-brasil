---
id: "2065305633"
titulo: "Enrollments - Jornada Sem Redirecionamento"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305633/Enrollments+-+Jornada+Sem+Redirecionamento"
atualizado: "2026-11-06"
versao_pagina: 4
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução imediata"
historico: false
---

# Enrollments - Jornada Sem Redirecionamento

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- **Plano de teste:** Enrollments API – v2.2.0 - Payments – Open FVP
- **Módulo de teste:** fvp-enrollments_api_payments-core_open_test-module_v2-2

**Escopo de validação**

O teste garante que um pagamento sem redirecionamento alcance o estado aceito (ACSC). A partir de um SSA do Diretório, extrai-se a primeira URI de software_origin_uris e executa-se uma jornada completa de enrollment, guardando o enrollmentId e o refresh_token (escopo nrp-consents); o GET /enrollments deve retornar 200, status AUTHORISED e dailyLimit/transactionLimit de R$ 1,00. Cria-se o consentimento (POST /consents, R$ 0,50), que é autorizado pela JSR — assinando o challenge do sign-options com a chave privada e enviando userHandle vazio —, com o GET /consents confirmando AUTHORISED. Em seguida, o pagamento é iniciado (POST /payments, FIDO_FLOW, R$ 0,50) e acompanhado por polling enquanto o status for RCVD, ACCP ou ACPD, até liquidar em ACSC. Ao final, revoga-se o enrollment (PATCH /enrollments/{enrollmentId} → 204)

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
| Debtor Account ISPB | Código ISPB da instituição financeira Debtor. | Obrigatório | 99999222 |
| Debtor Account Issuer | Código da agência da conta do Debtor. | Obrigatório | 0001 |
| Debtor Account Number | Número da conta Debtor. | Obrigatório | 11188111 |
| Debtor Account Type | Tipo da conta Debtor. | Obrigatório | SVGS |
| Creditor Account ISPB | Código ISPB da instituição financeira credora. | Obrigatório | 99999004 |
| Creditor Account Issuer | Emissor da conta credora: agência da instituição credora. | Obrigatório | 0001 |
| Creditor Account Number | Número da conta credora. | Obrigatório | 11188222 |
| Creditor Account Type | Tipo da conta credora. | Obrigatório | SVGS |
| Creditor Account Name | Nome do titular da conta credora (recebedor). | Obrigatório | Empresa Exemplo S.A. |
| Creditor Account CPF/CNPJ | CPF ou CNPJ do titular da conta credora (recebedor) | Obrigatório | 50685362006773 |

**Sobre o campo accountType**: Indica o tipo de conta bancária utilizada pelo credor (recebedor). Este campo é obrigatório e deve ser consistente com os demais dados da conta (ISPB, agência, número).

**Valores Permitidos (conforme versão 2.2.0 da API do Open Finance Brasil):**

| **Valor** | **Descrição** |
|---|---|
| CACC | Conta Corrente |
| SVGS | Conta Poupança |
| TRAN | Conta de Pagamento Pré-Paga |

**Modelo de Configuração FVP**

![1.png](../../../../../../../assets/2233466881/1.png)

**Modelo JSON**

```
{
    "description": "Pode ser deixado em branco",
    "server": {
        "authorisationServerId": "ID do Servidor de Autorização da instituição | Diretório Central"
    },
    "resource": {
        "debtorAccountIspb": "Código ISPB da instituição financeira Debtor.",
        "debtorAccountIssuer": "Código da agência da conta do Debtor.",
        "debtorAccountNumber": "Número da conta Debtor.",
        "debtorAccountType": "Tipo da conta Debtor.",
        "creditorAccountIspb": "Código ISPB da instituição financeira credora.",
        "creditorAccountIssuer": "Código da agência da conta do recebedor.",
        "creditorAccountNumber": "Número da conta credora.",
        "creditorAccountAccountType": "Tipo da conta credora.",
        "creditorName": "Nome do titular da conta credora (recebedor).",
        "creditorCpfCnpj": "CPF ou CNPJ do titular da conta credora (recebedor).",
        "brazilCpf": "CPF utilizado durante a autenticação.",
        "brazilCnpj": "CNPJ utilizado durante a autenticação, caso o teste seja com um usuário pessoa jurídica."
    }
}
```
