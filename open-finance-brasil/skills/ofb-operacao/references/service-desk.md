# Service Desk: categorias, SLA, status

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Regra de cálculo: `conhecimento/docs/ops/service-desk-open-finance-brasil/modelo-de-atendimento-e-gestao-de-slas.md` (2026-11-26). Lista completa de categorias e status: `conhecimento/docs/ops/service-desk-open-finance-brasil/anexos-listas.md` (2026-11-24).

## Acesso (`conhecimento/docs/ops/service-desk-open-finance-brasil/visao-geral-do-service-desk.md`, 2026-12-09)

- Níveis: N1 triagem; N2 instituições, Associação e fornecedores; N3 especialistas da Estrutura.
- Entrar: conta local, via Diretório ou API. Via Diretório, função **PSDC** ou **SSDC** dá perfil N2.
- Sem vínculo no Diretório: pode dar erro `7005`; o administrador da instituição precisa vincular o usuário.
- O primeiro acesso via Diretório descarta a senha local. Para o usuário de integração, a página da API diz para evitar esse acesso.
- Licenças são cobradas mensalmente; a base são os administradores ativos no dia 20.

## SLA por categoria (dias úteis)

| Categoria > Subcategoria > 3º nível | SLA |
|---|---|
| Incidentes > APIs (ou APIs Dados Abertos) > Indisponibilidade | 1 |
| Incidentes > APIs (ou APIs Dados Abertos) > Lentidão ou Degradação | 2 |
| Incidentes > APIs Dados Abertos > Erro | a partir de 10 |
| Incidentes > Diretório, Motor de Conformidade, PCM, MQD, Service Desk etc. | 1 indisponibilidade, 2 lentidão, 10 erro |
| Incidentes > Diretório > Certificados | 10 |
| Incidentes > Segurança da Informação > Notificação | 1 |
| Erro na Jornada ou Dados > Obtendo um Consentimento, Consumindo os Dados, Realizando o Pagamento, Jornada do Usuário e outras | a partir de 10 |
| Erro na Jornada ou Dados > Gerando uma Credencial > Criar, Deletar, Recuperar, Desdobramento | a partir de 1 (a wiki remete à IN 443) |
| Conformidade > Correções Necessárias em APIs | 10 |
| Conformidade > Ferramenta de Validação em Produção > FVP Manual | 10 |
| Conformidade > Ferramenta de Validação em Produção > Piloto Jornada Otimizada | 2 |
| Indisponibilidade Programada ou Não Programada > Notificação | 5 |
| Desconformidades > Diagnóstico de Taxa de Conversão | 65 |
| Desconformidades > Apresentação do Plano de Adequação | 10 |
| Desconformidades > Plano de Adequação Atrasado | 1 |
| Gestão de Cadastro (instituição, papel regulatório) | 5 |
| Solicitação de Acessos (Service Desk, Diretório, MISP, painéis) | 5 |
| Solicitação de Certificados > Enviar Pedido de Certificado | 3 |
| Solicitação de Informações | 5 |
| Solicitação de Melhorias | 10 (Diretório: 5) |
| Requisição > Reexecução | 5 (Deleção de Client: 10) |
| Onboarding como Receptora de Dados ou Credora de Crédito | 5 |
| Onboarding como Iniciadora, Detentora, Transmissora ou Proponente | sem SLA |
| Notificação | sem SLA; encerrada após 5 dias úteis |

IN BCB nº 588, aplicada desde 11/02/2025: degradação até 2; erro de desconformidade até 10; demais erros até 30.

## Como o vencimento é calculado

`prazo = início + SLA da categoria + N1 + BcA + pausa + dias encerrados + BcS`

1. **Início**: 23:59:59 do dia da abertura; o dia da abertura não conta. Aberto às 8h ou às 22h vence no mesmo dia.
2. **Calendário**: dias úteis com feriados nacionais (ANBIMA); feriado estadual ou municipal não conta.
3. **Inclusões**: campo `N1;BcA;BcS`, ex. `2;3;0`. N1 e BcA somam dias úteis. **Um único dia em BcS converte o SLA inteiro para dias corridos** e pode antecipar o vencimento. Formato inválido zera os três sem aviso.
4. **Pausa**: apurada à meia-noite. Pausa que começa e termina no mesmo dia não soma. Em SLA de dias úteis, só dias úteis pausados contam.
5. **Reabertura**: o período fechado não conta contra o SLA e é somado ao prazo, na unidade do SLA. Ressalva da página: "hoje o código soma esses dias sempre em dias úteis e não considera a reabertura a partir do status 30 (CANCELADO)".
6. **Reclassificação**:

| | Fluxo Geral | Desconformidade |
|---|---|---|
| Prazo | da nova categoria | da nova categoria |
| Início | mantido | reinicia na data da reclassificação |
| Pausas e dias incluídos | mantidos | zerados |

**Exemplo da página**: chamado aberto em 04/11/2026, categoria de 10 dias, 1 dia em pausa.
- Inclusão `2;0;0`: 10 + 1 + 2 = 13 dias úteis, vence em 24/11/2026.
- Inclusão `2;0;1`: 14 dias, agora todos corridos, vence em 18/11/2026.

