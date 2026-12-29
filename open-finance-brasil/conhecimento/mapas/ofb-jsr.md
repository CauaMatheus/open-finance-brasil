# Mapa de documentos: ofb-jsr

Arquivo gerado por `scripts/mapas.py` na atualização da base. Não edite. Caminhos a partir da raiz do plugin. O número entre parênteses é a linha da seção no arquivo.

## Especificações

- **enrollments 2.3.0** (versão estável mais recente publicada): YAML `conhecimento/openapi/enrollments/2.3.0.yaml`
  - Ficha: `conhecimento/specs/enrollments-2.3.0.md`
  - Seções: Descrição geral (5); Validação de origin nos endpoints FIDO (10); Sobre os limites do dispositivo vinculado no Pix Automático (21); Endpoints (33); POST /enrollments (47); Parâmetros (53); Corpo da requisição (application/jwt) (64); Resposta 201 (88); Resposta 422 (231); GET /enrollments/{enrollmentId} (296); Parâmetros (302); Resposta 200 (313); PATCH /enrollments/{enrollmentId} (399); Parâmetros (413); Corpo da requisição (application/jwt) (425); Resposta 204 (442); Resposta 422 (460); POST /enrollments/{enrollmentId}/fido-registration-options (484); Parâmetros (490); Corpo da requisição (application/jwt) (502); Resposta 201 (510); Resposta 422 (560); POST /enrollments/{enrollmentId}/fido-registration (584); Parâmetros (592); Corpo da requisição (application/jwt) (604); Resposta 204 (618); Resposta 422 (636); POST /enrollments/{enrollmentId}/fido-sign-options (661); Parâmetros (668); Corpo da requisição (application/jwt) (680); Resposta 201 (694); Resposta 422 (728); POST /enrollments/{enrollmentId}/risk-signals (752); Parâmetros (760); Corpo da requisição (application/jwt) (772); Resposta 204 (804); Resposta 422 (822); POST /consents/{consentId}/authorise (846); Parâmetros (858); Corpo da requisição (application/jwt) (871); Resposta 422 (931); POST /recurring-consents/{recurringConsentId}/authorise (955); Parâmetros (965); Corpo da requisição (application/jwt) (977); Resposta 422 (1037)
- **webhook 1.3.0** (versão estável mais recente publicada): YAML `conhecimento/openapi/webhook/1.3.0.yaml`
  - Ficha: `conhecimento/specs/webhook-1.3.0.md`
  - Seções: Descrição geral (5); Endpoints (13); POST /payments/{versionApi}/consents/{consentId} (23); Parâmetros (27); Corpo da requisição (application/json) (35); Resposta 202 (42); POST /payments/{versionApi}/pix/payments/{paymentId} (47); Parâmetros (51); Corpo da requisição (application/json) (59); POST /enrollments/{versionApi}/enrollments/{enrollmentId} (69); Parâmetros (73); Corpo da requisição (application/json) (82); POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId} (93); Parâmetros (97); Corpo da requisição (application/json) (105); Resposta 202 (113); POST /automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId} (118); Parâmetros (122); Corpo da requisição (application/json) (130)

## API de vínculo de dispositivo

- **Informações Gerais - [SV] Vínculo de dispositivo - v2.3.0** (2026-09-24): `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418132/Informa+es+Gerais+-+SV+V+nculo+de+dispositivo+-+v2.3.0
  - Seções: Conteúdo comum entre os produtos (13); Informações Iniciais (17); Introdução sobre FIDO (39); Visão Geral (54); Páginas desta seção (70)
- **Diagrama de Sequência - v2.3.0 - [SV] Vínculo de dispositivo** (2026-09-24): `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/diagrama-de-sequencia-v2.3.0-sv-vinculo-de-d.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418225/Diagrama+de+Sequ+ncia+-+v2.3.0+-+SV+V+nculo+de+dispositivo
  - Seções: Diagrama de sequência da Vinculação de Conta (13); Diagrama de sequência da Iniciação de Pagamentos (17); Diagrama de sequência da Iniciação de Pagamentos Automáticos (Pix Automático) (21)
