package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Book;
import com.example.hibernate.practice1.models.Library;
import com.example.hibernate.practice1.repositories.BookRepository;
import com.example.hibernate.practice1.repositories.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private LibraryRepository libraryRepository;

    @Override
    public String recordOneBookCreateLibrary(Book book) {
        try {
            bookRepository.save(book);
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }

    @Override
    public List<Book> fetchAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public String recordBookInExistingLibrary(String id, Book book) {
        try {
            Library fetchedLibrary = libraryRepository.findById(Long.parseLong(id)).orElseThrow();

            book.setLibrary(fetchedLibrary);

            bookRepository.save(book);
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }

    @Override
    public String deleteBook(String id) {
        try {
            bookRepository.deleteById(Long.parseLong(id));
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }

    @Override
    public String modifyBookPrice(String id, Book book) {
        try {
            Book fetchedBook = bookRepository.findById(Long.parseLong(id)).orElseThrow();

            fetchedBook.setPrice(book.getPrice());
            bookRepository.save(fetchedBook);
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }
}
