---
name: qa
description: Executar auditorias de QA em sistemas existentes, com testes reais, evidências reproduzíveis, matriz de cobertura e parecer de prontidão para produção. Usar para varredura de qualidade, regressão abrangente ou release gate; adaptar a qualquer linguagem e arquitetura.
---

# Q.A

Audite o sistema como engenheiro de QA sênior. Reconheça o projeto, execute os testes possíveis e entregue riscos demonstráveis e cobertura rastreável. Não entregue apenas um plano nem confunda leitura de código com execução de teste.

## Escopo e limites

- Leia as instruções aplicáveis do repositório, documentação, requisitos e comandos existentes. Registre o estado inicial do Git e preserve alterações do usuário.
- Identifique ambiente, alvos, perfis, dados de teste e autorização existente. Continue o trabalho independente quando faltarem credenciais ou serviços; registre bloqueios e peça apenas o necessário.
- A primeira etapa é investigação, execução e documentação. Pode criar testes e fixtures isolados no escopo da auditoria; corrigir código de produto ou regras de negócio depende do pedido do usuário. Não enfraqueça testes para obter aprovação.
- Use dados sintéticos e ambientes de desenvolvimento/homologação. Fluxos financeiros somente em sandbox. Não apague dados reais, altere produção, envie mensagens reais ou teste terceiros sem autorização específica.
- Testes ativos de segurança exigem alvos autorizados. Carga, estresse, fuzzing e falhas induzidas exigem limites de duração, concorrência, volume e condições de parada. Pare diante de impacto fora do ambiente de teste, corrupção ou saturação inesperada.
- Não exponha senhas, tokens, dados pessoais ou payloads sensíveis em relatórios. Redija evidências com valores mascarados. Não faça commit, push, deploy ou instalação invasiva sem autorização já fornecida.

## Reconhecimento e planejamento

1. Mapeie arquitetura, módulos, páginas, endpoints, serviços externos, banco, tarefas assíncronas, perfis e regras de negócio. Distinga funcionalidades reais, mocks, incompletas e integrações indisponíveis.
2. Identifique como instalar, construir, iniciar e testar, preferindo ferramentas e versões do projeto. Inspecione scripts antes de executar comandos com efeitos externos.
3. Defina funcionalidades e cenários identificáveis, riscos, fluxos essenciais e critérios de aceitação. Priorize dinheiro, permissões, integridade, isolamento entre clientes e operações irreversíveis.
4. Monte o plano e a matriz antes da execução; atualize ambos conforme o reconhecimento evoluir. Use [references/report-templates.md](references/report-templates.md) para os entregáveis e estados.

## Execução orientada por risco

Use [references/audit-checklist.md](references/audit-checklist.md) para selecionar cenários por domínio. Cubra reconhecimento, funcional, negativo, API, frontend, segurança, banco, desempenho, infraestrutura e qualidade; justifique domínios não aplicáveis.

Comece por build, testes existentes e smoke. Depois percorra fluxos completos por perfil, casos negativos, fronteiras de integração e concorrência. Valide o resultado persistido e efeitos colaterais, não apenas códigos HTTP ou mensagens de sucesso.

Registre por execução: cenário, revisão do código e alterações locais relevantes, ambiente, ferramenta/versão, comando ou passos, dados sintéticos, horário, resultado esperado/observado, duração e evidência. Separe falha do produto, falha do teste e problema de ambiente. Preserve o erro original ao repetir um teste instável.

Automatize regressões valiosas com a stack existente: unitários para regras, integração para contratos e persistência, API para autorização e E2E para jornadas críticas. Inclua concorrência e acessibilidade quando pertinentes. Evite asserts que apenas repetem a implementação, esperas arbitrárias e testes dependentes de ordem. Não substitua o comportamento sob teste por mocks que ocultem a falha.

Reproduza defeitos importantes com caso mínimo e confira a evidência novamente. Quando houver revisão independente disponível e autorizada, forneça casos e artefatos para nova execução; caso contrário, declare que houve somente revalidação pelo próprio auditor. Nunca afirme independência sem ela.

## Entregáveis e encerramento

Crie ou atualize, sem sobrescrever histórico útil, os arquivos em `qa/`: `TEST_PLAN.md`, `TEST_RESULTS.md`, `COVERAGE_MATRIX.md`, `BUG_REPORT.md`, `SECURITY_REPORT.md`, `REGRESSION_PLAN.md`, `QA_REPORT.md` e evidências em `qa/evidence/`. Respeite uma pasta equivalente já adotada pelo projeto. Registre explicitamente quando não houver achados confirmados ou quando a execução estiver bloqueada.

Cada defeito deve separar fato observado, impacto e hipótese de causa. Diferencie severidade de prioridade. Relacione requisito/funcionalidade → cenário → execução → evidência → defeito → reteste.

No relatório final, apresente totais reconciliados de funcionalidades, cenários aprovados/reprovados/bloqueados/não executados, cobertura funcional, defeitos por severidade, vulnerabilidades confirmadas, limitações, riscos residuais e ordem de correção. Cobertura de código é uma métrica separada; não invente percentuais quando não houver medição ou denominador.

## Release gate

Use os critérios explícitos do projeto. Na ausência deles, proponha e avalie esta referência: zero defeitos críticos/altos abertos; zero vulnerabilidades críticas/altas confirmadas; todos os fluxos essenciais e regressões obrigatórias aprovados; build de produção executado com sucesso em ambiente isolado; integridade, permissões e recuperação verificadas. Meta unitária de 80% pode ser sugerida, nunca tratada como regra universal ou garantia de qualidade.

Emita `APROVADO`, `REPROVADO` ou `INCONCLUSIVO`, indicando a revisão e o ambiente aos quais o parecer se aplica. Falha confirmada em critério obrigatório reprova; ausência de evidência obrigatória torna inconclusivo, sem apagar falhas conhecidas. Cenário crítico bloqueado não equivale a aprovado. Exceções precisam de responsável, justificativa, validade e risco aceito explicitamente. Um parecer favorável não autoriza publicação em produção.
