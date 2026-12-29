# Mapa de documentos: ofb-monitoramento

Arquivo gerado por `scripts/mapas.py` na atualização da base. Não edite. Caminhos a partir da raiz do plugin. O número entre parênteses é a linha da seção no arquivo.

## Especificações

- **common 2.0.1** (versão estável mais recente publicada): YAML `conhecimento/openapi/common/2.0.1.yaml`
  - Ficha: `conhecimento/specs/common-2.0.1.md`
  - Seções: Descrição geral (5); Endpoints (11); GET /status (18); Parâmetros (22); Resposta 200 (29); GET /outages (190); Parâmetros (194); Resposta 200 (201)
- **admin 2.0.1** (versão estável mais recente publicada): YAML `conhecimento/openapi/admin/2.0.1.yaml`
  - Ficha: `conhecimento/specs/admin-2.0.1.md`
  - Seções: Descrição geral (5); Endpoints (11); GET /metrics (17); Parâmetros (21); Resposta 200 (29)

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

## Monitoramento e gestão de consequências

- **2.6.2 - Taxa de Conversão - v4[VIGENTE]** (2026-12-17): `conhecimento/docs/monit/2.6.2-taxa-de-conversao/2.6.2-taxa-de-conversao-v4-vigente.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2172437133/2.6.2+-+Taxa+de+Convers+o+-+v4+VIGENTE
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (22); 3. Sobre a Métrica (35); 3.1. Fontes informacionais (45); 3.2. Identificação dos produtos (51); 4. Total de Solicitações de Criação de Consentimentos (67); 5. Cálculo da Taxa de Conversão (146); 5.1. Período de apuração (154); 5.2. Fonte PCM (168); 5.2.1. Denominador: Quantidade de solicitações de consentimentos válidas (170); 5.2.2. Numerador: Quantidade de consentimentos autorizados (332); 5.4. Exemplo Taxa de Conversão unificada para pagamentos (631); e mais 18
- **Completude campos PJ** (2026-12-18): `conhecimento/docs/monit/bsc-monitoramento-pf-pj/completude-campos-pj.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2311389204/Completude+campos+PJ
  - Seções: Completude campos PJ (13); 1. Controle de Versão (18); 2. Introdução e Objetivos (24); 3. Sobre a Métrica (33); 3.1. Fontes informacionais (37); 3.2. Identificação dos produtos (47); 3.3. Identificação de PF e PJ (59); 3.4. Campos avaliados e valores aceitos (71); 4. Total de Consentimentos (94); 5. Cálculo do Percentual de Preenchimento (100); 5.1. Período de apuração (105); 5.2. Denominador: Consentimentos avaliados (109); e mais 15
- **Funil de Conversão** (2026-12-18): `conhecimento/docs/monit/bsc-monitoramento-pf-pj/funil-de-conversao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2300215301/Funil+de+Convers+o
  - Seções: Funil de Conversão (13); 1. Controle de Versão (18); 2. Introdução e Objetivos (24); 3. Sobre a Métrica (35); 3.1. Fontes informacionais (49); 3.2. Identificação dos produtos (62); 3.3. Identificação de PF e PJ (74); 3.4. Porte da empresa e natureza jurídica (87); 4. Total de Solicitações de Criação de Consentimentos (107); 5. Cálculo da Taxa de Conversão (116); 5.1. Período de apuração (124); 5.2. Denominador: Quantidade de solicitações válidas (131); e mais 19
- **Funil de Efetivação** (2026-12-18): `conhecimento/docs/monit/bsc-monitoramento-pf-pj/funil-de-efetivacao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2300215406/Funil+de+Efetiva+o
  - Seções: Funil de Efetivação (13); 1. Controle de Versão (18); 2. Introdução e Objetivos (24); 3. Sobre a Métrica (35); 3.1. Fontes informacionais (47); 3.2. Identificação dos produtos (59); 3.3. Identificação de PF e PJ (70); 3.4. Porte da empresa e natureza jurídica (88); 4. Total de Solicitações de Pagamento (108); 5. Cálculo da Taxa de Efetivação de Pagamento (120); 5.1. Período de apuração (128); 5.2. Denominador: Quantidade de solicitações de pagamento válidas (135); e mais 18
- **Uso de Consentimento** (2026-12-18): `conhecimento/docs/monit/bsc-monitoramento-pf-pj/uso-de-consentimento.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2300706843/Uso+de+Consentimento
  - Seções: Uso de Consentimento (13); 1. Controle de Versão (18); 2. Introdução e Objetivos (24); 3. Sobre a Métrica (33); 3.1. Fontes informacionais (45); 3.2. Identificação dos produtos e das famílias (56); 3.3. Identificação de PF e PJ (81); 3.4. Porte da empresa e natureza jurídica (93); 4. O que conta como uso (113); 5. Cálculo dos Indicadores (130); 5.1. Período de apuração (132); 5.2. Consentimentos com uso (139); e mais 20
- **Visão Geral - Monitoramento PF PJ** (2026-12-18): `conhecimento/docs/monit/bsc-monitoramento-pf-pj/visao-geral-monitoramento-pf-pj.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2311553037/Vis+o+Geral+-+Monitoramento+PF+PJ
  - Seções: Visão Geral (13); 1. Controle de Versão (18); 2. Introdução e Objetivos (24); 3. Sobre a Métrica (37); 3.1. De onde vem cada nota (39); 3.2. Produtos (51); 3.3. Instituição de referência (63); 3.4. Período de apuração (69); 4. Notas de Origem (73); 4.1. Conversão (77); 4.2. Efetivação (81); 4.3. Completude (85); e mais 19
