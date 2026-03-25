package com.examly.springapp.repository;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowRepo extends JpaRepository<Borrow, Long> {
    java.util.List<Borrow> findByMember(com.examly.springapp.model.Member member);
}