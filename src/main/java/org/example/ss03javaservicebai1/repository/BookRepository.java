package org.example.ss03javaservicebai1.repository;

import org.example.ss03javaservicebai1.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorIgnoreCase(String author);
    boolean existsByTitleAndAuthorIgnoreCase(String title, String author);
}