- **Tempo de Experiência de Autorização** (2026-09-25): `conhecimento/docs/monit/bsc-payment-status/tempo-de-experiencia-de-autorizacao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2140962954/Tempo+de+Experi+ncia+de+Autoriza+o
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Sobre a Métrica (23); 3.1. Fontes informacionais (27); 3.2. Critérios de tempo de experiência de autorização (40); 3.3. Regra de deduplicação (63); 3.4. Jornada Fido (77); 3.5. Jornada Hybrid (147); 4. Cálculo do Tempo de Experiência de Autorização (185); 4.1. Período de apuração (187); 4.2. Regra de fuso horário (BRT) (205); 4.3. Chave de cruzamento entre Jornadas (213); e mais 18
- **Tempo de Experiência de Efetivação** (2026-10-08): `conhecimento/docs/monit/bsc-payment-status/tempo-de-experiencia-de-efetivacao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2140962897/Tempo+de+Experi+ncia+de+Efetiva+o
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Sobre a Métrica (30); 3.1. Fontes informacionais (34); 3.2. Critérios de tempo de experiência de efetivação (41); 3.3. Regra de deduplicação (60); 3.4. Pagamento (81); 3.5. Pix Automático (138); 3.6. Transferência Inteligente (189); 4. Cálculo do Tempo de Experiência de Efetivação (230); 4.1. Período de apuração (232); 4.2. Regra de fuso horário (BRT) (252); e mais 19
- **2.1 e 2.4 - Resiliência de APIs** (2026-09-24): `conhecimento/docs/monit/bsc-produtos/2.1-e-2.4-resiliencia-de-apis.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2042101788/2.1+e+2.4+-+Resili+ncia+de+APIs
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 2.1. Identificação dos produtos (32); 3. Interpretação dos Dados no Painel (48); 3.1. Controles (52); 3.2. Notas | Volume (71); 3.3. Visão Geral das Instituições - Evolução das notas de Resiliência (79); 3.4. Detalhamento Diário - Métricas de Resiliência (87); 4. Referências Normativas (97)
- **Comparação com o Ecossistema** (2026-11-05): `conhecimento/docs/monit/bsc-produtos/comparacao-com-o-ecossistema.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2153775162/Compara+o+com+o+Ecossistema
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (23); 3.1. Controles (35); 3.2. Evolução da Média Geral (54); 3.3. Conversão de Consentimento | Volumes e Taxas (60); 3.4. Efetivação de Pagamento | Volumes e Taxas (68); 4. Referências Normativas (76)
- **Histórico de Notas** (2026-10-05): `conhecimento/docs/monit/bsc-produtos/historico-de-notas.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2146369779/Hist+rico+de+Notas
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (27); 3.1. Controles (39); 3.2. Evolução Mensal das Notas de Produtos (58); Média Geral por Produto (60); 4. Referências Normativas (66)
- **Panorama do Ecossistema** (2026-10-05): `conhecimento/docs/monit/bsc-produtos/panorama-do-ecossistema.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2153381891/Panorama+do+Ecossistema
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (25); 3.1. Controles (37); 3.2. Visão Geral do Ecossistema (55); Notas por pilar e Taxas (59); Volumes e Conformidade (65); Evolução do Ecossistema | Média Geral (73); 3.3. Detalhamento dos Conglomerados (79); 4. Referências Normativas (105)
- **Visão Geral - Monitoramento de Produtos** (2026-08-05): `conhecimento/docs/monit/bsc-produtos/visao-geral-monitoramento-de-produtos.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2024931340/Vis+o+Geral+-+Monitoramento+de+Produtos
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (23); 3.1. Controles (27); 3.2. Notas e Volumes por Produto (45); 3.3. Monitoramento de Produtos | Notas por Indicador (55); 3.4. Média Geral por Produtos (61); 4. Referências Normativas (67)
- **2.1.I - Tempo de resposta de APIs** (2026-06-09): `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.i-tempo-de-resposta-de-apis.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1645182984/2.1.I+-+Tempo+de+resposta+de+APIs
  - Seções: Controle de versão (13); Introdução e Objetivos (23); Sobre a Métrica (29); Metodologia Simplificada (49); Aspectos Técnicos (53); Interpretação dos Resultados (69); Exemplo Ilustrativo (91); Interpretação dos Dados no Painel (132); Dados e Fontes (282); Limitações e Considerações (286); Material de Suporte (290); Responsável pela Aprovação AOF (296)
- **2.1.II - Disponibilidade das APIs** (2026-06-09): `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.ii-disponibilidade-das-apis.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1644920842/2.1.II+-+Disponibilidade+das+APIs
  - Seções: Controle de versão (13); Introdução e Objetivos (23); Sobre a Métrica (29); Metodologia Simplificada (62); Aspectos Técnicos (73); Interpretação dos Resultados (106); 1.1 Conformidade - Disponibilidade Diária (110); 2.1 Conformidade - Disponibilidade Longa (141); Conformidade (147); 2.1 Conformidade - Disponibilidade geral (172); Interpretação dos Dados no Painel (180); Dados e Fontes (328); e mais 3
- **2.1.III - Volume de requisições com status code HTTP 529** (2026-06-09): `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.1.iii-volume-de-requisicoes-com-status-cod.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1645215749/2.1.III+-+Volume+de+requisi+es+com+status+code+HTTP+529
  - Seções: Controle de versão (13); Introdução e Objetivos (21); Sobre a Métrica (25); Metodologia Simplificada (29); Aspectos Técnicos (35); Interpretação dos Resultados (40); Interpretação dos Dados no Painel (87); Dados e Fontes (209); Limitações e Considerações (213); Material de Suporte (217); Responsável pela Aprovação AOF (223)
- **2.4 - Reporte de Informações** (2026-06-09): `conhecimento/docs/monit/bsc-resiliencia-de-apis/2.4-reporte-de-informacoes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1646657540/2.4+-+Reporte+de+Informa+es
  - Seções: Controle de versão (13); Introdução e Objetivos (22); Sobre a Métrica (26); Metodologia Simplificada (35); Interpretação dos Resultados (51); Período de Apuração dos Dados (87); Interpretação dos Dados no Painel (91); Dados e Fontes (293); Limitações e Considerações (297); Material de Suporte (301); Responsável pela Aprovação AOF (307)
- **Visão Geral - Resiliência de APIs** (2026-03-30): `conhecimento/docs/monit/bsc-resiliencia-de-apis/visao-geral-resiliencia-de-apis.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1645740034/Vis+o+Geral+-+Resili+ncia+de+APIs
  - Seções: Controle de versão (13); Introdução e Objetivos (19); Interpretação dos Dados no Painel (23); Dados e Fontes (65); Limitações e Considerações (69); Material de Suporte (73); Responsável pela Aprovação AOF (79)
- **Efetivação de Pagamento - v2[Vigente]** (2026-12-11): `conhecimento/docs/monit/efetivacao-de-pagamento/efetivacao-de-pagamento-v2-vigente.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2025685070/Efetiva+o+de+Pagamento+-+v2+Vigente
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (20); 3. Sobre a Métrica (31); 3.1. Fontes informacionais (45); 3.2. Identificação dos produtos (49); 4. Total de Solicitações de Pagamento (62); 5. Cálculo da Taxa de Efetivação de Pagamento (129); 5.1. Período de apuração (137); 5.2. Denominador: Quantidade de solicitações de pagamento válidas (151); 5.3. Numerador - Quantidade de pagamentos liquidados (168); 6. Interpretação dos Resultados (192); 6.1. Cálculo das Metas (TOP 3) (196); e mais 16
- **2.6.I. Experiência do cliente - Jornada do cliente** (2026-11-30): `conhecimento/docs/monit/experiencia-do-usuario/2.6.i.-experiencia-do-cliente-jornada-do-cli.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1789263883/2.6.I.+Experi+ncia+do+cliente+-+Jornada+do+cliente
  - Seções: ITEM 2.6.1 (13); Controle de versão (15); Introdução e Objetivos (21); Sobre a Métrica (40); Metodologia Simplificada (50); Período de Apuração (52); Metodologia de Avaliação da Conformidade (56); Classificação das Instituições (60); Interpretação dos Resultados (83); Exemplo Ilustrativo (85); Dados e Fontes (91); Limitações e Considerações (99); e mais 2
