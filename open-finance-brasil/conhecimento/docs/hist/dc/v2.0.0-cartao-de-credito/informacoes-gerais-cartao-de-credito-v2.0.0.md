---
id: "17371584"
titulo: "Informações Gerais - Cartão de Crédito - v2.0.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17371584/Informa+es+Gerais+-+Cart+o+de+Cr+dito+-+v2.0.0"
atualizado: "2022-10-27"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Cartão de Crédito > Histórico de Especificações - [DC] Cartão de Crédito > v2.0.0 - Cartão de Crédito"
historico: true
---

# Informações Gerais - Cartão de Crédito - v2.0.0

**Visão Geral**

A API Credit-cards-accounts viabiliza o compartilhamento dos dados de conta pós-paga(cartão de crédito), tais como limites, transações e faturas.

## **Lista de cartões de crédito:** (GET /credit-cards-accounts/v2/accounts)

**Visão Geral**

Método para obter a lista de contas de pagamento pós-paga mantidas pelo cliente na instituição transmissora e para as quais ele tenha fornecido consentimento

Tags: [Bandeira (Credit Card Network)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioBandeira), [Cartão Múltiplo (Multiple CreditCard)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCartaoMultiplo), [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ) e [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_List-f5ed7649.png](../../../../assets/17370864/tld_creditcardaccount_list-f5ed7649-692ab1.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount_List_Conceitual-0e6048e1.png](../../../../assets/17370864/der_creditcardaccount_list_conceitual-0e6048e1-318ef2.png)

- DER Lógico

![DER_CreditCardAccount_List_Logico-e2ca0183.png](../../../../assets/17370864/der_creditcardaccount_list_logico-e2ca0183-10de1d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccounts_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_list.csv)

## **Identificação de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId})

**Visão Geral**

Obtém dados relativos ao conjunto de informações referentes à identificação da conta de pagamento pós-paga

Tags: [Bandeira (Credit Card Network)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioBandeira), [Cartão Múltiplo (Multiple CreditCard)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCartaoMultiplo), [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ) e [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Identification-a9737a16.png](../../../../assets/17370864/tld_creditcardaccount_identification-a9737a16-129c2f.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Identification-c203839a.png](../../../../assets/17370864/der_creditcardaccount_identification-c203839a-0fe3bd.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountId_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_identification.csv)

## **Limites de cartão de crédito**: ( GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/limits)

**Visão Geral**

Obtém dados dos limites: de Crédito Total e por Modalidade de Crédito relativos à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga), [Empréstimo Cartão Consignado (Payroll Loan)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioEmprestimoCartaoConsignado) e [Limite Flexível (Flexible Limit)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioLimiteFlexivel).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Limits-da0b15b9.png](../../../../assets/17370864/tld_creditcardaccount_limits-da0b15b9-f3d94a.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Limits-a61a5c76.png](../../../../assets/17370864/der_creditcardaccount_limits-a61a5c76-04d44b.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdLimits_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_limits.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga), [Crédito Rotativo (Overdraft)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCreditoRotativo) e [MCC (Merchant Category Code)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioMCC).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdTransactions_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_transactions.csv)

## **Transações de cartão de crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/transactions-current)

**Visão Geral**

Obtém dados das transações relativas à conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga), [Crédito Rotativo (Overdraft)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCreditoRotativo) e [MCC (Merchant Category Code)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioMCC).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/accountsGetAccountsAccountIdTransactionsCurrent_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_transactions.csv)

## **Fatura de Cartão de Crédito**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills)

**Visão Geral**

Obtém dados referentes à fatura da conta de pagamento pós-paga.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga), [Crédito Rotativo (Overdraft)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCreditoRotativo) e [Fatura (Bill)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioFatura).

Visão de alto de nível das estruturas de dados

![TLD_CreditCardAccount_Bill-18fa37a9.png](../../../../assets/17370864/tld_creditcardaccount_bill-18fa37a9-e201c6.png)

DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Bill-eafe4a52.png](../../../../assets/17370864/der_creditcardaccount_bill-eafe4a52-0d8e2e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBills_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_bill.csv)

## **Transações de cartão de crédito por fatura**: (GET /credit-cards-accounts/v2/accounts/{creditCardAccountId}/bills/{billId}/transactions)

**Visão Geral**

Obtém a lista de transações da conta identificada por creditCardAccountId e billId.

Tags: [CNPJ (CNPJ Number)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCNPJ), [Conta de pagamento pós-paga (Credit Card)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioContaPagamentoPosPaga), [Crédito Rotativo (Overdraft)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioCreditoRotativo) e [MCC (Merchant Category Code)](https://openbanking-brasil.github.io/areadesenvolvedor/#glossarioMCC).

**Visão de alto de nível das estruturas de dados**

![TLD_CreditCardAccount_Transactions-30cd2d1e.png](../../../../assets/17370864/tld_creditcardaccount_transactions-30cd2d1e-c97ef6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_CreditCardAccount-62b49dec.png](../../../../assets/17370864/der_creditcardaccount-62b49dec-aa1fa5.png)

- DER Lógico

![DER_CreditCardAccount_Transactions-3ec790c3.png](../../../../assets/17370864/der_creditcardaccount_transactions-3ec790c3-2d2d56.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/creditCardsGetAccountsCreditCardAccountIdBillsBillIdTransactions_v2.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/areadesenvolvedor/dictionary/example/examples_credit_cards_accounts_transactions.csv)
