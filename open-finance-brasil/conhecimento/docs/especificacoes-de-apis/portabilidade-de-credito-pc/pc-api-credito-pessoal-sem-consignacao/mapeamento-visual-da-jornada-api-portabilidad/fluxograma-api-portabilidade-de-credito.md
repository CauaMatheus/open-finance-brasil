---
id: "2030141654"
titulo: "Fluxograma - API Portabilidade de Crédito"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/2030141654/Fluxograma+-+API+Portabilidade+de+Cr+dito"
atualizado: "2026-08-06"
versao_pagina: 3
caminho: "Especificações de APIs > Portabilidade de Crédito - PC > [PC] API - Crédito Pessoal sem Consignação > Mapeamento Visual da Jornada - API Portabilidade de Crédito"
historico: false
---

# Fluxograma - API Portabilidade de Crédito

## Fluxograma do processo de Portabilidade de Crédito no Open Finance

![image-20250831-004633.png](../../../../../assets/2030141654/image-20250831-004633.png)

## Etapas

1. Contrato de crédito celebrado entre o Cliente e a IF Credora Original;
2. Cliente solicita a portabilidade de crédito junto a IF Proponente via Open Finance;
3. IF Proponente envia solicitação da proposta via API Padronizada;
4. Inicia-se o período da contraproposta, onde a IF Credora tem até 3 dias úteis para enviar uma proposta ao cliente;
5. Dentro do período de 3 dias úteis a IF Credora deverá informar a retenção do cliente ou informar o saldo devedor com os dados para o TED, via API padronizada;
6. IF Proponente deverá efetivar a liquidação do contrato via TED na data do recebimento das informações;
7. Em até 2 dias úteis a IF Credora deverá confirmar o recebimento da TED e enviar a documentação atestando a efetivação da Portabilidade.
