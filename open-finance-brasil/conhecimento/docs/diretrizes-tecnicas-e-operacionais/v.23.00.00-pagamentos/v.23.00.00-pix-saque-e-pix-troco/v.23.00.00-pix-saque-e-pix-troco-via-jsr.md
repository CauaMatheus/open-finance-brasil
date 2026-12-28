---
id: "2090645442"
titulo: "v.23.00.00 Pix Saque e Pix Troco via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2090645442/v.23.00.00+Pix+Saque+e+Pix+Troco+via+JSR"
atualizado: "2026-08-27"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.23.00.00 Pagamentos > v.23.00.00 Pix Saque e Pix Troco"
historico: true
---

# v.23.00.00 Pix Saque e Pix Troco via JSR

# Visão geral

A Jornada de Iniciação de **Pagamento Sem Redirecionamento (JSR)** ou Pix por Biometria ou Pix por Aproximação ocorre quando:

1. A Instituição Iniciadora de Transação de Pagamento (ITP) coleta as informações necessárias para configuração do pagamento utilizando um vínculo de conta previamente criado através da jornada de [Vinculação de Conta](../../v.23.00.00-vinculacao-de-conta-jsr/_index.md) via Open Finance.
2. Após revisar os dados, o usuário confirma a transação na ITP através da chave de segurança.
3. Por fim, a ITP informa o resultado da solicitação de pagamento, concluindo a jornada.

![image-20260112-181558.png](../../../../assets/2219262153/image-20260112-181558.png)

---

# Requisitos e recomendações

Esta seção reúne os requisitos e recomendações aplicáveis à jornada de Pagamento imediato Sem Redirecionamento com Pix com finalidade de saque e troco via Open Finance.

## Etapas da jornada

1. Solicitação
2. Confirmação
3. Efetivação

## Cenário de referência

- Pagamento imediato sem redirecionamento com Pix Saque ou Pix Troco.
- Alçada simples.

> [Transações temporizadas](../v.23.00.00-variacoes-da-jornada-de-pagamentos/v.23.00.00-transacoes-temporizadas/v.23.00.00-transacoes-temporizadas-via-jsr.md) para JSR devem observar as regras específicas previstas na página correspondente.

**Atenção!**

A jornada de **Pix Saque e Pix Troco** não suporta pagamentos com múltiplos aprovadores.

Consulte a página [**Casos de erro de Pix Saque e Pix Troco**](v.23.00.00-casos-de-erro-de-pix-saque-e-pix-troco.md) para mais informações sobre os possíveis erros e como comunicá-los ao usuário durante a jornada.

**Nota**
Além dos requisitos e recomendações previstos nesta jornada de pagamento, aplicam-se aqueles descritos em:

- Regulamentação e documentos do arranjo de pagamento vigentes.

---

# Etapa 1: Solicitação

**▸ Resumo**

Nesta etapa, o usuário:

- Inicia a Jornada de Pagamento Sem Redirecionamento (JSR), como um **Pix por Biometria** ou **Pix por Aproximação**, via Open Finance.
- Escolhe o vínculo de conta previamente criado para realizar o pagamento.
- Insere e revisa os dados da solicitação conforme as regras da forma de iniciação selecionada.

A Instituição Iniciadora de Transação de Pagamento (ITP) deve:

- Garantir uma experiência clara, segura e informativa.
- Indicar, em algum ponto da jornada, que o serviço é baseado em Open Finance.
- Permitir a seleção eficiente do vínculo de conta.
- Validar os dados inseridos, ocultando informações sensíveis.
- Se houver erro, exibir mensagens claras e orientativas ao usuário.

![image-20260623-142727.png](../../../../assets/2219262153/image-20260623-142727.png)

## Requisitos - ITP

**Cenário: Geral**

- content.emoticon.forbidden `REQ.PG-00100` Não comparar arranjos de pagamento de forma a desqualificar um deles.
- content.emoticon.white-check-mark `REQ.PG-00200` Mencionar o Open Finance em algum ponto visível da interface.
  Ex.: Tooltip, selo, frase como "com a segurança do Open Finance”.

![image-20260622-204554.png](../../../../assets/2219262153/image-20260622-204554.png)

**Cenário: Busca e seleção do vínculo**

- content.emoticon.white-check-mark `REQ.PG-00201`Permitir que o usuário selecione, com agilidade e precisão, a instituição com a qual possui vínculo de conta.
- content.emoticon.white-check-mark `REQ.PG-00202` Exibir todas as instituições com as quais o usuário tenha efetuado a vinculação de conta no dispositivo utilizado.

