---
id: "2090636985"
titulo: "v.23.00.00 Gestão de Pix"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090636985/v.23.00.00+Gest+o+de+Pix"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix"
historico: true
---

# v.23.00.00 Gestão de Pix

Esta página reúne os requisitos e recomendações para **gestão de transações de pagamentos imediatos com Pix** **com ou sem redirecionamento (JSR)**, via Open Finance.

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de Pix na Instituição Iniciadora de Transação de Pagamento (ITP).

---

## Gestão dos pagamentos na ITP

![image-20260616-191143.png](../../../../assets/2219253562/image-20260616-191143.png)

## Requisitos - ITP

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260615-200221.png](../../../../assets/2219266363/image-20260615-200221.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08300` Disponibilizar, dentro do ambiente Open Finance, ambiente para gestão de autorizações de pagamentos e pagamentos quando oferecer serviços de Pix Saque e Pix Troco, Pix Agendado, Pix Automático e/ou Transferências Inteligentes.
- content.emoticon.white-check-mark `REQ.PG-08400` Disponibilizar, dentro do Open Finance, ambiente para gestão de contas vinculadas, autorizações e pagamentos quando atuar também no escopo de compartilhamento de dados.
- content.emoticon.white-check-mark `REQ.PG-08500` Quando atuar no escopo de compartilhamento de dados, diferenciar, com clareza, a área para gestão de compartilhamento de dados da área para gestão de pagamentos.

![image-20260615-200442.png](../../../../assets/2219264345/image-20260615-200442.png)

- content.emoticon.white-check-mark `REQ.PG-08600` Quando a área de gestão de pagamentos não for obrigatória, diferenciar, com clareza, no histórico, os pagamentos realizados via Open Finance daqueles realizados diretamente na instituição.  
  Ex.: filtros ou iconografia.

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260615-203226.png](../../../../assets/2219253562/image-20260615-203226.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260616-190257.png](../../../../assets/2219253562/image-20260616-190257.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260616-190327.png](../../../../assets/2219253562/image-20260616-190327.png)

## Recomendações - ITP

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260616-190415.png](../../../../assets/2219264345/image-20260616-190415.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215716.png](../../../../assets/2219269236/image-20260624-215716.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260615-202302.png](../../../../assets/2219264345/image-20260615-202302.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260615-203307.png](../../../../assets/2219253562/image-20260615-203307.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de Pix na Instituição Detentora de Conta (ID).

---

## Gestão dos pagamentos na ID

![image-20260616-190811.png](../../../../assets/2219253562/image-20260616-190811.png)

## Requisitos - ID

[REQ.PG-08200: texto definido nesta mesma página]

![image-20260615-202641.png](../../../../assets/2219264345/image-20260615-202641.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08201` Disponibilizar, dentro do ambiente Open Finance, áreas para gestão de contas vinculadas, autorizações de pagamentos e pagamentos.
- content.emoticon.white-check-mark `REQ.PG-08202` Se apresentar Termos e Condições, exibi-los somente na área de gestão Open Finance.

![image-20260615-202836.png](../../../../assets/2219269236/image-20260615-202836.png)

[REQ.PG-08700: texto definido nesta mesma página]

[REQ.PG-08701 a 08702: texto definido nesta mesma página]

[REQ.PG-08703: texto definido nesta mesma página]

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260615-203634.png](../../../../assets/2219259798/image-20260615-203634.png)

[REQ.PG-08800: texto definido nesta mesma página]

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07900` Se o usuário tiver cancelado a solicitação, exibir mensagem confirmando o cancelamento da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08000` Se o usuário tiver cancelado a solicitação, exibir os dados da solicitação cancelada.

![image-20260616-190914.png](../../../../assets/2219253562/image-20260616-190914.png)

[REQ.PG-08900: texto definido nesta mesma página]

![image-20260616-190945.png](../../../../assets/2219253562/image-20260616-190945.png)

## Recomendações - ID

