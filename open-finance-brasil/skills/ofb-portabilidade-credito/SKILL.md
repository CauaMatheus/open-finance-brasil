---
name: ofb-portabilidade-credito
description: "Portabilidade de crédito no Open Finance Brasil: crédito pessoal sem consignação (API credit-portability 1.1.0) e consignado federal/SIAPE (payroll-credit-portability 1.0.0-RC.1). Use para implementar, revisar ou depurar proponente ou credora: /portabilities, /portability-eligibility, /account-data, /payment, /cancel, /request-discharge, /registering-entity; estados RECEIVED, PENDING, ACCEPTED_SETTLEMENT_IN_PROGRESS, PAYMENT_ISSUE, AWAITING_CONTRACT_DISCHARGE; prazos em dias úteis, contraproposta e retenção, liquidação STR0052 e estorno STR0010, motivos de rejeição, erros 422 (PRAZO_ACIMA_LIMITE, SEM_EVIDENCIA_ASSINATURA, CONTRATO_NAO_ELEGIVEL), idempotência, JWS, cenários de teste, piloto e vigência. NÃO use para: API loans (ofb-dados-cliente), consentimento (ofb-consentimento), Pix, nem telas (ofb-experiencia-usuario)."
---

# Portabilidade de Crédito no Open Finance Brasil

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

Dois produtos, duas APIs, mesma espinha dorsal. **CP** = crédito pessoal sem consignação; **CF** = consignado federal. As siglas entre colchetes (`[ME-CP]`) são as fontes da seção 6.

Papéis: **proponente** (oferece o novo contrato, chama a API, liquida) e **credora** (detém o contrato original, expõe a API, atualiza a máquina de estados). Quem expõe todos os endpoints é a credora; a proponente descobre mudanças por consulta (GET), a base não define webhook para portabilidade.

## 1. Versões

| API | Versão | Situação segundo a base | Ficha | Página |
|---|---|---|---|---|
| credit-portability (CP) | 1.1.0 | Go live regulatório em **03/11/2026** [VIG-CP] | `conhecimento/specs/credit-portability-1.1.0.md` | [SW-CP] |
| payroll-credit-portability (CF) | 1.0.0-RC.1 | Publicada como *release candidate*; **cronograma suspenso**, sem data de obrigatoriedade [IDX-CF] | `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md` | [SW-CF] |

- CP: v1.0.0 rodou o piloto (03/11/2025 a 01/02/2026) e foi sucedida pela 1.1.0. Diferenças: `totalNumberOfInstallments` virou `totalNumberOfInstalments`, `installmentAmount` virou `instalmentAmount` (POST e GET) e a descrição de `isEligible` passou a dizer que o contrato do CADOC 3040 domínio 02, subdomínio 03, sem "nenhum outro bloqueio que impeça a portabilidade (pela registradora ou OFB)", deve informar `TRUE` e, caso contrário, `FALSE` [CL-CP].
- CF: a suspensão "visa viabilizar a construção da integração entre a jornada do Open Finance e a jornada da averbadora para gestão da margem consignável", e o cronograma "será retomado oportunamente" [IDX-CF].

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
10. Sem a notificação (`POST .../payment`) após a STR0052, a credora "não deverá cancelar o Pedido de Portabilidade pela falta dessa notificação, dado que a STR0052 possui informações que ajudam a identificar o referido Pedido de Portabilidade" [PRD-CP].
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

Terminais: PORTABILITY_COMPLETED, REJECTED, CANCELLED. No mapeamento por motivo de [ME-CP] e [ME-CF], CANCELLED tem `rejectedBy` `USUARIO`; REJECTED tem `CREDORA` ou `PROPONENTE`, conforme o motivo.

Consulta ao GET: "Cada portabilityId deve respeitar o prazo de consulta. Fortemente recomendado que ocorra a cada 2 horas, entre 8h e 18h, em dias úteis." Consultas esporádicas, conforme ação do usuário, ficam "sem restrição de dia e horário" (`conhecimento/docs/pc/documentacao-tecnica-api-portabi/_index.md`; mesmo texto em [TEC-CF]).

## 4. Erros e quando retornar

`POST /portabilities`, HTTP 422:

