---
title: Como a ferramenta funciona
---

[← FVP](FVP/PT)

# FVP - Como a ferramenta funciona

Esta página descreve o comportamento da própria FVP: a duração da sessão, a visibilidade das execuções entre usuários da mesma organização, o que fica registrado e por quanto tempo. Aplica-se à FVP Manual e à Automática. O que varia de um plano para outro está na página do plano.

## Acesso à FVP

Para usar a FVP, seu usuário precisa ter o perfil PFVPC ativo no Diretório
de Produção, em pelo menos uma organização. Para ver os testes de uma
organização, o perfil precisa estar ativo nela.

### Como cadastrar o perfil PFVPC

O cadastro é feito por uma pessoa da sua organização com acesso ao
Diretório de Produção:

1. No Diretório, abra a página da organização e vá em Roles. Pode ser
   usado qualquer papel da organização.
2. Na tabela de Roles, na coluna Actions, clique em "..." e depois em
   View.
3. Abra a aba Domain Users e clique em New Domain User.
4. Preencha os campos:
   - System: Production Validation Tool (FVP)
   - Contact Role: PFVPC
   - E-mail: o e-mail do usuário que vai acessar a FVP
5. Clique em Save.

Depois do cadastro, o usuário deve sair da FVP e entrar de novo. O perfil
só é lido no login.

## Sessão e acesso

A sessão da FVP expira depois de 10 minutos sem uso, e a próxima ação não
é aceita. Atualizar a página costuma resolver: a autenticação que vem
antes da FVP é uma camada separada, então em geral você não precisa
informar as credenciais de novo.

A execução em andamento não se perde. Ela roda no servidor, não no seu
navegador, e o plano continua de onde estava.

A FVP não aceita acesso autenticado por token de API. Todo acesso passa
pelo login do Diretório no navegador, e uma chamada que traga apenas o
cabeçalho Authorization é redirecionada para essa tela de login. Isso vale
para todos os planos, inclusive os que não fazem redirecionamento, como o
[Automatic FVP Mirror](FVP/PT/Manual/Immediate/Automatic-FVP-Mirror). Não
existe perfil ou permissão que libere esse tipo de acesso. Os testes devem
ser executados pela interface da ferramenta.

A tela de geração de tokens de API e a documentação da API que aparecem
na ferramenta são herdadas do Conformance Suite, onde o acesso com token
de API é suportado. Na FVP elas não se aplicam.

## Ver os testes da sua organização

Com o perfil PFVPC ativo na organização, você vê os logs de qualquer teste
executado contra um discovery document dela, e não apenas os das suas
próprias execuções. Nas organizações em que você não tem o perfil, vê
apenas o que executou.

Se a FVP informar que o plano não existe ou que você não tem acesso a ele,
confira nesta ordem:

1. O link está completo.
2. Seu perfil PFVPC está ativo na organização dona do servidor testado.
3. Você saiu e entrou de novo depois do cadastro.

> [!important] Recebeu o link em um ticket do Service Desk?
> Se o link foi enviado pelo monitoramento da AOF e continua sem abrir
> depois de todos os passos acima, responda no ticket e peça para
> confirmarem se ele é mesmo do servidor (Authorisation Server) do
> ticket. O link pode ter sido enviado por engano e ser de outra
> organização. Nesse caso, seu cadastro está certo e basta receber o
> link correto.

Nas execuções de um colega da mesma organização, você pode abrir e ler o
log, e baixar o log e a exportação do plano.

Executar, reexecutar, continuar um plano, enviar imagens e excluir o plano
continuam com quem criou a execução, ou com um administrador. Os controles
dessas ações não aparecem para quem não pode usá-las.

## Quando a execução é bloqueada

Um 403 ao iniciar um plano costuma ter uma destas causas. Confira nesta
ordem:

1. Entre pelo botão vermelho, "Login with Open Finance Brasil - FVP". O
   botão azul, "Admin Login - Raidiam", é para administradores e não serve
   para executar planos.
2. Use na configuração o mesmo CPF do usuário autenticado na FVP.
3. Escolha um Authorisation Server de uma organização sua, onde você tenha
   o [perfil PFVPC](#como-cadastrar-o-perfil-pfvpc). Esta é a causa mais
   frequente.
4. Confira se o plano está disponível para participantes. Os [planos
   agendados](FVP/PT/Manual/Scheduled) são conduzidos apenas pela
   estrutura do Open Finance.

O perfil certification manager não resolve esse caso. Ele pertence à
estrutura de governança do Open Finance e permite à equipe de testes
executar contra organizações das quais não faz parte, então pedir esse
perfil não libera a sua execução.

Se tudo isso estiver certo e o bloqueio continuar, abra um chamado com
captura de tela, vídeo e o arquivo JSON da configuração que você usou.

## Redirecionamento feito pelo celular

O teste é criado e acompanhado na FVP pelo computador. Só o
redirecionamento pode ser feito no celular, quando você lê o QR code ou
abre no aparelho o link mostrado pela FVP, em vez de clicar em "Proceed
with test".

Se escolher esse caminho:

1. Antes de ler o QR code ou abrir o link, entre na FVP pelo navegador
   padrão do celular. É ele que recebe a volta para a FVP depois do
   consentimento.
2. Conclua o consentimento no celular.
3. Não clique em "Proceed with test" no computador depois disso. O módulo
   retorna erro.

Estar logado no computador não basta. Sem login na FVP no celular, a volta
é recusada com um erro 403 e a resposta da autorização pode se perder. O
teste continua em WAITING, mas a janela de autorização é curta e, na
prática, costuma ser preciso recomeçar.

Os erros mais comuns desse caminho estão no [FAQ](FVP/PT/FAQ).

## O que fica registrado

Os logs passam por um tratamento de dados pessoais antes de serem
guardados. Os valores não são apagados nem truncados: cada um é
substituído por um token derivado dele mesmo e do identificador do teste,
no formato ###a1b2c3d4###.

O mesmo valor recebe sempre o mesmo token dentro de um teste, então dá
para saber que dois campos carregam o mesmo documento sem saber qual é. Em
outro teste, o token é diferente.

O que é tratado não fica a cargo de quem executa o teste nem de quem lê o
log. É um registro mantido pelo Open Finance Brasil, por um painel próprio.

Se o tratamento falhar, a entrada é suprimida em vez de publicada sem
tratamento. O log sem tratamento existe, e só um administrador pode lê-lo.

## Por quanto tempo

- Log tratado: 5 anos.
- Cópia sem tratamento: 15 dias, e só administradores têm acesso. Ela
  existe para resolver casos de borda e para validações de qualidade em
  produção, quando estritamente necessário.

---

[↑ FVP](FVP/PT) · [◀ FVP](FVP/PT) · [FVP Automática ▶](FVP/PT/Automatica)

<!-- assuretools:published da9fbf6f79219 -->
