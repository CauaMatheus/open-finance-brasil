---
title: Automatic FVP Mirror
---

[← FVP Manual / FVP Aberta](FVP/PT/Manual/Immediate)

# FVP Manual - Automatic FVP Mirror

Esta página reúne os planos manuais da FVP para Automatic FVP Mirror. Cada seção descreve um plano: o que ele verifica, o que preparar antes da execução e os campos que devem ser preenchidos.

## ⚙️ 1) Automatic FVP Mirror - Open FVP
Nome técnico: `dcr-fvp-yacs_test-plan`

Executa, sob demanda e na FVP Manual, o mesmo conjunto de módulos que a FVP Automática roda de segunda a sexta: registro dinâmico de cliente, leitura do Diretório e os testes funcionais de produto. Serve para repetir em produção uma verificação que falhou no ciclo automático, ou para conferir um ajuste sem esperar a próxima execução.

### Antes de começar
- Janela de execução: Plano imediato: todos os módulos rodam na mesma sessão, sem janela noturna. Mantenha o servidor do participante no ar durante a execução.
- O formulário é o mais longo da FVP Manual, com dezoito campos. Ele pede a conta do devedor e a conta do recebedor completas porque o conjunto inclui os testes funcionais de produto, que iniciam consentimentos de pagamento.
- Deixe Tipo, Ciclo e Ticket de SD em branco. Esses campos são das execuções de monitoramento da estrutura do Open Finance, e uma execução deste plano nunca abre, atualiza nem encerra um ticket da FVP Automática.

### Campos do formulário de configuração
<details>
<summary>19 campos</summary>

| Campo | Obrigatoriedade | Descrição |
| --- | --- | --- |
| Type | Opcional | Tipo de execução desta execução (opcional). Deixe em branco para executar normalmente. Selecionar 'Test' exige um Ciclo; selecionar 'Retest' exige um Ciclo e um Ticket de SD. Esses valores são anexados à descrição do teste. (Opções: —, Test, Retest) |
| Cycle | Opcional | Ciclo ao qual esta execução pertence. Obrigatório quando um Tipo (Test ou Retest) é selecionado. |
| SD Ticket | Opcional | Ticket de Service Desk para esta execução. Obrigatório quando o Tipo é 'Retest'. |
| Authorisation Server ID | Obrigatório | O ID do Servidor de Autorização é utilizado para buscar o OrganisationId e o OpenIDDiscoveryDocument no endpoint /participants. |
| Payment consent - Debtor Account ISPB | Obrigatório | ISPB da conta do devedor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| Payment consent - Debtor Account Issuer | Obrigatório | Agência da conta do devedor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| Payment consent - Debtor Account Number | Obrigatório | Número da conta do devedor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
| Payment consent - Debtor Account Type | Obrigatório | Tipo da conta do devedor. Utilizado no corpo da requisição enviada ao endpoint de consentimento de pagamento para todos os módulos de teste, exceto o módulo qrdn e os módulos opcionais. |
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
Este plano executa os mesmos 60 módulos da FVP Automática. Cada um está descrito nas páginas da seção, para não existirem duas listas que divirjam:

- [Testes de DCR](FVP/PT/Automatica/DCR)
- [Testes de Diretório](FVP/PT/Automatica/Diretorio)
- [Testes de Produto](FVP/PT/Automatica/Produto)

### Observações
- O conjunto espelha a FVP Automática, mas não a substitui. Uma execução bem sucedida aqui não altera o resultado do ciclo automático nem o que ele reportou.
- São 55 módulos contra os 57 do ciclo automático. Dois módulos de DCR só existem lá, então um caso neles não se reproduz por este plano.

### Histórico de alterações
<details>
<summary>15 alterações</summary>