| Código | Quando |
|---|---|
| `EM_ANDAMENTO` | já há portabilidade ativa para o contrato |
| `CONTRATO_INVALIDO` | contrato não identificado/ inválido |
| `CONTRATO_NAO_ELEGIVEL` | contrato inelegível |
| `PRAZO_ACIMA_LIMITE` | "Prazo do empréstimo maior ao restante das parcelas a serem liquidadas no contrato original" |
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
| `/request-discharge` fora de AWAITING_CONTRACT_DISCHARGE (CF) | 422 `SOLICITAÇÃO_NÃO_EFETUADA` |
| `/request-discharge` com CNPJ da proponente igual ao da credora (CF) | 422 `CAMPO_INCONSISTENTE` |
| `x-fapi-interaction-id` ausente ou inválido | 400, devolvendo um id gerado |
| assinatura inválida | 400 `BAD_SIGNATURE` |
| consentimento expirado no POST | 401 (cenário 11) |
| `iss` de outra organização ou `jti` reutilizado | 403 `INVALID_CLIENT` |

Detalhes, ordem de validação e enums: `references/campos-e-erros.md`. Nunca mostre erros 4xx/5xx crus ao cliente [PRD-CP].

## 5. Armadilhas

1. **Garantia.** O FAQ do índice [IDX-CP] (24/08/2026) lista "empréstimos com qualquer tipo de garantia" entre as modalidades não inclusas "nesta primeira entrega"; o [PRD-CP] 1.1.0 (02/10/2026) inclui os contratos "independentemente da existência de garantia vinculada à operação".
2. **Retenção não é cancelamento.** Aceite de contraproposta = REJECTED com `RETENCAO_DO_CLIENTE` e `statusReason.digitalSignatureProof`, nunca CANCELLED.
3. **Til no código de erro.** CP escreve `CANCELAMENTO_NÃO_EFETUADO` (só na descrição, sem enum), CF escreve `CANCELAMENTO_NAO_EFETUADO`.
4. **Valor maior que o saldo.** Os cenários CP esperam `NAO_INFORMADO`; os CF esperam `VALOR_DIVERGENTE`.
5. **Nomes antigos com dois "l"** (`totalNumberOfInstallments`, `installmentAmount`) foram removidos na 1.1.0 [CL-CP].
6. **`/payment` difere**: CP exige `data.portabilityId` no corpo; CF não tem esse campo.
7. **Caminho de account-data** é `/portabilities/{portabilityId}/account-data`, embora páginas e RNF escrevam `/account-data`.
8. **`DESAVERBACAO_NAO_REALIZADA`** está na máquina de estados CF (06/05/2026), mas não no enum da RC.1 (30/04/2026). A base não diz qual prevalece.
9. **Margem tem três grafias**: `RESERVA_DA_MARGEM` (enum da RC.1, 30/04/2026), `RESERVA_MARGEM` (máquina de estados, 06/05/2026), `RESERVA_DE_MARGEM` (cenário CF 13, 01/12/2025, e descrição de `typeAdditionalInfo` no `/cancel` da RC.1). A base não diz qual prevalece.
10. **`/payment-reversal`** está no índice técnico CF [TEC-CF] (01/12/2025) como "Solicita o estorno da STR efetuada para liquidar o contrato consignado" e na especificação beta.1; não está na RC.1. A RC.1 tem `/request-discharge`, "usado para relembrar a instituição credora que a desaverbação do contrato ainda está pendente".
11. **Produto na API Empréstimos**: a 2.7.0 removeu `productSubTypeCategory`; o filtro passa a ser `productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`. Os cenários antigos ainda citam `CREDITO_PESSOAL_CLEAN` [CL-LOANS].
12. **Motivo `DIVERGENCIA_DE_PAGAMENTO_EFETUADO`.** Em [ME-CP] (22/09/2026) e [ME-CF] (06/05/2026) ele é de PAYMENT_ISSUE, e a rejeição por falta de ajuste usa `DECURSO_DO_PRAZO_PARA_PAGAMENTO`. O [PRD-CP] (02/10/2026) lista "Divergência de dados referente ao pagamento efetuado" entre os motivos de recusa pela credora: "Proponente realizou a liquidação com valor divergente e retentativas não foram satisfatórias". O cenário CF 12 (01/12/2025) espera `DIVERGENCIA_DE_PAGAMENTO_EFETUADO` em REJECTED. A base não diz qual prevalece.
13. **Idempotência não é consulta**: repetir a mesma chave devolve o recurso com o status atual, mas a página pede para não usar isso no lugar do GET.

14. **Validade do consentimento**: o PRD (02/10/2026) pede "no mínimo, 15 dias corridos após a solicitação"; o Guia de UX v26 (`REQ.PC-00200`, 29/10/2026) manda direcionar o usuário para a Jornada de Compartilhamento de Dados se o consentimento "expirar em até 15 dias úteis a partir da data de solicitação". A base não diz qual prevalece.
15. **Desistência na credora**: o Guia de UX v26 (`REQ.PC-07600`, 29/10/2026) manda a credora "Permitir desistência da Portabilidade de Crédito antes da liquidação". O [PRD-CP] (02/10/2026) admite a desistência "a qualquer momento antes de ocorrer a liquidação da operação", nos canais da proponente e da credora, e também fixa o prazo final no primeiro evento entre "9h do terceiro dia útil após a solicitação" e a "atualização da máquina de estados pela instituição credora original". Em [ME-CP] (22/09/2026), o cancelamento no canal da credora vai até PENDING; em ACCEPTED_SETTLEMENT_IN_PROGRESS, "somente no canal digital da instituição proponente". A base não diz qual prevalece.

