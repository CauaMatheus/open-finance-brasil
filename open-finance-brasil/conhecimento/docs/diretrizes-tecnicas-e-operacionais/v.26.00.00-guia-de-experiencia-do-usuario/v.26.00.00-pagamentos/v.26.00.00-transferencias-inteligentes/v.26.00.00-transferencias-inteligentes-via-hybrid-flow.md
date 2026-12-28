---
id: "2219263443"
titulo: "v.26.00.00 Transferências Inteligentes via hybrid flow"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219263443/v.26.00.00+Transfer+ncias+Inteligentes+via+hybrid+flow"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Transferências Inteligentes"
historico: false
---

# v.26.00.00 Transferências Inteligentes via hybrid flow

# Visão geral

A jornada de Transferências Inteligentes com Pix ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração de uma autorização de pagamentos automáticos com Pix entre contas de mesma titularidade via Open Finance.
2. Após revisar os dados, o usuário é informado sobre o direcionamento para o ambiente da Instituição Detentora de Conta (ID) escolhida, com clareza sobre as próximas etapas.
3. No ambiente da ID, o usuário se autentica conforme os padrões de segurança da instituição, visualiza os dados da solicitação configurada na ITP e confirma.
4. Em seguida, o usuário é redirecionado para a ITP com segurança e agilidade.
5. Por fim, a ITP informa o status da solicitação de pagamento, concluindo a jornada.

![image-20260112-174505.png](../../../../../assets/2219263443/image-20260112-174505.png)

---

# Telas de exemplo

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

## Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/o0bnPhe0PZgSNJhfqvknm9/3.-Inicia%C3%A7%C3%A3o-de-Pagamentos?node-id=84508-4483&viewport=815%2C504%2C0.05&scaling=scale-down&content-scaling=fixed&starting-point-node-id=83650%3A14910&show-proto-sidebar=1&page-id=81240%3A6619&embed-host=share]

## Fluxo de telas

