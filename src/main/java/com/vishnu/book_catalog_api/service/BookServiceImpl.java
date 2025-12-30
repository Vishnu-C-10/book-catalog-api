package com.vishnu.book_catalog_api.service;

import com.vishnu.book_catalog_api.dto.BookRequestDTO;
import com.vishnu.book_catalog_api.dto.BookResponseDTO;
import com.vishnu.book_catalog_api.entity.Book;
import com.vishnu.book_catalog_api.repository.BookRepository;
import com.vishnu.book_catalog_api.exception.BookNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public  class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public BookResponseDTO createBook(BookRequestDTO bookRequestDTO) {
        Book book = new Book();
        book.setTitle(bookRequestDTO.getTitle());
        book.setAuthor(bookRequestDTO.getAuthor());
        book.setPrice(bookRequestDTO.getPrice());
        book.setCategory(bookRequestDTO.getCategory());
        
        Book savedBook = bookRepository.save(book);
        return mapToResponseDTO(savedBook);
    }

    @Override
    public List<BookResponseDTO> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));
        return mapToResponseDTO(book);
    }

    @Override
    public BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));
        
        book.setTitle(bookRequestDTO.getTitle());
        book.setAuthor(bookRequestDTO.getAuthor());
        book.setPrice(bookRequestDTO.getPrice());
        book.setCategory(bookRequestDTO.getCategory());
        
        Book updatedBook = bookRepository.save(book);
        return mapToResponseDTO(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found"));
        bookRepository.delete(book);
    }

    @Override
    public List<BookResponseDTO> getBooksByCategory(String category) {
        List<Book> books = bookRepository.findByCategory(category);
        return books.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookResponseDTO> getBooksByPriceRange(Double minPrice, Double maxPrice) {
        List<Book> books = bookRepository.findByPriceRange(minPrice, maxPrice);
        return books.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private BookResponseDTO mapToResponseDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        dto.setCategory(book.getCategory());
        return dto;
    }

	
}
