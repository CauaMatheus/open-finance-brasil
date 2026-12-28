# API Enrollments for Payment Initiation - Open Finance Brasil — 2.3.0

Fonte: `conhecimento/openapi/enrollments/2.3.0.yaml`

## Descrição geral

Família de API para permitir o pagamento sem redirecionamento via Open Finance Brasil.  
Permite tanto o gerenciamento dos dispositivos vinculados as contas quanto a autorização de consentimentos criados via fluxo sem redirecionamento.

## Validação de origin nos endpoints FIDO

Durante o cadastro do cliente (DCR/DCM), o software statement assertion possui o atributo software_origin_uris, que armazena as origens autorizadas para utilização do protocolo FIDO pela iniciadora, tanto origens próprias quanto origens de páginas top-level nas quais a iniciadora opera embarcada via iframe cross-origin.   

- Nas chamadas que possuem o argumento clientDataJSON (fido-registration e authorise), a detentora deve:  
&ensp; ▪ Extrair origin do clientDataJSON e verificar que está contido em software_origin_uris.   
&ensp; ▪ Quando o campo crossOrigin do clientDataJSON for true, extrair adicionalmente o topOrigin e verificar que também está contido em software_origin_uris.  
&ensp; ▪ Quando crossOrigin for false ou estiver ausente, o campo topOrigin não deve ser avaliado.  
&ensp; ▪ A ausência de qualquer uma das origens aplicáveis em software_origin_uris deve resultar em rejeição com código ORIGEM_FIDO_INVALIDA.  
- Caso a iniciadora altere ou inclua o valor do atributo software_origin_uris, será necessária a realização de um novo processo de DCM com as detentoras

## Sobre os limites do dispositivo vinculado no Pix Automático

Existem alguns limites que estão envolvidos durante o processo de autorização de um consentimento e o envio dos pagamentos, seja do inicial avulso ou das recorrências, para Pix Automático. Os limites envolvidos e o tratamento esperado pela instituição detentora são:  
- Limite diário do vínculo: Deve ser considerado apenas durante o pagamento inicial avulso e não deve ser considerado para pagamentos que representem as recorrências de Pix Automático. 
- Limite por transação do vínculo: Deve ser considerado apenas durante o pagamento inicial avulso e não deve ser considerado para pagamentos que representem as recorrências de Pix Automático.   

Considerando que a falha no pagamento inicial avulso não implica em rejeite síncrono do consentimento de Pix Automático, problemas de limite e/ou saldo não devem impedir a criação ou autorização do consentimento.   
O valor mínimo definido pelo recebedor no âmbito do Pix Automático também não é alvo de validação durante a autorização do consentimento através desta API.   
Por fim, os limites do pagamento das recorrências a ser considerado são os definidos no consentimento de Pix Automático.

Servidores: https://mtls-api.banco.com.br/open-banking/enrollments/v2, https://mtls-api.hml.banco.com.br/open-banking/enrollments/v2

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| POST | `/enrollments` | Criar vínculo de conta. |
| GET | `/enrollments/{enrollmentId}` | Consultar vínculo de conta. |
| PATCH | `/enrollments/{enrollmentId}` | Revogar ou rejeitar vínculo de conta. |
| POST | `/enrollments/{enrollmentId}/fido-registration-options` | Obter parâmetros para criação de credenciais FIDO2. |
| POST | `/enrollments/{enrollmentId}/fido-registration` | Associação da credencial FIDO2 ao vínculo de conta. |
| POST | `/enrollments/{enrollmentId}/fido-sign-options` | Obter parâmetros para autenticação FIDO2. |
| POST | `/enrollments/{enrollmentId}/risk-signals` | Envio de sinais de risco para iniciação do vínculo de dispositivo |
| POST | `/consents/{consentId}/authorise` | Autorização de um consentimento de pagamentos na jornada sem redirecionamento |
| POST | `/recurring-consents/{recurringConsentId}/authorise` | Autorização de um consentimento de Pix Automático na jornada sem redirecionamento |

## POST /enrollments

Método para criar um novo vínculo de conta. Retorna um enrollment em status AWAITING_RISK_SIGNALS.

