---
id: "2219269011"
titulo: "v.26.00.00 Vinculação de Conta (JSR) via hybrid flow com hand-off"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219269011/v.26.00.00+Vincula+o+de+Conta+JSR+via+hybrid+flow+com+hand-off"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Vinculação de Conta (JSR)"
historico: false
---

# v.26.00.00 Vinculação de Conta (JSR) via hybrid flow com hand-off

# Visão geral

A Jornada de Iniciação de Pagamento via hybrid flow com hand-off é usada quando há mudança de dispositivo (aplicativo móvel ou desktop) nas etapas de Direcionamento ITP > ID e Redirecionamento ID > ITP.

Por exemplo, o usuário inicia a jornada no aplicativo móvel da ITP, é direcionado para o ambiente desktop da ID e volta para o aplicativo móvel da ITP.

Nesses casos, ambas instituições precisam garantir que as transições sejam seguras, claras e com o mínimo de fricção possível para o usuário.

![image-20260112-175014.png](../../../../assets/2219269011/image-20260112-175014.png)

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) está sendo representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é a marca **Bratech**.

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à **jornada de Vinculação de Conta (JSR) via hybrid flow com hand-off**.

## Etapas da jornada

2. Direcionamento
4. Redirecionamento

## Cenário de referência

- Vinculação de Conta imediata entre ITP, dispositivo e ID.
- Alçada simples.
- Redirecionamento entre instituições em dispositivos diferentes.

> Jornadas que envolvam o [compartilhamento de saldo e limite via Jornada Otimizada](v.26.00.00-jornada-otimizada-em-vinculacao-de/_index.md) devem observar as regras específicas previstas nas páginas correspondentes.

---

# Etapa 2: Direcionamento

**▸ Resumo**

Após o usuário iniciar a solicitação de vinculação de conta, a Instituição Iniciadora de Transação de Pagamento (ITP) deve direcionar o usuário para o ambiente - aplicativo móvel ou desktop *-* da Instituição Detentora de Conta (ID) para que o usuário revise e confirme (ou cancele) a solicitação.

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.VC-02400` Durante o direcionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o direcionamento.
- content.emoticon.white-check-mark `REQ.VC-02500` Na tela do direcionamento, informar que o direcionamento está em andamento.
  Ex.: Estamos te direcionando para confirmar a operação.
- content.emoticon.white-check-mark `REQ.VC-02600` Na tela do direcionamento, informar que o direcionamento é seguro.
  Ex.: Direcionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.VC-02700` Na tela do direcionamento, informar que o usuário possui até 15 minutos para confirmar a vinculação de conta na ID.
  Ex.: Você tem até 15 minutos para confirmar a operação.

![image-20260611-170904.png](../../../../assets/2219269011/image-20260611-170904.png)

## Requisitos - ID

**Cenário: Recepção do usuário**

- content.emoticon.white-check-mark `REQ.VC-02701` Para direcionamento da ITP em desktop para o aplicativo da ID, receber o usuário com mensagem contendo instruções para continuidade da jornada.

![image-20260611-170945.png](../../../../assets/2219269011/image-20260611-170945.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.VC-01200` Se a jornada for interrompida nesta etapa, permitir que o usuário retome-a facilmente através dos canais digitais da ITP.
- content.emoticon.bulb `REC.VC-01300` Utilizar elementos visuais e textuais que reforcem o direcionamento, como loaders, animações, barras de progresso ou indicadores visuais.

- content.emoticon.bulb `REC.VC-01301` Utilizar o menor número de interações possível para reduzir a fricção na jornada.
- content.emoticon.bulb `REC.VC-01302` Exibir mensagem amigável e contextualizada na tela de transição, destacando as vantagens do direcionamento.
- content.emoticon.bulb `REC.VC-01303` No desktop, seguir o padrão visual do aplicativo da instituição para garantir segurança e familiaridade ao usuário.
- content.emoticon.bulb `REC.VC-01304` Para facilitar o direcionamento do usuário do desktopda ITP para o aplicativo da ID, utilizar mecanismos como QR code dinâmico, código de ativação, entre outros.
- content.emoticon.bulb `REC.VC-01305` Utilizar DeepLinknas jornadas iniciadas em dispositivos móveis.
- content.emoticon.bulb `REC.VC-01306` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

![image-20260415-135610.png](../../../../assets/2219269011/image-20260415-135610.png)

## Recomendações - ID

**Cenário: Recepção do usuário**

- content.emoticon.bulb `REC.VC-01307` Se a ID possuir mais de um canal disponível - aplicativo ou ambiente desktop *-*, disponibilizar a opção de acesso que julgar mais apropriada para a experiência do seu usuário.

---

# Etapa 4: Redirecionamento

**▸ Resumo**

Após o usuário confirmar, cancelar ou o tempo da solicitação expirar, a Instituição Detentora de Conta (ID) deve redirecionar o usuário para o ambiente - aplicativo móvel ou desktop *-* da Instituição Iniciadora de Transação de Pagamento (ITP) para que ele possa visualizar o resultado da solicitação.

## Requisitos - ID

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.VC-06199` Informar que a próxima etapa será o retorno para a ITP.

- content.emoticon.white-check-mark `REQ.VC-06200` Durante o redirecionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o redirecionamento.
- content.emoticon.white-check-mark `REQ.VC-06300` Na tela do redirecionamento, informar que o redirecionamento está em andamento.
  Ex.: Aguarde enquanto te redirecionamos para concluir a vinculação.
- content.emoticon.white-check-mark `REQ.VC-06400` Na tela do redirecionamento, informar que o redirecionamento é seguro.
  Ex.: Redirecionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.VC-06500` Na tela do redirecionamento, informar que o redirecionamento é necessário para efetivação da operação.
  Ex.: Aguarde enquanto te redirecionamos para concluir a vinculação.

![image-20260611-171800.png](../../../../assets/2219269011/image-20260611-171800.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.VC-01700` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260611-172042.png](../../../../assets/2219269011/image-20260611-172042.png)
