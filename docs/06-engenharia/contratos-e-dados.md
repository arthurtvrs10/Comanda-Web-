# Contratos da primeira versão

API JSON sob `/api`, sessão local e token CSRF obtido em GET `/api/session`. Enviar o token no header retornado para mutações. 401: entrar novamente; 403: função sem permissão; 400: entrada inválida; 409: regra de negócio ou concorrência; 404: pedido ausente. A interface não deve tratar timeout como confirmação.

| Rota | Função | Contrato essencial |
| --- | --- | --- |
| GET /catalog, /orders, /orders/{id} | Usuário autenticado | Catálogo e operação da única loja |
| POST /catalog | Proprietário | name, mode FIXED/KG/DRINK, price decimal, ingredients separados por vírgula |
| POST /orders | Atendimento/proprietário | id UUID, reference, items com product, quantity, grams e exclusions |
| POST /orders/{id}/exclusions | Atendimento/proprietário | version, item, exclusions, reason; retorna nova versão |
| POST /orders/{id}/action | Conforme ação | version, action START/READY/DELIVER/CANCEL, checkedItems, reason |
| POST /orders/{id}/payments | Atendimento/proprietário | id UUID, method CASH/PIX/CARD, amount, tendered |
| GET /users | Proprietário | Lista de contas, função e situação; sem senhas |
| POST /users/{username} | Proprietário | enabled e password opcional; revoga sessões, protege último proprietário |
| POST /users | Proprietário | username, password, role OWNER/CASHIER/KITCHEN/DELIVERY |
| POST /costs | Proprietário | preparation, batchCost ou null, yieldGrams, portionGrams, packaging ou null |
| GET /report?date=YYYY-MM-DD | Proprietário | Dia UTC e recebimentos declarados por método |
| GET /export | Proprietário | Todos ativos + 200 encerrados, até 1000 eventos; não é backup |
| GET /operations | Proprietário | 30 turnos, 100 compras e 100 lotes recentes |
| POST /operations/shifts | Proprietário | id UUID, opening |
| POST /operations/shifts/{id}/close | Proprietário | counted; saldo esperado e diferença |
| POST /operations/movements | Proprietário | id UUID, shift, kind IN/OUT, amount, reason |
| POST /operations/purchases | Proprietário | id UUID, item, quantity, unit KG/L/UNIT, total, purchasedOn |
| POST /operations/batches | Proprietário | id UUID, preparation, producedGrams |
| POST /operations/batches/{id}/close | Proprietário | remainingGrams e discardedGrams; soma não excede produção |

O proprietário acumula permissões. START/READY: cozinha; DELIVER: entrega/atendimento; CANCEL: proprietário, sem recebimentos anteriores. Não há estorno nesta fatia; cancelamento pago é bloqueado, não apaga receita. Um turno deve estar aberto para novos recebimentos.

Tabelas e constraints: `src/main/resources/db/migration`. Banco por instalação com shop_id=1. Não usar como SaaS compartilhado. Preço monetário é decimal; só a apresentação no navegador usa Number. Compras e lotes não movimentam estoque automaticamente. Custo de uma preparação homogênea não representa receita completa, CMV do período ou margem líquida.

Pedidos, pagamentos, turnos, movimentos, compras e lotes preservam identificador em reenvio. Não trocar UUID após timeout. Cadastro de catálogo e estimativas não têm o mesmo protocolo: consultar registros antes de repetir um envio incerto. Futuro trabalho: idempotência universal, paginação, edição de catálogo com composição versionada, revisão das permissões de leitura por função. Desativação e troca de senha revogam sessões no próximo acesso; recuperação local do proprietário está documentada no guia de operação.
