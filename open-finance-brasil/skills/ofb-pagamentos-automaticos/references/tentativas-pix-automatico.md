# Tentativas do Pix Automático

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/docs/sv/informacoes-gerais-sv-pagamentos-2114125847/tentativas-intradia-e-extradia-para-pix-auto.md` (TENT) e `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-guias/pix-automatico.md`. O retry é exclusivo de Pix Automático: para outro tipo de pagamento, 422 `NAO_PERMITIDO` (`conhecimento/specs/automatic-payments-2.2.1.md`).

## Intradia

| Momento | Regra |
|---|---|
| 0h às 8h | 1ª janela de liquidação |
| Até 12h | A iniciadora envia novo `endToEndId` pelo retry, se o motivo exigir |
| 18h às 21h | 2ª janela |

- Motivo exige novo `endToEndId`: o pagamento falho vai para `RJCT` e o novo fica `SCHD`. É a única situação em que se agenda para o mesmo dia.
- Motivo não exige: a detentora tenta de novo sozinha; o pagamento segue `SCHD` até falhar na 2ª janela.
- A detentora pode fazer tentativas adicionais no dia (TENT cita a IN BCB 513).

## Extradia

- Depende de `isRetryAccepted` verdadeiro no consentimento (`conhecimento/specs/automatic-payments-2.2.1.md`) e de solicitação expressa do recebedor.
- Até três tentativas, em datas diferentes, em 7 dias corridos (5 se o intervalo for semanal), até a véspera do novo ciclo.
- Enviar até 23h59 do dia anterior à nova data.
- Mudam apenas `endToEndId`, data e `originalRecurringPaymentId` (no path). Em cada data valem as mesmas janelas intradia.

## Tabela por motivo de falha

"Contabiliza": conta como tentativa. "Novo id": exige novo `endToEndId` no intradia.

| Motivo | Contabiliza | Permite intradia | Novo id |
|---|---|---|---|
| `NAO_INFORMADO` | SIM | SIM | SIM |
| `PAGAMENTO_RECUSADO_SPI` | SIM | SIM | SIM |
| `FALHA_INFRAESTRUTURA_SPI` | SIM | SIM | SIM |
| `FALHA_INFRAESTRUTURA_ICP` | SIM | SIM | SIM |
| `FALHA_INFRAESTRUTURA_PSP_RECEBEDOR` | SIM | SIM | SIM |
| `SALDO_INSUFICIENTE` | SIM | SIM | NÃO |
| `VALOR_ACIMA_LIMITE` | SIM | SIM | NÃO |
| `PAGAMENTO_RECUSADO_DETENTORA` | SIM | SIM | NÃO |
| `FALHA_INFRAESTRUTURA_DETENTORA` | SIM | NÃO | NÃO |
| `LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO` (2) | SIM | NÃO | NÃO |
| `DETALHE_TENTATIVA_INVALIDO` | NÃO | SIM | NÃO |
| `VALOR_INVALIDO` | NÃO | NÃO | NÃO |
| `PAGAMENTO_DIVERGENTE_CONSENTIMENTO` | NÃO | NÃO | NÃO |
| `DETALHE_PAGAMENTO_INVALIDO` (incluído na 2.2.1) | NÃO | NÃO | NÃO |
| `CONSENTIMENTO_INVALIDO`, `TITULARIDADE_INCONSISTENTE`, `FORA_PRAZO_PERMITIDO`, `PERMISSAO_INSUFICIENTE` | N/A | NÃO | NÃO |
| `LIMITE_TENTATIVAS_EXCEDIDO` (2), `CONSENTIMENTO_REVOGADO` (2) | N/A | NÃO | NÃO |
| `LIMITE_PERIODO_VALOR_EXCEDIDO` (1), `LIMITE_PERIODO_QUANTIDADE_EXCEDIDO` (1), `LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO` (1) | N/A | NÃO | NÃO |

(1) Exclusivo de Transferências Inteligentes. (2) Ocorre só no agendamento.

`CONSENTIMENTO_REVOGADO` não está em nenhum enum do YAML 2.2.1, e `PERMISSAO_INSUFICIENTE` só está no do PATCH de consentimento.

## Outros pontos

- O recebedor pode consolidar os valores em atraso e incluí-los na próxima cobrança do novo ciclo, desde que respeitados os limites do consentimento e da conta do pagador, e desde que o consentimento não possua um valor fixo (`fixedAmount`).
- `endToEndId` no extradia: TENT (2026-09-08) se contradiz. No exemplo de `SALDO_INSUFICIENTE`: "O mesmo e2eID pode ser usado na nova tentativa intradia ou extradia". Na regra do fluxo extradia, o novo pagamento pode alterar apenas "novo e2eID; adição do originalRecurringPaymentId; e nova data". A base não diz qual prevalece.
