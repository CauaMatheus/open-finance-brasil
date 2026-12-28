---
id: "2090644981"
titulo: "v.23.00.00 Pix Saque e Pix Troco via hybrid flow"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090644981/v.23.00.00+Pix+Saque+e+Pix+Troco+via+hybrid+flow"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix Saque e Pix Troco"
historico: true
---

# v.23.00.00 Pix Saque e Pix Troco via hybrid flow

# Visão geral

A Jornada de Iniciação de Pagamento com **Pix Saque e Pix Troco** ocorre quando:

1. O usuário lê o QR Code com as informações do pagamento e a Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para que o usuário realize uma transação de pagamento imediato com Pix via Open Finance com finalidade de saque ou troco.
2. Após revisar os dados, o usuário é informado sobre o direcionamento para o ambiente da Instituição Detentora de Conta (ID) escolhida, com clareza sobre as próximas etapas.
3. No ambiente da ID, o usuário se autentica conforme os padrões de segurança da instituição, visualiza os dados da transação configurada na ITP e confirma o pagamento.
4. Em seguida, o usuário é redirecionado para a ITP com segurança e agilidade.
5. Por fim, a ITP informa o status da solicitação de pagamento, concluindo a jornada.

![image-20260306-134434.png](../../../../assets/2219261687/image-20260306-134434.png)

---

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela **Wiscredi** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

## Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/o0bnPhe0PZgSNJhfqvknm9/3.-Inicia%C3%A7%C3%A3o-de-Pagamentos?node-id=84606-27206&p=f&viewport=120%2C4688%2C0.04&scaling=scale-down&content-scaling=fixed&starting-point-node-id=84606%3A27206&show-proto-sidebar=1&page-id=80335%3A2187&embed-host=share]

---

## Fluxo de telas

![image-20260623-142153.png](../../../../assets/2219261687/image-20260623-142153.png)![image-20260623-142233.png](../../../../assets/2219261687/image-20260623-142233.png)

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de pagamento imediato com finalidade de saque e troco com Pix via Open Finance.

## Etapas da jornada

1. Solicitação
2. Direcionamento
3. Confirmação
4. Redirecionamento
5. Efetivação

## Cenário de referência

- Pagamento imediato com Pix Saque ou Pix Troco.
- Alçada simples.
- Redirecionamento entre instituições no mesmo dispositivo.

> Jornadas que envolvam [troca de dispositivo](../v.23.00.00-variacoes-da-jornada-de-pagamentos/v.23.00.00-pagamentos-via-hybrid-flow-com-hand-off.md) e [transações temporizadas](../v.23.00.00-variacoes-da-jornada-de-pagamentos/v.23.00.00-transacoes-temporizadas/v.23.00.00-transacoes-temporizadas-via-hybrid-flow.md) devem observar as regras específicas previstas nas páginas correspondentes.

**Atenção!**

A jornada de **Pix Saque e Pix Troco** não suporta pagamentos com múltiplos aprovadores.

Consulte a página [**Casos de erro de Pix Saque e Pix Troco**](v.23.00.00-casos-de-erro-de-pix-saque-e-pix-troco.md) para mais informações sobre os possíveis erros e como comunicá-los ao usuário durante a jornada.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

![image-20260306-135435.png](../../../../assets/2219261687/image-20260306-135435.png)

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a jornada de pagamento com Pix Saque e Pix Troco via Open Finance.
- Escolhe a Instituição Detentora de Conta (ID) que será usada para realizar o pagamento.
- Lê o QR Code fornecido pelo recebedor (agente de saque ou participante).
- Define e revisa os dados da transação conforme as regras da forma de iniciação selecionada.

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

![image-20260622-204554.png](../../../../assets/2219262153/image-20260622-204554.png)

**Cenário: Busca e seleção da ID**

- content.emoticon.white-check-mark `REQ.PG-00300` Exibir ferramenta de busca e seleção da ID.
- content.emoticon.white-check-mark `REQ.PG-00400` Permitir que o usuário busque tanto pela marca da instituição quanto por um participante associado, exibindo corretamente a marca correspondente nos resultados.
- content.emoticon.white-check-mark `REQ.PG-00500` Permitir que a seleção final da ID seja feita somente pela marca da instituição, e não pelo nome do participante associado.
- content.emoticon.white-check-mark `REQ.PG-00600` Exibir apenas marcas adequadas ao tipo de público identificado (PF ou PJ).
- content.emoticon.white-check-mark `REQ.PG-00700` Exibir cada marca uma única vez, mesmo que existam múltiplos registros para ela no Diretório de Participantes.

