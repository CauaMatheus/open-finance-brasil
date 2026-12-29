---
name: ofb-pagamentos-automaticos
description: "API automatic-payments 2.2.1 do Open Finance Brasil (e diferenças da 3.0.0-beta.1): Pix Automático e Transferências Inteligentes (sweeping). Use para /recurring-consents, /pix/recurring-payments e /retry, recurringConfiguration (automatic, sweeping, vrp), firstPayment, paymentReference, localInstrument AUTO, periodicLimits, isRetryAccepted, tentativas intradia e extradia, edição (maximumVariableAmount, expirationDateTime), revogação (REVOGADO_USUARIO, REVOGADO_RECEBEDOR), cancelamento de recorrente e erros como LIMITE_PERIODO_VALOR_EXCEDIDO, LIMITE_TENTATIVAS_EXCEDIDO, FORA_PRAZO_PERMITIDO, DETALHE_TENTATIVA_INVALIDO, TITULARIDADE_INCONSISTENTE. NÃO usar para Pix avulso, agendamento recorrente (schedule), QR Code, assinatura, idempotência ou webhook em geral (ofb-pagamentos), nem para vínculo de dispositivo/FIDO e Jornada Otimizada (ofb-jsr)."
---

# Pagamentos Automáticos: Pix Automático e Transferências Inteligentes

> **Onde estão os arquivos.** `conhecimento/...` e `scripts/...` partem da raiz do plugin, que fica duas pastas acima deste SKILL.md (`../../`). No Claude Code: `${CLAUDE_PLUGIN_ROOT}`. Não procure esses caminhos no projeto aberto.
> **Busca:** `python3 "<raiz>/scripts/buscar.py" "termos"`. No Windows, use `python` ou `py -3`. Sem Python, pesquise por texto em `conhecimento/docs/` (versões antigas ficam em `conhecimento/docs/hist/`) e `conhecimento/specs/`.
> **Prazo, go live ou obrigatoriedade que a base não traz:** use a skill `ofb-informes`, que consulta os informes oficiais. Não deduza a data.
> **Especificação e motor de conformidade:** a especificação é a verdade absoluta. O motor serve como base para criar testes unitários, para desenvolver e para o que a especificação não diz. Procure nos testes dele com `python3 "<raiz>/scripts/buscar.py" --motor "termos"`. Se os dois divergirem, siga a especificação e sempre aponte a divergência, para que seja criado um ticket ao motor: onde abrir está na skill `ofb-certificacao`, seção 8.

## 1. Versões

| API | Versão na base | Ficha técnica | Página |
|---|---|---|---|
| automatic-payments | 2.2.1 | `conhecimento/specs/automatic-payments-2.2.1.md` | `conhecimento/docs/sv/v2.2.1-sv-pagamentos-automaticos/_index.md` (2026-09-08) |
| automatic-payments | 3.0.0-beta.1 | `conhecimento/specs/automatic-payments-3.0.0-beta.1.md` | Sem página na wiki |

- 2.2.1: especificação publicada em 08/09/2026, postergada em 15/09 e "Retomada da publicação da versão 2.2.1" em 07/10/2026 (`conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`; só títulos). A base não traz a data em que passa a ser obrigatória.
- 3.0.0-beta.1: é beta, sem cronograma na base. Comparando os YAML, mudam só a versão, os servidores (`/v3`) e a descrição de `sweeping.startDateTime`: a iniciadora só deve enviá-lo se o consentimento valer a partir de D+1; caso contrário, a detentora preenche com `creationDateTime` e o devolve.

| Sigla | Arquivo |
|---|---|
| FICHA | `conhecimento/specs/automatic-payments-2.2.1.md` |
| ESTADOS | `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/maquina-de-estados-v2.2.1-sv-pagamentos-auto.md` |
| EDICAO | `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/edicao-do-consentimento-v2.2.1-sv-pagamentos.md` |
| TENT | `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/tentativas-intradia-e-extradia-para-pix-auto.md` |
| CONVIV | `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/adaptacoes-para-consultas-de-recursos-entre.md` |
| GUIA-PA | `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-guias/pix-automatico.md` (2026-08-28) |
| GUIA-TI | `conhecimento/docs/hist/sv/sv-iniciacao-de-pagamentos-guias/transferencias-inteligentes.md` (2024-10-11, escrito para a v1.0.0) |

