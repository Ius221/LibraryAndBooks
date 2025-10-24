package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Library;

import java.util.List;

public interface LibraryService {
    public Library getSingleLibrary(String libraryName);

    public String openNewLibrary(Library library);

    public List<String> getAllLibrariesName();

    public String deleteLibrary(String id);
}
