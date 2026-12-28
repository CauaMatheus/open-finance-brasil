---
id: "2219268452"
titulo: "v.26.00.00 Vinculação de Conta (JSR) via hybrid flow"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219268452/v.26.00.00+Vincula+o+de+Conta+JSR+via+hybrid+flow"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Vinculação de Conta (JSR)"
historico: false
---

# v.26.00.00 Vinculação de Conta (JSR) via hybrid flow

# Visão geral

A Jornada de **Vinculação de Conta para pagamentos Sem Redirecionamento (JSR)** ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração de um vínculo entre a ITP, o dispositivo do usuário e a Instituição Detentora de Conta (ID) do usuário.
2. Após revisar os dados, o usuário é informado sobre o direcionamento para o ambiente da Instituição Detentora de Conta (ID) escolhida, com clareza sobre as próximas etapas.
3. No ambiente da ID, o usuário se autentica conforme os padrões de segurança da instituição, configura dados do vínculo como prazo e limites, e confirma.
4. Em seguida, o usuário é redirecionado para a ITP com segurança e agilidade.
5. Na ITP, o usuário valida a chave de segurança para confirmar os pagamentos futuros e é informado sobre o resultado da solicitação do vínculo, concluindo a jornada.

---

# Jornada de Vinculação de Conta (JSR)

![image-20260713-143447.png](../../../../assets/2219268452/image-20260713-143447.png)

---

# Telas de exemplo

**Nota**

Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

# Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/T8f2EDMTGUN0yDEEXlaXzF/4.-Jornada-sem-redirecionamento?node-id=3882-10423&p=f&viewport=191%2C1761%2C0.08&scaling=scale-down&content-scaling=fixed&starting-point-node-id=3882%3A10423&page-id=276%3A12481&show-proto-sidebar=1&embed-host=share]

---

# Fluxo de telas

