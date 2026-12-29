# Endpoints, campos, enums e erros

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/specs/credit-portability-1.1.0.md`, `conhecimento/specs/payroll-credit-portability-1.0.0-RC.1.md` e os YAML em `conhecimento/openapi/credit-portability/1.1.0.yaml` e `conhecimento/openapi/payroll-credit-portability/1.0.0-RC.1.yaml`. Confira tipo, tamanho e regex no YAML.

## Endpoints

| Método e caminho | Autorização | Sucesso | API |
|---|---|---|---|
| GET `/credit-operations/{contractId}/portability-eligibility` | authorization_code, `loans` | 200 | CP, CF |
| POST `/portabilities` | authorization_code, `loans` + consentimento | 202 | CP, CF |
| GET `/portabilities/{portabilityId}` | client_credentials | 200 | CP, CF |
| PATCH `/portabilities/{portabilityId}/cancel` | client_credentials | 200 | CP, CF |
| GET `/portabilities/{portabilityId}/account-data` | client_credentials | 200 | CP, CF |
| POST `/portabilities/{portabilityId}/payment` | client_credentials | 202 | CP, CF |
| GET `/credit-operations/{contractId}/registering-entity` | client_credentials | 200 | CF |
| POST `/portabilities/{portabilityId}/request-discharge` | client_credentials | 202 | CF |

Escopo de client_credentials: `credit-portability` (CP) ou `payroll-credit-portability` (CF).

Cabeçalhos: `Authorization`, `x-fapi-interaction-id`; `x-idempotency-key` (até 40 caracteres) em `POST /portabilities`.

## Elegibilidade
- `isEligible` (booleano).
- `ineligible.reasonType`, se falso: `CONTRATO_LIQUIDADO`, `CLIENTE_COM_ACAO_JUDICIAL`, `MODALIDADE_OPERACAO_INCOMPATIVEL`, `OUTROS`; CF acrescenta `FLUXO_COM_PARCELA_IRREGULAR`, `TIPO_PESSOA_INVALIDO`.
- `status`: `DISPONIVEL`, `EM_ANDAMENTO`; obrigatório se elegível.
- Se `EM_ANDAMENTO`: `channel` (`OFB`, `REGISTRADORA`), `companyName`, `companyCnpj`.

Note a diferença de grafia: na elegibilidade é `MODALIDADE_OPERACAO_INCOMPATIVEL`; na rejeição é `MODALIDADE_DA_OPERACAO_INCOMPATIVEL`.

## POST /portabilities
- `customerContact[]`: `type` `TELEFONE` ou `EMAIL`.
- `institution.creditor` e `institution.proposing`: `companyName`, `companyCnpj`.
- `contractIdentification`: `contractId`, `contractNumber`, `ipocCode` (22 a 67 caracteres).
- `proposedContract`: `interestRates`, `contractedFees`, `contractedFinanceCharges`, `digitalSignatureProof` (`documentId`, `signatureDateTime`), `CET`, `amortizationScheduled`, `instalmentPeriodicity`, `totalNumberOfInstalments`, `instalmentAmount`, `dueDate`, `contractAmount`.
- `creationDateTime`.

`status` na resposta 202: `RECEIVED`, `PENDING`, `CANCELLED`.

## GET /portabilities/{portabilityId}
- `status`: `RECEIVED`, `PENDING`, `ACCEPTED_SETTLEMENT_IN_PROGRESS`, `ACCEPTED_SETTLEMENT_COMPLETED`, `PORTABILITY_COMPLETED`, `REJECTED`, `CANCELLED`, `PAYMENT_ISSUE`; CF acrescenta `AWAITING_CONTRACT_DISCHARGE`.
- `statusReason.reasonType` e `rejection.reason.type`: `CANCELADO_PELO_CLIENTE`, `SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE`, `POLITICA_DE_CREDITO`, `RETENCAO_DO_CLIENTE`, `CONTRATO_JA_LIQUIDADO`, `DIVERGENCIA_DE_PAGAMENTO_EFETUADO`, `DECURSO_DO_PRAZO_PARA_PAGAMENTO`, `PORTABILIDADE_CANCELADA_POR_FALTA_DE_LIQUIDACAO`, `PORTABILIDADE_EM_ANDAMENTO`, `CLIENTE_COM_ACAO_JUDICIAL`, `MODALIDADE_DA_OPERACAO_INCOMPATIVEL`, `OUTROS`; CF acrescenta `RESERVA_DA_MARGEM`.
- `rejection.rejectedBy`: `PROPONENTE`, `USUARIO`, `CREDORA`.
- `statusReason.digitalSignatureProof`: obrigatório em `RETENCAO_DO_CLIENTE`.
- `loanSettlementInstruction` (`settlementDateTime`, `settlementAmount`, `transactionId`): obrigatório em `PORTABILITY_COMPLETED`; no CF também em `AWAITING_CONTRACT_DISCHARGE`. `transactionId` é o NumCtrlSTR.
- A descrição de `statusReason` no CP cita o estado `CANCELADO`; o enum de `status` traz `CANCELLED` (ambos na 1.1.0, 01/10/2026).

## PATCH /cancel
- `rejectedBy`: `PROPONENTE`, `USUARIO`.
- `reason.type`: `CANCELADO_PELO_CLIENTE`, `SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE`, `POLITICA_DE_CREDITO`, `OUTROS`; CF acrescenta `RESERVA_DA_MARGEM`.
- `typeAdditionalInfo`: obrigatório quando `type` for `OUTROS`; no CF, também quando for `RESERVA_DE_MARGEM` (assim na descrição; o enum traz `RESERVA_DA_MARGEM`).

## account-data
- `strCode` (`ispb`), `branchCode`, `hasFinancialAgent`.
- `name`, `companyCnpj` e `accountNumber` obrigatórios se `hasFinancialAgent = true`.

## Assinatura (JWS)
Fonte: `conhecimento/docs/pc/documentacao-tecnica-api-portabi/como-assinar-o-payload-api-portabilidade-de.md`.
- Cabeçalho: `alg` PS256, `kid`, `typ` JWT.
- `aud`: na requisição, o endpoint; na resposta, o `organisationId` do destinatário. `iss`: organização emissora.
- `jti`: UUID v4, único por 86.400 s. `iat`: tolerância de 60 s para mais ou para menos.
- Erros: certificado inválido 401 `INVALID_CLIENT`; token inválido 401 `UNAUTHORIZED`; assinatura inválida 400 `BAD_SIGNATURE`; claims inválidas ou `jti` repetido 403 `INVALID_CLIENT`.

## Idempotência
Fonte: `conhecimento/docs/pc/documentacao-tecnica-api-portabi/idempotencia-api-portabilidade-de-credito.md`.
- Validar assinatura e claims **antes** da idempotência.
- Janela de 24 horas, por endpoint; guardar resultados 202 e 422.
- Mesma chave e mesmo `data`: mesmo recurso, com o status atual (202).
- Mesma chave e `data` diferente: 422 `ERRO_IDEMPOTENCIA`.
- `iss` de outra organização: 403.
- "Toda nova requisição exige uma nova assinatura da mensagem, com um novo valor de jti e iat."
- "A credora pode utilizar a assinatura da mensagem em conjunto com a chave de idempotência para validar se o corpo da requisição permanece inalterado."

## Erros 422 por endpoint

| Endpoint | Códigos |
|---|---|
| todos | `PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO`, `NAO_INFORMADO` |
| POST `/portabilities` | `EM_ANDAMENTO`, `PRAZO_ACIMA_LIMITE`, `CONTRATO_INVALIDO`, `CONTRATO_NAO_ELEGIVEL`, `ERRO_IDEMPOTENCIA`, `SEM_EVIDENCIA_ASSINATURA`, `PERIODICIDADE_INVALIDA`, `CAMPO_INCONSISTENTE`; CF `VALOR_DIVERGENTE` |
| POST `/payment` | `PAGAMENTO_EFETUADO_FORA_PRAZO` |
| PATCH `/cancel` | CP `CANCELAMENTO_NÃO_EFETUADO`; CF `CANCELAMENTO_NAO_EFETUADO` |
| POST `/request-discharge` | `SOLICITAÇÃO_NÃO_EFETUADA`, `CAMPO_INCONSISTENTE` |

No CP, `errors[].code` não tem enum formal: os códigos vêm da descrição.

## Dependências na API Empréstimos
Fonte: `conhecimento/docs/dc/dc-apis-operacoes-de-credito/orientacoes-dc-operacoes-de-credito.md`.
- Campos ligados à portabilidade: `hasInsuranceContracted`, `nextInstalmentAmount` (`GET /contracts/{contractId}`); `totalRemainingAmount`, `lastUpdatedContractOutstandingBalance` (`GET /contracts/{contractId}/payments`). Na loans 2.7.0 são obrigatórios quando `productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`; opcionais para contratos já liquidados.
- `/payments` tem limite de 120 consultas por mês; a recomendação é reservar o máximo para o fluxo de portabilidade.
- Contrato portado vira `UNAVAILABLE` na API Resources e sai de novos consentimentos.

## Métricas (PCM)
Regras em `conhecimento/docs/pcm/especificacoes-por-dominio-porta/`. Campos do domínio incluem `creditPortabilityStatus`, `portabilityId`, `rejectedBy`, `rejectionReason`, `statusUpdateDateTime`.
