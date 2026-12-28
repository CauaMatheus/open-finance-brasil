# QR Codes na API payments 5.0.0

Caminhos relativos à raiz do plugin. Fonte: `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-guias-de-implement/liquidacao-de-qr-codes-via-api-pagamentos.md` (2026-06-01), conferida com `conhecimento/specs/payments-5.0.0.md`.

`APES` e `APDN` são os equivalentes NFC de `QRES` e `QRDN`: mesmas regras de preenchimento.

## Tabela de decisão

| Caso | `localInstrument` | `purpose` | `amount` | Alterável? | `payloadJWS` |
|---|---|---|---|---|---|
| Estático | `QRES`, `APES` | `IMMEDIATE`, `SINGLE_SCHEDULED`; `RECURRENT_SCHEDULED` só com `QRES` | Campo 54 do EMV, ou o informado pelo pagador | Só se o campo 54 estiver ausente | Não enviar |
| COB | `QRDN`, `APDN` | `IMMEDIATE` | `valor.original` | Se `valor.modalidadeAlteracao` = 1 | Obrigatório |
| COBV | `QRDN`, `APDN` | `IMMEDIATE`, `SINGLE_SCHEDULED` | Original − abatimentos − descontos + juros + multa | Não | Obrigatório |
| Saque estático | `QRES`, `APES` | `WITHDRAW` | Valor do saque | Sim (o Anexo A restringe: não, se o campo 54 já vier preenchido) | Não enviar |
| Saque dinâmico | `QRDN`, `APDN` | `WITHDRAW` | `valor.retirada.saque.valor` | Se `valor.retirada.saque.modalidadeAlteracao` = 1 | Obrigatório |
| Troco | `QRDN`, `APDN` | `CHANGE` | `valor.original` + `valor.retirada.troco.valor` | Só o troco, se `valor.retirada.troco.modalidadeAlteracao` = 1 | Obrigatório |

Valor divergente quando não é alterável: 422 `VALOR_INVALIDO`.

O guia lista `RECURRENT_SCHEDULED` também para `APES`, mas a restrição do próprio guia e da ficha admite apenas `MANU`, `DICT` e `QRES`.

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
- Com cobrança (`QRES` ou `QRDN`) e recorrência: paga-se a cobrança, `IMMEDIATE` ou `SINGLE_SCHEDULED`. Pix Automático é outra API: skill ofb-pagamentos-automaticos.

## Erros típicos

| Código | Cenário |
|---|---|
| `PROPOSITO_INVALIDO` | `purpose` não serve ao payload (POST `/consents`) |
| `DATA_PAGAMENTO_INVALIDA` | Data fora dos limites do QR (POST `/consents`) |
| `COBRANCA_INVALIDA` | COBV vencida, COB expirada |
| `QRCODE_INVALIDO` | Estrutura corrompida ou não reconhecida |
| `VALOR_INVALIDO` | Valor divergente sem permissão de alteração |
