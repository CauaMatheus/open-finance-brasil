---
id: "2219266175"
titulo: "v.26.00.00 Pagamentos via hybrid flow com hand-off"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219266175/v.26.00.00+Pagamentos+via+hybrid+flow+com+hand-off"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Variações da jornada de Pagamentos"
historico: false
---

# v.26.00.00 Pagamentos via hybrid flow com hand-off

# Visão geral

A Jornada de Iniciação de Pagamento via Hybrid flow com Hand-off é usada quando há mudança de dispositivo (aplicativo móvel ou desktop) nas etapas de Direcionamento ITP > ID e Redirecionamento ID > ITP.

Por exemplo, o usuário inicia a jornada no aplicativo móvel da ITP, é direcionado para o ambiente desktop da ID e volta para o aplicativo móvel da ITP.

Nesses casos, ambas instituições precisam garantir que as transições sejam seguras, claras e com o mínimo de fricção possível para o usuário.

![image-20260112-175014.png](../../../../../assets/2219269011/image-20260112-175014.png)

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) está sendo representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é a marca **Bratech**.

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis às **jornadas de Pagamento** via Open Finance com uso de Hybrid Flow com Hand-off.

## Etapas da jornada

2. Direcionamento
4. Redirecionamento

Além dos requisitos e recomendações previstos nesta página, aplicam-se a esta jornada aqueles descritos nas etapas de **Direcionamento** em:

- [Pix via Hybrid Flow](../v.26.00.00-pix/v.26.00.00-pix-via-hybrid-flow.md);
- [Pix com vencimento através de QR Code dinâmico via Hybrid Flow](../v.26.00.00-pix-com-vencimento-atraves-de-qr-c/v.26.00.00-pix-com-vencimento-atraves-de-qr-code-dinamico-via-hybrid-f.md);
- [Pix Agendado via Hybrid Flow](../v.26.00.00-pix-agendado/v.26.00.00-pix-agendado-via-hybrid-flow.md);
- [Pix Automático via Hybrid Flow](../v.26.00.00-pix-automatico/v.26.00.00-pix-automatico-via-hybrid-flow.md);
- [Transferências Inteligentes via Hybrid Flow](../v.26.00.00-transferencias-inteligentes/v.26.00.00-transferencias-inteligentes-via-hybrid-flow.md);
- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 2: Direcionamento

Após o usuário iniciar a solicitação de pagamento, a Instituição Iniciadora de Transação de Pagamento (ITP) deve direcionar o usuário para o ambiente - app ou browser (desktop) *-* da Instituição Detentora de Conta (ID) para que o usuário revise e confirme (ou cancele) a solicitação.

## **Requisitos - ITP**

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.PG-03200` Durante o direcionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o direcionamento.
- content.emoticon.white-check-mark `REQ.PG-03300` Na tela do direcionamento, informar que o direcionamento está em andamento.
  Ex.: Estamos te direcionando para confirmar a operação.
- content.emoticon.white-check-mark `REQ.PG-03400` Na tela do direcionamento, informar que o direcionamento é seguro.
  Ex.: Direcionamento com a segurança Open Finance.

- content.emoticon.white-check-mark `REQ.PG-03402` Na tela do direcionamento, informar o tempo que o usuário possui para confirmar a solicitação de autorização de pagamento na ID conforme definido pelo tipo de transação.
  Ex.: Você tem até xx minutos para confirmar a transação

![image-20251123-170315.png](../../../../../assets/2219269011/image-20251123-170315.png)

## Requisitos - ID

**Cenário: Recepção do usuário**

- content.emoticon.white-check-mark `REQ.PG-03403` Para direcionamento do ambiente desktopda ITP para aplicativo da ID, receber o usuário com mensagem com instruções para continuidade da jornada.

![image-20251123-170436.png](../../../../../assets/2219269011/image-20251123-170436.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-01200` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

- content.emoticon.bulb `REC.PG-01201` Utilizar o menor número de interações possível para reduzir a fricção na jornada.
- content.emoticon.bulb `REC.PG-01202` Exibir mensagem amigável e contextualizada na tela de transição, destacando as vantagens do direcionamento.

- content.emoticon.bulb `REC.PG-01500` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

- content.emoticon.bulb `REC.PG-01501` No ambiente desktop, seguir o padrão visual do aplicativo da instituição para garantir segurança e familiaridade ao usuário.

- content.emoticon.bulb `REC.PG-01502` Para facilitar o direcionamento do usuário do ambiente desktopda ITP para o aplicativo da ID, utilizar mecanismos como QR code dinâmico, código de ativação, entre outros.
- content.emoticon.bulb `REC.PG-01503` Utilizar DeepLinknas jornadas iniciadas em dispositivos móveis.

![image-20251123-170806.png](../../../../../assets/2219269011/image-20251123-170806.png)

## Recomendações - ID

**Cenário: Recepção do usuário**

- content.emoticon.bulb `REC.PG-01504` Se a ID possuir mais de um canal disponível - aplicativo ou ambiente desktop *-*, disponibilizar a opção de acesso que julgar mais apropriada para a experiência do seu usuário.

---

# Etapa 4: Redirecionamento

Após o usuário confirmar, cancelar ou o tempo da solicitação expirar, a Instituição Detentora de Conta (ID) deve redirecionar o usuário para o ambiente - app ou browser (desktop) *-* da Instituição Iniciadora de Transação de Pagamento (ITP) para que ele possa visualizar o resultado da solicitação.

## Requisitos - ID

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.PG-06299` Exibir mensagem informando que a próxima etapa será o retorno para a ITP.

## Requisitos - ID

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.PG-06300` Durante o redirecionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o redirecionamento.
- content.emoticon.white-check-mark `REQ.PG-06400` Na tela do redirecionamento, informar que o redirecionamento está em andamento.
  Ex.: Aguarde enquanto te redirecionamos para concluir a operação.
- content.emoticon.white-check-mark `REQ.PG-06500` Na tela do redirecionamento, informar que o redirecionamento é seguro.
  Ex.: Redirecionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.PG-06600` Na tela do redirecionamento, informar que o redirecionamento é necessário para efetivação da operação.
  Ex.: Aguarde enquanto te redirecionamos para concluir a operação.

![image-20251123-171103.png](../../../../../assets/2219269011/image-20251123-171103.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-01505` No ambiente desktop,ao identificar que o usuário confirmou, cancelou ou que o tempo expirou, exibir a página de redirecionamento para a ITP.

![image-20251123-171345.png](../../../../../assets/2219269011/image-20251123-171345.png)

---
