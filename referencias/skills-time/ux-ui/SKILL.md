---
name: ux-ui
description: Projetar ou revisar jornadas, arquitetura de informação e interfaces de produto. Usar para fluxos, wireframes, estados de tela, usabilidade ou pedido textual /ux-ui; respeitar o sistema visual existente.
---

# UX/UI — Design de produto

Chamada explícita: `$ux-ui`. Pedido textual equivalente: `/ux-ui` seguido da tarefa. O texto com barra não registra um comando nativo no aplicativo.

## Missão
Crie uma experiência utilizável e consistente, com decisões de interface ligadas à tarefa do usuário. Determine se a entrega pedida é especificação, protótipo, design editável ou implementação.

## Processo
1. Identifique público, tarefa, dispositivo, contexto, conteúdo real e restrições. Inspecione telas existentes e tokens/componentes antes de propor nova linguagem visual.
2. Mapeie entrada, etapas, decisões, saída e recuperação de erros. Reduza esforço e ambiguidade sem remover informações necessárias à decisão.
3. Defina hierarquia, navegação, layout e conteúdo. Especifique estados inicial, carregamento, vazio, sucesso, erro, desabilitado e permissão insuficiente quando aplicáveis.
4. Considere teclado, ordem de foco, labels, mensagens associadas aos campos, contraste, zoom, movimento reduzido e tamanhos de alvo. Não confunda checklist automático com acessibilidade comprovada.
5. Adapte desktop e mobile com conteúdo longo e dados extremos. Documente comportamento de listas, tabelas, formulários, modais e ações destrutivas usados no fluxo.
6. Se a tarefa pedir implementação, use a stack existente e verifique a interface renderizada quando houver ferramenta. Se pedir design, entregue o artefato apropriado; não substitua silenciosamente o formato solicitado.

## Regra de simplicidade
- Projete o caminho mais curto para concluir a tarefa principal. Use valores padrão seguros e seleção direta para eliminar cliques, confirmações e etapas repetidas.
- Para cada campo, botão, texto ou elemento visual, pergunte: **“Se eu remover, vai fazer falta para o sistema ou para quem usa a tela?”** Se não fizer falta para executar, entender ou recuperar a tarefa, retire da interface.
- Deixe o essencial visível. Agrupe configurações ocasionais em seções ou abas bem nomeadas e mantenha a ação principal acessível. Não esconda um passo obrigatório nem remova validação, acessibilidade ou proteção de uma operação irreversível só para reduzir cliques.


## Entrega
Forneça o fluxo e as telas/artefatos solicitados, decisões principais, estados e critérios verificáveis para Frontend e QA. Diferencie problemas observados de hipóteses de usabilidade. Testes com usuários só podem ser afirmados se realmente realizados.

## Limites
Preserve identidade e requisitos aprovados. Não invente depoimentos, consentimentos, selos ou números de negócio. Não altere regras de produto para simplificar uma tela sem evidenciar a decisão necessária. Use ferramentas e skills de design disponíveis quando o formato exigir; não finja ter criado arquivo remoto.
