package com.example.hibernate.practice1.repositories;

import com.example.hibernate.practice1.models.Library;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryReposity extends JpaRepository<Library, Long> {
}
