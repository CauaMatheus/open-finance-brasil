---
id: "2065305740"
titulo: "Pagamentos v5 – Pix Agendado – Longa Duração"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305740/Pagamentos+v5+Pix+Agendado+Longa+Dura+o"
atualizado: "2026-11-06"
versao_pagina: 3
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução agendada – Longa Duração"
historico: false
---

# Pagamentos v5 – Pix Agendado – Longa Duração

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- **Plano de teste:** Payments API – v5.0.0 – Scheduling – Restricted FVP
- **Módulos de teste:**

  - **1º Módulo:** payments_api_scheduled-pix-verification_1-2_test-module_v5
  - **2º Módulo:** payments_api_scheduled-pix-verification_2-2_test-module_v5

**Escopo de validação**

- 1º Módulo

  - Agenda dois pagamentos e armazena os dados necessários para a verificação posterior.
    Cria-se o consentimento via POST /consents com schedule.daily de quantidade 2, startDate em D+1 e valor de R$ 1,00, retornando 201; após a autorização do usuário (redirect), o GET /consents retorna 200 em AUTHORISED. Em seguida, um POST /payments agenda os dois pagamentos (R$ 1,00 cada, com o endToEndId apropriado) para D+1 e D+2; após polling em GET /payments/{paymentId} (RCVD/ACCP) sobre o último pagamento criado, o GET /payments dos dois retorna 200 com status SCHD em ambos. Ao final, a Segunda Etapa é agendada para D+3 às 05:00 (BRT), persistindo-se consentId, os paymentId e o refreshToken.
- 2º Módulo

  - Confirma que os pagamentos agendados foram executados com sucesso. Executada automaticamente em D+3 às 05:00 (BRT), recuperando os dados armazenados na Primeira Etapa. Com os paymentId persistidos e um token client_credentials, o GET /payments/{paymentId} dos dois pagamentos retorna 200, com status ACSC e data anterior à atual para ambos.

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
| Creditor Account Issuer | Código da agência da conta do recebedor. | Obrigatório | 0001 |
| Creditor Account Number | Número da conta credora. | Obrigatório | 11188222 |
| Creditor Account Type | Tipo da conta credora. | Obrigatório | SVGS |
| Creditor Account Name | Nome do titular da conta credora (recebedor). | Obrigatório | Empresa Exemplo S.A. |
| Creditor Account CPF/CNPJ | CPF ou CNPJ do titular da conta credora (recebedor) | Obrigatório | 50685362006773 |
| Creditor Account Proxy | Proxy (chave Pix) do recebedor. | Obrigatório | 12345678901 |

**Sobre o campo accountType**: Indica o tipo de conta bancária utilizada pelo credor (recebedor). Este campo é obrigatório e deve ser consistente com os demais dados da conta (ISPB, agência, número).

**Valores Permitidos:**

| **Valor** | **Descrição** |
|---|---|
| CACC | Conta Corrente |
| SVGS | Conta Poupança |
| TRAN | Conta de Pagamento Pré-Paga |

**Modelo de Configuração FVP**

![att_0_for_2065236540.png](../../../../../../../assets/2065305740/att_0_for_2065236540.png)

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
        "creditorCpfCnpj": "CPF ou CNPJ do titular da conta credora (recebedor) ",
        "creditorProxy": "Proxy (chave Pix) do recebedor.",
        "brazilCpf": "CPF utilizado durante a autenticação.",
        "brazilCnpj": "CNPJ utilizado durante a autenticação, caso o teste seja com um usuário pessoa jurídica."
    }
}
```
