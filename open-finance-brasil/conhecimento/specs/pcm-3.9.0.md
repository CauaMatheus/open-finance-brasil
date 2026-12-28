# Default module — 1.0.0

Fonte: `conhecimento/openapi/pcm/3.9.0.yaml`

## Descrição geral

# Introdução

A Plataforma de Coleta de Métricas foi idealizada para contabilizar as interações entre as instituições participantes, de modo a promover um ambiente equitativo e não discriminatório. Se trata de uma Plataforma localizada no perímetro central, gerida pelo regulador do ecossistema.

## Motivação

Para que o ecossistema do Open Finance Brasil seja saudável para instituições e clientes finais, fez-se necessária a criação de uma Plataforma que deverá concentrar dados sobre as chamadas que as instituições fazem umas às outras. Dessa forma, permite-se coletar informações visando criar métricas e indicadores a fim de se ter visibilidade sobre todo o ambiente.

No intuito de manter a integridade e consistência nos dados, o envio destes pelas instituições deverá passar por um processo de conciliação. Quando divergente, as instituições serão notificadas e terão a possibilidade de ajustar os reportes, o que promove um ambiente saudável de autorregulação, prevenindo assim uma disputa.

## O que a Plataforma não é

A Plataforma recebe os dados de maneira póstuma, ou seja, dentro do período de fechamento, mas após a chamada concreta ter sido feita. Dada essa natureza, a Plataforma não pode atuar como um agente que proíbe, bloqueia ou interfere nas interações entre as instituições.

Por mais que concentre informações importantes das chamadas entre as instituições, a Plataforma não é uma ferramenta de BI, e o controle de acesso aos dados é feito em diferentes níveis (participante, regulador e administrador).

## Premissas Técnicas

* Tanto o envio por parte dos participantes quanto o processamento por parte da Plataforma serão feitos de maneira assíncrona;

## Terminologia

* **Server e Client**: em uma interação, a parte que solicita os dados é chamada de _client_, ao passo que a parte que devolve os dados é o _server_. O ponto de vista para o uso dessa terminologia é o tráfego dos dados da transação e não o ponto de partida da chamada. Portanto, supondo que A faça uma consulta em B pelos dados de uma conta, esses dados vão ser transmitidos por quem recebeu a solicitação, e recebidos por quem a fez, nesse caso, "A" é o Client e "B" é o Server.

* **Reporte**: no contexto da API de Coleta de Métricas, um _reporte_ é o registro da chamada que será enviado tanto pelo server quanto pelo client. Esse registro será armazenado na Plataforma para posterior processo de conciliação de chamadas e extração de dados estatísticos.

* **Divergência**: Quando Server e Client enviam reportes, cada um destes reportes se refere a uma chamada em específico. Nos casos em que uma das partes não envia o reporte sobre essa chamada em específico, é caracterizada uma divergência. As divergências podem ser resolvidas pela chamada às operações de modificação de reportes em suas respectivas APIs. Uma divergência é considerada fechada apenas quando todos os reportes encontram sua respectiva correspondência do outro lado da chamada.


Para informações detalhadas sobre a PCM, consulte o [site da documentação da Plataforma](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17378055/Plataforma+de+Coleta+de+M+tricas).

Servidores: 

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| POST | `/report-api/v1/private/report/` | Inclusão de reports |
| GET | `/report-api/v1/private/report/{fapiInteractonId}` | Consulta um report em específico usando um identificador |
| POST | `/report-api/v2/hybrid-flow/client/redirect-to-server` | Inclusão de report Hybrid Flow de redirecionamento para o servidor (papel client) |
| POST | `/report-api/v2/hybrid-flow/server/redirect-target` | Inclusão de report Hybrid Flow de redirecionamento para o destino (papel server) |
| POST | `/report-api/v2/hybrid-flow/server/authenticated` | Inclusão de report Hybrid Flow de autenticação (papel server) |
| POST | `/report-api/v2/hybrid-flow/server/redirect-to-client` | Inclusão de report Hybrid Flow de redirecionamento para o cliente (papel server) |
| POST | `/report-api/v2/hybrid-flow/client/redirect-target-with-errors` | Inclusão de report Hybrid Flow de redirecionamento com erro para o destino (papel client) |
| POST | `/report-api/v2/hybrid-flow/client/redirect-target-without-errors` | Inclusão de report Hybrid Flow de redirecionamento sem erro para o destino (papel client) |
| POST | `/report-api/v1/opendata/report` | Inclusão de reports |
| POST | `/report-api/v1/consents/stock` | Inclusão de report de consent stock |
| POST | `/report-api/v1/credit-portabilities/client` | Inclusão de reports de credit portability para client |
| POST | `/report-api/v1/credit-portabilities/server` | Inclusão de reports de credit portability para server |
| GET | `/report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285` | Consulta de um report de credit portability |
| POST | `/token-fresh/` | Geração de novo Token de autênticação |
| POST | `/token/` | Obtenção de Token de autênticação ativo |
| POST | `/report-api/v1/payments/status` | Inclusão de reports de payment status |
| GET | `/report-api/v1/payments/status/{paymentId}` | Consulta de um report específico usando identificador |
| POST | `/report-api/v2/report` | Untitled Endpoint |

## POST /report-api/v1/private/report/

Inclusão de reportes na plataforma. Ao enviar um lote de reportes, a plataforma vai fazer o processo de validação de cada reporte de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso **todos** dos reportes enviados forem aceitos. Caso pelo menos 1 reporte esteja inconsistente, o status de retorno será 207 - veja documentação de cada status de retorno para mais informações. 

Os dados inseridos na API de Reporte são sempre processados de maneira assíncrona, e sua persistência se utiliza de consistência posterior (eventual consistency), portanto, um registro tem um tempo de processamento em que ele não estará disponível para consulta até que ele seja persistido.

