package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Library;

import java.util.List;

public interface LibraryService {
    public List<Library> getAllLibraries();
    public  String openNewLibrary(Library library);
}
