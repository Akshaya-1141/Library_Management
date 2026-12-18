package com.library;

import com.library.model.Book;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(BookRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Book("Clean Code", "Robert C. Martin", "978-0132350884"));
                repository.save(new Book("The Pragmatic Programmer", "Andrew Hunt", "978-0135957059"));
                repository.save(new Book("Designing Data-Intensive Applications", "Martin Kleppmann", "978-1449373320"));
            }
        };
    }
}
