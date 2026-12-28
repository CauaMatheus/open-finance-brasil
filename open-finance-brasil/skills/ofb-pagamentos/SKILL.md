---
name: ofb-pagamentos
description: "Iniciação de Pagamentos Pix do Open Finance Brasil, API payments 5.0.0, e Webhook 1.3.0. Use para POST /consents e /pix/payments de pagamento, PATCH de cancelamento, Pix imediato, agendado e agendamento recorrente (schedule), QR Code (QRES, QRDN, APES, APDN, payloadJWS, COB/COBV), Pix Saque/Troco (WITHDRAW, CHANGE), endToEndId, x-idempotency-key, assinatura JWS do payload (BAD_SIGNATURE, jti), polling, fuso, múltiplas alçadas (PARTIALLY_ACCEPTED), estados RCVD/PDNG/SCHD/ACSC/RJCT, rejectionReason, erros 422 (DETALHE_PAGAMENTO_INVALIDO, PAGAMENTO_DIVERGENTE_CONSENTIMENTO), convivência v4/v5 e notificações webhook (retentativas, webhook_uris). NÃO usar para Pix Automático e Transferências Inteligentes (ofb-pagamentos-automaticos), vínculo de dispositivo/FIDO (ofb-jsr), consentimento de compartilhamento de dados (ofb-consentimento) ou FAPI, certificados e DCR (ofb-seguranca)."
---

# Iniciação de Pagamentos (payments) e Webhook

## 1. Versões

| API | Versão na base | Ficha técnica | Página |
|---|---|---|---|
| payments | 5.0.0 | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/payments-5.0.0.md` | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/_index.md` (2026-05-05) |
| webhook | 1.3.0 | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/webhook-1.3.0.md` | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/_index.md` (2026-01-12) |

Vigência: a API Pagamentos v5.0.0 teve go live informado em 20/05/2026 e "Encerramento do período de convivência da API Pagamentos" informado em 19/08/2026 (`${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md`). O corpo dos informes não está na base: a data exata de desligamento da v4.0.1 **não é definida pela base**.

Siglas de fonte usadas abaixo:

| Sigla | Arquivo |
|---|---|
| FICHA | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/payments-5.0.0.md` |
| ESTADOS | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/maquina-de-estados-v5.0.0-sv-pagamentos.md` |
| DICT | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/validacao-de-informacoes-no-dict-v5.0.0-sv-pagamentos.md` |
| CONVIV | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/adaptacoes-para-consultas-de-recursos-na-api-pagamentos-entre-versoes.md` |
| QR | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-guias-de-implement/liquidacao-de-qr-codes-via-api-pagamentos.md` |
| ASSIN | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-conteudo-comum-ent/sv-como-assinar-o-payload.md` |
| IDEMP | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-conteudo-comum-ent/sv-idempotencia.md` |
| POLL | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-conteudo-comum-ent/sv-recomendacao-uso-de-polling-e-controle-de-acesso.md` |
| DATAS | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-conteudo-comum-ent/sv-convencoes-de-formatacao-e-fuso-horario-de-campos-de-data-e-hora.md` |
| WHPAG | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/endpoints-suportados-webhook-v1.3.0/pagamentos-webhook-v1.3.0.md` |

Referências desta skill:
- `references/campos-e-erros.md`: campos do consentimento e do pagamento, todos os 422 e `rejectionReason`, prioridade.
- `references/qr-codes.md`: QRES, QRDN, NFC, COB, COBV, Saque e Troco.
- `references/webhook.md`: endpoints, eventos, retentativas e registro.

## 2. Regras essenciais

### Endpoints e tokens (FICHA)

Base: `/open-banking/payments/v5`.

| Operação | Token |
|---|---|
| POST `/consents`, GET `/consents/{consentId}` | client_credentials, scope `payments` |
| POST `/pix/payments` | authorization_code (`openid`, `consent:consentId`, `payments`); em JSR, `openid`, `enrollment:enrollmentId`, `payments`, `nrp-consents` |
| GET e PATCH `/pix/payments/{paymentId}` | client_credentials, scope `payments` |
| GET e PATCH `/consents/{consentId}/pix/payments` | client_credentials, scope `payments` |

