# ADR 001 — Primeira implementação local

Estado: implementada para desenvolvimento, pendente de validação no restaurante. Atualização: 01/12/2026.

## Contexto e decisão

Uma loja, orçamento inicial de R$ 500, experiência em Spring Boot, computador e rede disponíveis. A primeira execução mantém um único processo Java, autenticação local e banco transacional. Java 21 e Spring Boot 3.5.16 foram encontrados instalados/cacheados e a versão do Boot consta na documentação oficial: https://docs.spring.io/spring-boot/3.5/system-requirements.html.

O frontend inicial é HTML/CSS/JS servido pelo Spring, sem framework adicional ou CDN. Isso substitui a proposta inicial de Thymeleaf nesta fatia: não há necessidade de renderização dinâmica no servidor além do login padrão. Não há build Node obrigatório.

O código está organizado em componentes de aplicação no mesmo pacote: autenticação, pedidos, API, operações e erros. Não declarar uma arquitetura modular completa já implementada. Extrair pacotes por domínio quando contratos e regras estabilizarem.

PostgreSQL segue como alvo do piloto. H2 em arquivo permite desenvolvimento sem Docker, explicitamente sem equivalência de homologação. Flyway aplica as migrações V1, V2 e V3. O perfil `pilot` exige PostgreSQL e HTTPS; padrão escuta somente 127.0.0.1.

## Atualização da cozinha

Consulta a cada cinco segundos, com aviso de desconexão. Todos os pedidos ativos são carregados; o histórico limita-se aos 200 encerrados mais recentes. Essa estratégia substitui SSE/outbox na primeira fatia, reduzindo partes móveis. A auditoria e a mutação são persistidas na mesma transação. SSE pode ser adicionado quando latência ou volume observado justificar; eventos de notificação nunca serão fonte de verdade.

## Concorrência

Criação e pagamentos utilizam bloqueio da loja e chaves UUID do cliente; versões protegem mudanças em pedido. O bloqueio da loja serializa transações curtas, aceitável como hipótese de uma loja pequena. Reconsiderar se teste de pico mostrar espera inaceitável. Pagamento não processa cartão/Pix: registra declaração do operador.

Pedidos guardam preço e descrição. Dinheiro usa BigDecimal e arredondamento HALF_UP por item. Venda por kg utiliza gramas líquidas informadas manualmente, com quantidade 1; não há integração de balança. Alteração de exclusões reabre NEW e zera ciência. Entrega exige READY, todos os itens conferidos e pagamento completo, salvo autorização justificada do proprietário.

## Consequências e alternativas

Não há nuvem, sincronização multiempresa, microsserviços ou mensageria. O servidor local é ponto único de falha. Backup separado e contingência manual são necessários. Monólito em nuvem não atenderia queda da conexão externa; apps nativos ampliariam distribuição e suporte.

Não há migração automática do banco H2 para PostgreSQL. O piloto deve iniciar com base PostgreSQL nova e catálogo aprovado; dados sintéticos ficam no ambiente de teste. Backups anteriores são preservados. Rollback de aplicação só com schema compatível; se incompatível, restaurar backup em base separada e reconciliar operações posteriores antes da troca.

