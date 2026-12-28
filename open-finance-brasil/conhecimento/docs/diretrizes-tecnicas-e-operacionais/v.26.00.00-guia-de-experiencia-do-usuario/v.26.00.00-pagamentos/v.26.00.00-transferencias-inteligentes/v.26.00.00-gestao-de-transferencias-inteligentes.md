---
id: "2219264345"
titulo: "v.26.00.00 Gestão de Transferências Inteligentes"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219264345/v.26.00.00+Gest+o+de+Transfer+ncias+Inteligentes"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Transferências Inteligentes"
historico: false
---

# v.26.00.00 Gestão de Transferências Inteligentes

Esta página reúne os requisitos e recomendações para gestão de autorizações e transações de pagamentos com **Transferências Inteligentes via Open Finance com ou sem autorização de compartilhamento de saldo e limite via** [**Jornada Otimizada**](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-jornada-otimizada-em-transferencia/_index.md) **(JO)**.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de Transferências Inteligentes na Instituição Iniciadora de Transação de Pagamento (ITP).

---

## Gestão das autorizações na ITP

![image-20260624-140328.png](../../../../../assets/2219264345/image-20260624-140328.png)

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260615-200221.png](../../../../../assets/2219266363/image-20260615-200221.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08300` Disponibilizar, dentro do ambiente Open Finance, ambiente para gestão de autorizações de pagamentos e pagamentos quando oferecer serviços de Pix Agendado, Pix Automático e/ou Transferências Inteligentes.
- content.emoticon.white-check-mark `REQ.PG-08400` Disponibilizar, dentro do Open Finance, ambiente para gestão de contas vinculadas, autorizações e pagamentos quando atuar também no escopo de compartilhamento de dados.
- content.emoticon.white-check-mark `REQ.PG-08500` Quando atuar no escopo de compartilhamento de dados, diferenciar, com clareza, a área para gestão de compartilhamento de dados da área para gestão de pagamentos.

![image-20260615-200442.png](../../../../../assets/2219264345/image-20260615-200442.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08601` Disponibilizar funcionalidade de consulta ao histórico das autorizações de pagamento e seus respectivos status.

![image-20260623-185917.png](../../../../../assets/2219264345/image-20260623-185917.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260623-185938.png](../../../../../assets/2219264345/image-20260623-185938.png)

**Cenário: Gestão das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08603` Disponibilizar funcionalidade de consulta, alteração e cancelamento das autorizações de pagamento ativas.

![image-20260623-175734.png](../../../../../assets/2219264345/image-20260623-175734.png)

**Cenário: Comprovante das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08605` Para o comprovante de cada autorização de pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06904` Exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`).

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

**Nota**

Como as Transferências Inteligentes ocorrem exclusivamente entre contas de mesma titularidade, a ITP pode, se desejar, exibir as informações de identificação do pagador e do recebedor de forma consolidada no comprovante.

Ex.:
Titular
Maria da Silva

***.222.333-**.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07601` Exibir informações referentes às contas recebedoras e/ou ao acesso ao ambiente de gestão de contas recebedoras para a autorização específica, quando aplicável.

- content.emoticon.white-check-mark `REQ.PG-07602` Exibir a descrição dos gatilhos/objetivos de transferência.

- content.emoticon.white-check-mark `REQ.PG-07603` Exibir os limites transacionais, quando preenchidos.

- content.emoticon.white-check-mark `REQ.PG-07604` Exibir a data de início e data de validade da autorização conforme o parâmetro definido pelo usuário, seja por uma data específica, por prazo indeterminado ou pela condição de atingimento de um limite previamente estabelecido.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07803` Informar que o uso do limite de crédito, quando contratado e disponível, é habilitado por padrão e que pode ser desabilitado na instituição de débito do usuário.

![image-20260623-180237.png](../../../../../assets/2219264345/image-20260623-180237.png)

**Cenário: Alteração da autorização de pagamento**

- (seleção) `REQ.PG-07806` Quando a ITP não for a instituição detentora da conta recebedora, permitir que o usuário inclua, altere ou exclua contas recebedoras de mesma titularidade nas autorizações ativas.
- (seleção) `REQ.PG-07807` Se a ITP disponibilizar mais de uma opção de gatilho/objetivo de transferência, permitir que o usuário possa alterá-las.

![image-20260623-184417.png](../../../../../assets/2219264345/image-20260623-184417.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260624-130553.png](../../../../../assets/2219264345/image-20260624-130553.png)

**Cenário: Experiência de alteração**

