# API Seguros - Open Finance Brasil — 2.1.0

Fonte: `conhecimento/openapi/insurances/2.1.0.yaml`

## Descrição geral

As APIs descritas neste documento são referentes a API de Seguros da fase OpenInsurance do Open Finance Brasil.

Servidores: https://api.banco.com.br/open-banking/opendata-insurance/v2, https://apih.banco.com.br/open-banking/opendata-insurance/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personals` | Conjunto de informações referentes a seguros pessoais de uma instituição |

## GET /personals

Método para obter a lista de todos os seguros pessoais de uma instituição

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de seguro(s) pessoais obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Conjunto de informações referente ao produto Seguros Pessoais. |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url minLength=0 maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link 'urlComplementaryList', deve ser array de objeto com a estrutura abaixo:<br>- 'name' com o valor contido no campo 'LegalEntityName' conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ ('RegistrationNumber') correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].society` | object | sim |  |  | Objeto que representa a empresa regulada pela SUSEP que oferta produtos definidos em OPIN. |
| `data[].society.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Sociedade Seguradora. |
| `data[].society.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].society.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca reportada pela sociedade seguradora participante do Open Finance. O conceito a que se refere a marca é em essência uma promessa das sociedades sob ela em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].society.products` | array<object> | sim | `minItems=1` |  | Lista de produtos de uma empresa. |
| `data[].society.products[].name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome comercial do produto, pelo qual é identificado nos canais de distribuição e atendimento da sociedade. |
| `data[].society.products[].code` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Código único a ser definido pela sociedade. |
| `data[].society.products[].category` | string | não |  | TRADICIONAL, MICROSSEGURO | Indicar a categoria do Produto<br>- Tradicional<br>- Microsseguro |
| `data[].society.products[].modality` | string | não |  | FUNERAL, PRESTAMISTA, VIAGEM, EDUCACIONAL, DOTAL, ACIDENTES_PESSOAIS, VIDA, PERDA_CERTIFICADO_HABILITACAO_VOO, DOENCAS_GRAVES_DOENCA_TERMINAL, DESEMPREGO_PERDA_RENDA, EVENTOS_ALEATORIOS, PECULIO, PENSAO_PRAZO_CERTO, PENSAO_MENORES_21, PENSAO_MENORES_24, PENSAO_CONJUGE_VITALICIA, PENSAO_CONJUGE_TEMPORARIA | - Funeral<br>- Prestamista (exceto Habitacional e Rural)<br>- Viagem<br>- Educacional<br>- Dotal (Misto e Puro)<br>- Acidentes Pessoais<br>- Vida<br>- Perda do Certificado de Habilitação de Voo – PCHV<br>- Doenças Graves ou Doença Terminal<br>- Desemprego/ Perda de Renda<br>- Eventos Aleatórios<br>- Pecúlio<br>- Pensão prazo certo<br>- Pensão menores 21 anos<br>- Pensão menores 24 anos<br>- Pensão cônjuge vitalícia<br>- Pensão cônjuge temporária |
| `data[].society.products[].coverages` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Informações referente a cobertura do seguro. |
| `data[].society.products[].coverages[].type` | string | não |  | ADIANTAMENTO_DOENCA_ESTAGIO_TERMINAL, AUXILIO_CESTA_BASICA, AUXILIO_FINANCEIRO_IMEDIATO, CANCELAMENTO_VIAGEM, CIRURGIA, COBERTURA_HERNIA, COBERTURA_LER_DORT, CUIDADOS_PROLONGADOS_ACIDENTE, DESEMPREGO_PERDA_RENDA, DESPESAS_EXTRA_INVALIDEZ_PERMANENTE_TOTAL_PARCIAL_ACIDENTE_DEI, DESPESAS_EXTRA_MORTE_DEM, DESPESAS_MEDICAS_HOSPITALARES_ODONTOLOGICAS, DESPESAS_MEDICAS_HOSPITALARES_ODONTOLOGICAS_BRASIL, DESPESAS_MEDICAS_HOSPITALARES_ODONTOLOGICAS_EXTERIOR, DIARIA_INCAPACIDADE_TOTAL_TEMPORARIA, DIARIA_INTERNACAO_HOSPITALAR, INTERNACAO_HOSPITALAR, DIARIAS_INCAPACIDADE_PECUNIARIA_DIP, DOENCA_CONGENITA_FILHOS_DCF, FRATURA_OSSEA, DOENCAS_TROPICAIS, INCAPACIDADE_TOTAL_OU_TEMPORARIA, INVALIDEZ_PERMANENTE_TOTAL_PARCIAL, INVALIDEZ_TOTAL_ACIDENTE, INVALIDEZ_PARCIAL_ACIDENTE, INVALIDEZ_FUNCIONAL_PERMANENTE_DOENCA, INVALIDEZ_LABORATIVA_DOENCA, MORTE, MORTE_ACIDENTAL, MORTE_CONJUGE, MORTE_FILHOS, MORTE_ADIATAMENTO_DOENCA_ESTAGIO_TERMINAL, PAGAMENTO_ANTECIPADO_ESPECIAL_DOENCA_PROFISSIONAL_PAED, PERDA_AUTONOMIA_PESSOAL, PERDA_INVOLUNTARIA_EMPREGO, QUEIMADURA_GRAVE, REGRESSO_ANTECIPADO_SANITARIO, RENDA_INCAPACIDADE_TEMPORARIA, RESCISAO_CONTRATUAL_CASO_MORTE_RCM, RESCISAO_TRABALHISTA, SERVICO_AUXILIO_FUNERAL, SOBREVIVENCIA, TRANSPLANTE_ORGAOS, TRASLADO, TRANSLADO_CORPO, VERBA_RESCISORIA, DOENCA_GRAVE, TRANSLADO_MEDICO, OUTROS | É o conjunto dos riscos cobertos elencados na apólice. (RESOLUÇÃO CNSP Nº 341/2016). Listagem de coberturas incluídas no produto que deve observar a relação discriminada de coberturas, conforme Tabela Tipo de Cobertura |
| `data[].society.products[].coverages[].typeAdditionalInfos` | array<string> | não | `minItems=0 maxItems=2147483647 item.maxLength=100` |  | Lista de textos para complementar informação relativa ao campo type, quando for selecionada a opção 'OUTROS'.<br>Restrição: Campo de preenchimento obrigatório se 'type' estiver preenchida a opção 'OUTROS' |
| `data[].society.products[].coverages[].attributes` | object | não |  |  | Informações referente as características da cobertura do seguro. |
| `data[].society.products[].coverages[].attributes.indemnityPaymentMethods` | array<string> | não | `minItems=0 maxItems=2147483647` | PAGAMENTO_CAPITAL_SEGURADO_VALOR_MONETARIO, REEMBOLSO_DESPESAS, PRESTACAO_SERVICOS | Listagem da forma de pagamento da indenização para cada combinação de modalidade/cobertura do produto. |
| `data[].society.products[].coverages[].attributes.indemnityPaymentFrequencies` | array<string> | não |  | INDENIZACAO_UNICA, DIARIA_OU_PARCELA | Listagem de tipos de frequência de pagamento de indenização para cada combinação de modalidade/cobertura do produto. |
| `data[].society.products[].coverages[].attributes.minValue` | object | sim |  |  | Listagem do valor mínimo de cobertura (Capital Segurado), diária ou parcela aceito pela sociedade para cada combinação de modalidade/cobertura do produto.<br>Conforme moeda. |
| `data[].society.products[].coverages[].attributes.minValue.amount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].coverages[].attributes.minValue.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.maxValue` | object | sim |  |  | Listagem do valor máximo de cobertura (Capital Segurado), diária ou parcela aceito pela sociedade para cada combinação de modalidade/cobertura do produto.<br>Conforme moeda. |
| `data[].society.products[].coverages[].attributes.maxValue.amount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].coverages[].attributes.maxValue.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.indemnifiablePeriods` | array<string> | sim | `minItems=0 maxItems=2147483647` | QUANTIDADE_DETERMINADA_DE_PARCELAS, ATE_FIM_CICLO_DETERMINADO | Listagem de período indenizável para cada combinação de modalidade/cobertura do produto. |
| `data[].society.products[].coverages[].attributes.maximumQtyIndemnifiableInstallments` | integer | sim | `minimum=0 maximum=2147483647` |  | Caso o período indenizável seja relacionado a parcelas, listagem de número máximo de parcelas indenizáveis para cada combinação de modalidade/ cobertura do produto. |
| `data[].society.products[].coverages[].attributes.gracePeriod` | object | sim |  |  | Período de Carência. |
| `data[].society.products[].coverages[].attributes.gracePeriod.amount` | integer | não | `format=int64 minimum=0 maximum=2147483647` |  | Informar o prazo de carência |
| `data[].society.products[].coverages[].attributes.gracePeriod.unit` | string | não |  | DIAS, MESES | Informar o critério de carência para a cobertura<br>- Dias<br>- Meses |
| `data[].society.products[].coverages[].attributes.gracePeriod.details` | string | não | `minLength=1 maxLength=500 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrições adicionais do período de carência. |
| `data[].society.products[].coverages[].attributes.differentiatedGracePeriod` | string | não | `minLength=1 maxLength=500 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para detalhamento de período de carência diferenciado, se houver. |
| `data[].society.products[].coverages[].attributes.deductibleDays` | integer | sim | `minimum=0 maximum=2147483647` |  | Listagem de franquia em dias para cada combinação de modalidade/cobertura do produto. |
| `data[].society.products[].coverages[].attributes.differentiatedDeductibleDays` | integer | não | `minimum=0 maximum=2147483647` |  | Detalhamento da franquia em dias diferentes para cada cobertura que exista alguma especificidade. Caso a seguradora não tenha essa diferenciação, não retornará nada no campo. |
| `data[].society.products[].coverages[].attributes.deductible` | object | sim |  |  | Listagem de franquia em reais para cada combinação de modalidade/cobertura do produto. |
| `data[].society.products[].coverages[].attributes.deductible.amount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Valor de dedução. |
| `data[].society.products[].coverages[].attributes.deductible.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.differentiatedDeductible` | object | não |  |  | Detalhamento da franquia em reais diferentes para cada cobertura que exista alguma especificidade.<br>Caso a seguradora não tenha essa diferenciação, não retornará nada no campo. |
| `data[].society.products[].coverages[].attributes.differentiatedDeductible.amount` | string | não | `minLength=1 maxLength=21 pattern=^(\d{1,16}\.\d{2,4})$` |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].coverages[].attributes.differentiatedDeductible.currency` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].society.products[].coverages[].attributes.excludedRisks` | array<string> | não |  | ATO_RECONHECIMENTO_PERIGOSO, ATO_ILICITO_DOLOSO_PRATICADO_SEGURADO, OPERACOES_GUERRA, FURACOES_CICLONES_TERREMOTOS, MATERIAL_NUCLEAR, DOENCAS_LESOES_PREEXISTENTES, EPIDEMIAS_PANDEMIAS, SUICIDIO, ATO_ILICITO_DOLOSO_PRATICADO_CONTROLADOR, OUTROS | Listagem para indicar quais serão o(s) risco(s) excluído(s) aplicável(is) à(s) cobertura(s). |
| `data[].society.products[].coverages[].attributes.excludedRisksURL` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].coverages[].attributes.allowApartPurchase` | boolean | não |  |  | Indicar se a cobertura pode ser contratada isoladamente ou não:<br>1. true<br>2. false |
| `data[].society.products[].assistanceTypes` | array<string> | não | `minItems=0 maxItems=2147483647` | ACOMPANHANTE_CASO_HOSPITALIZACAO_PROLONGADA, ARQUITETO_VIRTUAL, ASSESSORIA_FINANCEIRA, AUTOMOVEL, AUXILIO_NATALIDADE, AVALIACAO_CLINICA_PREVENTIVA, BOLSA_PROTEGIDA, CESTA_BASICA, CHECKUP_ODONTOLOGICO, CLUBE_VANTAGENS_BENEFICIOS, CONVALESCENCIA, DECESSO, DESCONTO_FARMACIAS_MEDICAMENTOS, DESPESAS_FARMACEUTICAS_VIAGEM, DIGITAL, EDUCACIONAL, EMPRESARIAL, ENCANADOR, ENTRETENIMENTO, EQUIPAMENTOS_MEDICOS, FIANCAS_DESPESAS_LEGAIS, FISIOTERAPIA, FUNERAL, HELP_LINE, HOSPEDAGEM_ACOMPANHANTE, INTERRUPCAO_VIAGEM, INVENTARIO, MAIS_VIDA, MAMAE_BEBE, MEDICA_ACIDENTE_DOENCA, MOTOCICLETA, MULHER, NUTRICIONISTA, ODONTOLOGICA, ORIENTACAO_FITNESS, ORIENTACAO_JURIDICA, ORIENTACAO_NUTRICIONAL, PERSONAL_FITNESS, ORIENTACAO_PSICOSSOCIAL_FAMILIAR, PERDA_ROUBO_CARTAO, PET, PRORROGACAO_ESTADIA, PROTECAO_DADOS, RECOLOCACAO_PROFISSIONAL, REDE_DESCONTO_NUTRICIONAL, RESIDENCIAL, RETORNO_MENORES_SEGURADO, SAQUE_COACAO, SAUDE_BEM_ESTAR, SEGUNDA_OPINIAO_MEDICA, SENIOR, SUSTENTAVEL_DESCARTE_ECOLOGICO, TELEMEDICINA, VIAGEM, VITIMA, OUTROS | Lista padronizada de tipo de assistências ofertadas vinculadas ao produto. Por exemplo, Funeral, Bicicleta, Assistência PET – Tabela padrão a ser consolidada com retorno das empresas com a relação de assistências, permitindo um campo ‘Outros’ para assistências não contempladas na tabela padronizada. |
| `data[].society.products[].assistanceTypesAdditionalInfos` | array<string> | não | `minItems=0 maxItems=2147483647` |  | Lista a ser preenchido pelas participantes quando houver 'Outros' no campo 'Tipo de Assistência' |
| `data[].society.products[].additionalServices` | array<string> | não | `minItems=0 maxItems=2147483647` | SORTEIO, SERVICOS_ASSISTENCIAS_COMPLEMENTARES_PAGO, SERVICOS_ASSISTENCIA_COMPLEMENTARES_GRATUITO, OUTROS | Lista dos serviços adicionais associado ao produto. |
| `data[].society.products[].termsAndConditions` | array<object> | sim | `minItems=1 maxItems=2147483647` |  | Termos e condições do produto Seguros. |
| `data[].society.products[].termsAndConditions[].susepProcessNumber` | string | sim | `minLength=2 maxLength=20 pattern=^(\d{5}\.\d{6}\/\d{4}-\d{2}$\|^\d{2}\.\d{6}\/\d{2}-\d{2}$\|^\d{3}-\d{5}\/\d{2}$\|^\d{5}\.\d{6}\/\d{2}-\d{2})$` |  | Sequência numérica utilizada para consulta dos processos eletrônicos na SUSEP, com caracteres especiais, conforme campo de consulta no site da SUSEP (XXXXX.XXXXXX/XXXX-XX)<br>Observação&#58; Mascaras da SUSEP – Serão permitidos todas as máscaras de Produtos. Limitar pelos códigos das Máscaras. |
| `data[].society.products[].termsAndConditions[].detail` | string | sim | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Representam as Condições Gerais, Condições Especiais e Condições ou Cláusulas Particulares de um mesmo produto. (Circular SUSEP 321/06). Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].globalCapital` | boolean | não |  |  | A considerar os seguintes domínios:<br>1. true<br>2. false |
| `data[].society.products[].terms` | array<string> | não | `minItems=0 maxItems=2147483647` | VITALICIA, TEMPORARIA_PRAZO_FIXO, TEMPORARIA_INTERMITENTE | Define o prazo do plano contratado<br>1. Vitalícia<br>2. Temporária - prazo fixo<br>3. Temporária – intermitente |
| `data[].society.products[].pmbacRemuneration` | object | não |  |  | Somente informado se Regime Financeiro for igual a Capitalização. |
| `data[].society.products[].pmbacRemuneration.interestRate` | string | não | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$` |  | Taxa de juros para capitalização da PMBaC |
| `data[].society.products[].pmbacRemuneration.updateIndexes` | array<string> | não |  | IPC-FGV, IGP-DI-FGV, IPCA-IBGE, IGPM-FGV, INPC-IBGE, TR, OUTROS | Índice utilizado na atualização da PMBaC:<br>1. IPC-FGV<br>2. IGP-DI-FGV<br>3. IPCA-IBGE<br>4. IGPM-FGV<br>5. INPC-IBGE<br>6. TR<br>7. OUTROS |
| `data[].society.products[].benefitRecalculation` | object | não |  |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].benefitRecalculation.criterias` | array<string> | sim | `minItems=0 maxItems=2147483647` | INDICE, VINCULADO_SALDO_DEVEDOR, VARIAVEL_ACORDO_CRITERIO_ESPECIFICO, NA | Campo sem descrição na API em OPIN. |
| `data[].society.products[].benefitRecalculation.updateIndexes` | array<string> | não |  | IPCA, IGP_M, INPC | Índice utilizado na atualização do prêmio/contribuição e do capital segurado/ benefício, caso critério de atualização por meio de índice |
| `data[].society.products[].ageAdjustment` | object | não |  |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].ageAdjustment.criterias` | array<string> | não | `minItems=0 maxItems=2147483647` | APOS_PERIODO_ANOS, CADA_PERIODO_ANOS, MUDANCA_FAIXA_ETARIA | Critério escolhido para reenquadramento etário<br>1. Após período em anos<br>2. A cada período em anos<br>3. Por mudança de faixa etária |
| `data[].society.products[].ageAdjustment.frequency` | integer | sim | `minimum=0 maximum=2147483647` |  | Período em anos, caso critério de reenquadramento após ou a cada período em anos. |
| `data[].society.products[].financialRegimes` | array<string> | não |  | REPARTICAO_SIMPLES, REPARTICAO_CAPITAIS, CAPITALIZACAO | Listagem de regime financeiro para cada combinação de modalidade/cobertura do produto indicando:<br>1. Repartição simples<br>2. Repartição Capitais Cobertura<br>3. Capitalização |
| `data[].society.products[].reclaim` | object | não |  |  | Somente informado se Regime Financeiro for igual a Capitalização. |
| `data[].society.products[].reclaim.table` | array<object> | não | `minItems=1 maxItems=2147483647` |  | Listagem de percentuais de resgate da PMBaC para cada conjunto de prazo aplicável e para cada combinação de modalidade/cobertura estruturados em regime de capitalização. |
| `data[].society.products[].reclaim.table[].initialMonthRange` | integer | sim | `minimum=0 maximum=12` |  | Mês inicial do range. |
| `data[].society.products[].reclaim.table[].finalMonthRange` | integer | sim | `minimum=0 maximum=12` |  | Mês final do range. |
| `data[].society.products[].reclaim.table[].percentage` | string | sim | `minLength=8 maxLength=9 pattern=^(\d{1}\.\d{6})$` |  | Percentual de faixa de resgate. |
| `data[].society.products[].reclaim.gracePeriod` | object | sim |  |  | Período de carência. |
| `data[].society.products[].reclaim.gracePeriod.amount` | integer | não | `format=int64 minimum=0 maximum=2147483647` |  | Informar o prazo de carência |
| `data[].society.products[].reclaim.gracePeriod.unit` | string | não |  | DIAS, MESES | Informar o critério de carência para a cobertura<br>- Dias<br>- Meses |
| `data[].society.products[].reclaim.details` | string | não | `minLength=1 maxLength=500 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Descrições adicionais do período de carência. |
| `data[].society.products[].reclaim.differenciatedPercentage` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto (possibilidade de incluir URL) |
| `data[].society.products[].otherGuaranteedValues` | array<string> | não |  | SALDAMENTO, BENEFICIO_PROLONGADO | 1. Saldamento<br>2. Benefício Prolongado |
| `data[].society.products[].allowPortability` | boolean | não |  |  | 1. true<br>2. false |
| `data[].society.products[].portabilityGraceTime` | object | não |  |  | Período de carência (Somente informado se Regime Financeiro for igual a Capitalização). |
| `data[].society.products[].portabilityGraceTime.amount` | integer | não | `format=int64 minimum=0 maximum=2147483647` |  | Informar o prazo de carência |
| `data[].society.products[].portabilityGraceTime.unit` | string | não |  | DIAS, MESES | Informar o critério de carência para a cobertura<br>- Dias<br>- Meses |
| `data[].society.products[].indemnityPaymentMethods` | array<string> | não |  | UNICO, SOB_FORMA_RENDA | Modalidade de pagamento da indenização, a considerar os domínios abaixo:<br>1. Único<br>2. Sob a forma de renda |
| `data[].society.products[].indemnityPaymentIncomes` | array<string> | não |  | CERTA, TEMPORARIA, TEMPORARIA_REVERSIVEL, TEMPORARIO_MINIMO_GARANTIDO, TEMPORARIA_REVERSIVEL_MINIMO_GARANTIDO, VITALICIA, VITALICIA_REVERSIVEL, VITALICIA_MINIMO_GARANTIDO, VITALICIA_REVERSIVEL_MINIMO_GARANTIDO | Tipo de renda ou pensão, caso modalidade de pagamento de indenização seja sob a forma de renda:<br>1. Certa<br>2. Temporária<br>3. Temporária reversível<br>4. Temporário com mínimo garantido<br>5. Temporária reversível com mínimo garantido<br>6. Vitalícia<br>7. Vitalícia reversível<br>8. Vitalícia com o mínimo garantido<br>9. Vitalícia reversível como mínimo garantido |
| `data[].society.products[].premiumPayment` | object | não |  |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].premiumPayment.paymentMethods` | array<string> | não | `minItems=1` | CARTAO_CREDITO, CARTAO_DEBITO, DEBITO_CONTA_CORRENTE, DEBITO_CONTA_POUPANCA, BOLETO_BANCARIO, PIX, CONSIGNACAO_FOLHA_PAGAMENTO, PONTOS_PROGRAMA_BENEFICIO, REGRA_PARCEIRO, TED_DOC, OUTROS | Meio de pagamento escolhido pelo segurado. A considerar os domínios abaixo:<br>1. Cartão de Crédito<br>2. Cartão de Débito<br>3. Débito em conta corrente<br>4. Débito em conta poupança<br>5. Boleto bancário<br>6. PIX<br>7. Consignação em Folha de Pagamento<br>8. Pontos de Programa de Benefício<br>9. Regra de Parceiro<br>10. TED e DOC<br>11. Outros |
| `data[].society.products[].premiumPayment.paymentMethodAdittionalInfo` | string | não | `maxLength=144 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo livre para preenchimento das informações adicionais referente ao "paymentMethod".<br>[Restrição] Obrigatório quando "paymentMethod" for igual 'OUTROS'. |
| `data[].society.products[].premiumPayment.frequencies` | array<string> | não | `minItems=1` | DIARIA, MENSAL, UNICA, ANUAL, TRIMESTRAL, SEMESTRAL, FRACIONADO, OUTRA | Periodicidade de pagamento do prêmio:<br>1. Diária<br>2. Mensal<br>3. Única<br>4. Anual<br>5. Trimestral<br>6. Semestral<br>7. Fracionado<br>8. Outra |
| `data[].society.products[].premiumPayment.contributionTax` | string | não | `minLength=1 maxLength=500 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Distribuição de frequência relativa aos valores referentes às taxas cobradas, nos termos do Anexo III. |
| `data[].society.products[].minimumRequirement` | object | não |  |  | Campo sem descrição na API em OPIN. |
| `data[].society.products[].minimumRequirement.contractType` | string | não |  | COLETIVO, INDIVIDUAL | A considerar os domínios abaixo:<br>1. Coletivo;<br>2. Individual |
| `data[].society.products[].minimumRequirement.contractingMinRequirement` | string | sim | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto (possibilidade de incluir URL) |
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
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 404

O recurso solicitado não existe ou não foi implementado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente a API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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

