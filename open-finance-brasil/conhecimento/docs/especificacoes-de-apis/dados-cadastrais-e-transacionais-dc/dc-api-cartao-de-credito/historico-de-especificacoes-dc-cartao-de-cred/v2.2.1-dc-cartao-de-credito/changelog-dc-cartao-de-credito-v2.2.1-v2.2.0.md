---
id: "310608068"
titulo: "Changelog - [DC] Cartão de Crédito - v2.2.1 - v2.2.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/310608068/Changelog+-+DC+Cart+o+de+Cr+dito+-+v2.2.1+-+v2.2.0"
atualizado: "2024-02-26"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.2.1 - [DC] Cartão de Crédito"
historico: true
---

# Changelog - [DC] Cartão de Crédito - v2.2.1 - v2.2.0

[Changelog - [DC] Cartão …](changelog-dc-cartao-de-credito-v2.2.1-v2.2.0.md)

## Alteração na parte de orientações dentro do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /info | Alterado - "description" | Alteração | API de contas de pagamento pós-pagas do Open Finance Brasil – Fase 2.<br>API que retorna informações de contas de pagamento pós-paga mantidas nas instituições transmissoras por seus clientes, incluindo dados como denominação, produto, bandeira, limites de crédito, informações sobre transações de pagamento efetuadas e faturas.<br>Não possui segregação entre pessoa natural e pessoa jurídica.\<br>Requer consentimento do cliente para todos os `endpoints`.<br># Orientações<br>A `Role`  do diretório de participantes relacionada à presente API é a `DADOS`.\<br>Para todos os `endpoints` desta API é previsto o envio de um `token` através do header `Authorization`.\<br>Este token deverá estar relacionado ao consentimento (`consentId`) mantido na instituição transmissora dos dados, o qual permitirá a pesquisa e retorno, na API em questão, dos<br>dados relacionados ao `consentId` específico relacionado.\<br>Os dados serão devolvidos na consulta desde que o `consentId` relacionado corresponda a um consentimento válido e com o status `AUTHORISED`.\<br>É também necessário que o recurso em questão (conta, contrato, etc) esteja disponível na instituição transmissora (ou seja, sem boqueios de qualquer natureza e com todas as autorizações/consentimentos já autorizados).\<br>Além disso as `permissions` necessárias deverão ter sido solicitadas quando da criação do consentimento relacionado (`consentId`).\<br>Relacionamos a seguir as `permissions` necessárias para a consulta de dados em cada `endpoint` da presente API.\<br>### `/accounts/{creditCardAccountId}/bills`<br>- description:<br>- Só deve ser informada uma fatura já fechada.<br>- Qualquer pagamento deve ser contado para a última fatura fechada.<br>### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`<br>- description:<br>- A lista a retornar se refere a transações após base 2/clearing/conciliado<br>### `/accounts/{creditCardAccountId}/transactions`<br>- description:<br>- A lista a retornar se refere a transações após base 2/clearing/conciliado<br>## Permissions necessárias para a API Credit-cards-accounts<br>Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:<br>### `/accounts`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_READ**<br>### `/accounts/{creditCardAccountId}`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_READ**<br>### `/accounts/{creditCardAccountId}/bills`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_BILLS_READ**<br>### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ**<br>### `/accounts/{creditCardAccountId}/limits`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_LIMITS_READ**<br>### `/accounts/{creditCardAccountId}/transactions`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**<br>### `/accounts/{creditCardAccountId}/transactions-current`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**<br>## Data de imutabilidade por tipo de transação<br>O identificador de transações de cartão de crédito é de envio obrigatório no Open Finance Brasil. De acordo com o tipo da transação deve haver o envio de um identificador único, estável e imutável, conforme tabela abaixo.<br>`<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| Tipo de Transação \| Data da Obrigatoriedade \| Data da Imutabilidade \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| PAGAMENTO         \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| TARIFA            \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| OPERACOES_CRED    \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| ESTORNO           \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| CASHBACK          \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| OUTROS            \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>` | API de contas de pagamento pós-pagas do Open Finance Brasil – Fase 2.<br>API que retorna informações de contas de pagamento pós-paga mantidas nas instituições transmissoras por seus clientes, incluindo dados como denominação, produto, bandeira, limites de crédito, informações sobre transações de pagamento efetuadas e faturas.<br>Não possui segregação entre pessoa natural e pessoa jurídica.\<br>Requer consentimento do cliente para todos os `endpoints`.<br># Orientações<br>A `Role`  do diretório de participantes relacionada à presente API é a `DADOS`.\<br>Para todos os `endpoints` desta API é previsto o envio de um `token` através do header `Authorization`.\<br>Este token deverá estar relacionado ao consentimento (`consentId`) mantido na instituição transmissora dos dados, o qual permitirá a pesquisa e retorno, na API em questão, dos<br>dados relacionados ao `consentId` específico relacionado.\<br>Os dados serão devolvidos na consulta desde que o `consentId` relacionado corresponda a um consentimento válido e com o status `AUTHORISED`.\<br>É também necessário que o recurso em questão (conta, contrato, etc) esteja disponível na instituição transmissora (ou seja, sem boqueios de qualquer natureza e com todas as autorizações/consentimentos já autorizados).\<br>Além disso as `permissions` necessárias deverão ter sido solicitadas quando da criação do consentimento relacionado (`consentId`).\<br>Relacionamos a seguir as `permissions` necessárias para a consulta de dados em cada `endpoint` da presente API.\<br>### `/accounts/{creditCardAccountId}/bills`<br>- description:<br>- Só deve ser informada uma fatura já fechada.<br>- Qualquer pagamento deve ser contado para a última fatura fechada.<br>### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`<br>- description:<br>- A lista a retornar se refere a transações após conciliado<br>### `/accounts/{creditCardAccountId}/transactions`<br>- description:<br>- A lista a retornar se refere a transações após conciliado<br>## Permissions necessárias para a API Credit-cards-accounts<br>Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:<br>### `/accounts`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_READ**<br>### `/accounts/{creditCardAccountId}`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_READ**<br>### `/accounts/{creditCardAccountId}/bills`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_BILLS_READ**<br>### `/accounts/{creditCardAccountId}/bills/{billId}/transactions`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ**<br>### `/accounts/{creditCardAccountId}/limits`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_LIMITS_READ**<br>### `/accounts/{creditCardAccountId}/transactions`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**<br>### `/accounts/{creditCardAccountId}/transactions-current`<br>- permissions:<br>- GET: **CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ**<br>## Data de imutabilidade por tipo de transação<br>O identificador de transações de cartão de crédito é de envio obrigatório no Open Finance Brasil. De acordo com o tipo da transação deve haver o envio de um identificador único, estável e imutável, conforme tabela abaixo.<br>`<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| Tipo de Transação \| Data da Obrigatoriedade \| Data da Imutabilidade \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| PAGAMENTO         \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| TARIFA            \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| OPERACOES_CRED    \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| ESTORNO           \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| CASHBACK          \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>\| OUTROS            \| DO                      \| Fatura fechada        \|<br>\|-------------------\|-------------------------\|-----------------------\|<br>` |

