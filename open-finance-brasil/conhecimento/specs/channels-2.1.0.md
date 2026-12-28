# API OpenData Channels do Open Finance Brasil — 2.1.0

Fonte: `conhecimento/openapi/channels/2.1.0.yaml`

## Descrição geral

A API descrita neste documento é referente as API Channels da fase OpenData do Open Finance Brasil.

Servidores: http://api.banco.com.br/open-banking/channels/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/banking-agents` | Obtém a lista de correspondentes bancários da instituição financeira. |
| GET | `/branches` | Obtém a lista de dependências próprias da instituição financeira. |
| GET | `/electronic-channels` | Obtém a lista de canais eletrônicos de atendimento da instituição financeira. |
| GET | `/phone-channels` | Obtém a lista de canais telefônicos de atendimento da instituição financeira. |
| GET | `/shared-automated-teller-machines` | Obtém a lista de terminais compartilhados de autoatendimento. |

## GET /banking-agents

Método para obter a lista de correspondentes bancários da instituição financeira.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de correspondentes bancários obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente aos correspondentes bancários da Instituição |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca selecionada pela Organização proprietário da dependência (titular). |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à marca, responsável pelo Correspondente Bancário no país. |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
| `data[].bankingAgents` | array<object> | não | `minItems=1` |  |  |
| `data[].bankingAgents[].identification` | object | sim |  |  | Lojas do correspondente bancário |
| `data[].bankingAgents[].identification.corporationName` | string | sim | `minLength=1 maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da loja do correspondente bancário |
| `data[].bankingAgents[].identification.groupName` | string | não | `minLength=1 maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do grupo do correspondente bancário |
| `data[].bankingAgents[].identification.isUnderestablishment` | boolean | sim |  |  | Indicador do Correspondente Bancário ser um Substabelecimento (são empresas  que foram contratadas por um correspondente bancário para prestar serviços. A empresa substabelecida é tratada como um correspondente do banco e tem praticamente os mesmos direitos e obrigações que possui o correspondente direto) |
| `data[].bankingAgents[].identification.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
| `data[].bankingAgents[].locations` | array<object> | sim | `minItems=1` |  | Relação de informações referentes as localizações do correspondente bancário |
| `data[].bankingAgents[].locations[].postalAddress` | object | sim |  |  | Informação referente ao endereço postal |
| `data[].bankingAgents[].locations[].postalAddress.address` | string | sim | `minLength=1 maxLength=150 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Deverá trazer toda a informação referente ao endereço da dependência informada: Tipo de logradouro + Nome do logradouro + Número do Logradouro (se não existir usar ' s/n') + complemento (se houver), como, p.ex.: 'R Diamatina, 59, bloco 35, fundos' 'Praça da Boa Vontade s/n' |
| `data[].bankingAgents[].locations[].postalAddress.additionalInfo` | string | não | `minLength=1 maxLength=30 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Alguns logradouros ainda necessitam ser especificados por meio de complemento |
| `data[].bankingAgents[].locations[].postalAddress.districtName` | string | sim | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Bairro é uma comunidade ou região localizada em uma cidade ou município de acordo com as suas subdivisões geográficas. p.ex: 'Paraíso' |
| `data[].bankingAgents[].locations[].postalAddress.townName` | string | sim | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Localidade: O nome da localidade corresponde à designação da cidade ou município no qual o endereço está localizado. p.ex. 'São Paulo' |
| `data[].bankingAgents[].locations[].postalAddress.ibgeCode` | string | não | `minLength=7 maxLength=7 pattern=^\d{7}$` |  | Código IBGE do município |
| `data[].bankingAgents[].locations[].postalAddress.countrySubDivision` | string | sim |  | AC, AL, AP, AM, BA, CE, DF, ES, GO, MA, MT, MS, MG, PA, PB, PR, PE, PI, RJ, RN, RS, RO, RR, SC, SP, SE, TO | Enumeração referente a cada sigla da unidade da federação que identifica o estado ou o distrito federal, no qual o endereço está localizado. p.ex. 'AC'. São consideradas apenas as siglas para os estados brasileiros |
| `data[].bankingAgents[].locations[].postalAddress.postCode` | string | sim | `minLength=8 maxLength=8 pattern=^\d{8}$` |  | Código de Endereçamento Postal |
| `data[].bankingAgents[].locations[].postalAddress.country` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do país |
| `data[].bankingAgents[].locations[].postalAddress.countryCode` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Código do país de acordo com a ISO 3166-1 alpha-3 |
| `data[].bankingAgents[].locations[].postalAddress.geographicCoordinates` | object | não |  |  | Informação referente a geolocalização informada. |
| `data[].bankingAgents[].locations[].postalAddress.geographicCoordinates.latitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,2}\.\d{1,9}$` |  | Informação da latitude referente a geolocalização informada. |
| `data[].bankingAgents[].locations[].postalAddress.geographicCoordinates.longitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,3}\.\d{1,8}$` |  | Informação da longitude referente a geolocalização informada. |
| `data[].bankingAgents[].locations[].availability` | object | não |  |  | Horário de funcionamento das operações |
| `data[].bankingAgents[].locations[].availability.standards` | array<object> | não |  |  | Lista disponibilidade padrão da dependência por dias da semana |
| `data[].bankingAgents[].locations[].availability.standards[].weekday` | string | sim |  | DOMINGO, SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO | Dia da semana de abertura |
| `data[].bankingAgents[].locations[].availability.standards[].openingTime` | string | não | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de abertura (UTC) |
| `data[].bankingAgents[].locations[].availability.standards[].closingTime` | string | não | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de fechamento (UTC) |
| `data[].bankingAgents[].locations[].availability.exception` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Em campo texto devem ser registradas todas as Exceções para o não atendimento |
| `data[].bankingAgents[].locations[].availability.isPublicAccessAllowed` | boolean | não |  |  | Indica se a instalação da Dependência tem acesso restrito a clientes |
| `data[].bankingAgents[].locations[].phones` | array<object> | não |  |  | Lista de telefones do agente bancária |
| `data[].bankingAgents[].locations[].phones[].type` | string | não |  | FIXO, MOVEL | Identificação do Tipo de telefone da dependência. p.ex.FIXO, MOVEL. |
| `data[].bankingAgents[].locations[].phones[].countryCallingCode` | string | não | `minLength=1 maxLength=4 pattern=^\d{1,4}$` |  | Número de DDI (Discagem Direta Internacional) para  telefone de acesso ao Canal - se houver. p.ex. '55' |
| `data[].bankingAgents[].locations[].phones[].areaCode` | string | não | `minLength=2 maxLength=2 pattern=^\d{2}$` |  | Número de DDD (Discagem Direta à Distância) do telefone da dependência - se houver. p.ex. '19' |
| `data[].bankingAgents[].locations[].phones[].number` | string | não | `minLength=8 maxLength=11 pattern=^([0-9]{8,11})$` |  | Número de telefone da dependência - se houver |
| `data[].bankingAgents[].services` | array<object> | sim | `minItems=1` |  | Traz a relação de serviços disponbilizados pelo Canal de Atendimento |
| `data[].bankingAgents[].services[].name` | string | sim |  | RECEPCAO_ENCAMINHAMENTO_PROPOSTAS_ABERTURA_CONTAS_DEPOSITOS_VISTA_PRAZO_POUPANCA_MANTIDOS_INSTITUICAO_CONTRATANTE, REALIZACAO_RECEBIMENTOS_PAGAMENTOS_TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO_CONTAS_DEPOSITOS_TITULARIDADE_CLIENTES_MANTIDAS_INSTITUICAO_CONTRATANTE, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA_OUTRAS_ATIVIDADES_DECORRENTES_EXECUCAO_CONTRATOS_CONVENIOS_PRESTACAO_SERVICOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO_CURSADAS_INTERMEDIO_INSTITUICAO_CONTRATANTE_SOLICITACAO_CLIENTES_USUARIOS, RECEPCAO_ENCAMINHAMENTO_PROPOSTAS_OPERACAO_CREDITO_ARRENDAMENTO_MERCANTIL_CONCESSAO_INSTITUICAO_CONTRATANTE, RECEBIMENTOS_PAGAMENTOS_RELACIONADOS_LETRAS_CAMBIO_ACEITE_INSTITUICAO_CONTRATANTE, RECEPCAO_ENCAMINHAMENTO_PROPOSTAS_FORNECIMENTO_CARTAO_CREDITO_RESPONSABILIDADE_INSTITUICAO_CONTRATANTE, REALIZACAO_OPERACOES_CAMBIO_RESPONSABILIDADE_INSTITUICAO_CONTRATANTE, OUTROS | Relação dos Nomes de serviços prestados pelo Correspondente |
| `data[].bankingAgents[].services[].code` | string | sim |  | RECEBE_ENCAMINHA_PROPOSTAS_ABERTURA_CONTAS, REALIZA_RECEBIMENTOS_PAGAMENTOS_TRANSFERENCIAS_ELETRONICAS, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA_EXECUCAO_CONTRATOS_CONVENIO, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO, RECEBE_ENCAMINHA_PROPOSTAS_CREDITO_ARRENDAMENTO_MERCANTIL, RECEBE_PAGAMENTOS_RELACIONADOS_LETRAS_CAMBIO_ACEITE_INSTITUICAO, RECEBE_ENCAMINHA_PROPOSTAS_FORNECIMENTO_CARTAO_CREDITO, REALIZA_OPERACOES_CAMBIO, OUTROS | > Relação dos Códigos relativos aos serviços prestados pelo Correspondente<br>* `RECEBE_ENCAMINHA_PROPOSTAS_ABERTURA_CONTAS` - Recepção e encaminhamento de propostas de abertura de contas<br>* `REALIZA_RECEBIMENTOS_PAGAMENTOS_TRANSFERENCIAS_ELETRONICAS` - Realização de recebimentos, pagamentos e transferências eletrônicas<br>* `RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA_EXECUCAO_CONTRATOS_CONVENIO` - Recebimentos e pagamentos de qualquer natureza<br>* `EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO` - Execução ativa e passiva de ordens de pagamento<br>* `RECEBE_ENCAMINHA_PROPOSTAS_CREDITO_ARRENDAMENTO_MERCANTIL` - Recepção e encaminhamento de propostas de operações de crédito e de arrendamento mercantil<br>* `RECEBE_PAGAMENTOS_RELACIONADOS_LETRAS_CAMBIO_ACEITE_INSTITUICAO` - Recebimento e pagamentos relacionados a letras de câmbio de aceite da instituição<br>* `RECEBE_ENCAMINHA_PROPOSTAS_FORNECIMENTO_CARTAO_CREDITO` - Recepção e encaminhamento de propostas de fornecimento de cartões de crédito<br>* `REALIZA_OPERACOES_CAMBIO` - Realização de operações de câmbio<br>* `OUTROS` - Outros |
| `data[].bankingAgents[].services[].additionalInfo` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo aberto para detalhamento |
| `data[].bankingAgents[].contractors` | array<object> | não | `minItems=1` |  | Relação de informações de um contratante do serviço de correspondente. |
| `data[].bankingAgents[].contractors[].name` | string | sim | `minLength=1 maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do contratante do serviço de correspondente |
| `data[].bankingAgents[].contractors[].cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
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
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 404

O recurso solicitado não existe ou não foi implementado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 405

O consumidor tentou acessar o recurso com um método não suportado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite de requisições concorrentes foi atingido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500

Ocorreu um erro no gateway da API ou no microsserviço.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 529

O site está sobrecarregado e a operação foi recusada, pois foi atingido o limite máximo de TPS global, neste momento.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta default

\-

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada |
| `meta.requestDateTime` | string | sim | `format=date-time minLength=20 maxLength=20 pattern=^[2-9]\d{3}-\d{2}-\d{2}T\d{2}:\d{2}:\d{2}Z$` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /branches

Método para obter a lista de dependências próprias da instituição financeira.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de dependências próprias obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente as dependências próprias da instituição. |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  |  |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição responsável pela dependência - o CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas os números do CNPJ, sem máscara |
| `data[].participant.urlComplementaryList` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços.<br>Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].identification` | object | sim |  |  | Identificação das dependência próprias |
| `data[].identification.type` | string | sim |  | AGENCIA, POSTO_ATENDIMENTO, POSTO_ATENDIMENTO_ELETRONICO, UNIDADE_ADMINISTRATIVA_DESMEMBRADA | > Tipo da dependência, segundo a regulamentação do Bacen,  na Resolução Nº 4072, de 26 de abril de 2012: Dependência de instituições financeiras e demais instituições, autorizadas a funcionar pelo Banco Central do Brasil, destinada à prática das atividades para as quais a instituição esteja regularmente habilitada.<br>* `AGENCIA`: Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória;<br>* `POSTO_ATENDIMENTO`: Posto de Atendimento é a dependência subordinada a agência  ou à sede da instituição financeira, destinada ao atendimento ao público no exercício de uma ou mais de suas atividades, podendo ser fixo ou móvel. Segundo Art.15. Os Postos de Atendimento Bancário (PAB), Postos Avançados de Atendimento (PAA), Postos de Atendimento Transitórios (PAT), Postos de Compra de Ouro (PCO), Postos de Atendimento Cooperativo (PAC), Postos de Atendimento de Microcrédito (PAM), Postos Bancários de Arrecadação e Pagamento (PAP) e os Postos de Câmbio atualmente em funcionamento serão considerados PA.<br>* `POSTO_ATENDIMENTO_ELETRONICO`: Posto de Atendimento Eletrônico é a dependência constituída por um ou mais terminais de autoatendimento, subordinada a agência ou à sede da instituição, destinada à prestação de serviços por meio eletrônico, podendo ser fixo ou móvel, permanente ou transitório<br>* `UNIDADE_ADMINISTRATIVA_DESMEMBRADA `: Unidade Administrativa Desmembrada (UAD) segundo a Resolução 4072 , BCB, 2012, no Art. 8º "... é dependência destinada à execução de atividades administrativas da instituição, vedado o atendimento ao público" |
| `data[].identification.code` | string | sim | `minLength=4 maxLength=4 pattern=^(\d{4})$` |  | Código identificador da dependência |
| `data[].identification.checkDigit` | string | sim | `minLength=1 maxLength=1 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Dígito verificador do código da dependência |
| `data[].identification.name` | string | sim | `minLength=1 maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da dependência |
| `data[].identification.relatedBranch` | string | não | `minLength=4 maxLength=4 pattern=^\d{4}$` |  | Código da agência vinculada ao Posto de Atendimento - se aplicável |
| `data[].identification.openingDate` | string | não | `minLength=10 maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de abertura da dependência (uma string com data conforme especificação RFC-3339. p.ex. 2014-03-19) |
| `data[].postalAddress` | object | sim |  |  | Informação referente ao endereço postal |
| `data[].postalAddress.address` | string | sim | `minLength=1 maxLength=150 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Deverá trazer toda a informação referente ao endereço da dependência informada: Tipo de logradouro + Nome do logradouro + Número do Logradouro (se não existir usar ' s/n') + complemento (se houver), como, p.ex.: 'R Diamatina, 59, bloco 35, fundos' 'Praça da Boa Vontade s/n' |
| `data[].postalAddress.additionalInfo` | string | não | `minLength=1 maxLength=30 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Alguns logradouros ainda necessitam ser especificados por meio de complemento |
| `data[].postalAddress.districtName` | string | sim | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Bairro é uma comunidade ou região localizada em uma cidade ou município de acordo com as suas subdivisões geográficas. p.ex: 'Paraíso' |
| `data[].postalAddress.townName` | string | sim | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Localidade: O nome da localidade corresponde à designação da cidade ou município no qual o endereço está localizado. p.ex. 'São Paulo' |
| `data[].postalAddress.ibgeCode` | string | não | `minLength=7 maxLength=7 pattern=^\d{7}$` |  | Código IBGE do município |
| `data[].postalAddress.countrySubDivision` | string | sim |  | AC, AL, AP, AM, BA, CE, DF, ES, GO, MA, MT, MS, MG, PA, PB, PR, PE, PI, RJ, RN, RS, RO, RR, SC, SP, SE, TO | Enumeração referente a cada sigla da unidade da federação que identifica o estado ou o distrito federal, no qual o endereço está localizado. p.ex. 'AC'. São consideradas apenas as siglas para os estados brasileiros |
| `data[].postalAddress.postCode` | string | sim | `minLength=8 maxLength=8 pattern=^\d{8}$` |  | Código de Endereçamento Postal |
| `data[].postalAddress.country` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do país |
| `data[].postalAddress.countryCode` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Código do país de acordo com a ISO 3166-1 alpha-3 |
| `data[].postalAddress.geographicCoordinates` | object | não |  |  | Informação referente a geolocalização informada. |
| `data[].postalAddress.geographicCoordinates.latitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,2}\.\d{1,9}$` |  | Informação da latitude referente a geolocalização informada. |
| `data[].postalAddress.geographicCoordinates.longitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,3}\.\d{1,8}$` |  | Informação da longitude referente a geolocalização informada. |
| `data[].availability` | object | sim |  |  | Horário de funcionamento das operações |
| `data[].availability.standards` | array<object> | sim | `minItems=1` |  | Lista disponibilidade padrão da depêndencia por dias da semana |
| `data[].availability.standards[].weekday` | string | sim |  | DOMINGO, SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO | Dia da semana de abertura da dependência bancária |
| `data[].availability.standards[].openingTime` | string | sim | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de abertura da dependência bancária (UTC) |
| `data[].availability.standards[].closingTime` | string | sim | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de fechamento da dependência bancária (UTC) |
| `data[].availability.exception` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Em campo texto devem ser registradas todas as Exceções para o não atendimento |
| `data[].availability.isPublicAccessAllowed` | boolean | não |  |  | Indica se a instalação da Dependência tem acesso restrito a clientes |
| `data[].phones` | array<object> | não | `minItems=1` |  | Lista de telefones da Dependência |
| `data[].phones[].type` | string | não |  | FIXO, MOVEL | Identificação do Tipo de telefone da dependência. p.ex.FIXO, MOVEL. |
| `data[].phones[].countryCallingCode` | string | não | `minLength=1 maxLength=4 pattern=^\d{1,4}$` |  | Número de DDI (Discagem Direta Internacional) para  telefone de acesso ao Canal - se houver. p.ex. '55' |
| `data[].phones[].areaCode` | string | não | `minLength=2 maxLength=2 pattern=^\d{2}$` |  | Número de DDD (Discagem Direta à Distância) do telefone da dependência - se houver. p.ex. '19' |
| `data[].phones[].number` | string | não | `minLength=8 maxLength=11 pattern=^([0-9]{8,11})$` |  | Número de telefone da dependência - se houver |
| `data[].services` | array<object> | sim | `minItems=1` |  | Traz a relação de serviços disponbilizados pelo Canal de Atendimento |
| `data[].services[].name` | string | sim |  | ABERTURA_CONTAS_DEPOSITOS_OU_PAGAMENTO_PRE_PAGA, SAQUE_MOEDA_EM_ESPECIE, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO_CONTAS_DEPOSITOS_OU_PAGAMENTO_TITULARIDADE_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_CONTAS_PAGAMENTOS, APLICACOES_RESGATES_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO_SOLICITACAO_CLIENTES_USUARIOS, DEPOSITOS_MOEDA_ESPECIE_CHEQUE, OPERACOES_CREDITO_BEM_COMO_OUTROS_SERVICOS_PRESTADOS_ACOMPANHAMENTO_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERACOES_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_BEM_COMO_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Nome dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].code` | string | sim |  | ABRE_CONTA_DEPOSITO_OU_PRE_PAGA, SAQUE_MOEDA_ESPECIE, RECEBE_PAGA_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_MOVIMENTA_CONTAS_DEPOSITOS_OU_PAGTO_TITULARES_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_PAGTOS, APLICA_RESGATA_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGTO, DEPOSITO_MOEDA_ESPECIE_CHEQUE, OPERA_CREDITO_OUTROS_SERVICOS_ACOMPANHA_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERA_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Código dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].additionalInfo` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Texto livre para complementar informação relativa ao Serviço disponível, quando for selecionada a opção 'OUTROS_PRODUTOS_SERVICOS' |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /banking-agents 400`

