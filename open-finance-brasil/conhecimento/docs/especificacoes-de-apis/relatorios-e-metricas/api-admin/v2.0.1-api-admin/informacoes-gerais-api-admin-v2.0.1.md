---
id: "429588501"
titulo: "Informações Gerais - API Admin - v2.0.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588501/Informa+es+Gerais+-+API+Admin+-+v2.0.1"
atualizado: "2025-11-11"
versao_pagina: 5
caminho: "Especificações de APIs > Relatórios e Métricas > API Admin > v2.0.1 - API Admin"
historico: false
---

# Informações Gerais - API Admin - v2.0.1

### Contexto

APIs de Status, de *Outages* e Métricas são comuns e obrigatórias a todas as instituições participantes do Open Finance Brasil, independentemente da fase de adesão.

| Relatórios e Métricas | Situação do Ambiente | Deve dar acesso a dados sobre a disponibilidade atual das implementações, bem como dados sobre indisponibilidades programada. |
|---|---|---|
| Relatórios e Métricas | Métricas | Deve dar acesso a dados de performance de todas as APIs disponibilizadas. |

Sendo assim:

1. Todas as instituições devem publicar essas APIs que monitoram a situação do ambiente;
2. API de métricas deve reportar os dados de performance de **todas as APIs** que a instituição oferece;
3. API de métricas deve ser atualizada conforme lançamento de novas APIs pela instituição ou atualização das APIs já existentes.

**Métricas**: (GET /admin/v2/metrics)

### Visão geral

Os dados das APIs Administrativas são consumidos apenas pela Estrutura de Governança do Open Finance para avaliação e controle da qualidade dos serviços fornecidos pelas instituições participantes.

- Para o entendimento a respeito do cálculo do upTime e DownTime sugere o link de [Disponibilidade](../../../../requisitos-nao-funcionais/disponibilidade.md);
- Para preenchimento do objeto invocativos sugere o link de [Referência](../../../../requisitos-nao-funcionais/referencia.md).

### Listas de IPs liberados para acesso a API Admin​

Para garantir a segurança cibernética e evitar a potencial exposição de dados, as instituições que desejarem restringir o acesso à API Admin devem liberar o acesso apenas aos endereços de IP especificados na tabela abaixo:

| **Diretório** | **Conformance Suite** | **Monitoramento Sintético** |
|---|---|---|
| 54.184.72.46 | 52.42.104.2 | 18.229.115.248 |
| 44.236.37.249 |  | 18.229.193.105 |
| 44.225.153.192 |  | 18.229.12.101 |
|  |  | 18.229.190.79 |
|  |  | 52.67.100.177 |
|  |  | 52.67.104.190 |
|  |  | 52.67.173.76 |
|  |  | 54.233.174.43 |

Essa medida visa proteger contra possíveis ataques e também evitar o uso indevido de recursos e a transmissão de dados. As instituições que optarem por não implementar essas restrições de acesso devem estar cientes das implicações associadas.

### Visão de alto nível das estruturas de dados

![image-20231214-132200.png](../../../../../assets/429588501/image-20231214-132200.png)

### Dicionário de Dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/getMetrics_v2.csv)
