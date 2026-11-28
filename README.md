# API REST de Terraria

## Descrição do projeto

Este projeto consiste em uma API REST desenvolvida em Java com Spring Boot para cadastrar e consultar informações inspiradas no jogo Terraria. A aplicação organiza dados sobre biomas, personagens não jogáveis (NPCs), chefes e itens, permitindo realizar operações de cadastro, consulta, atualização e exclusão.

## Entidades e relacionamentos

- **Biome (Bioma):** representa um ambiente do jogo e armazena nome e descrição.
- **Npc:** representa um personagem não jogável e armazena nome e função. Cada NPC está associado a um bioma.
- **Boss (Chefe):** representa um chefe e armazena nome, quantidade de vida e dificuldade. Cada chefe está associado a um bioma.
- **Item:** representa um item e armazena nome, categoria e raridade. Um item pode estar associado ao chefe que o deixa; essa associação é opcional.

Um bioma pode estar relacionado a vários NPCs e chefes. Um chefe pode estar relacionado a vários itens. As entidades são mapeadas para tabelas MySQL por meio do JPA. O diagrama está disponível em [`docs/diagrama-entidades.md`](docs/diagrama-entidades.md).

## Tecnologias utilizadas

- Java 21
- Spring Boot e Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Maven

O código está organizado nas camadas `model`, `repository`, `service` e `controller`.

## Configuração do MySQL

1. Inicie o serviço do MySQL e abra o MySQL Workbench.
2. Conecte-se ao servidor local e execute o script [`docs/banco-de-dados.sql`](docs/banco-de-dados.sql). Ele cria o banco de dados `terraria_api`.
3. A configuração da conexão fica em `src/main/resources/application.properties`. Por padrão, a aplicação usa `localhost`, porta `3306`, banco `terraria_api` e usuário `root`.
4. Informe o usuário e a senha usados na sua instalação do MySQL como variáveis de ambiente no terminal do VS Code. No PowerShell, por exemplo:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "SUA_SENHA_DO_MYSQL"
```

Substitua `root` e `SUA_SENHA_DO_MYSQL` pelos dados da conexão local. Não inclua a senha no código enviado ou em repositórios públicos. A URL pode ser alterada pela variável `DB_URL` caso o servidor use outro endereço, porta ou nome de banco.

## Como executar

É necessário ter Java 21 e Maven instalados. Com o MySQL iniciado, abra o terminal do VS Code na pasta que contém o arquivo `pom.xml`, defina as variáveis de ambiente acima e execute:

```powershell
mvn spring-boot:run
```

Quando a aplicação iniciar, a API estará disponível em `http://localhost:8080`. O JPA atualiza a estrutura das tabelas sem apagar os registros existentes.

## Endpoints

| Recurso | Caminho |
|---|---|
| Biomas | `/api/biomas` |
| NPCs | `/api/npcs` |
| Chefes | `/api/bosses` |
| Itens | `/api/itens` |

Todos os recursos permitem listar e consultar registros com GET, cadastrar com POST, atualizar com PUT e excluir com DELETE. Os exemplos de requisições estão na coleção [`Terraria API.postman_collection.json`](Terraria%20API.postman_collection.json).
