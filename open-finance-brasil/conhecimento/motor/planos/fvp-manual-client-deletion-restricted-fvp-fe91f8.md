# FVP-Manual-Client-Deletion-Restricted-FVP

Fonte: `wiki/uploads/eb4f9dccf755219ee125c6503f63643f/FVP-Manual-Client-Deletion-Restricted-FVP.xlsx`

## Catalog

| Production Tests - FVP (Restricted Test Plans) |  |  |  |  |  |  |

### manual_client_deletion_credit-portability_test-module_v1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Manual Client Deletion - Restricted FVP

**Test Plan:** fvp-manual-client-deletion_test-plan-v1

**Summary (EN):**

Deletes the pre-registered credit portability client for a given authorisation server.

  Looks up the client in the database by authorisationServerId and credential profile (cp-pre-reg-client)
  Calls Client Management endpoint using DELETE method
  If the DCM deletion returns an error, the test throws a Warning but proceeds
  Deletes the client from the database

**Summary (PT):**

Exclua o cliente de portabilidade de crédito pré-cadastrado para um determinado authorisation server.

  Busque o cliente no banco de dados pelo authorisationServerId e perfil de credencial (cp-pre-reg-client)
  Chame o endpoint Client Management usando o método DELETE
  Se a exclusão do DCM retornar um erro, o teste lança um aviso mas prossegue
  Exclua o cliente do banco de dados

### manual_client_deletion_payments_test-module_v1

**Tool:** Restricted Manual FVP

**Profile:** Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)

**Plan Display Name:** Manual Client Deletion - Restricted FVP

**Test Plan:** fvp-manual-client-deletion_test-plan-v1

**Summary (EN):**

Deletes the pre-registered payments client for a given authorisation server.

  Looks up the client in the database by authorisationServerId and credential profile (payment-pre-reg-client)
  Calls Client Management endpoint using DELETE method
  If the DCM deletion returns an error, the test throws a Warning but proceeds
  Deletes the client from the database

**Summary (PT):**

Exclua o cliente de payments pré-cadastrado para um determinado authorisation server.

  Busque o cliente no banco de dados pelo authorisationServerId e perfil de credencial (payment-pre-reg-client)
  Chame o endpoint Client Management usando o método DELETE
  Se a exclusão do DCM retornar um erro, o teste lança um aviso mas prossegue
  Exclua o cliente do banco de dados
