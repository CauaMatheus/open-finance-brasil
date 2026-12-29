# Ferramenta de Validação em Produção (FVP)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

| | Automática | Manual, ciclo aberto | Manual, ciclo restrito |
|---|---|---|---|
| Quem executa | a ferramenta | a instituição | fornecedor da Associação |
| Critério | todos os servidores do Diretório | fornecedor **sem** conta na marca | fornecedor **com** conta na marca |
| Escopo | DCR, FAPI, testes funcionais, cadastro no Diretório | jornada completa com usuário | jornada completa e longa duração |
| Frequência | diária | ciclo mensal | ciclo mensal |
| Contestação | documentos divergem (ver "Automática") | não há | sim |

Fontes: `conhecimento/docs/ops/fvp-automatica/_index.md`, `conhecimento/docs/ops/monitoramento-fvp-ciclos/quem-executa-os-testes.md`. Múltipla alçada não é suportada (`conhecimento/docs/ops/faq-fvp/duvidas-comuns.md`).

## Automática
- Horário: documentos divergem. `conhecimento/docs/ops/fvp-automatica/escopos-de-testes-e-base-teorica.md` (18/08/2026) diz "todos os dias às 04:00"; `conhecimento/docs/ops/fvp-automatica/_index.md` (04/12/2026), "diariamente em dias úteis"; a wiki do motor (sem data na página), "de segunda a sexta, às 04:00 UTC (01:00 BRT)". Ver SKILL.md, seção 5, item 10. Tickets saem após as 14h, só em caso de falha.
- Planos por servidor = software statements x variantes de autorização suportadas.
- Nova falha vira nota no ticket existente. Sucesso em todos os módulos fecha o ticket sozinho.
- Contestação: `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md` (19/08/2026) diz que o processo "aplica-se exclusivamente aos Testes Restritos". A wiki do motor, `conhecimento/motor/wiki/FVP/PT/Automatica/Orientacoes-Gerais.md` (sem data na página), diz: "Para questionar um resultado, abra um novo ticket (contestação)". A mesma wiki diz que "As regras oficiais da estrutura do Open Finance estão nas referências, ao final da página", e lista ali a página Reexecução e Contestação.
- Dúvidas: "a instituição deve abrir um novo ticket no Service Desk de conformidade" (`conhecimento/docs/ops/fvp-automatica/fluxo-de-tickets.md`).
- Reproduzir na FVP Manual: plano `Automatic FVP Mirror - Open FVP`. No Sandbox: `DCR - Automatic FVP Mirror - Conformance Suite`. Ambos parciais.

### Clients da FVP
Fonte: `conhecimento/docs/ops/fvp-automatica/escopos-de-testes-e-base-teorica.md`

| Apagar diariamente os remanescentes, de preferência entre 13h e 02h | Nunca apagar nem alterar |
|---|---|
| `bcc3ba64-faf5-456c-a162-8fef7ee67170` | `44ffd907-2318-496b-ad91-07bbb0a836da` (pagamentos) |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | `25402dd0-7553-477b-b635-b9ce79da18f2` (portabilidade) |
| `70ee2970-038b-44d6-9300-d3af3a890154` | |
| `21ef921f-7d9f-4fa5-afae-d24545d6c880` | |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | |
| `d52c9049-a67b-432f-bdde-fe613099f83b` | |

A wiki do motor (`conhecimento/motor/wiki/FVP/PT/Automatica/Orientacoes-Gerais.md`, sem data na página) diverge da coluna da esquerda: acrescenta `47aafce9-280f-44e3-a2fe-d89a42d60982` aos Software Statements para limpar e pede a limpeza "fora da janela entre 00:59 e 11:59 BRT, de segunda a sexta". Sobre a ordem entre as páginas, ver SKILL.md, seção 5, item 10.

Se os clients da coluna da direita forem apagados por engano: Service Desk, `Requisição > Reexecução > Deleção de Client`, citando o ticket afetado. SLA pausado; exclusão em até 5 dias úteis (`conhecimento/docs/ops/fluxo-de-ticket-testes-de-longa/delecao-de-clients.md`).

## Manual: acesso e execução
Fonte: `conhecimento/docs/ops/fvp-manual/pre-requisitos-e-configuracoes-para-execucao.md`
- Papel `PFVPC` no Diretório de Produção, na organização testada. Sem ele: `403 – FORBIDDEN`.
- Diretório: Sistema `Production Validation Tool (FVP)`, função `PFVPC`.
- PF: Authorisation Server ID e `brazilCpf`. PJ: acrescenta `brazilCnpj`. O CPF deve poder autorizar os consentimentos.
- Conta com saldo. No QR Code, o navegador do celular também precisa estar logado na FVP.
- Logs ficam disponíveis por até 1 hora após o início do teste. Se exportados, "poderão conter informações sensíveis"; "recomenda-se atenção no armazenamento e compartilhamento desses arquivos" (`conhecimento/docs/ops/fvp-manual/_index.md`).

