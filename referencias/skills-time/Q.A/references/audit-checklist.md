# Catálogo de auditoria

Selecione cenários conforme arquitetura, criticidade e escopo. Registre não aplicabilidade com justificativa; ausência de ferramenta ou acesso é bloqueio, não não aplicabilidade.

## Funcional e exploratório

- Cadastro, login/logout, recuperação de senha, expiração/revogação de sessão; autenticação e autorização por perfil.
- CRUD, validação de formulários, filtros, pesquisa, paginação, navegação, menus, botões e links; fluxo completo por papel e estado do registro.
- Integrações e tarefas assíncronas: entrega, repetição, falha parcial, reconciliação, timeouts e recuperação. Pagamentos exclusivamente em sandbox.
- Persistência após recarga e reinicialização isolada; consistência entre interface, API e banco. Documente regras ambíguas antes de classificá-las como defeito.

## Negativos e limites

- Vazios, nulos, ausentes, zero, negativos, máximos/mínimos, caracteres especiais, Unicode, textos extensos, duplicados, datas inválidas, fuso horário e IDs inexistentes.
- Clique duplo, retry, requisições simultâneas, sessão expirada, operação fora de ordem, conexão perdida, refresh durante gravação e reinicialização controlada.
- Garanta atomicidade, ausência de duplicação e feedback recuperável. Diferencie validação visual de validação no servidor.

## Backend e API

- Inventário de endpoints, métodos, status, schemas, tipos, campos obrigatórios, erros e versionamento; contrato de entrada/saída e compatibilidade.
- Autorização por endpoint, objeto e campo usando contas sintéticas de perfis e clientes diferentes; não basta esconder controles na interface.
- Idempotência, transações, corridas, paginação estável, limites, ordenação, cache e invalidação. Verifique N+1, consultas redundantes, timeouts, retries limitados e indisponibilidade externa.

## Frontend

- Console, rede, erros de renderização, hidratação quando aplicável; estados de carregamento, vazio, sucesso, erro e retry.
- Desktop/tablet/celular e navegadores relevantes; cortes, sobreposição, zoom, conteúdo longo e tradução quando existente.
- Teclado, ordem e retorno de foco, foco visível, labels, semântica, contraste e leitor de tela quando disponível. Ferramentas automáticas não comprovam acessibilidade completa.
- Feedback e prevenção de submissões duplicadas; dados exibidos versus persistidos; histórico, voltar/avançar e deep links.

## Segurança autorizada

Selecione referências OWASP aplicáveis e registre a versão consultada. Faça análise passiva primeiro; testes ativos só nos alvos autorizados, com provas mínimas não destrutivas.

- Injeção SQL e outras injeções, XSS, CSRF, IDOR/BOLA, escalada de privilégios e isolamento entre clientes; valide explorabilidade sem extrair dados reais.
- Cookies, sessão, tokens, revogação, armazenamento de senhas, CORS, headers e rate limiting com volume limitado.
- Segredos versionados, logs/erros verbosos, dados sensíveis em respostas e dependências vulneráveis. Registre pacote/versão, fonte do alerta, aplicabilidade e mitigação; um alerta de scanner não comprova exploração.
- Não copie credenciais para evidências. Se faltar autorização, registre os testes ativos como bloqueados e continue análises permitidas.

## Banco de dados

- Constraints, integridade referencial, unicidade, órfãos, tipos, precisão monetária, timezone e soft delete quando aplicável.
- Índices, planos de consulta e consultas lentas; transações, isolamento, locks, deadlocks e rollback em banco descartável.
- Migrations em cópia isolada: instalação limpa e atualização de versão anterior. Valide downgrade apenas se suportado. Teste persistência e restauração de backup em destino separado; não sobrescreva a origem.

## Desempenho e estabilidade

- Registre hardware, configuração, dataset, aquecimento, cache, concorrência, taxa e duração. Meça latências p50/p95/p99, throughput, erros, CPU e memória quando viável.
- Comece pequeno e compare com orçamento/SLO existente. Defina teto e condições de interrupção antes da carga; não procure limites em produção.
- Investigue gargalos, vazamentos, uso prolongado, backpressure, falha de serviços e recuperação. Uma medição pontual não demonstra estabilidade prolongada; declare a duração efetiva.

## Infraestrutura e deploy

- Build, lockfiles, Dockerfiles/Compose quando existentes, variáveis obrigatórias sem revelar valores, redes e comunicação entre serviços.
- Inicialização, readiness/liveness, reinício, graceful shutdown, logs úteis e ausência de segredos.
- Diferenças de configuração dev/prod, imagem final, permissões de runtime, persistência, estratégia de deploy e rollback. Execute em ambiente isolado, sem publicar.
- Evidência de backup/restauração; documentação de recuperação sem exercício real não é recuperação validada.

## Qualidade e automação

- Código morto/duplicado, dependências sem uso, complexidade, acoplamento, limites arquiteturais, exceções engolidas, hardcoded, nomenclatura e manutenibilidade. Relacione cada achado a impacto concreto; distinga sugestão de defeito.
- Execute suites relevantes e registre falhas preexistentes. Crie testes de regressão reproduzíveis, fixtures isoladas e cleanup restrito aos dados criados.
- Adapte ferramentas ao projeto: Playwright, JUnit/Mockito/MockMvc, Testcontainers, REST Assured, Vitest/Jest, k6, ZAP, Trivy, Gitleaks, JaCoCo, axe, Lighthouse, SonarQube ou PIT são opções, não dependências obrigatórias.
- Mutação, fuzzing e testes prolongados são opcionais conforme risco e orçamento. Não instale uma plataforma inteira apenas para preencher checklist.
