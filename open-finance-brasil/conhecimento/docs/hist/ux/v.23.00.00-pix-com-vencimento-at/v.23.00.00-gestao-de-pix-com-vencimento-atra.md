---
id: "2090638648"
titulo: "v.23.00.00 Gestão de Pix com vencimento através de QR Code dinâmico"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090638648/v.23.00.00+Gest+o+de+Pix+com+vencimento+atrav+s+de+QR+Code+din+mico"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix com vencimento através de QR Code dinâmico"
historico: true
---

# v.23.00.00 Gestão de Pix com vencimento através de QR Code dinâmico

Esta página reúne os requisitos e recomendações para gestão de **transações de pagamentos com Pix com vencimento através de QR Code dinâmico** **com ou sem redirecionamento (JSR)**, via Open Finance.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de pagamentos com Pix com vencimento através de QR Code dinâmico na Instituição Iniciadora de Transação de Pagamento (ITP).

---

## Gestão dos pagamentos na ITP

![image-20260625-124142.png](../../../../assets/2219255225/image-20260625-124142.png)

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260617-203701.png](../../../../assets/2219255225/image-20260617-203701.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08300` Disponibilizar, dentro do ambiente Open Finance, ambiente para gestão de autorizações de pagamentos e pagamentos quando oferecer serviços de Pix Saque e Pix Troco, Pix Agendado, Pix Automático e/ou Transferências Inteligentes.
- content.emoticon.white-check-mark `REQ.PG-08400` Disponibilizar, dentro do Open Finance, ambiente para gestão de contas vinculadas, autorizações e pagamentos quando atuar também no escopo de compartilhamento de dados.
- content.emoticon.white-check-mark `REQ.PG-08500` Quando atuar no escopo de compartilhamento de dados, diferenciar, com clareza, a área para gestão de compartilhamento de dados da área para gestão de pagamentos.

- content.emoticon.white-check-mark `REQ.PG-08600` Quando a área de gestão de pagamentos não for obrigatória, diferenciar, com clareza, no histórico, os pagamentos realizados via Open Finance daqueles realizados diretamente na instituição.  
  Ex.: filtros ou iconografia.

![image-20260617-203752.png](../../../../assets/2219255225/image-20260617-203752.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260625-124932.png](../../../../assets/2219255225/image-20260625-124932.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260625-124902.png](../../../../assets/2219255225/image-20260625-124902.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

**Nota**

Para pagamento agendado, consulte a página[**Pix Agendado**](../v.23.00.00-pix-agendado/_index.md).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260617-205418.png](../../../../assets/2219255225/image-20260617-205418.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260617-205731.png](../../../../assets/2219255225/image-20260617-205731.png)

## Recomendações - ITP

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260617-205914.png](../../../../assets/2219255225/image-20260617-205914.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260625-131234.png](../../../../assets/2219255225/image-20260625-131234.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260617-205944.png](../../../../assets/2219255225/image-20260617-205944.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260625-124816.png](../../../../assets/2219255225/image-20260625-124816.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de pagamentos com Pix com vencimento através de QR Code dinâmico na Instituição Detentora de Conta (ID).

---

## Gestão dos pagamentos na ID

![image-20260625-124747.png](../../../../assets/2219255225/image-20260625-124747.png)

## Requisitos - ID

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260618-133857.png](../../../../assets/2219255225/image-20260618-133857.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08201` Disponibilizar, dentro do ambiente Open Finance, áreas para gestão de contas vinculadas, autorizações de pagamentos e pagamentos.
- content.emoticon.white-check-mark `REQ.PG-08202` Se apresentar Termos e Condições, exibi-los somente na área de gestão Open Finance.

![image-20260618-133946.png](../../../../assets/2219255225/image-20260618-133946.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260625-124529.png](../../../../assets/2219255225/image-20260625-124529.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260625-124453.png](../../../../assets/2219255225/image-20260625-124453.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

**Nota**

Para pagamento agendado, consulte a página **Pix Agendado**.

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260625-124406.png](../../../../assets/2219255225/image-20260625-124406.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260618-134752.png](../../../../assets/2219255225/image-20260618-134752.png)

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260618-142734.png](../../../../assets/2219255225/image-20260618-142734.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215939.png](../../../../assets/2219269236/image-20260624-215939.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260618-142812.png](../../../../assets/2219255225/image-20260618-142812.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260625-124639.png](../../../../assets/2219255225/image-20260625-124639.png)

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
