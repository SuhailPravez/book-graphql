package com.graphql.book.Repos;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.graphql.book.Model.Book;

import reactor.core.publisher.Flux;

public interface BookRepository extends ReactiveMongoRepository<Book, String> {
    Flux<Book> findByAuthorId(String authorId);
    Flux<Book> findByGenre(String genre);
}

