# Regras de negócio e prazos

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes principais:
- PRD-CP: `conhecimento/docs/pc/documentacao-negocial-api-portab/documento-de-requisitos-do-produto-prd-api-p.md` (v1.1.0, 02/10/2026)
- ME-CP: `conhecimento/docs/pc/documentacao-tecnica-api-portabi/maquina-de-estados-api-portabilidade-de-cred.md` (22/09/2026)
- VIG-CP: `conhecimento/docs/ops/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.md` (15/10/2026)
- PIL-CP: `conhecimento/docs/ops/criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consi.md`
- ONB-C: `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-credora-de-credito.md`; ONB-P: `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-proponente-de-credito.md`

## Quem participa
- Credora obrigatória (PRD-CP): instituições do S1 e S2; instituições com mais de 5 milhões de clientes; e a instituição financeira que participar do compartilhamento de dados, mesmo que S3, S4 ou S5. A obrigatoriedade "se estende às demais instituições pertencentes ao mesmo conglomerado financeiro". O índice da API (24/08/2026) escreve "Participação obrigatória para instituições do S1, S2 com mais de 5M de clientes"; o PRD (02/10/2026) lista "instituições do S1 e S2" e "instituições com +5 milhões de clientes" em itens separados.
- Proponente é papel voluntário e exige atuar também como credora (ONB-P).
- Só contratos de pessoa física, sem mudança de modalidade.

## Elegibilidade e garantias (CP 1.1.0)
- Contrato CADOC 3040 domínio 02, subdomínio 03, sem bloqueio na registradora ou no OFB: `isEligible = TRUE`; caso contrário `FALSE`.
- Garantia não torna o contrato inelegível. A portabilidade "não contempla a transferência da garantia vinculada ao contrato de origem"; a baixa cabe à credora, após a conclusão da portabilidade, quando aplicável, fora das APIs do OFB (PRD-CP). Cabe à proponente definir as características da nova operação, "inclusive quanto à existência ou não de garantia"; se houver, "essa garantia será constituída em processo próprio, independente da portabilidade do Open Finance" (PRD-CP). Proponente e credora devem informar ao cliente, na jornada e na área de gestão, que as garantias do contrato de origem não são transferidas (VIG-CP). Não há restrição a "uma contraproposta com garantia para um contrato originalmente sem garantia" (PRD-CP).
- Contrato em atraso: a decisão de aceitar é da proponente (PRD-CP).
- Pedidos simultâneos (OFB e registradora) seguem a ordem de solicitação.

## Proposta (PRD-CP §3.1.6)
- Prazo igual ou inferior ao do contrato original. Proposta fora disso deve ser bloqueada e não exibida. Nas perguntas e respostas (seção 6), sobre o número de parcelas: "Deve considerar apenas as parcelas restantes, nunca ultrapassando o contrato original."
- Valor não excede o saldo devedor. Sem troco.
- Mesma periodicidade.
- Carência é permitida.
- Não há mais regra para valor de parcela a maior, por orientação do regulador em reunião de 05/12.
- Comparativo obrigatório: saldo devedor; de/para; diferença das parcelas; diferença total do somatório das parcelas; novo prazo e prazo remanescente; nova parcela e parcela atual; nova taxa e taxa atual; novo CET e CET atual; datas da primeira e da última parcela do novo contrato.
- Abandono: a proponente escolhe se retoma na seleção de contratos ou na apresentação da proposta. Para retomar na apresentação da proposta, "as condições operacionais apresentadas inicialmente precisam estar ativas".

## Consentimento
- Validade mínima de 15 dias corridos após a solicitação (PRD-CP). O Guia de UX v26 fala em 15 dias úteis: ver SKILL.md, armadilha 14.
- Revogar o consentimento de dados não cancela uma portabilidade em curso.

## Linha do tempo (CP)

| Momento | O que acontece |
|---|---|
| D (qualquer hora) | pedido em RECEIVED |
| 00:00 do próximo dia útil | PENDING; começa a contagem de 3 dias úteis |
| até 09:00 do 3º dia útil | último instante para aceite de contraproposta |
| até 10:00 do 3º dia útil | credora move para ACCEPTED_SETTLEMENT_IN_PROGRESS |
| mesmo dia | proponente liquida por STR0052, dentro da grade da STR |
| até 2 dias úteis | credora valida e conclui, ou aponta PAYMENT_ISSUE |

- Mudanças de estado após 10:00 valem no próximo dia útil. A credora pode antecipar a liberação, também até 10:00.
- Dias úteis no CP desconsideram feriados nacionais. No CF, feriados bancários.
- **Divergência de contagem**: a máquina (22/09/2026) conta os 2 dias úteis da entrada em ACCEPTED_SETTLEMENT_COMPLETED; o PRD (02/10/2026) conta "a partir do próximo dia útil, independentemente do horário em que o pagamento seja realizado". A base não diz qual prevalece.
- Credora que não responde em 3 dias úteis está em inconformidade; o pedido fica "pendente de liquidação até atualização obrigatória de status", e os casos de inconformidade "serão notificados ao Banco Central" (PRD-CP).

## Contraproposta e retenção
- Quantas a credora quiser, por qualquer canal; aceite válido só no canal digital dela.
- Uma contraproposta apresentada não pode ser retirada antes das 9h do 3º dia útil (PRD-CP).
- Não pode ser refinanciamento (PRD-CP).
- Aceita: REJECTED, `rejectedBy = CREDORA`, `RETENCAO_DO_CLIENTE`, com `statusReason.digitalSignatureProof`.

