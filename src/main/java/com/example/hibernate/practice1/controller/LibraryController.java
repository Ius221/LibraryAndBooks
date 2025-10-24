package com.example.hibernate.practice1.controller;

import com.example.hibernate.practice1.models.Library;
import com.example.hibernate.practice1.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping("/api/public/library/{libraryName}")
    public ResponseEntity<Library> getSingleLibrary(@PathVariable String libraryName){
        Library singleLibrary =  libraryService.getSingleLibrary(libraryName);
        return  new ResponseEntity<>(singleLibrary, HttpStatus.FOUND);
    }

    @GetMapping("/api/public/libraries")
    public ResponseEntity<List<String>> getAllLibraryName(){
        List<String> allLibraries =  libraryService.getAllLibrariesName();
        return  new ResponseEntity<>(allLibraries, HttpStatus.FOUND);
    }

    @PostMapping("/api/public/libraries")
    public ResponseEntity<String> createLibrary(@RequestBody Library library){
        String status = libraryService.openNewLibrary(library);
        return new ResponseEntity<>(status, HttpStatus.CREATED);
    }

    @DeleteMapping("/api/public/library/{id}")
    public ResponseEntity<String> deleteLibrary(@PathVariable String id) {
        String status = libraryService.deleteLibrary(id);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }
}