![image-20260623-174131.png](../../../../../assets/2219263443/image-20260623-174131.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de Transferências Inteligentes com Pix via Open Finance

# Etapas da jornada

1. Solicitação
2. Direcionamento
3. Confirmação
4. Redirecionamento
5. Efetivação

## Cenário de referência

- Autorização de Transferências Inteligentes com Pix
- Alçada simples.
- Redirecionamento entre instituições no mesmo dispositivo.

> Jornadas que envolvam o [compartilhamento de saldo e limite via Jornada Otimizada](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-jornada-otimizada-em-transferencia/_index.md), [múltiplos aprovadores](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-pagamentos-com-multiplos-aprovador/_index.md), [troca de dispositivo](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-pagamentos-via-hybrid-flow-com-hand-off.md) e [transações temporizadas](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-transacoes-temporizadas/_index.md) devem observar as regras específicas previstas nas páginas correspondentes.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a jornada de pagamento com Pix via Transferências Inteligentes no Open Finance.
- Escolhe a Instituição Detentora da Conta (ID) que será usada para realizar o pagamento.
- É informado sobre os gatilhos (manuais ou automáticos) que disparam as transferências conforme disponibilizado pela Instituição Iniciadora de Transação de Pagamento (ITP).
- Se desejar, estabelece limites para as transferências .
- Revisa os dados da solicitação,

A Instituição Iniciadora de Transação de Pagamento (ITP) deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente da ID.
- Validar os dados inseridos, ocultando informações sensíveis.
- Preparar a solicitação de iniciação de pagamento para envio à ID.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

![image-20260623-183948.png](../../../../../assets/2219263443/image-20260623-183948.png)

**Cenário: Busca e seleção da ID**

- content.emoticon.white-check-mark `REQ.PG-00300` Exibir ferramenta de busca e seleção da ID.
- content.emoticon.white-check-mark `REQ.PG-00400` Permitir que o usuário busque tanto pela marca da instituição quanto por um participante associado, exibindo corretamente a marca correspondente nos resultados.
- content.emoticon.white-check-mark `REQ.PG-00500` Permitir que a seleção final da ID seja feita somente pela marca da instituição, e não pelo nome do participante associado.
- content.emoticon.white-check-mark `REQ.PG-00600` Exibir apenas marcas adequadas ao tipo de público identificado (PF ou PJ).
- content.emoticon.white-check-mark `REQ.PG-00700` Exibir cada marca uma única vez, mesmo que existam múltiplos registros para ela no Diretório de Participantes.

![image-20260623-144327.png](../../../../../assets/2219263443/image-20260623-144327.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00801` Exibir os gatilhos/objetivos de transferências com clareza.   
  Exs.:

  - Para trazer dinheiro de outra conta.
  - Para garantir saldo em suas outras contas.
  - Para o pagamento de lançamentos futuros que estiverem agendados.
  - Para programar investimentos em determinados produtos regularmente.

**Atenção!**

Os gatilhos/objetivos de transferências automáticas são definidos conforme a estratégia/casos de uso da ITP e não são enviados à ID.

- content.emoticon.white-check-mark `REQ.PG-00802` Para as transferências realizadas sem a presença do usuário no ambiente da ITP, ou seja, transferências automáticas, informar o usuário que as movimentações acontecerão automaticamente dentro dos parâmetros e limites estabelecidos para atender o caso de uso informado.

![image-20260623-184038.png](../../../../../assets/2219263443/image-20260623-184038.png)

- content.emoticon.white-check-mark `REQ.PG-00803` Informar ao usuário que apenas contas de mesma titularidade serão definidas como contas recebedoras.

  - Para pessoas físicas, as contas devem estar vinculadas ao mesmo nome e CPF.
  - Para pessoas jurídicas, as contas devem estar vinculadas à mesma razão social e à mesma raiz de CNPJ.

**Nota**
O momento de definição das informações da instituição e das contas recebedoras fica a critério da ITP, com a possibilidade de utilização de chave Pix ou inserção manual dos dados transacionais da conta recebedora.

![image-20260623-144930.png](../../../../../assets/2219263443/image-20260623-144930.png)

- content.emoticon.white-check-mark `REQ.PG-00804` Permitir a definição de limites por transferência, por autorização e/ou por períodos (Diário, Semanal, Mensal ou Anual).

- content.emoticon.white-check-mark `REQ.PG-00805` Permitir definição de mais de um limite periódico ao mesmo tempo.

  Ex.:
  - Limite por transferência de R$1000,00.
  - Llimite diário de R$5000,00.

- content.emoticon.white-check-mark `REQ.PG-00806` Permitir definição de limite total por valor e/ou número de transferências.

- content.emoticon.white-check-mark `REQ.PG-00807` Informar que os limites transacionais definidos na ID (conta pagadora) prevalecem sobre os limites definidos na ITP.

  Ex.: Os limites definidos aqui estão sujeitos aos limites da sua conta.

![image-20260623-145033.png](../../../../../assets/2219263443/image-20260623-145033.png)

- content.emoticon.white-check-mark `REQ.PG-00808` Exibir a descrição da autorização, em casos de uso em que as transferências sejam automáticas, ou seja, ocorram sem a presença do usuário e sejam disparadas a partir do(s) gatilho/objetivo(s) previamente definido(s)/selecionado(s).
  Ex.: Gestão Financeira Inteligente.

![image-20260623-145248.png](../../../../../assets/2219263443/image-20260623-145248.png)

- content.emoticon.white-check-mark `REQ.PG-00809` Permitir a definição da data de validade da autorização, inclusive com opção de prazo indeterminado.

- content.emoticon.white-check-mark `REQ.PG-00810` Se o usuário tiver definido um limite total para a autorização, informá-lo que a autorização irá expirar quando esse limite for atingido.  
  Ex.: Essa autorização irá expirar quando este valor/número de transferências for atingido.

![image-20260623-145351.png](../../../../../assets/2219263443/image-20260623-145351.png)

- content.emoticon.white-check-mark `REQ.PG-00811` Para casos de uso que prevejam transferências em datas específicas, informar ao usuário que pagamentos agendados para datas inexistentes (Ex.: Dias 29, 30 e 31 de determinados meses) poderão ser efetivados em data anterior ou posterior à data agendada.

![image-20260623-145423.png](../../../../../assets/2219263443/image-20260623-145423.png)

- content.emoticon.white-check-mark `REQ.PG-00812` Se a ITP limitar o número de transferências diárias, informar este limite ao usuário de forma clara.

- content.emoticon.white-check-mark `REQ.PG-01100` Se a ITP cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01900`Exibir o nome da ID selecionada pelo usuário, se essa etapa tiver sido apresentada antes da revisão da transação.

- content.emoticon.white-check-mark `REQ.PG-02000` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260623-184154.png](../../../../../assets/2219263443/image-20260623-184154.png)

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

- content.emoticon.white-check-mark `REQ.PG-02500` Informar ao usuário que, ao continuar, ele será direcionado para a ID para confirmar a solicitação.

![image-20260623-150650.png](../../../../../assets/2219263443/image-20260623-150650.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260623-161626.png](../../../../../assets/2219263443/image-20260623-161626.png)

**Cenário: Onboarding**

- content.emoticon.bulb `REC.PG-00200` Exibir onboarding para informar o usuário sobre a oferta do serviço pela ITP.

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260623-174049.png](../../../../../assets/2219263443/image-20260623-174049.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

![image-20260623-161834.png](../../../../../assets/2219263443/image-20260623-161834.png)

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

- content.emoticon.bulb `REC.PG-01200` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260623-171223.png](../../../../../assets/2219263443/image-20260623-171223.png)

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

