---
title: Notas de versão
---

[← FVP](FVP/PT)

# FVP - Notas de versão da ferramenta

Esta página reúne as notas de versão da FVP, registrando as mudanças relevantes na ferramenta e nos planos de teste. As entradas estão agrupadas por ano, da mais recente para a mais antiga; cada ano fica recolhido e abre ao ser clicado.

<details>
<summary>2026 - 107 alterações</summary>

**24/12 · Comportamento** - Teste aberto encontra o ticket mesmo quando a versão do módulo muda

A FVP Manual procurava o ticket pelo nome completo do módulo, e cada troca de versão fazia o ticket deixar de ser encontrado. Agora o prefixo fvp e a versão no fim do nome não contam, então tickets abertos para uma versão anterior voltam a receber a nota e a ser fechados. Testes agendados não mudaram. Os critérios estão na página Test Manager.

**23/12 · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP e mais 3** - Quando o retorno da autorização chega vazio, sete módulos agora dizem se o seu login na ferramenta ainda valia naquele momento: os seis da Jornada Otimizada que esperam uma recusa e o de escopo inválido de Automatic Payments v2.2.1. Antes mostravam uma mensagem genérica de login mesmo quando valia. [#2945](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2945)

**23/12 · Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP** - Agendamento de Pix Automático, módulos retry_2-3 e successful-retry_2-3: o teste agora para quando o dia não tem exatamente um pagamento com status RJCT, em vez de enviar a retentativa mesmo assim. Execute-os só depois que o pagamento original for rejeitado. [#2941](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2941)

**22/12 · FVP Automática** - Novo módulo de DCR com o BRCAC emitido pela Soluti no perfil AE

O módulo dcr_api_fvp-brcac-ae-support-soluti_test-module entrou no plano. Faz o mesmo que os da Certisign e do Serpro, com o certificado AE emitido pela Soluti: registra um cliente com o BRCAC atual, consulta, atualiza e remove esse cliente com o AE, e registra e remove um segundo cliente com o AE.

**22/12 · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP e mais 10** - Todos os módulos que esperam que um pagamento chegue a ACSC: o teste agora falha quando as contas do pagador e do recebedor desse pagamento têm o mesmo ISPB, pois ele poderia ter sido liquidado por transferência interna. Execute esses módulos com a conta do pagador em instituição diferente da do recebedor. [#2939](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2939)

**22/12 · Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP** - Optimised Journey v1.0, Enrollments, FVP Aberta, módulos de saldos e de consentimento revogado: o token client_credentials é renovado depois das esperas longas, então um token de 300s na instituição deixa de derrubar com 401 a revogação do vínculo e as chamadas após o poll de Resources. [#2944](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2944)

**18/12 · FVP Automática** - O módulo de DCR com credenciais do Sandbox voltou ao plano

O módulo dcr_api_fvp-sandbox-credentials_test-module voltou ao plano de DCR. Ele tenta um registro com certificados do Sandbox e espera que o servidor de produção recuse, com uma resposta 4xx ou uma falha no handshake TLS. Como o registro é recusado, não deixa client.

**14/12 · FVP Automática** - Novo módulo de DCR com o BRCAC emitido pelo Serpro no perfil AE

O módulo dcr_api_fvp-brcac-ae-support-serpro_test-module entrou no plano. Faz o mesmo que o da Certisign, com o certificado AE emitido pelo Serpro: registra um cliente com o BRCAC atual, consulta, atualiza e remove esse cliente com o AE, e registra e remove um segundo cliente com o AE.

**14/12 · FVP Automática** - Os módulos de DCR com BRCAC AE não deixam mais cliente registrado

Os módulos com o BRCAC do perfil AE obtêm o novo SSA no Diretório com o BRCAC atual. Se a remoção de um cliente com o BRCAC AE falhar, o módulo tenta de novo com o atual, para que nenhum cliente fique registrado. A falha com o AE continua reportada, e uma segunda tentativa que também falhe aparece como aviso.

**09/12 · FVP Automática** - O módulo de DCR com credenciais do Sandbox saiu do plano

O módulo dcr_api_fvp-sandbox-credentials_test-module, que tentava um registro com certificados do Sandbox e esperava a recusa, deixou de existir na suíte e saiu do plano de DCR.

**07/12 · Automatic FVP Mirror - Open FVP** - Automatic FVP Mirror: o formulário de configuração volta a pedir o CPF e o CNPJ, que o módulo da Certisign incluído em 27/11 tinha escondido para o plano inteiro. O plano interno de homologação não muda. [#2936](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2936)

**04/12 · FVP Automática** - O módulo de DCR da Certisign saiu da manutenção [#2931](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2931)

O módulo dcr_api_fvp-brcac-ae-support-certisign_test-module, incluído em 27/11 e posto em manutenção no mesmo dia, voltou a contar: uma falha dele abre e mantém o ticket de DCR da FVP Automática como a de qualquer outro módulo.

**03/12 · Automatic FVP Mirror - Open FVP** - A orientação do formulário passou a pedir Tipo, Ciclo e Ticket de SD em branco. Esses campos são das execuções de monitoramento, e uma execução deste plano não muda ticket da FVP Automática.

**01/12 · Payments API - v5.0.0 - Open FVP** - Payments API v5.0.0 FVP Aberta, módulos recorrentes custom, custom-not-cancelled, monthly e patch: cada pagamento agendado agora é consultado enquanto estiver RCVD, PDNG ou ACCP antes de exigir SCHD. Um pagamento ainda pendente logo após o POST não reprova mais o módulo.

**01/12 · Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP** - Enrollments API v2.3.0 Payments Scheduling FVP Restrita, enrollments_api_payments_scheduled-pix-verification_1-2_test-module_v5: cada pagamento agendado agora é consultado enquanto estiver RCVD, PDNG ou ACCP antes de exigir SCHD. Um pagamento ainda pendente logo após o POST não reprova mais o módulo.

**27/11 · FVP Automática** - Novo módulo de DCR com o BRCAC emitido pela Certisign no perfil AE

Um módulo novo verifica que o servidor aceita, para o mesmo Software Statement, tanto o BRCAC atual quanto o emitido pela Certisign no perfil AE da ICP-Brasil: registra um cliente com o atual, consulta, atualiza e remove esse cliente com o AE, e registra e remove um segundo cliente com o AE. Os certificados são os da própria FVP.

**25/11 · FVP Automática** - Grupos de permissão: produtos não suportados podem sair do consentimento [#2926](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2926)

No módulo de grupos de permissão, um 201 pode trazer só os agrupamentos completos de permissões do pedido que a instituição suporta, retirando inteiros os produtos que ela não oferece. Antes, toda permissão pedida tinha de voltar. Operações de Crédito, Investimentos e Câmbio continuam exigindo 201 com todas as permissões.

**20/11 · New Testers Onboarding - Account Enablement** - No fluxo de dados, o módulo de habilitação de conta deixa de chamar a API de Recursos e a de Contas: a conta passa a ser considerada habilitada quando o consentimento chega a AUTHORISED. [#2915](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2915)

O consentimento é criado sem data de expiração e apagado em seguida. O fluxo de pagamento não mudou.

**17/11 · Payments API - v5.0.0 - Open FVP** - Removidas as instruções de agendamento, que pertencem ao plano Restricted.

O plano Open roda numa única execução: os pagamentos recorrentes terminam agendados e não há módulos de acompanhamento.

**17/11 · New Testers Onboarding - Account Enablement** - Texto da página revisado; o plano não mudou.

**17/11 · Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP** - Removidas as instruções de agendamento e retry, que pertencem ao plano Restricted.

O plano Open não tem módulos de acompanhamento, então os saldos por dia e a janela noturna não se aplicam.

**13/11 · Credit Portability API - v1.1.0 - Personal - Open FVP e mais 1** - Não encontrar contrato elegível à portabilidade passou a ser falha. [#2922](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2922)

Os módulos que procuram um contrato com status DISPONIVEL e isEligible TRUE terminavam com aviso quando não encontravam nenhum, e agora falham. Prepare a massa com pelo menos um contrato elegível antes de rodar.

**12/11 · FVP Automática** - Repetição e limpeza nos dois módulos de suporte a contas PF e PJ

O módulo de consentimentos passou a esperar 10 segundos antes de repetir uma chamada só quando recebe 529, apaga o consentimento que um cenário interrompido deixaria para trás, e reporta uma resposta inesperada como não lida em vez de terminar em erro interno. Os sumários dos dois também mudaram: o do módulo de consentimentos foi reordenado para seguir a ordem em que o teste roda, e o do módulo que confere as flags do Diretório deixou de listar os escopos do well-known. O que cada um verifica não mudou.

**11/11 · FVP Automática** - Uma instituição fica fora das execuções automáticas até 28/02/2027 [#2917](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2917)

Uma instituição com waiver do Banco Central fica fora das execuções automáticas até 28/02/2027, a pedido dela. Volta a ser testada a partir de 01/03/2027.

**11/11 · FVP Automática** - Consentimentos: grupos de permissão, URL e limpeza

Três grupos de permissão passaram a ter de ser aceitos com 201: Operações de Crédito, Investimentos e Câmbio. Os demais ainda podem ser recusados com 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES. Nos módulos de consentimentos v3, uma URL de consentimentos fora do formato https://.../open-banking/consents/vN/consents faz o teste ser pulado em vez de seguir com ela. O módulo de status inválido na extensão passou a apagar o consentimento que cria e a esperar 204. E o módulo de permissões incorretas da jornada otimizada passou a ser pulado quando o servidor de autorização não oferece endpoint de consentimentos; onde oferece, a chamada segue esperando 422 COMBINACAO_PERMISSOES_INCORRETA.

**10/11 · Documentação** - Os sumários dos módulos foram reescritos em markdown

A lista de passos agora aparece como lista nas planilhas de cada plano. Nenhum módulo entrou ou saiu e nenhum plano mudou.

**06/11 · FVP Automática** - Dois módulos sobre o suporte a contas PF e PJ [#2765](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2765)

A FVP Automática ganhou dois módulos que comparam as flags Suporta Contas PF e PJ do Diretório com os dados do cliente que o servidor de fato oferece. Cada um é pulado quando a família correspondente não está registrada, então quem não oferece nenhuma das duas não é reprovado por isso. O plano passou de 57 para 59 módulos. Uma falha em qualquer um dos dois não abre chamado no Service Desk.

**06/11 · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP e mais 16** - O resumo do módulo passou a ser publicado também em português. A suite de certificação entrega uma versão pt-BR de cada resumo a partir desta data, e o texto em inglês foi corrigido na mesma mudança. O que o módulo verifica não mudou.

**04/11 · New Testers Onboarding - Account Enablement** - Plano documentado com página própria.

Resumo, o que preparar antes, campos do formulário, módulos e avisos, em português e inglês. A página abre a trilha da FVP Restrita, que é onde o plano é executado primeiro.

**04/11 · Manual Client Deletion - Restricted FVP** - A página passou a explicar que nenhum dos dois módulos reprova; o resultado está no log, não no verdict.

Sem cliente pré-registrado, com o DELETE do Client Management falhando ou com a remoção do banco falhando, a execução termina com Warning e verdict de sucesso. O resultado está no bloco Deletion summary do log, não no verdict. A página também passou a explicar que a busca é por authorisationServerId somado ao perfil de credencial, um perfil por módulo.

**30/10 · Planos** - Portabilidade de Crédito na versão 1.1.0

Os dois planos de Portabilidade de Crédito pessoal passaram para a versão 1.1.0, na FVP Aberta e na Restrita, e as versões 1.0.0 saíram. É a continuação do mesmo plano: os nomes técnicos dos módulos passaram a terminar em v1-1 e o contrato pedido mudou de CREDITO_PESSOAL_CLEAN para CREDITO_PESSOAL_SEM_CONSIGNACAO, então dados preparados para a 1.0.0 precisam ser trocados.

**30/10 · FVP Automática** - Sonda de Portabilidade de Crédito passou para a versão 1.1.0

O módulo que confere se o endpoint POST /portabilities responde no Diretório deixou de ser o fvp_credit-portability_api_invalid_token_test-module_v1 e passou a ser o _v1-1, acompanhando a mudança dos planos de Portabilidade de Crédito para a versão 1.1.0. O que o módulo verifica não mudou: ele segue gerando um token de client_credentials e esperando 401 ou 403. O conjunto continua com 57 módulos.

**30/10 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Empréstimos atualizados para 2.7.0.

O plano passou a rodar o módulo de consentimentos de empréstimos na versão 2.7.0 no lugar da 2.6.0, e o cabeçalho x-v esperado nas chamadas de Loans passou a ser 2.7.0. O plano de testes da 2.6.0 saiu da suite.

**30/10 · Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP** - O mesmo percurso de liquidação em três módulos passou a existir para contrato com garantia vinculada, com o mesmo agendamento. Prepare um contrato cujo GET /contracts/{contractId}/warranties devolva ao menos uma garantia, ou os três módulos não tem o que executar.

**30/10 · Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP** - A liquidação da portabilidade passa por três módulos encadeados, não mais um. O primeiro chega a RECEIVED e agenda o segundo para o próximo dia útil às 10:10 BRT; o segundo confirma ACCEPTED_SETTLEMENT_IN_PROGRESS e agenda o terceiro para 00:01 BRT do dia seguinte. Em PENDING ele se reagenda: reserve mais de um dia.

**29/10 · FVP Automática** - DCR sem certificado ou com o certificado errado: conexão encerrada conta como recusa [#2895](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2895)

Os módulos de DCR que esperam a recusa de uma conexão sem certificado de cliente, ou com o certificado errado, passam a aceitar como recusa uma conexão encerrada sem resposta, e deixam de contar como recusa uma conexão rejeitada de imediato. Uma execução interrompida continua cancelando o registro do cliente.

**26/10 · Comportamento** - Testes abertos passam a atualizar os tickets do Service Desk

Um teste executado fora de um agendamento passou a atualizar e fechar os tickets do Service Desk que já existem para ele, como os fluxos agendados do Test Manager já faziam. Ele nunca abre um ticket. Como isso funciona está na página Test Manager e tickets do Service Desk.

**23/10 · FVP Automática** - Limite de agendamento do consentimento recorrente passou a ser calculado [#2880](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2880)

O módulo de limite do consentimento recorrente monta a série para terminar depois de dois anos corridos, em vez de usar datas de início fixas como D+729 e D+702. A recusa passa a ser pelo fim da série, não pelo seu início.

**23/10 · Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP** - O módulo de datas inválidas posteriores do pix automático envia referenceStartDate como D+8 em vez de D+1, e o pagamento passa a carregar paymentReference R/D+8/P1W. Uma execução preparada com as datas antigas deixa de corresponder ao que o módulo envia. [#2903](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2903)

**22/10 · New Testers Onboarding - Account Enablement** - Plano publicado na FVP Restrita.

Confirma que a conta usada nos testes está habilitada antes de o participante começar os planos de produção.

**21/10 · FVP Automática** - Request object assinado com chave gerada na hora

O request object volta a ser assinado com uma chave gerada na hora, em vez de reaproveitar o kid e o algoritmo do org_jwks registrado do cliente. A mudança destravou o módulo de credor inválido da varredura, que falhava na FVP Automática.

**21/10 · Automatic Payments API - v2.2.1 - Sweeping - Open FVP** - O módulo de credor incorreto do sweeping obtém a identificação do credor da configuração, então pode rodar com detentora CNPJ e não apenas CPF. O resumo foi corrigido: a identificação viaja no proxy, não na conta do credor. [#2901](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2901)

**20/10 · FVP Automática** - O fluxo feliz de DCR volta a abrir chamado [#2893](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2893)

O módulo dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module saiu da lista de exceção: uma falha nele volta a abrir ou manter chamado no Service Desk.

**20/10 · Optimised Journey - v1.0 - Core - Open FVP e mais 3** - O plano deixa de pedir os campos do devedor do contrato. Os módulos preenchem contractDebtorName e contractDebtorIdentification por conta própria. [#2900](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2900)

**16/10 · Payments API - v5.0.0 - Scheduling - Restricted FVP** - Os módulos de verificação de pagamento agendado consultam cada pagamento até que ele saia de RCVD, PDNG ou ACCP, em vez de ler o status uma única vez. Uma detentora que demora mais para liquidar falhava neste ponto.

**14/10 · Documentação** - Espelho da FVP Automática ganhou página

O plano Automatic FVP Mirror, que roda na FVP Aberta o mesmo conjunto de módulos da FVP Automática, passou a ter página própria na documentação, com resumo, o que preparar antes e os campos do formulário de configuração. O plano não mudou; o que mudou é que antes ele não era descrito em lugar nenhum.

**14/10 · FVP Automática** - Uma instituição fica fora das execuções automáticas até 31/03/2027 [#2898](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2898)

Uma instituição com waiver do Banco Central, nos segmentos PF e PJ, fica fora das execuções automáticas até 31/03/2027, a pedido dela. Volta a ser testada depois dessa data.

**13/10 · Comportamento** - Retorno pelo state num redirect_uri único, entregue desligado [#2899](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2899)

A FVP passa a poder devolver o retorno do authorization server ao teste certo pelo state, em um redirect_uri único e fixo. A mudança entrou desligada e será ligada depois que a infraestrutura for ajustada para execuções em paralelo. Até lá, nada muda na execução.

**07/10 · Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP e mais 3** - Plano documentado em página própria, com resumo, campos do formulário, módulos e avisos.

**06/10 · Planos** - Pagamentos automáticos revisados para a versão 2.2.1

Os planos de varredura e de Pix automático passaram a ser oferecidos na versão 2.2.1, nas modalidades Aberta e Restrita. Os equivalentes na 2.2.0 deixaram de ser oferecidos. O que os módulos verificam não mudou, mas o nome técnico deles agora termina em v2-2-1, então uma configuração salva com os nomes antigos precisa ser atualizada.

**06/10 · FVP Automática** - Módulos de pagamentos automáticos renumerados para a 2.2.1

Os seis módulos de consentimento recorrente passaram a identificar-se como 2.2.1. O que cada um verifica não mudou; se você guarda o nome do módulo em algum lugar, ele precisa ser atualizado.

**06/10 · Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP** - O plano passou para a API de Pagamentos Automáticos v2.2.1, e o nome técnico dos módulos agora termina em v2-2-1.

**02/10 · Enrollments API - v2.3.0 - Payments - Open FVP** - O módulo de pre-enrollment usa um token client credentials na chamada de sign options e o renova depois da espera. [#2879](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2879)

**01/10 · Planos** - Jornada sem redirecionamento na v2.2 retirada

Os planos de pagamentos e de Pix automático sem redirecionamento deixaram de ser oferecidos na versão 2.2, nas modalidades Aberta e Restrita. Use os equivalentes na versão 2.3, disponíveis nas duas modalidades.

**01/10 · FVP Automática** - Parâmetros inválidos de Enrollments na versão 2.3

O fvp-enrollments_api_invalid-parameters_test-module passou da versão 2.2 para a 2.3, acompanhando a jornada sem redirecionamento. O que ele verifica não mudou.

**01/10 · Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP** - O plano passou para a API de Enrollments v2.3.0.

**01/10 · Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP e mais 3** - A jornada de validação em produção passou para Enrollments v2.3.0. Os planos foram republicados sobre a v2.3 e os módulos correspondentes foram adicionados: os fluxos de pagamento, os limites do vínculo com seus agendamentos subsequentes, e as verificações de origem e de desafio.

**16/09 · Credit Portability API - v1.1.0 - Personal - Open FVP e mais 1** - Um contrato de empréstimo cuja periodicidade de parcelas a portabilidade não aceita passa a ser pulado na escolha do contrato. [#2876](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2876)

A periodicidade é conferida contra o enum da Portabilidade de Crédito, com DIARIO incluído. Quando o único contrato elegível tem periodicidade não aceita, o módulo falha antes do POST /portabilities.

**14/09 · FVP Automática** - Consentimentos de pagamento automático deixaram de rodar na versão 2

Os seis cenários de consentimento de pagamento automático que rodavam em duplicidade, uma vez na versão 2 e uma vez na versão 2.2, passaram a rodar apenas na 2.2: credor inválido no Pix Automático, parâmetros inválidos, consentimento fora das regras de negócio, validações do POST de consentimento recorrente, consentimento rejeitado antes da aprovação e credor inválido no sweeping de contas. A cobertura não mudou, o que saiu foi a repetição na versão 2. Os módulos da 2.2 assumiram os nomes que eram dos da versão 2, então quem acompanha o resultado por nome de módulo passa a ver fvp_automatic-payments_api_ no lugar de fvp_dcr_automatic-payments_api_.

**14/09 · FVP Automática** - Módulo único de cadastro no Diretório retirado

O directory_api_server-registration_test_module_v2 saiu do plano. Tudo o que ele verificava está nos oito módulos do Diretório de 07/08/2026, que apontam a verificação que falhou em vez de um resultado único.

**11/09 · Customer Data APIs - v2/v3 - Happy Path - Open FVP e mais 1** - Os módulos de pagamentos e de consentimentos passaram a validar as respostas contra a versão atual da especificação OpenAPI.

**04/09 · Enrollments API - v2.2.0 - Payments Scheduling - Restricted FVP** - Pagamentos v4 saiu da Conformance Suite e da FVP. Seus planos e módulos não estão mais disponíveis, e a certificação de pagamentos passa a rodar na v5.

**21/08 · Planos** - Plano de ponta a ponta de pagamentos Aberta v4 retirado

O plano de ponta a ponta de pagamentos na modalidade Aberta deixou de ser oferecido na versão 4. Com a Restrita retirada em agosto, a versão 4 não é mais oferecida em nenhuma modalidade; a versão 5 segue disponível nas duas.

**21/08 · Planos** - Agendamento sem redirecionamento passou a validar Pagamentos v5

No plano de agendamento de pagamentos da jornada sem redirecionamento (Enrollments v2.2.0, Restrita), os dois módulos passaram a conferir o consentimento e o pagamento contra a versão 5 da API de Pagamentos, e seus nomes terminam em v5.

**21/08 · FVP Automática** - Pagamentos v4 deixou de ser executado na FVP Automática

Os dez cenários de pagamentos que rodavam em duplicidade, uma vez na versão 4 e uma vez na versão 5, passaram a rodar apenas na versão 5: consentimento com usuário mal logado, datas de agendamento, limite de consentimento de recorrência, quantidade personalizada divergente, DICT, MANU, QRES, verificação de assinatura, consentimento negativo e JWT no cabeçalho accept. A cobertura não mudou, o que saiu foi a repetição na versão 4.

**20/08 · FVP Automática** - Chamado com falhas só em módulos de exceção é fechado

Quando todas as falhas que restam num servidor estão em módulos da lista de exceção, o chamado existente no Service Desk é fechado, em vez de seguir aberto por algo que a instituição não precisa corrigir.

**14/08 · FVP Automática** - Lista de módulos que não abrem chamado

A FVP Automática passou a ter uma lista de exceção: uma falha nos módulos dela não abre chamado no Service Desk. Entraram o fluxo feliz de DCR, o cadastro do servidor no Diretório v2 e a cobertura de famílias por escopo no Diretório.

**13/08 · Comportamento** - Falha ao obter as raízes do Diretório é reportada como problema do Diretório

Na validação da cadeia de certificados, quando as raízes do Diretório não podem ser obtidas o teste falha apontando o Diretório. As raízes são lidas uma vez e reaproveitadas ao longo da execução.

**13/08 · FVP Automática** - Módulo de token inválido da portabilidade de crédito renomeado

O módulo de token inválido da portabilidade de crédito passou a se chamar fvp_credit-portability_api_invalid_token_test-module_v1. O nome anterior terminava em v3-3 e não correspondia à versão da API que o módulo testa.

**07/08 · FVP Automática** - Oito novas verificações do Diretório na FVP Automática [#2840](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2840)

O plano automático passou a executar oito módulos de Diretório, cada um verificando um ponto que antes não era reportado em separado: completude da família de APIs, cobertura entre escopos e famílias nos dois sentidos, URI de certificação funcional, escopos obrigatórios, metadados de apresentação, papel do escopo e certificação de segurança. O resultado deixa de ser um único módulo aprovado ou reprovado e passa a apontar qual verificação falhou.

**04/08 · Planos** - Plano de ponta a ponta de pagamentos Restrita v4 retirado

O plano de ponta a ponta de pagamentos na modalidade Restrita deixou de ser oferecido na versão 4. A versão 5 segue disponível nas duas modalidades, e a versão 4 continua disponível na modalidade Aberta.

**04/08 · Logs** - Bloco de Service Desk no log do teste

Cada execução passou a trazer um bloco próprio de Service Desk no log do teste. Ele mostra a busca por chamados, com quantos candidatos ela retornou, quais são do mesmo Authorization Server e quais sobraram depois dos filtros de módulo executado, segmento e status; cada chamada feita ao Service Desk, com método, endereço, corpo, código de retorno e tempo de resposta; e o resultado da ação, com o número do chamado aberto, atualizado ou encerrado. A última linha resume a execução em Authorization Server, marca, módulo, segmento, horário e ação tomada. Quando a execução não movimenta chamado, a linha diz o motivo, e o bloco só aparece quando houve contato com o Service Desk. No mesmo dia, os testes de longa duração passaram a abrir chamado que descreve o que eles estão aguardando.

**29/07 · FVP Automática** - Jornada Otimizada ignorada quando não há endpoint de consentimentos

O módulo de permissões inválidas da Jornada Otimizada é ignorado quando a detentora não publica o endpoint de consentimentos de dados.

**27/07 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Contas atualizadas para 2.5.1.

**23/07 · FVP Automática** - Portabilidade de crédito ignorada quando a detentora não oferece o produto

O módulo de token inválido da portabilidade de crédito é ignorado antes do registro dinâmico quando a detentora não tem o endpoint de portabilidade registrado.

**16/07 · Mensagens** - Leitura das raízes do Diretório mais tolerante

A validação da cadeia de certificados passou a aceitar a resposta das raízes do Diretório em formato de lista e a encerrar o módulo com mensagem clara quando a resposta não pode ser interpretada.

**13/07 · Documentação** - Documentação da FVP reformulada

A documentação da FVP foi reorganizada em páginas por plano, em português e inglês, com uma planilha por plano.

**10/07 · FVP Automática** - Módulo de usuário logado incorreto de pagamentos automáticos v1 retirado

O módulo de usuário logado incorreto de pagamentos automáticos v1 saiu do plano.

**09/07 · Formulário** - Formulário de configuração simplificado

O formulário de configuração dos planos deixou de exibir os campos que a FVP não usa ou preenche sozinha (identificação do usuário logado e da pessoa jurídica, discovery e base do Diretório, keystore, publish e alias), ficando restrito aos campos que o participante de fato preenche. Os textos de ajuda de CPF e CNPJ também foram revisados.

**09/07 · Planos** - Dois planos legados retirados

Saíram o Production Functional Tests for Consents and Resources API - API Version 3 e o Functional Tests with General Scope - DCR and Consents. Os planos de dados de cliente e de DCR atuais seguem disponíveis.

**03/07 · Planos** - Planos E2E de pagamentos v5

Os planos de ponta a ponta de pagamentos passaram a contar com a versão 5, nas modalidades Open (Imediato) e Restricted (Agendado), com os módulos correspondentes. O plano legado Production Functional Tests for Payments API - API Version 4 saiu.

**03/07 · Interface** - Encerramento manual de um teste como falho

A ferramenta passou a oferecer um controle para encerrar manualmente um teste como falho, útil quando o ambiente da detentora apresenta um problema que não retorna erro à FVP.

**30/06 · Comportamento** - Execução dos módulos agendados restrita ao agendamento

Os módulos assíncronos da FVP Manual Restrita passaram a ser executados apenas de forma agendada; a execução manual foi bloqueada, evitando disparos fora do fluxo de múltiplos dias.

**26/06 · Formulário** - Novos campos de execução no formulário

O formulário de configuração dos planos manuais passou a incluir os campos de execução Tipo, Ciclo e Ticket de Service Desk, usados para identificar execuções de teste e reteste.

**26/06 · Planos** - Nomes de exibição dos planos padronizados

Os nomes de exibição dos planos da FVP Manual foram padronizados nas modalidades Open (Imediato) e Restricted (Agendado), tornando a lista mais clara.

**08/06 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Contas 2.5 e cartão de crédito 2.4.

**26/05 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Empréstimos atualizados para 2.6.

**25/05 · FVP Automática** - Jornada Otimizada na FVP Automática

Incluído o fvp-optimised-journey_invalid-permissions_test-module-v1, que verifica a recusa de um consentimento de jornada otimizada criado com combinação de permissões incorreta.

**21/05 · FVP Automática** - Módulos de pagamentos v5 na FVP Automática

Onze módulos de pagamentos v5 passaram a compor o plano automático, ao lado dos equivalentes em v4: consentimento negativo, DICT, MANU, QRES, datas de agendamento, limites de pagamento recorrente, assinatura incorreta, cabeçalho de aceite JSON/JWT, validação de finalidade do consentimento e usuário logado incorreto.

**14/05 · DCR - Automatic FVP Mirror - Conformance Suite** - Os testes que dependem de uma janela de dois anos passaram a usar a definição acordada desse período.

**30/04 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Dados cadastrais atualizados para 2.3.

Pessoa natural e pessoa jurídica.

**28/04 · Automatic FVP Mirror - Open FVP e mais 4** - A data de início de referência dos pagamentos recorrentes passou a ser lida no fuso local. [#2611](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2611)

**24/04 · Planos** - Planos duplicados retirados

Saíram dois planos que repetiam outros: fvp-customer-data-happy-path_test-plan_v3, de dados de cliente, e fvp-payments-e2e_test-plan-v4, de ponta a ponta de pagamentos v4. Os planos equivalentes, nas modalidades Aberta e Restrita, seguiram disponíveis.

**20/04 · Planos** - Jornada Otimizada

A Jornada Otimizada foi adicionada à FVP, com os planos correspondentes de pagamentos e de enrollments.

**08/04 · FVP Automática** - Remoção de módulos duplicados de pagamentos automáticos

Três módulos de pagamentos automáticos v1 que estavam duplicados no plano foram removidos, mantendo apenas as versões correntes.

**08/04 · Automatic FVP Mirror - Open FVP** - O cabeçalho x-fapi-interaction-id foi adicionado aos módulos em que faltava.

**13/03 · Credit Portability API - v1.0.0 - Personal Scheduling - Restricted FVP** - Um erro de execução no teste de liquidação da portabilidade de crédito da FVP foi corrigido. [#2581](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2581)

**05/03 · Planos** - Plano de exclusão de cliente

A FVP Manual passou a oferecer o plano de exclusão de cliente, na modalidade Agendada, cobrindo o encerramento do cadastro do cliente junto à detentora.

**20/02 · FVP Automática** - Pagamentos automáticos atualizados para a versão 2.2

A família de módulos de pagamentos automáticos passou para a versão 2.2, substituindo a anterior: credor inválido em Pix Automático, parâmetros inválidos, consentimento negativo, consentimentos negativos, consentimento rejeitado e credor inválido em sweeping.

**18/02 · Credit Portability API - v1.0.0 - Personal - Open FVP** - Os validadores de OAS passaram a verificar o formato do corpo da resposta, e não apenas o schema. [#2548](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2548)

**05/02 · Planos** - Planos de jornada sem redirecionamento

Entraram quatro planos da API de Enrollments v2.2.0, que cobrem a jornada sem redirecionamento: pagamentos e pagamentos automáticos, cada um nas modalidades Aberta (Imediato) e Restrita (Agendado). Os dois planos de pagamentos sem redirecionamento na v2.1 saíram.

**05/02 · FVP Automática** - Enrollments com parâmetros inválidos na versão 2.2

Incluído o fvp-enrollments_api_invalid-parameters_test-module_v2-2, que verifica a recusa de uma inscrição com cabeçalho, assinatura ou campos inválidos. Os módulos v1 e v2 saíram do plano no dia seguinte.

**29/01 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Direitos creditórios descontados 2.4 e mais três APIs atualizadas.

Direitos creditórios descontados 2.4, financiamentos 2.4, recursos 3.1 e adiantamento a depositantes 2.5.

**22/01 · Credit Portability API - v1.0.0 - Personal - Open FVP** - Os testes de portabilidade de crédito da FVP passaram a usar o CNPJ da FVP como empresa proponente. [#2514](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2514)

**14/01 · FVP Automática** - Portabilidade de Crédito na FVP Automática

Incluído o fvp_credit-portability_api_invalid_token_test-module_v3-3, que verifica se o endpoint de portabilidades responde no Diretório e recusa um token de client_credentials.

**12/01 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consentimentos passam a exigir o cabeçalho x-v.

Além da estrutura da resposta, o módulo passou a verificar a presença do x-v com a versão 3.3.1.

**09/01 · Automatic Payments API - v2.2.0 - Automatic Pix Scheduling - Restricted FVP** - Os grupos de testes agendados foram renomeados para que o grupo de um módulo corresponda à jornada que ele exercita. [#2482](https://gitlab.com/raidiam-conformance/open-finance/certification/-/issues/2482)

</details>

<details>
<summary>2025 - 10 alterações</summary>

**02/12 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consentimentos atualizados para 3.3.

**31/10 · Credit Portability API - v1.1.0 - Personal - Open FVP e mais 3** - Plano de teste criado na FVP, na versão 1.0.0.

**29/10 · FVP Automática** - Módulos de pagamentos automáticos na versão 2.2

Seis módulos de pagamentos automáticos na versão 2.2 entraram no plano, ao lado dos da versão 2: credor inválido e parâmetros inválidos no Pix Automático, consentimento negativo, consentimentos negativos, consentimento rejeitado e credor inválido na varredura.

**29/10 · Automatic Payments API - v2.2.0 - Sweeping - Open FVP e mais 2** - Plano de teste criado na FVP.

**10/10 · FVP Automática** - Módulo de suporte ao BRCAC 2022 retirado

O dcr-brcac2022-support-fvp saiu do plano.

**02/09 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Empréstimos atualizados para 2.5.

**22/05 · FVP Automática** - Módulos de enrollments com parâmetros inválidos atualizados

Os módulos de parâmetros inválidos de enrollments v1 e v2 foram atualizados e renomeados, sem mudança no que é verificado.

**27/03 · FVP Automática** - Pagamentos automáticos v2.0.0-rc.1

Seis módulos de pagamentos automáticos v2.0.0-rc.1 entraram no plano, cobrindo credor inválido e parâmetros inválidos em Pix Automático, consentimento negativo e rejeitado, e credor inválido em sweeping.

**27/02 · FVP Automática** - Consentimentos atualizados para a versão 3.2

Os quatro módulos de consentimento passaram para a versão 3.2: consentimentos incompatíveis, extensão com status inválido, cenários negativos e grupos de permissão.

**27/02 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Consentimentos 3.1 e mais quatro APIs atualizadas.

Consentimentos 3.1, empréstimos 2.4, financiamentos 2.3, direitos creditórios descontados 2.3 e adiantamento a depositantes 2.4.

</details>

<details>
<summary>2024 - 14 alterações</summary>

**12/11 · FVP Automática** - Enrollments 2.0.0

Incluído o módulo de parâmetros inválidos de enrollments na versão 2, acompanhando a publicação da API 2.0.0.

**18/10 · Customer Data APIs - v2/v3 - Happy Path - Open FVP** - Plano de teste criado na FVP.

**04/10 · FVP Automática** - Módulos de enrollments realocados para a FVP Manual

Três módulos de enrollments que dependem da jornada do usuário saíram do plano automático e passaram a ser executados apenas na FVP Manual: opções de status inválidas, troca de chaves de pagamento e campos de pagamento divergentes.

**27/09 · FVP Automática** - Ampliação do plano automático

O plano quase dobrou de tamanho, de 25 para 46 módulos. Entraram os módulos de consentimento v3, os de pagamentos v4 (DICT, MANU, QRES, agendamento, limites de recorrência, assinatura e cabeçalho de aceite), os de pagamentos automáticos v1, o DCR com tls_client_auth e a verificação de status de certificação.

**24/08 · FVP Automática** - Enrollments na FVP Automática

Os primeiros módulos de enrollments passaram a ser executados na FVP Automática, cobrindo parâmetros inválidos e opções de status inválidas.

**02/08 · FVP Automática** - Cadastro no Diretório atualizado para a versão 2

O módulo de cadastro no Diretório passou para o directory_api_server-registration_test_module_v2, substituindo a versão anterior.

**19/06 · FVP Automática** - Novos cenários de pagamentos v3

Incluídos módulos de teste de pagamentos v3 no plano de execução: fvp-payments_api_dict_test-module_v3, fvp-payments_api_manu-fail_test-module_v3, fvp-payments_api_pixscheduling-dates-unhappy_test-module_v3 e fvp-payments_api_qres-code-enforcement_test-module_v3.

**23/05 · FVP Automática** - Execução diária

A rotina de execução passou a rodar diariamente, com atualização dos chamados de acordo.

**15/05 · FVP Automática** - Cenários felizes de consentimento

Adicionado um cenário feliz para consents v2 e v3, payments v3 e v4 e automatic payments v1; os módulos fazem o fluxo de DCR e um POST para as respectivas APIs: fvp_consents_api_bad-logged_test-module_v2, fvp_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v3, fvp_payments_consents_api_bad-logged_test-module_v4 e fvp_automatic_payments_consents_api_bad-logged_test-module_v1.

**16/04 · FVP Automática** - Certificado de assinatura atualizado

Atualizado o certificado de assinatura usado pela ferramenta para o método private_key_jwt e para o fluxo da fase 3.

**15/04 · FVP Automática** - FAPI Unique e novo cenário de DCR

Todos os servidores passaram a ser testados apenas com o método private_key_jwt na verificação do well-known, independentemente de suportá-lo. Adicionado o dcr_api_fvp-unhappy-tls-client-auth_test_module, que tenta um DCR com tls_client_auth e espera rejeição do servidor.

**25/03 · FVP Automática** - DCR com private_key_jwt para todos

Os testes de DCR passaram a usar o método private_key_jwt para todos os servidores, independentemente de suporte, além da execução com tls_client_auth para os que suportam esse método.

**22/01 · FVP Automática** - Cenários negativos de consentimento de pagamentos v3

Adicionado o payments_api_consents_negative_no_redirect_test-module_v3, que executa 5 cenários negativos de consentimento de pagamentos v3 e 1 cenário positivo.

**11/01 · FVP Automática** - Teste de certificado revogado reincluído

O dcr_api_fvp-revoked-certificate_test-module voltou a ser executado e a notificar as instituições.

</details>

<details>
<summary>2023 - 16 alterações</summary>

**20/09 · FVP Automática** - Cenários negativos de consentimento de pagamentos v2

Adicionado o payments_api_consents_negative_no_redirect_test-module_v2, que executa 5 cenários negativos de consentimento de pagamentos e 1 cenário positivo.

**12/09 · FVP Automática** - Verificação de status de certificação

Adicionado o directory_api_certification-status_test-module, que verifica o status de certificação de cada API após a certificação automática semanal.

**08/09 · FVP Automática** - Remoção do teste de certificado revogado

Removido o dcr_api_fvp-revoked-certificate_test-module da execução, a pedido do GT de Segurança.

**31/08 · FVP Automática** - Critério de seleção de servidores

A rotina passou a incluir todos os Authorization Servers publicados com well-known corretamente formatado, inclusive well-knowns duplicados; antes, testava-se apenas um servidor por well-known.

**31/08 · FVP Automática** - Certificado do DCR feliz atualizado (SERPRO)

O teste dcr_api_fvp-fapi1-advanced-final-brazil-dcr-no-authorization-flow_happy-flow_test-module passou a usar um BRCAC emitido pela AC SERPRO SSLv1, garantindo que as organizações aceitem esse novo tipo de certificado.

**15/08 · FVP Automática** - Certificado revogado e atualização SERASA

Adicionado o dcr_api_fvp-revoked-certificate_test-module, que faz o fluxo de DCR apresentando um certificado revogado e espera rejeição do servidor. Os testes dcm-subject-dn-test-fvp e dcr-brcac2022-support-fvp passaram a usar um BRCAC emitido pela AC SERASA SSL EV V4.

**13/07 · FVP Automática** - Teste de cadastro no Diretório e novo chamado

Adicionado o directory_api_server-registration_test-module, que verifica se as instituições cadastraram corretamente seus servidores conforme o Guia de Operação do Diretório (certificação de segurança e funcional presentes e metadados válidos). Passou a existir um chamado próprio para falhas nesse teste, totalizando dois chamados possíveis por servidor: um para os testes de DCR e outro para o cadastro no Diretório.

**06/07 · FVP Automática** - Certificado do endpoint do servidor

Adicionado o fvp-payments-consents-server-certificate-v2, que confirma se o certificado usado nos endpoints do servidor está alinhado aos padrões de certificado brasileiros.

**29/06 · FVP Automática** - Atualização de certificado (SOLUTI G4)

Os testes de FAPI-DCR passaram a usar um BRCAC emitido pela AC SOLUTI SSL EV G4, garantindo que as organizações aceitem esse novo tipo de certificado.

**15/06 · FVP Automática** - Cabeçalho x-fapi-interaction-id em consents

Adicionado o cabeçalho x-fapi-interaction-id à requisição de POST payments-consents.

**01/06 · FVP Automática** - Download do log em zip na página de resultado

Foi adicionado um botão na página enviada às instituições quando falham nos testes, permitindo baixar os logs como na Conformance Suite.

**10/03 · FVP Automática** - Detalhes de erro no chamado do Service Desk

A notificação do Service Desk passou a incluir, além dos testes que falharam, a hipótese de falha identificada no teste.

**09/03 · FVP Automática** - Critério de seleção de servidores

A rotina passou a incluir todos os Authorization Servers publicados com well-known corretamente formatado; antes, testava-se apenas servidores com endpoints de consents ou de payments-consents publicados.

**02/02 · FVP Automática** - Atualização de certificado (SOLUTI G3)

Os testes dcm-subject-dn-test-fvp e dcr-brcac2022-support-fvp passaram a usar um BRCAC emitido pela AC SOLUTI SSL EV G3.

**13/01 · FVP Automática** - Atualização de certificado (SERASA V3)

Os testes dcm-subject-dn-test-fvp e dcr-brcac2022-support-fvp passaram a usar um BRCAC emitido pela AC SERASA SSL EV V3.

**12/01 · FVP Automática** - Três novos cenários de DCR

Adicionados os módulos dcr-subjectdn-fvp (verifica o parsing do tls_subject_dn em diferentes formatos), dcr-brcac2022-support-fvp (aceitação do formato novo e antigo do certificado de transporte brasileiro) e dcm-subject-dn-test-fvp (aceitação de um PUT que troca o tls_subject_dn para o de um novo certificado).

</details>

<details>
<summary>2022 - 8 alterações</summary>

**22/12 · FVP Automática** - Teste de múltiplos clientes

O módulo dcr-multiple-clients passou a retornar falha, em vez de aviso, quando o servidor aceita um DCR com um client_id já criado para o mesmo Software Statement.

**30/11 · FVP Automática** - Comportamento do teste de exclusão de DCR

O teste fapi1-advanced-final-brazildcr-client-delete-no-authorization-flow passou a aguardar 1 minuto entre a exclusão do cliente e a emissão de um token.

**15/11 · FVP Automática** - Suporte a múltiplos servidores e correção de mtls.ca

Corrigido o problema, introduzido na versão de 2022-11-08, em que o certificado folha era enviado na cadeia de CA intermediária. Implementada a capacidade de testar múltiplos servidores de uma mesma organização cadastrada no Diretório.

**08/11 · FVP Automática** - Cadeia de certificados mtls.ca ajustada

A cadeia de certificados intermediários passou a enviar apenas o certificado intermediário e a raiz, removendo os intermediários não relacionados ao certificado em uso, conforme a RFC 5246.

**25/10 · FVP Automática** - Suporte a CAs adicionais

Implementada a capacidade de usar múltiplos certificados no mesmo plano de teste, viabilizando testes que exigem mais de um certificado emitido.

**16/08 · FVP Automática** - Novo teste opcional e página de resultados

Adicionado o dcr-test-multiple-clients (retorna aviso se o servidor suporta mais de um cliente por servidor, durante o período de adaptação). Implementada a página de resultados, com link único por instituição para acessar os resultados após a execução semanal.

**04/08 · FVP Automática** - Suporte a testes da fase 3 e remoções

O consents-bad-logged passou a chamar tanto o endpoint de payments-consents (fase 3) quanto o de consents (fase 2). Removidos o dcr-subjectdn e o dcr-test-attempt-client-takeover, a pedido do GT de Segurança. A rotina passou a obter o endpoint de payments-consents além do de consents da fase 2.

**01/07 · FVP Automática** - Lançamento da plataforma

Plataforma criada com 23 planos de teste, incluindo os 18 testes originais de FAPI-DCR e 5 testes funcionais específicos (consents-bad-logged, dcr-test-sandbox-credentials, dcr_no_subject_type, dcr-subjectdn e dcr-test-attempt-client-takeover). A comunicação com as instituições passou a ser feita pelo Service Desk (SysAid), com os resultados entregues em arquivo .zip.

</details>

# Mudanças de versão dos planos

Cada vez que a versão de um plano mudou na suíte, lida do nome do próprio plano. A mesma tabela está no histórico de versões de cada plano.

<details>
<summary>2026 - 18 alterações</summary>

| Data | Plano | Versão | O que aconteceu |
| --- | --- | --- | --- |
| 30/10/2026 | Credit Portability API - v1.1.0 - Personal - Open FVP | 1.1.0 | Versão disponibilizada |
| 30/10/2026 | Credit Portability API - v1.1.0 - Personal Scheduling - Restricted FVP | 1.1.0 | Versão disponibilizada |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP | 2.2.1 | Versão disponibilizada |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP | 2.2.1 | Versão disponibilizada |
| 06/10/2026 | Automatic Payments API - v2.2.1 - Sweeping - Open FVP | 2.2.1 | Versão disponibilizada |
| 06/10/2026 | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP | 2.2.1 | Versão disponibilizada |
| 02/10/2026 | Enrollments API - v2.3.0 - Automatic Payments - Open FVP | 2.3.0 | Versão disponibilizada |
| 02/10/2026 | Enrollments API - v2.3.0 - Automatic Payments Scheduling - Restricted FVP | 2.3.0 | Versão disponibilizada |
| 02/10/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.3.0 | Versão disponibilizada |
| 02/10/2026 | Enrollments API - v2.3.0 - Payments Scheduling - Restricted FVP | 2.3.0 | Versão disponibilizada |
| 02/10/2026 | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP | 2.3.0 | Versão disponibilizada |
| 01/10/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.3.0-rc.1 | Versão disponibilizada |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Automatic Pix - Open FVP | 2.2.0 | Versão disponibilizada |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Automatic Pix Scheduling - Restricted FVP | 2.2.0 | Versão disponibilizada |
| 26/06/2026 | Automatic Payments API - v2.2.1 - Sweeping - Open FVP | 2.2.0 | Versão disponibilizada |
| 26/06/2026 | Enrollments API - v2.3.0 - Payments - Open FVP | 2.2.0 | Versão disponibilizada |
| 26/06/2026 | Optimised Journey - v1.0 - Automatic Payments API - v2.2.1 - Open FVP | 2.2.0 | Versão disponibilizada |
| 26/06/2026 | Optimised Journey - v1.0 - Enrollments API - v2.3.0 - Open FVP | 2.2.0 | Versão disponibilizada |

</details>

---

[↑ FVP](FVP/PT) · [◀ Test Manager e tickets do Service Desk](FVP/PT/Test-Manager) · [Perguntas frequentes ▶](FVP/PT/FAQ)

<!-- assuretools:published 1a85a99861db82 -->
