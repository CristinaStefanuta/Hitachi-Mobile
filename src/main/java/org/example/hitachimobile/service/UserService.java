package org.example.hitachimobile.service;

import lombok.AllArgsConstructor;
import org.example.hitachimobile.exception.InvalidCredentialsException;
import org.example.hitachimobile.model.User;
import org.example.hitachimobile.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public void createUser(String username, String password) throws InvalidCredentialsException {
        String hashedPassword = passwordEncoder.encode(password);
        String resetToken = UUID.randomUUID().toString();
        java.time.Instant resetTokenExpiry = java.time.Instant.now().plusSeconds(3600); // 1 hour from now
        User user = new User(username, hashedPassword);
        user.setPasswordResetToken(resetToken);
        user.setPasswordResetTokenExpiry(resetTokenExpiry);
        try {
            userRepository.save(user);
        } catch (Exception e) {
            throw new InvalidCredentialsException();
        }
    }

    public void findUser(String username, String password) throws InvalidCredentialsException {
        User user = userRepository.findByUsername(username);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidCredentialsException();
        }
    }

    public void confirmPasswordReset(String token, String newPassword) throws InvalidCredentialsException {
        User user = userRepository.findByPasswordResetToken(token);
        if (user == null) {
            throw new InvalidCredentialsException();
        }
        if (user.getPasswordResetTokenExpiry() == null || user.getPasswordResetTokenExpiry().isBefore(java.time.Instant.now())) {
            throw new InvalidCredentialsException();
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setPasswordResetToken(null);
        user.setPasswordResetTokenExpiry(null);
        userRepository.save(user);
    }
}
