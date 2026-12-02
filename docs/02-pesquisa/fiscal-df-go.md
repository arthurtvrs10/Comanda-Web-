# Fiscal no DF e em Goiás

Pesquisa inicial em 01/12/2026. O fundador informou DF e Goiás e intenção de ter emissor próprio no futuro. Nenhum fornecedor contratado, certificado recebido ou nota emitida.

## Decisão técnica proposta

Validar uma API em homologação antes de implementar emissor próprio. O produto deve manter contrato interno independente do provedor: preparar documento, enviar com referência estável, consultar resultado, recuperar XML/protocolo, cancelar quando permitido e reconciliar resultado incerto. Não incluir credenciais ou certificado no navegador.

A operação local não garante emissão sem internet. Uma API remota pode contornar falha da SEFAZ e ainda depender da conexão da loja. Perguntar explicitamente sobre queda da internet do estabelecimento, geração local, impressão, posterior transmissão e responsabilidades. Não chamar uma fila de pedidos pendentes de contingência fiscal.

## Comparação inicial

| Opção | Evidência pública consultada | O que falta confirmar |
| --- | --- | --- |
| Focus NFe Retail | R$ 59,90/mês, 1 CNPJ, 500 NFC-e e 100 NF-e, excedentes de R$ 0,05/NFC-e e R$ 0,15/NF-e, teste de 30 dias | Oferta aplicável a software house, DF/GO em homologação, volume real, suporte e operação sem internet da loja |
| Nuvem Fiscal | Documentação de NFC-e lista emissão, consulta, XML, cancelamento e cadastro de empresa/certificado/configuração | Cotação atual, limites, política para múltiplos CNPJs e comportamento de contingência |
| Emissor próprio | Controle sobre o código e arquitetura local | Custo de implementação, manutenção de layouts/regras, assinatura, certificados, numeração, QR/DANFE, eventos, contingência e acompanhamento do contador |

Fonte do preço e franquia: [Focus NFe](https://focusnfe.com.br/precos/). Operações técnicas: [Focus NFC-e](https://doc.focusnfe.com.br/reference/nfce). Escopo da API alternativa: [Nuvem Fiscal](https://dev.nuvemfiscal.com.br/docs/nfce/). O preço não é orçamento contratado; confirmar antes de assumir compromisso.

Exemplo de sensibilidade, não previsão: 100 NFC-e/dia × 26 dias = 2.600/mês. No plano Retail e nas condições consultadas: 59,90 + (2.600 − 500) × 0,05 = R$ 164,90/mês só para esse componente. Volume, certificado, suporte, tributos e demais despesas ainda não foram medidos. Isso impede definir preço do plano pago apenas a partir da mensalidade mínima anunciada.

## Verificação por UF

Goiás publica requisitos de NFC-e e informa que credenciamento já existente para NF-e pode habilitar ambos documentos. Consultar a situação específica do estabelecimento e CSC no portal, com apoio do contador. [Secretaria da Economia de Goiás](https://goias.gov.br/economia/nfc-e-nota-fiscal-do-consumidor-eletronica/), [credenciamento](https://nfeweb.sefaz.go.gov.br/nfeweb/sites/credenciamento/principal).

O DF disponibiliza serviços de credenciamento e geração de CSC. A Portaria 387/2019 descreve credenciamento e contingência, mas a configuração concreta exige verificar o conjunto normativo vigente e o caso do contribuinte. [Serviços DF](https://www.receita.fazenda.df.gov.br/aplicacoes/CartaServicos/listaSubCategorias_div.cfm?codCategoriaServico=96&codSubCategoriaServico=222&codTipoPessoa=7), [Portaria](https://www.sinj.df.gov.br/sinj/Norma/3efbac69483f4b74b65ffd53ba901b0a/seec_prt_387_2019.html).

## Prova exigida antes de venda fiscal

Com autorização e ambiente de homologação: cadastrar uma empresa elegível de cada UF; validar classificação tributária com contador; emitir cenário aprovado; simular timeout após envio; consultar pela mesma referência sem duplicar; cancelar quando permitido; recuperar XML e protocolo; conferir DANFE/QR; testar credenciais inválidas/expiradas e indisponibilidade. Só comparar custo depois de estimar notas/mês e suporte.

Não implementar tributação por palpite, não reutilizar dados de produção em teste e não solicitar senha de certificado por chat. Atualmente o código informa fiscal não integrado e não tem adaptador emissor ativo.
