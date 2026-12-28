---
id: "2090644416"
titulo: "v.23.00.00 Notificações de Pix Automático"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090644416/v.23.00.00+Notifica+es+de+Pix+Autom+tico"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix Automático"
historico: true
---

# v.23.00.00 Notificações de Pix Automático

Esta página reúne os requisitos relacionados à comunicação com o usuário e ao envio de notificações durante a jornada de Pix Automático, inclusive para alterações e cancelamentos feitos através da área de gestão. Essas comunicações podem ser feitas pela Instituição Iniciadora de Transação de Pagamento (ITP) ou pela Instituição Detentora de Conta (ID), conforme definido pelo arranjo de pagamento.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

# Notificações na ITP

## Requisitos - ITP

**Cenário: Sobre a autorização de pagamento**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.white-check-mark `REQ.PG-11100` Notificar o usuário sobre o sucesso ou falha da autorização de pagamento, informando o motivo em caso de falha, conforme as regras do arranjo de pagamento.

![image-20251123-160743.png](https://openfinancebrasil.atlassian.net/wiki/plugins/servlet/confluence/placeholder/unknown-attachment?locale=pt_BR&version=2)

## Requisitos - ITP

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha do participante.

- content.emoticon.white-check-mark `REQ.PG-11200` Se a ITP ou recebedor disponibilizar notificações sobre agendamentos e pagamentos e o usuário as tiver habilitado, notificá-lo sobre tais eventos, inclusive em caso de falha, informando o motivo em caso de falha, conforme as regras do arranjo de pagamento.

![image-20251123-161822.png](https://openfinancebrasil.atlassian.net/wiki/plugins/servlet/confluence/placeholder/unknown-attachment?locale=pt_BR&version=2)

---

# Notificações na ID

## Requisitos - ID

[REQ.PG-11100: texto definido nesta mesma página]

![image-20251123-160944.png](https://openfinancebrasil.atlassian.net/wiki/plugins/servlet/confluence/placeholder/unknown-attachment?locale=pt_BR&version=2)

## Requisitos - ID

**Cenário: Sobre pagamentos**

**Nota**
A forma de envio da notificação é de livre escolha da instituição.

- content.emoticon.white-check-mark `REQ.PG-09000` Notificar o usuário sobre o sucesso ou o insucesso do pagamento, informando o motivo em caso de insucesso, conforme as regras do arranjo de pagamento.

![image-20251123-162116.png](https://openfinancebrasil.atlassian.net/wiki/plugins/servlet/confluence/placeholder/unknown-attachment?locale=pt_BR&version=2)

---
