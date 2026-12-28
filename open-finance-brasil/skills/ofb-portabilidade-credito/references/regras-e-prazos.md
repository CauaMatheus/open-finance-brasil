# Regras de negócio e prazos

Caminhos relativos à raiz do plugin. Fontes principais:
- PRD-CP: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-negocial-api-portabilidade-de-cr/documento-de-requisitos-do-produto-prd-api-portabilidade-de-credito-v1.md` (v1.1.0, 02/10/2026)
- ME-CP: `conhecimento/docs/especificacoes-de-apis/portabilidade-de-credito-pc/pc-api-credito-pessoal-sem-consignacao/documentacao-tecnica-api-portabilidade-de-cre/maquina-de-estados-api-portabilidade-de-credito.md` (22/09/2026)
- VIG-CP: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.1.0.md` (15/10/2026)
- PIL-CP: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consignacao-v1.0.0.md`
- ONB-C: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-onboarding/onboarding-de-credora-de-credito.md`; ONB-P: `conhecimento/docs/diretrizes-tecnicas-e-operacionais/politica-de-testes-em-producao/criterios-de-onboarding/onboarding-de-proponente-de-credito.md`

## Quem participa
- Credora obrigatória: S1, S2 e instituições com mais de 5 milhões de clientes (PRD-CP). O índice da API escreve "S1, S2 com mais de 5M", o que pode ser lido como condição cumulativa; o PRD lista os casos em separado.
- Proponente é papel voluntário e exige atuar também como credora (ONB-P).
- Só contratos de pessoa física, sem mudança de modalidade.

## Elegibilidade e garantias (CP 1.1.0)
- Contrato CADOC 3040 domínio 02, subdomínio 03, sem bloqueio na registradora ou no OFB: `isEligible = TRUE`; caso contrário `FALSE`.
- Garantia não torna o contrato inelegível. Ela não migra: a proponente concede crédito sem garantia e a credora dá baixa fora do OFB. Proponente e credora devem informar isso ao cliente na jornada e na área de gestão (VIG-CP). A contraproposta pode manter garantia (PRD-CP).
- Contrato em atraso: a decisão de aceitar é da proponente (PRD-CP).
- Pedidos simultâneos (OFB e registradora) seguem a ordem de solicitação.

## Proposta (PRD-CP §3.1.6)
- Prazo igual ou inferior ao do contrato original. Proposta fora disso deve ser bloqueada e não exibida.
- Valor não excede o saldo devedor. Sem troco.
- Mesma periodicidade.
- Carência é permitida.
- Não há mais regra para valor de parcela a maior, por orientação do regulador em reunião de 05/12.
- Comparativo obrigatório: saldo devedor; de/para; diferença das parcelas; diferença total do somatório das parcelas; novo prazo e prazo remanescente; nova parcela e parcela atual; nova taxa e taxa atual; novo CET e CET atual; datas da primeira e da última parcela do novo contrato.
- Abandono: a proponente escolhe se retoma na seleção de contratos ou na apresentação da proposta.

## Consentimento
- Validade mínima de 15 dias corridos após a solicitação.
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
- **Divergência de contagem**: a máquina conta os 2 dias úteis da entrada em ACCEPTED_SETTLEMENT_COMPLETED; o PRD conta do próximo dia útil após o pagamento. A base não reconcilia. Adote o mais restritivo ao planejar.
- Credora que não responde em 3 dias úteis está em inconformidade, o que pode ser notificado ao BCB (PRD-CP).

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
- **Divergência**: o PRD diz que a desistência acaba às 9h do 3º dia útil ou na atualização da máquina, o que vier primeiro; a máquina de estados e a especificação ainda permitem cancelar em ACCEPTED_SETTLEMENT_IN_PROGRESS pela proponente. Implemente o PATCH conforme a especificação.

## Liquidação
- STR0052, valor integral do saldo atualizado, dados de `account-data`.
- Saldo atualizado mais de 15% acima do informado: a proponente pode desistir com `SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE`.
- `POST .../payment`: "recomenda-se" na máquina de estados, "deve" no PRD. Envie sempre.
- Divergência: a credora estorna o valor integral por STR0010, motivo 85, e move para PAYMENT_ISSUE. A proponente corrige com nova transferência e novo POST.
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
- Abertura: 07/04/2026 (1%), 22/04 (10%), 05/05 (50%), 19/05 (100%).
- Engajamento: 10 portabilidades concluídas por proponente, 5 por credora.
- ONB-C (10/09/2026) ainda cita o plano de testes da 1.0.0; para plano vigente, siga VIG-CP.
