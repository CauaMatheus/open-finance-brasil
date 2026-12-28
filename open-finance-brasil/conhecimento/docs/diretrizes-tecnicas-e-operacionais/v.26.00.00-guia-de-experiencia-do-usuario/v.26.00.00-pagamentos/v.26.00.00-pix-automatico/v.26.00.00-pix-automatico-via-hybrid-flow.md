---
id: "2219258644"
titulo: "v.26.00.00 Pix Automático via hybrid flow"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219258644/v.26.00.00+Pix+Autom+tico+via+hybrid+flow"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Pix Automático"
historico: false
---

# v.26.00.00 Pix Automático via hybrid flow

# Visão geral

A jornada de **Pix Automático** ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração de uma autorização de pagamentos automáticos com Pix via Open Finance.
2. Após revisar os dados, o usuário é informado sobre o direcionamento para o ambiente da Instituição Detentora de Conta (ID) escolhida, com clareza sobre as próximas etapas.
3. No ambiente da ID, o usuário se autentica conforme os padrões de segurança da instituição, visualiza os dados da solicitação configurada na ITP e confirma.
4. Em seguida, o usuário é redirecionado para a ITP com segurança e agilidade.
5. Por fim, a ITP informa o status da solicitação de pagamento, concluindo a jornada.

![image-20260118-141144.png](../../../../../assets/2219258644/image-20260118-141144.png)

---

# Telas de exemplo

**Nota**

Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

## Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/o0bnPhe0PZgSNJhfqvknm9/3.-Inicia%C3%A7%C3%A3o-de-Pagamentos?node-id=88634-11229&viewport=315%2C420%2C0.03&scaling=scale-down&content-scaling=fixed&starting-point-node-id=88634%3A11229&show-proto-sidebar=1&page-id=79804%3A10254&embed-host=share]

## Fluxo de telas

