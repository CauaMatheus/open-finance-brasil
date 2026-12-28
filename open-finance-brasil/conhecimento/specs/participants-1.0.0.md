# Participantes Open Finance Brasil — 1.0.0

Fonte: `conhecimento/openapi/participants/1.0.0.yaml`

## Descrição geral

Informações sobre os participantes do Open Finance Brasil que estão registrados no Diretório.

Servidores: https://data.directory.openbankingbrasil.org.br

## Endpoints

| Método | Caminho | Resumo |
|---|---|---|
| GET | `/participants` | Recupera informações técnicas sobre Participantes registrados no diretório, essas informações permitem identificar e consumir as APIs dos participantes |

## GET /participants

Recupera informações técnicas sobre Participantes registrados no diretório, essas informações permitem identificar e consumir as APIs dos participantes

### Resposta 200

Export the open-data for all the organisations

_application/json_

| Campo | Tipo | Obrig. | Restrições | Valores | Descrição |
|---|---|---|---|---|---|
| `[].OrganisationId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the organisation |
| `[].Status` | string | não | `default=Active` | Active, Pending, Withdrawn | Status of the directory registration of an organisation |
| `[].OrganisationName` | string | não | `maxLength=256` |  | Name of the organisation. |
| `[].CreatedOn` | string | não | `maxLength=30` |  | JSONDatetime of organisation creation. |
| `[].LegalEntityName` | string | não | `maxLength=256` |  | Legal Entity name for the org. Usually the same as org name |
| `[].CountryOfRegistration` | string | não | `maxLength=256` |  | Country of registration for the org |
| `[].CompanyRegister` | string | não | `maxLength=256` |  | Legal company register for the country, i.e. Companies House |
| `[].RegistrationNumber` | string | não | `maxLength=256` |  | Company registration number from company register i.e. Companies House registration number |
| `[].RegistrationId` | string | não | `maxLength=40` |  | Registered ID for the organisation i.e. Legal Entity identifier number |
| `[].RegisteredName` | string | não | `maxLength=256` |  |  |
| `[].AddressLine1` | string | não | `maxLength=256` |  | Address line 1 |
| `[].AddressLine2` | string | não | `maxLength=256` |  | Address line 2 |
| `[].City` | string | não | `maxLength=256` |  | City |
| `[].Postcode` | string | não | `maxLength=40` |  | Postcode |
| `[].Country` | string | não | `maxLength=256` |  | Country |
| `[].ParentOrganisationReference` | string | não | `maxLength=65535` |  | Parent Organisation Reference |
| `[].Contacts` | array<object> | não |  |  | The list of contacts |
| `[].Contacts[].ContactId` | string | não |  |  | Unique contact ID for the row. |
| `[].Contacts[].OrganisationId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the organisation |
| `[].Contacts[].ContactType` | string | não | `default=Business` | Business, Technical, Billing, Incident, Security |  |
| `[].Contacts[].FirstName` | string | não | `maxLength=256` |  |  |
| `[].Contacts[].LastName` | string | não | `maxLength=256` |  |  |
| `[].Contacts[].Department` | string | não | `maxLength=256` |  |  |
| `[].Contacts[].EmailAddress` | string | não | `maxLength=256 pattern=^(.{1,}@[^.]{1,}).*` |  |  |
| `[].Contacts[].PhoneNumber` | string | não | `maxLength=18` |  |  |
| `[].Contacts[].AddressLine1` | string | não | `maxLength=256` |  | Address line 1 |
| `[].Contacts[].AddressLine2` | string | não | `maxLength=256` |  | Address line 2 |
| `[].Contacts[].City` | string | não | `maxLength=256` |  | City |
| `[].Contacts[].Postcode` | string | não | `maxLength=40` |  | Postcode |
| `[].Contacts[].Country` | string | não | `maxLength=256` |  | Country |
| `[].Contacts[].AdditionalInformation` | string | não | `maxLength=65535` |  | Any additional user information |
| `[].Contacts[].PgpPublicKey` | string | não | `maxLength=65535` |  | A PGP Public Key in text form |
| `[].AuthorisationServers` | array<object> | não |  |  |  |
| `[].AuthorisationServers[].AuthorisationServerId` | string | não | `maxLength=40` |  |  |
| `[].AuthorisationServers[].OrganisationId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the organisation |
| `[].AuthorisationServers[].AutoRegistrationSupported` | boolean | não |  |  |  |
| `[].AuthorisationServers[].ApiResources` | array<object> | não |  |  |  |
| `[].AuthorisationServers[].ApiResources[].ApiResourceId` | string | não | `maxLength=40` |  | The unique ID of an Api version resource |
| `[].AuthorisationServers[].ApiResources[].ApiFamilyType` | string | não | `minLength=1 maxLength=40` |  | The type of API this record describes |
| `[].AuthorisationServers[].ApiResources[].ApiVersion` | number | não |  |  | The version number of the API |
| `[].AuthorisationServers[].ApiResources[].ApiDiscoveryEndpoints` | array<object> | não |  |  |  |
| `[].AuthorisationServers[].ApiResources[].ApiDiscoveryEndpoints[].ApiDiscoveryId` | string | não | `maxLength=40` |  | Unique Id of this discovery endpoint record |
| `[].AuthorisationServers[].ApiResources[].ApiDiscoveryEndpoints[].ApiEndpoint` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].CustomerFriendlyDescription` | string | não | `maxLength=256` |  |  |
| `[].AuthorisationServers[].CustomerFriendlyLogoUri` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].CustomerFriendlyName` | string | não | `maxLength=256` |  |  |
| `[].AuthorisationServers[].DeveloperPortalUri` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].TermsOfServiceUri` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].NotificationWebhook` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].NotificationWebhookStatus` | string | não |  |  | If the webhook has confirmed subscription |
| `[].AuthorisationServers[].OpenIDDiscoveryDocument` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].PayloadSigningCertLocationUri` | string | não | `format=uri maxLength=256 pattern=^(http:\/\/\|https:\/\/).*` |  | A compliant URI |
| `[].AuthorisationServers[].ParentAuthorisationServerId` | string | não | `maxLength=40` |  |  |
| `[].OrgDomainClaims` | array<object> | não |  |  |  |
| `[].OrgDomainClaims[].OrganisationAuthorityDomainClaimId` | string | não |  |  | The unique org authority domain claim ID |
| `[].OrgDomainClaims[].AuthorisationDomainName` | string | não |  |  | The authorisation domain name |
| `[].OrgDomainClaims[].AuthorityId` | string | não |  |  | The GUID of the Authority |
| `[].OrgDomainClaims[].AuthorityName` | string | não |  |  | The name of the Authority |
| `[].OrgDomainClaims[].RegistrationId` | string | não |  |  | The registration ID |
| `[].OrgDomainClaims[].Status` | string | não | `default=Active` | Active, Inactive | Is this user Active or Inactive |
| `[].OrgDomainRoleClaims` | array<object> | não |  |  |  |
| `[].OrgDomainRoleClaims[].OrganisationId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the organisation |
| `[].OrgDomainRoleClaims[].OrganisationAuthorityClaimId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the authority claims |
| `[].OrgDomainRoleClaims[].AuthorityId` | string | não | `minLength=1 maxLength=40` |  | Unique ID associated with the Authorisation reference schema |
| `[].OrgDomainRoleClaims[].Status` | string | não | `default=Active` | Active, Inactive | Is this software statement Active/Inactive |
| `[].OrgDomainRoleClaims[].AuthorisationDomain` | string | não | `maxLength=30` |  | Authorisation Domain for the authority |
| `[].OrgDomainRoleClaims[].Role` | string | não | `maxLength=30` |  | Roles for the Authority i.e. ASPSP, AISP, PISP, CBPII |
| `[].OrgDomainRoleClaims[].Authorisations` | array<object> | não |  |  |  |
| `[].OrgDomainRoleClaims[].Authorisations[].Status` | string | não | `default=Active` | Active, Inactive | Is this authorsation Active/Inactive |
| `[].OrgDomainRoleClaims[].Authorisations[].MemberState` | string | não | `maxLength=2` |  | Abbreviated states information i.e. GB, IE, NL etc |
| `[].OrgDomainRoleClaims[].RegistrationId` | string | não | `maxLength=40` |  | Registration ID for the organisation |
| `[].OrgDomainRoleClaims[].UniqueTechnicalIdenifier` | array<string> | não | `item.maxLength=256` |  |  |

### Resposta 401

Unauthorized

### Resposta 403

Forbidden

### Resposta 404

The specified key does not exist

### Resposta 500

Internal Server Error

### Resposta 502

Bad Gateway

