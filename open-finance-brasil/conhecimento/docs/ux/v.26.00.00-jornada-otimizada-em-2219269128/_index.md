---
id: "2219269128"
titulo: "v.26.00.00 Jornada Otimizada em Vinculação de Conta (JSR)"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219269128/v.26.00.00+Jornada+Otimizada+em+Vincula+o+de+Conta+JSR"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Vinculação de Conta (JSR)"
historico: false
---

# v.26.00.00 Jornada Otimizada em Vinculação de Conta (JSR)

# Visão geral

A **Jornada Otimizada** é uma experiência integrada que permite ao usuário, em um mesmo fluxo, autorizar a vinculação de conta, na ITP, e o compartilhamento do saldo e limite da conta pagadora (ID) afim de dar suporte a esses pagamentos, respeitando que:

- As autorizações continuam sendo gerenciadas de forma independente.
- A experiência é apresentada ao usuário como parte natural da configuração do pagamento.

## Cancelamento de autorizações

O cancelamento segue o impacto esperado do ponto de vista do usuário:

- O usuário pode interromper o compartilhamento de dados sem cancelar o vínculo de conta existente.
- Ao cancelar o vínculo de conta, o compartilhamento de dados associado deixa de fazer sentido e deve ser cancelado automaticamente.

**Nota**

