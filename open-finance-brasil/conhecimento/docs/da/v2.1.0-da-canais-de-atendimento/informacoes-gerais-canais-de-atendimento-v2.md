---
id: "1719042065"
titulo: "Informações Gerais - Canais de Atendimento - v2.1.0"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/1719042065/Informa+es+Gerais+-+Canais+de+Atendimento+-+v2.1.0"
atualizado: "2026-04-17"
versao_pagina: 1
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Canais de Atendimento > v2.1.0 - [DA] Canais de Atendimento"
historico: false
---

# Informações Gerais - Canais de Atendimento - v2.1.0

## **Prefixo:**

- Prefixo dos endpoints: /channels/v2

## **Dependências próprias** : (*GET* /channels/v2/branches)

Obtém a lista de dependências próprias da instituição financeira.

Dependência própria é o espaço físico destinado ao atendimento ao público.

### Visão de alto nível das estruturas de dados

![TLD_Branches_v1-e38ebd74.png](../../../assets/17368301/tld_branches_v1-e38ebd74-5602c5.png)

### Orientações de preenchimento​

Campo: data/identification/checkDigit​

- Em caso de ausência do dígito no campo `checkDigit`, o preenchimento deverá ser realizado com o valor zero (0).

## **Canais de atendimento eletrônico** : *(GET* /channels/v2/electronic-channels)

Obtém a lista de canais eletrônicos próprios da instituição financeira.

Esse *endpoint* retorna os possíveis canais de atendimento eletrônico, bem como suas informações, serviços prestados e formas de acesso.

### Visão de alto nível das estruturas de dados

![TLD_ElectronicChannels_v1-e494dd91.png](../../../assets/17368301/tld_electronicchannels_v1-e494dd91-e7a80d.png)

## **Canais de atendimento telefônico** : (*GET* /channels/v2/phone-channels)

Obtém a lista de canais telefônicos próprios da instituição financeira.

Esse *endpoint* retorna os possíveis canais de atendimento telefônico bem como suas informações, serviços prestados e formas de acesso.

### Visão de alto nível das estruturas de dados

![TLD_PhoneChannels_v1-c35539ed.png](../../../assets/17368301/tld_phonechannels_v1-c35539ed-11a97b.png)

## **Correspondentes Bancários** : (*GET* /channels/v2/banking-agents)

Obtém a lista de Correspondentes bancários.

### Visão de alto nível das estruturas de dados

![TLD_Banking_Agents_v1-43e08403.png](../../../assets/17368301/tld_banking_agents_v1-43e08403-8eded2.png)

## **Terminais de autoatendimento compartilhados** : (*GET* /channels/v2/shared-automated-teller-machines)

Obtém a lista de terminais compartilhados de autoatendimento da instituição financeira.

### Visão de alto nível das estruturas de dados

![TLD_Shared_Automated_Teller_Machines_v1-8ce1084b.png](../../../assets/17368301/tld_shared_automated_teller_machines_v1-8ce1084b-958db4.png)
