package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import java.util.List;

public interface BookService {
    Book save(Book book);
    List<Book> findAll();
    Book findById(Long id);
    Book update(Long id, Book book);
    void deleteById(Long id);
    List<Book> findByTitle(String title);
    List<Book> findByCategoryName(String categoryName);
}