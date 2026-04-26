package com.books.store.mapper;

import com.books.store.enums.BooksStatus;
import com.books.store.model.BooksModel;
import com.books.store.request.BooksRequest;
import com.books.store.response.BooksResponse;
import java.time.LocalDateTime;

/**
 * Books mapper class
 */
public class BooksStoreMapper {

    /**
     * Request to Model mapper
     *
     * @param request books request
     * @return books model
     */
    public static BooksModel toBooksModel(BooksRequest request) {
        return BooksModel.builder()
                .withName_of_book(request.getName_of_book())
                .withCover(request.getCover())
                .withEmail_of_seller(request.getEmail_of_seller())
                .withName_of_author(request.getName_of_author())
                .withStatus(String.valueOf(BooksStatus.ACTIVE))
                .withCreatedDate(LocalDateTime.now())
                .withUpdatedDate(LocalDateTime.now())
                .build();
    }

    /**
     * Books model to response mapper
     *
     * @param booksModel books model
     * @return books response
     */
    public static BooksResponse toBooksResponse(BooksModel booksModel) {
        return BooksResponse.builder()
                .withId(booksModel.getId())
                .withName_of_book(booksModel.getName_of_book())
                .withCover(booksModel.getCover())
                .withEmail_of_seller(booksModel.getEmail_of_seller())
                .withName_of_author(booksModel.getName_of_author())
                .withStatus(booksModel.getStatus())
                .withCreated_at(booksModel.getCreatedDate())
                .withUpdated_at(booksModel.getUpdatedDate())
                .build();
    }
}
