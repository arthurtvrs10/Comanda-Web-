# MVP operacional

A primeira versão atende uma loja, um computador servidor/caixa e uma tela de cozinha na mesma rede. O papel de servidor precisa ser confirmado em um computador que permaneça ligado durante todo o turno.

| Entrega | Comportamento obrigatório |
|---|---|
| Acesso | Contas individuais para proprietário, atendente, montagem e entrega; permissões por função e autoria das ações. A mesma pessoa pode acumular funções. |
| Catálogo | Uma marmita fixa de tamanho padrão com composição do dia e exclusões estruturadas; itens por kg e bebidas separados. Sem impor tamanhos P/M/G não existentes. |
| Pedido único | Capturar todos os itens, quantidades, exclusões e preço no atendimento. Identificador único, confirmação visual e idempotência. |
| KDS | Mostrar o que montar e o que excluir em destaque. Alteração posterior gera nova versão e confirmação de ciência pela montagem. |
| Conferência de entrega | Separar pronto para montagem de entregue ao cliente. Exibir marmita e bebida no mesmo pedido; exigir conferência antes de concluir, com exceção justificada e auditada quando necessária. |
| Venda por peso | Registrar leitura e origem, peso líquido e preço/kg, após verificar procedimento e balança. Item já montado pelo cliente não entra na fila de preparo. |
| Caixa | Abertura, pagamento declarado por método, troco, suprimentos, sangrias, cancelamento e fechamento esperado versus contado; pagamento parcial ou misto preserva o saldo. |
| Custo e padrão | Cadastro enxuto de compras, unidade, rendimento, embalagem e amostra de porções. Mostrar custo estimado e cobertura dos dados; dado ausente nunca vira custo zero. |
| Produção e sobras | Registrar preparação, quantidade/unidade, sobras e descarte sem dupla contagem. |
| Fiscal | Identificar provedor e testar integração autorizada; manter emissão existente durante validação. Pedido, pagamento e autorização fiscal têm estados separados. |
| Exportação e recuperação | Exportar, realizar backup e demonstrar restauração sem perda ou duplicação de pedidos confirmados. |

**Modo de introdução:** não há PDV atual segundo o relato, apenas emissor fiscal no computador e maquininhas. Observar o trabalho real, testar dados sintéticos e introduzir PDV operacional/KDS com o emissor preservado. Medir a digitação duplicada temporária. O piloto operacional prova fluxo e confiabilidade; a oferta paga de PDV com fiscal exige validação da integração. Não chamar redigitação manual no emissor de integração.

Um fechamento de amostra não representa o faturamento inteiro da loja. Cada relatório deve informar se cobre todos os pedidos, apenas marmitas ou uma amostra.

Para buffet por peso e marmita montada pelo cliente, registrar venda por kg no PDV operacional após validar leitura, tara e arredondamento; sem integração de balança, a origem manual fica explícita. A venda percorre pagamento e conferência, mas não a fila de montagem. A emissão fiscal continua no fluxo atual até a integração ser validada.

# Regras de domínio que evitam perdas

1. Separar estados de pedido, produção, pagamento e documento fiscal. “Pronto” não significa “pago”; “pago declarado” não significa transação confirmada por adquirente.

2. Valores monetários usam precisão decimal e política de arredondamento documentada; pesos usam unidade explícita, como gramas. Nunca usar ponto flutuante para total financeiro.

3. Em venda por peso, registrar peso líquido, preço por quilo e origem da leitura. A balança deve ser usada conforme o procedimento correto; evitar descontar tara novamente de um peso que já é líquido.

4. Pedidos mantêm cópia do preço, descrição e adicionais no momento da venda. Alterar o cardápio não altera vendas antigas.

5. Cancelamentos, estornos e correções geram histórico com motivo e autor; não apagam a evidência.

6. Receita de vendas, recebimento em caixa e repasse de cartão são fatos diferentes. Não mostrar saldo de conta bancária a partir de vendas declaradas.

7. Buffet misto por quilo não permite inferir automaticamente quais ingredientes cada cliente consumiu. Para custo, usar produção por lote, rendimento, estoque e inventário; não criar precisão artificial.

8. Ficha técnica gera custo teórico com custos e rendimentos informados. CMV por período exige estoque inicial, compras e estoque final comparáveis, além dos ajustes pertinentes. Sobra/descarte não deve ser descontado duas vezes quando já está refletido no consumo.

9. “Reposição de cuba” e “marmita do cliente” devem ser tipos de tarefa distintos se a reposição for incluída depois.

10. Se o cliente perder conexão com o servidor antes da confirmação, mostrar estado pendente e consultar o identificador antes de repetir. Nunca exibir confirmação apenas porque o botão foi clicado.

