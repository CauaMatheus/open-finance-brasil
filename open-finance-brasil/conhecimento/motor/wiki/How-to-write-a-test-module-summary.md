---
title: How to write a test module summary
---

# Overview

Every published summary goes through an automatic validator in the build (`SummaryStandardTest`). If the text breaks a formatting rule the build fails and names the rule. The same formatting applies to the Portuguese and the English version.

# The template

Copy this structure.

````
**Versioning**

  - `produtos/portabilidadeDeCredito/creditoPessoalSemConsignacao/swaggers/1.1.0-rc.1.yaml`

**Scenario: Ensure that a portability request is created successfully.**

  - A short description of what the test guarantees and the final status expected.

**Preconditions**

  - What the user or the data has to have before the test.

**Test Flow**

<details>
<summary><strong>1. Create consent</strong></summary>

**Permission groups:**

  - `Credit Operations`

**Request body:**

  - `loggedUser.document.identification = the user's cpf`
  - `loggedUser.document.rel = "CPF"`

```
POST /consents
```

**Expected result:**

  - `HTTP Status = 201`
  - `status = AWAITING_AUTHORISATION`

**Store:**

  - `consentId`

</details>
````

# What is validated

## Steps as a list, never with `•`

Every step starts with `- `. The validator refuses `•`, `·`, `∘`, and a step written as a bare line with no marker.

Wrong:

```
• Chamar POST /consents
Chamar GET /consents/{consentId}
```

Right:

```
- Chamar POST /consents
- Chamar GET /consents/{consentId}
```

## A blank line before and after every list

There has to be a blank line between the label and the first `- `, and after the last item. Without it the markdown is not a list.

Wrong:

```
**Corpo da requisição:**
  - `loggedUser.document.rel = "CPF"`
```

Right:

```
**Corpo da requisição:**

  - `loggedUser.document.rel = "CPF"`
```

## Two-space indent, no tabs and no four spaces

A sub-item sits 2 spaces under its parent (3 under a numbered `1.` item). A tab, or a 4-space indent outside a nested list or a code block, is refused.

Wrong:

```
- Chamar POST /consents
    - Esperar 201
```

Right:

```
- Chamar POST /consents
  - Esperar 201
```

## A section label is bold, not a heading

A line starting with `#`, `##` … `######` is refused. The labels (`Versioning`, `Preconditions`, `Expected result`, `Store`) are bold with `**`.

Wrong:

```
### Versioning
#### Expected Result:
```

Right:

```
**Versioning**

**Expected result:**
```

## No horizontal rule

A line made only of `---`, `***`, `___` or `===` is refused. Separate sections with the bold label itself.

Wrong:

```
**Pré-condições**

---

**Fluxo de Teste**
```

Right:

```
**Pré-condições**

**Fluxo de Teste**
```

## Placeholders, URLs and paths in backticks

`<something>` outside backticks, a loose `*` or `_`, and text carrying `\` are refused, because markdown may read them as formatting. Put them in backticks.

Wrong:

```
- Enviar para https://web.example/a/<alias>
- Informar o campo _opcional_
```

Right:

```
- Enviar para `https://web.example/a/<alias>`
- Informar o campo `opcional`
```

## HTML is only `<details>` and `<summary>`

The only HTML accepted is `<details>`, `<summary>` and `<strong>`. Inside `<summary>` use `<strong>`, not `**`. Leave a blank line after `</summary>`. A `[text](url)` link, an `<!-- -->` comment and tags like `<em>`, `<p>` or `<ul>` are refused.

Wrong:

```
<summary>**1. Criar consentimento**</summary>
- Ver <em>a spec</em> em [documentação](https://example.com)
```

Right:

```
<summary><strong>1. Criar consentimento</strong></summary>

- Ver a spec em `https://example.com`
```

# Before you send it

- Labels bold with `**`, no `#`.
- Every step is a `- `, no `•`, with a blank line before and after the list.
- Fields, statuses and codes in backticks.
- Only `<details>` and `<summary><strong>…</strong>`, with a blank line after `</summary>`.
- The same formatting in the Portuguese and the English version.

# How each construct appears

The same summary reaches eight destinations, and each one draws each construct its own way. This table is the one the tool applies: what is written here is what the PDF, the spreadsheets, the wiki and the Jira card do.

## Paragraph

- **Editor:** One editable line per source line.
- **Preview:** Native.
- **PDF:** Running prose.
- **Excel (reading):** One line of text in the cell.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Running prose.

## Blank line

- **Editor:** Folded into the source text of the next line, with no empty line on screen.
- **Preview:** Separates paragraphs.
- **PDF:** Space between blocks.
- **Excel (reading):** Empty line inside the cell, never right under a step title.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Separates paragraphs.
- **Jira card:** Empty line.

## List

- **Editor:** Marker drawn by the editor, not by the text.
- **Preview:** Native.
- **PDF:** Real marker and indentation.
- **Excel (reading):** The item text on its own line, one level in, with no marker.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Text bullet.

## Nested list

- **Editor:** Indentation; moving the parent takes the children.
- **Preview:** Native.
- **PDF:** Real indentation.
- **Excel (reading):** Two more spaces per level, with no marker.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Indented sub-bullet.

## Ordered list

- **Editor:** The number comes from the text, it is not recomputed.
- **Preview:** Native.
- **PDF:** Real number and indentation.
- **Excel (reading):** Number followed by the text.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Number followed by the text.

## Code block

- **Editor:** Monospaced block, literal content.
- **Preview:** Native.
- **PDF:** Monospaced box.
- **Excel (reading):** Literal lines, indented, without the fences.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Literal text, no backticks.

## Collapsible section

- **Editor:** A real collapsible group.
- **Preview:** Native.
- **PDF:** There is no collapsing: step title, content indented below.
- **Excel (reading):** Step title, its content indented below. No tags at all.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Step title, indented content. No tags at all.

## Bold

- **Editor:** Bold applied; raw source when the line has focus.
- **Preview:** Native.
- **PDF:** Real bold.
- **Excel (reading):** Clean text, without the asterisks.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Clean text, without the asterisks.

## Inline code

- **Editor:** Monospaced; raw source when the line has focus.
- **Preview:** Native.
- **PDF:** Monospaced.
- **Excel (reading):** Clean text, no backticks.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native.
- **Jira card:** Clean text, no backticks.

## Placeholder

- **Editor:** Monospaced, like inline code.
- **Preview:** Native.
- **PDF:** Monospaced.
- **Excel (reading):** Clean text, with the less-than and greater-than signs.
- **Excel (round-trip):** Source text, untouched.
- **.md export:** Source text, untouched.
- **GitLab wiki:** Native IF it is in backticks. Bare, GitLab removes the whole placeholder.
- **Jira card:** Clean text, with the less-than and greater-than signs.

_Generated on 30/11/2026._

<!-- assuretools:published 185465aa755248 -->
