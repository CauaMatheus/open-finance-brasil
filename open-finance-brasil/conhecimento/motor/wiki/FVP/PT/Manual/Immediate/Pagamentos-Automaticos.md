---
title: Pagamentos Automáticos
---

[← FVP Manual / FVP Aberta](FVP/PT/Manual/Immediate)

# FVP Manual - Pagamentos Automáticos

Esta página reúne os planos manuais da FVP para Pagamentos Automáticos. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Automatic Payments API - v2.2.1 - Sweeping - Open FVP
Nome técnico: `fvp-automatic-sweeping-payments_open_test-plan-v2-2-1`

Valida a criação, autorização e execução de consentimentos e pagamentos recorrentes do tipo Sweeping Accounts (varredura de conta), incluindo expiração por prazo e por valor total, revogação, rejeição por credora divergente, bloqueio por startDateTime futuro e validação de scope.

### Antes de começar
- Janela de execução: Plano imediato: todos os módulos executam na mesma sessão, sem janela noturna. Mantenha o servidor do participante online durante a execução.
- Deve ser CNPJ (o Pix Automático não aceita CPF como conta credora).
- A conta devedora precisa de saldo suficiente para os pagamentos executados na sessão: os módulos core liquidam até R$ 1,00 no total, e o módulo wrong-creditor tenta pagamentos de R$ 300,00 cada.
- Se brazilCpf/brazilCnpj não estiverem configurados, os módulos core usam o CPF de fallback 99991111140.

### Campos do formulário de configuração
<details>
<summary>12 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| Payment consent - Creditor Account ISPB | Obrigatório | Deve ser preenchido com o ISPB da conta creditada no SPI. Somente números, 8 dígitos. |
| Payment consent - Creditor Account Issuer | Obrigatório | Código da agência emissora sem o dígito verificador. Somente números, até 4 dígitos. |
| Payment consent - Creditor Account Number | Obrigatório | Número da conta do usuário recebedor, incluindo o dígito verificador (se aplicável). Caracteres alfanuméricos devem ser convertidos para 0. Somente números, até 20 dígitos. |
| Payment consent - Creditor Account Type | Obrigatório | Tipos de conta utilizados para pagamento. Deve seguir os formatos definidos na documentação Swagger da API. |
| Payment consent - Creditor Account Name | Obrigatório | Nome da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>9 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| fvp_automatic-payments_api_revoked-consent_test-module_v2-2-1 | Consentimento sem prazo de expiração é revogado; após a revogação, tentativas de pagamento são bloqueadas (401/422) e o refresh token deixa de ser válido. |
| fvp_automatic-payments_api_sweeping-accounts-consent-edition_test-module_v2-2-1 | Tentativa de editar o consentimento de sweeping via PATCH é recusada (CAMPO_NAO_PERMITIDO) e os campos permanecem inalterados. |
| fvp_automatic-payments_api_sweeping-accounts-core_test-module_v2-2-1 | Fluxo principal de sweeping: dois pagamentos somando o valor total do consentimento (1,00 BRL) são liquidados (ACSC) e o consentimento é consumido. |
| fvp_automatic-payments_api_sweeping-accounts-totalAllowedAmount_test-module_v2-2-1 | Pagamento que ultrapassa o valor total permitido do consentimento é rejeitado (LIMITE_VALOR_TOTAL_CONSENTIMENTO_EXCEDIDO). |
| fvp_automatic-payments_api_expirationDateTime_test-module_v2-2-1 | Confirma que o consentimento expira na data definida (expirationDateTime) e que pagamentos após a expiração são bloqueados (401/422). |
| fvp_automatic-payments_api_invalid-scope_test-module_v2-2-1 | Consentimento autorizado com escopo incorreto falha no redirect ou tem o pagamento bloqueado (403). |
| fvp_automatic-payments_api_startDateTime_test-module_v2-2-1 | Pagamento emitido antes da data de início (startDateTime) do consentimento é rejeitado (PAGAMENTO_DIVERGENTE_CONSENTIMENTO). |
| fvp_automatic-payments_api_sweeping-accounts-consents-core_test-module_v2-2-1 | Confirma que o consentimento de sweeping não expira em 5 minutos enquanto aguarda autorização (a suite espera 7 minutos antes de validar). |
| fvp_automatic-payments_api_sweeping-accounts-wrong-creditor_test-module_v2-2-1 | Diversas tentativas de pagamento com credora divergente (documento, proxy, conta) são rejeitadas (PAGAMENTO_DIVERGENTE_CONSENTIMENTO / PARAMETRO_NAO_INFORMADO). |

</details>

