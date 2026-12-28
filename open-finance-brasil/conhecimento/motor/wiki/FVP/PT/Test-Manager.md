---
title: Test Manager e tickets do Service Desk
---

[← FVP](FVP/PT)

# FVP - Test Manager e tickets do Service Desk

Como a FVP mantém os tickets do Service Desk em dia com o resultado dos testes: nos fluxos agendados, conduzidos pelo Test Manager, e nos testes abertos.

## O que acontece com os tickets

Quando um teste da FVP Manual termina, a FVP consulta o Service Desk e
mantém os tickets daquele teste em dia com o resultado. Há dois casos, e
eles se comportam de forma diferente:

- Testes agendados, dos planos de longa duração conduzidos pelo Test Manager. A FVP abre, atualiza e fecha tickets.
- Testes abertos, executados fora de um agendamento. A FVP atualiza e fecha tickets que já existem, mas nunca abre um.

Quais tickets atualizar é decidido por uma consulta nova ao Service Desk
no fim de cada teste, e não por um registro interno. Pode haver mais de um
ticket aberto para o mesmo teste, e nesse caso todos são atualizados e
fechados juntos.

## Quais tickets a FVP considera

Um ticket conta enquanto não estiver encerrado nem cancelado e atender a
todos os critérios abaixo. Os nomes são os do formulário do ticket no
Service Desk.

| Critério | Testes agendados | Testes abertos |
|---|---|---|
| Categoria | Conformidade > Ferramenta de Validação em Produção > FVP Manual - Testes Restritos | Conformidade > Ferramenta de Validação em Produção > FVP Manual - Testes Abertos |
| Authorization Server ID | O do servidor testado | O do servidor testado |
| Módulo do teste executado | O nome padronizado do plano agendado, o mesmo que a FVP grava nos tickets que abre, por exemplo `automatic-payments_api_automatic-pix-scheduling` | O nome do módulo de teste, sem contar o prefixo `fvp` e a versão no fim |
| Segmento executado | PJ quando a configuração do teste informa um CNPJ, PF quando não informa | A mesma regra |

Na prática:

- O que decide a coluna é o módulo, não quem iniciou o teste. Um módulo de um plano de longa duração segue a coluna de testes agendados mesmo quando é iniciado manualmente. Os demais módulos, inclusive os de planos restritos, seguem a coluna de testes abertos.
- Um ticket em outra categoria não é encontrado, mesmo com os demais campos iguais. Os pedidos de reexecução, de contestação e de informações têm categoria própria, e a FVP não mexe neles.
- Num teste aberto, um ticket aberto para uma versão anterior do módulo continua valendo quando a versão muda. O restante do nome precisa ser igual: um nome que só começa da mesma forma não conta. Num teste agendado, o nome padronizado é comparado por inteiro.
- Se o Authorization Server ID, o módulo ou o segmento de um ticket for alterado, a FVP deixa de encontrá-lo.
- Num teste agendado, sem nenhum ticket que atenda aos critérios, a falha seguinte de um módulo acompanhado abre um ticket novo, salvo nas exceções descritas abaixo. Num teste aberto, nada acontece.

## Testes agendados (Test Manager)

O Test Manager conduz os planos de longa duração da FVP Manual Restrita: o
primeiro módulo é iniciado manualmente e os seguintes são agendados pela
própria ferramenta. Ele fica em
https://scheduler.fvp.directory.openbankingbrasil.org.br/.

O acompanhamento é feito por combinação, com os critérios de
[Quais tickets a FVP considera](#quais-tickets-a-fvp-considera). O
primeiro módulo do plano não mexe em ticket, e o acompanhamento automático
começa no segundo.

- Falhou e não há ticket aberto para a combinação: a FVP abre um ticket novo, com título e descrição padrão, e acrescenta a nota de andamento.
- Falhou e já há tickets abertos: nenhum ticket novo é aberto. Todos os tickets abertos recebem a nota de andamento.
- Passou, mas não é o último módulo do plano: os tickets abertos recebem a nota de andamento e continuam abertos.
- Passou o último módulo do plano: os tickets abertos recebem a nota e são fechados. O acompanhamento da combinação termina, e a próxima rodada do plano começa do zero.

A nota de andamento lista cada módulo do plano com o resultado e a data,
ou a data da próxima execução, e termina com o link do teste.

## Testes abertos

Desde o fim de outubro de 2026, um teste executado fora de um agendamento
também atualiza tickets. O acompanhamento também é por combinação, com
os critérios de [Quais tickets a FVP considera](#quais-tickets-a-fvp-considera).

- Falhou: os tickets abertos para a combinação recebem uma nota com o módulo, o segmento, o resultado com data e hora, e o link do log do teste.
- Passou: os tickets abertos recebem a mesma nota e são fechados, com a solução "A instituição completou o teste sem falha."
- Não há ticket aberto: nada acontece. A FVP não abre ticket para teste aberto.

## Exceções

Um plano agendado ou um módulo de teste aberto pode ser colocado numa
lista de exceção. Uma falha nele não abre nem atualiza ticket. Um sucesso
continua atualizando e fechando os tickets abertos. Um módulo de teste
aberto continua na lista quando a versão dele muda.

## Quando o Service Desk não responde

A consulta e as notas são tentadas até três vezes quando a falha é de
conexão ou de tempo esgotado no gateway. Abrir e fechar ticket não são
repetidos, para não abrir ou fechar duas vezes.

Se mesmo assim não der certo, nada é reprocessado depois. O próximo
resultado daquele teste tenta de novo, com uma consulta nova.

## O que aparece no log do teste

Depois de cada interação com o Service Desk, o log do teste na FVP ganha
um bloco `ServiceDesk integration`, abaixo do sumário. Ele mostra a
consulta feita, quantos tickets foram encontrados e o que aconteceu:

- Sucesso, como INFO: `Servicedesk: Opened new SR: <id>`, `Servicedesk: Updated SRs: <id>, <id>` ou `Servicedesk: Closed SRs: <id>, <id>`.
- Falha, como WARNING, com a ação e o motivo: por exemplo `Servicedesk: Failed to open SR: HTTP 500 - <body>`. Uma falha de conexão aparece como `failed connection with ServiceDesk`.
- Por último, uma linha `ServiceDesk summary` com a instituição, o teste, o segmento e a ação tomada.

Assim dá para saber, pelo próprio log, qual ticket foi aberto, atualizado
ou fechado, ou qual ação falhou e por quê.

## Dúvidas e sugestões

Para enviar sugestões ou dúvidas, ou reportar uma inconsistência neste
documento, use as Issues no GitLab:
https://gitlab.com/groups/raidiam-conformance/open-finance/-/issues.

---

[↑ FVP](FVP/PT) · [◀ Gerenciamento de Cliente](FVP/PT/Manual/Scheduled/Gerenciamento-de-Cliente) · [Notas de versão ▶](FVP/PT/Release-Notes)

<!-- assuretools:published a71e6e42e11bd -->
