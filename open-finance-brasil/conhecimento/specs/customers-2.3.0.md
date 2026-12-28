# API Customers - Open Finance Brasil — 2.3.0

Fonte: `conhecimento/openapi/customers/2.3.0.yaml`

## Descrição geral

API de dados cadastrais de clientes do Open Finance Brasil – Fase 2.
API que retorna os dados cadastrais de clientes e de seus representantes, incluindo dados de identificação, de qualificação financeira, informações sobre representantes cadastrados e sobre o relacionamento financeiro do cliente com a instituição transmissora dos dados.\
Possui segregação entre pessoa natural e pessoa jurídica.\
Requer consentimento do cliente para todos os `endpoints` .

# Orientações
A `Role`  do diretório de participantes relacionada à presente API é a `DADOS`.\
Para todos os `endpoints` desta API é previsto o envio de um `token` através do header `Authorization`.\
Este token deverá estar relacionado ao consentimento (`consentId`) mantido na instituição transmissora dos dados, o qual permitirá a pesquisa e retorno, na API em questão, dos 
dados relacionados ao `consentId` específico relacionado.\
Os dados serão devolvidos na consulta desde que o `consentId` relacionado corresponda a um consentimento válido e com o status `AUTHORISED`.\
É também necessário que o recurso em questão (conta, contrato, etc) esteja disponível na instituição transmissora (ou seja, sem boqueios de qualquer natureza e com todas as autorizações/consentimentos já autorizados).\
Além disso as `permissions` necessárias deverão ter sido solicitadas quando da criação do consentimento relacionado (`consentId`).\
Relacionamos a seguir as `permissions` necessárias para a consulta de dados em cada `endpoint` da presente API.

## Permissions necessárias para a API Customers

Para cada um dos paths desta API, além dos escopos (`scopes`) indicados existem `permissions` que deverão ser observadas:

### `/personal/identifications`
  - permissions:
    - GET: **CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ**
### `/personal/qualifications`
  - permissions: **CUSTOMERS_PERSONAL_ADITTIONALINFO_READ**
### `/personal/financial-relations`
  - permissions:
    - GET: **CUSTOMERS_PERSONAL_ADITTIONALINFO_READ**
### `/business/identifications`
  - permissions:
    - GET: **CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ**
### `/business/qualifications`
  - permissions:
    - GET: **CUSTOMERS_BUSINESS_ADITTIONALINFO_READ**
### `/business/financial-relations`
  - permissions:
    - GET: **CUSTOMERS_BUSINESS_ADITTIONALINFO_READ**

Servidores: https://api.banco.com.br/open-banking/customers/v2, https://apih.banco.com.br/open-banking/customers/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/personal/identifications` | Obtém os registros de identificação da pessoa natural. |
| GET | `/personal/qualifications` | Obtém os registros de qualificação da pessoa natural. |
| GET | `/personal/financial-relations` | Obtém os registros de relacionamentos com a instituição financeira e de representantes da pessoa natural. |
| GET | `/business/identifications` | Obtém os registros de identificação da pessoa jurídica. |
| GET | `/business/qualifications` | Obtém os registros de qualificação da pessoa jurídica. |
| GET | `/business/financial-relations` | Obtém os registros de relacionamentos com a instituição financeira e de representantes da pessoa jurídica. |

## GET /personal/identifications

