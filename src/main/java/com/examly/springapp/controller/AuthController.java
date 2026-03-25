package com.examly.springapp.controller;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.AppUserRepo;
import com.examly.springapp.service.MemberService;
import com.examly.springapp.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AppUserRepo appUserRepo;
    @Autowired
    private MemberService memberService;
    @Autowired
    private JwtUtil jwtUtil;


    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (appUserRepo.findByUsername(req.getUsername()).isPresent()) {
             return ResponseEntity.badRequest().body("Username taken");
        }
        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("USER");
        appUserRepo.save(user);

        Member member = new Member();
        member.setName(req.getName());
        member.setEmail(req.getUsername()); // using username as email for simplicity or req.getEmail()
        member.setUser(user);
        memberService.save(member);

        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/registerChild")
    public ResponseEntity<?> registerChild(@RequestBody RegisterRequest req, Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).build();
        Member parent = memberService.findByUsername(authentication.getName());
        if (parent == null) return ResponseEntity.status(404).body("Parent not found");

        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole("CHILD");
        appUserRepo.save(user);

        Member child = new Member();
        child.setName(req.getName());
        child.setUser(user);
        child.setParent(parent);
        memberService.save(child);

        return ResponseEntity.ok("Child registered");
    }

    public static class RegisterRequest {
        private String username;
        private String password;
        private String name;
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AppUser user) {
        AppUser dbUser = appUserRepo.findByUsername(user.getUsername()).orElse(null);
        if (dbUser != null) {
            if (dbUser.isLocked()) {
                return ResponseEntity.status(403).body("Account is locked by parent");
            }
            if (passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
                String token = jwtUtil.generateToken(user.getUsername());
                java.util.Map<String, String> response = new java.util.HashMap<>();
                response.put("token", token);
                response.put("role", dbUser.getRole());
                response.put("username", dbUser.getUsername());
                return ResponseEntity.ok(response);
            }
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}