Segurança: OAuth2ClientCredentialsPayments [payments]; OAuth2ClientCredentialsRecurringPayments [recurring-payments]; OAuth2ClientCredentialsPaymentsAndRecurring [payments, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo as informações para criação de vínculo de conta. |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na iniciadora. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.permissions` | array<string> | sim | `minItems=1` | PAYMENTS_INITIATE, RECURRING_PAYMENTS_INITIATE | Permissões atribuídas ao vínculo de conta:<br>• PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de pagamentos sem redirecionamento nas famílias de API “payments-consents” e “payments-pix”.<br>• RECURRING_PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de Pix Automático sem redirecionamento nas famílias de API "payments-recurring-consents-automatic" e "payments-pix-recurring-payments-automatic". |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na iniciadora. [Restrição] Preenchimento obrigatório se usuário logado na iniciadora for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.debtorAccount` | object | não |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no vínculo para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do vínculo. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento via Pix.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM para o escopo do Pix.<br>CACC - Current - Conta Corrente.<br>SVGS - Savings - Conta de Poupança.<br>TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.journey` | object | não |  |  | Informações adicionais sobre o contexto de Jornada Otimizada.<br>[RESTRIÇÃO] Objeto de envio obrigatório quando o usuário manifestar consentimento para compartilhamento de saldo através da Jornada Otimizada, independente do status do consentimento de dados” |
| `data.journey.isLinked` | boolean | sim |  |  | Campo para identificação de consentimento iniciado em Jornada Otimizada. |
| `data.journey.linkId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador do consentimento de dados ao qual este consentimento está vinculado. |
| `data.enrollmentName` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | [Restrição] Deve ser preenchido sempre que o usuário pagador inserir alguma informação no nome do vínculo/dispositivo tanto no iniciador como no detentor de conta |

### Resposta 201

Vínculo de conta criado com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo as informações de resposta da criação de vínculo de conta. |
| `data.enrollmentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | O instante em que o vínculo de conta foi criado no ambiente da detentora. |
| `data.status` | string | sim |  | AWAITING_RISK_SIGNALS, AWAITING_ACCOUNT_HOLDER_VALIDATION, AWAITING_ENROLLMENT, AUTHORISED, REVOKED, REJECTED | Status do vínculo de conta:<br>• AWAITING_RISK_SIGNALS: Vínculo de conta criado e aguardando envio dos sinais de risco para a dentora.<br>• AWAITING_ACCOUNT_HOLDER_VALIDATION: Vínculo de conta aguardando autorização no ambiente da detentora.<br>• AWAITING_ENROLLMENT: Vínculo de conta autorizado no ambiente da detentora e aguardando o vínculo de credenciais (FIDO2).<br>• AUTHORISED: Vínculo de conta pronto para uso.<br>• REVOKED: Vínculo de conta revogado.<br>• REJECTED: Vínculo de conta rejeitado. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | O instante em que ocorreu a última alteração de status do vínculo de conta. |
| `data.permissions` | array<string> | sim | `minItems=1` | PAYMENTS_INITIATE, RECURRING_PAYMENTS_INITIATE | Permissões atribuídas ao vínculo de conta:<br>• PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de pagamentos sem redirecionamento nas famílias de API “payments-consents” e “payments-pix”.<br>• RECURRING_PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de Pix Automático sem redirecionamento nas famílias de API "payments-recurring-consents-automatic" e "payments-pix-recurring-payments-automatic". |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do vínculo.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de vínculo com prazo indeterminado, o campo não deve ser preenchido. |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na iniciadora. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na iniciadora. [Restrição] Preenchimento obrigatório se usuário logado na iniciadora for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.debtorAccount` | object | não |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no vínculo para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do vínculo. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento via Pix.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM para o escopo do Pix.<br>CACC - Current - Conta Corrente.<br>SVGS - Savings - Conta de Poupança.<br>TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.journey` | object | não |  |  | Informações adicionais sobre o contexto de Jornada Otimizada.<br>[RESTRIÇÃO] Objeto de envio obrigatório quando o usuário manifestar consentimento para compartilhamento de saldo através da Jornada Otimizada, independente do status do consentimento de dados” |
| `data.journey.isLinked` | boolean | sim |  |  | Campo para identificação de consentimento iniciado em Jornada Otimizada. |
| `data.journey.linkId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador do consentimento de dados ao qual este consentimento está vinculado. |
| `data.enrollmentName` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | [Restrição] Deve ser preenchido sempre que o usuário pagador inserir alguma informação no nome do vínculo/dispositivo tanto no iniciador como no detentor de conta |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 403

O token tem escopo incorreto ou uma política de segurança foi violada.
Esta política de segurança também envolve os casos em que a iniciadora de pagamento não possui contrato bilateral ativo com a detentora de conta.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 415

O formato do payload não é um formato suportado.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | PERMISSOES_INVALIDAS, CONTA_INVALIDA, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA | Códigos de erros previstos na criação do vínculo de conta:<br>- PERMISSOES_INVALIDAS: As permissões associadas ao vínculo de conta não contêm "PAYMENTS_INITIATE".<br>- CONTA_INVALIDA: A conta informada inexiste ou não é compatível com o fluxo de não-redirecionamento.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- PERMISSOES_INVALIDAS: Permissões inválidas.<br>- CONTA_INVALIDA: Conta inválida.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- PERMISSOES_INVALIDAS: As permissões associadas ao vínculo de conta não contêm "PAYMENTS_INITIATE" ou contêm valores não suportados para esta operação.<br>- CONTA_INVALIDA: A conta informada inexiste ou não é compatível com o fluxo de não-redirecionamento.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 504

A requisição não foi atendida dentro do tempo limite estabelecido.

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta default

Erro inesperado.

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |


## GET /enrollments/{enrollmentId}

Método para consultar um vínculo de conta para iniciação de pagamento sem redirecionamento.

Segurança: OAuth2ClientCredentialsPayments [payments]; OAuth2ClientCredentialsRecurringPayments [recurring-payments]; OAuth2ClientCredentialsPaymentsAndRecurring [payments, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados do vínculo de conta obtidos com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que agrupa as informações de qual foi o usuário logado que solicitou o cancelamento do vínculo de conta. |
| `data.enrollmentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | O instante em que o vínculo de conta foi criado no ambiente da detentora. |
| `data.status` | string | sim |  | AWAITING_RISK_SIGNALS, AWAITING_ACCOUNT_HOLDER_VALIDATION, AWAITING_ENROLLMENT, AUTHORISED, REVOKED, REJECTED | Status do vínculo de conta:<br>• AWAITING_RISK_SIGNALS: Vínculo de conta criado e aguardando envio dos sinais de risco para a dentora.<br>• AWAITING_ACCOUNT_HOLDER_VALIDATION: Vínculo de conta aguardando autorização no ambiente da detentora.<br>• AWAITING_ENROLLMENT: Vínculo de conta autorizado no ambiente da detentora e aguardando o vínculo de credenciais (FIDO2).<br>• AUTHORISED: Vínculo de conta pronto para uso.<br>• REVOKED: Vínculo de conta revogado.<br>• REJECTED: Vínculo de conta rejeitado. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | O instante em que ocorreu a última alteração de status do vínculo de conta. |
| `data.permissions` | array<string> | sim | `minItems=1` | PAYMENTS_INITIATE, RECURRING_PAYMENTS_INITIATE | Permissões atribuídas ao vínculo de conta:<br>• PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de pagamentos sem redirecionamento nas famílias de API “payments-consents” e “payments-pix”.<br>• RECURRING_PAYMENTS_INITIATE: Permite a utilização do vinculo para iniciação de Pix Automático sem redirecionamento nas famílias de API "payments-recurring-consents-automatic" e "payments-pix-recurring-payments-automatic". |
| `data.expirationDateTime` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora de expiração da permissão. Reflete a data limite de validade do vínculo.<br>Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC (UTC time format).<br>[Restrição] De preenchimento obrigatório nos casos em que houver validade determinada.<br>Em casos de vínculo com prazo indeterminado, o campo não deve ser preenchido. |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na iniciadora. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na iniciadora. [Restrição] Preenchimento obrigatório se usuário logado na iniciadora for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.debtorAccount` |  | não |  |  |  |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento via Pix.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM para o escopo do Pix.<br>CACC - Current - Conta Corrente.<br>SVGS - Savings - Conta de Poupança.<br>TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.journey` | object | não |  |  | Informações adicionais sobre o contexto de Jornada Otimizada.<br>[RESTRIÇÃO] Objeto de envio obrigatório quando o usuário manifestar consentimento para compartilhamento de saldo através da Jornada Otimizada, independente do status do consentimento de dados” |
| `data.journey.isLinked` | boolean | sim |  |  | Campo para identificação de consentimento iniciado em Jornada Otimizada. |
| `data.journey.linkId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador do consentimento de dados ao qual este consentimento está vinculado. |
| `data.cancellation` | object | não |  |  |  |
| `data.cancellation.cancelledBy` | object | não |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do vínculo de conta.<br>Pode estar ausente em cenários de processos automatizados realizarem o cancelamento do vínculo, por exemplo, por data de expiração. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário responsável pelo cancelamento do vínculo de conta. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário responsável pelo cancelamento do vínculo de conta. |
| `data.cancellation.reason` |  | sim |  |  |  |
| `data.cancellation.reason «oneOf 1»` |  |  |  |  | Motivo da rejeição do vínculo de conta. |
| `data.cancellation.reason.rejectionReason` | string | sim |  | REJEITADO_TITULARIDADE_DIVERGENTE, REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS, REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION, REJEITADO_TEMPO_EXPIRADO_ENROLLMENT, REJEITADO_MAXIMO_CHALLENGES_ATINGIDO, REJEITADO_MANUALMENTE, REJEITADO_DISPOSITIVO_INCOMPATIVEL, REJEITADO_FALHA_INFRAESTRUTURA, REJEITADO_FALHA_HYBRID_FLOW, REJEITADO_FALHA_FIDO, REJEITADO_SEGURANCA_INTERNA, REJEITADO_OUTRO | Indica o motivo do cancelamento do vínculo de conta. Valores possíveis:<br>• REJEITADO_TITULARIDADE_DIVERGENTE: A titularidade do usuário logado na detentora é incompatível com a informada na criação do enrollment<br>• REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS: Expiração automática devido a timeout no status "AWAITING_RISK_SIGNALS". O envio de sinais de risco não foi concluído.<br>• REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION: Expiração automática devido a timeout no status "AWAITING_ACCOUNT_HOLDER_VALIDATION". O processo de redirecionamento não foi concluído com sucesso.<br>• REJEITADO_TEMPO_EXPIRADO_ENROLLMENT: Expiração automática devido a timeout no status "AWAITING_ENROLLMENT". O processo de criação e envio de credenciais FIDO2 não foi concluído com sucesso.<br>• REJEITADO_MAXIMO_CHALLENGES_ATINGIDO: Vínculo de conta rejeitado devido várias tentativas vínculo frustradas.<br>• REJEITADO_MANUALMENTE: Cancelamento manual, explicitamente a pedido do usuário.<br>• REJEITADO_DISPOSITIVO_INCOMPATIVEL: Dispositivo não suporta o protocolo FIDO.<br>• REJEITADO_FALHA_INFRAESTRUTURA: Falha na infraestrutura na detentora.<br>• REJEITADO_SEGURANCA_INTERNA: Vínculo de conta rejeitado devido à política de segurança de instituição detentora ou iniciadora considerando a análise dos sinais de risco.<br>• REJEITADO_FALHA_HYBRID_FLOW: Vínculo de conta rejeitado por falha técnica no processo de redirecionamento (por exemplo: troca de authorization code por access token no FAPI Hybrid flow)<br>• REJEITADO_FALHA_FIDO: Vínculo de conta rejeitado por falha técnica no processo de validação ou associação da credencial pública FIDO.<br>• REJEITADO_OUTRO: Outros motivos não descritos pelas demais. Indicar, neste caso, o motivo em "additionalInformation". |
| `data.cancellation.reason «oneOf 2»` |  |  |  |  | Motivo da revogação do vínculo de conta. |
| `data.cancellation.reason.revocationReason` | string | sim |  | REVOGADO_MANUALMENTE, REVOGADO_VALIDADE_EXPIRADA, REVOGADO_FALHA_INFRAESTRUTURA, REVOGADO_SEGURANCA_INTERNA, REVOGADO_OUTRO | Indica o motivo do cancelamento do vínculo de conta. Valores possíveis:<br>• REVOGADO_MANUALMENTE: Cancelamento manual, explicitamente a mando do usuário.<br>• REVOGADO_VALIDADE_EXPIRADA: Expiração automática ao atingir o prazo limite do vínculo de conta.<br>• REVOGADO_FALHA_INFRAESTRUTURA: Falha na infraestrutura na detentora.<br>• REVOGADO_SEGURANCA_INTERNA: Vínculo de conta rejeitado devido à políticas de segurança tanto da iniciadora quanto da detentora.<br>• REVOGADO_OUTRO: Outros motivos não descritos pelas demais. Indicar, neste caso, o motivo em "additionalInformation". |
| `data.cancellation.additionalInformation` | string | não | `maxLength=2048 pattern=[\w\W\s]*` |  |  |
| `data.cancellation.cancelledFrom` | string | sim |  | INICIADORA, DETENTORA | Campo utilizado para informar o meio pelo qual foi realizado o cancelamento do vínculo de conta. Valores possíveis:<br>INICIADORA - Vínculo de conta nos canais da iniciadora.<br>DETENTORA - Vínculo de conta nos canais da detentora. |
| `data.cancellation.rejectedAt` | string | não | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Instante de rejeição do vínculo de conta no ambiente da detentora. |
| `data.transactionLimit` | string | não | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor máximo, por transação, admitido para este vínculo de conta. Este limite não garante a autorização de iniciações de pagamento; servindo como referência para a iniciadora evitar a criação de consentimentos de valores tais que, garantidamente, não serão autorizados.<br>Os limites transacionais estabelecidos pela instituição detentora da conta permanecem aplicáveis, independentemente do preenchimento deste campo.<br>[Restrição] Campo de preenchimento obrigatório quando: houver definição de limite transacional pelo usuário durante a autorização ou edição do vínculo |
| `data.dailyLimit` | string | não | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Limite diário cumulativo para este vínculo de conta. Este limite não garante a autorização de iniciações de pagamento;<br>servindo como referência para a iniciadora evitar a criação de consentimentos para valores tais que, garantidamente, não serão autorizados.<br>Este campo só estará presente quando o usuário, durante a autorização do vínculo, definir um valor máximo diário diferente do seu limite Pix disponível para o dia. |
| `data.enrollmentName` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | [Restrição] Deve ser preenchido sempre que o usuário pagador inserir alguma informação no nome do vínculo/dispositivo tanto no iniciador como no detentor de conta |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=url maxLength=2000` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## PATCH /enrollments/{enrollmentId}

Método para revogar ou rejeitar um vínculo de conta. Após a execução com sucesso deste método irreversível, o vínculo de conta
não poderá mais ser utilizado para autenticação nem autorização de iniciação de pagamentos.
Os conceitos de revogação e rejeição estão associados à máquina de estados do vínculo de conta\:

• Revogação: Cancelamento de um vínculo de conta no status "AUTHORISED";

• Rejeição: Cancelamento do vínculo de conta nos status "AWATING_RISK_SIGNALS", "AWATING_ENROLLMENT" e "AWAITING_ACCOUNT_HOLDER_VALIDATION"

Cabe ao cliente desta API distinguir entre os dois cenários para determinar o motivo adequado.

Segurança: OAuth2ClientCredentialsPayments [payments]; OAuth2ClientCredentialsRecurringPayments [recurring-payments]; OAuth2ClientCredentialsPaymentsAndRecurring [payments, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que agrupa as informações de qual foi o usuário logado que solicitou o cancelamento do vínculo de conta. |
| `data.cancellation` | object | sim |  |  |  |
| `data.cancellation.cancelledBy` | object | não |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do vínculo de conta.<br>Pode estar ausente em cenários de processos automatizados realizarem o cancelamento do vínculo, por exemplo, por data de expiração. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário responsável pelo cancelamento do vínculo de conta. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário responsável pelo cancelamento do vínculo de conta. |
| `data.cancellation.reason` |  | sim |  |  |  |
| `data.cancellation.reason «oneOf 1»` |  |  |  |  | Motivo da rejeição do vínculo de conta. |
| `data.cancellation.reason.rejectionReason` | string | sim |  | REJEITADO_TITULARIDADE_DIVERGENTE, REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS, REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION, REJEITADO_TEMPO_EXPIRADO_ENROLLMENT, REJEITADO_MAXIMO_CHALLENGES_ATINGIDO, REJEITADO_MANUALMENTE, REJEITADO_DISPOSITIVO_INCOMPATIVEL, REJEITADO_FALHA_INFRAESTRUTURA, REJEITADO_FALHA_HYBRID_FLOW, REJEITADO_FALHA_FIDO, REJEITADO_SEGURANCA_INTERNA, REJEITADO_OUTRO | Indica o motivo do cancelamento do vínculo de conta. Valores possíveis:<br>• REJEITADO_TITULARIDADE_DIVERGENTE: A titularidade do usuário logado na detentora é incompatível com a informada na criação do enrollment<br>• REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS: Expiração automática devido a timeout no status "AWAITING_RISK_SIGNALS". O envio de sinais de risco não foi concluído.<br>• REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION: Expiração automática devido a timeout no status "AWAITING_ACCOUNT_HOLDER_VALIDATION". O processo de redirecionamento não foi concluído com sucesso.<br>• REJEITADO_TEMPO_EXPIRADO_ENROLLMENT: Expiração automática devido a timeout no status "AWAITING_ENROLLMENT". O processo de criação e envio de credenciais FIDO2 não foi concluído com sucesso.<br>• REJEITADO_MAXIMO_CHALLENGES_ATINGIDO: Vínculo de conta rejeitado devido várias tentativas vínculo frustradas.<br>• REJEITADO_MANUALMENTE: Cancelamento manual, explicitamente a pedido do usuário.<br>• REJEITADO_DISPOSITIVO_INCOMPATIVEL: Dispositivo não suporta o protocolo FIDO.<br>• REJEITADO_FALHA_INFRAESTRUTURA: Falha na infraestrutura na detentora.<br>• REJEITADO_SEGURANCA_INTERNA: Vínculo de conta rejeitado devido à política de segurança de instituição detentora ou iniciadora considerando a análise dos sinais de risco.<br>• REJEITADO_FALHA_HYBRID_FLOW: Vínculo de conta rejeitado por falha técnica no processo de redirecionamento (por exemplo: troca de authorization code por access token no FAPI Hybrid flow)<br>• REJEITADO_FALHA_FIDO: Vínculo de conta rejeitado por falha técnica no processo de validação ou associação da credencial pública FIDO.<br>• REJEITADO_OUTRO: Outros motivos não descritos pelas demais. Indicar, neste caso, o motivo em "additionalInformation". |
| `data.cancellation.reason «oneOf 2»` |  |  |  |  | Motivo da revogação do vínculo de conta. |
| `data.cancellation.reason.revocationReason` | string | sim |  | REVOGADO_MANUALMENTE, REVOGADO_VALIDADE_EXPIRADA, REVOGADO_FALHA_INFRAESTRUTURA, REVOGADO_SEGURANCA_INTERNA, REVOGADO_OUTRO | Indica o motivo do cancelamento do vínculo de conta. Valores possíveis:<br>• REVOGADO_MANUALMENTE: Cancelamento manual, explicitamente a mando do usuário.<br>• REVOGADO_VALIDADE_EXPIRADA: Expiração automática ao atingir o prazo limite do vínculo de conta.<br>• REVOGADO_FALHA_INFRAESTRUTURA: Falha na infraestrutura na detentora.<br>• REVOGADO_SEGURANCA_INTERNA: Vínculo de conta rejeitado devido à políticas de segurança tanto da iniciadora quanto da detentora.<br>• REVOGADO_OUTRO: Outros motivos não descritos pelas demais. Indicar, neste caso, o motivo em "additionalInformation". |
| `data.cancellation.additionalInformation` | string | não | `maxLength=2048 pattern=[\w\W\s]*` |  |  |

### Resposta 204

Vínculo de conta revogado com sucesso.

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | STATUS_INVALIDO, MOTIVO_REJEICAO, REJEITADO_OUTRO_SEM_DETALHES, MOTIVO_REVOGACAO, REVOGADO_OUTRO_SEM_DETALHES, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA | Códigos de erros previstos no cancelamento do vínculo de conta:<br>- STATUS_INVALIDO: O status do vínculo de conta não permite cancelamento.<br>- MOTIVO_REJEICAO: A rejeição do vínculo de conta exige um motivo associado.<br>- REJEITADO_OUTRO_SEM_DETALHES: O uso do motivo REJEITADO_OUTRO, deve estar acompanhado de descrição (additionalInformation).<br>- MOTIVO_REVOGACAO: A revogação do vínculo de conta exige um motivo associado.<br>- REVOGADO_OUTRO_SEM_DETALHES: O uso do motivo REVOGADO_OUTRO deve estar acompanhado de descrição (additionalInformation)<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_INVALIDO: Status inválido.<br>- MOTIVO_REJEICAO: Motivo de rejeição não especificado.<br>- REJEITADO_OUTRO_SEM_DETALHES: O campo additionalInformation é obrigatório.<br>- MOTIVO_REVOGACAO: Motivo de revogação não especificado.<br>- REVOGADO_OUTRO_SEM_DETALHES: O campo additionalInformation é obrigatório.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_INVALIDO: O status do vínculo de conta não permite cancelamento.<br>- MOTIVO_REJEICAO: A rejeição do vínculo de conta deve estar associada a um motivo de rejeição.<br>- REJEITADO_OUTRO_SEM_DETALHES: O uso do motivo REJEITADO_OUTRO, deve estar acompanhado de descrição (additionalInformation).<br>- MOTIVO_REVOGACAO: A revogação do vínculo de conta deve estar associada a um motivo de revogação.<br>- REVOGADO_OUTRO_SEM_DETALHES: O uso do motivo REVOGADO_OUTRO deve estar acompanhado de descrição (additionalInformation)<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /enrollments/{enrollmentId}/fido-registration-options

Método para obter os parâmetros para criação de uma nova credencial FIDO2. Um novo challenge deve ser criado **para cada enrollment, limitando a um challenge por enrollmentId**. Os parâmetros da resposta devem ser compatíveis com a definição [W3C](https://www.w3.org/TR/webauthn-2/#dictionary-makecredentialoptions)

Segurança: OAuth2AuthorizationCodePaymentsAndRecurring [openid, enrollment:enrollmentId, payments, recurring-payments]; OAuth2AuthorizationCodePayments [openid, enrollment:enrollmentId, payments]; OAuth2AuthorizationCodeRecurringPayments [openid, enrollment:enrollmentId, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém as informações sobre a Relying Party e a plataforma sobre a qual o usuário está utilizando o serviço da iniciadora para utilização de FIDO2. |
| `data.rp` | string | sim |  |  | Identificador único da Relying Party, que corresponde ao valor do CN do certificado de transporte da iniciadora. |
| `data.platform` | string | sim |  | ANDROID, BROWSER, CROSS_PLATFORM, IOS | Indica a plataforma em que o usuário está utilizando a credencial FIDO2.<br>Este campo permite que o servidor FIDO inclua extensões de acordo com a plataforma utilizada. |

### Resposta 201

Dados para criação de uma nova credencial FIDO2.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém as informações necessárias para registro de uma nova credencial FIDO2. |
| `data.enrollmentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.rp` | object | sim |  |  |  |
| `data.rp.id` | string | sim |  |  | Identificador único da Relying Party. Esse campo deve ser preenchido com o valor que é enviado na requisição no campo /data/rp. |
| `data.rp.name` | string | sim |  |  | Nome amigável da Relying Party para exibição aos usuários. Deve ser obtido através do Software Statement Assertion, atributo software_client_name. |
| `data.user` | object | sim |  |  |  |
| `data.user.id` | string | sim |  |  | Identificador único do usuário sob registro em formato base64. A conversão deste valor para o formato original (BufferSource ou ArrayBuffer) não deve ultrapassar 64 bytes.<br>O identificador único deve ser criado a partir de um UUID RFC4122 convertido para base64url. É vedada a reutilização do valor em vínculos distintos |
| `data.user.name` | string | sim |  |  | Identificador do usuário human-readable. |
| `data.user.displayName` | string | sim |  |  | Identificador do usuário para fins de apresentação. Deve ser formado pelo nome social, se existente, ou nome e sobrenome do cadastro do cliente no detentor de contas. |
| `data.challenge` | string | sim | `format=byte` |  | Sequência de bytes aleatórios gerados pelo servidor FIDO2. Deve ser o valor em formato base64url sem padding. |
| `data.pubKeyCredParams` | array<object> | sim |  |  |  |
| `data.pubKeyCredParams[].alg` | integer | sim |  |  | Identificador do algoritmo (COSE) |
| `data.pubKeyCredParams[].type` | string | sim |  |  | Identificador do tipo de credencial. |
| `data.timeout` | integer | não |  |  | Representa, em milissegundos, o tempo de validade do challenge para registro da credencial FIDO2. O valor desse campo deverá ser 300000, representando 5 minutos. Esse valor foi definido com base na máquina de estados do vínculo e na documentação do protocolo da webAuthn. |
| `data.excludeCredentials` | array<object> | não |  |  | Lista de IDs de credenciais já existentes para este usuário e autenticador. É utilizado para evitar a criação de múltiplas credenciais para o mesmo usuário em mesmo autenticador. Caso seja enviado, a iniciadora pode rejeitar o registro de uma das credenciais já existentes no dispositivo, ou seguir com a criação, substituindo ou não o vínculo já existente. |
| `data.excludeCredentials[].id` | string | sim |  |  | Identificador único da credencial. |
| `data.excludeCredentials[].type` | string | sim |  |  | Identificador do tipo de credencial. |
| `data.authenticatorSelection` | object | não |  |  | Restrições adicionais sobre os tipos de autenticadores permitidos para o registro. |
| `data.authenticatorSelection.authenticatorAttachment` | string | não |  |  | Indica os tipos de autenticadores suportados (ex: Sistema Operacional ou Cross-Platform como uma chave USB) |
| `data.authenticatorSelection.userVerification` | string | não |  |  | Indica o tipo de "discoverability" da credencial. |
| `data.authenticatorSelection.requireResidentKey` | boolean | não |  |  | Indica o requisito de verificação do usuário. |
| `data.authenticatorSelection.residentKey` | string | não |  |  | Indica o requisito de verificação do usuário. |
| `data.attestation` | string | não |  |  | Indica o tipo de attestation que o autenticador pode utilizar. |
| `data.attestationFormats` | array<string> | não |  |  | Indica as preferências de formato sobre o campo attestation. |
| `data.extensions` | object | não |  |  | Campo de extensão com opções que variam por plataforma. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | RP_INVALIDA, STATUS_VINCULO_INVALIDO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA, MAXIMO_CHALLENGES_ATINGIDO | Códigos de erros previstos:<br>- RP_INVALIDA: O identificador da Relying Party informado não pode ser verificado.<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite o registro de nova credencial.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- MAXIMO_CHALLENGES_ATINGIDO: Parâmetros de assinatura FIDO já foram gerados para o enrollmentId especificado. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- RP_INVALIDA: Relying party inválida.<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- MAXIMO_CHALLENGES_ATINGIDO: Parâmetros de assinatura FIDO já foram gerados para o enrollmentId especificado. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- RP_INVALIDA: O identificador da Relying Party informado não pode ser verificado.<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite o registro de nova credencial.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key).<br>- MAXIMO_CHALLENGES_ATINGIDO: Parâmetros de assinatura FIDO já foram gerados para o enrollmentId especificado. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /enrollments/{enrollmentId}/fido-registration

O vínculo de conta deve estar no status "AWAITING_ENROLLMENT". 
Após o registro com sucesso, o vínculo de conta deve transitar ao status "AUTHORISED".
A falha de verificação da credencial FIDO2 deve causar a rejeição do vínculo de conta por parte da detentora, uma vez que não é possível reusar um mesmo "challenge" para mais de um registro.

Segurança: OAuth2AuthorizationCodePayments [openid, enrollment:enrollmentId, payments]; OAuth2AuthorizationCodeRecurringPayments [openid, enrollment:enrollmentId, recurring-payments]; OAuth2AuthorizationCodePaymentsAndRecurring [openid, enrollment:enrollmentId, recurring-payments, payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.id` | string | sim |  |  | Identificador da credencial. Deve ser o valor em formato base64url do campo rawId da chave pública criada no processo de registro do dispositivo. |
| `data.rawId` | string | sim |  |  | Identificador da credencial. Para envio ao detentor, o valor deste atributo deve ser idêntico ao valor do atributo id. |
| `data.response` | object | sim |  |  |  |
| `data.response.clientDataJSON` | string | sim | `format=bytes` |  | Agrega as informações do aplicativo que gerou a credencial. Deve ser enviado em formato base64url para o detentor. |
| `data.response.attestationObject` | string | sim | `format=bytes` |  | Agrega as informações da chave pública da credencial. Deve ser enviado em formato base64url para o detentor. |
| `data.authenticatorAttachment` | string | não |  |  | Indica a forma de comunicação com o autenticador. |
| `data.type` | string | não |  |  | Tipo da credencial |
| `data.clientExtensionResults` | object | não |  |  | Extensões da credencial, específicas por plataforma |

### Resposta 204

Credenciais FIDO2 validadas e associadas ao vínculo de conta.

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.
A falha de verificação da credencial FIDO2 deve causar a rejeição do vínculo de conta por parte da detentora, uma vez que não é possível reusar um mesmo "challenge" para mais de um registro.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | STATUS_VINCULO_INVALIDO, ORIGEM_FIDO_INVALIDA, RP_ID_HASH_INVALIDO, CHALLENGE_INVALIDO, PUBLIC_KEY_INVALIDA, EXTENSION_INVALIDA, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite o registro de nova credencial.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo [response.clientDataJSON.origin](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) não pode ser verificado.<br>- RP_INVALIDA: O valor contido no campo [data.response.attestationObject.authData.rpIdHash](https://www.w3.org/TR/webauthn-2/#sctn-authenticator-data) não pode ser verificado.<br>- CHALLENGE_INVALIDO: O campo [response.clientDataJSON.challenge](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) possui valor codificado diferente do valor gerado pelo servidor.<br>- PUBLIC_KEY_INVALIDA: A chave pública enviada é incompatível com as definições do servidor FIDO2.<br>- EXTENSION_INVALIDA: As extensões extraídas são incompatíveis com as diretrizes de segurança do servidor FIDO2.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status inválido do vínculo de conta.<br>- ORIGEM_FIDO_INVALIDA: "Origin" não pode ser verificada.<br>- RP_INVALIDA: "RpIdHash" não pode ser verificado.<br>- CHALLENGE_INVALIDO: Challenge inválido.<br>- PUBLIC_KEY_INVALIDA: Chave pública inválida.<br>- EXTENSION_INVALIDA: Extensões inválidas.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite o registro de nova credencial.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo [response.clientDataJSON.origin](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) não pode ser verificado.<br>- RP_INVALIDA: O valor contido no campo [response.attestationObject.authData.rpIdHash](https://www.w3.org/TR/webauthn-2/#sctn-authenticator-data) não pode ser verificado.<br>- CHALLENGE_INVALIDO: O campo [response.clientDataJSON.challenge](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) possui valor codificado diferente do valor gerado pelo servidor.<br>- PUBLIC_KEY_INVALIDA: A chave pública enviada é incompatível com as definições do servidor FIDO2.<br>- EXTENSION_INVALIDA: As extensões extraídas são incompatíveis com as diretrizes de segurança do servidor FIDO2.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /enrollments/{enrollmentId}/fido-sign-options

Método para obter os parâmetros para autenticação a partir de uma credencial FIDO2 previamente registrada. Um novo challenge deve ser criado a cada chamada.
Os parâmetros da resposta devem ser compatíveis com a [definição W3C](https://www.w3.org/TR/webauthn-2/#dictionary-assertion-options)

Segurança: OAuth2ClientCredentialsPayments [payments]; OAuth2ClientCredentialsRecurringPayments [recurring-payments]; OAuth2ClientCredentialsPaymentsAndRecurring [payments, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém as informações sobre a Relying Party e a plataforma sobre a qual o usuário está utilizando o serviço da iniciadora para utilização de FIDO2. |
| `data «oneOf 1»` |  |  |  |  |  |
| `data.rp` | string | sim |  |  | Identificador único da Relying Party, que corresponde ao valor do CN do certificado de transporte da iniciadora. |
| `data.platform` | string | sim |  | ANDROID, BROWSER, CROSS_PLATFORM, IOS | Indica a plataforma em que o usuário criará a nova credencial FIDO2.<br>Este campo permite que o servidor FIDO inclua extensões de acordo com a plataforma utilizada. |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data «oneOf 2»` |  |  |  |  |  |
| `data.rp` | string | sim |  |  | Identificador único da Relying Party, que corresponde ao valor do CN do certificado de transporte da iniciadora. |
| `data.platform` | string | sim |  | ANDROID, BROWSER, CROSS_PLATFORM, IOS | Indica a plataforma em que o usuário criará a nova credencial FIDO2.<br>Este campo permite que o servidor FIDO inclua extensões de acordo com a plataforma utilizada. |
| `data.recurringConsentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento de longa duração criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para `recurringConsentId` temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |

### Resposta 201

Dados para autenticação a partir de uma credencial FIDO2.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém as informações necessárias para assinatura com uma credencial FIDO2 previamente registrada. |
| `data.challenge` | string | sim | `format=byte` |  | Sequência de bytes aleatórios gerados pelo servidor FIDO2. Deve ser o valor em formato base64url sem padding. |
| `data.timeout` | integer | não | `format=int32` |  | Expiração, em milissegundos, do challenge. |
| `data.rpId` | string | não |  |  | Identificador da Relying Party. |
| `data.allowCredentials` | array<object> | não |  |  |  |
| `data.allowCredentials[].id` | string | sim |  |  | Identificador único da credencial. |
| `data.allowCredentials[].type` | string | sim |  |  | Identificador do tipo de credencial. |
| `data.userVerification` | string | não |  |  |  |
| `data.extensions` | object | não |  |  | Campo de extensão com opções que variam por plataforma. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | RP_INVALIDA, STATUS_VINCULO_INVALIDO, STATUS_CONSENTIMENTO_INVALIDO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA, PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO | Códigos de erros previstos:<br>- RP_INVALIDA: O identificador da Relying Party informado não pode ser verificado.<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite assinatura.<br>- STATUS_CONSENTIMENTO_INVALIDO: O status do consentimento não permite autorização.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO: A permissão definida no vínculo não é válida para o tipo de consentimento informado |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- RP_INVALIDA: Relying party inválida.<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- STATUS_CONSENTIMENTO_INVALIDO: Status do consentimento de pagamento inválido.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO: A permissão definida no vínculo não é válida para o tipo de consentimento informado |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- RP_INVALIDA: O identificador da Relying Party informado não pode ser verificado.<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é tal que não permite assinatura.<br>- STATUS_CONSENTIMENTO_INVALIDO: O status do consentimento não permite autorização.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key).<br>- PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO: A permissão definida no vínculo não é válida para o tipo de consentimento informado. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /enrollments/{enrollmentId}/risk-signals

Envio de sinais de risco para iniciação do vínculo de dispositivo, o status do enrollment deve estar em ```AWAITING_RISK_SIGNALS```. Após recebimento com sucesso dos sinais, o status do enrollment deve transitar para ```AWAITING_ACCOUNT_HOLDER_VALIDATION```.  
Em casos de falha nesse método (HTTP Status 422), o vínculo deve transitar para ```REJECTED``` sincronamente.  
Em caso de sucesso no recebimento, a instituição detentora, a seu critério e após análise das informações fornecidas, pode rejeitar esse vínculo por validações internas de segurança.

Segurança: OAuth2ClientCredentialsPayments [payments]; OAuth2ClientCredentialsRecurringPayments [recurring-payments]; OAuth2ClientCredentialsPaymentsAndRecurring [payments, recurring-payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `enrollmentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| `data.deviceId` | string | sim |  |  | ID único do dispositivo gerado pela plataforma.<br>A geração deve utilizar-se da propriedade do sistema que identifica a combinação de usuário logado, chave de assinatura do aplicativo e dispositivo ou de algoritmos heurísticos capazes de criar um identificador único para o dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/provider/Settings.Secure#ANDROID_ID).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620059-identifierforvendor/). |
| `data.isRootedDevice` | boolean | não |  |  | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.screenBrightness` | number | não | `format=double` |  | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.elapsedTimeSinceBoot` | integer | não | `format=int64` |  | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.osVersion` | string | sim |  |  | Versão do sistema operacional.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/Build.VERSION#RELEASE).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620043-systemversion/). |
| `data.userTimeZoneOffset` | string | sim |  |  | Indica a configuração de fuso horário do dispositivo do usuário, com o formato UTC offset: ±hh[:mm]. O formato especificado permite a omissão da parte correspondente aos minutos, caso esta última tenha valor zero. Assim, ambos os valores '-03:00' e '-03' são válidos e representam o mesmo fuso horário.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/time/ZonedDateTime#getOffset()) ou, para versões anteriores à 8.0, [link](https://developer.android.com/reference/java/util/TimeZone#getOffset(long)).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/foundation/timezone/). |
| `data.language` | string | sim |  |  | Indica o idioma do dispositivo no formato ISO 639-1.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/util/Locale#getLanguage()).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/foundation/locale/languagecode/). |
| `data.screenDimensions` | object | sim |  |  | Dimensões que o aplicativo ocupa na tela do dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/view/WindowMetrics#getBounds()), ou, para versões anteriores à 11, [link](https://developer.android.com/reference/android/util/DisplayMetrics).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/metal/mtlrasterizationratemap/3088873-screensize/). |
| `data.screenDimensions.height` | integer | sim |  |  | Altura da tela, em pixels. |
| `data.screenDimensions.width` | integer | sim |  |  | Largura da tela, em pixels. |
| `data.accountTenure` | string | sim | `format=date pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de cadastro do cliente na iniciadora. |
| `data.geolocation` | object | não |  |  | Localização do usuário, obtida com seu consentimento.<br>[Android] Informação obtida através do [link](https://developers.google.com/android/reference/com/google/android/gms/location/FusedLocationProviderClient#public-abstract-tasklocation-getlastlocation) considerando as permissões necessárias.<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/corelocation/).<br>[Restrição] A ITP deve solicitar ao usuário a permissão para compartilhamento de sua localização. Este campo poderá ser omitido caso o GPS esteja indisponível, isto é, sem sinal, ou em dispositivos sem o hardware necessário; ou caso o usuário negue o consentimento. |
| `data.geolocation.latitude` | number | não |  |  |  |
| `data.geolocation.longitude` | number | não |  |  |  |
| `data.geolocation.type` | string | não |  | COARSE, FINE, INFERRED |  |
| `data.isCallInProgress` | boolean | não |  |  | Indica chamada ativa no momento do vínculo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/media/AudioManager#getMode()).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/callkit/).<br>[Restrição] Caso o sinal de risco esteja disponível (cliente permitiu que fosse coletado), o mesmo deverá ser enviado |
| `data.isDevModeEnabled` | boolean | não |  |  | Indica se o dispositivo está em modo de desenvolvedor. |
| `data.isMockGPS` | boolean | não |  |  | Indica se o dispositivo está usando um GPS falso. Deve ser enviado sempre que exista o campo geolocation com tipo `COARSE` ou `FINE`.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/location/Location.html#isMock()) ou, para versões anteriores à 12, [link](https://developer.android.com/reference/android/location/Location.html#isFromMockProvider()).<br>[iOS] Informação obtida através dos links:<br>sourceInformation, [link](https://developer.apple.com/documentation/corelocation/cllocation/3861803-sourceinformation).<br>isSimulatedBySoftware, [link](https://developer.apple.com/documentation/corelocation/cllocationsourceinformation/3861807-issimulatedbysoftware). |
| `data.isEmulated` | boolean | não |  |  | Indica se o dispositivo é emulado ou real. |
| `data.isMonkeyRunner` | boolean | não |  |  | Indica o uso do MonkeyRunner. |
| `data.isCharging` | boolean | não |  |  | Indica se a bateria do dispositivo está sendo carregada.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/BatteryManager).<br>[iOS] Informações obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620045-batterymonitoringenabled/). |
| `data.antennaInformation` | string | não |  |  | Indica em qual antena o dispositivo está conectado. |
| `data.isUsbConnected` | boolean | não |  |  | Indica se o dispositivo está conectado a outro dispositivo via USB. |
| `data.integrity` | object | não |  |  | Informa a integridade do dispositivo e app.<br>[Android] Conforme documentação Play API Integrity, [link](https://developer.android.com/google/play/integrity/overview?hl=pt-br).<br>[iOS] Conforme documentação App Attest, [link](https://developer.apple.com/documentation/devicecheck/establishing-your-app-s-integrity). |
| `data.integrity.appRecognitionVerdict` | string | não |  |  | Informa a integridade do app |
| `data.integrity.deviceRecognitionVerdict` | string | não |  |  | Informa a integridade do dispositivo |

### Resposta 204

Sinais de risco recebidos com êxito.

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | STATUS_VINCULO_INVALIDO, FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é incompatível com a operação.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O status do vínculo de conta é incompatível com a operação.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /consents/{consentId}/authorise

Autorização de um consentimento de pagamentos em status `AWAITING_AUTHORISATION` a partir do access_token emitido pela jornada sem redirecionamento e envio de sinais de risco. 
Para pagamentos de alçadas únicas, o consentimento de pagamento deve transitar ao status `AUTHORISED` na execução com sucesso desse método. 
Para pagamentos com múltiplas alçadas aprovadoras, o consentimento de pagamento ficará em `PARTIALLY_ACCEPTED` até que todos tenham autorizado. 
Em caso de falha de negócio (HTTP Status Code 422), o consentimento de pagamento precisa transitar para o status `REJECTED` e seguir os motivos de rejeição presentes na API de pagamentos.
Caso a detentora identifique que a conta de débito informada pelo iniciador na criação do consentimento diverge da conta de débito vinculada ao dispositivo, o detentor deve retornar o erro HTTP 422 com código `CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO` e rejeitar o consentimento com o motivo `CONTA_NAO_PERMITE_PAGAMENTO`. 
Se o iniciador, durante a criação do consentimento, omitir a conta de débito, o detentor deve considerar a conta de débito associada ao vínculo para o preenchimento do objeto `/data/debtorAccount`, presente no consentimento, após a sua autorização.
Os limites relacionados ao vínculo devem ser validados apenas em momento de liquidação do pagamento, independente dele ser agendado ou imediato.

Segurança: OAuth2AuthorizationCodePayments [openid, enrollment:enrollmentId, payments]; OAuth2AuthorizationCodeRecurringPayments [openid, enrollment:enrollmentId, recurring-payments]; OAuth2AuthorizationCodePaymentsAndRecurring [openid, enrollment:enrollmentId, recurring-payments, payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |
| `x-bcb-nfc` | header | não | `type=boolean` | O campo representa uma transação iniciada via NFC. O envio desse campo é obrigatório nesse cenário. As detentoras devem armazenar a informação e correlacioná-la com o consentimento e o pagamento originado. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém sinais de risco e o id do vínculo de conta para avaliação da autorização de um consentimento de pagamento. |
| `data.enrollmentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.riskSignals` | object | sim |  |  | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| `data.riskSignals.deviceId` | string | sim |  |  | ID único do dispositivo gerado pela plataforma.<br>A geração deve utilizar-se da propriedade do sistema que identifica a combinação de usuário logado, chave de assinatura do aplicativo e dispositivo ou de algoritmos heurísticos capazes de criar um identificador único para o dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/provider/Settings.Secure#ANDROID_ID).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620059-identifierforvendor/). |
| `data.riskSignals.isRootedDevice` | boolean | não |  |  | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.screenBrightness` | number | não | `format=double` |  | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.elapsedTimeSinceBoot` | integer | não | `format=int64` |  | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.osVersion` | string | sim |  |  | Versão do sistema operacional.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/Build.VERSION#RELEASE).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620043-systemversion/). |
| `data.riskSignals.userTimeZoneOffset` | string | sim |  |  | Indica a configuração de fuso horário do dispositivo do usuário, com o formato UTC offset: ±hh[:mm]. O formato especificado permite a omissão da parte correspondente aos minutos, caso esta última tenha valor zero. Assim, ambos os valores '-03:00' e '-03' são válidos e representam o mesmo fuso horário.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/time/ZonedDateTime#getOffset()) ou, para versões anteriores à 8.0, [link](https://developer.android.com/reference/java/util/TimeZone#getOffset(long)).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/foundation/timezone/). |
| `data.riskSignals.language` | string | sim |  |  | Indica o idioma do dispositivo no formato ISO 639-1.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/util/Locale#getLanguage()).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/foundation/locale/languagecode/). |
| `data.riskSignals.screenDimensions` | object | sim |  |  | Dimensões que o aplicativo ocupa na tela do dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/view/WindowMetrics#getBounds()), ou, para versões anteriores à 11, [link](https://developer.android.com/reference/android/util/DisplayMetrics).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/metal/mtlrasterizationratemap/3088873-screensize/). |
| `data.riskSignals.screenDimensions.height` | integer | sim |  |  | Altura da tela, em pixels. |
| `data.riskSignals.screenDimensions.width` | integer | sim |  |  | Largura da tela, em pixels. |
| `data.riskSignals.accountTenure` | string | sim | `format=date pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de cadastro do cliente na iniciadora. |
| `data.riskSignals.geolocation` | object | não |  |  | Localização do usuário, obtida com seu consentimento.<br>[Android] Informação obtida através do [link](https://developers.google.com/android/reference/com/google/android/gms/location/FusedLocationProviderClient#public-abstract-tasklocation-getlastlocation) considerando as permissões necessárias.<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/corelocation/).<br>[Restrição] A ITP deve solicitar ao usuário a permissão para compartilhamento de sua localização. Este campo poderá ser omitido caso o GPS esteja indisponível, isto é, sem sinal, ou em dispositivos sem o hardware necessário; ou caso o usuário negue o consentimento. |
| `data.riskSignals.geolocation.latitude` | number | não |  |  |  |
| `data.riskSignals.geolocation.longitude` | number | não |  |  |  |
| `data.riskSignals.geolocation.type` | string | não |  | COARSE, FINE, INFERRED |  |
| `data.riskSignals.isCallInProgress` | boolean | não |  |  | Indica chamada ativa no momento do vínculo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/media/AudioManager#getMode()).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/callkit/).<br>[Restrição] Caso o sinal de risco esteja disponível (cliente permitiu que fosse coletado), o mesmo deverá ser enviado |
| `data.riskSignals.isDevModeEnabled` | boolean | não |  |  | Indica se o dispositivo está em modo de desenvolvedor. |
| `data.riskSignals.isMockGPS` | boolean | não |  |  | Indica se o dispositivo está usando um GPS falso. Deve ser enviado sempre que exista o campo geolocation com tipo `COARSE` ou `FINE`.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/location/Location.html#isMock()) ou, para versões anteriores à 12, [link](https://developer.android.com/reference/android/location/Location.html#isFromMockProvider()).<br>[iOS] Informação obtida através dos links:<br>sourceInformation, [link](https://developer.apple.com/documentation/corelocation/cllocation/3861803-sourceinformation).<br>isSimulatedBySoftware, [link](https://developer.apple.com/documentation/corelocation/cllocationsourceinformation/3861807-issimulatedbysoftware). |
| `data.riskSignals.isEmulated` | boolean | não |  |  | Indica se o dispositivo é emulado ou real. |
| `data.riskSignals.isMonkeyRunner` | boolean | não |  |  | Indica o uso do MonkeyRunner. |
| `data.riskSignals.isCharging` | boolean | não |  |  | Indica se a bateria do dispositivo está sendo carregada.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/BatteryManager).<br>[iOS] Informações obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620045-batterymonitoringenabled/). |
| `data.riskSignals.antennaInformation` | string | não |  |  | Indica em qual antena o dispositivo está conectado. |
| `data.riskSignals.isUsbConnected` | boolean | não |  |  | Indica se o dispositivo está conectado a outro dispositivo via USB. |
| `data.riskSignals.integrity` | object | não |  |  | Informa a integridade do dispositivo e app.<br>[Android] Conforme documentação Play API Integrity, [link](https://developer.android.com/google/play/integrity/overview?hl=pt-br).<br>[iOS] Conforme documentação App Attest, [link](https://developer.apple.com/documentation/devicecheck/establishing-your-app-s-integrity). |
| `data.riskSignals.integrity.appRecognitionVerdict` | string | não |  |  | Informa a integridade do app |
| `data.riskSignals.integrity.deviceRecognitionVerdict` | string | não |  |  | Informa a integridade do dispositivo |
| `data.fidoAssertion` | object | sim |  |  | Dados da asserção |
| `data.fidoAssertion.id` | string | sim |  |  | Identificador da credencial. Deve ser o valor em formato base64url do campo rawId da chave pública utilizada no processo de autenticação. |
| `data.fidoAssertion.rawId` | string | sim |  |  | Identificador da credencial. Para envio à detentora de conta, o valor deste atributo deve ser idêntico ao valor do atributo id. |
| `data.fidoAssertion.type` | string | sim |  |  | Tipo da credencial. |
| `data.fidoAssertion.response` | object | sim |  |  | Traz as informações da resposta a asserção. |
| `data.fidoAssertion.response.clientDataJSON` | string | sim | `format=bytes` |  | Agrega as informações do aplicativo que gerou a credencial. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.authenticatorData` | string | sim | `format=bytes` |  | Representa a estrutura de dados do autenticador. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.signature` | string | sim | `format=bytes` |  | Sequência de bytes contendo a assinatura. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.userHandle` | string | sim | `format=bytes` |  | Nome de usuário que foi enviado durante a criação da credencial. Deve ser enviado no formato base64url para a detentora de conta.<br>Caso o autenticador FIDO2 não retorne este campo, a iniciadora deve enviar uma string vazia à detentora de conta. |
| `data.fidoAssertion.clientExtensionResults` | object | não |  |  | Estrutura para extensão de resultados |

### Resposta 204: igual à de `POST /enrollments/{enrollmentId}/risk-signals 204`

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | STATUS_VINCULO_INVALIDO, STATUS_CONSENTIMENTO_INVALIDO, RISCO, FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA, CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA, ORIGEM_FIDO_INVALIDA | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo ```fidoAssertion.response.clientDataJSON.origin``` não pode ser verificado. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- STATUS_CONSENTIMENTO_INVALIDO: Status do consentimento inválido.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Falta de sinais obrigatórios para a plataforma do usuário.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- ORIGEM_FIDO_INVALIDA: "Origin" não pode ser verificada. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key).<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo ```fidoAssertion.response.clientDataJSON.origin``` não pode ser verificado. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`


## POST /recurring-consents/{recurringConsentId}/authorise

Autorização de um consentimento de Pix Automático em status AWAITING_AUTHORISATION a partir do access_token emitido pela jornada sem redirecionamento e envio de sinais de risco.
Consentimentos de alçadas únicas devem transitar para o status AUTHORISED na execução com sucesso desse método. Para consentimentos com múltiplas alçadas aprovadoras, o consentimento deverá permanecer em PARTIALLY_ACCEPTED até que todos os aprovadores tenham autorizado. Em caso de falha de negócio (HTTP Status Code 422), o consentimento de pagamento deve transitar para o status REJECTED e seguir os motivos de rejeição presentes na API de pagamentos Automáticos.  
Caso a detentora identifique que a conta de débito informada pelo iniciador na criação do consentimento diverge da conta de débito vinculada ao dispositivo, o detentor deve retornar neste método o erro HTTP 422 com código CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO e rejeitar o consentimento com o motivo CONTA_NAO_PERMITE_PAGAMENTO.  
Se o iniciador, durante a criação do consentimento, omitir a conta de débito, o detentor deve considerar a conta de débito associada ao vínculo autorizado para o preenchimento do objeto /data/debtorAccount, presente no consentimento.  
Os limites relacionados ao vínculo não devem ser validados durante o processo de autorização deste consentimento nem durante o ciclo de vida.

Segurança: OAuth2AuthorizationCodePayments [openid, enrollment:enrollmentId, payments]; OAuth2AuthorizationCodeRecurringPayments [openid, enrollment:enrollmentId, recurring-payments]; OAuth2AuthorizationCodePaymentsAndRecurring [openid, enrollment:enrollmentId, recurring-payments, payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `recurringConsentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O `recurringConsentId` é o identificador único do consentimento de longa duração e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independe da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para `recurringConsentId` temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora (bancoex).<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com a iniciadora. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com a iniciadora. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser "espelhado" pela detentora (server) no cabeçalho de resposta. Caso não seja recebido ou se for recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. A iniciadora deve acatar o valor recebido da detentora. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto que contém sinais de risco e o id do vínculo de conta para avaliação da autorização de um consentimento de pagamento. |
| `data.enrollmentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do vínculo de conta criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para enrollmentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição detentora de conta (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.riskSignals` | object | sim |  |  | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| `data.riskSignals.deviceId` | string | sim |  |  | ID único do dispositivo gerado pela plataforma.<br>A geração deve utilizar-se da propriedade do sistema que identifica a combinação de usuário logado, chave de assinatura do aplicativo e dispositivo ou de algoritmos heurísticos capazes de criar um identificador único para o dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/provider/Settings.Secure#ANDROID_ID).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620059-identifierforvendor/). |
| `data.riskSignals.isRootedDevice` | boolean | não |  |  | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.screenBrightness` | number | não | `format=double` |  | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.elapsedTimeSinceBoot` | integer | não | `format=int64` |  | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| `data.riskSignals.osVersion` | string | sim |  |  | Versão do sistema operacional.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/Build.VERSION#RELEASE).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620043-systemversion/). |
| `data.riskSignals.userTimeZoneOffset` | string | sim |  |  | Indica a configuração de fuso horário do dispositivo do usuário, com o formato UTC offset: ±hh[:mm]. O formato especificado permite a omissão da parte correspondente aos minutos, caso esta última tenha valor zero. Assim, ambos os valores '-03:00' e '-03' são válidos e representam o mesmo fuso horário.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/time/ZonedDateTime#getOffset()) ou, para versões anteriores à 8.0, [link](https://developer.android.com/reference/java/util/TimeZone#getOffset(long)).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/foundation/timezone/). |
| `data.riskSignals.language` | string | sim |  |  | Indica o idioma do dispositivo no formato ISO 639-1.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/java/util/Locale#getLanguage()).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/foundation/locale/languagecode/). |
| `data.riskSignals.screenDimensions` | object | sim |  |  | Dimensões que o aplicativo ocupa na tela do dispositivo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/view/WindowMetrics#getBounds()), ou, para versões anteriores à 11, [link](https://developer.android.com/reference/android/util/DisplayMetrics).<br>[iOS] - Informação obtida através do [link](https://developer.apple.com/documentation/metal/mtlrasterizationratemap/3088873-screensize/). |
| `data.riskSignals.screenDimensions.height` | integer | sim |  |  | Altura da tela, em pixels. |
| `data.riskSignals.screenDimensions.width` | integer | sim |  |  | Largura da tela, em pixels. |
| `data.riskSignals.accountTenure` | string | sim | `format=date pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Data de cadastro do cliente na iniciadora. |
| `data.riskSignals.geolocation` | object | não |  |  | Localização do usuário, obtida com seu consentimento.<br>[Android] Informação obtida através do [link](https://developers.google.com/android/reference/com/google/android/gms/location/FusedLocationProviderClient#public-abstract-tasklocation-getlastlocation) considerando as permissões necessárias.<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/corelocation/).<br>[Restrição] A ITP deve solicitar ao usuário a permissão para compartilhamento de sua localização. Este campo poderá ser omitido caso o GPS esteja indisponível, isto é, sem sinal, ou em dispositivos sem o hardware necessário; ou caso o usuário negue o consentimento. |
| `data.riskSignals.geolocation.latitude` | number | não |  |  |  |
| `data.riskSignals.geolocation.longitude` | number | não |  |  |  |
| `data.riskSignals.geolocation.type` | string | não |  | COARSE, FINE, INFERRED |  |
| `data.riskSignals.isCallInProgress` | boolean | não |  |  | Indica chamada ativa no momento do vínculo.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/media/AudioManager#getMode()).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/callkit/).<br>[Restrição] Caso o sinal de risco esteja disponível (cliente permitiu que fosse coletado), o mesmo deverá ser enviado |
| `data.riskSignals.isDevModeEnabled` | boolean | não |  |  | Indica se o dispositivo está em modo de desenvolvedor. |
| `data.riskSignals.isMockGPS` | boolean | não |  |  | Indica se o dispositivo está usando um GPS falso. Deve ser enviado sempre que exista o campo geolocation com tipo `COARSE` ou `FINE`.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/location/Location.html#isMock()) ou, para versões anteriores à 12, [link](https://developer.android.com/reference/android/location/Location.html#isFromMockProvider()).<br>[iOS] Informação obtida através dos links:<br>sourceInformation, [link](https://developer.apple.com/documentation/corelocation/cllocation/3861803-sourceinformation).<br>isSimulatedBySoftware, [link](https://developer.apple.com/documentation/corelocation/cllocationsourceinformation/3861807-issimulatedbysoftware). |
| `data.riskSignals.isEmulated` | boolean | não |  |  | Indica se o dispositivo é emulado ou real. |
| `data.riskSignals.isMonkeyRunner` | boolean | não |  |  | Indica o uso do MonkeyRunner. |
| `data.riskSignals.isCharging` | boolean | não |  |  | Indica se a bateria do dispositivo está sendo carregada.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/BatteryManager).<br>[iOS] Informações obtida através do [link](https://developer.apple.com/documentation/uikit/uidevice/1620045-batterymonitoringenabled/). |
| `data.riskSignals.antennaInformation` | string | não |  |  | Indica em qual antena o dispositivo está conectado. |
| `data.riskSignals.isUsbConnected` | boolean | não |  |  | Indica se o dispositivo está conectado a outro dispositivo via USB. |
| `data.riskSignals.integrity` | object | não |  |  | Informa a integridade do dispositivo e app.<br>[Android] Conforme documentação Play API Integrity, [link](https://developer.android.com/google/play/integrity/overview?hl=pt-br).<br>[iOS] Conforme documentação App Attest, [link](https://developer.apple.com/documentation/devicecheck/establishing-your-app-s-integrity). |
| `data.riskSignals.integrity.appRecognitionVerdict` | string | não |  |  | Informa a integridade do app |
| `data.riskSignals.integrity.deviceRecognitionVerdict` | string | não |  |  | Informa a integridade do dispositivo |
| `data.fidoAssertion` | object | sim |  |  | Dados da asserção |
| `data.fidoAssertion.id` | string | sim |  |  | Identificador da credencial. Deve ser o valor em formato base64url do campo rawId da chave pública utilizada no processo de autenticação. |
| `data.fidoAssertion.rawId` | string | sim |  |  | Identificador da credencial. Para envio à detentora de conta, o valor deste atributo deve ser idêntico ao valor do atributo id. |
| `data.fidoAssertion.type` | string | sim |  |  | Tipo da credencial. |
| `data.fidoAssertion.response` | object | sim |  |  | Traz as informações da resposta a asserção. |
| `data.fidoAssertion.response.clientDataJSON` | string | sim | `format=bytes` |  | Agrega as informações do aplicativo que gerou a credencial. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.authenticatorData` | string | sim | `format=bytes` |  | Representa a estrutura de dados do autenticador. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.signature` | string | sim | `format=bytes` |  | Sequência de bytes contendo a assinatura. Deve ser enviado no formato base64url para a detentora de conta. |
| `data.fidoAssertion.response.userHandle` | string | sim | `format=bytes` |  | Nome de usuário que foi enviado durante a criação da credencial. Deve ser enviado no formato base64url para a detentora de conta.<br>Caso o autenticador FIDO2 não retorne este campo, a iniciadora deve enviar uma string vazia à detentora de conta. |
| `data.fidoAssertion.clientExtensionResults` | object | não |  |  | Estrutura para extensão de resultados |

### Resposta 204: igual à de `POST /enrollments/{enrollmentId}/risk-signals 204`

### Resposta 400: igual à de `POST /enrollments 400`

### Resposta 401: igual à de `POST /enrollments 401`

### Resposta 403: igual à de `GET /enrollments/{enrollmentId} 403`

### Resposta 404: igual à de `POST /enrollments 404`

### Resposta 405: igual à de `POST /enrollments 405`

### Resposta 406: igual à de `POST /enrollments 406`

### Resposta 415: igual à de `POST /enrollments 415`

### Resposta 422

A solicitação foi bem-formada, mas não pôde ser processada devido à lógica de negócios específica da solicitação.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1` |  |  |
| `errors[].code` | string | sim |  | STATUS_VINCULO_INVALIDO, STATUS_CONSENTIMENTO_INVALIDO, ORIGEM_FIDO_INVALIDA, RISCO, FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA, CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo ```fidoAssertion.response.clientDataJSON.origin``` não pode ser verificado.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- STATUS_CONSENTIMENTO_INVALIDO: Status do consentimento inválido.<br>- ORIGEM_FIDO_INVALIDA: "Origin" não pode ser verificada.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Falta de sinais obrigatórios para a plataforma do usuário.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo [response.clientDataJSON.origin](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) não pode ser verificado.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, timezone UTC(UTC time format). |

### Resposta 500: igual à de `POST /enrollments 500`

### Resposta 504: igual à de `POST /enrollments 504`

### Resposta 529: igual à de `POST /enrollments 529`

### Resposta default: igual à de `POST /enrollments default`

