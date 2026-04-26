package com.books.store.request;

import lombok.*;

@Getter
@Builder(toBuilder = true, setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class BooksRequest {
    private String name_of_author;
    private String name_of_book;
    private String cover;
    private String email_of_seller;
}
