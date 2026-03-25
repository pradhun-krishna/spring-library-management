package com.examly.springapp.controller;


import com.examly.springapp.model.Borrow;
import com.examly.springapp.model.Book;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.BorrowService;
import com.examly.springapp.service.BookService;
import com.examly.springapp.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private BookService bookService;

    @Autowired
    private MemberService memberService;

    // GET ALL BORROWS
    @GetMapping
    public ResponseEntity<?> getAllBorrows() {
        return ResponseEntity.ok(borrowService.findAll());
    }

    @GetMapping("/my")
    public ResponseEntity<List<Borrow>> getMyBorrows(Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).build();
        Member member = memberService.findByUsername(authentication.getName());
        if (member == null) return ResponseEntity.status(404).build();
        
        List<Borrow> all = borrowService.findAll();
        List<Borrow> myBorrows = all.stream()
            .filter(b -> b.getMember().getMemberId().equals(member.getMemberId()))
            .collect(java.util.stream.Collectors.toList());
        
        return ResponseEntity.ok(myBorrows);
    }


    // CREATE BORROW (expects {"bookId": ...})
    @PostMapping
    public ResponseEntity<?> createBorrow(@RequestBody BorrowRequest borrowRequest, Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        Member member = memberService.findByUsername(authentication.getName());
        if (member == null) {
            return ResponseEntity.status(404).body("Member not found");
        }
        Book book = bookService.findById(borrowRequest.getBookId());
        if (book == null) {
            return ResponseEntity.status(404).body("Book not found");
        }
        Borrow borrow = new Borrow();
        borrow.setBook(book);
        borrow.setMember(member);
        borrow.setBorrowDate(java.time.LocalDate.now());
        borrow.setStatus("BORROWED");
        Borrow savedBorrow = borrowService.save(borrow);
        return ResponseEntity.ok(savedBorrow);
    }

    // RETURN BOOK
    @PutMapping("/{id}/return")
    public ResponseEntity<?> returnBook(@PathVariable Long id) {
        Borrow borrow = borrowService.findById(id);
        if (borrow == null) {
            return ResponseEntity.notFound().build();
        }
        borrow.setReturnDate(java.time.LocalDate.now());
        borrow.setStatus("RETURNED");
        return ResponseEntity.ok(borrowService.save(borrow));
    }

    // GET BORROW BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Borrow> getBorrowById(@PathVariable Long id) {
        Borrow found = borrowService.findById(id);
        if (found == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(found);
    }

    // DTO for borrow request
    public static class BorrowRequest {
        private Long bookId;
        public Long getBookId() { return bookId; }
        public void setBookId(Long bookId) { this.bookId = bookId; }
    }
}