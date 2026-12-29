---
name: ofb-jsr
description: "Jornada sem Redirecionamento (JSR) e vínculo de dispositivo do Open Finance Brasil, API enrollments 2.3.0, com FIDO2/passkey, e Jornada Otimizada v1.0. Use para /enrollments, risk-signals, fido-registration-options, fido-registration, fido-sign-options, /consents/{consentId}/authorise e /recurring-consents/{recurringConsentId}/authorise, enrollmentId, nrp-consents, FIDO_FLOW, Pix por aproximação (x-bcb-nfc), sinais de risco, transactionLimit e dailyLimit do vínculo, origin e rp, erros ORIGEM_FIDO_INVALIDA, RP_INVALIDA, STATUS_VINCULO_INVALIDO, FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA, CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO, journey.linkId. NÃO usar para o pagamento em si, 422 de /pix/payments ou webhook (ofb-pagamentos), Pix Automático (ofb-pagamentos-automaticos), FAPI/CIBA/DCR (ofb-seguranca) ou permissions de dados (ofb-consentimento)."
---

# Jornada sem Redirecionamento (enrollments) e Jornada Otimizada

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

## 1. Versões

| API ou documento | Versão na base | Ficha técnica | Página |
|---|---|---|---|
| enrollments (vínculo de dispositivo) | 2.3.0 | `conhecimento/specs/enrollments-2.3.0.md` | `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/_index.md` (2026-09-24) |
| Jornada Otimizada | v1.0 | Não tem API própria | `conhecimento/docs/apis/jornada-otimizada/orientacoes-gerais-jo-jornada-otimizada-v1.0.md` (2025-09-15) |

- A 2.3.0 foi publicada em 24/09/2026 (`conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`). Em relação à 2.2.0, mudam só descrições (`conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/changelog-sv-vinculo-de-dispositivo-v2.3.0-v.md`).
- Detentoras: "A publicação da API Vínculo de dispositivo será obrigatória a partir de fev/2026" (`conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-detentores-de-conta.md`).
- Jornada Otimizada: oferta ao público em geral a partir de 22/06/2026 (`conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-otimizada-diretrizes-gerai.md`).

| Sigla | Arquivo |
|---|---|
| FICHA | `conhecimento/specs/enrollments-2.3.0.md` |
| ESTADOS | `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/maquina-de-estados-v2.3.0-sv-vinculo-de-disp.md` |
| DIAG | `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/diagrama-de-sequencia-v2.3.0-sv-vinculo-de-d.md` |
| EDICAO | `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/edicao-do-vinculo-de-dispositivo-v2.3.0-sv-v.md` |
| FAQ | `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/faq-jsr-v2.3.0-sv-vinculo-de-dispositivo.md` |

Referências desta skill:
- `references/endpoints-fido-e-erros.md`: cada endpoint, FIDO, 422, motivos de rejeição e revogação.
- `references/sinais-e-limites.md`: sinais de risco, limites e edição do vínculo.
- `references/jornada-otimizada.md`: dados combinados com TI ou vínculo.

## 2. Regras essenciais

### Endpoints e tokens (FICHA)

Base: `/open-banking/enrollments/v2`. `x-idempotency-key` é obrigatório nos POST e no PATCH, até 40 caracteres.

| Operação | Token |
|---|---|
| POST `/enrollments`; GET e PATCH `/enrollments/{enrollmentId}` | client_credentials |
| POST `/enrollments/{enrollmentId}/risk-signals` | client_credentials |
| POST `/enrollments/{enrollmentId}/fido-sign-options` | client_credentials |
| POST `/enrollments/{enrollmentId}/fido-registration-options` e `/fido-registration` | authorization_code (`openid`, `enrollment:enrollmentId`, `payments` e/ou `recurring-payments`) |
| POST `/consents/{consentId}/authorise` e `/recurring-consents/{recurringConsentId}/authorise` | authorization_code (idem) |

### Permissões do vínculo (FICHA)

- `PAYMENTS_INITIATE`: pagamentos da API payments.
- `RECURRING_PAYMENTS_INITIATE`: "iniciação de Pix Automático sem redirecionamento" (2.3.0, 24/09/2026). Já as orientações gerais da Jornada Otimizada (15/09/2025) listam a jornada "Vínculo de dispositivo e Transferências Inteligentes com JSR". A base não diz qual prevalece.

### FIDO (FICHA)

