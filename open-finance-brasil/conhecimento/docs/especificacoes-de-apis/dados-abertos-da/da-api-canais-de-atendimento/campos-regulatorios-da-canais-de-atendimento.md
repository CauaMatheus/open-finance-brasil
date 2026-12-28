---
id: "223773060"
titulo: "Campos regulatórios - [DA] Canais de Atendimento"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/223773060/Campos+regulat+rios+-+DA+Canais+de+Atendimento"
atualizado: "2023-12-06"
versao_pagina: 2
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Canais de Atendimento"
historico: false
---

# Campos regulatórios - [DA] Canais de Atendimento

## **Campos obrigatórios segundo a regulação**

Os campos listados abaixo são obrigatórios por regulação de acordo com o Banco Central.

- Além disso, ao longo da especificação, o atributo x-regulatory-required indica a obrigatoriedade regulatória de cada campo dentro dos objetos. Para mais informações sobre preenchimento dos campos e relação com a obrigatoriedade técnica, consulte a página "Obrigatoriedade de campos" na seção "Padrões".

| **endpoint** | **Campo** | **Regulação** |
|---|---|---|
| /banking-agents | /data[]/participant/brand​​ | IN n° 371 |
| /banking-agents | /data[]/participant/name​​ | IN n° 371 |
| /banking-agents | /data[]/participant/cnpjNumber​​ | IN n° 371 |
| /banking-agents | /data[]/participant/urlComplementaryList​​ | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/identification/corporationName | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/identification/groupName | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/identification/isUnderestablishment | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/locations[]/postalAddress/address​​ | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/locations[]/postalAddress/districtName | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/locations[]/postalAddress/townName | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/locations[]/postalAddress/countrySubDivision | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/locations[]/postalAddress/postalCode | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/services[]/name | IN n° 371 |
| /banking-agents | /data[]/bankingAgents[]/services[]/code | IN n° 371 |
| /branches | /data[]/identification/type | IN n° 371 |
| /branches | /data[]/identification/code | IN n° 371 |
| /branches | /data[]/identification/checkDigit | IN n° 371 |
| /branches | /data[]/identification/name | IN n° 371 |
| /branches | /data[]/postalAddresses/address | IN n° 371 |
| /branches | /data[]/postalAddresses/districtName | IN n° 371 |
| /branches | /data[]/postalAddresses/townName | IN n° 371 |
| /branches | /data[]/postalAddresses/countrySubDivision | IN n° 371 |
| /branches | /data[]/postalAddresses/postalCode | IN n° 371 |
| /branches | /data[]/services[]/name | IN n° 371 |
| /branches | /data[]/services[]/code | IN n° 371 |
| /branches | /data[]/participant/brand​​ | IN n° 371 |
| /branches | /data[]/participant/name​​ | IN n° 371 |
| /branches | /data[]/participant/cnpjNumber​​ | IN n° 371 |
| /branches | /data[]/participant/urlComplementaryList​​ | IN n° 371 |
| /electronic-channels | /data[]/participant/brand​​ | IN n° 371 |
| /electronic-channels | /data[]/participant/name​​ | IN n° 371 |
| /electronic-channels | /data[]/participant/cnpjNumber​​ | IN n° 371 |
| /electronic-channels | /data[]/participant/urlComplementaryList​​ | IN n° 371 |
| /electronic-channels | /data[]/identification/type | IN n° 371 |
| /electronic-channels | /data[]/identification/urls[] | IN n° 371 |
| /electronic-channels | /data[]/services[]/name | IN n° 371 |
| /electronic-channels | /data[]/services[]/code | IN n° 371 |
| /phone-channels | /data[]/participant/brand​​ | IN n° 371 |
| /phone-channels | /data[]/participant/name​​ | IN n° 371 |
| /phone-channels | /data[]/participant/cnpjNumber​​ | IN n° 371 |
| /phone-channels | /data[]/participant/urlComplementaryList​​ | IN n° 371 |
| /phone-channels | /data[]/identification/type | IN n° 371 |
| /phone-channels | /data[]/identification/phones[]/countryCallingCode | IN n° 371 |
| /phone-channels | /data[]/identification/phones[]/areaCode | IN n° 371 |
| /phone-channels | /data[]/identification/phones[]/number | IN n° 371 |
| /phone-channels | /data[]/services[]/name | IN n° 371 |
| /phone-channels | /data[]/services[]/code | IN n° 371 |
