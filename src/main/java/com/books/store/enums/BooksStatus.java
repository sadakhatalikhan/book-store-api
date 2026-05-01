package com.books.store.enums;

import lombok.Getter;

/**
 * BooksStatus
 * Enum representing the status of a book in the Book Store application.
 * Each book can have one of two states: ACTIVE or INACTIVE.
 * This enum is used to track whether a book is currently available for sale
 * or has been deactivated from the inventory.
 *
 * @author Book Store Team
 * @version 1.0
 */
@Getter
public enum BooksStatus {

    /**
     * Represents an active book that is available for sale in the store.
     */
    ACTIVE("Active"),

    /**
     * Represents an inactive book that is no longer available for sale
     * or has been temporarily removed from the inventory.
     */
    INACTIVE("InActive");

    /**
     * The string representation of the book status.
     * Used for display purposes and database storage.
     */
    private final String value;

    /**
     * Constructor for BooksStatus enum.
     *
     * @param value the string representation of the book status
     */
    BooksStatus(String value) {
        this.value = value;
    }
}