### Assinatura (ASSIN)

- Corpo `application/jwt`, JWS assinado com `PS256`; header com `alg`, `kid`, `typ` = `JWT`.
- Claims: `aud`, `iss`, `jti`, `iat`. Na requisição, `aud` é o endpoint acionado; na resposta, o `organisationId` do cliente. `iss` é o `organisationId` do emissor.
- `iat` em GMT+0, tolerância de +/- 60 segundos. `jti` é UUID v4, único por clientId em 86.400 segundos; reuso leva a 403.
- Falha de assinatura: 400 `BAD_SIGNATURE`.
- `jti` não é chave de idempotência: gerar novo `jti` a cada requisição, inclusive no replay (`${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-conteudo-comum-ent/sv-assinatura-de-mensagem-vs-idempotencia.md`).

### Idempotência (IDEMP)

| Situação | Resultado |
|---|---|
| Mesma `x-idempotency-key` e mesmo `data` | Mesmo recurso, com status atual, HTTP 201 |
| Mesma chave, `data` diferente | 422 `ERRO_IDEMPOTENCIA` |
| Mesma chave, `iss` que não é da organização do clientId | 403 |

- Guardar a chave por 24 horas. No pagamento ela é registrada em 201 ou 422; no consentimento, só em 201.
- Assinatura e claims são validados antes da idempotência. O escopo da chave é por endpoint.
- Não usar replay para consultar status: usar GET.

### Datas (DATAS e FICHA)

- Campo de data: `AAAA-MM-DD`, horário de Brasília. Campo de data-hora: RFC3339 em UTC, com `Z`.
- O horário do `endToEndId` é UTC, com tolerância de 12 horas para passado ou futuro. Em agendamento: data agendada e 15:00 UTC.

### Agendamento (FICHA)

- `payment.date` (imediato) e `payment.schedule` (agendado) são mutuamente exclusivos.
- `single`: no mínimo D+1, no máximo 2 anos. Recorrente: até 60 pagamentos e 2 anos.
- `schedule` diferente de `single` só aceita `MANU`, `DICT` ou `QRES`.
- O POST `/pix/payments` leva todos os pagamentos em um único array `data`. Em até 60 minutos, ou todos vão para `SCHD`, ou todos para `RJCT` com `FALHA_AGENDAMENTO_PAGAMENTOS`; o consentimento vai para `CONSUMED`.
- Dia 29, 30 ou 31 inexistente no mês: o `endToEndId` leva o dia seguinte.
- Antes de liquidar um agendado, a detentora reconsulta o DICT. Divergência: não envia, e todos os pagamentos do consentimento vão para `RJCT` com `CHAVE_PIX_DIVERGENTE_AGENDAMENTO_LIQUIDACAO`.

### Cancelamento (FICHA)

| | PATCH `/pix/payments/{paymentId}` | PATCH `/consents/{consentId}/pix/payments` |
|---|---|---|
| Alcança | `SCHD` ou `PDNG` | Só `SCHD` (todos os do consentimento) |
| Prazo para `SCHD` | 23:59 (Brasília) do dia anterior | 22:00 (Brasília) do dia anterior |
| Sucesso | 200 | 202, efetivado em até 60 minutos |
| Não cancelável | 422 `PAGAMENTO_NAO_PERMITE_CANCELAMENTO` | idem, quando nenhum é cancelável |

### Múltiplas alçadas (FICHA)

- O consentimento fica em `PARTIALLY_ACCEPTED` até a última aprovação. Imediato: até 23:59 (Brasília) da data da solicitação. Agendado: até D-1 da primeira liquidação. Passou, rejeitar.
- POST `/pix/payments` nesse estado: 422 `CONSENTIMENTO_PENDENTE_AUTORIZACAO`, que "Não consome nem invalida o consentimento".
- Saque e Troco não admitem múltiplas alçadas: `REJECTED` com `PERMISSAO_INSUFICIENTE`.

### Convivência 4.0.1 e 5.0.0 (CONVIV)

- Consentimento e pagamento têm de ser da mesma versão; senão, 422 `PAGAMENTO_DIVERGENTE_CONSENTIMENTO`.
- Recurso antigo é consultável na v5, com campos novos derivados. Recurso criado na v5 e consultado na v4.0.1: 400.

