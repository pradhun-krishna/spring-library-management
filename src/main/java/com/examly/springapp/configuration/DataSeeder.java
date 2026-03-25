package com.examly.springapp.configuration;

import com.examly.springapp.model.AppUser;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.AppUserRepo;
import com.examly.springapp.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private AppUserRepo appUserRepo;

    @Autowired
    private MemberService memberService;

    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        seedAdmin("pradhuuu", "pradhuuu", "Admin Pradhuuu");
        seedAdmin("pradhunkrish", "pradhuuu", "Admin Pradhunkrish");
    }

    private void seedAdmin(String username, String password, String name) {
        AppUser user = appUserRepo.findByUsername(username).orElse(new AppUser());
        
        // Always update password to ensure it is hashed correctly
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("ADMIN");
        appUserRepo.save(user);

        if (memberService.findByUsername(username) == null) {
            Member member = new Member();
            member.setName(name);
            member.setEmail(username + "@admin.com");
            member.setUser(user);
            memberService.save(member);
        }
        System.out.println("Admin user '" + username + "' seeded/updated.");
    }
}
