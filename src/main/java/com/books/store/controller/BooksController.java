package com.books.store.controller;

import com.books.store.request.BooksRequest;
import com.books.store.response.ApiResponse;
import com.books.store.response.BooksResponse;
import com.books.store.service.BooksService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.io.IOException;
import java.util.List;

/**
 * BooksController
 * REST API controller for managing book operations in the Book Store application.
 * Provides endpoints for creating, retrieving, updating, and deleting book records.
 * All endpoints are prefixed with "/books-store/api/v1/books".
 *
 * @author Book Store Team
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/books-store/api/v1/books")
public class BooksController {

    private final BooksService booksService;

    /**
     * Adds a new book to the store.
     * Creates and stores a new book record in the database with the provided details.
     *
     * @param request the book request object containing book details (title, author, ISBN, etc.)
     * @return ResponseEntity containing ApiResponse with the created BooksResponse object
     *         with HTTP status 200 OK
     * @throws IOException if an I/O error occurs during the operation
     */
    @PostMapping()
    public ResponseEntity<ApiResponse> books(@RequestBody BooksRequest request) throws IOException {
        BooksResponse booksResponse = booksService.addBook(request);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book added successfully")
                .withData(booksResponse)
                .build());
    }

    /**
     * Retrieves all books from the store.
     * Fetches a list of all books currently stored in the database.
     *
     * @return ResponseEntity containing ApiResponse with a list of BooksResponse objects
     *         with HTTP status 200 OK
     */
    @GetMapping()
    public ResponseEntity<ApiResponse> getBooks() {
        List<BooksResponse> responses = booksService.getBooks();
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Books retrieved successfully")
                .withData(responses)
                .build());
    }

    /**
     * Retrieves a book by email ID.
     * Fetches a specific book record from the database based on the provided email ID.
     *
     * @param emailId the email ID of the book owner/identifier
     * @return ResponseEntity containing ApiResponse with the BooksResponse object
     *         with HTTP status 200 OK
     */
    @GetMapping("/{emailId}")
    public ResponseEntity<ApiResponse> getBookById(@PathVariable String emailId) {

        BooksResponse responses = booksService.getBookByEmailId(emailId);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book retrieved successfully")
                .withData(responses)
                .build());
    }

    /**
     * Deletes a book by email ID.
     * Removes a book record from the database based on the provided email ID.
     *
     * @param emailId the email ID of the book owner/identifier to be deleted
     * @return ResponseEntity containing ApiResponse with deletion success message
     *         with HTTP status 200 OK
     */
    @DeleteMapping("/{emailId}")
    public ResponseEntity<ApiResponse> deleteBookById(@PathVariable String emailId) {
        booksService.deleteBookByEmailId(emailId);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book deleted successfully")
                .build());
    }

    /**
     * Updates an existing book record.
     * Updates the details of an existing book record identified by email ID with the
     * new information provided in the request.
     *
     * @param emailId the email ID of the book owner/identifier to be updated
     * @param request the book request object containing updated book details
     * @return ResponseEntity containing ApiResponse with the updated BooksResponse object
     *         with HTTP status 200 OK
     */
    @PutMapping("/{emailId}")
    public ResponseEntity<ApiResponse> updateBooks(@PathVariable String emailId, @RequestBody BooksRequest request) {
        BooksResponse response = booksService.updateBook(emailId, request);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book updated successfully")
                .withData(response)
                .build());
    }
}