Método para obter os registros de identificação da pessoa natural mantidos na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados sobre identificação pessoa física.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações relativas a Identificação ou seja a ação e o efeito de identificar de forma única a pessoa natural através de seus dados cadastrais. |
| `data[].updateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data[].personalId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Um identificador único e imutável usado para identificar o recurso cliente pessoa natural. Este identificador não tem significado para o cliente que deu o consentimento |
| `data[].brandName` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].civilName` | string | sim | `maxLength=70 pattern=^[\w\W]*$` |  | Nome civil completo da pessoa natural (Direito fundamental da pessoa, o nome civil é aquele atribuído à pessoa natural desde o registro de seu nascimento, com o qual será identificada por toda a sua vida, bem como após a sua morte).<br>Caso o nome civil informado exceda o limite de 70 caracteres, devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários (reduzindo-os às respectivas iniciais, seguidas de ponto), até que o nome se ajuste ao limite definido.<br>Persistindo excesso após a abreviação de todos os intermediários, aplicar truncamento simples ao final do campo para respeitar o limite máximo. Não utilizar reticências. |
| `data[].socialName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome social da pessoa natural, se houver. (aquele pelo qual travestis e transexuais se reconhecem, bem como são identificados por sua comunidade e em seu meio social, conforme Decreto Local) |
| `data[].birthDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de nascimento, conforme especificação RFC-3339 |
| `data[].maritalStatusCode` | string | não |  | SOLTEIRO, CASADO, VIUVO, SEPARADO_JUDICIALMENTE, DIVORCIADO, UNIAO_ESTAVEL, OUTRO | Estado marital do cliente. |
| `data[].maritalStatusAdditionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Campo livre para complementar a informação relativa ao estado marital.<br>[Restrição] Preenchimento obrigatório quando selecionado o tipo 'OUTRO'. |
| `data[].sex` | string | não |  | FEMININO, MASCULINO, OUTRO | "Conjunto de características anatomofisiológicas que distinguem o homem e a mulher: Sexo masculino; sexo feminino".<br>No caso de não ser feminino nem masculino é classificado como 'OUTRO' |
| `data[].companiesCnpj` | array<string> | sim | `minItems=1 item.maxLength=14 item.pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Representação alfanumérica completa do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica de inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].documents` | object | sim |  |  | Objeto agrupador de informações relativas a Documentos da pessoa natural |
| `data[].documents.cpfNumber` | string | não | `maxLength=11 pattern=^\d{11}$` |  | Número completo do CPF.<br>Atributo que corresponde às informações mínimas exigidas pela Regulamentação em vigor.<br>O CPF é o Cadastro de Pessoa natural. Ele é um documento feito pela Receita Federal e serve para identificar os contribuintes. O CPF é uma numeração com 11 dígitos, que só mudam por decisão judicial. O documento é emitido pela receita federal.<br>[Restrição] Preenchimento obrigatório quando não for informado o passport. |
| `data[].documents.passport` | object | não |  |  | Documento concedido aos viajantes por uma autoridade administrativa nacional a fim de certificar sua identidade perante autoridades estrangeiras.<br>[Restrição] Aplicável somente à Pessoa natural residente no exterior desobrigada de inscrição no CPF.<br>[Restrição] Preenchimento obrigatório quando não for informado o cpfNumber. |
| `data[].documents.passport.number` | string | sim | `maxLength=20 pattern=^[\w\W]*$` |  | Número do Passaporte. |
| `data[].documents.passport.country` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Pais de emissão do passaporte. Código do pais de acordo com o código 'alpha3' do ISO-3166. |
| `data[].documents.passport.expirationDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data vigência do Passaporte, conforme especificação RFC-3339. |
| `data[].documents.passport.issueDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de emissão do passaporte, conforme especificação RFC-3339. |
| `data[].otherDocuments` | array<object> | não | `minItems=1` |  | Relação dos demais documentos |
| `data[].otherDocuments[].type` | string | sim |  | CNH, RG, NIF, RNE, OUTROS | Relação dos Códigos dos demais documentos pessoa natural. |
| `data[].otherDocuments[].typeAdditionalInfo` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo livre de preenchimento obrigatório se selecionada a opção OUTROS tipos de documentos |
| `data[].otherDocuments[].number` | string | sim | `maxLength=40 pattern=[\w\W\s]*` |  | Identificação/Número do documento informado |
| `data[].otherDocuments[].checkDigit` | string | não | `maxLength=2 pattern=[\w\W\s]*` |  | Dígito verificador do documento informado. De preenchimento obrigatório se o documento informado tiver dígito verificador |
| `data[].otherDocuments[].additionalInfo` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Para documentos em que se aplique o uso do local de emissão o mesmo deve ser enviado mandatoriamente, com a informação de órgão e UF. Exemplo: RG, local de emissão: SSP/RS.<br>[Restrição] Obrigatório quando o Local de Emissão do Documento for relevante. |
| `data[].otherDocuments[].expirationDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de validade do documento informado, conforme especificação RFC-3339. |
| `data[].hasBrazilianNationality` | boolean | sim |  |  | Informa se o Cliente tem nacionalidade brasileira. |
| `data[].nationality` | array<object> | não | `minItems=1` |  | Objeto que agrupa informações relativas à nacionalidade da Pessoa Natural |
| `data[].nationality[].otherNationalitiesInfo` | string | sim | `maxLength=40 pattern=^\S[\s\S]*$` |  | Campo de preenchimento obrigatório caso o cliente não possua nacionalidade brasileira. Preencher indicando todas suas demais nacionalidades utilizando o código de pais de acordo com o código alpha3 do ISO-3166.p.ex.'CAN' |
| `data[].nationality[].documents` | array<object> | sim |  |  | Lista que traz relação de documentos complementares de pessoas com nacionalidade diferente de brasileira |
| `data[].nationality[].documents[].type` | string | sim | `maxLength=10 pattern=[\w\W\s]*` |  | Tipo de documento. Campo livre, de preenchimento obrigatório quando a nacionalidade for diferente de brasileira. Informar tipo e número do documento, além da, vigência e demais informações complementares para se identificar o documento de pessoa estrangeira |
| `data[].nationality[].documents[].number` | string | sim | `maxLength=40 pattern=[\w\W\s]*` |  | Número de identificação do documento. Campo livre, de preenchimento obrigatório quando a nacionalidade for diferente de brasileira. Informar o número do documento e demais informações complementares para se identificar o documento de pessoa estrangeira |
| `data[].nationality[].documents[].expirationDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de validade do documento informado, conforme especificação RFC-3339. |
| `data[].nationality[].documents[].issueDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de emissão do documento, conforme especificação RFC-3339. |
| `data[].nationality[].documents[].country` | string | não | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do país. |
| `data[].nationality[].documents[].additionalInfo` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Campo livre de preenchimento quando necessário. |
| `data[].filiation` | array<object> | não | `minItems=1` |  |  |
| `data[].filiation[].type` | string | sim |  | MAE, PAI | Tipo de filiação. |
| `data[].filiation[].civilName` | string | sim | `maxLength=70 pattern=^[\w\W]*$` |  | Nome civil completo da pessoa natural (Direito fundamental da pessoa, o nome civil é aquele atribuído à pessoa natural desde o registro de seu nascimento, com o qual será identificada por toda a sua vida, bem como após a sua morte).<br>Caso o nome civil informado exceda o limite de 70 caracteres, devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários (reduzindo-os às respectivas iniciais, seguidas de ponto), até que o nome se ajuste ao limite definido.<br>Persistindo excesso após a abreviação de todos os intermediários, aplicar truncamento simples ao final do campo para respeitar o limite máximo. Não utilizar reticências. |
| `data[].filiation[].socialName` | string | não | `maxLength=70 pattern=^[\w\W]*$` |  | Nome social da pessoa natural, se houver.<br>(aquele pelo qual travestis e transexuais se reconhecem,<br>bem como são identificados por sua comunidade e em seu meio social, conforme Decreto Local). |
| `data[].contacts` | object | sim |  |  | Conjunto de informações referentes às formas para contatar o cliente.<br>Os dados deste campo são de envio obrigatório. Só não devem ser enviados caso a instituição não os possua. |
| `data[].contacts.postalAddresses` | array<object> | sim | `minItems=0` |  | Lista de endereços da pessoa natural |
| `data[].contacts.postalAddresses[].isMain` | boolean | sim |  |  | Indica se o endereço informado é o principal. |
| `data[].contacts.postalAddresses[].address` | string | sim | `maxLength=150 pattern=[\w\W\s]*` |  | Corresponde ao endereço residencial do cliente. |
| `data[].contacts.postalAddresses[].additionalInfo` | string | não | `maxLength=30 pattern=[\w\W\s]*` |  | Alguns logradouros ainda necessitam ser especificados por meio de complemento. |
| `data[].contacts.postalAddresses[].districtName` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Bairro é uma comunidade ou região localizada em uma cidade ou município de acordo com as suas subdivisões geográficas.<br>[Restrição] De preenchimento obrigatório, se houver. |
| `data[].contacts.postalAddresses[].townName` | string | sim | `maxLength=50 pattern=[\w\W\s]*` |  | Localidade: O nome da localidade corresponde à designação da cidade ou município no qual o endereço está localizado. |
| `data[].contacts.postalAddresses[].ibgeTownCode` | string | não | `maxLength=7 pattern=\d{7}$` |  | Código IBGE de Município. A Tabela de Códigos de Municípios do IBGE apresenta a lista dos municípios brasileiros associados a um código composto de 7 dígitos, sendo os dois primeiros referentes ao código da Unidade da Federação. |
| `data[].contacts.postalAddresses[].countrySubDivision` | string | não |  | AC, AL, AP, AM, BA, CE, DF, ES, GO, MA, MT, MS, MG, PA, PB, PR, PE, PI, RJ, RN, RS, RO, RR, SC, SP, SE, TO | Enumeração referente a cada sigla da unidade da federação que identifica o estado ou o distrito federal, no qual o endereço está localizado. p.ex. 'AC'. São consideradas apenas as siglas para os estados brasileiros |
| `data[].contacts.postalAddresses[].postCode` | string | sim | `maxLength=8 pattern=^\d{8}$` |  | Código de Endereçamento Postal: Composto por um conjunto numérico de oito dígitos, o objetivo principal do CEP é orientar e acelerar o encaminhamento, o tratamento e a entrega de objetos postados nos Correios, por meio da sua atribuição a localidades, logradouros, unidades dos Correios, serviços, órgãos públicos, empresas e edifícios. p.ex. '01311000'. |
| `data[].contacts.postalAddresses[].country` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do país |
| `data[].contacts.postalAddresses[].countryCode` | string | não | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código do país de acordo com o código alpha3 do ISO-3166. |
| `data[].contacts.postalAddresses[].geographicCoordinates` | object | não |  |  | Conjunto de informações, que correspondem aos valores das coordenadas geográficas em graus decimais, no Sistema de referência WGS84 |
| `data[].contacts.postalAddresses[].geographicCoordinates.latitude` | string | sim | `maxLength=13 pattern=^-?\d{1,2}\.\d{1,9}$` |  | Informação da Latitude referente a geolocalização informada. Entre -90 e 90.p.ex. '-23.5475000'. (2 casas antes da vírgula, 11 posições) |
| `data[].contacts.postalAddresses[].geographicCoordinates.longitude` | string | sim | `maxLength=13 pattern=^-?\d{1,3}\.\d{1,8}$` |  | Informação da Longitude referente a geolocalização informada. Entre -180 e 180. p.ex '-46.6361100'. (3 casas antes da vírgula, 11 posições) |
| `data[].contacts.phones` | array<object> | sim | `minItems=0` |  | Lista com telefones de contato da pessoa natural |
| `data[].contacts.phones[].isMain` | boolean | sim |  |  | Indica se o telefone informado é o principal |
| `data[].contacts.phones[].type` | string | sim |  | FIXO, MOVEL, OUTRO | Identificação do Tipo de telefone do cliente. |
| `data[].contacts.phones[].additionalInfo` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Informação complementar relativa ao tipo de telefone selecionado. [Restrição] De preenchimento obrigatório quando selecionado o tipo 'OUTRO'. |
| `data[].contacts.phones[].countryCallingCode` | string | não | `maxLength=4 pattern=^\d{1,4}$` |  | Número de DDI (Discagem Direta Internacional) para telefone de acesso ao Cliente - se houver<br>[Restrição] O preenchimento é obrigatório quando for diferente de 55. |
| `data[].contacts.phones[].areaCode` | string | sim | `minLength=2 maxLength=3 pattern=^(\d{2,3})$` |  | Número de DDD (Discagem Direta à Distância) do telefone do cliente - se houver |
| `data[].contacts.phones[].number` | string | sim | `maxLength=13 pattern=^([0-9]{6,13})$` |  | Número de telefone do cliente |
| `data[].contacts.phones[].phoneExtension` | string | não | `maxLength=5 pattern=^\d{1,5}$` |  | Número do ramal. De preenchimento obrigatório se fizer parte da identificação do número do telefone informado |
| `data[].contacts.emails` | array<object> | sim | `minItems=0` |  | Lista e-mails de contato |
| `data[].contacts.emails[].isMain` | boolean | sim |  |  | Indica se o email informado é o principal |
| `data[].contacts.emails[].email` | string | sim | `format=email maxLength=320` |  | Endereço de email |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 401