![image-20260622-204757.png](../../../../assets/2219261687/image-20260622-204757.png)

**Cenário: Onboarding de Pix Saque e Pix Troco**

- (seleção) `REQ.PG-00708` Se a ITP decidir disponibilizar onboarding, exibir as informações mínimas sobre o serviço de Pix Saque e Pix Troco via Open Finance conforme exigido pelo arranjo de pagamento.
- (seleção) `REQ.PG-00709` Além das informações mínimas exigidas pelo arranjo de pagamento para onboarding de Pix Saque e Pix Troco, informar que o pagamento pode estar sujeito a cobrança de tarifa pela ID.
- (seleção) `REQ.PG-00710` Além das informações mínimas exigidas pelo arranjo de pagamento para onboarding de Pix Saque e Pix Troco, informar que eventual tarifa cobrada pela ID pode ser consultada no comprovante do pagamento disponibilizado pela ID.

![image-20260622-181612.png](../../../../assets/2219262153/image-20260622-181612.png)

**Cenário: Consulta aos locais que ofertam o serviço de Pix Saque e Pix Troco**

- content.emoticon.white-check-mark `REQ.PG-00711` Se a ITP disponibilizar a funcionalidade de consulta aos locais que ofertam Pix Saque e Pix Troco, exibir as informações mínimas sobre a funcionalidade conforme exigido pelo arranjo de pagamento.

![image-20260622-181833.png](../../../../assets/2219262153/image-20260622-181833.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00900` Permitir que o usuário preencha ou altere o valor quando permitido pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

![image-20260622-181700.png](../../../../assets/2219262153/image-20260622-181700.png)

- content.emoticon.white-check-mark `REQ.PG-01100` Se a ITP cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01300` Exibir a data do pagamento.

- content.emoticon.white-check-mark `REQ.PG-01500`Exibir a descrição automaticamente conforme a forma de iniciação do pagamento.

![image-20260622-182733.png](../../../../assets/2219262153/image-20260622-182733.png)

- content.emoticon.white-check-mark `REQ.PG-01700`Exibir os dados do recebedor automaticamente em pagamentos via chave Pix, Pix Copia e Cola e Pix via QR Code.

- content.emoticon.white-check-mark `REQ.PG-01800`Exibir nome e CPF (mascarado)/CNPJ do recebedor.

**Nota**
Nesta etapa, a exibição do nome da instituição de destino do recebedor é opcional e fica a critério do participante.

![image-20260622-182951.png](../../../../assets/2219262153/image-20260622-182951.png)

- content.emoticon.white-check-mark `REQ.PG-01900`Exibir o nome da ID selecionada pelo usuário, se essa etapa tiver sido apresentada antes da revisão da transação.

- content.emoticon.white-check-mark `REQ.PG-02000` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260622-183032.png](../../../../assets/2219262153/image-20260622-183032.png)

- content.emoticon.white-check-mark `REQ.PG-02100` Informar ao usuário que a transação será concluída apenas se houver saldo e limite transacional disponíveis na conta de débito.

- content.emoticon.white-check-mark `REQ.PG-02101` Informar que o pagamento pode estar sujeito a cobrança de tarifa pela ID.
- content.emoticon.white-check-mark `REQ.PG-02102` Informar que eventual tarifa cobrada pela ID pode ser consultada no comprovante do pagamento disponibilizado pela ID.

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

- content.emoticon.white-check-mark `REQ.PG-02500` Informar ao usuário que, ao continuar, ele será direcionado para a ID para confirmar a solicitação.

![image-20260622-183255.png](../../../../assets/2219261687/image-20260622-183255.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260622-183533.png](../../../../assets/2219261687/image-20260622-183533.png)

**Cenário: Onboarding**

- content.emoticon.bulb `REC.PG-00200` Exibir onboarding para informar o usuário sobre a oferta do serviço pela ITP.

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb`REC.PG-00501` No onboarding, destacar visualmente a informação de que o agente de saque não pode cobrar taxa pela prestação do serviço.
- content.emoticon.bulb`REC.PG-00502` No onboarding, destacar visualmente a informação de que a transação está sujeita a cobrança de tarifa pela ID.
- content.emoticon.bulb`REC.PG-00503` No onboarding, destacar visualmente a informação de que a consulta de eventual tarifa cobrada pela ID pode ser feita no comprovante da transação disponibilizado pela ID.
- content.emoticon.bulb`REC.PG-00504` No onboarding, destacar visualmente a informação de que a consulta aos limites de saques gratuitos deve ser feita no ambiente da ID.

