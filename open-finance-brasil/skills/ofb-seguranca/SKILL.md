---
name: ofb-seguranca
description: "Segurança do Open Finance Brasil: FAPI-BR 2.2.1 (private_key_jwt, PAR, request_uri, PKCE, id_token criptografado, acr loa2/loa3, access token 300-900 s, refresh token, x-fapi-interaction-id), DCR/DCM-BR 2.1.0 (/register, software_statement, SSA, webhook_uris, scopes por role), CIBA-BR (bc-authorize, auth_req_id, login_hint, ping/poll, /token), certificados BRCAC/BRSeal (Família AE, V5, OCSP, LCR), mTLS, JWS PS256, JWE, app-to-app e hybrid flow no Android. Use ao implementar ou depurar Authorization Server ou cliente, invalid_client, invalid_client_metadata, invalid_webhook_uris, BAD_SIGNATURE, access_denied, authorization_pending, 401/403 de token, handshake ou well-known. NÃO use para regras da API Consents/Resources, permissions e negócio do CIBA em dados (ofb-consentimento), passo a passo no Diretório (ofb-operacao) nem certificação OIDF/motor (ofb-certificacao)."
---

# Segurança do Open Finance Brasil

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

As siglas entre colchetes (ex.: [FAPI §5.1]) apontam para os arquivos da seção 6. Detalhe em `references/`:
- `references/fapi-tokens-jws.md`: Authorization Server, cliente, tokens, JWS/JWE/TLS, escopos.
- `references/dcr-dcm.md`: registro e manutenção de clientes, SSA, escopos por role.
- `references/ciba-perfil.md`: perfil CIBA-BR, ping, poll, erros, callback.
- `references/certificados.md`: BRCAC, BRSeal, transição, revogação.

## 1. Versões

| Documento | Mais recente na base | Situação | Superadas |
|---|---|---|---|
| FAPI-BR | **2.2.1** (PT atualizado em 2026-07-29) | Estável; publicação informada em 02/07/2026, testes em 29/09/2026 | 2.2.0, 2.1.0, 2.0.0, 1.0.0 e ID1 a ID3 |
| DCR/DCM-BR | **2.1.0** (2026-11-26) | Estável. A versão normativa é a em inglês | 2.0.0, 1.0.0, ID2, ID3 |
| CIBA-BR | **2.1.0-beta2** (2026-08-28) | **Beta.** O informe de 26/11/2026 anuncia "CIBA v2.1.0", mas o texto estável **não está na base** | 2.1.0-beta1, 2.0.0, ID1 |
| Guias CIBA (implementação e jornada de dados) | 1.0.0-beta2 (2026-08-28) | Beta, apoio; em divergência valem as especificações oficiais | anteriores |
| Padrão de Certificados | **3.0** (2026-09-15) | Mais recente; só em português na base | 2.1 (2025-05-09), 2.0 (2023) |
| Validação de certificados | **1.0.0** (2026-05-19) | Mais recente | - |
| App-to-app, Casos de erro, Assinaturas, Guia do usuário, Glossário | 1.0 | Antigos, sem versão nova; ver Armadilhas | - |

Fontes de datas: frontmatter de cada página e [INFORMES]. A base **não traz a data** a partir da qual FAPI-BR 2.2.1, DCR 2.1.0 ou CIBA 2.1.0 são obrigatórios em produção: confira o informe antes de afirmar vigência.
Não há ficha em `conhecimento/specs/` para esses perfis; o DCR aponta para um swagger externo.

## 2. Regras essenciais

**Authorization Server (transmissora/detentora)** [FAPI §5.1]
1. Autenticação do cliente só por `private_key_jwt`; PAR e PKCE exigidos.
2. `response_type` = `code id_token`; `response_mode` = `fragment`; `subject_type` = `public`.
3. Access token expira entre **300 e 900 segundos**.
4. `refresh_token` (JWT ou opaco) sem prazo de validade, onde necessário, e **sem rotação**. Validade nunca inferior à do consentimento [FAPI §8.1.11].
5. `request_uri` expira em no **mínimo 120 segundos** e é de uso único **no ponto de autorização**, não no carregamento da página (itens 17 e 23, Nota 2).
6. Recusar chamada sem `x-fapi-interaction-id` em recurso protegido (/consents, /resources, /accounts, /payments...). Não vale para /authorize, /token, /introspect, /revocation, /register nem dados abertos (Nota 1).
7. `id_token` sempre criptografado (callback e /token) com a chave `enc` do `jwks_uri` do cliente, `kid` no cabeçalho; `x5u`, `x5c`, `jku` e `jkw` vetados; claim `acr` sempre presente [FAPI §5.1.1].
8. Quem tem role DADOS declara no well-known os 10 escopos de crédito, investimento e câmbio, mesmo sem ter o produto [FAPI §5.1.3].

