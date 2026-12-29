# CIBA-BR: perfil de segurança

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
- Perfil: `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-open-financ/pt-open-finance-brasil-client-initiated-back.md` (**2.1.0-beta2**, 2026-08-28)
- Guia de implementação: `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-guia-de-imp/guia-de-implementacao-ciba-openid-provider-r.md` (1.0.0-beta2)
- Jornada de dados: `conhecimento/docs/seg/ciba-br-v2.1.0-beta2-guia-de-imp/jornada-de-dados-do-cliente-com-ciba-v1.0.0.md` (1.0.0-beta2)
- PRD de dados: `conhecimento/docs/dc/documentacao-negocial/requisito-do-produto-prd-ciba.md` (2026-11-26)

O informe de 26/11/2026 publica o CIBA v2.1.0 e o de 18/12/2026 traz orientações de certificação (`conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`). O texto 2.1.0 estável **não está na base**: avise isso ao responder. O CIBA-Core e o FAPI-CIBA da OIDF também não estão.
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

Em **dados cadastrais e transacionais**, o RP não deve enviar `binding_message`: o contexto vem do consentimento (`conhecimento/docs/seg/ciba-br-v2.1.0-beta2-guia-de-imp/jornada-de-dados-do-cliente-com-ciba-v1.0.0.md` §4.4).

Discovery: `backchannel_authentication_endpoint`, `backchannel_token_delivery_modes_supported: ["ping"]` e o grant `urn:openid:params:grant-type:ciba`.

## Cliente (receptora)
- Registro: `backchannel_token_delivery_mode: ping`, `backchannel_client_notification_endpoint` (com mTLS) e `backchannel_authentication_request_signing_alg`.
- Requisição: JWT assinado, com mTLS e `private_key_jwt`.
- `expires_in` devolvido pelo AS é a fonte de verdade (§6.3.7).
- Tratar PING repetido como idempotente (§6.3.4).
- Não usar poll como fluxo principal (§6.3.4.1).

## Endpoint de callback do RP (guia §4.6)
Na jornada (§4.7.2), o AS envia `Authorization: Bearer <client_notification_token>` e o corpo com `auth_req_id`. O PRD descreve outro formato: ver "Divergências entre documentos".

| Resposta | Quando | Efeito |
|---|---|---|
| 2xx (204 na jornada e no PRD) | Aceitou e enfileirou | Fim |
| 4xx | Contrato, segurança ou correlação inválidos em definitivo | Sem expectativa de retentativa |
| 429 | Pressão de volume; `Retry-After` opcional | Retentar depois |
| 5xx ou 408 | Falha transitória | Retentar |
| 3xx | **Nunca** | Trocar o endpoint via DCM |

Antes de responder, o RP deve "realizar todas as validações de segurança especificadas em FAPI-CIBA de forma síncrona", por exemplo TLS/mTLS, integridade e autenticidade, `client_notification_token` e formato. Depois de responder, executa de forma assíncrona as validações de negócio adicionais e a chamada ao `/token`. SLA de resposta: 1000 ms, "considerando apenas validações síncronas essenciais" (guia §4.6.1).

## Fallback por poll
1. Só quando "houver suspeita ou evidência de falha na entrega da notificação de ping" ou quando ela não chegar "dentro de um prazo operacionalmente adequado em relação ao valor de `expires_in`" (perfil §6.3.4.1). A nota do §6.2.2 inclui também "cenários de degradação técnica temporária".
2. Consultar primeiro `GET /consents/{consentId}`; chamar `/token` quando virar `AUTHORISED` (guia §4.7 e PRD §3.4.2). A jornada §5.4 difere: ver a tabela de divergências.
3. Respeitar `interval`; parar em `expires_in`.
4. Exemplo da jornada: `expires_in` 86400 e `interval` 600.

Negação e expiração: a jornada §5.4 diz que o `/token` "pode retornar erro `access_denied`" e "retornará `expired_token`"; o PRD §3.3 associa o consentimento `REJECTED` a "access_denied ou expired_token". No motor, o teste da jornada otimizada espera o consentimento `REJECTED` e depois 400 com `access_denied` no `/token` (`conhecimento/motor/planos/cs-ciba-1c3246.md`).

