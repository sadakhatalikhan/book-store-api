package com.books.store.service;

import com.books.store.request.BooksRequest;
import com.books.store.response.BooksResponse;

import java.util.List;

public interface BooksService {
    BooksResponse addBook(BooksRequest request);
    List<BooksResponse> getBooks();
    BooksResponse getBookByEmailId(String emailId);
    void deleteBookByEmailId(String emailId);
    BooksResponse updateBook(String emailId, BooksRequest request);
}
