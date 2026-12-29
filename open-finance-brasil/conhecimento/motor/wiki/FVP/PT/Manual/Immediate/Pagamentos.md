---
title: Pagamentos
---

[← FVP Manual / FVP Aberta](FVP/PT/Manual/Immediate)

# FVP Manual - Pagamentos

Esta página reúne os planos manuais da FVP para Pagamentos. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Payments API - v5.0.0 - Open FVP
Nome técnico: `fvp-payments-e2e_open_test-plan-v5`

Valida o fluxo completo de pagamentos Pix (E2E) em produção na API v5, do pre-flight de configuração do servidor à seleção de conta devedora, proxy inválido e pagamentos recorrentes nos formatos custom, diário e mensal, com criação, autorização, agendamento e cancelamento de consentimentos e pagamentos.

### Antes de começar
- A conta credora pode ser CPF ou CNPJ.
- Todos os módulos rodam na mesma execução. Os pagamentos recorrentes terminam agendados (SCHD); o plano não espera a liquidação deles.
- O módulo sem conta devedora liquida um Pix de fato (ACSC), então a conta usada precisa de saldo para ele.

### Campos do formulário de configuração
<details>
<summary>14 campos</summary>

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
| Payment consent - Creditor Account CPF / CNPJ | Obrigatório | CPF/CNPJ da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| Payment consent - Creditor Account Proxy | Obrigatório | Proxy da conta do credor (ex.: chave Pix). Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>7 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| fvp-preflight-cert-check-payments-test-v5 | Confere, antes do fluxo, que o servidor publicou no Diretório os endpoints de pagamento na versão 5.0.0. |
| payments_api_no-debtor-account_open_test-module_v5 | Paga um Pix sem informar a conta devedora na requisição, deixando a escolha para o detentor; o pagamento é liquidado normalmente (ACSC). |
| payments_api_fake-email-proxy_open_test-module_v5 | Pagamento com e-mail inválido como chave proxy é rejeitado (RJCT) ou recusado de imediato (422 DETALHE_PAGAMENTO_INVALIDO / PAGAMENTO_RECUSADO_DETENTORA). |
| fvp-payments_api_recurring-payments-custom-core_open_test-module_v5 | Cria um consentimento recorrente personalizado (5 datas) e confirma os 5 pagamentos agendados (SCHD). |
| fvp-payments_api_recurring-payments-patch_open_test-module_v5 | Cria um consentimento recorrente de 5 pagamentos diários e valida o cancelamento pela iniciadora, primeiro de um pagamento avulso e depois de todos. |
| fvp-payments_api_recurring-payments-monthly-core_open_test-module_v5 | Cria um consentimento recorrente mensal (dia 31, com ajuste para meses mais curtos) e confirma os 5 pagamentos agendados (SCHD). |
| fvp-payments_api_recurring-payments-custom-not-cancelled_open_test-module_v5 | Cria um consentimento recorrente personalizado de 2 pagamentos e confirma que ambos ficam agendados (SCHD). |

</details>

### Histórico de versões
<details>
<summary>2 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 03/07/2026 | - | Plano disponibilizado na suíte |
| 09/07/2026 | 5.0.0 | Versão passou a ser registrada no nome do plano |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>7 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 03/07/2026 | Plano de teste criado na FVP. | Não | - |  |
| 13/07/2026 | Documentação do plano reformulada. | Não | - | Página própria com resumo, campos do formulário, módulos, avisos e histórico, em português e inglês. |
| 11/09/2026 | Os módulos de pagamentos e de consentimentos passaram a validar as respostas contra a versão atual da especificação OpenAPI. | Não | - |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 17/11/2026 | Removidas as instruções de agendamento, que pertencem ao plano Restricted. | Não | - | O plano Open roda numa única execução: os pagamentos recorrentes terminam agendados e não há módulos de acompanhamento. |
| 01/12/2026 | Payments API v5.0.0 FVP Aberta, módulos recorrentes custom, custom-not-cancelled, monthly e patch: cada pagamento agendado agora é consultado enquanto estiver RCVD, PDNG ou ACCP antes de exigir SCHD. Um pagamento ainda pendente logo após o POST não reprova mais o módulo. | Não | - |  |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em organização diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Baixar a planilha deste plano](uploads/1696eaf169959004f68f2e945835cdfa/FVP-Payments-API-v5.0.0-Open-FVP.xlsx)

---

[↑ FVP Aberta](FVP/PT/Manual/Immediate) · [◀ Dados do Cliente](FVP/PT/Manual/Immediate/Dados) · [FVP Restrita ▶](FVP/PT/Manual/Scheduled)

<!-- assuretools:published 98feeb19c8c06 -->