Cabeçalho de autenticação ausente/inválido ou token inválido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 403

O token tem escopo incorreto ou uma política de segurança foi violada

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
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
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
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
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 406

A solicitação continha um cabeçalho Accept diferente dos tipos de mídia permitidos ou um conjunto de caracteres diferente de UTF-8

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 422

A sintaxe da requisição esta correta, mas não foi possível processar as instruções presentes.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 423

Locked

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 429

A operação foi recusada, pois muitas solicitações foram feitas dentro de um determinado período ou o limite global de requisições concorrentes foi atingido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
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
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 504

GATEWAY TIMEOUT - A requisição não foi atendida dentro do tempo limite estabelecido

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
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

### Resposta default

Erro inesperado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /personal/qualifications

Método para obter os registros de qualificação da pessoa natural mantidos na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados sobre qualificação da pessoa física

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de informações relativas ao processo de qualificação. Considera-se qualificação as informações que permitam as instituições apreciar, avaliar, caracterizar e classificar o cliente com a finalidade de conhecer o seu perfil de risco e sua capacidade econômico-financeira |
| `data.updateDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data.companyCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Representação alfanumérica completa do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data.occupationCode` | string | não |  | RECEITA_FEDERAL, CBO, OUTRO | Traz a relação dos códigos relativos à ocupação. |
| `data.occupationDescription` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Campo de livre preenchimento para informar o código da ocupação ou um descritivo da ocupação. Ao preencher o campo atentar para o seguintes pontos:<br>- Quando selecionada a opção `occupationCode` `RECEITA_FEDERAL` ou `CBO`, informar o código desta lista padronizada;<br>- Se selecionada `occupationCode` `OUTRO`, informar o descritivo da ocupação quando a IF não segue a lista padronizada da Receita Federal e nem da CBO;<br>- No envio do código padronizado da Receita Federal e CBO, informar somente o código conforme consta nas listas correspondentes.<br>[Restrição] Este campo é de envio obrigatório quando o campo `/data/occupationCode` for enviado. |
| `data.informedIncome` | object | não |  |  |  |
| `data.informedIncome.frequency` | string | sim |  | DIARIA, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, SEMESTRAL, ANUAL, OUTROS | Traz a frequência ou período da renda informada. |
| `data.informedIncome.amount` | object | sim |  |  | Valor total da renda informada |
| `data.informedIncome.amount.amount` | string | sim | `minLength=4 maxLength=20 pattern=^\d{1,15}\.\d{2,4}$` |  | Valor total da renda informada. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>Renda primária indica os montantes a pagar ou a receber em troca do uso temporário de recursos financeiros, trabalho ou ativos não financeiros não produzidos, a saber, remuneração de trabalhadores, renda de investimentos e demais rendas primárias.<br>Fazem parte da primeira a remuneração do trabalho assalariado (salários e ordenados); da segunda, renda de investimento direto, renda de investimento em carteira, renda de outros investimentos e renda de ativos de reserva; e da terceira, tributos sobre a produção e importação, subsídios e aluguéis.<br>Fonte: Banco Central do Brasil – Departamento Econômico |
| `data.informedIncome.amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.informedIncome.date` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data da renda, conforme especificação RFC-3339. |
| `data.informedPatrimony` | object | não |  |  |  |
| `data.informedPatrimony.amount` | object | sim |  |  | Valor do patrimônio informado |
| `data.informedPatrimony.amount.amount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor do patrimônio informado. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>Patrimônio é o conjunto de bens vinculado a uma pessoa ou a uma entidade. |
| `data.informedPatrimony.amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.informedPatrimony.year` | number | sim | `maximum=9999` |  | Ano de referência da Renda, conforme especificação RFC-3339. |
| `data.employers` | array<object> | não | `minItems=1` |  | Lista de empregadores vinculados ao cliente conforme registros da instituição transmissora. |
| `data.employers[].cnpjCpf` | string | não | `pattern=^([0-9]{11}\|[0-9A-Z]{12}[0-9]{2})$` |  | Número de inscrição (CPF/CNPJ) do empregador com o qual o cliente possua vínculo empregatício. |
| `data.employers[].name` | string | não | `pattern=^[^\s](.*[^\s])?$` |  | Nome do empregador ou Razão social do empregador com o qual o cliente possua vínculo empregatício. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /personal/identifications 400`

