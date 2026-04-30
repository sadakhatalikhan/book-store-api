package com.books.store.request;

import lombok.*;

@Getter
@Builder(toBuilder = true, setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class BooksRequest {
    private String nameOfAuthor;
    private String nameOfBook;
    private String cover;
    private String emailOfSeller;
    private String price;
}
