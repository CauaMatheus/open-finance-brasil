# QR Codes na API payments 5.0.0

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte: `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-guias/liquidacao-de-qr-codes-via-api-pagamentos.md` (2026-06-01), conferida com `conhecimento/specs/payments-5.0.0.md`.

`APES` e `APDN` são os equivalentes NFC de `QRES` e `QRDN`: mesmas regras de preenchimento.

## Tabela de decisão

| Caso | `localInstrument` | `purpose` | `amount` | Alterável? | `payloadJWS` |
|---|---|---|---|---|---|
| Estático | `QRES`, `APES` | `IMMEDIATE`, `SINGLE_SCHEDULED`, `RECURRENT_SCHEDULED` (para `APES`, há conflito: ver abaixo) | Campo 54 do EMV, ou o informado pelo pagador | Só se o campo 54 estiver ausente | Não enviar |
| COB | `QRDN`, `APDN` | `IMMEDIATE` | `valor.original` | Se `valor.modalidadeAlteracao` = 1 | Obrigatório |
| COBV | `QRDN`, `APDN` | `IMMEDIATE`, `SINGLE_SCHEDULED` | Original − abatimentos − descontos + juros + multa | Não | Obrigatório |
| Saque estático | `QRES`, `APES` | `WITHDRAW` | Valor do saque | Sim (o Anexo A restringe: não, se o campo 54 já vier preenchido) | Não enviar |
| Saque dinâmico | `QRDN`, `APDN` | `WITHDRAW` | `valor.retirada.saque.valor` | Se `valor.retirada.saque.modalidadeAlteracao` = 1 | Obrigatório |
| Troco | `QRDN`, `APDN` | `CHANGE` | `valor.original` + `valor.retirada.troco.valor` | Só o troco, se `valor.retirada.troco.modalidadeAlteracao` = 1 | Obrigatório |

Valor divergente quando não é alterável: 422 `VALOR_INVALIDO`.

O guia (2026-06-01) lista `RECURRENT_SCHEDULED` também para `APES` na seção 1.1 e no Anexo A. A "Restrição de agendamento recorrente" do mesmo guia e a ficha (5.0.0, de 2026-05-05) dizem que apenas `MANU`, `DICT` ou `QRES` são permitidos com `schedule` diferente de `single`. A base não diz qual prevalece.

## Campos

| Campo | Estático | Dinâmico |
|---|---|---|
| `qrCode` | Obrigatório, string completa | Obrigatório |
| `proxy` | Campo 26 do EMV | `chave` do payload |
| `transactionIdentification` | TxId (62-05), se presente, até 25; se ausente, não preencher | `txid`, 26 a 35, obrigatório |
| `ibgeTownCode` | Opcional | Obrigatório em COBV |

## Identificar o dinâmico

| Tipo | Sinal no payload |
|---|---|
| COB | Sem `calendario.dataDeVencimento` e sem `valor.retirada` |
| COBV | Tem `calendario.dataDeVencimento` |
| Saque | `valor.retirada.saque`, com `valor.original` = `0.00` |
| Troco | `valor.retirada.troco`, com `valor.original` maior que `0.00` |

## Papéis

- A iniciadora acessa a URL do QR dinâmico, obtém o JWS e o envia inteiro (`header.payload.signature`) em `payloadJWS`.
- A detentora não é obrigada a consultar a URL, mas pode. Se o `txid` mudou, deve confiar no `payloadJWS`.
- A detentora valida `proxy` no DICT e a correspondência com `creditorAccount`.
- DPP de COBV: `/data/payment/date` (imediato) ou `/data/payment/schedule/single/date` (agendado).
- Saque estático: os dados do facilitador (FSS) vêm na string EMV de `qrCode`. Dinâmico: no `payloadJWS`.

## QR composto

- Só com dados de recorrência: não suportado pela API Pagamentos.
- Com cobrança (`QRES` ou `QRDN`) e recorrência: paga-se a cobrança, `IMMEDIATE` ou `SINGLE_SCHEDULED`. Sobre o Pix composto, `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos/escopo-da-api-de-pagamentos-v5.0.0-sv-pagame.md` diz: "Não é aplicável ao Open Finance a criação de recorrências de Pix Automático a partir deste tipo de QR Code".

## Erros típicos

| Código | Cenário |
|---|---|
| `PROPOSITO_INVALIDO` | `purpose` não serve ao payload (POST `/consents`) |
| `DATA_PAGAMENTO_INVALIDA` | Data fora dos limites do QR (POST `/consents`) |
| `COBRANCA_INVALIDA` | COBV vencida, COB expirada |
| `QRCODE_INVALIDO` | Estrutura corrompida ou não reconhecida |
| `VALOR_INVALIDO` | Valor divergente sem permissão de alteração |
