---
id: "2065305343"
titulo: "FVP Manual"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2065305343/FVP+Manual"
atualizado: "2026-08-18"
versao_pagina: 4
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação da Ferramenta de Validação em Produção"
historico: false
---

# FVP Manual

## **Introdução**

A **FVP Manual** é a ferramenta utilizada para validar, em ambiente de produção, se as APIs das instituições participantes estão em conformidade com os padrões técnicos do Open Finance Brasil.

As execuções utilizam dados reais e exigem a autenticação do usuário e a concessão do consentimento para validação dos fluxos de compartilhamento de dados e iniciação de pagamentos.

As informações das execuções permanecem disponíveis nos logs da ferramenta por até **1 hora** após o início do teste. Caso esses logs sejam exportados, poderão conter informações sensíveis. Por esse motivo, recomenda-se atenção no armazenamento e compartilhamento desses arquivos, especialmente quando forem utilizadas contas de uso pessoal.

### **Nesta seção você encontrará**

- **Diferença entre Ciclo Aberto e Ciclo Restrito:** modalidades de execução, responsabilidades e critérios de aplicação.
- **Pré-requisitos e configurações:** acesso à plataforma, permissões necessárias, configurações e execução dos testes.
- **Responsabilidades de execução:** modalidades, planos de teste exigidos, testes de longa duração e deleção de clients.
- **Planos de teste e suas configurações:** descrição dos planos, escopo, campos de configuração e exemplos de JSON.
- **Ciclos e tratamento de falhas:** calendário de execução, reexecuções, contestações e tratamento de tickets.

##### Subpáginas:

- [Monitoramento FVP - Ciclos](../monitoramento-fvp-ciclos/_index.md)
  - [Quem executa os testes?](../monitoramento-fvp-ciclos/quem-executa-os-testes.md)
  - [FVP Manual - Instituição](../monitoramento-fvp-ciclos/fvp-manual-instituicao.md)
  - [FVP Manual - Fornecedor](../fvp-manual-fornecedor/_index.md)
  - [Planos e suas configurações](../planos-e-suas-configuracoes/_index.md)
- [Tratamento de Tickets e Falhas](../tratamento-de-tickets-e-falhas/_index.md)
  - [Ciclo Aberto](../tratamento-de-tickets-e-falhas/ciclo-aberto.md)
  - [Ciclo Restrito](../tratamento-de-tickets-e-falhas/ciclo-restrito.md)
  - [Reexecução e Contestação](../tratamento-de-tickets-e-falhas/reexecucao-e-contestacao.md)
  - [Fluxo de ticket - Testes de longa duração](../fluxo-de-ticket-testes-de-longa/_index.md)
- [Pré-requisitos e configurações para execução](pre-requisitos-e-configuracoes-para-execucao.md)
- [Solicitações de dispensas - Waiver](solicitacoes-de-dispensas-waiver.md)

## Páginas desta seção

- [Monitoramento FVP - Ciclos](../monitoramento-fvp-ciclos/_index.md)
- [Pré-requisitos e configurações para execução](pre-requisitos-e-configuracoes-para-execucao.md)
- [Solicitações de dispensas - Waiver](solicitacoes-de-dispensas-waiver.md)
- [Tratamento de Tickets e Falhas](../tratamento-de-tickets-e-falhas/_index.md)
