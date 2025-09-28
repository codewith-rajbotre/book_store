package com.example.BookApplicationExample.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookApplicationExample.entity.Book;



public interface BookRepository extends JpaRepository<Book, Integer>{
    public Book findBookByTitle(String title);
}