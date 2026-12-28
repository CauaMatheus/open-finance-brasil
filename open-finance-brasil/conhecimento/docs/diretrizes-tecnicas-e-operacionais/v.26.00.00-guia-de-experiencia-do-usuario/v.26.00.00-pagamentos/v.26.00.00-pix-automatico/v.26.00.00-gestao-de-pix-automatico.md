---
id: "2219259798"
titulo: "v.26.00.00 Gestão de Pix Automático"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219259798/v.26.00.00+Gest+o+de+Pix+Autom+tico"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Pix Automático"
historico: false
---

# v.26.00.00 Gestão de Pix Automático

Esta página reúne os requisitos e recomendações para gestão de **autorizações e transações de pagamentos com Pix Automático com ou sem redirecionamento (JSR)**, via Open Finance.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de Pix Automático na Instituição Iniciadora de Transação de Pagamento (ITP).

---

## Gestão das autorizações na ITP

![image-20260625-132634.png](../../../../../assets/2219259798/image-20260625-132634.png)

## Requisitos - ITP

![image-20260624-195607.png](../../../../../assets/2219259798/image-20260624-195607.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08300` Disponibilizar, dentro do ambiente Open Finance, ambiente para gestão de autorizações de pagamentos e pagamentos quando oferecer serviços de Pix Agendado, Pix Automático e/ou Transferências Inteligentes.
- content.emoticon.white-check-mark `REQ.PG-08400` Disponibilizar, dentro do Open Finance, ambiente para gestão de contas vinculadas, autorizações e pagamentos quando atuar também no escopo de compartilhamento de dados.
- content.emoticon.white-check-mark `REQ.PG-08500` Quando atuar no escopo de compartilhamento de dados, diferenciar, com clareza, a área para gestão de compartilhamento de dados da área para gestão de pagamentos.

![image-20260622-125637.png](../../../../../assets/2219259798/image-20260622-125637.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08601` Disponibilizar funcionalidade de consulta ao histórico das autorizações de pagamento e seus respectivos status.

![image-20260625-132841.png](../../../../../assets/2219259798/image-20260625-132841.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260625-132913.png](../../../../../assets/2219259798/image-20260625-132913.png)

**Cenário: Gestão das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08603` Disponibilizar funcionalidade de consulta, alteração e cancelamento das autorizações de pagamento ativas.

![image-20260625-133202.png](../../../../../assets/2219259798/image-20260625-133202.png)

**Cenário: Comprovante das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08605` Para o comprovante de cada autorização de pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06904` Exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`).

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

Ex.: Transações de valor fixo.

- content.emoticon.white-check-mark `REQ.PG-07201` Para transações de valor variável, exibir o valor máximo a ser transacionado, inclusive se o valor for indeterminado.

- content.emoticon.white-check-mark `REQ.PG-07202` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possuir Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

Ex.: Introdução à Música Clássica, Conta de Energia.

- content.emoticon.white-check-mark `REQ.PG-07204` Exibir o identificador do objeto da cobrança.
  Ex.: Número do contrato, código do usuário etc.

- content.emoticon.white-check-mark `REQ.PG-07205` Exibir a data de início do ciclo de cobrança da recorrência.
- content.emoticon.white-check-mark `REQ.PG-07206` Exibir a periodicidade dos pagamentos futuros conforme estabelecido pelo recebedor (Semanal, Mensal, Trimestral, Semestral ou Anual).
- content.emoticon.white-check-mark `REQ.PG-07207` Exibir a data de validade da autorização, inclusive quando for indeterminada.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07803` Informar que o uso do limite de crédito, quando contratado e disponível, é habilitado por padrão e que pode ser desabilitado na instituição de débito do usuário.

![image-20260625-133246.png](../../../../../assets/2219259798/image-20260625-133246.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

Ex.:

- Cancelado em DD/MM/AA às HH/MM/SS pelo pagador/recebedor.
- Expirado em DD/MM/AA.

![image-20260625-135935.png](../../../../../assets/2219259798/image-20260625-135935.png)

**Cenário: Alteração da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08901` Para autorizações ativas de cobranças com valor variável, manter o valor máximo não preenchido por padrão.
- content.emoticon.white-check-mark `REQ.PG-08902` Permitir que o usuário insira ou altere o valor máximo.
- content.emoticon.white-check-mark `REQ.PG-08903` Se o recebedor definir um valor mínimo por transação, informar o usuário que o valor máximo não pode ser inferior ao valor mínimo estabelecido pelo recebedor.
- content.emoticon.white-check-mark `REQ.PG-08904` Informar ao usuário, antes da confirmação, que se o valor máximo configurado for inferior ao valor de um pagamento agendado, o pagamento não será efetivado e o usuário poderá ser notificado para buscar outras formas de pagamento.
- content.emoticon.white-check-mark `REQ.PG-08905` Informar ao usuário, antes da confirmação, que o novo valor máximo se aplica apenas aos pagamentos ainda não agendados da recorrência.
- content.emoticon.white-check-mark `REQ.PG-08906` Seguir a regulação vigente para efetivação da alteração.

