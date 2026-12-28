---
title: Pagamentos Automáticos
---

[← FVP Manual / FVP Restrita](FVP/PT/Manual/Scheduled)

# FVP Manual - Pagamentos Automáticos

Esta página reúne os planos manuais da FVP para Pagamentos Automáticos. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP
Nome técnico: `fvp-automatic-pix-payments_restricted_test-plan-v2-2-1`

Valida o ciclo completo de pagamentos automáticos via Pix recorrente (sweeping scheduling) na API Automatic Payments v2.2.1, cobrindo criação e autorização de consentimento recorrente, agendamento de pagamento, polling de status e fluxos de retry, tanto com falha e reagendamento quanto com retry bem-sucedido.

### Antes de começar
**Saldo em conta**
- D+0: exatamente R$ 0,00 (obrigatório)
- D+1: exatamente R$ 0,00 (obrigatório)
- D+2: exatamente R$ 0,00 (obrigatório)
- D+3: mínimo R$ 1,00 (obrigatório)
- Janela de execução: 21:00 a 23:59 BRT nos dias agendados
- deve ser CNPJ (o Pix Automático não aceita CPF como identificador da conta credora)
- "D+N" refere-se a N dias corridos após a execução do Módulo 1, não dias úteis.
- Os testes de acompanhamento só são agendados se o Módulo 1 for concluído com sucesso; um erro no início não dispara as execuções seguintes.
- client_id, consent_id, payment_id e refresh_token são persistidos automaticamente pela suite entre as rodadas.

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
<summary>8 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| automatic-payments_api_automatic-pix-scheduling_1-2_test-module_v2-2-1 | Cria e autoriza o consentimento recorrente e agenda um pagamento sem retry; após o polling, o pagamento fica Agendado (SCHD). |
| automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1 | Verificação do dia seguinte: confirma que o pagamento agendado sem retry foi liquidado (ACSC). |
| automatic-payments_api_automatic-pix-scheduling-retry_1-3_test-module_v2-2-1 | Cria e autoriza o consentimento com retry habilitado e agenda o pagamento (SCHD) para verificação posterior. |
| automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1 | O pagamento original é rejeitado (RJCT) e um retry é agendado (SCHD) para o dia seguinte. |
| automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 | Confirma que, após a rejeição do pagamento original, o retry não permanece agendado (status diferente de SCHD). |
| automatic-payments_api_automatic-pix-scheduling-successful-retry_1-3_test-module_v2-2-1 | Cria e autoriza o consentimento com retry habilitado e agenda o pagamento (SCHD), preparando o cenário de retry bem-sucedido. |
| automatic-payments_api_automatic-pix-scheduling-successful-retry_2-3_test-module_v2-2-1 | O pagamento original é rejeitado (RJCT) e um novo pagamento de retry é emitido e agendado (SCHD). |
| automatic-payments_api_automatic-pix-scheduling-successful-retry_3-3_test-module_v2-2-1 | Confirma que o pagamento de retry foi liquidado com sucesso (ACSC) após a rejeição do original. |

</details>

### Observações
- Os módulos de retry (2-3 e 3-3 de cada sequência) devem ser executados entre 21:00 e 23:59 BRT nos dias agendados; fora dessa janela a suite interrompe o teste.
- Os módulos 2 e 3 de cada sequência de retry são agendados automaticamente pela Conformance Suite entre si, usando os dados salvos (consentID, paymentID, clientId, refresh_token) do módulo anterior. Não os execute manualmente.
- Mantenha o servidor do participante online e responsivo entre 21:00 e 23:59 BRT nos dias agendados (D+2 e D+3 da sequência de retry).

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
<summary>4 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 06/10/2026 | Plano publicado na versão 2.2.1, substituindo a 2.2.0. | Não | - |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em instituição diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |
| 23/12/2026 | Agendamento de Pix Automático, módulos retry_2-3 e successful-retry_2-3: o teste agora para quando o dia não tem exatamente um pagamento com status RJCT, em vez de enviar a retentativa mesmo assim. Execute-os só depois que o pagamento original for rejeitado. | Não | [#2941](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2941) |  |

</details>

[Baixar a planilha deste plano](uploads/4c6c7fdc96ba1f14da4de66cbf79c027/FVP-Automatic-Payments-API-v2.2.1-Automatic-Pix-Scheduling-Restricted-FVP.xlsx)

---

[↑ FVP Restrita](FVP/PT/Manual/Scheduled) · [◀ Enrollments](FVP/PT/Manual/Scheduled/Enrollments) · [Portabilidade de Crédito ▶](FVP/PT/Manual/Scheduled/Portabilidade)

<!-- assuretools:published e87e846e02e6d -->