### Requisitos não funcionais

Endpoints de pagamentos: SLA de 1500 ms, timeout de 15 s, 300 TPS (`${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/requisitos-nao-funcionais/referencia.md`). A tabela não lista `/consents/{consentId}/pix/payments` nem webhook: para eles a base não define.

## 3. Fluxos e máquinas de estado

Fluxo: POST `/consents` (201) -> autenticação e autorização na detentora -> POST `/pix/payments` (201) -> GET ou webhook até status terminal.

### Consentimento (ESTADOS)

| De | Para | Quando |
|---|---|---|
| (criação) | `AWAITING_AUTHORISATION` | 201; expira em 5 minutos |
| `AWAITING_AUTHORISATION` | `AUTHORISED` | Autorizado por todos |
| `AWAITING_AUTHORISATION` | `PARTIALLY_ACCEPTED` | Falta aprovador |
| `AWAITING_AUTHORISATION` | `REJECTED` | Recusa, falha ou `TEMPO_EXPIRADO_AUTORIZACAO` |
| `PARTIALLY_ACCEPTED` | `AUTHORISED` ou `REJECTED` | Última aprovação, recusa ou prazo |
| `AUTHORISED` | `CONSUMED` | POST de pagamento respondeu 201 ou 422 |
| `AUTHORISED` | `REJECTED` | 60 minutos sem consumo: `TEMPO_EXPIRADO_CONSUMO` |

Outros códigos HTTP no POST de pagamento mantêm `AUTHORISED`. `CONSUMED` e `REJECTED` são finais.

### Pagamento (ESTADOS)

| De | Para |
|---|---|
| `RCVD` | `ACCP`, `PDNG`, `SCHD`, `RJCT` |
| `PDNG` (retido para análise) | `ACCP`, `RJCT`, `CANC` |
| `SCHD` (agendado) | `ACCP`, `RJCT`, `CANC` |
| `ACCP` | `ACPD`, `RJCT` |
| `ACPD` | `ACSC`, `RJCT` |

Terminais: `ACSC`, `RJCT`, `CANC`. `PDNG` não se aplica a contas de mesma titularidade.

## 4. Erros e quando retornar

Lista completa em `references/campos-e-erros.md`. Os mais confundidos:

| Situação | Retorno |
|---|---|
| Certificado inválido / token inválido | 401 |
| Claims `aud`, `iss`, `iat`, `jti` inválidos | 403 |
| `x-fapi-interaction-id` ausente | 400 (a detentora gera um e o devolve) |
| Campo obrigatório ausente / fora do formato | 422 `PARAMETRO_NAO_INFORMADO` / `PARAMETRO_INVALIDO` |
| Regra de negócio violada sem código próprio | 422 `DETALHE_PAGAMENTO_INVALIDO` |
| `purpose` incompatível | 422 `PROPOSITO_INVALIDO` (só POST `/consents`) |
| Pagamento diferente do consentido | 422 `PAGAMENTO_DIVERGENTE_CONSENTIMENTO` |
| Consentimento em `CONSUMED` ou `REJECTED` | 422 `CONSENTIMENTO_INVALIDO` |
| Dado diverge do DICT, validação síncrona | 422 `DETALHE_PAGAMENTO_INVALIDO`; consentimento `CONSUMED`; pagamento não criado |
| Dado diverge do DICT, validação assíncrona | 201 `RCVD`; depois `RJCT` com `DETALHE_PAGAMENTO_INVALIDO` |
| Suspeita de fraude | `NAO_INFORMADO` |
| SPI recusou | `PAGAMENTO_RECUSADO_SPI`, com o código da PACS.002 no `detail` |

Fontes: FICHA, DICT. A FICHA diz que os tipos de validação listados não determinam a ordem de execução.

## 5. Armadilhas

