# CIBA-BR: perfil de segurança

Caminhos relativos à raiz do plugin.
- Perfil: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/ciba-client-initiated-backchannel-authenticat/ciba-br-v2.1.0-beta2-open-finance-brasil-clie/pt-open-finance-brasil-client-initiated-backchannel-authentication-v2.md` (**2.1.0-beta2**, 2026-08-28)
- Guia de implementação: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/ciba-client-initiated-backchannel-authenticat/ciba-br-v2.1.0-beta2-guia-de-implantacao/guia-de-implementacao-ciba-openid-provider-rp-v1.0.0-beta2.md` (1.0.0-beta2)
- Jornada de dados: `conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/ciba-client-initiated-backchannel-authenticat/ciba-br-v2.1.0-beta2-guia-de-implantacao/jornada-de-dados-do-cliente-com-ciba-v1.0.0-beta2.md` (1.0.0-beta2)
- PRD de dados: `conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-regras-de-negocios-para-ciba-no-compartilh/documentacao-negocial/requisito-do-produto-prd-ciba.md` (2026-11-26)

O informe de 26/11/2026 publica o CIBA v2.1.0 e o de 18/12/2026 traz orientações de certificação (`conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`). O texto 2.1.0 estável **não está na base**: avise isso ao responder. O CIBA-Core e o FAPI-CIBA da OIDF também não estão.
Regras de negócio (quem aprova, SLA, fallback do hybrid): skill `ofb-consentimento`.

## Servidor de Autorização
| Tema | Regra | § |
|---|---|---|
| Modo | Só ping; não aceitar nem anunciar outros | 6.2.2 |
| `login_hint` | Id do consentimento ou do vínculo de dispositivo, opaco, sem CPF, e-mail ou telefone | 6.2.3 |
| `user_code` | Não anunciar; recusar no DCR/DCM e na requisição | 6.2.4 |
| `binding_message` | Opcional no perfil; sem dado pessoal, sigiloso, URL ou marketing | 6.2.5 |
| `requested_expiry` | Inteiro positivo. Menor ou igual ao máximo: `expires_in` = pedido. Ausente ou maior: `expires_in` = máximo do produto | 6.2.6 |
| `auth_req_id` vencido | Recusar | 6.2.6 |
| Fraude | Pode negar (ex.: `access_denied`), sem expor o motivo | 6.2.7 |
| PING | Implementar retentativas; pode duplicar | 6.2.8 |

Em **dados cadastrais e transacionais**, o RP não deve enviar `binding_message`: o contexto vem do consentimento (`conhecimento/docs/seguranca/perfil-de-seguranca-do-open-finance-brasil/ciba-client-initiated-backchannel-authenticat/ciba-br-v2.1.0-beta2-guia-de-implantacao/jornada-de-dados-do-cliente-com-ciba-v1.0.0-beta2.md` §4.4).

Discovery: `backchannel_authentication_endpoint`, `backchannel_token_delivery_modes_supported: ["ping"]` e o grant `urn:openid:params:grant-type:ciba`.

## Cliente (receptora)
- Registro: `backchannel_token_delivery_mode: ping`, `backchannel_client_notification_endpoint` (com mTLS) e `backchannel_authentication_request_signing_alg`.
- Requisição: JWT assinado, com mTLS e `private_key_jwt`.
- `expires_in` devolvido pelo AS é a fonte de verdade (§6.3.7).
- Tratar PING repetido como idempotente (§6.3.4).
- Não usar poll como fluxo principal (§6.3.4.1).

## Endpoint de callback do RP (guia §4.6)
O AS envia `Authorization: Bearer <client_notification_token>` e o corpo com `auth_req_id`.

| Resposta | Quando | Efeito |
|---|---|---|
| 2xx (204 na jornada e no PRD) | Aceitou e enfileirou | Fim |
| 4xx | Contrato, segurança ou correlação inválidos em definitivo | Sem expectativa de retentativa |
| 429 | Pressão de volume; `Retry-After` opcional | Retentar depois |
| 5xx ou 408 | Falha transitória | Retentar |
| 3xx | **Nunca** | Trocar o endpoint via DCM |

Responder antes de processar: a chamada ao `/token` é assíncrona. SLA de resposta: 1000 ms.

## Fallback por poll
1. Só com suspeita ou evidência de falha do PING.
2. Consultar primeiro `GET /consents/{consentId}`; chamar `/token` quando virar `AUTHORISED` (guia §4.7 e PRD §3.4.2).
3. Respeitar `interval`; parar em `expires_in`.
4. Exemplo da jornada: `expires_in` 86400 e `interval` 600.

Efeito colateral: por esse gatilho, rejeição e expiração são percebidas pelo status `REJECTED` do consentimento, não pelo `/token`.

## Erros
| Onde | Código | Ação do RP |
|---|---|---|
| Requisição backchannel | 400 `invalid_login_hint` | Conferir se o consentimento existe, é seu e está ativo |
| | `invalid_request` | Assinatura/parâmetros; remover `user_code` |
| | `invalid_scope`, `unauthorized_client` | Rever escopo e registro |
| /token | `authorization_pending` | Aguardar o PING ou o `interval` |
| | `slow_down` | Reduzir a frequência (citado no PRD) |
| | `access_denied` | Encerrar; não reutilizar o `auth_req_id` |
| | `expired_token` | Encerrar; recomeçar com novo contexto |
| DCR/DCM | 400 `invalid_client_metadata` | Remover `backchannel_user_code_parameter: true` |

## Divergências entre documentos
| Tema | PRD (2026-11-26) | Guia/jornada beta2 (2026-08-28) | Conduta |
|---|---|---|---|
| Formato do PING | "HTTPS POST assinada via JWS" | Bearer `client_notification_token` e `auth_req_id`, sem JWS | O PRD é mais novo, mas é documento de produto; confirmar no perfil 2.1.0 estável e no motor |
| Timeout do PING | 5 segundos | conexão de 10 segundos | Não dá para conciliar pela base; quem recebe deve mirar 1000 ms, que atende aos dois |
| Retentativas | até 2 | sem número | Usar 2 |
| Status HTTP de `authorization_pending` | 403 | não fixa | RP deve decidir pelo campo `error`, não pelo status |
| Gatilho do poll | Só após `AUTHORISED` | Guia igual; a jornada §5.4 manda fazer poll no `/token` respeitando `interval` | Seguir PRD e guia |
| Caminho do endpoint | `/bc-authorize`, também `/backchannel` | `/bc-authorize`, também `/bc-authorise` | Ler do discovery |
| Escopo | - | exemplos com `consents:urn:...` | Normativo é `consent:` (FAPI-BR 2.2.1 §7.1) |

O exemplo de CIBA do guia do usuário de 2023 (`user_code`, `id_token_hint`, `binding_message`) contraria o perfil atual.