### Observações
- O módulo expirationDateTime aguarda 2 minutos (sleep da suite) para verificar a expiração do consentimento; reserve tempo extra na execução.
- O módulo sweeping-accounts-consents-core aguarda 7 minutos (sleep da suite) para validar que o consentimento não expira prematuramente.
- A conta credora (Creditor Account CPF/CNPJ) deve ser um CNPJ para planos de Pix Automático (incluindo Sweeping Accounts); CPF não é aceito como credora.
- Preencha brazilCpf OU brazilCnpj conforme o tipo do devedor (PF ou PJ); nunca os dois ao mesmo tempo.

### Histórico de versões
<details>
<summary>3 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 29/10/2025 | - | Plano disponibilizado na suíte |
| 26/06/2026 | 2.2.0 | Versão disponibilizada |
| 06/10/2026 | 2.2.1 | Versão disponibilizada |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>5 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 06/10/2026 | Plano publicado na versão 2.2.1, substituindo a 2.2.0. | Não | - |  |
| 21/10/2026 | O módulo de credor incorreto do sweeping obtém a identificação do credor da configuração, então pode rodar com detentora CNPJ e não apenas CPF. O resumo foi corrigido: a identificação viaja no proxy, não na conta do credor. | Não | [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901) |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em organização diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |
| 23/12/2026 | Quando o retorno da autorização chega vazio, sete módulos agora dizem se o seu login na ferramenta ainda valia naquele momento: os seis da Jornada Otimizada que esperam uma recusa e o de escopo inválido de Automatic Payments v2.2.1. Antes mostravam uma mensagem genérica de login mesmo quando valia. | Não | [#2945](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2945) |  |

</details>

[Baixar a planilha deste plano](uploads/a1c2bff30f9dbe8777ce54b6e5bd092f/FVP-Automatic-Payments-API-v2.2.1-Sweeping-Open-FVP.xlsx)

## ⚙️ 2) Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP
Nome técnico: `fvp-automatic-pix-payments_open_test-plan-v2-2-1`

Valida o ciclo completo de pagamentos automáticos via Pix recorrente (v2.2.1) na modalidade Open FVP, cobrindo autorização e execução de consentimentos recorrentes, agendamento de parcelas, edição de limites do consentimento, revogação e rejeição por divergência de valores, datas ou credora.

### Antes de começar
- deve ser CNPJ (o Pix Automático não suporta CPF como credora)

### Campos do formulário de configuração
<details>
<summary>15 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| Recurring Payment consent - Contract Debtor Name | Obrigatório | Nome do devedor do contrato. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento recorrente para todos os módulos de teste que enviam o campo firstPayment. |
| Recurring Payment consent - Contract Debtor Identification | Obrigatório | Identificação do devedor do contrato. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento recorrente para todos os módulos de teste que enviam o campo firstPayment. |
| Payment consent - Creditor Account ISPB | Obrigatório | Deve ser preenchido com o ISPB da conta creditada no SPI. Somente números, 8 dígitos. |
| Payment consent - Creditor Account Issuer | Obrigatório | Código da agência emissora sem o dígito verificador. Somente números, até 4 dígitos. |
| Payment consent - Creditor Account Number | Obrigatório | Número da conta do usuário recebedor, incluindo o dígito verificador (se aplicável). Caracteres alfanuméricos devem ser convertidos para 0. Somente números, até 20 dígitos. |
| Payment consent - Creditor Account Type | Obrigatório | Tipos de conta utilizados para pagamento. Deve seguir os formatos definidos na documentação Swagger da API. |
| Payment consent - Creditor Account Name | Obrigatório | Nome da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| Payment consent - Creditor Account CPF / CNPJ | Obrigatório | CPF/CNPJ da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>15 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| fvp_automatic-payments_api_automatic-pix-semanal-core_open_test-module_v2-2-1 | Fluxo principal de pagamento automático semanal: o primeiro pagamento é liquidado (ACSC) e a segunda parcela é agendada e depois cancelada. |
| fvp_automatic-payments_api_automatic-pix-scheduled-firstPayment_open_test-module_v2-2-1 | Primeiro pagamento sem conta devedora; valida que o servidor devolve a conta devedora após a autorização e agenda a parcela seguinte. |
| fvp_automatic-payments_api_automatic-pix-consent-edition-permissive_open_test-module_v2-2-1 | Edita o consentimento via PATCH (nome da credora, limite de valor, expiração) e confirma que o pagamento seguinte é agendado normalmente. |
| fvp_automatic-payments_api_automatic-pix-failed-firstPayment_open_test-module_v2-2-1 | Primeiro pagamento com valor divergente do consentimento é recusado (RJCT / PAGAMENTO_DIVERGENTE_CONSENTIMENTO); a parcela seguinte é agendada (SCHD). |
| fvp_automatic-payments_api_automatic-pix-revoked_open_test-module_v2-2-1 | Após liquidar o primeiro pagamento (ACSC), revoga o consentimento via PATCH; a parcela seguinte é cancelada ou rejeitada por consentimento revogado. |
| fvp_automatic-payments_api_automatic-pix-consent-edition-negative_open_test-module_v2-2-1 | Quatro tentativas inválidas de edição do consentimento via PATCH, todas recusadas com 422 (DETALHE_EDICAO_INVALIDO / PARAMETRO_NAO_INFORMADO). |
| fvp_automatic-payments_api_automatic-pix-firstPayment-invalid-creditor_open_test-module_v2-2-1 | Pagamento com conta credora diferente da do consentimento é rejeitado (RJCT / PAGAMENTO_DIVERGENTE_CONSENTIMENTO). |
| fvp_automatic-payments_api_automatic-pix-maximumVariableAmount_open_test-module_v2-2-1 | Parcela acima do valor máximo variável do consentimento é rejeitada (LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO). |
| fvp_automatic-payments_api_automatic-pix-no-limits_test-module_v2-2-1 | Consentimento sem limites de valor nem primeiro pagamento definido; as duas parcelas são agendadas (SCHD) normalmente. |
| fvp_automatic-payments_api_automatic-pix-invalid-dates-later_test-module_v2-2-1 | Parcela agendada além do prazo permitido é rejeitada (FORA_PRAZO_PERMITIDO). |
| fvp_automatic-payments_api_automatic-pix-referenceStartDate_test-module_v2-2-1 | Parcela com data anterior à data de início de referência do consentimento é rejeitada (PAGAMENTO_DIVERGENTE_CONSENTIMENTO). |
| fvp_automatic-payments_api_automatic-pix-scheduling-before-firstPayment_test-module_v2-2-1 | Parcela agendada antes da data do primeiro pagamento é rejeitada (PAGAMENTO_DIVERGENTE_CONSENTIMENTO). |
| fvp_automatic-payments_api_automatic-pix-invalid-dates-sooner_test-module_v2-2-1 | Parcela agendada antes do prazo mínimo permitido é rejeitada (FORA_PRAZO_PERMITIDO). |
| fvp_automatic-payments_api_automatic-pix-unmatching-creditor_test-module_v2-2-1 | Pagamento com credora de ISPB do Banco Central e conta aleatória é aceito pela detentora (a falha é esperada apenas na liquidação no SPI). |
| fvp_automatic-payments_api_automatic-pix-fixedAmount_test-module_v2-2-1 | Parcela com valor diferente do valor fixo do consentimento é rejeitada (PAGAMENTO_DIVERGENTE_CONSENTIMENTO). |

</details>

### Observações
- O Pix Automático é destinado exclusivamente a pagamentos para pessoas jurídicas (CNPJ). A conta credora deve pertencer a uma empresa; pagamentos para CPF não são válidos neste fluxo.
- O campo creditorCpfCnpj (Creditor Account CPF/CNPJ) deve ser preenchido com CNPJ para o Pix Automático; CPF não é aceito neste plano.

### Histórico de versões
<details>
<summary>3 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 29/10/2025 | - | Plano disponibilizado na suíte |
| 26/06/2026 | 2.2.0 | Versão disponibilizada |
| 06/10/2026 | 2.2.1 | Versão disponibilizada |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>5 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 06/10/2026 | Plano publicado na versão 2.2.1, substituindo a 2.2.0. | Não | - |  |
| 23/10/2026 | O módulo de datas inválidas posteriores do pix automático envia referenceStartDate como D+8 em vez de D+1, e o pagamento passa a carregar paymentReference R/D+8/P1W. Uma execução preparada com as datas antigas deixa de corresponder ao que o módulo envia. | Não | [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903) |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 17/11/2026 | Removidas as instruções de agendamento e retry, que pertencem ao plano Restricted. | Não | - | O plano Open não tem módulos de acompanhamento, então os saldos por dia e a janela noturna não se aplicam. |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em organização diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Baixar a planilha deste plano](uploads/9231e17e2eca4aa9ec8b869dfbb2ca13/FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Open-FVP.xlsx)

---

[↑ FVP Aberta](FVP/PT/Manual/Immediate) · [◀ Enrollments](FVP/PT/Manual/Immediate/Enrollments) · [Portabilidade de Crédito ▶](FVP/PT/Manual/Immediate/Portabilidade)

<!-- assuretools:published 188696f177a133 -->