- **Edição do vínculo de dispositivo - v2.3.0 - [SV] Vínculo de dispositivo** (2026-09-24): `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/edicao-do-vinculo-de-dispositivo-v2.3.0-sv-v.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418360/Edi+o+do+v+nculo+de+dispositivo+-+v2.3.0+-+SV+V+nculo+de+dispositivo
  - Seções: Campos passíveis de edição e suas condições: (13)
- **FAQ - JSR - v2.3.0 - [SV] Vínculo de dispositivo** (2026-09-24): `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/faq-jsr-v2.3.0-sv-vinculo-de-dispositivo.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418333/FAQ+-+JSR+-+v2.3.0+-+SV+V+nculo+de+dispositivo
- **Máquina de estados - v2.3.0- [SV] Vínculo de dispositivo** (2026-09-24): `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/maquina-de-estados-v2.3.0-sv-vinculo-de-disp.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418165/M+quina+de+estados+-+v2.3.0-+SV+V+nculo+de+dispositivo
  - Seções: Vinculação de Conta (13); AWAITING_RISK_SIGNALS (17); AWAITING_ACCOUNT_HOLDER_VALIDATION (21); AWAITING_ENROLLMENT (25); AUTHORISED (29); REJECTED (33); REVOKED (37); Iniciação de Pagamentos (45)
- **[SV] API - Pagamentos sem Redirecionamento** (2023-12-06): `conhecimento/docs/sv/sv-api-pagamentos-sem-redirecion/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/141557761/SV+API+-+Pagamentos+sem+Redirecionamento
  - Seções: Páginas desta seção (16)
- **v2.3.0 - [SV] Vínculo de dispositivo** (2026-09-24): `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418115/v2.3.0+-+SV+V+nculo+de+dispositivo
  - Seções: Páginas desta seção (21)
- **Changelog - [SV] Vínculo de dispositivo - v2.3.0 - v2.2.0** (2026-09-24): `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/changelog-sv-vinculo-de-dispositivo-v2.3.0-v.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418419/Changelog+-+SV+V+nculo+de+dispositivo+-+v2.3.0+-+v2.2.0
  - Seções: Alteração na parte de orientações dentro do swagger (13); POST /enrollments (20); GET /enrollments/{enrollmentId} (25); PATCH /enrollments/{enrollmentId} (31); POST /enrollments/{enrollmentId}/fido-registration-options (36); POST /enrollments/{enrollmentId}/fido-registration (42); POST /enrollments/{enrollmentId}/risk-signals (47); POST /enrollments/{enrollmentId}/fido-sign-options (52); POST /consents/{consentId}/authorise (57); POST /recurring-consents/{recurringConsentId}/authorise (62)
- **Informações Técnicas - [SV] Vínculo de dispositivo - v2.3.0** (2026-10-26): `conhecimento/docs/sv/v2.3.0-sv-vinculo-de-dispositivo/informacoes-tecnicas-sv-vinculo-de-dispositi.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2147418376/Informa+es+T+cnicas+-+SV+V+nculo+de+dispositivo+-+v2.3.0
  - Seções: Informação Técnica (13); Especificação em OAS 3.0 (17)

## Jornada otimizada

- **Jornada Otimizada** (2025-09-15): `conhecimento/docs/apis/jornada-otimizada/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1128890377/Jornada+Otimizada
  - Seções: Introdução (13); O que é (19); Serviços de pagamento contemplados (27); Escopo de dados (34); Consentimentos independentes (38); Relacionamento entre consentimentos (45); Revogação de consentimento (52); Páginas desta seção (60)
