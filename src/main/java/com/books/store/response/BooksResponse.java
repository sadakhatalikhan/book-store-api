package com.books.store.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Builder(toBuilder = true, setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
public class BooksResponse {
    private String id;
    private String nameOfAuthor;
    private String nameOfBook;
    private String cover;
    private String emailOfSeller;
    private LocalDateTime  createdDate;
    private LocalDateTime updatedDate;
    private String status;
    private String price;
}
