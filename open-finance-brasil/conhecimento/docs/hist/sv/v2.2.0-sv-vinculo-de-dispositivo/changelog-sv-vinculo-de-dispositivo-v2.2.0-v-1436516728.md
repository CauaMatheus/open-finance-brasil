---
id: "1436516728"
titulo: "Changelog - [SV] Vínculo de dispositivo - v2.2.0 - v2.2.0-rc.3"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436516728/Changelog+-+SV+V+nculo+de+dispositivo+-+v2.2.0+-+v2.2.0-rc.3"
atualizado: "2026-01-12"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos sem Redirecionamento > Histórico de Especificações - [SV] Pagamento sem Redirecionamento > v2.2.0 - [SV] Vínculo de dispositivo"
historico: true
---

# Changelog - [SV] Vínculo de dispositivo - v2.2.0 - v2.2.0-rc.3

[ChangeLog api_version__2…](changelog-sv-vinculo-de-dispositivo-v2.2.0-v-1436516728.md)

## Alteração na parte de orientações dentro do swagger

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| /info | Alterado - "description" | Alteração | Família de API para permitir o pagamento sem redirecionamento via Open Finance Brasil.<br>Permite tanto o gerenciamento dos dispositivos vinculados as contas quanto a autorização de consentimentos criados via fluxo sem redirecionamento.<br>## Validação de origin nos endpoints FIDO<br>Durante o cadastro do cliente (DCR/DCM), o software statement assertion possui um atributo nomeado software_origin_uris.<br>Esse atributo armazena as origens permitidas para utilização do protocolo FIDO.<br>Nas chamadas que possuem o argumento clientDataJSON (fido-registration e authorise), o atributo origin deve ser extraído do clientDataJSON e deve ser realizada a verificação se a origin do mesmo está contida no software_origin_uris informado no momento do DCR/DCM.<br>Caso a instituição iniciadora altere ou inclua o valor do atributo software_origin_uris, será necessária realização de um novo processo de DCM com as detentoras | Família de API para permitir o pagamento sem redirecionamento via Open Finance Brasil.<br>Permite tanto o gerenciamento dos dispositivos vinculados as contas quanto a autorização de consentimentos criados via fluxo sem redirecionamento.<br>## Validação de origin nos endpoints FIDO<br>Durante o cadastro do cliente (DCR/DCM), o software statement assertion possui um atributo nomeado software_origin_uris.<br>Esse atributo armazena as origens permitidas para utilização do protocolo FIDO.<br>Nas chamadas que possuem o argumento clientDataJSON (fido-registration e authorise), o atributo origin deve ser extraído do clientDataJSON e deve ser realizada a verificação se a origin do mesmo está contida no software_origin_uris informado no momento do DCR/DCM.<br>Caso a instituição iniciadora altere ou inclua o valor do atributo software_origin_uris, será necessária realização de um novo processo de DCM com as detentoras.<br>## Sobre os limites do dispositivo vinculado no Pix Automático<br>Existem alguns limites que estão envolvidos durante o processo de autorização de um consentimento e o envio dos pagamentos, seja do inicial avulso ou das recorrências, para Pix Automático. Os limites envolvidos e o tratamento esperado pela instituição detentora são:<br>- Limite diário do vínculo: Deve ser considerado apenas durante o pagamento inicial avulso e não deve ser considerado para pagamentos que representem as recorrências de Pix Automático.<br>- Limite por transação do vínculo: Deve ser considerado apenas durante o pagamento inicial avulso e não deve ser considerado para pagamentos que representem as recorrências de Pix Automático.<br>Considerando que a falha no pagamento inicial avulso não implica em rejeite síncrono do consentimento de Pix Automático, problemas de limite e/ou saldo não devem impedir a criação ou autorização do consentimento.<br>O valor mínimo definido pelo recebedor no âmbito do Pix Automático também não é alvo de validação durante a autorização do consentimento através desta API.<br>Por fim, os limites do pagamento das recorrências a ser considerado são os definidos no consentimento de Pix Automático. |
| /info | Alterado - "version" | Alteração | 2.1.0 | 2.2.0 |
| /tags | Alterado - "length" | Alteração | 2 | 3 |
| /tags | Adicionado - "Pix Automático" | Adição |  |  |
| paths | Adicionado - "/recurring-consents/{recurringConsentId}/authorise" | Adição |  |  |

