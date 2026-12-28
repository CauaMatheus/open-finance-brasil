---
id: "2090636689"
titulo: "v.23.00.00 Pix via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090636689/v.23.00.00+Pix+via+JSR"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix"
historico: true
---

# v.23.00.00 Pix via JSR

# Visão geral

A Jornada de Iniciação de Pagamento Sem Redirecionamento (JSR) ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração do pagamento utilizando um vínculo de conta previamente criado através da jornada de [Vinculação de Conta](../../v.23.00.00-vinculacao-de-conta-jsr/_index.md) via Open Finance.
2. Após revisar os dados, o usuário confirma a transação na ITP através da chave de segurança.
3. Por fim, a ITP informa o resultado da solicitação de pagamento, concluindo a jornada.

![image-20260112-181558.png](../../../../assets/2219262153/image-20260112-181558.png)

---

# Telas de exemplo

**Nota**
Nas interfaces ilustrativas, a Instituição Iniciadora de Transação de Pagamento (ITP) é representada pelas marcas **Wiscredi** e **Cloud Finance**, sendo esta última utilizada como **solução whitelabel pelo recebedor Seu Lar**.
A Instituição Detentora de Conta (ID) é representada pela marca **Bratech**.

## Protótipo navegável

[Conteúdo incorporado: https://embed.figma.com/proto/T8f2EDMTGUN0yDEEXlaXzF/4.-Jornada-sem-redirecionamento?node-id=5318-17072&viewport=929%2C391%2C0.05&scaling=scale-down&content-scaling=fixed&starting-point-node-id=5318%3A17072&show-proto-sidebar=1&page-id=753%3A2087&embed-host=share]

## Fluxo de telas

![image-20260417-135810.png](../../../../assets/2219253266/image-20260417-135810.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de pagamento imediato com Pix sem redirecionamento via Open Finance.

## Etapas da jornada

1. Solicitação
2. Confirmação
3. Efetivação

## Cenário de referência

- Pagamento imediato com Pix sem redirecionamento.
- Alçada simples.

> Jornadas que envolvam [múltiplos aprovadores](../v.23.00.00-variacoes-da-jornada-de-pagamentos/v.23.00.00-pagamentos-com-multiplos-aprovador/v.23.00.00-pagamentos-com-multiplos-aprovadores-via-jsr.md) e [transações temporizadas](../v.23.00.00-variacoes-da-jornada-de-pagamentos/v.23.00.00-transacoes-temporizadas/v.23.00.00-transacoes-temporizadas-via-jsr.md) para JSR devem observar as regras específicas previstas nos subcapítulos correspondentes.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a Jornada de pagamento Sem Redirecionamento (JSR), como um **Pix por Biometria** ou **Pix por Aproximação**, via Open Finance.
- Escolhe o vínculo de conta previamente criado para realizar o pagamento.
- Insere e revisa os dados da transação conforme as regras da forma de iniciação selecionada.

A ITP deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente do vínculo de conta.
- Validar os dados inseridos, ocultando informações sensíveis.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

![image-20260417-135827.png](../../../../assets/2219253266/image-20260417-135827.png)

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

![image-20260615-183300.png](../../../../assets/2219253266/image-20260615-183300.png)

**Cenário: Busca e seleção do vínculo**

- content.emoticon.white-check-mark `REQ.PG-00201`Permitir que o usuário selecione, com agilidade e precisão, a instituição com a qual possui vínculo de conta.
- content.emoticon.white-check-mark `REQ.PG-00202` Exibir todas as instituições com as quais o usuário tenha efetuado a vinculação de conta no dispositivo utilizado.

![image-20260615-183417.png](../../../../assets/2219253266/image-20260615-183417.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00900` Permitir que o usuário preencha ou altere o valor quando permitido pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01100` Se a ITP cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01300` Exibir a data do pagamento.

**Nota**

Para permitir o agendamento do pagamento, consulte a página **Pix Agendado**.

- content.emoticon.white-check-mark `REQ.PG-01400` Permitir preenchimento opcional da descrição do pagamento conforme a forma de iniciação do pagamento.

Ex.: Pix via chave Pix ou inserção manual de dados transacionais.

- content.emoticon.white-check-mark `REQ.PG-01500`Exibir a descrição automaticamente conforme a forma de iniciação do pagamento.

Ex.: Pix via QR Code.

- content.emoticon.white-check-mark `REQ.PG-01600` Permitir que o usuário insira os dados do recebedor como instituição, agência, conta e CPF/CNPJ em pagamentos via inserção manual de dados transacionais.

- content.emoticon.white-check-mark `REQ.PG-01700`Exibir os dados do recebedor automaticamente em pagamentos via chave Pix, Pix Copia e Cola e Pix via QR Code.

- content.emoticon.white-check-mark `REQ.PG-01800`Exibir nome e CPF (mascarado)/CNPJ do recebedor.

**Nota**
Nesta etapa, a exibição do nome da instituição de destino do recebedor é opcional e fica a critério do participante.

- content.emoticon.white-check-mark `REQ.PG-01900`Exibir o nome da ID selecionada pelo usuário, se essa etapa tiver sido apresentada antes da revisão da transação.

- content.emoticon.white-check-mark `REQ.PG-02000` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

- content.emoticon.white-check-mark `REQ.PG-02100` Informar ao usuário que a transação será concluída apenas se houver saldo e limite transacional disponíveis na conta de débito.

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

![image-20260616-185719.png](../../../../assets/2219253266/image-20260616-185719.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260615-184224.png](../../../../assets/2219253266/image-20260615-184224.png)

- content.emoticon.bulb `REC.PG-00200` Exibir onboarding para informar o usuário sobre a oferta do serviço pela ITP.

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260615-184603.png](../../../../assets/2219253266/image-20260615-184603.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01100` Exibir a data do pagamento preenchida com a data da solicitação.

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260615-184743.png](../../../../assets/2219253266/image-20260615-184743.png)

---

# Etapa 2: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Confirma a transação utilizando as credenciais geradas na etapa de **Efetivação** da Vinculação de Conta**.**

A ITP deve:

- Garantir um ambiente seguro para confirmação através das credenciais.
- Viabilizar a confirmação com o mínimo de fricção.

## Requisitos - ITP

**Cenário: Confirmação via validação das chaves (FIDO)**

- content.emoticon.white-check-mark `REQ.PG-05899` Solicitar que o usuário confirme a solicitação através da inserção das credenciais criadas na **Efetivação** da Vinculação de Conta.

![image-20260616-185813.png](../../../../assets/2219253266/image-20260616-185813.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

![image-20260615-184945.png](../../../../assets/2219253266/image-20260615-184945.png)

---

# Etapa 3: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- Visualiza o resultado da transação.

A ITP deve:

- Apresentar com clareza o resultado da transação, com mensagens claras de sucesso ou falha.
- Disponibilizar um comprovante com os principais dados da transação.
- Se houver erros ou pendências, como solicitações com múltiplos aprovadores ou indisponibilidade momentânea dos sistemas, exibir mensagens claras e orientativas.

## Requisitos - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.white-check-mark `REQ.PG-06900` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para efetivação da transação.

- content.emoticon.white-check-mark `REQ.PG-07000` Exibir data e hora/minuto/segundo da liquidação (horário de Brasília).

- content.emoticon.white-check-mark `REQ.PG-07100` Exibir o Id (código de identificação) do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07200` Exibir o valor do pagamento.

- content.emoticon.white-check-mark `REQ.PG-07300` Exibir os dados do pagador: nome completo, CPF (mascarado)/CNPJ, nome da ID e números da agência e conta.

- content.emoticon.white-check-mark `REQ.PG-07400` Exibir os dados do recebedor: nome, CPF (mascarado ou não)/CNPJ e instituição de destino do recebedor.

- content.emoticon.white-check-mark `REQ.PG-07500` Exibir a descrição do pagamento, quando preenchida.

- content.emoticon.white-check-mark `REQ.PG-07600` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-07700` Se a instituição cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-07800` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260615-194121.png](../../../../assets/2219253266/image-20260615-194121.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-08100` Se a ITP disponibilizar interrupção da jornada através de cancelamento ativo como um botão "Cancelar", exibir mensagem confirmando o cancelamento da solicitação.

![image-20260615-194842.png](../../../../assets/2219253266/image-20260615-194842.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

![image-20260615-195530.png](../../../../assets/2219253266/image-20260615-195530.png)
