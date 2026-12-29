# MQD e Dashboard do Cidadão

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo).

## MQD: o que é
Aplicação de código aberto (`mqd-client`) instalada **na instituição**. Valida respostas GET contra JSON Schemas derivados dos OpenAPI oficiais e envia ao servidor central relatórios agregados que alimentam o cálculo mensal do IQD (`conhecimento/docs/integ/motor-de-qualidade-de-dados/faq-mqd.md`). A fórmula do IQD está na skill `ofb-monitoramento`. A FAQ (2026-08-06) diz que o servidor central processa os resultados "semanalmente (tickets de qualidade) e mensalmente (cálculo do IQD no dia 15)". A página do item 2.5 (`conhecimento/docs/monit/indice-de-qualidade-de-dados-iqd/2.5.-indice-de-qualidade-dos-dados-iqd.md`, 2026-11-30) registra, na versão de 27/11/2026, a "Exclusão do Índice de Resolução (IR) e dos tickets de qualida" (texto cortado na fonte) e a "Disponibilização do resultado a partir do dia 10 do mês seguinte". A base não diz qual prevalece.

Valida: tipos, obrigatórios, `pattern`, tamanhos, `enum`, `additionalProperties: false`. **Não** valida regra de negócio, consistência entre campos nem limites de negócio (`conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-troubleshooting-mqd.md`).

## API local: `POST /ValidateResponse` (2.4.0)
Fonte: `conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-documentacao-da-api.md`

| Header | Obrig. | Regra |
|---|---|---|
| `x-fapi-interaction-id` | sim | UUID da chamada original |
| `serverOrgId` | sim | contraparte. RECEIVER: a transmissora. TRANSMITTER: a receptora |
| `endpointName` | sim | template sem query e sem URL base: `/accounts/v2/accounts/{accountId}` |
| `transmitterID` | não | transmissora real, se diferente de `SERVER_ORG_ID`, no mesmo conglomerado |
| `consentID` | não | consentimento, em Dados do Cliente |
| `versionHeader` | não | `X.Y.Z` da API; sem ele, usa a versão mais recente configurada |

Corpo: o JSON completo da resposta original. Retorno 200 `{}` só confirma a fila.

Em convivência de versões, `versionHeader` especifica qual versão deve ser validada. É opcional: sem ele, "a validação será feita automaticamente contra a versão mais recente configurada no sistema" (`conhecimento/docs/integ/motor-de-qualidade-de-dados/faq-mqd.md`).

## Instalação
Fonte: `conhecimento/docs/integ/motor-de-qualidade-de-dados/mqd-manual-de-instalacao.md`

| Variável | Valores |
|---|---|
| `API_PORT` | `:8080` |
| `SERVER_ORG_ID` | organização onde o motor está instalado |
| `APPLICATION_MODE` | TRANSMITTER (obrigatório), RECEIVER (opcional; outra instalação) |
| `ENVIRONMENT` | PROD, SANDBOX, DEV |
| `PROXY_URL` | proxy com mTLS |
| `LOGGING_LEVEL` | DEBUG, INFO, WARNING, ERROR, FATAL |
| `REPORT_EXECUTION_WINDOW` | > 0, < 60; opcional |
| `REPORT_EXECUTION_NUMBER` | > 0, < 2000000; opcional |

- Proxy (`conhecimento/docs/integ/mqq-arquitetura/mqd-proxy-reverso.md`): transparente, mTLS com certificado ICP-Brasil, rotas `/token`, `/report`, `/settings` em `mqd.openfinancebrasil.org.br` (sandbox: `mqd.sandbox.openfinancebrasil.org.br`).
- Schemas: baixados via `GET /settings` na inicialização e a cada 6 horas. "Não é necessário atualizar manualmente os JSON Schemas".
- Retentativas sugeridas na chamada ao MQD: 3, em 10 s, 30 s e 1 min, com jitter.
- Envio dos resultados ao servidor central: o manual (2026-08-06) diz "a cada 15 minutos"; o diagrama do fluxo de envio (`conhecimento/docs/integ/mqd-diagramas-de-sequencia/mqd-fluxo-de-envio-de-resultados.md`, 2026-08-06) diz "A cada 30 minutos". A base não diz qual prevalece. O manual pede para evitar acumular transações a serem enviadas ao MQD.
- Disponibilidade esperada do client: 90%. Abaixo disso, menos relatórios e risco no Fator de Consistência do IQD (`conhecimento/docs/integ/motor-de-qualidade-de-dados/faq-mqd.md`).
- Sem estado local: reiniciar perde o que não foi enviado.
- Falha de envio: o relatório fica em memória e vai na próxima janela.

