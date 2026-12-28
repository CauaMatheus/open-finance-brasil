---
id: "17368427"
titulo: "Informações Gerais - [DA] Canais de Atendimento - v1.0.2"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17368427/Informa+es+Gerais+-+DA+Canais+de+Atendimento+-+v1.0.2"
atualizado: "2023-12-06"
versao_pagina: 3
caminho: "Especificações de APIs > Dados Abertos - DA > [DA] API - Canais de Atendimento > Histórico de Especificações - [DA] Canais de Atendimento > v1.0.2 - [DA] Canais de Atendimento"
historico: true
---

# Informações Gerais - [DA] Canais de Atendimento - v1.0.2

## **Dependências próprias** : (*GET* /channels/v1/branches)

Obtém a lista de dependências próprias da instituição financeira.

Dependência própria é o espaço físico destinado ao atendimento ao público.

### Visão de alto nível das estruturas de dados

![TLD_Branches_v1-e38ebd74.png](../../../../assets/17368301/tld_branches_v1-e38ebd74-5602c5.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/branches.csv)

## **Canais de atendimento eletrônico** : *(GET* /channels/v1/electronic-channels)

Obtém a lista de canais eletrônicos próprios da instituição financeira.

Esse *endpoint* retorna os possíveis canais de atendimento eletrônico, bem como suas informações, serviços prestados e formas de acesso.

### Visão de alto nível das estruturas de dados

![TLD_ElectronicChannels_v1-e494dd91.png](../../../../assets/17368301/tld_electronicchannels_v1-e494dd91-e7a80d.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/electronic_channels.csv)

## **Canais de atendimento telefônico** : (*GET* /channels/v1/phone-channels)

Obtém a lista de canais telefônicos próprios da instituição financeira.

Esse *endpoint* retorna os possíveis canais de atendimento telefônico bem como suas informações, serviços prestados e formas de acesso.

### Visão de alto nível das estruturas de dados

![TLD_PhoneChannels_v1-c35539ed.png](../../../../assets/17368301/tld_phonechannels_v1-c35539ed-11a97b.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/phone_channels.csv)

## **Correspondentes Bancários** : (*GET* /channels/v1/banking-agents)

Obtém a lista de Correspondentes bancários.

### Visão de alto nível das estruturas de dados

![TLD_Banking_Agents_v1-43e08403.png](../../../../assets/17368301/tld_banking_agents_v1-43e08403-8eded2.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/banking_agents.csv)

## **Terminais de autoatendimento compartilhados** : (*GET* /channels/v1/shared-automated-teller-machines)

Obtém a lista de terminais compartilhados de autoatendimento da instituição financeira.

### Visão de alto nível das estruturas de dados

![TLD_Shared_Automated_Teller_Machines_v1-8ce1084b.png](../../../../assets/17368301/tld_shared_automated_teller_machines_v1-8ce1084b-958db4.png)

### Dicionário de dados

[Fazer download do dicionário de dados](https://openbanking-brasil.github.io/openapi/dictionary/automated_teller_machines.csv)
