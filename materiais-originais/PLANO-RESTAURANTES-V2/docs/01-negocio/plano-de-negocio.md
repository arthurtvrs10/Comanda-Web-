A recomendação é começar com PDV operacional local, KDS e conferência de entrega para restaurantes de buffet por peso e marmita de preço fixo, usando Java/Spring Boot. O primeiro diagnóstico relatou esquecimentos de bebidas e exclusões, ausência de controle de porções e compras, dependência da sócia na montagem e interesse em pagar por PDV com fiscal integrado. O piloto preserva o emissor atual enquanto sua integração é investigada desde o início.

Base confirmada em 30 de novembro de 2026: o fundador domina Java/Spring Boot, conhece estabelecimentos desse perfil e dispõe de R$ 500 no total para começar. Há computadores e rede local nos restaurantes; equipamento fiscal, balança, capacidade do computador e tela disponível para a cozinha ainda precisam ser identificados. Cidade, disponibilidade semanal e relação da marca com a Varthex continuam em aberto.

Este plano define negócio, arquitetura, MVP e lançamento. O sistema, o nome definitivo, os SVGs e o manual visual em PDF ainda serão produzidos nas etapas correspondentes.

# Direção do negócio

**Cliente inicial:** proprietário de restaurante de uma unidade que atende buffet por peso e monta marmitas durante o almoço. Priorizar os estabelecimentos conhecidos pelo fundador, com acesso à operação e disposição para testar.

**Problema de entrada:** o fundador relata perda de informação entre atendente, montagem e entrega, compras sem registro estruturado e ausência de dados sobre custo e porção da marmita. A sócia quer reduzir o tempo preso à montagem. Não há medição que comprove CMV alto, prejuízo da marmita ou subsídio pela venda por quilo; essas são hipóteses.

**Proposta de valor para testar:** “Do pedido à entrega, sem perder os detalhes. Mais controle da marmita, do caixa e do custo.” A operação pela rede local sustenta essa proposta quando falta internet; integração fiscal é a prioridade comercial a validar.

O valor inicial será medido por pedidos entregues completos, exclusões respeitadas, menos correções, tempo de montagem e minutos de intervenção da sócia. Medir também variação de porções, cobertura do cadastro de custos e diferença de fechamento. O KDS não monta comida nem garante redução de pessoal; padronização e treinamento devem ser testados antes de prometer liberação da sócia.

Buffet e marmita têm fluxos diferentes. O prato servido pelo próprio cliente pode ir diretamente à pesagem e ao caixa, sem ticket de preparo. O KDS serve à montagem das marmitas, pedidos especiais e, posteriormente, reposição de cubas. Forçar todos os pratos do buffet a entrar na fila da cozinha criaria trabalho desnecessário.

Dark kitchens, cafeterias, bistrôs, pizzarias, hamburguerias e franqueadoras permanecem no mercado futuro. Não devem ampliar os requisitos da primeira versão sem demanda comprovada.

# Concorrência e oportunidade

| Referência | Evidência pública consultada | Consequência para o negócio |
|---|---|---|
| Saipos | Divulga plano a partir de R$ 240,79/mês e oferta com financeiro, estoque, fiscal e KDS. | “Ter todos os módulos” não será uma diferenciação suficiente. |
| Anota AI | Publica mensalidades de R$ 99,99 a R$ 299,99 conforme faixa de pedidos, teste de sete dias e recursos de PDV/KDS, com condições próprias. | É necessário comparar escopo e custo total, não apenas preço anunciado. |
| Goomer | Apresenta entrada gratuita no cardápio digital com limite e cobrança por excedentes. | Freemium já existe na categoria; gratuidade sozinha não explica a preferência do cliente. |

Fontes oficiais consultadas em 30/11/2026: [Saipos](https://saipos.com/planos-e-precos), [Anota AI](https://anota.ai/blog/precos-e-planos/) e [Goomer](https://goomer.com.br/blog/conheca-os-planos-da-goomer). Preços e condições precisam ser reconfirmados em uma comparação comercial.

A oportunidade proposta é uma hipótese: facilitar a rotina do almoço de buffet e marmitas, com instalação assistida, funcionamento local e aprendizado próximo dos proprietários. O benefício deve superar também papel, planilha e WhatsApp, não só outro software.

Não há, neste momento, evidência para estimar participação de mercado ou afirmar adequação de mercado. O acesso do fundador aos primeiros clientes é a vantagem inicial mais concreta.

# Ecossistema dividido por responsabilidade

| Pilar | Primeira entrega | Evolução após uso real |
|---|---|---|
| Operação e PDV | Marmita fixa de tamanho padrão, venda por peso, pedido único, KDS e conferência de marmita/bebida na entrega. Emissor atual preservado no piloto. | PDV completo, mesas, balança integrada, pagamentos e canais externos. |
| Financeiro e controle | Abertura, recebimentos declarados, sangrias/suprimentos e fechamento contado; confrontar com relatórios disponíveis da maquininha e emissor. | Contas a pagar/receber, liquidação, taxas, conciliação e fluxo de caixa. |
| Tributário | Identificar UF e emissor, verificar acesso e custo da integração desde a descoberta; PDV com fiscal é a hipótese principal de receita. | Emissão por provedor compatível e exportação ao contador. Não construir motor tributário próprio inicialmente. |
| Compras e estoque | Registrar compras e custos prioritários, amostrar porções e rendimento, registrar sobras; ficha técnica enxuta antes de alegar margem. | Entradas, inventário, perdas, custo médio, compras e comparação de custo teórico versus consumo real. |
| Gestão da equipe | Contas individuais, papéis, autoria das ações e checklist curto de abertura/fechamento. | Treinamento e padrões por função. Folha e ponto ficam fora do MVP. |
| Inteligência | Pedidos, tempos de montagem, cancelamentos e sobras registrados. | Indicadores por produto, margem estimada, tendências e alertas explicáveis. IA não é requisito inicial. |

Não anunciar os seis pilares como disponíveis na landing page. Cada capacidade terá estado claro: proposta, em desenvolvimento, em piloto ou disponível.