- **2.2.I. Acompanhamento de implementação de versões iniciais e de novas versões de APIs** (2026-11-30): `conhecimento/docs/monit/governanca/2.2.i.-acompanhamento-de-implementacao-de-ve.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/498499852/2.2.I.+Acompanhamento+de+implementa+o+de+vers+es+iniciais+e+de+novas+vers+es+de+APIs
  - Seções: ITEM 2.2 - I (13); Controle de versão (15); Introdução e Objetivos (22); Calendário de Certificação (28); Sobre a Métrica (32); Metodologia de Cálculo e Verificação (41); A. Cálculo de Cumprimento de Marcos (Maturidade) (43); B. Verificação de Publicação e Operação (55); Interpretação dos Resultados (61); Tratamento das Desconformidades (73); Dados e Fontes (89); Limitações e Considerações (104); e mais 1
- **2.2.II. Acompanhamento de versões implementadas de APIs e artefatos associados** (2026-11-30): `conhecimento/docs/monit/governanca/2.2.ii.-acompanhamento-de-versoes-implementa.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2270233210/2.2.II.+Acompanhamento+de+vers+es+implementadas+de+APIs+e+artefatos+associados
  - Seções: Controle de versão (15); 1. Introdução e Objetivos (21); 2. Glossário (25); 3. Regras imprescindíveis (37); 3.1. Como a métrica é medida (39); 3.2. Correção dentro do SLA do ticket (43); 4. Interpretação dos Dados no Painel (47)
- **2.2.III. Cumprimento regulatório das modalidades de participação** (2026-12-02): `conhecimento/docs/monit/governanca/2.2.iii.-cumprimento-regulatorio-das-modalid.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/498499905/2.2.III.+Cumprimento+regulat+rio+das+modalidades+de+participa+o
  - Seções: Controle de versão (15); 1. Introdução e Objetivos (23); 2. Glossário (27); 2.1. Papéis e modalidades (40); 3. Regras imprescindíveis (52); 3.1. Quais instituições entram na apuração (56); 3.2. Quando é apurado (64); 3.3. Critérios de consideração e exceções (68); 4. Interpretação dos Dados (88); 4.1. Interpretação dos Dados no Painel (113)
- **2.2.IV. Retirada das versões antigas das APIs de ambiente produtivo e do cadastro no diretório** (2026-11-30): `conhecimento/docs/monit/governanca/2.2.iv.-retirada-das-versoes-antigas-das-api.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/498499951/2.2.IV.+Retirada+das+vers+es+antigas+das+APIs+de+ambiente+produtivo+e+do+cadastro+no+diret+rio
  - Seções: Controle de versão (15); Introdução e Objetivos (22); Sobre a Métrica (26); Metodologia Simplificada (30); Interpretação dos Resultados (36); Dados e Fontes (44); Limitações e Considerações (52); Responsável pela Aprovação AOF (62)
- **2.3. Metas de prazo máximo para atendimento de tickets** (2026-11-30): `conhecimento/docs/monit/governanca/2.3.-metas-de-prazo-maximo-para-atendimento.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/782401538/2.3.+Metas+de+prazo+m+ximo+para+atendimento+de+tickets
  - Seções: Controle de versão (15); 1. Introdução e Objetivos (24); 2. Glossário (28); 3. Regras imprescindíveis (40); 3.1. Quais tickets entram na apuração (44); 3.2. Quais tickets não entram (56); 3.3. Nível de apuração (73); 3.4. Quando é apurado (79); 3.5. Classificação e conformidade (83); 4. Fluxo da apuração (97); 5. Interpretação dos Dados no Painel (111)
- **2.5. Índice de Qualidade dos Dados (IQD)** (2026-11-30): `conhecimento/docs/monit/indice-de-qualidade-de-dados-iqd/2.5.-indice-de-qualidade-dos-dados-iqd.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/498500234/2.5.+ndice+de+Qualidade+dos+Dados+IQD
  - Seções: ITEM 2.5 (13); Controle de versão (15); Introdução e Objetivos (25); Glossário (31); Sobre o Índice (46); Processo IQD (57); Processamento dos dados (59); Componentes do IQD (81); Índice de Confiabilidade (IC) (83); Fator de Consistência (FC) (89); Índice de Abrangência (IA) (95); Cálculo do Índice de Qualidade de Dados (IQD) (101); e mais 9
- **Monitoramento e Gestão de Consequências** (2026-12-02): `conhecimento/docs/monit/monitoramento-e-gestao-de-conseq/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/498499604/Monitoramento+e+Gest+o+de+Consequ+ncias
  - Seções: Controle de versão (13); Objetivo (21); Escopo (25); Referências (33); Processos e Diretrizes de monitoramento (44); Páginas desta seção (52)
- **Painéis de Monitoramento e métricas de itens monitorados** (2026-12-01): `conhecimento/docs/monit/monitoramento-e-gestao-de-conseq/paineis-de-monitoramento-e-metricas-de-itens.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2229698580/Pain+is+de+Monitoramento+e+m+tricas+de+itens+monitorados
  - Seções: Controle de versão (13); 1. Objetivo (19); 2. Escopo (23); 3. Painéis de Monitoramento (27); 4. Referências (39)
- **Visão Geral Painel Consolidador Métricas Regulatórias** (2026-11-13): `conhecimento/docs/monit/painel-consolidador-metricas-reg/visao-geral-painel-consolidador-metricas-reg.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2241331327/Vis+o+Geral+Painel+Consolidador+M+tricas+Regulat+rias
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (27); 3.1. Controles (31); 3.2. Visão Geral (48); 3.3. Linha do tempo (54); 3.4. Tabela de Detalhamento (62); 3.5. Mapa de Conformidade Regulatória por Conglomerado (78); 4. Referências Normativas (86)
- **Visão Instituição** (2026-11-13): `conhecimento/docs/monit/painel-consolidador-metricas-reg/visao-instituicao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2239529028/Vis+o+Institui+o
  - Seções: 1. Controle de Versão (13); 2. Introdução e Objetivos (19); 3. Interpretação dos Dados no Painel (25); 3.1. Controles (29); 3.2. Detalhe do Último Fechamento (KPIs) (49); Indicadores (KPIs) (55); 4. Linha do Tempo por Item Monitorado (65); 5. Referências Normativas (73)
