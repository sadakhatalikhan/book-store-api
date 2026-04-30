package com.books.store.controller;

import com.books.store.request.BooksRequest;
import com.books.store.response.ApiResponse;
import com.books.store.response.BooksResponse;
import com.books.store.service.BooksService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/books-store/api/v1/books")
public class BooksController {

    private final BooksService booksService;

    @PostMapping()
    public ResponseEntity<ApiResponse> books(@RequestBody BooksRequest request) throws IOException {
        BooksResponse booksResponse = booksService.addBook(request);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book added successfully")
                .withData(booksResponse)
                .build());
    }

    @GetMapping()
    public ResponseEntity<ApiResponse> getBooks() {
        List<BooksResponse> responses = booksService.getBooks();
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Books retrieved successfully")
                .withData(responses)
                .build());
    }

    @GetMapping("/{emailId}")
    public ResponseEntity<ApiResponse> getBookById(@PathVariable String emailId) {

        BooksResponse responses = booksService.getBookByEmailId(emailId);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book retrieved successfully")
                .withData(responses)
                .build());
    }

    @DeleteMapping("/{emailId}")
    public ResponseEntity<ApiResponse> deleteBookById(@PathVariable String emailId) {
        booksService.deleteBookByEmailId(emailId);
        return ResponseEntity.ok(ApiResponse.builder()
                .withCode(200)
                .withMessage("Book deleted successfully")
                .build());
    }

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
