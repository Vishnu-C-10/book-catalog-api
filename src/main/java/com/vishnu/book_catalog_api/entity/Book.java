package com.vishnu.book_catalog_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;        // ← Remove @Column(nullable = false)
    private String author;      // ← Remove @Column(nullable = false)
    private Double price;       // ← Remove @Column(nullable = false)
    private String category;    // ← Remove @Column(nullable = false)
}
