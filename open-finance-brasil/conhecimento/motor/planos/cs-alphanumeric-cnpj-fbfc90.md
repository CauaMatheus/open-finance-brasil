# CS-Alphanumeric-CNPJ

Fonte: `wiki/uploads/1b65a667880d6a5cf6eed1381919b57b/CS-Alphanumeric-CNPJ.xlsx`

## Catalog

| Tests - Alphanumeric CNPJ |  |  |  |  |  |  |

### opendata-insurance_api_alphanumeric_cnpj_test-module_v2-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests - Alphanumeric CNPJ

**Plan Display Name:** Open Data - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** open-data_alphanumeric-cnpj_test-plan

**Summary (EN):**

To run this module the institution must have an alphanumeric CNPJ containing both letters and numbers.

  Call GET /personals without authentication
  Expect status 200
  Validate response — participant/cnpjNumber and society/cnpjNumber fields must return alphanumeric CNPJs

**Summary (PT):**

Para executar este módulo, a instituição deve ter um CNPJ alfanumérico contendo letras e números.

  Chame GET /personals sem autenticação
  Espere status 200
  Valide a resposta — os campos participant/cnpjNumber e society/cnpjNumber devem retornar CNPJs alfanuméricos

### opendata-investments_api_alphanumeric_cnpj_test-module_v1-1

**Tool:** Conformance Suite

**Profile:** Open Finance Brasil Functional Tests - Alphanumeric CNPJ

**Plan Display Name:** Open Data - Alphanumeric CNPJ - Conformance Suite

**Test Plan:** open-data_alphanumeric-cnpj_test-plan

**Summary (EN):**

To run this module the institution must have a data set containing alphanumeric CNPJs with both letters and numbers.

Endpoint calls will only be made to endpoints registered in the Directory. Otherwise, the call will be skipped.

  Call GET /funds without authentication
  Expect status 200
  Validate response — at least one record must return cnpjNumber (fund), admin.cnpjNumber and fundManager.cnpjNumber as alphanumeric CNPJs
  Call GET /bank-fixed-incomes without authentication
  Expect status 200
  Validate response — at least one record must return issuerInstitutionCnpjNumber (a third-party issuer) as an alphanumeric CNPJ

**Summary (PT):**

Para executar este módulo a instituição deve ter um conjunto de dados contendo CNPJs alfanuméricos com letras e números.

As chamadas só serão feitas para endpoints registrados no diretório. Caso contrário, a chamada será pulada.

  Chame GET /funds sem autenticação
  Espere status 200
  Valide a resposta — pelo menos um registro deve retornar cnpjNumber (fundo), admin.cnpjNumber e fundManager.cnpjNumber como CNPJs alfanuméricos
  Chame GET /bank-fixed-incomes sem autenticação
  Espere status 200
  Valide a resposta — pelo menos um registro deve retornar issuerInstitutionCnpjNumber (um emissor terceiro) como um CNPJ alfanumérico
