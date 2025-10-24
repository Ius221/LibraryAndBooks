package com.example.hibernate.practice1.service;

import com.example.hibernate.practice1.models.Library;
import com.example.hibernate.practice1.repositories.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryServiceImpl implements LibraryService {

    @Autowired
    private LibraryRepository libraryRepository;

    @Override
    public List<String> getAllLibrariesName() {
        List<Library> allLibraries = libraryRepository.findAll();
        return allLibraries
                .stream()
                .map(Library::getName)
                .toList();
    }

    @Override
    public String deleteLibrary(String id) {
        try {
            libraryRepository.deleteById(Long.parseLong(id));
        } catch (Exception e) {
            return "Failed";
        }
        return "success";
    }

    @Override
    public Library getSingleLibrary(String id) {
        return libraryRepository.findById(Long.parseLong(id)).orElse(null);
    }

    @Override
    public String openNewLibrary(Library library) {
        try {
            libraryRepository.save(library);
        } catch (Exception e) {
            return "Failed";
        }
        return "Success";
    }
}
