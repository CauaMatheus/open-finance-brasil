# API Payment Initiation - Open Finance Brasil — 5.0.0

Fonte: `conhecimento/openapi/payments/5.0.0.yaml`

## Descrição geral

API de Iniciação de Pagamentos, responsável por viabilizar as operações de iniciação de pagamentos para o Open Finance Brasil.
Para cada uma das formas de pagamento previstas é necessário obter prévio consentimento do cliente através dos `endpoints` dedicados ao consentimento nesta API.

# Orientações
No diretório de participantes duas `Roles` estão relacionadas à presente API:
- `CONTA`, referente às instituições detentoras de conta participantes do Open Finance Brasil;
- `PAGTO`, referente às instituições iniciadoras de pagamento participantes do Open Finance Brasil. 
Os tokens utilizados para consumo nos endpoints de consentimentos devem possuir o scope `payments` e os `endpoints` de pagamentos devem possuir os `scopes`, `openid` e `payments`. 
Esta API não requer a implementação de `permissions` para sua utilização. Todas as requisições e respostas devem ser assinadas seguindo o protocolo estabelecido na sessão <a href="https://openbanking-brasil.github.io/areadesenvolvedor/#assinaturas" target="_blank">Assinaturas</a> do guia de segurança.

## Regras do arranjo Pix
A implementação e o uso da API de Pagamentos Pix devem seguir as regras do arranjo Pix do Banco Central, que podem ser encontradas no link abaixo:   
[https://www.bcb.gov.br/estabilidadefinanceira/pix?modalAberto=regulamentacao_pix](https://www.bcb.gov.br/estabilidadefinanceira/pix?modalAberto=regulamentacao_pix)

## Assinatura de payloads

No contexto da API Payment Initiation, os `payloads` de mensagem que trafegam tanto por parte da instituição iniciadora de transação de pagamento quanto por parte da instituição detentora
de conta devem estar assinados. Para o processo de assinatura destes `payloads` as instituições devem seguir as especificações de segurança publicadas no Portal do desenvolvedor:

- Certificados exigidos para assinatura de mensagens:
[[EN] Padrão de Certificados Open Finance Brasil 2.1](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/82084176/EN+Padr+o+de+Certificados+Open+Finance+Brasil+2.1%20%E2%80%8B)

- Como assinar o payload JWS: [Como Assinar o Payload](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/180061175/Como+Assinar+o+Payload+-+v3.0.0+-+Pagamentos)

## Controle de acesso

Os endpoints de consulta e cancelamento devem suportar somente acesso a partir de access_token emitido por meio de um grant_type do tipo client_credentials.

Para a criação do consentimento deve-se utilizar client_credentials e para criação de pagamentos deve-se utilizar authorization_code.

## Aprovações de múltipla alçada

- Para o caso de pagamento imediato, todas as aprovações necessárias devem ser realizadas nos canais da detentora até às 23:59 (horário de Brasília) da data de solicitação do pagamento. 
Já para o caso de pagamento agendado, todas as aprovações devem ser realizadas até o exato dia anterior à data/hora prevista para primeira liquidação, respeitando a data/hora limite suportada pela detentora. 
Caso não seja possível aprovação, o consentimento deve ser rejeitado pelo detentor.

## Validações para pagamentos recorrentes

- No cenário onde o usuário pagador tenha agendado recorrências para os dias 29, 30 ou 31 de cada mês e o dia previsto na recorrência não exista no respectivo mês, 
o iniciador deve enviar a ordem de pagamento para liquidação com o endToEndId representando o dia seguinte à data prevista para a liquidação. 
Se identificado pelo detentor que a data enviada no endToEndId corresponde a um dia inexistente, ele deve rejeitar o pagamento com erro 422, 
com código PARAMETRO_INVALIDO e detalhe “Data de liquidação inválida”

- Quando o detentor receber mais de um item na lista de pagamentos enviados pelo iniciador e optar por responder 
assincronamente, é de responsabilidade do detentor realizar a transição para o status SCHD de todos os itens enviados na 
lista de pagamentos em até 60 minutos (contados a partir da resposta de sucesso da solicitação). 
Caso não seja possível realizar a transição de todos os pagamentos para SCHD, o detentor deverá mover todos os pagamentos 
enviados pelo iniciador naquela mesma requisição para RJCT e preencher o motivo de rejeição correspondente, 
FALHA_AGENDAMENTO_PAGAMENTOS. O consentimento irá para CONSUMED.

- Durante a liquidação de pagamentos agendados, seguindo a resolução BCB n402, de 22/07/2024, previamente ao envio de um
pagamento à liquidação, o detentor deve consultar a chave utilizada para o agendamento no DICT. Se a consulta retornar que
a chave Pix não está registrada ou que os dados da chave divergem dos dados durante o agendamento, o detentor não deve
enviar o Pix para Liquidação. Todos os pagamentos associados a esse consentimento devem ser rejeitados com o
motivo CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO, e o usuário pagador deve ser notificado

## Pix Saque e Troco
- A partir da versão 5.0.0 da API Pagamentos passa a ser possível a realização de Saques e Trocos através das funcionalidades disponíveis para tal no arranjo Pix. Para a realização das operações, as ITPs devem passar a reportar o payloadJWS completo que foi gerado pelo PSP do Recebedor, o qual contém todos os dados necessários para a validação das informações da operação em questão.  
- Ao receber um pedido de criação de consentimento que esteja marcado como ```WITHDRAW``` ou ```CHANGE``` no campo ```/data/payment/purpose```, o PSP do Pagador (Detentor) deverá consultar os dados do agente e do facilitador do serviço dentro do payloadJWS enviado pelo ITP, assim como os outros dados pertinentes a operação solicitada.  
- A identificação também deverá ser realizada pelo PSP do Pagador ao enviar a mensagem ```PACS.008``` ao SPI, com a marcação correta da finalidade da transação sendo realizada, bem como outras informações necessárias para a correta liquidação da operação de Saque ou Troco.  
- Apenas pagamentos iniciados por usuários com plenos poderes de aprovação (que não necessitam de outras aprovações para autorização do consentimento) são permitidos. Pagamentos dependentes de múltiplas alçadas aprovadoras devem ter o consentimento rejeitado, após a autorização do primeiro aprovador, com o motivo PERMISSAO_INSUFICIENTE.  
- Outras regras que devem ser observadas durante a validação e liquidação do QRCode de Pix Saque ou Pix Troco podem ser encontrados no Manual de Padrões para Iniciação do Pix, disponível no site do Banco Central.

## Validações
**Validações** (*após o processo de DCR e obtenção de token client credential*– não escopo dessa documentação)  
Durante a jornada de iniciação de pagamento, diferentes validações são necessárias pela instituição detentora 
de conta e devem ocorrer conforme a seguir: 

1. Na criação do consentimento (*POST /consents*); 
2. Na criação do pagamento - Síncrono (*POST /payments*); 
3. Validações na consulta do pagamento (*GET /pix/payments/{paymentId}*);
4. Demais validações executadas durante o processamento assíncrono do pagamento pela detentora, poderão ser consultados pela iniciadora através do endpoint (*GET /pix/payments/{paymentId}*) previstos com retorno HTTP Code 200 - OK com status RJCT (Rejected) e rejectionReason;
5. Demais validações executadas durante o processamento assíncrono do consentimento pela detentora poderão ser consultados pela iniciadora através do endpoint (*GET /consents/{consentId}*) previstos com retorno HTTP Code 200 – OK com status REJECTED e rejectionReason

**Os tipos de validações dispostas abaixo não determinam a ordem em que as instituições devem implementá-las**

1. **Validações na criação do consentimento (_POST /consents_)**  
  1.1 **Orientações Iniciais**  
    &ensp;1.1.1 Não devem ser retornadas na resposta deste endpointinformações associadas ao usuário/cliente (ex.  insuficiência de saldo, conta inexistente/bloqueada).  
    &ensp;1.1.2 Não devem ser executadas validações no DICT (Diretório de Identificadores de Contas Transacionais do Pix), a partir dos dados compartilhados nesse *endpoint*. Tais  validações podem ocorrer somente na criação do pagamento;  	
    &ensp;1.1.3 Não devem ser realizadas validações de informações sobre o usuário/cliente durante a criação do consentimento.
  1.2 **Casos de erro relacionados às permissões de segurança para acesso à API (ex. certificado, access_token, jwt, assinatura)**  
    &ensp;1.2.1 Validação de Certificado: Valida utilização de certificado correto durante processo de DCR - HTTP Code 401 (INVALID_CLIENT);  
    &ensp;1.2.2 Validação de Access_Token: Verifica se Access_Token utilizado está correto - HTTP Code 401 (UNAUTHORIZED);  
    &ensp;1.2.3 Validação de assinatura da mensagem: Valida se assinatura das mensagens enviadas está correta – HTTP Code 400 (BAD_SIGNATURE);  
    &ensp;1.2.4 Validação de Claims (exceto data);  
      &emsp;1.2.4.1 Valida se dados (aud, iss, iat e jti) são válidos - HTTP status code 403 – (INVALID_CLIENT);  
      &emsp;1.2.4.2 Valida reuso de jti - HTTP Code 403 (INVALID_CLIENT).  
  1.3 **Casos de erro sintáticos e semânticos, previstos com retorno HTTP Code 422 - Unprocessable Entity (detalhamento adicional na documentação técnica da API):**   
    &ensp;1.3.1 **Sintáticos**  
      &emsp;1.3.1.1 Envio de campos obrigatórios: Valida se todos os campos obrigatórios são informados (PARAMETRO_NAO_INFORMADO);  
      &emsp;1.3.1.2 Formatação de parâmetros: Valida se parâmetros informados obedecem a formatação especificada (PARAMETRO_INVALIDO).  
    &ensp;1.3.2 **Semânticos**  
      &emsp;1.3.2.1 Forma de pagamento: Valida se a forma de pagamento é suportada pela detentora (FORMA_PAGAMENTO_INVALIDA) **Obs. No detalhe do erro, a variável “modalidade” deve ser comunicada pela detentora da forma mais clara possível - ex. modalidade de pagamento não suportada (_localInstrument_ - QRES) ou tipo de arranjo pagamento não suportado (_type_ – ex. Pix / TED – previsto para inclusão futura);**  
      &emsp;1.3.2.2 Data de pagamento: Valida se a data de pagamento enviada é válida para a forma de pagamento selecionada (DATA_PAGAMENTO_INVALIDA);  
      &emsp;1.3.2.3 Detalhes do pagamento: Valida se determinado parâmetro informado obedece às regras de negócio (DETALHE_PAGAMENTO_INVALIDO);  
      &emsp;1.3.2.4 Demais validações não explicitamente informadas (ex. suspeita de fraude): (NAO_INFORMADO);  
      &emsp;1.3.2.5 Idempotência: Valida se há divergência entre chave de idempotência e informações enviadas (ERRO_IDEMPOTENCIA).  
      &emsp;1.3.2.6  O propósito informado é incompatível com os dados presentes na transação. (PROPOSITO_INVALIDO)

2. **Validações na criação do pagamento - Síncrono (_POST /payments_)**  
  2.1 **Casos de erro relacionados às permissões de segurança para acesso à API (ex. certificado, access_token, jwt, assinatura)**  
    &ensp;2.1.1 Validação de Certificado: Valida utilização de certificado correto durante processo de DCR - HTTP Code 401 (INVALID_CLIENT);  
    &ensp;2.1.2 Validação de Access_Token: Verifica se Access_Token utilizado está correto - HTTP Code 401 (UNAUTHORIZED);  
    &ensp;2.1.3 Validação de assinatura da mensagem: Valida se assinatura das mensagens enviadas está correta – HTTP Code 400 (BAD_SIGNATURE);  
    &ensp;2.1.4 Validação de Claims (exceto data);  
      &emsp;2.1.4.1 Valida se dados (aud, iss, iat e jti) são válidos - HTTP status code 403 – (INVALID_CLIENT);  
      &emsp;2.1.4.2 Valida reuso de jti - HTTP Code 403 (INVALID_CLIENT).  
  2.2 **Casos de erro sintáticos e semânticos, previstos com retorno HTTP Code 422 - Unprocessable Entity (detalhamento adicional na documentação técnica da API):**  
    &ensp;2.2.1 **Sintáticos**  
      &emsp;2.3.1.1 Envio de campos obrigatórios: Valida se todos os campos obrigatórios são informados (PARAMETRO_NAO_INFORMADO);  
      &emsp;2.3.1.2 Formatação de parâmetros: Valida se parâmetros informados obedecem a formatação especificada (PARAMETRO_INVALIDO).  
    &ensp;2.2.2 **Semânticos**  
      &emsp;2.2.2.1 Saldo do usuário: Valida se a conta selecionada possui saldo suficiente para realizar o pagamento (SALDO_INSUFICIENTE);  
      &emsp;2.2.2.2 Limites da transação: Valida se valor (ou quantidade de transações) ultrapassa faixa de limite parametrizada na detentora (VALOR_ACIMA_LIMITE);  
      &emsp;2.2.2.3 Valor informado (QR Code): Valida se valor enviado é válido para o QR Code informado (VALOR_INVALIDO);  
      &emsp;2.2.2.4 Cobrança inválida: Valida expiração, vencimento e status (COBRANCA_INVALIDA);  
      &emsp;2.2.2.5 Status Consentimento: Valida se o consentimento encontra-se em um dos estados finais “CONSUMED” ou “REJECTED" (CONSENTIMENTO_INVALIDO);  
      &emsp;2.2.2.6 Divergência entre pagamento e consentimento: Valida se dados do pagamento são diferentes dos dados do consentimento (PAGAMENTO_DIVERGENTE_CONSENTIMENTO)  
      &emsp;2.2.2.7 Recusado pela detentora: Valida se pagamento foi recusado pela detentora (PAGAMENTO_RECUSADO_DETENTORA), com a descrição do motivo de recusa (ex. chave Pix inválida, QRCode inválido, conta bloqueada);  
      &emsp;2.2.2.8 Detalhes do pagamento: Valida se determinado parâmetro informado obedece às regras de negócio (DETALHE_PAGAMENTO_INVALIDO);  
      &emsp;2.2.2.9 Demais validações não explicitamente informadas (ex. suspeita de fraude): (NAO_INFORMADO);  
      &emsp;2.2.2.10 Idempotência: Valida se há divergência entre chave de idempotência e informações enviadas (ERRO_IDEMPOTENCIA);  
      &emsp;2.2.2.11 Consentimento pendente de autorização: Em `PARTIALLY_ACCEPTED` aguardando aprovação de múltiplas alçadas. Não consome nem invalida o consentimento (CONSENTIMENTO_PENDENTE_AUTORIZACAO).  
  2.3 **Casos de erro para validações síncronas no DICT**  
    &ensp;Nesse cenário, o pagamento não é criado, porém o consentimento deve ser alterado para o status CONSUMED Retorno esperado do endpoint POST/Payments: HTTP Code 422 - Unprocessable Entity:  
    &ensp;• Erro por dados inválidos: Conforme item **2.2.2.8**  
    &ensp;• Erro por suspeita de fraude: Conforme item **2.2.2.9**  

3. **Validações na consulta do pagamento (_GET /pix/payments/{paymentId}_)**  
  3.1 **Casos de erro relacionados às permissões de segurança para acesso à API (ex. certificado, access_token)**  
    &ensp;3.1.1 Validação de Certificado: Valida utilização de certificado correto durante processo de DCR - HTTP Code 401 (INVALID_CLIENT);  
    &ensp;3.1.2 Validação de Access_Token: Verifica se Access_Token utilizado está correto - HTTP Code 401 (UNAUTHORIZED).  

4. **Demais validações executadas durante o processamento assíncrono do pagamento pela detentora, poderão ser consultados pela iniciadora através do endpoint _GET /pix/payments/{paymentId}_ previstos com retorno HTTP Code 200 - OK com status RJCT (Rejected) e rejectionReason conforme abaixo (detalhamento adicional na documentação técnica da API):**  
  4.1 **Demais validações durante processamento assíncrono**  
    &ensp;4.1.1 Saldo do usuário: Valida se a conta selecionada possui saldo suficiente para realizar o pagamento. No caso de um pagamento agendado, a validação só ocorre na tentativa de liquidação do pagamento (SALDO_INSUFICIENTE);  
    &ensp;4.1.2 Limites da transação: Valida se valor (ou quantidade de transações) ultrapassa faixa de limite parametrizada na detentora (VALOR_ACIMA_LIMITE);  
    &ensp;4.1.3 Valor informado (QR Code): Valida se valor enviado é válido para o QR Code informado (VALOR_INVALIDO);  
    &ensp;4.1.4 Cobrança inválida: Valida expiração, vencimento e status (COBRANCA_INVALIDA);  
    &ensp;4.1.5 Divergência entre pagamento e consentimento: Valida se dados do pagamento são diferentes dos dados do consentimento (PAGAMENTO_DIVERGENTE_CONSENTIMENTO);  
    &ensp;4.1.6 Recusado pela detentora: Valida se pagamento foi recusado pela detentora (PAGAMENTO_RECUSADO_DETENTORA), com a descrição do motivo de recusa (ex. chave Pix inválida, QRCode inválido, conta bloqueada);  
    &ensp;4.1.7 Detalhes do pagamento: Valida se determinado parâmetro informado obedece às regras de negócio (DETALHE_PAGAMENTO_INVALIDO);  
    &ensp;4.1.8 Demais validações não explicitamente informadas (ex. suspeita de fraude): (NAO_INFORMADO);  
    &ensp;4.1.9 Validação SPI: Externaliza validações no SPI (PAGAMENTO_RECUSADO_SPI);  
    &ensp;4.1.10 Falha em agendamentos: Uma ou mais incidências de pagamento não foram possíveis de ser agendadas (FALHA_AGENDAMENTO_PAGAMENTOS);  
    &ensp;4.1.11 Divergências entre dados das chaves pix para agendamento e liquidação: O pagamento agendado não pode ser enviado para liquidação devido a divergências entre dados da chave recebedora utilizada para criação do agendamento com a chave recebedora em momento de liquidação (CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO);  
    &ensp;4.1.12 Erro de infraestrutura na consulta ao DICT: Ocorreu uma falha de infraestrutura durante a consulta ao DICT (FALHA_INFRAESTRUTURA_DICT);   
    &ensp;4.1.13 Erro de infraestrutura na consulta ao ICP: Ocorreu uma falha de infraestrutura durante a consulta ao ICP (FALHA_INFRAESTRUTURA_ICP);   
    &ensp;4.1.14 Erro de infraestrutura na comunicação com o PSP do recebedor: Ocorreu uma falha de infraestrutura durante a comunicação com o PSP do recebedor (FALHA_INFRAESTRUTURA_PSP_RECEBEDOR);   
    &ensp;4.1.15 Erro de infraestrutura interno na detentora: Ocorreu uma falha de infraestrutura interna na detentora durante o processamento do pagamento (FALHA_INFRAESTRUTURA_DETENTORA);   
    &ensp;4.1.16 Erro de infraestrutura na consulta ao SPI: Ocorreu uma falha de infraestrutura durante a consulta ao SPI (FALHA_INFRAESTRUTURA_SPI).   
  4.2 **Casos de erro para validações assíncronas no DICT**  
    &ensp;Neste cenário o pagamento é criado com sucesso (status RCVD) e o consentimento é consumido (status CONSUMED), porém, as validações contra o DICT só ocorrerão de forma assíncrona e em caso de negativa será percebido pela iniciadora na consulta do pagamento (GET /Payments).  
    &ensp;Retorno esperado do endpoint GET /Payments: HTTP Code 200 - OK.  
    &ensp;Status do Pagamento: RJCT (Rejected), com as seguintes opções rejectionReason:  
    &ensp;• Erro por dados inválidos: Conforme item **4.1.7**;  
    &ensp;• Erro por suspeita de fraude: Conforme item **4.1.8**.

5. **Demais validações executadas durante o processamento assíncrono do consentimento pela detentora poderão ser consultados pela iniciadora através do endpoint _GET /consents/{consentId}_ previstos com retorno HTTP Code 200 – OK com status REJECTED e rejectionReason conforme abaixo:**  
  5.1 **Validações durante o processamento assíncrono**  
    &ensp;5.1.1 - Falha de infraestrutura: Ocorreu algum erro interno na detentora durante processamento da criação do consentimento (FALHA_INFRAESTRUTURA)  
    &ensp;5.1.2 - Tempo de autorização expirado: O usuário não confirmou o consentimento e o mesmo expirou (TEMPO_EXPIRADO_AUTORIZACAO);  
    &ensp;5.1.3 - Rejeitado pelo usuário: O usuário explicitamente rejeitou a autorização do consentimento (REJEITADO_USUARIO);  
    &ensp;5.1.4 - Mesma conta origem/destino: A conta indicada pelo usuário para recebimento é a mesma selecionada para o pagamento (CONTAS_ORIGEM_DESTINO_IGUAIS);  
    &ensp;5.1.5 - Tipo de conta inválida: A conta indicada não permite operações de pagamento (CONTA_NAO_PERMITE_PAGAMENTO);  
    &ensp;5.1.6 - Saldo do usuário: Valida se a conta selecionada possui saldo suficiente para realizar o pagamento. Essa validação não deverá ocorrer no caso de um pagamento agendado (SALDO_INSUFICIENTE);  
    &ensp;5.1.7 - Limites da transação: Valida se o valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente (VALOR_ACIMA_LIMITE);  
    &ensp;5.1.8 - QRCode inválido: O QRCode utilizado para a iniciação de pagamento não é válido (QRCODE_INVALIDO);  
    &ensp;5.1.9 - Valor inválido: O valor enviado não é válido para o QR Code informado (VALOR_INVALIDO);  
    &ensp;5.1.10 - Não informado: Demais validações não explicitamente informadas (ex. suspeita de fraude) e consentimentos rejeitados em versões que não existiam o campo rejectionReason na API de Pagamentos (NAO_INFORMADO)  
    &ensp;5.1.11 - Tempo expirado consumo: O usuário não finalizou o fluxo de pagamento e o consentimento expirou (TEMPO_EXPIRADO_CONSUMO).   
    &ensp;5.1.12 - Autenticação divergente: O usuário autenticado no ambiente da detentora não é o mesmo usuário autenticado no ambiente da iniciadora e que criou o consentimento (AUTENTICACAO_DIVERGENTE).   
    &ensp;5.1.13 - Permissão insuficiente: A solicitação de Saque ou Troco foi realizada por um usuário sem plenos poderes de aprovação (PERMISSAO_INSUFICIENTE).  
  5.2 **[Momentos obrigatórios de validação dos rejectionReasons de acordo com o funil de consentimentos.](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/150863940) Para casos em que um consentimento for rejeitado por mais de um motivo, seguir a ordem de prioridade da tabela.**
  ```
  |----------------------------------|------------------------------|---------------------|
  | Etapas do funil de consentimento | rejectionReason/code         | Ordem de prioridade |
  |----------------------------------|------------------------------|---------------------|
  |                                  | TEMPO_EXPIRADO_AUTORIZACAO   |          1          |
  | Início da autenticação           | FALHA_INFRAESTRUTURA         |          2          |
  |                                  | NAO_INFORMADO                |          3          |
  |----------------------------------|------------------------------|---------------------|
  |                                  | TEMPO_EXPIRADO_AUTORIZACAO   |          1          |
  |                                  | REJEITADO_USUARIO            |          2          |
  | Conclusão da autenticação        | FALHA_INFRAESTRUTURA         |          3          |
  |                                  | NAO_INFORMADO                |          4          |
  |----------------------------------|------------------------------|---------------------|
  |                                  | AUTENTICACAO_DIVERGENTE      |          1          |
  |                                  | CONTA_NAO_PERMITE_PAGAMENTO  |          2          |
  |                                  | CONTAS_ORIGEM_DESTINO_IGUAIS |          3          |
  |                                  | VALOR_INVALIDO               |          4          |
  | Autorização do cliente           | QRCODE_INVALIDO              |          5          |
  |                                  | VALOR_ACIMA_LIMITE           |          6          |
  |                                  | SALDO_INSUFICIENTE           |          7          |
  |                                  | FALHA_INFRAESTRUTURA         |          8          |
  |                                  | NAO_INFORMADO                |          9          |
  |----------------------------------|------------------------------|---------------------|
  |                                  | FALHA_INFRAESTRUTURA         |          1          |
  | Authorisation code emitido       | NAO_INFORMADO                |          2          |
  |                                  | TEMPO_EXPIRADO_CONSUMO       |          3          |
  |----------------------------------|------------------------------|---------------------|
  ```
  5.3 **Momentos obrigatórios de validação dos rejectionReasons de consentimentos autorizados via JSR**  
  Consentimentos autorizados a partir do fluxo sem redirecionamento possuem um funil de conversão diferente, dado que não há o redirecionamento e este é um grande segregador das etapas do funil.  
  Devido a isso, as validações e a ordem que estas devem ser feitas, descritas no tópico anterior, não se aplicam integralmente aos consentimentos que foram autorizados no fluxo sem redirecionamento. Para consentimentos autorizados via fluxo sem redirecionamento, os únicos motivos de rejeição cabíveis são:
  - TEMPO_EXPIRADO_AUTORIZACAO – Utilizado quando o gesto FIDO não foi realizado a tempo pelo cliente final
  - TEMPO_EXPIRADO_CONSUMO – Utilizado quando o ITP, em posse do consentimento autorizado, não envia o pagamento.
  - FALHA_INFRAESTRUTURA – Utilizado quando uma falha sistêmica impediu o avanço no processo do consentimento.  
  Demais validações que antes ocorriam no consentimento, agora devem ocorrer apenas em momento de pagamento. Permitindo assim que a detentora de contas tenha tempo de realizar as validações de maneira assíncrona a autorização do consentimento

  ### Cancelamento de Pagamentos
  Existem dois `endpoints` para cancelamento de pagamentos, um deles é o _PATCH /pix/payments/{paymentId}_ e o outro é o _PATCH /consents/{consentId}/pix/payments_.
  - O _PATCH /pix/payments/{paymentId}_ deve ser utilizado para o cancelamento de um pagamento de forma unitária. Não deve ser utilizado para o cancelamento de todos os agendamentos recorrentes associados a um consentimento.
  - O _PATCH /consents/{consentId}/pix/payments_ deve ser utilizado no cancelamento de todas as ocorrências de pagamentos agendados presentes em uma recorrência de pagamentos. Todos os pagamentos associados ao consentimento informado e passíveis de cancelamento (ainda não liquidados, com os status PDNG e SCHD) deverão ser cancelados.
  
  ## Quantidade máxima permitida para agendamentos recorrentes

  A quantidade máxima de pagamentos que podem transitar do iniciador para o detentor são de 60 pagamentos, independente do modelo de recorrência definido no consentimento, respeitando o prazo máximo de dois anos para agendamentos. 
  Caso a opção de recorrência enviada pelo iniciador não respeite a regra acima, o detentor deve retornar o erro 422 "PARAMETRO_INVALIDO" com o detalhe "Quantidade permitida de pagamentos excedida".

Servidores: https://api.banco.com.br/open-banking/payments/v5, https://apih.banco.com.br/open-banking/payments/v5

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| POST | `/consents` | Criar consentimento para a iniciação de pagamento. |
| GET | `/consents/{consentId}` | Consultar consentimento para iniciação de pagamento. |
| GET | `/consents/{consentId}/pix/payments` | Consultar pagamentos gerados a partir de um consentimento. |
| PATCH | `/consents/{consentId}/pix/payments` | Cancelar todos os pagamentos referentes ao mesmo Consentimento. |
| POST | `/pix/payments` | Criar iniciação de pagamento. |
| GET | `/pix/payments/{paymentId}` | Consultar iniciação de pagamento. |
| PATCH | `/pix/payments/{paymentId}` | Cancelar iniciação de pagamento. |

## POST /consents

Método de criação do consentimento para a iniciação de pagamento.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo as informações de consentimento para a iniciação de pagamento. |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição Iniciadora de Pagamento. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na instituição Iniciadora de Pagamento. [Restrição] Preenchimento obrigatório se usuário logado na instituição Iniciadora de Pagamento for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.creditor` | object | sim |  |  | Objeto contendo os dados do recebedor (creditor). |
| `data.creditor.personType` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Titular, pessoa natural ou juridica a quem se referem os dados de recebedor (creditor). |
| `data.creditor.cpfCnpj` | string | sim | `minLength=11 maxLength=14 pattern=^([0-9]{11})$\|^([0-9A-Z]{12}[0-9]{2})$` |  | Identificação da pessoa envolvida na transação.<br>Preencher com o CPF ou CNPJ, de acordo com o valor escolhido no campo type.<br>O CPF será utilizado com 11 números e deverá ser informado sem pontos ou traços.<br>O CNPJ será utilizado com 14 números e deverá ser informado sem pontos ou traços. |
| `data.creditor.name` | string | sim | `maxLength=150 pattern=^[\u0020-\u007E\u00A1-\u00FF]+$` |  | Em caso de pessoa natural deve ser informado o nome completo do titular da conta do recebedor.<br>Em caso de pessoa jurídica deve ser informada a razão social ou o nome fantasia da conta do recebedor. |
| `data.payment` | object | sim |  |  | Objeto contendo dados de pagamento para consentimento. |
| `data.payment.type` | string | sim |  | PIX | Este campo define o tipo de pagamento que será iniciado após a autorização do consentimento. |
| `data.payment.purpose` | string | não |  | IMMEDIATE, SINGLE_SCHEDULED, RECURRENT_SCHEDULED, WITHDRAW, CHANGE | Representa qual a finalidade da transação recebida.<br>- IMMEDIATE: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e imediato e não for um Pix    Saque ou Pix Troco;<br>- SINGLE_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e agendado;<br>- RECURRENT_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento não é único e é agendado;<br>- WITHDRAW: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de saque;<br>- CHANGE: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de troco.<br>[Restrições]<br>- Campo de envio obrigatório quando o valor do campo /data/payment/type for igual a PIX, e;<br>- Se preenchido o objetivo /data/payment/scheduled/single, apenas o valor SINGLE_SCHEDULED é permitidos, ou;<br>- Se preenchido um dos objetos /data/payment/scheduled/daily, /data/payment/scheduled/weekly, /data/payment/scheduled/monthly ou /data/payment/scheduled/custom, apenas o valor RECURRENT_SCHEDULED é permitido. |
| `data.payment.schedule` | object | não |  |  | [Restrição] Mutuamente excludente com o campo date.<br>Este campo é obrigatório no caso de agendamento.<br>Neste caso, o campo date não deverá ser informado.<br>O prazo máximo para o consentimento deverá ser de dois anos, contando a partir da data de criação do consentimento retornada na criação do mesmo (campo /data/creationDateTime).<br>Agendamento de pagamento único deve utilizar exclusivamente o objeto "single". |
| `data.payment.schedule.additionalInformation` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Texto livre para o Iniciador descrever de forma compreensível pelo usuário aprovador/pagador as características do agendamento solicitado.<br>O texto pode ser utilizado pelo detentor para exibição do resumo da transação durante aprovação do usuário aprovador/pagador. |
| `data.payment.schedule «oneOf 1»` | ScheduleSingle |  |  |  |  |
| `data.payment.schedule.single` | object | sim |  |  | Define a política de agendamento único. |
| `data.payment.schedule.single.date` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define a data alvo da liquidação do pagamento. O fuso horário de Brasília deve ser utilizado para criação e racionalização sobre os dados deste campo.<br>[Restrição] Esse campo deverá sempre ser no mínimo D+1 corrido, ou seja, a data imediatamente posterior em relação à data de criação do consentimento. O prazo máximo admitido para agendamento é de dois anos, contados a partir da data de criação do consentimento, limitando-se ao dia e mês correspondentes no segundo ano subsequente (Ex.: consentimento criado em 10/07/2026 permite agendamento até 10/07/2028). |
| `data.payment.schedule «oneOf 2»` | ScheduleDaily |  |  |  |  |
| `data.payment.schedule.daily` | object | sim |  |  |  |
| `data.payment.schedule.daily.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.daily.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 3»` | ScheduleWeekly |  |  |  |  |
| `data.payment.schedule.weekly` | object | sim |  |  |  |
| `data.payment.schedule.weekly.dayOfWeek` | string | sim |  | SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO, DOMINGO | Define o dia da semana planejado para a ocorrência das liquidações. |
| `data.payment.schedule.weekly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.weekly.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 4»` | ScheduleMonthly |  |  |  |  |
| `data.payment.schedule.monthly` | object | sim |  |  |  |
| `data.payment.schedule.monthly.dayOfMonth` | integer | sim | `minimum=1 maximum=31` |  | Define o dia do mês planejado para a ocorrência das liquidações. |
| `data.payment.schedule.monthly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.monthly.quantity` | integer | sim | `format=int32 minimum=2 maximum=24` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 5»` | ScheduleCustom |  |  |  |  |
| `data.payment.schedule.custom` | object | sim |  |  | [Restrição] As datas enviadas na lista de datas (array “dates”) não podem ser repetidas.<br>Caso datas repetidas sejam enviadas, o detentor deve rejeitar a criação do consentimento, informando o erro PARAMETRO_INVALIDO. |
| `data.payment.schedule.custom.dates` | array<string> | sim | `minItems=2 maxItems=60 item.format=date item.maxLength=10 item.pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define os dias em que estão planejadas as ocorrências das liquidações. |
| `data.payment.date` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | [Restrição] Mutuamente excludente com o objeto schedule.<br>Este campo é obrigatório no caso de pagamento único.<br>Neste caso, o objeto schedule não deve ser informado. |
| `data.payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data.payment.ibgeTownCode` | string | não | `minLength=7 maxLength=7 pattern=^\d{7}$` |  | O campo ibgetowncode, no arranjo PIX, tem o mesmo comportamento que o campo codMun descrito no manual do PIX.<br>Caso a informação referente ao município não seja enviada; o PSP do recebedor assumirá que não existem feriados estaduais e municipais no período em questão;<br>No caso de QRCode Dinâmico com vencimento, deve prevalecer o código do município do usuário pagador informado pelo prestador do serviço de iniciação.<br>[Restrição] Para QRCode Dinâmico com vencimento é obrigatório o envio desse parâmetro pelo ITP para que o Detentor possa utiliza-lo em sua consulta. É obrigatório que o Detentor utilize o valor informado pelo ITP em sua consulta ao QRCode no PSP Recebedor |
| `data.payment.details` | object | sim |  |  | Objeto contendo os detalhes do pagamento. |
| `data.payment.details.payloadJWS` | string | não | `maxLength=16384 pattern=^[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+$` |  | Representa o payloadJWS obtido pela ITP na leitura do QR dinâmico. Devem ser enviados todos os fragmentos capturados do JWT que representa o QR gerado pelo PSP do Recebedor, permitindo ao detentor de contas validar os dados das cobranças repassadas pelo ITP.<br>[Restrição] Campo de envio obrigatório quando o valor presente em ```/data/payment/details/localInstrument``` for igual a APDN ou QRDN. |
| `data.payment.details.localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data.payment.details.qrCode` | string | não | `maxLength=512 pattern=[\w\W\s]*` |  | Representa a sequência de caracteres correspondente ao QRCode disponibilizado para o pagador, podendo ser obtido pelo leitor do dispositivo do pagador ou por copia e cola. Deve estar no formato UTF-8 e propiciar o retorno dos dados do pagador após a consulta no DICT. Para casos onde “/data/payment/details/localInstrument” for igual a QRDN ou APDN, os dados da cobrança serão repassados pelo ITP no campo “/data/payment/details/payloadJWS”, permitindo ao detentor validar os dados da cobrança sem a necessidade de consultar o payloadJWS do QRCode em questão através da URL. Não é vedada ao detentor realizar a consulta, porém, em casos de mudança do valor do campo "txId", a detentora deverá confiar no payloadJWS repassado pela ITP.<br>[Restrição] Campo de preenchimento obrigatório quando o valor de /data/payment/details/localInstrument for igual a QRDN, APDN, QRES ou APES, observado o tamanho máximo de 512 bytes. |
| `data.payment.details.proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data.payment.details.creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data.payment.details.creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.payment.details.creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.payment.details.creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.payment.details.creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.debtorAccount` | object | não |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do pagamento. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |

### Resposta 201

Consentimento de pagamento criado com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo as informações de consentimento para a iniciação de pagamento. |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o consentimento foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.expirationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o consentimento da iniciação de pagamento expira.<br>Para consentimentos em status AWAITING_AUTHORISATION, deve ser sempre “creationDateTime + 5 minutos”.<br>Após esse tempo, não sendo aprovado (seja a aprovação única ou primeiro aprovador), o consentimento deve ir para REJECTED.<br>Para consentimentos em status PARTIALLY_ACCEPTED, deve assumir o valor da política de aprovação de cada instituição.<br>Para consentimentos em status AUTHORISED, devem assumir o valor de “statusUpdateDateTime + 60 minutos”, sendo esse o tempo máximo permitido para o consumo do consentimento.<br>Caso não seja consumido, deve ser movido para o status REJECTED. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi atualizado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.status` | string | sim |  | AWAITING_AUTHORISATION, AUTHORISED, REJECTED, CONSUMED, PARTIALLY_ACCEPTED | Retorna o estado do consentimento, o qual no momento de sua criação será AWAITING_AUTHORISATION. Na situação de múltiplas alçadas PARTIALLY_ACCEPTED, indica que consentimento precisa da confirmação de mais autorizadores. Este estado será alterado depois da(s) autorização(ões) do(s) consentimento(s) na detentora da conta do pagador (Debtor) para AUTHORISED ou REJECTED. O consentimento fica no estado CONSUMED após ocorrer a iniciação do pagamento referente ao consentimento.<br>Em caso de consentimento expirado a detentora deverá retornar o status REJECTED.<br>Estados possíveis:<br>AWAITING_AUTHORISATION - Aguardando autorização<br>PARTIALLY_ACCEPTED – Aguardando múltiplas alçadas<br>AUTHORISED - Autorizado<br>REJECTED - Rejeitado<br>CONSUMED - Consumido |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição Iniciadora de Pagamento. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na instituição Iniciadora de Pagamento. [Restrição] Preenchimento obrigatório se usuário logado na instituição Iniciadora de Pagamento for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.creditor` | object | sim |  |  | Objeto contendo os dados do recebedor (creditor). |
| `data.creditor.personType` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Titular, pessoa natural ou juridica a quem se referem os dados de recebedor (creditor). |
| `data.creditor.cpfCnpj` | string | sim | `minLength=11 maxLength=14 pattern=^([0-9]{11})$\|^([0-9A-Z]{12}[0-9]{2})$` |  | Identificação da pessoa envolvida na transação.<br>Preencher com o CPF ou CNPJ, de acordo com o valor escolhido no campo type.<br>O CPF será utilizado com 11 números e deverá ser informado sem pontos ou traços.<br>O CNPJ será utilizado com 14 números e deverá ser informado sem pontos ou traços. |
| `data.creditor.name` | string | sim | `maxLength=150 pattern=^[\u0020-\u007E\u00A1-\u00FF]+$` |  | Em caso de pessoa natural deve ser informado o nome completo do titular da conta do recebedor.<br>Em caso de pessoa jurídica deve ser informada a razão social ou o nome fantasia da conta do recebedor. |
| `data.payment` | object | sim |  |  | Objeto contendo dados de pagamento para consentimento. |
| `data.payment.type` | string | sim |  | PIX | Este campo define o tipo de pagamento que será iniciado após a autorização do consentimento. |
| `data.payment.purpose` | string | não |  | IMMEDIATE, SINGLE_SCHEDULED, RECURRENT_SCHEDULED, WITHDRAW, CHANGE | Representa qual a finalidade da transação recebida.<br>- IMMEDIATE: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e imediato e não for um Pix    Saque ou Pix Troco;<br>- SINGLE_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e agendado;<br>- RECURRENT_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento não é único e é agendado;<br>- WITHDRAW: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de saque;<br>- CHANGE: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de troco.<br>[Restrições]<br>- Campo de envio obrigatório quando o valor do campo /data/payment/type for igual a PIX, e;<br>- Se preenchido o objetivo /data/payment/scheduled/single, apenas o valor SINGLE_SCHEDULED é permitidos, ou;<br>- Se preenchido um dos objetos /data/payment/scheduled/daily, /data/payment/scheduled/weekly, /data/payment/scheduled/monthly ou /data/payment/scheduled/custom, apenas o valor RECURRENT_SCHEDULED é permitido. |
| `data.payment.schedule` | object | não |  |  | [Restrição] Mutuamente excludente com o campo date.<br>Este campo é obrigatório no caso de agendamento.<br>Neste caso, o campo date não deverá ser informado.<br>O prazo máximo para o consentimento deverá ser de dois anos, contando a partir da data de criação do consentimento retornada na criação do mesmo (campo /data/creationDateTime).<br>Agendamento de pagamento único deve utilizar exclusivamente o objeto "single". |
| `data.payment.schedule.additionalInformation` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Texto livre para o Iniciador descrever de forma compreensível pelo usuário aprovador/pagador as características do agendamento solicitado.<br>O texto pode ser utilizado pelo detentor para exibição do resumo da transação durante aprovação do usuário aprovador/pagador. |
| `data.payment.schedule «oneOf 1»` | ScheduleSingle |  |  |  |  |
| `data.payment.schedule.single` | object | sim |  |  | Define a política de agendamento único. |
| `data.payment.schedule.single.date` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define a data alvo da liquidação do pagamento. O fuso horário de Brasília deve ser utilizado para criação e racionalização sobre os dados deste campo.<br>[Restrição] Esse campo deverá sempre ser no mínimo D+1 corrido, ou seja, a data imediatamente posterior em relação à data de criação do consentimento. O prazo máximo admitido para agendamento é de dois anos, contados a partir da data de criação do consentimento, limitando-se ao dia e mês correspondentes no segundo ano subsequente (Ex.: consentimento criado em 10/07/2026 permite agendamento até 10/07/2028). |
| `data.payment.schedule «oneOf 2»` | ScheduleDaily |  |  |  |  |
| `data.payment.schedule.daily` | object | sim |  |  |  |
| `data.payment.schedule.daily.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.daily.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 3»` | ScheduleWeekly |  |  |  |  |
| `data.payment.schedule.weekly` | object | sim |  |  |  |
| `data.payment.schedule.weekly.dayOfWeek` | string | sim |  | SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO, DOMINGO | Define o dia da semana planejado para a ocorrência das liquidações. |
| `data.payment.schedule.weekly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.weekly.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 4»` | ScheduleMonthly |  |  |  |  |
| `data.payment.schedule.monthly` | object | sim |  |  |  |
| `data.payment.schedule.monthly.dayOfMonth` | integer | sim | `minimum=1 maximum=31` |  | Define o dia do mês planejado para a ocorrência das liquidações. |
| `data.payment.schedule.monthly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.monthly.quantity` | integer | sim | `format=int32 minimum=2 maximum=24` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 5»` | ScheduleCustom |  |  |  |  |
| `data.payment.schedule.custom` | object | sim |  |  | [Restrição] As datas enviadas na lista de datas (array “dates”) não podem ser repetidas.<br>Caso datas repetidas sejam enviadas, o detentor deve rejeitar a criação do consentimento, informando o erro PARAMETRO_INVALIDO. |
| `data.payment.schedule.custom.dates` | array<string> | sim | `minItems=2 maxItems=60 item.format=date item.maxLength=10 item.pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define os dias em que estão planejadas as ocorrências das liquidações. |
| `data.payment.date` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | [Restrição] Mutuamente excludente com o objeto schedule.<br>Este campo é obrigatório no caso de pagamento único.<br>Neste caso, o objeto schedule não deve ser informado. |
| `data.payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data.payment.ibgeTownCode` | string | não | `minLength=7 maxLength=7 pattern=^\d{7}$` |  | O campo ibgetowncode, no arranjo PIX, tem o mesmo comportamento que o campo codMun descrito no manual do PIX.<br>Caso a informação referente ao município não seja enviada; o PSP do recebedor assumirá que não existem feriados estaduais e municipais no período em questão;<br>No caso de QRCode Dinâmico com vencimento, deve prevalecer o código do município do usuário pagador informado pelo prestador do serviço de iniciação.<br>[Restrição] Para QRCode Dinâmico com vencimento é obrigatório o envio desse parâmetro pelo ITP para que o Detentor possa utiliza-lo em sua consulta. É obrigatório que o Detentor utilize o valor informado pelo ITP em sua consulta ao QRCode no PSP Recebedor |
| `data.payment.details` | object | sim |  |  | Objeto contendo os detalhes do pagamento. |
| `data.payment.details.payloadJWS` | string | não | `maxLength=16384 pattern=^[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+$` |  | Representa o payloadJWS obtido pela ITP na leitura do QR dinâmico. Devem ser enviados todos os fragmentos capturados do JWT que representa o QR gerado pelo PSP do Recebedor, permitindo ao detentor de contas validar os dados das cobranças repassadas pelo ITP.<br>[Restrição] Campo de envio obrigatório quando o valor presente em ```/data/payment/details/localInstrument``` for igual a APDN ou QRDN. |
| `data.payment.details.localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data.payment.details.qrCode` | string | não | `maxLength=512 pattern=[\w\W\s]*` |  | Representa a sequência de caracteres correspondente ao QRCode disponibilizado para o pagador, podendo ser obtido pelo leitor do dispositivo do pagador ou por copia e cola. Deve estar no formato UTF-8 e propiciar o retorno dos dados do pagador após a consulta no DICT. Para casos onde “/data/payment/details/localInstrument” for igual a QRDN ou APDN, os dados da cobrança serão repassados pelo ITP no campo “/data/payment/details/payloadJWS”, permitindo ao detentor validar os dados da cobrança sem a necessidade de consultar o payloadJWS do QRCode em questão através da URL. Não é vedada ao detentor realizar a consulta, porém, em casos de mudança do valor do campo "txId", a detentora deverá confiar no payloadJWS repassado pela ITP.<br>[Restrição] Campo de preenchimento obrigatório quando o valor de /data/payment/details/localInstrument for igual a QRDN, APDN, QRES ou APES, observado o tamanho máximo de 512 bytes. |
| `data.payment.details.proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data.payment.details.creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data.payment.details.creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.payment.details.creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.payment.details.creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.payment.details.creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.debtorAccount` | object | não |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente.<br>No caso em que o cliente não preenche os dados na iniciadora, a detentora deverá persistir as informações da conta selecionada seguindo as condições abaixo.<br>[Restrição]<br>- AUTHORISED e CONSUMED: Para esses dois status, o preenchimento do campo deverá ser obrigatório.<br>- REJECTED: Para este status o preenchimento é condicional, dado que há cenários em que a detentora também não terá conhecimento da conta origem, pois a mesma não foi selecionada pelo usuário. Nos casos em que houver seleção, a conta deve ser preenchida obrigatoriamente. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400

Seguir as orientações presentes na descrição da API, subitem 1.2.3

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
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 422

Seguir as orientações presentes na descrição da API, item 1.3 e seus subitens.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=3` |  |  |
| `errors[].code` | string | sim |  | FORMA_PAGAMENTO_INVALIDA, DATA_PAGAMENTO_INVALIDA, DETALHE_PAGAMENTO_INVALIDO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, ERRO_IDEMPOTENCIA, NAO_INFORMADO, PROPOSITO_INVALIDO | Códigos de erros previstos na criação de consentimento para a iniciação de pagamentos:<br>• FORMA_PAGAMENTO_INVALIDA: Forma de pagamento inválida.<br>• DATA_PAGAMENTO_INVALIDA: Data de pagamento inválida.<br>• DETALHE_PAGAMENTO_INVALIDO: Detalhe do pagamento inválido.<br>• PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>• PARAMETRO_INVALIDO: Parâmetro inválido.<br>• ERRO_IDEMPOTENCIA: Erro idempotência.<br>• NAO_INFORMADO: Não informado.<br>• PROPOSITO_INVALIDO: O propósito informado é incompatível com os dados presentes na transação. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>• FORMA_PAGAMENTO_INVALIDA: Forma de pagamento inválida.<br>• DATA_PAGAMENTO_INVALIDA: Data de pagamento inválida.<br>• DETALHE_PAGAMENTO_INVALIDO: Detalhe do pagamento inválido.<br>• PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>• PARAMETRO_INVALIDO: Parâmetro inválido.<br>• ERRO_IDEMPOTENCIA: Erro idempotência.<br>• NAO_INFORMADO: Não informado.<br>• PROPOSITO_INVALIDO: O propósito informado é incompatível com os dados presentes na transação. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>• FORMA_PAGAMENTO_INVALIDA: Forma de pagamento [Modalidade] não suportada.<br>• DATA_PAGAMENTO_INVALIDA: Data de pagamento inválida para a forma de pagamento selecionada.<br>• DETALHE_PAGAMENTO_INVALIDO: Parâmetro [nome_campo] não obedece às regras de negócio.<br>• PARAMETRO_NAO_INFORMADO: Parâmetro [nome_campo] obrigatório não informado.<br>• PARAMETRO_INVALIDO: Parâmetro [nome_campo] não obedece as regras de formatação esperadas.<br>• ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key).<br>• NAO_INFORMADO: Não reportado/identificado pela instituição detentora de conta.<br>• PROPOSITO_INVALIDO: O propósito informado é incompatível com os dados presentes na transação. |
| `meta` | object | não |  |  | Meta informação referente a API requisitada. |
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

A requisição não foi atendida dentro do tempo limite estabelecido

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

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |


## GET /consents/{consentId}

Método para consulta do consentimento para a iniciação de pagamento.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados do consentimento de pagamento obtidos com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo as informações de consentimento para a iniciação de pagamento. |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o consentimento foi criado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.expirationDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o consentimento da iniciação de pagamento expira.<br>Para consentimentos em status AWAITING_AUTHORISATION, deve ser sempre “creationDateTime + 5 minutos”.<br>Após esse tempo, não sendo aprovado (seja a aprovação única ou primeiro aprovador), o consentimento deve ir para REJECTED.<br>Para consentimentos em status PARTIALLY_ACCEPTED, deve assumir o valor da política de aprovação de cada instituição.<br>Para consentimentos em status AUTHORISED, devem assumir o valor de “statusUpdateDateTime + 60 minutos”, sendo esse o tempo máximo permitido para o consumo do consentimento.<br>Caso não seja consumido, deve ser movido para o status REJECTED. |
| `data.statusUpdateDateTime` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi atualizado. Uma string com data e hora conforme especificação RFC-3339, sempre com a utilização de timezone UTC(UTC time format). |
| `data.status` | string | sim |  | AWAITING_AUTHORISATION, AUTHORISED, REJECTED, CONSUMED, PARTIALLY_ACCEPTED | Retorna o estado do consentimento, o qual no momento de sua criação será AWAITING_AUTHORISATION. Na situação de múltiplas alçadas PARTIALLY_ACCEPTED, indica que consentimento precisa da confirmação de mais autorizadores. Este estado será alterado depois da(s) autorização(ões) do(s) consentimento(s) na detentora da conta do pagador (Debtor) para AUTHORISED ou REJECTED. O consentimento fica no estado CONSUMED após ocorrer a iniciação do pagamento referente ao consentimento.<br>Em caso de consentimento expirado a detentora deverá retornar o status REJECTED.<br>Estados possíveis:<br>AWAITING_AUTHORISATION - Aguardando autorização<br>PARTIALLY_ACCEPTED – Aguardando múltiplas alçadas<br>AUTHORISED - Autorizado<br>REJECTED - Rejeitado<br>CONSUMED - Consumido |
| `data.loggedUser` | object | sim |  |  | Usuário (pessoa natural) que encontra-se logado na instituição Iniciadora de Pagamento. |
| `data.loggedUser.document` | object | sim |  |  |  |
| `data.loggedUser.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento de identificação oficial do usuário. |
| `data.loggedUser.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento de identificação oficial do usuário. |
| `data.businessEntity` | object | não |  |  | Usuário (pessoa jurídica) que encontra-se logado na instituição Iniciadora de Pagamento. [Restrição] Preenchimento obrigatório se usuário logado na instituição Iniciadora de Pagamento for um CNPJ (pessoa jurídica). |
| `data.businessEntity.document` | object | sim |  |  |  |
| `data.businessEntity.document.identification` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | Número do documento de identificação oficial do titular pessoa jurídica. |
| `data.businessEntity.document.rel` | string | sim | `maxLength=4 pattern=^[A-Z]{4}$` |  | Tipo do documento de identificação oficial do titular pessoa jurídica. |
| `data.creditor` | object | sim |  |  | Objeto contendo os dados do recebedor (creditor). |
| `data.creditor.personType` | string | sim |  | PESSOA_NATURAL, PESSOA_JURIDICA | Titular, pessoa natural ou juridica a quem se referem os dados de recebedor (creditor). |
| `data.creditor.cpfCnpj` | string | sim | `minLength=11 maxLength=14 pattern=^([0-9]{11})$\|^([0-9A-Z]{12}[0-9]{2})$` |  | Identificação da pessoa envolvida na transação.<br>Preencher com o CPF ou CNPJ, de acordo com o valor escolhido no campo type.<br>O CPF será utilizado com 11 números e deverá ser informado sem pontos ou traços.<br>O CNPJ será utilizado com 14 números e deverá ser informado sem pontos ou traços. |
| `data.creditor.name` | string | sim | `maxLength=150 pattern=^[\u0020-\u007E\u00A1-\u00FF]+$` |  | Em caso de pessoa natural deve ser informado o nome completo do titular da conta do recebedor.<br>Em caso de pessoa jurídica deve ser informada a razão social ou o nome fantasia da conta do recebedor. |
| `data.payment` | object | sim |  |  | Objeto contendo dados de pagamento para consentimento. |
| `data.payment.type` | string | sim |  | PIX | Este campo define o tipo de pagamento que será iniciado após a autorização do consentimento. |
| `data.payment.purpose` | string | não |  | IMMEDIATE, SINGLE_SCHEDULED, RECURRENT_SCHEDULED, WITHDRAW, CHANGE | Representa qual a finalidade da transação recebida.<br>- IMMEDIATE: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e imediato e não for um Pix    Saque ou Pix Troco;<br>- SINGLE_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento for único e agendado;<br>- RECURRENT_SCHEDULED: Deve ser utilizado quando o pagamento gerado pelo consentimento não é único e é agendado;<br>- WITHDRAW: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de saque;<br>- CHANGE: Deve ser utilizado quando o pagamento for único, imediato e representar uma operação de troco.<br>[Restrições]<br>- Campo de envio obrigatório quando o valor do campo /data/payment/type for igual a PIX, e;<br>- Se preenchido o objetivo /data/payment/scheduled/single, apenas o valor SINGLE_SCHEDULED é permitidos, ou;<br>- Se preenchido um dos objetos /data/payment/scheduled/daily, /data/payment/scheduled/weekly, /data/payment/scheduled/monthly ou /data/payment/scheduled/custom, apenas o valor RECURRENT_SCHEDULED é permitido. |
| `data.payment.schedule` | object | não |  |  | [Restrição] Mutuamente excludente com o campo date.<br>Este campo é obrigatório no caso de agendamento.<br>Neste caso, o campo date não deverá ser informado.<br>O prazo máximo para o consentimento deverá ser de dois anos, contando a partir da data de criação do consentimento retornada na criação do mesmo (campo /data/creationDateTime).<br>Agendamento de pagamento único deve utilizar exclusivamente o objeto "single". |
| `data.payment.schedule.additionalInformation` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Texto livre para o Iniciador descrever de forma compreensível pelo usuário aprovador/pagador as características do agendamento solicitado.<br>O texto pode ser utilizado pelo detentor para exibição do resumo da transação durante aprovação do usuário aprovador/pagador. |
| `data.payment.schedule «oneOf 1»` | ScheduleSingle |  |  |  |  |
| `data.payment.schedule.single` | object | sim |  |  | Define a política de agendamento único. |
| `data.payment.schedule.single.date` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define a data alvo da liquidação do pagamento. O fuso horário de Brasília deve ser utilizado para criação e racionalização sobre os dados deste campo.<br>[Restrição] Esse campo deverá sempre ser no mínimo D+1 corrido, ou seja, a data imediatamente posterior em relação à data de criação do consentimento. O prazo máximo admitido para agendamento é de dois anos, contados a partir da data de criação do consentimento, limitando-se ao dia e mês correspondentes no segundo ano subsequente (Ex.: consentimento criado em 10/07/2026 permite agendamento até 10/07/2028). |
| `data.payment.schedule «oneOf 2»` | ScheduleDaily |  |  |  |  |
| `data.payment.schedule.daily` | object | sim |  |  |  |
| `data.payment.schedule.daily.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.daily.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 3»` | ScheduleWeekly |  |  |  |  |
| `data.payment.schedule.weekly` | object | sim |  |  |  |
| `data.payment.schedule.weekly.dayOfWeek` | string | sim |  | SEGUNDA_FEIRA, TERCA_FEIRA, QUARTA_FEIRA, QUINTA_FEIRA, SEXTA_FEIRA, SABADO, DOMINGO | Define o dia da semana planejado para a ocorrência das liquidações. |
| `data.payment.schedule.weekly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.weekly.quantity` | integer | sim | `format=int32 minimum=2 maximum=60` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 4»` | ScheduleMonthly |  |  |  |  |
| `data.payment.schedule.monthly` | object | sim |  |  |  |
| `data.payment.schedule.monthly.dayOfMonth` | integer | sim | `minimum=1 maximum=31` |  | Define o dia do mês planejado para a ocorrência das liquidações. |
| `data.payment.schedule.monthly.startDate` | string | sim | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define o início da vigência da recorrência. |
| `data.payment.schedule.monthly.quantity` | integer | sim | `format=int32 minimum=2 maximum=24` |  | Define a quantidade de pagamentos que serão enviados para liquidação. |
| `data.payment.schedule «oneOf 5»` | ScheduleCustom |  |  |  |  |
| `data.payment.schedule.custom` | object | sim |  |  | [Restrição] As datas enviadas na lista de datas (array “dates”) não podem ser repetidas.<br>Caso datas repetidas sejam enviadas, o detentor deve rejeitar a criação do consentimento, informando o erro PARAMETRO_INVALIDO. |
| `data.payment.schedule.custom.dates` | array<string> | sim | `minItems=2 maxItems=60 item.format=date item.maxLength=10 item.pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | Define os dias em que estão planejadas as ocorrências das liquidações. |
| `data.payment.date` | string | não | `format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` |  | [Restrição] Mutuamente excludente com o objeto schedule.<br>Este campo é obrigatório no caso de pagamento único.<br>Neste caso, o objeto schedule não deve ser informado. |
| `data.payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data.payment.ibgeTownCode` | string | não | `minLength=7 maxLength=7 pattern=^\d{7}$` |  | O campo ibgetowncode, no arranjo PIX, tem o mesmo comportamento que o campo codMun descrito no manual do PIX.<br>Caso a informação referente ao município não seja enviada; o PSP do recebedor assumirá que não existem feriados estaduais e municipais no período em questão;<br>No caso de QRCode Dinâmico com vencimento, deve prevalecer o código do município do usuário pagador informado pelo prestador do serviço de iniciação.<br>[Restrição] Para QRCode Dinâmico com vencimento é obrigatório o envio desse parâmetro pelo ITP para que o Detentor possa utiliza-lo em sua consulta. É obrigatório que o Detentor utilize o valor informado pelo ITP em sua consulta ao QRCode no PSP Recebedor |
| `data.payment.details` | object | sim |  |  | Objeto contendo os detalhes do pagamento. |
| `data.payment.details.payloadJWS` | string | não | `maxLength=16384 pattern=^[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+\.[A-Za-z0-9_-]+$` |  | Representa o payloadJWS obtido pela ITP na leitura do QR dinâmico. Devem ser enviados todos os fragmentos capturados do JWT que representa o QR gerado pelo PSP do Recebedor, permitindo ao detentor de contas validar os dados das cobranças repassadas pelo ITP.<br>[Restrição] Campo de envio obrigatório quando o valor presente em ```/data/payment/details/localInstrument``` for igual a APDN ou QRDN. |
| `data.payment.details.localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data.payment.details.qrCode` | string | não | `maxLength=512 pattern=[\w\W\s]*` |  | Representa a sequência de caracteres correspondente ao QRCode disponibilizado para o pagador, podendo ser obtido pelo leitor do dispositivo do pagador ou por copia e cola. Deve estar no formato UTF-8 e propiciar o retorno dos dados do pagador após a consulta no DICT. Para casos onde “/data/payment/details/localInstrument” for igual a QRDN ou APDN, os dados da cobrança serão repassados pelo ITP no campo “/data/payment/details/payloadJWS”, permitindo ao detentor validar os dados da cobrança sem a necessidade de consultar o payloadJWS do QRCode em questão através da URL. Não é vedada ao detentor realizar a consulta, porém, em casos de mudança do valor do campo "txId", a detentora deverá confiar no payloadJWS repassado pela ITP.<br>[Restrição] Campo de preenchimento obrigatório quando o valor de /data/payment/details/localInstrument for igual a QRDN, APDN, QRES ou APES, observado o tamanho máximo de 512 bytes. |
| `data.payment.details.proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data.payment.details.creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data.payment.details.creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.payment.details.creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.payment.details.creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.payment.details.creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.debtorAccount` | object | não |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente.<br>No caso em que o cliente não preenche os dados na iniciadora, a detentora deverá persistir as informações da conta selecionada seguindo as condições abaixo.<br>[Restrição]<br>- AUTHORISED e CONSUMED: Para esses dois status, o preenchimento do campo deverá ser obrigatório.<br>- REJECTED: Para este status o preenchimento é condicional, dado que há cenários em que a detentora também não terá conhecimento da conta origem, pois a mesma não foi selecionada pelo usuário. Nos casos em que houver seleção, a conta deve ser preenchida obrigatoriamente. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.rejectionReason` | object | não |  |  | Motivo da rejeição do consentimento. Informações complementares sobre o motivo do status.<br>[Restrição] Esse motivo deverá ser enviado quando o campo /data/status for igual a REJECTED. |
| `data.rejectionReason.code` | string | sim |  | AUTENTICACAO_DIVERGENTE, VALOR_INVALIDO, NAO_INFORMADO, FALHA_INFRAESTRUTURA, TEMPO_EXPIRADO_AUTORIZACAO, TEMPO_EXPIRADO_CONSUMO, REJEITADO_USUARIO, CONTAS_ORIGEM_DESTINO_IGUAIS, CONTA_NAO_PERMITE_PAGAMENTO, SALDO_INSUFICIENTE, VALOR_ACIMA_LIMITE, QRCODE_INVALIDO, PERMISSAO_INSUFICIENTE | Define o código da razão pela qual o consentimento foi rejeitado<br>- AUTENTICACAO_DIVERGENTE<br>- VALOR_INVALIDO<br>- NAO_INFORMADO<br>- FALHA_INFRAESTRUTURA<br>- TEMPO_EXPIRADO_AUTORIZACAO<br>- TEMPO_EXPIRADO_CONSUMO<br>- REJEITADO_USUARIO<br>- CONTAS_ORIGEM_DESTINO_IGUAIS<br>- CONTA_NAO_PERMITE_PAGAMENTO<br>- SALDO_INSUFICIENTE<br>- VALOR_ACIMA_LIMITE<br>- QRCODE_INVALIDO<br>- PERMISSAO_INSUFICIENTE |
| `data.rejectionReason.detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Contém informações adicionais ao consentimento rejeitado.<br>- AUTENTICACAO_DIVERGENTE : Usuário autenticado no detentor diverge do usuário autenticado no iniciador​<br>- VALOR_INVALIDO: O valor enviado não é válido para o QR Code informado;<br>- NAO_INFORMADO: Não informada pela detentora de conta;<br>- FALHA_INFRAESTRUTURA: [Descrição de qual falha na infraestrutura inviabilizou o processamento].<br>- TEMPO_EXPIRADO_AUTORIZACAO: Consentimento expirou antes que o usuário pudesse confirmá-lo.<br>- TEMPO_EXPIRADO_CONSUMO: O usuário não finalizou o fluxo de pagamento e o consentimento expirou;<br>- REJEITADO_USUARIO: O usuário rejeitou a autorização do consentimento<br>- CONTAS_ORIGEM_DESTINO_IGUAIS: A conta selecionada é igual à conta destino e não permite realizar esse pagamento.<br>- CONTA_NAO_PERMITE_PAGAMENTO: A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- SALDO_INSUFICIENTE: A conta selecionada não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE: O valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente.<br>- QRCODE_INVALIDO: O QRCode utilizado para a iniciação de pagamento não é válido.<br>- PERMISSAO_INSUFICIENTE: A solicitação de Saque ou Troco foi realizada por um usuário sem plenos poderes de aprovação.<br>[Restrição] Caso consentimento rejeitado de versões nas quais não havia o campo rejectionReason retornar o seguinte detail: Motivo de rejeição inexistente em versões anteriores. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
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

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## GET /consents/{consentId}/pix/payments

Método para consulta de pagamentos gerados a partir do consentimento indicado.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `startDate` | query | não | `type=string format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` | Data inicial de corte, incluindo o dia informado, para recuperação do pagamento ligado ao consentimento. |
| `endDate` | query | não | `type=string format=date maxLength=10 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])$` | Data final de corte, incluindo o dia informado, da ocorrência do pagamento ligada ao consentimento. |
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados do consentimento de pagamento obtidos com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  | Objeto contendo dados do pagamento |
| `data[].paymentId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` |  | Código ou identificador único informado pela instituição detentora da conta para representar<br>a iniciação de pagamento individual. O `paymentId` deve ser diferente do `endToEndId`.<br>Este é o identificador que deverá ser utilizado na consulta ao status da iniciação de pagamento efetuada. |
| `data[].endToEndId` | string | sim | `minLength=32 maxLength=32 pattern=^([E])([0-9A-Z]{8})([0-9]{4})(0[1-9]\|1[0-2])(0[1-9]\|[1-2][0-9]\|3[0-1])(2[0-3]\|[01][0-9])([0-5][0-9])([a-zA-Z0-9]{11})$` |  | Trata-se de um identificador único, gerado na instituição iniciadora de pagamento e recebido na instituição detentora de conta, permeando toda a jornada do pagamento Pix.<br>[Restrição] A detentora deve obrigatoriamente retornar o campo Com o mesmo valor recebido da iniciadora. |
| `data[].statusUpdateDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da última atualização da iniciação de pagamento.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data[].status` | string | sim |  | RCVD, CANC, ACCP, ACPD, RJCT, ACSC, PDNG, SCHD | Estado atual da iniciação de pagamento. O estado evolui na seguinte ordem:<br>1.  RCVD (Received) - Indica que a requisição de pagamento foi recebida com sucesso pela detentora, mas ainda há validações a serem feitas antes de ser submetida para liquidação.<br>2.  CANC (Cancelled) - Indica que a transação Pix pendente foi cancelada com sucesso pelo usuário antes que fosse confirmada (ACCP) ou rejeitada (RJCT) pela detentora.<br>3.  ACCP( Accepted Customer Profile) - Indica que todas as verificações necessárias já foram realizadas pela detentora e que a transação está pronta para ser enviada para liquidação (no SPI se for Pix para outra instituição ou internamente se for para outra conta na mesma instituição).<br>4.  ACPD (Accepted Clearing Processed) - Indica que a detentora já submeteu a transação para liquidação, mas ainda não tem a confirmação se foi liquidada ou rejeitada.<br>5.  RJCT (Rejected) Indica que a transação foi rejeitada pela detentora ou pelo SPI.<br>6.  ACSC (Accepted Settlement Completed Debitor Account) - Indica que a transação foi efetivada pela detentora ou pelo SPI.<br>7.  PDNG (Pending) - Indica que a detentora reteve temporariamente a transação Pix para análise. Não se aplica quando a conta recebedora e a pagadora possuem a mesma titularidade.<br>8.  SCHD (Scheduled) - Indica que a transação Pix foi agendada com sucesso na detentora.<br>Em caso insucesso:<br>RJCT (REJECTED) - Instrução de pagamento rejeitada. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /consents/{consentId} 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## PATCH /consents/{consentId}/pix/payments

Esse endpoint deve ser usado apenas para cancelar, a pedido do cliente pagador, as transações que estejam em Agendada com sucesso (SCHD). Pagamentos que estejam Pendentes (PDNG) ou em outro estado diferente de 
SCHD não são passíveis de cancelamento neste endpoint. O cancelamento de pagamentos agendados (SCHD) pode ser enviado até 22:00 (Horário de Brasília) do dia anterior à data de efetivação do pagamento.
Todos os pagamentos vinculados a esse consentimento e previstos para ocorrer a partir do dia seguinte serão cancelados, em até 60 minutos.  
A ITP deverá, posterior ao pedido de cancelamento, consultar os pagamentos e verificar seu estado.
- Se não restar nenhum pagamento (ocorrência) que poderá ser cancelado, a requisição PATCH retorna HTTP Status 422 com o code PAGAMENTO_NAO_PERMITE_CANCELAMENTO.
- Caso receba um 422, a iniciadora deve fazer uma requisição GET no pagamento para verificar a situação atual dele, bem como detalhes associados.
- Caso o consentimento enviado pelo iniciador no path de requisição não exista na detentora de conta, a detentora deverá retornar código 404.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `consentId` | path | sim | `type=string maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` | O consentId é o identificador único do consentimento e deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.status` | string | sim |  | CANC | Utilizado para informar para qual estado deve ir o pagamento.<br>Atualmente o único valor possível é CANC. |
| `data.cancellation` | object | sim |  |  | Objeto que agrupa as informações de qual foi o usuário pagador que solicitou o cancelamento da transação.<br>Observação: este campo é necessário porque, em casos de múltiplas alçadas de autorização, é possível que o pagamento seja solicitado por um usuário pagador e cancelado por outro. |
| `data.cancellation.cancelledBy` | object | sim |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário pagador responsável pelo cancelamento do pagamento. |

### Resposta 202

Solicitação de cancelamento dos pagamentos realizada.

### Resposta 400: igual à de `GET /consents/{consentId} 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 422

Seguir as orientações presentes na descrição deste endpoint.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=9` |  |  |
| `errors[].code` | string | sim |  | PAGAMENTO_NAO_PERMITE_CANCELAMENTO, ERRO_IDEMPOTENCIA | Códigos de erros previstos na criação da iniciação de pagamento:<br>• PAGAMENTO_NAO_PERMITE_CANCELAMENTO: Pagamento não permite cancelamento<br>• ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>• PAGAMENTO_NAO_PERMITE_CANCELAMENTO: Pagamento não permite cancelamento<br>• ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>• PAGAMENTO_NAO_PERMITE_CANCELAMENTO: Pagamento não permite cancelamento<br>• ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key). |
| `meta` | object | não |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## POST /pix/payments

Método para criar uma iniciação de pagamento.

Segurança: OAuth2AuthorizationCode [openid, consent:consentId, payments]; NonRedirectAuthorizationCode [openid, enrollment:enrollmentId, payments, nrp-consents]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim | `minItems=1` |  | Objeto contendo dados do pagamento e do recebedor (creditor). |
| `data[].endToEndId` | string | sim | `minLength=32 maxLength=32 pattern=^([E])([0-9A-Z]{8})([0-9]{4})(0[1-9]\|1[0-2])(0[1-9]\|[1-2][0-9]\|3[0-1])(2[0-3]\|[01][0-9])([0-5][0-9])([a-zA-Z0-9]{11})$` |  | Deve ser preenchido no formato padrão ExxxxxxxxyyyyMMddHHmmkkkkkkkkkkk (32 caracteres; “case sensitive”, isso é, diferencia letras maiúsculas e minúsculas), sendo:<br>• “E” – fixo (1 caractere);<br>• xxxxxxxx – identificação do agente que gerou o ´EndToEndId´, podendo ser: o ISPB do participante direto ou o ISPB do participante indireto (8 caracteres numéricos [0-9]);<br>• yyyyMMddHHmm – data, hora e minuto (12 caracteres), seguindo o horário UTC, da submissão da ordem de pagamento, caso a liquidação seja prioritária, ou prevista para o envio da ordem ao sistema de liquidação, caso seja realizado um agendamento. Para ordens prioritárias e não prioritárias, aceita-se o preenchimento, pelo agente que gerou o ´EndToEndId´, com uma tolerância máxima de 12 horas, para o futuro e para o passado, em relação ao horário efetivo de processamento da ordem pelo SPI;<br>• kkkkkkkkkkk – sequencial criado pelo agente que gerou o ´EndToEndId´ (11 caracteres alfanuméricos [a-z/A-Z/0-9]). Deve ser único dentro de cada “yyyyMMddHHmm”.<br>Admite-se que o ´EndToEndId´ seja gerado pelo participante direto, pelo participante indireto ou pelo iniciador de pagamento.<br>Ele deve ser único, não podendo ser repetido em qualquer outra operação enviada ao SPI.<br>No caso de Pix agendamento, a iniciadora deverá, no que tange a composição do endToEndId, utilizar a data para a qual o Pix está sendo agendado e horário fixo 15:00 UTC, que dará para a detentora a janela de efetivação de 00:00 e 23:59 do horário de Brasília. |
| `data[].localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data[].payment` | object | sim |  |  | Objeto contendo dados do pagameto como moeda e valor. |
| `data[].payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data[].payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data[].creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data[].creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data[].creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data[].creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data[].creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data[].remittanceInformation` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Deve ser preenchido sempre que o usuário pagador inserir alguma informação adicional em um pagamento, a ser enviada ao recebedor. |
| `data[].qrCode` | string | não | `maxLength=512 pattern=[\w\W\s]*` |  | Representa a sequência de caracteres correspondente ao QRCode disponibilizado para o pagador, podendo ser obtido pelo leitor do dispositivo do pagador ou por copia e cola. Deve estar no formato UTF-8 e propiciar o retorno dos dados do pagador após a consulta no DICT. Para casos onde “/data/payment/details/localInstrument” for igual a QRDN ou APDN, os dados da cobrança serão repassados pelo ITP no campo “/data/payment/details/payloadJWS”, permitindo ao detentor validar os dados da cobrança sem a necessidade de consultar o payloadJWS do QRCode em questão através da URL. Não é vedada ao detentor realizar a consulta, porém, em casos de mudança do valor do campo "txId", a detentora deverá confiar no payloadJWS repassado pela ITP.<br>[Restrição] Campo de preenchimento obrigatório quando o valor de /data/payment/details/localInstrument for igual a QRDN, APDN, QRES ou APES, observado o tamanho máximo de 512 bytes. |
| `data[].proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data[].cnpjInitiator` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do Iniciador de Pagamento devidamente habilitado para a prestação de Serviço de Iniciação no Pix. |
| `data[].transactionIdentification` | string | não | `maxLength=35 pattern=^[a-zA-Z0-9]{1,35}$` |  | Trata-se de um identificador de transação que deve ser retransmitido intacto pelo PSP do pagador ao gerar a ordem de pagamento. Essa informação permitirá ao recebedor identificar e correlacionar a transferência, quando recebida, com a apresentação das instruções ao pagador.<br>Os caracteres permitidos no contexto do Pix para o campo txid (EMV 62-05) são:<br>- Letras minúsculas, de ‘a’ a ‘z’<br>- Letras maiúsculas, de ‘A’ a ‘z’<br>- Dígitos decimais, de ‘0’ a ‘9’<br>[Restrição] Preenchimento condicional de acordo com o conteúdo do campo localInstument:<br>– MANU - O campo transactionIdentification não deve ser preenchido.<br>– DICT - O campo transactionIdentification não deve ser preenchido.<br>– INIC - O campo transactionIdentification deve ser preenchido obrigatoriamente e deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>A detentora de conta deve validar se a condicionalidade e o formato do campo foram atendidas pela iniciadora de pagamento. |
| `data[].authorisationFlow` | string | não |  | HYBRID_FLOW, CIBA_FLOW, FIDO_FLOW | Campo condicional utilizado para identificar o fluxo de autorização em que o pagamento foi solicitado.<br>[Restrição] Se CIBA ou FIDO, preenchimento obrigatório. Caso o campo não esteja presente no payload, subentende-se que o fluxo de autorização utilizado é o HYBRID_FLOW. |
| `data[].consentId` | string | não | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141).<br>[Restrição] Este campo é de preenchimento obrigatório quando o valor do campo authorisationFlow for igual a FIDO_FLOW. |

### Resposta 201

Iniciação de pagamento Pix criada com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | array<object> | sim |  |  | Objeto contendo dados do pagamento e da conta do recebedor (creditor). |
| `data[].paymentId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` |  | Código ou identificador único informado pela instituição detentora da conta para representar<br>a iniciação de pagamento individual. O `paymentId` deve ser diferente do `endToEndId`.<br>Este é o identificador que deverá ser utilizado na consulta ao status da iniciação de pagamento efetuada. |
| `data[].endToEndId` | string | sim | `minLength=32 maxLength=32 pattern=^([E])([0-9A-Z]{8})([0-9]{4})(0[1-9]\|1[0-2])(0[1-9]\|[1-2][0-9]\|3[0-1])(2[0-3]\|[01][0-9])([0-5][0-9])([a-zA-Z0-9]{11})$` |  | Trata-se de um identificador único, gerado na instituição iniciadora de pagamento e recebido na instituição detentora de conta, permeando toda a jornada do pagamento Pix.<br>[Restrição] A detentora deve obrigatoriamente retornar o campo Com o mesmo valor recebido da iniciadora. |
| `data[].consentId` | string | não | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141).<br>[Restrição] Este campo é de preenchimento obrigatório quando o valor do campo authorisationFlow for igual a FIDO_FLOW. |
| `data[].creationDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi criado.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data[].statusUpdateDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da última atualização da iniciação de pagamento.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data[].proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data[].status` | string | sim |  | RCVD, CANC, ACCP, ACPD, RJCT, ACSC, PDNG, SCHD | Estado atual da iniciação de pagamento. O estado evolui na seguinte ordem:<br>1.  RCVD (Received) - Indica que a requisição de pagamento foi recebida com sucesso pela detentora, mas ainda há validações a serem feitas antes de ser submetida para liquidação.<br>2.  CANC (Cancelled) - Indica que a transação Pix pendente foi cancelada com sucesso pelo usuário antes que fosse confirmada (ACCP) ou rejeitada (RJCT) pela detentora.<br>3.  ACCP( Accepted Customer Profile) - Indica que todas as verificações necessárias já foram realizadas pela detentora e que a transação está pronta para ser enviada para liquidação (no SPI se for Pix para outra instituição ou internamente se for para outra conta na mesma instituição).<br>4.  ACPD (Accepted Clearing Processed) - Indica que a detentora já submeteu a transação para liquidação, mas ainda não tem a confirmação se foi liquidada ou rejeitada.<br>5.  RJCT (Rejected) Indica que a transação foi rejeitada pela detentora ou pelo SPI.<br>6.  ACSC (Accepted Settlement Completed Debitor Account) - Indica que a transação foi efetivada pela detentora ou pelo SPI.<br>7.  PDNG (Pending) - Indica que a detentora reteve temporariamente a transação Pix para análise. Não se aplica quando a conta recebedora e a pagadora possuem a mesma titularidade.<br>8.  SCHD (Scheduled) - Indica que a transação Pix foi agendada com sucesso na detentora.<br>Em caso insucesso:<br>RJCT (REJECTED) - Instrução de pagamento rejeitada. |
| `data[].rejectionReason` | object | não |  |  | Motivo da rejeição do pagamento. Informações complementares sobre o motivo do status<br>[Restrição] Esse motivo deverá ser enviado quando o campo /data/status for igual a RJCT (REJECTED). |
| `data[].rejectionReason.code` | string | sim |  | SALDO_INSUFICIENTE, VALOR_ACIMA_LIMITE, VALOR_INVALIDO, COBRANCA_INVALIDA, NAO_INFORMADO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO, DETALHE_PAGAMENTO_INVALIDO, PAGAMENTO_RECUSADO_DETENTORA, PAGAMENTO_RECUSADO_SPI, FALHA_INFRAESTRUTURA, FALHA_INFRAESTRUTURA_SPI, FALHA_INFRAESTRUTURA_DICT, FALHA_INFRAESTRUTURA_ICP, FALHA_INFRAESTRUTURA_PSP_RECEBEDOR, FALHA_INFRAESTRUTURA_DETENTORA, CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO, CONTAS_ORIGEM_DESTINO_IGUAIS, CONTA_NAO_PERMITE_PAGAMENTO, QRCODE_INVALIDO | Define o código da razão pela qual o pagamento foi rejeitado<br>- SALDO_INSUFICIENTE - A conta selecionada não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE - O valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente.<br>- VALOR_INVALIDO - O valor enviado não é válido para o QR Code informado.<br>- COBRANCA_INVALIDA - Validação de expiração, validação de vencimento ou Status Válido.<br>- NAO_INFORMADO - Não reportado/identificado pela instituição detentora de conta.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO - Dados do pagamento divergentes dos dados do consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO - Parâmetro [nome_campo] não obedecer às regras de negócio.<br>- PAGAMENTO_RECUSADO_DETENTORA - [Descrição do motivo de recusa].<br>- PAGAMENTO_RECUSADO_SPI - [Código de erro conforme tabela de domínios reason PACS.002].<br>- FALHA_INFRAESTRUTURA - [Descrição de qual falha na infraestrutura inviabilizou o processamento].<br>- FALHA_INFRAESTRUTURA_SPI - Indica uma falha no Sistema de Pagamentos Instantâneos (SPI).<br>- FALHA_INFRAESTRUTURA_DICT - Indica uma falha no Diretório de Identificadores de Contas Transacionais (DICT).<br>- FALHA_INFRAESTRUTURA_ICP - Indica uma falha na Infraestrutura de Chaves Públicas (ICP).<br>- FALHA_INFRAESTRUTURA_PSP_RECEBEDOR - Indica uma falha na infraestrutura do Prestador de Serviço de Pagamento (PSP) que recebe o pagamento.<br>- FALHA_INFRAESTRUTURA_DETENTORA - indica uma falha na infraestrutura da instituição detentora das informações ou recursos.<br>- CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO: Divergências entre dados das chaves Pix no agendamento e na liquidação<br>- CONTAS_ORIGEM_DESTINO_IGUAIS - Indica uma tentativa de pagamento onde a conta origem e a conta de destino são iguais.<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido.<br>Os rejectionReasons FALHA_INFRAESTRUTURA e CONTAS_ORIGEM_DESTINO_IGUAIS não serão excluídos, apenas deixaram de ser utilizados, permitindo assim, retrocompatibilidade e integridade com as versões anteriores da API. |
| `data[].rejectionReason.detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Contém informações adicionais ao pagamento rejeitado |
| `data[].localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data[].cnpjInitiator` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do Iniciador de Pagamento devidamente habilitado para a prestação de Serviço de Iniciação no Pix. |
| `data[].payment` | object | sim |  |  | Objeto contendo dados do pagameto como moeda e valor. |
| `data[].payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data[].payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data[].transactionIdentification` | string | não | `maxLength=35 pattern=^[a-zA-Z0-9]{1,35}$` |  | Trata-se de um identificador de transação que deve ser retransmitido intacto pelo PSP do pagador ao gerar a ordem de pagamento. Essa informação permitirá ao recebedor identificar e correlacionar a transferência, quando recebida, com a apresentação das instruções ao pagador.<br>Os caracteres permitidos no contexto do Pix para o campo txid (EMV 62-05) são:<br>- Letras minúsculas, de ‘a’ a ‘z’<br>- Letras maiúsculas, de ‘A’ a ‘z’<br>- Dígitos decimais, de ‘0’ a ‘9’<br>[Restrição] Preenchimento condicional de acordo com o conteúdo do campo localInstument:<br>– MANU - O campo transactionIdentification não deve ser preenchido.<br>– DICT - O campo transactionIdentification não deve ser preenchido.<br>– INIC - O campo transactionIdentification deve ser preenchido obrigatoriamente e deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>A detentora de conta deve validar se a condicionalidade e o formato do campo foram atendidas pela iniciadora de pagamento. |
| `data[].qrCode` | string | não | `maxLength=512 pattern=[\w\W\s]*` |  | Representa a sequência de caracteres correspondente ao QRCode disponibilizado para o pagador, podendo ser obtido pelo leitor do dispositivo do pagador ou por copia e cola. Deve estar no formato UTF-8 e propiciar o retorno dos dados do pagador após a consulta no DICT. Para casos onde “/data/payment/details/localInstrument” for igual a QRDN ou APDN, os dados da cobrança serão repassados pelo ITP no campo “/data/payment/details/payloadJWS”, permitindo ao detentor validar os dados da cobrança sem a necessidade de consultar o payloadJWS do QRCode em questão através da URL. Não é vedada ao detentor realizar a consulta, porém, em casos de mudança do valor do campo "txId", a detentora deverá confiar no payloadJWS repassado pela ITP.<br>[Restrição] Campo de preenchimento obrigatório quando o valor de /data/payment/details/localInstrument for igual a QRDN, APDN, QRES ou APES, observado o tamanho máximo de 512 bytes. |
| `data[].remittanceInformation` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Deve ser preenchido sempre que o usuário pagador inserir alguma informação adicional em um pagamento, a ser enviada ao recebedor. |
| `data[].creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data[].creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data[].creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data[].creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data[].creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data[].debtorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do pagamento. |
| `data[].debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data[].debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data[].debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data[].debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data[].authorisationFlow` | string | não |  | HYBRID_FLOW, CIBA_FLOW, FIDO_FLOW | Campo condicional utilizado para identificar o fluxo de autorização em que o pagamento foi solicitado.<br>[Restrição] Se CIBA ou FIDO, preenchimento obrigatório. Caso o campo não esteja presente no payload, subentende-se que o fluxo de autorização utilizado é o HYBRID_FLOW. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo para o primeiro item presente na resposta. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400

Seguir as orientações presentes na descrição da API, subitem 2.1.3.

_application/json; charset=utf-8_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=13` |  |  |
| `errors[].code` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Código de erro específico do endpoint |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título legível por humanos deste erro específico |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição legível por humanos deste erro específico |
| `meta` | object | não |  |  | Meta informações referente à API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 415: igual à de `POST /consents 415`

### Resposta 422

Seguir as orientações presentes na descrição da API, itens 2.2 e 2.3 e seus subitens.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `errors` | array<object> | sim | `minItems=1 maxItems=9` |  |  |
| `errors[].code` | string | sim |  | SALDO_INSUFICIENTE, VALOR_ACIMA_LIMITE, VALOR_INVALIDO, COBRANCA_INVALIDA, CONSENTIMENTO_INVALIDO, PARAMETRO_NAO_INFORMADO, PARAMETRO_INVALIDO, NAO_INFORMADO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO, DETALHE_PAGAMENTO_INVALIDO, PAGAMENTO_RECUSADO_DETENTORA, PAGAMENTO_RECUSADO_SPI, ERRO_IDEMPOTENCIA, CONSENTIMENTO_PENDENTE_AUTORIZACAO, CONTA_NAO_PERMITE_PAGAMENTO, QRCODE_INVALIDO | Códigos de erros previstos na criação da iniciação de pagamento:<br>- SALDO_INSUFICIENTE: Esta conta não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE: O valor (ou quantidade de transações) ultrapassa a faixa de limite parametrizada na detentora para permitir a realização de transações pelo cliente.<br>- VALOR_INVALIDO: O valor enviado não é válido para o QR Code informado.<br>- COBRANCA_INVALIDA: Validação de expiração, validação de vencimento, Status Válido.<br>- CONSENTIMENTO_INVALIDO – Consentimento inválido (em status final).<br>- PARAMETRO_NAO_INFORMADO: Parâmetro não informado.<br>- PARAMETRO_INVALIDO: Parâmetro inválido.<br>- NAO_INFORMADO: Não informada pela detentora de conta.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO: Dados do pagamento divergentes dos dados do consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO: Detalhe do pagamento inválido.<br>- PAGAMENTO_RECUSADO_DETENTORA: Pagamento recusado pela detentora de conta.<br>- PAGAMENTO_RECUSADO_SPI: Pagamento recusado no Sistema de Pagamentos Instantâneos (SPI).<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- CONSENTIMENTO_PENDENTE_AUTORIZACAO: Consentimento pendente autorização de múltiplas alçadas (status “PARTIALLY_ACCEPTED”)<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido. |
| `errors[].title` | string | sim | `maxLength=255 pattern=[\w\W\s]*` |  | Título específico do erro reportado, de acordo com o código enviado:<br>- SALDO_INSUFICIENTE: Saldo insuficiente.<br>- VALOR_ACIMA_LIMITE: Acima do limite estabelecido.<br>- VALOR_INVALIDO: Valor inválido.<br>- COBRANCA_INVALIDA: Cobrança inválida.<br>- CONSENTIMENTO_INVALIDO – Consentimento inválido (em status final).<br>- PARAMETRO_NAO_INFORMADO: Parâmetro obrigatório não informado.<br>- PARAMETRO_INVALIDO: Parâmetro com valor inválido.<br>- NAO_INFORMADO: Não informado.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO: Divergência entre pagamento e consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO: Detalhe do pagamento inválido.<br>- PAGAMENTO_RECUSADO_DETENTORA: Pagamento recusado pela detentora de conta.<br>- PAGAMENTO_RECUSADO_SPI: Pagamento recusado no Sistema de Pagamentos Instantâneos (SPI).<br>- ERRO_IDEMPOTENCIA: Erro idempotência.<br>- CONSENTIMENTO_PENDENTE_AUTORIZACAO: Consentimento pendente autorização de múltiplas alçadas (status “PARTIALLY_ACCEPTED”).<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido. |
| `errors[].detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Descrição específica do erro de acordo com o código reportado:<br>- SALDO_INSUFICIENTE: A conta selecionada não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE: O valor (ou quantidade de transações) ultrapassa a faixa de limite parametrizada na detentora para permitir a realização de transações pelo cliente.<br>- VALOR_INVALIDO: O valor enviado não é válido para o QR Code informado.<br>- COBRANCA_INVALIDA: Validação de expiração, validação de vencimento ou Status Válido.<br>- CONSENTIMENTO_INVALIDO – Consentimento inválido (em status final).<br>- PARAMETRO_NAO_INFORMADO: endToEndId<br>- PARAMETRO_INVALIDO: endToEndId<br>- NAO_INFORMADO: Não reportado/identificado pela instituição detentora de conta.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO: Dados do pagamento divergentes dos dados do consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO: Parâmetro [nome_campo] não obedece às regras de negócio.<br>- PAGAMENTO_RECUSADO_DETENTORA: [descrição do motivo de recusa].<br>- PAGAMENTO_RECUSADO_SPI: [código de erro conforme tabela de domínios reason PACS.002].<br>- ERRO_IDEMPOTENCIA: Conteúdo da mensagem (claim data) diverge do conteúdo associado a esta chave de idempotência (x-idempotency-key).<br>- CONSENTIMENTO_PENDENTE_AUTORIZACAO: Consentimento pendente autorização de múltiplas alçadas (status “PARTIALLY_ACCEPTED”).<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido. |
| `meta` | object | não |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## GET /pix/payments/{paymentId}

Método para consultar uma iniciação de pagamento.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `paymentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da operação de pagamento. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |

### Resposta 200

Dados de iniciação de pagamento Pix obtidos com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo dados do pagamento e da conta do recebedor (creditor). |
| `data.paymentId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` |  | Código ou identificador único informado pela instituição detentora da conta para representar<br>a iniciação de pagamento individual. O `paymentId` deve ser diferente do `endToEndId`.<br>Este é o identificador que deverá ser utilizado na consulta ao status da iniciação de pagamento efetuada. |
| `data.endToEndId` | string | sim | `minLength=32 maxLength=32 pattern=^([E])([0-9A-Z]{8})([0-9]{4})(0[1-9]\|1[0-2])(0[1-9]\|[1-2][0-9]\|3[0-1])(2[0-3]\|[01][0-9])([0-5][0-9])([a-zA-Z0-9]{11})$` |  | Trata-se de um identificador único, gerado na instituição iniciadora de pagamento e recebido na instituição detentora de conta, permeando toda a jornada do pagamento Pix.<br>[Restrição] A detentora deve obrigatoriamente retornar o campo Com o mesmo valor recebido da iniciadora. |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi criado.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data.statusUpdateDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da última atualização da iniciação de pagamento.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data.proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data.status` | string | sim |  | RCVD, CANC, ACCP, ACPD, RJCT, ACSC, PDNG, SCHD | Estado atual da iniciação de pagamento. O estado evolui na seguinte ordem:<br>1.  RCVD (Received) - Indica que a requisição de pagamento foi recebida com sucesso pela detentora, mas ainda há validações a serem feitas antes de ser submetida para liquidação.<br>2.  CANC (Cancelled) - Indica que a transação Pix pendente foi cancelada com sucesso pelo usuário antes que fosse confirmada (ACCP) ou rejeitada (RJCT) pela detentora.<br>3.  ACCP( Accepted Customer Profile) - Indica que todas as verificações necessárias já foram realizadas pela detentora e que a transação está pronta para ser enviada para liquidação (no SPI se for Pix para outra instituição ou internamente se for para outra conta na mesma instituição).<br>4.  ACPD (Accepted Clearing Processed) - Indica que a detentora já submeteu a transação para liquidação, mas ainda não tem a confirmação se foi liquidada ou rejeitada.<br>5.  RJCT (Rejected) Indica que a transação foi rejeitada pela detentora ou pelo SPI.<br>6.  ACSC (Accepted Settlement Completed Debitor Account) - Indica que a transação foi efetivada pela detentora ou pelo SPI.<br>7.  PDNG (Pending) - Indica que a detentora reteve temporariamente a transação Pix para análise. Não se aplica quando a conta recebedora e a pagadora possuem a mesma titularidade.<br>8.  SCHD (Scheduled) - Indica que a transação Pix foi agendada com sucesso na detentora.<br>Em caso insucesso:<br>RJCT (REJECTED) - Instrução de pagamento rejeitada. |
| `data.rejectionReason` | object | não |  |  | Motivo da rejeição do pagamento. Informações complementares sobre o motivo do status<br>[Restrição] Esse motivo deverá ser enviado quando o campo /data/status for igual a RJCT (REJECTED). |
| `data.rejectionReason.code` | string | sim |  | SALDO_INSUFICIENTE, VALOR_ACIMA_LIMITE, VALOR_INVALIDO, COBRANCA_INVALIDA, NAO_INFORMADO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO, DETALHE_PAGAMENTO_INVALIDO, PAGAMENTO_RECUSADO_DETENTORA, PAGAMENTO_RECUSADO_SPI, FALHA_INFRAESTRUTURA, FALHA_INFRAESTRUTURA_SPI, FALHA_INFRAESTRUTURA_DICT, FALHA_INFRAESTRUTURA_ICP, FALHA_INFRAESTRUTURA_PSP_RECEBEDOR, FALHA_INFRAESTRUTURA_DETENTORA, CONTAS_ORIGEM_DESTINO_IGUAIS, FALHA_AGENDAMENTO_PAGAMENTOS, CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO, CONTA_NAO_PERMITE_PAGAMENTO, QRCODE_INVALIDO | Define o código da razão pela qual o pagamento foi rejeitado<br>- SALDO_INSUFICIENTE - A conta selecionada não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE - O valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente.<br>- VALOR_INVALIDO - O valor enviado não é válido para o QR Code informado.<br>- COBRANCA_INVALIDA - Validação de expiração, validação de vencimento ou Status Válido.<br>- NAO_INFORMADO - Não reportado/identificado pela instituição detentora de conta.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO - Dados do pagamento divergentes dos dados do consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO - Parâmetro [nome_campo] não obedecer às regras de negócio.<br>- PAGAMENTO_RECUSADO_DETENTORA - [Descrição do motivo de recusa].<br>- PAGAMENTO_RECUSADO_SPI - [Código de erro conforme tabela de domínios reason PACS.002].<br>- FALHA_INFRAESTRUTURA - [Descrição de qual falha na infraestrutura inviabilizou o processamento].<br>- FALHA_INFRAESTRUTURA_SPI - Indica uma falha no Sistema de Pagamentos Instantâneos (SPI).<br>- FALHA_INFRAESTRUTURA_DICT - Indica uma falha no Diretório de Identificadores de Contas Transacionais (DICT).<br>- FALHA_INFRAESTRUTURA_ICP - Indica uma falha na Infraestrutura de Chaves Públicas (ICP).<br>- FALHA_INFRAESTRUTURA_PSP_RECEBEDOR - Indica uma falha na infraestrutura do Prestador de Serviço de Pagamento (PSP) que recebe o pagamento.<br>- FALHA_INFRAESTRUTURA_DETENTORA - indica uma falha na infraestrutura da instituição detentora das informações ou recursos.<br>- CONTAS_ORIGEM_DESTINO_IGUAIS - Indica uma tentativa de pagamento onde a conta origem e a conta de destino são iguais.<br>- CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO: Divergências entre dados das chaves Pix no agendamento e na liquidação<br>- FALHA_AGENDAMENTO_PAGAMENTOS - Falha ao agendar pagamentos.<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido.<br>Os rejectionReasons FALHA_INFRAESTRUTURA e CONTAS_ORIGEM_DESTINO_IGUAIS não serão excluídos, apenas deixaram de ser utilizados, permitindo assim, retrocompatibilidade e integridade com as versões anteriores da API. |
| `data.rejectionReason.detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Contém informações adicionais ao pagamento rejeitado |
| `data.localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data.cnpjInitiator` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do Iniciador de Pagamento devidamente habilitado para a prestação de Serviço de Iniciação no Pix. |
| `data.payment` | object | sim |  |  | Objeto contendo dados do pagameto como moeda e valor. |
| `data.payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data.payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.transactionIdentification` | string | não | `maxLength=35 pattern=^[a-zA-Z0-9]{1,35}$` |  | Trata-se de um identificador de transação que deve ser retransmitido intacto pelo PSP do pagador ao gerar a ordem de pagamento. Essa informação permitirá ao recebedor identificar e correlacionar a transferência, quando recebida, com a apresentação das instruções ao pagador.<br>Os caracteres permitidos no contexto do Pix para o campo txid (EMV 62-05) são:<br>- Letras minúsculas, de ‘a’ a ‘z’<br>- Letras maiúsculas, de ‘A’ a ‘z’<br>- Dígitos decimais, de ‘0’ a ‘9’<br>[Restrição] Preenchimento condicional de acordo com o conteúdo do campo localInstument:<br>– MANU - O campo transactionIdentification não deve ser preenchido.<br>– DICT - O campo transactionIdentification não deve ser preenchido.<br>– INIC - O campo transactionIdentification deve ser preenchido obrigatoriamente e deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>A detentora de conta deve validar se a condicionalidade e o formato do campo foram atendidas pela iniciadora de pagamento. |
| `data.remittanceInformation` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Deve ser preenchido sempre que o usuário pagador inserir alguma informação adicional em um pagamento, a ser enviada ao recebedor. |
| `data.creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data.creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.cancellation` | object | não |  |  | Objeto que contém os dados referentes ao usuário pagador que solicitou o cancelamento, o canal utilizado por ele e o motivo.<br>[Restrição] O objeto cancellation será obrigatório apenas quando o valor do campo status for igual a CANC. |
| `data.cancellation.reason` | string | sim |  | CANCELADO_PENDENCIA, CANCELADO_AGENDAMENTO, CANCELADO_MULTIPLAS_ALCADAS | O preenchimento desse campo para retorno, deve ocorrer pela detentora de contas a partir do status em que o pagamento estiver no momento da solicitação do cancelamento (ex. Status de pagamento = PDNG, campo deve ser preenchido com enum CANCELADO_PENDENCIA)<br>Valores possíveis:<br>CANCELADO_PENDENCIA - Pagamento cancelado enquanto estava na situação PDNG<br>CANCELADO_AGENDAMENTO - Pagamento cancelado enquanto estava na situação SCHD<br>CANCELADO_MULTIPLAS_ALCADAS - Pagamento cancelado enquanto estava na situação PATC |
| `data.cancellation.cancelledFrom` | string | sim |  | INICIADORA, DETENTORA | Campo utilizado para informar o meio pelo qual foi realizado o cancelamento.<br>Valores possíveis:<br>INICIADORA - Pagamento cancelado pelo usuário pagador nos canais da iniciadora<br>DETENTORA - Pagamento cancelado pelo usuário pagador nos canais da detentora |
| `data.cancellation.cancelledAt` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora que foi realizado o cancelamento, conforme especificação RFC-3339, formato UTC. |
| `data.cancellation.cancelledBy` | object | sim |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.debtorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do pagamento. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.authorisationFlow` | string | não |  | HYBRID_FLOW, CIBA_FLOW, FIDO_FLOW | Campo condicional utilizado para identificar o fluxo de autorização em que o pagamento foi solicitado.<br>[Restrição] Se CIBA ou FIDO, preenchimento obrigatório. Caso o campo não esteja presente no payload, subentende-se que o fluxo de autorização utilizado é o HYBRID_FLOW. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /consents/{consentId} 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`


## PATCH /pix/payments/{paymentId}

Esse endpoint deve ser usado para cancelar, a pedido do cliente pagador, as transações que estejam em uma das seguintes situações: Agendada com sucesso (SCHD) ou retida para análise (PDNG).

- Caso a requisição seja bem sucedida, a transação vai para a situação CANC.

- Caso o status do pagamento seja diferente de SCHD/PDNG ou alguma outra regra de negócio impeça o cancelamento, a requisição PATCH retorna HTTP Status 422 com o code PAGAMENTO_NAO_PERMITE_CANCELAMENTO.

- Caso receba um 422, a iniciadora deve fazer uma requisição GET no pagamento para verificar a situação atual dele, bem como detalhes associados.

O cancelamento de pagamento agendado (SCHD) pode ser enviado até 23:59 (Horário de Brasília) do dia anterior à data de efetivação do pagamento.

Segurança: OAuth2ClientCredentials [payments]

### Parâmetros

| Nome | Em | Obrig. | Restrições | Descrição |
|---|---|---|---|---|
| `paymentId` | path | sim | `type=string maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` | Identificador da operação de pagamento. |
| `Authorization` | header | sim | `type=string maxLength=2048 pattern=[\w\W\s]*` | Cabeçalho HTTP padrão. Permite que as credenciais sejam fornecidas dependendo do tipo de recurso solicitado |
| `x-fapi-auth-date` | header | não | `type=string maxLength=29 pattern=^(Mon\|Tue\|Wed\|Thu\|Fri\|Sat\|Sun), \d{2} (Jan\|Feb\|Mar\|Apr\|May\|Jun\|Jul\|Aug\|Sep\|Oct\|Nov\|Dec) \d{4} \d{2}:\d{2}:\d{2} (GMT\|UTC)$` | Data em que o usuário logou pela última vez com o receptor. Representada de acordo com a [RFC7231](https://tools.ietf.org/html/rfc7231).Exemplo: Sun, 10 Sep 2017 19:43:31 UTC |
| `x-fapi-customer-ip-address` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | O endereço IP do usuário se estiver atualmente logado com o receptor. |
| `x-fapi-interaction-id` | header | sim | `type=string format=uuid maxLength=36 pattern=^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$` | Um UUID [RFC4122](https://tools.ietf.org/html/rfc4122) usado como um ID de correlação entre request e response. Campo de geração e envio obrigatório pela iniciadora (client) e o seu valor deve ser “espelhado” pela detentora (server) no cabeçalho de resposta. Caso não seja enviado pela iniciadora, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400. Caso recebido um valor inválido, a detentora deve gerar um x-fapi-interaction-id e retorná-lo na resposta com o HTTP status code 400 ou 422 (com o código PARAMETRO_INVALIDO). A iniciadora deve acatar o valor gerado pelo detentor e recebido na resposta. |
| `x-customer-user-agent` | header | não | `type=string maxLength=100 pattern=[\w\W\s]*` | Indica o user-agent que o usuário utiliza. |
| `x-idempotency-key` | header | sim | `type=string maxLength=40 pattern=^(?!\s)(.*)(\S)$` | Cabeçalho HTTP personalizado. Identificador de solicitação exclusivo para suportar a idempotência. |

### Corpo da requisição (application/jwt)

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  |  |
| `data.status` | string | sim |  | CANC | Utilizado para informar para qual estado deve ir o pagamento.<br>Atualmente o único valor possível é CANC. |
| `data.cancellation` | object | sim |  |  | Objeto que agrupa as informações de qual foi o usuário pagador que solicitou o cancelamento da transação.<br>Observação: este campo é necessário porque, em casos de múltiplas alçadas de autorização, é possível que o pagamento seja solicitado por um usuário pagador e cancelado por outro. |
| `data.cancellation.cancelledBy` | object | sim |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário pagador responsável pelo cancelamento do pagamento. |

### Resposta 200

Iniciação de pagamento Pix cancelada com sucesso.

_application/jwt_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `data` | object | sim |  |  | Objeto contendo dados do pagamento e da conta do recebedor (creditor). |
| `data.paymentId` | string | sim | `minLength=1 maxLength=100 pattern=^[a-zA-Z0-9][a-zA-Z0-9\-]{0,99}$` |  | Código ou identificador único informado pela instituição detentora da conta para representar<br>a iniciação de pagamento individual. O `paymentId` deve ser diferente do `endToEndId`.<br>Este é o identificador que deverá ser utilizado na consulta ao status da iniciação de pagamento efetuada. |
| `data.endToEndId` | string | sim | `minLength=32 maxLength=32 pattern=^([E])([0-9A-Z]{8})([0-9]{4})(0[1-9]\|1[0-2])(0[1-9]\|[1-2][0-9]\|3[0-1])(2[0-3]\|[01][0-9])([0-5][0-9])([a-zA-Z0-9]{11})$` |  | Trata-se de um identificador único, gerado na instituição iniciadora de pagamento e recebido na instituição detentora de conta, permeando toda a jornada do pagamento Pix.<br>[Restrição] A detentora deve obrigatoriamente retornar o campo Com o mesmo valor recebido da iniciadora. |
| `data.consentId` | string | sim | `maxLength=256 pattern=^urn:[a-zA-Z0-9][a-zA-Z0-9\-]{0,31}:[a-zA-Z0-9()+,\-.:=@;$_!*'%\/?#]+$` |  | Identificador único do consentimento criado para a iniciação de pagamento solicitada. Deverá ser um URN - Uniform Resource Name.<br>Um URN, conforme definido na [RFC8141](https://tools.ietf.org/html/rfc8141) é um Uniform Resource<br>Identifier - URI - que é atribuído sob o URI scheme "urn" e um namespace URN específico, com a intenção de que o URN<br>seja um identificador de recurso persistente e independente da localização.<br>Considerando a string urn:bancoex:C1DD33123 como exemplo para consentId temos:<br>- o namespace(urn)<br>- o identificador associado ao namespace da instituição transnmissora (bancoex)<br>- o identificador específico dentro do namespace (C1DD33123).<br>Informações mais detalhadas sobre a construção de namespaces devem ser consultadas na [RFC8141](https://tools.ietf.org/html/rfc8141). |
| `data.creationDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora em que o recurso foi criado.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data.statusUpdateDateTime` | string | sim | `format=date-time pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora da última atualização da iniciação de pagamento.<br>Uma string com data e hora conforme especificação RFC-3339,<br>sempre com a utilização de timezone UTC(UTC time format). |
| `data.proxy` | string | não | `maxLength=77 pattern=[\w\W\s]*` |  | Chave cadastrada no DICT pertencente ao recebedor. Os tipos de chaves podem ser: telefone, e-mail, cpf/cnpj ou chave aleatória. No caso de telefone celular deve ser informado no padrão E.1641. Para e-mail deve ter o formato xxxxxxxx@xxxxxxx.xxx(.xx) e no máximo 77 caracteres. No caso de CPF deverá ser informado com 11 números, sem pontos ou traços. Para o caso de CNPJ deverá ser informado com 14 caracteres, sem pontos ou traços. No caso de chave aleatória deve ser informado o UUID gerado pelo DICT, conforme formato especificado na RFC4122. Se informado, a detentora da conta deve validar o proxy no DICT quando localInstrument for igual a DICT, APDN, APES, QRDN ou QRES e validar o campo creditorAccount. Esta validação é opcional caso o localInstrument for igual a INIC.<br>[Restrição] Se localInstrument for igual a MANU, o campo proxy não deve ser preenchido. Se localInstrument for igual INIC, DICT, APDN, APES, QRDN ou QRES, o campo proxy deve ser sempre preenchido com a chave Pix. |
| `data.status` | string | sim |  | RCVD, CANC, ACCP, ACPD, RJCT, ACSC, PDNG, SCHD | Estado atual da iniciação de pagamento. O estado evolui na seguinte ordem:<br>1.  RCVD (Received) - Indica que a requisição de pagamento foi recebida com sucesso pela detentora, mas ainda há validações a serem feitas antes de ser submetida para liquidação.<br>2.  CANC (Cancelled) - Indica que a transação Pix pendente foi cancelada com sucesso pelo usuário antes que fosse confirmada (ACCP) ou rejeitada (RJCT) pela detentora.<br>3.  ACCP( Accepted Customer Profile) - Indica que todas as verificações necessárias já foram realizadas pela detentora e que a transação está pronta para ser enviada para liquidação (no SPI se for Pix para outra instituição ou internamente se for para outra conta na mesma instituição).<br>4.  ACPD (Accepted Clearing Processed) - Indica que a detentora já submeteu a transação para liquidação, mas ainda não tem a confirmação se foi liquidada ou rejeitada.<br>5.  RJCT (Rejected) Indica que a transação foi rejeitada pela detentora ou pelo SPI.<br>6.  ACSC (Accepted Settlement Completed Debitor Account) - Indica que a transação foi efetivada pela detentora ou pelo SPI.<br>7.  PDNG (Pending) - Indica que a detentora reteve temporariamente a transação Pix para análise. Não se aplica quando a conta recebedora e a pagadora possuem a mesma titularidade.<br>8.  SCHD (Scheduled) - Indica que a transação Pix foi agendada com sucesso na detentora.<br>Em caso insucesso:<br>RJCT (REJECTED) - Instrução de pagamento rejeitada. |
| `data.rejectionReason` | object | não |  |  | Motivo da rejeição do pagamento. Informações complementares sobre o motivo do status<br>[Restrição] Esse motivo deverá ser enviado quando o campo /data/status for igual a RJCT (REJECTED). |
| `data.rejectionReason.code` | string | sim |  | SALDO_INSUFICIENTE, VALOR_ACIMA_LIMITE, VALOR_INVALIDO, COBRANCA_INVALIDA, NAO_INFORMADO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO, DETALHE_PAGAMENTO_INVALIDO, PAGAMENTO_RECUSADO_DETENTORA, PAGAMENTO_RECUSADO_SPI, FALHA_INFRAESTRUTURA, FALHA_INFRAESTRUTURA_SPI, FALHA_INFRAESTRUTURA_DICT, FALHA_INFRAESTRUTURA_ICP, FALHA_INFRAESTRUTURA_PSP_RECEBEDOR, FALHA_INFRAESTRUTURA_DETENTORA, CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO, CONTAS_ORIGEM_DESTINO_IGUAIS, CONTA_NAO_PERMITE_PAGAMENTO, QRCODE_INVALIDO | Define o código da razão pela qual o pagamento foi rejeitado<br>- SALDO_INSUFICIENTE - A conta selecionada não possui saldo suficiente para realizar o pagamento.<br>- VALOR_ACIMA_LIMITE - O valor ultrapassa o limite estabelecido [na instituição/no arranjo/outro] para permitir a realização de transações pelo cliente.<br>- VALOR_INVALIDO - O valor enviado não é válido para o QR Code informado.<br>- COBRANCA_INVALIDA - Validação de expiração, validação de vencimento ou Status Válido.<br>- NAO_INFORMADO - Não reportado/identificado pela instituição detentora de conta.<br>- PAGAMENTO_DIVERGENTE_CONSENTIMENTO - Dados do pagamento divergentes dos dados do consentimento.<br>- DETALHE_PAGAMENTO_INVALIDO - Parâmetro [nome_campo] não obedecer às regras de negócio.<br>- PAGAMENTO_RECUSADO_DETENTORA - [Descrição do motivo de recusa].<br>- PAGAMENTO_RECUSADO_SPI - [Código de erro conforme tabela de domínios reason PACS.002].<br>- FALHA_INFRAESTRUTURA - [Descrição de qual falha na infraestrutura inviabilizou o processamento].<br>- FALHA_INFRAESTRUTURA_SPI - Indica uma falha no Sistema de Pagamentos Instantâneos (SPI).<br>- FALHA_INFRAESTRUTURA_DICT - Indica uma falha no Diretório de Identificadores de Contas Transacionais (DICT).<br>- FALHA_INFRAESTRUTURA_ICP - Indica uma falha na Infraestrutura de Chaves Públicas (ICP).<br>- FALHA_INFRAESTRUTURA_PSP_RECEBEDOR - Indica uma falha na infraestrutura do Prestador de Serviço de Pagamento (PSP) que recebe o pagamento.<br>- FALHA_INFRAESTRUTURA_DETENTORA - indica uma falha na infraestrutura da instituição detentora das informações ou recursos.<br>- CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO: Divergências entre dados das chaves Pix no agendamento e na liquidação<br>- CONTAS_ORIGEM_DESTINO_IGUAIS - Indica uma tentativa de pagamento onde a conta origem e a conta de destino são iguais.<br>- CONTA_NAO_PERMITE_PAGAMENTO – A conta selecionada é do tipo [salario/investimento/liquidação/outros] e não permite realizar esse pagamento.<br>- QRCODE_INVALIDO - O QRCode utilizado para a iniciação de pagamento não é válido.<br>Os rejectionReasons FALHA_INFRAESTRUTURA e CONTAS_ORIGEM_DESTINO_IGUAIS não serão excluídos, apenas deixaram de ser utilizados, permitindo assim, retrocompatibilidade e integridade com as versões anteriores da API. |
| `data.rejectionReason.detail` | string | sim | `maxLength=2048 pattern=[\w\W\s]*` |  | Contém informações adicionais ao pagamento rejeitado |
| `data.localInstrument` | string | sim |  | MANU, DICT, QRDN, QRES, INIC, APES, APDN | Especifica a forma de iniciação do pagamento:<br>- MANU - Inserção manual de dados da conta transacional<br>- DICT - Inserção manual de chave Pix<br>- APDN - Leitura de QR code dinâmico via NFC<br>- QRDN - Leitura QR code dinâmico (exceto NFC)<br>- APES - Leitura de QR code estático via NFC<br>- QRES - Leitura de QR code estático (exceto NFC)<br>- INIC - Indica que o recebedor (creditor) contratou o Iniciador de Pagamentos especificamente para realizar iniciações de pagamento em que o beneficiário é previamente conhecido.<br>[Restrição] Se /data/payment/schedule enviado com valor diferente de single durante a criação do consentimento, apenas os métodos MANU, DICT ou QRES são permitidos. |
| `data.cnpjInitiator` | string | sim | `maxLength=14 pattern=^[0-9A-Z]{12}[0-9]{2}$` |  | CNPJ do Iniciador de Pagamento devidamente habilitado para a prestação de Serviço de Iniciação no Pix. |
| `data.payment` | object | sim |  |  | Objeto contendo dados do pagameto como moeda e valor. |
| `data.payment.amount` | string | sim | `minLength=4 maxLength=19 pattern=^((\d{1,16}\.\d{2}))$` |  | Valor da transação com 2 casas decimais. Para pagamento de QRCodes, a composição do valor segue as regras abaixo, de acordo com o tipo de QRCode e o produto associado a ele:<br>▪ QR Code Estático: Se o QR Code contém valor, o campo amount deve ser preenchido com esse valor. Se o valor não estiver presente, o valor deve ser preenchido pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança Imediata (COB): O campo amount deve ser preenchido com o valor da cobrança (valor.original). Quando valor.modalidadeAlteracao for igual a 1, o valor pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento.<br>▪ QR Code Dinâmico de Cobrança com Vencimento (COBV): O campo amount deve ser preenchido com o valor final da cobrança, correspondente à composição: valor original, deduzidos eventuais abatimentos e descontos, acrescidos de eventuais juros e multa. O campo modalidadeAlteracao não se aplica a COBV; o valor não pode ser alterado pelo usuário pagador.<br>▪ QR Code Dinâmico de Pix Saque: O campo amount deve ser preenchido com o valor do saque (valor.retirada.saque.valor). Quando valor.retirada.saque.modalidadeAlteracao for igual a 1, o valor do saque pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ QR Code Dinâmico de Pix Troco: O campo amount deve ser preenchido com o valor total da transação, correspondente à soma do valor da compra (valor.original) com o valor do troco (valor.retirada.troco.valor). O valor da compra (valor.original) não pode ser alterado. Quando valor.retirada.troco.modalidadeAlteracao for igual a 1, apenas o valor do troco pode ser alterado pelo usuário pagador, em ambiente da ITP, antes da criação do consentimento e respeitados os limites definidos pelo facilitador de serviço de saque.<br>▪ Para todos os cenários em que o valor não pode ser alterado, o campo amount deve ser preenchido com o valor estabelecido no QR Code. Caso o campo amount seja preenchido com valor divergente do esperado, deve ser retornado o erro HTTP Status 422 com código VALOR_INVALIDO. |
| `data.payment.currency` | string | sim | `maxLength=3 pattern=^([A-Z]{3})$` |  | Código da moeda nacional segundo modelo ISO-4217, ou seja, 'BRL'.<br>Todos os valores monetários informados estão representados com a moeda vigente do Brasil. |
| `data.transactionIdentification` | string | não | `maxLength=35 pattern=^[a-zA-Z0-9]{1,35}$` |  | Trata-se de um identificador de transação que deve ser retransmitido intacto pelo PSP do pagador ao gerar a ordem de pagamento. Essa informação permitirá ao recebedor identificar e correlacionar a transferência, quando recebida, com a apresentação das instruções ao pagador.<br>Os caracteres permitidos no contexto do Pix para o campo txid (EMV 62-05) são:<br>- Letras minúsculas, de ‘a’ a ‘z’<br>- Letras maiúsculas, de ‘A’ a ‘z’<br>- Dígitos decimais, de ‘0’ a ‘9’<br>[Restrição] Preenchimento condicional de acordo com o conteúdo do campo localInstument:<br>– MANU - O campo transactionIdentification não deve ser preenchido.<br>– DICT - O campo transactionIdentification não deve ser preenchido.<br>– INIC - O campo transactionIdentification deve ser preenchido obrigatoriamente e deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– QRDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APDN - Será obrigatório seu preenchimento com o <i><<i/>TxId<i>><i/> do payload JSON do QR Code dinâmico. O <i><<i/>TxId<i>><i/> deve conter entre 26 e 35 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>– APES - Caso o QR Code estático possua o dado <i><<i/>TxId<i>><i/> preenchido, o campo transactionIdentification deverá ser preenchido com este valor, caso o QR Code não possua o <i><<i/>TxId<i>><i/> o campo transactionIdentification não deverá ser preenchido. O <i><<i/>TxId<i>><i/> deve conter até 25 caracteres alfanuméricos ([a-z\|A-Z\|0-9]).<br>A detentora de conta deve validar se a condicionalidade e o formato do campo foram atendidas pela iniciadora de pagamento. |
| `data.remittanceInformation` | string | não | `maxLength=140 pattern=[\w\W\s]*` |  | Deve ser preenchido sempre que o usuário pagador inserir alguma informação adicional em um pagamento, a ser enviada ao recebedor. |
| `data.creditorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de destino do beneficiário/recebedor. |
| `data.creditorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.creditorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.creditorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta do usuário recebedor, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.creditorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.cancellation` | object | sim |  |  | Objeto que contém os dados referentes ao usuário pagador que solicitou o cancelamento, o canal utilizado por ele e o motivo. |
| `data.cancellation.reason` | string | sim |  | CANCELADO_PENDENCIA, CANCELADO_AGENDAMENTO, CANCELADO_MULTIPLAS_ALCADAS | O preenchimento desse campo para retorno, deve ocorrer pela detentora de contas a partir do status em que o pagamento estiver no momento da solicitação do cancelamento (ex. Status de pagamento = PDNG, campo deve ser preenchido com enum CANCELADO_PENDENCIA)<br>Valores possíveis:<br>CANCELADO_PENDENCIA - Pagamento cancelado enquanto estava na situação PDNG<br>CANCELADO_AGENDAMENTO - Pagamento cancelado enquanto estava na situação SCHD<br>CANCELADO_MULTIPLAS_ALCADAS - Pagamento cancelado enquanto estava na situação PATC |
| `data.cancellation.cancelledFrom` | string | sim |  | INICIADORA, DETENTORA | Campo utilizado para informar o meio pelo qual foi realizado o cancelamento.<br>Valores possíveis:<br>INICIADORA - Pagamento cancelado pelo usuário pagador nos canais da iniciadora<br>DETENTORA - Pagamento cancelado pelo usuário pagador nos canais da detentora |
| `data.cancellation.cancelledAt` | string | sim | `format=date-time maxLength=20 pattern=^(\d{4})-(1[0-2]\|0?[1-9])-(3[01]\|[12][0-9]\|0?[1-9])T(?:[01]\d\|2[0123]):(?:[012345]\d):(?:[012345]\d)Z$` |  | Data e hora que foi realizado o cancelamento, conforme especificação RFC-3339, formato UTC. |
| `data.cancellation.cancelledBy` | object | sim |  |  | Informação relacionada ao usuário pagador que solicitou o cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document` | object | sim |  |  | Objeto que consolida os dados do documento do usuário que solicitou o cancelamento. |
| `data.cancellation.cancelledBy.document.identification` | string | sim | `maxLength=11 pattern=^\d{11}$` |  | Número do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.cancellation.cancelledBy.document.rel` | string | sim | `maxLength=3 pattern=^[A-Z]{3}$` |  | Tipo do documento do usuário pagador responsável pelo cancelamento do pagamento. |
| `data.debtorAccount` | object | sim |  |  | Objeto que contém a identificação da conta de origem do pagador.<br>As informações quanto à conta de origem do pagador poderão ser trazidas no consentimento para a detentora, caso a iniciadora tenha coletado essas informações do cliente. Do contrário, será coletada na detentora e trazida para a iniciadora como resposta à criação do pagamento. |
| `data.debtorAccount.ispb` | string | sim | `minLength=8 maxLength=8 pattern=^[0-9A-Z]{8}$` |  | Deve ser preenchido com o ISPB (Identificador do Sistema de Pagamentos Brasileiros) do participante do SPI (Sistema de pagamentos instantâneos) somente com números. |
| `data.debtorAccount.issuer` | string | não | `minLength=1 maxLength=4 pattern=^[0-9]{1,4}$` |  | Código da Agência emissora da conta sem dígito.<br>(Agência é a dependência destinada ao atendimento aos clientes, ao público em geral e aos associados de cooperativas de crédito,<br>no exercício de atividades da instituição, não podendo ser móvel ou transitória).<br>[Restrição] Preenchimento obrigatório para os seguintes tipos de conta: CACC (CONTA_DEPOSITO_A_VISTA) e SVGS (CONTA_POUPANCA). |
| `data.debtorAccount.number` | string | sim | `minLength=1 maxLength=20 pattern=^[0-9]{1,20}$` |  | Deve ser preenchido com o número da conta transacional do usuário pagador, com dígito verificador (se este existir),<br>se houver valor alfanumérico, este deve ser convertido para 0. |
| `data.debtorAccount.accountType` | string | sim |  | CACC, SVGS, TRAN | Tipos de contas usadas para pagamento.<br>Modalidades tradicionais previstas pela Resolução 4.753, não contemplando contas vinculadas,<br>conta de domiciliados no exterior, contas em moedas estrangeiras e conta correspondente moeda eletrônica.<br>Segue descrição de cada valor do ENUM.<br>- CACC - Current - Conta Corrente.<br>- SVGS - Savings - Conta de Poupança.<br>- TRAN - TransactingAccount - Conta de Pagamento pré-paga. |
| `data.authorisationFlow` | string | não |  | HYBRID_FLOW, CIBA_FLOW, FIDO_FLOW | Campo condicional utilizado para identificar o fluxo de autorização em que o pagamento foi solicitado.<br>[Restrição] Se CIBA ou FIDO, preenchimento obrigatório. Caso o campo não esteja presente no payload, subentende-se que o fluxo de autorização utilizado é o HYBRID_FLOW. |
| `links` | object | sim |  |  | Referências para outros recusos da API requisitada. |
| `links.self` | string | sim | `format=uri maxLength=2000 pattern=^(https:\/\/)?(www\.)?[-a-zA-Z0-9@:%._\+~#=]{2,256}\.[a-z]{2,6}\b([-a-zA-Z0-9@:%_\+.~#?&\/\/=]*)$` |  | URI completo que gerou a resposta atual. |
| `meta` | object | sim |  |  | Meta informação referente a API requisitada. |
| `meta.requestDateTime` | string | sim | `format=date-time maxLength=20` |  | Data e hora da consulta, conforme especificação RFC-3339, formato UTC. |

### Resposta 400: igual à de `GET /consents/{consentId} 400`

### Resposta 401: igual à de `POST /consents 401`

### Resposta 403: igual à de `POST /consents 403`

### Resposta 404: igual à de `POST /consents 404`

### Resposta 405: igual à de `POST /consents 405`

### Resposta 406: igual à de `POST /consents 406`

### Resposta 422: igual à de `PATCH /consents/{consentId}/pix/payments 422`

### Resposta 500: igual à de `POST /consents 500`

### Resposta 504: igual à de `POST /consents 504`

### Resposta 529: igual à de `POST /consents 529`

### Resposta default: igual à de `POST /consents default`

