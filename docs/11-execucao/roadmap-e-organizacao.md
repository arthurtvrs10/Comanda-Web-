# Sequência de execução

| Etapa | Entrega verificável | Condição para avançar |
|---|---|---|
| 1 Descoberta | Entrevistas, observação e inventário de uma loja prioritária | Relato inicial recebido; observar o fluxo, identificar UF/emissor e medir custos e porções |
| 2 Prova local | Spring Boot, banco, atendimento, KDS e conferência de pedido com bebida e exclusão | Pedido persiste, KDS recebe e fluxo funciona sem internet |
| 3 Fluxo de marmitas | Marmita fixa, venda por kg, pedido único, montagem, conferência e caixa | Cenários críticos passam com dados sintéticos |
| 4 Operação controlada | Instalação, backup, recuperação, acompanhamento de turno | Proprietário aceita o procedimento; fiscal permanece correto; sem perda de pedidos |
| 5 Gestão do turno | Compras prioritárias, rendimento, amostra de porções, sobras e fechamento contado | Registros são confiáveis e não ampliam o trabalho líquido |
| 6 Marca e presença | Nome escolhido, identidade enxuta e landing de piloto | Pesquisa do nome, arquivos verificados e comunicação fiel ao produto |
| 7 Aprendizado e receita | Prova fiscal, pilotos repetidos, custo de suporte e proposta paga de PDV com fiscal | Retenção, suporte sustentável e interesse comercial concreto |

Briefing de marca e pesquisa de nomes podem ocorrer em paralelo à descoberta; não devem atrasar a prova local. Nada obriga a desenvolver estoque completo ou financeiro avançado antes de colocar um pedido real na cozinha.

O cronograma será estimado após informar horas semanais disponíveis e verificar o equipamento. Com apenas um desenvolvedor, tratar uma entrega por vez e não prometer uma data de lançamento completo com base no número de agentes.

# Organização para novos integrantes

Estrutura proposta para o repositório do produto:

```text
README.md
docs/
  00-onboarding/visao-e-como-contribuir.md
  01-negocio/plano-e-hipoteses.md
  01-negocio/orcamento-e-freemium.md
  02-pesquisa/entrevistas-e-evidencias.md
  02-pesquisa/concorrentes-e-integracoes.md
  03-marca/briefing-e-naming.md
  03-marca/identidade/svg/
  03-marca/identidade/png/
  03-marca/manual/
  04-produto/mvp-e-criterios.md
  04-produto/regras-buffet-e-marmitas.md
  05-design/fluxos-e-componentes.md
  06-engenharia/arquitetura-e-decisoes.md
  06-engenharia/modelo-de-dados.md
  07-qualidade/testes-e-evidencias.md
  08-operacao/instalacao-backup-recuperacao.md
  09-comercial/landing-diagnostico-indicacao.md
  10-legal/inventario-de-dados-e-minutas.md
  11-metricas/pilotos-e-aprendizados.md
```

A estrutura é um mapa de documentação a produzir com a implementação, não a declaração de que todos os arquivos e testes já existem. Cada decisão terá data, motivo, alternativas e estado. O onboarding deve explicar cliente, produto, ambiente, vocabulário, fluxo de trabalho e limites atuais.

CEO acompanha prioridades e orçamento; Produto detalha critérios; CTO define e revisa arquitetura; Backend/Frontend implementam; QA verifica comportamento; Segurança e DevOps cuidam dos controles e recuperação; CMO, Design de Marcas e Conteúdo constroem posicionamento e comunicação; Vendas/CS organizam piloto; Dados verifica métricas.

**Próximo trabalho concreto:** identificar cidade/UF, emissor fiscal, balança e preços da marmita fixa e do kg; acompanhar o atendimento com a sócia e medir porções/custos. Em paralelo, detalhar a prova local pedido com exclusão e bebida → montagem → conferência de entrega, sem perder informações quando a internet cai.

