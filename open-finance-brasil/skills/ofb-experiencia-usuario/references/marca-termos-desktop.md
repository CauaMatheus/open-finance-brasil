# Marca, logotipos, termos, princípios e desktop

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Guia de UX v26.00.00.
G = `conhecimento/docs/ux/v.26.00.00-guia-de-experiencia-d/`

## Marca Open Finance Brasil
Fonte: `conhecimento/docs/ux/v.26.00.00-ambiente-open-finance/v.26.00.00-manual-de-uso-da-marca-open-finan.md`

- Usar só a versão horizontal. Colorida é a preferencial. As monocromáticas são para fundos coloridos em que a colorida não tem legibilidade ou contraste: positiva (preta) em fundos claros, negativa (branca) em fundos escuros. Em fundo azul-escuro ou azul-claro da paleta, sempre a negativa.
- Altura mínima da marca: 12,5mm ou 35,6px. Símbolo: 10,6mm ou 30px.
- Sem gradiente, sombra ou efeito.
- Em texto: "Open Finance", com iniciais maiúsculas. Tudo em maiúsculas só se o texto inteiro estiver assim. Destaque só em negrito; sem itálico, sublinhado ou aspas.
- Em widgets: ícone Open Finance no quadrante superior esquerdo e a do participante no inferior direito. O layout é fixo.
- O participante pode aplicar a marca dentro da própria identidade visual: fica dispensado de tipografia, códigos cromáticos e iconografia do manual, mas preserva a proporção entre símbolo e logotipo, as cores da marca e a grafia do nome.

## Logotipo da instituição no Diretório
Fonte: `conhecimento/docs/ux/v.26.00.00-ambiente-open-finance/v.26.00.00-requisitos-para-uso-e-disponibili.md`

- SVG de no mínimo 512x512 px, sem sombra, sem JPG ou PNG embutido, com margem de 90px por borda e no máximo 1 MB; a URL fica no Diretório de Participantes.
- Tamanho de exibição recomendado: mínimo de 48×48 px em mobile e 40×40 px em web.

## Marca x instituição
Fonte: `conhecimento/docs/ux/v.26.00.00-orientacoes-transvers/v.26.00.00-diferenciacao-entre-marca-e-insti.md`

O usuário vê a **marca**. Campos do Diretório, conforme `conhecimento/docs/ux/v.26.00.00-orientacoes-transvers/v.26.00.00-premissas-de-implementacao.md`:

| Papel | Registro | Campo |
|---|---|---|
| IT, ID | Authorisation Server | `Customer Friendly Server Name` |
| IR, ITP | Software Statement | `Client Name` |

Whitelabel (`conhecimento/docs/ux/v.26.00.00-anexos/v.26.00.00-jornada-de-iniciacao-de-pagamento.md`): o parceiro da ITP segue os mesmos requisitos e deixa claro para quem o consentimento é dado.

## Termos e condições
Fonte: `conhecimento/docs/ux/v.26.00.00-orientacoes-transvers/v.26.00.00-termos-e-condicoes-de-uso.md`

| Onde | Regra |
|---|---|
| IR, consentimento de dados | opcional; claro, sem opt-in, com aviso de concordância (REQ.DC-06200 a REQ.DC-06400) |
| IT, confirmação de dados | **proibido, inclusive link** (REQ.DC-09600); só na gestão (REQ.DC-00101) |
| ITP, pagamento e vínculo | opcional, mesmas condições (REQ.PG-02200 a REQ.PG-02400; REQ.VC-00300 a REQ.VC-00500) |
| ID, confirmação de pagamento | proibido (REQ.PG-05800); só na gestão (REQ.PG-08202) |
| ID, vinculação | proibido (REQ.VC-05400); só na gestão (REQ.VC-07501) |

Conteúdo mínimo para receptoras: visão geral, alteração dos termos, política de privacidade, finalidades, dados de terceiros, descrição da jornada e cancelamento.

## Vocabulário para o usuário
Fonte: `conhecimento/docs/ux/v.26.00.00-orientacoes-transvers/v.26.00.00-glossario.md`

| Termo regulatório | Termo para o usuário |
|---|---|
| Consentimento (dados) | Autorização de compartilhamento |
| Instituição Transmissora / Receptora | Instituição de origem / de destino |
| Finalidade do consentimento | Objetivo do compartilhamento |
| Revogação do consentimento | Encerramento do compartilhamento, encerrar |
| Instituição Detentora de Conta | Instituição de débito |
| Consentimento (pagamento) | Autorização de pagamento |
| Transações sucessivas | Pagamentos recorrentes |

Na parte de pagamentos, a coluna "Tipo" diz se o termo é Requisito ou Recomendação. O glossário (29/10/2026) descreve o prazo de validade do consentimento como "limitado a 12 meses"; o REQ.DC-06100 da v26 prevê prazo indeterminado, identificado "como Indeterminado ou termo similar". A base não diz qual prevalece.

Nomes das categorias de dados: `conhecimento/docs/ux/v.26.00.00-anexos/v.26.00.00-tabela-de-dados.md` (uso obrigatório, REQ.DC-06600).

## Princípios
Fonte: `conhecimento/docs/ux/v.26.00.00-experiencia-do-usuari/v.26.00.00-principios-de-experiencia-no-open.md`

A jornada deve ser centrada no usuário, compreensível, disponível em todos os canais digitais, simples, veloz, com consentimento atual, acessível e inclusiva, e segura. Funcionalidades não previstas no Guia são aceitas se respeitarem os princípios. É vedado criar etapa, tela ou linguagem que leve o usuário a desistir.

## Acessibilidade e desktop
Fonte: `conhecimento/docs/ux/v.26.00.00-orientacoes-transvers/v.26.00.00-boas-praticas-para-desktop.md`

Boas práticas, **sem ID de requisito**: aproveitar o espaço, manter consistência com o app, preservar os fluxos, contraste adequado, navegação por teclado e responsividade. O Guia não define nível WCAG nem critérios mensuráveis de acessibilidade nas páginas consultadas. O princípio "Acessível e Inclusiva" diz que as interfaces "devem estar de acordo com as Heurísticas de Nielsen".

Hand-off do desktop para o celular: ver a reference de cada jornada.

## Como ler o Guia
Fonte: `conhecimento/docs/ux/v.26.00.00-sobre-o-guia/v.26.00.00-como-ler-o-guia-de-ux-do-open-fin.md`

- `REQ` obriga, `REC` sugere. O número é permanente e não indica ordem.
- As telas têm "caráter exemplificativo": "Não é obrigatório que sejam reproduzidas ou implementadas exatamente como exibidas" (`conhecimento/docs/ux/v.26.00.00-sobre-o-guia/v.26.00.00-requisitos-recomendacoes-telas-il.md`).
- O ícone de "proibido" marca vedações, mas algumas vedações da v26 usam ícone de "check" (por exemplo REQ.DC-13800 e REQ.DC-13900).
