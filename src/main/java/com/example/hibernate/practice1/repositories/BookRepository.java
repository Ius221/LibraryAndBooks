package com.example.hibernate.practice1.repositories;

import com.example.hibernate.practice1.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
