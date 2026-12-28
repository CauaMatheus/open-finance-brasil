# Edição, revogação, cancelamento e limites

Caminhos relativos à raiz do plugin. Fontes: `conhecimento/specs/automatic-payments-2.2.1.md` (FICHA); `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-automaticos/v2.2.1-sv-pagamentos-automaticos/informacoes-gerais-sv-pagamentos-automaticos/edicao-do-consentimento-v2.2.1-sv-pagamentos-automaticos.md` (EDICAO); `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-automaticos/v2.2.1-sv-pagamentos-automaticos/informacoes-gerais-sv-pagamentos-automaticos/maquina-de-estados-v2.2.1-sv-pagamentos-automaticos.md` (ESTADOS); `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-guias-de-implement/pix-automatico.md` (GUIA-PA).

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
- Enviar também os campos obrigatórios que não mudaram.
- Omitir `expirationDateTime` ou `maximumVariableAmount` significa indeterminado, exceto na edição só do nome.
- Com `fixedAmount`, não editar `maximumVariableAmount`. O novo máximo não pode ficar abaixo de `minimumVariableAmount`.
- `expirationDateTime` mínimo: o próprio dia, 23:59:59 UTC. Encurtar cancela os agendados posteriores.
- A edição gera webhook `DATA_CHANGED` (`conhecimento/docs/especificacoes-de-apis/webhook/v1.3.0-webhook/informacoes-gerais-webhook-v1.3.0/endpoints-suportados-webhook-v1.3.0/pagamentos-automaticos-webhook-v1.3.0.md`). EDICAO traz "-" na coluna de webhook; prevalece a API Webhook 1.3.0.
- A detentora deve notificar o cliente ao alterar valor máximo ou uso do limite de crédito (GUIA-PA).

## Revogação e pagamentos agendados (FICHA)

| Quem e quando | Agendados até 23:59h do próximo dia | Posteriores |
|---|---|---|
| Recebedor, entre 22:00h e 23:59h | Mantidos | Cancelados |
| Recebedor, até 22:00h | Cancelados | Cancelados |
| Pagador, até 23:59h | Cancelados | Cancelados |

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

Fonte: `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-automaticos/v2.2.1-sv-pagamentos-automaticos/informacoes-gerais-sv-pagamentos-automaticos/adaptacoes-para-consultas-de-recursos-entre-as-versoes-1.0.0-e-2.2.1-o.md`.

- Consentimento v1 aceita pagamento v2 e é revogado pelo PATCH da v2.
- Consentimento v2 com pagamento v1: 422 `PAGAMENTO_RECUSADO_DETENTORA`.
- Recurso da v2 consultado na v1: 400.
- `startDateTime` ausente na origem: devolver `creationDateTime`.
