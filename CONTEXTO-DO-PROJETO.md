> Atualização de implementação em 01/12/2026: a marca escolhida é Comanda by Varthex e já existe um protótipo executável. Este documento preserva o planejamento anterior. Consulte o README e a ADR-001 para o estado implementado; recomendações anteriores não são evidência de funcionalidade pronta.

# Contexto do projeto

## Objetivo e restrições confirmadas

Criar um sistema para o setor de alimentação, começando por restaurantes de buffet por peso e marmitas aos quais o fundador já tem acesso. Experiência principal em Java/Spring Boot. Orçamento total inicial de R$ 500. Os estabelecimentos têm computador e rede local; a cozinha deve continuar funcionando quando a conexão externa cair.

## Diagnóstico relatado

- Marmita de tamanho padrão e preço fixo, montada pela funcionária; também há venda por kg quando o cliente monta.
- Esquecem bebidas e exclusões de ingredientes solicitadas. Alterações são transmitidas pelo atendente e às vezes se perdem.
- Não há cálculo de custo/CMV ou peso médio conhecido. A hipótese de prejuízo na marmita fixa e compensação pelo kg ainda não foi comprovada.
- Compras e produção são decididas visualmente; não há registro de descarte relatado.
- O fechamento acontece ao fim do dia; falta de conciliação é uma suspeita do fundador, ainda não verificada.
- Há emissor fiscal no computador e maquininhas, sem PDV segundo o relato.
- A sócia quer reduzir o tempo dedicado à montagem. Software não elimina montagem física; padronização e treinamento precisam ser testados.
- Interesse relatado em pagar por PDV com fiscal integrado, sem preço ou contrato confirmado.

## Direção de produto

Pedido único com alimentos, bebidas e exclusões; montagem no KDS; conferência de entrega; recebimento e fechamento separados. Venda por kg não gera montagem desnecessária. Medir custos por preparação/rendimento e porção, além da embalagem, antes de concluir sobre margem.

Arquitetura recomendada: monólito modular Java/Spring Boot, interface web servida pela aplicação e PostgreSQL no computador da loja. Uma fonte de verdade local. Serviços em nuvem e integrações ampliadas são evolução posterior. Offline depende de energia, servidor e rede local ativos.

Preservar emissor fiscal durante o piloto e investigar sua integração desde a descoberta, pois PDV com fiscal é a principal hipótese de receita. Não prometer contingência fiscal, compatibilidade de balança ou aplicativo em maquininha sem validação.

Freemium com entrada controlada. Recursos pagos e preços precisam de custos reais de suporte/integração e validação comercial. Os preços exploratórios anteriores não são ofertas aprovadas.

## Pendências

- Cidade e UF, programa emissor fiscal e tipo de documento.
- Preço da marmita fixa e do kg, custos e rendimento.
- Modelo da balança e impressora, capacidade do computador e tela disponível para a cozinha.
- Horas semanais disponíveis do fundador.
- Nome, relação com a Varthex e direção de marca.

## Estado do trabalho

Há plano, diagnóstico relatado, arquitetura proposta, critérios e documentos comerciais. Não houve implementação, instalação em restaurante, entrevista presencial pelo assistente, medição de custos, homologação, escolha de nome, logo final ou PDF de identidade. Não inventar validações já realizadas.

Próximo passo: identificar equipamento e emissor, observar um turno e executar a medição inicial. A primeira prova técnica é pedido com bebida e exclusão → montagem → conferência, funcionando na rede local sem internet externa.

## Organização das cópias

O chat original é destinado ao projeto local App Web Restaurantes. Uma cópia do histórico é destinada ao projeto de mesmo nome no ChatGPT. O plano editável permanece em https://chatgpt.com/space/page_be206e1d2f048191a8c79e346b2f75df. Cada cópia evolui separadamente; este arquivo registra o contexto no momento da migração.
