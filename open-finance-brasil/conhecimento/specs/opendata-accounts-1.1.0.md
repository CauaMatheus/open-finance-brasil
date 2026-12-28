# API Contas de Dados Abertos do Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/opendata-accounts/1.1.0.yaml`

## Descrição geral

A API descrita neste documento é referente as API Accounts da fase OpenData do Open Finance Brasil.

Servidores: http://api.banco.com.br/open-banking/opendata-accounts/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personal-accounts` | Obtém dados das contas pessoa natural |
| GET | `/business-accounts` | Obtém dados das contas pessoa jurídica |

## GET /personal-accounts

Obtém dados das contas

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados sobre contas pessoa natural obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Contas. |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas ofertadas para pessoa natural ou jurídica, p.ex. 'CONTA_DEPOSITO_A_VISTA'.<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado<br>Conta de pagamento pré-paga: segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados' |
| `data[].fees` | object | não |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.priorityServices` | array<object> | não | `minItems=1 maxItems=40` |  | Lista das tarifas cobradas sobre serviços prioritários.<br>[Restrição] Obrigatório quando "type" for igual "CONTA_DEPOSITO_A_VISTA" ou "CONTA_POUPANCA" |
| `data[].fees.priorityServices[].name` | string | sim |  | CONFECCAO_CADASTRO_INICIO_RELACIONAMENTO, FORNECIMENTO_2_VIA_CARTAO_FUNCAO_DEBITO, FORNECIMENTO_2_VIA_CARTAO_FUNCAO_MOVIMENTACAO_CONTA_POUPANCA, EXCLUSAO_CADASTRO_EMITENTES_CHEQUES_SEM_FUNDO_CCF, CONTRA_ORDEM_REVOGACAO_E_OPOSICAO_OU_SUSTACAO_PAGAMENTO_CHEQUE, FORNECIMENTO_FOLHAS_CHEQUE, CHEQUE_ADMINISTRATIVO, CHEQUE_VISADO, SAQUE_CONTA_DEPOSITO_A_VISTA_POUPANCA_PRESENCIAL_OU_PESSOAL, SAQUE_CONTA_DEPOSITO_A_VISTA_POUPANCA_TERMINAL_AUTOATENDIMENTO, SAQUE_CONTA_DEPOSITO_A_VISTA_POUPANCA_CORRESPONDENTES_PAIS, DEPOSITO_IDENTIFICADO, FORNECIMENTO_EXTRATO_MENSAL_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_PRESENCIAL_OU_PESSOAL, FORNECIMENTO_EXTRATO_MENSAL_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_TERMINAL_AUTOATENDIMENTO, FORNECIMENTO_EXTRATO_MENSAL_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_CORRESPONDENTES_PAIS, FORNECIMENTO_EXTRATO_DE_UM_PERIODO_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_PRESENCIAL_OU_PESSOAL, FORNECIMENTO_EXTRATO_DE_UM_PERIODO_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_TERMINAL_AUTOATENDIMENTO, FORNECIMENTO_EXTRATO_DE_UM_PERIODO_CONTA_DEPOSITOS_A_VISTA_E_POUPANCA_CORRESPONDENTES_PAIS, FORNECIMENTO_COPIA_MICROFILME_MICROFICHA_ASSEMELHADO, TRANSFERENCIA_DOC_PESSOAL_OU_PRESENCIAL, TRANSFERENCIA_DOC_TERMINAL_AUTOATENDIMENTO_OUTROS_MEIOS_ELETRONICOS, TRANSFERENCIA_DOC_INTERNET, TRANSFERENCIA_TED_PESSOAL_OU_PRESENCIAL, TRANSFERENCIA_TED_TERMINAL_AUTOATENDIMENTO_OUTROS_MEIOS_ELETRONICOS, TRANSFERENCIA_TED_INTERNET, TRANSFERENCIA_DOC_TED_PESSOAL_OU_PRESENCIAL, TRANSFERENCIA_DOC_TED_TERMINAL_AUTOATENDIMENTO_OUTROS_MEIOS_ELETRONICOS, TRANSFERENCIA_DOC_TED_INTERNET, TRANSFERENCIA_ENTRE_CONTAS_PROPRIA_INSTITUICAO_PESSOAL_OU_PRESENCIAL, TRANSFERENCIA_ENTRE_CONTAS_PROPRIA_INSTITUICAO_TERMINAL_AUTOATENDIMENTO_OUTROS_MEIOS_ELETRONICOS_INCLUSIVE_INTERNET, ORDEM_PAGAMENTO, ANUIDADE_CARTAO_BASICO_NACIONAL, ANUIDADE_CARTAO_BASICO_INTERNACIONAL, ANUIDADE_DIFERENCIADA, UTILIZACAO_CANAIS_ATENDIMENTO_RETIRADA_ESPECIE_BRASIL, UTILIZACAO_CANAIS_ATENDIMENTO_RETIRADA_ESPECIE_EXTERIOR, AVALIACAO_EMERGENCIAL_CREDITO, FORNECIMENTO_SEGUNDA_VIA_FUNCAO_CREDITO, PAGAMENTO_CONTAS_UTILIZANDO_FUNCAO_CREDITO, SMS | Nome dos Serviços prioritários, segundo Resolução 3.919 do Bacen, para pessoa natural. |
| `data[].fees.priorityServices[].code` | string | sim |  | CADASTRO, 2_VIA_CARTAO_DEBITO, 2_VIA_CARTAO_POUPANCA, EXCLUSAO_CCF, SUSTACAO_REVOGACAO, FOLHA_CHEQUE, CHEQUE_ADMINISTRATIVO, CHEQUE_VISADO, SAQUE_PESSOAL, SAQUE_TERMINAL, SAQUE_CORRESPONDENTE, DEPOSITO_IDENTIFICADO, EXTRATO_MES_P, EXTRATO_MES_E, EXTRATO_MES_C, EXTRATO_MOVIMENTO_P, EXTRATO_MOVIMENTO_E, EXTRATO_MOVIMENTO_C, MICROFILME, DOC_PESSOAL, DOC_ELETRONICO, DOC_INTERNET, TED_PESSOAL, TED_ELETRONICO, TED_INTERNET, DOC_TED_AGENDADO_P, DOC_TED_AGENDADO_E, DOC_TED_AGENDADO_I, TRANSF_RECURSO_P, TRANSF_RECURSO_E, ORDEM_PAGAMENTO, ANUIDADE_NACIONAL, ANUIDADE_INTERNACIONAL, ANUIDADE_DIFERENCIADA, SAQUE_CARTAO_BRASIL, SAQUE_CARTAO_EXTERIOR, AVALIACAO_EMERGENCIAL_CREDITO, EMISSAO_SEGUNDA_VIA, TARIFA_PAGAMENTO_CONTAS, SMS | Lista das Siglas de identificação do Serviço Prioritário, segundo Resolução 3.919 do Bacen. |
| `data[].fees.priorityServices[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatos geradores de cobrança que incidem sobre os serviços prioritários, segundo Resolução 3.919 do Bacen, para pessoa natural. |
| `data[].fees.priorityServices[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista distribuição preços tarifas de serviços |
| `data[].fees.priorityServices[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.priorityServices[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00' (representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92. O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar) |
| `data[].fees.priorityServices[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.priorityServices[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.priorityServices[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.priorityServices[].minimum` | object | sim |  |  |  |
| `data[].fees.priorityServices[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência |
| `data[].fees.priorityServices[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.priorityServices[].maximum` | object | sim |  |  |  |
| `data[].fees.priorityServices[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência |
| `data[].fees.priorityServices[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.otherServices` | array<object> | não | `minItems=1 maxItems=100` |  | Lista das Tarifas cobradas sobre outros Serviços, que não prioritários |
| `data[].fees.otherServices[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do Serviço que incide sobre tipo de conta (Campo Livre) |
| `data[].fees.otherServices[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Siglas de identificação do Serviço (Campo Livre) |
| `data[].fees.otherServices[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatos geradores de cobrança que incidem sobre outros serviços para pessoa natural. (Campo Livre) |
| `data[].fees.otherServices[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista distribuição preços tarifas de serviços |
| `data[].fees.otherServices[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.otherServices[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00'<br>(representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92.<br>O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.otherServices[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.otherServices[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.otherServices[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.otherServices[].minimum` | object | sim |  |  |  |
| `data[].fees.otherServices[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.otherServices[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.otherServices[].maximum` | object | sim |  |  |  |
| `data[].fees.otherServices[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.otherServices[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles` | array<object> | não | `minItems=1 maxItems=200` |  | Lista dos pacotes de serviços de contas com serviços essenciais padronizados e regulados pela Resolução BC 3919, de 25/11/2010<br>[Restrição]<br>- Obrigatório quando "type" for igual "CONTA_DEPOSITO_A_VISTA" (conta corrente) ou "CONTA_POUPANCA", porque existem hoje pacotes passíveis de cobrança diferentes dos serviços essenciais (que não são cobrados);<br>- Opcional quando "type" for igual "CONTA_PAGAMENTO_PRE_PAGA" ficando condicionado caso a instituição tenha pacote de serviço atrelado a este tipo de conta. |
| `data[].serviceBundles[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do Pacote de Serviços dado pela instituição. |
| `data[].serviceBundles[].services` | array<object> | sim | `minItems=1 maxItems=100` |  | Lista dos serviços que compõe o pacote de serviços |
| `data[].serviceBundles[].services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código que identifica o Serviço que compõe o Pacote de Serviços, podendo ser da lista de Serviços Prioritários ou Outros Serviços. p.ex. segundo Resolução 3.919 do Bacen: 'SAQUE_TERMINAL'. |
| `data[].serviceBundles[].services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatos geradores de cobrança que incidem sobre serviço que compõe o Pacote de Serviços. |
| `data[].serviceBundles[].services[].eventLimitQuantity` | string | sim | `minLength=1 maxLength=6 pattern=^(\d{1,6}){1}$` |  | Segundo Resolução  4196, BCB, de 2013: Quantidade de eventos previstos no Pacote de Serviços (Número de eventos incluídos no mês) p.ex.'2'. No caso de quantidade ilimitada, reportar 999999 |
| `data[].serviceBundles[].services[].freeEventQuantity` | string | sim | `minLength=1 maxLength=6 pattern=^(\d{1,6}){1}$` |  | Segundo Resolução  4196, BCB, de 2013: Quantidade de eventos previstos no Pacote de Serviços com isenção de Tarifa.p.ex.'1'  No caso de quantidade ilimitada, reportar 999999 |
| `data[].serviceBundles[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista distribuição preços tarifas de serviços |
| `data[].serviceBundles[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].serviceBundles[].prices[].monthlyFee` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. ''45.00''<br>(representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92.<br>O único separador presente deve ser o ''.'' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].serviceBundles[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].serviceBundles[].minimum` | object | sim |  |  |  |
| `data[].serviceBundles[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles[].maximum` | object | sim |  |  |  |
| `data[].serviceBundles[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].openingClosingChannels` | array<string> | sim | `minItems=1 maxItems=7` | DEPENDENCIAS_PROPRIAS, CORRESPONDENTES_BANCARIOS, INTERNET_BANKING, MOBILE_BANKING, CENTRAL_TELEFONICA, CHAT, OUTROS | Lista dos canais para aberturas e encerramento |
| `data[].openingClosingChannelsAdditionalInfo` | string | não | `maxLength=140 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo livre para preenchimento das informações adicionais referente ao "openingClosingChannels".<br>[Restrição] Obrigatório quando "openingClosingChannels" for igual 'OUTROS'. |
| `data[].transactionMethods` | array<string> | sim | `minItems=1 maxItems=4` | MOVIMENTACAO_ELETRONICA, MOVIMENTACAO_CHEQUE, MOVIMENTACAO_CARTAO, MOVIMENTACAO_PRESENCIAL | Lista de formas de movimentação |
| `data[].termsConditions` | object | sim |  |  | Objeto que reúne informações relativas a Termos e Condições para as modalidades tratadas |
| `data[].termsConditions.minimumBalance` | object | sim |  |  |  |
| `data[].termsConditions.minimumBalance.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Saldo mínimo exigido nos Termos e condições contratuais, que regem as contas comercializadas. |
| `data[].termsConditions.minimumBalance.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].termsConditions.elegibilityCriteriaInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Critérios de qualificação do cliente com a finalidade de definir sua elegibilidade para a aquisição do tipo de conta. Campo Aberto |
| `data[].termsConditions.closingProcessInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Procedimentos de encerramento para o tipo de conta tratado. Possibilidade de inscrição da URL. Endereço eletrônico de acesso ao canal. p.ex. 'https://example.com/mobile-banking' |
| `data[].incomeRate` | object | não |  |  |  |
| `data[].incomeRate.savingAccount` | string | não | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição da Remuneração especificamente para Conta de Poupança. Deve ser preenchido com a determinação legal vigente.<br>[Restrição] Obrigatório quando "type" for igual "CONTA_POUPANCA". |
| `data[].incomeRate.prepaidPaymentAccount` | string | não | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo Livre. Deve explicitar o Percentual em favor do titular da conta de pagamento pré-paga. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400

A requisição foi malformada, omitindo atributos obrigatórios, seja no payload ou através de atributos na URL.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 404

O recurso solicitado não existe ou não foi implementado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite global de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta default

\-

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /business-accounts

Obtém dados das contas pessoa jurídica

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados sobre contas pessoa jurídica obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente ao produto Contas. |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do Open Finance que oferta este produto. |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pela modalidade de Empréstimos. p.ex.'Empresa da Organização A' |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ |
| `data[].participant.urlComplementaryList` | string | não | `maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços. Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatorimente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas ofertadas para pessoa natural ou jurídica, p.ex. 'CONTA_DEPOSITO_A_VISTA'.<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado<br>Conta de pagamento pré-paga: segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados' |
| `data[].fees` | object | sim |  |  | Objeto que reúne informações de tarifas de serviços. |
| `data[].fees.services` | array<object> | sim | `minItems=1 maxItems=200` |  | Lista das Tarifas cobradas sobre Serviços |
| `data[].fees.services[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do Serviço que incide sobre tipo de conta selecionado para pessoa jurídica(Campo Livre) |
| `data[].fees.services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Sigla de identificação de Outros Serviços que incidem sobre os tipos de contas informados. |
| `data[].fees.services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatos geradores de cobrança que incidem sobre serviço que compõe o Pacote de Serviços. |
| `data[].fees.services[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista distribuição preços tarifas de serviços |
| `data[].fees.services[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].fees.services[].prices[].value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. '45.00'<br>(representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92.<br>O único separador presente deve ser o '.' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].fees.services[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].fees.services[].minimum` | object | sim |  |  |  |
| `data[].fees.services[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].fees.services[].maximum` | object | sim |  |  |  |
| `data[].fees.services[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].fees.services[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles` | array<object> | não | `minItems=1 maxItems=100` |  | Lista dos pacotes de serviços de contas com serviços essenciais padronizados e regulados pela Resolução BC 3919, de 25/11/2010<br>[Restrição]<br>- Obrigatório quando "type" for igual "CONTA_DEPOSITO_A_VISTA" (conta corrente) ou "CONTA_POUPANCA", porque existem hoje pacotes passíveis de cobrança diferentes dos serviços essenciais (que não são cobrados);<br>- Opcional quando "type" for igual "CONTA_PAGAMENTO_PRE_PAGA" ficando condicionado caso a instituição tenha pacote de serviço atrelado a este tipo de conta. |
| `data[].serviceBundles[].name` | string | sim | `maxLength=250 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do Pacote de Serviços dado pela instituição. |
| `data[].serviceBundles[].services` | array<object> | sim | `minItems=1 maxItems=100` |  | Lista dos serviços que compõe o pacote de serviços |
| `data[].serviceBundles[].services[].code` | string | sim | `maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código que identifica o Serviço que compõe o Pacote de Serviços, podendo ser da lista de Serviços Prioritários ou Outros Serviços. p.ex. segundo Resolução 3.919 do Bacen: 'SAQUE_TERMINAL'. |
| `data[].serviceBundles[].services[].chargingTriggerInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Fatos geradores de cobrança que incidem sobre serviço que compõe o Pacote de Serviços. |
| `data[].serviceBundles[].services[].eventLimitQuantity` | string | sim | `minLength=1 maxLength=6 pattern=^(\d{1,6}){1}$` |  | Segundo Resolução  4196, BCB, de 2013: Quantidade de eventos previstos no Pacote de Serviços (Número de eventos incluídos no mês) p.ex.'2'. No caso de quantidade ilimitada, reportar 999999 |
| `data[].serviceBundles[].services[].freeEventQuantity` | string | sim | `minLength=1 maxLength=6 pattern=^(\d{1,6}){1}$` |  | Segundo Resolução  4196, BCB, de 2013: Quantidade de eventos previstos no Pacote de Serviços com isenção de Tarifa.p.ex.'1'  No caso de quantidade ilimitada, reportar 999999 |
| `data[].serviceBundles[].prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Lista distribuição preços tarifas de serviços |
| `data[].serviceBundles[].prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Segundo Normativa nº 32, BCB, de 2020: Distribuição de frequência relativa dos valores de tarifas cobradas dos clientes, de que trata o § 2º do art. 3º da Circular nº 4.015, de 2020, deve dar-se com base em quatro faixas de igual tamanho, com explicitação dos valores sobre a mediana em cada uma dessas faixas. Informando: 1ª faixa, 2ª faixa, 3ª faixa e 4ª faixa |
| `data[].serviceBundles[].prices[].monthlyFee` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor da mediana de cada faixa relativa ao serviço ofertado, informado no período, conforme Res nº 32 BCB, 2020. p.ex. ''45.00''<br>(representa um valor monetário. p.ex: 1547368.92. Este valor, considerando que a moeda seja BRL, significa R$ 1.547.368,92.<br>O único separador presente deve ser o ''.'' (ponto) para indicar a casa decimal. Não deve haver separador de milhar).<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].prices[].currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles[].prices[].customers` | object | sim |  |  | Informações relevantes para o cliente. |
| `data[].serviceBundles[].prices[].customers.rate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de clientes em cada faixa. |
| `data[].serviceBundles[].minimum` | object | sim |  |  |  |
| `data[].serviceBundles[].minimum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor mínimo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].minimum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].serviceBundles[].maximum` | object | sim |  |  |  |
| `data[].serviceBundles[].maximum.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Valor máximo apurado para a tarifa de serviços sobre a base de clientes no mês de referência.<br>Observação: Para efeito de comparação de taxas dos produtos, as instituições participantes, quando não cobram tarifas,<br>devem enviar o valor 0.00 sinalizando que para aquela taxa não há cobrança pelo serviço. |
| `data[].serviceBundles[].maximum.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].openingClosingChannels` | array<string> | sim | `minItems=1 maxItems=7` | DEPENDENCIAS_PROPRIAS, CORRESPONDENTES_BANCARIOS, INTERNET_BANKING, MOBILE_BANKING, CENTRAL_TELEFONICA, CHAT, OUTROS | Lista dos canais para aberturas e encerramento |
| `data[].openingClosingChannelsAdditionalInfo` | string | não | `maxLength=140 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo livre para preenchimento das informações adicionais referente ao "openingClosingChannels".<br>[Restrição] Obrigatório quando "openingClosingChannels" for igual 'OUTROS'. |
| `data[].transactionMethods` | array<string> | sim | `minItems=1 maxItems=4` | MOVIMENTACAO_ELETRONICA, MOVIMENTACAO_CHEQUE, MOVIMENTACAO_CARTAO, MOVIMENTACAO_PRESENCIAL | Lista de formas de movimentação |
| `data[].termsConditions` | object | sim |  |  | Objeto que reúne informações relativas a Termos e Condições para as modalidades tratadas |
| `data[].termsConditions.minimumBalance` | object | sim |  |  |  |
| `data[].termsConditions.minimumBalance.value` | string | sim | `minLength=4 maxLength=12 pattern=^(\d{1,9}\.\d{2}){1}$` |  | Saldo mínimo exigido nos Termos e condições contratuais, que regem as contas comercializadas. |
| `data[].termsConditions.minimumBalance.currency` | string | sim | `minLength=3 maxLength=3 pattern=^(\w{3}){1}$` |  | Moeda referente ao valor mínimo da Tarifa, segundo modelo ISO-4217 |
| `data[].termsConditions.elegibilityCriteriaInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Critérios de qualificação do cliente com a finalidade de definir sua elegibilidade para a aquisição do tipo de conta. Campo Aberto |
| `data[].termsConditions.closingProcessInfo` | string | sim | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Procedimentos de encerramento para o tipo de conta tratado. Possibilidade de inscrição da URL. Endereço eletrônico de acesso ao canal. p.ex. 'https://example.com/mobile-banking' |
| `data[].incomeRate` | object | não |  |  |  |
| `data[].incomeRate.savingAccount` | string | não | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição da Remuneração especificamente para Conta de Poupança. Deve ser preenchido com a determinação legal vigente.<br>[Restrição] Obrigatório quando "type" for igual "CONTA_POUPANCA". |
| `data[].incomeRate.prepaidPaymentAccount` | string | não | `maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo Livre. Deve explicitar o Percentual em favor do titular da conta de pagamento pré-paga. |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /personal-accounts 400`

### Resposta 404: igual à de `GET /personal-accounts 404`

### Resposta 405: igual à de `GET /personal-accounts 405`

### Resposta 429: igual à de `GET /personal-accounts 429`

### Resposta 500: igual à de `GET /personal-accounts 500`

### Resposta 504: igual à de `GET /personal-accounts 504`

### Resposta 529: igual à de `GET /personal-accounts 529`

### Resposta default: igual à de `GET /personal-accounts default`

