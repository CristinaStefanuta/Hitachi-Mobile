package org.example.hitachimobile.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Data
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"username"}), name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String passwordResetToken;
    private Instant passwordResetTokenExpiry;

    public User() {
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