![image-20260518-175345.png](../../../../../assets/2219258644/image-20260518-175345.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de pagamentos recorrentes com Pix Automático via Open Finance.

## Etapas da jornada

1. Solicitação
2. Direcionamento
3. Confirmação
4. Redirecionamento
5. Efetivação

## Cenário de referência

- Autorização de pagamentos recorrentes com Pix Automático.
- Alçada simples.
- Redirecionamento entre instituições no mesmo dispositivo.

> Jornadas que envolvam [múltiplos aprovadores](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-pagamentos-com-multiplos-aprovador/_index.md), [troca de dispositivo](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-pagamentos-via-hybrid-flow-com-hand-off.md) e [transações temporizadas](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-transacoes-temporizadas/_index.md) devem observar as regras específicas previstas nas páginas correspondentes.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a jornada de pagamento com Pix Automático via Open Finance.
- Escolhe a Instituição Detentora de Conta (ID) que será usada para realizar o pagamento.
- Insere e revisa os dados da solicitação conforme as regras da forma de iniciação selecionada.

A Instituição Iniciadora de Transação de Pagamento (ITP) deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente da ID.
- Validar os dados inseridos, ocultando informações sensíveis.
- Preparar a solicitação de iniciação de pagamento para envio à ID.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

![image-20260623-194138.png](../../../../../assets/2219258644/image-20260623-194138.png)

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

**Cenário: Busca e seleção da ID**

- content.emoticon.white-check-mark `REQ.PG-00300` Exibir ferramenta de busca e seleção da ID.
- content.emoticon.white-check-mark `REQ.PG-00400` Permitir que o usuário busque tanto pela marca da instituição quanto por um participante associado, exibindo corretamente a marca correspondente nos resultados.
- content.emoticon.white-check-mark `REQ.PG-00500` Permitir que a seleção final da ID seja feita somente pela marca da instituição, e não pelo nome do participante associado.
- content.emoticon.white-check-mark `REQ.PG-00600` Exibir apenas marcas adequadas ao tipo de público identificado (PF ou PJ).
- content.emoticon.white-check-mark `REQ.PG-00700` Exibir cada marca uma única vez, mesmo que existam múltiplos registros para ela no Diretório de Participantes.

![image-20260623-201100.png](../../../../../assets/2219258644/image-20260623-201100.png)

**Cenário: Onboarding de Pix Automático**

- content.emoticon.white-check-mark `REQ.PG-00701` A partir do início da oferta do serviço de Pix Automático, no primeiro acesso do usuário, informar sobre a disponibilidade do serviço (onboarding).
- content.emoticon.white-check-mark `REQ.PG-00702` No onboarding, informar o que é o Pix Automático e suas vantagens.
- content.emoticon.white-check-mark `REQ.PG-00703` No onboarding, informar sobre a autorização, agendamento, possibilidade de cancelamento dos pagamentos agendados e da autorização.
- content.emoticon.white-check-mark `REQ.PG-00704` No onboarding, informar sobre a possibilidade de configuração do valor máximo por transação, em caso de cobranças com valores variáveis.
- content.emoticon.white-check-mark `REQ.PG-00705` No onboarding, informar sobre a possibilidade de configuração do recebimento de notificações de agendamento, caso a ITP as envie.
- content.emoticon.white-check-mark `REQ.PG-00706` No onboarding, informar sobre as regras de retentativas de liquidação em caso de saldo insuficiente, a critério do recebedor.
- content.emoticon.white-check-mark `REQ.PG-00707` No onboarding, informar que o uso de limite de crédito pré-aprovado é habilitado automaticamente e pode ser desabilitado na instituição de débito do usuário.

**Nota**
Se a ITP também atuar como Instituição Detentora de Conta (ID) e já oferecer o Pix Automático nesse papel, não é necessário reapresentar onboarding do serviço quando disponibilizá-lo como ITP.

![image-20260623-201217.png](../../../../../assets/2219258644/image-20260623-201217.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

Ex.: Transações de valor fixo.

- content.emoticon.white-check-mark `REQ.PG-01001` Para solicitações de valores variáveis, permitir que o usuário defina o valor máximo de cada pagamento recorrente, podendo inclusive ser um valor indeterminado.
- content.emoticon.white-check-mark `REQ.PG-01002` Se o recebedor definir um valor mínimo por transação, exibir mensagem informando o usuário que o valor máximo não pode ser inferior ao valor mínimo estabelecido pelo recebedor.

  Ex.: O valor máximo não pode ser inferior a R$ 300,00.
- content.emoticon.white-check-mark `REQ.PG-01003` Exibir aviso claro ao usuário de que pagamentos com valor superior ao valor máximo configurado não serão efetivados e que ele poderá ser notificado para ajustar o limite ou buscar outras formas de pagamento.

  Ex.: Caso o valor da mensalidade ultrapasse este valor, o agendamento não será realizado e você será avisado para ajustar o limite ou buscar outra forma de pagamento.
- content.emoticon.white-check-mark `REQ.PG-01004` Se houver pagamento inicial avulso, por se tratar de um pagamento imediato com Pix, informar que o valor deste pagamento não está sujeito ao valor máximo definido e sim ao limite transacional do arranjo Pix.

  Ex.: O valor pagamento inicial não está sujeito ao valor máximo definido.

![image-20260623-195402.png](../../../../../assets/2219258644/image-20260623-195402.png)

- content.emoticon.white-check-mark `REQ.PG-01005` Permitir preenchimento opcional da descrição da autorização.  
  Ex.: Introdução à Música Clássica, Conta de Energia etc.

- content.emoticon.white-check-mark `REQ.PG-01006` Exibir nome e CPF (mascarado)/CNPJ do usuário pagador.

- content.emoticon.white-check-mark `REQ.PG-01007` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possui Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-01008` Exibir o identificador do objeto da cobrança.
  Ex.: Número do contrato, código do usuário etc.
- content.emoticon.white-check-mark `REQ.PG-01009` Exibir a data de início do ciclo de cobrança da recorrência.
- content.emoticon.white-check-mark `REQ.PG-01010` Exibir a periodicidade dos pagamentos futuros conforme estabelecido pelo recebedor (Semanal, Mensal, Trimestral, Semestral ou Anual).

- content.emoticon.white-check-mark `REQ.PG-01011` Exibir a data de início da autorização e a data de validade da autorização, inclusive quando for indeterminada.

- content.emoticon.white-check-mark `REQ.PG-01100` Se a ITP cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01900`Exibir o nome da ID selecionada pelo usuário, se essa etapa tiver sido apresentada antes da revisão da transação.

- content.emoticon.white-check-mark `REQ.PG-02000` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260917-194714.png](../../../../../assets/2219258644/image-20260917-194714.png)

- content.emoticon.white-check-mark `REQ.PG-02101` Exibir as regras de retentativas de efetivação de pagamento após a data de vencimento conforme definido pelo recebedor e de acordo com as regras do arranjo de pagamento.
- content.emoticon.white-check-mark `REQ.PG-02102` Informar sobre a possibilidade de incidência de juros e multas em caso de falha na efetivação do pagamento na data de vencimento, a critério do recebedor, no próximo pagamento da recorrência.

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

- content.emoticon.white-check-mark `REQ.PG-02500` Informar ao usuário que, ao continuar, ele será direcionado para a ID para confirmar a solicitação.

![image-20260625-125205.png](../../../../../assets/2219258644/image-20260625-125205.png)

**Cenário: Pagamento inicial avulso**

- content.emoticon.white-check-mark `REQ.PG-00999` Para pagamento inicial avulso, exibir todas as informações mínimas aplicáveis à solicitação de um pagamento imediato com Pix, conforme as regras do arranjo.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o pagamento inicial avulso deve ser identificado como **Pix**.

- content.emoticon.white-check-mark `REQ.PG-01300` Exibir a data do pagamento.

**Nota**

Para permitir o agendamento do pagamento, consulte a página **Pix Agendado**.

- content.emoticon.white-check-mark `REQ.PG-01400` Permitir preenchimento opcional da descrição do pagamento conforme a forma de iniciação do pagamento.

- content.emoticon.forbidden `REQ.PG-01401` Não exibir o número da agência, número da conta e a instituição bancária do recebedor.
- content.emoticon.white-check-mark `REQ.PG-01402` Se o pagamento inicial avulso for imediato, informar sobre a necessidade de saldo e limite Pix para efetivação do pagamento.

![image-20260623-202354.png](../../../../../assets/2219258644/image-20260623-202354.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260623-203813.png](../../../../../assets/2219258644/image-20260623-203813.png)

**Cenário: Onboarding**

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260623-204411.png](../../../../../assets/2219259448/image-20260623-204411.png)

