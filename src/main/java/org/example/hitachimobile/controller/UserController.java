package org.example.hitachimobile.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.hitachimobile.dto.LoginRequest;
import org.example.hitachimobile.dto.RegistrationRequest;
import org.example.hitachimobile.exception.InvalidCredentialsException;
import org.example.hitachimobile.exception.InvalidOrExpiredTokenException;
import org.example.hitachimobile.model.User;
import org.example.hitachimobile.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/users")
@AllArgsConstructor
@Validated
public class UserController {
    private UserService userService;

    @PostMapping(path = "/registration")
    public ResponseEntity<String> registerUser(@RequestBody @Valid RegistrationRequest request) throws InvalidCredentialsException {
        userService.createUser(request.username(), request.password());
        return ResponseEntity.ok("User Registration Successful");
    }

    @PostMapping(path = "/log-in")
    public ResponseEntity<String> logIn(@RequestBody @Valid LoginRequest request) {
        try {
            userService.findUser(request.username(), request.password());
            return ResponseEntity.ok("User successfully logged in");
        } catch (InvalidCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Bad credentials");
        }
    }

    @PostMapping(path = "/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        var session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return ResponseEntity.ok("User successfully logged out");
    }

    @PostMapping(path = "/password-reset/confirm")
    public ResponseEntity<String> confirmPasswordReset(@RequestBody @Valid org.example.hitachimobile.dto.PasswordResetConfirmRequest request) {
        try {
            userService.confirmPasswordReset(request.getToken(), request.getNewPassword());
            return ResponseEntity.ok("Password reset successful");
        } catch (InvalidOrExpiredTokenException | InvalidCredentialsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
