# Dados Cadastrais (customers 2.3.0)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).
Spec: `conhecimento/specs/customers-2.3.0.md`, OpenAPI em `conhecimento/openapi/customers/2.3.0.yaml`.
Regras gerais: `conhecimento/docs/dc/v2.3.0-dc-dados-cadastrais/informacoes-gerais-dc-dados-cadastrais-v2.3.md` (2026-02-09).
Orientações: `conhecimento/docs/dc/dc-api-dados-cadastrais/orientacoes-dc-dados-cadastrais.md` (2024-09-04, anteriores à 2.3.0).

## Endpoints e permissions

Base `/open-banking/customers/v2`. Todos GET, sem id de recurso.

| Endpoint | Permission |
|---|---|
| `/personal/identifications` | `CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ` |
| `/personal/qualifications` e `/personal/financial-relations` | `CUSTOMERS_PERSONAL_ADITTIONALINFO_READ` |
| `/business/identifications` | `CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ` |
| `/business/qualifications` e `/business/financial-relations` | `CUSTOMERS_BUSINESS_ADITTIONALINFO_READ` |

`ADITTIONALINFO` é a grafia oficial (dois T, um D). Não corrigir.
Qualifications e financial-relations não declaram resposta 422 na spec.

## Regras de recurso (RN001 a RN006, orientações de 2024-09-04)

1. Cadastro **não gera recurso** na API Resources. A situação de múltiplas alçadas é reportada na própria API de cadastro, por HTTP 403.
2. Consentimento só com permissões cadastrais: Resources responde 200 com lista vazia.
3. Resources ainda preparando a lista: 202 com body vazio; a receptora faz polling.
4. Sem cadastro unificado, a transmissora "poderá entregar mais de um registro". No caso de PJ, deve indicar em `companiesCnpj` o CNPJ das empresas que usam o cadastro.
5. Com cadastro unificado das empresas da marca, a transmissora "poderá entregar apenas um registro", devendo indicar em `companiesCnpj` o CNPJ das empresas que usam o cadastro.
6. Exigir múltipla alçada para dados cadastrais fica a critério da transmissora.

### Codes do 403: a base se contradiz

| Situação | Orientações (2024-09-04) | Informações gerais v2.3.0 (2026-02-09) |
|---|---|---|
| Aguardando alçada | `STATUS_RESOURCE_PENDING_AUTHORISATION` | `STATUS_PENDING_AUTHORISATION` |
| Temporariamente indisponível | `STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE` | `STATUS_TEMPORARY_UNAVAILABLE` |
| Indisponível | `STATUS_RESOURCE_UNAVAILABLE` | `STATUS_UNAVAILABLE` |

Na página de informações gerais os dois primeiros aparecem com um espaço após o sublinhado (`STATUS_PENDING_ AUTHORISATION`). O schema 2.3.0 não fecha enum de `code`. O BCLOG-F02-215 (2024-06-03), que lista a API Customers, traz `STATUS_RESOURCE_PENDING_AUTHORISATION`, `STATUS_RESOURCE_UNAVAILABLE` e `STATUS_RESOURCE_TEMPORARILY_UNAVAILABLE`, com a orientação "Utilizar o formato com letras maiúsculas". A base não diz qual prevalece.

## Campos que geram dúvida

### Identificação PF
- `civilName` acima de 70 caracteres (spec 2.3.0): "devem ser mantidos o primeiro e o último nome completos, realizando abreviação progressiva dos nomes intermediários"; se ainda exceder, "aplicar truncamento simples ao final do campo". Não utilizar reticências.
- `cpfNumber` obrigatório quando não houver passaporte, e vice-versa.
- `maritalStatusCode`: `SOLTEIRO`, `CASADO`, `VIUVO`, `SEPARADO_JUDICIALMENTE`, `DIVORCIADO`, `UNIAO_ESTAVEL`, `OUTRO`. Com `OUTRO`, preencher `maritalStatusAdditionalInfo`.
- `otherDocuments[].type`: `CNH`, `RG`, `NIF`, `RNE`, `OUTROS`. `filiation[].type`: `MAE`, `PAI`.
- Telefones: `type` `FIXO`, `MOVEL`, `OUTRO` (complementar com `additionalInfo`); `countryCallingCode` obrigatório quando diferente de 55; `number` com pattern `^([0-9]{6,13})$`.
- Um BCLOG antigo (216, em `conhecimento/docs/apis/problemas-conhecidos-fase-2/v2.0.1-problemas-conhecidos.md`, 2024-06-03) orientava, "até publicação do ajuste", não compartilhar telefone com DDI diferente de 55, com a explicação de que o pattern `^([0-9]{8,11})$` "não é adequado para telefones de alguns países". Na 2.3.0 o pattern é `^([0-9]{6,13})$` e `countryCallingCode` é obrigatório quando diferente de 55.

