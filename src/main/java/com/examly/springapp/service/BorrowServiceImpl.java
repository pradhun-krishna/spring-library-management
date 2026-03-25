package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;
import com.examly.springapp.repository.BookRepo;
import com.examly.springapp.repository.MemberRepo;
import com.examly.springapp.model.Book;
import com.examly.springapp.model.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {
    

    @Autowired
    private BorrowRepo borrowRepo;

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private MemberRepo memberRepo;

    @Override
    public Borrow save(Borrow borrow) {
        Book book = bookRepo.findById(borrow.getBook().getBookId())
            .orElseThrow(() -> new RuntimeException("Book not found"));
        Member member = memberRepo.findById(borrow.getMember().getMemberId())
            .orElseThrow(() -> new RuntimeException("Member not found"));

            // If returning a book (status == RETURNED)
            if ("RETURNED".equals(borrow.getStatus())) {
                book.setQuantity(book.getQuantity() + 1);
                bookRepo.save(book);
                
                // Calculate Fine
                if (borrow.getBorrowDate() != null && borrow.getReturnDate() != null) {
                    long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(borrow.getBorrowDate(), borrow.getReturnDate());
                    if (daysBetween > 7) {
                        double fineAmount = (daysBetween - 7) * 5.0; // 5 units per day
                        borrow.setFine(fineAmount);
                    } else {
                        borrow.setFine(0.0);
                    }
                }
                
                // Save the updated borrow record
                return borrowRepo.save(borrow);
            } else {
                // Borrowing a book
                if (book.getQuantity() > 0) {
                    book.setQuantity(book.getQuantity() - 1);
                    bookRepo.save(book);
                } else {
                    throw new RuntimeException("Book out of stock");
                }
                Borrow newBorrow = new Borrow();
                newBorrow.setBook(book);
                newBorrow.setMember(member);
                newBorrow.setBorrowDate(borrow.getBorrowDate());
                newBorrow.setReturnDate(borrow.getReturnDate());
                newBorrow.setStatus(borrow.getStatus());
                return borrowRepo.save(newBorrow);
            }
    }

    @Override
    public List<Borrow> findAll() {
        return borrowRepo.findAll();
    }

    @Override
    public Borrow findById(Long id) {
        return borrowRepo.findById(id).orElse(null);
    }

    @Override
    public Borrow update(Long id, Borrow borrow) {
        if (borrowRepo.existsById(id)) {
            borrow.setBorrowId(id);
            return borrowRepo.save(borrow);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        borrowRepo.deleteById(id);
    }

    @Override
    public java.util.List<Borrow> findByMember(com.examly.springapp.model.Member member) {
        return borrowRepo.findByMember(member);
    }
}