---
id: "2112061469"
titulo: "Onboarding de Credora de Crédito"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2112061469/Onboarding+de+Credora+de+Cr+dito"
atualizado: "2026-09-10"
versao_pagina: 2
caminho: "Diretrizes Técnicas e Operacionais > Política de testes em produção > Critérios de Onboarding"
historico: false
---

# Onboarding de Credora de Crédito

**Obrigatoriedade de participação:**

A participação na trilha de portabilidade como credora original é obrigatória para instituições transmissoras de dados que possuem as operações de crédito vigentes conforme modalidades de crédito previstas no escopo de implementação do Open Finance.

**Requisitos de atuação na modalidade:**

- Habilitação do papel regulatório: Habilitar papel “DADOS” no Diretório de Participantes;
- Publicação da APIs:

  - Empréstimos
  - Portabilidade de Crédito

**Restrição de funcionalidades para testes:**

Indicação de *metadado* “Homologacao” na Familia de API.

**Indicadores monitorados:**

| **Item** | **Descrição** |
|---|---|
| Comportamento funcional | Sucesso no plano de teste Credit Portability API - v1.0.0 - Personal - Open FVP, para todos os servidores de autorização |
| Jornada de experiência do usuário | Monitoramento simplificado da área de gestão de portabilidade de crédito, abrangendo os seguintes cenários:<br>·       Portabilidade cancelada ou em andamento<br>·       Portabilidade concluída |
| Integração com ferramentas do perímetro central | Pareamento de 95% das chamadas com a Plataforma de Coleta de Métricas (PCM) e envio de todos additionalInfos; |
| Testes bilaterais | 5 portabilidades concluídas e identificadas com sucesso via PCM |
| Incidentes bilaterais | Resolução de todos os chamados em aberto até a conclusão do processo |

**Links úteis:**

- [Painel Integrado de Portabilidade de Crédito](https://sa-east-1.quicksight.aws.amazon.com/sn/accounts/471112653989/dashboards/e47c20c3-aaf2-49ac-a065-9d8db31bc05b?directory_alias=openfinance-brasil)
- Requisitos mínimos de jornada de experiência do usuário
- Pré requisitos para realização de uma portabilidade de via Caixa Econômica Federal
- [Informações Gerais](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1141637139/Informa+es+Gerais+-+PC+Portabilidade+de+Cr+dito+-+CPC+-+v1.0.0) sobre as funcionalidades da API de Portabilidade de Crédito podem ser encontradas nessa página;
- [Informações Técnicas](../../../especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/historico-de-especificacoes-api-portabilidade/v1.0.0-api-portabilidade-de-credito/swagger-api-portabilidade-de-credito-v1.0.0.md) podem ser encontradas nessa página;
- [Histórico das especificações](../../../especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/historico-de-especificacoes-api-portabilidade/_index.md) podem também ser encontrados no portal do desenvolvedor
