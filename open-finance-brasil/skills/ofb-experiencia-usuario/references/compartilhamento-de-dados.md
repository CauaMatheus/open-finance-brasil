# Jornada: compartilhamento de dados (PF e PJ)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Guia de UX v26.00.00.
G = `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d/`

IR = Receptora, IT = Transmissora. `REQ` obrigatório, `REC` facultativo. "Ex." nos textos indica exemplo, não texto exigido.

## Que página abrir

| Jornada | Arquivo |
|---|---|
| PF hybrid flow (base) | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219246380/v.26.00.00-compartilhamento-de-dados-pf-via.md` |
| PF hand-off | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219246380/v.26.00.00-compartilhamento-de-dados-pf-via-2219247124.md` |
| PF CIBA | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219246380/v.26.00.00-compartilhamento-de-dados-pf-via-2219247288.md` |
| PF fallback CIBA | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219246380/v.26.00.00-compartilhamento-de-dados-pf-com.md` |
| PF erros | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219246380/v.26.00.00-casos-de-erro-de-compartilhamento.md` |
| PJ hybrid flow | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via.md` |
| PJ hand-off | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via-2219248592.md` |
| PJ CIBA | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via-2219248738.md` |
| PJ fallback CIBA | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via-2219249586.md` |
| PJ múltiplos aprovadores, hybrid | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via-2219250464.md` |
| PJ múltiplos aprovadores, CIBA | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-compartilhamento-de-dados-pj-via-2219250685.md` |
| PJ erros | `conhecimento/docs/ux/v.26.00.00-compartilhamento-de-d-2219247848/v.26.00.00-casos-de-erro-de-compartilhamento.md` |

## Jornada base (hybrid flow), requisitos por etapa

### 1. Consentimento (IR)
- Identificação: com cadastro, validar CPF (REQ.DC-04100); PJ valida também o CNPJ (REQ.DC-04200). Sem cadastro: PF coleta no mínimo o CPF (REQ.DC-04300); PJ coleta CPF e CNPJ (REQ.DC-04400).
- Finalidade clara no início ou na solicitação (REQ.DC-04600).
- Instituição: busca por marca ou participante associado, mas a seleção final é **pela marca**, cada marca aparece **uma única vez**, e só marcas adequadas a PF ou PJ (REQ.DC-04700 a REQ.DC-05100).
- Dados: categorias visíveis e agrupamentos ocultos, porém acessíveis (REQ.DC-05300). Separar obrigatórios e opcionais; obrigatório só com relação direta com a finalidade, e com o motivo dito (REQ.DC-05400, REQ.DC-05500). Permitir remover ou incluir opcionais (REQ.DC-05600).
- Avisar que novas operações de crédito, investimento e câmbio entram no compartilhamento (REQ.DC-05700).
- Prazo: campo preenchido por padrão e ao menos uma opção adicional (REQ.DC-05800 a REQ.DC-06000). Sem prazo: "Indeterminado" ou termo similar (REQ.DC-06100).
- Termos são opcionais; se houver: claros, **sem opt-in**, avisando que continuar é concordar (REQ.DC-06200 a REQ.DC-06400).
- Mostrar as próximas etapas (REQ.DC-06500) e usar os nomes das Tabelas de Dados (REQ.DC-06600).

### 2. Direcionamento
- Ordem de preferência (REQ.DC-06700): app da IT; loja de aplicativos, se o app não estiver instalado; navegador da IT ou loja; app da IT por hand-off; app por hand-off ou desktop da IT.
- Tela só informativa, sem ação do usuário (REQ.DC-06800, REQ.DC-07100), dizendo que está em andamento (REQ.DC-06900) e que é seguro (REQ.DC-07000).
- No celular, ir direto ao app, sem navegador intermediário (REQ.DC-07200).

### 3. Autenticação (IT)
- Mesmo padrão usado fora do Open Finance (REQ.DC-07400). Etapa extra ou método mais rigoroso para desincentivar é proibido (REQ.DC-07500).
- Validar titularidade (REQ.DC-07700). Se divergir: interromper sem exibir o resumo (REQ.DC-07800), explicar o motivo (REQ.DC-07900) e os procedimentos possíveis (REQ.DC-08000).

### 4. Confirmação (IT)
- Mostrar quem recebe, prazo e dados (REQ.DC-08100, REQ.DC-08110, REQ.DC-08120), somente o que foi escolhido na IR (REQ.DC-08300).
- Seleção de origem **só** para contas e cartões (REQ.DC-08700); as demais categorias não têm seleção (REQ.DC-08800). Com mais de uma origem, todas vêm pré-selecionadas, com opção de desmarcar, "mantendo no mínimo uma origem selecionada" (REQ.DC-08500).
- Não exibir de forma detalhada o nome dos agrupamentos nem informações da tabela de dados (REQ.DC-09100, REQ.DC-09200). Para os detalhamentos que a IT julgar necessários, "deve-se utilizar recursos de User Experience conforme padrões da instituição", por exemplo tooltips, mouseover ou link "Mostrar mais".
- **Uma única confirmação** (REQ.DC-09500).
- **Sem Termos e Condições, nem por link** (REQ.DC-09600).
- Permitir interromper (REQ.DC-09700), sem que essa opção seja mais proeminente que prosseguir (REQ.DC-09800). Cancelou: volta à IR (REQ.DC-09900).
- Conta conjunta: cada titular compartilha apenas a própria informação cadastral, sem depender dos demais (REQ.DC-11900).

### 5. Redirecionamento (IT)
Tela informativa, sem ação (REQ.DC-10100, REQ.DC-10500): em andamento, seguro e necessário para efetivar (REQ.DC-10200 a REQ.DC-10400). Direto ao app da IR (REQ.DC-10600), no mesmo ambiente do início (REQ.DC-10700).

### 6. Efetivação (IR)
Sucesso ou insucesso (REQ.DC-10800); caminho da área de gestão (REQ.DC-10810); aviso de que pode cancelar na IR e na IT (REQ.DC-10820); resumo com prazo, propósito e tipos de dados (REQ.DC-10900 a REQ.DC-11200); impacto do que não foi compartilhado (REQ.DC-11300).

## Hand-off (desktop para celular)
- A IT recebe o usuário com instruções e ferramentas para seguir no celular (REQ.DC-06840). QR Code dinâmico é recomendação (REC.DC-03300).
- Não há retorno automático ao desktop: a IT informa o resultado (REQ.DC-10110) e orienta voltar ao canal da IR (REQ.DC-10120).
- Esta é a jornada do 17º ciclo de monitoramento (ver `mudancas-v24-v26.md`).

## CIBA: PF e PJ lado a lado

| Tema | PF | PJ |
|---|---|---|
| Nº de transmissoras | quando houver seleção múltipla, até cinco; avançar exige ao menos uma (REQ.DC-05110 a REQ.DC-05130) | igual (mesmos requisitos) |
| Sem cadastro na IR | coleta CPF | não pode solicitar (REQ.DC-04210) |
| SMS na notificação | proibido (REQ.DC-06695) | proibido (REQ.DC-13800) |
| E-mail | **proibido** (REQ.DC-06695) | permitido, **sem deeplink** (REQ.DC-13900) |
| Prazo para a IT notificar | 20 segundos (REQ.DC-06710) | sócio único ou MEI: 20 s (REQ.DC-14100); demais: 60 s (REQ.DC-14200) |
| Prazo no fallback | 20 s do acionamento (REQ.DC-06711) | 20 s (REQ.DC-14110) ou 60 s (REQ.DC-14210) |
| Notificação enviada pela IR | sem SMS nem e-mail (REQ.DC-06810) | sem SMS (REQ.DC-14300); e-mail sem deeplink (REQ.DC-14400) |
| Titularidade | usuário (REQ.DC-07700) | CNPJ base (REQ.DC-14600 a REQ.DC-14800) |
| Prazo do usuário | 24 horas (REQ.DC-06640) | 24 horas (REQ.DC-15100) |

Comum às duas:
- Mesmos dados e mesmo prazo para todas as transmissoras da jornada (REQ.DC-05710, REQ.DC-05720, REQ.DC-06110, REQ.DC-06120), com aviso de que elas não trocam dados entre si (REQ.DC-05730).
- Tela **Conclusão da solicitação** na IR: orientar o acesso à área de gestão das transmissoras, data e hora limite, nome, logotipo e status inicial de cada uma, e alerta antes de sair (REQ.DC-06610 a REQ.DC-06680).
- IT: notificar ao menos uma vez (REQ.DC-06690). Conteúdo mínimo: nome da IR, que há pendência e como acessá-la (REQ.DC-06720). Deeplink da IT leva à **confirmação** (REQ.DC-06712 em PF, REQ.DC-14000 em PJ); deeplink enviado pela IR leva à **gestão** (REQ.DC-06781 em PF, REQ.DC-14500 em PJ).
- IT, dentro do app: indicador na home (REQ.DC-06730), alerta de alta prioridade logo após o login enquanto houver pendência (REQ.DC-06750), com botão para a **área de gestão** (REQ.DC-06760), que o usuário pode fechar sem cancelar (REQ.DC-06770).
- Efetivação acontece na IT (REQ.DC-11410 a REQ.DC-11460), sem estímulo a cancelar (REQ.DC-11420), informando sobre o carregamento dos dados em caso de sucesso (REQ.DC-11431 em PF, REQ.DC-15700 em PJ). Em PJ via CIBA, a IR também tem requisitos de efetivação: "Após a autenticação, exibir a tela de efetivação do compartilhamento" (REQ.DC-16300), com o nome da IT (REQ.DC-16400) e a data da conclusão (REQ.DC-16500).

Só PJ: na conclusão, dizer que os aprovadores são pessoas da própria empresa (REQ.DC-06683); na confirmação, exibir solicitante, aprovador, nome e CNPJ da empresa (REQ.DC-14900 a REQ.DC-15200); a IR notifica a conclusão, sem SMS e sem deeplink por e-mail (REQ.DC-15800 a REQ.DC-16200).

## Fallback CIBA
- Oferecer é opcional para a IR; se oferecer, os requisitos valem.
- Acionar quando: expirou o `request_uri` de 10 min, **OU** a IR identificou abandono, **OU** outra falha identificada pela IR (REQ.DC-07210).
- Pedido idêntico a um já pendente: exibir alerta (REQ.DC-07220) e informar a pendência na gestão (REQ.DC-07230).

## Múltiplos aprovadores (PJ)
- Usar as alçadas de movimentação de conta já vigentes; não criar alçadas próprias para dados (REQ.DC-11500 a REQ.DC-11800).
- Prazo dos aprovadores: **15 dias corridos** a partir da aprovação do consentimento (REQ.DC-12300, REQ.DC-17800). Expirou: novo pedido só para o que não foi aprovado (REQ.DC-12400).
- Atuação assíncrona (REQ.DC-16600), notificação ao menos uma vez (REQ.DC-16700). Lembrete após 7 dias é recomendação (REC.DC-03900).
- Tela do aprovador: IR, prazo, dados da alçada dele pré-selecionados e desmarcáveis, mínimo um, solicitante, aprovador, empresa (REQ.DC-16800 a REQ.DC-18000).
- Dados adicionais atualizam em até 5 minutos (REQ.DC-18200).
- Consentimento já nasce ativo com pendência de dados (REQ.DC-18800); os dados aprovados já podem ser usados (REQ.DC-19100).
- Após 15 dias, ou quando tudo for concluído, notificar o solicitante (REQ.DC-19400).

Não confunda: 24 horas é o prazo do **consentimento** CIBA; 15 dias corridos é o prazo dos **aprovadores dos dados**.

## Casos de erro
Toda mensagem deve cobrir o que houve, a causa, a orientação e a ação possível. Se a IT tiver parte dos dados, "deve permitir que o usuário conclua a confirmação do compartilhamento e seja redirecionado para a Receptora, disponibilizando todos os dados disponíveis", e "não deverá orientar o usuário sobre seguir ou não com o compartilhamento dos dados". Se não tiver nenhum, "poderá enviar mensagem ao usuário e orientá-lo a voltar à Receptora ou seguir com a jornada mesmo sem nenhum dado". Detalhes nas páginas de erro PF e PJ.
