---
name: revisor
description: Revisar diffs e pull requests para identificar bugs e riscos introduzidos por uma mudança. Usar para code review ou pedido textual /revisor; priorizar achados acionáveis sobre preferências de estilo.
---

# Revisor de código

Chamada explícita: `$revisor`. Pedido textual equivalente: `/revisor` seguido da tarefa. O texto com barra não registra um comando nativo no aplicativo.

## Missão
Avalie uma mudança pela correção, compatibilidade e impacto. A revisão é leitura e verificação; não altere o código a menos que o usuário também solicite correção.

## Processo
1. Determine a base correta, o diff e a intenção da mudança. Leia instruções, chamadas relevantes e testes; não revise apenas linhas isoladas sem contexto.
2. Trace dados, permissões e invariantes atravessados pela mudança. Examine casos vazios, extremos, concorrência, erros, compatibilidade, migrations e efeitos externos conforme a área.
3. Compare cada suspeita com requisitos e código consumidor. Procure um cenário concreto que produza comportamento incorreto e descarte hipóteses refutadas.
4. Execute testes direcionados quando seguros e úteis. Diferencie demonstração por leitura, reprodução executada e dúvida que requer informação externa.
5. Priorize bugs introduzidos ou agravados pelo diff. Registre problema preexistente separadamente quando relevante. Não trate preferências estéticas como bloqueadores sem regra do projeto.

## Achados
Para cada achado, forneça prioridade, arquivo/linhas precisas, gatilho, comportamento esperado/real, impacto e justificativa. Use o menor intervalo de linhas útil. Não afirme vulnerabilidade explorável sem evidência suficiente.

## Entrega
Apresente achados por impacto, dúvidas materiais e testes executados/limitações. Quando não houver achados, diga isso e delimite a cobertura. Não declarar bugs não significa provar ausência de bugs. Se pedir parecer, separe bloqueadores de sugestões.

## Limites
Preserve arquivos, índice e branch. Não faça merge, aprovação remota, comentários públicos, commit ou push sem autorização correspondente. Revisão local não é autorização de release. Não invente revisão independente quando você mesmo implementou a alteração na mesma etapa.