- **Jornada sem Redirecionamento - [JO] Jornada Otimizada v1.0** (2025-09-15): `conhecimento/docs/apis/jornada-otimizada/jornada-sem-redirecionamento-jo-jornada-otim.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1128857617/Jornada+sem+Redirecionamento+-+JO+Jornada+Otimizada+v1.0
  - Seções: Fluxo Base (19); Criação do Consentimento de Dados (33); Permissions (54); Criação do Consentimento de Jornada sem Redirecionamento (JSR) (61); Seleção de Recursos (72); Identificação da Jornada (81); Aprovação do Consentimento (92); Criação do access-token (104); Renovação do access-token (109); Gerenciamento dos Consentimentos (120); Consentimento de Dados (Secundário) (126); Consentimento de Jornada sem Redirecionamento (Primário) (132); Diagrama de Sequência (137); 1. Autenticação Técnica (141); 2. Criação do Consentimento de Dados (Secundário) (146); 3. Criação do Consentimento JSR (Primário – Vínculo de Dispositivo) (159); 4. PAR (Pushed Authorization Request) (171); 5. Autenticação e Aprovação Unificada (177); 6. Troca do Authorization Code por Tokens (185); 7. Descoberta de Recursos e Consulta de Saldos (193); 8. Iniciação de Pagamentos (via JSR) (201); 9. Renovação do Access Token (207); 10. Revogação (215)
- **Orientações Gerais - [JO] Jornada Otimizada v1.0** (2025-09-15): `conhecimento/docs/apis/jornada-otimizada/orientacoes-gerais-jo-jornada-otimizada-v1.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1129250817/Orienta+es+Gerais+-+JO+Jornada+Otimizada+v1.0
  - Seções: Jornada Otimizada (20); Pré-Requisitos (33); Criação dos Consentimentos (39); Chamada ao PAR endpoint (47); Identificação da Jornada (53); Aprovação do Consentimento (68); Criação do access-token (76); Renovação do access-token (82)
- **Transferências Inteligentes - [JO] Jornada Otimizada v1.0** (2025-09-15): `conhecimento/docs/apis/jornada-otimizada/transferencias-inteligentes-jo-jornada-otimi.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1129021472/Transfer+ncias+Inteligentes+-+JO+Jornada+Otimizada+v1.0
  - Seções: Fluxo Base (19); Criação do Consentimento de Dados (33); Permissions (54); Criação do Consentimento de Transferências Inteligentes (61); Seleção de Recursos (72); Identificação da Jornada (81); Aprovação do Consentimento (92); Criação do access-token (104); Renovação do access-token (109); Gerenciamento dos Consentimentos (120); Consentimento de Dados (Secundário) (126); Consentimento de Transferências Inteligentes (Primário) (131); Diagrama de Sequência (137); 1. Autenticação Técnica (141); 2. Criação do Consentimento de Dados (Secundário) (146); 3. Criação do Consentimento de Transferências Inteligentes (Primário) (159); 4. PAR (Pushed Authorization Request) (171); 5. Autenticação e Aprovação Unificada (177); 6. Troca do Authorization Code por Tokens (185); 7. Descoberta de Recursos e Consulta de Dados (193); 8. Iniciação de Pagamentos (201); 9. Renovação do Access Token (207)

## Conteúdo comum da iniciação de pagamentos

- **[SV] Iniciação de Pagamentos - Conteúdo comum entre os produtos** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301569/SV+Inicia+o+de+Pagamentos+-+Conte+do+comum+entre+os+produtos
  - Seções: Páginas desta seção (19)
- **[SV] Assinatura de Mensagem vs Idempotência** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/sv-assinatura-de-mensagem-vs-idempotencia.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301669/SV+Assinatura+de+Mensagem+vs+Idempot+ncia
- **[SV] Como Assinar o Payload** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/sv-como-assinar-o-payload.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301632/SV+Como+Assinar+o+Payload
- **[SV] Convenções de formatação e fuso horário de campos de data e hora** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/sv-convencoes-de-formatacao-e-fuso-horario-d.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301690/SV+Conven+es+de+formata+o+e+fuso+hor+rio+de+campos+de+data+e+hora
- **[SV] Idempotência** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/sv-idempotencia.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301590/SV+Idempot+ncia
  - Seções: Por que é necessário tratarmos a Idempotência do POST/PATCH? (19); Como mitigarmos esse risco? (23); Conjunto inicial de regras propostas na aplicação da idempotência: (31); Cenários de uso de idempotência (43)
- **[SV] Recomendação Uso de Polling e Controle de Acesso** (2024-12-06): `conhecimento/docs/sv/sv-iniciacao-de-pagamentos-conte/sv-recomendacao-uso-de-polling-e-controle-de.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/728301611/SV+Recomenda+o+Uso+de+Polling+e+Controle+de+Acesso
  - Seções: Controle de acesso (15)

## Webhook

- **Endpoints suportados - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549218/Endpoints+suportados+-+Webhook+-+v1.3.0
  - Seções: Páginas desta seção (17)
