---
id: "1101922322"
titulo: "Informações Gerais - [DC] Financiamento - v2.4.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1101922322/Informa+es+Gerais+-+DC+Financiamento+-+v2.4.0-beta.1"
atualizado: "2025-09-01"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Financiamento > Histórico de Especificações - [DC] Financiamento > v2.4.0-beta.1 - [DC] Financiamento"
historico: true
---

# Informações Gerais - [DC] Financiamento - v2.4.0-beta.1

**Visão Geral**

A API Financings viabiliza o compartilhamento de informações das Operações de Crédito do tipo Financiamento.

## **Financiamentos**: (GET /financings/v2/contracts)

**Visão Geral**

Obtém dados referentes à operação de crédito de Financiamentos

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_List-317a9f55.png](../../../../assets/17373362/tld_financings_list-317a9f55-4c3cd6.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings_List_Conceitual-78a6e363.png](../../../../assets/17373362/der_financings_list_conceitual-78a6e363-7dcad0.png)

- DER Lógico

![DER_Financings_List-c771a67f.png](../../../../assets/17373362/der_financings_list-c771a67f-6de039.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContracts_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContracts_v2.4.0.csv)

## **Financiamentos - Contrato**: (GET /financings/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Financiamentos

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Contract-28e66d10.png](../../../../assets/17373362/tld_financings_contract-28e66d10-f9262d.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Contract-2dad086e.png](../../../../assets/17373362/der_financings_contract-2dad086e-5dd494.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractId_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractId_v2.4.0.csv)

## **Financiamentos - Garantias do Contrato**: (GET /financings/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Financiamentos contratada

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Warranties-45815cdc.png](../../../../assets/17373362/tld_financings_warranties-45815cdc-369edd.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Warranties-d85bb514.png](../../../../assets/17373362/der_financings_warranties-d85bb514-0edc2e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdWarranties_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdWarranties_v2.4.0.csv)

## **Financiamentos - Pagamentos do Contrato**: (GET /financings/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Financiamentos contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Payments-38c034e2.png](../../../../assets/17373362/tld_financings_payments-38c034e2-1f6bf5.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Payments-e2f69311.png](../../../../assets/1267990659/der_financings_payments-e2f69311-863b79.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdPayments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdPayments_v2.4.0.csv)

## **Financiamentos - Parcelas do Contrato**: (GET /financings/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Financiamentos contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Financings_Instalments-aaa0d467.png](../../../../assets/2162294819/tld_financings_instalments-aaa0d467-8510fa.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Financings-d24aedd7.png](../../../../assets/2162294819/der_financings-d24aedd7-3336a4.png)

- DER Lógico

![DER_Financings_Instalments-f7eb2f57.png](../../../../assets/2162294819/der_financings_instalments-f7eb2f57-1bd36d.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/financingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_financingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)
