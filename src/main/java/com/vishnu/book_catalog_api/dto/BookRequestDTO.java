package com.vishnu.book_catalog_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDTO {
    
    @NotBlank(message = "Title cannot be empty")
    private String title;
    
    @NotBlank(message = "Author cannot be empty")
    private String author;
    
    @Positive(message = "Price must be greater than 0")
    private Double price;
    
    @NotBlank(message = "Category cannot be empty")
    private String category;
}