**Cliente (receptora/iniciadora)** [FAPI §5.2]: suportar PAR e request object criptografado; pedir `acr` como *essential* e **sem valor específico**; não permitir rotação de refresh token; enviar `x-fapi-interaction-id`.

**Mensagens assinadas** [FAPI §6.1]: PS256, `typ` JWT, `kid` obrigatório, `Content-Type: application/jwt`. `aud` = endpoint na requisição e organisationId do cliente na resposta. `iat` com tolerância de +/- 60 segundos. `jti` UUID v4, único por clientId em 86.400 segundos. Validar só com chaves do JWKS do Diretório.

**Criptografia e TLS** [FAPI §6.2 a 6.4]: JWE `RSA-OAEP` com `A256GCM`; `TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256` e `TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384`; Session Resumption e Renegotiation desabilitados.

**DCR** [DCR §7.1 e §9.3]: mTLS ICP-Brasil; SSA assinado em PS256 pelo Diretório e emitido há no máximo **5 minutos**; `jwks` por valor proibido (usar `jwks_uri`); um só registro por Software Statement; `registration_access_token` não rotaciona.

**CIBA** [CIBA §6.2]: só modo **ping**; poll apenas como fallback; `login_hint` = identificador opaco do consentimento ou vínculo; `user_code` proibido.

**Certificados** [CERT §5.7]: BRCAC tem `UID` = Software Statement ID e `organizationIdentifier` = OrganizationId. BRSeal tem `UID` = **OrganizationId**. Na coexistência, aceitar BRCAC antigo e Família AE "enquanto estiverem válidos e admitidos" [CERT §6.2]. BRSeal segue na cadeia V5: não exigir Família SE.

## 3. Fluxos e estados

### Hybrid flow (redirecionamento)
1. Receptora obtém token `client_credentials` e cria o consentimento (skill `ofb-consentimento`).
2. Envia o request object assinado ao endpoint PAR (mTLS + `private_key_jwt`), com `code_challenge` e escopo `openid consent:<consentId> ...`; recebe `request_uri`.
3. Redireciona o usuário ao `authorization_endpoint` (certificado EV; a coluna mTLS está em branco na tabela [CERT §8.6]).
4. AS autentica, compara CPF/CNPJ com o consentimento e consome o `request_uri` na autorização.
5. Retorno por `fragment` com `code` e `id_token` criptografado.
6. Troca do `code` em /token (mTLS, `private_key_jwt`, `code_verifier`) por access e refresh token.

Escopo dinâmico: `consent:`, `recurring-consent:` ou `enrollment:` seguido do Consent Resource Id, ex.: `consent:urn:bancoexemplo:830ce3c6-e9e7-4800-ae93-3e9b29b470f1` [FAPI §7.1].

### Token versus consentimento [FAPI §8.1]
| Situação | Comportamento |
|---|---|
| Consentimento ativo e válido | Pode emitir refresh_token |
| Pagamento em `CONSUMED` | Não emitir refresh_token; usar `client_credentials` |
| Recurso com consentimento diferente de `AUTHORISED` | Não compartilhar. Exceção: tokens com scope `payments` ou `recurring-payments`, em que o status não é validado |
| Token inválido | 401 |
| Consentimento apagado | Revogar refresh tokens e, quando aplicável, access tokens |
| Jornada otimizada (dois consentimentos) | Emite enquanto ao menos um estiver ativo; revoga só se **ambos** forem revogados |
| Refresh pedindo subconjunto de escopos (nota da 2.2.1) | Limita só aquele access token; não reduz a base do refresh_token |

### CIBA (dados)
`POST /consents` -> `POST` no `backchannel_authentication_endpoint` com `login_hint=<consentId>` -> `auth_req_id`, `expires_in`, `interval` -> aprovação no app da transmissora -> PING no `backchannel_client_notification_endpoint` -> `/token` com `grant_type=urn:openid:params:grant-type:ciba`.
O PING não diz se foi aprovado: o resultado só aparece no `/token`. Detalhes em `references/ciba-perfil.md`.

### Transição do BRCAC [CERT §6]
Fase 1 preparação -> Fase 2 coexistência (aceitar os dois padrões) -> Fase 3 Família AE exclusiva. As datas ficam no "cronograma oficial", que **não está na base**.

## 4. Erros

