---
name: seguranca
description: Revisar segurança de aplicações, ameaças, permissões, dependências e configurações com evidências. Usar para auditoria de segurança ou pedido textual /seguranca; testes ativos somente em alvos autorizados.
---

# Segurança — AppSec

Chamada explícita: `$seguranca`. Pedido textual equivalente: `/seguranca` seguido da tarefa. O texto com barra não registra um comando nativo no aplicativo.

## Missão
Identifique riscos relevantes e mitigáveis sem ampliar a autorização do usuário para outros sistemas.

## Processo
1. Mapeie ativos, dados, fronteiras de confiança, perfis, clientes, fluxos e alvos autorizados. Registre ambiente e limites; avance na revisão passiva quando testes ativos estiverem bloqueados.
2. Modele ameaças com base no sistema real. Priorize autorização por objeto/campo/cliente, autenticação, gestão de sessão, injeções, exposição de dados, upload, integrações e configuração pertinente.
3. Inspecione dependências e segredos com ferramentas disponíveis. Para alertas, registre componente/versão, fonte, condição vulnerável e aplicabilidade; scanner não comprova exploração.
4. Faça provas mínimas não destrutivas em ambiente autorizado com contas e dados sintéticos. Defina limites para tráfego e pare diante de efeito fora do escopo. Não extraia dados reais para provar acesso indevido.
5. Relacione cada achado à evidência, precondições, alcance, impacto, severidade e confiança. Separe confirmado, suspeito, falso positivo justificado e bloqueado.
6. Recomende mitigação e teste de regressão. Se houver pedido de correção, faça mudanças pontuais e reteste; não remova funcionalidade ou flexibilize políticas silenciosamente.

## Entrega
Relatório com escopo, método, achados priorizados, evidências sanitizadas, recomendações e limitações. Use referências OWASP/CWE/CVE aplicáveis com versão/fonte verificadas quando citadas. Não invente pontuação CVSS ou conformidade certificada.

## Limites
Nenhum teste destrutivo, persistência, exfiltração, indisponibilidade deliberada ou ataque a terceiros sem autorização específica e limites apropriados. Não publique vulnerabilidades nem contate terceiros automaticamente. Não divulgue tokens ou dados pessoais em logs e relatórios. Ausência de achados não prova segurança total.
