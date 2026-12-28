---
id: "2090640523"
titulo: "v.23.00.00 Gestão de Pix Agendado"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090640523/v.23.00.00+Gest+o+de+Pix+Agendado"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix Agendado"
historico: true
---

# v.23.00.00 Gestão de Pix Agendado

Esta página reúne requisitos e recomendações para gestão **de autorizações e transações de pagamentos com** **Pix Agendado** **com ou sem redirecionamento** **(JSR)** via Open Finance.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de Pix Agendado na Instituição Iniciadora de Transação de Pagamento (ITP).

---

## Gestão das autorizações na ITP

![image-20260622-191510.png](../../../../assets/2219257100/image-20260622-191510.png)

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260622-133223.png](../../../../assets/2219257100/image-20260622-133223.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08300` Disponibilizar, dentro do ambiente Open Finance, ambiente para gestão de autorizações de pagamentos e pagamentos quando oferecer serviços de Pix Saque e Pix Troco, Pix Agendado, Pix Automático e/ou Transferências Inteligentes.
- content.emoticon.white-check-mark `REQ.PG-08400` Disponibilizar, dentro do Open Finance, ambiente para gestão de contas vinculadas, autorizações e pagamentos quando atuar também no escopo de compartilhamento de dados.
- content.emoticon.white-check-mark `REQ.PG-08500` Quando atuar no escopo de compartilhamento de dados, diferenciar, com clareza, a área para gestão de compartilhamento de dados da área para gestão de pagamentos.

![image-20260622-125637.png](../../../../assets/2219259798/image-20260622-125637.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08601` Disponibilizar funcionalidade de consulta ao histórico das autorizações de pagamento e seus respectivos status.

![image-20260623-131331.png](../../../../assets/2219257100/image-20260623-131331.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260622-133441.png](../../../../assets/2219257100/image-20260622-133441.png)

**Cenário: Gestão das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08604` Disponibilizar funcionalidade de consulta e cancelamento das autorizações de pagamento ativas.

![image-20260622-170359.png](../../../../assets/2219257100/image-20260622-170359.png)

**Cenário: Comprovante das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08605` Para o comprovante de cada autorização de pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

![image-20260622-170451.png](../../../../assets/2219257100/image-20260622-170451.png)

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06902` Para agendamentos únicos, exibir o Id (código de identificação) do pagamento.
- content.emoticon.white-check-mark `REQ.PG-06903` Para agendamentos recorrentes, exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`)

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07501` Exibir a data do agendamento único ou do primeiro pagamento da recorrência.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07801` Informar ao usuário que a transação estará sujeita à disponibilidade de saldo e limites transacionais da conta de débito no momento da efetivação do pagamento.    
  Ex.: O pagamento está sujeito à disponibilidade de saldo e limites da sua conta no momento da cobrança.

![image-20260622-170603.png](../../../../assets/2219257100/image-20260622-170603.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260623-131533.png](../../../../assets/2219257100/image-20260623-131533.png)

**Cenário: Experiência de alteração da autorização de pagamento**
Na área de gestão de pagamento da ITP, para evitar o reinício do processo de criação de uma autorização de pagamento, o usuário pode ter a experiência de alteração de parâmetros como data, recebedor ou ID, embora, no backend, esteja cancelando o agendamento vigente e criando uma nova autorização de agendamento.

Nesses casos, o usuário deverá passar pelo fluxo completo, envolvendo o direcionamento para a ID, confirmação e redirecionamento para ITP para efetivação da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08907` Se a ITP disponibilizar a experiência de alteração da autorização de pagamento, exibir, na etapa de efetivação, mensagem informando que a autorização de pagamento anterior foi cancelada e substituída por um nova.

Ex.: **Tudo certo!** Sua autorização anterior foi encerrado e uma novo foi criada com o novo valor.

![image-20260622-170734.png](../../../../assets/2219257100/image-20260622-170734.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08908` Permitir que o usuário cancele a autorização de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

Ex.: Você pode cancelar o pagamento até às 23:59 do dia anterior à data agendada.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

![image-20260622-171032.png](../../../../assets/2219257100/image-20260622-171032.png)

