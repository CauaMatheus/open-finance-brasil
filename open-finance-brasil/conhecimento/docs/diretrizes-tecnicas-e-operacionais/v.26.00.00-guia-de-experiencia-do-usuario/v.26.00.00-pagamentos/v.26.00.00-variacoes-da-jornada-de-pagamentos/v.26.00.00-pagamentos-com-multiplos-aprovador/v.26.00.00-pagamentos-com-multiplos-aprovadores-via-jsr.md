---
id: "2219266638"
titulo: "v.26.00.00 Pagamentos com Múltiplos Aprovadores via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219266638/v.26.00.00+Pagamentos+com+M+ltiplos+Aprovadores+via+JSR"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Variações da jornada de Pagamentos > v.26.00.00 Pagamentos com Múltiplos Aprovadores"
historico: false
---

# v.26.00.00 Pagamentos com Múltiplos Aprovadores via JSR

Esta página reúne os requisitos e recomendações aplicáveis à jornada de pagamento sem redirecionamento com Pix via Open Finance com múltiplos aprovadores (múltipla alçada) via JSR.

## Etapas da jornada

2. Confirmação
3. Efetivação

**Nota**

Além dos requisitos e recomendações previstos nesta página, aplicam-se a esta jornada aqueles descritos em:

- [Pix via hybrid flow](../../v.26.00.00-pix/v.26.00.00-pix-via-hybrid-flow.md);
- [Pix com vencimento através de QR Code dinâmico via hybrid flow](../../v.26.00.00-pix-com-vencimento-atraves-de-qr-c/v.26.00.00-pix-com-vencimento-atraves-de-qr-code-dinamico-via-hybrid-f.md);
- [Pix Agendado via hybrid flow](../../v.26.00.00-pix-agendado/v.26.00.00-pix-agendado-via-hybrid-flow.md);
- [Pix Automático via hybrid flow](../../v.26.00.00-pix-automatico/v.26.00.00-pix-automatico-via-hybrid-flow.md);
- [Pix Saque e Pix Troco via hybrid flow](../../v.26.00.00-pix-saque-e-pix-troco/v.26.00.00-pix-saque-e-pix-troco-via-hybrid-flow.md);
- [Transferências Inteligentes via hybrid flow](../../v.26.00.00-transferencias-inteligentes/v.26.00.00-transferencias-inteligentes-via-hybrid-flow.md);

- Regulamentação e documentos do arranjo de pagamento vigentes.

**Atenção**

A jornada de [**Pix Saque e Pix Troco**](../../v.26.00.00-pix-saque-e-pix-troco/_index.md) não suporta pagamentos com múltiplos aprovadores.

Consulte a página [**Casos de erro de Pix Saque e Pix Troco**](../../v.26.00.00-pix-saque-e-pix-troco/v.26.00.00-casos-de-erro-de-pix-saque-e-pix-troco.md) para mais informações sobre os possíveis erros e como comunicá-los ao usuário durante a jornada.

---

# Etapa 2: Confirmação

**▸ Resumo**

Nesta etapa, o usuário solicitante:

- Confirma a solicitação utilizando as credenciais geradas na etapa de [**Efetivação**](../../../v.26.00.00-vinculacao-de-conta-jsr/v.26.00.00-vinculacao-de-conta-jsr-via-hybrid-flow.md)da Vinculação de Conta**.**

A ID deve:

- Comunicar a ITP sobre a necessidade de múltiplas aprovações da solicitação .
- Comunicar os demais aprovadores sobre a pendência de aprovação.

## Requisitos - ID

**Cenário: Dinâmica de aprovação**

- content.emoticon.white-check-mark `REQ.PG-13700` Seguir os poderes vigentes para movimentação de conta, conforme as políticas internas da instituição (Ex.: Estatutos e contratos sociais), assegurando que as jornadas de iniciação de pagamento adotem a mesma dinâmica de alçadas e filas de aprovação já aplicáveis a pagamentos fora do Open Finance, sem a criação de regras específicas.
- content.emoticon.white-check-mark `REQ.PG-13800` Estender para o âmbito do Open Finance os mecanismos já disponibilizados nos canais da instituição que permitam a representantes legais devidamente constituídos autorizar ou delegar poderes a outras pessoas.

**Cenário: Confirmação do usuário aprovador**

- content.emoticon.white-check-mark `REQ.PG-14400` Permitir a atuação do usuário aprovador de forma assíncrona após a confirmação do usuário solicitante.
- content.emoticon.white-check-mark `REQ.PG-14500` Exibir, no mínimo, as mesmas informações da transação apresentadas ao usuário solicitante na etapa de confirmação da transação.
- content.emoticon.white-check-mark `REQ.PG-14600` Exibir identificação do usuário solicitante.
- content.emoticon.white-check-mark `REQ.PG-14700` Quando aplicável, informar sobre demais pendências de aprovação.
- content.emoticon.white-check-mark `REQ.PG-14800` Informar o usuário aprovador sobre o prazo para atuação conforme o tipo de transação.
- content.emoticon.white-check-mark `REQ.PG-14900` Informar sobre a necessidade de reinício do processo se o prazo para aprovação expirar.

![image-20260624-163818.png](../../../../../../assets/2219266638/image-20260624-163818.png)

## Recomendações - ID

**Cenário: Confirmação do usuário aprovador**

- content.emoticon.bulb `REC.PG-04500` Permitir a atuação dos usuários aprovadores através do acesso ao ambiente Open Finance ou de outro fluxo já existente na instituição.
- content.emoticon.bulb `REC.PG-04600` Identificar o usuário solicitante através de seu nome e CPF (mascarado).

![image-20260624-163839.png](../../../../../../assets/2219266638/image-20260624-163839.png)

---

# Etapa 3: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, A ITP deve:

- Exibir o resultado da solicitação com a pendência de aprovação.
- Possibilitar que o usuário solicitante cancele a solicitação enquanto ainda estiver pendente de aprovações.

## Requisitos - ITP

**Cenário: Pendência de aprovação**

- content.emoticon.white-check-mark `REQ.PG-15100` Informar que a solicitação está pendente e será confirmada após aprovação dos demais aprovadores.
  Ex.: A transação só será concluída após confirmação de todos os aprovadores.
- content.emoticon.white-check-mark `REQ.PG-15200` Informar o usuário solicitante sobre o prazo para atuação dos demais representantes e da necessidade de reinício do processo se o prazo expirar. 
  Ex.: Os aprovadores têm até DD/MM/AAAA às HH:MM para confirmar a transação. Após essa data, uma nova ordem de pagamento deverá ser criada.

![image-20260624-163247.png](../../../../../../assets/2219266638/image-20260624-163247.png)

## Requisitos - ID

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-07999` Se o usuário solicitante cancelar a solicitação antes de todas as aprovações, informar aos usuários envolvidos sobre o cancelamento.

- content.emoticon.white-check-mark `REQ.PG-08000` Se o usuário tiver cancelado a solicitação, exibir os dados da solicitação cancelada.

![image-20260624-164500.png](../../../../../../assets/2219266638/image-20260624-164500.png)

---