### Resposta 404: igual à de `GET /banking-agents 404`

### Resposta 405: igual à de `GET /banking-agents 405`

### Resposta 429: igual à de `GET /banking-agents 429`

### Resposta 500: igual à de `GET /banking-agents 500`

### Resposta 504: igual à de `GET /banking-agents 504`

### Resposta 529: igual à de `GET /banking-agents 529`

### Resposta default: igual à de `GET /banking-agents default`


## GET /electronic-channels

Método para obter a lista de canais eletrônicos de atendimento da instituição financeira.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de canais eletrônicos de atendimento obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente aos canais eletrônicos de atendimento da instituição |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca selecionada pela Organização proprietária da dependência (titular). |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca selecionada pela Organização proprietária da dependência (titular). |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
| `data[].participant.urlComplementaryList` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços.<br>Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].identification` | object | sim |  |  | Identificação dos canais eletrônicos para atendimento |
| `data[].identification.type` | string | sim |  | INTERNET_BANKING, MOBILE_BANKING, SAC, OUVIDORIA, CHAT, OUTROS | Tipo de canal de atendimento eletrônico |
| `data[].identification.additionalInfo` | string | não | `minLength=1 maxLength=300 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo de texto livre para descrever complementação de informações necessárias. De preenchimento obrigatório para  o tipo de canal de atendimento 'OUTROS'<br>Restrição: Preenchimento obrigatório para o tipo de canal de atendimento 'OUTROS' |
| `data[].identification.urls` | array<string> | sim | `minItems=1 item.maxLength=1024 item.pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URLs dos canais eletrônicos de atendimento |
| `data[].services` | array<object> | sim | `minItems=1` |  | Traz a relação de serviços disponbilizados pelo Canal de Atendimento |
| `data[].services[].name` | string | sim |  | ABERTURA_CONTAS_DEPOSITOS_OU_PAGAMENTO_PRE_PAGA, SAQUE_MOEDA_EM_ESPECIE, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO_CONTAS_DEPOSITOS_OU_PAGAMENTO_TITULARIDADE_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_CONTAS_PAGAMENTOS, APLICACOES_RESGATES_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO_SOLICITACAO_CLIENTES_USUARIOS, DEPOSITOS_MOEDA_ESPECIE_CHEQUE, OPERACOES_CREDITO_BEM_COMO_OUTROS_SERVICOS_PRESTADOS_ACOMPANHAMENTO_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERACOES_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_BEM_COMO_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Nome dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].code` | string | sim |  | ABRE_CONTA_DEPOSITO_OU_PRE_PAGA, SAQUE_MOEDA_ESPECIE, RECEBE_PAGA_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_MOVIMENTA_CONTAS_DEPOSITOS_OU_PAGTO_TITULARES_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_PAGTOS, APLICA_RESGATA_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGTO, DEPOSITO_MOEDA_ESPECIE_CHEQUE, OPERA_CREDITO_OUTROS_SERVICOS_ACOMPANHA_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERA_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Código dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].additionalInfo` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Texto livre para complementar informação relativa ao Serviço disponível, quando for selecionada a opção 'OUTROS_PRODUTOS_SERVICOS' |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /banking-agents 400`

