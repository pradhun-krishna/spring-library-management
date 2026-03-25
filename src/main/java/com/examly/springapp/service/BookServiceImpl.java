package com.examly.springapp.service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepo bookRepo;

    @Override
    public Book save(Book book) {
        return bookRepo.save(book);
    }

    @Override
    public List<Book> findAll() {
        return bookRepo.findAll();
    }

    @Override
    public Book findById(Long id) {
        return bookRepo.findById(id).orElse(null);
    }

    @Override
    public Book update(Long id, Book book) {
        if (bookRepo.existsById(id)) {
            book.setBookId(id);
            return bookRepo.save(book);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        bookRepo.deleteById(id);
    }

    @Override
    public List<Book> findByTitle(String title) {
        return bookRepo.findByTitle(title);
    }

    @Override
    public List<Book> findByCategoryName(String categoryName) {
        return bookRepo.findByBookCategoryCategoryName(categoryName);
    }
}