- `rp` é o CN do certificado de transporte da iniciadora; `rp.name` é o `software_client_name`.
- Registro: um único challenge por `enrollmentId`. Assinatura: challenge novo a cada chamada.
- `user.id`: UUID em base64url, até 64 bytes, sem reutilização entre vínculos.
- Validar `origin` contra `software_origin_uris`. Se `crossOrigin` for true, validar também `topOrigin`. Falha ou ausência: `ORIGEM_FIDO_INVALIDA`. Mudar as origens exige DCM.

### Autorização do consentimento (FICHA)

- Leva `enrollmentId`, `riskSignals` e `fidoAssertion`.
- Sucesso: consentimento de `AWAITING_AUTHORISATION` para `AUTHORISED`, ou `PARTIALLY_ACCEPTED` com múltiplas alçadas (a JSR conta como primeiro aprovador, FAQ).
- Falha com 422: consentimento vai para `REJECTED`.
- Sem `debtorAccount` no consentimento, usar a conta do vínculo.
- `x-bcb-nfc` é obrigatório em transação NFC, só em `/consents/{consentId}/authorise`.

### Limites

- `transactionLimit` e `dailyLimit` são do vínculo, verificados na liquidação do pagamento, não na autorização (FICHA).
- Desde 01/10/2026 (IN BCB nº 746/2026, citada em FAQ): sem preenchimento prévio; o vínculo não pode ser impedido por valor acima do limite Pix; prevalece o limite mais restritivo; limite não preenchido significa sem limite adicional; vale também para vínculos antigos.

### Requisitos não funcionais

SLA de 1500 ms, timeout de 15 s, 300 TPS (`conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`).

## 3. Fluxos e máquina de estados

### Vínculo (ESTADOS)

| Estado | Prazo | Sai por |
|---|---|---|
| `AWAITING_RISK_SIGNALS` | 5 minutos | POST risk-signals com sucesso |
| `AWAITING_ACCOUNT_HOLDER_VALIDATION` | 15 minutos | Autenticação na detentora com redirecionamento |
| `AWAITING_ENROLLMENT` | 5 minutos | POST fido-registration com sucesso |
| `AUTHORISED` | Até `expirationDateTime`, se houver (FICHA); janela de 5 minutos citada em ESTADOS, abaixo | Revogação |
| `REJECTED` | Final | |
| `REVOKED` | Final; só a partir de `AUTHORISED` | |

Prazo vencido em qualquer dos três primeiros estados leva a `REJECTED`.

Para `AUTHORISED`, a mesma página tem dois textos:
- Seção AUTHORISED: "O usuário possui uma janela de 5 minutos para expiração após a vinculação da conta para concluir a autorização enviando suas credenciais a detentora, caso usuário não conclua a autorização, o estado deve ser alterado para REVOKED."
- Seção REJECTED: "Se o usuário não respeitar a janela máxima de tempo para conclusão de alguma etapa anteriormente citada, o enrollment deve ser enviado para o estado REJECTED."

A base não diz qual prevalece.

### Criar o vínculo (DIAG)

1. POST `/enrollments` -> 201 `AWAITING_RISK_SIGNALS`.
2. POST `risk-signals` -> 204.
3. Redirecionamento: usuário autentica na detentora e confirma conta e limites.
4. POST `fido-registration-options` -> 201 com o challenge.
5. Dispositivo cria a credencial; POST `fido-registration` -> 204 `AUTHORISED`.

### Pagar sem redirecionamento (DIAG)

1. POST `/consents` na API payments (ou `/recurring-consents`).
2. POST `fido-sign-options`, com `consentId` ou `recurringConsentId`.
3. Usuário faz o gesto.
4. POST `/token` com `grant_type=refresh_token` e `refresh_token = enrollment_refresh_token` -> `payment_access_token`.
5. POST `/consents/{consentId}/authorise` com o `payment_access_token` -> 204.
6. POST `/pix/payments` com o `payment_access_token`, `authorisationFlow` = `FIDO_FLOW` e `consentId`.

## 4. Erros e quando retornar

| Situação | Retorno |
|---|---|
| Permissão inválida no vínculo | 422 `PERMISSOES_INVALIDAS` |
| Conta inválida | 422 `CONTA_INVALIDA` |
| Chamada fora do estado esperado | 422 `STATUS_VINCULO_INVALIDO` |
| Faltou sinal obrigatório da plataforma | 422 `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA` |
| Segundo challenge de registro | 422 `MAXIMO_CHALLENGES_ATINGIDO` |
| `rp` não confere | 422 `RP_INVALIDA` |
| Origem não registrada | 422 `ORIGEM_FIDO_INVALIDA` |
| Consentimento fora de `AWAITING_AUTHORISATION` | 422 `STATUS_CONSENTIMENTO_INVALIDO` |
| Vínculo sem permissão para o tipo de consentimento | 422 `PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO` |
| Conta do consentimento diferente da do vínculo | 422 `CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO` |
| Operação negada por risco | 422 `RISCO` |
| PATCH incompatível com o estado | 422 `STATUS_INVALIDO` |

