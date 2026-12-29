# Sinais de risco, limites e edição do vínculo

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fontes: `conhecimento/specs/enrollments-2.3.0.md` (FICHA); `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/edicao-do-vinculo-de-dispositivo-v2.3.0-sv-v.md` (EDICAO); `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/faq-jsr-v2.3.0-sv-vinculo-de-dispositivo.md` (FAQ).

## Sinais (FICHA)

Enviados em `risk-signals` e, de novo, em `riskSignals` de cada `authorise`.

| Grupo | Sinais |
|---|---|
| Sempre obrigatórios | `deviceId`, `osVersion`, `userTimeZoneOffset`, `language`, `screenDimensions`, `accountTenure` |
| Obrigatórios em app nativo Android e iOS | `isRootedDevice`, `screenBrightness`, `elapsedTimeSinceBoot` |
| Obrigatório conforme `geolocation` | `isMockGPS`, se o tipo for `COARSE` ou `FINE` |
| Enviar se disponível | `isCallInProgress` |
| Opcionais | `isDevModeEnabled`, `isEmulated`, `isMonkeyRunner`, `isCharging`, `antennaInformation`, `isUsbConnected`, `integrity` |

- `accountTenure` é a data de cadastro do cliente na iniciadora.
- `geolocation`: "A ITP deve solicitar ao usuário a permissão para compartilhamento de sua localização." O campo "poderá ser omitido caso o GPS esteja indisponível, isto é, sem sinal, ou em dispositivos sem o hardware necessário; ou caso o usuário negue o consentimento". `geolocation.type`: `COARSE`, `FINE`, `INFERRED`.
- `integrity`: `appRecognitionVerdict` e `deviceRecognitionVerdict`.
- Os condicionais aparecem como não obrigatórios no schema; a obrigatoriedade está na restrição do campo. Faltando: `FALTAM_SINAIS_OBRIGATORIOS_DA_PLATAFORMA`.
- A detentora pode negar por falta de sinais opcionais (FAQ).

## Limites

| Regra | Fonte |
|---|---|
| `transactionLimit` e `dailyLimit` voltam no GET do vínculo e não garantem a autorização | FICHA |
| São verificados na liquidação, não no `authorise` | FICHA |
| Limite indefinido é diferente de zero | EDICAO |
| Desde 01/10/2026: sem preenchimento prévio; não impedir o vínculo por valor acima do limite Pix; prevalece o mais restritivo; vale para vínculos antigos | FAQ, citando a IN 746 |

Recorrências de Pix Automático não consomem os limites do vínculo. Sobre o pagamento inicial avulso, a FICHA tem dois trechos em tensão: ver SKILL.md, armadilha 3.

## Edição (EDICAO)

- Só na detentora, só em `AUTHORISED`.
- Campos: `transactionLimit`, `dailyLimit`, `expirationDateTime` (este, em vínculos criados a partir da 2.2.0).
- Todos geram webhook.
