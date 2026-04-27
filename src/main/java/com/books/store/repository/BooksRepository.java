package com.books.store.repository;

import com.books.store.model.BooksModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BooksRepository extends MongoRepository<BooksModel, String> {

    Optional<BooksModel> findByEmailOfSeller(String emailId);
}
