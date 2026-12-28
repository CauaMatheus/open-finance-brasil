---
id: "941818299"
titulo: "Organizações consumidoras de dados e serviços (receptoras/iniciadoras)"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/941818299/Organiza+es+consumidoras+de+dados+e+servi+os+receptoras+iniciadoras"
atualizado: "2025-05-03"
versao_pagina: 1
caminho: "Diretrizes Técnicas e Operacionais > Guia de Operação do Diretório Central."
historico: false
---

# Organizações consumidoras de dados e serviços (receptoras/iniciadoras)

Organizações que desejarem atuar como recebedoras de dados deverão publicar suas declarações de software para realizar o Dynamic Client Registration (DCR), ou registro dinâmico do cliente nos servidores de autorização dos provedores, e ter acessos aos dados e recursos das organizações provedoras de dados de acordo com o escopo de seu papel regulatório.

Para a declaração de software, é necessário que a organização adicione um certificado de transporte (BRCAC) emitido por Autoridades Certificadoras reconhecidas pela cadeia ICP Brasil. O diretório irá validar que o certificado possui UID em seu subject igual ao UID da declaração do software no caso do BRCAC.  É possível executar essa consulta avaliando se o UID do subject é igual ao UID apresentado no diretório, que pode ser obtido utilizando a ferramenta openssl com o seguinte commando: openssl x509 -in brcac.pem -noout -subject .

No ambiente sandbox, é possível a geração de certificados de transporte emitidos pelo próprio Diretório para uso exclusivo neste ambiente.

Após a criação da declaração de software, a organização deverá obter um software statement assertion (SSA). Uma Software Statements Assertion (SSA) é um JWT assinado do diretório que contém todas as informações sobre um aplicativo que existe em um determinado momento no diretório. Inclui a localização de todas as chaves públicas vinculadas a esta declaração de software e todos os outros metadados de que um banco precisa para validar a legitimidade do aplicativo.

A entrada em produção de instituições consumidora de dados e serviços só deverá ocorrer após a obtenção de certificação de segurança RP e a realização das devidas integrações com ferramentas do perímetro central. Instituições que atuarem na modalidade de iniciadoras de pagamento deverão realizar o processo de *onboarding* de ITPs.

[Clique para conferir o passo a passo para criar uma declaração de software](etapas-operacionais/organizacoes-consumidoras-de-dados-e-servicos/12.-criando-um-software-statements.md)

[Clique para conferir o passo a passo para vinculação do papel regulatório na declaração de software](etapas-operacionais/organizacoes-consumidoras-de-dados-e-servicos/13.-criando-uma-nova-reivindicacao-de-autoridade-de-software.md)

[Clique para conferir o passo a passo para registro de certificado de transporte    da declaração de software](etapas-operacionais/certificado-de-assinatura/08.-carregando-certificados-emitidos-por-autoridade-de-certificacao-em.md)

[Clique para conferir o passo a passo para obter o](etapas-operacionais/organizacoes-consumidoras-de-dados-e-servicos/14.-obtendo-um-software-statements-assertion.md) [*software statement assertition* (SSA)](https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/134283488/15.+Obtendo+um+Software+Statements+Assertion)

[Clique para conferir o passo a passo para emissão de certificados no Diretório para uso exclusivo do ambiente sandbox](etapas-operacionais/certificado-de-assinatura/07.-criando-certificados-de-transporte-e-assinatura-em-sandbox.md)

[Clique para conferir as regras e obrigações das instituições participantes do Open Finance Brasil](regras-e-obrigacoes-das-instituicoes-participantes-do-open-finance-bra.md)

---
