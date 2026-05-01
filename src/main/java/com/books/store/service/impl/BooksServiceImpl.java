package com.books.store.service.impl;

import com.books.store.mapper.BooksStoreMapper;
import com.books.store.model.BooksModel;
import com.books.store.repository.BooksRepository;
import com.books.store.request.BooksRequest;
import com.books.store.response.BooksResponse;
import com.books.store.service.BooksService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import static com.books.store.mapper.BooksStoreMapper.toBooksModel;
import static com.books.store.mapper.BooksStoreMapper.toBooksResponse;

/**
 * Books service class, this class help to perform books management system by interacting between controller and database.
 */
@Service
@RequiredArgsConstructor
public class BooksServiceImpl implements BooksService {

    private final BooksRepository booksRepository;

    /**
     * add books into database.
     *
     * @param request request object
     * @return response object
     */
    @Override
    public BooksResponse addBook(BooksRequest request) {
        String emailId = request.getEmailOfSeller();
        Optional<BooksModel> optionalBooksModel =  booksRepository.findByEmailOfSeller(emailId);
        optionalBooksModel.ifPresent(booksModel -> {
            throw new RuntimeException("Book with email id " + emailId + " already exists");
        });
        BooksModel booksModel = toBooksModel(request);
        booksModel = booksRepository.save(booksModel);
        return toBooksResponse(booksModel);
    }

    /**
     * List of book responses.
     *
     * @return List of responses
     */
    @Override
    public List<BooksResponse> getBooks() {
       List<BooksModel> books = booksRepository.findAll();
       return books.stream().map(BooksStoreMapper::toBooksResponse).toList();
    }

    /**
     *  Fetch book by id.
     *
     * @param emailId String type
     * @return BooksResponse object
     */
    @Override
    public BooksResponse getBookByEmailId(String emailId) {
        Optional<BooksModel> optionalBooks = booksRepository.findByEmailOfSeller(emailId);
        return optionalBooks.map(BooksStoreMapper::toBooksResponse)
                .orElseThrow(() -> new RuntimeException("Book with email id " + emailId + " not found"));
    }

    /**
     * Delete book entry.
     *
     * @param emailId String
     */
    @Override
    public void deleteBookByEmailId(String emailId) {
        Optional<BooksModel> optionalBooks = booksRepository.findByEmailOfSeller(emailId);
        optionalBooks.ifPresent(booksRepository::delete);
    }

    /**
     * Update book details
     * @param emailId emailId
     * @param request boor request
     * @return book response
     */
    @Override
    public BooksResponse updateBook(String emailId, BooksRequest request) {
        Optional<BooksModel> optionalBooks = booksRepository.findByEmailOfSeller(emailId);
        if(optionalBooks.isPresent()){
            BooksModel booksModel = optionalBooks.get();
            booksModel.setNameOfBook(request.getNameOfBook());
            booksModel.setCover(request.getCover());
            booksModel.setNameOfAuthor(request.getNameOfAuthor());
            booksModel.setEmailOfSeller(request.getEmailOfSeller());
            booksModel = booksRepository.save(booksModel);
            return toBooksResponse(booksModel);
        }
        throw new RuntimeException("Book with email id " + emailId + " not found");
    }
}
