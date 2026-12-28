# API Exchange - Open Finance Brasil — 1.1.0

Fonte: `conhecimento/openapi/exchange/1.1.0.yaml`

## Descrição geral

API de Câmbio do Open Finance Brasil – Fase 4.
API que retorna informações de Câmbio.

Servidores: https://api.banco.com.br/open-banking/opendata-exchange/v1, https://apih.banco.com.br/open-banking/opendata-exchange/v1

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/online-rates` | Conjunto de informações de Câmbio para taxa online. |
| GET | `/vet-values` | Conjunto de informações de Câmbio para valor do VET. |

## GET /online-rates

As instituições autorizadas a operar em câmbio que disponibilizam em seus canais digitais a possibilidade de contratação ou a informação de taxa de câmbio devem retornar as condições no momento da consulta, sendo admitida uma defasagem máxima de atualização de 5 minutos em relação a seus canais digitais.

Já as demais instituições participantes do Open Finance autorizadas a operar em câmbio podem adotar as janelas de consulta da PTAX como frequência mínima de atualização das informações retornadas neste serviço.

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de operações de câmbio da instituição obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  | Conjunto de informações referentes às informações de câmbio |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].foreignCurrency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].deliveryForeignCurrency` | string | sim |  | ESPECIE, CARTAO_PRE_PAGO, TELETRANSMISSAO_SWIFT | A classificação da forma de operação, conforme Resolução BCB nº 277 de 31/12/2022 ou outro normativo que a revogue. (Vide Enum)<br><ul><li>ESPECIE</li><li>CARTAO_PRE_PAGO</li><li>TELETRANSMISSAO_SWIFT</li></ul> |
| `data[].transactionType` | string | sim |  | COMPRA, VENDA | Determina se o Banco está comprando ou vendendo a moeda estrangeira nas operações<br>spot,  que se liquidam em até dois dias (não aplica-se a operações futuras. (Vide Enum)<br>- Compra<br>- Venda |
| `data[].transactionCategory` | string | sim |  | COMERCIO_EXTERIOR, TRANSPORTE, SEGUROS, VIAGENS_INTERNACIONAIS, TRANSFERENCIAS_UNILATERAIS, SERVICOS_DIVERSOS, RENDAS_CAPITAIS, CAPITAIS_BRASILEIROS, CAPITAIS_ESTRANGEIROS, PRESTACAO_SERVICO_PAGAMENTO_OU_TRANSFERENCIA_INTERNACIONAL_EFX | A classificação do tipo de operação, conforme Resolução BCB nº 277 de 31/12/2022 ou outro normativo que a revogue. |
| `data[].targetAudience` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA, PESSOA_NATURAL_JURIDICA | Público alvo. Em casos em que a instituição não possua taxas de câmbio diferenciadas para pessoa natural e jurídica utilizar a opção:PESSOA_NATURAL_JURIDICA. |
| `data[].value` | string | sim | `minLength=8 maxLength=22 pattern=^\d{1,15}\.\d{6}$` |  | Valor da operação. |
| `data[].valueUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=(^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$)` |  | Data e hora da última atualização da cotação. |
| `data[].disclaimer` | string | sim |  |  | Disclaimer informando que a taxa apresentada é somente informativa, para a contratação de uma operação, deverá ser consultado o canal correspondente de cada instituição. |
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


## GET /vet-values

Método para disponibilizar os VETs praticados pela instituição nas operações de câmbio, agrupados por tipo de operação (compra ou venda), moeda, forma de entrega, faixas de valores e público-alvo (pessoa física, pessoa jurídica ou ambos).

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `page` | query | não | `type=integer format=int32 minimum=1 maximum=2147483647 default=1` | Número da página que está sendo requisitada (o valor da primeira página é 1). |
| `page-size` | query | não | `type=integer format=int32 minimum=1 maximum=1000 default=25` | Quantidade total de registros por páginas. |

### Resposta 200

Dados de operações de câmbio da instituição obtidos com sucesso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  | Conjunto de informações referentes às informações de câmbio |
| `data[].participant` | object | sim |  |  | Conjunto de informações relativas ao participante do produto de Open Finance |
| `data[].participant.brand` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome da marca reportada pelo participante do Open Finance. O conceito a que se refere a 'marca' é em essência uma promessa da empresa em fornecer uma série específica de atributos, benefícios e serviços uniformes aos clientes. |
| `data[].participant.name` | string | sim | `maxLength=80 pattern=[\w\W\s]*` |  | Nome do participante do Open Finance. |
| `data[].participant.cnpjNumber` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | O CNPJ corresponde ao número de inscrição no Cadastro de Pessoa Jurídica. Deve-se ter apenas os números do CNPJ, sem máscara. |
| `data[].participant.urlComplementaryList` | string | não | `format=url maxLength=1024` |  | Espera-se que valor de retorno, após acesso ao link ‘urlComplementaryList’, deve ser array de objeto com a estrutura abaixo:<br>- ‘name’ com o valor contido no campo ‘LegalEntityName’ conforme cadastro no diretório;<br>- 'cnpjNumber' com o valor contido no campo CNPJ (‘RegistrationNumber’) correspondente a esta instituição;<br>- Ambos do tipo string;<br>- Ambos obrigatórios. |
| `data[].transactionType` | string | sim |  | COMPRA, VENDA | Determina se o Banco está comprando ou vendendo a moeda estrangeira nas operações<br>spot,  que se liquidam em até dois dias (não aplica-se a operações futuras. (Vide Enum)<br>- Compra<br>- Venda |
| `data[].foreignCurrency` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Moeda referente ao valor monetário, seguindo o modelo ISO-4217. |
| `data[].deliveryForeignCurrency` | string | sim |  | ESPECIE, CARTAO_PRE_PAGO, TELETRANSMISSAO_SWIFT | A classificação da forma de operação, conforme Resolução BCB nº 277 de 31/12/2022 ou outro normativo que a revogue. (Vide Enum)<br><ul><li>ESPECIE</li><li>CARTAO_PRE_PAGO</li><li>TELETRANSMISSAO_SWIFT</li></ul> |
| `data[].rangeTransactionCategory` | string | sim |  | 0,01_200, 200,01_500, 500,01_1.000, 1.000,01_3.000, 3.000,01_10.000, 10.000,01_30.000, 30.000,01_100.000 | Faixa de valor da operação (equivalente em USD), conforme Instrução<br>Normativa BCB 184, de 12 Novembro de 2021. |
| `data[].targetAudience` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA, PESSOA_NATURAL_JURIDICA | Público alvo. Em casos em que a instituição não possua taxas de câmbio diferenciadas para pessoa natural e jurídica utilizar a opção:PESSOA_NATURAL_JURIDICA. |
| `data[].vetAmount` | object | sim |  |  | Distribuição por frequência.<br>É necessário que as Instituições Financeiras desconsiderem os valores de VET negativo no cálculo de vetAmount. |
| `data[].vetAmount.prices` | array<object> | sim | `minItems=4 maxItems=4` |  | Distribuição dos preços. |
| `data[].vetAmount.prices[].interval` | string | sim |  | 1_FAIXA, 2_FAIXA, 3_FAIXA, 4_FAIXA | Faixas de frequência |
| `data[].vetAmount.prices[].value` | string | sim | `minLength=8 maxLength=22 pattern=^\d{1,15}\.\d{6}$` |  | Mediana. |
| `data[].vetAmount.prices[].operationRate` | string | sim | `minLength=8 maxLength=8 pattern=^\d{1}\.\d{6}$` |  | Percentual de Operação. |
| `data[].vetAmount.minimum` | string | sim | `minLength=8 maxLength=22 pattern=^\d{1,15}\.\d{6}$` |  | Valor mínimo. |
| `data[].vetAmount.maximum` | string | sim | `minLength=8 maxLength=22 pattern=^\d{1,15}\.\d{6}$` |  | Valor máximo. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `links.first` | string | não | `format=url maxLength=2000` |  | URI da primeira página que originou essa lista de resultados. Restrição - Obrigatório quando não for a primeira página da resposta |
| `links.prev` | string | não | `format=url maxLength=2000` |  | URI da página anterior dessa lista de resultados. Restrição - 	Obrigatório quando não for a primeira página da resposta |
| `links.next` | string | não | `format=url maxLength=2000` |  | URI da próxima página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `links.last` | string | não | `format=url maxLength=2000` |  | URI da última página dessa lista de resultados. Restrição - Obrigatório quando não for a última página da resposta |
| `meta` | object | sim |  |  | Meta informações referente à API requisitada. |
| `meta.totalRecords` | integer | sim | `format=int32` |  | Número total de registros no resultado |
| `meta.totalPages` | integer | sim | `format=int32` |  | Número total de páginas no resultado |

### Resposta 400: igual à de `GET /online-rates 400`

### Resposta 404: igual à de `GET /online-rates 404`

### Resposta 405: igual à de `GET /online-rates 405`

### Resposta 429: igual à de `GET /online-rates 429`

### Resposta 500: igual à de `GET /online-rates 500`

### Resposta 529: igual à de `GET /online-rates 529`