Referências desta skill:
- `references/campos-e-erros.md`: campos e códigos por endpoint.
- `references/tentativas-pix-automatico.md`: janelas, extradia, tabela por motivo de falha.
- `references/consentimento-edicao-revogacao-limites.md`: edição, revogação, limites.

## 2. Regras essenciais

### Dois produtos, uma API

| | Pix Automático (`automatic`) | Transferências Inteligentes (`sweeping`) |
|---|---|---|
| Recebedor | PJ, um único item em `creditors` | Mesma titularidade. PF: um item, CPF igual ao de `loggedUser`. PJ: mesma raiz de CNPJ |
| Liquidação | Pagamento inicial avulso: imediato ou agendado. Demais: agendado, 2 a 10 dias antes | Imediata |
| `localInstrument` | `AUTO`; no pagamento inicial, `MANU` | `MANU`, `DICT`, `INIC` |
| `riskSignals` no pagamento | Não é exigido | Obrigatório (`manual` ou `automatic`) |
| Novas tentativas | Sim | Não |
| Edição pela iniciadora | Sim | Não |
| Cancelamento de pagamento | Sim (`SCHD`, `PDNG`) | Não |

Fontes: FICHA, GUIA-PA, GUIA-TI. O schema também tem `vrp`, sem documentação de produto na base.

### Endpoints e tokens (FICHA)

Base: `/open-banking/automatic-payments/v2`.

| Operação | Token |
|---|---|
| POST, GET, PATCH `/recurring-consents` | client_credentials, scope `recurring-payments` |
| POST `/pix/recurring-payments` | authorization_code (`openid`, `recurring-consent:recurringConsentId`, `recurring-payments`); em JSR, `openid`, `recurring-payments`, `enrollment:enrollmentId`, `nrp-consents` |
| POST `/pix/recurring-payments/{originalRecurringPaymentId}/retry` | client_credentials |
| GET `/pix/recurring-payments`; GET e PATCH `/pix/recurring-payments/{recurringPaymentId}` | client_credentials |

Assinatura, idempotência, polling e datas são comuns a pagamentos: ver a skill ofb-pagamentos.

### Pix Automático

- Obrigatório para detentoras que atendem PF e PJ; o optout segue a IN BCB 581, de 30/12/2024 (GUIA-PA).
- `fixedAmount` e `maximumVariableAmount` são mutuamente exclusivos. `minimumVariableAmount` não é o valor mínimo de cobrança: é o piso para o máximo que o pagador definir (FICHA).
- `interval`: `SEMANAL`, `MENSAL`, `TRIMESTRAL`, `SEMESTRAL`, `ANUAL`. Os ciclos contam a partir de `referenceStartDate`. Uma transação liquidada por ciclo.
- `paymentReference` é obrigatório: `zero` para o pagamento inicial (`firstPayment`); senão, início e duração do ciclo, como `R/2025-07-23/P1M`. Ausente: 422 `DETALHE_PAGAMENTO_INVALIDO`.
- `endToEndId`: data agendada e 15:00 UTC.
- PACS.008: enviar `cnpjIniciadorPagamento`; não criar a recorrência por PAIN.012; não enviar `idConciliacaoRecebedor` (GUIA-PA).
- A iniciadora **não pode** contar ao recebedor que a falha foi por saldo ou limite, nem o valor máximo definido pelo pagador (GUIA-PA).

### Transferências Inteligentes

- Em `periodicLimits`, cada objeto enviado (`day`, `week`, `month`, `year`) deve ter ao menos um dos campos `quantityLimit` ou `transactionLimit` preenchido. Períodos-calendário, horário de Brasília. Contam todos os pagamentos exceto `RJCT` e `CANC` (FICHA).
- Ao atingir `totalAllowedAmount`, o consentimento vai para `CONSUMED` (ESTADOS).

### Requisitos não funcionais

SLA de 1500 ms, timeout de 15 s, 300 TPS, inclusive no retry (`conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`).

## 3. Fluxos e máquinas de estado

### Consentimento (ESTADOS)

