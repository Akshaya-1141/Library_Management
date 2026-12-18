package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String home(@RequestParam(value = "q", required = false) String query, Model model) {
        List<Book> books = bookService.getAllBooks(query);
        long availableCount = books.stream().filter(Book::isAvailable).count();
        long borrowedCount = books.size() - availableCount;

        model.addAttribute("books", books);
        model.addAttribute("query", query == null ? "" : query);
        model.addAttribute("totalBooks", books.size());
        model.addAttribute("availableBooks", availableCount);
        model.addAttribute("borrowedBooks", borrowedCount);
        return "index";
    }

    @PostMapping("/books")
    public String addBook(@RequestParam("title") String title,
                          @RequestParam("author") String author,
                          @RequestParam(value = "isbn", required = false) String isbn) {
        bookService.addBook(title, author, isbn);
        return "redirect:/";
    }

    @PostMapping("/books/{id}/borrow")
    public String borrowBook(@PathVariable("id") Long id) {
        bookService.borrowBook(id);
        return "redirect:/";
    }

    @PostMapping("/books/{id}/return")
    public String returnBook(@PathVariable("id") Long id) {
        bookService.returnBook(id);
        return "redirect:/";
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.deleteBook(id);
        return "redirect:/";
    }
}
