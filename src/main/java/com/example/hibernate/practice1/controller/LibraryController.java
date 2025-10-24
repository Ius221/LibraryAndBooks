package com.example.hibernate.practice1.controller;

import com.example.hibernate.practice1.models.Library;
import com.example.hibernate.practice1.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping("/api/public/libraries")
    public ResponseEntity<List<Library>> getAllLibraries(){
        List<Library> allLibraries =  libraryService.getAllLibraries();
        return  new ResponseEntity<>(allLibraries, HttpStatus.FOUND);
    }

    @PostMapping("/api/public/libraries")
    public ResponseEntity<String> createLibrary(@RequestBody Library library){
        String status = libraryService.openNewLibrary(library);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }
}
