---
id: "136937703"
titulo: "Validação de erros no funil do consentimento - v3.0.0-beta.1 - Pagamentos"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/136937703/Valida+o+de+erros+no+funil+do+consentimento+-+v3.0.0-beta.1+-+Pagamentos"
atualizado: "2023-07-05"
versao_pagina: 1
caminho: "Especificações de APIs > Serviços - SV > [SV] Iniciação de Pagamentos > [SV] API - Pagamentos > Histórico de Especificações - Pagamentos > v3.0.0-beta.1 - Pagamentos > Informações Gerais - Pagamentos - v3.0.0-beta.1"
historico: true
---

# Validação de erros no funil do consentimento - v3.0.0-beta.1 - Pagamentos

Na tabela abaixo, é possível observar quais são os possíveis retornos do campo rejectionReason podem ser enviados em cada etapa envolvida com o consentimento, no fluxo de pagamentos:

| **Etapas do funil do consentimento** | **Code** |
|---|---|
| (5) Início da autenticação | FALHA_INFRAESTRUTURA<br>TEMPO_EXPIRADO_AUTORIZAÇAO |
| (6) Conclusão da autenticação | FALHA_INFRAESTRUTURA<br>TEMPO_EXPIRADO_AUTORIZAÇAO<br>REJEITADO_USUARIO |
| (7) Autorização do cliente | FALHA_INFRAESTRUTURA<br>CONTAS_ORIGEM_DESTINO_IGUAIS<br>CONTA_SALARIO<br>SALDO_INSUFICIENTE<br>VALOR_ACIMA_LIMITE<br>QRCODE_INVALIDO |
| (8) *Authorisation code* emitido | FALHA_INFRAESTRUTURA<br>TEMPO_EXPIRADO_CONSUMO |
