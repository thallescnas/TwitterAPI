package me.natu.twitter.twitter.controller;

import me.natu.twitter.twitter.dto.LoginRequest;
import me.natu.twitter.twitter.dto.LoginResponse;
import me.natu.twitter.twitter.execeptions.UserExistsException;
import me.natu.twitter.twitter.models.User;
import me.natu.twitter.twitter.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final JwtEncoder jwtEncoder;
    private UserService service;

    public UserController(UserService service, JwtEncoder jwtEncoder) {
        this.service = service;
        this.jwtEncoder = jwtEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        service.registerUser(user, user.getPasswd());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest l) {
        return ResponseEntity.ok(service.loginUser(l.username(), l.password()));
    }

}
