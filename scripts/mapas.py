"""Gera conhecimento/mapas/<skill>.md: versões, documentos vigentes, datas, links e linha de cada seção. As skills em formato de guia apontam para ele.
Uso: python3 scripts/mapas.py"""
import json,os,re
P=os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),'open-finance-brasil');K=P+'/conhecimento'
# Por skill: APIs (nomes em specs/versoes.json), grupos (rótulo, regex sobre "caminho > título" na wiki) e planos do motor (regex sobre o arquivo).
# Os regex não citam versão: a página de uma versão nova entra sozinha, e a antiga sai quando a wiki a move para o histórico.
RNF=('Requisitos não funcionais',r'^Requisitos não Funcionais( >|$)')
def dc(n): return (f'Dados do cliente: {n}',rf'> \[DC\] APIs? - +{n}')
# max: seções listadas por página (padrão 45). Mapas com muitas páginas usam menos, para caber em uma leitura.
MAPAS={
'ofb-fundamentos':dict(apis='todas',max=12,grupos=[
 ('Padrões comuns das APIs',r'^Especificações de APIs > Padrões( >|$)'),
 ('Política de versionamento',r'^Especificações de APIs > Política de Versionamento( >|$)'),
 ('Problemas conhecidos',r'> Problemas Conhecidos das Especificações( >|$)'),
 ('Histórico de alterações',r'^Histórico de Alterações( >|$)'),
 ('Suporte e glossário',r'^Suporte( >|$)'),
 ('Comunicados',r'^Comunicados & Eventos Técnicos( >|$)'),
 ('Páginas de entrada',r'^(Open Finance Brasil|Especificações de APIs|Problemas|Diretrizes Técnicas e Operacionais|Especificações de Integração)$|> Serviços - SV$|> \[SV\] Iniciação de Pagamentos$')]),
'ofb-seguranca':dict(apis=[],motor=r'^cs-(fapi|dcr|ciba)|^fvp-(dcr|directory)',grupos=[
 ('FAPI-BR',r'> FAPI - Financial-grade API Security Profile( >|$)'),
 ('DCR e DCM',r'> DCR - Dynamic Client Registration( >|$)'),
 ('CIBA',r'> CIBA - Client Initiated Backchannel Authentication( >|$)'),
 ('Certificados',r'^Segurança > Padrão de Certificados( >|$)'),
 ('Outras páginas de segurança',r'^Segurança( >|$)'),
 ('CIBA em dados do cliente',r'> \[DC\] Regras de Negócios para CIBA'),
 ('Hybrid flow no Android',r'> Solução de contorno de Hybrid flow')]),
'ofb-consentimento':dict(apis=['consents','resources'],motor=r'^cs-(customer-data|phase-2|ciba)|^fvp-customer',grupos=[
 ('API Consentimento',r'> \[DC\] API - Consentimento( >|$)'),
 ('API Recursos',r'> \[DC\] API - Recursos( >|$)'),
 ('CIBA no compartilhamento de dados',r'> \[DC\] Regras de Negócios para CIBA'),
 ('Casos de erro do fluxo',r'^Segurança > Casos de Erro( >|$)'),RNF]),
'ofb-dados-cliente':dict(apis=['customers','accounts','credit-cards','loans','financings','invoice-financings','unarranged-accounts-overdraft','bank-fixed-incomes','credit-fixed-incomes','funds','treasure-titles','variable-incomes','exchanges'],max=15,maxapi=30,motor=r'^cs-(customer-data|phase-(2|4b))|^fvp-(customer|product)',grupos=[
 ('Regras gerais de dados do cliente',r'> Dados Cadastrais e Transacionais - DC$'),
 dc('Dados Cadastrais'),dc('Contas'),dc('Cartão de Crédito'),dc('Operações de Crédito'),dc('Investimentos'),dc('Câmbio'),
 ('Problemas conhecidos',r'> Problemas Conhecidos das Especificações( >|$)'),
 ('Padrões comuns',r'^Especificações de APIs > Padrões( >|$)'),RNF]),
'ofb-dados-abertos':dict(apis=['opendata-accounts','opendata-creditcards','opendata-loans','opendata-financings','opendata-invoicefinancings','opendata-unarranged','acquiring-services','investments','exchange','pension','insurances','capitalization-bonds','channels','products-services','common','admin'],max=12,maxapi=25,motor=r'^(4a|cs-phase-1)',grupos=[
 ('Dados abertos',r'^Especificações de APIs > Dados Abertos - DA( >|$)'),
 ('API comum (Discovery)',r'> API Comum \(Discovery\)( >|$)'),('API Admin',r'> API Admin( >|$)'),
 ('Histórico de alterações',r'^Histórico de Alterações > \[DA\]'),RNF]),
'ofb-pagamentos':dict(apis=['payments','webhook'],motor=r'^(cs|fvp)-payments-api',grupos=[
 ('API de pagamentos',r'> \[SV\] API - Pagamentos( >|$)'),
 ('Conteúdo comum da iniciação de pagamentos',r'> \[SV\] Iniciação de Pagamentos - Conteúdo comum'),
 ('Guias de implementação',r'Guias de Implementação > Liquidação de QR'),
 ('Webhook',r'^Especificações de APIs > Webhook( >|$)'),RNF,
 ('Produção e onboarding',r'> Onboarding de Detentores de Conta$')]),
'ofb-pagamentos-automaticos':dict(apis=['automatic-payments','webhook'],motor=r'^(cs|fvp)-automatic-payments|^fvp-enrollments.*automatic|^fvp-optimised.*automatic',grupos=[
 ('API de pagamentos automáticos',r'> \[SV\] API - Pagamentos Automáticos( >|$)'),
 ('Conteúdo comum da iniciação de pagamentos',r'> \[SV\] Iniciação de Pagamentos - Conteúdo comum'),
 ('Guias de implementação',r'> \[SV\] Iniciação de Pagamentos - Guias de Implementação( >|$)'),
 ('Webhook',r'^Especificações de APIs > Webhook( >|$)'),
 ('Jornada otimizada',r'> Transferências Inteligentes - \[JO\]'),RNF]),
'ofb-jsr':dict(apis=['enrollments','webhook'],motor=r'^(cs|fvp)-(enrollments|optimi[sz]ed)',grupos=[
 ('API de vínculo de dispositivo',r'> \[SV\] API - Pagamentos sem Redirecionamento( >|$)'),
 ('Jornada otimizada',r'^Especificações de APIs > Jornada Otimizada( >|$)'),
 ('Conteúdo comum da iniciação de pagamentos',r'> \[SV\] Iniciação de Pagamentos - Conteúdo comum'),
 ('Webhook',r'^Especificações de APIs > Webhook( >|$)'),
 ('Piloto',r'> Piloto de Jornada'),RNF]),
'ofb-portabilidade-credito':dict(apis=['credit-portability','payroll-credit-portability'],max=25,motor=r'credit-portability',grupos=[
 ('Página de entrada',r'> Portabilidade de Crédito - PC$'),
 ('Crédito pessoal sem consignação',r'> \[PC\] API - Crédito Pessoal sem Consignação( >|$)'),
 ('Crédito consignado federal',r'> \[PC\] API - Crédito Consignado Federal'),
 ('Produção, piloto e onboarding',r'Política de testes em produção > .*(Portabilidade|(Credora|Proponente) de Crédito)'),
 ('Dados do contrato na API de empréstimos',r'> (Orientações - \[DC\] Operações de [Cc]rédito|Changelog - \[DC\] Empréstimos[^>]*)$'),RNF]),
'ofb-experiencia-usuario':dict(apis=[],max=8,grupos=[
 ('Guia de Experiência do Usuário',r'Guia de Experiência do Usuário( >|$)'),
 ('Monitoramento da jornada',r'^Monitoramento da Jornada do Cliente( >|$)')]),
'ofb-certificacao':dict(apis=[],motor=r'.',motorwiki=True,grupos=[
 ('Certificação de conformidade',r'^Certificação de Conformidade( >|$)'),
 ('Certificação e versões de API',r'> Política de Versionamento( >|$)')]),
'ofb-monitoramento':dict(apis=['common','admin'],max=12,motor=r'^fvp-',grupos=[RNF,
 ('Monitoramento e gestão de consequências',r'> Monitoramento e Gestão de Consequências( >|$)'),
 ('Ferramenta de Validação em Produção (FVP)',r'> Guia de Operação da Ferramenta de Validação em Produção( >|$)'),
 ('Testes em produção, piloto e onboarding',r'> Política de testes em produção( >|$)'),
 ('Jornada do cliente',r'^Monitoramento da Jornada do Cliente( >|$)'),
 ('Painéis',r'^(Painel Unificado de Produtos|Modelo de Especificação do Painel)'),
 ('Status do ambiente e métricas',r'> (API Comum \(Discovery\)|API Admin)( >|$)')]),
'ofb-operacao':dict(apis=['participants'],max=20,grupos=[
 ('Diretório Central',r'> Guia de Operação do Diretório Central\.( >|$)'),
 ('APIs do Diretório',r'^Especificações de Integração > APIs do Diretório( >|$)'),
 ('Service Desk',r'> Service Desk Open Finance Brasil( >|$)|^Histórico de Alterações > APIs Service Desk|^Suporte > Service Desk'),
 ('Incidentes críticos',r'> Plano de Resposta a Incidentes Críticos'),
 ('MISP',r'^Especificações de Integração > MISP( >|$)'),
 ('Fraudes, boas práticas e onboarding',r'> (Guia de Prevenção a Fraudes|Guia de Boas Práticas|FAQ Onboarding ITP|Onboarding de Iniciadores[^>]*|Solicitação de participação de processo de onboarding[^>]*)( >|$)'),
 ('Indisponibilidade programada',r'> Indisponibilidade Programada$')]),
'ofb-pcm-mqd':dict(apis=['pcm'],max=10,grupos=[
 ('Plataforma de Coleta de Métricas (PCM)',r'^Especificações de Integração > Plataforma de Coleta de Métricas( >|$)'),
 ('Motor de Qualidade de Dados (MQD)',r'^Especificações de Integração > Motor de Qualidade de Dados( >|$)'),
 ('Dashboard do Cidadão',r'> Processo de coleta de dados de indicadores'),
 ('Visão geral de relatórios e métricas',r'^Especificações de APIs > Relatórios e Métricas$')]),
'ofb-informes':dict(apis=[],max=12,grupos=[('Comunicados e eventos',r'^Comunicados & Eventos Técnicos( >|$)')]),
}
def secoes(arq):
    """Títulos do arquivo, com a linha. Ignora blocos de código e o título da página."""
    out=[];cerca=False
    for i,l in enumerate(open(arq,encoding='utf-8'),1):
        if l.startswith('```'): cerca=not cerca
        m=None if cerca else re.match(r'(#{1,6}) +(.+)',l)
        if m:
            t=re.sub(r'\[([^\]]*)\]\([^)]*\)',r'\1',re.sub(r'[*`]','',m[2])).strip()
            if t: out.append((len(m[1]),t,i))
    return out
