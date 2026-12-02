# Modelos e convenções de entrega

Adapte os campos ao projeto e mantenha links relativos válidos. Os campos descritos aqui são modelos a preencher com fatos, não resultados já obtidos.

## Estados e contagem

Use um estado atual por cenário: `APROVADO` (executado e esperado confirmado), `REPROVADO` (executado com divergência), `BLOQUEADO` (impedimento concreto), `NÃO EXECUTADO` (planejado sem execução) ou `NÃO APLICÁVEL` (fora da aplicabilidade, com motivo).

Mantenha tentativas históricas separadas do estado atual. Executados = aprovados + reprovados; bloqueados e não executados não entram nesse total. Total aplicável = aprovados + reprovados + bloqueados + não executados. Instabilidade deve aparecer como atributo e risco, sem esconder tentativas falhas.

Cobertura de cenários = executados / total aplicável. Cobertura funcional = funcionalidades com ao menos um cenário executado / funcionalidades aplicáveis identificadas; informe que isso não prova cobertura integral de cada funcionalidade. Mostre também funcionalidades com todos os cenários obrigatórios aprovados. Denominador zero gera `N/A`. Cobertura de código só vem de relatório da ferramenta, com escopo e tipo (linhas/branches).

## qa/TEST_PLAN.md

- Objetivo, revisão/branch, estado local, ambiente e alvos autorizados.
- Inventário e IDs de funcionalidades, requisitos e perfis; fluxos essenciais.
- Estratégia por risco, prioridades, ferramentas disponíveis e limitações.
- Dados/contas sintéticos, dependências, comandos e preparação reproduzível.
- Limites de carga, duração, condições de parada e limpeza.
- Critérios de aceitação e gate; critérios assumidos versus acordados.

## qa/COVERAGE_MATRIX.md

| Funcionalidade/requisito | Risco | Perfil | Cenário ID | Tipo | Obrigatório? | Teste/arquivo | Execução ID | Estado | Evidência | Defeito/bloqueio |
|---|---|---|---|---|---|---|---|---|---|---|

Inclua funcionalidades descobertas sem teste, para que não desapareçam do denominador. Relacione cada cenário ao resultado detalhado.

## qa/TEST_RESULTS.md

| Execução ID | Cenário ID | Data/hora e fuso | Ambiente/revisão | Comando ou passos | Esperado | Observado | Estado | Duração | Evidência |
|---|---|---|---|---|---|---|---|---|---|

Inclua saída/exit code relevantes, versões, dados de teste, tentativas e motivos de bloqueio. Uma suite aprovada sem casos individuais disponíveis deve ser registrada no nível de suite, sem inventar contagem de cenários.

## qa/BUG_REPORT.md

Para cada defeito:

- ID, título, categoria e estado (`CONFIRMADO`, `SUSPEITA`, `CORRIGIDO AGUARDANDO RETESTE`, `REVALIDADO` ou `NÃO REPRODUZIDO`).
- Severidade e prioridade, com justificativa técnica/comercial.
- Ambiente, revisão, arquivo/linha quando identificado e pré-condições.
- Passos mínimos, dados sintéticos, esperado e observado.
- Evidências e execuções relacionadas; frequência/reprodutibilidade.
- Causa provável claramente marcada como hipótese, correção recomendada e teste de regressão.
- Responsável quando conhecido, reteste e riscos residuais.

Severidade: crítica = comprometimento amplo, perda grave de dados ou indisponibilidade essencial; alta = fluxo essencial quebrado ou acesso indevido relevante; média = impacto parcial com alternativa; baixa = impacto limitado; informativa = melhoria sem falha demonstrada. Ajuste ao domínio. Prioridade expressa urgência de tratamento, não substitui severidade. Bloqueios de execução não são automaticamente bugs do produto.

## qa/SECURITY_REPORT.md

Registre escopo autorizado, métodos passivos/ativos, versões de referências e scanners, cobertura e limitações. Para cada achado inclua ativo/componente, evidência sanitizada, precondições, impacto, severidade, status de confirmação, mitigação e reteste. Separe alertas de ferramenta, suspeitas e vulnerabilidades comprovadas. Sem achados confirmados não significa ausência de vulnerabilidades.

## qa/REGRESSION_PLAN.md

| Defeito/risco | Cenários obrigatórios | Nível de teste | Dados/ambiente | Comando | Critério de aprovação | Frequência sugerida |
|---|---|---|---|---|---|---|

Inclua smoke, permissões, fluxos essenciais e vizinhança afetada. Frequência é recomendação; não cria agendamentos ou altera CI sem escopo para isso.

## qa/QA_REPORT.md

- Resumo executivo, escopo real, ambiente e revisão testada.
- Totais reconciliados, cobertura e respectivos denominadores; links para resultados e matriz.
- Defeitos por severidade, vulnerabilidades confirmadas, suspeitas e bloqueios separados.
- Funcionalidades não testadas, ferramentas indisponíveis e riscos residuais.
- Correções prioritárias e regressão recomendada.
- Tabela de critérios do release gate: critério, evidência, resultado e exceção autorizada.
- Parecer `APROVADO`, `REPROVADO` ou `INCONCLUSIVO` e justificativa. Indique quem revalidou e se houve validação independente de fato.

## qa/evidence/

Use nomes com execução/cenário e tipo de artefato: logs sanitizados, screenshots, traces, respostas HTTP e relatórios de ferramentas. Preserve comando/horário/revisão para reproduzir. Remova ou masque credenciais e dados pessoais antes de salvar; traces e HAR também podem conter tokens. Não fabrique screenshots ou saídas. Se uma evidência não puder ser capturada, documente a limitação e seu efeito no parecer.