| Data | Resumo do ajuste | Breaking Change | Issue | Observações |
| --- | --- | --- | --- | --- |
| 08/04/2026 | O cabeçalho x-fapi-interaction-id foi adicionado aos módulos em que faltava. | Não | - |  |
| 28/04/2026 | A data de início de referência dos pagamentos recorrentes passou a ser lida no fuso local. | Não | [#2611](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2611) |  |
| 14/10/2026 | Plano documentado na FVP Manual, com resumo, campos do formulário e avisos. | Não | - | O plano já era oferecido na FVP Aberta; o que mudou é que passou a ter página. Os módulos continuam descritos nas seções da FVP Automática, que são as mesmas. |
| 23/10/2026 | O módulo de limite do consentimento de pagamentos recorrentes monta cada série para que o último pagamento caia logo depois do limite de dois anos de agendamento, e espera 422 DATA_PAGAMENTO_INVALIDA. | Não | [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880) |  |
| 29/10/2026 | Os módulos de DCR que esperam a recusa de uma conexão sem certificado de cliente, ou com o certificado errado, passam a aceitar como recusa uma conexão encerrada sem resposta, e deixam de contar como recusa uma conexão rejeitada de imediato. | Não | [#2895](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2895) | Uma execução interrompida continua cancelando o registro do cliente. |
| 30/10/2026 | Sonda de Portabilidade de Crédito passou para a versão 1.1.0. | Não | - | O plano deixou de rodar o fvp_credit-portability_api_invalid_token_test-module_v1 e passou a rodar o _v1-1. O que o módulo verifica não mudou e o plano segue com 55 módulos. |
| 06/11/2026 | Dois módulos novos, sobre o suporte a contas PF e PJ. | Não | - | O plano passou de 55 para 57 módulos. Um confere se as flags Suporta Contas PF e PJ declaradas no Diretório batem com as famílias de dados que o servidor registra; o outro verifica o mesmo no consentimento. |
| 25/11/2026 | No módulo de grupos de permissão, um 201 pode trazer só os agrupamentos completos do pedido que a instituição suporta. | Não | [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926) |  |
| 27/11/2026 | Novo módulo de DCR que verifica o BRCAC emitido pela Certisign no perfil AE da ICP-Brasil. | Não | - | O plano passou de 57 para 58 módulos. |
| 03/12/2026 | A orientação do formulário passou a pedir Tipo, Ciclo e Ticket de SD em branco. Esses campos são das execuções de monitoramento, e uma execução deste plano não muda ticket da FVP Automática. | Não | - |  |
| 07/12/2026 | Automatic FVP Mirror: o formulário de configuração volta a pedir o CPF e o CNPJ, que o módulo da Certisign incluído em 27/11 tinha escondido para o plano inteiro. O plano interno de homologação não muda. | Não | [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936) |  |
| 09/12/2026 | FVP Automática e seu Mirror, DCR: o módulo que tentava um registro com certificados do Sandbox saiu do plano em 09/12, e o módulo do BRCAC do perfil AE emitido pelo Serpro, dcr_api_fvp-brcac-ae-support-serpro_test-module, entrou em 14/12. | Não | - |  |
| 14/12/2026 | Módulos de DCR com BRCAC do perfil AE: o novo SSA é obtido com o BRCAC atual, e um cliente que o BRCAC AE não consegue remover é removido de novo com o atual, para que nenhum fique registrado. A falha com o AE continua reportada; uma nova tentativa que falhe aparece como aviso. | Não | [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931) |  |
| 18/12/2026 | FVP Automática e seu Mirror, DCR: o módulo que registra um client com credenciais de Sandbox voltou aos dois planos. Ele espera que o servidor de produção recuse o registro, com uma resposta 4xx ou uma falha no handshake TLS. | Não | - |  |
| 22/12/2026 | Entrou o módulo dcr_api_fvp-brcac-ae-support-soluti_test-module, que faz o mesmo que os de Certisign e Serpro com o BRCAC emitido pela Soluti no perfil AE. O plano passa a ter 60 módulos. | Não | - |  |

</details>

[Baixar a planilha deste plano](uploads/231f6e7af0d01b8113320a02a12de7f4/FVP-Automatic-FVP-Mirror-Open-FVP.xlsx)

---

[↑ FVP Aberta](FVP/PT/Manual/Immediate) · [◀ FVP Aberta](FVP/PT/Manual/Immediate) · [Jornada Otimizada ▶](FVP/PT/Manual/Immediate/Jornada-Otimizada)

<!-- assuretools:published 1f28a45115a7af -->