**Cenário: Solicitação de vinculação de conta via jornada de pagamento**

**Se a ITP oferecer a jornada de Vinculação de Conta para JSR a partir do pagamento**

- content.emoticon.bulb `REC.PG-00700` Se o usuário não possuir nenhuma conta vinculada, informar que é necessário fazer um vínculo previamente e direcioná-lo para a jornada de Vinculação de Conta.

![image-20260518-193320.png](../../../../../assets/2219259448/image-20260518-193320.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

![image-20260623-205008.png](../../../../../assets/2219259448/image-20260623-205008.png)

- content.emoticon.bulb `REC.PG-01200` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

![image-20260623-205143.png](../../../../../assets/2219258644/image-20260623-205143.png)

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260623-205255.png](../../../../../assets/2219259448/image-20260623-205255.png)

---

# Etapa 2: Direcionamento

**▸ Resumo**

Nesta etapa, o usuário:

- É direcionado da Iniciadora (ITP) para a sua Detentora de Conta (ID).

A ITP deve:

- Orientar o usuário sobre o direcionamento.
- Assegurar que a navegação ocorra de forma transparente, conforme o dispositivo utilizado.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

## **Requisitos - ITP**

**Cenário: Direcionamento hybrid flow**

- content.emoticon.white-check-mark `REQ.PG-02600` Direcionar o usuário para um canal digital seguro.
- content.emoticon.white-check-mark `REQ.PG-02700` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador) e possuir o aplicativo da ID instalado, direcioná-lo para o aplicativo da ID (hybrid flow).
- content.emoticon.white-check-mark `REQ.PG-02800` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador), não possuir o aplicativo da ID instalado e a ID for *app-only*, direcioná-lo para a loja de aplicativos.
- content.emoticon.white-check-mark `REQ.PG-02900` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador), não possuir o aplicativo da ID instalado e a ID for *app+browser* ou *browser-only*, direcioná-lo para o ambiente da ID no navegador ou para a loja de aplicativos.
- content.emoticon.white-check-mark `REQ.PG-03000` Se o usuário iniciar a jornada na ITP em desktop e a ID for *app-only*, direcioná-lo para o aplicativo por meio de Hand-off (hybrid Flow com hand-off).
- content.emoticon.white-check-mark `REQ.PG-03100` Se o usuário iniciar a jornada na ITP em desktop e a ID for *app+browser* ou *browser-only*, direcioná-lo para o aplicativo da ID ou para o ambiente da ID no navegador.

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.PG-03200` Durante o direcionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o direcionamento.
- content.emoticon.white-check-mark `REQ.PG-03300` Na tela do direcionamento, informar que o direcionamento está em andamento.
  Ex.: Estamos te direcionando para confirmar a operação.
- content.emoticon.white-check-mark `REQ.PG-03400` Na tela do direcionamento, informar que o direcionamento é seguro.
  Ex.: Direcionamento com a segurança Open Finance.

- content.emoticon.white-check-mark `REQ.PG-03401` Informar que o usuário possui até 60 minutos para confirmar a autorização de pagamento na ID.     
  Ex.: Você tem até 60 minutos para confirmar a operação.

- content.emoticon.white-check-mark `REQ.PG-03600` Em dispositivos móveis, direcionar o usuário diretamente para o aplicativo da ID, sem passar por navegadores intermediários.

![image-20260624-140649.png](../../../../../assets/2219258644/image-20260624-140649.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-01400` Se a jornada for interrompida nesta etapa, permitir que o usuário retome-a facilmente através dos canais digitais da ITP.