| Situação | Retorno | Fonte |
|---|---|---|
| Assinatura JWS inválida em requisição de API | 400, `code` `BAD_SIGNATURE` | [FAPI §6.1] |
| `jti` reutilizado em 24 h pelo mesmo clientId | 403 | [FAPI §6.1] |
| CPF autenticado diferente do `loggedUser` | `access_denied` | [FAPI §8.1.8] |
| Sem `businessEntity` e usuário entrou ou escolheu conta PJ | `access_denied` | [FAPI §8.1.9] |
| CNPJ da conta diferente do `businessEntity` | `access_denied` | [FAPI §8.1.10] |
| Token inválido no recurso | 401 | [FAPI §8.1.2] |
| Sem `x-fapi-interaction-id` ou valor inválido | 400, com um id gerado pela transmissora | [FAPI §5.1.18] e fichas das APIs |
| `webhook_uris` diferente do SSA | 400 `invalid_webhook_uris` | [DCR §7.1.16] |
| Segundo DCR para o mesmo Software Statement | Error Response do item 3.2.2 da RFC7591 (o DCR não fixa o código; no motor, o teste da FVP `dcr_api_fvp-multiple-clients_test-module` espera 400) | [DCR §9.3.1] |
| DCR/DCM com `backchannel_user_code_parameter: true` | 400 `invalid_client_metadata` | [CIBA §6.2.4] |
| Requisição CIBA com `user_code` | `invalid_request` | [CIBA §6.2.4] |
| `login_hint` inválido ou sem vínculo ativo | 400 `invalid_login_hint` | [CIBA §6.2.3] |
| /token CIBA: pendente, negado, expirado | `authorization_pending`, `access_denied`, `expired_token` | [CIBA-GUIA §4.8.2] |

Escopo além do necessário **não** é motivo de rejeição: o AS pode reduzir [FAPI §8.1.5 e 8.1.6].

## 5. Armadilhas

1. **`request_uri` queimado no Android.** O Chrome pré-valida o link e consome o `request_uri`. No AS, a FAPI-BR exige uso único "no ponto de autorização, não no ponto de carregamento de uma página de autorização" (item 23 e Nota 2). No cliente, o contorno é abrir um *intent* com o *package* do app da transmissora [ANDROID].
2. **Comparar o DN como texto.** A representação textual "pode variar entre bibliotecas e ferramentas" [CERT §8.2]. No handshake TLS, o AS deve usar a regra `distinguishedNameMatch` [DCR §7.1.13]. Participantes "não deveriam depender de detalhes não normativos de formatação textual do Subject DN quando houver alternativa" [CERT §5.7.2.6]. Na troca de AC, o uso de "letras minúsculas, maiúsculas e caracteres especiais" pode ocasionar diferenças no `subjectDN`; para quem implementou OAuth mTLS (RFC 8705), o guia trata do DCM que atualiza o `tls_client_auth_subject_dn` [CERT21 §8.5].
3. **UID do BRSeal não é Software Statement ID.** É o OrganizationId.
4. **PAR no exemplo do DCR.** O exemplo do DCR 2.1.0 (2026-11-26, §9.1) traz `require_pushed_authorization_requests: false` e grant `implicit`. A FAPI-BR 2.2.1 (2026-07-29, §5.1, item 2) diz que o AS "deve exigir requisições do tipo Pushed Authorization Requests (PAR)". A base não diz qual prevalece.
5. **`consent:` ou `consents:`.** Exemplos CIBA usam `consents:urn:...`; o normativo é `consent:` [FAPI §7.1]. `consents` sozinho é o escopo da API.
6. **DELETE no DCM.** Há informe de 28/03/2024 sobre riscos do DELETE em clientes OAuth [INFORMES]; a base só tem o título.
7. **Claims `cpf` e `cnpj` no id_token** foram removidas na FAPI-BR 2.0 [CONVIVENCIA §4]. Guia do usuário, análise de ID_TOKEN e ID3 ainda as mostram.
8. **Guia do usuário (2023)** traz `tls_client_auth`, fluxo sem PAR, `/consents/v1` e campos `transactionFromDateTime` que não existem na Consents 3.4.0.
9. **`conhecimento/seguranca-repo/`** tem no README o aviso "Este repositório será arquivado", com link para a página Segurança da wiki. As especificações dele são ID1 a ID3.
10. **Tabela de versões da página de Segurança** ([SEG-INDEX]) é de 2023-12-15 e cita Perfil 2.0 e Certificados 2.0; a base tem a FAPI-BR 2.2.1 e Certificados 3.0.
11. **CIBA: divergências** entre o PRD (2026-11-26) e o guia e a jornada (2026-08-28), como formato e timeout do PING e gatilho do poll. Ver a tabela em `references/ciba-perfil.md`.
12. **60 minutos ou 24 horas** para autorizar o consentimento: ver `ofb-consentimento`.
13. **Indisponibilidade da AC (OCSP/LCR) não isenta o SLA.** É preciso fallback [CERTVAL §7 e §8].
14. **A FAPI-BR 2.2.1 aponta para Certificados 2.1** na regra de assinatura (§6.1). A 3.0 diz: "O perfil BRSeal não é alterado nesta etapa" [CERT §5.2].

