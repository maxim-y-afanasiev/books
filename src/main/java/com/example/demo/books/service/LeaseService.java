package com.example.demo.books.service;


import java.util.UUID;

public interface LeaseService {
    /**
     *
     * @param userId
     * @param bookId
     * @throws com.example.demo.books.model.exceptions.BookNotAvailableException if the book is not available
     */
    void rentBook(String userId, UUID bookId);
}