![image-20260622-183829.png](../../../../assets/2219262153/image-20260622-183829.png)

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260622-184017.png](../../../../assets/2219262153/image-20260622-184017.png)

**Cenário: Consulta aos locais que ofertam o serviço de Pix Saque e Pix Troco**

- content.emoticon.bulb `REC.PG-00601` Nos detalhes dos locais que ofertam Pix Saque e Pix Troco, informar com destaque que o agente de saque não pode cobrar taxa pela prestação do serviço.
  Ex.: Nenhuma taxa adicional pode ser cobrada pelo serviço.

![image-20260622-184120.png](../../../../assets/2219261687/image-20260622-184120.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00602` Na solicitação do pagamento, destacar visualmente a informação de que o agente de saque não pode cobrar taxa pela prestação do serviço.
- content.emoticon.bulb `REC.PG-00603` Na solicitação do pagamento, destacar visualmente a informação de que a transação está sujeita a cobrança de tarifa pela ID.
- content.emoticon.bulb `REC.PG-00604` Na solicitação do pagamento, destacar visualmente a informação de que a consulta de eventual tarifa cobrada pela ID pode ser feita no comprovante da transação disponibilizado pela ID.
- content.emoticon.bulb `REC.PG-00605` Na solicitação do pagamento, destacar visualmente a informação de que a consulta aos limites de saques gratuitos deve ser feita no ambiente da ID.
- content.emoticon.bulb `REC.PG-00606` Na solicitação do pagamento com a finalidade de troco, exibir com destaque:

  - Valor da compra.
  - Valor do troco.
  - Valor total (compra + troco)

![image-20260622-184855.png](../../../../assets/2219262153/image-20260622-184855.png)

**Cenário: Solicitação de vinculação de conta via jornada de pagamento**

**Se a ITP oferecer a jornada de Vinculação de Conta para JSR a partir do pagamento**

- content.emoticon.bulb `REC.PG-00700` Se o usuário não possuir nenhuma conta vinculada, informar que é necessário fazer um vínculo previamente e direcioná-lo para a jornada de Vinculação de Conta.

![image-20260624-181233.png](../../../../assets/2219261687/image-20260624-181233.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

- content.emoticon.bulb `REC.PG-01100` Exibir a data do pagamento preenchida com a data da solicitação.

![image-20260622-185150.png](../../../../assets/2219261687/image-20260622-185150.png)

- content.emoticon.bulb `REC.PG-01200` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

![image-20260623-171626.png](../../../../assets/2219261687/image-20260623-171626.png)

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260622-185350.png](../../../../assets/2219261687/image-20260622-185350.png)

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

- content.emoticon.white-check-mark `REQ.PG-03500` Na tela do direcionamento, informar que o usuário possui até 5 minutos para confirmar a solicitação de autorização de pagamento na ID.
  Ex.: Você tem até 5 minutos para confirmar a operação.

- content.emoticon.white-check-mark `REQ.PG-03600` Em dispositivos móveis, direcionar o usuário diretamente para o aplicativo da ID, sem passar por navegadores intermediários.

![image-20260622-185911.png](../../../../assets/2219261687/image-20260622-185911.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-01400` Se a jornada for interrompida nesta etapa, permitir que o usuário retome-a facilmente através dos canais digitais da ITP.

- content.emoticon.bulb `REC.PG-01500` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260622-190053.png](../../../../assets/2219261687/image-20260622-190053.png)

---

# Etapa 3: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Se autentica na Instituição Detentora de Conta (ID).
- Em caso de múltiplas contas de débito, pode escolher a que deseja usar para fazer o pagamento.
- Revisa as informações do pagamento enviadas pela Instituição Iniciadora de Transação de Pagamento (ITP).
- Confirma a solicitação.

A ID deve:

- Garantir um ambiente seguro para autenticação.
- Exibir o resumo da solicitação.
- Permitir a edição da conta de débito, em caso de múltiplas contas.
- Viabilizar a confirmação com o mínimo de fricção.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.
- Comunicar o resultado da solicitação à ITP.
- Enviar notificações ao usuário e aos demais aprovadores nos cenários de múltiplos aprovadores.

![image-20260622-193616.png](../../../../assets/2219261687/image-20260622-193616.png)

## Requisitos - ID

**Cenário: Autenticação na Detentora**