### Resposta 404: igual à de `GET /banking-agents 404`

### Resposta 405: igual à de `GET /banking-agents 405`

### Resposta 429: igual à de `GET /banking-agents 429`

### Resposta 500: igual à de `GET /banking-agents 500`

### Resposta 504: igual à de `GET /banking-agents 504`

### Resposta 529: igual à de `GET /banking-agents 529`

### Resposta default: igual à de `GET /banking-agents default`


## GET /phone-channels

Método para obter a lista de canais telefônicos de atendimento da instituição financeira.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de canais telefônicos de atendimento obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente aos canais telefônicos de atendimento da instituição |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' utilizada está em definição pelos participantes. |
| `data[].participant.name` | string | sim | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à organização, responsável pelo Canal Telefônico. |
| `data[].participant.cnpjNumber` | string | sim | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
| `data[].participant.urlComplementaryList` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL do link que conterá a lista complementar com os nomes e CNPJs agrupados sob o mesmo cnpjNumber. Os contidos nessa lista possuem as mesmas características para produtos e serviços.<br>Endereço eletrônico de acesso ao canal. Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada.<br>Restrição: Será obrigatoriamente preenchido se houver lista complementar com os nomes e CNPJs a ser disponibilizada |
| `data[].identification` | object | sim |  |  | Identificação dos canais telefônicos de atendimento |
| `data[].identification.type` | string | sim |  | CENTRAL_TELEFONICA, SAC, OUVIDORIA, OUTROS | Tipo de canal telefônico de atendimento:<br>* `CENTRAL_TELEFONICA`<br>* `SAC`<br>* `OUVIDORIA`<br>* `OUTROS` |
| `data[].identification.additionalInfo` | string | não | `minLength=1 maxLength=300 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Campo de texto livre para descrever informações complementateres sobre canais telefônicos. De preenchimento obrigatório quando o tipo de canal de atendimento telefônico selecionado for "OUTROS" |
| `data[].identification.phones` | array<object> | não | `minItems=1` |  | Lista de telefones do Canal de Atendimento |
| `data[].identification.phones[].countryCallingCode` | string | não | `minLength=1 maxLength=4 pattern=^\d{1,4}$` |  | Número de DDI (Discagem Direta Internacional) para telefone de acesso ao Canal - se houver. |
| `data[].identification.phones[].areaCode` | string | não | `minLength=2 maxLength=2 pattern=^(\d{2})$` |  | Número de DDD (Discagem Direta à Distância) para telefone de acesso ao Canal - se houver. |
| `data[].identification.phones[].number` | string | sim | `minLength=8 maxLength=11 pattern=^([0-9]{8,11})$` |  | Número de telefone de acesso ao canal. |
| `data[].identification.phones[].additionalInfo` | string | não | `minLength=1 maxLength=300 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Informações adicionais referente ao canal telefônico de atendimento |
| `data[].services` | array<object> | sim | `minItems=1` |  | Traz a relação de serviços disponbilizados pelo Canal de Atendimento |
| `data[].services[].name` | string | sim |  | ABERTURA_CONTAS_DEPOSITOS_OU_PAGAMENTO_PRE_PAGA, SAQUE_MOEDA_EM_ESPECIE, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO_CONTAS_DEPOSITOS_OU_PAGAMENTO_TITULARIDADE_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_CONTAS_PAGAMENTOS, APLICACOES_RESGATES_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO_SOLICITACAO_CLIENTES_USUARIOS, DEPOSITOS_MOEDA_ESPECIE_CHEQUE, OPERACOES_CREDITO_BEM_COMO_OUTROS_SERVICOS_PRESTADOS_ACOMPANHAMENTO_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERACOES_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_BEM_COMO_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Nome dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].code` | string | sim |  | ABRE_CONTA_DEPOSITO_OU_PRE_PAGA, SAQUE_MOEDA_ESPECIE, RECEBE_PAGA_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_MOVIMENTA_CONTAS_DEPOSITOS_OU_PAGTO_TITULARES_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_PAGTOS, APLICA_RESGATA_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGTO, DEPOSITO_MOEDA_ESPECIE_CHEQUE, OPERA_CREDITO_OUTROS_SERVICOS_ACOMPANHA_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERA_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Código dos Serviços efetivamente prestados pelo Canal de Atendimento |
| `data[].services[].additionalInfo` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Texto livre para complementar informação relativa ao Serviço disponível, quando for selecionada a opção 'OUTROS_PRODUTOS_SERVICOS' |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /banking-agents 400`

