---
id: "17377445"
titulo: "Tipos de Dados Comuns"
url: "https://openfinancebrasil.atlassian.net/wiki/spaces/OF/pages/17377445/Tipos+de+Dados+Comuns"
atualizado: "2025-09-25"
versao_pagina: 5
caminho: "Especificações de APIs > Padrões"
historico: false
---

# Tipos de Dados Comuns

### Propriedades

| Tipo | Descrição | Exemplos válidos |
|---|---|---|
| AmountString | - Uma *string* que representa um valor monetário.<br>- Um número positivo, zero ou negativo.<br>- Sem o símbolo da moeda.<br>- Com pelo menos 1 e no máximo 16 dígitos antes do ponto decimal.<br>- Com no mínimo 2 dígitos (mais dígitos são permitidos, porém não obrigatórios).<br>- Sem formatação adicional. Ex: Separador de milhar. | "1.37"<br>"54.85"<br>"3456928.98"<br>"-2387.02" |
| Boolean | - Valor booleano padrão. | true<br>false |
| CurrencyString | - Uma *string* que representa a abreviação da moeda conforme especificação ISO-4217. | "BRL"<br>"USD"<br>"EUR" |
| DateTimeString | - Campos onde o tipo é string ($date-time), o formato utilizado é AAAA-MM-DDTHH:MM:SSZ, onde T e Z são marcações, representando T a divisão entre data e horário e Z o timezone UTC.<br>- Seu fuso horário atual é o UTC-0 e eventuais validações necessárias devem seguir essas definições. | 2022-12-01T08:30:00Z, esse formato é especificado pela RFC-3339 |
| DurationString | - Uma *string* que representa um período de duração conforme especificação ISO-8601. | "P23DT23H"<br>"PT2H30M" |
| Enum | - Uma *string* que representa um domínio de valores<br>- Todos os possíveis valores são definidos.<br>- Os valores devem estar em letras maiúsculas.<br>- Espaços em branco devem ser substituídos por _.<br>- Artigos e preposições devem ser removidos.<br>- Não devem possuir caracteres acentuados. | "PRIMEIRA_OPCAO"<br>"OUTRA_OPCAO_EXISTENTE" |
| *Integer* | - Números inteiros. | -1<br>0<br>1 |
| RateString | - Uma string que representa um valor percentual, tendo como referência que 100% é igual ao valor 1.<br>- Com pelo menos 1 e no máximo 16 dígitos antes do ponto decimal.<br>- Com no máximo 16 dígitos após o ponto decimal.<br>- Sem formatação adicional. Ex: Separador de milhar. | "0.01"<br>"0.1"<br>"-0.05"<br>"-0.98365"<br>"0.1023" |
| *String* | - Padrão de texto UTF-8 sem restrição de conteúdo. | "Uma *string* qualquer." |
| TimeString | - Uma *string* que representa a hora conforme especificação RFC-3339,sempre com a utilização de timezone UTC(UTC time format). | "00:39:57Z" |
| URIString | - Uma *string* que representa URI válida. | "<http://www.google.com.br> " |
| CountryCode | - Código do pais de acordo com o código “alpha3” do ISO-3166. | "BRA" |
| IbgeCode | - Código IBGE de Município. A Tabela de Códigos de Municípios do IBGE apresenta a lista dos municípios brasileiros associados a um código composto de 7 dígitos, sendo os dois primeiros referentes ao código da Unidade da Federação. | "3550308" |
| DateString | - Campos onde o tipo é string ($date), o formato utilizado é AAAA-MM-DD.<br>- Seu fuso horário atual é o horário de Brasília UTC-3 e eventuais validações necessárias devem seguir essas definições. | 2022-12-01, esse formato é especificado pela RFC-3339 |
| DateTimeMillesecond | - Campos onde o tipo é string ($date-time) com precisão de milissegundos, o formato utilizado é AAAA-MM-DDTHH:MM:SS.sssZ, onde T e Z são marcações, representando T a divisão entre data e horário e Z o timezone UTC.<br>- Seu fuso horário atual é o UTC e eventuais validações necessárias devem seguir essas definições. | 2016-01-29T12:29:03.374Z |
| TimeStampMillesecond | - Campos onde o tipo é interger ($int64) com precisão de milissegundos representa o número de milessegundos desde 1º de janeiro de 1970 a 00:00 no horário UTC.<br>- Seu fuso horário atual é o UTC e eventuais validações necessárias devem seguir essas definições. | 1454070543374 |
