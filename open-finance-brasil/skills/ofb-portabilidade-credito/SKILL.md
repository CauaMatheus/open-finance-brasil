---
name: ofb-portabilidade-credito
description: "Portabilidade de crédito no Open Finance Brasil: crédito pessoal sem consignação (API credit-portability 1.1.0) e consignado federal/SIAPE (payroll-credit-portability 1.0.0-RC.1). Use para implementar, revisar ou depurar proponente ou credora: /portabilities, /portability-eligibility, /account-data, /payment, /cancel, /request-discharge, /registering-entity; estados RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, PAYMENT_ISSUE, AWAITING_CONTRACT_DISCHARGE; prazos em dias úteis, contraproposta e retenção, liquidação STR0052 e estorno STR0010, motivos de rejeição, erros 422 (PRAZO_ACIMA_LIMITE, SEM_EVIDENCIA_ASSINATURA, CONTRATO_NAO_ELEGIVEL), idempotência, JWS, cenários de teste, piloto e vigência. NÃO use para: API loans (ofb-dados-cliente), consentimento (ofb-consentimento), Pix, nem telas (ofb-experiencia-usuario)."
---

# Portabilidade de Crédito no Open Finance Brasil

Dois produtos, duas APIs, mesma espinha dorsal. **CP** = crédito pessoal sem consignação; **CF** = consignado federal. As siglas entre colchetes (`[ME-CP]`) são as fontes da seção 6.

Papéis: **proponente** (oferece o novo contrato, chama a API, liquida) e **credora** (detém o contrato original, expõe a API, atualiza a máquina de estados). Quem expõe todos os endpoints é a credora; a proponente descobre mudanças por consulta (GET), a base não define webhook para portabilidade.

## 1. Versões

