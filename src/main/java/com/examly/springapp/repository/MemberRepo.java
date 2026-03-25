package com.examly.springapp.repository;

import com.examly.springapp.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MemberRepo extends JpaRepository<Member, Long> {
    List<Member> findByPhone(String phone);
    List<Member> findByEmail(String email);
    List<Member> findByParent(Member parent);
    
    @org.springframework.data.jpa.repository.Query("SELECT m FROM Member m WHERE m.user.username = :username")
    java.util.List<Member> findMemberByAppUserUsername(@org.springframework.data.repository.query.Param("username") String username);
}