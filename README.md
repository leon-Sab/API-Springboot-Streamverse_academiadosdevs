# Streamverse

API REST desenvolvida como projeto de aprendizado para simular o catálogo e o
acompanhamento de uma plataforma de filmes, séries e animes. A aplicação
gerencia conteúdos, vídeos associados e o progresso assistido.

> Este projeto foi desenvolvido acompanhando as aulas da
> [Academia dos Devs](https://www.youtube.com/@AcademiadosDevs). Agradeço ao
> professor pela didática e por compartilhar o conhecimento: aprendi muito
> durante o desenvolvimento.

## Tecnologias e dependências

- Java 17
- Spring Boot 4.2.0
- Spring Web MVC: criação dos endpoints REST
- Spring Data JPA: persistência e acesso aos dados
- PostgreSQL: banco de dados (driver incluído como dependência de execução)
- Maven Wrapper 3.10.3: build e execução do projeto sem instalar Maven à parte
- Spring Boot Data JPA Test e Web MVC Test: dependências de teste

## Pré-requisitos

1. Instale um JDK 17 e confira a instalação:

   ```powershell
   java -version
   ```

2. Instale e inicie o PostgreSQL.
3. Crie um banco chamado `streamverse`, por exemplo:

   ```sql
   CREATE DATABASE streamverse;
   ```

## Configuração e inicialização

1. Clone o repositório e entre na pasta do projeto.
2. Na raiz do projeto, crie seu arquivo local de configuração copiando o
   exemplo:

   ```powershell
   Copy-Item .env.example .env
   ```

   No macOS/Linux, use `cp .env.example .env`.

3. Edite `.env` com a URL, o usuário e a senha do seu PostgreSQL:

   ```properties
   DB_URL=jdbc:postgresql://localhost:5432/streamverse
   DB_USER=postgres
   DB_PASSWORD=sua-senha
   ```

   O arquivo `.env` é local e está no `.gitignore`; não publique suas
   credenciais. A aplicação importa esse arquivo e configura o Hibernate para
   atualizar o schema (`spring.jpa.hibernate.ddl-auto=update`).

4. Inicie a aplicação na raiz do projeto:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   No macOS/Linux:

   ```bash
   ./mvnw spring-boot:run
   ```

   A API estará disponível em `http://localhost:8080`.

5. Para compilar e executar os testes:

   ```powershell
   .\mvnw.cmd test
   ```

   Os testes de contexto precisam de uma configuração válida de banco de dados.
   Use um banco local de desenvolvimento: inicializar a aplicação também pode
   aplicar atualizações de schema conforme `spring.jpa.hibernate.ddl-auto=update`.

## Como usar a API

As rotas recebem e retornam JSON. Para requisições com corpo, envie o cabeçalho
`Content-Type: application/json`. Não há autenticação configurada.

### Tipos de dados

| Entidade | Campo | Tipo JSON | Descrição |
| --- | --- | --- | --- |
| Conteúdo | `id` | número inteiro | Identificador gerado pelo banco |
| Conteúdo | `titulo` | texto | Título do filme, série ou anime |
| Conteúdo | `genero` | texto | Gênero; pode ser usado como filtro |
| Conteúdo | `urlCapa` | texto | URL da imagem de capa |
| Conteúdo | `urlBanner` | texto | URL do banner |
| Conteúdo | `tipo` | texto | `FILME`, `SERIE` ou `ANIME` |
| Conteúdo | `descricao` | texto | Descrição do conteúdo |
| Vídeo | `id` | número inteiro | Identificador gerado pelo banco |
| Vídeo | `titulo` | texto | Título do vídeo ou episódio |
| Vídeo | `temporada` | número inteiro ou `null` | Temporada, quando aplicável |
| Vídeo | `numero` | número inteiro ou `null` | Número do episódio, quando aplicável |
| Vídeo | `urlYoutube` | texto | URL do vídeo no YouTube |
| Vídeo | `fimAberturaSegundos` | número inteiro ou `null` | Fim da abertura, em segundos |
| Vídeo | `segundosAssistidos` | número inteiro | Progresso assistido, em segundos |
| Vídeo | `conteudo` | objeto ou `null` | Conteúdo associado ao vídeo |

Ao retornar um conteúdo, a lista `videos` não é incluída; use a rota de vídeos
do conteúdo para consultá-los.

### Endpoints de conteúdos

| Método | Rota | Uso | Resposta |
| --- | --- | --- | --- |
| `GET` | `/conteudos` | Lista os conteúdos | `200` |
| `GET` | `/conteudos?genero=Ação` | Filtra pelo gênero (sem diferenciar maiúsculas/minúsculas) | `200` |
| `GET` | `/conteudos/{id}` | Busca um conteúdo | `200` ou `404` |
| `POST` | `/conteudos` | Cadastra um conteúdo | `201` |
| `PUT` | `/conteudos/{id}` | Atualiza um conteúdo existente | `200` ou `404` |
| `DELETE` | `/conteudos/{id}` | Exclui um conteúdo | `204` ou `404` |
| `GET` | `/conteudos/{id}/videos` | Lista vídeos associados, em ordem de temporada e episódio | `200` ou `404` |
| `POST` | `/conteudos/{id}/videos` | Cadastra um vídeo associado ao conteúdo | `201` ou `404` |

Exemplo de cadastro de conteúdo:

```json
{
  "titulo": "Meu anime",
  "genero": "Ação",
  "urlCapa": "https://exemplo.com/capa.jpg",
  "urlBanner": "https://exemplo.com/banner.jpg",
  "tipo": "ANIME",
  "descricao": "Uma descrição do conteúdo."
}
```

### Endpoints de vídeos

| Método | Rota | Uso | Resposta |
| --- | --- | --- | --- |
| `GET` | `/videos` | Lista todos os vídeos | `200` |
| `POST` | `/videos` | Cadastra um vídeo sem associá-lo a um conteúdo | `201` |
| `PUT` | `/videos/{id}` | Atualiza os dados do vídeo | `200` ou `404` |
| `DELETE` | `/videos/{id}` | Exclui um vídeo | `204` ou `404` |
| `PUT` | `/videos/{id}/progresso` | Atualiza o progresso assistido | `200` ou `404` |

Exemplo para cadastrar um episódio já associado:

```http
POST /conteudos/1/videos
Content-Type: application/json
```

```json
{
  "titulo": "Episódio 1",
  "temporada": 1,
  "numero": 1,
  "urlYoutube": "https://www.youtube.com/watch?v=exemplo",
  "fimAberturaSegundos": 90
}
```

O progresso começa em `0` ao cadastrar um vídeo. Para atualizá-lo:

```http
PUT /videos/1/progresso
Content-Type: application/json
```

```json
{
  "segundosAssistidos": 420
}
```

Rotas de listagem retornam coleções JSON, inclusive `[]` quando não há
resultados. Nas rotas por identificador, recursos inexistentes retornam `404`;
exclusões bem-sucedidas retornam `204` sem corpo.

## Escopo atual

O projeto disponibiliza o backend e as operações de catálogo e progresso. Os
vídeos são representados por metadados e URLs do YouTube; a aplicação não
implementa hospedagem ou reprodução de mídia nem inclui uma interface frontend.

## Créditos

Projeto de estudo realizado acompanhando as aulas da
[Academia dos Devs no YouTube](https://www.youtube.com/@AcademiadosDevs).
Obrigado ao professor pela didática e por todo o aprendizado proporcionado.
