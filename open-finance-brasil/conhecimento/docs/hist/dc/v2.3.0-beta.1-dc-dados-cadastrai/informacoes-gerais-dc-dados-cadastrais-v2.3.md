---
id: "1130332789"
titulo: "Informações Gerais - [DC] Dados Cadastrais -  v2.3.0-beta.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1130332789/Informa+es+Gerais+-+DC+Dados+Cadastrais+-+v2.3.0-beta.1"
atualizado: "2025-09-15"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Dados Cadastrais > Histórico de Especificações - [DC] Dados Cadastrais > v2.3.0-beta.1 - [DC] Dados Cadastrais"
historico: true
---

# Informações Gerais - [DC] Dados Cadastrais -  v2.3.0-beta.1

## **Visão geral**

A API Customers permite a consulta aos dados cadastrais de clientes, incluindo também dados de qualificação e de relacionamento financeiro.

## **Identificação pessoa natural** : (*GET* /customers/v2/personal/identifications)

Obtém os registros de identificação da pessoa natural.

Esta especificação inclui todos os itens relevantes que permitam a ação e o efeito de identificar de forma única a pessoa natural através de seus dados cadastrais.

### Visão de alto nível das estruturas de dados

![TLD_Personal_Identification-e45ae8d0.png](../../../../assets/17370003/tld_personal_identification-e45ae8d0-4ad238.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Personal-b3b3472b.png](../../../../assets/17370003/der_personal-b3b3472b-558310.png)

- DER Lógico

![DER_Personal_Identification-638481f8.png](../../../../assets/17370003/der_personal_identification-638481f8-7a30f4.png)

### **Dicionário de dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetPersonalIdentifications_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetPersonalIdentifications_v2.3.0.csv)

## **Identificação pessoa jurídica** : (*GET* /customers/v2/business/identifications)

Obtém os registros de identificação da pessoa jurídica.

Esta especificação inclui todos os itens relevantes que permitam a ação e o efeito de identificar de forma única a pessoa jurídica através de seus dados cadastrais.

### Visão de alto nível das estruturas de dados

![TLD_Business_Identification_v3-b494d90f.png](../../../../assets/17370003/tld_business_identification_v3-b494d90f-bb757c.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Business.v1-9078d6c8.png](../../../../assets/17370003/der_business.v1-9078d6c8-529bba.png)

- DER Lógico

![DER_Busines_Identification.v1-65c3e452.png](../../../../assets/17370003/der_busines_identification.v1-65c3e452-cf3296.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetBusinessIdentifications_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetBusinessIdentifications_v2.3.0.csv)

## **Qualificação pessoa natural** : (*GET* /customers/v2/personal/qualifications)

Obtém os registros de qualificação da pessoa natural.

Esta especificação inclui todos os itens relevantes, que permitam as instituições apreciar, avaliar, caracterizar e classificar o cliente com a finalidade de conhecer o seu perfil de risco e sua capacidade econômico-financeira.

### Visão de alto nível das estruturas de dados

![TLD_Personal_Qualification-35e5512a.png](../../../../assets/17370003/tld_personal_qualification-35e5512a-9d3a66.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Personal-b3b3472b.png](../../../../assets/17370003/der_personal-b3b3472b-558310.png)

- DER Lógico

![DER_Personal_Qualification-599a52d7.png](../../../../assets/17370003/der_personal_qualification-599a52d7-3ed519.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetPersonalQualifications_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetPersonalQualifications_v2.3.0.csv)

## **Qualificação pessoa jurídica** : (*GET* /customers/v2/business/qualifications)

Obtém os registros de qualificação da pessoa jurídica.

Esta especificação inclui todos os itens relevantes, que permitam as instituições apreciar, avaliar, caracterizar e classificar o cliente com a finalidade de conhecer o seu perfil de risco e sua capacidade econômico-financeira.

### Visão de alto nível das estruturas de dados

