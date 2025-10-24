package com.example.hibernate.practice1.controller;

import com.example.hibernate.practice1.models.Book;
import com.example.hibernate.practice1.repositories.BookRepository;
import com.example.hibernate.practice1.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/api/public/books/getBooks")
    public ResponseEntity<List<Book>> getBook() {
        List<Book> allBooks = bookService.fetchAllBooks();
        return new ResponseEntity<>(allBooks, HttpStatus.FOUND);
    }

    @PostMapping("/api/public/book/newBook")
    public ResponseEntity<String> createBook(@RequestBody Book book) {
        String status = bookService.recordOneBookCreateLibrary(book);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @PostMapping("/api/public/book/newBook/{id}")
    public ResponseEntity<String> createBook(
            @PathVariable String id,
            @RequestBody Book book
    ) {
        String status = bookService.recordBookInExistingLibrary(id, book);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @DeleteMapping("/api/public/book/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable String id) {
        String status = bookService.deleteBook(id);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @PutMapping("api/public/book/{id}")
    public ResponseEntity<String> modifyPrice(@PathVariable String id, @RequestBody Book book) {
        String status = bookService.modifyBookPrice(id, book);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

}
