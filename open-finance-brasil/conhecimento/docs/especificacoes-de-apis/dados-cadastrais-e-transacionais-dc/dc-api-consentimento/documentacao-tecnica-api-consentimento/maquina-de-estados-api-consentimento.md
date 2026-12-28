---
id: "2268332383"
titulo: "Máquina de Estados – API Consentimento"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2268332383/M+quina+de+Estados+API+Consentimento"
atualizado: "2026-11-26"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento"
historico: false
---

# Máquina de Estados – API Consentimento

# Contexto:

O consentimento constitui a entidade responsável por representar e controlar o ciclo de vida da autorização concedida pelo cliente para o compartilhamento de seus dados. Seus estados refletem a situação atual dessa autorização ao longo do fluxo. Para o consentimento, são previstos **três estados possíveis:**

• **AWAITING_AUTHORISATION:** estado inicial atribuído ao consentimento no momento de sua criação. Representa a intenção de compartilhamento de dados, identificando o cliente, as permissões solicitadas e o período de validade do consentimento. Nesse estágio, os recursos efetivamente disponibilizados para compartilhamento ainda não estão definidos.

• **AUTHORISED:** estado que representa a autorização do consentimento pelo cliente. No contexto de Pessoas Jurídicas (PJ) com múltiplos aprovadores, a aprovação realizada pelo primeiro aprovador por meio do protocolo CIBA é suficiente para promover a transição do consentimento para esse estado, habilitando o compartilhamento de dados e o consumo dos recursos autorizados. Nesse estágio, os recursos abrangidos pelo consentimento já estão definidos, seja por meio de seus identificadores, seja por sua modalidade de acesso. Ressalta-se que, mesmo após a autorização do consentimento, determinados recursos poderão permanecer condicionados à conclusão de etapas adicionais de aprovação, conforme as regras de governança e os processos de múltiplas alçadas da instituição.

• **REJECTED:** estado que indica a revogação ou o encerramento do consentimento, impossibilitando a continuidade do compartilhamento de dados. A transição para esse estado pode ocorrer por diferentes motivos, incluindo o término do prazo máximo para autorização e aprovação do consentimento, o vencimento de sua data de validade após a autorização ou uma revogação explícita solicitada pelo cliente.

![image-20261125-190755.png](../../../../../assets/2268332383/image-20261125-190755.png)

# Regras de transição de estados

## Transições de Estado

O consentimento poderá transicionar entre os estados conforme as condições estabelecidas a seguir:

**AWAITING_AUTHORISATION** pode transicionar para:

- **AUTHORISED:**

  - Quando o consentimento for aprovado pelo cliente durante a jornada de autorização, com a consequente definição dos recursos autorizados para compartilhamento.
- **REJECTED:**

  - Quando o consentimento não for autorizado dentro do SLA estabelecido, conforme as regras definidas no PRD do Consentimento;
  - Quando o cliente rejeitar explicitamente o consentimento durante a jornada de autorização.
  - Quando houverem erros que impeçam a continuidade do consentimento criado, ex. solicitação de compartilhamento de dados que resultem em um dos motivos de drop reason.

**AUTHORISED** pode transicionar para:

- **REJECTED:**

  - Quando o consentimento atingir sua data de validade;
  - Quando o cliente solicitar sua revogação por meio da área de gestão de consentimentos, seja na instituição receptora ou transmissora de dados;
  - Quando a instituição receptora ou transmissora identificar ou suspeitar de uma situação de fraude que justifique a revogação do consentimento.

**REJECTED:**

- O estado **REJECTED** é definitivo e representa o encerramento do ciclo de vida do consentimento. Uma vez atribuído, o consentimento **não poderá ser reativado ou transicionado para outro estado.**