![image-20260713-143731.png](../../../../assets/2219268452/image-20260713-143731.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à Jornada de Vinculação de Conta para a Jornada de pagamentos Sem Redirecionamento (JSR)

## Etapas da jornada

1. Solicitação
2. Direcionamento
3. Confirmação
4. Redirecionamento
5. Efetivação

## Cenário de referência

- Vinculação de Conta imediata entre ITP, dispositivo e ID.
- Alçada simples.
- Redirecionamento entre instituições no mesmo dispositivo.

> Jornadas que envolvam o [compartilhamento de saldo e limite via Jornada Otimizada](v.26.00.00-jornada-otimizada-em-vinculacao-de/_index.md) e [troca de dispositivo](v.26.00.00-vinculacao-de-conta-jsr-via-hybrid-flow-com-hand-off.md) devem observar as regras específicas previstas nas páginas correspondentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a jornada de vinculação de conta na Instituição Iniciadora de Transação de Pagamento (ITP).
- Escolhe a Instituição Detentora de Conta (ID) que será utilizada para realizar os pagamentos sem redirecionamento.

A ITP deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente da ID.
- Validar os dados inseridos, ocultar informações sensíveis.
- Preparar a solicitação de vinculação de conta para envio à ID.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

## Requisitos - ITP

**Cenário: Solicitação de vinculação de conta**

- content.emoticon.white-check-mark `REQ.VC-00100`Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: tooltip, selo, frase como "com a segurança do Open Finance”.
- content.emoticon.white-check-mark `REQ.VC-00200` Informar ao usuário que o vínculo de conta está sendo criado para realização de transações futuras.
- content.emoticon.white-check-mark `REQ.VC-00300` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.VC-00400`Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.VC-00500` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.
- content.emoticon.white-check-mark `REQ.VC-00600` Informar ao usuário que ao continuar, ele será direcionado para a ID para confirmar a vinculação.

![image-20260610-183710.png](../../../../assets/2219268452/image-20260610-183710.png)

**Cenário: Busca e seleção da ID**

- content.emoticon.white-check-mark `REQ.VC-01200`Exibir ferramenta de busca e seleção da ID.
- content.emoticon.white-check-mark `REQ.VC-01300` Exibir todas as Detentoras que ofereçam a JSR.
- content.emoticon.white-check-mark `REQ.VC-01400` Permitir que o usuário busque tanto pela marca da ID quanto por um participante associado, exibindo corretamente a marca correspondente nos resultados.
- content.emoticon.white-check-mark `REQ.VC-01500` Permitir que a seleção final da ID seja feita somente pela marca da instituição, e não pelo nome do participante associado.
- content.emoticon.white-check-mark `REQ.VC-01600` Exibir apenas marcas adequadas ao tipo de público identificado (PF ou PJ).
- content.emoticon.white-check-mark `REQ.VC-01700` Exibir cada marca uma única vez, mesmo que existam múltiplos registros para ela no Diretório de Participantes.

![image-20260610-184522.png](../../../../assets/2219268452/image-20260610-184522.png)

## Recomendações - ITP

**Cenário: Onboarding**

- content.emoticon.bulb `REC.VC-00100`Disponibilizar, ao menos na primeira jornada de vinculação de conta, onboarding com informações claras sobre as principais regras do serviço.
- content.emoticon.bulb `REC.VC-00200` No onboarding, informar o que é a vinculação de conta e suas vantagens.
- content.emoticon.bulb `REC.VC-00300` No onboarding, informar sobre a possibilidade de definição de limite diário/por transação para o vínculo.
- content.emoticon.bulb `REC.VC-00400` No onboarding, informar sobre a possibilidade de definição de um apelido para o dispositivo autorizado.
- content.emoticon.bulb `REC.VC-00500` No onboarding, informar sobre a possibilidade de definição de prazo de validade do vínculo.
- content.emoticon.bulb `REC.VC-00600` No onboarding, informar sobre a possibilidade de cancelamento do vínculo de conta a qualquer momento.
- content.emoticon.bulb `REC.VC-00700` No onboarding, informar claramente os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.

![image-20260610-184929.png](../../../../assets/2219268452/image-20260610-184929.png)

**Cenário: Geral**

- content.emoticon.bulb `REC.VC-00800` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.
- content.emoticon.bulb `REC.VC-00900`Solicitar dados complementares para compor análises de prevenção à fraude, validade de identidade ou outras próprias de cada instituição.
- content.emoticon.bulb `REC.VC-01000` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.
- content.emoticon.bulb `REC.VC-01100` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

![image-20260610-185248.png](../../../../assets/2219268452/image-20260610-185248.png)

---

# Etapa 2: Direcionamento

**▸ Resumo**

Nesta etapa, o usuário:

- É direcionado da Iniciadora (ITP) para a sua Detentora de Conta (ID).

A ITP deve:

- Orientar o usuário sobre o direcionamento.
- Assegurar que a navegação ocorra de forma transparente, conforme o dispositivo utilizado.
- Quando aplicável, exibir mensagens de erro claras ao usuário.

## **Requisitos - ITP**

**Cenário: Direcionamento hybrid flow**

- content.emoticon.white-check-mark `REQ.VC-01800` Direcionar o usuário para um canal digital seguro.
- content.emoticon.white-check-mark `REQ.VC-01900` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador) e possuir o aplicativo da ID instalado, direcioná-lo para o aplicativo da ID (hybrid flow).
- content.emoticon.white-check-mark `REQ.VC-02000` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador), não possuir o aplicativo da ID instalado e a ID for *app-only*, direcioná-lo para a loja de aplicativos.
- content.emoticon.white-check-mark `REQ.VC-02100` Se o usuário iniciar a jornada na ITP em dispositivo móvel (aplicativo ou navegador), não possuir o aplicativo da ID instalado e a ID for *app+browser* ou *browser-only*, direcioná-lo para o ambiente da ID no navegador ou para a loja de aplicativos.
- content.emoticon.white-check-mark `REQ.VC-02200` Se o usuário iniciar a jornada na ITP em desktop e a ID for *app-only*, direcioná-lo para o aplicativo por meio de Hand-off (hybrid flow com Hand-off).
- content.emoticon.white-check-mark `REQ.VC-02300` Se o usuário iniciar a jornada na ITP em desktop e a ID for *app+browser* ou *browser-only*, direcioná-lo para o aplicativo da ID ou para o ambiente da ID no navegador.

**Cenário: Tela de transição**

