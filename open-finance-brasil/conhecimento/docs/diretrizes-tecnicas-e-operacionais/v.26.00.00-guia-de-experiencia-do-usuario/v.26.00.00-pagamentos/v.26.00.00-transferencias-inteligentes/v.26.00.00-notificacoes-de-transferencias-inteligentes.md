---
id: "2219265569"
titulo: "v.26.00.00 Notificações de Transferências Inteligentes"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219265569/v.26.00.00+Notifica+es+de+Transfer+ncias+Inteligentes"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Transferências Inteligentes"
historico: false
---

# v.26.00.00 Notificações de Transferências Inteligentes

Esta página reúne os requisitos relacionados à comunicação com o usuário e ao envio de notificações durante a jornada de Transferências Inteligentes, inclusive para alterações e cancelamentos feitos através da área de gestão. Essas comunicações podem ser feitas pela Instituição Iniciadora de Transação de Pagamento (ITP) ou pela Instituição Detentora de Conta (ID), conforme definido pelo arranjo de pagamento.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

# Notificações na ITP

## Requisitos - ITP

**Cenário: Sobre a autorização de pagamento**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.white-check-mark `REQ.PG-11100` Notificar o usuário sobre o sucesso ou falha da autorização de pagamento, informando o motivo em caso de falha, conforme as regras do arranjo de pagamento.

![image-20251123-165918.png](../../../../../assets/2219265569/image-20251123-165918.png)

## Recomendações - ITP

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.bulb `REC.PG-03200` Na notificação de encerramento da conta do recebedor, direcionar o usuário para a jornada de Alteração/Cancelamento da autorização de pagamento, a fim de possibilitar a manutenção dos pagamentos com o cadastro de uma nova conta recebedora.

Ex.: O Pix de R$ 500,00 da sua Gestão Financeira Inteligente para sua conta da Wiscredi falhou porque essa conta foi encerrada. Acesse a área de gestão e altere a conta.![image-20251123-170112.png](../../../../../assets/2219265569/image-20251123-170112.png)

---

# Notificações na ID

## Requisitos - ID

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha da instituição.

- content.emoticon.white-check-mark `REQ.PG-09000` Notificar o usuário sobre o sucesso ou o insucesso do pagamento, informando o motivo em caso de insucesso, conforme as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-09001` Notificar o usuário se a conta recebedora for encerrada, informando-o de que esse é o motivo para a não efetivação do pagamento atual e dos futuros.

Ex.: O Pix de R$ 500,00 da sua Gestão Financeira Inteligente para sua conta da Wiscredi falhou porque essa conta foi encerrada. Acesse a área de gestão e altere a conta.

![image-20260108-154432.png](../../../../../assets/2219265569/image-20260108-154432.png)

---
