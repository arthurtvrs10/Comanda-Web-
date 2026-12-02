# Comece pela operação

Comanda by Varthex é o produto escolhido para organizar restaurantes, começando por buffet por peso e marmitas. O fundador conhece estabelecimentos no DF e em Goiás, tem experiência em Java e dispõe de R$ 500 no total inicial. O primeiro valor a provar é reduzir falhas entre atendimento, montagem e entrega; economia e margem ainda precisam de medição.

## Onde trabalhar

- `src/main/java`: regras de aplicação e acesso.
- `src/main/resources/db/migration`: evolução do banco.
- `src/main/resources/static`: landing e telas locais.
- `src/test`: verificações automatizadas.
- `scripts`: build, execução, backup e restauração.
- `docs/03-marca/comanda`: identidade e cores propostas.
- `docs/07-qualidade`: critérios e evidências.
- `materiais-originais`: histórico preservado; não editar como documentação corrente.

## Vocabulário

FIXED é marmita montada pela equipe, sem tamanhos inventados. KG é refeição montada pelo cliente, pesada e sem tarefa de cozinha. DRINK é bebida a conferir junto com a entrega. READY não significa pago ou entregue. Recebimento declarado não é transação confirmada pela adquirente. Custo estimado não é CMV ou lucro líquido.

## Rotina de desenvolvimento

Ler README, ADR e regras do MVP. Criar alteração pequena, preservar compatibilidade e executar build/testes. Validar o fluxo no navegador com dados fictícios. Nunca incluir senhas, certificados, banco real ou dumps no controle de versão. Não usar cadastro de cliente real para demonstrar a interface.

Este diretório ainda não é repositório Git. Não há commit desta implementação; inicialização/remoto devem ser definidos pelo fundador. O histórico de commits das skills pertence ao repositório original das skills.

## Quem decide

Fundador aprova negócio, gastos, identidade e lançamento. Produto organiza critérios; CTO registra decisões; desenvolvimento implementa; QA confronta critérios com evidências; operação verifica instalação e restauração. Esses são papéis de trabalho, não pessoas ou agentes que já executaram avaliações independentes.