![TLD_Business_Qualification_v3-b2372f2a.png](../../../../assets/17370003/tld_business_qualification_v3-b2372f2a-8fa94c.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Business.v1-9078d6c8.png](../../../../assets/17370003/der_business.v1-9078d6c8-529bba.png)

- DER Lógico

![DER_Business_Qualification.v1-07c2d32e.png](../../../../assets/17370003/der_business_qualification.v1-07c2d32e-e7c136.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetBusinessQualifications_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetBusinessQualifications_v2.3.0.csv)

## **Relacionamento pessoa natural** : (*GET* /customers/v2/personal/financial-relations)

Obtém os registros de relacionamentos com a instituição financeira e de representantes da pessoa natural.

Considera-se relacionamento as informações que permitam conhecer desde quando a pessoa consultada é cliente da instituição, bem como um indicador dos produtos e serviços que ela consome atualmente.

### Visão de alto nível das estruturas de dados

![DadosCadastrais (1).png](../../../../assets/1528823825/dadoscadastrais-1-1994c2.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Personal-b3b3472b.png](../../../../assets/17370003/der_personal-b3b3472b-558310.png)

- DER Lógico

![DER_Personal_FinancialRelation-a515c8c7.png](../../../../assets/17370003/der_personal_financialrelation-a515c8c7-6cb443.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetPersonalFinancialRelations_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetPersonalFinancialRelations_v2.3.0.csv)

## **Relacionamento pessoa jurídica** : (*GET* /customers/v2/business/financial-relations)

Obtém os registros de relacionamentos com a instituição financeira e de representantes da pessoa jurídica.

Considera-se relacionamento as informações que permitam conhecer desde quando a pessoa consultada é cliente da instituição, bem como um indicador dos produtos e serviços que ela consome atualmente

### Visão de alto nível das estruturas de dados

![TLD_Business_Financial_Relation_v3-b682e5ec.png](../../../../assets/17370003/tld_business_financial_relation_v3-b682e5ec-9f43c1.png)

### DER - Diagramas de Entidade e Relacionamento

- DER Conceitual

![DER_Business.v1-9078d6c8.png](../../../../assets/17370003/der_business.v1-9078d6c8-529bba.png)

- DER Lógico

![DER_Business_FinancialRelation.v1-0e82ab78.png](../../../../assets/17370003/der_business_financialrelation.v1-0e82ab78-318910.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/customersGetBusinessFinancialRelations_v2.3.0.csv)

[Fazer download dos exemplos](https://openbanking-brasil.github.io/openapi/dictionary/example/examples_customersGetBusinessFinancialRelations_v2.3.0.csv)

## Tabela descritiva das possibilidades de retorno para a API Dados Cadastrais

| **Cenário**​ | **API Dados Cadastrais** ​ | **Code**​ |
|---|---|---|
| Sem consentimento​ | 401 UNAUTHORIZED​ | -​ |
| Com consentimento recusado (REJECTED)​ | 401 UNAUTHORIZED​ | -​ |
| Com consentimento autorizado (pendente múltipla alçada)​ | 403 FORBIDDEN​ | STATUS_PENDING_ AUTHORISATION​ |
| Com consentimento autorizado (aprovado múltipla alçada)​ | 200 Retorna dados​ | -​ |
| Com consentimento autorizado (aprovado múltipla alçada) – cliente com bloqueio temporário​ | 403 FORBIDDEN​ | STATUS_TEMPORARY_ UNAVAILABLE​ |
| Com consentimento autorizado (aprovado múltipla alçada) - cliente encerrou relacionamento​ | 403 FORBIDDEN​ | STATUS_UNAVAILABLE​ |
| Com consentimento autorizado (recusado múltipla alçada)​ | 403 FORBIDDEN​ | STATUS_UNAVAILABLE​ |
| Com consentimento revogado ou expirado​ | 401 UNAUTHORIZED​ | -​ |
