---
id: "2219267267"
titulo: "v.26.00.00 Transações Temporizadas via JSR"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2219267267/v.26.00.00+Transa+es+Temporizadas+via+JSR"
atualizado: "2026-10-29"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > v.26.00.00 Guia de Experiência do Usuário > v.26.00.00 Pagamentos > v.26.00.00 Variações da jornada de Pagamentos > v.26.00.00 Transações Temporizadas"
historico: false
---

# v.26.00.00 Transações Temporizadas via JSR

Esta página reúne os requisitos e recomendações aplicáveis à jornada de pagamento sem redirecionamento via Open Finance em que a Instituição Detentora de Conta (ID) necessita realizar uma análise mais profunda (temporização) para garantir a efetivação da solicitação.

## Etapas da jornada

3. Efetivação

**Nota**

Além dos requisitos e recomendações previstos nesta página, aplicam-se a esta jornada aqueles descritos em:

- [Pix via JSR](../../v.26.00.00-pix/v.26.00.00-pix-via-jsr.md);
- [Pix com vencimento através de QR Code dinâmico via JSR](../../v.26.00.00-pix-com-vencimento-atraves-de-qr-c/v.26.00.00-pix-com-vencimento-atraves-de-qr-code-dinamico-via-jsr.md);
- [Pix Agendado via JSR](../../v.26.00.00-pix-agendado/v.26.00.00-pix-agendado-via-jsr.md);
- [Pix Automático via JSR](../../v.26.00.00-pix-automatico/v.26.00.00-pix-automatico-via-jsr.md);
- [Pix Saque e e Pix Troco via JSR](../../v.26.00.00-pix-saque-e-pix-troco/v.26.00.00-pix-saque-e-pix-troco-via-jsr.md);
- Regulamentação e documentos do arranjo de pagamento vigentes.

Em caso de conflito, prevalecem os requisitos e recomendações desta página.

---

# Etapa 3: Efetivação

**▸ Resumo**

Nesta etapa, a ITP deve:

- Informar o usuário sobre a necessidade de análise adicional da solicitação pela ID.

## Requisitos - ITP

**Cenário: Efetivação da solicitação de pagamento em análise**

- content.emoticon.white-check-mark `REQ.PG-15500` Informar claramente ao usuário que a solicitação está sujeita a um tempo adicional de análise pela ID antes da sua efetivação.

- content.emoticon.white-check-mark `REQ.PG-15600` Enquanto estiver em análise, permitir que o usuário cancele a solicitação.

![image-20260624-164722.png](../../../../../../assets/2219267267/image-20260624-164722.png)

## Recomendações - ITP

**Cenário: Efetivação da solicitação de pagamento em análise**

- content.emoticon.bulb `REC.PG-04700` Exibir, quando disponível, o tempo máximo para análise adicional definido pela ID.

![image-20251124-185801.png](../../../../../../assets/2219267267/image-20251124-185801.png)

---
