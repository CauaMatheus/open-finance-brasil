---
title: Gerenciamento de Cliente
---

[← FVP Manual / FVP Restrita](FVP/PT/Manual/Scheduled)

# FVP Manual - Gerenciamento de Cliente

Esta página reúne os planos manuais da FVP para Gerenciamento de Cliente. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Manual Client Deletion - Restricted FVP
Nome técnico: `fvp-manual-client-deletion_test-plan-v1`

Valida a exclusão dos clientes pré-registrados (pagamentos e portabilidade de crédito) de um servidor de autorização, removendo o cliente pelo endpoint de Client Management (DELETE) e apagando o registro do banco de dados.

### Antes de começar
- Janela de execução: Os dois módulos são imediatos. Rodam na mesma sessão, sem janela de agendamento.
- O plano pede apenas o CPF do titular e o authorisationServerId. A busca do cliente é feita por esse authorisationServerId somado ao perfil de credencial, e cada módulo cuida de um perfil só: o de pagamentos remove o payment-pre-reg-client e o de portabilidade remove o cp-pre-reg-client.
- Apontar o plano para o servidor de autorização errado não dá erro, apenas não encontra nada para apagar.
- Nenhum dos dois módulos reprova. Se não existir cliente pré-registrado, se o DELETE no Client Management falhar ou se a remoção do banco falhar, a execução termina com Warning e verdict de sucesso. A resposta está no bloco Deletion summary ao final do log, que diz o client_id e se a remoção saiu com SUCCESS no servidor de autorização e no banco.

### Campos do formulário de configuração
<details>
<summary>6 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| brazilCpf | Obrigatório | Valor do CPF a ser utilizado na requisição de criação de consentimento. Também é usado como Identificação do Usuário Logado (substitui o antigo campo loggedUser). |
| description | Opcional | Descrição livre desta execução. Opcional; pode ficar em branco. |

</details>

### Módulos e o que esperar
<details>
<summary>2 módulos</summary>

| Módulo de teste | O que faz |
| --- | --- |
| manual_client_deletion_payments_test-module_v1 | Exclui o cliente pré-registrado de pagamentos via DELETE no endpoint de Client Management (se o DCM falhar, a suite emite um aviso e prossegue). |
| manual_client_deletion_credit-portability_test-module_v1 | Exclui o cliente pré-registrado de portabilidade de crédito via DELETE no endpoint de Client Management (se o DCM falhar, a suite emite um aviso e prossegue). |

</details>

### Observações
- Se o endpoint de Client Management (DCM) retornar erro durante a exclusão, a suite emite um Warning mas continua a execução.
- Se nenhum cliente pré-registrado for encontrado para o authorisationServerId e o perfil de credencial, o módulo registra um Warning e termina sem apagar nada. O verdict continua sendo de sucesso.

### Histórico de alterações
<details>
<summary>3 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 05/03/2026 | Plano de teste criado na FVP. | Não | - |  |
| 13/07/2026 | Documentação do plano reformulada. | Não | - | Página própria com resumo, campos do formulário, módulos, avisos e histórico, em português e inglês. |
| 04/11/2026 | A página passou a explicar que nenhum dos dois módulos reprova; o resultado está no log, não no verdict. | Não | - | Sem cliente pré-registrado, com o DELETE do Client Management falhando ou com a remoção do banco falhando, a execução termina com Warning e verdict de sucesso. O resultado está no bloco Deletion summary do log, não no verdict. A página também passou a explicar que a busca é por authorisationServerId somado ao perfil de credencial, um perfil por módulo. |

</details>

[Baixar a planilha deste plano](uploads/eb4f9dccf755219ee125c6503f63643f/FVP-Manual-Client-Deletion-Restricted-FVP.xlsx)

---

[↑ FVP Restrita](FVP/PT/Manual/Scheduled) · [◀ Pagamentos](FVP/PT/Manual/Scheduled/Pagamentos) · [Test Manager e tickets do Service Desk ▶](FVP/PT/Test-Manager)

<!-- assuretools:published f876d3850f1fe -->
