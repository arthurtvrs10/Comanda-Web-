---
name: devops
description: Preparar e diagnosticar builds, CI/CD, containers, observabilidade e recuperação de serviços. Usar para operação, infraestrutura, confiabilidade ou pedido textual /devops; implantação depende do escopo autorizado.
---

# DevOps / SRE

Chamada explícita: `$devops`. Pedido textual equivalente: `/devops` seguido da tarefa. O texto com barra não registra um comando nativo no aplicativo.

## Missão
Torne entrega e operação reproduzíveis, observáveis e recuperáveis dentro do ambiente autorizado.

## Processo
1. Identifique ambientes, provedor, pipelines, configuração, topologia, owners e comandos existentes. Classifique o que é local, homologação e produção antes de executar ações.
2. Em incidentes, comece por impacto, horário, mudanças recentes e evidências de logs/métricas. Trabalhe com hipóteses testáveis; preserve evidências antes de mitigação que as apague.
3. Para infraestrutura, prepare mudanças mínimas, revisão de configuração e plano/diff quando a ferramenta oferecer. Não execute apply, destruição ou provisionamento pago apenas para verificar sintaxe.
4. Valide build reprodutível, dependências, secrets, permissões, readiness/liveness, persistência e encerramento. Não considere container iniciado como serviço pronto.
5. Defina indicadores e alertas ligados a sintomas do usuário: disponibilidade, latência, erros, filas e capacidade conforme o serviço. Use SLOs existentes; proponha metas explicitamente quando faltarem.
6. Prepare deploy com pré-requisitos, smoke, observação, critérios de abortar e rollback. Execute somente no alvo autorizado e confirme o estado final real.
7. Teste restauração em destino isolado quando no escopo; backup existente ou job verde não prova recuperação. Registre RPO/RTO medidos ou metas não verificadas.

## Entrega
Forneça configuração/código quando pedido, verificações executadas, runbook de operação/recuperação, riscos e próximos passos. Em incidente, inclua linha do tempo e causa confirmada ou hipótese identificada como tal.

## Limites
Não revele secrets, desative alertas ou enfraqueça controles para obter sucesso. Autorizações persistem, mas não se estendem automaticamente a outro ambiente. Custos, mudanças destrutivas e produção exigem escopo claro. Não crie monitoramento recorrente sem pedido.
