# Jornada: portabilidade de crédito

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Guia de UX v26.00.00.
G = `conhecimento/docs/ux/v.26.00.00-guia-de-experiencia-d/`

IP = Proponente, IC = Credora, CP = crédito pessoal sem consignação, CF = consignado federal. API, estados e prazos de liquidação: skill `ofb-portabilidade-credito`.

| Produto | Jornada, gestão e notificações |
|---|---|
| CP | `conhecimento/docs/ux/v.26.00.00-credito-pessoal-sem-c/` |
| CF | `conhecimento/docs/ux/v.26.00.00-consignado-federal/` |
| Motivos de cancelamento | `conhecimento/docs/ux/v.26.00.00-anexos/v.26.00.00-motivos-de-cancelamento-do-pedido.md` |

Os requisitos `REQ.PC` não mudaram entre v24 e v26. As páginas de UX dentro da documentação das APIs apontam para versões anteriores do Guia: v.23.00.00 (CP) e v.22.00.01 (CF).

## Solicitação (IP)
- Só pessoa física (REQ.PC-00100).
- Sem consentimento, ou se ele expira em até **15 dias úteis**: levar à jornada de dados (REQ.PC-00200).
- Listar todos os contratos ativos consentidos (REQ.PC-00300) com credora, taxa, valor e número de parcelas, saldo devedor e número do contrato (REQ.PC-00400).
- Contrato com portabilidade em andamento, por Open Finance ou registradora: desabilitado e sinalizado (REQ.PC-00500, REQ.PC-00600).
- Avisar que garantias do contrato original **não são transferidas** (REQ.PC-01201).
- Jornada assíncrona: confirmar o envio e dar o prazo estimado (REQ.PC-01000, REQ.PC-01100).
- CF: tela sobre a autorização no SouGov. Se só o usuário pode autorizar, direcioná-lo e orientar o retorno (REQ.PC-00810 a REQ.PC-00830); se a instituição coleta, explicar a importância (REQ.PC-00840). Informar que a autorização vale 45 dias é recomendação (REC.PC-02500).

## Oferta (IP)
Comparativo obrigatório (REQ.PC-01500 no CP; REQ.PC-01501 no CF). No CP: saldo devedor; para/de; diferença mensal e total; novo prazo e prazo remanescente; nova parcela e parcela atual; nova taxa e taxa atual; novo CET e CET atual; datas da primeira e da última parcela; sistema de amortização. No CF a lista é a mesma, sem sistema de amortização.

- Destacar a diferença mensal e total, para mais, para menos ou nenhuma (REQ.PC-01600).
- Mostrar o prazo de aceite (REQ.PC-01800) e não obrigar decisão na hora (REQ.PC-02200).
- Proposta que aumenta o custo: dizer com clareza (REQ.PC-01900) e pedir **confirmação adicional** (REQ.PC-02000).

## Formalização (IP)
- Contrato completo para baixar (REQ.PC-02500); assinatura exclusivamente digital com autenticação, salvo exigência legal de assinatura física (REQ.PC-02600).
- Informar que a efetivação pode levar **até 5 dias úteis** (REQ.PC-02700).
- Contrato assinado disponível na hora (REQ.PC-02800); prazo de desistência quando aplicável (REQ.PC-02900).

## Contraproposta (IC)
- Oferta no canal digital (REQ.PC-03100); aceite ou recusa **só** nele, salvo assinatura física exigida (REQ.PC-03200).
- Prazo: até as **9h do 3º dia útil** após a disponibilização (REQ.PC-03300).
- Não obrigar resposta (REQ.PC-03400) e dizer que o silêncio segue com a proponente (REQ.PC-03500); no CP, se o usuário recusar, informar que a portabilidade seguirá com a proponente (REQ.PC-02801).
- Comparar contraproposta e proposta (REQ.PC-03600).

## Gestão: status

| Status | IP | IC | Permanência |
|---|---|---|---|
| Pedido em análise | sim | não | até concluir a análise (REQ.PC-04400) |
| Sem proposta disponível | sim | não | definida pela IP (REQ.PC-04900) |
| Proposta disponível | sim | não | no mínimo **dois dias** (REQ.PC-05200) |
| Portabilidade em andamento | sim | sim | até concluir ou cancelar |
| Portabilidade cancelada | sim | sim | **14 dias corridos** (REQ.PC-06200, REQ.PC-08000) |
| Portabilidade concluída | sim | sim | **14 dias corridos** (REQ.PC-06600, REQ.PC-08500) |

Fonte dos rótulos: REQ.PC-04100 (IP), REQ.PC-07000 (IC). A base não traz correspondência entre os estados da API e esses rótulos.

Motivos exibidos em "Portabilidade cancelada" na IP (REQ.PC-06300): Proposta recusada; Proposta expirada; Usuário cancelou a portabilidade; Proponente cancelou a portabilidade; Contraproposta aceita. Na IC: REQ.PC-08100.

- Desistência permitida antes da liquidação (REQ.PC-05800 na IP, REQ.PC-07600 na IC); em liquidação, desabilitar o cancelamento (REQ.PC-06000, REQ.PC-07800).
- Aviso sobre garantias na tela de detalhes. CP e CF: Pedido em análise (REQ.PC-04601). Só no CP: Proposta disponível (REQ.PC-05301), Portabilidade em andamento (REQ.PC-05601 na IP, REQ.PC-07501 na IC) e Portabilidade concluída (REQ.PC-06701 na IP, REQ.PC-08601 na IC).

## Notificações ativas
- IP: Proposta disponível, Proposta indisponível (assíncrona), Cancelamento e Efetivação (REQ.PC-03800).
- IC: contraproposta disponível (REQ.PC-03900).
Push, e-mail e SMS são citados como exemplos válidos.

## Diferenças para outras fontes
- Validade do consentimento: o Guia v26 (29/10/2026) manda levar à jornada de dados se ele "expirar em até 15 dias úteis a partir da data de solicitação" (REQ.PC-00200); o PRD do CP (02/10/2026) e o do CF (06/05/2026) pedem que esteja válido por, no mínimo, 15 dias **corridos** após a solicitação.
- Desistência no canal da IC. A base não diz qual prevalece:
  - Guia v26 (29/10/2026): permitir "antes da liquidação" (REQ.PC-07600) e, em fase de liquidação, "desabilitar a opção de cancelamento do pedido" (REQ.PC-07800).
  - Máquina de estados do CP (22/09/2026) e do CF (06/05/2026): "enquanto a solicitação estiver no estado PENDING".
  - PRD do CP (02/10/2026) e do CF (06/05/2026): "a qualquer momento antes de ocorrer a liquidação da operação", com prazo final no primeiro evento entre "9h do terceiro dia útil após a solicitação" e "atualização da máquina de estados pela instituição credora original".
- REQ.PC-03700 aparece como "Remoção total do catálogo" no changelog da v24, mas continua na página de jornada do CF na v26.