| API | Versão | Situação segundo a base | Ficha | Página |
|---|---|---|---|---|
| credit-portability (CP) | 1.1.0 | Go live regulatório em **03/11/2026** [VIG-CP] | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/credit-portability-1.1.0.md` | [SW-CP] |
| payroll-credit-portability (CF) | 1.0.0-RC.1 | Publicada como *release candidate*; **cronograma suspenso**, sem data de obrigatoriedade [IDX-CF] | `${CLAUDE_PLUGIN_ROOT}/conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md` | [SW-CF] |

- CP: v1.0.0 rodou o piloto (03/11/2025 a 01/02/2026) e foi sucedida pela 1.1.0. Diferenças: `totalNumberOfInstallments` virou `totalNumberOfInstalments`, `installmentAmount` virou `instalmentAmount` (POST e GET) e a descrição de `isEligible` mudou para incluir contratos com garantia [CL-CP].
- CF: a suspensão visa a integração com a averbadora e será "retomado oportunamente" [IDX-CF]. Nunca diga que CF está em produção. Reconfira a página antes de afirmar datas.

## 2. Regras essenciais

**Participação** [PRD-CP]
1. Credora: obrigatória para S1, S2 e instituições com mais de 5 milhões de clientes, e para quem participa do compartilhamento de dados nas condições do PRD. Proponente: voluntária; quem quer ser proponente precisa atuar como credora [ONB-P].
2. Só pessoa física. Sem troca de modalidade no fluxo.

**Elegibilidade**
3. Consultar `GET /credit-operations/{contractId}/portability-eligibility` antes do pedido (authorization_code, escopo `loans`). `isEligible` fala das características do contrato; `status` (`DISPONIVEL`/`EM_ANDAMENTO`) fala da disponibilidade. São verificações independentes [FICHA-CP].
4. CP 1.1.0: contrato CADOC 3040 domínio 02, subdomínio 03, sem outro bloqueio, deve retornar `TRUE`, **com ou sem garantia**. A garantia não é transferida e o cliente deve ser informado disso [PRD-CP] [VIG-CP].

**Proposta**
5. Prazo igual ou inferior ao remanescente; valor não excede o saldo devedor; mesma periodicidade; pode haver carência; sem troco. Não há mais regra de teto para valor de parcela [PRD-CP §3.1.6].
6. Tela comparativa entre contrato original e nova proposta é obrigatória (lista de campos em `references/regras-e-prazos.md`).
7. O consentimento de dados deve ter validade de pelo menos 15 dias corridos após a solicitação; revogá-lo depois não cancela a portabilidade [PRD-CP].

**Contraproposta e retenção**
8. A credora tem até 3 dias úteis em PENDING. Pode ofertar por qualquer canal, mas o aceite **só vale no canal digital da credora** e até as 09:00 do 3º dia útil [ME-CP].

**Liquidação**
9. A proponente liquida por **STR0052 no mesmo dia** em que o pedido entra em ACCEPTED_SETTLEMENT_IN_PROGRESS, com os dados de `GET /portabilities/{portabilityId}/account-data` [ME-CP].
10. A ausência do `POST .../payment` não autoriza a credora a rejeitar: a STR identifica o pedido [FICHA-CP]. A credora confirma pelo STR, não pela notificação.
11. O contrato novo só é efetivado após PORTABILITY_COMPLETED [ME-CP].

**Transporte**
12. Corpo e respostas assinados (`application/jwt`, JWS PS256); erros 400/401 etc. em `application/json; charset=utf-8`. `x-fapi-interaction-id` obrigatório; `x-idempotency-key` obrigatório em `POST /portabilities` [FICHA-CP].
13. Dias úteis: CP exclui feriados **nacionais**; CF exclui feriados **bancários** [PRD-CP] [PRD-CF].
14. SLA de todos os endpoints CP: frequência Alta, 1500 ms, timeout 15 s, 300 TPS, sem limite mensal [RNF]. A tabela não tem linhas para CF: a base não define RNF do consignado ali.

## 3. Fluxo e máquina de estados

Fluxo: consentimento de dados + leitura do contrato na API Empréstimos -> elegibilidade -> proposta e assinatura -> `POST /portabilities` (202) -> polling de `GET /portabilities/{portabilityId}` -> account-data -> STR0052 -> `POST .../payment` (202) -> PORTABILITY_COMPLETED.

Só a **credora** muda o estado. Prazos: [ME-CP] e [ME-CF].

| De | Para | Gatilho | Prazo |
|---|---|---|---|
| (novo) | RECEIVED | POST aceito | imediato |
| RECEIVED | PENDING | automático | 00:00 do próximo dia útil |
| RECEIVED | CANCELLED | cliente cancela em qualquer dos canais | até virar PENDING |
| PENDING | REJECTED (`RETENCAO_DO_CLIENTE`) | aceite da contraproposta no canal digital da credora | até 09:00 do 3º dia útil |
| PENDING | CANCELLED | cliente cancela (credora ou proponente) | enquanto PENDING |
| PENDING | ACCEPTED_SETTLEMENT_IN_PROGRESS | sem retenção, ou antecipação pela credora | até 10:00 do 3º dia útil; mudança após 10:00 só vale no próximo dia útil |
| ACCEPTED_SETTLEMENT_IN_PROGRESS | ACCEPTED_SETTLEMENT_COMPLETED | STR0052 recebida | liquidação no mesmo dia; CF: estado muda "no próximo dia útil" |
| ACCEPTED_SETTLEMENT_IN_PROGRESS | CANCELLED | cliente cancela **só pela proponente** | antes da liquidação |
| ACCEPTED_SETTLEMENT_IN_PROGRESS | REJECTED | proponente desiste (`POLITICA_DE_CREDITO`, `SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE`) ou não liquida (`PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO`) | CF: no próximo dia útil |
| ACCEPTED_SETTLEMENT_COMPLETED | PORTABILITY_COMPLETED (só CP) | pagamento correto | 2 dias úteis no total |
| ACCEPTED_SETTLEMENT_COMPLETED | AWAITING_CONTRACT_DISCHARGE (só CF) | pagamento correto | validação inicial até 10:00 do mesmo dia útil |
| ACCEPTED_SETTLEMENT_COMPLETED | PAYMENT_ISSUE | valor divergente; credora estorna por STR0010 | imediato; **não** pausa nem reinicia os 2 dias úteis |
| PAYMENT_ISSUE | ACCEPTED_SETTLEMENT_COMPLETED | proponente corrige | dentro do prazo; CF: mesmo dia útil |
| PAYMENT_ISSUE | REJECTED (`DECURSO_DO_PRAZO_PARA_PAGAMENTO`) | não corrigiu | fim do prazo |
| AWAITING_CONTRACT_DISCHARGE (CF) | PORTABILITY_COMPLETED | desaverbação feita | 2 dias úteis |
| AWAITING_CONTRACT_DISCHARGE (CF) | REJECTED | sem desaverbação; estorno STR0010 motivo 85 | 10 dias corridos do envio da STR0052 |

Terminais: PORTABILITY_COMPLETED, REJECTED, CANCELLED. Regra prática: `rejectedBy=USUARIO` no PATCH leva a CANCELLED; `PROPONENTE` leva a REJECTED.

Consulta sugerida ao GET: a cada 2 horas, das 8h às 18h, em dias úteis, mais consultas por ação do usuário.

## 4. Erros e quando retornar

`POST /portabilities`, HTTP 422:

| Código | Quando |
|---|---|
| `EM_ANDAMENTO` | já há portabilidade ativa para o contrato |
| `CONTRATO_INVALIDO` | contrato não identificado/ inválido |
| `CONTRATO_NAO_ELEGIVEL` | contrato inelegível |
| `PRAZO_ACIMA_LIMITE` | prazo proposto maior que o original |
| `PERIODICIDADE_INVALIDA` | periodicidade diferente da original |
| `CAMPO_INCONSISTENTE` | dado divergente do contrato |
| `SEM_EVIDENCIA_ASSINATURA` | falta a evidência em `digitalSignatureProof` |
| `ERRO_IDEMPOTENCIA` | mesma chave com `data` diferente |
| `VALOR_DIVERGENTE` | **só CF**: valor proposto divergente |

Outros:

| Situação | Resposta |
|---|---|
| validação genérica, qualquer endpoint | 422 `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `NAO_INFORMADO` |
| `/payment` fora de ACCEPTED_SETTLEMENT_IN_PROGRESS ou PAYMENT_ISSUE | 422 `PAGAMENTO_EFETUADO_FORA_PRAZO` |
| `/cancel` em estado que não permite | 422 `CANCELAMENTO_NÃO_EFETUADO` (CP) / `CANCELAMENTO_NAO_EFETUADO` (CF) |
| `/request-discharge` recusado (CF) | 422 `SOLICITAÇÃO_NÃO_EFETUADA`, `CAMPO_INCONSISTENTE` |
| `x-fapi-interaction-id` ausente ou inválido | 400, devolvendo um id gerado |
| assinatura inválida | 400 `BAD_SIGNATURE` |
| consentimento expirado no POST | 401 (cenário 11) |
| `iss` de outra organização ou `jti` reutilizado | 403 `INVALID_CLIENT` |

