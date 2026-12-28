---
id: "2029879327"
titulo: "Informações Gerais - [DC] Empréstimos - v2.7.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2029879327/Informa+es+Gerais+-+DC+Empr+stimos+-+v2.7.0-rc.1"
atualizado: "2026-08-10"
versao_pagina: 4
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] APIs -  Operações de Crédito > [DC] API - Operações de Crédito -  Empréstimos > Histórico das Especificações - [DC] Empréstimos > v2.7.0-rc.1 - [DC] Empréstimos"
historico: true
---

# Informações Gerais - [DC] Empréstimos - v2.7.0-rc.1

**Visão Geral**

A API Loans viabiliza o compartilhamento de informações das Operações de Crédito do tipo Empréstimo.

## **Empréstimos**: (GET /loans/v2/contracts)

**Visão Geral**

Obtém a lista de contratos de empréstimos mantidos pelos clientes da instituição transmissora.

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_List-2dca2a73.png](../../../../../../../assets/89784321/TLD_Loans_List-2dca2a73.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans_List_Conceitual-1a77830e.png](../../../../../../../assets/89784321/DER_Loans_List_Conceitual-1a77830e.png)

- DER Lógico

![DER_Loans_List_Logico-b44dc150.png](../../../../../../../assets/89784321/DER_Loans_List_Logico-b44dc150.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/loansGetContracts_v2.6.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_loansGetContracts_v2.5.0.csv)

## **Empréstimos - Contrato**: (GET /loans/v2/contracts/{contractId})

**Visão Geral**

Obtém dados referentes à identificação da operação de crédito de Empréstimos

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Contract-fad2d027.png](../../../../../../../assets/89784321/TLD_Loans_Contract-fad2d027.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../../../../assets/89784321/DER_Loans-14b4a0b8.png)

- DER Lógico

![DER_Loans_Contract-a02d96d4.png](../../../../../../../assets/89784321/DER_Loans_Contract-a02d96d4.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/loansGetContractsContractId_v2.6.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_loansGetContractsContractId_v2.5.0.csv)

## **Empréstimos - Garantias do Contrato**: (GET /loans/v2/contracts/{contractId}/warranties)

**Visão Geral**

Obtém dados referentes às garantias que avalizam a operação de crédito de Empréstimos contratada

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Warranties-9d79de56.png](../../../../../../../assets/89784321/TLD_Loans_Warranties-9d79de56.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../../../../assets/89784321/DER_Loans-14b4a0b8.png)

- DER Lógico

![DER_Loans_Warranties-fa9fed2b.png](../../../../../../../assets/89784321/DER_Loans_Warranties-fa9fed2b.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/loansGetContractsContractIdWarranties_v2.6.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_loansGetContractsContractIdWarranties_v2.5.0.csv)

## **Empréstimos - Pagamentos do Contrato**: (GET /loans/v2/contracts/{contractId}/payments)

**Visão Geral**

Obtém dados dos pagamentos referentes às operações de crédito de Empréstimos contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>, <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Payments-d4bed1ea.png](../../../../../../../assets/89784321/TLD_Loans_Payments-d4bed1ea.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../../../../assets/89784321/DER_Loans-14b4a0b8.png)

- DER Lógico

![123.png](../../../../../../../assets/2162294819/123.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/loansGetContractsContractIdPayments_v2.6.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_loansGetContractsContractIdPayments_v2.5.0.csv)

## **Empréstimos - Parcelas do Contrato**: (GET /loans/v2/contracts/{contractId}/scheduled-instalments)

**Visão Geral**

Obtém dados referentes às parcelas / prestações da operação de crédito de Empréstimos contratadas

Tags: <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340> e <https://openfinancebrasil.atlassian.net/wiki/spaces/DraftOF/pages/7996340>.

**Visão de alto de nível das estruturas de dados**

![TLD_Loans_Instalments-6076accf.png](../../../../../../../assets/89784321/TLD_Loans_Instalments-6076accf.png)

**DER - Diagramas de Entidade e Relacionamento**

- DER Conceitual

![DER_Loans-14b4a0b8.png](../../../../../../../assets/89784321/DER_Loans-14b4a0b8.png)

- DER Lógico

![DER_Loans_Instalments-a5bde7e6.png](../../../../../../../assets/89784321/DER_Loans_Instalments-a5bde7e6.png)

**Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/loansGetContractsContractIdScheduledInstalments_v2.6.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/draft-openapi/dictionary/example/examples_loansGetContractsContractIdScheduledInstalments_v2.5.0.csv)