### Resposta 401: igual à de `GET /personal/identifications 401`

### Resposta 403: igual à de `GET /personal/identifications 403`

### Resposta 404: igual à de `GET /personal/identifications 404`

### Resposta 405: igual à de `GET /personal/identifications 405`

### Resposta 406: igual à de `GET /personal/identifications 406`

### Resposta 423: igual à de `GET /personal/identifications 423`

### Resposta 429: igual à de `GET /personal/identifications 429`

### Resposta 500: igual à de `GET /personal/identifications 500`

### Resposta 504: igual à de `GET /personal/identifications 504`

### Resposta 529: igual à de `GET /personal/identifications 529`

### Resposta default: igual à de `GET /personal/identifications default`


## GET /personal/financial-relations

Método para obter registros de relacionamentos com a instituição financeira e de representantes da pessoa natural mantidos na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados sobre relacionamento da pessoa física

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que reúne as informações relativas ao relacionamento do cliente junto à Instituição. Considera-se relacionamento as informações que permitam conhecer desde quando a pessoa consultada é cliente da instituição, bem como um indicador dos produtos e serviços que ela consome atualmente e seus representantes |
| `data.updateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data.startDate` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data de início de relacionamento com a Instituição Financeira. Deve trazer o menor valor entre a informação reportada ao BACEN pelo DOC 3040 e CCS. |
| `data.productsServicesType` | array<string> | sim | `minItems=1 maxItems=12` | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA, CARTAO_CREDITO, OPERACAO_CREDITO, SEGURO, PREVIDENCIA, INVESTIMENTO, OPERACOES_CAMBIO, CONTA_SALARIO, CREDENCIAMENTO, OUTROS | Lista com a relação dos produtos e serviços com contrato vigente. |
| `data.productsServicesTypeAdditionalInfo` | string | não | `maxLength=100 pattern=^[\w\W]*$` |  | Informações adicionais do tipo de serviço.<br>[Restrição] Campo obrigatório quando productsServicesType for 'OUTROS'. |
| `data.procurators` | array<object> | sim | `minItems=0` |  | Lista dos representantes.<br>[Restrição] De preenchimento obrigatório se houver representante. |
| `data.procurators[].type` | string | sim |  | REPRESENTANTE_LEGAL, PROCURADOR | Tipo de representante.<br>Representante legal - Nome Civil completo da Pessoa Natural que represente uma entidade ou uma empresa e é nomeado em seu ato constitutivo, ou seja, no contrato social ou estatuto social.<br>Procurador - é qualquer pessoa que represente a Pessoa Natural em algum negócio, mediante autorização escrita do mesmo. |
| `data.procurators[].cpfNumber` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número completo do CPF. O CPF é o Cadastro de Pessoa natural. Ele é um documento feito pela Receita Federal e serve para identificar os contribuintes. O CPF é uma numeração com 11 dígitos, que só mudam por decisão judicial. O documento é emitido pela receita federal |
| `data.procurators[].civilName` | string | sim | `maxLength=70 pattern=[\w\W\s]*` |  | Nome civil completo da pessoa natural (Direito fundamental da pessoa, o nome civil é aquele atribuído à pessoa natural desde o registro de seu nascimento, com o qual será identificada por toda a sua vida, bem como após a sua morte).<br>Caso o nome civil informado exceda o limite de 70 caracteres, devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários (reduzindo-os às respectivas iniciais, seguidas de ponto), até que o nome se ajuste ao limite definido.<br>Persistindo excesso após a abreviação de todos os intermediários, aplicar truncamento simples ao final do campo para respeitar o limite máximo. Não utilizar reticências. |
| `data.procurators[].socialName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome social da pessoa natural, se houver. (aquele pelo qual travestis e transexuais se reconhecem, bem como são identificados por sua comunidade e em seu meio social, conforme Decreto Nº 51.180, de 14 de janeiro de 2010) |
| `data.accounts` | array<object> | sim | `minItems=0` |  | Lista de contas depósito à vista, poupança e pagamento pré-pagas mantidas pelo cliente na instituição transmissora. |
| `data.accounts[].compeCode` | string | sim | `maxLength=3 pattern=^\d{3}$` |  | Código identificador atribuído pelo Banco Central do Brasil às instituições participantes do STR (Sistema de Transferência de reservas).O Compe (Sistema de Compensação de Cheques e Outros Papéis) é um sistema que identifica e processa as compensações bancárias. Ele é representado por um código de três dígitos que serve como identificador de bancos, sendo assim, cada instituição bancária possui um número exclusivo |
| `data.accounts[].branchCode` | string | não | `maxLength=4 pattern=^\d{4}$` |  | Código da Agência detentora da conta. (Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória)<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo "type" for diferente de conta pré paga. |
| `data.accounts[].number` | string | sim | `maxLength=20 pattern=^\d{8,20}$` |  | Número da conta |
| `data.accounts[].checkDigit` | string | sim | `maxLength=1 pattern=[\w\W\s]*` |  | Dígito da conta |
| `data.accounts[].type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas. Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas, conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica. Vide Enum:<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante.<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado.<br>Conta de pagamento pré-paga - segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados'. |
| `data.accounts[].subtype` | string | sim |  | INDIVIDUAL, CONJUNTA_SIMPLES, CONJUNTA_SOLIDARIA | Subtipo de conta (vide Enum):<br>Conta individual - possui um único titular<br>Conta conjunta simples - onde as movimentações financeiras só podem serem realizadas mediante autorização de TODOS os correntistas da conta.<br>Conta conjunta solidária - é a modalidade cujos titulares podem realizar movimentações de forma isolada, isto é, sem que seja necessária a autorização dos demais titulares. |
| `data.portabilitiesReceived` | array<object> | não | `minItems=1` |  | Lista de informações de empregador recebidos através de portabilidade de salário solicitada pelo cliente da transmissora à instituição detentora(s) de sua conta salário, ativos ou que já estiveram ativos,. Cada vínculo é associado a uma portabilidade de salário recebida pela transmissora.<br>Obs.: a portabilidade não é explicitamente encerrada, ou seja, a IF para a qual o salário foi portado não é avisado quando a conta salário se encerra ou o salário é portado para outra IF. Não é possível garantir que os dados informados sejam de uma portabilidade ativa, nem que o vínculo com o banco folha ainda exista. A transmissora terá tais informações apenas quando o pedido da portabilidade tiver sido solicitado em seus canais. |
| `data.portabilitiesReceived[].employerName` | string | sim | `maxLength=80 pattern=^[^\s](.*[^\s])?$` |  | Nome do empregador conforme recebido pela comunicação de portabilidade. O empregador pode ser pessoa natural ou pessoa jurídica, quando se tratar de pessoa jurídica, deve haver o envio da razão social. |
| `data.portabilitiesReceived[].employerCnpjCpf` | string | sim | `maxLength=14 pattern=^([0-9]{11}\|[0-9A-Z]{12}[0-9]{2})$` |  | Registro de inscrição (CPF/CNPJ) do empregador (contratante dos serviços de pagamento), conforme recebido pela comunicação de portabilidade. |
| `data.portabilitiesReceived[].paycheckBankDetainerCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Registro de inscrição no Cadastro Nacional da Pessoa Jurídica (CNPJ) do banco folha (instituição detentora da conta salário) conforme recebido pela comunicação de portabilidade. |
| `data.portabilitiesReceived[].paycheckBankDetainerIspb` | string | sim | `maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Registro do ISPB do Banco Folha (instituição detentora da conta salário) conforme recebido pela comunicação de portabilidade. |
| `data.portabilitiesReceived[].portabilityApprovalDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de aprovação da portabilidade, conforme recebido pela comunicação de portabilidade.<br>Obs.: somente devem ser compartilhadas solicitações aprovadas, mesmo que de forma compulsória. |
| `data.paychecksBankLink` | array<object> | não | `minItems=1` |  | Lista de informações de contas salário relacionadas com vínculos empregatícios, existentes ou que já existiram, firmados entre o cliente pessoa natural e um ou mais empregadores. Cada vínculo é associado a uma conta salário aberta mantida no banco-folha (instituição transmissora).<br>Obs: como empregadores antigos podem não ter solicitado o fechamento da conta salário, não é possível garantir que os dados informados sejam do empregador atual. |
| `data.paychecksBankLink[].employerName` | string | sim | `maxLength=80 pattern=^[^\s](.*[^\s])?$` |  | Nome do empregador conforme registrado na abertura da conta salário. O empregador pode ser pessoa natural ou pessoa jurídica, quando se tratar de pessoa jurídica, deve haver o envio da razão social. |
| `data.paychecksBankLink[].employerCnpjCpf` | string | sim | `maxLength=14 pattern=^([0-9]{11}\|[0-9A-Z]{12}[0-9]{2})$` |  | Documento do empregador (CNPJ/CPF), conforme registrado na abertura da conta salário. |
| `data.paychecksBankLink[].paycheckBankCnpj` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ da instituição financeira contratada para prestar serviço de pagamento de salário (banco-folha). |
| `data.paychecksBankLink[].paycheckBankIspb` | string | sim | `maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Registro ISPB (Identificador do Sistema de Pagamentos Brasileiros) da instituição contratada para prestar serviço de pagamento de salário (banco-folha). |
| `data.paychecksBankLink[].accountOpeningDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de abertura da conta salário. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /personal/identifications 400`