1. **Validar chave Pix no POST `/consents`.** Não: nesse momento não se consulta o DICT, não se valida o usuário e não se devolve informação do cliente (FICHA).
2. **422 no pagamento consome o consentimento**; é preciso novo consentimento para tentar de novo. Exceção: `CONSENTIMENTO_PENDENTE_AUTORIZACAO` (ESTADOS, FICHA).
3. **PDNG no cancelamento em lote.** A FICHA se contradiz: um trecho geral cita `PDNG` e `SCHD`; a descrição do endpoint diz que `PDNG` não é passível de cancelamento ali. Seguir a do endpoint, mais específica.
4. **Agendamento recorrente com APES.** O guia QR (2026-06-01) lista `RECURRENT_SCHEDULED` para `APES`, mas ele mesmo e a FICHA restringem a `MANU`, `DICT` e `QRES`. Seguir a restrição.
5. **Diagrama v5 desatualizado.** `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/diagrama-de-sequencia-v5.0.0-sv-pagamentos.md` ainda diz que Saque/Troco e agendamento de QR com vencimento não são ofertados. Prevalecem `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/escopo-da-api-de-pagamentos-v5.0.0-sv-pagamentos.md`, a FICHA e o guia QR.
6. **`agendamento-recorrente.md` é de 2023**, escrito para a v4.0.0-beta. Exemplos JSON e prazo de cancelamento estão superados pela FICHA.
7. **`SALDO_INSUFICIENTE` em agendado** só na liquidação, nunca no consentimento (FICHA).
8. **`paymentId` é diferente de `endToEndId`** (FICHA).
9. **`FALHA_INFRAESTRUTURA` e `CONTAS_ORIGEM_DESTINO_IGUAIS` no pagamento** existem só por retrocompatibilidade; usar os códigos específicos (FICHA).
10. **Cancelamento que exige mais de um autorizador**: 422 `PAGAMENTO_NAO_PERMITE_CANCELAMENTO`, orientando fazer direto na detentora. A fonte é um problema conhecido da v2 (2023-07-13); a base não confirma a regra para a v5 (`${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/problemas-conhecidos-das-especificacoes/problemas-conhecidos-fase-3/v2.0.0-problemas-conhecidos.md`).
11. **Webhook não traz o status**: só avisa. A iniciadora deve consultar o recurso (WHPAG).

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Campo, enum, header, schema | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/payments-5.0.0.md`; YAML em `${CLAUDE_PLUGIN_ROOT}/conhecimento/openapi/payments/5.0.0.yaml` |
| O que mudou da v4.0.1 | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/changelog-sv-pagamentos-v5.0.0-v4.0.1.md` |
| Escopo, Saque e Troco | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos/v5.0.0-sv-pagamentos/informacoes-gerais-sv-pagamentos-v5.0.0/escopo-da-api-de-pagamentos-v5.0.0-sv-pagamentos.md` |
| Estados | ESTADOS |
| Validação DICT | DICT |
| Recursos entre versões | CONVIV |
| QR Codes | QR |
| Agendamento recorrente (histórico conceitual) | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-guias-de-implement/agendamento-recorrente.md` |
| Assinatura, idempotência, polling, datas | ASSIN, IDEMP, POLL, DATAS |
| Webhook | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/webhook-1.3.0.md` e `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/_index.md` |
| Telas e textos da jornada | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/diretrizes-tecnicas-e-operacionais/v.26.00.00-guia-de-experiencia-do-usuario/v.26.00.00-pagamentos/_index.md` (skill ofb-experiencia-usuario) |
| Requisitos de detentora em produção | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-onboarding/onboarding-de-detentores-de-conta.md` |
| Informes e datas | `${CLAUDE_PLUGIN_ROOT}/conhecimento/docs/comunicados-eventos-tecnicos/repositorio-de-informes.md` |

## 7. Como buscar

```bash
python3 "${CLAUDE_PLUGIN_ROOT}/scripts/buscar.py" "cancelamento pagamento agendado" -n 8
python3 "${CLAUDE_PLUGIN_ROOT}/scripts/buscar.py" "endToEndId" --em v5.0.0-sv-pagamentos
python3 "${CLAUDE_PLUGIN_ROOT}/scripts/buscar.py" "rejectionReason" --spec
grep -n "QRCODE_INVALIDO" "${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/payments-5.0.0.md"
```

Usar `--tudo` só para comparar com versões históricas, e dizer que são históricas.
