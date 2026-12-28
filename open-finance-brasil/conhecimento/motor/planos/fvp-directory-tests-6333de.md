# FVP-Directory-tests

Fonte: `wiki/uploads/33e3f267f957549ebca1d13540919c9c/FVP-Directory-tests.xlsx`

## Catalog

| DCR Tests |  |  |  |  |  |  |

### directory_api_server-family-completeness_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the required endpoints of the API family have been registered

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, check that the FamilyComplete flag is not set to False
  For the accounts API family, do not blanket-skip: if FamilyComplete is False, confirm via the accounts swagger that the only missing endpoint is /accounts/{accountId}/reserved-balances, an optional endpoint for institutions that do not offer reserved balances (caixinhas), and fail if anything else is missing

**Summary (PT):**

Certifique-se de que os endpoints obrigatórios da API family foram registrados

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, verifique que a flag FamilyComplete não está definida como False
  Para a API family de accounts, não pule o teste em bloco: se FamilyComplete for False, confirme pelo swagger de accounts que o único endpoint ausente é /accounts/{accountId}/reserved-balances, um endpoint opcional para instituições que não oferecem saldos reservados (caixinhas), e falhe se qualquer outro estiver ausente

### directory_api_server-family-scope-coverage_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all API Family Types published by the Authorisation Server
  List all scopes supported from the well-known
  For each API Family Type published, verify that the corresponding scope is supported in the well-known
  Validate every family and report all failures together, each error naming the family and the missing scope

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os API Family Types publicados pelo Authorisation Server
  Liste todos os scopes suportados no well-known
  Para cada API Family Type publicado, verifique que o scope correspondente é suportado no well-known
  Valide todas as famílias e reporte todas as falhas juntas, cada erro nomeando a família e o scope ausente

### directory_api_server-functional-certification-uri_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Functional Certification has been correctly registered in the Functional APIs

  Obtain the Authorisation Server from the Directory participants endpoint
  Sweep every ApiResource registered for the Authorisation Server in the directory participants data
  For each ApiResource with a certification URI, excluding Phase 1 open data families, validate that the URI matches the functional submissions structure for that family and the major version declared, in accordance with the certification start date
  URI structure: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

**Summary (PT):**

Certifique-se de que a Functional Certification foi corretamente registrada nas Functional APIs

  Obtenha o Authorisation Server no endpoint diretório participants
  Percorra todos os ApiResources registrados para o Authorisation Server nos dados do diretório participants
  Para cada ApiResource com uma certification URI, excluindo as famílias open data da Phase 1, valide que a URI corresponde à estrutura de submissions funcionais daquela família e à major version declarada, de acordo com a data de início da certificação
  Estrutura da URI: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(<api>/)(<major>.\d.\d)(.*)(<month>)-(<year>)((.zip)|(.json))

### directory_api_certification-status_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the status of Api Resource Certification is correctly registered

  Obtain all the Api Resource Certifications published for the tested Authorisation Server
  Validate the Certification Status of each Api Resource

**Summary (PT):**

Certifique-se de que o status da Api Resource Certification esteja corretamente registrado

  Obtenha todas as Api Resource Certifications publicadas para o Authorisation Server testado
  Valide o Certification Status de cada Api Resource

### directory_api_server-mandatory-scopes_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that an organisation with the DADOS role declares the mandatory scopes

  Obtain the organisation Domain ROLEs from the Directory
  List all scopes supported from the well-known
  If the organisation holds the DADOS role, verify that all mandatory scopes are present

**Summary (PT):**

Certifique-se de que uma organisation com a role DADOS declara os scopes obrigatórios

  Obtenha os Domain ROLEs da organisation no diretório
  Liste todos os scopes suportados no well-known
  Se a organisation possui a role DADOS, verifique que todos os scopes obrigatórios estão presentes

### directory_api_server-pf-pj-flags_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the PF and PJ account flags declared in the Directory are coherent with the customer data the Authorisation Server offers

  Obtain the Authorisation Server from the Directory participants endpoint
  Read the Suporta Contas PF and Suporta Contas PJ flags from the Authorisation Server Flags object
  Skip this test when the Authorisation Server registers neither customers-personal nor customers-business
  Fail when customers-business is registered and Suporta Contas PJ is not declared
  Fail when customers-personal is registered and Suporta Contas PF is not declared
  Fail when only customers-personal is registered and Suporta Contas PJ is declared
  Fail when only customers-business is registered and Suporta Contas PF is declared

