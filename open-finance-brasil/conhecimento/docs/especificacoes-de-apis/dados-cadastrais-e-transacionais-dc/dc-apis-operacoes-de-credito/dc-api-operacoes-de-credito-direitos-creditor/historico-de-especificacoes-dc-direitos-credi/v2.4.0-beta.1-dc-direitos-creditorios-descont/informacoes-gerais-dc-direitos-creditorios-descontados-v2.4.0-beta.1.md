---
id: "1101987858"
titulo: "Informações Gerais - [DC] Direitos Creditórios Descontados - v2.4.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1101987858/Informa+es+Gerais+-+DC+Direitos+Credit+rios+Descontados+-+v2.4.0-beta.1"
atualizado: "2025-09-01"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito - Direitos Creditórios Descontados > Histórico de Especificações -  [DC] Direitos Creditórios Descontados > v2.4.0-beta.1 - [DC] Direitos Creditórios Descontados"
historico: true
---

# Informações Gerais - [DC] Direitos Creditórios Descontados - v2.4.0-beta.1

Visão Geral

A API Invoice-financings viabiliza o compartilhamento de informações das Operações de Crédito do tipo Direitos Creditórios Descontados.

## **Direitos Creditórios Descontados**: (GET /invoice-financings/v2/contracts)

**Visão Geral**

Conjunto de informações de contratos de direitos creditórios descontados mantidos pelo cliente na instituição transmissora e para os quais ele tenha fornecido consentimento

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_InvoiceFinancings_List-36daf724.png](../../../../../../../assets/17375055/TLD_InvoiceFinancings_List-36daf724.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_InvoiceFinancings_List_Conceitual-cbb2adbb.png](../../../../../../../assets/17375055/DER_InvoiceFinancings_List_Conceitual-cbb2adbb.png)

- DER Lógico

![DER_InvoiceFinancings_List-c771a67f.png](../../../../../../../assets/17375055/DER_InvoiceFinancings_List-c771a67f.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/invoiceFinancingsGetContracts_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_invoiceFinancingsGetContracts_v2.4.0.csv)

## **Direitos Creditórios Descontados - Contrato**: (GET /invoice-financings/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Direitos Creditórios Descontados

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_InvoiceFinancings_Contract-c63c2a6b.png](../../../../../../../assets/17375055/TLD_InvoiceFinancings_Contract-c63c2a6b.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_InvoiceFinancings-11ff0d5b.png](../../../../../../../assets/17375055/DER_InvoiceFinancings-11ff0d5b.png)

- DER Lógico

![DER_InvoiceFinancings_Contract-c0c084b4.png](../../../../../../../assets/17375055/DER_InvoiceFinancings_Contract-c0c084b4.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/invoiceFinancingsGetContractsContractId_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_invoiceFinancingsGetContractsContractId_v2.4.0.csv)

## **Direitos Creditórios Descontados - Garantias do Contrato**: (GET /invoice-financings/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Direitos Creditórios Descontados contratada

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_InvoiceFinancings_Warranties-09b45d1c.png](../../../../../../../assets/17375055/TLD_InvoiceFinancings_Warranties-09b45d1c.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_InvoiceFinancings-11ff0d5b.png](../../../../../../../assets/17375055/DER_InvoiceFinancings-11ff0d5b.png)

- DER Lógico

![DER_InvoiceFinancings_Warranties-f69e122e.png](../../../../../../../assets/17375055/DER_InvoiceFinancings_Warranties-f69e122e.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/invoiceFinancingsGetContractsContractIdWarranties_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_invoiceFinancingsGetContractsContractIdWarranties_v2.4.0.csv)

## **Direitos Creditórios Descontados - Pagamentos do Contrato**: (GET /invoice-financings/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Direitos Creditórios Descontados contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_InvoiceFinancings_Payments-b8984bfa.png](../../../../../../../assets/17375055/TLD_InvoiceFinancings_Payments-b8984bfa.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_InvoiceFinancings-11ff0d5b.png](../../../../../../../assets/17375055/DER_InvoiceFinancings-11ff0d5b.png)

- DER Lógico

![DER_InvoiceFinancings_Payments-98fc0ede.png](../../../../../../../assets/1268252691/DER_InvoiceFinancings_Payments-98fc0ede.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/invoiceFinancingsGetContractsContractIdPayments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_invoiceFinancingsGetContractsContractIdPayments_v2.4.0.csv)

## **Direitos Creditórios Descontados - Parcelas do Contrato**: (GET /invoice-financings/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Direitos Creditórios Descontados contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_InvoiceFinancings_Instalments-77a8dcb2.png](../../../../../../../assets/17375055/TLD_InvoiceFinancings_Instalments-77a8dcb2.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_InvoiceFinancings-11ff0d5b.png](../../../../../../../assets/17375055/DER_InvoiceFinancings-11ff0d5b.png)

- DER Lógico

![DER_InvoiceFinancings_Instalments-cfaf8413.png](../../../../../../../assets/17375055/DER_InvoiceFinancings_Instalments-cfaf8413.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/invoiceFinancingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_invoiceFinancingsGetContractsContractIdScheduledInstalments_v2.4.0.csv)
