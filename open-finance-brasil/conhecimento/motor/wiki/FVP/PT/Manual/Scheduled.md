---
title: FVP Restrita
---

[← FVP Manual](FVP/PT/Manual)

# FVP Restrita

A FVP Restrita reúne os planos agendados, cujos fluxos se estendem por mais de um dia. A configuração do plano e o início do primeiro módulo são ações manuais, mas a continuidade é automática nos dias seguintes, e pode ser acompanhada pelo Test Manager (Scheduler). A condução desses testes é atualmente realizada apenas pela estrutura do Open Finance. Selecione uma API/Produto/Jornada abaixo para consultar os planos disponíveis e maiores detalhes sobre como configurar cada plano.

- [Enrollments](FVP/PT/Manual/Scheduled/Enrollments)
- [Gerenciamento de Cliente](FVP/PT/Manual/Scheduled/Gerenciamento-de-Cliente)
- [Onboarding](FVP/PT/Manual/Scheduled/Onboarding)
- [Pagamentos](FVP/PT/Manual/Scheduled/Pagamentos)
- [Pagamentos Automáticos](FVP/PT/Manual/Scheduled/Pagamentos-Automaticos)
- [Portabilidade de Crédito](FVP/PT/Manual/Scheduled/Portabilidade)

## Test Manager (Scheduler)
O Test Manager é a ferramenta usada pela estrutura do Open Finance para conduzir os fluxos agendados em produção, e a FVP abre, atualiza e fecha os tickets do Service Desk desses fluxos. Como isso funciona está descrito abaixo.

- [Test Manager e tickets do Service Desk](FVP/PT/Test-Manager)
- [Acessar o Scheduler](https://scheduler.fvp.directory.openbankingbrasil.org.br)

## Políticas de execução

- Os testes agendados só podem ser executados por pessoas autorizadas.
- Depois que o fluxo inicial roda, os agendados executam sozinhos nos horários definidos.
- Identificadores e credenciais são preservados entre execuções.
- Alguns testes exigem execução dentro de janelas estritas, para refletir o comportamento real em produção.
- Logs e resultados ficam disponíveis na própria interface da FVP.

---

[↑ FVP Manual](FVP/PT/Manual) · [◀ Pagamentos](FVP/PT/Manual/Immediate/Pagamentos) · [Onboarding ▶](FVP/PT/Manual/Scheduled/Onboarding)

<!-- assuretools:published f507952bf6a6 -->