**Diagnóstico de Taxa de Conversão**: 65 dias úteis para chamados a partir de 29/01/2026; 90 dias corridos antes disso. Outra tabela da mesma página (2026-11-26) usa 05/03/2026 como corte. A base não diz qual prevalece.

## Status

IDs conforme a página do modelo. Para "a lista atualizada com os IDs dos status", a página da API remete à FAQ do Service Desk.

| Pausam o SLA | ID |
|---|---|
| AGUARDANDO REQUISITANTE | 5 |
| AGUARDANDO IMPLEMENTAÇÃO N2 (**só em Solicitação de Melhorias**) | 15 |
| AGUARDANDO REQUISITANTE - ESSENCIAL | 16 |
| AGUARDANDO REQUISITANTE - VALIDAÇÃO DA IMPLEMENTAÇÃO | 17 |
| ENCAMINHADO PARA OPERAÇÃO DE MONITORAMENTO (prazo interno de 3 dias úteis) | 22 |
| CORREÇÃO IMPLEMENTADA (ver contradições) | 24 |
| AGUARDANDO VALIDAÇÃO DA NÃO CONFORMIDADE (prazo interno de 5 dias úteis) | 25 |
| AGUARDANDO REEXECUÇÃO/CONTESTAÇÃO | 26 |
| AGUARDANDO VALIDAÇÃO DA ESTRUTURA | 27 |
| ENCAMINHADO PARA N3 OPERAÇÃO DE MONITORAMENTO | 28 |
| ENCAMINHADO PARA N3 ANÁLISE TÉCNICA | 29 |
| AGUARDANDO DADOS N3 | 32 |
| EM CONTESTAÇÃO | 33 |
| EM VALIDAÇÃO DE EVIDÊNCIA | 34 |

| Não pausam | ID |
|---|---|
| NOVO / EM ANÁLISE N1 / EM ATENDIMENTO N1 | 1 / 2 / 3 |
| ENCAMINHADO N2 ATENDIMENTO / EM ANÁLISE N2 / EM ATENDIMENTO N2 | 6 / 7 / 8 |
| ENCAMINHADO N1 ANÁLISE / ENCAMINHADO N1 ENCERRAMENTO | 9 / 10 |
| ATUALIZADO PELO REQUISITANTE / REABERTO PELO REQUISITANTE | 12 / 13 |
| ENCAMINHADO N3 ATENDIMENTO / EM ANÁLISE N3 / EM ATENDIMENTO N3 / AGUARDANDO IMPLEMENTAÇÃO N3 | 18 / 19 / 20 / 21 |
| IMPLEMENTADA SOLUÇÃO PARCIAL / APROVAÇÃO CONCLUÍDA | 23 / 31 |

Fechados: 4 ATENDIMENTO ENCERRADO, 11 ENCERRADO PELO REQUISITANTE, 14 CANCELADO EMAIL RULES, 30 CANCELADO, 35 MIGRADO PARA PLANO DE ADEQUAÇÃO.

### Contradições entre as páginas
- `CORREÇÃO IMPLEMENTADA`: pausa no modelo (26/11/2026), na página de abertura (24/11/2026) e na de gestão dos tickets de não conformidade (02/04/2026, `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/gestao-dos-tickets-de-nao-conformidade.md`); não pausa nos anexos (24/11/2026).
- `AGUARDANDO IMPLEMENTAÇÃO N3`: não pausa no modelo (26/11/2026); nos anexos (24/11/2026), pausa em Solicitação de Melhorias.
- No modelo: "Os status que pausam o SLA estão identificados na Listagem de Status", que fica nos anexos. A base não diz qual prevalece.

## Atender bem como N2 (`conhecimento/docs/ops/service-desk-open-finance-brasil/guia-de-atendimento-de-chamados.md`)

- Se a data de implementação passar do SLA, justifique e devolva em `ENCAMINHADO N1 ANÁLISE`.
- Reclassificação para "Demais erros": pela aba Atividades, com o trecho da documentação não previsto, divergente ou ambíguo.
- Encerramento: aba Solução com causa-raiz e se a reclamação procede.

## Prazos do requisitante (`conhecimento/docs/ops/service-desk-open-finance-brasil/abertura-e-acompanhamento-de-chamados.md`, 2026-11-24)

- `AGUARDANDO REQUISITANTE` sem atualização em até 5 dias úteis: o chamado é encerrado e arquivado. Após o arquivamento, "não será possível reabrir o chamado, sendo necessário registrar uma nova solicitação".
- Reabertura de chamado encerrado: até 3 dias úteis após o encerramento. Após esse prazo, o chamado é arquivado (página do modelo).
- Notas "devem ser revisadas antes do salvamento, pois não podem ser excluídas posteriormente" (`conhecimento/docs/ops/service-desk-open-finance-brasil/processos-do-ecossistema-atendidos-pelo-serv.md`).