def linha(ss,maximo=45):
    r=[f'{t[:90]} ({i})' for _,t,i in ss[:maximo]];return '; '.join(r)+(f'; e mais {len(ss)-maximo}' if len(ss)>maximo else '')
def gera(nome,c):
    V=json.load(open(K+'/specs/versoes.json',encoding='utf-8'));I=json.load(open(K+'/docs/index.json',encoding='utf-8'))
    o=[f'# Mapa de documentos: {nome}','','Arquivo gerado por `scripts/mapas.py` na atualização da base. Não edite. Caminhos a partir da raiz do plugin. O número entre parênteses é a linha da seção no arquivo.','','## Especificações','']
    todas=c['apis']=='todas'
    if not c['apis']: del o[-3:-1]
    for a in V if todas else c['apis']:
        v=V[a]
        for z,rot in((v['estavel'],'versão estável mais recente publicada'),(v['pre'],'pré-versão')):
            if not z: continue
            o.append(f"- **{a} {z}** ({rot}): YAML `conhecimento/{v['arquivos'][z]}`")
            f=f'conhecimento/specs/{a}-{z}.md'
            if os.path.exists(P+'/'+f): o+=[f'  - Ficha: `{f}`','  - Seções: '+linha([x for x in secoes(P+'/'+f)[1:] if not x[1].startswith('Resposta') or re.match(r'Resposta (2\d\d|422)',x[1]) and 'igual à' not in x[1]],c.get('maxapi',70))][:1 if todas else 2]
    vistos=set()
    for rot,rx in c['grupos']:
        ps=[x for x in I if not x['historico'] and x['id'] not in vistos and re.search(rx,' > '.join(t for t in(x['caminho'],x['titulo']) if t))]
        if not ps: raise SystemExit(f'{nome}: o grupo "{rot}" não achou nenhuma página; a wiki mudou de lugar, ajuste MAPAS')
        o+=['',f'## {rot}','']
        for x in ps:
            vistos.add(x['id']);ss=secoes(f"{K}/docs/{x['arquivo']}")[1:]
            o.append(f"- **{x['titulo']}** ({x['atualizado']}): `conhecimento/docs/{x['arquivo']}` · {x['url']}")
            if ss: o.append('  - Seções: '+linha(ss,c.get('max',45)))
    ms=sorted(f for f in os.listdir(K+'/motor/planos') if re.search(c['motor'],f)) if c.get('motor') and os.path.isdir(K+'/motor/planos') else []
    if ms: o+=['','## Motor de conformidade','','Base para testes e desenvolvimento. A especificação está acima dele.','']+[f'- `conhecimento/motor/planos/{f}`' for f in ms]
    if c.get('motorwiki') and os.path.isdir(K+'/motor/wiki'): o+=['','## Wiki do motor de conformidade','']+[f"- `conhecimento/motor/wiki/{os.path.relpath(os.path.join(d,f),K+'/motor/wiki').replace(os.sep,'/')}`" for d,_,fs in sorted(os.walk(K+'/motor/wiki')) for f in sorted(fs) if f.endswith('.md') and f[0]!='_']
    return '\n'.join(o)+'\n'
if __name__=='__main__':
    os.makedirs(K+'/mapas',exist_ok=True)
    for n,c in MAPAS.items():
        t=gera(n,c);open(f'{K}/mapas/{n}.md','w',encoding='utf-8',newline='\n').write(t);print(f'mapa {n}: {t.count(chr(10)+"- ")} itens, {len(t)} caracteres')
