package com.example.hibernate.practice1.controller;

import com.example.hibernate.practice1.model.Library;
import jdk.jfr.Category;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {
    private List<Library> libraries = new ArrayList<>();

    @GetMapping("/api/public/libraries")
    public List<Library> getAllLibraries(){
        return  libraries;
    }
}