### Resposta 404: igual à de `GET /banking-agents 404`

### Resposta 405: igual à de `GET /banking-agents 405`

### Resposta 429: igual à de `GET /banking-agents 429`

### Resposta 500: igual à de `GET /banking-agents 500`

### Resposta 504: igual à de `GET /banking-agents 504`

### Resposta 529: igual à de `GET /banking-agents 529`

### Resposta default: igual à de `GET /banking-agents default`


## GET /shared-automated-teller-machines

Método para obter a lista de terminais compartilhados de autoatendimento da instituição financeira.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Lista de terminais compartilhados de autoatendimento obtida com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações referente aos terminais compartilhados de autoatendimento da instituição |
| `data[].participant` | object | não |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da marca selecionada pela Organização |
| `data[].participant.name` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome da Instituição, pertencente à Marca. |
| `data[].participant.cnpjNumber` | string | não | `minLength=14 maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da instituição |
| `data[].participant.urlComplementaryList` | string | não | `minLength=1 maxLength=1024 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | URL de link para lista complementar com os nomes e CNPJs agrupados para o caso instituições ofertantes de produtos e serviços com as mesmas características. |
| `data[].identification` | object | não |  |  | Identificação dos terminais de autoatendimento compartilhados |
| `data[].identification.ownerName` | string | não | `minLength=1 maxLength=100 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do proprietário do terminal de Autoatendimento Compartilhado |
| `data[].postalAddress` | object | não |  |  | Informação referente ao endereço postal |
| `data[].postalAddress.address` | string | não | `minLength=1 maxLength=150 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Deverá trazer toda a informação referente ao endereço da dependência informada: Tipo de logradouro + Nome do logradouro + Número do Logradouro (se não existir usar ' s/n') + complemento (se houver), como, p.ex.: 'R Diamatina, 59, bloco 35, fundos' 'Praça da Boa Vontade s/n' |
| `data[].postalAddress.additionalInfo` | string | não | `minLength=1 maxLength=30 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Complemento |
| `data[].postalAddress.districtName` | string | não | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Bairro é uma comunidade ou região localizada em uma cidade ou município de acordo com as suas subdivisões geográficas. p.ex: 'Paraíso' |
| `data[].postalAddress.townName` | string | não | `minLength=1 maxLength=50 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Localidade: O nome da localidade corresponde à designação da cidade ou município no qual o endereço está localizado. p.ex. 'São Paulo' |
| `data[].postalAddress.ibgeCode` | string | não | `minLength=7 maxLength=7 pattern=\d{7}` |  | Código IBGE do município |
| `data[].postalAddress.countrySubDivision` | string | não |  | AC, AL, AP, AM, BA, CE, DF, ES, GO, MA, MT, MS, MG, PA, PB, PR, PE, PI, RJ, RN, RS, RO, RR, SC, SP, SE, TO | Enumeração referente a cada sigla da unidade da federação que identifica o estado ou o distrito federal, no qual o endereço está localizado. p.ex. 'AC'. São consideradas apenas as siglas para os estados brasileiros |
| `data[].postalAddress.postCode` | string | não | `minLength=8 maxLength=8 pattern=^\d{8}$` |  | Código de Endereçamento Postal |
| `data[].postalAddress.country` | string | não | `minLength=1 maxLength=80 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Nome do país |
| `data[].postalAddress.countryCode` | string | não | `minLength=3 maxLength=3 pattern=^([A-Z]{3})$` |  | Código do país de acordo com a ISO 3166-1 alpha-3 |
| `data[].postalAddress.geographicCoordinates` | object | não |  |  | Informação referente a geolocalização informada. |
| `data[].postalAddress.geographicCoordinates.latitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,2}\.\d{1,9}$` |  | Informação da latitude referente a geolocalização informada. |
| `data[].postalAddress.geographicCoordinates.longitude` | string | não | `minLength=4 maxLength=13 pattern=^-?\d{1,3}\.\d{1,8}$` |  | Informação da longitude referente a geolocalização informada. |
| `data[].availability` | object | não |  |  | Horário de funcionamento das operações |
| `data[].availability.standards` | array<object> | não |  |  | Lista disponibilidade padrão dos terminais de autoatendimento compartilhados por dias da semana |
| `data[].availability.standards[].weekday` | string | não |  | DOMINGO, SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO | Dia da semana de abertura |
| `data[].availability.standards[].openingTime` | string | não | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de abertura (UTC) |
| `data[].availability.standards[].closingTime` | string | não | `maxLength=13 pattern=^(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Horário de fechamento (UTC) |
| `data[].availability.exception` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Em campo texto devem ser registradas todas as Exceções para o não atendimento |
| `data[].availability.isPublicAccessAllowed` | boolean | não |  |  | Indica se o terminal de autoatendimento compartilhado tem acesso restrito a clientes |
| `data[].services` | array<object> | não |  |  | Traz a relação de serviços disponibilizados pelo Canal de Atendimento |
| `data[].services[].name` | string | não |  | ABERTURA_CONTAS_DEPOSITOS_OU_PAGAMENTO_PRE_PAGA, SAQUE_MOEDA_EM_ESPECIE, RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO, CONTAS_DEPOSITOS_OU_PAGAMENTO_TITULARIDADE_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS_E_CONTAS, PAGAMENTOS, APLICACOES_RESGATES_INVESTIMENTOS, EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO_SOLICITACAO, CLIENTES_USUARIOS, DEPOSITOS_MOEDA_ESPECIE_CHEQUE, OPERACOES_CREDITO_BEM_COMO_OUTROS_SERVICOS_PRESTADOS_ACOMPANHAMENTO_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERACOES_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDA_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDA_CHEQUE_CHEQUE_VIAGEM_BEM_COMO_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDA_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Nome dos Serviços efetivamente prestados pelo Terminal de Autoatendimento Compartilhado informado |
| `data[].services[].code` | string | não |  | ABRE_CONTA_DEPOSITO_OU_PRE_PAGA, SAQUE_MOEDA_ESPECIE, RECEBE_PAGA_QUALQUER_NATUREZA, TRANSFERENCIAS_ELETRONICAS_MOVIMENTA_CONTAS_DEPOSITOS_OU_PAGA_TITULARES_CLIENTES, CONSULTA_SALDOS_EXTRATOS_CONTAS_DEPOSITOS, PAGAMENTOS, APLICA_RESGATA_INVESTIMENTOS, EXECUTA_ATIVA_PASSIVA_ORDENS_PAGAMENTO, DEPOSITA_MOEDA_ESPECIE_CHEQUE, OPERA_CREDITO_OUTROS_SERVICOS_ACOMPANHA_OPERACAO, CARTAO_CREDITO, SEGUROS, OPERA_ARRENDAMENTO_MERCANTIL, ABERTURA_CONTA_PAGAMENTO_POS_PAGA, COMPRA_VENDE_MOEDA_ESTRANGEIRA_ESPECIE, COMPRA_VENDE_CHEQUE_CHEQUE_VIAGEM_CARGA_MOEDA_ESTRANGEIRA_CARTAO_PRE_PAGO, COMPRA_VENDE_OURO, OUTROS_PRODUTOS_SERVICOS, CANCELAMENTO, INFORMACOES, RECLAMACOES | Código dos Serviços efetivamente prestados pelo Terminal de Autoatendimento Compartilhado informado |
| `data[].services[].additionalInfo` | string | não | `minLength=1 maxLength=2000 pattern=^(?!\s)[\w\W\s]*[^\s]$` |  | Texto livre para complementar informação relativa ao Serviço disponível, quando for preenchida a opção 'OUTROS_PRODUTOS_SERVICOS' |
| `links` | object | sim |  |  | Referências para outros recursos da API requisitada |
| `links.self` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página atualmente requisitada |
| `links.first` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da primeira página de registros |
| `links.prev` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da página anterior de registros |
| `links.next` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da próxima página de registros |
| `links.last` | string | não | `format=url minLength=5 maxLength=2000` |  | URL da última página de registros |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada |
| `meta.totalRecords` | integer | sim |  |  | Total de registros encontrados |
| `meta.totalPages` | integer | sim |  |  | Total de páginas para os registros encontrados |

### Resposta 400: igual à de `GET /banking-agents 400`

### Resposta 404: igual à de `GET /banking-agents 404`

### Resposta 405: igual à de `GET /banking-agents 405`

### Resposta 429: igual à de `GET /banking-agents 429`

### Resposta 500: igual à de `GET /banking-agents 500`

### Resposta 504: igual à de `GET /banking-agents 504`

### Resposta 529: igual à de `GET /banking-agents 529`

### Resposta default: igual à de `GET /banking-agents default`

