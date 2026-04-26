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
    private String name_of_author;
    private String name_of_book;
    private String cover;
    private String email_of_seller;
    private LocalDateTime  created_at;
    private LocalDateTime updated_at;
    private String status;
}
