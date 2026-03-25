package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import java.util.List;

public interface MemberService {
    Member save(Member member);
    List<Member> findAll();
    Member findById(Long id);
    Member update(Long id, Member member);
    void deleteById(Long id);
    List<Member> findByPhone(String phone);
    List<Member> findByEmail(String email);
    // For authentication-based lookup
    Member findByUsername(String username);
}