## Cancelamento e desistência

| Estado | Canal da credora | Canal da proponente |
|---|---|---|
| RECEIVED | sim | sim |
| PENDING | sim | sim |
| ACCEPTED_SETTLEMENT_IN_PROGRESS | não | sim, antes da liquidação |
| ACCEPTED_SETTLEMENT_COMPLETED em diante | não | não |

- A credora é obrigada a oferecer o cancelamento no seu canal digital (PRD-CP).
- **Divergência**: o PRD (02/10/2026) admite a desistência "a qualquer momento antes de ocorrer a liquidação da operação", nos dois canais, e também diz que o prazo final é "até o primeiro evento entre: (i) 9h do terceiro dia útil após a solicitação ou (ii) atualização da máquina de estados pela instituição credora original". A máquina de estados (22/09/2026) permite cancelar em ACCEPTED_SETTLEMENT_IN_PROGRESS só pela proponente e antes da liquidação. Na especificação 1.1.0 (01/10/2026), o `/cancel` é aceito em RECEIVED, PENDING ou ACCEPTED_SETTLEMENT_IN_PROGRESS. A base não diz qual prevalece.

## Liquidação
- STR0052, com os dados bancários de `account-data`. Sobre o saldo, o PRD tem dois textos: a seção 3.1.2 diz que a proponente "poderá efetuar o pagamento com base no saldo devedor e nos dados contratuais previamente capturados"; a 3.3.1, que ela "deverá consultar as APIs de Operações de Crédito para consultar o saldo devedor atualizado e também os dados bancários antes da execução da STR". A base não diz qual prevalece.
- Saldo atualizado mais de 15% acima do informado: a proponente pode desistir com `SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE`.
- `POST .../payment`: "recomenda-se que a proponente comunique a liquidação" na máquina de estados (22/09/2026); "a instituição proponente deve notificar a instituição credora original" no PRD (02/10/2026). A base não diz qual prevalece.
- Divergência: a credora estorna o valor integral por STR0010, motivo 85, e move para PAYMENT_ISSUE. A proponente corrige com nova transferência e novo POST; "antes de realizar a nova transferência de recursos, a instituição proponente deve realizar uma nova consulta ao saldo devedor" (PRD-CP).
- Sem liquidação: REJECTED com `PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO`.
- Registros da portabilidade: guarda mínima de 5 anos (PRD-CP).

## Motivo x responsável (ME-CP)

| Estado | Motivo | `rejectedBy` |
|---|---|---|
| REJECTED | POLITICA_DE_CREDITO, SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE | PROPONENTE |
| REJECTED | RETENCAO_DO_CLIENTE, CONTRATO_JA_LIQUIDADO, DECURSO_DO_PRAZO_PARA_PAGAMENTO, PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO, PORTABILIDADE_EM_ANDAMENTO, MODALIDADE_DA_OPERACAO_INCOMPATIVEL, CLIENTE_COM_ACAO_JUDICIAL | CREDORA |
| REJECTED | OUTROS | CREDORA ou PROPONENTE |
| CANCELLED | CANCELADO_PELO_CLIENTE | USUARIO |
| PAYMENT_ISSUE | DIVERGENCIA_DE_PAGAMENTO_EFETUADO, OUTROS | CREDORA |

## Disputas (PRD-CP §3.2.4)

| Cenário | Responsável inicial |
|---|---|
| Saldo devedor muito superior ao esperado | Credora |
| Dados bancários incorretos por culpa da credora | Credora |
| Dados bancários indisponíveis | Credora |
| Liquidação não identificada | Proponente |
| Pagamento a menor ou a maior | Proponente |
| Liquidação fora do prazo | Proponente |
| Dados bancários incorretos por culpa da proponente | Proponente |

## Vigência da 1.1.0 (VIG-CP)
- Go live: 03/11/2026.
- FVP Manual das credoras: 09/11 a 13/11/2026; notificações a partir de 16/11/2026.
- Grupo 1 (fornecedor com conta/produto) executa testes de curta e longa duração; Grupo 2 só curta duração, com execução própria.
- Quem já operava a 1.0.0 não refaz validação de UX nem engajamento. Quem entra depois cumpre os critérios completos, inclusive pareamento na PCM de 95% ou mais.

## Piloto e abertura gradual (PIL-CP)
- Piloto da 1.0.0: 03/11/2025 a 01/02/2026. A Caixa consta também como proponente.
- Liberação gradual das proponentes com jornada validada até 05/01/2026: até 1% ou 2.000.000 de clientes a partir de 01/12/2025; até 10% ou 20.000.000 a partir de 05/01/2026; até 50% ou 100.000.000 a partir de 19/01/2026; 100% a partir de 02/02/2026 (Go Live).
- Com jornada validada a partir de 06/01/2026: até 1% ou 2.000.000 de clientes a partir da validação; até 10% ou 20.000.000 duas semanas depois; até 50% ou 100.000.000 quatro semanas depois; 100% seis semanas depois.
- Só a Caixa: 07/04/2026 (até 1% ou 2.000.000 de clientes), 22/04 (até 10% ou 20.000.000), 05/05 (até 50% ou 100.000.000), 19/05 (100%; "A data poderá ser revista, conforme eventual solicitação da proponente").
- Engajamento: 10 portabilidades concluídas por proponente, 5 por credora.
- ONB-C (10/09/2026) cita o plano "Credit Portability API - v1.0.0 - Personal - Open FVP"; VIG-CP (15/10/2026) traz os testes da versão 1.1.0.