---

# Etapa 3: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Se autentica na Instituição Detentora de Conta (ID).
- Pode escolher a conta que deseja usar para fazer o pagamento se ele possuir mais de uma conta na ID.
- Revisa as informações do agendamento enviadas pela Instituição Iniciadora de Transação de Pagamento (ITP).
- Confirma o agendamento.

A ID deve:

- Garantir um ambiente seguro para autenticação.
- Exibir o resumo do agendamento.
- Permitir a edição da conta de débito, em caso de múltiplas contas.
- Viabilizar a confirmação com o mínimo de fricção.
- Quando aplicável, exibir mensagens de erro claras ao usuário.
- Comunicar o resultado da autorização à ITP.
- Enviar notificações ao usuário e aos demais aprovadores nos cenários de múltiplos aprovadores.

![image-20260518-181854.png](../../../../../assets/2219258644/image-20260518-181854.png)

## Requisitos - ID

**Cenário: Autenticação na Detentora**

- content.emoticon.white-check-mark `REQ.PG-03700` Solicitar a autenticação do usuário conforme os padrões já definidos pela própria ID para operações fora do Open Finance, em conformidade com a regulação vigente.
- content.emoticon.white-check-mark `REQ.PG-03800` Permitir que o usuário siga o fluxo padrão da instituição para recuperação ou criação de acesso.
- content.emoticon.forbidden `REQ.PG-03900` Não exibir etapas adicionais ou utilizar métodos mais rigorosos de autenticação não contemplados em seu canal digital a fim de desincentivar a transação, conforme a regulação vigente.

![image-20260624-140841.png](../../../../../assets/2219258644/image-20260624-140841.png)

**Cenário: Seleção da conta de débito**

