# MVP operacional

A primeira versão atende uma loja, um computador servidor/caixa e uma tela de cozinha na mesma rede. O papel de servidor precisa ser confirmado em um computador que permaneça ligado durante todo o turno.

| Entrega | Comportamento obrigatório |
|---|---|
| Acesso | Proprietário, atendente e cozinha usam contas próprias; cozinha não altera preços nem fechamento. |
| Cardápio | Marmitas por tamanho, itens adicionais, observações e disponibilidade do dia. Preço e descrição são preservados no pedido histórico. |
| Pedido | Criar, revisar e confirmar um pedido com identificador único. Repetir um envio não cria outro pedido. |
| KDS | Exibir fila, horário, observações e estados recebido, em montagem, pronto e retirado. Pedido confirmado deve reaparecer após recarregar a tela. |
| Alteração e cancelamento | Após envio, a cozinha recebe uma alteração visível. Cancelamento exige motivo; cozinha confirma ciência quando a montagem começou. |
| Turno | Registrar retirada, total operacional, pagamento declarado e divergência de conferência com o sistema atual. Não chamar esse registro de conciliação bancária. |
| Produção e sobras | Registrar por preparação a quantidade produzida, unidade, sobra e descarte. Pesagem é informada pelo operador no início. |
| Exportação e recuperação | Exportar registros necessários, executar backup e demonstrar restauração em ambiente separado. |

**Modo de introdução:** observar o fluxo atual e testar com dados sintéticos; depois fazer um acompanhamento de amostra autorizado; só então usar o produto no fluxo real de marmitas. O sistema fiscal existente permanece em uso. A duplicação temporária de registros deve ser medida e reduzida; se aumentar o trabalho líquido, o piloto precisa mudar.

Um fechamento de amostra não representa o faturamento inteiro da loja. Cada relatório deve informar se cobre todos os pedidos, apenas marmitas ou uma amostra.

Para buffet por peso, o primeiro piloto pode registrar o total consolidado do sistema atual e o diário de produção. Uma frente de venda por peso só entra após conferir balança, regras de tara, arredondamento e fiscal.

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