- content.emoticon.white-check-mark `REQ.VC-02400` Durante o direcionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o direcionamento.
- content.emoticon.white-check-mark `REQ.VC-02500` Na tela do direcionamento, informar que o direcionamento está em andamento.
  Ex.: Estamos te direcionando para confirmar a operação.
- content.emoticon.white-check-mark `REQ.VC-02600` Na tela do direcionamento, informar que o direcionamento é seguro.
  Ex.: Direcionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.VC-02700` Na tela do direcionamento, informar que o usuário possui até 15 minutos para confirmar a vinculação de conta na ID.
  Ex.: Você tem até 15 minutos para confirmar a operação.

- content.emoticon.white-check-mark `REQ.VC-02800` Em dispositivos móveis, direcionar o usuário diretamente para o aplicativo da ID, sem passar por navegadores intermediários.

![image-20260610-185619.png](../../../../assets/2219268452/image-20260610-185619.png)

## Recomendações - ITP

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.VC-01200` Se a jornada for interrompida nesta etapa, permitir que o usuário retome-a facilmente através dos canais digitais da ITP.
- content.emoticon.bulb `REC.VC-01300` Utilizar elementos visuais e textuais que reforcem o direcionamento, como loaders, animações, barras de progresso ou indicadores visuais.

![image-20260716-195220.png](../../../../assets/2219268452/image-20260716-195220.png)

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
- Exibir o resumo da vinculação.
- Permitir a edição da conta de débito, em caso de múltiplas contas.
- Viabilizar a confirmação com o mínimo de fricção.
- Quando aplicável, exibir mensagens de erro claras ao usuário.
- Comunicar o resultado da autorização à ITP.
- Enviar notificações ao usuário e, quando aplicável, aos demais aprovadores — em casos de múltiplas alçadas ou falha na conclusão da autorização.

## Requisitos - ID

**Cenário: Autenticação na Detentora**

- content.emoticon.white-check-mark `REQ.VC-02900` Solicitar a autenticação do usuário conforme os padrões já definidos pela própria ID para operações fora do Open Finance, em conformidade com a regulação vigente.
- content.emoticon.white-check-mark `REQ.VC-03000` Permitir que o usuário siga o fluxo padrão da instituição para recuperação ou criação de acesso.
- content.emoticon.forbidden `REQ.VC-03100` Não exibir etapas adicionais ou utilizar métodos mais rigorosos de autenticação não contemplados em seu canal digital afim de desincentivar a transação, conforme a regulação vigente.
- content.emoticon.forbidden `REQ.VC-03200` Impedir que um usuário com CPF diferente daquele declarado pela ITP acesse a tela de autorização do vínculo de conta, informando com clareza sobre o motivo do impedimento.

![image-20260610-185916.png](../../../../assets/2219268452/image-20260610-185916.png)

**Cenário: Seleção da conta de débito**

- content.emoticon.white-check-mark `REQ.VC-03300` Se o usuário tiver múltiplas contas na ID e ele tiver especificado a conta para pagamento na ITP e esta conta estiver válida e disponível após o login, exibi-la já selecionada por padrão.

- content.emoticon.white-check-mark `REQ.VC-03400` Se houver múltiplas contas na ID, permitir que o usuário altere a conta de débito antes de confirmar a transação.
- content.emoticon.white-check-mark `REQ.VC-03500` Se houver múltiplas contas na ID, exibir todas as contas aptas para seleção.
- content.emoticon.white-check-mark `REQ.VC-03600` Se houver múltiplas contas na ID, indicar visualmente as contas que não estiverem aptas, com indicação clara do motivo.
  Ex.: desabilitação visual da conta inapta com *tag* indicando o motivo.
- content.emoticon.white-check-mark `REQ.VC-03700` Impedir a continuidade da jornada sem que uma conta válida seja selecionada.
- content.emoticon.white-check-mark `REQ.VC-03800` Manter o texto da opção de confirmação consistente, mesmo se a conta ainda não tiver sido selecionada.

![image-20260616-143702.png](../../../../assets/2219268452/image-20260616-143702.png)

![image-20251010-134700.png](../../../../assets/2219263443/image-20251010-134700.png)