## POST /enrollments

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - Quantidade de fluxos para geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2ClientCredentialsPaymentsAndRecurring`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2ClientCredentialsRecurringPayments`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2ClientCredentials" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2ClientCredentialsPayments" | Adição |  |  |

## GET /enrollments/{enrollmentId}

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| get/responses | Adicionado - "504" | Adição |  |  |
| get/security | Alterado - Quantidade de fluxos para geração de credencial | Alteração | 1 | 3 |
| get/security | Adicionado - "`OAuth2ClientCredentialsPaymentsAndRecurring`" | Adição |  |  |
| get/security | Adicionado - "`OAuth2ClientCredentialsRecurringPayments`" | Adição |  |  |
| get/security/0 | Removido - "OAuth2ClientCredentials" | Remoção |  |  |
| get/security/0 | Adicionado - "OAuth2ClientCredentialsPayments" | Adição |  |  |

## PATCH /enrollments/{enrollmentId}

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| patch/responses | Adicionado - "415" | Adição |  |  |
| patch/responses | Adicionado - "504" | Adição |  |  |
| patch/security | Alterado - Quantidade de fluxos para geração de credencial | Alteração | 1 | 3 |
| patch/security | Adicionado - "`OAuth2ClientCredentialsPaymentsAndRecurring`" | Adição |  |  |
| patch/security | Adicionado - "`OAuth2ClientCredentialsRecurringPayments`" | Adição |  |  |
| patch/security/0 | Removido - "OAuth2ClientCredentials" | Remoção |  |  |
| patch/security/0 | Adicionado - "OAuth2ClientCredentialsPayments" | Adição |  |  |

## POST /enrollments/{enrollmentId}/fido-registration-options

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - Quantidade de fluxos de geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2AuthorizationCodeRecurringPayments`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2AuthorizationCodePaymentsAndRecurring`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2AuthorizationCode" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2AuthorizationCodePayments" | Adição |  |  |

## POST /enrollments/{enrollmentId}/fido-registration

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - Quantidade de fluxos de geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2AuthorizationCodeRecurringPayments`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2AuthorizationCodePaymentsAndRecurring`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2AuthorizationCode" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2AuthorizationCodePayments" | Adição |  |  |

## POST /enrollments/{enrollmentId}/risk-signals

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data | Alterado - "description" | Alteração | Informa a integridade do dispositivo e app | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| post/requestBody/data/elapsedTimeSinceBoot | Alterado - "description" | Alteração | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/isRootedDevice | Alterado - "description" | Alteração | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/screenBrightness | Alterado - "description" | Alteração | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - "length" | Alteração | 1 | 3 |
| post/security | Adicionado - "1" | Adição |  |  |
| post/security | Adicionado - "2" | Adição |  |  |
| post/security/0 | Removido - "OAuth2ClientCredentials" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2ClientCredentialsPayments" | Adição |  |  |

## POST /enrollments/{enrollmentId}/fido-sign-options

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - Quantidade de fluxos para geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2ClientCredentialsPaymentsAndRecurring`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2ClientCredentialsRecurringPayments`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2ClientCredentials" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2ClientCredentialsPayments" | Adição |  |  |

## POST /consents/{consentId}/authorise

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/riskSignals | Alterado - "description" | Alteração | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| post/requestBody/data/riskSignals/elapsedTimeSinceBoot | Alterado - "description" | Alteração | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/riskSignals/isRootedDevice | Alterado - "description" | Alteração | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/riskSignals/screenBrightness | Alterado - "description" | Alteração | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/responses | Adicionado - "504" | Adição |  |  |
| post/security | Alterado - Quantidade de fluxos de geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2AuthorizationCodeRecurringPayments`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2AuthorizationCodePaymentsAndRecurring`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2AuthorizationCode" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2AuthorizationCodePayments" | Adição |  |  |

