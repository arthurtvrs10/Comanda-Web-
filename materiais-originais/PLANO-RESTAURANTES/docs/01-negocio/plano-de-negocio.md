A recomendação é começar com um produto local para restaurantes de buffet por peso e marmitas, usando Java/Spring Boot e os equipamentos existentes. A primeira entrega deve organizar pedidos de marmita, a montagem na cozinha e o registro do turno, mantendo o sistema fiscal atual. O ecossistema completo será construído por etapas a partir do uso real.

Base confirmada em 30 de novembro de 2026: o fundador domina Java/Spring Boot, conhece estabelecimentos desse perfil e dispõe de R$ 500 no total para começar. Há computadores e rede local nos restaurantes; equipamento fiscal, balança, capacidade do computador e tela disponível para a cozinha ainda precisam ser identificados. Cidade, disponibilidade semanal e relação da marca com a Varthex continuam em aberto.

Este plano define negócio, arquitetura, MVP e lançamento. O sistema, o nome definitivo, os SVGs e o manual visual em PDF ainda serão produzidos nas etapas correspondentes.

# Direção do negócio

**Cliente inicial:** proprietário de restaurante de uma unidade que atende buffet por peso e monta marmitas durante o almoço. Priorizar os estabelecimentos conhecidos pelo fundador, com acesso à operação e disposição para testar.

**Problema de entrada:** pedidos anotados de forma dispersa, montagem sem sequência visível e dificuldade de saber o que foi produzido, vendido e sobrou no turno. CMV alto, caixa e comunicação entre sistemas são dores a investigar, não resultados já comprovados nesses clientes.

**Proposta de valor para testar:** “Organize as marmitas e a cozinha do almoço, mesmo sem internet, e feche o turno com mais clareza.”

O valor inicial será medido por menos pedidos esquecidos, menos remontagens, menor trabalho de conferência e uso recorrente sem a presença do fundador. Não prometer redução percentual de desperdício ou aumento de lucro antes de medir.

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
| Operação e PDV | Catálogo, pedidos de marmita, KDS, retirada e registro operacional do turno. O fiscal existente continua responsável pela emissão. | PDV completo, mesas, balança integrada, pagamentos e canais externos. |
| Financeiro e controle | Conferência do que foi registrado no produto versus fechamento do sistema atual; formas de pagamento declaradas. | Contas a pagar/receber, liquidação, taxas, conciliação e fluxo de caixa. |
| Tributário | Identificar UF, regime, documentos e fornecedor atual; preparar fronteira de integração. | Emissão por provedor compatível e exportação ao contador. Não construir motor tributário próprio inicialmente. |
| Compras e estoque | Diário simples de produção e sobras; ficha técnica pequena no segundo incremento. | Entradas, inventário, perdas, custo médio, compras e comparação de custo teórico versus consumo real. |
| Gestão da equipe | Contas individuais, papéis, autoria das ações e checklist curto de abertura/fechamento. | Treinamento e padrões por função. Folha e ponto ficam fora do MVP. |
| Inteligência | Pedidos, tempos de montagem, cancelamentos e sobras registrados. | Indicadores por produto, margem estimada, tendências e alertas explicáveis. IA não é requisito inicial. |

Não anunciar os seis pilares como disponíveis na landing page. Cada capacidade terá estado claro: proposta, em desenvolvimento, em piloto ou disponível.

