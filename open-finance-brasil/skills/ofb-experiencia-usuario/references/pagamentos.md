# Jornada: pagamentos

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Guia de UX v26.00.00 (sem alteração de conteúdo de pagamentos entre v25 e v26, segundo o changelog).
G = `conhecimento/docs/ux/v.26.00.00-pagamentos/`

ITP = Iniciadora, ID = Detentora.

## Que página abrir

| Produto | Pasta | Páginas |
|---|---|---|
| Pix | `conhecimento/docs/ux/v.26.00.00-pix/` | hybrid flow, JSR, gestão, notificações, erros |
| QR Code dinâmico com vencimento | `conhecimento/docs/ux/v.26.00.00-pix-com-vencimento-at/` | idem |
| Pix Agendado | `conhecimento/docs/ux/v.26.00.00-pix-agendado/` | idem |
| Pix Automático | `conhecimento/docs/ux/v.26.00.00-pix-automatico/` | idem |
| Pix Saque e Pix Troco | `conhecimento/docs/ux/v.26.00.00-pix-saque-e-pix-troco/` | idem |
| Transferências Inteligentes | `conhecimento/docs/ux/v.26.00.00-transferencias-inteli/` | hybrid flow, gestão, notificações, erros (**sem JSR**) |
| Hand-off, CIBA, múltiplos aprovadores, temporizadas, Jornada Otimizada | `conhecimento/docs/ux/v.26.00.00-variacoes-da-jornada/` | por variação |

## Prazos que a tela deve informar

| Jornada | Prazo para confirmar na ID | Fonte |
|---|---|---|
| Pix, Pix Agendado, QR Code com vencimento, Pix Saque e Pix Troco | até 5 minutos | REQ.PG-03500 |
| Pix Automático e Transferências Inteligentes | até 60 minutos | REQ.PG-03401 |
| CIBA com conta salva | até 5 minutos | REQ.PG-12300 |
| Hand-off | conforme o tipo de transação | REQ.PG-03402 |
| Vinculação de conta (JSR) | até 15 minutos | REQ.VC-02700 |

## Requisitos por etapa (hybrid flow)

Nem todo ID está na página hybrid flow de todos os produtos: cada regra vale nas páginas que trazem o ID citado.

**1. Solicitação (ITP)**: não desqualificar outros arranjos (REQ.PG-00100); mencionar Open Finance (REQ.PG-00200); busca e seleção da ID por marca, uma vez cada (REQ.PG-00300 a REQ.PG-00700); tarifa da ITP, se houver (REQ.PG-01100); nome e CPF mascarado ou CNPJ do recebedor (REQ.PG-01800); nome da ITP (REQ.PG-02000); aviso de que depende de saldo e limite (REQ.PG-02100); termos, se houver, sem opt-in (REQ.PG-02200 a REQ.PG-02400); aviso do direcionamento (REQ.PG-02500).

**2. Direcionamento (ITP)**: regras por dispositivo e tipo de ID (*app-only*, *app+browser*, *browser-only*) em REQ.PG-02700 a REQ.PG-03100; tela informativa, em andamento, segura (REQ.PG-03200 a REQ.PG-03400); sem navegador intermediário no celular (REQ.PG-03600).

**3. Autenticação e confirmação (ID)**:
- Autenticação igual à de fora do Open Finance, sem etapas adicionais (REQ.PG-03700, REQ.PG-03900).
- Múltiplas contas: permitir troca, listar as aptas e indicar as inaptas com o motivo (REQ.PG-04100 a REQ.PG-04300); sem conta válida, não prossegue (REQ.PG-04400).
- Exibir valor, conta, recebedor, data, forma e tarifa da ID (REQ.PG-04700 a REQ.PG-05300).
- **Sem oferta de crédito**, exceto limite já contratado (REQ.PG-05400).
- Uma única confirmação (REQ.PG-05600); método adicional só se for o padrão da casa (REQ.PG-05700).
- **Sem Termos e Condições** (REQ.PG-05800).
- Interromper é possível e não pode ser mais proeminente (REQ.PG-05900, REQ.PG-06000); cancelou: redirecionar para a ITP (REQ.PG-06100); voltou à etapa anterior e não é possível exibir a tela imediatamente anterior: redirecionar para a ITP (REQ.PG-06200).

