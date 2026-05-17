package org.example.ss03javaservicebai1.model.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 255, message = "Author must not exceed 255 characters")
    private String author;

    @NotNull(message = "Year is required")
    @Min(value = 1000, message = "Year must be at least 1000")
    @Max(value = 2026, message = "Year must not exceed 2026")
    private Integer year;

    @NotNull(message = "Available status is required")
    private Boolean available;
}

