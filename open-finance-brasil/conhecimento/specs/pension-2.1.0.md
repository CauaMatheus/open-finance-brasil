# API Pension - Open Finance Brasil — 2.1.0

Fonte: `conhecimento/openapi/pension/2.1.0.yaml`

## Descrição geral

API de Previdência do Open Finance Brasil – Fase 4.
API que retorna informações de Previdência.

Servidores: https://api.banco.com.br/open-banking/opendata-pension/v2, https://apih.banco.com.br/open-banking/opendata-pension/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/risk-coverages` | Informações de Previdência com Cobertura de Riscos. |
| GET | `/survival-coverages` | Informações de Previdência com Cobertura de Sobrevivência. |

## GET /risk-coverages

Método para obter informações de Previdência de Cobertura de Riscos.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de previdência de risco obtidos com sucesso da instituição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente ao produto previdência |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- ‘cnpjNumber’ com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].society` | object | sim |  |  | Objeto que representa a empresa regulada pela SUSEP que oferta produtos definidos em OPIN |
| `data[].society.name` | string | sim | `minLength=1 maxLength=80` |  | Nome da Sociedade Seguradora. |
| `data[].society.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].society.brand` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Insurance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].society.products` | array<object> | sim | `minItems=1` |  | Lista de produtos de uma empresa. |
| `data[].society.products[].name` | string | sim | `minLength=1 maxLength=80` |  | Nome comercial do produto, pelo qual é identificado nos canais de distribuição e atendimento da sociedade. |
| `data[].society.products[].code` | string | sim | `minLength=1 maxLength=80` |  | Código único a ser definido pela sociedade. |
| `data[].society.products[].modality` | string | não |  | FUNERAL, PRESTAMISTA, VIAGEM, EDUCACIONAL, DOTAL, ACIDENTES_PESSOAIS, VIDA, PERDA_CERTIFICADO_HABILITACAO_VOO, DOENCAS_GRAVES_DOENCA_TERMINAL, DESEMPREGO_PERDA_RENDA, EVENTOS_ALEATORIOS, PECULIO, PENSAO_PRAZO_CERTO, PENSAO_MENORES_21, PENSAO_MENORES_24, PENSAO_CONJUGE_VITALICIA, PENSAO_CONJUGE_TEMPORARIA | <ol><li>Funeral</li><li>Prestamista (exceto Habitacional e Rural)</li><li>Viagem</li><li>Educacional</li><li>Dotal (Misto e Puro)</li><li>Acidentes Pessoais</li><li>Vida</li><li>Perda do Certificado de Habilitação de Voo – PCHV</li><li>Doenças Graves ou Doença Terminal</li><li>Desemprego/ Perda de Renda</li><li>Eventos Aleatórios</li><li>Pecúlio</li><li>Pensão prazo certo</li><li>Pensão menores 21 anos</li><li>Pensão menores 24 anos</li><li>Pensão cônjuge vitalícia</li><li>Pensão cônjuge temporária</li></ol> |
| `data[].society.products[].coverages` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente a cobertura |
| `data[].society.products[].coverages[].type` | string | não |  | MORTE, INVALIDEZ, OUTROS | É o conjunto dos riscos cobertos elencados na apólice. (RESOLUÇÃO CNSP Nº 341/2016). Listagem de coberturas incluídas no produto que deve observar a relação discriminada de coberturas, conforme Tabela Tipo de Cobertura. |
| `data[].society.products[].coverages[].typeAdditionalInfos` | array<string> | não | `minItems=0 maxItems=2147483647 item.maxLength=100` |  | Lista de textos para complementar informação relativa ao campo type, quando for selecionada a opção 'OUTROS'.<br>Restrição: Campo de preenchimento obrigatório se 'type' estiver preenchida a opção 'OUTROS' |
| `data[].society.products[].coverages[].attributes` | object | não |  |  | Atributos da cobertura |
| `data[].society.products[].coverages[].attributes.minValue` | object | sim |  |  | Listagem do valor mínimo de cobertura (Capital Segurado), diária ou parcela aceito pela sociedade para cada combinação de modalidade/cobertura do produto.<br>Conforme moeda. |
| `data[].society.products[].coverages[].attributes.minValue.amount` | string | não | `maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor mínimo/máximo de cobertura diária ou parcelada |
| `data[].society.products[].coverages[].attributes.minValue.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.maxValue` | object | sim |  |  | Listagem do valor máximo de cobertura (Capital Segurado), diária ou parcela aceito pela sociedade para cada combinação de modalidade/cobertura do produto.<br>Conforme moeda. |
| `data[].society.products[].coverages[].attributes.maxValue.amount` | string | não | `maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor mínimo/máximo de cobertura diária ou parcelada |
| `data[].society.products[].coverages[].attributes.maxValue.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.indemnifiablePeriod` | string | não |  | QUANTIDADE_DETERMINADA_PARCELAS, FIM_CICLO_DETERMINADO | Listagem do pagamento para cada benefício:<br>1. Quantidade determinada de parcelas;<br>2. Até o fim de ciclo determinado.<br>Observação: Se for pagamento único, este campo não deve ser informado. |
| `data[].society.products[].coverages[].attributes.indemnifiableDeadline` | integer | sim |  |  | Número máximo de parcelas indenizáveis. Caso seja relacionado a parcelas. |
| `data[].society.products[].coverages[].attributes.indemnityPaymentMethod` | string | não |  | UNICO, SOB_FORMA_RENDA | Modalidade de pagamento da indenização, a considerar os domínios abaixo:<br>1. Único<br>2. Sob a forma de renda |
| `data[].society.products[].coverages[].attributes.gracePeriod` | object | sim |  |  | Período de carência da cobertura |
| `data[].society.products[].coverages[].attributes.gracePeriod.amount` | integer | não | `format=int64 minimum=0 maximum=9999999999` |  | Informar o prazo de carência |
| `data[].society.products[].coverages[].attributes.gracePeriod.unit` | string | não |  | DIAS, MESES | Informar o critério de carência para a cobertura:<br>1. Dias<br>2. Meses |
| `data[].society.products[].coverages[].attributes.excludedRisks` | array<string> | sim |  | ATO_RECONHECIMENTO_PERIGOSO, ATO_ILICITO_DOLOSO_PRATICADO_SEGURADO, OPERACOES_GUERRA, FURACOES_CICLONES_TERREMOTOS, MATERIAL_NUCLEAR, DOENCAS_LESOES_PREEXISTENTES, EPIDEMIAS_PANDEMIAS, SUICIDIO, ATO_ILICITO_DOLOSO_PRATICADO_CONTROLADOR, OUTROS | Listagem para indicar quais serão o(s) risco(s) excluído(s) aplicável(is) à(s) cobertura(s). |
| `data[].society.products[].coverages[].attributes.excludedRisksURL` | string | não | `format=url minLength=1 maxLength=1024` |  | Campo aberto (possibilidade de incluir URL). |
| `data[].society.products[].coverages[].attributes.profitModality` | string | não |  | PAGAMENTO_UNICO, FORMA_RENDA | Modalidade de pagamento da indenização. |
| `data[].society.products[].coverages[].coveragePeriod` | array<string> | sim |  | VITALICIA, TEMPORARIA | Mapeamento dos regimes financeiros associados a cada modalidade e cobertura do produto |
| `data[].society.products[].assistanceTypes` | array<string> | não |  | ACOMPANHANTE_CASO_HOSPITALIZACAO_PROLONGADA, ARQUITETO_VIRTUAL, ASSESSORIA_FINANCEIRA, AUTOMOVEL, AUXILIO_NATALIDADE, AVALIACAO_CLINICA_PREVENTIVA, BOLSA_PROTEGIDA, CESTA_BASICA, CHECKUP_ODONTOLOGICO, CLUBE_VANTAGENS_BENEFICIOS, CONVALESCENCIA, DECESSO, DESCONTO_FARMACIAS_MEDICAMENTOS, DESPESAS_FARMACEUTICAS_VIAGEM, DIGITAL, EDUCACIONAL, EMPRESARIAL, ENCANADOR, ENTRETENIMENTO, EQUIPAMENTOS_MEDICOS, FIANCAS_DESPESAS_LEGAIS, FISIOTERAPIA, FUNERAL, HELP_LINE, HOSPEDAGEM_ACOMPANHANTE, INTERRUPCAO_VIAGEM, INVENTARIO, MAIS_VIDA, MAMAE_BEBE, MEDICA_ACIDENTE_DOENCA, MOTOCICLETA, MULHER, NUTRICIONISTA, ODONTOLOGICA, ORIENTACAO_FITNESS, ORIENTACAO_JURIDICA, ORIENTACAO_NUTRICIONAL, PERSONAL_FITNESS, ORIENTACAO_PSICOSSOCIAL_FAMILIAR, PERDA_ROUBO_CARTAO, PET, PRORROGACAO_ESTADIA, PROTECAO_DADOS, RECOLOCACAO_PROFISSIONAL, REDE_DESCONTO_NUTRICIONAL, RESIDENCIAL, RETORNO_MENORES_SEGURADO, SAQUE_COACAO, SAUDE_BEM_ESTAR, SEGUNDA_OPINIAO_MEDICA, SENIOR, SUSTENTAVEL_DESCARTE_ECOLOGICO, TELEMEDICINA, VIAGEM, VITIMA, OUTROS | Lista padronizada de tipo de assistências ofertadas vinculadas ao produto. Por exemplo, Funeral, Bicicleta, Assistência PET – Tabela padrão a ser consolidada com retorno das empresas com a relação de assistências, permitindo um campo ‘Outros’ para assistências não contempladas na tabela padronizada. |
| `data[].society.products[].assistanceTypesAdditionalInfos` | array<string> | não | `minItems=0 maxItems=2147483647` |  | Lista a ser preenchida pelas participantes quando houver 'Outros' no campo 'Tipo de Assistência'. |
| `data[].society.products[].planAdditional` | string | não |  | SORTEIO, SERVICOS_ASSISTENCIAS_COMPLEMENTARES_PAGO, SERVICOS_ASSISTENCIA_COMPLEMENTARES_GRATUITO, OUTROS | Adicional do plano |
| `data[].society.products[].termsAndConditions` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente aos termos e condições conforme número do processo SUSEP |
| `data[].society.products[].termsAndConditions[].susepProcessNumber` | string | sim | `minLength=1 maxLength=30 pattern=^(\d{5}\.\d{6}\/\d{4}-\d{2}$\|^\d{2}\.\d{6}\/\d{2}-\d{2}$\|^\d{3}-\d{5}\/\d{2}$\|^\d{5}\.\d{6}\/\d{2}-\d{2})$` |  | Sequência numérica utilizada para consulta dos processos eletrônicos na SUSEP, com caracteres especiais, conforme campo de consulta no site da SUSEP (XXXXX.XXXXXX/XXXX-XX)<br>Observação&#58; Mascaras da SUSEP – Serão permitidos todas as máscaras de Produtos. Limitar pelos códigos das Máscaras. |
| `data[].society.products[].termsAndConditions[].contractTermsConditions` | string | sim | `format=url minLength=1 maxLength=1024` |  | Representam as Condições Gerais, Condições Especiais e Condições ou Cláusulas Particulares de um mesmo produto. (Circular SUSEP 321/06). Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].pmbacRemuneration` | object | não |  |  | Atualização/ Remuneração da PMBaC |
| `data[].society.products[].pmbacRemuneration.interestRate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Taxa de juros para capitalização da PMBaC |
| `data[].society.products[].pmbacRemuneration.updateIndexes` | array<string> | não | `minItems=0 maxItems=2147483647` | IPCA, IGP_M, INPC, NA | Índice utilizado na atualização da PMBaC |
| `data[].society.products[].premiumUpdateIndex` | string | não |  | IPCA, IGPM, INPC | Índice utilizado na atualização do prêmio/contribuição e do capital segurado/benefício |
| `data[].society.products[].ageAdjustment` | object | não |  |  | Reenquadramento etário |
| `data[].society.products[].ageAdjustment.criterias` | array<string> | sim | `minItems=1 maxItems=2147483647` | APOS_PERIODO_ANOS, CADA_PERIODO_ANOS, MUDANCA_FAIXA_ETARIA, NAO_APLICAVEL, NA | Critério para reenquadramento etário |
| `data[].society.products[].ageAdjustment.frequency` | integer | sim |  |  | Período em anos, caso critério de reenquadramento após ou a cada período em anos. |
| `data[].society.products[].financialRegimeContractType` | string | não |  | REPARTICAO_SIMPLES, REPARTICAO_CAPITAIS, CAPITALIZACAO | Listagem de regime financeiro para cada combinação de modalidade/cobertura do produto indicando:<br>1. Repartição simples<br>2. Repartição Capitais Cobertura<br>3. Capitalização |
| `data[].society.products[].reclaim` | object | não |  |  | Resgate |
| `data[].society.products[].reclaim.table` | array<object> | não | `minItems=1 maxItems=2147483647` |  | Percentual de resgate para PMBaC para cada conjunto aplicável |
| `data[].society.products[].reclaim.table[].initialMonthRange` | integer | sim | `minimum=1 maximum=12` |  | Mês inicial do range |
| `data[].society.products[].reclaim.table[].finalMonthRange` | integer | sim | `minimum=1 maximum=12` |  | Mês final do range |
| `data[].society.products[].reclaim.table[].percentage` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual de faixa de resgate. |
| `data[].society.products[].reclaim.gracePeriod` | object | sim |  |  | Período de carência |
| `data[].society.products[].reclaim.gracePeriod.amount` | integer | não | `format=int64 minimum=0 maximum=9999999999` |  | Informar o prazo de carência |
| `data[].society.products[].reclaim.gracePeriod.unit` | string | não |  | DIAS, MESES | Informar o critério de carência para resgate:<br>1. Dias;<br>2. Meses; |
| `data[].society.products[].reclaim.differenciatedPercentage` |  | não | `maxLength=1024` |  | Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].otherGuaranteedValues` | string | não |  | SALDAMENTO, BENEFICIO_PROLONGADO | 1. Saldamento<br>2. Benefício Prolongado |
| `data[].society.products[].contributionPayment` | object | sim |  |  | Pagamento da contribuição. |
| `data[].society.products[].contributionPayment.contributionPaymentMethod` | string | não |  | CARTAO_CREDITO, CARTAO_DEBITO, DEBITO_CONTA, DEBITO_CONTA_POUPANCA, BOLETO_BANCARIO, PIX, TED_DOC, CONSIGNACAO_FOLHA_PAGAMENTO, PONTOS_PROGRAMA_BENEFICIO, OUTROS | Forma de pagamento da contribuição.<br>- CARTAO_CREDITO<br>- CARTAO_DEBITO<br>- DEBITO_CONTA<br>- DEBITO_CONTA_POUPANCA<br>- BOLETO_BANCARIO<br>- PIX<br>- TED_DOC<br>- CONSIGNACAO_FOLHA_PAGAMENTO<br>- PONTOS_PROGRAMA_BENEFICIO<br>- OUTROS |
| `data[].society.products[].contributionPayment.contributionPaymentMethodAdditionalInfo` | string | não | `minLength=1 maxLength=140 pattern=[\w\W\s]*` |  | Campo livre para preenchimento das informações adicionais referente ao contributionPaymentMethod.<br>[Restrição] Obrigatório quando 'contributionPaymentMethod' for igual 'OUTROS'. |
| `data[].society.products[].contributionPayment.contributionPeriodicity` | string | não |  | MENSAL, UNICA, ANUAL, TRIMESTRAL, SEMESTRAL, BIMESTRAL, OUTROS | Periodicidade de pagamento da contribuição.<br>- MENSAL<br>- UNICA<br>- ANUAL<br>- TRIMESTRAL<br>- SEMESTRAL<br>- BIMESTRAL<br>- OUTROS |
| `data[].society.products[].contributionPayment.contributionPeriodicityAdditionalInfo` | string | não | `minLength=1 maxLength=140 pattern=[\w\W\s]*` |  | Campo livre para preenchimento das informações adicionais referente ao contributionPaymentMethod.<br>[Restrição] Obrigatório quando 'contributionPeriodicity' for igual 'OUTROS'. |
| `data[].society.products[].contributionTax` | string | não |  |  | Distribuição de frequência relativa aos valores referentes às taxas cobradas |
| `data[].society.products[].minimumRequirement` | object | sim |  |  | Requisitos mínimos |
| `data[].society.products[].minimumRequirement.contractType` | string | não |  | COLETIVO, INDIVIDUAL | O tipo de serviço contratado. A considerar os domínios abaixo:<br>1. Coletivo;<br>2. Individual. |
| `data[].society.products[].minimumRequirement.contractingMinRequirement` | string | sim | `format=url minLength=1 maxLength=1024` |  | Campo aberto contendo todos os requisitos mínimos para contratação (possibilidade de incluir URL). |
| `data[].society.products[].targetAudience` | string | não |  | PESSOA_NATURAL, PESSOA_JURIDICA, PESSOA_NATURAL_JURIDICA | A considerar os domínios abaixo:<br>1. Pessoa Natural<br>2. Pessoa Jurídica<br>3. Ambas (Pessoa Natural e Jurídica) |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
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


## GET /survival-coverages

Método para obter informações de Previdência de Cobertura de Sobrevivência.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de previdência de sobrevivência obtidos com sucesso da instituição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente ao produto previdência |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- ‘cnpjNumber’ com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].society` | object | não |  |  | Objeto que representa a empresa regulada pela SUSEP que oferta produtos definidos em OPIN |
| `data[].society.name` | string | sim | `minLength=1 maxLength=80` |  | Nome da Sociedade Seguradora. |
| `data[].society.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].society.brand` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Insurance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].society.products` | array<object> | sim | `minItems=1` |  | Lista de produtos de uma empresa. |
| `data[].society.products[].name` | string | sim | `minLength=1 maxLength=80` |  | Nome comercial do produto, pelo qual é identificado nos canais de distribuição e atendimento da sociedade. |
| `data[].society.products[].code` | string | sim | `minLength=1 maxLength=80` |  | Código único a ser definido pela sociedade. |
| `data[].society.products[].segment` | string | não |  | SEGURO_PESSOAS, PREVIDENCIA | Segmento do qual se trata o produto contratado<br>1. Seguro de Pessoas<br>2. Previdência |
| `data[].society.products[].modality` | string | não |  | CONTRIBUICAO_VARIAVEL, BENEFICIO_DEFINIDO | 1. Contribuição Variável;<br>2. Benefício Definido. |
| `data[].society.products[].additionalInfo` | string | não | `minLength=1 maxLength=1024` |  | Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].termsAndConditions` | array<object> | não | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente aos termos e condições conforme número do processo SUSEP |
| `data[].society.products[].termsAndConditions[].susepProcessNumber` | string | sim | `minLength=1 maxLength=30 pattern=^(\d{5}\.\d{6}\/\d{4}-\d{2}$\|^\d{2}\.\d{6}\/\d{2}-\d{2}$\|^\d{3}-\d{5}\/\d{2}$\|^\d{5}\.\d{6}\/\d{2}-\d{2})$` |  | Sequência numérica utilizada para consulta dos processos eletrônicos na SUSEP, com caracteres especiais, conforme campo de consulta no site da SUSEP (XXXXX.XXXXXX/XXXX-XX)<br>Observação&#58; Mascaras da SUSEP – Serão permitidos todas as máscaras de Produtos. Limitar pelos códigos das Máscaras. |
| `data[].society.products[].termsAndConditions[].contractTermsConditions` | string | sim | `format=url minLength=1 maxLength=1024` |  | Representam as Condições Gerais, Condições Especiais e Condições ou Cláusulas Particulares de um mesmo produto. (Circular SUSEP 321/06). Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].type` | string | não |  | PGBL, PRGP, PAGP, PRSA, PRI, PDR, VGBL, VRGP, VAGP, VRSA, VRI, VDR, DEMAIS_PRODUTOS_PREVIDENCIA | 1.  PGBL<br>2.  PRGP<br>3.  PAGP<br>4.  PRSA<br>5.  PRI<br>6.  PDR<br>7.  VGBL<br>8.  VRGP<br>9.  VAGP<br>10. VRSA<br>11. VRI<br>12. VDR<br>13. Demais produtos de Previdência. |
| `data[].society.products[].defferalPeriod` | object | sim |  |  | Período de Diferimento |
| `data[].society.products[].defferalPeriod.interestRate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Taxa de juros mensal garantida que remunera o plano durante a fase de diferimento/acumulação. |
| `data[].society.products[].defferalPeriod.updateIndex` | string | não |  | IPCA, IGP_M, INPC | Índice utilizado na atualização do prêmio e do capital segurado, caso critério de atualização por meio de índice:<br>1. IPCA (IBGE);<br>2. IGP-M (FGV);<br>3. INPC (IBGE). |
| `data[].society.products[].defferalPeriod.otherMinimumPerformanceGarantees` | string | sim | `minLength=1 maxLength=12` |  | Para produtos do tipo PDR e VDR, indicação do índice de ampla divulgação utilizados como garantia mínima de desempenho. |
| `data[].society.products[].defferalPeriod.otherMinGuaranteesPercentage` | string | não | `minLength=8 maxLength=8 pattern=^(\d{1}\.\d{6})$` |  | Para produtos do tipo PDR e VDR, indicação do percentual do índice de ampla divulgação utilizados como garantia mínima de desempenho. Exemplo 1.000000 igual a 100 por cento. |
| `data[].society.products[].defferalPeriod.reversalFinancialResults` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual de reversão de excedente financeiro na concessão. Em %. |
| `data[].society.products[].defferalPeriod.minimumPremiums` | array<object> | não | `minItems=0 maxItems=2147483647` |  | Valor mínimo do prêmio/contribuição aceita pela sociedade ao plano (identificar valor mensal e/ou aporte único) |
| `data[].society.products[].defferalPeriod.minimumPremiums[].currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].defferalPeriod.minimumPremiums[].periodicityDescription` | string | não | `minLength=5 maxLength=15 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrição da periodicidade do prêmio/contribuição |
| `data[].society.products[].defferalPeriod.minimumPremiums[].amount` | string | não | `maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor mínimo em R$ de prêmio/ contribuição aceita pela sociedade ao plano (identificar valor mensal e/ou aporte único). |
| `data[].society.products[].defferalPeriod.premiumPaymentMethods` | array<string> | não | `minItems=0 maxItems=2147483647` | CARTAO_CREDITO, DEBITO_CONTA, DEBITO_CONTA_POUPANCA, BOLETO_BANCARIO, PIX, CARTAO_DEBITO, REGRA_PARCEIRO, CONSIGNACAO_FOLHA_PAGAMENTO, PONTOS_PROGRAMA_BENEFICIO, TED_DOC, OUTROS, NA | Meio de pagamento escolhido pelo segurado |
| `data[].society.products[].defferalPeriod.premiumPaymentMethodsAdditionalInfo` | string | não | `minLength=1 maxLength=144` |  | Campo livre para preenchimento das informações adicionais referente a descrição do meio de pagamento.<br>[Restrição] Obrigatório quando ""premiumPaymentMethods"" for igual 'OUTROS' |
| `data[].society.products[].defferalPeriod.permissionExtraordinaryContributions` | boolean | não |  |  | Se ficam permitidos aportes extraordinários. A considerar os seguintes domínios:<br>1. true<br>2. false |
| `data[].society.products[].defferalPeriod.permissionScheduledFinancialPayments` | boolean | não |  |  | Se ficam permitidos pagamentos financeiros programados. A considerar os seguintes domínios:<br>1. true<br>2. false |
| `data[].society.products[].defferalPeriod.gracePeriod` | object | não |  |  | Prazo de carência |
| `data[].society.products[].defferalPeriod.gracePeriod.redemption` | integer | sim | `minimum=0 maximum=9999` |  | Prazo em dias de carência para resgate Para Coletivos: Valor máximo da carência. |
| `data[].society.products[].defferalPeriod.gracePeriod.betweenRedemptionRequests` | integer | sim | `minimum=0 maximum=9999` |  | Prazo em dias de carência entre pedidos de resgate Para Coletivos: Valor máximo da carência |
| `data[].society.products[].defferalPeriod.gracePeriod.portability` | integer | sim | `minimum=0 maximum=9999` |  | Prazo em dias de carência para portabilidade (entre empresas diferentes). |
| `data[].society.products[].defferalPeriod.gracePeriod.betweenPortabilityRequests` | integer | sim | `minimum=0 maximum=9999` |  | Prazo em dias de carência entre pedidos de portabilidade (entre empresas diferentes). |
| `data[].society.products[].defferalPeriod.redemptionPaymentTerm` | integer | sim | `maximum=9999` |  | Prazo em dias para pagamento do resgate |
| `data[].society.products[].defferalPeriod.portabilityPaymentTerm` | integer | sim | `minimum=0 maximum=9999` |  | Prazo em dias para pagamento da portabilidade (entre empresas diferentes). |
| `data[].society.products[].defferalPeriod.investmentFunds` | array<object> | não | `minItems=0 maxItems=2147483647` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação ou de concessão |
| `data[].society.products[].defferalPeriod.investmentFunds[].cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].society.products[].defferalPeriod.investmentFunds[].name` | string | sim | `minLength=1 maxLength=80` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Nome Fantasia |
| `data[].society.products[].defferalPeriod.investmentFunds[].maximumAdministrationFee` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Taxa Máxima de Administração - em % |
| `data[].society.products[].defferalPeriod.investmentFunds[].typePerformanceFee` | string | não |  | DIRETAMENTE, INDIRETAMENTE | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Tipo de taxa de performance |
| `data[].society.products[].defferalPeriod.investmentFunds[].maximumPerformanceFee` | string | não | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Taxa Máxima de Performance - em % |
| `data[].society.products[].defferalPeriod.investmentFunds[].eligibilityRule` | boolean | não |  |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Regra de Elegibilidade |
| `data[].society.products[].defferalPeriod.investmentFunds[].minimumContributionAmount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Valor Mínimo de Contribuição |
| `data[].society.products[].defferalPeriod.investmentFunds[].minimumContributionValue` | number | não | `minimum=0 maximum=2147483647` |  | Valor Mínimo de Aporte de Portabilidade. Caso a Regra de Elegibilidade SIM.​ |
| `data[].society.products[].defferalPeriod.investmentFunds[].minimumMathematicalProvisionAmount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Valor Mínimo do Saldo Provisão matemática |
| `data[].society.products[].defferalPeriod.investmentFunds[].currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].grantPeriodBenefit` | object | sim |  |  | Período de concessão do benefício |
| `data[].society.products[].grantPeriodBenefit.incomeModalities` | array<string> | sim | `minItems=1 maxItems=2147483647` | PAGAMENTO_UNICO, RENDA_PRAZO_CERTO, RENDA_TEMPORARIA, RENDA_TEMPORARIA_REVERSIVEL, RENDA_TEMPORARIA_MINMO_GARANTIDO, RENDA_TEMPORARIA_REVERSIVEL_MININO_GARANTIDO, RENDA_VITALICIA, RENDA_VITALICIA_REVERSIVEL_BENEFICIARIO_INDICADO, RENDA_VITALICIA_CONJUGE_CONTINUIDADE_MENORES, RENDA_VITALICIA_MINIMO_GARANTIDO, RENDA_VITALICIA_PRAZO_MINIMO_GRANTIDO, NA | Modalidades de renda disponíveis para contratação. A considerar os seguintes domínios |
| `data[].society.products[].grantPeriodBenefit.biometricTable` | array<string> | não | `minItems=0 maxItems=2147483647` | AT_2000_MALE, AT_2000_FEMALE, AT_2000_MALE_FEMALE, AT_2000_MALE_SUAVIZADA_10, AT_2000_FEMALE_SUAVIZADA_10, AT_2000_MALE_FEMALE_SUAVIZADA_10, AT_2000_MALE_SUAVIZADA_15, AT_2000_FEMALE_SUAVIZADA_15, AT_2000_MALE_FEMALE_SUAVIZADA_15, AT_83_MALE, AT_83_FEMALE, AT_83_MALE_FEMALE, BR_EMSSB_MALE, BR_EMSSB_FEMALE, BR_EMSSB_MALE_FEMALE, NA | Obrigatório caso modalidade de renda seja diferente de (PAGAMENTO_UNICO, RENDA_PRAZO_CERTO). Tábua biométrica é o instrumento que mede a duração da vida humana (também conhecida como tábua de mortalidade) ou a probabilidade de entrada em invalidez e é um parâmetro utilizado para tarifar os planos de previdência complementar aberta. |
| `data[].society.products[].grantPeriodBenefit.interestRate` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Taxa de juros garantida utilizada para conversão em renda. Em % |
| `data[].society.products[].grantPeriodBenefit.updateIndex` | string | não |  | IPCA, IGP_M, INPC | Índice utilizado na atualização do prêmio e do capital segurado, caso critério de atualização por meio de índice:<br>1. IPCA (IBGE);<br>2. IGP-M (FGV);<br>3. INPC (IBGE). |
| `data[].society.products[].grantPeriodBenefit.reversalFinancialResults` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual de reversão de excedente financeiro na concessão. Em %. |
| `data[].society.products[].grantPeriodBenefit.investmentFunds` | array<object> | não | `minItems=0 maxItems=2147483647` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação ou de concessão. |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].name` | string | sim | `minLength=1 maxLength=80` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Nome Fantasia |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].maximumAdministrationFee` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Taxa Máxima de Administração - em % |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].typePerformanceFee` | string | não |  | DIRETAMENTE, INDIRETAMENTE | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Tipo de taxa de performance |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].maximumPerformanceFee` | string | não | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Taxa Máxima de Performance - em % |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].eligibilityRule` | boolean | não |  |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Regra de Elegibilidade |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].minimumContributionAmount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Valor Mínimo de Contribuição |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].minimumContributionValue` | number | não | `minimum=0 maximum=2147483647` |  | Valor Mínimo de Aporte de Portabilidade. Caso a Regra de Elegibilidade SIM.​ |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].minimumMathematicalProvisionAmount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Lista com as informações do(s) Fundo(s) de Investimento(s) disponíveis para o período de diferimento/acumulação, contemplando:<br>- Valor Mínimo do Saldo Provisão matemática |
| `data[].society.products[].grantPeriodBenefit.investmentFunds[].currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].costs` | object | sim |  |  | Custos |
| `data[].society.products[].costs.loadingAntecipated` | object | sim |  |  | Carregamento antecipado. |
| `data[].society.products[].costs.loadingAntecipated.minValue` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual mínimo de carregamento cobrada quando do pagamento do prêmio/ contribuição. Em %. |
| `data[].society.products[].costs.loadingAntecipated.maxValue` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual máximo de carregamento cobrada quando do pagamento do prêmio/ contribuição. Em %. |
| `data[].society.products[].costs.loadingLate` | object | sim |  |  | Carregamento postecipado. |
| `data[].society.products[].costs.loadingLate.minValue` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual mínimo de taxa de carregamento cobrado quando da efetivação de resgate ou portabilidade. |
| `data[].society.products[].costs.loadingLate.maxValue` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$\|^(-1.000000)$` |  | Percentual máximo de taxa de carregamento cobrado quando da efetivação de resgate ou portabilidade. |
| `data[].society.products[].minimumRequirement` | object | não |  |  | Requerimento mínimo do serviço contratado |
| `data[].society.products[].minimumRequirement.contractType` | string | não | `minLength=1 maxLength=30` | COLETIVO_AVERBADO, COLETIVO_INSTITUIDO, INDIVIDUAL | O tipo de serviço contratado. A considerar os domínios abaixo:<br>1. Coletivo Averbado;<br>2. Coletivo instituído;<br>3. Individual. |
| `data[].society.products[].minimumRequirement.participantQualified` | boolean | não |  |  | Indicação se o plano é destinado para participante qualificado. A considerar os domínios abaixo:<br>1. true<br>2. false |
| `data[].society.products[].minimumRequirement.contractingMinRequirement` | string | sim | `format=url minLength=1 maxLength=1024` |  | Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].targetAudience` | string | não | `minLength=1 maxLength=30` | PESSOA_NATURAL, PESSOA_JURIDICA | A considerar os domínios abaixo:<br>1. Pessoa Natural<br>2. Pessoa Jurídica |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /risk-coverages 400`

### Resposta 404: igual à de `GET /risk-coverages 404`

### Resposta 405: igual à de `GET /risk-coverages 405`

### Resposta 429: igual à de `GET /risk-coverages 429`

### Resposta 500: igual à de `GET /risk-coverages 500`

### Resposta 529: igual à de `GET /risk-coverages 529`

