package org.example.ss03javaservicebai1.controller;

import org.example.ss03javaservicebai1.model.dto.ApiResponse;
import org.example.ss03javaservicebai1.model.dto.BookDTO;
import org.example.ss03javaservicebai1.model.dto.BookRequestDTO;
import org.example.ss03javaservicebai1.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {
    
    private final BookService bookService;
    
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    

    @GetMapping
    public ResponseEntity<ApiResponse<List<BookDTO>>> getAllBooks() {
        try {
            List<BookDTO> books = bookService.getAllBooks();
            ApiResponse<List<BookDTO>> response = ApiResponse.<List<BookDTO>>builder()
                    .status("success")
                    .message("Books retrieved successfully")
                    .data(books)
                    .build();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse<List<BookDTO>> response = ApiResponse.<List<BookDTO>>builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDTO>> getBookById(@PathVariable Long id) {
        try {
            BookDTO book = bookService.getBookById(id);
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("success")
                    .message("Book retrieved successfully")
                    .data(book)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
    

    @PostMapping
    public ResponseEntity<ApiResponse<BookDTO>> addBook(@Valid @RequestBody BookRequestDTO request) {
        try {
            BookDTO book = bookService.addBook(request);
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("success")
                    .message("Book added successfully")
                    .data(book)
                    .build();
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("already exists")) {
                ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                        .status("error")
                        .message(e.getMessage())
                        .data(null)
                        .build();
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            }
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
    

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDTO>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequestDTO request) {
        try {
            BookDTO book = bookService.updateBook(id, request);
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("success")
                    .message("Book updated successfully")
                    .data(book)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDTO>> partialUpdateBook(
            @PathVariable Long id,
            @RequestBody BookRequestDTO request) {
        try {
            BookDTO book = bookService.partialUpdateBook(id, request);
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("success")
                    .message("Book updated successfully")
                    .data(book)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            ApiResponse<BookDTO> response = ApiResponse.<BookDTO>builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        try {
            bookService.deleteBook(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            ApiResponse<Object> response = ApiResponse.builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<?>> searchByAuthor(
            @RequestParam(value = "author", required = false) String author) {
        try {
            if (author == null || author.trim().isEmpty()) {
                ApiResponse<Object> response = ApiResponse.builder()
                        .status("error")
                        .message("Author parameter is required")
                        .data(null)
                        .build();
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            
            List<BookDTO> books = bookService.searchByAuthor(author);
            
            String message = books.isEmpty() 
                    ? "No books found for the specified author" 
                    : "Books found";
            
            ApiResponse<List<BookDTO>> response = ApiResponse.<List<BookDTO>>builder()
                    .status("success")
                    .message(message)
                    .data(books)
                    .build();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ApiResponse<Object> response = ApiResponse.builder()
                    .status("error")
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}

