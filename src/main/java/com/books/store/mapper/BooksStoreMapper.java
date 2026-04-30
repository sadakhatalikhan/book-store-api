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
                .withNameOfBook(request.getNameOfBook())
                .withCover(request.getCover())
                .withEmailOfSeller(request.getEmailOfSeller())
                .withNameOfAuthor(request.getNameOfAuthor())
                .withStatus(String.valueOf(BooksStatus.ACTIVE))
                .withPrice(request.getPrice())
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
                .withNameOfBook(booksModel.getNameOfBook())
                .withCover(booksModel.getCover())
                .withEmailOfSeller(booksModel.getEmailOfSeller())
                .withNameOfAuthor(booksModel.getNameOfAuthor())
                .withStatus(booksModel.getStatus())
                .withPrice(booksModel.getPrice())
                .withCreatedDate(booksModel.getCreatedDate())
                .withUpdatedDate(booksModel.getUpdatedDate())
                .build();
    }
}