## GET /accounts

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/bills

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/bills/{billId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get | Alterado - "description" | Alteração | Método para obter a lista de transações da conta de pagamento pós-paga identificada por creditCardAccountId e billId mantida pelo cliente na instituição transmissora.<br>A lista a retornar se refere a transações após base 2/clearing/conciliado | Método para obter a lista de transações da conta de pagamento pós-paga identificada por creditCardAccountId e billId mantida pelo cliente na instituição transmissora.<br>A lista a retornar se refere a transações após conciliado. |
| get/responses/200/data/items/transactionDateTime | Alterado - "description" | Alteração | Data e hora original da transação. | Data e hora da transação disponível para os clientes nos canais digitais da instituição. Neste momento, é obrigatório preencher com dados reais com precisão de data, hora e minuto, mesmo que a instituição não exiba para o cliente nesse nível de granularidade, em algumas situações. Dessa forma, os segundos e milissegundos podem ser preenchidos com zero (0), por exemplo: 2024-01-29T11:15:00.000Z. |

## GET /accounts/{creditCardAccountId}/limits

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|

## GET /accounts/{creditCardAccountId}/transactions

### Response

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get | Alterado - "description" | Alteração | Método para obter a lista de transações da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.<br>A lista a retornar se refere a transações após base 2/clearing/conciliado | Método para obter a lista de transações histórica (últimos 12 meses, ou recorte desse período) da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.<br>A lista a retornar se refere a transações após conciliado. |
| get/responses/200/data/items/transactionDateTime | Alterado - "description" | Alteração | Data e hora original da transação. | Data e hora da transação disponível para os clientes nos canais digitais da instituição. Neste momento, é obrigatório preencher com dados reais com precisão de data, hora e minuto, mesmo que a instituição não exiba para o cliente nesse nível de granularidade, em algumas situações. Dessa forma, os segundos e milissegundos podem ser preenchidos com zero (0), por exemplo: 2024-01-29T11:15:00.000Z. |

## GET /accounts/{creditCardAccountId}/transactions-current

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get | Alterado - "description" | Alteração | Método para obter a lista de transações recentes (últimos 7 dias) da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora. | Método para obter a lista de transações recentes (últimos 7 dias) da conta de pagamento pós-paga identificada por creditCardAccountId mantida pelo cliente na instituição transmissora.<br>A lista a retornar se refere a transações após conciliado. |
| get/responses/200/data/items/transactionDateTime | Alterado - "description" | Alteração | Data e hora original da transação. | Data e hora da transação disponível para os clientes nos canais digitais da instituição. Neste momento, é obrigatório preencher com dados reais com precisão de data, hora e minuto, mesmo que a instituição não exiba para o cliente nesse nível de granularidade, em algumas situações. Dessa forma, os segundos e milissegundos podem ser preenchidos com zero (0), por exemplo: 2024-01-29T11:15:00.000Z. |
