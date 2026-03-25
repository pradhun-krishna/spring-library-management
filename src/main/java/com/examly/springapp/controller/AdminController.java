package com.examly.springapp.controller;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.AppUserRepo;
import com.examly.springapp.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private MemberService memberService;

    @Autowired
    private AppUserRepo appUserRepo;

    @GetMapping("/users")
    public ResponseEntity<List<Member>> getAllUsers() {
        return ResponseEntity.ok(memberService.findAll());
    }
}
