package com.example.jobtrack;

import com.example.jobtrack.data.entity.UserAccount;
import com.example.jobtrack.data.repo.UserAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class JobtrackApplication {
  public static void main(String[] args){ SpringApplication.run(JobtrackApplication.class, args); }
  @Bean CommandLineRunner seed(UserAccountRepository repo, PasswordEncoder enc){
    return args -> {
      if(repo.findByUsername("user") == null){
        UserAccount u = new UserAccount();
        u.username = "user";
        u.passwordHash = enc.encode("user123");
        u.role = "USER";
        repo.save(u);
      }
    };
  }
}
