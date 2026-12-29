# Câmbio do cliente (exchanges 1.1.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Spec: `conhecimento/specs/exchanges-1.1.0.md`, OpenAPI `conhecimento/openapi/exchanges/1.1.0.yaml`.
Orientações: `conhecimento/docs/dc/dc-api-cambio/orientacoes-dc-cambio.md` (2025-04-23). Gerais: `conhecimento/docs/dc/1.1.0-dc-cambio/informacoes-gerais-dc-cambio-1.1.0.md`.
Não confundir com `exchange` (singular, sem consentimento), que é Dados Abertos: skill `ofb-dados-abertos`.

## Endpoints

Base `/open-banking/exchanges/v1`.
Permission única: `EXCHANGES_READ`. Defasagem máxima em relação ao canal: uma hora.

| Endpoint | Limite/mês |
|---|---|
| `/operations` | 30 |
| `/operations/{operationId}` | 8 |
| `/operations/{operationId}/events` | 30 |

As orientações citam o caminho como `/exchanges`; o da spec é `/operations`.

## Recurso

- `resourceId` = `operationId`.
- Entram: operações abertas, canceladas ou liquidadas em até 12 meses antes do consentimento, com todos os eventos, mesmo que contratadas antes desse prazo; e as contratadas durante a vigência.
- Não entram: canceladas ou liquidadas em período maior que 12 meses anterior ao início do consentimento; as de "clientes que estão sob algum tipo de bloqueio conforme políticas internas das instituições"; e as **anuladas**.
- Passa a `UNAVAILABLE` ao completar 12 meses da liquidação ou do cancelamento (RN002).
- Cliente sem operação: Resources 200 com lista vazia (RN008).

## Operação x eventos

A operação original é fotografia da contratação. **Só** `operationOutstandingBalance` e `dueDate` são atualizados nela. Qualquer outra alteração vai em `/events`.

| `eventType` | Significado |
|---|---|
| `1` | Contratação |
| `2` | Alteração |
| `3` | Cancelamento |
| `4` | Liquidação |
| `5` | Baixa de valor a liquidar |
| `6` | Restabelecimento de baixa |
| `9` | Anulação |

O enum é string e não tem `7` nem `8`.

## Campos condicionais

| Campo | Regra |
|---|---|
| `operationOutstandingBalance` | obrigatório em operação de liquidação futura; em eventos, para `eventDate` a partir de 15/04/2024 |
| `localCurrencyAdvancePercentage` | obrigatório em operação de liquidação futura; 6 casas decimais (0.150000 = 15%) |
| `vetAmount` | obrigatório em câmbio pronto até US$ 100.000 |
| `intermediaryInstitutionCnpjNumber` | obrigatório se houver intermediadora; exige também `intermediaryInstitutionName` |
| `operationNumber` | enviar após o registro no Sistema de Câmbio, quando disponível |
| `operationCategoryCode` | códigos de natureza da Resolução 277 ou da Circular 3690, conforme o contrato |
| `foreignPartie` (eventos) | opcional se `deliveryForeignCurrency` for `ESPECIE_CHEQUES_VIAGEM` ou `CARTAO_PREPAGO`, ou se `eventType` for diferente de 4; se a transmissora possuir o dado, enviar |

`operationType`: `COMPRA`, `VENDA`.

`deliveryForeignCurrency`: `CONTA_DEPOSITO_MOEDA_ESTRANGEIRA_PAIS`, `CONTA_DEPOSITO_OU_PAGAMENTO_EXPORTADOR_INSTITUICAO_EXTERIOR`, `ESPECIE_CHEQUES_VIAGEM`, `CARTAO_PREPAGO`, `TELETRANSMISSAO`, `SEM_MOVIMENTACAO_VALORES`, `DEMAIS`, `CARTA_CREDITO_A_VISTA`, `CARTA_CREDITO_A_PRAZO`, `CONTA_DEPOSITO`, `CHEQUE`, `TITULOS_VALORES`, `SIMBOLICA`, `CONTA_DEPOSITO_EXPORTADOR_MANTIDA_NO_EXTERIOR`, `CONVENIO_PAGAMENTOS_E_CREDITOS_RECIPROCOS`, `OUTRO_NAO_MAPEADO_OFB`.
Atenção: em Dados Abertos os valores são outros (`CARTAO_PRE_PAGO`, `TELETRANSMISSAO_SWIFT`).

## Mudanças da 1.1.0 (x 1.0.0)

CNPJ alfanumérico; `foreignPartieName` de 80 para 120 caracteres. Fonte: `conhecimento/docs/dc/1.1.0-dc-cambio/changelog-dc-cambio-v1.1.0-v1.0.0.md`.
