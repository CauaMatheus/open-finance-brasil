---
id: "219480491"
titulo: "Orientações - [DC] Consentimento"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/219480491/Orienta+es+-+DC+Consentimento"
atualizado: "2026-11-26"
versao_pagina: 31
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento"
historico: false
---

# Orientações - [DC] Consentimento

## Consentimento

No compartilhamento de dados cadastrais e transacionais, o "consentimento" denota a autorização concedida por um cliente de uma instituição participante do Open Finance para que outra instituição possa acessar informações sobre os produtos (recursos) detidos pelo cliente. Essa autorização é dada de forma explícita e detalhada.
O cliente, que é o principal interessado no compartilhamento de suas informações, detém o poder de determinar quais produtos a instituição terá acesso. Além disso, dependendo do tipo de produto, ele pode especificar a origem precisa dos dados. Por exemplo, no caso de produtos do tipo "conta", o cliente tem a capacidade de escolher quais contas específicas terão seus dados compartilhados. Para outras categorias de produtos, como operações de crédito, o cliente pode indicar as modalidades de compartilhamento. Isso inclui autorizar a consulta de dados relativos a produtos que estejam atualmente contratados, bem como produtos que possam ser adquiridos no futuro, durante o período de validade do consentimento.

- **Criação de consentimento para menores de idade**​

  - É de responsabilidade das instituições participantes (Transmissora e Receptora) conceder o grau de autonomia para os clientes menores de idade, conforme parametrização dos responsáveis nos canais de atendimento da instituição.

## Controle de acesso a uma API – Escopos e Permissões

Open Finance Brasil adotou o FAPI como o padrão de segurança. Este padrão, fundamentado no modelo OAuth2, emprega o conceito de "escopos" para definir o nível de autorização associado a um token de acesso. De maneira simplificada, depois de concluídos os procedimentos de autenticação e autorização para um consentimento, é gerado um token de acesso. Este token é vinculado a uma lista de escopos que representam a permissão para acessar determinada API e seus endpoints.

No entanto, a utilização dos escopos por si só não proporciona granularidade adequada para um controle preciso das operações, grupo de dados, recursos e modalidade de recursos que foram autorizados a serem compartilhados. Desta forma, estas informações são vinculadas ao consentimento.

Com isso, para o acessar os dados de um recurso é necessário possuir um token associado ao escopo exigido para consumo de uma API/endpoint e um consentimento que de a permissão de acesso a operação e ao recurso desejado.

### Regras para a criação do consentimento

1. A receptora de dados deve enviar as permissões desejadas em grupo mínimo de permissões definidos para cada tipo de produto;
2. A receptora de dados pode solicitar mais de um grupo de permissões ao mesmo tempo, respeitando a intenção do cliente durante a criação do consentimento;
3. Para produtos com seleção por agrupamento de recursos ou agrupamento de produtos, a transmissora deve manter as permissões do agrupamento solicitado,
   mesmo quando não os comercialize;
4. Para produtos que exigem a seleção individual de recurso na aprovação do consentimento, caso a transmissora ofereça o produto (contas e/ou cartões), a transmissora deve retornar as permissions no pedido de criação do consentimento independente se o cliente possui ou não este produto;
5. Se após a remoção de um agrupamento de produtos não restarem permissões funcionais, a transmissora deve rejeitar o pedido de criação do consentimento dando um retorno HTTP Status Code 422, com a mensagem "SEM_PERMISSOES_FUNCIONAIS_RESTANTES";
6. Nas situações abaixo, a transmissora deve rejeitar o pedido de criação de consentimento, dando retorno HTTP Status Code 422 com as mensagens especificadas abaixo:

a. Caso, no pedido da criação do consentimento, a transmissora valide a ausência de parâmetros PJ e presença de permissions CUSTOMERS BUSINESS deve retornar HTTP Status Code 422 com a mensagem “INFORMACOES_PJ_NAO_INFORMADAS”;
b. Caso, no pedido da criação do consentimento, a transmissora valide a presença de parâmetros PJ e presença de permissions CUSTOMERS PERSONAL deve retornar HTTP Status Code 422 com a mensagem “PERMISSOES_PJ_INCORRETAS”;
c. Caso recebam uma solicitação de consentimento com permissões de dados cadastrais PF e PJ em conjunto, retornar HTTP Status Code 422 com a mensagem “PERMISSAO_PF_PJ_EM_CONJUNTO”;
d. Caso a Instituição Receptora envie permissões divergentes ao agrupamento especificado na tabela abaixo, retornar HTTP Status Code 422 com a mensagem “COMBINACAO_PERMISSOES_INCORRETA”.
e. Caso a Instituição Receptora envie data de expiração maior que um ano ou uma data referente ao passado, deve-se retornar HTTP Status Code 422.

