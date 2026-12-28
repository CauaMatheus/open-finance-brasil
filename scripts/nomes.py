"""Nomes de anexos válidos em Windows, macOS e Linux. Determinístico: mesmo título, mesmo nome."""
import re,unicodedata,hashlib
def anexo(titulo,n=48):
    base=titulo.split('?')[0];m=re.match(r'(.*?)(\.[A-Za-z0-9]{1,5})?$',base,re.S)
    r=re.sub(r'[^a-z0-9._-]+','-',unicodedata.normalize('NFKD',m[1]).encode('ascii','ignore').decode().lower()).strip('-.')
    ext=(m[2] or '').lower()
    curto=r[:n].strip('-.') or 'arquivo'
    if re.fullmatch(r'con|prn|aux|nul|com\d|lpt\d',curto): curto='_'+curto
    # o sufixo evita colisão entre títulos que viram o mesmo nome
    return curto+ext if curto+ext==titulo else f'{curto}-{hashlib.sha1(titulo.encode()).hexdigest()[:6]}{ext}'
