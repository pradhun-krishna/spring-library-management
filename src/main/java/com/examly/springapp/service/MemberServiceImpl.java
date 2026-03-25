
package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepo memberRepo;

    @Override
    public Member save(Member member) {
        return memberRepo.save(member);
    }

    @Override
    public List<Member> findAll() {
        return memberRepo.findAll();
    }

    @Override
    public Member findById(Long id) {
        return memberRepo.findById(id).orElse(null);
    }

    @Override
    public Member update(Long id, Member member) {
        if (memberRepo.existsById(id)) {
            member.setMemberId(id);
            return memberRepo.save(member);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        memberRepo.deleteById(id);
    }

    @Override
    public List<Member> findByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }

    @Override
    public List<Member> findByEmail(String email) {
        return memberRepo.findByEmail(email);
    }

    // Correctly placed inside the class
    @Override
    public Member findByUsername(String username) {
        List<Member> members = memberRepo.findMemberByAppUserUsername(username);
        return members.isEmpty() ? null : members.get(0);
    }
}