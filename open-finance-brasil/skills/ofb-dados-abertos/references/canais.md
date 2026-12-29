# Canais de Atendimento (channels 2.1.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Spec: `conhecimento/specs/channels-2.1.0.md`, OpenAPI `conhecimento/openapi/channels/2.1.0.yaml`.
Página: `conhecimento/docs/da/v2.1.0-da-canais-de-atendimento/informacoes-gerais-canais-de-atendimento-v2.md` (2026-04-17).
Changelog: `conhecimento/docs/da/v2.1.0-da-canais-de-atendimento/changelog-da-canais-de-atendimento-v2.1.0-v2.md`.

## Versões 2.1.0 e 3.0.0

A página `conhecimento/docs/da/da-api-canais-de-atendimento/_index.md` traz a v2.1.0 fora do histórico. Existe também `conhecimento/openapi/channels/3.0.0.yaml`, que a página **não lista**: servidor em `channels/v1`, estrutura `data.brand.companies[]`, só resposta 200 e sem `page`/`page-size`. A 2.1.0 usa `/channels/v2` e `data[].participant`.

## Endpoints

| Endpoint | Conteúdo |
|---|---|
| `/banking-agents` | correspondentes bancários |
| `/branches` | dependências próprias |
| `/electronic-channels` | internet banking, app, chat |
| `/phone-channels` | centrais telefônicas, SAC, ouvidoria |
| `/shared-automated-teller-machines` | terminais de autoatendimento compartilhados |

## Preenchimento

- `branches.identification.type`: `AGENCIA`, `POSTO_ATENDIMENTO`, `POSTO_ATENDIMENTO_ELETRONICO`, `UNIDADE_ADMINISTRATIVA_DESMEMBRADA`. Dependência vinculada: `relatedBranch`.
- `branches.identification.checkDigit` é required: sem dígito, preencher `0` (informações gerais v2.1.0).
- `electronic-channels` `type`: `INTERNET_BANKING`, `MOBILE_BANKING`, `SAC`, `OUVIDORIA`, `CHAT`, `OUTROS`.
- `phone-channels` `type`: `CENTRAL_TELEFONICA`, `SAC`, `OUVIDORIA`, `OUTROS`.
- `type` `OUTROS` em canal eletrônico ou telefônico: `identification.additionalInfo` é de preenchimento obrigatório. Nos serviços de agências e desses dois canais, `additionalInfo` não é required: é "Texto livre para complementar informação relativa ao Serviço disponível, quando for selecionada a opção 'OUTROS_PRODUTOS_SERVICOS'".
- Horários em **UTC**: `openingTime`, `closingTime`.
- `weekday`: `DOMINGO`, `SEGUNDA_FEIRA`, `TERCA_FEIRA`, `QUARTA_FEIRA`, `QUINTA_FEIRA`, `SEXTA_FEIRA`, `SABADO`.
- CEP: campo `postCode`, pattern `^\d{8}$`, sem hífen.
- `isUnderestablishment` (correspondente) é obrigatório: indica substabelecimento.

### `services`: listas diferentes por endpoint

Cada serviço tem `name` e `code`, e os enums **não são os mesmos** entre correspondentes, agências e terminais compartilhados.

- Correspondentes, `code`: `RECEBE_ENCAMINHA_PROPOSTAS_ABERTURA_CONTAS`, `REALIZA_RECEBIMENTOS_PAGAMENTOS_TRANSFERENCIAS_ELETRONICAS`, `RECEBIMENTOS_PAGAMENTOS_QUALQUER_NATUREZA_EXECUCAO_CONTRATOS_CONVENIO`, `EXECUCAO_ATIVA_PASSIVA_ORDENS_PAGAMENTO`, `RECEBE_ENCAMINHA_PROPOSTAS_CREDITO_ARRENDAMENTO_MERCANTIL`, `RECEBE_PAGAMENTOS_RELACIONADOS_LETRAS_CAMBIO_ACEITE_INSTITUICAO`, `RECEBE_ENCAMINHA_PROPOSTAS_FORNECIMENTO_CARTAO_CREDITO`, `REALIZA_OPERACOES_CAMBIO`, `OUTROS`.
- Agências usam, por exemplo, `DEPOSITO_MOEDA_ESPECIE_CHEQUE`; terminais compartilhados, `DEPOSITA_MOEDA_ESPECIE_CHEQUE`.
- Nos terminais compartilhados há valores que em agências formam um só nome e ali aparecem partidos em dois (`TRANSFERENCIAS_ELETRONICAS_VISANDO_MOVIMENTACAO` e `CONTAS_DEPOSITOS_OU_PAGAMENTO_TITULARIDADE_CLIENTES`).

Listas completas: `grep -n -A20 'enum:' conhecimento/openapi/channels/2.1.0.yaml`.

## Contradições da página de campos regulatórios

`conhecimento/docs/da/da-api-canais-de-atendimento/campos-regulatorios-da-canais-de-atendimento.md` (2023-12-06) cita `postalCode` e `postalAddresses`; na spec 2.1.0 (2026-04-17) os nomes são `postCode` e `postalAddress`. A página também exige `urlComplementaryList` no participante de `/banking-agents`, campo que o schema da 2.1.0 não tem nesse endpoint (existe nos outros quatro, como campo não required). A base não diz qual prevalece.

## Mudança da 2.1.0 (x 2.0.1)

Somente o CNPJ alfanumérico: de `^\d{14}$` para `^[0-9A-Z]{12}[0-9]{2}$`, inclusive nos contratantes e na identificação dos correspondentes.