- content.emoticon.white-check-mark `REQ.PG-03700` Solicitar a autenticação do usuário conforme os padrões já definidos pela própria ID para operações fora do Open Finance, em conformidade com a regulação vigente.
- content.emoticon.white-check-mark `REQ.PG-03800` Permitir que o usuário siga o fluxo padrão da instituição para recuperação ou criação de acesso.
- content.emoticon.forbidden `REQ.PG-03900` Não exibir etapas adicionais ou utilizar métodos mais rigorosos de autenticação não contemplados em seu canal digital a fim de desincentivar a transação, conforme a regulação vigente.

![image-20260615-180041.png](../../../../assets/2219263443/image-20260615-180041.png)

**Cenário: Seleção da conta de débito**

- content.emoticon.white-check-mark `REQ.PG-04000` Se o usuário tiver múltiplas contas na ID, tiver especificado a conta para pagamento na ITP e esta conta estiver válida e disponível após o login, exibi-la já selecionada por padrão.
- content.emoticon.white-check-mark `REQ.PG-04100` Se o usuário tiver múltiplas contas na ID, permitir que o usuário altere a conta de débito antes de confirmar a transação.
- content.emoticon.white-check-mark `REQ.PG-04200` Se o usuário tiver múltiplas contas na ID, exibir todas as contas aptas para seleção.
- content.emoticon.white-check-mark `REQ.PG-04300` Se o usuário tiver múltiplas contas na ID, indicar visualmente as contas que não estiverem aptas, com indicação clara do motivo.
  Ex.: desabilitação visual da conta inapta com *tag* indicando o motivo.
- content.emoticon.white-check-mark `REQ.PG-04400` Impedir a continuidade da jornada sem que uma conta válida seja selecionada.
- content.emoticon.white-check-mark `REQ.PG-04500` Manter o texto da opção de confirmação consistente, mesmo se a conta ainda não tiver sido selecionada.

![image-20260622-193337.png](../../../../assets/2219261687/image-20260622-193337.png)

![image-20251010-134700.png](../../../../assets/2219263443/image-20251010-134700.png)

**Atenção!**

Se resposta for negativa para alguma das perguntas do fluxograma apresentado, a Detentora não conseguirá utilizar o dado da conta de débito para facilitar a jornada.

**Cenário: Revisão e confirmação de transação de pagamento**