7. Caso seja identificado um cliente PJ na jornada de criação de consentimento, deve-se exibir apenas marcas que suportem públicos PJ ou ambos (PF e PJ) para escolha. As marcas que contemplam público PJ podem ser selecionadas no diretório nos casos em que a flag de seleção de público está preenchida com a opção “Suporta Contas PJ”​

8. Caso seja identificado um cliente PF na jornada de criação de consentimento, deve-se exibir apenas marcas que suportem públicos PF ou ambos (PF e PJ) para escolha. As marcas que contemplam público PF podem ser selecionadas no diretório nos casos em que a flag de seleção de público está preenchida com a opção “Suporta Contas PF”

A tabela abaixo indica, para cada produto, os agrupamentos de permissões válidos e como é realizado a seleção de recursos, por identificador ou por modalidade. Produtos cuja seleção de recurso seja por identificador devem ter o agrupamento de permissões removidos quando a instituição transmissora não oferecer o produto. Já produtos cuja seleção de recurso seja por agrupamento de recurso ou agrupamento de produtos deve ter as permissões mantidas mesmo quando a instituição transmissora não comercializar o produto solicitado.

| **CATEGORIA DE DADOS** | **AGRUPAMENTO** | **PERMISSIONS** | **SELEÇÃO DE RECURSO** |
|---|---|---|---|
| **Cadastro** | Dados Cadastrais PF | CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ | Por recurso |
| **Cadastro** | Dados Cadastrais PF | RESOURCES_READ | Por recurso |
| **Cadastro** | Informações complementares PF | CUSTOMERS_PERSONAL_ADITTIONALINFO_READ | Por recurso |
| **Cadastro** | Informações complementares PF | RESOURCES_READ | Por recurso |
| **Cadastro** | Dados Cadastrais PJ | CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ | Por recurso |
| **Cadastro** | Dados Cadastrais PJ | RESOURCES_READ | Por recurso |
| **Cadastro** | Informações complementares PJ | CUSTOMERS_BUSINESS_ADITTIONALINFO_READ | Por recurso |
| **Cadastro** | Informações complementares PJ | RESOURCES_READ | Por recurso |
| **Contas** | Saldos | ACCOUNTS_READ | Por recurso |
| **Contas** | Saldos | ACCOUNTS_BALANCES_READ | Por recurso |
| **Contas** | Saldos | RESOURCES_READ | Por recurso |
| **Contas** | Limites | ACCOUNTS_READ | Por recurso |
| **Contas** | Limites | ACCOUNTS_OVERDRAFT_LIMITS_READ | Por recurso |
| **Contas** | Limites | RESOURCES_READ | Por recurso |
| **Contas** | Extratos | ACCOUNTS_READ | Por recurso |
| **Contas** | Extratos | ACCOUNTS_TRANSACTIONS_READ | Por recurso |
| **Contas** | Extratos | RESOURCES_READ | Por recurso |
| **Cartão de Crédito** | Limites | CREDIT_CARDS_ACCOUNTS_READ | Por recurso |
| **Cartão de Crédito** | Limites | CREDIT_CARDS_ACCOUNTS_LIMITS_READ | Por recurso |
| **Cartão de Crédito** | Limites | RESOURCES_READ | Por recurso |
| **Cartão de Crédito** | Transações | CREDIT_CARDS_ACCOUNTS_READ | Por recurso |
| **Cartão de Crédito** | Transações | CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ | Por recurso |
| **Cartão de Crédito** | Transações | RESOURCES_READ | Por recurso |
| **Cartão de Crédito** | Faturas | CREDIT_CARDS_ACCOUNTS_READ | Por recurso |
| **Cartão de Crédito** | Faturas | CREDIT_CARDS_ACCOUNTS_BILLS_READ | Por recurso |
| **Cartão de Crédito** | Faturas | CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ | Por recurso |
| **Cartão de Crédito** | Faturas | RESOURCES_READ | Por recurso |
| **Operações de Crédito** | Dados do Contrato | LOANS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | LOANS_WARRANTIES_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | LOANS_SCHEDULED_INSTALMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | LOANS_PAYMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | FINANCINGS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | FINANCINGS_WARRANTIES_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | FINANCINGS_SCHEDULED_INSTALMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | FINANCINGS_PAYMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | UNARRANGED_ACCOUNTS_OVERDRAFT_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_RE | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | INVOICE_FINANCINGS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | INVOICE_FINANCINGS_WARRANTIES_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | INVOICE_FINANCINGS_PAYMENTS_READ | Por agrupamento de produtos |
| **Operações de Crédito** | Dados do Contrato | RESOURCES_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | BANK_FIXED_INCOMES_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | CREDIT_FIXED_INCOMES_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | FUNDS_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | VARIABLE_INCOMES_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | TREASURE_TITLES_READ | Por agrupamento de produtos |
| **Investimento** | Dados da Operação | RESOURCES_READ | Por agrupamento de produtos |
| **Câmbio** | Listar | EXCHANGES_READ | Por agrupamento de recursos |
| **Câmbio** | Listar | RESOURCES_READ | Por agrupamento de recursos |
| **Câmbio** | Detalhes da Operação | EXCHANGES_READ | Por agrupamento de recursos |
| **Câmbio** | Detalhes da Operação | RESOURCES_READ | Por agrupamento de recursos |
| **Câmbio** | Eventos | EXCHANGES_READ | Por agrupamento de recursos |
| **Câmbio** | Eventos | RESOURCES_READ | Por agrupamento de recursos |