![image-20260623-162446.png](../../../../../assets/2219263443/image-20260623-162446.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-01400` Se a jornada for interrompida nesta etapa, permitir que o usuário retome-a facilmente através dos canais digitais da ITP.

- content.emoticon.bulb `REC.PG-01500` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260623-162655.png](../../../../../assets/2219263443/image-20260623-162655.png)

---

# Etapa 3: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Se autentica na Instituição Detentora de Conta (ID).
- Pode escolher a conta que deseja usar para fazer o pagamento se ele possuir mais de uma conta na ID.
- Revisa as informações da solicitação enviadas pela Instituição Iniciadora de Transação de Pagamento (ITP).
- Confirma a solicitação.

A ID deve:

- Garantir um ambiente seguro para autenticação.
- Exibir o resumo da solicitação.
- Permitir a edição da conta de débito, se o usuário possuir múltiplas contas.
- Viabilizar a confirmação com o mínimo de fricção.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.
- Comunicar o resultado da autorização à ITP.
- Enviar notificações ao usuário e aos demais aprovadores nos cenários de múltiplos aprovadores.

![image-20260623-204701.png](../../../../../assets/2219263443/image-20260623-204701.png)

## Requisitos - ID

**Cenário: Autenticação na Detentora**

- content.emoticon.white-check-mark `REQ.PG-03700` Solicitar a autenticação do usuário conforme os padrões já definidos pela própria ID para operações fora do Open Finance, em conformidade com a regulação vigente.
- content.emoticon.white-check-mark `REQ.PG-03800` Permitir que o usuário siga o fluxo padrão da instituição para recuperação ou criação de acesso.
- content.emoticon.forbidden `REQ.PG-03900` Não exibir etapas adicionais ou utilizar métodos mais rigorosos de autenticação não contemplados em seu canal digital a fim de desincentivar a transação, conforme a regulação vigente.

![image-20260615-180041.png](../../../../../assets/2219263443/image-20260615-180041.png)

**Cenário: Seleção da conta de débito**

- content.emoticon.white-check-mark `REQ.PG-04000` Se o usuário tiver múltiplas contas na ID, tiver especificado a conta para pagamento na ITP e esta conta estiver válida e disponível após o login, exibi-la já selecionada por padrão.
- content.emoticon.white-check-mark `REQ.PG-04100` Se o usuário tiver múltiplas contas na ID, permitir que o usuário altere a conta de débito antes de confirmar a transação.
- content.emoticon.white-check-mark `REQ.PG-04200` Se o usuário tiver múltiplas contas na ID, exibir todas as contas aptas para seleção.
- content.emoticon.white-check-mark `REQ.PG-04300` Se o usuário tiver múltiplas contas na ID, indicar visualmente as contas que não estiverem aptas, com indicação clara do motivo.
  Ex.: desabilitação visual da conta inapta com *tag* indicando o motivo.
- content.emoticon.white-check-mark `REQ.PG-04400` Impedir a continuidade da jornada sem que uma conta válida seja selecionada.
- content.emoticon.white-check-mark `REQ.PG-04500` Manter o texto da opção de confirmação consistente, mesmo se a conta ainda não tiver sido selecionada.

![image-20260623-164310.png](../../../../../assets/2219263443/image-20260623-164310.png)

![image-20251010-134700.png](../../../../../assets/2219263443/image-20251010-134700.png)

**Atenção!**

Se resposta for negativa para alguma das perguntas do fluxograma apresentado, a Detentora não conseguirá utilizar o dado da conta de débito para facilitar a jornada.

**Cenário: Revisão e confirmação de transação de pagamento**

Após se autenticar, o usuário visualiza, na ID, os dados da transação informados pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04600` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para confirmação da transação.

- content.emoticon.white-check-mark `REQ.PG-04601` Exibir a descrição da autorização, quando informada pela ITP.
- content.emoticon.white-check-mark `REQ.PG-04602` Exibir os limites transacionais, quando informados pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04603` Exibir a data de início e a data de validade da autorização de acordo com o parâmetro definido pelo usuário, seja por uma data específica, por prazo indeterminado ou pela condição de atingimento de um limite previamente estabelecido.

![image-20260624-143715.png](../../../../../assets/2219263443/image-20260624-143715.png)

- content.emoticon.white-check-mark `REQ.PG-04604` Se os limites definidos na ITP forem superiores aos limites da conta na ID, exibir mensagem informando que a efetivação das transferências estará condicionada ao ajuste dos limites.   
  Ex.: Esse limite é maior que seu limite Pix diário. Acesse a área “Limites Pix” para ajustar e garantir a transferência.
- content.emoticon.white-check-mark `REQ.PG-04605` Se a autorização incluir um valor fixo (Ex. Transferir R$ 500,00 da conta X para a conta Y todo dia 10), e no momento da confirmação, a ID identificar insuficiência de saldo na conta selecionada, exibir mensagem informando que a efetivação das transferências estará condicionada à recomposição do saldo.

  Ex.: Você não possui saldo suficiente na sua conta. Adicione saldo até a data programada para garantir a transferência.

![image-20260623-163823.png](../../../../../assets/2219263443/image-20260623-163823.png)

- content.emoticon.white-check-mark `REQ.PG-04702` Exibir nome e CPF (mascarado)/CNPJ do usuário pagador.

- content.emoticon.white-check-mark `REQ.PG-04800` Exibir número da agência e número da conta da conta de débito selecionada.

- content.emoticon.white-check-mark `REQ.PG-04801` Exibir a descrição da autorização quando informada pela ITP.

- content.emoticon.white-check-mark `REQ.PG-05200` Exibir a forma de pagamento conforme informado pela ITP.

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

- content.emoticon.forbidden `REQ.PG-05801` Impossibilitar a alteração de parâmetros da autorização configurados na ITP.

![image-20260623-164209.png](../../../../../assets/2219263443/image-20260623-164209.png)

## Recomendações - ID

**Cenário: Seleção da conta de débito**

- content.emoticon.bulb `REC.PG-01600` Se a ITP capturar os dados de conta do usuário, utilizá-los para facilitar a autenticação na ID, contanto que não haja prejuízo dos protocolos de segurança para autenticação seguidos pelas instituições.

**Cenário: Exibição do saldo e limite**

- content.emoticon.bulb `REC.PG-01700`Exibir o saldo da conta e, se houver limite de crédito pré-aprovado, exibir também o limite disponível para que o usuário possa avaliar a viabilidade do pagamento.

![image-20260623-164508.png](../../../../../assets/2219263443/image-20260623-164508.png)

**Cenário: Cancelamento de transação de pagamento**

- content.emoticon.bulb `REC.PG-01800` Se o usuário tentar cancelar a transação, exibir uma mensagem de confirmação.  
  Ex.: Tem certeza que deseja cancelar a transação?
- content.emoticon.bulb `REC.PG-01900` Informar ao usuário que, se a transação não puder ser concluída, ele será redirecionado ao ambiente da ITP.

![image-20260623-165022.png](../../../../../assets/2219263443/image-20260623-165022.png)

---

# Etapa 4: Redirecionamento

**▸ Resumo**

Nesta etapa, o usuário:

- É redirecionado da Instituição Detentora de Conta (ID) para o ambiente da Iniciadora de Transação de Pagamento (ITP).

A ID deve:

- Garantir um redirecionamento seguro, automático e sem fricções.
- Redirecionar o usuário para o mesmo ambiente (app ou browser) em que iniciou a jornada.
- Quando aplicável, exibir mensagens de erro ou pendências, como autorizações em múltiplas alçadas ou indisponibilidade momentânea dos sistemas.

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

![image-20260623-165243.png](../../../../../assets/2219263443/image-20260623-165243.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-02000` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260624-193452.png](../../../../../assets/2219263443/image-20260624-193452.png)

