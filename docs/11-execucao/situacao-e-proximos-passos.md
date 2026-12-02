# Situação do projeto e condições para lançamento

Atualização: 01/12/2026. Há uma primeira aplicação executável; ainda não há autorização técnica para uso em produção.

## Implementado nesta rodada

Java/Spring Boot com persistência local, migrações, autenticação e funções; catálogo; pedido com marmita, bebida e exclusões; venda por kg manual; KDS por consulta periódica; alteração com nova ciência; conferência antes de entrega; recebimentos parciais/mistos e troco declarado; abertura/fechamento de turno; suprimento/sangria; compras; produção/sobras/descarte; estimativa de uma preparação com custo incompleto explícito; auditoria e exportação parcial; landing local e minutas informativas; scripts de build e recuperação.

## O que falta e por que não é apenas código

| Prioridade | Entrega | Responsável por função | Critério de conclusão |
| --- | --- | --- | --- |
| P0 | Validar PostgreSQL, reinício, backup e restauração | Desenvolvimento/operação | Migrações e mesmos cenários passam no banco alvo; restauração reconciliada |
| P0 | Testar LAN sem internet, tela de cozinha e máquina piloto | Operação/fundador | Pedido confirmado persiste; KDS recupera fila; sem CDN ou dependência externa |
| P0 | Homologar recuperação local e limitação por IP já implementadas; revisar permissões de leitura | Segurança/desenvolvimento | Contas revogadas perdem acesso; matriz de dados e funções validada |
| P0 | Validar alterações reais, estornos e cancelamento pago | Produto/desenvolvimento/QA | Fluxo financeiro auditado, sem apagar recebimentos; procedimento fiscal alinhado |
| P0 | Certificados HTTPS, serviço automático, logs e contas restritas do banco | Operação | Instalação reproduzível e recuperação após reinício |
| P0 | Escopo fiscal da loja | Fundador/contador | Identificar emissor atual e procedimento válido; piloto não substitui emissão |
| P1 | Fiscal via API ou emissor futuro | CTO/fundador/contador | Prova homologada DF e GO; timeout reconciliado; XML/protocolo recuperáveis |
| P1 | Catálogo editável, versão de composição e histórico paginado | Produto/desenvolvimento | Mudanças não alteram pedidos antigos, busca e relatórios sem cortes ocultos |
| P1 | Ficha técnica completa, inventário e CMV | Produto/dados | Unidades, rendimento e inventários conciliados; não confundir estimativa com CMV |
| P1 | Marca e lançamento | Fundador/design/jurídico | Verificar nome e domínio, aprovar arte-final, definir fornecedor e política de dados |
| P1 | Freemium e oferta paga | Fundador/comercial | Custos de suporte/fiscal conhecidos, limite sustentável e interesse concreto |
| P2 | Indicação, blog, parceiros, franqueadoras e inteligência | Produto/comercial | Fluxo central adotado e evidência de demanda; sem ampliar ERP por antecipação |

## Plano de campo

Escolher uma loja; inventariar computador, rede e balança; observar um almoço; registrar volume, erros e tempo da sócia. Rodar cenário sintético acompanhado, depois uso controlado autorizado. Comparar frequência de bebida esquecida, exclusão perdida, retrabalho, tempo de atendimento e suporte do fundador. Não atribuir variação de lucro ao sistema sem dados de custo e contexto.

## Escopo de aprovação

O pacote entregue permite desenvolver e demonstrar o fluxo. Não equivale a ERP completo, PDV fiscal homologado, adequação ao mercado ou marca registrada. Não houve contratação, publicação, push ou emissão fiscal. O restante dependente de ambiente, credenciais, dados e escolhas comerciais está explicitado acima; não foi marcado como concluído.