Detalhes, ordem de validação e enums: `references/campos-e-erros.md`. Nunca mostre erros 4xx/5xx crus ao cliente [PRD-CP].

## 5. Armadilhas

1. **Garantia.** O FAQ do índice [IDX-CP] (24/08/2026) ainda exclui contratos com garantia; o PRD 1.1.0 (02/10/2026) inclui. Vale o PRD.
2. **Retenção não é cancelamento.** Aceite de contraproposta = REJECTED com `RETENCAO_DO_CLIENTE` e `statusReason.digitalSignatureProof`, nunca CANCELLED.
3. **Til no código de erro.** CP escreve `CANCELAMENTO_NÃO_EFETUADO` (só na descrição, sem enum), CF escreve `CANCELAMENTO_NAO_EFETUADO`. Como cliente, aceite ambos.
4. **Valor maior que o saldo.** Os cenários CP esperam `NAO_INFORMADO`; os CF esperam `VALOR_DIVERGENTE`.
5. **Nomes antigos com dois "l"** (`installmentAmount`) quebram na 1.1.0.
6. **`/payment` difere**: CP exige `data.portabilityId` no corpo; CF não tem esse campo.
7. **Caminho de account-data** é `/portabilities/{portabilityId}/account-data`, embora páginas e RNF escrevam `/account-data`.
8. **`DESAVERBACAO_NAO_REALIZADA`** está na máquina de estados CF, mas não no enum da RC.1. Enviar esse valor viola o schema.
9. **Margem tem três grafias**: `RESERVA_DA_MARGEM` (enum RC.1), `RESERVA_MARGEM` (máquina de estados), `RESERVA_DE_MARGEM` (cenário CF 13). Use a do enum.
10. **`/payment-reversal`** citado no índice técnico CF só existia na beta.1; na RC.1 o endpoint é `/request-discharge`.
11. **Produto na API Empréstimos**: a 2.7.0 removeu `productSubTypeCategory`; o filtro passa a ser `productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`. Os cenários antigos ainda citam `CREDITO_PESSOAL_CLEAN` [CL-LOANS].
12. **Motivo `DIVERGENCIA_DE_PAGAMENTO_EFETUADO`** pertence a PAYMENT_ISSUE; a rejeição final usa `DECURSO_DO_PRAZO_PARA_PAGAMENTO` (mas o cenário CF 12 espera o primeiro em REJECTED).
13. **Idempotência não é consulta**: repetir a mesma chave devolve o recurso com o status atual, mas a página pede para não usar isso no lugar do GET.

14. **Validade do consentimento**: o PRD pede 15 dias **corridos**; o Guia de UX v26 (`REQ.PC-00200`) manda renovar se expira em até 15 dias **úteis**. O critério em dias úteis é mais longo e atende aos dois.
15. **Desistência na credora**: o Guia de UX v26 (`REQ.PC-07600`) fala em permitir a desistência até a liquidação; a máquina de estados só aceita cancelamento pela credora até PENDING. A API segue a máquina.

