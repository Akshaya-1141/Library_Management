package com.library.service;

import com.library.model.Book;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks(String query) {
        if (query != null && !query.isBlank()) {
            return repository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query);
        }
        return repository.findAll();
    }

    public Book addBook(String title, String author, String isbn) {
        if (title == null || title.isBlank() || author == null || author.isBlank()) {
            throw new IllegalArgumentException("Title and author are required");
        }
        Book book = new Book(title.trim(), author.trim(), isbn == null ? "" : isbn.trim());
        return repository.save(book);
    }

    public boolean borrowBook(Long id) {
        return repository.findById(id).map(book -> {
            if (!book.isAvailable()) {
                return false;
            }
            book.setAvailable(false);
            repository.save(book);
            return true;
        }).orElse(false);
    }

    public boolean returnBook(Long id) {
        return repository.findById(id).map(book -> {
            if (book.isAvailable()) {
                return false;
            }
            book.setAvailable(true);
            repository.save(book);
            return true;
        }).orElse(false);
    }

    public void deleteBook(Long id) {
        repository.deleteById(id);
    }
}
