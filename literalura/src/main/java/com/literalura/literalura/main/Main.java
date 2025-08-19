package com.literalura.literalura.main;

import com.literalura.literalura.model.Author;
import com.literalura.literalura.model.Book;
import com.literalura.literalura.repository.AuthorRepository;
import com.literalura.literalura.repository.BookRepository;
import com.literalura.literalura.service.GutendexService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Main implements CommandLineRunner {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private GutendexService gutendexService;

    private Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) throws Exception {
        int option = -1;
        while (option != 0) {
            displayMenu();
            option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    searchBookByTitle();
                    break;
                case 2:
                    listRegisteredBooks();
                    break;
                case 3:
                    listAuthors();
                    break;
                case 4:
                    listAuthorsAliveInYear();
                    break;
                case 5:
                    listBooksByLanguage();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- LiterAlura Menu ---");
        System.out.println("1. Buscar livro pelo título");
        System.out.println("2. Listar livros registrados");
        System.out.println("3. Listar autores");
        System.out.println("4. Listar autores vivos em determinado ano");
        System.out.println("5. Listar livros por idioma");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void searchBookByTitle() {
        System.out.print("Digite o título do livro: ");
        String title = scanner.nextLine();
        String jsonResponse = gutendexService.searchBookByTitle(title);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonResponse);
            JsonNode results = root.path("results");

            if (results.isArray() && results.size() > 0) {
                JsonNode bookNode = results.get(0);
                String bookTitle = bookNode.path("title").asText();
                String authorName = bookNode.path("authors").get(0).path("name").asText();
                String language = bookNode.path("languages").get(0).asText();
                Integer downloadCount = bookNode.path("download_count").asInt();

                Book book = new Book(bookTitle, authorName, language, downloadCount);
                bookRepository.save(book);

                Author author = new Author(authorName,
                        bookNode.path("authors").get(0).path("birth_year").asInt(),
                        bookNode.path("authors").get(0).path("death_year").asInt());
                authorRepository.save(author);

                System.out.println("Livro encontrado e salvo: " + book);
            } else {
                System.out.println("Livro não encontrado.");
            }
        } catch (Exception e) {
            System.out.println("Erro ao processar a resposta da API: " + e.getMessage());
        }
    }

    private void listRegisteredBooks() {
        bookRepository.findAll().forEach(System.out::println);
    }

    private void listAuthors() {
        authorRepository.findAll().forEach(System.out::println);
    }

    private void listAuthorsAliveInYear() {
        System.out.print("Digite o ano: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        authorRepository.findAll().stream()
                .filter(author -> (author.getBirthYear() != null && author.getBirthYear() <= year) &&
                                 (author.getDeathYear() == null || author.getDeathYear() >= year))
                .forEach(System.out::println);
    }

    private void listBooksByLanguage() {
        System.out.print("Digite o idioma (ex: en, pt, fr): ");
        String language = scanner.nextLine();
        bookRepository.findAll().stream()
                .filter(book -> book.getLanguage().equalsIgnoreCase(language))
                .forEach(System.out::println);
    }
}


