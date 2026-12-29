# O que mudou da v24 para a v26, e o monitoramento

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Linha do tempo

| Versão | Informe | Conteúdo principal |
|---|---|---|
| 24.00.00 | 24/09/2026 | PUX-292, 293 e 294: pagamentos e portabilidade de crédito pessoal |
| 25.00.00 | 08/10/2026 | **não está na base** |
| 26.00.00 | 29/10/2026 | PUX-295, 296 e 297: compartilhamento de dados PF e PJ |

Fontes: `conhecimento/docs/geral/comunicados-eventos-tecnicos/repositorio-de-informes.md`; changelogs `conhecimento/docs/ux/v.26.00.00-sobre-o-guia/v.26.00.00-changelog.md` (compara v25 e v26) e `conhecimento/docs/hist/ux/v.24.00.00-sobre-o-guia/v.24.00.00-changelog.md` (compara v23 e v24).

**Prazo de adequação**: a partir da v26 o versionamento é por produto, para "definir os respectivos prazos para adequação e Monitoramento de UX". As datas por produto não aparecem no changelog. Não afirme uma data de obrigatoriedade; consulte o ciclo de monitoramento e os informes.

## v26 (só dados, PF e PJ)
- 115 requisitos adicionados, 258 atualizados e 18 removidos.
- Quatro jornadas novas: PJ via CIBA; PJ hybrid flow com CIBA fallback; PJ via CIBA com múltiplos aprovadores; gestão PJ em página própria.
- PF e PJ foram separados: REQ.DC-04200 e REQ.DC-04400 saem das páginas PF; REQ.DC-04300 sai das PJ.

Mudanças de requisito:

| Tema | Antes (v24) | v26 |
|---|---|---|
| Botão do alerta pós-login na IT (REQ.DC-06760) | leva direto à confirmação | leva à **área de gestão** |
| Notificação (REQ.DC-06720) | "informações claras" | mínimo: nome da IR, pendência e orientação |
| Indicador visual (REQ.DC-06730, REQ.DC-06780) | menu ou app | primeiro nível da **home** |
| Revogar (REQ.DC-01000) | no histórico e nos detalhes | nos detalhes; inclui "Liberando acesso" |
| Status (REQ.DC-00400) | ativos, pendentes e inativos | Ativo, Pendente, Cancelado; PJ com outros dois (REQ.DC-30200) |
| Aprovadores que perdem o prazo (REQ.DC-12400) | novo pedido | novo pedido só para os dados não aprovados |
| Filtros na gestão | recomendação (REC.DC-00500) | requisito incluído (REQ.DC-20100); REC.DC-00500 continua na página |
| Múltiplos aprovadores | REQ.DC-12600 a REQ.DC-13200 | REQ.DC-12600 a REQ.DC-13200 removidos; REQ.DC-16600 a REQ.DC-20000 incluídos |

Requisitos que existiam na v24 e sumiram do catálogo v26 (comparação de IDs feita na base): REQ.DC-00790, REQ.DC-00795, REQ.DC-00998, REQ.DC-12000, REQ.DC-12600, REQ.DC-12700, REQ.DC-12800, REQ.DC-12900, REQ.DC-13000, REQ.DC-13100, REQ.DC-13200, REQ.DC-13400, REQ.DC-13600, REC.DC-04000, REC.DC-04100 e **REQ.VC-08405** (trava de R$ 500,00 por transação; o changelog da v26 não o menciona; ver `jsr-vinculacao-de-conta.md`).

IDs corrigidos em pagamentos, com o mesmo texto: avisos de tarifa do Pix Saque/Troco passaram de REQ.PG-02101 e REQ.PG-02102 para REQ.PG-02110 e REQ.PG-02120; REQ.PG-07610, REQ.PG-07620 e REQ.PG-07710 separam textos que dividiam o mesmo ID na v24.

Portabilidade (`REQ.PC`): nenhuma diferença de texto entre v24 e v26.

## v24 (contexto)
- Portabilidade: sistema de amortização no comparativo do crédito pessoal (REQ.PC-01500, IN BCB 760), aviso ao recusar contraproposta (REQ.PC-02801).
- Pix Automático: identificador do objeto da cobrança, início do ciclo e periodicidade (REQ.PG-01008 a REQ.PG-01010).
- Descrição do pagamento e checagens de saldo e limite retiradas de algumas jornadas (não do catálogo): confira a página do produto.

## Monitoramento da Jornada do Cliente
Fontes: `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/17o-ciclo-de-monitoramento-da-jornada-ux.md` e `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/gestao-dos-tickets-de-nao-conformidade.md`.

- 17º ciclo: dez/2026 a jan/2027, Guia v26.00.00, jornada **compartilhamento de dados PF via hybrid flow com hand-off**, transmissoras PF, alçada simples. A **CAIXA** está na lista de marcas.
- Não conformidade gera ticket. Prazo da instituição para corrigir: **10 dias úteis**. Reteste: 5 dias úteis.
- O SLA para em `EM CONTESTAÇÃO`, `ENCAMINHADO N3 ANÁLISE TÉCNICA`, `CORREÇÃO IMPLEMENTADA`, `EM VALIDAÇÃO DE EVIDÊNCIA` e `AGUARDANDO VALIDAÇÃO DA NÃO CONFORMIDADE`; **não** para em `IMPLEMENTADA CORREÇÃO PARCIAL`. Sobre `CORREÇÃO IMPLEMENTADA`, os anexos do Service Desk (24/11/2026) dizem que não pausa: ver a skill `ofb-operacao`.
- Evidência: de preferência vídeo em produção, com dados sensíveis tratados e a minutagem da correção.
- Data de publicação da v26: a página do 17º ciclo (atualizada em 08/12/2026) diz 08/10/2026; o índice do Guia v26 diz 29/10/2026, e o repositório de informes (atualizado em 28/12/2026) traz a v25 em 08/10/2026 e a v26 em 29/10/2026. A base não diz qual prevalece.
