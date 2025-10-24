package com.example.hibernate.practice1.controller;

import com.example.hibernate.practice1.models.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private List<Book> books = new ArrayList<>();

    @GetMapping("/api/public/books/allbooks")
    public List<Book> getBook(){
        return books;
    }

    @PostMapping()
    public String createBook(@RequestBody Book book){
        return  "Book Added Successfully";
    }


}
