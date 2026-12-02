# Concorrência e oportunidade

| Referência | Evidência pública consultada | Consequência para o negócio |
|---|---|---|
| Saipos | Divulga plano a partir de R$ 240,79/mês e oferta com financeiro, estoque, fiscal e KDS. | “Ter todos os módulos” não será uma diferenciação suficiente. |
| Anota AI | Publica mensalidades de R$ 99,99 a R$ 299,99 conforme faixa de pedidos, teste de sete dias e recursos de PDV/KDS, com condições próprias. | É necessário comparar escopo e custo total, não apenas preço anunciado. |
| Goomer | Apresenta entrada gratuita no cardápio digital com limite e cobrança por excedentes. | Freemium já existe na categoria; gratuidade sozinha não explica a preferência do cliente. |

Fontes oficiais consultadas em 30/11/2026: [Saipos](https://saipos.com/planos-e-precos), [Anota AI](https://anota.ai/blog/precos-e-planos/) e [Goomer](https://goomer.com.br/blog/conheca-os-planos-da-goomer). Preços e condições precisam ser reconfirmados em uma comparação comercial.

A oportunidade proposta é uma hipótese: facilitar a rotina do almoço de buffet e marmitas, com instalação assistida, funcionamento local e aprendizado próximo dos proprietários. O benefício deve superar também papel, planilha e WhatsApp, não só outro software.

Não há, neste momento, evidência para estimar participação de mercado ou afirmar adequação de mercado. O acesso do fundador aos primeiros clientes é a vantagem inicial mais concreta.

# Integrações por prioridade

| Integração | Decisão para o piloto | Evidência ou condição para avançar |
|---|---|---|
| Balança | Usar a leitura existente e entrada controlada quando necessária; identificar modelo antes de desenvolver. | Porta, protocolo, cabo, firmware, peso estável, tara e unidade devem ser testados no equipamento real. |
| Impressora | KDS é o caminho principal; usar impressão existente quando necessária. | Modelo, conexão, driver e procedimento de reimpressão. Não prometer impressão silenciosa universal pelo navegador. |
| Fiscal | Prioridade de descoberta e prova comercial: identificar UF, emissor e custo de integração agora; preservá-lo no piloto. | Oferta de PDV com fiscal somente após validar emissão, rejeição, repetição segura, cancelamento, armazenamento e contingência aplicáveis. |
| SmartPOS | Fora da primeira entrega. | Acesso comercial, terminal de teste, SDK, homologação e custos reais. |
| Pix e cartão | Registrar recebimento declarado; transação ocorre no meio existente. | Integração posterior por provedor, com idempotência e conciliação. Comprovante visual não comprova liquidação. |
| iFood e outros canais | Adiar salvo requisito decisivo do piloto. | Acesso às APIs, homologação, mapeamento de pedidos/status e testes de repetição e cancelamento. |
| WhatsApp | Conversa manual para aquisição e suporte, sem robô obrigatório. | Automação futura depende de acesso, custos e regras do canal. |

Fabricantes publicam protocolos diferentes: [Urano](https://www.urano.com.br/manuais/) e [Toledo](https://www.toledobrasil.com/produtos/manuais-de-usuario/). Isso sustenta uma abordagem por adaptador/modelo, não uma promessa de “compatível com qualquer balança”.

No PagBank, a documentação exige contato comercial e conta apropriada; informa SDK Java/Kotlin e restrições a WebApps/WebView. Uma interface web de PDV não vira automaticamente um aplicativo da maquininha. [FAQ oficial](https://developer.pagbank.com.br/docs/faq-smartpos). A Stone também documenta procedimentos próprios de teste e homologação. [Documentação](https://sdkandroid.stone.com.br/page/pos-android).

A verificação completa do iFood ficou pendente porque o portal retornou acesso bloqueado nesta consulta. Não há integração homologada para este projeto. A [documentação de entrada](https://developer.ifood.com.br/en-US/docs/getting-started/first-steps/create-app) é o ponto de retomada.

Offline operacional e contingência fiscal são assuntos distintos. A Receita do RS remete aos procedimentos específicos da NFC-e; a definição para o piloto depende da UF e do enquadramento real. [Fonte oficial](https://atendimento.receita.rs.gov.br/e-possivel-emitir-uma-nfc-e-em-contingencia).

