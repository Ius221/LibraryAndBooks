package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Library;
import com.example.hibernate.practice1.repositories.LibraryReposity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryServiceImpl implements LibraryService {

    @Autowired
    private LibraryReposity libraryReposity;

    @Override
    public List<Library> getAllLibraries() {
        return libraryReposity.findAll();
    }

    @Override
    public String openNewLibrary(Library library) {
        try {
            libraryReposity.save(library);
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }
}