### Identificação PJ
- `companyName` passou de 70 para 144 caracteres na 2.3.0.
- `parties[]` representa o quadro societário e administradores: `personType` `PESSOA_NATURAL`/`PESSOA_JURIDICA`; `type` `SOCIO`/`ADMINISTRADOR`; `documentType` `CPF`, `PASSAPORTE`, `OUTRO_DOCUMENTO_VIAGEM`, `CNPJ`.
- `shareholding`: pattern `^[01]\.\d{6}$` (1.000000 = 100%). O sócio só deve ser informado com participação igual ou superior a 25%; o campo é obrigatório quando `type` for `SOCIO` e a participação for maior que 25%.

### Qualificação
- `employers[]` (`cnpjCpf`, `name`) é novo em `/personal/qualifications` na 2.3.0. No beta.1 eram campos soltos (`employerCnpjCpf`, `employerName`).
- `occupationCode`: `RECEITA_FEDERAL`, `CBO`, `OUTRO`. `occupationDescription` é obrigatório se `occupationCode` for enviado; para `RECEITA_FEDERAL` e `CBO` vai só o código.
- `informedIncome.frequency` e `informedRevenue.frequency`: `DIARIA`, `SEMANAL`, `QUINZENAL`, `MENSAL`, `BIMESTRAL`, `TRIMESTRAL`, `SEMESTRAL`, `ANUAL`, `OUTROS`.
- `economicActivities[].code`: CNAE com 7 dígitos; uma única atividade com `isMain` true.

### Relacionamento financeiro
- `startDate`: menor valor entre DOC 3040 e CCS.
- `productsServicesType`: `CONTA_DEPOSITO_A_VISTA`, `CONTA_POUPANCA`, `CONTA_PAGAMENTO_PRE_PAGA`, `CARTAO_CREDITO`, `OPERACAO_CREDITO`, `SEGURO`, `PREVIDENCIA`, `INVESTIMENTO`, `OPERACOES_CAMBIO`, `CONTA_SALARIO`, `CREDENCIAMENTO`, `OUTROS`. Com `OUTROS`, preencher `productsServicesTypeAdditionalInfo`.
- `procurators[].type`: `REPRESENTANTE_LEGAL`, `PROCURADOR`.
- `accounts[].subtype` (PF): `INDIVIDUAL`, `CONJUNTA_SIMPLES`, `CONJUNTA_SOLIDARIA`.
- `accounts[].checkDigit` continua required aqui, embora na API Contas 2.5.x tenha deixado de ser. `branchCode` é obrigatório exceto para conta pré-paga.

## Salário: `paychecksBankLink` x `portabilitiesReceived`

| Objeto | Quem envia | O que representa | Campos |
|---|---|---|---|
| `paychecksBankLink` | Banco-folha (onde está a conta salário) | Contas salário no banco-folha | `employerName`, `employerCnpjCpf`, `paycheckBankCnpj`, `paycheckBankIspb`, `accountOpeningDate` |
| `portabilitiesReceived` | Banco que recebeu a portabilidade | Portabilidades aprovadas, histórico de 5 anos, somente se o pedido foi feito nos canais da própria transmissora | `employerName`, `employerCnpjCpf`, `paycheckBankDetainerCnpj`, `paycheckBankDetainerIspb`, `portabilityApprovalDate` |

Cenários (orientações; A = banco-folha, B = banco destino):

- Portabilidade pedida pelos canais de B: A envia `paychecksBankLink`; B envia `portabilitiesReceived`.
- Pedida pelos canais de A: B **não** envia `portabilitiesReceived`.
- Portabilidade interna: A também envia o CNPJ do empregador na transação `FOLHA_PAGAMENTO` da API Contas.
- Cliente que só tem conta salário: não há compartilhamento.
- Portabilidade regularizada ou negada depois da aprovação: deixar de compartilhar.
- A receptora não pode inferir vínculo empregatício ativo a partir desses objetos.

## O que mudou na 2.3.0 (x 2.2.1)

Fonte: `conhecimento/docs/dc/v2.3.0-dc-dados-cadastrais/changelog-dc-dados-cadastrais-v2.3.0-v2.2.1.md`.

- CNPJ alfanumérico (`^[0-9A-Z]{12}[0-9]{2}$`) e ISPB alfanumérico (`^[0-9A-Z]{8}$`).
- `companyName` 144; `employers[]`; header `x-v`.
- `contacts` em `/personal/identifications`: "Os dados deste campo são de envio obrigatório. Só não devem ser enviados caso a instituição não os possua."

## Armadilhas

- Exemplos da documentação usam `companyCnpj`; o campo da spec em customers é `companiesCnpj` (array).
- BCLOG-F02-219 mandava criar endereço dummy (`countryCode` "XXX") em `/business/identifications`, porque a 2.0.1 exigia ao menos um. Na 2.3.0, `postalAddresses` tem minItems 0 em PF e PJ: enviar lista vazia, não endereço fictício.
- String vazia, "NA" e nulo são vetados: `conhecimento/docs/apis/padroes/obrigatoriedade-de-campos.md`.
- Limite operacional baixo: 8 chamadas por mês por endpoint (`conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md`).
