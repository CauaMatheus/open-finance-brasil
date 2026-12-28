---
id: "2219257911"
titulo: "v.26.00.00 Notificações de Pix Agendado"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219257911/v.26.00.00+Notifica+es+de+Pix+Agendado"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Pix Agendado"
historico: false
---

# v.26.00.00 Notificações de Pix Agendado

Esta página reúne os requisitos e recomendações referentes ao envio de notificações durante a jornada do Pix Agendado, inclusive para alterações e cancelamentos feitos através da área de gestão. Essas comunicações podem ser feitas pela Instituição Iniciadora de Transação de Pagamento (ITP) ou pela Instituição Detentora de Conta (ID), conforme definido pelo arranjo de pagamento.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

# Notificações sobre as autorizações

## Requisitos - ITP

**Cenário: Sobre a autorização de pagamento**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.white-check-mark `REQ.PG-10800` Notificar o usuário sobre o sucesso ou o insucesso da autorização do agendamento, informando o motivo em caso de insucesso, conforme as regras do arranjo de pagamento.

![image-20260623-184447.png](../../../../../assets/2219257911/image-20260623-184447.png)

---

# Notificações sobre os pagamentos

## Requisitos - ID

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha da instituição.

- content.emoticon.white-check-mark `REQ.PG-09000` Notificar o usuário sobre o sucesso ou o insucesso do pagamento, informando o motivo em caso de insucesso, conforme as regras do arranjo de pagamento.

Ex.: O Pix Agendado no valor de R$100,00 foi enviado para João Rodrigues da Silva CPF ***.345.678-**.![image-20260623-174012.png](../../../../../assets/2219257911/image-20260623-174012.png)

- content.emoticon.white-check-mark `REQ.PG-09001` Notificar o usuário se a conta recebedora for encerrada, informando-o de que esse é o motivo para a não efetivação do pagamento atual e dos futuros.

Ex.: O Pix Agendado para João Rodrigues (R$ 100,00) não foi realizado porque a conta do recebedor foi encerrada. Altere a conta na Área de Gestão.

![image-20260623-174046.png](../../../../../assets/2219257911/image-20260623-174046.png)

## Recomendações - ID

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.bulb `REC.PG-03200` Na notificação de encerramento da conta do recebedor, direcionar o usuário para a jornada de Alteração/Cancelamento da autorização de pagamento, a fim de possibilitar a manutenção dos pagamentos com o cadastro de uma nova conta recebedora.

Ex.: O Pix Agendado para João Rodrigues (R$ 100,00) não foi realizado porque a conta do recebedor foi encerrada. Altere a conta na Área de Gestão.

![image-20260623-183131.png](../../../../../assets/2219257911/image-20260623-183131.png)

---
