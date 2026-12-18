package com.library;

import com.library.model.Book;
import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookServiceTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testAddAndBorrowReturnBook() {
        Book saved = bookService.addBook("Effective Java", "Joshua Bloch", "978-0134685991");
        assertNotNull(saved.getId());
        assertTrue(saved.isAvailable());

        assertTrue(bookService.borrowBook(saved.getId()));
        assertFalse(bookService.borrowBook(saved.getId()));

        assertTrue(bookService.returnBook(saved.getId()));
        assertTrue(bookRepository.findById(saved.getId()).orElseThrow().isAvailable());

        bookService.deleteBook(saved.getId());
        assertTrue(bookRepository.findById(saved.getId()).isEmpty());
    }

    @Test
    void testAddBookValidation() {
        assertThrows(IllegalArgumentException.class, () -> bookService.addBook("", "Author", "123"));
    }
}
