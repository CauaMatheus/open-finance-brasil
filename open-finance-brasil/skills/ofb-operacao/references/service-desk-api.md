# API do Service Desk (SysAid)

Caminhos relativos à raiz do plugin (`../../../` a partir deste arquivo). Fonte: `conhecimento/docs/ops/service-desk-open-finance-brasil/especificacao-api-service-desk.md` (2026-11-24). REST com JSON.

| Ambiente | URL |
|---|---|
| Produção | `https://servicedesk.openfinancebrasil.org.br/` |
| Sandbox | `https://servicedesksandbox.openfinancebrasil.org.br/` |

Requer usuário N2, local e exclusivo para integração. Comece pelo sandbox; testes em produção precisam ser combinados com o N1.

## Autenticação

`POST {URL}/api/v1/login` com `user_name` e `password`. Guarde o cookie `JSESSIONID` e o `id` dentro de `user_groups` (grupo de atendimento). Cinco falhas seguidas: `Wrong Captcha` e bloqueio de 60 minutos; não faça retry automático de login.

## Operações

| Operação | Chamada |
|---|---|
| Listar chamados do grupo | `GET /api/v1/sr?assigned_group={ID}` |
| Consultar um | `GET /api/v1/sr/{id}` |
| Abrir | `POST /api/v1/sr?type={tipo}&template={formulário}` |
| Alterar | `PUT /api/v1/sr/{id}` com `id` e `info` |
| Ver campos de um formulário | `GET /api/v1/sr/template?type=incident&template={id}&view=1` (ou `type=request`; ver `mandatory`) |
| Listar anexos | `GET /api/v1/sr/{id}?fields=attachments` |
| Enviar anexo | `POST /api/v1/sr/{id}/attachment`, form-data `file` |
| Registrar atividade | `POST /api/v1/sr/{id}/activity` com `id`, `userId`, `fromTime`, `toTime`, `description` |

Filtros da listagem: `problem_type`, `status`, `insert_time`, `due_date`, `fields`, `archive` (`1` só arquivados, `0,1` todos).

| Tipo | `type` | `template` padrão |
|---|---|---|
| Incidente | 1 | 20 |
| Solicitação de serviço | 10 | 12 |

Várias categorias têm template próprio: consulte a FAQ do portal (API SysAid > Tabelas), que não está na base.

```json
{"info": [
  {"key": "problem_type", "value": "Incidentes_Diretório_Erro"},
  {"key": "title", "value": "Título"},
  {"key": "description", "value": "Descrição"}
]}
```

`problem_type` = `1º nível_2º nível_3º nível`, com a grafia da lista de categorias.

## Campos com nome pouco óbvio

| Campo | API | Uso |
|---|---|---|
| Categoria de 3º nível | `third_level_category` | resposta |
| Prazo de SLA | `due_date` | milissegundos |
| Data Prevista para Implementação | `CustomColumn82sr` | exigida em `AGUARDANDO IMPLEMENTAÇÃO N2` de Incidentes |
| Instituição Requerente | `CustomColumn155sr` | |
| Reclamação procedente? | `CustomColumn129sr` | exigido ao encerrar Incidente |
| Tipo de Erro | `CustomColumn119sr` | só consulta, em Erro na Jornada ou Dados |
| Tipo do Chamado | `CustomColumn164sr` | `Bilateral` ou `Não bilateral` |
| Especialista atribuído | `responsibility` | enviar `"0"` |
| Notas | `notes` | lista com `userName`, `createDate` (ms), `text` |

IDs de status: [service-desk.md](service-desk.md).

## Agir como solicitante

Enviar o header `Referer: /servicePortal`; em nota de solicitante, mandar só `notes`. `supervisedRequests=Y` traz os chamados supervisionados.

## Cuidados

- **Validação automática** desde 28/11/2025: campo vazio ou fora do padrão devolve o chamado em `AGUARDANDO REQUISITANTE`, e 5 dias úteis sem resposta o encerram. Monitore esse status.
- A tabela grafa `uptade_time`; os exemplos usam `update_time`. Use o segundo.
- O exemplo `Incidentes_APIs_Erros` não existe na lista de categorias atual.
- Em `PUT`, envie só o que muda.
- Senha em cofre; não registre `JSESSIONID` em log.