**4. Redirecionamento (ID)**: REQ.PG-06300 a REQ.PG-06800.

**5. Efetivação (ITP)**: data e hora da liquidação em horário de Brasília (REQ.PG-07000), Id (REQ.PG-07100), valor, pagador, recebedor, forma, tarifa e nome da ITP (REQ.PG-07200 a REQ.PG-07800).

**JSR**: selecionar uma ID já vinculada no dispositivo (REQ.PG-00201, REQ.PG-00202) e confirmar com as credenciais criadas na vinculação (REQ.PG-05899).

## Particularidades por produto

**Pix Agendado**
- Único: até 24 meses (REQ.PG-01203). Recorrente: até 60 recorrências em até 24 meses (REQ.PG-01205).
- Data final e número de recorrências se excluem: definir um trava ou calcula o outro (REQ.PG-01206, REQ.PG-01207).
- Texto da recorrência segue padrão, por exemplo "Mensal, todo dia {número}, até {dd/mm/aa}." (REQ.PG-01210, REQ.PG-01211).
- Avisar sobre datas inexistentes, como dias 29, 30 e 31 (REQ.PG-01202).
- Cancelar um pagamento não cancela os futuros (REQ.PG-08912).
- Conta do recebedor encerrada: notificar o motivo (REQ.PG-09001).
- A v24 retirou da página de erros do Agendado o REQ.PG-09800 (saldo) e o REQ.PG-09900 (limite). Na v26, o REQ.PG-10600 dessa página ainda cita "saldo insuficiente" entre os erros na confirmação da solicitação.

**Pix Automático**
- Onboarding obrigatório no primeiro acesso (REQ.PG-00701 a REQ.PG-00707).
- Valor variável: usuário define valor máximo por pagamento, "podendo inclusive ser um valor indeterminado" (REQ.PG-01001), nunca abaixo do mínimo do recebedor (REQ.PG-01002). Pagamento acima do máximo não é efetivado (REQ.PG-01003). O pagamento inicial avulso não está sujeito ao máximo (REQ.PG-01004).
- Mostrar CNPJ e Nome Fantasia (REQ.PG-01007) e periodicidade Semanal, Mensal, Trimestral, Semestral ou Anual (REQ.PG-01010). **Não** mostrar agência, conta e instituição do recebedor (REQ.PG-01401, REQ.PG-05201).
- Retentativas e juros/multa: informar (REQ.PG-02101, REQ.PG-02102).
- Novo valor máximo só vale para pagamentos ainda não agendados (REQ.PG-08905).
- Limite de crédito e notificações ativados por padrão, desativáveis (REQ.PG-08915, REQ.PG-08916).

**QR Code dinâmico com vencimento**
- Dados do QR não podem ser alterados, exceto valor (se o recebedor permitir), data pretendida e campo de informações ao pagador (REQ.PG-01901).
- QR que não aceita pagamento vencido: explicar (REQ.PG-09201). Recebedor com restrição por fraude: mensagem específica (REQ.PG-09202).

**Pix Saque e Pix Troco**
- Informar possível tarifa da ID e onde consultá-la (REQ.PG-02110, REQ.PG-02120, REQ.PG-07301, REQ.PG-07302).
- Não funciona em conta com múltiplas aprovações: informar (REQ.PG-10201 na ID, REQ.PG-10703 na ITP).

**Transferências Inteligentes**
- Só contas de mesma titularidade (REQ.PG-00803).
- Gatilhos claros (REQ.PG-00801); avisar que transferências sem a presença do usuário são automáticas (REQ.PG-00802).
- Limites por transferência, por autorização e por período, podendo combinar (REQ.PG-00804 a REQ.PG-00806). Os limites da ID prevalecem (REQ.PG-00807).
- A ID não deixa alterar parâmetros definidos na ITP (REQ.PG-05801).
- Limite e saldo, em duas páginas da v26.00.00 (29/10/2026). Página da jornada: se os limites definidos na ITP forem superiores aos da conta na ID, exibir mensagem de que a efetivação "estará condicionada ao ajuste dos limites" (REQ.PG-04604); se houver valor fixo e saldo insuficiente na confirmação, mensagem de que estará "condicionada à recomposição do saldo" (REQ.PG-04605). Página de erros: informar se o valor ultrapassar o limite transacional disponível "e impedir a confirmação da solicitação" (REQ.PG-09900). A base não diz qual prevalece.
- Jornada Otimizada (compartilhar saldo e limite): opcional, **desabilitada por padrão**, e o usuário avança sem aceitar (REQ.PG-02501 a REQ.PG-02503). Cancelar a autorização cancela o compartilhamento (REQ.PG-08911).

