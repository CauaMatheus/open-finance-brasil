# Jornada: vinculação de conta (JSR)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Guia de UX v26.00.00.
G = `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/`

| Tema | Arquivo |
|---|---|
| Jornada | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/v.26.00.00-vinculacao-de-conta-jsr-via-hybri.md` |
| Hand-off | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/v.26.00.00-vinculacao-de-conta-jsr-via-hybri-2219269011.md` |
| Jornada Otimizada | `conhecimento/docs/ux/v.26.00.00-jornada-otimizada-em-2219269128/_index.md` |
| Gestão | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/v.26.00.00-gestao-de-vinculacao-de-conta-jsr.md` |
| Notificações | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/v.26.00.00-notificacoes-de-vinculacao-de-con.md` |
| Erros | `conhecimento/docs/ux/v.26.00.00-vinculacao-de-conta-j/v.26.00.00-casos-de-erro-na-vinculacao-de-co.md` |

Pagar com um vínculo já criado está em `pagamentos.md`. API, FIDO2 e enrollments: skill `ofb-jsr`.

## Etapas

**1. Solicitação (ITP)**
- Mencionar Open Finance (REQ.VC-00100) e dizer que o vínculo serve para transações futuras (REQ.VC-00200).
- Termos, se houver: claros, sem opt-in, com aviso de concordância (REQ.VC-00300 a REQ.VC-00500).
- Listar **todas** as Detentoras que oferecem JSR (REQ.VC-01300), seleção final por marca (REQ.VC-01500).

**2. Direcionamento (ITP)**
- Regra por dispositivo e tipo de ID (REQ.VC-01900 a REQ.VC-02300).
- Tela informativa, em andamento, segura (REQ.VC-02400 a REQ.VC-02600), com o prazo de **até 15 minutos** (REQ.VC-02700).

**3. Autenticação e confirmação (ID)**
- Autenticação padrão, sem etapa extra (REQ.VC-02900, REQ.VC-03100).
- CPF diferente do declarado pela ITP: impedir e explicar (REQ.VC-03200).
- Múltiplas contas: trocar, listar aptas, indicar inaptas com motivo (REQ.VC-03400 a REQ.VC-03700).
- Titular PF mascarado (REQ.VC-03900); PJ com razão social e CNPJ (REQ.VC-04000).
- Validade: padrão de **5 anos** (REQ.VC-04200), editável, inclusive para indeterminado (REQ.VC-04300).
- Limites diário e por transação: **vazios por padrão** (REQ.VC-04600, REQ.VC-04700); por transação não pode superar o diário (REQ.VC-04800); avisar que os limites do Pix também contam (REQ.VC-04900).
- Conta conjunta PF: cada titular autoriza o próprio dispositivo (REQ.VC-05000).
- Uma confirmação (REQ.VC-05200), sem termos (REQ.VC-05400) e sem elementos que desviem o foco (REQ.VC-05500).
- Interromper é possível, sem maior proeminência (REQ.VC-05800, REQ.VC-05900), e cancelar redireciona para a ITP (REQ.VC-06000); voltar à etapa anterior também, quando não for possível exibir a tela imediatamente anterior (REQ.VC-06100).

**4. Redirecionamento (ID)**: REQ.VC-06200 a REQ.VC-06700.

**5. Efetivação (ITP)**
- Validar a geração da chave com o **mesmo mecanismo que desbloqueia o dispositivo** (REQ.VC-06800).
- Resultado (REQ.VC-06900) e caminho para a gestão (REQ.VC-07000).

## Jornada Otimizada (saldo e limite)
- Opcional e **desabilitada por padrão** (REQ.VC-00700, REQ.VC-00800). Informar e mostrar o escopo na ITP (REQ.VC-00900, REQ.VC-01000) e na ID (REQ.VC-05600, REQ.VC-05700).
- Cancelar o compartilhamento não cancela o vínculo (REQ.VC-07200); cancelar o vínculo cancela o compartilhamento (REQ.VC-07300).
- Vínculo criado e compartilhamento com falha: informar os dois resultados (REQ.VC-10600).

## Gestão

| Ação | ITP | ID |
|---|---|---|
| Consulta e cancelamento | sim (REQ.VC-07700) | sim (REQ.VC-07601) |
| Alteração de prazo e limites | não prevista como requisito | sim (REQ.VC-07601, REQ.VC-08401, REQ.VC-08403) |

- Alterar prazo: avisar que pode afetar pagamentos automáticos (REQ.VC-08402); o prazo do compartilhamento de saldo e limite acompanha (REQ.VC-08409).
- Alterar limite: avisar que pode afetar agendados (REQ.VC-08407).
- Cancelar vínculo: irreversível (REQ.VC-08600); cancela o Pix Automático atrelado (REQ.VC-08700); não haverá novos agendamentos (REQ.VC-08800); pagamentos já enviados são mantidos (REQ.VC-08900).
- Comprovante de cada vínculo ativo (REQ.VC-07800 a REQ.VC-07900).

### Limites do vínculo desde 01/10/2026 (IN BCB 746)
Fonte: `conhecimento/docs/sv/informacoes-gerais-sv-vinculo-de/faq-jsr-v2.3.0-sv-vinculo-de-dispositivo.md`

- O valor padrão de R$ 500,00 por transação **não deve mais ser apresentado**; "deixa de ser aplicável, para fins de preenchimento prévio desse campo, a diferenciação baseada na existência de contrato bilateral entre a iniciadora e a detentora".
- O `REQ.VC-08405` da v24, "Impedir a alteração do limite por transação com valor superior a R$ 500,00, salvo quando houver previsão diversa em contrato bilateral entre ITP e ID", não existe na v26, e o changelog da v26 não o menciona.
- Campo vazio significa **sem limite adicional**: não é zero e não pode rejeitar a transação. Continuam valendo os limites do Pix.
- Limite do vínculo é adicional ao do Pix; prevalece o mais restritivo.
- Valor informado acima do limite Pix **não impede** concluir o vínculo.
- Vale também para vínculos criados antes de 01/10/2026: a gestão da ID precisa permitir atualizar os limites deles.

## Notificações
Notificar todos os eventos do vínculo, inclusive falhas e o motivo (REQ.VC-09300), e os do compartilhamento de saldo e limite (REQ.VC-09400).

## Erros

| Requisito | Situação | Mensagem de exemplo |
|---|---|---|
| REQ.VC-09600 | não direcionou para a ID | "não foi possível te direcionar para a [Detentora] ..." |
| REQ.VC-09800 | falha de infraestrutura | "Tivemos um problema com sua autenticação. Tente novamente mais tarde." |
| REQ.VC-10100 | prazo expirado | "Sessão expirada. ..." |
| REQ.VC-10300 | prazo da ITP expirou | "Falha na solicitação. ..." |
| REQ.VC-10500 | resultado incerto | "Sistema indisponível. ..." |
| REQ.VC-10700 | falha ao cancelar | "Falha no cancelamento. Não foi possível cancelar o vínculo de conta. Tente novamente mais tarde." |
| REQ.VC-10900 | erro ao alterar | "Atenção! O valor máximo por transação não pode ser maior que o valor máximo por dia." |

**ID duplicado no Guia**: a página de erros da vinculação usa `REQ.PG-09900` para "dados do usuário diferentes", mas nas páginas de Pix o mesmo ID significa "limite excedido".