[REC.PG-02200 a 02300: texto definido nesta mesma página]

![image-20260615-204630.png](../../../../assets/2219264345/image-20260615-204630.png)

[REC.PG-02400: texto definido nesta mesma página]

![image-20260624-215939.png](../../../../assets/2219269236/image-20260624-215939.png)

[REC.PG-02500: texto definido nesta mesma página]

![image-20260615-204746.png](../../../../assets/2219264345/image-20260615-204746.png)

[REC.PG-02500: texto definido nesta mesma página]

![image-20260615-204903.png](../../../../assets/2219253562/image-20260615-204903.png)

---

## Status da iniciação de pagamentos

Para padronizar e facilitar o entendimento do usuário nas Jornadas de Iniciação de Pagamento, mostramos a seguir os status que devem ser apresentados ao usuário.

A tabela tem como objetivo deixar claro o De-Para entre o status apresentado para o usuário e os status técnicos das APIs.

Para exibir o status final ao usuário, deve-se seguir esta matriz de status do “Consentimento” vs Status “Payments”:

| **STATUS PARA O USUÁRIO FINAL** | **STATUS DE CONSENTIMENTO** | **STATUS DO** `GET/PIX/PAYMENTS/{PAYMENTID}` |
|---|---|---|
| **(Pagamento) Solicitado** | CONSUMED (Etapa de Efetivação) | `RCVD` (Received) |
| **(Pagamento) Agendado** | CONSUMED | `SCHD` (Processo de agendamento realizado) |
| **(Consentimento) Aguardando aprovação de multiplas alçadas** | PARTIALLY ACCEPTED | N/A |
| **(Pagamento) Pendente** | CONSUMED | `PDNG` (Pendente) |
| **(Pagamento) Em Processamento** | CONSUMED | `ACCP` (Pagamento pronto para ser enviado para liquidação)   `ACPD` (Pagamento enviado para liquidação) |
| **(Pagamento) Rejeitado pelo usuário ou detentor** | CONSUMED | `RJCT` (Rejeitado) |
| **(Pagamento) Concluído** | CONSUMED | `ACSC` (Pagamento liquidado) |
| **(Pagamento) Cancelado** | REJECTED<br>CONSUMED | N/A<br>`CANC` (Transação cancelada a pedido do usuário) |
| **Agendamento cancelado** | CONSUMED | `CANC` (Transação cancelada a pedido do usuário) |
| **(Pagamento) Solicitado** | AUTHORISED (Etapa de Efetivação) | `RCVD` (Received) |
| **(Pagamento) Pendente** | AUTHORISED | `PDNG` (Pendente) |
| **(Pagamento) Em Processamento** | AUTHORISED | `ACCP` (Pagamento pronto para ser enviado para liquidação)   `ACPD` (Pagamento enviado para liquidação) |
| **(Pagamento) Rejeitado pelo usuário ou detentor** | AUTHORISED | `RJCT` (Rejeitado) |
| **(Pagamento) Concluído** | AUTHORISED | `ACSC` (Pagamento liquidado) |
| **(Pagamento) Cancelado** | AUTHORISED | `CANC` (Transação cancelada a pedido do usuário) |
| **(Consentimento) Rejeitado pelo usuário ou detentor** | REJECTED | N/A |
| **(Consentimento) Revogado pelo usuário, pelo detentor ou pelo iniciador** | REVOKED | Qualquer status de pagamento que seja diferente de `RCVD` ou `SCHD` |
| **(Consentimento) Aguardando aprovação de multiplas alçadas** | PARTIALLY ACCEPTED | N/A |
| **(Consentimento) Aguardando aprovação** | AWAITING AUTHORISATION | N/A |
| **(Consentimento) atingiu o seu limite (Prazo ou valor)** | CONSUMED | `RJCT` (Rejeitado)<br>`ACSC` (Pagamento liquidado)   `CANC` (Transação cancelada a pedido do usuário) |

---