**CIBA com conta salva**
- Só se ambas as instituições suportarem (REQ.PG-11600). Oferecer "lembrar" a instituição (REQ.PG-11700).
- Orientar a não fechar o checkout (REQ.PG-12400).
- A ID notifica pelo "canal eletrônico padrão da instituição. Ex.: SMS, push, e-mail etc." (REQ.PG-12500). No CIBA de dados PF, SMS e e-mail são proibidos (REQ.DC-06695); em PJ, o SMS é proibido e o e-mail não usa deeplink (REQ.DC-13800, REQ.DC-13900).
- Gestão em "Minhas contas salvas" (REQ.PG-13000 a REQ.PG-13600).

**Múltiplos aprovadores**: poderes vigentes (REQ.PG-13700), prazo conforme o tipo de transação (REQ.PG-14000), aprovação assíncrona (REQ.PG-14400), notificar aprovadores imediatamente (REQ.PG-15400) e solicitante ao final (REQ.PG-15300).

**Transações temporizadas**: informar que há análise adicional pela ID (REQ.PG-15500), permitir cancelar durante a análise (REQ.PG-15600) e, se negada, indicar alternativa quando aplicável (REQ.PG-15700). Exibir o tempo máximo de análise é recomendação (REC.PG-04700).

## Gestão e status
- Gestão obrigatória para Pix Agendado, Pix Automático e Transferências Inteligentes (REQ.PG-08300).
- ITP: consulta, alteração e cancelamento conforme a página do produto (REQ.PG-08603, REQ.PG-08604).
- Sempre exibir "Não concluído/a" e "Concluído/a ou Ativo/a" (REQ.PG-08702). "Em processamento" segue a matriz (REQ.PG-08701). Múltiplos aprovadores: "Aguardando aprovação" (REQ.PG-08703). A ID **não** exibe "Solicitado/a" (REQ.PG-08704).

| `status` do pagamento | Rótulo (consentimento `CONSUMED`) |
|---|---|
| RCVD | Solicitado |
| SCHD | Agendado |
| PDNG | Pendente |
| ACCP, ACPD | Em Processamento |
| RJCT | Rejeitado pelo usuário ou detentor |
| ACSC | Concluído |
| CANC | Cancelado |

Consentimento `PARTIALLY ACCEPTED`: aguardando múltiplas alçadas. A matriz completa, inclusive para `AUTHORISED`, está em `conhecimento/docs/ux/v.26.00.00-pix/v.26.00.00-gestao-de-pix.md`.

ID notifica sucesso e insucesso, com o motivo (REQ.PG-09000).

## Erros e mensagens (exemplos do Guia, página de erros de Pix)

| Requisito | Situação | Mensagem de exemplo |
|---|---|---|
| REQ.PG-09200 | QR inválido; impedir confirmação | "QR Code inválido. O QR Code informado é inválido ou não pôde ser lido corretamente." |
| REQ.PG-09700 | conta indisponível; desabilitar seleção | "Conta indisponível." |
| REQ.PG-09800 | sem saldo nem limite; impedir | "Saldo insuficiente! ..." |
| REQ.PG-09900 | acima do limite; impedir | "Limite excedido. Ajuste o valor da transação e tente novamente." |
| REQ.PG-10000 | valor difere do da ITP; impedir | "Valor divergente. ..." |
| REQ.PG-10100 | prazo expirado | "Sessão expirada. A solicitação não foi realizada pois o tempo expirou. Tente novamente." |
| REQ.PG-10200 | PJ sem poderes; impedir | "Você não tem autorização para concluir essa ação. ..." |
| REQ.PG-10500 | prazo da ITP expirou | "Falha na solicitação. ..." |
| REQ.PG-10700 | resultado incerto | "Sistema indisponível. Verifique na sua instituição se a solicitação foi concluída. ..." |

Com erro na confirmação, a ID devolve o usuário à ITP (REQ.PG-10600).