**Summary (PT):**

Certifique-se de que as flags de conta PF e PJ declaradas no diretório são coerentes com os dados de cliente que o Authorisation Server oferece

  Obtenha o Authorisation Server no endpoint diretório participants
  Leia as flags Suporta Contas PF e Suporta Contas PJ no objeto Flags do Authorisation Server
  Pule este teste quando o Authorisation Server não registra nem customers-personal nem customers-business
  Falhe quando customers-business está registrado e Suporta Contas PJ não está declarada
  Falhe quando customers-personal está registrado e Suporta Contas PF não está declarada
  Falhe quando apenas customers-personal está registrado e Suporta Contas PJ está declarada
  Falhe quando apenas customers-business está registrado e Suporta Contas PF está declarada

### directory_api_server-presentation-metadata_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Server has been registered with valid metadata

  Obtain the Authorisation Server from the Directory participants endpoint
  Call the registered CustomerFriendlyLogoUri
  Validate the logo in accordance with the UX Guidelines

**Summary (PT):**

Certifique-se de que o servidor foi registrado com metadados válidos

  Obtenha o Authorisation Server no endpoint diretório participants
  Chame a CustomerFriendlyLogoUri registrada
  Valide o logo de acordo com as UX Guidelines

### directory_api_server-scope-family-coverage_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

  Obtain the Authorisation Server from the Directory participants endpoint
  List all scopes supported from the well-known
  List all API Family Types published by the Authorisation Server
  For each scope supported, excluding openid and the mandatory scopes, verify that the corresponding API Family Type is published by the Authorisation Server
  Validate every scope and report all failures together, each error naming the scope and the missing API family type

**Summary (PT):**

Certifique-se de que há correspondência entre os scopes suportados na configuração do servidor e os API Family Types publicados

  Obtenha o Authorisation Server no endpoint diretório participants
  Liste todos os scopes suportados no well-known
  Liste todos os API Family Types publicados pelo Authorisation Server
  Para cada scope suportado, excluindo openid e os scopes obrigatórios, verifique que o API Family Type correspondente é publicado pelo Authorisation Server
  Valide todos os scopes e reporte todas as falhas juntas, cada erro nomeando o scope e o API family type ausente

### directory_api_server-scope-role_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the correct Domain ROLEs are created, according to the scopes supported

  List all scopes supported from the well-known
  Look for the corresponding Domain ROLEs into the Directory
  For each scope supported, verify that the organisation holds the required Domain ROLE

**Summary (PT):**

Certifique-se de que os Domain ROLEs corretos foram criados, de acordo com os scopes suportados

  Liste todos os scopes suportados no well-known
  Procure os Domain ROLEs correspondentes no diretório
  Para cada scope suportado, verifique que a organisation possui o Domain ROLE exigido

### directory_api_server-security-certification_test-module

**Tool:** Automatic FVP

**Profile:** Open Finance Brasil Functional DCR Tests

**Plan Display Name:** dcr-fvp_test-plan

**Test Plan:** dcr-fvp_test-plan

**Summary (EN):**

Certify that the Security Certification has been correctly added into the Authorisation Server

  Obtain the Authorisation Server from the Directory participants endpoint
  Obtain all valid Security Certifications published for the tested Authorisation Server
  Expect at least one active Security Certification within the validity window
  Validate that the required security certification BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) is present among the active certifications
  Validate that the Certification URI value has the structure (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip in accordance with the certification start date

**Summary (PT):**

Certifique-se de que a Security Certification foi corretamente adicionada ao Authorisation Server

  Obtenha o Authorisation Server no endpoint diretório participants
  Obtenha todas as Security Certifications válidas publicadas para o Authorisation Server testado
  Espere pelo menos uma Security Certification ativa dentro da janela de validade
  Valide que a security certification exigida BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) está presente entre as certifications ativas
  Valide que o valor da Certification URI tem a estrutura (https://openid.net/(.*)/uploads/)(<year>)/(<month>)(.*).zip de acordo com a data de início da certificação
