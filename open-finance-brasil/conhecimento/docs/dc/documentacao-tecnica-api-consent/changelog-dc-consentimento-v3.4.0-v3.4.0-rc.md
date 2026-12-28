---
id: "2268332407"
titulo: "Changelog - [DC] Consentimento - v3.4.0 - v3.4.0-rc.1"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2268332407/Changelog+-+DC+Consentimento+-+v3.4.0+-+v3.4.0-rc.1"
atualizado: "2026-11-26"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Cadastrais e Transacionais - DC > [DC] API - Consentimento > Documentação Técnica - API Consentimento"
historico: false
---

# Changelog - [DC] Consentimento - v3.4.0 - v3.4.0-rc.1

## POST /consents

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/422/errors/items/code | Alterado - "description" | Alteração | - SEM_PERMISSOES_FUNCIONAIS_RESTANTES<br>- INFORMACOES_PJ_NAO_INFORMADAS<br>- PERMISSOES_PJ_INCORRETAS<br>- PERMISSAO_PF_PJ_EM_CONJUNTO<br>- COMBINACAO_PERMISSOES_INCORRETA<br>- DATA_EXPIRACAO_INVALIDA<br>- ERRO_NAO_MAPEADO<br>A opção “ERRO_NAO_MAPEADO” só deve ser utilizada caso não haja um code especifico mapeado para o erro. | Código que identifica de forma específica o motivo pelo qual a requisição não pôde ser processada. A instituição deve utilizar o código correspondente à causa efetivamente identificada, conforme as opções abaixo:<br>- `SEM_PERMISSOES_FUNCIONAIS_RESTANTES`: indica que a receptora enviou uma solicitação de consentimento contendo apenas permissões relativas a produtos de seleção individual (como Contas de Depósito/Cartão de Crédito) que a Transmissora não oferece no seu portfólio, incluindo casos onde são solicitadas permissões PF onde só suportam contas PJ e vice versa;<br>- `INFORMACOES_PJ_NAO_INFORMADAS`: indica foi solicitado permissões exclusivas do segmento Pessoa Jurídica (agrupamentos de permissões `CUSTOMERS_BUSINESS` / Dados Cadastrais PJ), mas a Receptora não enviou o bloco de dados ou identificação do titular PJ (`businessEntity`) na requisição<br>- `PERMISSOES_PJ_INCORRETAS` Ocorre quando a Receptora inclui o bloco de identificação de Pessoa Jurídica (`businessEntity`), porém solicita permissões exclusivas de cadastro de Pessoa Física (agrupamentos `CUSTOMERS_PERSONAL`)<br>- `PERMISSAO_PF_PJ_EM_CONJUNTO`: Ocorre quando a Receptora envia no mesmo payload de consentimento permissões de dados cadastrais de Pessoa Física (`CUSTOMERS_PERSONAL`) e de Pessoa Jurídica (`CUSTOMERS_BUSINESS`) misturadas<br>- `COMBINACAO_PERMISSOES_INCORRETA`: Ocorre quando a Receptora envia uma combinação ou agrupamento de permissões (*permissions*) desalinhado com a matriz oficial de agrupamentos mínimos de produtos exigida pelas especificações do Open Finance Brasil<br>- `DATA_EXPIRACAO_INVALIDA`: Ocorre quando a data limite de expiração (`expirationDateTime`) informada no pedido de criação ou renovação do consentimento é inválida, estando situada no passado, sendo menor ou igual à expiração atual, ou ultrapassando o limite máximo permitido pelas regras vigentes (ex.: superior a 1 ano quando não for prazo indeterminado)<br>- `ERRO_NAO_MAPEADO`: deve ser utilizado exclusivamente quando a causa do erro não possuir um código específico previamente mapeado entre as opções disponíveis. A instituição não deve utilizar este código quando houver uma opção específica aplicável ao erro identificado. |

## DELETE /consents/{consentId}

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| delete/responses/422/errors/items/code | Alterado - "description" | Alteração | - CONSENTIMENTO_EM_STATUS_REJEITADO | Código de erro específico de negócio retornado no status HTTP 422 durante a tentativa de exclusão ou revogação do consentimento (DELETE /consents/{consentId}) no Open Finance Brasil.<br>Valores possíveis e seus contextos de ocorrência:<br>- `CONSENTIMENTO_EM_STATUS_REJEITADO`: Ocorre quando a Instituição Receptora dispara uma requisição de exclusão/revogação para um consentimento que já se encontra no estado final `REJECTED`.<br>Como o estado `REJECTED` é um estado terminal e imutável na máquina de estados do Open Finance Brasil, nenhuma transição ou alteração adicional é permitida, resultando na rejeição da requisição com erro funcional HTTP 422. |

## POST /consents/{consentId}/extends

### Request

| **Campo** | **O que foi alterado?** | **Tipo da Alteração** | **Antes** | **Depois** |
|---|---|---|---|---|
| post/responses/422/errors/items/code | Alterado - "description" | Alteração | Códigos de erros previstos na durante o processo de extensão do consentimento:<br>- DEPENDE_MULTIPLA_ALCADA: Necessário aprovação de múltipla alçada.<br>- ESTADO_CONSENTIMENTO_INVALIDO: Estado inválido do consentimento.<br>- DATA_EXPIRACAO_INVALIDA: Nova data para expiração do consentimento é inválida.<br>- ERRO_NAO_MAPEADO: Utilizado quando não houver um code de erro definido. | Código de erro específico de negócio retornado no status HTTP 422 durante o processo de renovação simplificada / extensão do consentimento (POST /consents/{consentId}/extends) no Open Finance Brasil. Valores possíveis e seus contextos de ocorrência:<br>- `DEPENDE_MULTIPLA_ALCADA`: Ocorre quando é solicitada a extensão do consentimento de um cliente Pessoa Jurídica (PJ) que exige alçadas de aprovação ou assinaturas de múltiplos representantes legais/sócios na instituição transmissora. Como a renovação simplificada é executada exclusivamente via backend (sem redirecionamento do usuário ao canal da transmissora), a extensão direta não é permitida para este perfil, devendo a criação de um novo consentimento com redirecionamento ou via protocolo desacoplado (CIBA).<br>- `ESTADO_CONSENTIMENTO_INVALIDO`: Ocorre na tentativa de estender a validade de um consentimento que não se encontra ativo no status `AUTHORISED` (por exemplo, quando o consentimento já está em um estado final como `REJECTED`, expirado ou revogado pelo cliente).<br>- `DATA_EXPIRACAO_INVALIDA`: Ocorre quando o parâmetro de nova data de expiração (`expirationDateTime`) fornecido na requisição é semanticamente inválido — por estar situado no passado em relação à data atual da requisição (`currentDateTime`), por ser menor ou igual à data de expiração atual do consentimento, ou por não seguir as especificações formais do perfil FAPI .<br>- `ERRO_NAO_MAPEADO`: Código reservado e utilizado exclusivamente como fallback para indicar cenários de falhas de validação semântica ou funcional no HTTP 422 durante o processo de extensão que ainda não possuam um código específico formalmente enum-mapeado nesta versão da especificação (não devendo ser utilizado para mascarar erros de segurança HTTP 401/403 ou erros de transporte). |