Fonte: FICHA. Em risk-signals e fido-registration, a falha também rejeita o vínculo.

## 5. Armadilhas

1. **`RP_ID_HASH_INVALIDO` ou `RP_INVALIDA`.** No 422 de fido-registration da 2.3.0 (24/09/2026), o enum tem o primeiro e a descrição fala do segundo. A base não diz qual prevalece. Em fido-registration-options e fido-sign-options é `RP_INVALIDA` (`conhecimento/openapi/enrollments/2.3.0.yaml`).
2. **Conta divergente.** FICHA (2.3.0, 24/09/2026) manda rejeitar o consentimento com `CONTA_NAO_PERMITE_PAGAMENTO`; a seção 5.3 de `conhecimento/specs/payments-5.0.0.md` (05/05/2026) diz que, em JSR, "os únicos motivos de rejeição cabíveis são" `TEMPO_EXPIRADO_AUTORIZACAO`, `TEMPO_EXPIRADO_CONSUMO` e `FALHA_INFRAESTRUTURA`. A base não diz qual prevalece.
3. **Limites do vínculo em Pix Automático.** Um trecho da FICHA diz que não são validados nem no ciclo de vida; outro, que valem para o pagamento inicial avulso. Nos dois, não valem para as recorrências.
4. **Duas respostas da FAQ (24/09/2026) sobre limite.** A do período de piloto diz que "todo vínculo realizado obrigatoriamente terá um limite". A que começa em "A partir de 1º de outubro de 2026" diz: "Caso o cliente não estabeleça um dos limites, deve ser considerado que não há limite adicional definido para o vínculo".
5. **Limite indefinido não é zero** (EDICAO).
6. **Editar o vínculo é só da detentora**: `transactionLimit`, `dailyLimit`, `expirationDateTime` (este, em vínculos criados a partir da 2.2.0). Toda edição gera webhook (EDICAO).
7. **Revogar o vínculo não cancela agendados** (FAQ).
8. **Sinal opcional ausente**: não é erro de schema, mas a detentora pode negar por risco (FAQ).
9. **Máquina de estados de pagamentos**: as páginas de JSR ainda apontam para a v4.0.0, histórica. Usar a skill ofb-pagamentos.
10. **Piloto da JSR 2.2.0.** A página (04/05/2026) diz que ele "está previsto para ocorrer entre 06/02/2026 e 21/04/2026".

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Campo, enum, schema | `conhecimento/specs/enrollments-2.3.0.md`; YAML em `conhecimento/openapi/enrollments/2.3.0.yaml` |
| Estados e prazos | ESTADOS |
| Sequência completa | DIAG |
| Edição do vínculo | EDICAO |
| Dúvidas, certificação, limites | FAQ |
| Informações técnicas | `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/informacoes-tecnicas-sv-vinculo-de-dispositi.md` |
| Webhook do vínculo | `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-sem-redirecionamento-webhook-v1.3.md` |
| Telas e textos | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/_index.md` (skill ofb-experiencia-usuario) |
| Jornada Otimizada: regras gerais | `conhecimento/docs/apis/jornada-otimizada/orientacoes-gerais-jo-jornada-otimizada-v1.0.md` |
| Jornada Otimizada com TI | `conhecimento/docs/apis/jornada-otimizada/transferencias-inteligentes-jo-jornada-otimi.md` |
| Jornada Otimizada com vínculo | `conhecimento/docs/apis/jornada-otimizada/jornada-sem-redirecionamento-jo-jornada-otim.md` |
| Piloto da JSR | `conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-sem-redirecionamento-jsr-2.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "vínculo de dispositivo limite" -n 8
python3 "<raiz>/scripts/buscar.py" "challenge FIDO" --em v2.3.0-sv-vinculo-de-dispositivo
python3 "<raiz>/scripts/buscar.py" "fidoAssertion" --spec
grep -n "ORIGEM_FIDO_INVALIDA" "conhecimento/specs/enrollments-2.3.0.md"
```