![image-20260625-133403.png](../../../../../assets/2219259798/image-20260625-133403.png)

**Cenário: Experiência de alteração da autorização de pagamento**

Na área de gestão de pagamento da ITP, o usuário pode ter a experiência de alteração de parâmetros como a ID, embora, no backend, esteja cancelando a autorização vigente e criando uma nova autorização de pagamento.

Nesses casos, o usuário deverá passar pelo fluxo completo, envolvendo o direcionamento para a ID, confirmação e redirecionamento para ITP para efetivação da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08907` Se a ITP disponibilizar a experiência de alteração da autorização de pagamento, exibir, na etapa de efetivação, mensagem informando que a autorização de pagamento anterior foi cancelada e substituída por um nova.

Ex.: **Tudo certo!** A autorização anterior foi cancelada e uma nova foi criada com a sua nova instituição.![image-20260624-202300.png](../../../../../assets/2219259798/image-20260624-202300.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08908` Permitir que o usuário cancele a autorização de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

![image-20260625-133523.png](../../../../../assets/2219259798/image-20260625-133523.png)

## Recomendações - ITP

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260616-190415.png](../../../../../assets/2219264345/image-20260616-190415.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215716.png](../../../../../assets/2219269236/image-20260624-215716.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260624-202734.png](../../../../../assets/2219259798/image-20260624-202734.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02401` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260625-133622.png](../../../../../assets/2219259798/image-20260625-133622.png)

**Cenário: Alteração das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02402` Permitir a gestão de recebimento de notificações para cada autorização ativa em uma única jornada.

![image-20260624-202941.png](../../../../../assets/2219259798/image-20260624-202941.png)

- content.emoticon.bulb `REC.PG-02403` Permitir a gestão de valor máximo para cada autorização ativa de valor variável em uma única jornada.

![image-20260624-203043.png](../../../../../assets/2219259798/image-20260624-203043.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.bulb `REC.PG-02406` Se o usuário tentar cancelar uma autorização de pagamento, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-02900` Se o usuário tentar cancelar uma autorização de pagamento, combinar a mensagem de confirmação com a informação obrigatória sobre a irreversibilidade do cancelamento.

Ex.: Essa ação não pode ser desfeita e resultará no cancelamento de todos os pagamentos futuros vinculados.![image-20260625-133726.png](../../../../../assets/2219259798/image-20260625-133726.png)

---

## Gestão dos pagamentos na ITP

![image-20260625-134053.png](../../../../../assets/2219259798/image-20260625-134053.png)

## Requisitos - ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260625-134107.png](../../../../../assets/2219259798/image-20260625-134107.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260625-134133.png](../../../../../assets/2219259798/image-20260625-134133.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07202` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possuir Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

Ex.: Introdução à Música Clássica, Conta de Energia.

- content.emoticon.white-check-mark `REQ.PG-07204` Exibir o identificador do objeto da cobrança.
  Ex.: Número do contrato, código do usuário etc.

- content.emoticon.white-check-mark `REQ.PG-07205` Exibir a data de início do ciclo de cobrança da recorrência.
- content.emoticon.white-check-mark `REQ.PG-07206` Exibir a periodicidade dos pagamentos futuros conforme estabelecido pelo recebedor (Semanal, Mensal, Trimestral, Semestral ou Anual).
- content.emoticon.white-check-mark `REQ.PG-07207` Exibir a data de validade da autorização, inclusive quando for indeterminada.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o comprovante do pagamento inicial avulso deve ser exibido na área de [**Gestão de Pix**](../v.26.00.00-pix/v.26.00.00-gestao-de-pix.md).

![image-20260625-141115.png](../../../../../assets/2219259798/image-20260625-141115.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

Ex.:

- Agendado para DD/MM/AA
- Cancelado em DD/MM/AA às HH/MM/SS pelo pagador/recebedor

![image-20260625-134531.png](../../../../../assets/2219259798/image-20260625-134531.png)

**Cenário: Cancelamento dos pagamentos agendados**

- content.emoticon.white-check-mark `REQ.PG-08913` Permitir que o usuário cancele os pagamentos agendados da recorrência.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

- content.emoticon.white-check-mark `REQ.PG-08914` Informar que o cancelamento de um pagamento agendado não impede que os pagamentos futuros da recorrência sejam agendados e efetivados.

![image-20260625-135030.png](../../../../../assets/2219259798/image-20260625-135030.png)

## Recomendações - ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

**Cenário: Cancelamento dos pagamentos**

- content.emoticon.bulb `REC.PG-03000` Se o usuário tentar cancelar um pagamento da recorrência, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-03001` Combinar a mensagem de confirmação com a informação obrigatória de que o cancelamento do pagamento atual não impede o agendamento dos pagamentos futuros, conforme os parâmetros da autorização ativa.

![image-20260625-134824.png](../../../../../assets/2219259798/image-20260625-134824.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de Pix Automático na Instituição Detentora de Conta (ID).

---

## Gestão das autorizações na ID

![image-20260625-135225.png](../../../../../assets/2219259798/image-20260625-135225.png)

## Requisitos - ID

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260624-205657.png](../../../../../assets/2219259798/image-20260624-205657.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08201` Disponibilizar, dentro do ambiente Open Finance, áreas para gestão de contas vinculadas, autorizações de pagamentos e pagamentos.
- content.emoticon.white-check-mark `REQ.PG-08202` Se apresentar Termos e Condições, exibi-los somente na área de gestão Open Finance.

![image-20260624-205802.png](../../../../../assets/2219259798/image-20260624-205802.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08601` Disponibilizar funcionalidade de consulta ao histórico das autorizações de pagamento e seus respectivos status.

![image-20260625-135308.png](../../../../../assets/2219259798/image-20260625-135308.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260625-135325.png](../../../../../assets/2219259798/image-20260625-135325.png)

[REQ.PG-08603: texto definido nesta mesma página]

![image-20260625-135432.png](../../../../../assets/2219259798/image-20260625-135432.png)

**Cenário: Comprovante das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08605` Para o comprovante de cada autorização de pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06904` Exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`).

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

Ex.: Transações de valor fixo.

- content.emoticon.white-check-mark `REQ.PG-07201` Para transações de valor variável, exibir o valor máximo a ser transacionado, inclusive se o valor for indeterminado.

- content.emoticon.white-check-mark `REQ.PG-07202` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possuir Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

Ex.: Introdução à Música Clássica, Conta de Energia.

- content.emoticon.white-check-mark `REQ.PG-07204` Exibir o identificador do objeto da cobrança.
  Ex.: Número do contrato, código do usuário etc.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07710` Informar que o uso do limite de crédito, quando disponível, em caso de transações com valor superior ao saldo disponível é habilitado por padrão.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

![image-20261001-153023.png](../../../../../assets/2219259798/image-20261001-153023.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

Ex.:

- Cancelado em DD/MM/AA às HH/MM/SS pelo pagador/recebedor.
- Expirado em DD/MM/AA.

![image-20260625-135906.png](../../../../../assets/2219259798/image-20260625-135906.png)

[REQ.PG-08901 a 08906: texto definido nesta mesma página]

- content.emoticon.white-check-mark `REQ.PG-08915` Para cada autorização ativa, caso o usuário possua limite de crédito contratado, manter seu uso ativado por padrão e permitir que o usuário desative seu uso.

- content.emoticon.white-check-mark `REQ.PG-08916` Para cada autorização ativa, manter o envio de notificações sobre a autorização ativado por padrão e permitir que o usuário desative.

![image-20260625-135531.png](../../../../../assets/2219259798/image-20260625-135531.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08908` Permitir que o usuário cancele a autorização de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

![image-20260625-143328.png](../../../../../assets/2219259798/image-20260625-143328.png)

## Recomendações - ID

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260615-204630.png](../../../../../assets/2219264345/image-20260615-204630.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215939.png](../../../../../assets/2219269236/image-20260624-215939.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260624-212011.png](../../../../../assets/2219259798/image-20260624-212011.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02401` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260625-140417.png](../../../../../assets/2219259798/image-20260625-140417.png)

[REC.PG-02402: texto definido nesta mesma página]

![image-20260624-212208.png](../../../../../assets/2219259798/image-20260624-212208.png)

[REC.PG-02403: texto definido nesta mesma página]

![image-20260624-212252.png](../../../../../assets/2219259798/image-20260624-212252.png)

- content.emoticon.bulb `REC.PG-02404` Se o usuário possuir limite de crédito contratado, permitir a gestão de seu uso para cada autorização ativa em uma única jornada.

![image-20260624-212401.png](../../../../../assets/2219259798/image-20260624-212401.png)

[REC.PG-02406: texto definido nesta mesma página]

- content.emoticon.bulb `REC.PG-02900` Se o usuário tentar cancelar uma autorização de pagamento, combinar a mensagem de confirmação com a informação obrigatória sobre a irreversibilidade do cancelamento.

Ex.: Essa ação não pode ser desfeita e resultará no cancelamento de todos os pagamentos futuros vinculados.![image-20260625-143437.png](../../../../../assets/2219259798/image-20260625-143437.png)

---

## Gestão dos pagamentos na ID

![image-20260625-140646.png](../../../../../assets/2219259798/image-20260625-140646.png)

## Requisitos - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260625-140730.png](../../../../../assets/2219259798/image-20260625-140730.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260625-140752.png](../../../../../assets/2219259798/image-20260625-140752.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07202` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possuir Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

Ex.: Introdução à Música Clássica, Conta de Energia.

- content.emoticon.white-check-mark `REQ.PG-07204` Exibir o identificador do objeto da cobrança.
  Ex.: Número do contrato, código do usuário etc.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o comprovante do pagamento inicial avulso, quando aplicável, deve ser exibido na área de **Gestão de Pix**.

![image-20260625-140953.png](../../../../../assets/2219259798/image-20260625-140953.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

Ex.:

- Agendado para DD/MM/AA
- Cancelado em DD/MM/AA às HH/MM/SS pelo pagador/recebedor

![image-20260625-141314.png](../../../../../assets/2219259798/image-20260625-141314.png)

**Cenário: Cancelamento dos pagamentos agendados**

[REQ.PG-08913: texto definido nesta mesma página]

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

[REQ.PG-08914: texto definido nesta mesma página]

![image-20260625-143618.png](../../../../../assets/2219259798/image-20260625-143618.png)

## Recomendações - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260625-141808.png](../../../../../assets/2219259798/image-20260625-141808.png)

**Cenário: Cancelamento dos pagamentos**

- content.emoticon.bulb `REC.PG-03000` Se o usuário tentar cancelar um pagamento da recorrência, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-03100` Combinar a mensagem de confirmação com a informação obrigatória de que o cancelamento do pagamento não impede a efetivação dos pagamentos futuros, conforme os parâmetros da autorização ativa.

Ex.: Tem certeza que quer cancelar este pagamento para Telefonia S/A? Esta ação é irreversível e não impede o agendamento dos pagamentos futuros.

![image-20260625-141930.png](../../../../../assets/2219259798/image-20260625-141930.png)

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
