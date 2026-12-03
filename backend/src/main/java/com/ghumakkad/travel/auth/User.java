package com.ghumakkad.travel.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "users")
public class User {
    private static final long DEFAULT_ROLE_ID = 2L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // Only the BCrypt hash is stored, never the real password.
    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    // Filled in by MySQL (DEFAULT CURRENT_TIMESTAMP).
    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;
    
    // USER role, see V6__create_user_roles.sql
    @Column(name = "role_id", nullable = false) 
    private Long roleId;

    protected User() {
    }

    public User(String name, String email, String passwordHash) {
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.roleId = DEFAULT_ROLE_ID;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public Instant getCreatedAt() { return createdAt; }
    public Long getRoleId() { return roleId;}

}
