package com.graphql.book.Repos;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.graphql.book.Model.Author;

public interface AuthorRepository extends ReactiveMongoRepository<Author, String> {
}