- **Pagamentos automáticos - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-automaticos-webhook-v1.3.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549453/Pagamentos+autom+ticos+-+Webhook+-+v1.3.0
  - Seções: API - Pagamentos Automáticos (13); Tipos de evento (15); Endpoints (23); Máquinas de estados (30); Obrigatoriedade (36); Casos de Uso (44); Notificação sobre consentimento (48); Condicionalidades para disparo de eventos (56); Notificações sobre edição da autorização (63); Notificação sobre pagamento (67); Cenários de notificações (75); Diagramas de Sequência (84); Consulta de Consentimento (90); Consulta de Pagamento (94); Conteúdo do Payload/ URL (98); Payload (104); URL (115); Header das Requests / Responses (129); Código de Resposta HTTP (152); Segurança (158); Orientação em caso de falha (164); Requisitos Não Funcionais (177); Orientações para as Iniciadoras e Detentoras (186)
- **Pagamentos sem redirecionamento - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-sem-redirecionamento-webhook-v1.3.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549234/Pagamentos+sem+redirecionamento+-+Webhook+-+v1.3.0
  - Seções: Jornada sem redirecionamento (13); Notificação sobre a edição de um vínculo de conta (15); Tipos de evento (24); Notificação sobre a vinculação da conta (32)
- **Pagamentos - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/endpoints-suportados-webhook-v1/pagamentos-webhook-v1.3.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549347/Pagamentos+-+Webhook+-+v1.3.0
  - Seções: API - Pagamentos (13); Máquinas de estados (21); Obrigatoriedade (27); Casos de Uso (35); Notificação sobre consentimento (39); Notificação sobre pagamento: Arranjo Pix (52); Cenários de notificações (60); Diagramas de Sequência (69); Consulta de Consentimento (75); Consulta de Pagamento (79); Conteúdo do Payload/ URL (83); Payload (89); URL (99); Header das Requests / Responses (113); Código de Resposta HTTP (136); Segurança (142); Orientação em caso de falha (148); Requisitos Não Funcionais (160); Orientações para as Iniciadoras e Detentoras (169)
- **Informações Gerais - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/informacoes-gerais-webhook-v1.3/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549137/Informa+es+Gerais+-+Webhook+-+v1.3.0
  - Seções: O que é? (13); Por que será utilizado? (19); Usabilidade (29); Páginas desta seção (39)
- **Registro do Webhook - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/informacoes-gerais-webhook-v1.3/registro-do-webhook-webhook-v1.3.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549185/Registro+do+Webhook+-+Webhook+-+v1.3.0
  - Seções: Registro (15); Diretório (17); DCR/DCM (21); Definição do Swagger de DCR/DCM (23); Prazo para sincronização (34); Software Statement (38); Definição do campo do Software Statement: (40); URI base (57)
- **Versionamento - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/informacoes-gerais-webhook-v1.3/versionamento-webhook-v1.3.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549203/Versionamento+-+Webhook+-+v1.3.0
- **v1.3.0 - Webhook** (2026-01-12): `conhecimento/docs/webhook/v1.3.0-webhook/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549121/v1.3.0+-+Webhook
  - Seções: Páginas desta seção (18)
- **Changelog - Webhook - v1.3.0 - v1.2.0** (2026-01-12): `conhecimento/docs/webhook/v1.3.0-webhook/changelog-webhook-v1.3.0-v1.2.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549594/Changelog+-+Webhook+-+v1.3.0+-+v1.2.0
  - Seções: Alterações na seção de orientações do swagger (17); POST /payments/{versionApi}/consents/{consentId} (24); Request (26); Response (31); POST /payments/{versionApi}/pix/payments/{paymentId} (36); Request (38); Response (43); POST /enrollments/{versionApi}/enrollments/{enrollmentId} (48); Request (50); Response (57); POST /automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId} (62); Request (64); Response (69); POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId} (74); Request (76); Response (82)
