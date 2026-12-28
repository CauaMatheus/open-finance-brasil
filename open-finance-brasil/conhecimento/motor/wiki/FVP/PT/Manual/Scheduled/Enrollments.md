---
title: Enrollments
---

[← FVP Manual / FVP Restrita](FVP/PT/Manual/Scheduled)

# FVP Manual - Enrollments

Esta página reúne os planos manuais da FVP para Enrollments. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP
Nome técnico: `fvp-no-redirect-automatic-pix-payments_restricted_test-plan-v2-3`

Valida o agendamento de pagamento automático Pix pela jornada No Redirect (JSR), cobrindo o fluxo completo de enrollment, criação e autorização de consentimento recorrente, disparo do pagamento e verificação do status agendado (SCHD), seguido da revogação do consentimento e do enrollment.

### Antes de começar
**Saldo em conta**
- D+0: indiferente R$ 0,00 - Recomenda-se saldo mínimo de R$ 1,00 para iniciar o teste.
- D+1: indiferente R$ 0,00
- D+2: mínimo R$ 1,00 (obrigatório)
- D+3: indiferente R$ 0,00
- Janela de execução: O Módulo 1 pode ser executado a qualquer horário. O Módulo 2 executa automaticamente às 21:00 BRT em D+3.
- O CPF/CNPJ da conta credora (recebedor) deve ser um CNPJ para o Pix Automático.
- D+N refere-se a N dias corridos após a execução do Módulo 1.
- Duração máxima do ciclo completo: 3 dias corridos (inclui dias não úteis).
- Os dois módulos de limites-após-edição são uma sequência e exigem ação entre eles: autorize o vínculo com transactionLimit de exatamente R$ 2,00, execute o primeiro, eleve o limite para exatamente R$ 3,00 no aplicativo, e só então execute o segundo.
- Inicie o primeiro módulo da sequência antes das 19h BRT.

### Campos do formulário de configuração
<details>
<summary>13 campos</summary>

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
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>4 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3 | Cria o enrollment e o consentimento recorrente, autoriza e agenda o pagamento (SCHD) para verificação posterior. |
| enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 | Verifica que o pagamento agendado foi liquidado (ACSC) e revoga o consentimento e o enrollment (204). |
| enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3 | Primeiro pagamento Pix Automático acima do limite do vínculo é recusado, e a execução é entregue ao módulo seguinte. Inicie antes das 19h BRT. |
| enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 | Continuação do módulo anterior: com o limite já elevado para R$ 3,00 e um novo consentimento criado, o pagamento liquida. |

</details>

### Observações
- O Módulo 2 é agendado automaticamente pela suite para D+3 às 21:00 BRT, usando o consentId, paymentId, clientId e refresh_token guardados pelo Módulo 1; não o execute manualmente.
- Executar o Módulo 2 manualmente abre um ticket indevido contra a instituição, com link incorreto do Test Manager.
- O servidor do participante deve estar online e responsivo a partir das 21:00 BRT em D+3; se estiver offline na janela, o Módulo 2 falha e é preciso reexecutar desde o Módulo 1.
- Para o Pix Automático, o CPF/CNPJ da conta credora (Creditor Account CPF/CNPJ) deve ser um CNPJ.

### Histórico de versões
<details>
<summary>2 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 01/10/2026 | 2.3.0-rc.1 | Plano disponibilizado na suíte |
| 02/10/2026 | 2.3.0 | Versão disponibilizada |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>5 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 01/10/2026 | A jornada de validação em produção passou para Enrollments v2.3.0. Os planos foram republicados sobre a v2.3 e os módulos correspondentes foram adicionados: os fluxos de pagamento, os limites do vínculo com seus agendamentos subsequentes, e as verificações de origem e de desafio. | Não | - |  |
| 07/10/2026 | Plano documentado em página própria, com resumo, campos do formulário, módulos e avisos. | Não | - |  |
| 20/10/2026 | O plano deixa de pedir os campos do devedor do contrato. Os módulos preenchem contractDebtorName e contractDebtorIdentification por conta própria. | Não | [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900) |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em instituição diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Baixar a planilha deste plano](uploads/8e4d9e7255244db3284f97d7dbdac144/FVP-Enrollments-API-v2.3.0-Automatic-Payments-Scheduling-Restricted-FVP.xlsx)

