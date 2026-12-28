---
id: "2147654724"
titulo: "v.24.00.00 Pix com vencimento através de QR Code dinâmico via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147654724/v.24.00.00+Pix+com+vencimento+atrav+s+de+QR+Code+din+mico+via+JSR"
atualizado: "2026-09-24"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.24.00.00 Pagamentos > v.24.00.00 Pix com vencimento através de QR Code dinâmico"
historico: true
---

# v.24.00.00 Pix com vencimento através de QR Code dinâmico via JSR

# Visão geral

A Jornada de Iniciação de **Pagamento Sem Redirecionamento (JSR)** ou Pix por Biometria ou Pix por Aproximação ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração do pagamento utilizando um vínculo de conta previamente criado através da jornada de [Vinculação de Conta](../../v.24.00.00-vinculacao-de-conta-jsr/_index.md) via Open Finance.
2. Após revisar os dados, o usuário confirma a transação na ITP através da chave de segurança.
3. Por fim, a ITP informa o resultado da solicitação de pagamento, concluindo a jornada.

![image-20260112-181558.png](../../../../assets/2219262153/image-20260112-181558.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de Pagamento Sem Redirecionamento com vencimento através de QR Code dinâmico com Pix via Open Finance.

## Etapas da jornada

1. Solicitação
2. Confirmação
3. Efetivação

## Cenário de referência

- Pagamento imediato ou agendado de cobrança com vencimento através de QR Code dinâmico com Pix.
- Alçada simples.

> Jornadas que envolvam [múltiplos aprovadores](../v.24.00.00-variacoes-da-jornada-de-pagamentos/v.24.00.00-pagamentos-com-multiplos-aprovador/v.24.00.00-pagamentos-com-multiplos-aprovadores-via-jsr.md) e [transações temporizadas](../v.24.00.00-variacoes-da-jornada-de-pagamentos/v.24.00.00-transacoes-temporizadas/v.24.00.00-transacoes-temporizadas-via-jsr.md) para JSR devem observar as regras específicas previstas nos subcapítulos correspondentes.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1 : Solicitação

![image-20260427-144149.png](../../../../assets/2219254982/image-20260427-144149.png)

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a jornada de pagamento Sem Redirecionamento (JSR), como um **Pix por Biometria** ou **Pix por Aproximação**, com vencimento através da leitura de QR Code dinâmico, via Open Finance.
- Escolhe o vínculo de conta previamente criado para realizar a solicitação.
- Insere e revisa os dados da solicitação conforme as regras da forma de iniciação selecionada.

A Instituição Iniciadora de Transação de Pagamento (ITP) deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente do vínculo de conta.
- Validar os dados inseridos, ocultando informações sensíveis.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

![image-20260617-175832.png](../../../../assets/2219254982/image-20260617-175832.png)

**Cenário: Busca e seleção do vínculo**

- content.emoticon.white-check-mark `REQ.PG-00201`Permitir que o usuário selecione, com agilidade e precisão, a instituição com a qual possui vínculo de conta.
- content.emoticon.white-check-mark `REQ.PG-00202` Exibir todas as instituições com as quais o usuário tenha efetuado a vinculação de conta no dispositivo utilizado.

![image-20260617-180031.png](../../../../assets/2219254982/image-20260617-180031.png)

**Cenário: Solicitação de transação de pagamento**

Nesse momento, o usuário insere e/ou revisa as informações da transação conforme a forma de iniciação de pagamento selecionada e as regras do arranjo de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00800` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para solicitação de pagamento.

- content.emoticon.white-check-mark `REQ.PG-00900` Permitir que o usuário preencha ou altere o valor quando permitido pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01000` Exibir o valor automaticamente sem possibilidade de alteração quando determinado pelo recebedor.

- content.emoticon.white-check-mark `REQ.PG-01100` Se a ITP cobrar tarifa pelo serviço, exibir o valor da tarifa cobrada.

- content.emoticon.white-check-mark `REQ.PG-01200` Exibir a forma de pagamento.

- content.emoticon.white-check-mark `REQ.PG-01300` Exibir a data do pagamento.

**Nota**

Para permitir o agendamento do pagamento, consulte a página[**Pix Agendado**](../v.24.00.00-pix-agendado/_index.md).

- content.emoticon.white-check-mark `REQ.PG-01500`Exibir a descrição automaticamente conforme a forma de iniciação do pagamento.

- content.emoticon.white-check-mark `REQ.PG-01700`Exibir os dados do recebedor automaticamente em pagamentos via chave Pix, Pix Copia e Cola e Pix via QR Code.

- content.emoticon.white-check-mark `REQ.PG-01800`Exibir nome e CPF (mascarado)/CNPJ do recebedor.

**Nota**
Nesta etapa, a exibição do nome da instituição de destino do recebedor é opcional e fica a critério do participante.

- content.emoticon.white-check-mark `REQ.PG-01900`Exibir o nome da ID selecionada pelo usuário, se essa etapa tiver sido apresentada antes da revisão da transação.

- content.emoticon.forbidden `REQ.PG-01901` Impedir que o usuário altere os dados do QR Code, à exceção de:

  - Valor (caso permitido pelo recebedor);
  - Data pretendida do pagamento (conforme permitido pelo recebedor e disponibilizado pela ITP);
  - Campo de solicitação de informações ao pagador (se houver).

- content.emoticon.white-check-mark `REQ.PG-02000` Exibir o nome da instituição responsável pela iniciação da transação de pagamento.

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

- content.emoticon.white-check-mark `REQ.PG-02100` Informar ao usuário que a transação será concluída apenas se houver saldo e limite transacional disponíveis na conta de débito.

**Atenção!**

De acordo com a regulação vigente, a exibição de “Termos e Condições” ou recurso similar é **facultativa** para as Instituições Iniciadoras de Transação de Pagamento (ITP) nesta etapa da jornada de iniciação de pagamento. No entanto, uma vez exibidos, devem obedecer aos requisitos a seguir.

- content.emoticon.white-check-mark `REQ.PG-02200` Se apresentar Termos e Condições, exibir o conteúdo de forma clara e objetiva.
- content.emoticon.forbidden `REQ.PG-02300` Se apresentar Termos e Condições, não utilizar *opt-in*.
- content.emoticon.white-check-mark `REQ.PG-02400` Se apresentar Termos e Condições, informar que, ao continuar, o usuário está concordando com esses termos.

![image-20260617-185508.png](../../../../assets/2219254982/image-20260617-185508.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

![image-20260617-185601.png](../../../../assets/2219254982/image-20260617-185601.png)

**Cenário: Onboarding**

- content.emoticon.bulb `REC.PG-00200` Exibir onboarding para informar o usuário sobre a oferta do serviço pela ITP.

- content.emoticon.bulb `REC.PG-00300` No onboarding, informar sobre o fluxo completo da jornada, incluindo o direcionamento para a ID e o retorno à ITP.
- content.emoticon.bulb `REC.PG-00400` No onboarding, explicar os benefícios da jornada com Open Finance, destacando pontos como segurança, rapidez e praticidade.
- content.emoticon.bulb `REC.PG-00500` Quando o serviço for gratuito, informar sobre a gratuidade da operação.

- content.emoticon.bulb `REC.PG-00600` Exibir informações do serviço através de opções como “Saiba mais”.

![image-20260617-185701.png](../../../../assets/2219254982/image-20260617-185701.png)

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

- content.emoticon.bulb `REC.PG-01100` Exibir a data do pagamento preenchida com a data da solicitação.

- content.emoticon.bulb `REC.PG-01200` Alertar sobre a possibilidade de falha na jornada em dispositivos com o recurso de ocultação de aplicativos ativado, orientando o usuário a desativar esse recurso se necessário.

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260617-190028.png](../../../../assets/2219254982/image-20260617-190028.png)

---

# Etapa 2: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Confirma a solicitaçãoutilizando as credenciais geradas na etapa de **Efetivação** da Vinculação de Conta**.**

A ITP deve:

- Garantir um ambiente seguro para confirmação através das credenciais.
- Viabilizar a confirmação com o mínimo de fricção.

## Requisitos - ITP

**Cenário: Confirmação via validação das chaves (FIDO)**

- content.emoticon.white-check-mark `REQ.PG-05899` Solicitar que o usuário confirme a solicitação através da inserção das credenciais criadas na **Efetivação** da Vinculação de Conta.

![image-20260617-190212.png](../../../../assets/2219254982/image-20260617-190212.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

![image-20260617-190354.png](../../../../assets/2219254982/image-20260617-190354.png)

---

# Etapa 3: Efetivação

**▸ Resumo**

Nesta etapa final da jornada, o usuário:

- Visualiza o resultado da solicitação.

A ITP deve:

- Apresentar com clareza o resultado da solicitação.
- Disponibilizar um comprovante com os principais dados da solicitação.
- Quando aplicável, exibir mensagens de erro ou pendências, como autorizações em múltiplas alçadas, transações temporizadas ou indisponibilidade momentânea dos sistemas.

## Requisitos - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.white-check-mark `REQ.PG-06900` Além das informações descritas nesta etapa, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para efetivação da transação.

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

**Nota**
Se o usuário já estiver no ambiente da própria ITP, a exibição do nome da ITP não é obrigatória, pois a identificação já é evidente no contexto.

![image-20260617-190714.png](../../../../assets/2219254982/image-20260617-190714.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-08100` Se a ITP disponibilizar interrupção da jornada através de cancelamento ativo como um botão "Cancelar", exibir mensagem confirmando o cancelamento da solicitação.

![image-20260625-123941.png](../../../../assets/2219254982/image-20260625-123941.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

![image-20260617-191002.png](../../../../assets/2219254982/image-20260617-191002.png)

---