## Módulos do ciclo aberto
Fonte: `conhecimento/docs/ops/monitoramento-fvp-ciclos/fvp-manual-instituicao.md`. Exigidos conforme APIs publicadas e segmento (PF, PJ).

| Produto | Módulo |
|---|---|
| Pix Automático | `fvp_automatic-payments_api_automatic-pix-semanal-core_open_test-module_v2-2-1` |
| Transferências Inteligentes | `fvp_automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1` |
| Dados do Cliente | `fvp-customer_data_unique_happy_path_test-module` |
| Pagamentos v5 | `fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5` |
| Vínculo (JSR) | `fvp-enrollments_api_payments-core_open_test-module_v2-3` |
| Jornada Otimizada + Transferências | `fvp-optimised-journey_sweeping_payments-balances_test-module-v1` |
| Jornada Otimizada + JSR | `fvp-optimised-journey_enrollments-balances_test-module-v1` |
| Jornada Otimizada + Pix Automático | `fvp-optimised-journey_automatic-pix_test-module-v1` |

O ciclo restrito de Dezembro de 2026 troca dois deles por módulos de longa duração: `automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1` e `enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5` (`conhecimento/docs/ops/fvp-manual-fornecedor/_index.md`). A lista muda por ciclo: confira a página. Escopo, campos e JSON de cada plano: `conhecimento/docs/ops/planos-e-suas-configuracoes/`.

## Longa duração
Fontes: `conhecimento/docs/ops/fvp-manual-fornecedor/testes-de-longa-duracao.md`, `conhecimento/docs/ops/fluxo-de-ticket-testes-de-longa/_index.md`
- De 2 a 3 etapas em dias posteriores, automáticas. Só são agendadas se a anterior passar.
- `client_id`, `consent_id`, `payment_id` e refresh tokens são armazenados entre execuções "para garantir a continuidade do fluxo".
- Os clients dos dois Software Statements de longa duração (coluna da direita em "Clients da FVP") "NÃO devem ser deletados nem modificados, pois o mesmo ClientId será utilizado em novos testes".
- SLA pausado até o resultado da última etapa.

## Reexecução ou contestação
Fonte: `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md`

| Causa | Ação | Caminho no Service Desk |
|---|---|---|
| sua aplicação, integração ou ambiente | corrigir, validar e pedir reexecução | `Requisição > Reexecução > FVP Manual – Testes Restritos` |
| ferramenta (falso negativo) | contestar como Erro Técnico | `Requisição > Contestação > FVP Manual – Testes Restritos` |
| execução ou notificação (AS ID, conta, saldo) | contestar como Erro Operacional | o mesmo |

- O SLA do ticket original fica pausado. A instituição não comenta nem encerra o ticket de notificação do ciclo restrito (`conhecimento/docs/ops/faq-fvp/duvidas-comuns.md`).
- Sem prova técnica (logs, payloads, trecho da especificação) a contestação é rejeitada.

## Waiver
Fonte: `conhecimento/docs/ops/fvp-manual/solicitacoes-de-dispensas-waiver.md`
- Só o BCB concede. Pedido por e-mail, com plano de adequação e cronograma (IN BCB 365/2023).
- Concedida: abrir ticket de **contestação** com o e-mail do BCB. Um ticket pode cobrir vários.

## Erros comuns
Fonte: `conhecimento/docs/ops/faq-fvp/erros-comuns-nos-testes.md`

| Mensagem | Causa e correção |
|---|---|
| `Client already present for this Software Statement on Server` | client anterior não removido; ver se o DELETE falhou e apagar |
| `DCR is not being accepted because of missing optional fields on the request` | servidor exige campo opcional; aplicar valor padrão |
| `Test was unable to call the Consents API on test` | URI da API de Consentimento ausente no Diretório |
| `Server claims the authorization token is invalid or expired` | cache de token dessincronizado entre instâncias; consultar o banco como alternativa |
| `Server returned that the client presented invalid certificates` | gateway não confia na CA emissora |
| `State was passed in request, but is missing from response` | navegador do celular sem login na FVP |
| `Failure when calling the directory endpoints - Token or Assertion` | 50x do Diretório; aguardar nova execução |
| `Failed to fetch` | sessão expirada; "não significa, necessariamente, que o teste falhou" (`conhecimento/docs/ops/faq-fvp/duvidas-comuns.md`). Clicar em "Close" e recarregar a página |
| `INTERRUPTED` | falha crítica ou botão Stop; olhe o **primeiro** erro do log |

As chamadas DELETE fazem parte da limpeza (Cleanup), ao final da execução ou durante ela, em caso de falha crítica. "Se o consentimento ou pagamento não chegou a ser criado, é esperado que a operação de limpeza também apresente erro. Nesses casos, deve ser considerada a primeira falha identificada durante a execução do teste" (`conhecimento/docs/ops/faq-fvp/duvidas-comuns.md`).
