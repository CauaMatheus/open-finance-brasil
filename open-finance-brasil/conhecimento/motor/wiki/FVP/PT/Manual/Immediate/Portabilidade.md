---
title: Portabilidade de Crédito
---

[← FVP Manual / FVP Aberta](FVP/PT/Manual/Immediate)

# FVP Manual - Portabilidade de Crédito

Esta página reúne os planos manuais da FVP para Portabilidade de Crédito. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Credit Portability API - v1.1.0 - Personal - Open FVP
Nome técnico: `fvp-credit-portability_open_test-plan-v1-1`

Valida o fluxo de portabilidade de crédito pessoal na API Credit Portability v1.1.0, cobrindo recusas por termos divergentes do contrato original, a progressão até o status RECEIVED com e sem garantia vinculada, e as validações de grant type, x-fapi-interaction-id e idempotência nos endpoints de portabilidade.

### Antes de começar
- Janela de execução: Os quatro módulos deste plano são imediatos e podem ser executados a qualquer horário.
- Não aplicável: a portabilidade de crédito não usa campos de conta credora.
- O tipo de contrato mudou na v1.1.0. O pré-requisito agora é ter ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO vinculado ao CPF ou CNPJ configurado, com portability-eligibility DISPONIVEL e isEligible TRUE. Dados preparados para a v1.0.0, que pedia CREDITO_PESSOAL_CLEAN, precisam ser trocados.
- O módulo com garantia exige um contrato que tenha garantia vinculada, retornada pelo GET /contracts/{contractId}/warranties. Sem isso ele não tem o que executar.
- Não há requisito de saldo em conta.
- O campo authorizationServerId é obrigatório; alias, description, publish e as URLs de discovery são preenchidos automaticamente pela FVP a partir dele.

### Campos do formulário de configuração
<details>
<summary>7 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| brazilCnpj | Opcional | Valor do CNPJ a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação da Pessoa Jurídica (substitui o antigo campo businessEntity). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>4 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| fvp-credit-portability_api_received-portability_test-module_v1-1 | Uma portabilidade sobre contrato sem garantia é criada e chega ao status RECEIVED. |
| fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1 | Uma proposta de portabilidade cujo prazo excede o do contrato original é recusada. |
| fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1 | O mesmo fluxo sobre um contrato que tem garantia vinculada, até o status RECEIVED. |
| fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1 | Erros de protocolo nos endpoints de portabilidade: grant type incorreto, x-fapi-interaction-id ausente ou inválido, e reuso de x-idempotency-key. |

</details>

### Observações
- A v1.1.0 é a continuação da v1.0.0, que deixou de ser oferecida. O histórico abaixo é o mesmo plano.
- Os nomes técnicos dos módulos terminam em v1-1. Uma configuração guardada com os nomes da v1.0.0 não corresponde mais e precisa ser atualizada.
- O contrato pedido mudou de CREDITO_PESSOAL_CLEAN para CREDITO_PESSOAL_SEM_CONSIGNACAO. Esse é o ajuste a fazer nos dados antes de executar.
- Nenhuma conta credora é configurada para este plano. Não preencha os campos de conta do recebedor.
- Preencha apenas um dos campos de identificação: brazilCpf, com 11 dígitos, ou brazilCnpj, com 14.

### Histórico de versões
<details>
<summary>3 registros</summary>

| Data | Versão | O que aconteceu |
| --- | --- | --- |
| 31/10/2025 | - | Plano disponibilizado na suíte |
| 26/06/2026 | 1.0.0 | Versão passou a ser registrada no nome do plano |
| 30/10/2026 | 1.1.0 | Versão disponibilizada |

_A data é o dia em que a mudança entrou na suíte._

</details>

### Histórico de alterações
<details>
<summary>6 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 31/10/2025 | Plano de teste criado na FVP, na versão 1.0.0. | Não | - |  |
| 13/07/2026 | Documentação do plano reformulada. | Não | - | Página própria com resumo, campos do formulário, módulos, avisos e histórico, em português e inglês. |
| 16/09/2026 | Um contrato de empréstimo cuja periodicidade de parcelas a portabilidade não aceita passa a ser pulado na escolha do contrato. | Não | [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876) | A periodicidade é conferida contra o enum da Portabilidade de Crédito, com DIARIO incluído. Quando o único contrato elegível tem periodicidade não aceita, o módulo falha antes do POST /portabilities. |
| 30/10/2026 | Plano publicado na versão 1.1.0, substituindo a 1.0.0. | Não | - | A 1.1.0 continua a 1.0.0, então o histórico acima é do mesmo plano. Os nomes técnicos dos módulos passaram a terminar em v1-1, e o contrato pedido mudou de CREDITO_PESSOAL_CLEAN para CREDITO_PESSOAL_SEM_CONSIGNACAO. |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 13/11/2026 | Não encontrar contrato elegível à portabilidade passou a ser falha. | Não | [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922) | Os módulos que procuram um contrato com status DISPONIVEL e isEligible TRUE terminavam com aviso quando não encontravam nenhum, e agora falham. Prepare a massa com pelo menos um contrato elegível antes de rodar. |

</details>

[Baixar a planilha deste plano](uploads/355c31d0f580b5295cc0b19c35d54928/FVP-Credit-Portability-API-v1.1.0-Personal-Open-FVP.xlsx)

---

[↑ FVP Aberta](FVP/PT/Manual/Immediate) · [◀ Pagamentos Automáticos](FVP/PT/Manual/Immediate/Pagamentos-Automaticos) · [Dados do Cliente ▶](FVP/PT/Manual/Immediate/Dados)

<!-- assuretools:published 9983f00986544 -->