### Resposta 401: igual à de `GET /personal/identifications 401`

### Resposta 403: igual à de `GET /personal/identifications 403`

### Resposta 404: igual à de `GET /personal/identifications 404`

### Resposta 405: igual à de `GET /personal/identifications 405`

### Resposta 406: igual à de `GET /personal/identifications 406`

### Resposta 423: igual à de `GET /personal/identifications 423`

### Resposta 429: igual à de `GET /personal/identifications 429`

### Resposta 500: igual à de `GET /personal/identifications 500`

### Resposta 504: igual à de `GET /personal/identifications 504`

### Resposta 529: igual à de `GET /personal/identifications 529`

### Resposta default: igual à de `GET /personal/identifications default`


## GET /business/identifications

Método para obter os registros de identificação da pessoa jurídica mantidos na instituição transmissora

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |
| `pagination-key` | query | não | `type=string maxLength=2048 pattern=[\w\W\s]*` | Identificador de rechamada, utilizado para evitar a contagem de chamadas ao endpoint durante a paginação. |

### Resposta 200

Dados sobre identificação pessoa jurídica

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Conjunto de informações relativas a Identificação ou seja a ação e o efeito de identificar de forma única a pessoa jurídica através de seus dados cadastrais |
| `data[].updateDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data[].businessId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9-]{0,99}$` |  | Um identificador único e imutável usado para identificar o recurso cliente pessoa jurídica. Este identificador não tem significado para o cliente que deu o consentimento |
| `data[].brandName` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da Marca reportada pelo participante no Open Finance. Recomenda-se utilizar, sempre que possível, o mesmo nome de marca atribuído no campo do diretório Customer Friendly Server Name (Authorisation Server). |
| `data[].companyName` | string | sim | `maxLength=144 pattern=[\w\W\s]*` |  | Razão social da empresa consultada é o termo registrado sob o qual uma pessoa jurídica (PJ) se individualiza e exerce suas atividades. Também pode ser chamada por denominação social ou firma empresarial |
| `data[].tradeName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome fantasia da pessoa jurídica, se houver. (É o nome popular da empresa, utilizado para divulgação da empresa e melhor fixação com o público). De preenchimento obrigatório se houver |
| `data[].incorporationDate` | string | sim | `format=date-time maxLength=20` |  | Data de constituição da empresa, conforme especificação RFC-3339. |
| `data[].cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número completo do CNPJ da Empresa consultada - o CNPJ corresponde a representação alfanumérica da inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas caracteres do CNPJ, sem máscara |
| `data[].companiesCnpj` | array<string> | sim | `minItems=1 item.maxLength=14 item.pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Representação alfanumérica completa do CNPJ da instituição responsável pelo Cadastro - o CNPJ corresponde a representação alfanumérica de inscrição no Cadastro de Pessoa Jurídica.<br>Deve-se ter apenas os caracteres do CNPJ, sem máscara. |
| `data[].otherDocuments` | array<object> | não | `minItems=1` |  | Relação dos demais documentos |
| `data[].otherDocuments[].type` | string | sim | `maxLength=20 pattern=[\w\W\s]*` |  | Número do Tipo de documento informado. De preenchimento obrigatório, para a Pessoa jurídica com domicílio ou sede no exterior, desobrigada de inscrição no CNPJ |
| `data[].otherDocuments[].number` | string | sim | `maxLength=20 pattern=[\w\W\s]*` |  | Número do outro documento. De preenchimento obrigatório, para a Pessoa jurídica com domicílio ou sede no exterior, desobrigada de inscrição no CNPJ |
| `data[].otherDocuments[].country` | string | sim | `maxLength=3 pattern=^(\w{3}){1}$` |  | Pais de emissão do tipo de documento informado. Código do pais de acordo com o código alpha3 do ISO-3166 |
| `data[].otherDocuments[].expirationDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data vigência do tipo de  documento informado, conforme especificação RFC-3339. |
| `data[].parties` | array<object> | sim | `minItems=0` |  | Lista relativa às informações das partes envolvidas, como: sócio e/ou administrador. Objeto de envio obrigatório para todos os CNPJs que possuam sócios e/ou administradores no cadastro do QSA (Quadro de Sócios e Administradores) |
| `data[].parties[].personType` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Indica se a pessoa da parte envolvida é uma pessoa natural ou juridica |
| `data[].parties[].type` | string | sim |  | SOCIO, ADMINISTRADOR | Indica o perfil de atuação na empresa. Vide Enum<br>O administrador é o responsável por desempenhar todas as funções administrativas da empresa. É ele quem conduz o dia a dia do negócio, assinando documentos, respondendo legalmente pela sociedade, realizando empréstimos e outras ações gerenciais. Apesar de estar na linha de frente da empresa, ele é denominado sócio por também possuir sua parcela de participação no Capital Social.<br>Sócio não tem qualquer envolvimento nas atividades administrativas da sociedade. |
| `data[].parties[].civilName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome civil completo da pessoa natural (Direito fundamental da pessoa, o nome civil é aquele atribuído à pessoa natural desde o registro de seu nascimento, com o qual será identificada por toda a sua vida, bem como após a sua morte).<br>Caso o nome civil informado exceda o limite de 70 caracteres, devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários (reduzindo-os às respectivas iniciais, seguidas de ponto), até que o nome se ajuste ao limite definido.<br>Persistindo excesso após a abreviação de todos os intermediários, aplicar truncamento simples ao final do campo para respeitar o limite máximo. Não utilizar reticências.<br>[Restrição] O campo civilName deve ser obrigatoriamente preenchido quando personType for PESSOA_NATURAL. |
| `data[].parties[].socialName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome social da pessoa natural, se houver. (aquele pelo qual travestis e transexuais se reconhecem, bem como são identificados por sua comunidade e em seu meio social, conforme Decreto Local). |
| `data[].parties[].companyName` | string | não | `maxLength=144 pattern=[\w\W\s]*` |  | Razão social da empresa consultada é o termo registrado sob o qual uma pessoa jurídica (PJ) se individualiza e exerce suas atividades. Também pode ser chamada por denominação social ou firma empresarial<br>[Restrição] o campo companyName deve ser obrigatoriamente preenchido quando personType for PESSOA_JURIDICA. |
| `data[].parties[].tradeName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome fantasia da pessoa jurídica, se houver. (É o nome popular da empresa, utilizado para divulgação da empresa e melhor fixação com o público). De preenchimento obrigatório se houver |
| `data[].parties[].startDate` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data de início da participação, conforme especificação RFC-3339. |
| `data[].parties[].shareholding` | string | não | `format=double minLength=8 maxLength=8 pattern=^[01]\.\d{6}$` |  | Percentual de participação societária (informar com 6 casas decimais). O Sócio só deve ser informado se sua participação societária for igual ou superior a 25%. p.ex: 0.250000 (Este valor  representa 25%. O valor '1 'representa 100%).<br>[Restrição]: Campo obrigatório caso o type for igual a SOCIO e este tiver participação societária maior que 25%. |
| `data[].parties[].documentType` | string | sim |  | CPF, PASSAPORTE, OUTRO_DOCUMENTO_VIAGEM, CNPJ | Tipo do documento informado. |
| `data[].parties[].documentNumber` | string | sim | `maxLength=20 pattern=[\w\W\s]*` |  | Número do documento informado. Campo Texto Livre para preencher número e dígito do documento se houver |
| `data[].parties[].documentAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Campo livre, de preenchimento obrigatório quando o documento informado tiver informações complementares relevantes para a sua identificação |
| `data[].parties[].documentCountry` | string | não | `maxLength=3 pattern=[\w\W\s]*` |  | País de emissão do documento. Código do pais de acordo com o código alpha3 do ISO-3166. |
| `data[].parties[].documentExpirationDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de validade do documento informado, conforme especificação RFC-3339. |
| `data[].parties[].documentIssueDate` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de emissão do documento, conforme especificação RFC-3339. |
| `data[].contacts` | object | sim |  |  | Conjunto de informações referentes às formas para contatar o cliente. |
| `data[].contacts.postalAddresses` | array<object> | sim | `minItems=0` |  | Lista de endereços da pessoa jurídica |
| `data[].contacts.postalAddresses[].isMain` | boolean | sim |  |  | Indica se o endereço informado é o principal |
| `data[].contacts.postalAddresses[].address` | string | não | `minLength=2 maxLength=150 pattern=^[\w\W\s]*$` |  | Corresponde ao endereço comercial do cliente. |
| `data[].contacts.postalAddresses[].additionalInfo` | string | não | `maxLength=30 pattern=[\w\W\s]*` |  | Alguns logradouros ainda necessitam ser especificados por meio de complemento |
| `data[].contacts.postalAddresses[].districtName` | string | não | `maxLength=50 pattern=[\w\W\s]*` |  | Bairro é uma comunidade ou região localizada em uma cidade ou município de acordo com as suas subdivisões geográficas. Preenchimento obrigatório, se houver. |
| `data[].contacts.postalAddresses[].townName` | string | sim | `minLength=2 maxLength=50 pattern=^[\w\W\s]*$` |  | Localidade: O nome da localidade corresponde à designação da cidade ou município no qual o endereço está localizado. |
| `data[].contacts.postalAddresses[].ibgeTownCode` | string | não | `maxLength=7 pattern=\d{7}$` |  | Código IBGE de Município. A Tabela de Códigos de Municípios do IBGE apresenta a lista dos municípios brasileiros associados a um código composto de 7 dígitos, sendo os dois primeiros referentes ao código da Unidade da Federação. |
| `data[].contacts.postalAddresses[].countrySubDivision` | string | não |  | AC, AL, AP, AM, BA, CE, DF, ES, GO, MA, MT, MS, MG, PA, PB, PR, PE, PI, RJ, RN, RS, RO, RR, SC, SP, SE, TO | Enumeração referente a cada sigla da unidade da federação que identifica o estado ou o distrito federal, no qual o endereço está localizado. p.ex. 'AC'. São consideradas apenas as siglas para os estados brasileiros |
| `data[].contacts.postalAddresses[].postCode` | string | não | `maxLength=8 pattern=^\d{8}$` |  | Código de Endereçamento Postal: Composto por um conjunto numérico de oito dígitos, o objetivo principal do CEP é orientar e acelerar o encaminhamento, o tratamento e a entrega de objetos postados nos Correios, por meio da sua atribuição a localidades, logradouros, unidades dos Correios, serviços, órgãos públicos, empresas e edifícios. p.ex. '01311000' |
| `data[].contacts.postalAddresses[].country` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do país |
| `data[].contacts.postalAddresses[].countryCode` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código do pais de acordo com o código alpha3 do ISO-3166 |
| `data[].contacts.postalAddresses[].geographicCoordinates` | object | não |  |  | Conjunto de informações, que correspondem aos valores das coordenadas geográficas em graus decimais, no Sistema de referência WGS84 |
| `data[].contacts.postalAddresses[].geographicCoordinates.latitude` | string | sim | `maxLength=13 pattern=^-?\d{1,2}\.\d{1,9}$` |  | Informação da Latitude referente a geolocalização informada. Entre -90 e 90.p.ex. '-23.5475000'. (2 casas antes da vírgula, 11 posições) |
| `data[].contacts.postalAddresses[].geographicCoordinates.longitude` | string | sim | `maxLength=13 pattern=^-?\d{1,3}\.\d{1,8}$` |  | Informação da Longitude referente a geolocalização informada. Entre -180 e 180. p.ex '-46.6361100'. (3 casas antes da vírgula, 11 posições) |
| `data[].contacts.phones` | array<object> | sim | `minItems=0` |  | Lista com telefones de contato da pessoa jurídica |
| `data[].contacts.phones[].isMain` | boolean | sim |  |  | Indica se o telefone informado é o principal |
| `data[].contacts.phones[].type` | string | sim |  | FIXO, MOVEL, OUTRO | Identificação do Tipo de telefone do cliente. |
| `data[].contacts.phones[].additionalInfo` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Informação complementar relativa ao tipo de telefone selecionado. [Restrição] De preenchimento obrigatório quando selecionado o tipo 'OUTRO'. |
| `data[].contacts.phones[].countryCallingCode` | string | não | `maxLength=4 pattern=^\d{1,4}$` |  | Número de DDI (Discagem Direta Internacional) para telefone de acesso ao Cliente - se houver<br>[Restrição] O preenchimento é obrigatório quando for diferente de 55. |
| `data[].contacts.phones[].areaCode` | string | sim | `minLength=2 maxLength=3 pattern=^(\d{2,3})$` |  | Número de DDD (Discagem Direta à Distância) do telefone do cliente - se houver |
| `data[].contacts.phones[].number` | string | sim | `maxLength=13 pattern=^([0-9]{6,13})$` |  | Número de telefone do cliente |
| `data[].contacts.phones[].phoneExtension` | string | não | `maxLength=5 pattern=^\d{1,5}$` |  | Número do ramal. De preenchimento obrigatório se fizer parte da identificação do número do telefone informado |
| `data[].contacts.emails` | array<object> | sim | `minItems=0` |  | Lista e-mails de contato |
| `data[].contacts.emails[].isMain` | boolean | sim |  |  | Indica se o email informado é o principal |
| `data[].contacts.emails[].email` | string | sim | `format=email maxLength=320` |  | Endereço de email |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /personal/identifications 400`

