package com.books.store.response;

import lombok.*;

@Getter
@Builder(toBuilder = true, setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class ApiResponse {
    private int code;
    private String message;
    private Object data;
}
