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
    public ResponseEntity<Object> register(@RequestBody User user) {
        if(!service.existsUser(user.getUsername())) {
            service.registerUser(user, user.getPasswd());
        } else throw new UserExistsException("User already exists!");
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest l) {
        if(service.existsUser(l.username()) && service.getEncoder().matches(l.password(), service.findUserByUsername(l.username()).getPasswd())) {
            Instant expiresIn = Instant.now().plusSeconds(86400L);
            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer("tuita")
                    .subject(service.findUserByUsername(l.username()).getId().toString())
                    .issuedAt(Instant.now())
                    .expiresAt(expiresIn)
                    .build();
            String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
            return ResponseEntity.ok(new LoginResponse(token, 86400L));
        } else throw new BadCredentialsException("Login ou senha incorretos!");
    }

}
