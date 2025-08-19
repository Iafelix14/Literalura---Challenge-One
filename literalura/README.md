# LiterAlura

Um catálogo de livros desenvolvido com Spring Boot que consome a API Gutendex para buscar informações sobre mais de 70 mil livros.

## Funcionalidades

1. **Buscar livro pelo título** - Consulta diretamente na API Gutendex e salva no banco de dados
2. **Listar livros registrados** - Exibe todos os livros salvos no banco de dados
3. **Listar autores** - Mostra todos os autores cadastrados
4. **Listar autores vivos em determinado ano** - Filtra autores que estavam vivos em um ano específico
5. **Listar livros por idioma** - Filtra livros por idioma (pt, en, fr, es)

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- PostgreSQL
- Maven
- API Gutendex

## Configuração

### Pré-requisitos

- Java 17 ou superior
- PostgreSQL
- Maven

### Configuração do Banco de Dados

1. Instale o PostgreSQL
2. Crie um banco de dados chamado `literalura`
3. Configure as credenciais no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=123456
```

### Executando o Projeto

1. Clone o repositório
2. Configure o banco de dados PostgreSQL
3. Execute o comando:

```bash
mvn spring-boot:run
```

## Como Usar

Ao executar a aplicação, você verá um menu com 5 opções:

1. **Buscar livro pelo título**: Digite o nome do livro para buscar na API Gutendex
2. **Listar livros registrados**: Visualiza todos os livros salvos
3. **Listar autores**: Mostra todos os autores cadastrados
4. **Listar autores vivos em determinado ano**: Digite um ano para filtrar autores
5. **Listar livros por idioma**: Digite o código do idioma (pt, en, fr, es)

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/literalura/literalura/
│   │       ├── main/
│   │       │   └── Main.java
│   │       ├── model/
│   │       │   ├── Author.java
│   │       │   └── Book.java
│   │       ├── repository/
│   │       │   ├── AuthorRepository.java
│   │       │   └── BookRepository.java
│   │       ├── service/
│   │       │   └── GutendexService.java
│   │       └── LiteraluraApplication.java
│   └── resources/
│       └── application.properties
```

## API Utilizada

- **Gutendex API**: https://gutendx.com/books/
- API gratuita com dados de mais de 70 mil livros do Projeto Gutenberg

## Licença

Este projeto é desenvolvido para fins educacionais.