- content.emoticon.white-check-mark `REQ.PG-04000` Se o usuário tiver múltiplas contas na ID, tiver especificado a conta para pagamento na ITP e esta conta estiver válida e disponível após o login, exibi-la já selecionada por padrão.
- content.emoticon.white-check-mark `REQ.PG-04100` Se o usuário tiver múltiplas contas na ID, permitir que o usuário altere a conta de débito antes de confirmar a transação.
- content.emoticon.white-check-mark `REQ.PG-04200` Se o usuário tiver múltiplas contas na ID, exibir todas as contas aptas para seleção.
- content.emoticon.white-check-mark `REQ.PG-04300` Se o usuário tiver múltiplas contas na ID, indicar visualmente as contas que não estiverem aptas, com indicação clara do motivo.
  Ex.: desabilitação visual da conta inapta com *tag* indicando o motivo.
- content.emoticon.white-check-mark `REQ.PG-04400` Impedir a continuidade da jornada sem que uma conta válida seja selecionada.
- content.emoticon.white-check-mark `REQ.PG-04500` Manter o texto da opção de confirmação consistente, mesmo se a conta ainda não tiver sido selecionada.

![image-20260624-141631.png](../../../../../assets/2219258644/image-20260624-141631.png)

![image-20251010-134700.png](../../../../../assets/2219263443/image-20251010-134700.png)

**Atenção!**

Se resposta for negativa para alguma das perguntas do fluxograma apresentado, a Detentora não conseguirá utilizar o dado da conta de débito para facilitar a jornada.

**Cenário: Revisão e confirmação de transação de pagamento**

Após se autenticar, o usuário visualiza, na ID, os dados da transação informados pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04600` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para confirmação da transação.

- content.emoticon.white-check-mark `REQ.PG-04700` Exibir o valor do pagamento conforme informado pela ITP.

Ex.: Transações de valor fixo.

- content.emoticon.white-check-mark `REQ.PG-04701` Para transações de valor variável, exibir o valor máximo a ser transacionado, inclusive se o valor for indeterminado, conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04702` Exibir nome e CPF (mascarado)/CNPJ do usuário pagador.

- content.emoticon.white-check-mark `REQ.PG-04800` Exibir número da agência e número da conta da conta de débito selecionada.

- content.emoticon.white-check-mark `REQ.PG-04801` Exibir a descrição da autorização quando informada pela ITP.

Ex.: Introdução à Música Clássica, Conta de Energia.

- content.emoticon.white-check-mark `REQ.PG-04802` Exibir CNPJ e Nome Fantasia da empresa recebedora. Se a empresa não possuir Nome Fantasia, exibir o Nome Empresarial/Razão Social.

- content.emoticon.white-check-mark `REQ.PG-04803` Exibir o identificador do objeto da cobrança conforme informado pela ITP.
  Ex.: Número do contrato, código do usuário etc.

- content.emoticon.white-check-mark `REQ.PG-04804` Exibir a periodicidade dos pagamentos futuros conforme informado pela ITP (Semanal, Mensal, Trimestral, Semestral ou Anual).

- content.emoticon.white-check-mark `REQ.PG-04805` Exibir a data de início do ciclo de cobrança da recorrência conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04806` Exibir a data de início e a data de validade da autorização, inclusive se a data de validade for indeterminada, conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04807` Exibir informação sobre a existência de retentativas de efetivação de pagamento conforme informado pela ITP.
- content.emoticon.white-check-mark `REQ.PG-04808` Exibir informação sobre a possibilidade de incidência de juros e multas em caso de falha na efetivação do pagamento na data de vencimento, a critério do recebedor, no próximo pagamento da recorrência conforme informado pela ITP.

**Cenário: Pagamento inicial avulso**

- content.emoticon.white-check-mark `REQ.PG-04699` Para pagamento inicial avulso, exibir todas as informações mínimas aplicáveis à confirmação de um pagamento imediato com Pix, conforme as regras do arranjo.

