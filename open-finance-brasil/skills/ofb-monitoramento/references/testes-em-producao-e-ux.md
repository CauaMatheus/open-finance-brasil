# Testes em produção, jornada do cliente e painéis

Caminhos relativos à raiz do plugin. `TP/` = `conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/`. `UX/` = `conhecimento/docs/monitoramento-da-jornada-do-cliente/`.

## Piloto ou onboarding
Fonte: `TP/diretrizes-gerais-dos-testes-em-producao.md` (03/11/2025)

| | Piloto | Onboarding |
|---|---|---|
| Para quem | participantes ativos, em produto novo | novos entrantes ou produto adicional após o piloto |
| Prazo | o do cronograma | obrigatórios: até 6 semanas da entrada; voluntários: sem prazo |
| Não atingiu | consumidor não oferta ao público; provedor pode ser ocultado pelos consumidores | não disponibiliza |

Indicadores: comportamento funcional (FVP), UX, 95% de pareamento na PCM com todos os `additionalInfos`, testes bilaterais, incidentes bilaterais resolvidos.

## Restrição de usuários
Fonte: `TP/restricao-de-recursos-e-habilitacao-de-usuarios-para-testes.md` (01/04/2026)
- Quem restringe é o **consumidor** (receptora, iniciadora, proponente). O provedor não bloqueia usuários; só sinaliza no Diretório.
- Marca nova: flag `Homologacao` no servidor de autorização, exclusiva de novas organizações. Produto novo: metadado `Em homologacao` na família da API.
- Lista de testadores por formulário ou CSV: CPF só com números, OrgID com traços, CNPJ com 14 caracteres.
- Consulta dos habilitados: `https://api.openfinance-brasil.org.br/participantes-piloto`, credencial via Service Desk.
- Consumidores deveriam ter o mecanismo até 06/02/2026.

## Critérios bilaterais de onboarding
Pasta `TP/criterios-de-onboarding/`

| Modalidade | Mínimo |
|---|---|
| Transmissora | 100 consentimentos únicos com 10 receptoras |
| Receptora | 100 consentimentos únicos com 20 transmissoras, 50% do grupo de controle |
| Detentora | liquidados com 10 ITPs; 200 em Pagamentos (100 imediatos, 100 agendados) e 200 em Automáticos |
| ITP | liquidados com 20 detentoras, 50% do grupo de controle; 100 por produto |
| Credora | 5 portabilidades concluídas |
| Proponente | 10 portabilidades concluídas; precisa atuar como credora |

- A Caixa integra o grupo de controle listado nas páginas de ITP e receptora: outras instituições testam contra ela.
- Pedido: Service Desk, `Requisições > Processo de onboarding > Solicitação de interesse de participação`.
- As páginas ainda citam planos de FVP de versões antigas (Pagamentos v4, Portabilidade v1.0.0). Confirme o plano atual em `fvp.md`.

## Pilotos e versões

| Página em `TP/` | Situação |
|---|---|
| `criterios-de-piloto/piloto-de-jornada-otimizada-diretrizes-gerais.md` | 22/04/2026 a 22/06/2026, encerrado; IN BCB 740 |
| `criterios-de-piloto/piloto-de-jornada-sem-redirecionamento-jsr-2.2.0.md` | 06/02/2026 a 21/04/2026, encerrado |
| `criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consignacao-v1.0.0.md` | iniciado em 03/11/2025; traz a abertura gradual da Caixa como proponente (07/04 a 19/05/2026) |
| `criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.1.0.md` | versão mais nova; IN BCB 759/2026; go-live 03/11/2026, FVP de 09/11 a 13/11/2026 |
| `criterios-de-piloto/piloto-ciba.md` | página vazia: a base não define os critérios |

Portabilidade v1.1.0 acrescenta cenários com contrato **com** e **sem** garantia e a obrigatoriedade do `x-fapi-interaction-id`.

## Monitoramento da jornada (UX)
Fontes: `UX/_index.md`, `UX/ciclo-monitoramento-da-jornada-do-cliente/_index.md`
- O checklist sai do Guia de Experiência: ao menos um item por requisito, Conforme ou Não Conforme, em produção.
- 17º ciclo (Dez/2026 a Jan/2027): Compartilhamento de Dados PF via hybrid flow com hand-off, transmissoras PF, alçada simples, Guia v26.00.00. A marca **CAIXA** está entre as 19 participantes.
- O ticket inicial (Informação, 5 dias úteis) só comunica a participação. O de Não Conformidade tem SLA de 10 dias úteis.
- `proximos-ciclos-de-monitoramento-da-jornada-ux.md` ainda fala do Ciclo 15: desatualizada.

Evidência aceita (`UX/ciclo-monitoramento-da-jornada-do-cliente/gestao-dos-tickets-de-nao-conformidade.md`): vídeo de produção com a minutagem da correção, repetindo os passos do apontamento; na falta, capturas com destaque e as telas anterior e posterior. Dados sensíveis tratados. Mesmo papel, segmento e sistema operacional do ciclo. Sem evidência, há reteste em 5 dias úteis.

Painéis em `UX/painel-de-resultados-do-monitoramento-da-jorn/`:
- Conformidade: conformes / (conformes + não conformes). Conta como resolvido também o ticket Cancelado ou em N3.
- Sucesso na jornada: jornadas efetivadas / monitoradas, com número de tentativas.

## Painel Unificado de Produtos
Fonte: `conhecimento/docs/painel-unificado-de-produtos.md`
- Reúne links para certificação, JSR, Pix Automático, Pagamentos, Portabilidade, Jornada Otimizada, PJ e CNPJ Alfanumérico. Não concede acesso.
- Acesso: no Diretório, `Papéis > Usuários de domínio > Adicionar novo > Data Visualization Platform > PDV`. Depois da rotina diária chega o e-mail do QuickSight. `Account name`: `openfinance-brasil`.
- `conhecimento/docs/modelo-de-especificacao-do-painel.md` é um gabarito genérico, sem regra do ecossistema.