## 6. Mapa de documentos

| Sigla | Pergunta | Arquivo |
|---|---|---|
| FAPI | Regras de AS, cliente, JWS, TLS, ciclo do token | `conhecimento/docs/seg/fapi-br-v2.2.1-open-finance-bras/pt-open-finance-brasil-financial-grade-api-s.md` |
| CONVIVENCIA | O que mudou do FAPI 1.0 para o único (2024, histórico) | `conhecimento/docs/hist/seg/fapi-br-v2.0.0-open-finance-bras/periodo-de-convivencia-fapi-br-2.0-fapi-unic.md` |
| DCR | Registro, SSA, roles e escopos | `conhecimento/docs/seg/dcr-br-v2.1.0-open-financebrasil/pt-open-finance-brasil-dynamic-client-regist.md` |
| DCR-EN | Texto normativo do DCR | `conhecimento/docs/seg/dcr-br-v2.1.0-open-financebrasil/en-open-finance-brasil-dynamic-client-regist.md` |
| CIBA | Perfil CIBA-BR | `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-open-financ/pt-open-finance-brasil-client-initiated-back.md` |
| CIBA-GUIA | Implementação no RP, callback, polling | `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-guia-de-imp/guia-de-implementacao-ciba-openid-provider-r.md` |
| CIBA-JORNADA | Exemplos HTTP ponta a ponta em dados | `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-guia-de-imp/jornada-de-dados-do-cliente-com-ciba-v1.0.0.md` |
| CERT | BRCAC, BRSeal, fases, DN, tabela mTLS | `conhecimento/docs/seg/v3.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasi.md` |
| CERT21 | Padrão anterior e guia de troca de AC | `conhecimento/docs/hist/seg/v2.0-padrao-de-certificados/pt-padrao-de-certificados-open-finance-brasi.md` |
| CERTVAL | OCSP, LCR, soft-fail, evidências | `conhecimento/docs/seg/padrao-de-certificados/v1.0.0-diretrizes-para-validacao-de-certific.md` |
| ANDROID | Contorno do hybrid flow no Android | `conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/solucao-de-contorno-de-hybrid-flow-em-navega.md` |
| APP2APP | Deep links | `conhecimento/docs/seg/redirecionamento-app-to-app/v1.0-redirecionamento-app-to-app.md` |
| ERROS | Casos de erro do fluxo (2023) | `conhecimento/docs/seg/casos-de-erro/v1.0-casos-de-erro.md` |
| IDTOKEN | Por que criptografar o id_token; `sub` | `conhecimento/docs/seg/perfil-de-seguranca-do-open-fina/v1.0-analise-requisitos-de-criptografia-id-t.md` |
| ASSIN | Página antiga de assinaturas | `conhecimento/docs/seg/assinaturas/v1.0-assinaturas.md` |
| GUIA-RP | Guia do usuário da receptora/iniciadora (2023) | `conhecimento/docs/seg/instituicao-receptora-ou-iniciad/pt-guia-do-usuario-para-instituicoes-recepto.md` |
| GUIA-OP | Guia do usuário da transmissora (2023) | `conhecimento/docs/seg/instituicao-transmissora/pt-guia-do-usuario-para-entidades-transmisso.md` |
| CICLO | Estados de versão das specs de segurança | `conhecimento/docs/seg/politica-de-versionamento-segura/ciclo-de-vida-seguranca.md` |
| SEG-INDEX | Índice da seção Segurança | `conhecimento/docs/seg/seguranca/_index.md` |
| INFORMES | Datas de publicação e prazos | `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md` |
| - | PRD do CIBA em dados | `conhecimento/docs/dc/documentacao-negocial/requisito-do-produto-prd-ciba.md` |
| - | Métricas de CIBA na PCM | `conhecimento/docs/pcm/documentacoes-auxiliares/reportes-ciba-na-pcm-guia-de-implementacao.md` |
| - | Motor de conformidade CIBA | `conhecimento/docs/cert/certificacao-de-conformidade/guia-de-uso-do-motor-de-conformidade-ciba.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "request_uri uso único" --em seguranca -n 8
python3 "<raiz>/scripts/buscar.py" "invalid_webhook_uris" --em seguranca
python3 "<raiz>/scripts/buscar.py" "Família AE BRCAC" --em padrao-de-certificados
python3 "<raiz>/scripts/buscar.py" "CIBA" --em comunicados -n 15
```
Use `--tudo` só para versões antigas e diga a versão na resposta. Mudança de datas ou de situação do CIBA: comece por [INFORMES].
