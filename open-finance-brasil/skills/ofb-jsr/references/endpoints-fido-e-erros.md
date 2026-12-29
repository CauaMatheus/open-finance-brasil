# enrollments 2.3.0: endpoints, FIDO e códigos

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte: `conhecimento/specs/enrollments-2.3.0.md` (YAML: `conhecimento/openapi/enrollments/2.3.0.yaml`).

`PARAMETRO_NAO_INFORMADO`, `PARAMETRO_INVALIDO` e `ERRO_IDEMPOTENCIA` valem em todos os 422 abaixo e não são repetidos.

| Endpoint | Estado exigido | Sucesso | 422 específicos |
|---|---|---|---|
| POST `/enrollments` | | 201 `AWAITING_RISK_SIGNALS` | `PERMISSOES_INVALIDAS`, `CONTA_INVALIDA` |
| PATCH `/enrollments/{enrollmentId}` | `AUTHORISED` para revogar; demais para rejeitar | 204 | `STATUS_INVALIDO`, `MOTIVO_REJEICAO`, `REJEITADO_OUTRO_SEM_DETALHES`, `MOTIVO_REVOGACAO`, `REVOGADO_OUTRO_SEM_DETALHES` |
| POST `risk-signals` | `AWAITING_RISK_SIGNALS` | 204 | `STATUS_VINCULO_INVALIDO`, `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA` |
| POST `fido-registration-options` | `AWAITING_ENROLLMENT` | 201 | `RP_INVALIDA`, `STATUS_VINCULO_INVALIDO`, `MAXIMO_CHALLENGES_ATINGIDO` |
| POST `fido-registration` | `AWAITING_ENROLLMENT` | 204 | `STATUS_VINCULO_INVALIDO`, `ORIGEM_FIDO_INVALIDA`, `RP_ID_HASH_INVALIDO`, `CHALLENGE_INVALIDO`, `PUBLIC_KEY_INVALIDA`, `EXTENSION_INVALIDA` |
| POST `fido-sign-options` | `AUTHORISED` | 201 | `RP_INVALIDA`, `STATUS_VINCULO_INVALIDO`, `STATUS_CONSENTIMENTO_INVALIDO`, `PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO` |
| POST `/consents/{consentId}/authorise` | Vínculo `AUTHORISED`, consentimento `AWAITING_AUTHORISATION` | 204 | `STATUS_VINCULO_INVALIDO`, `STATUS_CONSENTIMENTO_INVALIDO`, `RISCO`, `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA`, `CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO`, `ORIGEM_FIDO_INVALIDA` |

`/recurring-consents/{recurringConsentId}/authorise` tem os mesmos códigos e também responde 204.

403 também se aplica ao POST `/enrollments` quando não há contrato bilateral ativo.

## Corpo do POST /enrollments

`loggedUser`, `permissions`, `businessEntity` (PJ), `debtorAccount` (opcional), `enrollmentName` (até 140), `journey` (Jornada Otimizada).

## FIDO

| Item | Regra |
|---|---|
| `platform` | `ANDROID`, `BROWSER`, `CROSS_PLATFORM`, `IOS` |
| `timeout` | Em fido-registration-options, 300000 (5 minutos). Em fido-sign-options, "Expiração, em milissegundos, do challenge", sem valor fixado |
| `fidoAssertion` | `id`, `rawId`, `type`, `response` com `clientDataJSON`, `authenticatorData`, `signature`, `userHandle` |

## Rejeição do vínculo

`REJEITADO_TITULARIDADE_DIVERGENTE`, `REJEITADO_TEMPO_EXPIRADO_RISK_SIGNALS`, `REJEITADO_TEMPO_EXPIRADO_ACCOUNT_HOLDER_VALIDATION`, `REJEITADO_TEMPO_EXPIRADO_ENROLLMENT`, `REJEITADO_MAXIMO_CHALLENGES_ATINGIDO`, `REJEITADO_MANUALMENTE`, `REJEITADO_DISPOSITIVO_INCOMPATIVEL`, `REJEITADO_FALHA_INFRAESTRUTURA`, `REJEITADO_FALHA_HYBRID_FLOW`, `REJEITADO_FALHA_FIDO`, `REJEITADO_SEGURANCA_INTERNA`, `REJEITADO_OUTRO`.

## Revogação do vínculo

`REVOGADO_MANUALMENTE`, `REVOGADO_VALIDADE_EXPIRADA`, `REVOGADO_FALHA_INFRAESTRUTURA`, `REVOGADO_SEGURANCA_INTERNA`, `REVOGADO_OUTRO`.

`REJEITADO_OUTRO` e `REVOGADO_OUTRO` exigem detalhes; sem eles, 422 `REJEITADO_OUTRO_SEM_DETALHES` ou `REVOGADO_OUTRO_SEM_DETALHES`.