![image-20260622-201431.png](../../../../assets/2219262153/image-20260622-201431.png)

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

![image-20260622-182733.png](../../../../assets/2219262153/image-20260622-182733.png)

- content.emoticon.white-check-mark `REQ.PG-01500`Exibir a descrição automaticamente conforme a forma de iniciação do pagamento.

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

![image-20260622-201753.png](../../../../assets/2219262153/image-20260622-201753.png)

## Recomendações - ITP

**Cenário: Geral**

- content.emoticon.bulb `REC.PG-00100` Ao exibir ao usuário a opção de realizar pagamentos utilizando uma conta de outra instituição, utilizar linguagem pessoal e natural.

  - “Pagar com minha conta”.
  - “Transferir com meu banco”.
  - “Usar minha Instituição”.
  - “Pagar com outro banco”.

**Nota**
Esses exemplos foram baseados no [teste de usabilidade feito pelo GT UX](https://ob-public-files.s3.amazonaws.com/20221024_Teste+de+etiquetas.pdf) realizado em outubro de 2022 e não contemplam todas as formas de abordar o usuário.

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

![image-20260306-175413.png](../../../../assets/2219262153/image-20260306-175413.png)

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

**Cenário: Solicitação de transação de pagamento**

- content.emoticon.bulb `REC.PG-00800` Permitir que o usuário altere facilmente os dados editáveis antes da continuação da jornada.
- content.emoticon.bulb `REC.PG-00900` Posicionar os campos editáveis na parte superior da tela.

- content.emoticon.bulb `REC.PG-01000` Quando necessário, solicitar dados complementares da ID selecionada, como agência e número da conta, para facilitar a autenticação do usuário na ID.

- content.emoticon.bulb `REC.PG-01100` Exibir a data do pagamento preenchida com a data da solicitação.

- content.emoticon.bulb `REC.PG-01300` Se apresentar Termos e Condições, exibir seu contéudo através de link, garantindo que o conteúdo seja compreensível e não redundante com o que já está presente na jornada.

![image-20260622-202328.png](../../../../assets/2219262153/image-20260622-202328.png)

---

# Etapa 2: Confirmação

**▸ Resumo**

Nesta etapa, o usuário:

- Confirma a solicitação utilizando as credenciais geradas (biometria) na etapa de **Efetivação** da Vinculação de Conta.

A ITP deve:

- Garantir um ambiente seguro para confirmação através da biometria.
- Viabilizar a confirmação com o mínimo de fricção.

## Requisitos - ITP

**Cenário: Confirmação via validação das chaves (FIDO)**

- content.emoticon.white-check-mark `REQ.PG-05899` Solicitar que o usuário confirme a solicitação através da inserção das credenciais criadas na **Efetivação** da Vinculação de Conta.

![image-20260622-202708.png](../../../../assets/2219262153/image-20260622-202708.png)

**Cenário: Interrupção da jornada**

- content.emoticon.white-check-mark `REQ.PG-05900` Permitir que o usuário interrompa a jornada antes da confirmação.
- content.emoticon.white-check-mark `REQ.PG-06000` Garantir que a opção de interrupção da jornada não seja visualmente mais proeminente do que a opção de prosseguir.

![image-20260622-202834.png](../../../../assets/2219262153/image-20260622-202834.png)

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

- content.emoticon.white-check-mark `REQ.PG-08100` Se a ITP disponibilizar interrupção da jornada através de cancelamento ativo como um botão "Cancelar", exibir mensagem confirmando o cancelamento da solicitação.

![image-20260622-202946.png](../../../../assets/2219262153/image-20260622-202946.png)

## Recomendações - ITP

**Cenário: Efetivação de transação de pagamento**

- content.emoticon.bulb `REC.PG-02100` Exibir o resultado da transação em tela ou através de, por exemplo, um botão. Ex.: “Ver comprovante”, “Detalhes”, “Saiba mais” etc.

- content.emoticon.bulb`REC.PG-02103` Destacar visualmente a informação de que o pagamento pode ter sido tarifado pela ID.
- content.emoticon.bulb`REC.PG-02104` Destacar visualmente a informação de que a consulta de eventual tarifa cobrada pela ID pode ser feita no comprovante do pagamento disponibilizado pela ID.

![image-20260622-201144.png](../../../../assets/2219262153/image-20260622-201144.png)

---
