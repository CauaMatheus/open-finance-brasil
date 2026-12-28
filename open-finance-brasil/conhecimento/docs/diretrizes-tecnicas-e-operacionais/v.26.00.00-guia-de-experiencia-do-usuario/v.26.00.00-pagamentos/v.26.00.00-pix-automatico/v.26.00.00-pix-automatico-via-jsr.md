---
id: "2219259448"
titulo: "v.26.00.00 Pix Automático via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219259448/v.26.00.00+Pix+Autom+tico+via+JSR"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Pix Automático"
historico: false
---

# v.26.00.00 Pix Automático via JSR

# Visão geral

A Jornada de Iniciação de **Pagamento Sem Redirecionamento (JSR)** ou Pix por Biometria ou Pix por Aproximação ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração do pagamento utilizando um vínculo de conta previamente criado através da jornada de [Vinculação de Conta](../../v.26.00.00-vinculacao-de-conta-jsr/_index.md) via Open Finance.
2. Após revisar os dados, o usuário confirma a transação na ITP através da chave de segurança.
3. Por fim, a ITP informa o resultado da solicitação de pagamento, concluindo a jornada.

![image-20260112-181558.png](../../../../../assets/2219262153/image-20260112-181558.png)

---

# Telas de exemplo

**Nota**

Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pela marca **Cloud Finance** e a Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

## Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/T8f2EDMTGUN0yDEEXlaXzF/4.-Jornada-sem-redirecionamento?node-id=6964-25719&p=f&viewport=1992%2C-2563%2C0.26&scaling=scale-down&content-scaling=fixed&starting-point-node-id=6964%3A25719&show-proto-sidebar=1&page-id=6964%3A7240&embed-host=share]

## Fluxo de telas

![image-20260521-175605.png](../../../../../assets/2219259448/image-20260521-175605.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de pagamentos recorrentes com Pix Automático sem redirecionamento via Open Finance.

## Etapas da jornada

1. Solicitação
2. Confirmação
3. Efetivação

## Cenário de referência

- Autorização de pagamentos recorrentes com Pix Automático sem redirecionamento.
- Alçada simples.

> Jornadas que envolvam [múltiplos aprovadores](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-pagamentos-com-multiplos-aprovador/v.26.00.00-pagamentos-com-multiplos-aprovadores-via-jsr.md) e [transações temporizadas](../v.26.00.00-variacoes-da-jornada-de-pagamentos/v.26.00.00-transacoes-temporizadas/v.26.00.00-transacoes-temporizadas-via-jsr.md) para JSR devem observar as regras específicas previstas nos subcapítulos correspondentes.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a Jornada de pagamento Sem Redirecionamento (JSR), como um **Pix por Biometria** ou **Pix por Aproximação**, via Open Finance.
- Escolhe o vínculo de conta previamente criado para realizar o pagamento.
- Insere e revisa os dados da solicitação conforme as regras da forma de iniciação selecionada.

A ITP deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente do vínculo de conta.
- Validar os dados inseridos, ocultando informações sensíveis.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

![image-20260527-190430.png](../../../../../assets/2219259448/image-20260527-190430.png)

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

**Cenário: Busca e seleção do vínculo**

- content.emoticon.white-check-mark `REQ.PG-00201`Permitir que o usuário selecione, com agilidade e precisão, a instituição com a qual possui vínculo de conta.
- content.emoticon.white-check-mark `REQ.PG-00202` Exibir todas as instituições com as quais o usuário tenha efetuado a vinculação de conta no dispositivo utilizado.

![image-20260624-192020.png](../../../../../assets/2219259448/image-20260624-192020.png)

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

![image-20260624-192056.png](../../../../../assets/2219259448/image-20260624-192056.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

Ex.: Transações de valor fixo como serviços de streaming.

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

![image-20260625-130012.png](../../../../../assets/2219259448/image-20260625-130012.png)

- content.emoticon.white-check-mark `REQ.PG-02101` Exibir as regras de retentativas de efetivação de pagamento após a data de vencimento conforme definido pelo recebedor e de acordo com as regras do arranjo de pagamento.
- content.emoticon.white-check-mark `REQ.PG-02102` Informar sobre a possibilidade de incidência de juros e multas em caso de falha na efetivação do pagamento na data de vencimento, a critério do recebedor, no próximo pagamento da recorrência.

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

![image-20260625-130432.png](../../../../../assets/2219259448/image-20260625-130432.png)

**Cenário: Pagamento inicial avulso**

- content.emoticon.white-check-mark `REQ.PG-00999` Para pagamento inicial avulso, exibir todas as informações mínimas aplicáveis à solicitação de um pagamento imediato com Pix, conforme as regras do arranjo.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o pagamento inicial avulso deve ser identificado como **Pix**.

- content.emoticon.white-check-mark `REQ.PG-01300` Exibir a data do pagamento.

**Nota**

Para permitir o agendamento do pagamento, consulte a página[**Pix Agendado**](../v.26.00.00-pix-agendado/_index.md).

- content.emoticon.white-check-mark `REQ.PG-01400` Permitir preenchimento opcional da descrição do pagamento conforme a forma de iniciação do pagamento.

- content.emoticon.forbidden `REQ.PG-01401` Não exibir o número da agência, número da conta e a instituição bancária do recebedor.
- content.emoticon.white-check-mark `REQ.PG-01402` Se o pagamento inicial avulso for imediato, informar sobre a necessidade de saldo e limite Pix para efetivação do pagamento.

![image-20260624-194235.png](../../../../../assets/2219259448/image-20260624-194235.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260624-194313.png](../../../../../assets/2219259448/image-20260624-194313.png)

**Cenário: Onboarding**

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260623-204411.png](../../../../../assets/2219259448/image-20260623-204411.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

![image-20260623-205008.png](../../../../../assets/2219259448/image-20260623-205008.png)

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260625-130605.png](../../../../../assets/2219259448/image-20260625-130605.png)

---

# Etapa 2: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Confirma a solicitação utilizando as credenciais geradas na etapa de **Efetivação** da Vinculação de Conta.

A ITP deve:

- Garantir um ambiente seguro para confirmação através da biometria.
- Viabilizar a confirmação com o mínimo de fricção.

## Requisitos - ITP

**Cenário: Confirmação via validação das chaves (FIDO)**

- content.emoticon.white-check-mark `REQ.PG-05899` Solicitar que o usuário confirme a solicitação através da inserção das credenciais criadas na **Efetivação** da Vinculação de Conta.

![image-20260624-194743.png](../../../../../assets/2219259448/image-20260624-194743.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

![image-20260624-194916.png](../../../../../assets/2219259448/image-20260624-194916.png)

---

# Etapa 3: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- Visualiza o resultado da solicitação.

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

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

**Atenção!**

Conforme definido pelo arranjo de pagamento, o pagamento inicial avulso deve ser identificado como **Pix**.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

![image-20260929-180744.png](../../../../../assets/2219259448/image-20260929-180744.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-08100` Se a ITP disponibilizar interrupção da jornada através de cancelamento ativo como um botão "Cancelar", exibir mensagem confirmando o cancelamento da solicitação.

![image-20260624-174843.png](../../../../../assets/2219259448/image-20260624-174843.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

- content.emoticon.bulb `REC.PG-02102` Informar o horário limite para cancelamento conforme definido pelo arranjo de pagamento.

Ex.: Você pode cancelar o pagamento até às 23:59 do dia anterior à data agendada.

![image-20260826-134813.png](../../../../../assets/2219259448/image-20260826-134813.png)
