package com.vishnu.book_catalog_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.vishnu.book_catalog_api.entity.Book;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    
    List<Book> findByCategory(String category);
    
    @Query("SELECT b FROM Book b WHERE b.price BETWEEN :minPrice AND :maxPrice")
    List<Book> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice);
}
