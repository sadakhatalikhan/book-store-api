package com.books.store.service;

import com.books.store.request.BooksRequest;
import com.books.store.response.BooksResponse;

public interface BooksService {
    BooksResponse addBook(BooksRequest request);
}