### Cenários de caso de erro

Foram mapeados alguns erros esperados durante o fluxo do usuário no ecossistema. Existem orientações específicas já tratadas no Guia de Experiência do Usuário. Aqui, trataremos a visão mais técnica do que pode ser feito em caso de erro:

- Durante o redirecionamento do Consentimento, não se encontrou o browser no dispositivo do usuário: Além da orientação ao usuário, deve-se perceber que o fluxo de Consentimento continua pendente. Como a intenção de Consentimento segue válida por 60 minutos, deve-se tentar utilizar o mesmo Consentimento para tentar novamente a autorização do usuário.
- Durante o redirecionamento do Consentimento, houve um problema inesperado no servidor do Transmissor (HTTP Code 4xx ou 5xx): Além da orientação ao usuário, deve-se perceber que o fluxo de Consentimento continua pendente. Como a intenção de Consentimento segue válida por 60 minutos, deve-se tentar utilizar o mesmo Consentimento para tentar novamente a autorização do usuário.
- Durante o redirecionamento do Consentimento, houve um problema inesperado no servidor do Transmissor (Timeout, queda de Internet, etc.): Além da orientação do usuário, deve-se perceber que o fluxo de Consentimento continua pendente. Como a intenção de Consentimento segue válida por 60 minutos, deve-se tentar utilizar o mesmo Consentimento para tentar novamente a autorização do usuário.
- Durante o redirecionamento do Consentimento, houve um problema com o Login do usuário (erro de credenciais): Além da orientação ao usuário, deve-se perceber que o fluxo de Consentimento continua pendente. Como a intenção de Consentimento segue válida por 60 minutos, deve-se tentar utilizar o mesmo Consentimento para tentar novamente a autorização do usuário.
- Após o Consentimento do lado do Receptor, o usuário não finaliza o fluxo de compartilhamento deixando o fluxo pendente. Como a intenção de Consentimento segue válida por 60 minutos, deve-se tentar utilizar o mesmo Consentimento para tentar novamente a autorização do usuário.
- Após o Consentimento do lado do Receptor, o usuário rejeita o compartilhamento. O consentimento é alterado para o status REJECTED e não pode mais ser utilizado para compartilhamento de dados.
- Após o Consentimento completo, o app do Receptor não consegue acessar os dados por indisponibilidade: Deve-se tentar novamente. Access Token ainda é válido, portanto deve-se tentar novamente sem maiores prejuízos técnicos.
- Após o Consentimento completo, o app do Receptor não consegue acessar os dados por pendência de autorização de um terceiro (ex.: Dupla alçada): Deve-se consultar a API de Recursos (Resources) para verificar as pendências e saber como proceder.
- Caso a instituição receptora esteja solicitando a criação de um consentimento solicitado por um menor, sem permissão por parte do responsável, a transmissora deve rejeitar o consentimento e informar os seguintes valores nos campos:

  - Campo rejectedBy preencher com o valor: ASPSP;
  - Campo code preencher com o valor: INTERNAL_SECURITY_REASON;
  - Campo additionalInformation é de preenchimento opcional.

### Orientações para uso do token de consentimentos:

- O estado e a validação do consentimento devem ser considerados antes do acionamento do token. ​
- Após a identificação de que um consentimento está vencido/inativo, é indicado que não haja recorrência de acionamentos do token, que está inválido, para realização de consulta de informações e acesso aos serviços a fim de evitar comportamentos de consumo inadequado das APIs.

### Casos de erro para a renovação simplificada do consentimento

- A transmissora deve validar documento fornecido (`loggedUser`; `businessEntity` quando aplicável) e token de acesso para executar a renovação de consentimento. Caso a transmissora detecte que se trata de acesso inválido por questões de segurança, é esperado status de erro 401 ou 403. Tipicamente, erros de segurança tem precedência, pois são avaliados primeiro, ao invés de erros de negócio. Por exemplo, status de erro 401 ocorrerá, mesmo que exista algum outro erro funcional (status 422) na requisição;
- Na tentativa de renovação de consentimentos no status REJECTED a transmissora deve retornar status de erro 422 (`ESTADO_CONSENTIMENTO_INVALIDO`);
- Na tentativa de renovação de consentimentos que exijam aprovações por múltiplas alçadas a transmissora deve retornar status de erro 422 (`DEPENDE_MULTIPLA_ALCADA`) ;
- A transmissora deve retornar status de erro 422 (`DATA_EXPIRACAO_INVALIDA`) na tentativa de renovação de consentimentos em que o novo expirationDateTime seja:

  - Menor que a data de requisição (currentDateTime ) do pedido de renovação, ou menor ou igual que a data de expiração atual.

## Mudanças entre as versões 2.2.0 e 3.0.0

As regras de manutenção das permissões durante a criação do consentimento foram modificadas entre as versões 2.1.0 e 3.0.0. Na versão 2.1.0, os agrupamentos de permissões de produtos não oferecidos por uma instituição transmissora eram sempre removidos do consentimento. No entanto, na versão 3.0.0, os produtos cuja seleção de recurso seja por agrupamento de produtos ou agrupamento de recursos devem ter as permissões correspondentes sempre mantidas, mesmo quando a instituição transmissora não ofereça o respectivo produto.

Esta mudança tem como objetivo aumentar a abrangência dos consentimentos para diminuir a necessidade de emissão de novos consentimentos. Desta forma, para suportar esta mudança tanto transmissora e receptora de dados precisarão realizar ajustes no processo de criação de consentimento e no processo de geração de tokens de acesso.

### Mudanças para as transmissoras de dados somente para produtos cuja seleção é agrupada por produtos (Operações de Crédito e Investimentos) ou por recursos (Câmbio)

| **Regra** | **Como é** | **Como fica** |
|---|---|---|
| URL de *well-know* | Deve incluir apenas os escopos dos produtos trabalha | Deve incluir todos os escopos válidos do Open Finance |
| Criação do Consentimento | Deve remover as permissões correspondentes aos produtos que não trabalha | Deve manter todas as permissões dos agrupamentos solicitados, mesmo dos produtos que não trabalha |
| Criação do *access-token* | Deve remover os escopos dos produtos que não trabalha | Deve manter os escopos solicitados, mesmo dos produtos que não trabalha |
| APIs e endpoints | Deve implementar apenas as APIs e *endpoints* dos produtos que trabalha¹ | Deve implementar apenas as APIs e *endpoints* dos produtos que trabalha¹ |
| Comunicação | Deixar claro que novos recursos serão compartilhados quando contratados | Deixar claro que novos recursos e produtos poderão serão compartilhados quando contratados |

1 Válido para todos os produtos, e não somente Operações de Crédito, Investimentos e Câmbio.

### Mudanças para as receptoras de dados somente para produtos cuja seleção é agrupada por produtos (Operações de Crédito e Investimentos) ou por recursos (Câmbio)

| **Regra** | **Como é** | **Como fica** |
|---|---|---|
| Comunicação | Deixar claro que novos recursos serão compartilhados quando contratados | Deixar claro que novos recursos e produtos poderão serão compartilhados quando contratados |
| Consumo de APIs e *Endpoints* | Pode se basear nas permissões do consentimento para saber quais *endpoints* consumir | Deve se basear na API Recursos |

### Impactos e regras de transição