## POST /recurring-consents/{recurringConsentId}/authorise

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/requestBody/data/riskSignals | Alterado - "description" | Alteração | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. | Conjunto de sinais extraídos do dispositivo do usuário para ativação do consentimento de pagamento.<br>Em casos de autenticação cross-platform, deve ser considerado o dispositivo utilizado para acesso ao canal da instituição, não o autenticador externo utilizado para assinatura.<br>A obrigatoriedade das informações variam de acordo com a plataforma utilizada. |
| post/requestBody/data/riskSignals/elapsedTimeSinceBoot | Alterado - "description" | Alteração | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica por quanto tempo (em milissegundos) o dispositivo está ligado.<br>[Android] Informação obtida através do [link](https://developer.android.com/reference/android/os/SystemClock#elapsedRealtime%28%29).<br>[iOS] Informação obtida através do [link](https://developer.apple.com/documentation/kernel/kern/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/riskSignals/isRootedDevice | Alterado - "description" | Alteração | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica se o dispositivo atualmente está com permissão de “root”.<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/requestBody/data/riskSignals/screenBrightness | Alterado - "description" | Alteração | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o sistema operacional utilizado pelo usuário durante a vinculação de conta ou realização do pagamento for Android ou iOS. | Indica o nível de brilho da tela do dispositivo.<br>[Android] O valor é inteiro, tipicamente entre 0 a 255, podendo a faixa de valores variar de acordo com o fabricante do celular. Referência no [link](https://developer.android.com/reference/android/provider/Settings.System#SCREEN_BRIGHTNESS).<br>[iOS] O valor é ponto flutuante entre “0.0” e “1.0”. Referência no [link](https://developer.apple.com/documentation/uikit/uiscreen/).<br>[Restrição] Campos de envio obrigatório quando o usuário utilizar uma aplicação nativa para Android ou iOS. |
| post/responses | Adicionado - "415" | Adição |  |  |
| post/responses | Adicionado - "504" | Adição |  |  |
| post/responses/422/errors/items/code | Alterado - "description" | Alteração | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. | Códigos de erros previstos:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo `.response.clientDataJSON.origin` não pode ser verificado.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| post/responses/422/errors/items/code/enum | Adicionado - "ORIGEM_FIDO_INVALIDA" | Adição |  | enum |
| post/responses/422/errors/items/detail | Alterado - "description" | Alteração | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). | Descrição específica do erro de acordo com o código reportado:<br>- STATUS_VINCULO_INVALIDO: O vínculo de conta não possui status AUTHORISED.<br>- STATUS_CONSENTIMENTO_INVALIDO: O consentimento de pagamentos não possui status AWAITING_AUTHORISATION.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- ORIGEM_FIDO_INVALIDA: O valor contido no campo [response.clientDataJSON.origin](https://www.w3.org/TR/webauthn-2/#dom-authenticatorresponse-clientdatajson) não pode ser verificado.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Os sinais obrigatórios para a plataforma do usuário não foram enviados em sua totalidade.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| post/responses/422/errors/items/title | Alterado - "description" | Alteração | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- STATUS_CONSENTIMENTO_INVALIDO: Status do consentimento inválido.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Falta de sinais obrigatórios para a plataforma do usuário.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. | Título específico do erro reportado, de acordo com o código enviado:<br>- STATUS_VINCULO_INVALIDO: Status do vínculo de conta inválido.<br>- STATUS_CONSENTIMENTO_INVALIDO: Status do consentimento inválido.<br>- ORIGEM_FIDO_INVALIDA: "Origin" não pode ser verificada.<br>- RISCO: Validação síncrona dos sinais de risco impediram a ativação do consentimento.<br>- FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA: Falta de sinais obrigatórios para a plataforma do usuário.<br>- CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO: A conta de débito informada pelo iniciador não condiz com a conta de débito vinculada ao dispositivo.<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- ERRO_IDEMPOTENCIA: Erro idempotência. |
| post/security | Alterado - Quantidade de fluxos de geração de credencial | Alteração | 1 | 3 |
| post/security | Adicionado - "`OAuth2AuthorizationCodeRecurringPayments`" | Adição |  |  |
| post/security | Adicionado - "`OAuth2AuthorizationCodePaymentsAndRecurring`" | Adição |  |  |
| post/security/0 | Removido - "OAuth2AuthorizationCode" | Remoção |  |  |
| post/security/0 | Adicionado - "OAuth2AuthorizationCodePayments" | Adição |  |  |