- **Plano de Adequação** (2026-10-29): `conhecimento/docs/monit/plano-de-adequacao/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/922288135/Plano+de+Adequa+o
  - Seções: Controle de versão (13); 1. Introdução e Objetivos (21); 2. Procedimento Operacional Padrão (POP) (25); 3.1. Correção do Plano de Adequação (73); 3.2. Autodeclaração (97); 3.3. Comunicação BCB (184); Páginas desta seção (190)
- **Guia de preenchimento do Modelo de Plano de Adequação** (2026-10-16): `conhecimento/docs/monit/plano-de-adequacao/guia-de-preenchimento-do-modelo-de-plano-de.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1939374255/Guia+de+preenchimento+do+Modelo+de+Plano+de+Adequa+o
  - Seções: Controle de versão (13); 1. Introdução e Objetivos (20); 2. Aplicação (24); 3. Documentos de referência (28); 4. Finalidade da resposta (35); 5. Cadeia de adequação: etapas que sustentam a resposta (48); 6. Critérios de rejeição - Exemplos (61); 7. Aplicação por item monitorado (75); 2.1 I Tempo de resposta das APIs (Desempenho) (96); 2.1 II Disponibilidade das APIs (117); 2.1 III Requisições com status code HTTP 529 (138); 2.2 I Versões iniciais e novas versões de APIs (159); e mais 9
- **Modelo de Plano de Adequação** (2026-10-19): `conhecimento/docs/monit/plano-de-adequacao/modelo-de-plano-de-adequacao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1939374081/Modelo+de+Plano+de+Adequa+o
  - Seções: Controle de versão (13); 1. Dados da Instituição (19); 2. Definições (35); 2.1 Contexto do Problema (39); 2.2 Causa Identificada (43); 2.3 Soluções Aplicadas (47); 2.4 Controles Mitigatórios (51); 2.5 Cronograma do Plano de Adequação (55); 2.6 Registro e Validação da conclusão de ações no Plano de Adequação (69); 2.7 Aprovação e Assinatura (77); 3. Glossário (81)
- **Procedimento Operacional Padrão - Instituições participantes** (2026-10-02): `conhecimento/docs/monit/procedimento-operacional-padrao/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2081456167/Procedimento+Operacional+Padr+o+-+Institui+es+participantes
  - Seções: Controle de versão (13); 1. Introdução e Objetivos (20); 2. Métricas monitoradas (24); 3. Papéis e Responsabilidades macro (38); 4. Procedimento Operacional Padrão (POP) (46); Páginas desta seção (70)
- **Análise da Desconformidade Apontada e Contestação** (2026-10-13): `conhecimento/docs/monit/procedimento-operacional-padrao/analise-da-desconformidade-apontada-e-contes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2164555838/An+lise+da+Desconformidade+Apontada+e+Contesta+o
  - Seções: Controle de versão (13); 1. Introdução e Objetivos (19); 2. Procedimento Operacional Padrão (POP) (23); 2.1. Contestação (33)
- **Avaliação Específica / Diagnóstico** (2026-10-13): `conhecimento/docs/monit/procedimento-operacional-padrao/avaliacao-especifica-diagnostico.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2164621354/Avalia+o+Espec+fica+Diagn+stico
  - Seções: Controle de versão (13); 1. Introdução e Objetivos (19); 2. Procedimento Operacional Padrão (POP) (23)
- **Relatório de Situações de Desconformidade** (2026-10-13): `conhecimento/docs/monit/procedimento-operacional-padrao/relatorio-de-situacoes-de-desconformidade.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2164621346/Relat+rio+de+Situa+es+de+Desconformidade
  - Seções: ontrole de versão (13); 1. Introdução e Objetivos (19); 2. Procedimento Operacional Padrão (POP) (23)

## Ferramenta de Validação em Produção (FVP)

- **FAQ FVP** (2026-08-18): `conhecimento/docs/ops/faq-fvp/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306162/FAQ+FVP
  - Seções: Subpáginas: (26); Páginas desta seção (31)
- **Dúvidas comuns** (2026-08-18): `conhecimento/docs/ops/faq-fvp/duvidas-comuns.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306175/D+vidas+comuns
  - Seções: Dúvidas comuns sobre a ferramenta (15); Dúvidas comuns sobre notificações e encerramento dos tickets (30); Dúvidas comuns sobre o comportamento dos testes (44); Múltipla Alçada (71)
- **Erros comuns nos testes** (2026-08-14): `conhecimento/docs/ops/faq-fvp/erros-comuns-nos-testes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306207/Erros+comuns+nos+testes
  - Seções: Erros de acesso e sessão (13); Mensagens de erro nos logs (35); Suporte e Dúvidas Adicionais (87)
- **Fluxo de ticket - Testes de longa duração** (2026-08-18): `conhecimento/docs/ops/fluxo-de-ticket-testes-de-longa/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306009/Fluxo+de+ticket+-+Testes+de+longa+dura+o
  - Seções: Plataforma de agendamento (Scheduler) (40); Páginas desta seção (54)
- **Deleção de clients** (2026-08-14): `conhecimento/docs/ops/fluxo-de-ticket-testes-de-longa/delecao-de-clients.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306054/Dele+o+de+clients
  - Seções: Cuidados obrigatórios (41); Suporte e Dúvidas Adicionais (49)
- **FVP Automática** (2026-12-04): `conhecimento/docs/ops/fvp-automatica/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305227/FVP+Autom+tica
  - Seções: Introdução (13); Responsabilidades de execução (19); Subpáginas: (25); Páginas desta seção (32)
- **Escopos de testes e base teórica** (2026-08-18): `conhecimento/docs/ops/fvp-automatica/escopos-de-testes-e-base-teorica.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305240/Escopos+de+testes+e+base+te+rica
  - Seções: Escopo de testes (13); Acompanhamento e comunicação de falhas (19); Descoberta no Diretório e geração dos planos (47); Clients de testes (76); Software Statements cujos clients DEVEM ser deletados (80); Software Statements cujos clients NÃO devem ser deletados (91)