| De | Para | Quando |
|---|---|---|
| (criação) | `AWAITING_AUTHORISATION` | Até 60 minutos, ou menos a critério do recebedor |
| `AWAITING_AUTHORISATION` | `AUTHORISED`, `PARTIALLY_ACCEPTED`, `REJECTED` | Aprovação, falta de aprovador, recusa ou expiração |
| `PARTIALLY_ACCEPTED` | `AUTHORISED`, `REJECTED` | Aprovação dos demais autorizadores, recusa ou prazo. Se o consentimento expira em menos de 30 dias da criação, a autorização não pode ultrapassar o dia previsto para a expiração; se expira em mais de 30 dias ou não tem data de expiração, o máximo é 30 dias da criação. O prazo estipulado pelo pagador, informado em `/data/approvalDueDate`, não deve ultrapassar 30 dias da criação |
| `AUTHORISED` | `REVOKED` | PATCH ou ação na detentora |
| `AUTHORISED` | `CONSUMED` | Expirou, ou TI atingiu `totalAllowedAmount` |

Só `AUTHORISED` pode ser revogado; antes disso, rejeita-se.

### Pagamento (ESTADOS)

Mesmos estados de payments: `RCVD`, `ACCP`, `ACPD`, `ACSC`, `PDNG`, `SCHD`, `RJCT`, `CANC`. `PDNG` não se aplica a Transferências Inteligentes.

### Ciclo do Pix Automático

1. POST `/recurring-consents`, com `firstPayment` se houver pagamento inicial.
2. Autorização na detentora.
3. POST `/pix/recurring-payments`, 2 a 10 dias antes. No diagrama de ESTADOS: `RCVD` -> `ACCP` -> `SCHD`.
4. Detentora tenta liquidar entre 0h e 8h; se falhar, entre 18h e 21h.
5. Falhou e o motivo exige novo `endToEndId`: retry até 12h do mesmo dia.
6. Falhou no dia: até três tentativas em datas diferentes, em 7 dias corridos (5 se semanal).

Detalhes: `references/tentativas-pix-automatico.md`.

## 4. Erros e quando retornar

| Situação | Retorno |
|---|---|
| Pagamento após a expiração do consentimento | `FORA_PRAZO_PERMITIDO` |
| Consentimento em estado final: `CONSUMED`, `REVOKED` ou `REJECTED` | `CONSENTIMENTO_INVALIDO` |
| Consentimento em `PARTIALLY_ACCEPTED`, aguardando aprovação de múltiplas alçadas | `CONSENTIMENTO_PENDENTE_AUTORIZACAO` |
| Limite periódico de TI estourado | `LIMITE_PERIODO_VALOR_EXCEDIDO` ou `LIMITE_PERIODO_QUANTIDADE_EXCEDIDO` |
| Acima do limite por transação do consentimento | `LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO` |
| Acima de `totalAllowedAmount` | `LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO` |
| Limite da conta ou do canal | `VALOR_ACIMA_LIMITE` |
| PSP Recebedor devolveu BE01 | `TITULARIDADE_INCONSISTENTE` |
| Retry de pagamento que não é Pix Automático | 422 `NAO_PERMITIDO` |
| Retry além do permitido | 422 `LIMITE_TENTATIVAS_EXCEDIDO` |
| Retry inconsistente com o ciclo ou com o original | 422 `DETALHE_TENTATIVA_INVALIDO` |
| Cancelamento fora do prazo | 422 `CANCELAMENTO_FORA_PERIODO_PERMITIDO` |
| Editar campo não editável | 422 `CAMPO_NAO_PERMITIDO` |
| Editor sem poderes plenos | 422 `PERMISSAO_INSUFICIENTE` |
| Cancelar consentimento em `CONSUMED` ou `REJECTED` | 422 `CONSENTIMENTO_NAO_PERMITE_CANCELAMENTO` |

Fonte: FICHA. Listas por endpoint em `references/campos-e-erros.md`.

## 5. Armadilhas

