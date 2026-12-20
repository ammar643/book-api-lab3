package com.example.book_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.book_api.exception.BookNotFoundException;
import com.example.book_api.exception.InvalidBookException;
import com.example.book_api.model.Book;
import com.example.book_api.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new InvalidBookException("Book title must not be empty");
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new InvalidBookException("Book author must not be empty");
        }
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        boolean deleted = bookRepository.deleteById(id);
        if (!deleted) {
            throw new BookNotFoundException(id);
        }
    }
}