package com.example.hibernate.practice1.repositories;

import com.example.hibernate.practice1.models.Library;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibraryRepository extends JpaRepository<Library, Long> {
}