## 6. Mapa de documentos

Prefixo de todos: `${CLAUDE_PLUGIN_ROOT}/conhecimento/`.

| Sigla | Pergunta | Arquivo |
|---|---|---|
| IDX-CP | FAQ do CP | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/_index.md` |
| PRD-CP | Regras de negócio CP 1.1.0 | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-negocial-api-portabilidade-de-cr/documento-de-requisitos-do-produto-prd-api-portabilidade-de-credito-v1.md` |
| ME-CP | Estados e prazos CP | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/maquina-de-estados-api-portabilidade-de-credito.md` |
| ID-CP | Idempotência | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/idempotencia-api-portabilidade-de-credito.md` |
| JWS-CP | Assinatura e claims | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/como-assinar-o-payload-api-portabilidade-de-credito.md` |
| CL-CP | O que mudou na 1.1.0 | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/changelog-api-portabilidade-de-credito-v1.1.0-v1.0.0.md` |
| SW-CP | Swagger CP | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/swagger-api-portabilidade-de-credito-v1.1.0.md` |
| FICHA-CP | Campos e endpoints CP | `specs/credit-portability-1.1.0.md` (YAML em `openapi/credit-portability/1.1.0.yaml`) |
| CT-CP | Cenários de teste CP | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/qualidade-dto-api-portabilidade-de-credito/cenario-de-testes-api-portabilidade-de-credit/` |
| VIG-CP | Vigência e testes em produção | `docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.1.0.md` |
| PIL-CP | Piloto e abertura gradual | `docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consignacao-v1.0.0.md` |
| ONB-C / ONB-P | Onboarding de credora / proponente | `docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-onboarding/onboarding-de-credora-de-credito.md` / `docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-onboarding/onboarding-de-proponente-de-credito.md` |
| IDX-CF | Situação e FAQ do consignado | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/_index.md` |
| PRD-CF | Regras de negócio CF | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-negocial-cf/documento-de-requisitos-do-produto-prd-cf.md` |
| ME-CF | Estados CF | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/maquina-de-estados-v1.0.0-rc.1-pc-portabilidade-de-credito-cf.md` |
| TEC-CF | Visão técnica CF (com trechos da beta) | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/_index.md` |
| SW-CF | Swagger CF | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/swagger-v1.0.0-rc.1-pc-portabilidade-de-credito-cf.md` |
| FICHA-CF | Campos CF | `specs/payroll-credit-portability-1.0.0-RC.1.md` |
| CT-CF | Cenários CF | `docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/qualidade-dto-cf/cenarios-de-teste-cf/` |
| RNF | SLA, TPS | `docs/requisitos-nao-funcionais/referencia.md` |
| CL-LOANS | Remoção de `productSubTypeCategory` na Empréstimos 2.7.0 | `docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/dc-api-operacoes-de-credito-emprestimos/v2.7.0-dc-emprestimos/changelog-dc-emprestimos-v2.7.0-2.6.0.md` |
| LOANS | Campos usados na portabilidade | `docs/especificacoes-de-apis/dados-cadastrais-e-transacionais-dc/dc-apis-operacoes-de-credito/orientacoes-dc-operacoes-de-credito.md` |
| PCM | Métricas a reportar | `docs/especificacoes-de-integracao/plataforma-de-coleta-de-metricas/especificacoes-por-dominio/especificacoes-por-dominio-portabilidade-de-c/` |

Referências desta skill:
- `references/regras-e-prazos.md`: participação, proposta, contraproposta, liquidação, cancelamento, disputas, piloto e onboarding.
- `references/consignado-federal.md`: o que muda no CF (averbadora, SouGov, desaverbação).
- `references/campos-e-erros.md`: endpoints, campos, enums, JWS, idempotência.
- `references/cenarios-de-teste.md`: cenários CP 1 a 16, CF 1 a 22, FVP.

## 7. Como buscar

```bash
python3 "${CLAUDE_PLUGIN_ROOT}/scripts/buscar.py" "contraproposta terceiro dia útil" --em portabilidade-de-credito-pc
python3 "${CLAUDE_PLUGIN_ROOT}/scripts/buscar.py" "statusReason reasonType" --spec -n 5
grep -n "AWAITING_CONTRACT_DISCHARGE" -r "${CLAUDE_PLUGIN_ROOT}/conhecimento/openapi/payroll-credit-portability/"
```

Use `--tudo` apenas para comparar com versões históricas (beta, rc, 1.0.0).