- **Fluxo de tickets** (2026-08-14): `conhecimento/docs/ops/fvp-automatica/fluxo-de-tickets.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305256/Fluxo+de+tickets
  - Seções: Abertura de tickets (13); Manutenção de tickets (30); Página de resultados (38); Suporte e Dúvidas Adicionais (48)
- **Tabela de testes** (2026-08-18): `conhecimento/docs/ops/fvp-automatica/tabela-de-testes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305321/Tabela+de+testes
- **Testes e validações** (2026-08-14): `conhecimento/docs/ops/fvp-automatica/testes-e-validacoes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305295/Testes+e+valida+es
  - Seções: Execução dos testes da FVP Automática na FVP Manual (13); Configuração de Teste – FVP (Ambiente de Produção) (37); Execução no Motor de Conformidade Funcional (45); Configuração de Teste – FVP (Ambiente de Produção) (53)
- **FVP Manual - Fornecedor** (2026-12-02): `conhecimento/docs/ops/fvp-manual-fornecedor/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305416/FVP+Manual+-+Fornecedor
  - Seções: Suporte e Dúvidas Adicionais (38); Páginas desta seção (42)
- **Testes de longa duração** (2026-08-14): `conhecimento/docs/ops/fvp-manual-fornecedor/testes-de-longa-duracao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305445/Testes+de+longa+dura+o
  - Seções: Como funcionam os testes agendados – longa duração (17); Software Statements utilizados nos testes agendados (25); Suporte e Dúvidas Adicionais (65)
- **FVP Manual** (2026-08-18): `conhecimento/docs/ops/fvp-manual/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305343/FVP+Manual
  - Seções: Introdução (13); Nesta seção você encontrará (21); Subpáginas: (29); Páginas desta seção (44)
- **Pré-requisitos e configurações para execução** (2026-11-03): `conhecimento/docs/ops/fvp-manual/pre-requisitos-e-configuracoes-para-execucao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306078/Pr+-requisitos+e+configura+es+para+execu+o
  - Seções: A. Criando uma conta no Diretório de Produção (15); B. Escopo de acesso ao Diretório (28); C. Acessando a plataforma (54); D. Criando um plano de testes (60); Boas práticas (87); Entendendo o Redirecionamento (98); Suporte e Dúvidas Adicionais (132)
- **Solicitações de dispensas - Waiver** (2026-11-03): `conhecimento/docs/ops/fvp-manual/solicitacoes-de-dispensas-waiver.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306144/Solicita+es+de+dispensas+-+Waiver
  - Seções: O que é uma Waiver (13); Quando solicitar (21); Como solicitar (29); Prazos e análise (35); Suporte e Dúvidas Adicionais (43)
- **Guia de Operação da Ferramenta de Validação em Produção** (2026-08-17): `conhecimento/docs/ops/guia-de-operacao-da-ferramenta-d/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305214/Guia+de+Opera+o+da+Ferramenta+de+Valida+o+em+Produ+o
  - Seções: Subpáginas: (17); Páginas desta seção (35)
- **Glossário FVP** (2026-08-14): `conhecimento/docs/ops/guia-de-operacao-da-ferramenta-d/glossario-fvp.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306236/Gloss+rio+FVP
- **O que é Ciclo de Monitoramento?** (2026-09-24): `conhecimento/docs/ops/guia-de-operacao-da-ferramenta-d/o-que-e-ciclo-de-monitoramento.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065306119/O+que+Ciclo+de+Monitoramento
  - Seções: Definição dos ciclos (13); Cronograma de execução (32); Monitoramento via Quicksight (40); Suporte e Dúvidas Adicionais (56)
- **Monitoramento FVP - Ciclos** (2026-09-24): `conhecimento/docs/ops/monitoramento-fvp-ciclos/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305356/Monitoramento+FVP+-+Ciclos
  - Seções: Subpáginas (15); Páginas desta seção (22)
- **FVP Manual - Instituição** (2026-12-02): `conhecimento/docs/ops/monitoramento-fvp-ciclos/fvp-manual-instituicao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305387/FVP+Manual+-+Institui+o
- **Quem executa os testes?** (2026-09-24): `conhecimento/docs/ops/monitoramento-fvp-ciclos/quem-executa-os-testes.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305369/Quem+executa+os+testes
  - Seções: FVP Manual – Ciclo Aberto (29); FVP Manual – Ciclo Restrito (37); Suporte e Dúvidas Adicionais (68)
- **Planos de execução agendada – Longa Duração** (2026-08-14): `conhecimento/docs/ops/planos-de-execucao-agendada-long/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305657/Planos+de+execu+o+agendada+Longa+Dura+o
  - Seções: Planos e módulos de execução agendada – longa duração: (13); Páginas desta seção (22)
- **Enrollments + Pagamentos Automaticos - Longa Duração** (2026-10-08): `conhecimento/docs/ops/planos-de-execucao-agendada-long/enrollments-pagamentos-automaticos-longa-dur.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305716/Enrollments+Pagamentos+Automaticos+-+Longa+Dura+o
- **Enrollments + Pagamentos - Longa Duração** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-agendada-long/enrollments-pagamentos-longa-duracao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305692/Enrollments+Pagamentos+-+Longa+Dura+o
- **Pagamentos Automáticos - Liquidação – Longa Duração** (2026-08-18): `conhecimento/docs/ops/planos-de-execucao-agendada-long/pagamentos-automaticos-liquidacao-longa-dura.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305764/Pagamentos+Autom+ticos+-+Liquida+o+Longa+Dura+o
- **Pagamentos Automáticos - Retry – Longa duração** (2026-08-18): `conhecimento/docs/ops/planos-de-execucao-agendada-long/pagamentos-automaticos-retry-longa-duracao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305788/Pagamentos+Autom+ticos+-+Retry+Longa+dura+o
- **Pagamentos v5 – Pix Agendado – Longa Duração** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-agendada-long/pagamentos-v5-pix-agendado-longa-duracao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305740/Pagamentos+v5+Pix+Agendado+Longa+Dura+o
- **Portabilidade de Crédito - Crédito Pessoal sem Consignação – Testes de Longa Duração** (2026-11-03): `conhecimento/docs/ops/planos-de-execucao-agendada-long/portabilidade-de-credito-credito-pessoal-sem.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305812/Portabilidade+de+Cr+dito+-+Cr+dito+Pessoal+sem+Consigna+o+Testes+de+Longa+Dura+o
- **Planos de execução imediata** (2026-08-14): `conhecimento/docs/ops/planos-de-execucao-imediata/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305476/Planos+de+execu+o+imediata
  - Seções: Planos e módulos de execução imediata: (13); Páginas desta seção (26)
