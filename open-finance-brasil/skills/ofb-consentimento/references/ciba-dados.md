# CIBA no compartilhamento de dados: regras de negócio

Caminhos relativos à raiz do plugin. Fontes: `conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-regras-de-negocios-para-ciba-no-compartilh/documentacao-negocial/requisito-do-produto-prd-ciba.md` e `conhecimento/docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-api-consentimento/documentacao-negocial-api-de-consentimento/documento-de-requisito-do-produto-prd-api-de-consentimento-v3.4.0.md` (2026-11-26). Protocolo, erros e callback: skill `ofb-seguranca`, `references/ciba-perfil.md`.

## Obrigatoriedade (PRD CIBA §3.2)
| Perfil | CIBA |
|---|---|
| Transmissora | **Obrigatório**, coexistindo com o hybrid flow |
| Receptora (PF ou PJ) | Opcional; mas a seleção de várias instituições (até 5) **só** por CIBA |

O PRD não traz a data de início. O informe de 6/11/2026 cita a postergação do marco de 100% e o de 18/12/2026 trata de "pré-piloto" (`conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`): não afirme que já vale em produção. O FAQ que diz "opcional" é de 2023.

## Papéis
| Papel | Onde | PF | PJ |
|---|---|---|---|
| Operador Solicitante | Receptora | mesma pessoa | pode ser distinto |
| Operador Aprovador | Transmissora | mesma pessoa | pode ser distinto |
| Operador de Dados | Transmissora | mesma pessoa | pode ser distinto (múltiplas alçadas) |

A separação de papéis só vale no CIBA, não no hybrid flow (PRD Consentimento §3.1.1.3).

## Antes de disparar
1. **Identificação qualificada** do cliente pela receptora (RNF-03). CPF/CNPJ isolado ou dados cadastrais não bastam.
2. **Vedado usar CIBA no onboarding**, inclusive como fallback.
3. PJ: enviar `loggedUser.name` já no `POST /consents`. Envie-o também quando houver intenção de fallback para CIBA, porque o consentimento será o mesmo.

## Estados combinados (§3.3)
| Etapa | Consentimento | CIBA |
|---|---|---|
| POST /consents | `AWAITING_AUTHORISATION` | - |
| /bc-authorize | `AWAITING_AUTHORISATION` | `auth_req_id` emitido |
| Notificado, sem resposta | `AWAITING_AUTHORISATION` | `authorization_pending` |
| Aprovado | `AUTHORISED` | tokens em /token |
| Rejeitado ou expirado | `REJECTED` | `access_denied` ou `expired_token` |

## Prazos
| Item | Valor |
|---|---|
| Vida do `auth_req_id` e prazo de autorização | 24 horas |
| Notificar aprovador PF, PJ sócio único ou MEI | até 20s, em 95% das chamadas mensais |
| Notificar aprovador, demais PJ | até 60s, em 95% das chamadas mensais |
| PING após a decisão | até 5 segundos |
| Reenvio do PING | até 2 vezes |
| Notificar recursos pendentes | até 5 minutos após aprovar o consentimento |
| Guarda de logs das transações CIBA | pelo menos 5 anos |

## Fallback do hybrid flow para CIBA
1. Gatilhos (PRD Consentimento §3.1.2): `request_uri` expirado (o PRD cita 10 minutos; a FAPI-BR fixa só o mínimo de 120 segundos), abandono ou outra falha.
2. Conferir se o consentimento segue em `AWAITING_AUTHORISATION` e dentro do prazo.
3. Chamar o backchannel com `login_hint` = **mesmo** consentId.
4. Avisar o usuário da mudança.
5. Se já estiver `REJECTED`, novo consentimento exige anuência do usuário.

## Obrigações da transmissora
- Área de "Aprovações Pendentes" no canal digital (RF-09): o cliente conclui sem depender do push.
- Mostrar escopo, vigência, dados e solicitante; permitir aprovar ou rejeitar ali (RF-04).
- CIBA PJ sem `businessEntity` ou `name`: consentimento `REJECTED` com `CONSENT_MISSING_INFORMATION`.
- Sócio único: sem poderes ou etapas extras.

Renovação de consentimento com CIBA: `references/renovacao-revogacao.md`. Métricas de CIBA na PCM: skill `ofb-pcm-mqd`.
