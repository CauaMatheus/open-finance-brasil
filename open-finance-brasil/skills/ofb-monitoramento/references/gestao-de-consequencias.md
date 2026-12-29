# Gestão de consequências: do ticket ao Plano

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## Prazos

| Etapa | Prazo | Conta a partir de |
|---|---|---|
| Contestação | 5 dias úteis | abertura do ticket |
| Relatório de Situações de Desconformidade | 5 dias úteis | mudança da categoria de 3º nível para apresentação do relatório |
| Plano de Adequação | 10 dias úteis | fim do período de análise |
| Correção do Plano | 5 dias úteis | pedido da Associação |
| Avaliação Específica da Taxa de Conversão | 10 dias úteis | abertura do ticket |
| Diagnóstico por terceiro independente | 65 dias úteis | solicitação |

Na contestação, no Relatório, na correção do Plano, na Avaliação Específica e no diagnóstico: anexar ao ticket, alterar o status para `ENCAMINHADO PARA OPERAÇÃO DE MONITORAMENTO` e **salvar**. "Sem o devido salvamento, as alterações não são aplicadas."

Na autodeclaração do Plano (`conhecimento/docs/monit/plano-de-adequacao/_index.md`), registrar em Nota, anexar a evidência de ciência e **salvar**. "Não é necessária a alteração" para esse status: "O status deve ser mantido em AGUARDANDO IMPLEMENTAÇÃO N2". Se o prazo do SLA se encerrar com autodeclaração pendente, o ticket volta à instituição, que registra a autodeclaração em Nota, anexa a evidência de ciência, altera o status para `ENCAMINHADO PARA OPERAÇÃO DE MONITORAMENTO` e salva.

## Tipos de ticket
Fonte: `conhecimento/docs/monit/procedimento-operacional-padrao/analise-da-desconformidade-apontada-e-contes.md` (02/10/2026)

| Ticket | Categoria inicial |
|---|---|
| consolidador | Análise de Desconformidade |
| ocorrência reiterada (1ª ou 2ª) | Análise de Ocorrência Reiterada |
| avaliação específica | Avaliação Específica da Taxa de Conversão (corre à parte) |

## Contestação
- Vai nas Notas, com justificativa articulada e evidência objetiva. Discordância sem fundamento não é aceita.
- Fica separada do Relatório e do Plano.
- Novas interações não reiniciam o SLA. Encerrada a etapa, não cabe outra contestação.
- Aceita: o ticket é cancelado, ou só a métrica contestada sai. Recusada ou sem manifestação: segue para Relatório ou Plano.

## Relatório
Fonte: `conhecimento/docs/monit/procedimento-operacional-padrao/relatorio-de-situacoes-de-desconformidade.md`
- Conteúdo: descrição do ocorrido, solução adotada, ciência do diretor responsável (ou outro diretor estatutário).
- Ajustes voltam em `ENCAMINHADO N2 ATENDIMENTO`, no mesmo documento. O SLA para na fila da Associação e volta com o saldo.
- Não entregue: vira pedido de Plano.

## Plano de Adequação
Fonte: `conhecimento/docs/monit/plano-de-adequacao/_index.md` (versão 003, 29/10/2026). Modelo e guia na mesma pasta.

Quando: Relatório não entregue, ou ocorrência reiterada (nesse caso o Relatório nem é pedido).

Conteúdo: contexto, causa raiz, soluções, cronograma por métrica, controles mitigadores, assinatura do diretor. Se envolver o item 2.3, inclui a ação para cada ticket aberto fora do SLA.
- Mais de 30 dias: marcos intermediários obrigatórios. Mais de 180 dias: pode ter avaliação adicional.
- Em execução o status é `AGUARDANDO IMPLEMENTAÇÃO N2`, e só a Associação o altera.
- Cada ação exige autodeclaração até a data-marco, com concordância de ao menos uma das áreas de Governança, Riscos e Compliance.
- Enquanto o plano estiver **ativo** (prazos em dia), o item não gera novo ticket. Ticket aberto não significa plano ativo.

## Ocorrência reiterada

| | Janela geral | Jornada do Cliente |
|---|---|---|
| 1ª | mesmo item, em até três períodos de apuração após a desconformidade inicial | quatro ciclos; mesmo papel, público-alvo e marca |
| 2ª | nova desconformidade em até três períodos seguidos após o fim de um Plano | quatro ciclos; mesmos critérios |

Cada métrica reiterada gera ticket e Plano próprios.

## Comunicação ao Banco Central
Fonte: `conhecimento/docs/monit/procedimento-operacional-padrao/_index.md`. Ocorre quando:
1. o Plano não é apresentado no prazo;
2. o Plano está em execução sem resultado condizente;
3. há 2ª ocorrência reiterada.

A base não define multa nem valor de penalidade. Se perguntarem, diga isso e aponte a IN BCB 706.

## Avaliação específica e diagnóstico
Fonte: `conhecimento/docs/monit/procedimento-operacional-padrao/avaliacao-especifica-diagnostico.md`
- Gatilho no texto: taxa de conversão "inferior a 60%". Pode ser análise interna.
- Sem erro encontrado, encerra. Com erro técnico ou de jornada, exige diagnóstico de empresa independente, válido por 12 meses.
- Não é independente a empresa que presta serviço à instituição capaz de afetar o item avaliado.
- Não se abre novo ticket com diagnóstico aberto, em avaliação ou emitido há menos de 12 meses.