- **Dados do Cliente** (2026-08-18): `conhecimento/docs/ops/planos-de-execucao-imediata/dados-do-cliente.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305585/Dados+do+Cliente
- **Enrollments - Jornada Sem Redirecionamento** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/enrollments-jornada-sem-redirecionamento.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305633/Enrollments+-+Jornada+Sem+Redirecionamento
- **Optimised Journey - v1.0 - Automatic Payments API** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/optimised-journey-v1.0-automatic-payments-ap.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2232517099/Optimised+Journey+-+v1.0+-+Automatic+Payments+API
- **Optimised Journey – v1.0 – Core** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/optimised-journey-v1.0-core.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2233466881/Optimised+Journey+v1.0+Core
- **Optimised Journey – v1.0 - Enrollments API** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/optimised-journey-v1.0-enrollments-api.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2232582451/Optimised+Journey+v1.0+-+Enrollments+API
- **Pagamentos Automáticos - Pix Automático** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/pagamentos-automaticos-pix-automatico.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305489/Pagamentos+Autom+ticos+-+Pix+Autom+tico
  - Seções: Modelo de Configuração FVP (77)
- **Pagamentos Automáticos - Sweeping** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/pagamentos-automaticos-sweeping.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305537/Pagamentos+Autom+ticos+-+Sweeping
- **Pagamentos V5 – No Debtor Account** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/pagamentos-v5-no-debtor-account.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305513/Pagamentos+V5+No+Debtor+Account
- **Pagamentos V5 – Not Cancelled** (2026-11-06): `conhecimento/docs/ops/planos-de-execucao-imediata/pagamentos-v5-not-cancelled.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305561/Pagamentos+V5+Not+Cancelled
- **Portabilidade de Crédito - Crédito Pessoal sem Consignação** (2026-11-03): `conhecimento/docs/ops/planos-de-execucao-imediata/portabilidade-de-credito-credito-pessoal-sem.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305609/Portabilidade+de+Cr+dito+-+Cr+dito+Pessoal+sem+Consigna+o
- **Planos e suas configurações** (2026-12-02): `conhecimento/docs/ops/planos-e-suas-configuracoes/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305463/Planos+e+suas+configura+es
  - Seções: Páginas desta seção (38)
- **Tratamento de Tickets e Falhas** (2026-08-14): `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305836/Tratamento+de+Tickets+e+Falhas
  - Seções: Introdução (13); Gestão dos Tickets (24); Subpáginas: (54); Páginas desta seção (61)
- **Ciclo Aberto** (2026-08-14): `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/ciclo-aberto.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305892/Ciclo+Aberto
  - Seções: Abertura de tickets (19); Encerramento do ticket (36); Suporte e Dúvidas Adicionais (50)
- **Ciclo Restrito** (2026-08-19): `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/ciclo-restrito.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305925/Ciclo+Restrito
  - Seções: Abertura do ticket de Notificação (23); Encerramento do ticket (38); Suporte e Dúvidas Adicionais (46); Fluxo resumido: (52)
- **Reexecução e Contestação** (2026-08-19): `conhecimento/docs/ops/tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305963/Reexecu+o+e+Contesta+o
  - Seções: Como decidir a ação correta? (21); Ticket de Reexecução (28); Como abrir um ticket de reexecução ? (43); Resultados da Contestação (66); Testes de Longa Duração (80); Ticket de Contestação (90); Direcionamento da análise (96); Exemplos de Erro Técnico (104); Exemplos de Erro Operacional (109); Como abrir um ticket de contestação ? (116); Resultados da Contestação (171); Ficou com dúvida? (190); e mais 2

## Testes em produção, piloto e onboarding

- **Critérios de Onboarding** (2025-10-30): `conhecimento/docs/ops/criterios-de-onboarding/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1209991188/Crit+rios+de+Onboarding
  - Seções: Páginas desta seção (21)
- **Onboarding de Credora de Crédito** (2026-09-10): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-credora-de-credito.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2112061469/Onboarding+de+Credora+de+Cr+dito
- **Onboarding de Detentores de Conta** (2026-10-22): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-detentores-de-conta.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1209925664/Onboarding+de+Detentores+de+Conta
- **Onboarding de Iniciadores de Transações de Pagamentos (ITPs)** (2025-11-07): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-iniciadores-de-transacoes-de-p.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1210318906/Onboarding+de+Iniciadores+de+Transa+es+de+Pagamentos+ITPs
- **Onboarding de Proponente de Crédito** (2026-10-27): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-proponente-de-credito.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2212495383/Onboarding+de+Proponente+de+Cr+dito
- **Onboarding de Receptores de Dados** (2025-10-30): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-receptores-de-dados.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1210548229/Onboarding+de+Receptores+de+Dados
- **Onboarding de Transmissores de Dados** (2025-11-03): `conhecimento/docs/ops/criterios-de-onboarding/onboarding-de-transmissores-de-dados.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/995131396/Onboarding+de+Transmissores+de+Dados
- **Solicitação de participação de processo de onboarding de novos entrantes** (2026-09-10): `conhecimento/docs/ops/criterios-de-onboarding/solicitacao-de-participacao-de-processo-de-o.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/932970497/Solicita+o+de+participa+o+de+processo+de+onboarding+de+novos+entrantes
- **Critérios de Piloto** (2026-02-03): `conhecimento/docs/ops/criterios-de-piloto/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1210155014/Crit+rios+de+Piloto
  - Seções: Páginas desta seção (18)
- **Piloto CIBA** (2026-11-18): `conhecimento/docs/ops/criterios-de-piloto/piloto-ciba.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2255487037/Piloto+CIBA
- **Piloto de Jornada Otimizada - Diretrizes Gerais** (2026-06-03): `conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-otimizada-diretrizes-gerai.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1716944915/Piloto+de+Jornada+Otimizada+-+Diretrizes+Gerais
- **Piloto de Jornada sem redirecionamento (JSR) 2.2.0** (2026-05-04): `conhecimento/docs/ops/criterios-de-piloto/piloto-de-jornada-sem-redirecionamento-jsr-2.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1449754670/Piloto+de+Jornada+sem+redirecionamento+JSR+2.2.0
- **Piloto de Portabilidade de Crédito sem Consignação v1.0.0** (2026-10-06): `conhecimento/docs/ops/criterios-de-piloto/piloto-de-portabilidade-de-credito-sem-consi.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1171619917/Piloto+de+Portabilidade+de+Cr+dito+sem+Consigna+o+v1.0.0
  - Seções: Introdução (13); Objetivos do Piloto (17); Especificações da Portabilidade de Crédito (26); Obrigatoriedade de participação (32); Público participante do piloto e restrição de usuários (39); Indicadores de sucesso das instituições (102); Painel Integrado de acompanhamento de indicadores (104); Critérios e indicadores a serem acompanhados (116); Consequências em caso de não atingimento dos critérios (153); Cronograma de execução dos testes manuais para o Piloto de Portabilidade de Crédito (166); Validações de UX para Credoras (172); 1. Preparação da gravação (176); e mais 10
