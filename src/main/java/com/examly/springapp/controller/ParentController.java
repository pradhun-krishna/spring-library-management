package com.examly.springapp.controller;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.AppUserRepo;
import com.examly.springapp.repository.MemberRepo;
import com.examly.springapp.service.MemberService;
import com.examly.springapp.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/parent")
public class ParentController {

    @Autowired
    private MemberService memberService;

    @Autowired
    private MemberRepo memberRepo;

    @Autowired
    private AppUserRepo appUserRepo;

    @Autowired
    private BorrowService borrowService;

    @GetMapping("/children")
    public ResponseEntity<?> getChildren(Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).build();
        Member parent = memberService.findByUsername(authentication.getName());
        if (parent == null) return ResponseEntity.status(404).body("Parent not found");

        List<Member> children = memberRepo.findByParent(parent);
        return ResponseEntity.ok(children);
    }

    @PutMapping("/children/{childId}/toggle-lock")
    public ResponseEntity<?> toggleChildLock(@PathVariable Long childId, Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).build();
        Member parent = memberService.findByUsername(authentication.getName());
        
        Member child = memberRepo.findById(childId).orElse(null);
        if (child == null) return ResponseEntity.notFound().build();

        // Verify that this child actually belongs to this parent
        if (child.getParent() == null || !child.getParent().getMemberId().equals(parent.getMemberId())) {
            return ResponseEntity.status(403).body("Not your child");
        }

        AppUser childUser = child.getUser();
        if (childUser != null) {
            childUser.setLocked(!childUser.isLocked());
            appUserRepo.save(childUser);
            return ResponseEntity.ok(Map.of("isLocked", childUser.isLocked()));
        }

        return ResponseEntity.badRequest().body("Child has no user account");
    }

    @GetMapping("/children/{childId}/borrows")
    public ResponseEntity<?> getChildBorrows(@PathVariable Long childId, Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).build();
        Member parent = memberService.findByUsername(authentication.getName());

        Member child = memberRepo.findById(childId).orElse(null);
        if (child == null) return ResponseEntity.notFound().build();

        if (child.getParent() == null || !child.getParent().getMemberId().equals(parent.getMemberId())) {
            return ResponseEntity.status(403).body("Not your child");
        }

        List<com.examly.springapp.model.Borrow> borrows = borrowService.findByMember(child);
        return ResponseEntity.ok(borrows);
    }
}