- content.emoticon.white-check-mark `REQ.PG-04700` Exibir o valor do pagamento conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04900`Exibir a descrição do pagamento quando informada pela ITP.

Ex.: Taxa de adesão, Matrícula, Taxa de instalação etc.

- content.emoticon.white-check-mark `REQ.PG-05100` Exibir a data do pagamento conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-05200` Exibir a forma de pagamento conforme informado pela ITP.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o pagamento inicial avulso deve ser identificado como **Pix**.

- content.emoticon.forbidden `REQ.PG-05201` Não exibir o número da agência, número da conta e a instituição bancária do recebedor.

![image-20260624-144141.png](../../../../../assets/2219258644/image-20260624-144141.png)

- content.emoticon.white-check-mark `REQ.PG-05300` Se a ID cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.
- content.emoticon.forbidden `REQ.PG-05400` À exceção de limites de crédito previamente contratados e disponíveis, não exibir ofertas de crédito durante a jornada, conforme regulação.
  Ex.: cheque especial.
- content.emoticon.white-check-mark `REQ.PG-05500` Informar ao usuário que, após a confirmação, ele será redirecionado para a ITP.
- content.emoticon.white-check-mark `REQ.PG-05600` Permitir que, após se autenticar e revisar os dados da transação, o usuário conclua a operação com uma única confirmação.
- content.emoticon.white-check-mark `REQ.PG-05700` Se a instituição utilizar um método adicional de confirmação da transação, seguir o mesmo padrão utilizado fora do Open Finance.
- content.emoticon.white-check-mark `REQ.PG-05701` Exibir o nome da instituição responsável pela iniciação da transação de
  pagamento.
- content.emoticon.forbidden `REQ.PG-05800` Não exibir Termos e Condições durante a confirmação de pagamento.

**Nota**
Os Termos e Condições podem ser exibidos no ambiente de gestão Open Finance da ID.

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

- content.emoticon.white-check-mark `REQ.PG-06100` Redirecionar o usuário para a ITP se ele cancelar a operação.
- content.emoticon.white-check-mark `REQ.PG-06200` Redirecionar o usuário para a ITP se ele retornar manualmente à etapa anterior da jornada (por meio de botão do ambiente digital, botão do dispositivo, link clicável etc.) e não seja possível exibir a tela imediatamente anterior.

![image-20260624-150810.png](../../../../../assets/2219258644/image-20260624-150810.png)

## Recomendações - ID

**Cenário: Seleção da conta de débito**

- content.emoticon.bulb `REC.PG-01600` Se a ITP capturar os dados de conta do usuário, utilizá-los para facilitar a autenticação na ID, contanto que não haja prejuízo dos protocolos de segurança para autenticação seguidos pelas instituições.

![image-20260624-145200.png](../../../../../assets/2219258644/image-20260624-145200.png)

**Cenário: Exibição do saldo e limite**

- content.emoticon.bulb `REC.PG-01700`Exibir o saldo da conta e, se houver limite de crédito pré-aprovado, exibir também o limite disponível para que o usuário possa avaliar a viabilidade do pagamento.

![image-20260624-145121.png](../../../../../assets/2219258644/image-20260624-145121.png)

**Cenário: Revisão e confirmação da transação de pagamento**

- content.emoticon.bulb `REC.PG-01710` Informar ao usuário, na tela de confirmação, de que notificações serão enviadas quando os próximos pagamentos forem agendados.
- content.emoticon.bulb `REC.PG-01720` Informar ao usuário que as notificações de agendamento podem ser desabilitadas na área de gestão.

![image-20260930-205749.png](../../../../../assets/2219258644/image-20260930-205749.png)

**Cenário: Cancelamento de transação de pagamento**

- content.emoticon.bulb `REC.PG-01800` Se o usuário tentar cancelar a transação, exibir uma mensagem de confirmação.  
  Ex.: Tem certeza que deseja cancelar a transação?
- content.emoticon.bulb `REC.PG-01900` Informar ao usuário que, se a transação não puder ser concluída, ele será redirecionado ao ambiente da ITP.

![image-20260624-150737.png](../../../../../assets/2219258644/image-20260624-150737.png)

---

# Etapa 4: Redirecionamento

**▸ Resumo**