- **Critérios para novas versões** (2026-10-07): `conhecimento/docs/ops/criterios-para-novas-versoes/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2171502659/Crit+rios+para+novas+vers+es
  - Seções: Páginas desta seção (17)
- **Portabilidade de Crédito sem Consignação v1.1.0** (2026-10-15): `conhecimento/docs/ops/criterios-para-novas-versoes/portabilidade-de-credito-sem-consignacao-v1.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2168782923/Portabilidade+de+Cr+dito+sem+Consigna+o+v1.1.0
  - Seções: Objetivo (13); Escopo (19)
- **Política de testes em produção** (2026-06-24): `conhecimento/docs/ops/politica-de-testes-em-producao/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/933003320/Pol+tica+de+testes+em+produ+o
  - Seções: Páginas desta seção (28)
- **Diretrizes gerais dos testes em produção** (2025-11-03): `conhecimento/docs/ops/politica-de-testes-em-producao/diretrizes-gerais-dos-testes-em-producao.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1209892867/Diretrizes+gerais+dos+testes+em+produ+o
- **Restrição de recursos e habilitação de usuários para testes** (2026-04-01): `conhecimento/docs/ops/politica-de-testes-em-producao/restricao-de-recursos-e-habilitacao-de-usuar.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/971341825/Restri+o+de+recursos+e+habilita+o+de+usu+rios+para+testes

## Jornada do cliente

- **17º - Ciclo de Monitoramento da Jornada UX** (2026-12-08): `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/17o-ciclo-de-monitoramento-da-jornada-ux.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/551059530/17+-+Ciclo+de+Monitoramento+da+Jornada+UX
  - Seções: Informações do Ciclo em andamento (13); Marcas Participantes (38); Cronograma (46)
- **Ciclo Monitoramento da Jornada do Cliente** (2026-07-24): `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/551059482/Ciclo+Monitoramento+da+Jornada+do+Cliente
  - Seções: 1. Definição do escopo (21); 2. Planejamento e Preparação (36); 3. Comunicação às Instituições Financeiras (42); 4. Execução de Teste (73); 5. Disponibilização dos Resultados (83); 6. Abertura dos tickets de Não Conformidade (92); 7. Validação da correção da Não Conformidade (132); 8. Apresentação dos Resultados (138); Páginas desta seção (144)
- **Gestão dos tickets de Não Conformidade** (2026-04-02): `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/gestao-dos-tickets-de-nao-conformidade.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/689045505/Gest+o+dos+tickets+de+N+o+Conformidade
  - Seções: Fluxo dos tickets de Não Conformidade (13); Detalhamento do fluxo - Parte 1 (17); Fluxo de Validação da Correção da Não Conformidade (37); Detalhamento do fluxo - Parte 2 (41); Critérios Mínimos para Geração da Evidência (53); Documentos anexados aos tickets de Não conformidade (74)
- **Histórico dos Ciclos de Monitoramento da Jornada UX** (2026-12-08): `conhecimento/docs/geral/ciclo-monitoramento-da-jornada-d/historico-dos-ciclos-de-monitoramento-da-jor.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/551059645/Hist+rico+dos+Ciclos+de+Monitoramento+da+Jornada+UX
  - Seções: Quadro resumo (13); Ciclo 1 de Monitoramento da Jornada UX (34); Ciclo 2 de Monitoramento da Jornada UX (57); Ciclo 3 de Monitoramento da Jornada UX (79); Ciclo 4 de Monitoramento da Jornada UX (103); Ciclo 5 de Monitoramento da Jornada UX (125); Ciclo 6 de Monitoramento da Jornada UX (147); Ciclo 7 de Monitoramento da Jornada UX (169); Ciclo 8 de Monitoramento da Jornada UX (192); Ciclo 9 de Monitoramento da Jornada UX (216); Ciclo 10 de Monitoramento da Jornada UX (244); Ciclo 11 de Monitoramento da Jornada UX (275); e mais 5
- **Monitoramento da Jornada do Cliente** (2026-03-17): `conhecimento/docs/geral/monitoramento-da-jornada-do-clie/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/551059457/Monitoramento+da+Jornada+do+Cliente
  - Seções: Principais fases previstas para o Ciclo de Monitoramento da Jornada UX (24); Planejamento e preparação (26); Avaliação (30); Produção dos resultados (relatório e dossiê) (37); Referências (41); Páginas desta seção (46)
