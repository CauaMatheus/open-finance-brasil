# Edição, revogação, cancelamento e limites

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/specs/automatic-payments-2.2.1.md` (FICHA); `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/edicao-do-consentimento-v2.2.1-sv-pagamentos.md` (EDICAO); `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/maquina-de-estados-v2.2.1-sv-pagamentos-auto.md` (ESTADOS); `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-guias/pix-automatico.md` (GUIA-PA).

## O que pode ser editado (EDICAO)

| Campo | Iniciadora | Detentora |
|---|---|---|
| `creditors/name` | Pix Automático; não exige presença do usuário | Não |
| `expirationDateTime` | Pix Automático | Não |
| `maximumVariableAmount` | Pix Automático | Pix Automático |
| `useOverdraftLimit` | Não | Pix Automático e Transferências Inteligentes |

## Regras do PATCH de edição (FICHA)

- Só Pix Automático em `AUTHORISED`; o solicitante precisa de poderes plenos.
- `riskSignals` e `loggedUser` são obrigatórios, exceto quando só muda `/data/creditors/name`.
- A iniciadora deverá informar todos os campos marcados como obrigatórios e também os que não deseja alterar, enviando o valor atual do campo. Se o prazo de expiração ou o valor máximo do pagamento variável já forem indeterminados, "estes não devem ser informados, mantendo seu valor atual".
- Omitir `expirationDateTime` ou `maximumVariableAmount` significa indeterminado, exceto na edição só do nome.
- Com `fixedAmount`, não editar `maximumVariableAmount`. O novo máximo não pode ficar abaixo de `minimumVariableAmount`.
- `expirationDateTime` mínimo: o próprio dia, 23:59:59 UTC. Encurtar cancela os agendados posteriores.
- `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-automaticos-webhook-v1.3.0.md` (2026-01-12) diz que, a partir da versão 1.3.0, "também será necessária a notificação de mudanças nos parâmetros da autorização" (edição do consentimento), com `DATA_CHANGED`. EDICAO (2026-09-08) traz "-" na coluna Webhook. A base não diz qual prevalece.
- A detentora deve notificar o cliente ao alterar valor máximo ou uso do limite de crédito (GUIA-PA).

## Revogação e pagamentos agendados (FICHA)

| Quem e quando | Agendados até 23:59h do próximo dia | Posteriores |
|---|---|---|
| Recebedor, entre 22:00h e 23:59h | Mantidos | Cancelados |
| Recebedor, até 22:00h | Cancelados | A FICHA não diz |
| Pagador, até 23:59h | Cancelados | Cancelados (GUIA-PA) |

ESTADOS e GUIA-PA acrescentam: o pagamento do próprio dia da revogação é liquidado normalmente.

## Cancelamento de um pagamento (FICHA)

| Caso | Quem | Prazo (Brasília) |
|---|---|---|
| Pagamento do ciclo | Recebedor | 22:00 do dia anterior |
| Pagamento do ciclo | Pagador | 23:59 do dia anterior |
| Nova tentativa em outro dia | Só o recebedor | 22:00h do dia anterior |

## Limites de Transferências Inteligentes (FICHA)

| Período | Janela |
|---|---|
| `day` | 00:00 às 23:59 |
| `week` | Segunda 00:00 a domingo 23:59 |
| `month` | Mês-calendário |
| `year` | Ano-calendário na descrição geral; "por um ano, a partir da data definida" na descrição do campo |

- Horário de Brasília. Contam os pagamentos com status diferente de `RJCT` e `CANC`.
- `quantityLimit` tem mínimo 1.

## Consentimento da v1 na v2.2.1

Fonte: `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/adaptacoes-para-consultas-de-recursos-entre.md`.

- Consentimento v1 aceita pagamento v2 e é revogado pelo PATCH da v2.
- Consentimento v2 com pagamento v1: 422 `PAGAMENTO_RECUSADO_DETENTORA`.
- Recurso da v2 consultado na v1: 400.
- `startDateTime` ausente na origem: devolver `creationDateTime`.
