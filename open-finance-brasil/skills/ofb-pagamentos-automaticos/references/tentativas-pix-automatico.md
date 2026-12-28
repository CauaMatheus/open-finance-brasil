# Tentativas do Pix Automático

Caminhos relativos à raiz do plugin. Fontes: `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos/sv-api-pagamentos-automaticos/v2.2.1-sv-pagamentos-automaticos/informacoes-gerais-sv-pagamentos-automaticos/tentativas-intradia-e-extradia-para-pix-automatico-v2.2.1-sv-pagamento.md` (TENT) e `conhecimento/docs/especificacoes-de-apis/servicos-sv/sv-iniciacao-de-pagamentos-guias-de-implement/pix-automatico.md`. O retry é exclusivo de Pix Automático: para outro tipo de pagamento, 422 `NAO_PERMITIDO` (`conhecimento/specs/automatic-payments-2.2.1.md`).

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

- Valores atrasados só podem ser somados no próximo ciclo se o consentimento não tiver `fixedAmount`.
- Um exemplo de TENT admite reaproveitar o `endToEndId` no extradia após `SALDO_INSUFICIENTE`; a regra da página exige um novo. Seguir a regra.
