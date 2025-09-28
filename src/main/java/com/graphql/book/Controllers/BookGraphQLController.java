package com.graphql.book.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import com.graphql.book.Model.Author;
import com.graphql.book.Model.Book;
import com.graphql.book.Service.BookService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
@RequiredArgsConstructor
public class BookGraphQLController {

    private final BookService bookService;

    // ----------- QUERIES -----------
    @QueryMapping
    public Mono<Book> getBookById(String id) {
        return bookService.getBookById(id);
    }

    @QueryMapping
    public Flux<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @QueryMapping
    public Flux<Book> getBooksByAuthor(String authorId) {
        return bookService.getBooksByAuthor(authorId);
    }

    @QueryMapping
    public Flux<Book> getBooksByGenre(String genre) {
        return bookService.getBooksByGenre(genre);
    }

    @QueryMapping
    public Mono<Author> getAuthorById(String id) {
        return bookService.getAuthorById(id);
    }

    // ----------- MUTATIONS -----------
    @MutationMapping
    public Mono<Book> addBook(String title, String genre, String authorId, Double price, Integer stock) {
        return bookService.addBook(title, genre, authorId, price, stock);
    }

    @MutationMapping
    public Mono<Book> updateBookStock(String id, Integer stock) {
        return bookService.updateBookStock(id, stock);
    }

    @MutationMapping
    public Mono<Book> updateBookPrice(String id, Double price) {
        return bookService.updateBookPrice(id, price);
    }

    @MutationMapping
    public Mono<Boolean> deleteBook(String id) {
        return bookService.deleteBook(id);
    }

    @MutationMapping
    public Mono<Author> addAuthor(String name, Integer age) {
        return bookService.addAuthor(name, age);
    }

    @MutationMapping
    public Mono<Book> updateBook(String id, String title, String genre, String authorId, Double price, Integer stock) {
        return bookService.updateBook(id, title, genre, authorId, price, stock);
    }

    @MutationMapping
    public Mono<Book> patchBook(String id, String title, String genre, String authorId, Double price, Integer stock) {
        return bookService.patchBook(id, title, genre, authorId, price, stock);
    }
}

