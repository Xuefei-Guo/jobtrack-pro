package com.example.jobtrack.data.repo;

import com.example.jobtrack.data.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
  UserAccount findByUsername(String username);
}
