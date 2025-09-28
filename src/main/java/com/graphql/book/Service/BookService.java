package com.graphql.book.Service;

import com.graphql.book.Model.Author;
import com.graphql.book.Model.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookService {
    Mono<Book> getBookById(String id);
    Flux<Book> getAllBooks();
    Flux<Book> getBooksByAuthor(String authorId);
    Flux<Book> getBooksByGenre(String genre);
    Mono<Author> getAuthorById(String id);

    Mono<Book> addBook(String title, String genre, String authorId, Double price, Integer stock);
    Mono<Book> updateBookStock(String id, Integer stock);
    Mono<Book> updateBookPrice(String id, Double price);
    Mono<Boolean> deleteBook(String id);
    Mono<Author> addAuthor(String name, Integer age);
    Mono<Book> updateBook(String id, String title, String genre, String authorId, Double price, Integer stock);
    Mono<Book> patchBook(String id, String title, String genre, String authorId, Double price, Integer stock);
}

