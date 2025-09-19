package com.example.jobtrack.data.entity;

import jakarta.persistence.*;

@Entity
public class UserAccount {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
  @Column(unique = true, nullable = false) public String username;
  public String passwordHash;
  public String role = "USER";
}