## ⚙️ 2) Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP
Nome técnico: `fvp-no_redirect_payments_restricted_test-plan-v2-3`

Valida o agendamento e a liquidação de pagamentos Pix pela Jornada Sem Redirecionamento (Enrollments API v2.3.0): criação de consentimento com agendamento diário, autorização FIDO, emissão de pagamentos em D+1 e D+2 e confirmação de liquidação (ACSC) em execução posterior agendada.

### Antes de começar
**Saldo em conta**
- D+0: indiferente - Recomenda-se saldo mínimo de R$ 2,00 para iniciar o teste.
- D+1: mínimo R$ 1,00 (obrigatório)
- D+2: mínimo R$ 1,00 (obrigatório)
- D+3: indiferente
- Janela de execução: O Módulo 1 pode ser executado a qualquer horário. O Módulo 2 executa automaticamente às 05:00 BRT em D+3.
- A conta credora pode ser CPF ou CNPJ.
- Os dados de consentimento, pagamento e enrollment são persistidos automaticamente pela suite entre os Módulos 1 e 2.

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
<summary>2 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5 | Cria o enrollment com FIDO e agenda dois pagamentos Pix diários (D+1 e D+2), que ficam Agendados (SCHD). |
| enrollments_api_payments_scheduled-pix-verification_2-2_test-module_v5 | Verifica que os dois pagamentos agendados foram liquidados (ACSC). |

</details>

### Observações
- O Módulo 2 é agendado automaticamente pela Conformance Suite após a conclusão bem-sucedida do Módulo 1; não o execute diretamente (isso abre um ticket indevido contra a instituição, com link incorreto no Test Manager).
- Garanta que o servidor do participante esteja online e responsivo no horário agendado (05:00 BRT de D+3); se estiver offline, o Módulo 2 falha.
- D+N refere-se a N dias corridos após a execução do Módulo 1 (não dias úteis).

### Histórico de versões
<details>
<summary>2 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 01/10/2026 | 2.3.0-rc.1 | Plano disponibilizado na suíte |
| 02/10/2026 | 2.3.0 | Versão disponibilizada |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>5 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 01/10/2026 | A jornada de validação em produção passou para Enrollments v2.3.0. Os planos foram republicados sobre a v2.3 e os módulos correspondentes foram adicionados: os fluxos de pagamento, os limites do vínculo com seus agendamentos subsequentes, e as verificações de origem e de desafio. | Não | - |  |
| 07/10/2026 | Plano documentado em página própria, com resumo, campos do formulário, módulos e avisos. | Não | - |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 01/12/2026 | Enrollments API v2.3.0 Payments Scheduling FVP Restrita, enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5: cada pagamento agendado agora é consultado enquanto estiver RCVD, PDNG ou ACCP antes de exigir SCHD. Um pagamento ainda pendente logo após o POST não reprova mais o módulo. | Não | - |  |
| 22/12/2026 | Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em instituição diferente da do recebedor. | Não | [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939) |  |

</details>

[Baixar a planilha deste plano](uploads/4fd5549fa88753c95c1ec15b538dddb6/FVP-Enrollments-API-v2.3.0-Payments-Scheduling-Restricted-FVP.xlsx)

---

[↑ FVP Restrita](FVP/PT/Manual/Scheduled) · [◀ Onboarding](FVP/PT/Manual/Scheduled/Onboarding) · [Pagamentos Automáticos ▶](FVP/PT/Manual/Scheduled/Pagamentos-Automaticos)

<!-- assuretools:published ac37356556e9b -->
