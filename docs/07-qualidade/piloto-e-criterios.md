# Plano de descoberta e critérios do piloto

**Visita inicial em três estabelecimentos acessíveis:** observar um turno e registrar sequência real, volume aproximado, exceções, custos de retrabalho e quem decide a compra. Perguntar sobre o último incidente concreto, não só se o dono “gostaria de um sistema”.

Inventário: sistema operacional, memória/espaço do computador, disponibilidade para instalação, horários de suspensão, roteador, sinal na cozinha, dispositivo de tela, modelo da balança/impressora, sistema fiscal, UF e contato do contador. Não solicitar credenciais fiscais por chat.

Escolher primeiro uma loja com operador responsável, permissão para testar e possibilidade de acompanhar o turno. Depois ampliar a três, se o processo for repetível.

**Critérios operacionais propostos:**

- Nenhum pedido confirmado perdido ou duplicado nos cenários de teste.

- Retirar somente o acesso à internet durante um ensaio e continuar criando, preparando e retirando pedidos na rede local.

- Interromper a rede do KDS: aviso visível, reconexão e recuperação completa da fila.

- Reiniciar aplicação e computador: pedidos confirmados persistem e o serviço volta conforme o procedimento.

- Restaurar backup em ambiente separado e reconciliar a contagem.

- Testar permissão, cancelamento após início da montagem, repetição de clique e fechamento de amostra.

- Confirmar a separação do fluxo fiscal existente.

## Testes derivados do relato

- Pedido contém marmita e refrigerante: marcar comida pronta não conclui entrega da bebida. A tela identifica a pendência e só registra entrega completa após conferência ou exceção justificada.

- Cliente pede exclusão de um ingrediente: a exclusão aparece de forma estruturada no atendimento e na montagem, sem depender apenas de texto livre.

- Atendente altera exclusão durante a montagem: a cozinha recebe a nova versão e confirma ciência; uma conferência antiga não valida o pedido modificado.

- Dois operadores tentam concluir a mesma entrega: preservar uma conclusão consistente e a autoria, sem duplicar recebimento.

- Cliente monta por kg: registrar peso líquido e preço vigente sem gerar tarefa de montagem; bebida e pagamento continuam vinculados ao pedido.

- Pagamento pode ocorrer antes ou depois da montagem conforme a regra acordada; separar preparo, entrega e recebimento. Definir quem pode liberar pedido ainda não pago.

- Sem internet externa: atendente, cozinha e entrega continuam na rede local. Sem acesso ao servidor local: exibir desconexão e não inventar confirmação.

- Custo de proteína ausente: mostrar estimativa incompleta, não custo zero. Marmitas com o mesmo peso e proporções diferentes devem resultar em custos diferentes quando os dados assim indicarem.

- Fechamento: valores esperados, contagem de dinheiro e recebimentos declarados por método permanecem distinguíveis. Relatório da maquininha deve ser confrontado, não presumido igual.

- Fiscal: um timeout não autoriza nova emissão às cegas; consultar/reconciliar pela referência antes de repetir, conforme contrato do provedor. Executar essa prova somente após acesso autorizado ao ambiente de testes.

**Critérios de negócio propostos:** após treinamento, usar o fluxo em pelo menos quatro de cinco dias de operação comparáveis; obter relatos acompanhados de exemplos sobre utilidade; medir retrabalho de digitação; registrar suporte em minutos por loja/semana. O dono deve conseguir concluir a rotina sem o fundador ao lado.

Esses critérios são instrumentos de decisão do piloto, não prova estatística de adequação ao mercado. Antes de escalar, observar retenção de várias semanas, valor repetido e disposição concreta para contratar recursos pagos.

