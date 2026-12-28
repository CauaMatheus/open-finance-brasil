# Ferramenta de Validação em Produção (FVP)

Caminhos relativos à raiz do plugin. `FVP/` = `conhecimento/docs/diretrizes-tecnicas-e-operacionais/guia-de-operacao-da-ferramenta-de-validacao-e/`.

| | Automática | Manual, ciclo aberto | Manual, ciclo restrito |
|---|---|---|---|
| Quem executa | a ferramenta | a instituição | fornecedor da Associação |
| Critério | todos os servidores do Diretório | fornecedor **sem** conta na marca | fornecedor **com** conta na marca |
| Escopo | DCR, FAPI, testes funcionais, cadastro no Diretório | jornada completa com usuário | jornada completa e longa duração |
| Frequência | diária | ciclo mensal | ciclo mensal |
| Contestação | por ticket de dúvida | não há | sim |

Fontes: `FVP/fvp-automatica/_index.md`, `FVP/fvp-manual/monitoramento-fvp-ciclos/quem-executa-os-testes.md`. Múltipla alçada não é suportada (`FVP/faq-fvp/duvidas-comuns.md`).

## Automática
- Roda às 04:00; tickets saem após as 14h, só em caso de falha.
- Planos por servidor = software statements x variantes de autorização suportadas.
- Nova falha vira nota no ticket existente. Sucesso em todos os módulos fecha o ticket sozinho.
- Reproduzir na FVP Manual: plano `Automatic FVP Mirror - Open FVP`. No Sandbox: `DCR - Automatic FVP Mirror - Conformance Suite`. Ambos parciais.

### Clients da FVP
Fonte: `FVP/fvp-automatica/escopos-de-testes-e-base-teorica.md`

| Apagar diariamente os remanescentes, de preferência entre 13h e 02h | Nunca apagar nem alterar |
|---|---|
| `bcc3ba64-faf5-456c-a162-8fef7ee67170` | `44ffd907-2318-496b-ad91-07bbb0a836da` (pagamentos) |
| `bc97b8f0-cae0-4f2f-9978-d93f0e56a833` | `25402dd0-7553-477b-b635-b9ce79da18f2` (portabilidade) |
| `70ee2970-038b-44d6-9300-d3af3a890154` | |
| `21ef921f-7d9f-4fa5-afae-d24545d6c880` | |
| `f61e3065-ca7b-4982-8ff5-86dff43ece63` | |
| `d52c9049-a67b-432f-bdde-fe613099f83b` | |

Um job de limpeza de clients precisa ter os dois da direita em lista de exceção. Se forem apagados por engano: Service Desk, `Requisição > Reexecução > Deleção de Client`, citando o ticket afetado. SLA pausado; exclusão em até 5 dias úteis (`FVP/fvp-manual/tratamento-de-tickets-e-falhas/fluxo-de-ticket-testes-de-longa-duracao/delecao-de-clients.md`).

## Manual: acesso e execução
Fonte: `FVP/fvp-manual/pre-requisitos-e-configuracoes-para-execucao.md`
- Papel `PFVPC` no Diretório de Produção, na organização testada. Sem ele: `403 – FORBIDDEN`.
- Diretório: Sistema `Production Validation Tool (FVP)`, função `PFVPC`.
- PF: Authorisation Server ID e `brazilCpf`. PJ: acrescenta `brazilCnpj`. O CPF deve poder autorizar os consentimentos.
- Conta com saldo. No QR Code, o navegador do celular também precisa estar logado na FVP.
- Logs ficam disponíveis por até 1 hora e podem conter dados reais: baixe logo e trate como sensível.

## Módulos do ciclo aberto
Fonte: `FVP/fvp-manual/monitoramento-fvp-ciclos/fvp-manual-instituicao.md`. Exigidos conforme APIs publicadas e segmento (PF, PJ).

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

O ciclo restrito de Dezembro de 2026 troca dois deles por módulos de longa duração: `automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1` e `enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5` (`FVP/fvp-manual/monitoramento-fvp-ciclos/fvp-manual-fornecedor/_index.md`). A lista muda por ciclo: confira a página. Escopo, campos e JSON de cada plano: `FVP/fvp-manual/monitoramento-fvp-ciclos/planos-e-suas-configuracoes/`.

## Longa duração
Fontes: `FVP/fvp-manual/monitoramento-fvp-ciclos/fvp-manual-fornecedor/testes-de-longa-duracao.md`, `FVP/fvp-manual/tratamento-de-tickets-e-falhas/fluxo-de-ticket-testes-de-longa-duracao/_index.md`
- De 2 a 3 etapas em dias posteriores, automáticas. Só são agendadas se a anterior passar.
- `client_id`, `consent_id`, `payment_id` e refresh token são reaproveitados entre etapas. Por isso o client não pode ser apagado entre as etapas.
- SLA pausado até o resultado da última etapa.

## Reexecução ou contestação
Fonte: `FVP/fvp-manual/tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md`

| Causa | Ação | Caminho no Service Desk |
|---|---|---|
| sua aplicação, integração ou ambiente | corrigir, validar e pedir reexecução | `Requisição > Reexecução > FVP Manual – Testes Restritos` |
| ferramenta (falso negativo) | contestar como Erro Técnico | `Requisição > Contestação > FVP Manual – Testes Restritos` |
| execução ou notificação (AS ID, conta, saldo) | contestar como Erro Operacional | o mesmo |

- O SLA do ticket original fica pausado. A instituição não comenta nem encerra o ticket de notificação do ciclo restrito (`FVP/faq-fvp/duvidas-comuns.md`).
- Sem prova técnica (logs, payloads, trecho da especificação) a contestação é rejeitada.

## Waiver
Fonte: `FVP/fvp-manual/solicitacoes-de-dispensas-waiver.md`
- Só o BCB concede. Pedido por e-mail, com plano de adequação e cronograma (IN BCB 365/2023).
- Concedida: abrir ticket de **contestação** com o e-mail do BCB. Um ticket pode cobrir vários.

## Erros comuns
Fonte: `FVP/faq-fvp/erros-comuns-nos-testes.md`

| Mensagem | Causa e correção |
|---|---|
| `Client already present for this Software Statement on Server` | client anterior não removido; ver se o DELETE falhou e apagar |
| `DCR is not being accepted because of missing optional fields on the request` | servidor exige campo opcional; aplicar valor padrão |
| `Test was unable to call the Consents API on test` | URI da API de Consentimento ausente no Diretório |
| `Server claims the authorization token is invalid or expired` | cache de token dessincronizado entre instâncias; consultar o banco como alternativa |
| `Server returned that the client presented invalid certificates` | gateway não confia na CA emissora |
| `State was passed in request, but is missing from response` | navegador do celular sem login na FVP |
| `Failure when calling the directory endpoints - Token or Assertion` | 50x do Diretório; aguardar nova execução |
| `Failed to fetch` | sessão expirada; não é falha de teste |
| `INTERRUPTED` | falha crítica ou botão Stop; olhe o **primeiro** erro do log |

DELETE inesperado costuma ser a limpeza (Cleanup). O erro do DELETE raramente é a causa.
