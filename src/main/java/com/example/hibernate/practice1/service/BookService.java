package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookService {
    public String recordOneBookCreateLibrary(Book book);

    public List<Book> fetchAllBooks();

    public String recordBookInExistingLibrary(String id, Book book);

    public String deleteBook(String id);

    public String modifyBookPrice(String id, Book book);
}