- **Painel de Resultados do Monitoramento da Jornada do Cliente** (2026-09-15): `conhecimento/docs/geral/painel-de-resultados-do-monitora/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2128445466/Painel+de+Resultados+do+Monitoramento+da+Jornada+do+Cliente
  - Seções: Páginas desta seção (21)
- **Monitoramento de UX - Conformidade** (2026-09-15): `conhecimento/docs/geral/painel-de-resultados-do-monitora/monitoramento-de-ux-conformidade.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2127724576/Monitoramento+de+UX+-+Conformidade
  - Seções: Dashboard de Monitoramento - Conformidade de UX (13); Filtros disponíveis (21); Indicadores Gerais (37); Indicadores de Conformidade por Marca (69); Conformidade atualizada da Marca (As notas são dados on-line, baseado na atualização do ti (83); Indicadores por Jornada, Papel e Segmento (111)
- **Monitoramento de UX - Sucesso na Jornada** (2026-09-15): `conhecimento/docs/geral/painel-de-resultados-do-monitora/monitoramento-de-ux-sucesso-na-jornada.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2128183312/Monitoramento+de+UX+-+Sucesso+na+Jornada
  - Seções: Dashboard de Monitoramento do Sucesso na Jornada (13); Filtros disponíveis (21); Indicadores Gerais (37); Indicadores de Sucesso por Marca (73); Indicadores de Sucesso por Jornada (102); Indicadores de Sucesso por Jornada, Papel e Segmento (126)

## Painéis

- **Modelo de Especificação do Painel** (2025-11-27): `conhecimento/docs/geral/modelo-de-especificacao-do-painel.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1319567407/Modelo+de+Especifica+o+do+Painel
  - Seções: Modelo de Especificação do Painel (13); Principais Tabelas/Conjuntos de Dados (103); Conjunto de Dados 1: [Nome do Conjunto de Dados] (105); Conjunto de Dados 2: [Nome do Conjunto de Dados] (127); Relacionamentos/Unões (143); 4. Variáveis e Métricas Calculadas (155); Variável Calculada 1: [Nome da Variável] (157); Variável Calculada 2: [Nome da Variável] (181); Variável Calculada 3: [Nome da Variável] (203); Consulta 2: Dados Alvo (759)
- **Painel Unificado de Produtos** (2026-12-15): `conhecimento/docs/geral/painel-unificado-de-produtos.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2269446328/Painel+Unificado+de+Produtos
  - Seções: Como o painel funciona (17); Permissões de acesso (25); Categorias e funcionalidades (39); Painel Unificado de Produtos (52); Certificação 1 painel (56); Painel Geral Certificação (60); Pagamentos 3 painéis (66); Jornada Sem Redirecionamento (70); Pix Automático (78); Pagamentos (86); Portabilidade 1 painel (92); Portabilidade (96); e mais 7

## Status do ambiente e métricas

- **API Admin** (2023-10-16): `conhecimento/docs/apis/api-admin/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17376840/API+Admin
  - Seções: Páginas desta seção (42)
- **API Comum (Discovery)** (2023-12-19): `conhecimento/docs/apis/api-comum-discovery/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17377059/API+Comum+Discovery
  - Seções: Páginas desta seção (43)
- **v2.0.1 - API Admin** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-admin/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588481/v2.0.1+-+API+Admin
  - Seções: Páginas desta seção (17)
- **Changelog - Admin - v2.0.1 - v2.0.0** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-admin/changelog-admin-v2.0.1-v2.0.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588578/Changelog+-+Admin+-+v2.0.1+-+v2.0.0
  - Seções: Get /Outages (15); Get /Status (32)
- **Informações Gerais - API Admin - v2.0.1** (2025-11-11): `conhecimento/docs/apis/v2.0.1-api-admin/informacoes-gerais-api-admin-v2.0.1.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588501/Informa+es+Gerais+-+API+Admin+-+v2.0.1
  - Seções: Contexto (13); Visão geral (29); Listas de IPs liberados para acesso a API Admin​ (36); Visão de alto nível das estruturas de dados (53); Dicionário de Dados (57)
- **Informações Técnicas - Admin - v2.0.1** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-admin/informacoes-tecnicas-admin-v2.0.1.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429588554/Informa+es+T+cnicas+-+Admin+-+v2.0.1
  - Seções: Informação Técnica (13); Especificação em OAS 3.0 (17)
- **v2.0.1 - API Comum (Discovery)** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-comum-discovery/_index.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429654017/v2.0.1+-+API+Comum+Discovery
  - Seções: Páginas desta seção (17)
- **Changelog - Comum (Discovery) - v2.0.1 - v2.0.0** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-comum-discovery/changelog-comum-discovery-v2.0.1-v2.0.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429654107/Changelog+-+Comum+Discovery+-+v2.0.1+-+v2.0.0
  - Seções: Get /Outages (15); Get /Status (32)
- **Informações Gerais - API Comum (Discovery) -  v2.0.1** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-comum-discovery/informacoes-gerais-api-comum-discovery-v2.0.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429654037/Informa+es+Gerais+-+API+Comum+Discovery+-+v2.0.1
  - Seções: Contexto: (13); GET /discovery/v2/status. (27); Visão geral (29); Visão de alto nível das estruturas de dados (33); Dicionário de dados (37); Exemplo de código (41); GET /discovery/v2/outages. (75); Visão geral (77); Visão de alto nível das estruturas de dados (81); Dicionário de dados (85); Exemplo de código (89)
- **Informações Técnicas - API Comum (Discovery) -  v2.0.1** (2024-06-03): `conhecimento/docs/apis/v2.0.1-api-comum-discovery/informacoes-tecnicas-api-comum-discovery-v2.md` · https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/429654083/Informa+es+T+cnicas+-+API+Comum+Discovery+-+v2.0.1
  - Seções: Informação Técnica (13); Especificação em OAS 3.0 (17)

## Motor de conformidade

Base para testes e desenvolvimento. A especificação está acima dele.

- `conhecimento/motor/planos/fvp-all-plans-7fb9e1.md`
- `conhecimento/motor/planos/fvp-automatic-fvp-mirror-open-fvp-9df2c3.md`
- `conhecimento/motor/planos/fvp-automatic-payments-api-v2.2.1-automatic-pix-open-fvp-ee73c5.md`
- `conhecimento/motor/planos/fvp-automatic-payments-api-v2.2.1-automatic-pix-scheduling-restricted-ce5b35.md`
- `conhecimento/motor/planos/fvp-automatic-payments-api-v2.2.1-sweeping-open-fvp-d35cf1.md`
- `conhecimento/motor/planos/fvp-automatic-tests-5b9d5e.md`
- `conhecimento/motor/planos/fvp-credit-portability-api-v1.1.0-personal-open-fvp-91bf17.md`
- `conhecimento/motor/planos/fvp-credit-portability-api-v1.1.0-personal-scheduling-restricted-fvp-4c2c4b.md`
- `conhecimento/motor/planos/fvp-customer-data-apis-v2-v3-happy-path-open-fvp-4066c5.md`
- `conhecimento/motor/planos/fvp-dcr-tests-f71099.md`
- `conhecimento/motor/planos/fvp-directory-tests-6333de.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-automatic-payments-open-fvp-6f8918.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-automatic-payments-scheduling-restricted-fv-e19615.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-payments-open-fvp-d2710e.md`
- `conhecimento/motor/planos/fvp-enrollments-api-v2.3.0-payments-scheduling-restricted-fvp-1db660.md`
- `conhecimento/motor/planos/fvp-manual-client-deletion-restricted-fvp-fe91f8.md`
- `conhecimento/motor/planos/fvp-manual-plans-31f0c9.md`
- `conhecimento/motor/planos/fvp-new-testers-onboarding-account-enablement-41be75.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-automatic-payments-api-v2.2.1-open-fvp-111dee.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-core-open-fvp-cba269.md`
- `conhecimento/motor/planos/fvp-optimised-journey-v1.0-enrollments-api-v2.3.0-open-fvp-fd74c1.md`
- `conhecimento/motor/planos/fvp-payments-api-v5.0.0-open-fvp-d08d02.md`
- `conhecimento/motor/planos/fvp-payments-api-v5.0.0-scheduling-restricted-fvp-890e25.md`
- `conhecimento/motor/planos/fvp-product-tests-6d0caa.md`
