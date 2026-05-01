package com.books.store.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

/**
 * BooksModel
 * MongoDB entity class representing a book document in the Book Store application.
 * This model is mapped to the "books" collection in MongoDB database.
 * Contains all essential information about a book including author details, sales information,
 * pricing, and audit timestamps for tracking creation and modification timestamps.
 * The class uses Lombok annotations for automatic generation of constructors, getters, setters,
 * and builder pattern support with custom setter prefix "with".
 *
 * @author Book Store Team
 * @version 1.0
 */
@Setter
@Builder(toBuilder = true, setterPrefix = "with")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Document(collection = "books")
public class BooksModel {

    @Id
    private String id;
    private String nameOfAuthor;
    private String nameOfBook;
    private String cover;
    private String emailOfSeller;
    private String status;
    private String price;
    @CreatedDate
    private LocalDateTime createdDate;
    @LastModifiedDate
    private LocalDateTime updatedDate;
}
