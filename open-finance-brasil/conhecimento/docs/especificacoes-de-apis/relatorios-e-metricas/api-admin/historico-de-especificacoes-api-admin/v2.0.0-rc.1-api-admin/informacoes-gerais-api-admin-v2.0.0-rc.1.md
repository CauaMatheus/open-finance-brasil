---
id: "194314265"
titulo: "Informações Gerais - API Admin - v2.0.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/194314265/Informa+es+Gerais+-+API+Admin+-+v2.0.0-rc.1"
atualizado: "2023-10-18"
versao_pagina: 2
caminho: "Especificações de APIs > Relatórios e Métricas > API Admin > Histórico de Especificações -  API Admin > v2.0.0-rc.1 - API Admin"
historico: true
---

# Informações Gerais - API Admin - v2.0.0-rc.1

**Contexto**

Conforme [IN nº 306 de 19/02/2022](https://www.bcb.gov.br/estabilidadefinanceira/exibenormativo?tipo=Instru%C3%A7%C3%A3o%20Normativa%20BCB&numero=306), o Item 2 do Anexo lista todas as APIs integrantes do Open Finance. Dentre elas, as APIs de Status, de Outages e Métricas são comuns a todos os participantes do Open Finance Brasil, independentemente da fase de adesão.

| Relatórios e Métricas | Situação do Ambiente | Deve dar acesso a dados sobre a disponibilidade atual das implementações, bem como dados sobre indisponibilidades programada. |
|---|---|---|
| Relatórios e Métricas | Métricas | Deve dar acesso a dados de performance de todas as APIs disponibilizadas. |

Sendo assim:

1. Todas as instituições devem publicar essas APIs que monitoram a situação do ambiente;

2. API de métricas deve reportar os dados de performance de **todas as APIs** que a instituição oferece;

3. API de métricas deve ser atualizada conforme lançamento de novas APIs pela instituição ou atualização das APIs já existentes.

**Métricas**: (GET /admin/v2/metrics)

**Visão geral**

Os dados das APIs Administrativas são consumidos apenas pelo Diretório para avaliação e controle da qualidade dos serviços fornecidos pelas Instituições Financeiras.

- Para o entendimento a respeito do cálculo do upTime e DownTime sugere o link de [Disponibilidade](../../../../../requisitos-nao-funcionais/disponibilidade.md);
- Para preenchimento do objeto invocativos sugere o link de [Referência](../../../../../requisitos-nao-funcionais/referencia.md).

**Visão de alto nível das estruturas de dados**

![Admin - Alto nível das estruturas de dados.png](../../../../../../assets/429588501/Admin%20-%20Alto%20n%C3%ADvel%20das%20estruturas%20de%20dados.png)

**Dicionário de Dados**

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/draft-openapi/dictionary/getMetrics_v2.csv)
