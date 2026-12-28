---
title: Portabilidade de Crédito
---

[← FVP Manual / FVP Restrita](FVP/PT/Manual/Scheduled)

# FVP Manual - Portabilidade de Crédito

Esta página reúne os planos manuais da FVP para Portabilidade de Crédito. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP
Nome técnico: `fvp-credit-portability_restricted_test-plan-v1-1`

Valida o fluxo completo de portabilidade de crédito pessoal na API Credit Portability v1.1.0, em modalidade Restrita, cobrindo a submissão da portabilidade, a chegada ao status ACCEPTED_SETTLEMENT_IN_PROGRESS e a verificação da elegibilidade do contrato depois disso, ao longo de dias agendados. O mesmo percurso é coberto duas vezes, para contrato sem garantia e para contrato com garantia vinculada.

### Antes de começar
- Janela de execução: O módulo 1 de 3 pode ser executado a qualquer horário. Ele agenda o 2 de 3 para o próximo dia útil às 10:10 (BRT), e o 2 de 3 agenda o 3 de 3 para o dia seguinte às 00:01 (BRT). Se no momento do 2 de 3 a portabilidade ainda estiver em PENDING, ele reagenda a si mesmo para o próximo dia útil, então o percurso pode passar de três dias.
- Não aplicável: a portabilidade de crédito não usa campos de conta credora.
- O tipo de contrato mudou na v1.1.0. O pré-requisito agora é ter ao menos um contrato CREDITO_PESSOAL_SEM_CONSIGNACAO vinculado ao CPF ou CNPJ configurado, com concurrent-management DISPONIVEL e isEligible TRUE. Dados preparados para a v1.0.0, que pedia CREDITO_PESSOAL_CLEAN, precisam ser trocados.
- São dois percursos independentes de três módulos cada. O percurso com garantia exige um contrato que tenha garantia vinculada, retornada pelo GET /contracts/{contractId}/warranties.
- Não há requisito de saldo em conta.
- Preencha apenas um dos campos de identificação: brazilCpf, com 11 dígitos, ou brazilCnpj, com 14.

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
<summary>6 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| credit-portability_api_accepted_settlement_1-3_test-module_v1-1 | Submete a portabilidade sobre um contrato sem garantia até o status RECEIVED e guarda o que os dois módulos seguintes precisam. |
| credit-portability_api_accepted_settlement_2-3_test-module_v1-1 | Confere que a portabilidade chegou a ACCEPTED_SETTLEMENT_IN_PROGRESS. Ainda em PENDING, reagenda a si mesmo para o próximo dia útil. |
| credit-portability_api_accepted_settlement_3-3_test-module_v1-1 | Confere que o contrato voltou a aparecer como DISPONIVEL na consulta de elegibilidade. |
| credit-portability-with_warranty_api_accepted_settlement_1-3_test-module_v1-1 | O mesmo percurso sobre um contrato que tem garantia vinculada, até o status RECEIVED. |
| credit-portability-with_warranty_api_accepted_settlement_2-3_test-module_v1-1 | O mesmo para o contrato com garantia, incluindo o reagendamento enquanto o status for PENDING. |
| credit-portability-with_warranty_api_accepted_settlement_3-3_test-module_v1-1 | Confere que o contrato com garantia voltou a aparecer como DISPONIVEL na consulta de elegibilidade. |

</details>

### Observações
- A v1.1.0 é a continuação da v1.0.0, que deixou de ser oferecida. O histórico abaixo é o mesmo plano.
- Os nomes técnicos dos módulos terminam em v1-1. Uma configuração guardada com os nomes da v1.0.0 não corresponde mais e precisa ser atualizada.
- O contrato pedido mudou de CREDITO_PESSOAL_CLEAN para CREDITO_PESSOAL_SEM_CONSIGNACAO. Esse é o ajuste a fazer nos dados antes de executar.
- Cada percurso leva ao menos três dias: o 2 de 3 roda no próximo dia útil às 10:10 e o 3 de 3 no dia seguinte às 00:01, horário de Brasília. Enquanto a portabilidade estiver em PENDING o 2 de 3 se reagenda, então pode levar mais.
- Nenhuma conta credora é configurada para este plano. Não preencha os campos de conta do recebedor.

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
<summary>7 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 31/10/2025 | Plano de teste criado na FVP, na versão 1.0.0. | Não | - |  |
| 13/07/2026 | Documentação do plano reformulada. | Não | - | Página própria com resumo, campos do formulário, módulos, avisos e histórico, em português e inglês. |
| 30/10/2026 | Plano publicado na versão 1.1.0, substituindo a 1.0.0. | Não | - | A 1.1.0 continua a 1.0.0, então o histórico acima é do mesmo plano. Os nomes técnicos dos módulos passaram a terminar em v1-1, e o contrato pedido mudou de CREDITO_PESSOAL_CLEAN para CREDITO_PESSOAL_SEM_CONSIGNACAO. |
| 30/10/2026 | O mesmo percurso de liquidação em três módulos passou a existir para contrato com garantia vinculada, com o mesmo agendamento. Prepare um contrato cujo GET /contracts/{contractId}/warranties devolva ao menos uma garantia, ou os três módulos não tem o que executar. | Não | - |  |
| 30/10/2026 | A liquidação da portabilidade passa por três módulos encadeados, não mais um. O primeiro chega a RECEIVED e agenda o segundo para o próximo dia útil às 10:10 BRT; o segundo confirma ACCEPTED_SETTLEMENT_IN_PROGRESS e agenda o terceiro para 00:01 BRT do dia seguinte. Em PENDING ele se reagenda: reserve mais de um dia. | Não | - |  |
| 06/11/2026 | O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou. | Não | - |  |
| 13/11/2026 | Não encontrar contrato elegível à portabilidade passou a ser falha. | Não | [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922) | Os módulos que procuram um contrato com status DISPONIVEL e isEligible TRUE terminavam com aviso quando não encontravam nenhum, e agora falham. Prepare a massa com pelo menos um contrato elegível antes de rodar. |

</details>

[Baixar a planilha deste plano](uploads/3f38c4d774732161b8e4d4728316b761/FVP-Credit-Portability-API-v1.1.0-Personal-Scheduling-Restricted-FVP.xlsx)

---

[↑ FVP Restrita](FVP/PT/Manual/Scheduled) · [◀ Pagamentos Automáticos](FVP/PT/Manual/Scheduled/Pagamentos-Automaticos) · [Pagamentos ▶](FVP/PT/Manual/Scheduled/Pagamentos)

<!-- assuretools:published 17232c73280af9 -->
