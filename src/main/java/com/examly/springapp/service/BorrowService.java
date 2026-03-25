package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import java.util.List;

public interface BorrowService {
    Borrow save(Borrow borrow);
    List<Borrow> findAll();
    Borrow findById(Long id);
    Borrow update(Long id, Borrow borrow);
    void deleteById(Long id);
    List<Borrow> findByMember(com.examly.springapp.model.Member member);
}