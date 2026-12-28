---
id: "2219267732"
titulo: "v.26.00.00 Gestão de Transações Temporizadas"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219267732/v.26.00.00+Gest+o+de+Transa+es+Temporizadas"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Variações da jornada de Pagamentos > v.26.00.00 Transações Temporizadas"
historico: false
---

# v.26.00.00 Gestão de Transações Temporizadas

Esta página reúne os requisitos e recomendações para gestão das **transações que exigem análise adicional por parte da Instituição Detentora de Conta (ID**).

---

# Gestão na ITP

Esta seção reúne os requisitos e recomendações para gestão de Transações Temporizadas na Instituição Iniciadora de Transação de Pagamento (ITP).

![image-20260624-170631.png](../../../../../../assets/2219267732/image-20260624-170631.png)

---

## Gestão das transações na ITP

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

Ex.: (Autorização) Ativa, (Pix) Concluído/Enviado, (Pix) Não concluído/Não enviado, Cancelado, Pendente, Em processamento, Em análise, Expirado, Rejeitado/Negado etc.

![image-20260624-170657.png](../../../../../../assets/2219267732/image-20260624-170657.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-15500` Informar claramente ao usuário que a solicitação está sujeita a um tempo adicional de análise pela ID antes da sua efetivação.

- content.emoticon.white-check-mark `REQ.PG-15600` Enquanto estiver em análise, permitir que o usuário cancele a solicitação.

![image-20260624-170039.png](../../../../../../assets/2219267732/image-20260624-170039.png)

- (seleção) `REQ.PG-15700` Se após análise, a solicitação for negada pela Detentora selecionada, indicar ao usuário, quando aplicável, outra Detentora e/ou forma de iniciação de pagamento.

![image-20260624-170337.png](../../../../../../assets/2219267732/image-20260624-170337.png)

---

# Gestão na ID

Esta seção reúne os requisitos e recomendações para gestão de Transações Temporizadas na Instituição Detentora de Conta (ID).

![image-20260422-193419.png](../../../../../../assets/2219267732/image-20260422-193419.png)

## Gestão das transações na ID

## Requisitos - ID

**Cenário: Histórico dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08700` Permitir a consulta ao histórico de pagamentos e seus respectivos status.

Ex.: (Autorização) Ativa, (Pix) Concluído/Enviado, (Pix) Não concluído/Não enviado, Cancelado, Pendente, Em análise, Expirado, Rejeitado etc.

![image-20260624-170815.png](../../../../../../assets/2219267732/image-20260624-170815.png)

**Cenário: Comprovante dos pagamentos**

- content.emoticon.white-check-mark `REQ.PG-08800` Para o comprovante de cada pagamento, além das informações descritas neste cenário, exibir quaisquer outras informações exigidas pelo arranjo de pagamento para comprovante de pagamento.

- content.emoticon.white-check-mark `REQ.PG-15500` Informar claramente ao usuário que a solicitação está sujeita a um tempo adicional de análise pela ID antes da sua efetivação.

- content.emoticon.white-check-mark `REQ.PG-15600` Enquanto estiver em análise, permitir que o usuário cancele a solicitação.

![image-20260624-171318.png](../../../../../../assets/2219267732/image-20260624-171318.png)