Se o usuário cancelar o compartilhamento de saldo e limite concedido via Jornada Otimizada e desejar posteriormente compartilhar seus dados da conta utilizada para pagamento, ele deverá compartilhar seus dados através da jornada completa de [**Compartilhamento de Dados**](https://openfinancebrasil.atlassian.net/wiki/spaces/GDEDU/pages/1944587776/NOVO+CIBA+Gest+o+de+Compartilhamento+de+Dados+PJ) para que a ITP volte a ter acesso a essas informações.

**Nota**

Consulte a página [**Gestão de Vinculação de Conta (JSR)**](../v.26.00.00-vinculacao-de-conta-j/v.26.00.00-gestao-de-vinculacao-de-conta-jsr.md) para informações sobre a gestão das vinculações de conta e dos compartilhamentos de saldo e limite da conta pagadora concedidos via Jornada Otimizada.

# Fluxos de telas da Jornada Otimizada

Os fluxos a seguir ilustram **onde e como** a **Jornada Otimizada** se integra à jornada de [**Vinculação de Conta**](../v.26.00.00-vinculacao-de-conta-j/v.26.00.00-vinculacao-de-conta-jsr-via-hybri.md), sem substituir os fluxos completos já descritos nos capítulos específicos.

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

**Jornada Otimizada** **em Vinculação de Conta**

![image-20260220-205450.png](../../../assets/2219269128/image-20260220-205450.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis ao compartilhamento de saldo e limite da conta pagadora via Jornada Otimizada durante a Vinculação de Conta.

# Etapas da jornada

1. Solicitação
3. Confirmação
5. Efetivação

## Cenário de referência

- Vinculação de Conta imediata entre ITP, dispositivo e ID com compartilhamento de saldo e limite da conta pagadora.
- Alçada simples.
- Redirecionamento entre instituições no mesmo dispositivo.

> Jornadas que envolvam [troca de dispositivo](../v.26.00.00-vinculacao-de-conta-j/v.26.00.00-vinculacao-de-conta-jsr-via-hybri-2219269011.md) devem observar as regras específicas previstas nas páginas correspondentes.

Além dos requisitos e recomendações previstos nesta página, aplicam-se a esta jornada aqueles descritos em:

- [Vinculação de Conta (JSR)](../v.26.00.00-vinculacao-de-conta-j/_index.md);
- Regulamentação e documentos do arranjo de pagamento vigentes.

# Etapa 1: Solicitação

**▸ Resumo**

- Nesta etapa, o usuário:

  - Inicia a jornada de vinculação de conta na Instituição Iniciadora de Transação de Pagamento (ITP).
  - Escolhe a Instituição Detentora de Conta (ID) que será utilizada para realizar os pagamentos sem redirecionamento.
  - Opcionalmente, autoriza o compartilhamento de saldo e limite da conta pagadora via Jornada Otimizada.
  - Revisa os dados configurados e visualiza as demais informações que compõem a solicitação a ser enviada à ID.

  A ITP deve:

  - Garantir uma experiência clara, segura e informativa.
  - Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
  - Permitir a seleção eficiente da ID.
  - Validar os dados inseridos, ocultar informações sensíveis.
  - Preparar a solicitação de vinculação de conta para envio à ID.
  - Quando aplicável, exibir mensagens de erro claras ao usuário.

## Requisitos - ITP

**Cenário: Compartilhamento de saldo e limite via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.VC-00700` Permitir o compartilhamento opcional do saldo e limite da conta pagadora do usuário através da Jornada Otimizada.
- content.emoticon.white-check-mark `REQ.VC-00800`Exibir a opção de compartilhamento de saldo e limite da conta pagadora desabilitada por padrão.
- content.emoticon.white-check-mark `REQ.VC-00900`Informar, na tela de solicitação, que o saldo e o limite estão sendo compartilhados.
- content.emoticon.white-check-mark `REQ.VC-01000` Exibir, na tela de solicitação, o escopo dos dados compartilhados.​
- content.emoticon.forbidden `REQ.VC-01100` Não exibir qualquer aspecto que desvie o foco do usuário de confirmar o compartilhamento de saldo e limite da conta de débito, como, por exemplo link, botão, imagem, texto, entre outros.

![image-20260610-184136.png](../../../assets/2219269128/image-20260610-184136.png)

---

# Etapa 3: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Se autentica na Instituição Detentora de Conta (ID).
- Em caso de múltiplas contas de débito, pode escolher a que deseja vincular.
- Revisa as informações do vínculo enviadas pela Instituição Iniciadora de Transação de Pagamento (ITP).
- Confirma a vinculação.

A ID deve:

- Garantir um ambiente seguro para autenticação.
- Exibir o resumo da vinculação com informação sobre o compartilhamento do saldo e limite da conta com a ITP.
- Permitir a edição da conta de débito, em caso de múltiplas contas.
- Viabilizar a confirmação com o mínimo de fricção.
- Quando aplicável, exibir mensagens de erro claras ao usuário.
- Comunicar o resultado da autorização à ITP.

## Requisitos - ID

**Cenário: Compartilhamento de saldo e limite da conta via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.VC-05600` Informar, na tela de confirmação, que o saldo e o limite da conta estão sendo compartilhados.
- content.emoticon.white-check-mark `REQ.VC-05700` Exibir, na tela de confirmação, o escopo dos dados compartilhados.​

![image-20260713-173200.png](../../../assets/2219269128/image-20260713-173200.png)

---

# Etapa 5: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- É recebido no ambiente da Instituição Iniciadora de Transação de Pagamento (ITP) onde visualiza o resultado da vinculação de conta e do compartilhamento de saldo e limite da conta pagadora via Jornada Otimizada.

A ITP deve:

- Apresentar com clareza o resultado da transação, com mensagens claras de sucesso ou falha.
- Disponibilizar os detalhes da transação e acesso ao comprovante.
- Quando aplicável, exibir mensagens de erro ou pendências, como autorizações em múltiplas alçadas, transações temporizadas ou indisponibilidade momentânea dos sistemas.

## Requisitos - ITP

**Cenário: Compartilhamento do saldo e limite da conta via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.VC-07100` Informar que o compartilhamento de saldo e limite pode ser cancelado a qualquer momento na área de gestão.
- content.emoticon.white-check-mark `REQ.VC-07200` Informar que o cancelamento do compartilhamento de saldo e limite não cancela o vínculo de conta.
- content.emoticon.white-check-mark `REQ.VC-07300` Informar que o cancelamento do vínculo também cancela o compartilhamento de saldo e limite.

![image-20260624-171913.png](../../../assets/2219269128/image-20260624-171913.png)

## Páginas desta seção

- [v.26.00.00 Casos de erro da Jornada Otimizada na Vinculação de Conta](v.26.00.00-casos-de-erro-da-jornada-otimizad.md)