O limite de reportes de cada envio de lote é de 5.000 entradas no array.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[] «oneOf 1»` | ClientReportRequest |  |  |  | Representa os dados que deverão ser enviados para a inclusão de reportes pelo lado do Client (iniciador da chamada). Informações adicionais sobre cada campo podem ser encontradas na documentação funcional em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#Modelos-para-reportes-Private](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#Modelos-para-reportes-Private) |
| `[].fapiInteractionId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | UUID que identifica uma transação específica entre dois participantes. Esse dado pode ser encontrado no header x-fapi-interaction-id informado pelo Client e devolvido pelo Server. Mais informações em [Cabeçalhos HTTP](https://openbanking-brasil.github.io/areadesenvolvedor/#cabecalhos-http) na documentação do Open Finance Brasil. O envio dessa informação é obrigatório, exceto nos casos ontem ela não esteja disponível como, por exemplo, em respostas com status 5xx, ou em chamadas que terminaram por timeout onde o reporte tem que ser enviado, mas sem esse atributo. Nos demais cenários, o envio é obrigatório. |
| `[].endpoint` | string | sim | `format=uri` |  | Identificação do endpoint que foi utilizado na transação reportada. A identificação do endpoint deve estar entre as entradas desse enum para ser considerado válido. Nesse campo não deve ser utilizado o path da requisição original, uma vez que ao comparar com os valores dessa enum, ele não será considerado válido.<br>A lista de endpoints aceitos pela PCM pode ser encontrada em https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1069350926/Endpoints+aceitos+pela+PCM |
| `[].statusCode` | integer | sim | `format=int32 minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `[].httpMethod` | string | sim |  | GET, POST, PUT, DELETE, PATCH | Método HTTP da solicitação. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | ID de correlação que identifica uma sequência de chamadas inter-relacionadas no ecossistema. Diferente do fapiInteractionId que serve para identificar cada par request-response (interação), o identificador de correlação serve para ligar diferentes reportes quando estes representam uma jornada ou uma sequência de chamadas. Este valor é de livre provimento pelo reportador. |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].processTimespan` | integer | sim | `format=int16` |  | Tempo em milissegundos inteiros decorrido desde o registro do timestamp até a chegada do primeiro byte da resposta do server. |
| `[].clientSSId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador do software statement de onde a chamada foi disparada. A PCM garante que foi esta orgId que obteve o token de acesso utilizado neste reporte. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização **de onde** a chamada foi disparada |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização **para onde** a chamada foi feita |
| `[].endpointUriPrefix` | string | sim | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Endereço do servidor de destino da chamada, incluindo o prefixo quando houver. O formato do campo deverá ser o seguinte: `https://{host}/{prefixo}`, sendo:<br>* `host`: endereço FQDN do servidor de destino<br>* `prefixo`: toda a parte do path que vem antes da string `/open-banking`<br>Exemplos:<br>1. Para uma requisição em `https://openbanking.instituicao-1.com.br/opbk/open-banking/products-services/v1/business-accounts`, o dado a ser enviado é `https://openbanking.instituicao-1.com.br/opbk`.<br>1. Para uma requisição em `https://openbanking.instituicao-2.com.br/open-banking/products-services/v1/business-accounts`, o dado a ser enviado é `https://openbanking.instituicao-1.com.br/`.<br>Nos reportes relativos aos endpoints /token e /register este campo deverá conter a URL inteira do request.<br>Exemplos: `https://oauth2.cartaodummy.opf.instituicao/as/token.oauth2` `https://instituicao.com.br/orgs/instituicao/reg` |
| `[].role` | string | sim |  | CLIENT, SERVER | ENUM indicando se o reporte que está sendo enviado apresenta a visão do server ou do client. Obrigatório valor "CLIENT" |
| `[].additionalInfo` | object | sim |  |  | Informações adicionais sobre o reporte deste endpoint/método. Possui característica variável. As regras de preenchimento estão na documentação funcional em [openfinancebrasil](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#additionalInfo).<br>Caso não exista o campo enviar como um objeto vazio:  {} |
| `[].additionalInfo.consentId` | string | não |  |  | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Deve ser preenchido com a mesma string obtida no campo `.data.consentId` retornado após a chamada inicial na API "POST /consent". *Ao reportar o uso de um endpoint /token, o identificador único de consentimento só será reportado nos casos em que "grant_type" é do tipo "authorization_code" ou do tipo "refresh_token", uma vez que esta informação de consentId é inexistente quando "grant_type" é do tipo |
| `[].additionalInfo.personType` | string | não |  |  | Identifica a natureza do solicitante em uma transação ou consentimento.<br>Deve ser preenchida baseado no tipo de pessoa responsável pelo consentimento. Deverá ser obserdado se `.data.businessEntity` estiver preenchido no payload, se estiver então preencher com "PJ", se não estiver então preencher com "PF" |
| `[].additionalInfo.localInstrument` | string | não |  | MANU, DICT, INIC, AUTO, QRDN, QRES | Especifica a forma de iniciação do pagamento.<br>Deve ser preenchido com a mesma string informada no payload ".data.localInstrument" |
| `[].additionalInfo.status` | string | não |  |  | Registra os códigos de erro detalhados de uma requisição que resultou em um erro HTTP (série 4xx ou 5xx).<br>Identifica o status atual do recurso (como um consentimento ou um pagamento) que está sendo reportado.<br>Deve ser preenchido com a mesma string obtida no ".data.status" |
| `[].additionalInfo.clientIp` | string | não |  |  | Deve ser preenchido com o Endereço IPv4 ou IPv6 do client que fez a requisição |
| `[].additionalInfo.rejectReason` | string | não |  |  | Deve ser preenchido com a mesma string obtida no ".data.rejectionReason.code" |
| `[].additionalInfo.errorCodes` | string | não |  |  | Registra os códigos de erro detalhados de uma requisição que resultou em um erro HTTP (série 4xx ou 5xx).<br>Caso o HTTP Code seja 4XX ou 5XX, esse campo deve ser preenchido com a lista das strings obtidas em ".errors[].code" . Não havendo string, deve ser enviada uma lista vazia. |
| `[].additionalInfo.webhookEnable` | string | não |  |  | Indica o identificador x-webhook-interaction-id quando uma requisição GET é realizada após o estímulo de um webhook.<br>Indica se há URLs de webhook configuradas em uma requisição.<br>Deve ser preenchido com o valor booleano TRUE caso haja pelo menos um item indicado na lista do campo ".webhook_uris" no payload, caso contrário deverá ser preenchido com o valor booleano FALSE |
| `[].additionalInfo.webhookInteractionId` | string | não |  |  | Caso o GET esteja sendo feito após o estímulo do webhook, o x-webhook-interaction-id deverá ser indicado |
| `[].additionalInfo.enrollmentId` | string | não |  |  | Identificador usado para registrar uma jornada ou um vínculo inicial.<br>Deve ser preenchido com a mesma string obtida no campo `.data.enrollmentId` retornado após a chamada inicial na API "POST /enrollments". *Ao reportar o uso de um endpoint /token, o identificador único de consentimento só será reportado nos casos em que "grant_type" é do tipo "authorization_code" ou do tipo "refresh_token", uma vez que esta informação de enrollmentId é inexistente quando "grant_type" é do tipo "client_credentials". |
| `[].additionalInfo.authenticatorAttachment` | string | não |  |  | Descreve como o autenticador (por exemplo, um dispositivo FIDO) está anexado ao cliente que realiza a autenticação (ex: platform para autenticadores integrados como Face ID ou cross-platform para chaves de segurança USB). Deve ser preenchido com a mesma string definida em ".data.authenticatorAttachment". |
| `[].additionalInfo.platform` | string | não |  |  | Deve ser preenchido com a mesma string definida em ".data.platform" |
| `[].additionalInfo.rp` | string | não |  |  | Relying Party" (RP) onde reside originalmente na requisição FIDO.<br>Deve ser preenchido com a mesma string definida em ".data.rp" |
| `[].additionalInfo.rejectionReasonCode` | string | não |  |  | Código da razão pela qual um consentimento ou pagamento foi rejeitado.<br>Deve ser preenchido com a mesma string obtida no ".data.rejectionReason.code" |
| `[].additionalInfo.rejectionReasonDetail` | string | não |  |  | Detalhe mais específico sobre a rejeição de um consentimento ou pagamento.<br>Deve ser preenchido com a mesma string obtida no ".data.rejectionReason.detail" |
| `[].additionalInfo.authorisationFlow` | string | não |  |  | Identifica o modo de pagamento acionado no consentimento.<br>Identifica o fluxo de autorização em que um pagamento ou operação foi solicitado.<br>Deve ser preenchido com a mesma string obtida no ".data.authorisationFlow" |
| `[].additionalInfo.paymentType` | string | não |  | IMMEDIATE, SCHEDULED, RECURRENT, SWEEPING, AUTOMATIC, WITHDRAW, CHANGE | Identifica o modo de pagamento acionado no consentimento<br>1. Envio obrigatório para a role Client​<br>2. Conteudo ENUM do novo campo varia de acordo com o endpoint conforme tabela. |
| `[].additionalInfo.dropReason` | string | não |  |  | Regras:<br>• O campo dropReason deve ser adicionado nas informações do campo additionalInfo que deverá ser enviado no reporte do provedor do serviço consumido (papel SERVER)<br>• O reporte deverá ser feito por todos os transmissores de dados e detentoras de conta. Para os casos em que ocorram falhas técnicas que impossibilitem a verificação do CPF/CNPJ (incluindo, mas não se limitando, a erros HTTP 4xx, 500 ou timeout na resposta), o reporte deve ser realizado com o valor NO_CREDENTIAL, Em jornadas de múltipla alçada de pessoas jurídicas, quando a autenticação é bem-sucedida mas os poderes constituídos são insuficientes para finalização do Hybrid Flow, deve-se usar NO_AUTHORITY.<br>Diretrizes:<br>• NONE: quando o CPF (loggedUser) / CNPJ (businessEntity) possui credencial autenticadora e poderes suficientes para prosseguir o fluxo monitorado - exemplo: PF, cliente, que possui credencial ativa, mas não se autenticou; cliente que se autenticou utilizando a credencial correta.<br>• NO_CREDENTIAL: quando o CPF (loggedUser) / CNPJ (businessEntity) não for cliente ou não possuir credencial válida/ativa para prosseguir no fluxo monitorado ou quando o HTTP response code for diferente de 201.<br>• NO_AUTHORITY: quando o CPF (loggedUser) / CNPJ (businessEntity) consegue se autenticar, mas não dispõe de poderes ou alçadas para prosseguir no fluxo de compartilhamento de dados e serviços.<br>• NO_AUTHORITY_PERSON_MISMATCH: quando o CPF (loggedUser) não possui relação com a credencial utilizada na etapa de autenticação do Hybrid Flow - exemplo: consentimento criado para um CPF e autenticado por outro; criado para um CNPJ e autenticado por CPF sem relação com o CNPJ. |
| `[].additionalInfo.grantType` | string | não |  | AUTHORIZATION_CODE, REFRESH_TOKEN, CLIENT_CREDENTIALS | O valor deste campo deve ser o valor enviado no campo grant_type da chamada ao endpoint de token<br>AUTHORIZATION_CODE: Utilizado na autorização de acesso a um recurso por meio de login de usuário<br>REFRESH_TOKEN: Utilizado para obter um novo token de acesso quando o token anterior expira<br>CLIENT_CREDENTIALS: Utilizado na autorização de acesso entre aplicações onde não há a figura do usuário |
| `[].additionalInfo.cancelledFrom` | string | não |  | INICIADORA, DETENTORA | Identifica origem da rejeição ou revogação de um vínculo de dispositivo. |
| `[].additionalInfo.interval` | string | não |  |  | Periodicidade que a recorrência foi definida (semanal, trimestral, anual...)​.<br>Regras:<br>Preencher com o valor do campo "interval"​ |
| `[].additionalInfo.amountType` | string | não |  | FIXO, VARIAVEL | Valida se o serviço contratado possui maior conversão em relação ao tipo do valor definido, sendo ele fixo ou variável​. |
| `[].additionalInfo.isFirstPayment` | string | não |  | TRUE, FALSE | Valida se o serviço possui um pagamento associado na adesão. |
| `[].additionalInfo.hasMinimumAmount` | string | não |  | TRUE, FALSE | Valida se possui o valor mínimo definido pelo usuário recebedor​. |
| `[].additionalInfo.isRetryAccepted` | string | não |  |  | Identifica se foi autorizado a tentativas de pagamento em dias subsequentes na situação de falha do pagamento da recorrência<br>Regras:<br>Preencher com o valor do campo "isRetryAccepted"​ |
| `[].additionalInfo.recurringPaymentId` | string | não |  |  | Contagem de acionamentos feitos no pagamento<br>Regras:<br>Para Pagamentos v4: Preencher com o valor do campo "/data/paymentId"<br>Para Pagamentos Automáticos v2: Preencher com o valor do campo "/data/recurringPaymentId"​ |
| `[].additionalInfo.paymentReference` | string | não |  |  | Identifica a referência do pagamento no tempo (semanal, mensal, trimestral...).<br>Regras:​<br>Preencher com o valor do campo "paymentReference" |
| `[].additionalInfo.originalRecurringPaymentId` | string | não |  |  | Identifica o primeiro pagamento da recorrência em relação as retentativas​.<br>Regras:<br>Preencher com o valor do campo "originalRecurringPaymentId"​ |
| `[].additionalInfo.cancellationReason` | string | não |  |  | Identifica o estado que o pagamento estava quando foi cancelado​.<br>Regras:<br>Preencher com o valor do campo "cancellation.reason" |
| `[].additionalInfo.nfcPayment` | string | não |  | TRUE, FALSE | Indica se o pagamento foi realizado via NFC.<br>Regras:<br>Preencher com o valor do campo "nfcPayment" |
| `[].additionalInfo.revocationReasonCode` | string | não |  |  | Código indicador do motivo da revogação<br>1. Envio obrigatório para as roles Server e Client |
| `[].additionalInfo.revocationReasonDetail` | string | não |  |  | Detalhe sobre o motivo de revogação indicado no campo<br>1. Envio obrigatório para a role Server e Client |
| `[].additionalInfo.revokedBy` | string | não |  | INICIADORA, USUARIO, DETENTORA | Quem iniciou a solicitação de revogação<br>1. Envio obrigatório para a role Server e Client |
| `[].additionalInfo.revokedFrom` | string | não |  | INICIADORA, DETENTORA | Canal onde iniciou-se o processo de revogação<br>1. Envio obrigatório para a role Server e Client |
| `[].additionalInfo.rejectedBy` | string | não |  | NICIADORA, USUARIO, DETENTORA | Quem iniciou a solicitação de rejeição<br>1. Envio obrigatório para a role Server e Client |
| `[].additionalInfo.rejectedFrom` | string | não |  | INICIADORA, DETENTORA | Canal onde iniciou-se o processo de rejeição<br>1. Envio obrigatório para a role Server e Client |
| `[].additionalInfo.statusSummary` | object | não |  |  | Sumarização das quantidades de reportes por status |
| `[].additionalInfo.statusSummary.available` | string | não |  |  | Disponível |
| `[].additionalInfo.statusSummary.unavailable` | string | não |  |  | Indisponível |
| `[].additionalInfo.statusSummary.temporarilyUnavailable` | string | não |  |  | Temporariamente indisponível |
| `[].additionalInfo.statusSummary.pendingAuthorisation` | string | não |  |  | Pendente de autorização |
| `[].additionalInfo.companyProfileInfo` | object | não |  |  | Porte do client PJ e natureza jurídica |
| `[].additionalInfo.companyProfileInfo.naturezaJurídica` | string | não |  |  | Natureza jurídica |
| `[].additionalInfo.companyProfileInfo.porteEmpresa` | string | não |  |  | Porte do empresa |
| `[].additionalInfo.paymentDate` | string | não |  |  | Data em que o pagamento será realizado. |
| `[].additionalInfo.paymentSchedule` | string | não |  |  | Estrutura responsável pela parametrização dos pagamentos que acontecerão sob aquele consentimento |
| `[].additionalInfo.paymentList` | array<object> | não | `minItems=0 maxItems=60` |  | Lista de dados de pagamentos com agendamentos recorrentes |
| `[].additionalInfo.paymentList[].paymentId` | string | não |  |  | Código ou identificador único informado pela instituição detentora da conta para representar a iniciação de pagamento​. |
| `[].additionalInfo.paymentList[].consentId` | string | não |  |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada​. |
| `[].additionalInfo.paymentList[].statusUpdateDateTime` | string | não |  |  | Data e hora da última atualização da iniciação de pagamento. |
| `[].additionalInfo.paymentList[].status` | string | não |  |  | Estado atual do pagamento. |
| `[].additionalInfo.paymentList[].rejectionReasonCode` | string | não |  |  | Código identificador do motivo de rejeição. Deve ser enviado vazio se não houver conteúdos, seguindo a mesma regra da API de negócio relacionada |
| `[].additionalInfo.paymentList[].rejectionReasonDetail` | string | não |  |  | Detalhe sobre o código identificador do motivo de rejeição. Deve ser enviado vazio se não houver conteúdos, seguindo a mesma regra da API de negócio relacionada |
| `[].additionalInfo.recurringPaymentDate` | string | não |  |  | Data em que o pagamento será realizado |
| `[].additionalInfo.referenceStartDate` | string | não |  |  | Data prevista para o início do ciclo de cobrança dos pagamentos associados à recorrência |
| `[].additionalInfo.recurringConsentId` | string | não |  |  | Autorizar o consentimento para pix automáticos |
| `[].additionalInfo.journeyIsLinked` | string | não |  |  | indica que o consentimento é vinculado a outro em Jornada Otimizada |
| `[].additionalInfo.journeyLinkId` | string | não |  |  | Identifica o consentimento de dados vinculado a uma Jornada Otimizada. Deve ser preenchido com a mesma string enviada ou recebida no campo “.data.journey.linkId”, retornado após a chamada inicial na API “POST /enrollments” em caso de Jornada Otimizada. |
| `[].additionalInfo.authorisationFlowIntent` | string | não |  | HYBRID_FLOW, CIBA_FLOW , FIDO_FLOW | Identificar o fluxo de autorização através do campo adicional de intenção do fluxo de autorização |
| `[].additionalInfo.tokenId` | string | não |  |  | Identificador único e criptograficamente seguro do token utilizado no consumo da API. |
| `[] «oneOf 2»` | ServerReportRequest |  |  |  | Representa os dados que deverão ser enviados para a inclusão de reportes pelo lado do Server (receptor da chamada). Informações adicionais sobre cada campo podem ser encontradas na documentação funcional em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#Modelos-para-reportes-Private](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#Modelos-para-reportes-Private) |
| `[].fapiInteractionId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | UUID que identifica uma transação específica entre dois participantes. Esse dado pode ser encontrado no header x-fapi-interaction-id que é informado pelo Client e devolvido pelo Server. Mais informações em [Cabeçalhos HTTP](https://openbanking-brasil.github.io/areadesenvolvedor/#cabecalhos-http) na documentação do Open Finance Brasil. |
| `[].endpoint` | string | sim | `format=uri` |  | Identificação do endpoint que foi utilizado na transação reportada. A identificação do endpoint deve estar entre as entradas desse enum para ser considerado válido. Nesse campo não deve ser utilizado o path da requisição original, uma vez que ao comparar com os valores dessa enum, ele não será considerado válido. |
| `[].statusCode` | integer | sim | `format=int32 minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `[].httpMethod` | string | sim |  | GET, POST, PUT, DELETE, PATCH | Método HTTP da solicitação. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Não utilizado pelo server. |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi recebida, imediatamente antes do primeiro byte enviado na requisição. |
| `[].processTimespan` | integer | sim | `format=int16` |  | Tempo em milissegundos inteiros decorrido desde o registro do timestamp até a finalização do envio dos dados. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização **de onde** a chamada foi disparada |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização **para onde** a chamada foi feita. A PCM garante que foi esta orgId que obteve o token de acesso utilizado neste reporte. |
| `[].role` | string | sim |  | CLIENT, SERVER | ENUM indicando se o reporte que está sendo enviado apresenta a visão do server ou do client. Obrigatório valor "SERVER" |
| `[].additionalInfo` | object | não |  |  | Informações adicionais sobre o reporte deste endpoint/método. Possui característica variável. As regras de preenchimento estão na documentação funcional em [openfinancebrasil](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#additionalInfo).<br>Caso não exista o campo enviar como um objeto vazio:  {} |
| `[].additionalInfo.dropReason` | string | não |  | NO_AUTHORITY, NO_AUTHORITY_PERSON_MISMATCH, NO_CREDENTIAL, NONE | Regras:<br>• O campo dropReason deve ser adicionado nas informações do campo additionalInfo que deverá ser enviado no reporte do provedor do serviço consumido (papel SERVER)<br>• O reporte deverá ser feito por todos os transmissores de dados e detentoras de conta. Para os casos em que ocorram falhas técnicas que impossibilitem a verificação do CPF/CNPJ (incluindo, mas não se limitando, a erros HTTP 4xx, 500 ou timeout na resposta), o reporte deve ser realizado com o valor NO_CREDENTIAL, Em jornadas de múltipla alçada de pessoas jurídicas, quando a autenticação é bem-sucedida mas os poderes constituídos são insuficientes para finalização do Hybrid Flow, deve-se usar NO_AUTHORITY.<br>Diretrizes:<br>• NONE: quando o CPF (loggedUser) / CNPJ (businessEntity) possui credencial autenticadora e poderes suficientes para prosseguir o fluxo monitorado - exemplo: PF, cliente, que possui credencial ativa, mas não se autenticou; cliente que se autenticou utilizando a credencial correta.<br>• NO_CREDENTIAL: quando o CPF (loggedUser) / CNPJ (businessEntity) não for cliente ou não possuir credencial válida/ativa para prosseguir no fluxo monitorado ou quando o HTTP response code for diferente de 201.<br>• NO_AUTHORITY: quando o CPF (loggedUser) / CNPJ (businessEntity) consegue se autenticar, mas não dispõe de poderes ou alçadas para prosseguir no fluxo de compartilhamento de dados e serviços.<br>• NO_AUTHORITY_PERSON_MISMATCH: quando o CPF (loggedUser) não possui relação com a credencial utilizada na etapa de autenticação do Hybrid Flow - exemplo: consentimento criado para um CPF e autenticado por outro; criado para um CNPJ e autenticado por CPF sem relação com o CNPJ. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400

O formato do corpo da requisição não é um array.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 401

Ocorre quando uma requisição não é autorizada pelo gateway, e acontece quando o token não é enviado ou está inválido.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 403

Ocorre quando um cliente já previamente identificado (autenticado) não é autorizado a acessar um determinado recurso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 406

Ocorre quando um cliente já previamente identificado (autenticado) não é autorizado a acessar um determinado recurso.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 413



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 415



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 429



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 500



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |


## GET /report-api/v1/private/report/{fapiInteractonId}

Operação que permite a consulta de um reporte em específico mediante um identificador. A busca por reportes estará sempre no contexto do usuário representado pelo token de acesso, ou seja, o _participante_ só terá acesso a reportes em que instituição que ele pertence é parte, seja como client ou como server.

O processamento do registro ocorre de maneira assíncrona, o que pode gerar um cenário de consistência eventual: caso a consulta seja feita imediatamente após a inclusão, é possível que o registro ainda não esteja disponível para consulta.

Segurança: bearer []

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `fapiInteractonId` | path | sim | `type=string` |  |

### Resposta 200



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único do registro criado na Plataforma de Coleta de Métricas. |
| `pairedReportId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Esse atributo indica o reportId do registro que forma uma correlação com o presente registro. Se essa informação existir, o status do registro atual deverá ser PAIRED |
| `status` | string | não |  | DISCARDED, SINGLE, ACCEPTED, UNPAIRED, PAIRED_INCONSISTENT, PAIRED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>SINGLE: O status SINGLE indica que o reporte em questão não tem uma contraparte. Ele é utilizado em casos onde a conciliação entre dois reportes não é possível.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento.<br>UNPAIRED: O status UNPAIRED significa que o reporte atual não possui uma correspondência em outro reporte através do atributo fapiInteractionId. Indica um reporte divergente.<br>PAIRED_INCONSISTENT: O status PAIRED_INCONSISTENT significa que o reporte corrente possui uma contraparte com o mesmo fapiInteractionId, mas os demais dados estão inconsistentes. Indica um reporte divergente.<br>PAIRED: Indica que o reporte tem uma contraparte com o mesmo fapiInteractionId e os demais dados estão conciliados. Representa o estado final desejado em um fluxo correto. |
| `createdAt` | string | não | `format=date-time maxLength=28` |  | Carimbo do tempo do momento da criação do registro |
| `updatedAt` | string | não | `format=date-time maxLength=28` |  | Carimbo do tempo do momento da última atualização do registro |

### Resposta 401



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |

### Resposta 403



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |

### Resposta 404



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |
| `request_id` | string | sim |  |  |  |

### Resposta 406



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |

### Resposta 429



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |

### Resposta 500



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |


## POST /report-api/v2/hybrid-flow/client/redirect-to-server

Inclusão do report de início de redirecionamento de um usuário do receptor/iniciador para a transmissora/detentora. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o report enviado seja aceito. Caso seja obtido um status HTTP diferente, a integração deve ser corrigida. Observe no response body o detalhamento do erro e corrija a implementação.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo |
| `[].uriAuthorizationEndpoint` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Endpoint utilizado para o redirecionamento do usuário conforme cadastrado pela transmissora/detentora no arquivo .well-known/openid-configuration sem qualquer parâmetro introduzido pelo sistema da receptora/iniciadora. Caso a URI tenha mais de 200 caracteres de extensão, truncar. |
| `[].platform` | string | sim |  | BROWSER, APP | Identifica a plataforma utilizada |
| `[].osVersion` | string | sim |  |  | Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, IOS, ANDROID, OTHER, WINDOWS | Versão do Sistema Operacional utilizado |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificator único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, SINGLE, ACCEPTED, UNPAIRED, PAIRED_INCONSISTENT, PAIRED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>SINGLE: O status SINGLE indica que o reporte em questão não tem uma contraparte. Ele é utilizado em casos onde a conciliação entre dois reportes não é possível.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento.<br>UNPAIRED: O status UNPAIRED significa que o reporte atual não possui uma correspondência em outro reporte através do atributo fapiInteractionId. Indica um reporte divergente.<br>PAIRED_INCONSISTENT: O status PAIRED_INCONSISTENT significa que o reporte corrente possui uma contraparte com o mesmo fapiInteractionId, mas os demais dados estão inconsistentes. Indica um reporte divergente.<br>PAIRED: Indica que o reporte tem uma contraparte com o mesmo fapiInteractionId e os demais dados estão conciliados. Representa o estado final desejado em um fluxo correto. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400

O formato do corpo da requisição não é um array.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406

Ocorre quando um cliente espera uma resposta diferente de application/json usando o header Accept

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 415

Ocorre quando uma requisição envia um Content Type diferente de application/json

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 429

Ocorre quando o servidor atinge o limite de requisições (atualmente, 300 req/s).

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 500

É devolvido quando ocorre um erro não identificado no servidor

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |


## POST /report-api/v2/hybrid-flow/server/redirect-target

Inclusão de report de chegada de usuário em sistema da transmissora/dentendora para autenticação. Deve ser enviado antes da autenticação do usuário. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o reporte enviado seja aceito.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo<br>exemplos:<br>pós POST /open-banking/payments/v4/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /open-banking/consents/v3/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /automatic-payments/v1/recurring-consents utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /automatic-payments/v1/pix/recurring-payments utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /open-banking/enrollments/v1/enrollments utilizar a string obtida/enviada em data.enrollmentId |
| `[].uriAuthorizationEndpoint` | string | não | `maxLength=200 pattern=pattern: ^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Endpoint utilizado para o redirecionamento do usuário conforme cadastrado pela transmissora/detentora no arquivo .well-known/openid-configuration sem qualquer parâmetro introduzido pelo sistema da receptora/iniciadora. Caso a URI tenha mais de 200 caracteres de extensão, truncar. |
| `[].osVersion` | string | sim |  |  | Versão do Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, WINDOWS, IOS, ANDROID, OTHER | Sistema Operacional utilizado |
| `[].type` | string | sim |  | AWAITING_HANDOFF, AWAITING_USER_AUTH, AWAITING_REDIRECT_TO_APP | Tipo do fluxo de Hybridflow |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificator único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v2/hybrid-flow/server/authenticated

Inclusão de report de autenticação na plataforma que deverá ser enviado após o client se autenticar / entrar no app e antes de autorizar o consentimento. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o reporte enviado seja aceito.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo<br>exemplos:<br>pós POST /open-banking/payments/v4/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /open-banking/consents/v3/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /automatic-payments/v1/recurring-consents utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /automatic-payments/v1/pix/recurring-payments utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /open-banking/enrollments/v1/enrollments utilizar a string obtida/enviada em data.enrollmentId |
| `[].platform` | string | sim |  | BROWSER, APP | Identifica a plataforma utilizada |
| `[].osVersion` | string | sim |  |  | Versão do Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, IOS, ANDROID, OTHER, WINDOWS | Sistema Operacional utilizado |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificator único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificator único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, SINGLE, ACCEPTED, UNPAIRED, PAIRED_INCONSISTENT, PAIRED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v2/hybrid-flow/server/redirect-to-client

Inclusão de report de redirecionamento do usuário de volta para receptora/iniciadora. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o reporte enviado seja aceito.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo<br>exemplos:<br>pós POST /open-banking/payments/v4/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /open-banking/consents/v3/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /automatic-payments/v1/recurring-consents utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /automatic-payments/v1/pix/recurring-payments utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /open-banking/enrollments/v1/enrollments utilizar a string obtida/enviada em data.enrollmentId |
| `[].uri_callback` | string | sim | `format=uri maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | URI específico fornecido como endpoint de retorno de chamada. Preencher com a uri_callback registrada pelo sistema consumidor durante o DCR/DCM. Caso a URI tenha mais de 200 caracteres de extensão, truncar. |
| `[].platform` | string | sim |  | BROWSER, APP | Identifica a plataforma utilizada |
| `[].osVersion` | string | sim |  |  | Versão do Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, IOS, ANDROID, OTHER, WINDOWS | Sistema Operacional utilizado |
| `[].type` | string | sim |  | AUTHORISED, REJECTED | Tipo do fluxo de Hybridflow |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificator único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>SINGLE: O status SINGLE indica que o reporte em questão não tem uma contraparte. Ele é utilizado em casos onde a conciliação entre dois reportes não é possível.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento.<br>UNPAIRED: O status UNPAIRED significa que o reporte atual não possui uma correspondência em outro reporte através do atributo fapiInteractionId. Indica um reporte divergente.<br>PAIRED_INCONSISTENT: O status PAIRED_INCONSISTENT significa que o reporte corrente possui uma contraparte com o mesmo fapiInteractionId, mas os demais dados estão inconsistentes. Indica um reporte divergente.<br>PAIRED: Indica que o reporte tem uma contraparte com o mesmo fapiInteractionId e os demais dados estão conciliados. Representa o estado final desejado em um fluxo correto. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207: igual à de `POST /report-api/v2/hybrid-flow/server/redirect-target 207`

### Resposta 400: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v2/hybrid-flow/client/redirect-target-with-errors

Inclusão do report de retorno do usuário pelo Hybrid Flow contendo o código de erro. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o reporte enviado seja aceito.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo<br>exemplos:<br>pós POST /open-banking/payments/v4/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /open-banking/consents/v3/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /automatic-payments/v1/recurring-consents utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /automatic-payments/v1/pix/recurring-payments utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /open-banking/enrollments/v1/enrollments utilizar a string obtida/enviada em data.enrollmentId |
| `[].platform` | string | sim |  | BROWSER, APP | Identifica a plataforma utilizada |
| `[].osVersion` | string | sim |  |  | Versão do Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, IOS, ANDROID, OTHER, WINDOWS | Sistema Operacional utilizado |
| `[].error` | string | sim |  |  | Código de erro retornado no payload do Hybrid Flow |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200: igual à de `POST /report-api/v2/hybrid-flow/server/redirect-to-client 200`

### Resposta 207: igual à de `POST /report-api/v2/hybrid-flow/server/redirect-target 207`

### Resposta 400: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v2/hybrid-flow/client/redirect-target-without-errors

Inclusão de report de retorno de usuário pelo Hybrid Flow com sucesso. Ao enviar um report, a Plataforma vai fazer o processo de validação de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso o reporte enviado seja aceito.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | O consentId deve ser preenchido com a mesma string do identificador único de um fluxo de consentimento de dados, de pagamento ou de vínculo<br>exemplos:<br>pós POST /open-banking/payments/v4/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /open-banking/consents/v3/consents utilizar a string obtida/enviada em data.consentId<br>pós POST /automatic-payments/v1/recurring-consents utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /automatic-payments/v1/pix/recurring-payments utilizar a string obtida/enviada em data.recurringConsentId<br>pós POST /open-banking/enrollments/v1/enrollments utilizar a string obtida/enviada em data.enrollmentId |
| `[].platform` | string | sim |  | BROWSER, APP | Identifica a plataforma utilizada |
| `[].osVersion` | string | sim |  |  | Versão do Sistema Operacional utilizado |
| `[].os` | string | sim |  | LINUX, MACOS, UNIX, IOS, ANDROID, OTHER, WINDOWS | Sistema Operacional utilizado |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | A ser enviado vazio caso o report seja da mesma instituição que obteve o token para uso da PCM e, caso contrário, deve ser preenchido com o organasationId da instituição filha para o qual a instituição mãe está fazendo o report. |

### Resposta 200: igual à de `POST /report-api/v2/hybrid-flow/server/authenticated 200`

### Resposta 207: igual à de `POST /report-api/v2/hybrid-flow/server/redirect-target 207`

### Resposta 400: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v1/opendata/report

Inclusão de reportes de dados abertos na plataforma. Ao enviar um lote de reportes, a plataforma vai fazer o processo de validação sintática de cada reporte de maneira síncrona e devolver o resultado dessa validação na resposta. O status HTTP de retorno será 200 caso **todos** dos reportes enviados forem aceitos. Caso pelo menos 1 reporte esteja inconsistente, o status de retorno será 207 - veja documentação de cada status de retorno para mais informações. 

Os dados inseridos na API de Reporte são sempre processados de maneira assíncrona, e sua persistência se utiliza de consistência posterior (eventual consistency), portanto, um registro tem um tempo de processamento em que ele não estará disponível para consulta até que ele seja persistido.

O limite de registros de cada lote é de 5.000 registros.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].endpoint` | string | sim |  |  | Identificação do endpoint que foi utilizado na transação reportada. A identificação do endpoint deve estar entre as entradas desse enum para ser considerado válido. Nesse campo não deve ser utilizado o path da requisição original, uma vez que ao comparar com os valores dessa enum, ele não será considerado válido.<br>A lista de endpoints aceitos pela PCM pode ser encontrada em https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1069350926/Endpoints+aceitos+pela+PCM |
| `[].statusCode` | integer | sim | `format=int32 minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `[].httpMethod` | string | sim |  | GET, POST, PUT, PATCH, DELETE | Método HTTP da solicitação. |
| `[].timestamp` | string | sim | `format=date-time maxLength=28` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi recebida. |
| `[].processTimespan` | integer | sim | `format=int16` |  | Tempo em milissegundos inteiros decorrido desde o recebimento do request até o momento imediatamente anterior ao envio do primeiro byte da resposta. |
| `[].additionalInfo` | object | sim |  |  | Informações adicionais sobre o reporte deste endpoint/método. Possui característica variável. As regras de preenchimento estão na documentação funcional em [openfinancebrasil](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/37879861/Reporte#additionalInfo).<br>Caso não exista o campo enviar como um objeto vazio:  {} |
| `[].additionalInfo.clientIp` | string | não |  |  | Endereço IP do cliente que efetuou a chamada |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400: igual à de `POST /report-api/v1/private/report/ 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 413: igual à de `POST /report-api/v1/private/report/ 413`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v1/consents/stock

A API Consents recebe o estoque de consentimento fornecido pelas organizações através de autorreporte diário, com endpoint único para os papéis Client e Server.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `date` | string | sim | `format=date-time maxLength=10` |  | Data UTC no formato ISO8601 (YYYY-MM-DD) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. Deve conter a data a que se referem os dados de consentimento enviados na mensagem. |
| `orgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Organização de envio da mensagem referente ao papel do Transmissor ou Receptor, conforme Role, a ser preenchido a partir do Certificado. |
| `role` | string | sim |  | CLIENT, SERVER | ENUM indicando se o reporte que está sendo enviado apresenta a visão do SERVER ou do CLIENT. |
| `scope` | string | sim |  | DADOS | Escopo do reporte, a se preenchido com a role 'Dados' |
| `totalCustomerPF` | number | não |  |  | Total de clientes PF com consentimentos ativos. Formato: Númerico inteiro natural |
| `totalCustomerPJ` | number | não |  |  | Total de clientes PJ com consentimentos ativos. Formato: Númerico inteiro natural |
| `consentsStockList` | array<object> | sim | `minItems=1` |  |  |
| `consentsStockList[].clientOrgId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização de onde a chamada foi disparada. |
| `consentsStockList[].serverOrgId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização para onde a chamada foi feita. |
| `consentsStockList[].totalActiveConsents` | number | não |  |  | Estoque total de consentimentos ativos, correspondendo ao número de consentimentos totais válidos até a data de referência. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `status` | string | sim |  | ACCEPTED, DISCARDED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM |

### Resposta 400

O formato do corpo da requisição não é um objeto.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 413: igual à de `POST /report-api/v1/private/report/ 413`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v1/credit-portabilities/client

A API de Portabilidade de Crédito fornece operações que permitem a inclusão de reportes relativos ao processo de solicitação de Portabilidade de Crédito entre instituições do ecossistema do Open Finance.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].timestamp` | string | sim | `format=date-time pattern=^\d{4}-\d{2}-\d{2}T(?:[01]\d\|2[0-3]):[0-5]\d:[0-5]\d(?:\.\d+)?(?:Z\|[+-][01]\d:[0-5]\d)$` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].fapiInteractionId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | O envio dessa informação é obrigatório, exceto nos casos onde ela não esteja disponível como, por exemplo, em respostas com status 5xx, ou em chamadas que terminaram por timeout onde o reporte tem que ser enviado, mas sem esse atributo. Nos demais cenários, o envio é obrigatório. |
| `[].clientSSId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador do software statement de onde a chamada foi disparada. A PCM garante que foi esta orgId que obteve o token de acesso utilizado neste reporte. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização de onde a chamada foi disparada. |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização para onde a chamada foi feita. |
| `[].endpoint` | string | sim |  |  | Identificação do endpoint que foi utilizado na transação reportada. A identificação do endpoint deve estar entre as entradas desse enum para ser considerado válido. Nesse campo não deve ser utilizado o path da requisição original, uma vez que ao comparar com os valores dessa enum, ele não será considerado válido.<br>A lista de endpoints aceitos pela PCM pode ser encontrada em https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1069350926/Endpoints+aceitos+pela+PCM |
| `[].statusCode` | integer | sim | `format=int32 minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `[].httpMethod` | string | sim |  | GET, POST, PUT, DELETE, PATCH | Método HTTP da solicitação. |
| `[].endpointUriPrefix` | string | sim | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Endereço do servidor de destino da chamada, incluindo o prefixo quando houver. O formato do campo deverá ser o seguinte: https://{host}/{prefixo}, sendo:<br>host: endereço FQDN do servidor de destino<br>prefixo: toda a parte do path que vem antes da string /open-banking |
| `[].consentId` | string | não | `maxLength=100 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | Código identificador do pedido de portabilidade realizado. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | ID de correlação que identifica uma sequência de chamadas inter-relacionadas no ecossistema. Diferente do fapiInteractionId que serve para identificar cada par request-response (interação), o identificador de correlação serve para ligar diferentes reportes quando estes representam uma jornada ou uma sequência de chamadas. Este valor é de livre provimento pelo reportador. |
| `[].processTimespan` | integer | não |  |  | Tempo em milissegundos inteiros decorrido desde o registro do timestamp até a chegada do primeiro byte da resposta do server. |
| `[].portabilityId` | string | não | `format=uuid maxLength=100 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do pedido de portabilidade realizado. |
| `[].creationDateTime` | string | não | `pattern=^\d{4}-\d{2}-\d{2}T(?:[01]\d\|2[0-3]):[0-5]\d:[0-5]\d(?:\.\d+)?(?:Z\|[+-][01]\d:[0-5]\d)$` |  | Data e hora em que a Proponente registrou a presente proposta (chamada ao POST /portabilities). Uma string com data e hora conforme especificação ISO8601, sempre com a utilização de timezone UTC-0 (UTC time format). |
| `[].creditPortabilityStatus` | string | não |  | RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, PORTABILITY_COMPLETED, REJECTED, CANCELLED, PAYMENT_ISSUE | Informação sobre o status de um pedido de portabilidade de crédito, onde:<br>RECEIVED: Estado inicial. Indica que o pedido de portabilidade foi solicitado junto à instituição credora. O pedido deve permanecer neste estado até o próximo dia útil (D+1) onde começará a contar o prazo de 3 dias úteis para a etapa de contraproposta e o pedido de portabilidade deverá ser movido para PENDING<br>PENDING: Indica que o pedido de portabilidade de crédito está na fase de contraproposta, onde a instituição credora poderá enviar uma contraproposta ou não para o cliente por qualquer canal (email, telefone, etc.) porém o aceite só deverá ser valido se o cliente aprovar no canal digital da instituição credora<br>ACCEPTED_SETTLEMENT_IN_PROGRESS: Indica que a contraproposta não foi aceita pelo cliente e a instituição proponente terá que quitar o valor do contrato no mesmo dia em que o estado foi ativado.<br>ACCEPTED_SETTLEMENT_COMPLETED: Indica que a instituição proponente já liquidou o contrato e comunicou a respeito à credora que está validando os dados do contrato bem como valores recebidos para a quitação do mesmo (nesta etapa a instituição credora tem 2 dias úteis para fornecer a confirmação e o recibo de quitação do contrato de empréstimo)<br>PORTABILITY_COMPLETED: Indica que o pedido de portabilidade foi concluído com sucesso REJECTED: Indica que o pedido de portabilidade de crédito foi rejeitado, seja porque o cliente aceitou a contraproposta, ou porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades<br>CANCELLED: Indica que o cliente cancelou o pedido de portabilidade de crédito<br>PAYMENT_ISSUE: Indica que a Instituição Credora encontrou alguma inconsistência na liquidação efetuada e que a Instituição Proponente deverá realizar ajustes conforme sugerido pela Instituição Credora para solucionar a pendência antes do cancelamento do pedido de portabilidade de crédito |
| `[].statusUpdateDateTime` | string | não | `maxLength=20 pattern=^\d{4}-\d{2}-\d{2}T(?:[01]\d\|2[0-3]):[0-5]\d:[0-5]\d(?:\.\d+)?(?:Z\|[+-][01]\d:[0-5]\d)$` |  | Data e hora em que o contrato teve o status atualizado. Uma string com data e hora conforme especificação ISO-8601, sempre com a utilização de timezone UTC(UTC time format). |
| `[].rejectionReason` | string | não |  |  | Motivo de recusa do pedido de portabilidade.<br>Só será preenchido caso o status seja REJECTED, CANCELLED ou PAYMENT_ISSUE<br>A consulta ao endpoint de GET é requerida para o fluxo de portabilidade |
| `[].rejectedBy` | string | não |  | PROPONENTE, USUARIO, CREDORA | Informar usuário responsável pela rejeição da proposta, onde: PROPONENTE - Indica que o pedido de portabilidade de crédito foi rejeitado pela proponente, seja porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades. USUARIO - Indica que o cliente cancelou o pedido de portabilidade de crédito. CREDORA- Indica que a Instituição Credora cancelou o contrato por retenção do cliente ou outros motivos conforme motivo de recusa.<br>Só será preenchido caso o status seja REJECTED ou CANCELLED |
| `[].errorCode` | string | não |  |  | Registra os códigos de erro detalhados de uma requisição que resultou em um erro HTTP (série 4xx ou 5xx). |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400: igual à de `POST /report-api/v1/private/report/ 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 413: igual à de `POST /report-api/v1/private/report/ 413`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## POST /report-api/v1/credit-portabilities/server

A API de Portabilidade de Crédito fornece operações que permitem a inclusão de reportes relativos ao processo de solicitação de Portabilidade de Crédito entre instituições do ecossistema do Open Finance.

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].fapiInteractionId` | string | sim | `maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | UUID que identifica uma transação específica entre dois participantes. Esse dado pode ser encontrado no header x-fapi-interaction-id que é informado pelo Client e devolvido pelo Server. Mais informações em Cabeçalhos HTTP na documentação do Open Finance Brasil. |
| `[].endpoint` | string | sim |  |  | Identificação do endpoint que foi utilizado na transação reportada. A identificação do endpoint deve estar presente na lista de endpoints aceitos pela PCM para ser considerado válido. Nesse campo não deve ser utilizado o path da requisição original.<br>A lista de endpoints aceitos pela PCM pode ser encontrada em https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/43089921/Tabela+de+endpoints+aceitos+pela+PCM |
| `[].statusCode` | integer | sim | `format=int32 minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `[].httpMethod` | string | sim |  | GET, POST, PUT, DELETE, PATCH | Método HTTP da solicitação. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | ID de correlação que identifica uma sequência de chamadas inter-relacionadas no ecossistema. Diferente do fapiInteractionId que serve para identificar cada par request-response (interação), o identificador de correlação serve para ligar diferentes reportes quando estes representam uma jornada ou uma sequência de chamadas. Este valor é de livre provimento pelo reportador (não utilizado pelo SERVER) |
| `[].timestamp` | string | sim | `format=date-time pattern=^\d{4}-\d{2}-\d{2}T(?:[01]\d\|2[0-3]):[0-5]\d:[0-5]\d(?:\.\d+)?(?:Z\|[+-][01]\d:[0-5]\d)$` |  | Data/Hora UTC no formato ISO8601 com milissegundos (YYYY-MM-DDTHH:mm:ss.sssZ) do momento em que a chamada foi disparada, imediatamente antes do primeiro byte enviado na requisição. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização de onde a chamada foi disparada. |
| `[].serverOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização para onde a chamada foi feita. |
| `[].portabilityId` | string | não | `format=uuid maxLength=100 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Código identificador do pedido de portabilidade realizado. |
| `[].consentId` | string | não | `maxLength=100 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*''%\/?#]+$` |  | Código identificador do pedido de portabilidade realizado. |
| `[].statusUpdateDateTime` | string | não | `pattern=^\d{4}-\d{2}-\d{2}T(?:[01]\d\|2[0-3]):[0-5]\d:[0-5]\d(?:\.\d+)?(?:Z\|[+-][01]\d:[0-5]\d)$` |  | Data e hora em que o contrato teve o status atualizado. Uma string com data e hora conforme especificação ISO-8601, sempre com a utilização de timezone UTC(UTC time format). |
| `[].processTimespan` | integer | não |  |  | Tempo em milissegundos inteiros decorrido desde o registro do timestamp até a chegada do primeiro byte da resposta do server. |
| `[].rejectionReason` | string | não |  |  | Motivo de recusa do pedido de portabilidade.<br>Só será preenchido caso o status seja REJECTED, CANCELLED ou PAYMENT_ISSUE<br>A consulta ao endpoint de GET é requerida para o fluxo de portabilidade |
| `[].rejectedBy` | string | não |  | PROPONENTE, USUARIO, CREDORA | Informar usuário responsável pela rejeição da proposta, onde: PROPONENTE - Indica que o pedido de portabilidade de crédito foi rejeitado pela proponente, seja porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades. USUARIO - Indica que o cliente cancelou o pedido de portabilidade de crédito. CREDORA- Indica que a Instituição Credora cancelou o contrato por retenção do cliente ou outros motivos conforme motivo de recusa.<br>Só será preenchido caso o status seja REJECTED ou CANCELLED |
| `[].creditPortabilityStatus` | string | não |  | RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, PORTABILITY_COMPLETED, REJECTED, CANCELLED, PAYMENT_ISSUE | Informação sobre o status de um pedido de portabilidade de crédito, onde:<br>RECEIVED: Estado inicial. Indica que o pedido de portabilidade foi solicitado junto à instituição credora. O pedido deve permanecer neste estado até o próximo dia útil (D+1) onde começará a contar o prazo de 3 dias úteis para a etapa de contraproposta e o pedido de portabilidade deverá ser movido para PENDING<br>PENDING: Indica que o pedido de portabilidade de crédito está na fase de contraproposta, onde a instituição credora poderá enviar uma contraproposta ou não para o cliente por qualquer canal (email, telefone, etc.) porém o aceite só deverá ser valido se o cliente aprovar no canal digital da instituição credora<br>ACCEPTED_SETTLEMENT_IN_PROGRESS: Indica que a contraproposta não foi aceita pelo cliente e a instituição proponente terá que quitar o valor do contrato no mesmo dia em que o estado foi ativado.<br>ACCEPTED_SETTLEMENT_COMPLETED: Indica que a instituição proponente já liquidou o contrato e comunicou a respeito à credora que está validando os dados do contrato bem como valores recebidos para a quitação do mesmo (nesta etapa a instituição credora tem 2 dias úteis para fornecer a confirmação e o recibo de quitação do contrato de empréstimo)<br>PORTABILITY_COMPLETED: Indica que o pedido de portabilidade foi concluído com sucesso REJECTED: Indica que o pedido de portabilidade de crédito foi rejeitado, seja porque o cliente aceitou a contraproposta, ou porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades<br>CANCELLED: Indica que o cliente cancelou o pedido de portabilidade de crédito<br>PAYMENT_ISSUE: Indica que a Instituição Credora encontrou alguma inconsistência na liquidação efetuada e que a Instituição Proponente deverá realizar ajustes conforme sugerido pela Instituição Credora para solucionar a pendência antes do cancelamento do pedido de portabilidade de crédito |
| `[].errorCode` | string | não |  |  | Código de erro. |

### Resposta 200

O status 200 representa a situação onde todos os registros enviados no lote foram validados e serão direcionados para processamento. Se pelo menos 1 registro contiver problemas de validação, o retorno será 207 (veja descrição do status).

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 207

O status 207 (Multi-Status) informa ao solicitante que o formato da requisição está correto, mas que entradas do array contém erro de validação em pelo menos 1 item. Ou seja, se todos os elementos do array informado estiverem com falha de validação, a operação vai devolver o status 207, e no corpo da resposta todos os elementos do array vão estar com status DISCARDED e com sua respectiva mensagem.

A operação vai devolver um array com todos os resultados, e garante que ele esteja na mesma ordem do array da requisição.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único interno do reporte no formato UUID v4. |
| `[].status` | string | sim |  | DISCARDED, ACCEPTED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento. |
| `[].correlationId` | string | não | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Retorna o valor do atributo `correlationId` informado na solicitação de inclusão de reporte sem alteração. |
| `[].message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  | Caso a solicitação contenha algum problema em seu formato, ou caso haja algum tipo de falha detectável no momento da requisição, esse campo trará detalhes sobre o erro ocorrido. Informações adicionais sobre os tipos de erros podem ser encontradas em [https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/46170119/Troubleshooting+-+PCM) |

### Resposta 400: igual à de `POST /report-api/v1/private/report/ 400`

### Resposta 401: igual à de `POST /report-api/v1/private/report/ 401`

### Resposta 403: igual à de `POST /report-api/v1/private/report/ 403`

### Resposta 406: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 406`

### Resposta 413: igual à de `POST /report-api/v1/private/report/ 413`

### Resposta 415: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 415`

### Resposta 429: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 429`

### Resposta 500: igual à de `POST /report-api/v2/hybrid-flow/client/redirect-to-server 500`


## GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285

Consulta de um report de credit portability

Segurança: bearer []

### Resposta 200



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `reportId` | string | não | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador único do registro criado na Plataforma de Coleta de Métricas. |
| `pairedReportId` | string | não | `format=uuid maxLength=36 pattern=pattern: ^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Esse atributo indica o reportId do registro que forma uma correlação com o presente registro. Se essa informação existir, o status do registro atual deverá ser PAIRED |
| `creditPortabilityStatus` | string | não |  | PENDING, RECEIVED, ACCEPTED_SETTLEMENT_IN_PROGRESS, ACCEPTED_SETTLEMENT_COMPLETED, PORTABILITY_COMPLETED, REJECTED, CANCELLED | Informação sobre o status de um pedido de portabilidade de crédito, onde:<br>RECEIVED: Estado inicial. Indica que o pedido de portabilidade foi solicitado junto à instituição credora. O pedido deve permanecer neste estado até o próximo dia útil (D+1) onde começará a contar o prazo de 3 dias úteis para a etapa de contraproposta e o pedido de portabilidade deverá ser movido para PENDING<br>PENDING: Indica que o pedido de portabilidade de crédito está na fase de contraproposta, onde a instituição credora poderá enviar uma contraproposta ou não para o cliente por qualquer canal (email, telefone, etc.) porém o aceite só deverá ser valido se o cliente aprovar no canal digital da instituição credora<br>ACCEPTED_SETTLEMENT_IN_PROGRESS: Indica que a contraproposta não foi aceita pelo cliente e a instituição proponente terá que quitar o valor do contrato no mesmo dia em que o estado foi ativado.<br>ACCEPTED_SETTLEMENT_COMPLETED: Indica que a instituição proponente já liquidou o contrato e comunicou a respeito à credora que está validando os dados do contrato bem como valores recebidos para a quitação do mesmo (nesta etapa a instituição credora tem 2 dias úteis para fornecer a confirmação e o recibo de quitação do contrato de empréstimo)<br>PORTABILITY_COMPLETED: Indica que o pedido de portabilidade foi concluído com sucesso REJECTED: Indica que o pedido de portabilidade de crédito foi rejeitado, seja porque o cliente aceitou a contraproposta, ou porque a proponente rejeitou a liquidação que excedeu em 15% o valor do contrato original, entre outras possibilidades<br>CANCELLED: Indica que o cliente cancelou o pedido de portabilidade de crédito<br>PAYMENT_ISSUE: Indica que a Instituição Credora encontrou alguma inconsistência na liquidação efetuada e que a Instituição Proponente deverá realizar ajustes conforme sugerido pela Instituição Credora para solucionar a pendência antes do cancelamento do pedido de portabilidade de crédito |
| `createdAt` | string | não | `format=date-time maxLength=28` |  | Carimbo do tempo do momento da criação do registro |
| `updatedAt` | string | não | `format=date-time maxLength=28` |  | Carimbo do tempo do momento da última atualização do registro |
| `status` | string | não |  |  | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>SINGLE: O status SINGLE indica que o reporte em questão não tem uma contraparte. Ele é utilizado em casos onde a conciliação entre dois reportes não é possível.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento.<br>UNPAIRED: O status UNPAIRED significa que o reporte atual não possui uma correspondência em outro reporte através do atributo fapiInteractionId. Indica um reporte divergente.<br>PAIRED_INCONSISTENT: O status PAIRED_INCONSISTENT significa que o reporte corrente possui uma contraparte com o mesmo fapiInteractionId, mas os demais dados estão inconsistentes. Indica um reporte divergente.<br>PAIRED: Indica que o reporte tem uma contraparte com o mesmo fapiInteractionId e os demais dados estão conciliados. Representa o estado final desejado em um fluxo correto. |

### Resposta 401



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 403



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 404



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | sim |  |  |  |

### Resposta 406



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 429



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |

### Resposta 500



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |


## POST /token-fresh/

Geração de novo Token de autênticação

Segurança: 

### Corpo da requisição (application/x-www-form-urlencoded)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `client_id` | string | não |  |  |  |
| `client_secret` | string | não |  |  |  |
| `grant_type` | string | não |  |  |  |

### Resposta 200



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `statusCode` | integer | sim | `minimum=200 maximum=599` |  | Status de retorno HTTP da solicitação. |
| `access_token` | string | sim |  |  |  |
| `expires_in` | integer | sim |  |  |  |
| `refresh_expires_in` | string | sim |  |  |  |
| `token_type` | string | sim |  |  |  |
| `not-before-policy` | integer | sim |  |  |  |
| `scope` | string | sim |  |  |  |

### Resposta 400



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `error` | string | sim |  |  |  |
| `error_description` | string | sim |  |  |  |

### Resposta 500



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `message` | string | não | `maxLength=200 pattern=^[- /:_.',0-9a-zA-Z]{0,200}$` |  |  |


## POST /token/

Obtenção de Token de autênticação ativo

Segurança: 

### Corpo da requisição (application/x-www-form-urlencoded)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `client_id` | string | não |  |  |  |
| `client_secret` | string | não |  |  |  |
| `grant_type` | string | não |  |  |  |

### Resposta 200: igual à de `POST /token-fresh/ 200`

### Resposta 400: igual à de `POST /token-fresh/ 400`

### Resposta 500: igual à de `POST /token-fresh/ 500`


## POST /report-api/v1/payments/status

Adicionando payment status reporte (aguardando descrição).

Segurança: bearer []

### Corpo da requisição (application/json)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].eventDateTime` | string | sim | `format=date-time maxLength=28` |  | Data e hora associados à mudança de estados finais reportados, como liquidação, rejeição ou cancelamento. Deve ser informado em UTC-0. |
| `[].consentId` | string | sim | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Identificador único do consentimento criado para aquele pagamento. |
| `[].clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização cliente que realizou ou solicitou o pagamento. |
| `[].paymentId` | string | sim |  |  | Código único para identificar a transação de pagamento. |
| `[].paymentStatus` | string | sim |  | ACSC, RJCT, CANC, SCHD | Status de agendamento ou final do pagamento |
| `[].paymentType` | string | sim |  | IMMEDIATE, RECURRENT, SWEEPING, AUTOMATIC, SCHEDULED | Tipo do pagamento realizado. |
| `[].statusReasonCode` | string | não |  |  | Campo atrelado ao status do pagamento. Quando o status for RJCT (Rejected), o valor deve ser preenchido com o motivo da rejeição (valores previstos em rejectionReason.Code). Quando o status for CANC (Cancelled), o valor deve ser preenchido com motivo do cancelamento (valores previstos em cancellationReason.Code). |

### Resposta 200



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].reportId` | string | sim |  |  |  |
| `[].paymentId` | string | sim |  |  |  |
| `[].status` | string | sim |  |  |  |
| `[].message` | string | não |  |  |  |

### Resposta 207: igual à de `POST /report-api/v1/payments/status 200`


## GET /report-api/v1/payments/status/{paymentId}

Busca de um reporte pelo payment id (aguardando descrição).

Segurança: bearer []

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `paymentId` | path | sim | `type=string` |  |

### Resposta 200



_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `eventDateTime` | string | sim | `format=date-time maxLength=28` |  | Data e hora associados à mudança de estados finais reportados, como liquidação, rejeição ou cancelamento. Deve ser informado em UTC-0. |
| `consentId` | string | sim | `maxLength=100 pattern=^[- /:_.',0-9a-zA-Z]{0,100}$` |  | Identificador único do consentimento criado para aquele pagamento. |
| `clientOrgId` | string | sim | `format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` |  | Identificador da organização cliente que realizou ou solicitou o pagamento. |
| `paymentId` | string | sim |  |  | Código único para identificar a transação de pagamento. |
| `paymentStatus` | string | sim |  | ACSC, RJCT, CANC, SCHD | Status de agendamento ou final do pagamento |
| `paymentType` | string | sim |  | IMMEDIATE, RECURRENT, SWEEPING, AUTOMATIC, SCHEDULED | Tipo do pagamento realizado. |
| `statusReasonCode` | string | não |  |  | Campo atrelado ao status do pagamento. Quando o status for RJCT (Rejected), o valor deve ser preenchido com o motivo da rejeição (valores previstos em rejectionReason.Code). Quando o status for CANC (Cancelled), o valor deve ser preenchido com motivo do cancelamento (valores previstos em cancellationReason.Code). |
| `reportId` | string | sim |  |  | Identificador único do registro criado na Plataforma de Coleta de Métricas. |
| `createdAt` | string | sim | `format=date-time` |  | Carimbo do tempo do momento da criação do registro |
| `status` | string | sim |  | ACCEPTED, DISCARDED | Informa o status do registro de reporte.<br>DISCARDED: O status DISCARDED indica que o reporte enviado pelo participante foi rejeitado pela PCM. O motivo do descarte será enviado com a resposta, podendo ser por conta de um reporte inválido ou por um erro no processamento. Não é possível modificar um reporte DISCARDED, portanto o reportador deverá corrigir o registro que apresentou erro e reenviar via POST.<br>SINGLE: O status SINGLE indica que o reporte em questão não tem uma contraparte. Ele é utilizado em casos onde a conciliação entre dois reportes não é possível.<br>ACCEPTED: O status ACCEPTED indica que a validação de formato do reporte não tem erros e este será enviado para processamento.<br>UNPAIRED: O status UNPAIRED significa que o reporte atual não possui uma correspondência em outro reporte através do atributo fapiInteractionId. Indica um reporte divergente.<br>PAIRED_INCONSISTENT: O status PAIRED_INCONSISTENT significa que o reporte corrente possui uma contraparte com o mesmo fapiInteractionId, mas os demais dados estão inconsistentes. Indica um reporte divergente.<br>PAIRED: Indica que o reporte tem uma contraparte com o mesmo fapiInteractionId e os demais dados estão conciliados. Representa o estado final desejado em um fluxo correto. |

### Resposta 401: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 401`

### Resposta 403: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 403`

### Resposta 404: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 404`

### Resposta 406: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 406`

### Resposta 429: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 429`

### Resposta 500: igual à de `GET /report-api/v1/credit-portabilities/d78fc4e5-37ca-4da3-adf2-9b082bf92285 500`


## POST /report-api/v2/report

Untitled Endpoint

Segurança: bearer []

### Resposta 200



_application/json_

`object` 