---

# Etapa 5: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- É recebido no ambiente da Instituição Iniciadora de Transação de Pagamento (ITP) onde visualiza o resultado da solicitação.

A ITP deve:

- Apresentar com clareza o resultado da solicitação, com mensagens claras de sucesso ou falha.
- Disponibilizar um comprovante com os principais dados da solicitação.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientativas.

![image-20260623-205224.png](../../../../../assets/2219263443/image-20260623-205224.png)

## Requisitos - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.white-check-mark `REQ.PG-06900` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para efetivação da transação.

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

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

- content.emoticon.white-check-mark `REQ.PG-07802` Informar ao usuário sobre a necessidade de saldo e limites transacionais da conta no momento da efetivação do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07803` Informar que o uso do limite de crédito, quando contratado e disponível, é habilitado por padrão e que pode ser desabilitado na instituição de débito do usuário.

- content.emoticon.white-check-mark `REQ.PG-07812` Informar, com destaque, o caminho para acessar e gerenciar a autorização de pagamento na ITP.

- content.emoticon.white-check-mark `REQ.PG-07810` Informar, com destaque, que a autorização de pagamento pode ser cancelada tanto na ITP quanto na ID.

![image-20260826-190717.png](../../../../../assets/2219263443/image-20260826-190717.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-07900` Se o usuário tiver cancelado a solicitação, exibir mensagem confirmando o cancelamento da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08000` Se o usuário tiver cancelado a solicitação, exibir os dados da solicitação cancelada.

![image-20260623-170837.png](../../../../../assets/2219263443/image-20260623-170837.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

- content.emoticon.bulb `REC.PG-02102` Informar o horário limite para cancelamento conforme definido pelo arranjo de pagamento.

Ex.: Você pode cancelar essa autorização a qualquer momento.

![image-20260826-190841.png](../../../../../assets/2219263443/image-20260826-190841.png)

---
