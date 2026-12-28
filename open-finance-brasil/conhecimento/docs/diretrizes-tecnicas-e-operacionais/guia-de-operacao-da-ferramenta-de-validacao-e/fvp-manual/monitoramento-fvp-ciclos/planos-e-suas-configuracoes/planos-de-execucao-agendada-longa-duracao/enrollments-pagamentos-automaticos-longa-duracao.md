---
id: "2065305716"
titulo: "Enrollments + Pagamentos Automaticos - Longa Duração"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305716/Enrollments+Pagamentos+Automaticos+-+Longa+Dura+o"
atualizado: "2026-10-08"
versao_pagina: 3
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção > FVP Manual > Monitoramento FVP - Ciclos > Planos e suas configurações > Planos de execução agendada – Longa Duração"
historico: false
---

# Enrollments + Pagamentos Automaticos - Longa Duração

*Para as devidas instruções de acesso e configurações iniciais da ferramenta, é recomendado que sejam seguidas as etapas presentes no Guia de Operação da FVP, na etapa “*[*Pré-requisitos e configurações para execução*](../../../pre-requisitos-e-configuracoes-para-execucao.md)*”;*

A ferramenta pode ser acessada no link: <https://web.fvp.directory.openbankingbrasil.org.br/>

- **Plano de teste:** Enrollments API – v2.2.0 - Automatic Payments Scheduling – Restricted FVP
- **Módulos de teste:**

  - **1º Módulo:** enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-2
  - **2º Módulo:** enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-2

O Pix Automático foi desenvolvido para pagamentos destinados a pessoas jurídicas (empresas). A conta a ser creditada deve ser corporativa (CNPJ). Pagamentos para pessoas físicas não são suportados.

**Escopo de validação**

- 1º Módulo

  - Agenda um pagamento recorrente pela Jornada Sem Redirecionamento e armazena os dados para a verificação posterior. Cria-se o consentimento recorrente (SEMANAL, início D+1, expiração D+180, isRetryAccepted = FALSE, sem firstPayment), que é autorizado pela JSR — assinando o challenge do sign-options com a chave privada — chegando a AUTHORISED. Por fim, agenda-se um pagamento de R$ 1,00 para D+2, que fica com status SCHD. O recurringConsentId, o enrollmentId e os tokens ficam persistidos para uso na Segunda Etapa.
- 2º Módulo

  - Executada automaticamente em D+3 (um dia após a data agendada, D+2), recuperando as informações armazenadas na Primeira Etapa. Com os dados persistidos, valida-se o consentimento (AUTHORISED, isRetryAccepted = FALSE, sem firstPayment) e o pagamento único, que deve estar em ACSC com data anterior à atual. Ao final, revogam-se o consentimento e o enrollment (PATCH → 204).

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

**Debtor (PF e PJ)**

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| contractDebtorName | Nome do cliente devedor do contrato. | Obrigatório | João Silva |
| contractDebtorIdentification | CPF ou CNPJ do cliente devedor do contrato. | Obrigatório | 76109277673 |

**Conta credora (PF e PJ)**

Importante: A conta recebedora deve, obrigatoriamente, pertencer a uma pessoa jurídica (CNPJ). Contas de pessoas físicas (CPF) não são válidas para fluxos de Pix Automático.

| **Campo** | **Descrição** | **Obrigatoriedade** | **Exemplo** |
|---|---|---|---|
| Contract Debtor Name | Nome do titular da conta Debtor. | Obrigatório | João da Silva |
| Contract Debtor Identification | CPF ou CNPJ do titular da conta Debtor. | Obrigatório | 001000200312 |
| Creditor Account ISP | Código ISPB da instituição financeira credora. | Obrigatório | 99999004 |
| Creditor Account Issuer | Código da agência da conta do recebedor. | Obrigatório | 0001 |
| Creditor Account Number | Número da conta credora. | Obrigatório | 11188222 |
| Creditor Account Type | Tipo da conta credora. | Obrigatório | SVGS |
| Creditor Account Name | Nome do titular da conta credora (recebedor). | Obrigatório | Empresa Exemplo S.A. |
| Creditor Account CPF/CNPJ | CNPJ do titular da conta credora (recebedor) | Obrigatório | 50685362006773 |

Sobre o campo **accountType**: Indica o tipo de conta bancária utilizada pelo credor (recebedor). Este campo é obrigatório e deve ser consistente com os demais dados da conta (ISPB, agência, número).

**Valores Permitidos (conforme versão 2.2.0 da API):**

| **Valor** | **Descrição** |
|---|---|
| CACC | Conta Corrente |
| SVGS | Conta Poupança |
| TRAN | Conta de Pagamento Pré-Paga |

***Nota**: Contas salário (SLRY) não são permitidas nessa API.*

**Modelo de Configuração FVP**

![2.png](../../../../../../../assets/2065305716/2.png)

**Modelo JSON**

```
{
    "description": "Pode ser deixado em branco",
    "server": {
        "authorisationServerId": "ID do Servidor de Autorização da instituição | Diretório Central"
    },
    "resource": {
        "contractDebtorName": "Nome do titular da conta Debtor",
        "contractDebtorIdentification": "CPF ou CNPJ do titular da conta Debtor.",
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