## Recomendações - ITP

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260622-171302.png](../../../../assets/2219257100/image-20260622-171302.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215716.png](../../../../assets/2219269236/image-20260624-215716.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260622-171427.png](../../../../assets/2219257100/image-20260622-171427.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02401` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260622-171747.png](../../../../assets/2219257100/image-20260622-171747.png)

**Cenário: Comprovante da autorização de pagamento**

- content.emoticon.bulb `REC.PG-02800` Informar ao usuário de que a transação estará sujeita à disponibilidade de saldo e limites transacionais na conta de débito no momento da efetivação do pagamento.

![image-20260622-171949.png](../../../../assets/2219257100/image-20260622-171949.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.bulb `REC.PG-02900` Se o usuário tentar cancelar uma autorização de pagamento, combinar a mensagem de confirmação com a informação obrigatória sobre a irreversibilidade do cancelamento.

Ex.: Deseja cancelar esse agendamento para João Rodrigues? Esta ação é irreversível e resultará no cancelamento de todos os pagamentos futuros vinculados.

![image-20260622-172136.png](../../../../assets/2219257100/image-20260622-172136.png)

---

## Gestão dos pagamentos na ITP

![image-20260623-132130.png](../../../../assets/2219257100/image-20260623-132130.png)

## Requisitos - ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260623-132508.png](../../../../assets/2219257100/image-20260623-132508.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260623-132700.png](../../../../assets/2219257100/image-20260623-132700.png)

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

![image-20260623-132908.png](../../../../assets/2219257100/image-20260623-132908.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260622-174548.png](../../../../assets/2219257100/image-20260622-174548.png)

**Cenário: Cancelamento dos pagamentos agendados**

- content.emoticon.white-check-mark `REQ.PG-08912` Informar que o cancelamento de um pagamento da recorrência não impede a efetivação dos pagamentos futuros.

![image-20260622-174940.png](../../../../assets/2219257100/image-20260622-174940.png)

## Recomendações - ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260623-133011.png](../../../../assets/2219257100/image-20260623-133011.png)

**Cenário: Cancelamento dos pagamentos**

- content.emoticon.bulb `REC.PG-03000` Se o usuário tentar cancelar um pagamento da recorrência, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-03100` Combinar a mensagem de confirmação com a informação obrigatória de que o cancelamento do pagamento não impede a efetivação dos pagamentos futuros, conforme os parâmetros da autorização ativa.

Ex.: Deseja cancelar este pagamento para João Rodrigues? Essa ação não pode ser desfeita e não impede o pagamento dos agendamentos futuros.

![image-20260622-175750.png](../../../../assets/2219257100/image-20260622-175750.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de Pix Agendado na Instituição Detentora de Conta (ID).

---

## Gestão das autorizações na ID

![image-20260622-191801.png](../../../../assets/2219257100/image-20260622-191801.png)

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260622-191949.png](../../../../assets/2219257100/image-20260622-191949.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08201` Disponibilizar, dentro do ambiente Open Finance, áreas para gestão de contas vinculadas, autorizações de pagamentos e pagamentos.
- content.emoticon.white-check-mark `REQ.PG-08202` Se apresentar Termos e Condições, exibi-los somente na área de gestão Open Finance.

![image-20260622-192220.png](../../../../assets/2219257100/image-20260622-192220.png)

[Trecho ausente na fonte oficial]

![image-20260622-192610.png](../../../../assets/2219257100/image-20260622-192610.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260622-192853.png](../../../../assets/2219257100/image-20260622-192853.png)

[Trecho ausente na fonte oficial]

![image-20260623-133258.png](../../../../assets/2219257100/image-20260623-133258.png)

[Trecho ausente na fonte oficial]

![image-20260623-133414.png](../../../../assets/2219257100/image-20260623-133414.png)

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06902` Para agendamentos únicos, exibir o Id (código de identificação) do pagamento.
- content.emoticon.white-check-mark `REQ.PG-06903` Para agendamentos recorrentes, exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`)

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07801` Informar ao usuário que a transação estará sujeita à disponibilidade de saldo e limites transacionais da conta de débito no momento da efetivação do pagamento.    
  Ex.: O pagamento está sujeito à disponibilidade de saldo e limites da sua conta no momento da cobrança.

![image-20260623-133541.png](../../../../assets/2219257100/image-20260623-133541.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260623-133745.png](../../../../assets/2219257100/image-20260623-133745.png)

[Trecho ausente na fonte oficial]

[Trecho ausente na fonte oficial]

Ex.: Você pode cancelar o pagamento até às 23:59 do dia anterior à data agendada.

[Trecho ausente na fonte oficial]

![image-20260623-133831.png](../../../../assets/2219257100/image-20260623-133831.png)

## Recomendações - ID

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260622-200942.png](../../../../assets/2219257100/image-20260622-200942.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215939.png](../../../../assets/2219269236/image-20260624-215939.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260622-201037.png](../../../../assets/2219257100/image-20260622-201037.png)

[Trecho ausente na fonte oficial]

![image-20260622-201137.png](../../../../assets/2219257100/image-20260622-201137.png)

- content.emoticon.white-check-mark `REQ.PG-07801` Informar que o uso do limite de crédito, quando disponível, em caso de transações com valor superior ao saldo disponível é habilitado por padrão

![image-20260622-201256.png](../../../../assets/2219257100/image-20260622-201256.png)

**Cenário: Cancelamento da autorização de pagamento**

[Trecho ausente na fonte oficial]

 Ex.: Deseja cancelar esse agendamento para João Rodrigues? Esta ação é irreversível e resultará no cancelamento de todos os pagamentos futuros vinculados.![image-20260623-133919.png](../../../../assets/2219257100/image-20260623-133919.png)

---

## Gestão dos pagamentos na ID

![image-20260623-134023.png](../../../../assets/2219257100/image-20260623-134023.png)

## Requisitos - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260623-134137.png](../../../../assets/2219257100/image-20260623-134137.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260623-134406.png](../../../../assets/2219257100/image-20260623-134406.png)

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

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

![image-20260622-203339.png](../../../../assets/2219257100/image-20260622-203339.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260623-123711.png](../../../../assets/2219257100/image-20260623-123711.png)

**Cenário: Cancelamento dos pagamentos agendados**

[Trecho ausente na fonte oficial]

![image-20260623-123753.png](../../../../assets/2219257100/image-20260623-123753.png)

## Recomendações - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260623-134528.png](../../../../assets/2219257100/image-20260623-134528.png)

[Trecho ausente na fonte oficial]

[Trecho ausente na fonte oficial]

Ex.: Deseja cancelar este pagamento para João Rodrigues? Essa ação não pode ser desfeita e não impede o pagamento dos agendamentos futuros.

![image-20260622-203712.png](../../../../assets/2219257100/image-20260622-203712.png)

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