- Consentimentos anteriores a mudança não serão alterados, mantendo o permissionamento correspondente a devolução de *permissions* na criação do mesmo;
- Quando uma instituição acrescentar um novo produto ao seu portifólio ela deverá atualizar a lista de recursos de recursos para clientes que tenham consentimentos válidos, com permissões para o agrupamento correspondente, e que contratarem o novo produto. A atualização não é necessária no caso de produtos cuja seleção se dá por recurso individual;
- Todas as políticas de abrangência e vigência são aplicáveis a novos recursos que venham a ser expostos na listagem – conforme item anterior. A transmissora fica sujeita as mesmas regras de tempestividade de atualização de dados vigentes;
- Os receptores deverão consultar a API Recursos ou de listagem para obter os identificadores dos produtos que forem contratados pelos clientes;
- Os novos produtos poderão estar sujeitos a avaliação de múltiplas alçadas. Caberá aos transmissores e/ou receptores notificar os clientes da nova pendência.

### Mudanças na renovação simplificada e período de convivência

#### Mudanças na renovação simplificada

Na versão 2.2.0 dos endpoints de renovação simplificada foi necessária a utilização de valor dummy na representação técnica de consentimentos com prazo de expiração indeterminado. Por isso o campo expirationDateTime era obrigatório no post do pedido de renovação pelo receptor. A entrada do novo perfil FAPI 1.0 possibilitou que o campo expirationDateTime, e consequentemente, o prazo de validade do token, pudessem não ser obrigatoriamente preenchidos com uma data. Dessa forma, o comportamento esperado nos casos de renovação com prazo indeterminado é o não envio do campo expirationDateTime.

#### Período de convivência entre v2.2.0 e v3.0.0 da API Consents

Para adequada convivência entre versões da API Consents de Dados do Cliente é preciso que o prazo de expiração indeterminado seja reconhecido de duas formas:

- v2.2.0: preenchimento de dummy (`2300-01-01T00:00:00Z´) no campo expirationDateTime
- v3.0.0: campo expirationDateTime não é enviado na requisição

Dessa forma, as instituições precisam tratar ambas as representações na experiência do usuário e exibir prazo indeterminado, de acordo com Guia UX, quando aplicável.

## **Mapeamento de mensagens retornadas pela API Consentimento**

| **Endpoint** | **Método** | **HTTP Status** | **Cenário** | **Código de Mensagem** |
|---|---|---|---|---|
| /consents | POST | 201 | Criação do consentimento efetuada com sucesso (payload de retorno conforme a especificação) |  |
| /consents | POST | 422 | Se após a remoção de um agrupamento de produtos não restarem permissões funcionais | SEM_PERMISSOES_FUNCIONAIS_RESTANTES |
| /consents | POST | 422 | A transmissora valide a ausência de parâmetros PJ e presença de permissions CUSTOMERS BUSSINESS | INFORMACOES_PJ_NAO_INFORMADAS |
| /consents | POST | 422 | A transmissora valide a presença de parâmetros PJ e presença de permissions CUSTOMERS PERSONAL | PERMISSOES_PJ_INCORRETAS |
| /consents | POST | 422 | Solicitação de consentimento com permissões de dados cadastrais PF e PJ em conjunto | PERMISSAO_PF_PJ_EM_CONJUNTO |
| /consents | POST | 422 | Instituição Receptora envie permissões divergentes ao agrupamento de especificado na tabela | COMBINACAO_PERMISSOES_INCORRETA |
| /consents | POST | 422 | Data de expiração maior que um ano, diferente de prazo indeterminado (data vazia) ou data referente ao passado. | DATA_EXPIRACAO_INVALIDA |
| /consents | POST | 422 | Utilizado para cenários de erros ainda não mapeados em outros status. | ERRO_NAO_MAPEADO |
| /consents | DELETE | 422 | Consentimento já se encontra no status REJECTED | CONSENTIMENTO_EM_STATUS_REJEITADO |
| /consents/{consentID}/extends | POST | 201 | Renovação do consentimento finalizada com sucesso (payload de retorno conforme a especificação) |  |
| /consents/{consentID}/extends | POST | 422 | Necessário a aprovação de múltipla alçada | DEPENDE_MULTIPLA_ALCADA |
| /consents/{consentID}/extends | POST | 422 | Estado inválido do consentimento | ESTADO_CONSENTIMENTO_INVALIDO |
| /consents/{consentID}/extends | POST | 422 | Nova data para expiração de consentimento é inválida | DATA_EXPIRACAO_INVALIDA |
| /consents/{consentID}/extends | POST | 422 | Utilizado para cenários de erros ainda não mapeados em outros status. | ERRO_NAO_MAPEADO |
