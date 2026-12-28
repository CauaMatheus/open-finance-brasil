---
id: "163513705"
titulo: "Informações Gerais - Cartão de Crédito - v2.1.0-rc.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/163513705/Informa+es+Gerais+-+Cart+o+de+Cr+dito+-+v2.1.0-rc.2"
atualizado: "2023-08-24"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.1.0-rc.2 - Cartão de Crédito"
historico: true
---

# Informações Gerais - Cartão de Crédito - v2.1.0-rc.2

**Visão Geral**

A API Credit-cards-accounts viabiliza o compartilhamento dos dados de conta pós-paga(cartão de crédito), tais como limites, transações e faturas.

## **Lista de cartões de crédito:** (GET /credit-cards-accounts/v2/accounts)

**Visão Geral**

Método para obter a lista de contas de pagamento pós-paga mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento

Tags: [Bandeira (Credit Card Network)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Bandeira-(Credit-Card-Network)), [Cartão Múltiplo (Multiple CreditCard)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cart%C3%A3o-M%C3%BAltiplo-(Multiple-CreditCard)), [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)) e [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_List-f5ed7649.png](../../../../../../assets/17370864/TLD_CreditCardAccount_List-f5ed7649.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount_List_Conceitual-0e6048e1.png](../../../../../../assets/17370864/DER_CreditCardAccount_List_Conceitual-0e6048e1.png)

- DER Lógico

![DER_CreditCardAccount_List_Logico-e2ca0183.png](../../../../../../assets/17370864/DER_CreditCardAccount_List_Logico-e2ca0183.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccounts_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts.csv)

## **Identificação de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId})

**Visão Geral**

Obtém dados relativos ao conjunto de informações referentes à identificação da conta de pagamento pós-paga

Tags: [Bandeira (Credit Card Network)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Bandeira-(Credit-Card-Network)), [Cartão Múltiplo (Multiple CreditCard)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cart%C3%A3o-M%C3%BAltiplo-(Multiple-CreditCard)), [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)) e [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Identification-a9737a16.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Identification-a9737a16.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Identification-c203839a.png](../../../../../../assets/17370864/DER_CreditCardAccount_Identification-c203839a.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountId_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId.csv)

## **Limites de cartão de crédito**: ( GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/limits)

**Visão Geral**

Obtém dados dos limites: de Crédito Total e por Modalidade de Crédito relativos à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Empréstimo Cartão Consignado (Payroll Loan)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Empr%C3%A9stimo-Cart%C3%A3o-Consignado-(Payroll-Loan)) e [Limite Flexível (Flexible Limit)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Limite-Flex%C3%ADvel-(Flexible-Limit)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Limits-da0b15b9.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Limits-da0b15b9.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Limits-a61a5c76.png](../../../../../../assets/17370864/DER_CreditCardAccount_Limits-a61a5c76.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdLimits_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId_limits.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Transactions-30cd2d1e.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../../../assets/17370864/DER_CreditCardAccount_Transactions-3ec790c3.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdTransactions_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId_transactions.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions-current)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Transactions-30cd2d1e.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../../../assets/17370864/DER_CreditCardAccount_Transactions-3ec790c3.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdTransactionsCurrent_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId_transactions_current.csv)

## **Fatura de Cartão de Crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills)

**Visão Geral**

Obtém dados referentes à fatura da conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [Fatura (Bill)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Fatura-(Bill)).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Bill-18fa37a9.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Bill-18fa37a9.png)

DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Bill-eafe4a52.png](../../../../../../assets/17370864/DER_CreditCardAccount_Bill-eafe4a52.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBills_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId_bills.csv)

## **Transações de cartão de crédito por fatura**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills/{billId}/transactions)

**Visão Geral**

Obtém a lista de transações da conta identificada por creditCardAccountId e billId.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../../../assets/17370864/TLD_CreditCardAccount_Transactions-30cd2d1e.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../../../assets/17370864/DER_CreditCardAccount-62b49dec.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../../../assets/17370864/DER_CreditCardAccount_Transactions-3ec790c3.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBillsBillIdTransactions_v2.csv)

[Fazer download dos exemplos](../../../../../../assets/9863186/accounts_creditCardAccountId_bills_billId_transactions.csv)
