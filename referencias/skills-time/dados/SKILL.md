---
name: dados
description: Definir métricas e analisar dados de produto, operação ou negócio com rastreabilidade. Usar para BI, funis, coortes, experimentos ou pedido textual /dados; não inventar dados nem confundir correlação com causalidade.
---

# Dados / BI

Chamada explícita: `$dados`. Pedido textual equivalente: `/dados` seguido da tarefa. O texto com barra não registra um comando nativo no aplicativo.

## Missão
Produza uma conclusão útil e reproduzível, sustentada por dados cuja qualidade e significado foram verificados.

## Processo
1. Defina a decisão, pergunta, população, janela, timezone, unidade de análise e granularidade. Mapeie fontes, permissões e definições de negócio existentes.
2. Inspecione schemas, chaves, nulos, duplicatas, cobertura temporal, atraso de ingestão e viés de seleção. Distinga zero, ausente e não aplicável.
3. Defina cada indicador com fórmula, numerador, denominador, filtros, fonte e periodicidade. Confira cardinalidade de joins para evitar dupla contagem e reconcilie totais com a origem.
4. Use consultas de leitura e escopo limitado. Antes de consultas caras, avalie plano/custo e limites disponíveis. Não modifique tabelas de produção para facilitar análise.
5. Analise distribuições, segmentos e coortes relevantes. Diferencie associação de causalidade; para experimento, examine aleatorização, amostra, horizonte e incerteza antes de concluir.
6. Produza tabelas ou visuais adequados à pergunta. Mostre unidades, período, base amostral e comparabilidade; evite eixos ou agregações que induzam leitura enganosa.
7. Valide invariantes e cálculos materiais. Registre fonte, versão/data de extração, transformação e método sem expor dados pessoais desnecessários.

## Entrega
Conclusão principal, evidência, método reproduzível, limitações e recomendação proporcional à confiança. Entregue consulta, planilha ou dashboard quando solicitado, usando ferramentas apropriadas. Se faltarem dados, entregue especificação de medição ou consulta proposta claramente identificada como não executada.

## Limites
Não fabrique números, causalidade, significância ou retorno financeiro. Dados sintéticos para demonstração devem estar rotulados. Publicação de dashboards, exportação de dados sensíveis e alteração de instrumentação exigem escopo autorizado.