## Erros
| Onde | Código | O que a fonte diz |
|---|---|---|
| Requisição backchannel | 400 `invalid_login_hint` | Valor inválido, que o AS não interpreta ou que não se associa a consentimento ou vínculo "válido e ativo no contexto daquele Cliente" (perfil §6.2.3) |
| | `invalid_request` | "request object malformado, assinatura inválida, parâmetros inconsistentes" (guia §4.3.4); requisição com `user_code` (perfil §6.2.4) |
| | `invalid_scope` | "scope incompatível com o consentimento/contexto" (guia §4.3.4) |
| | `unauthorized_client` | "falha de autenticação/autorização" (guia §4.3.4) |
| /token | `authorization_pending` | Usuário ainda não decidiu; continuar aguardando PING ou fazer polling respeitando `interval` e `expires_in` (guia §4.8.2) |
| | `slow_down` | "se a Receptora fizer polling rápido demais" (PRD §3.4.2) |
| | `access_denied` | Encerrar; não reutilizar o `auth_req_id` |
| | `expired_token` | Encerrar; se necessário, recomeçar com novo contexto/consentimento |
| DCR/DCM | 400 `invalid_client_metadata` | Requisição com `backchannel_user_code_parameter: true` (perfil §6.2.4) |

## Divergências entre documentos
| Tema | PRD (2026-11-26) | Guia/jornada beta2 (2026-08-28) |
|---|---|---|
| Formato do PING | "HTTPS POST assinada via JWS" (§2.1 e §3.4.2) | `Authorization: Bearer` com o `client_notification_token` e corpo com `auth_req_id`; não cita JWS no PING (jornada §4.7.2) |
| Timeout do PING | "Timeout de ping notification": 5 segundos (§6.2) | "OP e RP devem configurar timeout de conexão HTTP em 10 segundos" (guia §4.6.1) |
| Retentativas | "por até 2 vezes conforme documentação de segurança" (§3.4.1) | Guia §4.6.1 cita "retentativas do OP", sem número. O perfil §6.2.8 exige "mecanismos de retentativa", sem número |
| Status HTTP de `authorization_pending` | "HTTP 403 com erro `authorization_pending`" (§3.4.2) | Guia §4.8.2 descreve o erro, sem status HTTP |
| Gatilho do poll | "o polling no `/token` só deve ser iniciado quando o status do consentimento mudar de `AWAITING_AUTHORISATION` para `AUTHORISED`" (§3.4.2) | Guia §4.7: "deve prioritariamente verificar mudanças de estado na API de consentimento" e chamar o `/token` ao detectar `AUTHORISED`. Jornada §5.4: sem PING no prazo, "deve fazer polling no `/token` respeitando o `interval`" |
| Caminho do endpoint | `/bc-authorize`; `/backchannel` no RNF-01 | `/bc-authorize` na jornada; `/bc-authorise` no guia |

O guia (§1.5) diz que, em divergência entre ele e as especificações oficiais (CIBA-BR, CIBA-Core, FAPI-CIBA e OFB-FAPI-BR), "prevalecem sempre as especificações oficiais". Entre o PRD e o guia ou a jornada, a base não diz qual prevalece.

Outras fontes sobre o formato do PING:
- Perfil 2.1.0-beta2 (2026-08-28), §6.3.4: o cliente deve validar "a autenticidade da origem, a integridade da mensagem e a associação correta ao `auth_req_id`". Não cita JWS nem bearer para o PING.
- Motor (coleta de 2026-12-28): o teste valida "that the Authorization header carries the client_notification_token as a bearer token". O resumo do teste não cita JWS no PING (`conhecimento/motor/planos/cs-ciba-1c3246.md`).

Outros pontos:
- Caminho do endpoint: o RP extrai o `backchannel_authentication_endpoint` do discovery do OP (guia §2.1).
- Escopo: a FAPI-BR 2.2.1 (2026-07-29, §7.1) define a string "consent" seguida de ":"; os exemplos da jornada (2026-08-28, §4.4) usam `consents:urn:...`. A jornada "não substitui as especificações técnicas oficiais" (§1.2).

O exemplo de CIBA do guia do usuário de 2023 (A.4) usa `user_code`, `id_token_hint` e `binding_message`. O perfil 2.1.0-beta2 não aceita `user_code` (§6.2.4), permite aceitar `binding_message` como opcional (§6.2.5) e não cita `id_token_hint`.
