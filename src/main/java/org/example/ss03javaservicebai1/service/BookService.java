package org.example.ss03javaservicebai1.service;

import org.example.ss03javaservicebai1.model.dto.BookDTO;
import org.example.ss03javaservicebai1.model.dto.BookRequestDTO;
import org.example.ss03javaservicebai1.model.entity.Book;
import org.example.ss03javaservicebai1.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Get all books
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get book by ID
    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        return convertToDTO(book);
    }

    // Add new book
    public BookDTO addBook(BookRequestDTO request) {
        // Check if book already exists
        if (bookRepository.existsByTitleAndAuthorIgnoreCase(request.getTitle(), request.getAuthor())) {
            throw new RuntimeException("A book with this title and author already exists");
        }

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setYear(request.getYear());
        book.setAvailable(request.getAvailable());

        Book saved = bookRepository.save(book);
        return convertToDTO(saved);
    }

    // Update book (PUT - full update)
    public BookDTO updateBook(Long id, BookRequestDTO request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setYear(request.getYear());
        book.setAvailable(request.getAvailable());

        Book updated = bookRepository.save(book);
        return convertToDTO(updated);
    }

    // Partial update book (PATCH)
    public BookDTO partialUpdateBook(Long id, BookRequestDTO request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (request.getTitle() != null && !request.getTitle().isEmpty()) {
            book.setTitle(request.getTitle());
        }
        if (request.getAuthor() != null && !request.getAuthor().isEmpty()) {
            book.setAuthor(request.getAuthor());
        }
        if (request.getYear() != null) {
            book.setYear(request.getYear());
        }
        if (request.getAvailable() != null) {
            book.setAvailable(request.getAvailable());
        }

        Book updated = bookRepository.save(book);
        return convertToDTO(updated);
    }

    // Delete book
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }
        bookRepository.deleteById(id);
    }

    // Search books by author
    public List<BookDTO> searchByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new RuntimeException("Author parameter is required");
        }

        return bookRepository.findByAuthorIgnoreCase(author)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Helper method to convert Book to BookDTO
    private BookDTO convertToDTO(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .year(book.getYear())
                .available(book.getAvailable())
                .build();
    }
}