1. **`CONSENTIMENTO_REVOGADO` não existe no enum.** ESTADOS (2026-09-08) diz que agendados com consentimento revogado "devem ser rejeitados com a reason CONSENTIMENTO_REVOGADO", e TENT (2026-09-08) lista o código na Tabela 1. O changelog da v2.2.1 em relação à v2.1.0 (2026-09-23, `conhecimento/docs/sv/v2.2.1-sv-pagamentos-automaticos/changelog-sv-pagamentos-automaticos-v2.2.1-v.md`) registra `Removido - "CONSENTIMENTO_REVOGADO"` no enum de `rejectionReason/code`, e o código não aparece em `conhecimento/openapi/automatic-payments/2.2.1.yaml`. A base não diz qual prevalece.
2. **Omitir campo na edição tem significado.** Sem `expirationDateTime` ou `maximumVariableAmount`, a detentora entende "indeterminado". Exceção: edição só do nome do recebedor (FICHA, GUIA-PA).
3. **Dia inexistente no ciclo.** GUIA-PA (2026-08-28) usa o primeiro dia anterior existente como data do ciclo; a FICHA (2.2.1, de 2026-09-08) manda o `endToEndId` levar o dia seguinte à data prevista para a liquidação.
4. **Mesmo `endToEndId` no extradia.** TENT (2026-09-08) se contradiz. No exemplo de `SALDO_INSUFICIENTE`: "O mesmo e2eID pode ser usado na nova tentativa intradia ou extradia". Na regra do fluxo extradia: novo pagamento criado pela ITP, que pode alterar apenas "novo e2eID; adição do originalRecurringPaymentId; e nova data". GUIA-PA (2026-08-28) diz que, em dia diferente, "o endToEndId também deve ser ajustado para a nova data". A base não diz qual prevalece.
5. **Limite anual de TI.** A descrição geral fala em ano-calendário; a do campo `year.transactionLimit`, em um ano a partir de `/data/startDateTime`. A FICHA se contradiz e a base não resolve.
6. **GUIA-TI é da v1.0.0.** O guia (2024-10-11) responde "Não" a "Permite limites globais do consentimento?"; a FICHA (2.2.1, de 2026-09-08) tem `totalAllowedAmount`, "Valor máximo a ser atingido pelo somatório de todas as transações". O arquivo do guia na base traz `superado_por: "specs payments-5.0.0 e automatic-payments-2.2.1"`.
7. **Grafia do erro de sinais.** Aqui é `FALTAM_SINAIS_OBRIGATORIOS_PLATAFORMA`; em enrollments, `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA`.
8. **Agendado com consentimento revogado.** ESTADOS fala em rejeitar; a FICHA e GUIA-PA, em cancelar. Ver a regra de horários em `references/consentimento-edicao-revogacao-limites.md`.
9. **Versões misturadas.** Consentimento v1 com pagamento v2 é permitido; consentimento v2 com pagamento v1 dá 422 `PAGAMENTO_RECUSADO_DETENTORA` (CONVIV).
10. **Links do GUIA-PA** levam a páginas históricas (v2.1.0, v2.2.0).
11. **Pix Automático não é agendamento recorrente.** Este usa `schedule` da API payments, valor fixo e consentimento de uso único.

## 6. Mapa de documentos

| Pergunta | Arquivo |
|---|---|
| Campo, enum, schema | `conhecimento/specs/automatic-payments-2.2.1.md`; YAML em `conhecimento/openapi/automatic-payments/2.2.1.yaml` |
| O que mudou na 2.2.1 | `conhecimento/docs/sv/v2.2.1-sv-pagamentos-automaticos/changelog-sv-pagamentos-automaticos-v2.2.1-v-2130018305.md` e `conhecimento/docs/sv/v2.2.1-sv-pagamentos-automaticos/changelog-sv-pagamentos-automaticos-v2.2.1-v.md` |
| Estados | ESTADOS |
| O que pode ser editado e onde | EDICAO |
| Tentativas | TENT |
| Convivência com v1 | CONVIV |
| Regras de negócio, notificações, PACS.008 | GUIA-PA |
| Conceito de Transferências Inteligentes | GUIA-TI |
| Webhook dos recursos recorrentes | `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-automaticos-webhook-v1.3.0.md` |
| Telas e textos | `conhecimento/docs/ux/v.26.00.00-pagamentos/_index.md` (skill ofb-experiencia-usuario) |
| TI com dados na mesma jornada | `conhecimento/docs/apis/jornada-otimizada/transferencias-inteligentes-jo-jornada-otimi.md` (skill ofb-jsr) |
| Informes e datas | `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md` |

## 7. Como buscar

```bash
python3 "<raiz>/scripts/buscar.py" "tentativa extradia endToEndId" -n 8
python3 "<raiz>/scripts/buscar.py" "edição consentimento" --em v2.2.1-sv-pagamentos-automaticos
python3 "<raiz>/scripts/buscar.py" "periodicLimits" --spec
grep -n "paymentReference" "conhecimento/specs/automatic-payments-2.2.1.md"
```
