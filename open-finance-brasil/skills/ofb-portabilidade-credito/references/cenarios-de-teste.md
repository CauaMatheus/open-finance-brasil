# Cenários de teste

Caminhos relativos à raiz do plugin.
- CP: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/qualidade-dto-api-portabilidade-de-credito/cenario-de-testes-api-portabilidade-de-credit/` (31/07/2026)
- CF: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-consignado-federal-cf/documentacao-tecnica-cf/qualidade-dto-cf/cenarios-de-teste-cf/` (01/12/2025, anterior à RC.1)
- FVP imediato: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/guia-de-operacao-da-ferramenta-de-validacao-e/fvp-manual/monitoramento-fvp-ciclos/planos-e-suas-configuracoes/planos-de-execucao-imediata/portabilidade-de-credito-credito-pessoal-sem-consignacao.md`
- FVP longa duração: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/guia-de-operacao-da-ferramenta-de-validacao-e/fvp-manual/monitoramento-fvp-ciclos/planos-e-suas-configuracoes/planos-de-execucao-agendada-longa-duracao/portabilidade-de-credito-credito-pessoal-sem-consignacao-testes-de-lon.md`

## Crédito pessoal (1 a 16)

| # | Tema | Resultado esperado |
|---|---|---|
| 1 | core | fluxo de criação e consulta |
| 2 | invalid-status | 422 `EM_ANDAMENTO`, `CONTRATO_NAO_ELEGIVEL` |
| 3 | contract-term | prazo menor que o original: 202 |
| 4 | invalid-contract-terms | `CAMPO_INCONSISTENTE`, `PERIODICIDADE_INVALIDA`, `PRAZO_ACIMA_LIMITE`; valor maior: `NAO_INFORMADO` |
| 5 | negative | `SEM_EVIDENCIA_ASSINATURA` |
| 6 | accepted_settlement | chega a ACCEPTED_SETTLEMENT_IN_PROGRESS |
| 7 | rejected | REJECTED por `RETENCAO_DO_CLIENTE` |
| 8 | cancelled | CANCELLED |
| 9 | payment_core | liquidação e conclusão |
| 10 | x-fapi | 400 |
| 11 | expired-consent | POST: 401 |
| 12 | invalid-token | 401/403 |
| 13 | invalid-consent | 403 |
| 14 | idempotency | reenvio igual e `ERRO_IDEMPOTENCIA` |
| 15 | invalid-payment | PAYMENT_ISSUE |
| 16 | patch-unhappy | cancelar após liquidação: 422 |

## Consignado federal (1 a 13 e 15 a 22; não existe 14)
Análogos aos do CP, com estas particularidades:

| # | Particularidade |
|---|---|
| valor maior que o saldo | 422 `VALOR_DIVERGENTE` |
| 9 | `CANCELAMENTO_NAO_EFETUADO` |
| 10 | `CLIENTE_COM_ACAO_JUDICIAL` após liquidação |
| 11 | `DECURSO_DO_PRAZO_PARA_PAGAMENTO` |
| 12 | PAYMENT_ISSUE e depois REJECTED com `DIVERGENCIA_DE_PAGAMENTO_EFETUADO` |
| 13 | AWAITING_CONTRACT_DISCHARGE e depois REJECTED, `RESERVA_DE_MARGEM` |
| 15 | cancelamento por PROPONENTE (saldo): REJECTED |
| 16 | portabilidade concluída, usando `registering-entity` |
| 17 | PAYMENT_ISSUE corrigido com novo `POST /payment`, concluída |
| 18 a 22 | x-fapi, consentimento expirado, consentimento inválido, token inválido, idempotência |

Massa: contrato com `productSubTypeCategory = CONSIGNADO_SIAPE`, campo que a loans 2.7.0 removeu. A base não atualiza os cenários CF para isso.

## FVP em produção (CP 1.1.0)
- Massa: ao menos um contrato `CREDITO_PESSOAL_SEM_CONSIGNACAO`, `DISPONIVEL`, `isEligible = TRUE`. Há módulos separados para contratos com e sem garantia.
- Longa duração, três módulos `credit-portability_api_accepted_settlement_1-3`, `_2-3` e `_3-3` (sufixo `_test-module_v1-1`), com variante `with_warranty`:
  1. cria a portabilidade e guarda os dados;
  2. espera ACCEPTED_SETTLEMENT_IN_PROGRESS (reagendando para o próximo dia útil se PENDING) e cancela com `rejectedBy = USUARIO`, `CANCELADO_PELO_CLIENTE`, esperando CANCELLED;
  3. em D+1 confere que o contrato voltou a `DISPONIVEL` e apaga o consentimento.
- Consequência para a credora: depois de um cancelamento, o contrato precisa voltar a `DISPONIVEL` até o dia seguinte.
- Datas e grupos: `regras-e-prazos.md`, seção "Vigência".
