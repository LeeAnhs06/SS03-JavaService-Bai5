package org.example.ss03javaservicebai1.config;

import org.example.ss03javaservicebai1.model.entity.Book;
import org.example.ss03javaservicebai1.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(BookRepository bookRepository) {
        return args -> {
            // Add sample books to the database
            bookRepository.save(new Book(null, "The Lord of the Rings", "J.R.R. Tolkien", 1954, true));
            bookRepository.save(new Book(null, "The Hobbit", "J.R.R. Tolkien", 1937, false));
            bookRepository.save(new Book(null, "Harry Potter and the Philosopher's Stone", "J.K. Rowling", 1997, true));
            bookRepository.save(new Book(null, "1984", "George Orwell", 1949, true));
            bookRepository.save(new Book(null, "Pride and Prejudice", "Jane Austen", 1813, true));

            System.out.println("✓ Sample books initialized!");
        };
    }
}

