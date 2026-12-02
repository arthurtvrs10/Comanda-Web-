# Executar e recuperar a Comanda

## Desenvolvimento local

Requisitos: Java 21 e Maven 3.6.3 ou posterior. Na pasta do projeto, executar `& .\scripts\build.ps1` (ou com `-Offline` se todas as dependências já estiverem no cache). O build gera `target/comanda-0.1.0.jar` e executa testes.

Executar `& .\scripts\start.ps1`. O script pede uma senha inicial de pelo menos 12 caracteres sem mostrá-la. Usuário inicial: admin, alterável por COMANDA_ADMIN_USER antes da primeira execução. A senha de bootstrap só é usada quando não há usuário no banco; não é mecanismo de reset.

Abrir http://127.0.0.1:8080. O banco de desenvolvimento fica em `data/`. Não apagar essa pasta nem usar credenciais dos testes para dados reais. A versão em desenvolvimento é restrita ao computador local.

Primeiro uso: cadastrar produtos; criar acessos individuais; abrir turno em Turno e produção; criar pedido; montar; registrar recebimento declarado; conferir alimentos e bebida; entregar; fechar turno com dinheiro contado. Os exemplos nos testes não são preços do restaurante.

## Piloto PostgreSQL e rede

Docker é opcional; PostgreSQL nativo também atende. `compose.yaml` prepara PostgreSQL 17 restrito a 127.0.0.1, mas não foi executado nesta máquina porque o serviço Docker está desligado. Definir COMANDA_DB_PASSWORD fora do código antes de `docker compose up -d`. Não publicar a porta do banco na rede. A imagem de versão principal recebe patches; fixar digest aprovado após homologação.

Configurar COMANDA_DB_USER, COMANDA_DB_PASSWORD, COMANDA_DB_NAME e COMANDA_DB_HOST. Usar conta da aplicação sem superusuário; separar credencial de migração antes de produção. O usuário inicial criado pelo container é administrativo: não usá-lo como configuração final de segurança.

Para `scripts/start.ps1 -Pilot`, definir COMANDA_TLS_STORE (PKCS12), COMANDA_TLS_PASSWORD e COMANDA_BIND (IP da rede operacional). Instalar confiança do certificado nos dispositivos, restringir firewall à rede operacional, separar Wi-Fi de clientes e reservar endereço do servidor. Não orientar a ignorar alertas de certificado. Testar energia, suspensão, reinício e sinal na cozinha. A instalação como serviço automático depende do Windows e das permissões do computador piloto; não foi configurada nesta máquina.

Nenhuma biblioteca, fonte ou script de interface depende de CDN. Sem internet externa, servidor e banco continuam locais. Sem rede local ou sem servidor, a tela avisa desconexão; o navegador não é um servidor alternativo.

## Backup e restauração

PostgreSQL: configurar PGHOST, PGPORT, PGDATABASE, PGUSER e autenticação em pgpass com permissões restritas. Executar `scripts/backup-postgres.ps1 -Destination X:\BackupsComanda`, indicando uma pasta previamente criada e verificada em disco separado. O script usa pg_dump custom e calcula SHA-256. Credenciais não são impressas.

Testar `scripts/restore-check-postgres.ps1 -Backup X:\BackupsComanda\arquivo.dump -NewDatabase comanda_restore_teste`. Só cria banco com prefixo de teste; se já existir, para. Nunca limpa ou sobrescreve produção. Conferir contagem de pedidos, soma de recebimentos, usuários, compras, lotes e eventos; abrir uma instância isolada apontada para a cópia restaurada. Os scripts ainda precisam ser executados contra PostgreSQL no ambiente disponível.

H2 de desenvolvimento: encerrar o processo Java antes de copiar `data/` integralmente. Não copiar arquivo aberto. Preservar versão do JAR e migrações junto à cópia; restaurar em outro diretório. Não confundir exportação parcial JSON com backup.

Política inicial proposta: backup após cada turno e antes de atualizar; retenção de 7 diários e 4 semanais, a validar com o responsável. Sem purga automática nesta entrega. Registrar horário, tamanho, hash e resultado da restauração. RPO/RTO ainda não medidos; não há garantia de recuperação sem perda.

## Incidente e contingência

Se houver falha do servidor ou energia: anotar referência única, itens, exclusões, bebida, valor e recebimento em papel; manter procedimento fiscal existente. Na volta, consultar antes de redigitar. Nunca reenviar uma cobrança real para resolver apenas uma dúvida de registro local.

Se um pedido/recebimento ficar pendente no navegador, reconciliar usando o identificador original. Não limpar o armazenamento do navegador antes de concluir essa consulta. Restringir acesso ao computador compartilhado.

Logs ficam na saída do processo. Ainda não há rotação automatizada, painel de observabilidade ou alarme remoto. Antes de produção: instalar serviço com logs protegidos, retenção, verificação de saúde e teste de recuperação após reinício.


## Recuperação de acesso pelo operador local

O proprietário pode trocar senhas e desativar contas na interface; sessões anteriores são revogadas no próximo acesso. O último proprietário ativo não pode ser desativado. Após dez falhas de login por IP, novas tentativas recebem bloqueio de cinco minutos; o contador é local e reinicia com o servidor. Em uma rede compartilhada, isso pode bloquear temporariamente vários usuários do mesmo IP.

Se nenhum proprietário conseguir entrar, somente o responsável autorizado pelo computador deve encerrar a aplicação, definir COMANDA_ADMIN_USER para um proprietário existente e COMANDA_ADMIN_PASSWORD para a nova senha, e executar o JAR uma única vez com `--comanda.reset-admin=true`. Isso reativa a conta, troca a senha, revoga sessões e grava OWNER_RECOVERY na auditoria. Encerrar em seguida, remover a opção de recuperação e a variável da senha e iniciar normalmente. Não deixar essa opção em serviço ou atalho permanente. Testar este procedimento em uma cópia antes do piloto.