Nesta etapa, o usuário:

- É redirecionado da Instituição Detentora de Conta (ID) para o ambiente da Iniciadora de Transação de Pagamento (ITP).

A ID deve:

- Garantir um redirecionamento seguro, automático e sem fricções.
- Redirecionar o usuário para o mesmo ambiente (app ou browser) em que iniciou a jornada.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientat

## Requisitos - ID

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.PG-06300` Durante o redirecionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o redirecionamento.
- content.emoticon.white-check-mark `REQ.PG-06400` Na tela do redirecionamento, informar que o redirecionamento está em andamento.
  Ex.: Aguarde enquanto te redirecionamos para concluir a operação.
- content.emoticon.white-check-mark `REQ.PG-06500` Na tela do redirecionamento, informar que o redirecionamento é seguro.
  Ex.: Redirecionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.PG-06600` Na tela do redirecionamento, informar que o redirecionamento é necessário para efetivação da operação.
  Ex.: Aguarde enquanto te redirecionamos para concluir a operação.

- content.emoticon.white-check-mark `REQ.PG-06700` Em dispositivos móveis, redirecionar o usuário diretamente para o aplicativo da ITP, sem passar por navegadores intermediários.

- content.emoticon.white-check-mark `REQ.PG-06800` Redirecionar o usuário ao mesmo ambiente da ITP utilizado no início da jornada.

![image-20260624-151041.png](../../../../../assets/2219258644/image-20260624-151041.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-02000` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260624-151119.png](../../../../../assets/2219258644/image-20260624-151119.png)

---

# Etapa 5: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- É recebido no ambiente da Instituição Iniciadora de Transação de Pagamento (ITP) onde visualiza o resultado da solicitação e, quando aplicável, do pagamento inicial avulso.

A ITP deve:

- Apresentar com clareza o resultado da solicitação, com mensagens claras de sucesso ou falha.
- Disponibilizar um comprovante com os principais dados da solicitação.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientativas.

## Requisitos - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.white-check-mark `REQ.PG-06900` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para efetivação da transação.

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

- content.emoticon.white-check-mark `REQ.PG-07610` Para transações de valor váriavel, informar ao usuário que o valor máximo pode ser alterado.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

- content.emoticon.white-check-mark `REQ.PG-07802` Informar ao usuário sobre a necessidade de saldo e limites transacionais da conta no momento da efetivação do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07803` Informar que o uso do limite de crédito, quando contratado e disponível, é habilitado por padrão e que pode ser desabilitado na instituição de débito do usuário.

- content.emoticon.white-check-mark `REQ.PG-07812` Informar, com destaque, o caminho para acessar e gerenciar a autorização de pagamento na ITP.

- content.emoticon.white-check-mark `REQ.PG-07810` Informar, com destaque, que a autorização de pagamento pode ser cancelada tanto na ITP quanto na ID.

**Cenário: Pagamento inicial avulso**

- content.emoticon.white-check-mark `REQ.PG-06999` Para pagamento inicial avulso, exibir todas as informações mínimas aplicáveis à efetivação de um pagamento imediato com Pix, conforme as regras do arranjo.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

**Nota**

Para pagamento agendado, consulte a página[**Pix Agendado**](../v.26.00.00-pix-agendado/_index.md).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o pagamento inicial avulso deve ser identificado como **Pix**.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260929-180744.png](../../../../../assets/2219259448/image-20260929-180744.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-07900` Se o usuário tiver cancelado a solicitação, exibir mensagem confirmando o cancelamento da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08000` Se o usuário tiver cancelado a solicitação, exibir os dados da solicitação cancelada.

![image-20260624-174843.png](../../../../../assets/2219259448/image-20260624-174843.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

- content.emoticon.bulb `REC.PG-02102` Informar o horário limite para cancelamento conforme definido pelo arranjo de pagamento.

Ex.: Você pode cancelar o pagamento até às 23:59 do dia anterior à data agendada.

![image-20260826-134556.png](../../../../../assets/2219258644/image-20260826-134556.png)

---
