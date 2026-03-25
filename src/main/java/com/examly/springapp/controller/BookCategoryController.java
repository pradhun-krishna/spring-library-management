package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService bookCategoryService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) BookCategory bookCategory) {
        if (bookCategory == null) return ResponseEntity.badRequest().build();
        BookCategory saved = bookCategoryService.save(bookCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<BookCategory> categories = bookCategoryService.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        BookCategory category = bookCategoryService.findById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> update(@PathVariable Long id, @RequestBody BookCategory bookCategory) {
        BookCategory updated = bookCategoryService.update(id, bookCategory);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookCategoryService.deleteById(id);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getPage(@PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> categories = bookCategoryService.findAll(pageable);
        return ResponseEntity.ok(categories);
    }
}