**Atenção!**

Se resposta for negativa para alguma das perguntas do fluxograma apresentado, a Detentora não conseguirá utilizar o dado da conta de débito para facilitar a jornada.

**Cenário: Revisão e confirmação da vinculação de conta**

Após se autenticar, o usuário deve visualizar, na ID, todas as informações do vínculo de conta informadas pela ITP.

- content.emoticon.white-check-mark `REQ.VC-03900` Para titular da conta pessoa física, exibir nome e CPF do usuário de forma mascarada.
- content.emoticon.white-check-mark `REQ.VC-04000` Para titular da conta pessoa jurídica, exibir a razão social e CNPJ do usuário.
- content.emoticon.white-check-mark `REQ.VC-04100` Exibir números da agência e conta da conta de débito selecionada para o vínculo.
- content.emoticon.white-check-mark `REQ.VC-04200` Permitir a definição da data de validade do vínculo, com prazo padrão preenchido de 5 anos.
- content.emoticon.white-check-mark `REQ.VC-04300` Permitir que o usuário altere a data de validade do vínculo, inclusive para prazo indeterminado.
- content.emoticon.white-check-mark `REQ.VC-04400` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

![image-20260713-145052.png](../../../../assets/2219268452/image-20260713-145052.png)

- content.emoticon.white-check-mark `REQ.VC-04500` Permitira definição dos limites diário e por transação para pagamentos com o vínculo de conta.
- content.emoticon.white-check-mark `REQ.VC-04600` Manter o limite diário não preenchido por padrão e permitir que o usuário insira um valor. ​
- content.emoticon.white-check-mark `REQ.VC-04700`Manter o limite por transação não preenchido por padrão e permitir que o usuário insira um valor.
- content.emoticon.white-check-mark `REQ.VC-04800`Impedir que o usuário defina um valor máximo por transação superior ao valor máximo diário.
- content.emoticon.white-check-mark `REQ.VC-04900` Informar o usuário que os limites do Pix serão considerados.
- content.emoticon.white-check-mark `REQ.VC-05000` Para conta conjunta de pessoas físicas, permitir que cada titular autorize seu próprio dispositivo.

- content.emoticon.white-check-mark `REQ.VC-05100` Informar ao usuário que, após a confirmação, ele será redirecionado para a ITP.
- content.emoticon.white-check-mark `REQ.VC-05200` Permitir que, após se autenticar e revisar os dados da vinculação de conta, o usuário conclua a operação com uma única confirmação.
- content.emoticon.white-check-mark `REQ.VC-05300` Se a instituição utilizar um método adicional de confirmação da transação, seguir o mesmo padrão utilizado fora do Open Finance.
- content.emoticon.forbidden `REQ.VC-05400` Não exibir Termos e Condições durante a jornada de vinculação de conta.
- content.emoticon.white-check-mark `REQ.VC-05500` Não exibir qualquer aspecto que desvie o foco do usuário em confirmar a vinculação de conta, como, por exemplo link, botão, imagem, texto, entre outros.

