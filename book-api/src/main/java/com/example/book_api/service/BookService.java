package com.example.book_api.service;

import java.util.List;

import com.example.book_api.model.Book;

public interface BookService {
    List<Book> getAllBooks();
    Book addBook(Book book);
    void deleteBook(Long id);
}