## 6. Mapa de documentos

Prefixo de todos: `conhecimento/`.

| Sigla | Pergunta | Arquivo |
|---|---|---|
| IDX-CP | FAQ do CP | `conhecimento/docs/pc/pc-api-credito-pessoal-sem-consi/_index.md` |
| PRD-CP | Regras de negócio CP 1.1.0 | `conhecimento/docs/pc/documentacao-negocial-api-portab/documento-de-requisitos-do-produto-prd-api-p.md` |
| ME-CP | Estados e prazos CP | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/maquina-de-estados-api-portabilidade-de-cred.md` |
| ID-CP | Idempotência | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/idempotencia-api-portabilidade-de-credito.md` |
| JWS-CP | Assinatura e claims | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/como-assinar-o-payload-api-portabilidade-de.md` |
| CL-CP | O que mudou na 1.1.0 | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/changelog-api-portabilidade-de-credito-v1.1.md` |
| SW-CP | Swagger CP | `conhecimento/docs/pc/documentacao-tecnica-api-portabi/swagger-api-portabilidade-de-credito-v1.1.0.md` |
| FICHA-CP | Campos e endpoints CP | `conhecimento/specs/credit-portability-1.1.0.md` (YAML em `conhecimento/openapi/credit-portability/1.1.0.yaml`) |
| CT-CP | Cenários de teste CP | `conhecimento/docs/pc/cenario-de-testes-api-portabilid/` |
| VIG-CP | Vigência e testes em produção | `conhecimento/docs/ops/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.md` |
| PIL-CP | Piloto e abertura gradual | `conhecimento/docs/ops/criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consi.md` |
| ONB-C / ONB-P | Onboarding de credora / proponente | `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-credora-de-credito.md` / `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-proponente-de-credito.md` |
| IDX-CF | Situação e FAQ do consignado | `conhecimento/docs/pc/pc-api-credito-consignado-federa/_index.md` |
| PRD-CF | Regras de negócio CF | `conhecimento/docs/pc/documentacao-negocial-cf/documento-de-requisitos-do-produto-prd-cf.md` |
| ME-CF | Estados CF | `conhecimento/docs/pc/documentacao-tecnica-cf/maquina-de-estados-v1.0.0-rc.1-pc-portabilid.md` |
| TEC-CF | Visão técnica CF (com trechos da beta) | `conhecimento/docs/pc/documentacao-tecnica-cf/_index.md` |
| SW-CF | Swagger CF | `conhecimento/docs/pc/documentacao-tecnica-cf/swagger-v1.0.0-rc.1-pc-portabilidade-de-cred.md` |
| FICHA-CF | Campos CF | `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md` |
| CT-CF | Cenários CF | `conhecimento/docs/pc/cenarios-de-teste-cf/` |
| RNF | SLA, TPS | `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` |
| CL-LOANS | Remoção de `productSubTypeCategory` na Empréstimos 2.7.0 | `conhecimento/docs/dc/v2.7.0-dc-emprestimos/changelog-dc-emprestimos-v2.7.0-2.6.0.md` |
| LOANS | Campos usados na portabilidade | `conhecimento/docs/dc/dc-apis-operacoes-de-credito/orientacoes-dc-operacoes-de-credito.md` |
| PCM | Métricas a reportar | `conhecimento/docs/pcm/especificacoes-por-dominio-porta/` |

Referências desta skill:
- `references/regras-e-prazos.md`: participação, proposta, contraproposta, liquidação, cancelamento, disputas, piloto e onboarding.
- `references/consignado-federal.md`: o que muda no CF (averbadora, SouGov, desaverbação).
- `references/campos-e-erros.md`: endpoints, campos, enums, JWS, idempotência.
- `references/cenarios-de-teste.md`: cenários CP 1 a 16, CF 1 a 22, FVP.

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "contraproposta terceiro dia útil" --em portabilidade-de-credito-pc
python3 "<raiz>/scripts/buscar.py" "statusReason reasonType" --spec -n 5
grep -n "AWAITING_CONTRACT_DISCHARGE" -r "conhecimento/openapi/payroll-credit-portability/"
```

Use `--tudo` apenas para comparar com versões históricas (beta, rc, 1.0.0).