- **Changelog - Webhook - v1.3.0 - v1.3.0-rc.1** (2026-01-12): `conhecimento/docs/webhook/v1.3.0-webhook/changelog-webhook-v1.3.0-v1.3.0-rc.1.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436516816/Changelog+-+Webhook+-+v1.3.0+-+v1.3.0-rc.1
  - Seções: Alterações na seção de orientações do swagger (17); POST /payments/{versionApi}/consents/{consentId} (23); Request (25); Response (30); POST /payments/{versionApi}/pix/payments/{paymentId} (35); Request (37); Response (42); POST /enrollments/{versionApi}/enrollments/{enrollmentId} (47); Request (49); Response (54); POST /automatic-payments/{versionApi}/pix/recurring-payments/{recurringPaymentId} (59); Request (61); Response (66); POST /automatic-payments/{versionApi}/recurring-consents/{recurringConsentId} (71); Request (73); Response (79)
- **Informações Técnicas - Webhook - v1.3.0** (2026-01-12): `conhecimento/docs/webhook/v1.3.0-webhook/informacoes-tecnicas-webhook-v1.3.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1436549567/Informa+es+T+cnicas+-+Webhook+-+v1.3.0
  - Seções: Informação Técnica (13); Especificação em OAS 3.0 (17)
- **Webhook** (2023-05-15): `conhecimento/docs/webhook/webhook/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/105021457/Webhook
  - Seções: Páginas desta seção (63)

## Piloto

- **Piloto de Jornada Otimizada - Diretrizes Gerais** (2026-06-03): `conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-otimizada-diretrizes-gerai.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1716944915/Piloto+de+Jornada+Otimizada+-+Diretrizes+Gerais
- **Piloto de Jornada sem redirecionamento (JSR) 2.2.0** (2026-05-04): `conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-sem-redirecionamento-jsr-2.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1449754670/Piloto+de+Jornada+sem+redirecionamento+JSR+2.2.0

## Requisitos não funcionais

- **Requisitos não Funcionais** (2023-07-20): `conhecimento/docs/geral/requisitos-nao-funcionais/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17956981/Requisitos+n+o+Funcionais
  - Seções: Classificação dos endpoints (13); Páginas desta seção (22)
- **Desempenho** (2024-03-27): `conhecimento/docs/geral/requisitos-nao-funcionais/desempenho.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17891396/Desempenho
- **Disponibilidade** (2024-06-03): `conhecimento/docs/geral/requisitos-nao-funcionais/disponibilidade.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17891406/Disponibilidade
- **Indisponibilidade Programada** (2026-05-21): `conhecimento/docs/geral/requisitos-nao-funcionais/indisponibilidade-programada.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1808269313/Indisponibilidade+Programada
- **Limites de tráfego** (2025-06-13): `conhecimento/docs/geral/requisitos-nao-funcionais/limites-de-trafego.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17989722/Limites+de+tr+fego
  - Seções: Limites por origem - TPM (Transações por minuto) (13); Limites globais - TPS (Transações por segundo) (63)
- **Limites operacionais** (2025-06-13): `conhecimento/docs/geral/requisitos-nao-funcionais/limites-operacionais.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17924220/Limites+operacionais
  - Seções: Paginação no contexto dos limites operacionais (53); Exemplo do uso do pagination-key (67)
- **Referência** (2026-10-28): `conhecimento/docs/geral/requisitos-nao-funcionais/referencia.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17957025/Refer+ncia
  - Seções: Relatórios e Métricas (13); Dados Abertos (26); Dados do Cliente (92); Serviços (229); Portabilidade de Crédito (265); Webhook (277)
- **Timeout** (2022-10-28): `conhecimento/docs/geral/requisitos-nao-funcionais/timeout.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17891413/Timeout

## Motor de conformidade

Base para testes e desenvolvimento. A especificação está acima dele.

- `conhecimento/motor/planos/cs-enrollments-api-v2.2.0-b52519.md`
- `conhecimento/motor/planos/cs-enrollments-api-v2.3.0-4fa218.md`
- `conhecimento/motor/planos/cs-optimised-journey-v1.0-59e743.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-automatic-payments-open-fvp-6f8918.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-automatic-payments-scheduling-restricted-fv-e19615.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-payments-open-fvp-d2710e.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-payments-scheduling-restricted-fvp-1db660.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-automatic-payments-api-v2.2.1-open-fvp-111dee.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-core-open-fvp-cba269.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-enrollments-api-v2.3.0-open-fvp-fd74c1.md`
