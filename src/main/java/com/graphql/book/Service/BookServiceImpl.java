package com.graphql.book.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.graphql.book.Model.Author;
import com.graphql.book.Model.Book;
import com.graphql.book.Repos.AuthorRepository;
import com.graphql.book.Repos.BookRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    // ----------- READ -----------
    @Override
    public Mono<Book> getBookById(String id) {
        return bookRepository.findById(id);
    }

    @Override
    public Flux<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Flux<Book> getBooksByAuthor(String authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    @Override
    public Flux<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    @Override
    public Mono<Author> getAuthorById(String id) {
        return authorRepository.findById(id);
    }

    // ----------- WRITE -----------
    @Override
    public Mono<Book> addBook(String title, String genre, String authorId, Double price, Integer stock) {
        Book book = new Book(null, title, genre, authorId, price, stock);
        return bookRepository.save(book);
    }

    @Override
    public Mono<Book> updateBookStock(String id, Integer stock) {
        return bookRepository.findById(id)
                .flatMap(book -> {
                    book.setStock(stock);
                    return bookRepository.save(book);
                });
    }

    @Override
    public Mono<Book> updateBookPrice(String id, Double price) {
        return bookRepository.findById(id)
                .flatMap(book -> {
                    book.setPrice(price);
                    return bookRepository.save(book);
                });
    }

    @Override
    public Mono<Boolean> deleteBook(String id) {
        return bookRepository.deleteById(id).thenReturn(true);
    }

    @Override
    public Mono<Author> addAuthor(String name, Integer age) {
        Author author = new Author(null, name, age);
        return authorRepository.save(author);
    }

    @Override
    public Mono<Book> updateBook(String id, String title, String genre, String authorId, Double price, Integer stock) {
        return bookRepository.findById(id)
                .flatMap(book -> {
                    book.setTitle(title);
                    book.setGenre(genre);
                    book.setAuthorId(authorId);
                    book.setPrice(price);
                    book.setStock(stock);
                    return bookRepository.save(book);
                });
    }

    @Override
    public Mono<Book> patchBook(String id, String title, String genre, String authorId, Double price, Integer stock) {
        return bookRepository.findById(id)
                .flatMap(book -> {
                    if (title != null) book.setTitle(title);
                    if (genre != null) book.setGenre(genre);
                    if (authorId != null) book.setAuthorId(authorId);
                    if (price != null) book.setPrice(price);
                    if (stock != null) book.setStock(stock);
                    return bookRepository.save(book);
                });
    }
}