## Endpoints validados
Só GET. Fonte: `conhecimento/docs/integ/motor-de-qualidade-de-dados/tabela-de-endpoints-validados-pelo-motor-de.md` (2026-06-18)

| Grupo | Versão do schema |
|---|---|
| Consentimento (`/{consentId}`, `/{consentId}/extensions`) | 3.3.1 |
| Recursos | 3.1.0 |
| Dados cadastrais | 2.3.0 |
| Cartão de crédito | 2.4.0 |
| Contas (inclui `reserved-balances`) | 2.5.0 |
| Empréstimos | 2.5.0 |
| Financiamentos | 2.4.0 |
| Adiantamento a depositantes | 2.5.0 |
| Direitos creditórios descontados | 2.4.0 |
| Renda fixa crédito, renda fixa bancária, Tesouro Direto, fundos | 1.1.0 |
| Renda variável | 1.3.0 |
| Câmbio | 1.1.0 |
| Portabilidade de crédito (`/{portabilityId}`, `/account-data`, `portability-eligibility`) | 1.0.0 |

Pagamentos não são validados.

## Diagnóstico

| Sintoma | Verificar |
|---|---|
| 400 `endpointName: Not found or bad format.` | header ausente ou com formato incorreto: informar sem query parameters, com path parameters genéricos e sem a base URL |
| 400 `endpointName: Unsupported endpoint.` | endpoint fora da lista validada na versão de configuração atual; se for novo, "pode ser necessário aguardar a atualização da configuração no servidor central"; usar `versionHeader` em período de convivência |
| muitos falsos positivos | `versionHeader` ausente; configuração antiga |
| sem dados no painel | proxy, certificado vencido, `PROXY_URL`, firewall; rode com `LOGGING_LEVEL=DEBUG` |
| 401 no envio | `SERVER_ORG_ID` não é cliente válido; abrir chamado |
| OOMKilled | mais memória ou mais instâncias; não envie em lote |

## Lacunas da base
Vários trechos da especificação técnica do MQD aparecem só como "Sync Block". O que a base traz sobre eles:
- Passos dos fluxos: nos diagramas das páginas em `conhecimento/docs/integ/mqd-diagramas-de-sequencia/`.
- Gatilhos de envio: `REPORT_EXECUTION_WINDOW` (janela) e `REPORT_EXECUTION_NUMBER` (quantidade), no manual de instalação.
- Taxas de amostragem: "As taxas padrão são 100% (validação total). O servidor central pode ajustar esses valores conforme necessidade operacional" (`conhecimento/docs/integ/mqd-diagramas-de-sequencia/mqd-fluxo-de-atualizacao-de-configuracao.md`). As taxas por volume de tráfego não estão na base.

---

# Dashboard do Cidadão: planilhas semanais
Fonte: `conhecimento/docs/ops/diretrizes-tecnicas-e-operaciona/processo-de-coleta-de-dados-de-indicadores-p.md` (2024-10-31). Processo **separado** da PCM e simultâneo a ela.

| Dia | Etapa |
|---|---|
| Segunda | a Estrutura envia o e-mail com 3 planilhas modelo |
| Terça e quarta | a instituição responde a indicadores@openfinancebrasil.org.br. **Prazo: quarta-feira, 12:00** |
| Quinta | consolidação; o que chegar depois entra só na semana seguinte |
| Sexta | ingestão; publicação três semanas após o envio, sem alteração posterior |

- Período: sábado a sexta. A data-base do nome do arquivo é a sexta.
- Assunto do e-mail com a palavra "interoperabilidade". Arquivos `.xlsx`, sem mudar a estrutura do modelo:
  - `AAAAMMDD_Interoperabilidade_da_Fase_2_e_4B_<CNPJ>`
  - `AAAAMMDD_Interoperabilidade_da_Fase_3_<CNPJ>`
  - `AAAAMMDD_Metricas_DA_DC_<CNPJ>`
- Fases 2 e 4B e métricas de consumo: todas as participantes obrigatórias ou voluntárias certificadas. Fase 3: detentoras e iniciadoras.
- Errata: até a última quarta-feira dos primeiros 14 dias do mês seguinte ao de apuração.
- Não substitui o envio ao Banco Central (openfinance.desup@bcb.gov.br), nem o contrário.
