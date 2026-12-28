---
title: Onboarding
---

[← FVP Manual / FVP Restrita](FVP/PT/Manual/Scheduled)

# FVP Manual - Onboarding

Esta página reúne os planos manuais da FVP para Onboarding. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) New Testers Onboarding - Account Enablement
Nome técnico: `fvp-onboarding_restricted_test-plan-v1`

Confirma que a conta usada nos testes está habilitada, antes de o participante começar os planos de produção. Tenta primeiro pelo fluxo de dados do cliente e, quando a instituição não oferece essa API, pelo fluxo de iniciação de pagamento.

### Antes de começar
- Janela de execução: O módulo é imediato e pode ser executado a qualquer horário.
- Os campos de conta credora em Conditional resources só são usados quando a execução cai no fluxo de pagamento, que acontece quando a API de dados do cliente não está registrada no Diretório.
- Este é o primeiro plano a executar. Serve para confirmar que a conta responde antes de você investir tempo nos planos de produção.
- A FVP procura no Diretório os endpoints de consents e de payments-consents da instituição. Se nenhum dos dois estiver registrado, a execução falha nesse ponto, e o que precisa ser corrigido é o registro no Diretório.
- Pelo fluxo de dados, o consentimento criado é apagado ao final. Pelo fluxo de pagamento, nenhum pagamento é concluído: o consentimento autorizado é deixado para expirar.
- Preencha brazilCpf para pessoa física ou brazilCnpj para pessoa jurídica. O plano escolhe o conjunto de permissões conforme o que você informar.

### Campos do formulário de configuração
<details>
<summary>13 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| Payment consent - Creditor Account ISPB | Opcional | Deve ser preenchido com o ISPB da conta creditada no SPI. Somente números, 8 dígitos. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| Payment consent - Creditor Account Issuer | Opcional | Código da agência emissora sem o dígito verificador. Somente números, até 4 dígitos. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| Payment consent - Creditor Account Number | Opcional | Número da conta do usuário recebedor, incluindo o dígito verificador (se aplicável). Caracteres alfanuméricos devem ser convertidos para 0. Somente números, até 20 dígitos. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| Payment consent - Creditor Account Type | Opcional | Tipos de conta utilizados para pagamento. Deve seguir os formatos definidos na documentação Swagger da API. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| Payment consent - Creditor Account Name | Opcional | Nome da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| Payment consent - Creditor Account CPF / CNPJ | Opcional | CPF/CNPJ da conta do credor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. Pedido de novo em Conditional resources, para o segundo credor que o plano precisa. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>1 módulo</summary>

| Módulo de teste | O que faz |
| --- | --- |
| fvp_onboarding_account-enablement_test-module_v1 | Cria um consentimento de dados sem data de expiração, confirma que ele chega a AUTHORISED depois da autorização e o apaga. Sem a API de dados, repete o percurso pelo consentimento de pagamento e reporta a conta do pagador. |

</details>

### Observações
- O plano existe para dizer se a conta está utilizável antes dos planos de produção.
- A falha mais comum não é da conta: é a instituição não ter o endpoint de consents nem o de payments-consents registrado no Diretório.
- Preencha apenas um dos campos de identificação: brazilCpf, com 11 dígitos, ou brazilCnpj, com 14.
- Os campos de conta credora só são lidos no fluxo de pagamento. Se a instituição oferece a API de dados do cliente, pode deixá-los em branco.

### Histórico de alterações
<details>
<summary>5 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 22/10/2026 | Plano publicado na FVP Restrita. | Não | - | Confirma que a conta usada nos testes está habilitada antes de o participante começar os planos de produção. |
| 04/11/2026 | Plano documentado com página própria. | Não | - | Resumo, o que preparar antes, campos do formulário, módulos e avisos, em português e inglês. A página abre a trilha da FVP Restrita, que é onde o plano é executado primeiro. |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 17/11/2026 | Texto da página revisado; o plano não mudou. | Não | - |  |
| 20/11/2026 | No fluxo de dados, o módulo de habilitação de conta deixa de chamar a API de Recursos e a de Contas: a conta passa a ser considerada habilitada quando o consentimento chega a AUTHORISED. | Não | [#2915](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2915) | O consentimento é criado sem data de expiração e apagado em seguida. O fluxo de pagamento não mudou. |

</details>

[Baixar a planilha deste plano](uploads/bef75cd06cb12ced32ff2ef30ad01f71/FVP-New-Testers-Onboarding-Account-Enablement.xlsx)

---

[↑ FVP Restrita](FVP/PT/Manual/Scheduled) · [◀ FVP Restrita](FVP/PT/Manual/Scheduled) · [Enrollments ▶](FVP/PT/Manual/Scheduled/Enrollments)

<!-- assuretools:published f425e2f87de8b -->
