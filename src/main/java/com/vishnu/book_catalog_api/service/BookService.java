package com.vishnu.book_catalog_api.service;

import com.vishnu.book_catalog_api.dto.BookRequestDTO;
import com.vishnu.book_catalog_api.dto.BookResponseDTO;
import java.util.List;

public interface BookService {
    
    // Create a new book
    BookResponseDTO createBook(BookRequestDTO bookRequestDTO);
    
    // Get all books
    List<BookResponseDTO> getAllBooks();
    
    // Get a book by ID
    BookResponseDTO getBookById(Long id);
    
    // Update a book
    BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO);
    
    // Delete a book
    void deleteBook(Long id);
    
    // Find books by category
    List<BookResponseDTO> getBooksByCategory(String category);
    
    // Find books by price range
    List<BookResponseDTO> getBooksByPriceRange(Double minPrice, Double maxPrice);
}
