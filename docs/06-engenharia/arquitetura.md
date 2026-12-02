> Atualização de implementação em 01/12/2026: a marca escolhida é Comanda by Varthex e já existe um protótipo executável. Este documento preserva o planejamento anterior. Consulte o README e a ADR-001 para o estado implementado; recomendações anteriores não são evidência de funcionalidade pronta.

# Arquitetura recomendada

**Decisão técnica:** monólito modular local, com Java/Spring Boot, PostgreSQL e interface web servida pela mesma aplicação. Usar Spring MVC/Thymeleaf com JavaScript pontual no início para aproveitar a experiência do fundador e evitar um segundo servidor de frontend. Escolher versões suportadas e compatíveis no início da implementação, após verificar o computador piloto.

O Spring Boot permite servir recursos estáticos e páginas pela própria aplicação, o que favorece essa distribuição simples. [Documentação oficial](https://docs.spring.io/spring-boot/reference/web/servlet.html).

```mermaid
flowchart TD
  A["Caixa no navegador"] --> B["Spring Boot no computador da loja"]
  C["KDS no navegador da cozinha"] --> B
  D["Gestor na rede local"] --> B
  B --> E["PostgreSQL local"]
  B --> F["Eventos persistidos e auditoria"]
  E --> G["Backup em destino separado"]
  B -. "Integrações futuras" .-> H["Provedor fiscal e pagamentos"]
  B -. "Sincronização futura" .-> I["Painel e serviços em nuvem"]
  J["Landing page pública"] --> K["Contato e diagnóstico"]
```

A landing page é independente. Uma falha no site público não interrompe a cozinha. O sistema operacional não depende de API em nuvem para login, cardápio, criação de pedido ou uso do KDS.

**Módulos internos:** identidade e loja; catálogo; pedidos; cozinha; produção; turno e recebimentos declarados; relatórios; auditoria; adaptadores externos. Limites por pacote e serviço de aplicação; nenhum módulo altera diretamente tabelas de outro sem uma operação definida.

**Alternativas descartadas neste estágio:** microsserviços aumentariam instalação e manutenção; uma aplicação exclusivamente em nuvem violaria a operação sem internet; um aplicativo nativo em cada dispositivo ampliaria distribuição e suporte. A interface web local é a escolha mais compatível com o cenário informado.

# Operação sem internet e recuperação

O requisito é continuar funcionando sem a conexão externa **enquanto computador servidor, energia e rede local estiverem disponíveis**. Isso não significa continuar com o roteador desligado ou com o servidor avariado.

- O computador da loja executa aplicação e banco como serviços, com inicialização automática e procedimento de recuperação. Não usar o servidor de desenvolvimento na operação.

- Reservar o endereço local do servidor no roteador. Confirmar sinal na cozinha e ausência de isolamento entre os dispositivos operacionais.

- Empacotar fontes, scripts e estilos localmente; nenhuma CDN é necessária para abrir as telas.

- Manter sessões e credenciais locais. Não exigir verificação por SMS, autenticação remota ou consulta de licença a cada pedido.

- Banco restrito ao próprio computador; aplicação acessível somente pela rede operacional. Não abrir portas no roteador para acesso público.

- Definir HTTPS e instalação de confiança nos dispositivos do piloto antes do uso real; não instruir a equipe a ignorar avisos de certificado. Separar a rede de clientes da rede operacional.

- KDS desconectado mostra aviso persistente. Ao reconectar, recupera o estado do servidor. O navegador não assume que o que tem em memória é o estado atual.

**Persistência e eventos:** gravar pedido e evento na mesma transação; só depois notificar o KDS por SSE. Eventos possuem identificador e versão. Reentrega é possível, e a interface elimina duplicatas. Ao reconectar, carregar estado atual com posição de eventos e recuperar os eventos seguintes sem lacunas; manter consulta periódica como alternativa. SSE não é a fonte de verdade.

**Concorrência:** usar chave de idempotência por loja/operação e versão do pedido para impedir confirmação duplicada e atualizações silenciosamente conflitantes. A entrega de evento não autoriza imprimir ou cobrar novamente.

**Contingência:** se energia, servidor ou rede local falharem, usar o procedimento manual acordado e reconciliar depois por referência única. Pagamentos online, pedidos externos e emissão fiscal têm suas próprias dependências. Não prometer que também funcionam offline.

**Backup:** definir retenção e destino separado do disco principal, proteção da cópia e teste de restauração. Começar com cópias automáticas por turno e política documentada, ajustando a frequência ao volume e à perda máxima aceitável. PostgreSQL documenta exportação e restauração; copiar arquivos de banco em uso não substitui um processo apropriado. [Documentação](https://www.postgresql.org/docs/current/backup-dump.html). O objetivo de recuperação será medido no piloto, não anunciado como garantia antes do teste.

# Dados e evolução para nuvem

Entidades iniciais: estabelecimento, instalação, usuário, permissão, turno, item de cardápio com modalidade fixa/kg, composição e versão, exclusão solicitada, pedido e itens, evento de pedido, tarefa de montagem, conferência de entrega por item, lote/preparação, compra e unidade, amostra de porção, embalagem, sobra/descarte, recebimento declarado, movimento de caixa, fechamento, referência fiscal e auditoria. Separar custo observado de custo estimado e preservar a data de cada medição.

Todos os dados pertencem a uma loja. Mesmo com uma base local por estabelecimento, manter identificadores globais, loja explícita e migrações versionadas. Isso facilita exportação e sincronização futura, sem fingir que a arquitetura multiempresa já está pronta.

O primeiro piloto terá **uma fonte de verdade local**, sem escrita concorrente de pedidos na nuvem. Depois, adicionar envio de eventos e relatórios para um painel remoto, com credenciais por instalação, outbox persistente, tentativas limitadas e deduplicação.

Pedidos vindos da nuvem exigirão uma etapa adicional: roteamento ao servidor local, confirmação de recebimento e decisão sobre o que acontece quando a loja está offline. Não aceitar pedidos externos indefinidamente sem indicar indisponibilidade.

Para bases compartilhadas futuras, combinar autorização no aplicativo, filtros obrigatórios e políticas de isolamento no banco. PostgreSQL oferece Row-Level Security, mas proprietários da tabela e papéis privilegiados exigem cuidados; não usar conta superusuária no caminho da aplicação nem tratar RLS como substituta dos testes de isolamento. [Documentação](https://www.postgresql.org/docs/current/ddl-rowsecurity.html).

Não incluir agora Kafka, Kubernetes, Redis, data lake ou múltiplas bases distribuídas. Adicionar componentes somente diante de uma necessidade medida.

