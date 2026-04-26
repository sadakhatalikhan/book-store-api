package com.books.store.repository;

import com.books.store.model.BooksModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BooksRepository extends MongoRepository<BooksModel, String> {
}