Na área de gestão de pagamento da ITP, para evitar o reinício do processo de criação de uma autorização de pagamento, o usuário pode ter a experiência de alteração de parâmetros como ID pagadora, o prazo da autorização, o valor ou limites transacionais, embora, no backend, esteja cancelando a autorização vigente e criando uma nova autorização de pagamento.
Nesses casos, o usuário deverá passar pelo fluxo completo, envolvendo o direcionamento para a ID, confirmação e redirecionamento para ITP para efetivação da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08907` Se a ITP disponibilizar a experiência de alteração da autorização de pagamento, exibir, na etapa de efetivação, mensagem informando que a autorização de pagamento anterior foi cancelada e substituída por um nova.

Ex.: **Tudo certo!** A autorização anterior foi cancelada e uma nova foi criada com a sua nova instituição.

![image-20260623-184609.png](../../../../../assets/2219264345/image-20260623-184609.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08908` Permitir que o usuário cancele a autorização de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

![image-20260623-184831.png](../../../../../assets/2219264345/image-20260623-184831.png)

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260616-190415.png](../../../../../assets/2219264345/image-20260616-190415.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215716.png](../../../../../assets/2219269236/image-20260624-215716.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260615-202302.png](../../../../../assets/2219264345/image-20260615-202302.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02401` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260623-185015.png](../../../../../assets/2219264345/image-20260623-185015.png)

**Cenário: Alteração das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02402` Permitir a gestão de recebimento de notificações para cada autorização ativa em uma única jornada.

![image-20260623-185054.png](../../../../../assets/2219264345/image-20260623-185054.png)

- content.emoticon.bulb `REC.PG-02405` Permitir que o usuário crie um apelido para cada uma de suas contas recebedoras.   
  Exs.: Investimentos, Poupança para Viagem etc

![image-20260623-185140.png](../../../../../assets/2219264345/image-20260623-185140.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.bulb `REC.PG-02406` Se o usuário tentar cancelar uma autorização de pagamento, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-02900` Se o usuário tentar cancelar uma autorização de pagamento, combinar a mensagem de confirmação com a informação obrigatória sobre a irreversibilidade do cancelamento.

Ex.: Tem certeza que quer cancelar a autorização? Essa ação não pode ser desfeita e resultará no cancelamento de todas as transferências futuras vinculadas.![image-20260623-185326.png](../../../../../assets/2219264345/image-20260623-185326.png)

---

## Gestão do compartilhamento de saldo e limite via Jornada Otimizada na ITP

Esta seção reúne os requisitos e recomendações para gestão de compartilhamento de saldo e limite da conta pagadora concedido via Jornada Otimizada na jornada de Transferências Inteligentes na Instituição Iniciadora de Transação de Pagamento (ITP).

**Nota**

Consulte a página **Gestão de Compartilhamento de Dados** para mais informações sobre o comprovante do compartilhamento de dados de saldo e limite.

## Requisitos - ITP

**Cenário: Histórico das autorizações de pagamento com compartilhamento de saldo e limite via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.PG-08602` Sinalizar, de forma clara, no histórico das autorizações de pagamento, aquelas para os quais o usuário optou por compartilhar o saldo e limite.
  Ex.: tag “Saldo e limite compartilhados”

![image-20260623-185631.png](../../../../../assets/2219264345/image-20260623-185631.png)

**Cenário: Comprovante das autorizações de pagamento com compartilhamento de saldo e limite via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.PG-07804` Informar que o saldo e o limite da conta pagadora estão sendo compartilhados.

- content.emoticon.white-check-mark `REQ.PG-07808` Exibir o escopo dos dados compartilhados.

![image-20260623-190206.png](../../../../../assets/2219264345/image-20260623-190206.png)

**Cenário: Cancelamento da autorização de pagamento com compartilhamento de saldo e limite via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.PG-08911` Ao optar pelo cancelamento da autorização do pagamento, informar ao usuário que o compartilhamento de saldo e limite da conta pagadora também será cancelado.​

![image-20260623-190340.png](../../../../../assets/2219264345/image-20260623-190340.png)

**Cenário: Cancelamento do compartilhamento de saldo e limite da conta via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.PG-11300` Permitir o cancelamento, a qualquer momento, do compartilhamento de saldo e limite da conta pagadora concedido via Jornada Otimizada.
- content.emoticon.white-check-mark `REQ.PG-11400` Ao optar pelo cancelamento do compartilhamento de saldo e limite da conta pagadora concedido via Jornada Otimizada, informar ao usuário que a autorização de pagamento se mantém ativa.

![image-20260623-190543.png](../../../../../assets/2219264345/image-20260623-190543.png)

## Recomendações - ITP

**Cenário: Cancelamento do compartilhamento de saldo e limite da conta via Jornada Otimizada**

- content.emoticon.bulb `REC.PG-03700` Ao optar pelo cancelamento do compartilhamento de saldo e limite da conta pagadora concedido via Jornada Otimizada, exibir mensagem informando sobre os benefícios de manter a funcionalidade.
- content.emoticon.bulb `REC.PG-03800` Incluir informação adicional sobre o compartilhamento de saldo e limite da conta pagadora através da Jornada Otimizada por meio de link, botão, imagem, texto etc.

![image-20260623-190641.png](../../../../../assets/2219264345/image-20260623-190641.png)

---

## Gestão dos pagamentos na ITP

## Requisitos - ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

![image-20260624-125050.png](../../../../../assets/2219264345/image-20260624-125050.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07620` Exibir o gatilho/objetivo que originou a transferência, quando aplicável.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260930-194748.png](../../../../../assets/2219264345/image-20260930-194748.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260624-130314.png](../../../../../assets/2219264345/image-20260624-130314.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260422-142340.png](../../../../../assets/2219264345/image-20260422-142340.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de Transferências Inteligentes na Instituição Detentora de Conta (ID).

---

## Gestão das autorizações na ID

![image-20260624-133712.png](../../../../../assets/2219264345/image-20260624-133712.png)

## Requisitos - ID

**Cenário: Acesso ao Open Finance**

- content.emoticon.white-check-mark `REQ.PG-08200` Disponibilizar acesso ao ambiente Open Finance nos seus canais, incluindo-o no primeiro nível do menu principal, para garantir acesso rápido e fácil ao usuário.

![image-20260615-202641.png](../../../../../assets/2219264345/image-20260615-202641.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08201` Disponibilizar, dentro do ambiente Open Finance, áreas para gestão de contas vinculadas, autorizações de pagamentos e pagamentos.
- content.emoticon.white-check-mark `REQ.PG-08202` Se apresentar Termos e Condições, exibi-los somente na área de gestão Open Finance.

![image-20260615-202836.png](../../../../../assets/2219269236/image-20260615-202836.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08601` Disponibilizar funcionalidade de consulta ao histórico das autorizações de pagamento e seus respectivos status.

![image-20260624-131008.png](../../../../../assets/2219264345/image-20260624-131008.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260624-131131.png](../../../../../assets/2219264345/image-20260624-131131.png)

**Cenário: Gestão das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08604` Disponibilizar funcionalidade de consulta e cancelamento das autorizações de pagamento ativas.

![image-20260624-131405.png](../../../../../assets/2219264345/image-20260624-131405.png)

**Cenário: Comprovante das autorizações de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08605` Para o comprovante de cada autorização de pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-06901` Exibir data e hora/minuto/segundo da efetivação da solicitação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-06904` Exibir o Id (código de identificação) da autorização (número final do `consentId`, excluindo o prefixo `urn:instituicao:`).

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07604` Exibir a data de início e data de validade da autorização conforme o parâmetro definido pelo usuário, seja por uma data específica, por prazo indeterminado ou pela condição de atingimento de um limite previamente estabelecido.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07710` Informar que o uso do limite de crédito, quando disponível, em caso de transações com valor superior ao saldo disponível é habilitado por padrão.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

![image-20261001-153319.png](../../../../../assets/2219264345/image-20261001-153319.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.white-check-mark `REQ.PG-08908` Permitir que o usuário cancele a autorização de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08909` Informar ao usuário sobre as regras para cancelamento, conforme definido pelo arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-08910` Informar ao usuário sobre a irreversibilidade do cancelamento e outras possíveis consequências.

![image-20260624-132201.png](../../../../../assets/2219264345/image-20260624-132201.png)

**Cenário: Onboarding Open Finance**

- content.emoticon.bulb `REC.PG-02200` Na primeira utilização do usuário, realizar onboarding objetivo, exibindo as funcionalidades oferecidas pela instituição no ambiente Open Finance.
- content.emoticon.bulb `REC.PG-02300`Exibir link de acesso à **Área do Cidadão** para consulta de informações relacionadas ao Open Finance.

![image-20260615-204630.png](../../../../../assets/2219264345/image-20260615-204630.png)

**Cenário: Ambiente Open Finance**

- content.emoticon.bulb `REC.PG-02301` Na tela inicial da área de gestão do Open Finance, exibir opções como “O que é o Open Finance?” e “Ler Termos de Uso” facilitando o acesso a informações essenciais sobre o funcionamento e os direitos do usuário no Open Finance.

![image-20260624-215939.png](../../../../../assets/2219269236/image-20260624-215939.png)

**Cenário: Acesso à gestão de pagamentos**

- content.emoticon.bulb `REC.PG-02400` Permitir que a gestão de transações de pagamento via Open Finance também seja feita na área Pix da instituição.

![image-20260615-204746.png](../../../../../assets/2219264345/image-20260615-204746.png)

**Cenário: Histórico das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02401` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260624-132716.png](../../../../../assets/2219264345/image-20260624-132716.png)

## Recomendações - ID

**Cenário: Alteração das autorizações de pagamento**

- content.emoticon.bulb `REC.PG-02402` Permitir a gestão de recebimento de notificações para cada autorização ativa em uma única jornada.

![image-20260624-133352.png](../../../../../assets/2219264345/image-20260624-133352.png)

- content.emoticon.bulb `REC.PG-02404` Se o usuário possuir limite de crédito contratado, permitir a gestão de seu uso para cada autorização ativa em uma única jornada.

![image-20260624-133434.png](../../../../../assets/2219264345/image-20260624-133434.png)

**Cenário: Cancelamento da autorização de pagamento**

- content.emoticon.bulb `REC.PG-02406` Se o usuário tentar cancelar uma autorização de pagamento, exibir uma mensagem de confirmação da ação.

- content.emoticon.bulb `REC.PG-02900` Se o usuário tentar cancelar uma autorização de pagamento, combinar a mensagem de confirmação com a informação obrigatória sobre a irreversibilidade do cancelamento.

Ex.: Tem certeza que quer cancelar a autorização? Essa ação não pode ser desfeita e resultará no cancelamento de todas as transferências futuras vinculadas.![image-20260624-133603.png](../../../../../assets/2219264345/image-20260624-133603.png)

---

## Gestão do compartilhamento de saldo e limite via Jornada Otimizada na ID

Esta seção reúne os requisitos e recomendações para gestão de compartilhamento de saldo e limite da conta pagadora concedido via Jornada Otimizada na jornada de Transferências Inteligentes na Instituição Detentora de Conta (ID).

## Requisitos - ID

[REQ.PG-08602: texto definido nesta mesma página]

![image-20260624-133744.png](../../../../../assets/2219264345/image-20260624-133744.png)

**Cenário: Comprovante das autorizações de pagamento com compartilhamento de saldo e limite via Jornada Otimizada**

- content.emoticon.white-check-mark `REQ.PG-07804` Informar que o saldo e o limite da conta pagadora estão sendo compartilhados.

[REQ.PG-07808: texto definido nesta mesma página]

![image-20260624-134036.png](../../../../../assets/2219264345/image-20260624-134036.png)

[REQ.PG-08911: texto definido nesta mesma página]

![image-20260624-134206.png](../../../../../assets/2219264345/image-20260624-134206.png)

[REQ.PG-11300 a 11400: texto definido nesta mesma página]

![image-20260624-134340.png](../../../../../assets/2219264345/image-20260624-134340.png)

## Recomendações - ID

[REC.PG-03700 a 03800: texto definido nesta mesma página]

![image-20260624-134610.png](../../../../../assets/2219264345/image-20260624-134610.png)

---

## Gestão dos pagamentos na ID

## Requisitos - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

![image-20260624-135013.png](../../../../../assets/2219264345/image-20260624-135013.png)

**Cenário: Exibição dos status das solicitações**

- content.emoticon.white-check-mark `REQ.PG-08701` Se a instituição disponibilizar o status (pagamento/agendamento/solicitação) “Em processamento”, exibir ao usuário seguindo a matriz de status.
- content.emoticon.white-check-mark `REQ.PG-08702` Sempre exibir os status (pagamento/agendamento/solicitação) “Não concluído/a” e (pagamento/agendamento/solicitação) “Concluído/a ou Ativo/a”.

- content.emoticon.white-check-mark `REQ.PG-08703` Se a instituição disponibilizar o cenário de múltiplos aprovadores, exibir o status “Aguardando aprovação” (do pagamento/agendamento/solicitação) para todos os usuários necessários e envolvidos nessa operação.

- content.emoticon.forbidden `REQ.PG-08704` Não exibir o status (pagamento/solicitação) “Solicitado/a” ao usuário.

![image-20260624-135102.png](../../../../../assets/2219264345/image-20260624-135102.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07203` Exibir a descrição da autorização, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

![image-20260624-140218.png](../../../../../assets/2219264345/image-20260624-140218.png)

- content.emoticon.white-check-mark `REQ.PG-08900` Para solicitações com status como Agendado, Não concluído, Cancelado, Expirado, Rejeitado, Em análise ou Pendente de aprovação, exibir o status e os campos aplicáveis, conforme definido pelo arranjo de pagamento.

![image-20260624-140152.png](../../../../../assets/2219264345/image-20260624-140152.png)

**Cenário: Histórico dos pagamentos**

- content.emoticon.bulb `REC.PG-02500` Permitir a ordenação (por data, recebedor, status) e o filtro de status na consulta ao histórico dos pagamentos.

![image-20260624-135955.png](../../../../../assets/2219264345/image-20260624-135955.png)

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
