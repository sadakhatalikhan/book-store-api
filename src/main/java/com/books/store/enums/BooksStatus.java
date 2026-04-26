package com.books.store.enums;

import lombok.Getter;

@Getter
public enum BooksStatus {

    ACTIVE("Active"),
    INACTIVE("InActive");

    private final String value;

    BooksStatus(String value) {
        this.value = value;
    }
}