### Resposta 401: igual à de `GET /personal/identifications 401`

### Resposta 403: igual à de `GET /personal/identifications 403`

### Resposta 404: igual à de `GET /personal/identifications 404`

### Resposta 405: igual à de `GET /personal/identifications 405`

### Resposta 406: igual à de `GET /personal/identifications 406`

### Resposta 422: igual à de `GET /personal/identifications 422`

### Resposta 423: igual à de `GET /personal/identifications 423`

### Resposta 429: igual à de `GET /personal/identifications 429`

### Resposta 500: igual à de `GET /personal/identifications 500`

### Resposta 504: igual à de `GET /personal/identifications 504`

### Resposta 529: igual à de `GET /personal/identifications 529`

### Resposta default: igual à de `GET /personal/identifications default`


## GET /business/qualifications

Método para obter os registros de qualificação da pessoa jurídica mantidos na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados sobre qualificação pessoa jurídica

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que reúne as informações relativas ao processo de qualificação. Considera-se qualificação as informações que permitam as instituições apreciar, avaliar, caracterizar e classificar o cliente com a finalidade de conhecer o seu perfil de risco e sua capacidade econômico-financeira |
| `data.updateDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data.economicActivities` | array<object> | não | `minItems=0` |  | Lista dos demais códigos relativos às demais atividades econômicas da empresa, segundo padrão CNAE (Classificação Nacional de Atividades Econômicas). De preenchimento obrigatório, se houver |
| `data.economicActivities[].code` | string | sim | `pattern=^\d{7}$` |  | Traz o código do ramo da atividade principal da empresa consultada, segundo padrão CNAE (Classificação Nacional de Atividades Econômicas)<br>[Observação] O campo sempre deve ser enviado com 7 caracteres, seguindo a classificação “CNAE-Subclasse 2.3”. Em casos em que o valor inicie com zeros, ele deve conter todos os caracteres, incluindo os zeros. |
| `data.economicActivities[].isMain` | boolean | sim |  |  | Indica se é o ramo principal de atividade da empresa quando true e se é o ramo secundário quando false. [Restrição] Somente uma ocorrência relativa ao código da atividade econômica principal deve trazer o valor true. |
| `data.informedRevenue` | object | não |  |  |  |
| `data.informedRevenue.frequency` | string | não |  | DIARIA, SEMANAL, QUINZENAL, MENSAL, BIMESTRAL, TRIMESTRAL, SEMESTRAL, ANUAL, OUTROS | Traz a frequência ou período do faturamento informado.<br>"O faturamento é calculado a partir de todos os benefícios que a empresa conseguiu com sua atividade econômica em um determinado período. Esses benefícios são os rendimentos ou ganhos da organização através de suas vendas ou serviços prestados". |
| `data.informedRevenue.frequencyAdditionalInfo` | string | não | `maxLength=100 pattern=[\w\W\s]*` |  | Texto livre para complementar informação relativa ao patrimonio.<br>[Restrição] Preencher quando frequency for igual OUTROS. |
| `data.informedRevenue.amount` | object | sim |  |  | Valor do patrimônio informado |
| `data.informedRevenue.amount.amount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor do patrimônio informado. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>Patrimônio é o conjunto de bens vinculado a uma pessoa ou a uma entidade. |
| `data.informedRevenue.amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.informedRevenue.year` | number | não | `maximum=9999` |  | Ano de referência da Renda, conforme especificação RFC-3339. |
| `data.informedPatrimony` | object | não |  |  |  |
| `data.informedPatrimony.amount` | object | sim |  |  | Valor do patrimônio informado |
| `data.informedPatrimony.amount.amount` | string | sim | `minLength=4 maxLength=21 pattern=^-?\d{1,15}\.\d{2,4}$` |  | Valor do patrimônio informado. Expresso em valor monetário com no mínimo 2 casas e no máximo 4 casas decimais.<br>Patrimônio é o conjunto de bens vinculado a uma pessoa ou a uma entidade. |
| `data.informedPatrimony.amount.currency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data.informedPatrimony.date` | string | sim | `format=date maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de referência do Patrimônio, conforme especificação RFC-3339. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /personal/identifications 400`

### Resposta 401: igual à de `GET /personal/identifications 401`

### Resposta 403: igual à de `GET /personal/identifications 403`

### Resposta 404: igual à de `GET /personal/identifications 404`

### Resposta 405: igual à de `GET /personal/identifications 405`

### Resposta 406: igual à de `GET /personal/identifications 406`

### Resposta 423: igual à de `GET /personal/identifications 423`

### Resposta 429: igual à de `GET /personal/identifications 429`

### Resposta 500: igual à de `GET /personal/identifications 500`

### Resposta 504: igual à de `GET /personal/identifications 504`

### Resposta 529: igual à de `GET /personal/identifications 529`

### Resposta default: igual à de `GET /personal/identifications default`


## GET /business/financial-relations

Método para obter registros de relacionamentos com a instituição financeira e de representantes da pessoa jurídica mantidos na instituição transmissora.

Segurança: OpenId [openid]; OAuth2Security [consent:consentId, customers]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela receptora (client) e o seu valor deve ser “espelhado” pela transmissora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a transmissora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP Status Code 400. A receptora deve acatar o valor recebido da transmissora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados sobre relacionamento pessoa jurídica

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que reúne as informações relativas ao relacionamento do cliente junto à Instituição. Considera-se relacionamento as informações que permitam conhecer desde quando a pessoa consultada é cliente da instituição, bem como um indicador dos produtos e serviços que ela consome atualmente e seus representantes |
| `data.updateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da atualização dos campos \<_endpoint_\>, conforme especificação RFC-3339, formato UTC. Quando não existente uma data vinculada especificamente ao bloco, assumir a data e hora de atualização do cadastro como um todo. |
| `data.startDate` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data de início de relacionamento com a Instituição Financeira. Deve trazer o menor valor entre a informação reportada ao BACEN pelo DOC 3040 e CCS. |
| `data.productsServicesType` | array<string> | sim | `minItems=1 maxItems=12` | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA, CARTAO_CREDITO, OPERACAO_CREDITO, SEGURO, PREVIDENCIA, INVESTIMENTO, OPERACOES_CAMBIO, CONTA_SALARIO, CREDENCIAMENTO, OUTROS | Lista com a relação dos produtos e serviços com contrato vigente. |
| `data.procurators` | array<object> | sim | `minItems=0` |  | Lista dos representantes. De preenchimento obrigatório se houver representante. |
| `data.procurators[].type` | string | sim |  | REPRESENTANTE_LEGAL, PROCURADOR | Tipo de representante.<br>Representante legal - Nome Civil completo da Pessoa Natural que represente uma entidade ou uma empresa e é nomeado em seu ato constitutivo, ou seja, no contrato social ou estatuto social.<br>Procurador - é qualquer pessoa que represente a Pessoa Natural em algum negócio, mediante autorização escrita do mesmo. |
| `data.procurators[].cnpjCpfNumber` | string | sim | `maxLength=14 pattern=^([0-9]{11}\|[0-9A-Z]{12}[0-9]{2})$` |  | Identificação do Representante Legal ou Procurador. Registro do cadastro na Receita Federal (Preencher com CPF ou CNPJ sem formatação). |
| `data.procurators[].civilName` | string | sim | `maxLength=70 pattern=[\w\W\s]*` |  | Nome civil completo da pessoa natural (Direito fundamental da pessoa, o nome civil é aquele atribuído à pessoa natural desde o registro de seu nascimento, com o qual será identificada por toda a sua vida, bem como após a sua morte).<br>Caso o nome civil informado exceda o limite de 70 caracteres, devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários (reduzindo-os às respectivas iniciais, seguidas de ponto), até que o nome se ajuste ao limite definido.<br>Persistindo excesso após a abreviação de todos os intermediários, aplicar truncamento simples ao final do campo para respeitar o limite máximo. Não utilizar reticências. |
| `data.procurators[].socialName` | string | não | `maxLength=70 pattern=[\w\W\s]*` |  | Nome social da pessoa natural, se houver. Aquele pelo qual travestis e transexuais se reconhecem,<br>bem como são identificados por sua comunidade e em seu meio social, conforme Decreto Local. |
| `data.accounts` | array<object> | sim | `minItems=0` |  | Lista de contas depósito à vista, poupança e pagamento pré-pagas mantidas pelo cliente na instituição transmissora. |
| `data.accounts[].compeCode` | string | sim | `maxLength=3 pattern=^\d{3}$` |  | Código identificador atribuído pelo Banco Central do Brasil às instituições participantes do STR (Sistema de Transferência de reservas).O Compe (Sistema de Compensação de Cheques e Outros Papéis) é um sistema que identifica e processa as compensações bancárias. Ele é representado por um código de três dígitos que serve como identificador de bancos, sendo assim, cada instituição bancária possui um número exclusivo |
| `data.accounts[].branchCode` | string | não | `maxLength=4 pattern=^\d{4}$` |  | Código da Agência detentora da conta. (Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito, no exercício de atividades da instituição, não podendo ser móvel ou transitória)<br>[Restrição] Obrigatoriamente deve ser preenchido quando o campo "type" for diferente de conta pré paga. |
| `data.accounts[].number` | string | sim | `maxLength=20 pattern=^\d{8,20}$` |  | Número da conta |
| `data.accounts[].checkDigit` | string | sim | `maxLength=1 pattern=[\w\W\s]*` |  | Dígito da conta |
| `data.accounts[].type` | string | sim |  | CONTA_DEPOSITO_A_VISTA, CONTA_POUPANCA, CONTA_PAGAMENTO_PRE_PAGA | Tipos de contas. Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas, conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica. Vide Enum:<br>Conta de depósito à vista ou Conta corrente - é o tipo mais comum. Nela, o dinheiro fica à sua disposição para ser sacado a qualquer momento. Essa conta não gera rendimentos para o depositante.<br>Conta poupança - foi criada para estimular as pessoas a pouparem. O dinheiro que ficar na conta por trinta dias passa a gerar rendimentos, com isenção de imposto de renda para quem declara. Ou seja, o dinheiro “cresce” (rende) enquanto ficar guardado na conta. Cada depósito terá rendimentos de mês em mês, sempre no dia do mês em que o dinheiro tiver sido depositado.<br>Conta de pagamento pré-paga - segundo CIRCULAR Nº 3.680, BCB de  2013, é a 'destinada à execução de transações de pagamento em moeda eletrônica realizadas com base em fundos denominados em reais previamente aportados'. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=4048` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=4048` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=4048` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=4048` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=4048` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /personal/identifications 400`

### Resposta 401: igual à de `GET /personal/identifications 401`

### Resposta 403: igual à de `GET /personal/identifications 403`

### Resposta 404: igual à de `GET /personal/identifications 404`

### Resposta 405: igual à de `GET /personal/identifications 405`

### Resposta 406: igual à de `GET /personal/identifications 406`

### Resposta 423: igual à de `GET /personal/identifications 423`

### Resposta 429: igual à de `GET /personal/identifications 429`

### Resposta 500: igual à de `GET /personal/identifications 500`

### Resposta 504: igual à de `GET /personal/identifications 504`

### Resposta 529: igual à de `GET /personal/identifications 529`

### Resposta default: igual à de `GET /personal/identifications default`