![image-20260713-145956.png](../../../../assets/2219268452/image-20260713-145956.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.VC-05800` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.VC-05900` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.
- content.emoticon.white-check-mark `REQ.VC-06000` Redirecionar o usuário para a ITP se ele cancelar a operação.
- content.emoticon.white-check-mark `REQ.VC-06100` Redirecionar o usuário para a ITP se ele retornar manualmente à etapa anterior da jornada (por meio de botão do ambiente digital, botão do dispositivo, link clicável etc.) e não seja possível exibir a tela imediatamente anterior.

![image-20260616-143923.png](../../../../assets/2219268452/image-20260616-143923.png)

## Recomendações - ID

**Cenário: Seleção da conta de débito**

- content.emoticon.bulb `REC.VC-01400` Se a ITP capturar os dados de conta do usuário, utilizá-los para facilitar a autenticação na ID, contanto que não haja prejuízo dos protocolos de segurança para autenticação seguidos pelas instituições.

![image-20260610-201803.png](../../../../assets/2219268452/image-20260610-201803.png)

**Cenário: Revisão e confirmação da vinculação de conta**

- content.emoticon.bulb `REC.VC-01500` Permitir a definição de um nome/apelido para o dispositivo autorizado.

![image-20260616-143942.png](../../../../assets/2219268452/image-20260616-143942.png)

**Cenário: Cancelamento da vinculação de conta**

- content.emoticon.bulb `REC.VC-01600` Se o usuário tentar cancelar a vinculação de conta, exibir uma mensagem de confirmação.  
  Ex.: Tem certeza que deseja cancelar a vinculação?

![image-20260616-143959.png](../../../../assets/2219268452/image-20260616-143959.png)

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

- content.emoticon.white-check-mark `REQ.VC-06200` Durante o redirecionamento, exibir uma tela informativa, sem exigir ação adicional do usuário para confirmar o redirecionamento.
- content.emoticon.white-check-mark `REQ.VC-06300` Na tela do redirecionamento, informar que o redirecionamento está em andamento.
  Ex.: Aguarde enquanto te redirecionamos para concluir a vinculação.
- content.emoticon.white-check-mark `REQ.VC-06400` Na tela do redirecionamento, informar que o redirecionamento é seguro.
  Ex.: Redirecionamento com a segurança Open Finance.
- content.emoticon.white-check-mark `REQ.VC-06500` Na tela do redirecionamento, informar que o redirecionamento é necessário para efetivação da operação.
  Ex.: Aguarde enquanto te redirecionamos para concluir a vinculação.

- content.emoticon.white-check-mark `REQ.VC-06600` Em dispositivos móveis, redirecionar o usuário diretamente para o aplicativo da ITP, sem passar por navegadores intermediários.
- content.emoticon.white-check-mark `REQ.VC-06700` Redirecionar o usuário ao mesmo ambiente da ITP utilizado no início da jornada.

![image-20260611-143857.png](../../../../assets/2219268452/image-20260611-143857.png)

## Recomendações - ID

**Cenário: Tela de transição**

- content.emoticon.bulb `REC.VC-01700` Utilizar elementos visuais e textuais que reforcem o direcionamento, como *loaders*, animações, barras de progresso ou indicadores visuais.

![image-20260611-144209.png](../../../../assets/2219268452/image-20260611-144209.png)

---

# Etapa 5: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- É recebido no ambiente da Instituição Iniciadora de Transação de Pagamento (ITP).
- Valida a chave de autenticação que será utilizada para confirmar as transações com o vínculo de conta.
- Visualiza o resultado da solicitação de vinculação de conta.

A ITP deve:

- Apresentar com clareza o resultado da vinculação, com mensagens claras de sucesso ou falha.
- Disponibilizar um comprovante com os principais dados da vinculação.
- Quando aplicável, exibir mensagens de erro ou pendências, como autorizações em múltiplas alçadas, transações temporizadas ou indisponibilidade momentânea dos sistemas.

## Requisitos - ITP

**Cenário: Criação de chaves no dispositivo**

- content.emoticon.white-check-mark `REQ.VC-06800` Solicitar que o usuário valide a geração da chave de autenticação utilizada para confirmar pagamentos realizados por meio do vínculo de conta, utilizando o mesmo mecanismo de autenticação empregado para desbloquear o dispositivo.
  Ex.: biometria, senha ou PIN de desbloqueio do dispositivo.

![image-20260611-145108.png](../../../../assets/2219268452/image-20260611-145108.png)

**Cenário: Efetivação da vinculação de conta**

- content.emoticon.white-check-mark `REQ.VC-06900` Exibir mensagem informando sobre o resultado (sucesso ou falha) da solicitação de vinculação de conta.
- content.emoticon.white-check-mark `REQ.VC-07000` Em caso de sucesso, informar sobre a possibilidade de acesso aos detalhes do vínculo através da área de gestão.

![image-20260611-145618.png](../../../../assets/2219268452/image-20260611-145618.png)

---

## Recomendações - ITP

**Cenário: Efetivação da vinculação de conta**

- content.emoticon.bulb `REC.VC-01800` Exibir os detalhes do vínculo através de, por exemplo, um botão ou link que direcione para área de gestão.
  Exs.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

![image-20260611-150033.png](../../../../assets/2219268452/image-20260611-150033.png)
