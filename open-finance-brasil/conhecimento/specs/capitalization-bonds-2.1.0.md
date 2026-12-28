# API Capitalization-bonds - Open Finance Brasil — 2.1.0

Fonte: `conhecimento/openapi/capitalization-bonds/2.1.0.yaml`

## Descrição geral

As APIs descritas neste documento é referente a API de Capitalização da fase OpenInsurance do Open Finance Brasil.

Servidores: https://api.banco.com.br/open-banking/opendata-capitalization/v2, https://apih.banco.com.br/open-banking/opendata-capitalization/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/bonds` | Conjunto de informações dos Títulos de Capitalização de uma instituição |

## GET /bonds

Método para obter a lista de todos os títulos de Capitalização de uma instituição

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de título(s) de capitalização obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações do Título de Capitalização |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].society` | object | sim |  |  | Objeto que representa a empresa regulada pela SUSEP que oferta produtos definidos em OPIN. |
| `data[].society.name` | string | sim | `minLength=1 maxLength=80` |  | Nome da Sociedade Seguradora. |
| `data[].society.cnpjNumber` | string | sim | `pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da sociedade seguradora participante do OPIN. |
| `data[].society.products` | array<object> | sim | `minItems=1` |  | Lista de produtos da sociedade seguradora participante do OPIN. |
| `data[].society.products[].name` | string | sim | `minLength=1 maxLength=80` |  | Nome comercial do produto, pelo qual é identificado nos canais de distribuição e atendimento da sociedade. |
| `data[].society.products[].code` | string | sim | `minLength=1 maxLength=100` |  | Código único a ser definido pela sociedade. |
| `data[].society.products[].modality` | string | não |  | TRADICIONAL, INSTRUMENTO_GARANTIA, COMPRA_PROGRAMADA, POPULAR, INCENTIVO, FILANTROPIA_PREMIAVEL | Modalidades de capitalização permitidas pela Susep para comercialização:<br>1.Tradicional: A modalidade tradicional tem por objetivo restituir ao titular, ao final do prazo de vigência, no mínimo, o valor total das contribuições efetuadas pelo subscritor, desde que todas as contribuições previstas tenham sido realizadas nas datas programadas. (Res CNSP 384/20)<br>2.Instrumento de Garantia: A modalidade tem por objetivo propiciar que a provisão matemática para capitalização do título de capitalização seja utilizada para assegurar o cumprimento de obrigação assumida em contrato principal pelo titular perante terceiro. (Res CNSP 384/20)<br>3.Compra Programada: A modalidade compra programada garante o valor de resgate em moeda corrente nacional, sendo disponibilizada ao assim desejar e sem qualquer outro custo, pelo recebimento do bem e/ou serviço referenciado no subsidiado por acordos comerciais celebrados com indústrias, atacadistas, empresas comerciais ou prestadores de serviço. (Res CNSP 384/20)<br>4.Popular: A modalidade popular tem por objetivo propiciar a capitalização da contribuição e a participação do titular em sorteios, sem que haja devolução integral do valor pago. (Res CNSP 384/20)<br>5.Incentivo: A modalidade incentivo tem por objetivo a vinculação a um evento promocional de caráter comercial instituído pelo subscritor para alavancar a venda de seu(s) produto(s) ou serviços ou para fidelizar seus clientes. (Res CNSP 384/20)<br>6.Filantropia Premiável: A modalidade filantropia premiável é destinada ao subscritor interessado em contribuir com entidades beneficentes de assistências sociais, certificadas nos termos da legislação vigente, e participar de sorteio(s). (Res CNSP 384/20) |
| `data[].society.products[].costType` | string | não |  | PAGAMENTO_UNICO, PAGAMENTO_MENSAL, PAGAMENTO_PERIODICO | Pagamento efetuado ao subscritor à sociedade de capitalização para aquisição do título de capitalização, podendo ser única, periódica ou mensal. |
| `data[].society.products[].termsAndConditions` | object | sim |  |  | Informações relativas aos termos e condições. |
| `data[].society.products[].termsAndConditions.susepProcessNumber` | string | não | `minLength=2 maxLength=30 pattern=^\d{5}\.\d{6}\/\d{4}-\d{2}$\|^\d{2}\.\d{6}\/\d{2}-\d{2}$\|^\d{3}-\d{5}\/\d{2}$\|^\d{5}\.\d{6}\/\d{2}-\d{2}$` |  | Sequência numérica utilizada para consulta dos processos eletrônicos na SUSEP, com caracteres especiais, conforme campo de consulta no site da SUSEP (XXXXX.XXXXXX/XXXX-XX)<br>Observação&#58; Mascaras da SUSEP – Serão permitidos todas as máscaras de Produtos. Limitar pelos códigos das Máscaras. |
| `data[].society.products[].termsAndConditions.termsRegulations` | string | sim | `format=url maxLength=1024` |  | Campo aberto para representar as Condições Gerais, Condições Especiais e Condições ou Cláusulas Particulares de um mesmo produto, conforme Circular SUSEP 321/06. Pode-se incluir URL que apresenta esse termos e condições. |
| `data[].society.products[].quotas` | array<object> | sim | `minItems=1` |  | Informações relativas às taxas da cotas praticadas para cada parcela. |
| `data[].society.products[].quotas[].quota` | number | sim | `format=integer maximum=2147483647` |  | Número da parcela. |
| `data[].society.products[].quotas[].capitalizationQuota` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual da contribuição destinado à constituição de capital referente ao direito de resgate. (Resolução CNSP 384/20). |
| `data[].society.products[].quotas[].raffleQuota` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual da contribuição destinado a custear os sorteios, se previstos no plano. (Resolução CNSP 384/20). |
| `data[].society.products[].quotas[].chargingQuota` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual da contribuição destinado aos custos de despesas com corretagem, colocação e administração do título de capitalização, emissão, divulgação, lucro da sociedade de capitalização e eventuais despesas relativas ao custeio da contemplação obrigatória e da distribuição de bônus. (Resolução CNSP 384/20). |
| `data[].society.products[].validity` | integer | não | `format=int32 maximum=2147483647` |  | Período entre a data de início e a data final para constituição do capital a ser pago ao(s) titular(es) do direito de resgate. Prazo de vigência do título de capitalização em meses (Resolução CNSP 384/20). |
| `data[].society.products[].serieSize` | integer | não | `maximum=2147483647` |  | Os títulos de capitalização com sorteio devem ser estruturados em séries, ou seja, em sequências ou em grupos de títulos submetidos às mesmas condições e características, à exceção do valor do pagamento. |
| `data[].society.products[].capitalizationPeriod` | object | sim |  |  | Informações relativas ao período de capitalização. |
| `data[].society.products[].capitalizationPeriod.interestRate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Taxa que remunera a parte da mensalidade destinada a formar o Capital, ou seja, a Provisão Matemática de Resgate, também chamada de saldo de capitalização. Em porcentagem ao mês (% a.m.). |
| `data[].society.products[].capitalizationPeriod.updateIndex` | string | não |  | IPCA, IGPM, INPC, TR, INDICE_REMUNERACAO_DEPOSITOS_POUPANCA, OUTROS | Índice utilizado na atualização dos pagamentos mensais (para títulos com mais de 12 meses de vigência) (não aplicável a pagamento único). |
| `data[].society.products[].capitalizationPeriod.updateIndexAdditionalInfo` | string | não | `maxLength=200` |  | Campo livre para preenchimento das informações adicionais referente ao índice utilizado na atualização dos pagamentos mensais.<br>[Restrição] Obrigatório quando "updateIndex" for igual 'OUTROS'. |
| `data[].society.products[].capitalizationPeriod.contributionAmount` | array<object> | sim | `minItems=1` |  | Informações sobre a contribuição financeira em reais (R$),  abrangendo periodicidade, valor mínimo, valor máximo e montante pago. |
| `data[].society.products[].capitalizationPeriod.contributionAmount[].periodicity` | string | não |  | UNICO, DIARIO, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, QUADRIMESTRAL, SEMESTRAL, ANUAL, OUTROS | Intervalo de tempo regular previsto entre os sorteios. Na integração entre os sistemas OFB e OPIN, a correspondência do item 'PERIODICO' no OPIN está relacionada ao item 'OUTROS' no OFB.<br>Detalhes adicionais sobre esse cenário podem ser descritos no campo 'periodicityAdditionalInfo'. |
| `data[].society.products[].capitalizationPeriod.contributionAmount[].periodicityAdditionalInfo` | string | não | `maxLength=200` |  | Campo livre para preenchimento das informações adicionais referente ao intervalo de tempo regular previsto entre os sorteios.<br>[Restrição] Obrigatório quando "periodicity" for igual 'OUTROS'. |
| `data[].society.products[].capitalizationPeriod.contributionAmount[].minimum` | string | sim | `maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor mínimo. Para a modalidade 'TRADICIONAL' o valor mínimo correspondente ao pagamento efetuado pelo subscritor à sociedade de capitalização. |
| `data[].society.products[].capitalizationPeriod.contributionAmount[].maximum` | string | sim | `maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor máximo. Para a modalidade 'TRADICIONAL' o valor máximo correspondente ao pagamento efetuado pelo subscritor à sociedade de capitalização. |
| `data[].society.products[].capitalizationPeriod.contributionAmount[].allowedValue` | number | sim | `format=double` |  | Valor permitido. Para a modalidade 'TRADICIONAL' o valor permitido correspondente ao pagamento efetuado pelo subscritor à sociedade de capitalização. |
| `data[].society.products[].capitalizationPeriod.earlyRedemptions` | array<object> | sim | `minItems=1` |  | Informações relativas ao resgate antecipado. |
| `data[].society.products[].capitalizationPeriod.earlyRedemptions[].quota` | number | sim | `format=integer maximum=2147483647` |  | Parcela relativa ao Resgate Antecipado |
| `data[].society.products[].capitalizationPeriod.earlyRedemptions[].rate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Taxa relativa ao Resgate Antecipado |
| `data[].society.products[].capitalizationPeriod.redemptionPercentageEndTerm` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual mínimo da soma das contribuições efetuadas que poderá ser resgatado ao final da vigência, tendo como condição os pagamentos das parcelas nos respectivos vencimentos. |
| `data[].society.products[].capitalizationPeriod.gracePeriodRedemption` | number | sim | `format=integer maximum=2147483647` |  | Intervalo de tempo mínimo entre contratação e resgate do direito, em meses. |
| `data[].society.products[].latePayment` | object | sim |  |  | Informações relativas ao atraso de pagamento. |
| `data[].society.products[].latePayment.suspensionMonths` | integer | sim |  |  | Prazo máximo (contínuo ou intermitente) em meses que o título fica suspenso por atraso de pagamento, antes de ser cancelado, exceto pagamento único,<br>conforme as diretrizes do manual da SUSEP |
| `data[].society.products[].latePayment.periodExtensionOption` | boolean | não |  |  | Alteração do prazo de vigência original, pela suspensão, exceto pagamento único. |
| `data[].society.products[].contributionPayment` | object | sim |  |  | Informações relativas ao pagamento da contribuição. |
| `data[].society.products[].contributionPayment.paymentMethod` | string | não |  | CARTAO_CREDITO, CARTAO_DEBITO, DEBITO_CONTA_CORRENTE, DEBITO_CONTA_POUPANCA, BOLETO_BANCARIO, PIX, CONSIGNACAO_FOLHA_PAGAMENTO, PAGAMENTO_PONTOS, OUTROS | Modo de pagamento utilizado para realizar o pagamento da contribuição. |
| `data[].society.products[].contributionPayment.paymentMethodAdditionalInfo` | string | não | `maxLength=200` |  | Campo livre para preenchimento das informações adicionais referente ao meio de Pagamento utilizado para pagamento da contribuição.<br>[Restrição] Obrigatório quando "paymentMethod" for igual 'OUTROS'. |
| `data[].society.products[].contributionPayment.updateIndex` | string | não |  | IPCA, IGPM, INPC, TR, INDICE_REMUNERACAO_DEPOSITOS_POUPANCA, OUTROS | Índice utilizado na atualização dos pagamentos mensais (para títulos com mais de 12 meses de vigência) (não aplicável a pagamento único). |
| `data[].society.products[].contributionPayment.updateIndexAdditionalInfo` | string | não | `maxLength=200` |  | Campo livre para preenchimento das informações adicionais referente ao índice utilizado na atualização dos pagamentos mensais.<br>[Restrição] Obrigatório quando "updateIndex" for igual 'OUTROS'. |
| `data[].society.products[].finalRedemptionRate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Valor percentual (%) de resgate final permitido. |
| `data[].society.products[].draws` | array<object> | sim | `minItems=1` |  | Informações relativas aos Sorteios |
| `data[].society.products[].draws[].timeInterval` | string | não |  | UNICO, DIÁRIO, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, QUADRIMESTRAL, SEMESTRAL, ANUAL, OUTROS | Período de tempo regular estabelecido entre as ocorrências dos sorteios. |
| `data[].society.products[].draws[].timeIntervalAdditionalInfo` | string | não | `maxLength=200` |  | Campo livre para preenchimento das informações adicionais referente ao intervalo de tempo regular previsto entre os sorteios.<br>[Restrição] Obrigatório quando "timeInterval" for igual 'OUTROS'. |
| `data[].society.products[].draws[].quantity` | integer | sim |  |  | Número da quantidade de sorteios previstos ao longo da vigência. |
| `data[].society.products[].draws[].prizeMultiplier` | number | sim | `format=integer maximum=2147483647` |  | Valor dos sorteios representado por múltiplo do valor de contribuição. Por exemplo: 5 vezes valor da contribuição |
| `data[].society.products[].draws[].earlySettlementRaffle` | boolean | não |  |  | Modelo de sorteio que acarreta, ao título contemplado, o seu resgate total obrigatório (Resolução Normativa 384/20). |
| `data[].society.products[].draws[].mandatoryContemplation` | boolean | não |  |  | Indicador da possibilidade de realização de sorteio com previsão de que o título sorteado seja obrigatoriamente um título comercializado, desde que atingidos os requisitos definidos nas condições gerais do plano. |
| `data[].society.products[].draws[].ruleDescription` | string | não | `maxLength=200` |  | Campo aberto para complementar a regra dos sorteios do produto, a ser feita para cada participante. |
| `data[].society.products[].draws[].minimumContemplationProbability` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual da probabilidade mínima de contemplação nos sorteios. |
| `data[].society.products[].additionalDetails` | string | não | `maxLength=1024` |  | Campo livre para preenchimento das informações adicionais referente ao produto da sociedade seguradora participante do OPIN. Pode-se incluir URL. |
| `data[].society.products[].minimumRequirementDetails` | string | não | `format=url maxLength=1024` |  | Campo livre para preenchimento das informações adicionais referente ao requerimento mínimo. Pode-se incluir URL. |
| `data[].society.products[].targetAudience` | string | não |  | PESSOA_NATURAL, PESSOA_JURIDICA, PESSOA_NATURAL_JURIDICA | Público alvo do produto da sociedade seguradora participante do OPIN. |
| `data[].society.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Insurance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 404

O recurso solicitado não existe ou não foi implementado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