Após se autenticar, o usuário visualiza, na ID, os dados da transação informados pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04600` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para confirmação da transação.

- content.emoticon.white-check-mark `REQ.PG-04700` Exibir o valor do pagamento conforme informado pela ITP.

- content.emoticon.white-check-mark `REQ.PG-04800` Exibir número da agência e número da conta da conta de débito selecionada.

- content.emoticon.white-check-mark `REQ.PG-04900` Exibir a descrição do pagamento quando informada pela ITP.

- content.emoticon.white-check-mark `REQ.PG-05000` Exibir nome e CPF (mascarado ou não)/CNPJ do recebedor.

**Nota**
Nesta etapa, a exibição do nome da instituição de destino do recebedor é opcional e fica a critério do participante.

![image-20260622-193821.png](../../../../assets/2219261687/image-20260622-193821.png)

- content.emoticon.white-check-mark `REQ.PG-05100` Exibir a data do pagamento conforme informado pela ITP.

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

![image-20260622-194007.png](../../../../assets/2219261687/image-20260622-194007.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

![image-20260622-194110.png](../../../../assets/2219261687/image-20260622-194110.png)

- content.emoticon.white-check-mark `REQ.PG-06100` Redirecionar o usuário para a ITP se ele cancelar a operação.
- content.emoticon.white-check-mark `REQ.PG-06200` Redirecionar o usuário para a ITP se ele retornar manualmente à etapa anterior da jornada (por meio de botão do ambiente digital, botão do dispositivo, link clicável etc.) e não seja possível exibir a tela imediatamente anterior.

## Recomendações - ID

**Cenário: Seleção da conta de débito**

- content.emoticon.bulb `REC.PG-01600` Se a ITP capturar os dados de conta do usuário, utilizá-los para facilitar a autenticação na ID, contanto que não haja prejuízo dos protocolos de segurança para autenticação seguidos pelas instituições.

![image-20260615-182239.png](../../../../assets/2219261687/image-20260615-182239.png)

**Cenário: Exibição do saldo e limite**

- content.emoticon.bulb `REC.PG-01700`Exibir o saldo da conta e, se houver limite de crédito pré-aprovado, exibir também o limite disponível para que o usuário possa avaliar a viabilidade do pagamento.

![image-20260622-194327.png](../../../../assets/2219261687/image-20260622-194327.png)

**Cenário: Revisão e confirmação da transação de pagamento**

- content.emoticon.bulb `REC.PG-01703` Na revisão do pagamento, destacar visualmente a informação de que o agente de saque não pode cobrar taxa pela prestação do serviço.
- content.emoticon.bulb `REC.PG-01704` Quando o valor da tarifa não puder ser apresentado antes da confirmação, informar com destaque as condições que podem gerar cobrança.
  Ex.: Caso essa transação seja passível de tarifação, será cobrada uma tarifa de R$ 0,20. Consulte o comprovante na área de gestão.
- content.emoticon.bulb `REC.PG-01705` Na revisão do pagamento, quando possível, informar com destaque a quantidade de saques gratuitos restantes no mês vigente.
  Ex.: Você ainda tem 1 de 4 saques gratuitos esse mês. A partir do 5º saque, será cobrada uma taxa de R$ 0,20 por saque.
- content.emoticon.bulb `REC.PG-01706` Na revisão do pagamento, orientar o usuário a consultar o valor efetivamente cobrado no comprovante disponibilizado pela ID.
  Ex.: Consulte o comprovante do pagamento para visualizar a (eventual) cobrança
- content.emoticon.bulb `REC.PG-01707` Na revisão do pagamento com a finalidade de troco, exibir com destaque:

  - Valor da compra.
  - Valor do troco.
  - Valor total (compra + troco)

![image-20260622-194938.png](../../../../assets/2219261687/image-20260622-194938.png)

**Cenário: Cancelamento de transação de pagamento**

- content.emoticon.bulb `REC.PG-01800` Se o usuário tentar cancelar a transação, exibir uma mensagem de confirmação.  
  Ex.: Tem certeza que deseja cancelar a transação?
- content.emoticon.bulb `REC.PG-01900` Informar ao usuário que, se a transação não puder ser concluída, ele será redirecionado ao ambiente da ITP.

![image-20260624-181635.png](../../../../assets/2219261687/image-20260624-181635.png)

---

# Etapa 4: Redirecionamento

**▸ Resumo**

Nesta etapa, o usuário:

- É redirecionado da Instituição Detentora de Conta (ID) para o ambiente da Iniciadora de Transação de Pagamento (ITP).

A ID deve:

- Garantir um redirecionamento seguro, automático e sem fricções.
- Redirecionar o usuário para o mesmo ambiente (app ou browser) em que iniciou a jornada.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientativas.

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

![image-20260622-195354.png](../../../../assets/2219261687/image-20260622-195354.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.PG-02000` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260622-195428.png](../../../../assets/2219261687/image-20260622-195428.png)

---

# Etapa 5: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- É recebido no ambiente da Instituição Iniciadora de Transação de Pagamento (ITP) onde visualiza o resultado da transação.

A ITP deve:

- Apresentar com clareza o resultado da transação, com mensagens claras de sucesso ou falha.
- Disponibilizar os detalhes da transação e acesso ao comprovante.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientativas.

![image-20260623-210656.png](../../../../assets/2219261687/image-20260623-210656.png)

## Requisitos - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.white-check-mark `REQ.PG-06900` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para efetivação da transação.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07301` Informar que a transação pode ter sido tarifada pela ID.
- content.emoticon.white-check-mark `REQ.PG-07302` Informar que eventual tarifa cobrada pela ID pode ser consultada no comprovante do pagamento disponibilizado pela ID.

  Ex.: Se o limite de saques gratuitos foi ultrapassado, seu banco pode ter cobrado uma taxa. Consulte o comprovante no app do seu banco.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260623-142008.png](../../../../assets/2219262153/image-20260623-142008.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-07900` Se o usuário tiver cancelado a solicitação, exibir mensagem confirmando o cancelamento da solicitação.

- content.emoticon.white-check-mark `REQ.PG-08000` Se o usuário tiver cancelado a solicitação, exibir os dados da solicitação cancelada.

![image-20260622-200313.png](../../../../assets/2219261687/image-20260622-200313.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

- content.emoticon.bulb`REC.PG-02103` Destacar visualmente a informação de que o pagamento pode ter sido tarifado pela ID.
- content.emoticon.bulb`REC.PG-02104` Destacar visualmente a informação de que a consulta de eventual tarifa cobrada pela ID pode ser feita no comprovante do pagamento disponibilizado pela ID.

![image-20260622-201144.png](../../../../assets/2219262153/image-20260622-201144.png)

---
