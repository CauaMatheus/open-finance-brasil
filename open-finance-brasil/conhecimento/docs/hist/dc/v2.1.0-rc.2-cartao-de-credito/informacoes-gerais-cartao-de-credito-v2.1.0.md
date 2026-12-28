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

![TLD_CreditCardAccount_List-f5ed7649.png](../../../../assets/17370864/tld_creditcardaccount_list-f5ed7649-692ab1.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount_List_Conceitual-0e6048e1.png](../../../../assets/17370864/der_creditcardaccount_list_conceitual-0e6048e1-318ef2.png)

- DER Lógico

![DER_CreditCardAccount_List_Logico-e2ca0183.png](../../../../assets/17370864/der_creditcardaccount_list_logico-e2ca0183-10de1d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccounts_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts.csv)

## **Identificação de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId})

**Visão Geral**

Obtém dados relativos ao conjunto de informações referentes à identificação da conta de pagamento pós-paga

Tags: [Bandeira (Credit Card Network)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Bandeira-(Credit-Card-Network)), [Cartão Múltiplo (Multiple CreditCard)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cart%C3%A3o-M%C3%BAltiplo-(Multiple-CreditCard)), [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)) e [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Identification-a9737a16.png](../../../../assets/17370864/tld_creditcardaccount_identification-a9737a16-129c2f.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Identification-c203839a.png](../../../../assets/17370864/der_creditcardaccount_identification-c203839a-0fe3bd.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountId_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid-029ad8.csv)

## **Limites de cartão de crédito**: ( GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/limits)

**Visão Geral**

Obtém dados dos limites: de Crédito Total e por Modalidade de Crédito relativos à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Empréstimo Cartão Consignado (Payroll Loan)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Empr%C3%A9stimo-Cart%C3%A3o-Consignado-(Payroll-Loan)) e [Limite Flexível (Flexible Limit)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Limite-Flex%C3%ADvel-(Flexible-Limit)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Limits-da0b15b9.png](../../../../assets/17370864/tld_creditcardaccount_limits-da0b15b9-f3d94a.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Limits-a61a5c76.png](../../../../assets/17370864/der_creditcardaccount_limits-a61a5c76-04d44b.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdLimits_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid_limits-c5e0ba.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdTransactions_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid_transactions-b41aa1.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions-current)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdTransactionsCurrent_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid_transactions_curren-5fb4f6.csv)

## **Fatura de Cartão de Crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills)

**Visão Geral**

Obtém dados referentes à fatura da conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [Fatura (Bill)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Fatura-(Bill)).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Bill-18fa37a9.png](../../../../assets/17370864/tld_creditcardaccount_bill-18fa37a9-e201c6.png)

DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Bill-eafe4a52.png](../../../../assets/17370864/der_creditcardaccount_bill-eafe4a52-0d8e2e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBills_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid_bills-3b8874.csv)

## **Transações de cartão de crédito por fatura**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills/{billId}/transactions)

**Visão Geral**

Obtém a lista de transações da conta identificada por creditCardAccountId e billId.

Tags: [CNPJ (CNPJ Number)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#CNPJ-(CNPJ-Number)), [Conta de pagamento pós-paga (Credit Card)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Conta-de-Pagamento-P%C3%B3s-paga-(Credit-Card)), [Crédito Rotativo (Overdraft)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#Cr%C3%A9dito-Rotativo-(Overdraft)) e [MCC (Merchant Category Code)](https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340/Gloss+rio#MCC-(Merchant-Category-Code)).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBillsBillIdTransactions_v2.csv)

[Fazer download dos exemplos](../../../../assets/9863186/accounts_creditcardaccountid_bills_billid_transa-8b99f6.csv)
