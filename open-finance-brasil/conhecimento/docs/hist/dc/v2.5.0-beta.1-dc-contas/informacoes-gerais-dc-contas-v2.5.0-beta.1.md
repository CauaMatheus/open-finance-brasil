---
id: "1130430482"
titulo: "Informações Gerais - [DC] Contas - v2.5.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1130430482/Informa+es+Gerais+-+DC+Contas+-+v2.5.0-beta.1"
atualizado: "2025-09-15"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Contas > Histórico de Especificações - [DC] Contas > v2.5.0-beta.1 - [DC] Contas"
historico: true
---

# Informações Gerais - [DC] Contas - v2.5.0-beta.1

## **Visão Geral**

A API Accounts viabiliza o compartilhamento das informações de contas de depósito à vista, contas de poupança e contas de pagamento pré-paga tais como limites, transações e saldos.

## **Lista de contas** : (*GET* /accounts/v2/accounts)

Obtém a lista de contas consentidas pelo cliente.

Método para obter a lista de contas depósito à vista, poupança e pagamento pré-pagas mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_List-3ae2ea95.png](../../../../assets/17371726/tld_accounts_list-3ae2ea95-0d61fa.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Lista_Accounts-ad24ecda.png](../../../../assets/17371726/der_lista_accounts-ad24ecda-01237f.png)

- DER Lógico

![DER_Accounts_List-e1f46aff.png](../../../../assets/17371726/der_accounts_list-e1f46aff-ba14f1.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccounts_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccounts_v2.csv)

## **Identificação da conta** : (*GET* /accounts/v2/accounts/{accountId})

Obtém os dados de identificação da conta mantidos na instituição transmissora.

Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre a Identificação de uma conta de: depósito à vista, poupança ou de pagamento pré-paga referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_Identification-0eff3ae2.png](../../../../assets/17371726/tld_accounts_identification-0eff3ae2-fab2ca.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Accounts-938055b7.png](../../../../assets/17371726/der_accounts-938055b7-a7a46d.png)

- DER Lógico

![DER_Accounts_Identification-0f670ea1.png](../../../../assets/17371726/der_accounts_identification-0f670ea1-b1a0e0.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountId_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountId_v2.csv)

## **Saldos da conta** : (GET /accounts/v2/accounts/{accountId}/balances)

Obtém os saldos da conta mantidos na instituição transmissora.

Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre os saldos de uma conta de: depósito à vista, poupança ou de pagamento pré-paga referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_Balances-8e5025a9.png](../../../../assets/17371726/tld_accounts_balances-8e5025a9-c55419.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Accounts-938055b7.png](../../../../assets/17371726/der_accounts-938055b7-a7a46d.png)

- DER Lógico

![DER_Accounts_Balances-a5644351.png](../../../../assets/17371726/der_accounts_balances-a5644351-dbb86d.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountIdBalances_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountIdBalances_v2.csv)

## **Saldos Reservados: GET: accounts/{accountId}/reserved_balances**

Obtém os saldos reservados em produtos caixinhas/reservas
Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre as reservas de sado de uma conta de: depósito à vista, poupança ou de pagamento pré-paga referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![Visão de alto nível das estruturas de dados.svg](../../../../assets/1323335697/visao-de-alto-nivel-das-estruturas-de-dados-ba3f23.svg)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER Conceitural.svg](../../../../assets/1323335697/der-conceitural-2107a8.svg)

- DER Lógico

![DER Lógico.svg](../../../../assets/1323335697/der-logico-966292.svg)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountIdReservedBalances_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountIdReservedBalances_v2.5.0.csv)

## **Transações da conta** : (*GET* /accounts/v2/accounts/{accountId}/transactions)

Obtém a lista de transações da conta mantidos na instituição transmissora.

Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre as transações efetivadas e os pagamentos autorizados de uma conta de: depósito à vista, poupança ou de pagamento pré-paga referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_Transactions-21d19863.png](../../../../assets/17371726/tld_accounts_transactions-21d19863-2f4866.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Accounts-938055b7.png](../../../../assets/17371726/der_accounts-938055b7-a7a46d.png)

- DER Lógico

![DER_Accounts_Transactions-3f393c02.png](../../../../assets/17371726/der_accounts_transactions-3f393c02-3047a9.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountIdTransactions_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountIdTransactions_v2.5.0.csv)

## **Transações da conta** : (*GET* /accounts/v2/accounts/{accountId}/transactions-current)

Obtém a lista de transações da conta mantidos na instituição transmissora.

Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre as transações efetivadas e os pagamentos autorizados de uma conta de: depósito à vista, poupança ou de pagamento pré-paga referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_Transactions-21d19863.png](../../../../assets/17371726/tld_accounts_transactions-21d19863-2f4866.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Accounts-938055b7.png](../../../../assets/17371726/der_accounts-938055b7-a7a46d.png)

- DER Lógico

![DER_Accounts_Transactions-3f393c02.png](../../../../assets/17371726/der_accounts_transactions-3f393c02-3047a9.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountIdTransactionsCurrent_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountIdTransactionsCurrent_v2.5.0.csv)

## **Limites da conta** : (GET /accounts/v2/accounts/{accountId}/overdraft-limits)

Obtém os dados de limite de cheque especial e de adiantamento a depositante da conta mantidos na instituição transmissora.

Essa especificação inclui todos os artefatos relevantes para a Especificação de API sobre os valores utilizado e disponível do limite do Cheque Especial e o valor em excesso (Adiantamento a depositante) de uma conta de depósito à vista, referente às informações transacionais de cliente.

### Visão de alto nível das estruturas de dados

![TLD_Accounts_OverdraftLimits-7a1d1486.png](../../../../assets/17371726/tld_accounts_overdraftlimits-7a1d1486-ccbb43.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Accounts-938055b7.png](../../../../assets/17371726/der_accounts-938055b7-a7a46d.png)

- DER Lógico

![DER_Accounts_OverdraftLimits-7278deb6.png](../../../../assets/17371726/der_accounts_overdraftlimits-7278deb6-4e103a.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/accountsGetAccountsAccountIdOverdraftLimits_v2.5.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_accountsGetAccountsAccountIdOverdraftLimits_v2.csv)
