# Validação do protótipo — 01/12/2026

Parecer: apto para demonstração local com dados sintéticos. **Não liberado para produção.**

## Testes automatizados

20 testes passaram, zero falhas, erros ou ignorados: 15 em WorkflowTest e 5 em OperationsTest. Ambiente Java 21, Spring Boot 3.5.16, H2 em modo PostgreSQL. Isso não comprova compatibilidade com PostgreSQL real. Relatórios XML em `evidencias/TEST-*.xml`.

| Área | Evidência e resultado | Limite |
| --- | --- | --- |
| Pedido e entrega | Fluxo completo, bebida obrigatória na conferência, pagamento exigido | Cenários sintéticos |
| Alterações | Exclusão exige nova ciência; versão antiga rejeitada | Mudança de itens e estorno ainda fora do escopo |
| Preço e peso | Snapshot de preço, arredondamento e entradas inválidas | Balança não integrada |
| Reenvio e concorrência | Criação concorrente gera um pedido; replay de pagamentos e conflito de conteúdo | Sem teste de carga prolongado |
| Acesso | CSRF, funções, sessão revogada, último proprietário e bloqueio de login | Não equivale a auditoria completa de segurança |
| Caixa | Turno único; dinheiro esperado, troco, suprimento e sangria | Conciliação bancária não implementada |
| Compras e produção | Reenvio de compra/lote; limites de sobra e descarte | Sem estoque contábil automático |
| Custo | Custo ausente permanece incompleto | Não calcula CMV real do período |
| Histórico | Pedidos ativos preservados após 201 encerrados | Paginação geral ainda pendente |

## Navegador e visual

Fluxo executado em Microsoft Edge: login, marmita com exclusão de cebola, refrigerante, montagem, pronto, registro declarado de Pix, conferência dos dois itens e entrega. Resultado aprovado e sem erros JavaScript registrados. Capturas em 1440 px e 390 px; landing sem transbordamento horizontal no celular. As telas e o resultado estão em `evidencias/`.

A revisão encontrou e corrigiu seletor de exclusões, contraste da legenda na landing e textos com codificação incorreta. Logo, variantes e três páginas do manual foram renderizadas e inspecionadas. A tentativa de revisão visual por segundo agente não ficou disponível por limite de uso; não houve revisão independente.

## Condições não verificadas

PostgreSQL e restauração real; falha de energia; LAN do restaurante sem internet; HTTPS nos dispositivos; serviço automático; carga sustentada; acessibilidade com leitor de tela; homologação fiscal DF/GO; integração com balança e maquininha. Reinícios locais reutilizaram o banco H2, mas isso não constitui ensaio formal de recuperação ou medição de RPO/RTO.

## Decisão de liberação

Manter uso de desenvolvimento/demonstração. Antes do piloto operacional, concluir os itens P0 em `../11-execucao/situacao-e-proximos-passos.md`, com evidência no computador e rede da loja. Registrar procedimento para cancelamento pago/estorno e emissão fiscal. Nenhuma redução de custo ou margem foi comprovada com dados reais.

## Repositório

`git status` confirmou que esta pasta não é um repositório Git. Não houve inicialização, commit ou push.
