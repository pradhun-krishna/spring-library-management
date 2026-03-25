package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface BookCategoryService {
    BookCategory save(BookCategory bookCategory);
    List<BookCategory> findAll();
    BookCategory findById(Long id);
    BookCategory update(Long id, BookCategory bookCategory);
    void deleteById(Long id);
    Page<BookCategory> findAll(Pageable pageable);
}