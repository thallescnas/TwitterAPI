package me.natu.twitter.twitter.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import me.natu.twitter.twitter.dto.LoginRequest;
import me.natu.twitter.twitter.dto.LoginResponse;
import me.natu.twitter.twitter.execeptions.UserExistsException;
import me.natu.twitter.twitter.models.User;
import me.natu.twitter.twitter.repository.UserRepo;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private JwtEncoder jwtEncoder;
    private UserRepo repo;
    @Getter
    private PasswordEncoder encoder;

    public UserService(UserRepo repo, JwtEncoder jwtEncoder) {
        this.repo = repo;
        this.encoder = new BCryptPasswordEncoder();
        this.jwtEncoder = jwtEncoder;
    }


    public User findUserById(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found!"));
    }

    public User findUserByUsername(String username) {
        return repo.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found!"));
    }

    public List<User> findAllUsers() {
        return repo.findAll();
    }

    public User registerUser(User user, String passwd) {
        if (!existsUser(user.getUsername())) {
            String pw = encoder.encode(passwd);
            user.setPasswd(pw);
            return repo.save(user);
        } else throw new UserExistsException("User already exists!");

    }

    public User findUserByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("User not found!"));
    }

    public void deleteUser(UUID id) {
        repo.deleteById(id);
    }

    public boolean existsUser(String username) {
        return repo.existsByUsername(username);
    }


    public LoginResponse loginUser(String username, String password) {
        if(repo.existsByUsername(username) && encoder.matches(password, findUserByUsername(username).getPasswd())) {
            Instant expiresIn = Instant.now().plusSeconds(86400L);
            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer("tuita")
                    .subject(findUserByUsername(username).getId().toString())
                    .expiresAt(expiresIn)
                    .issuedAt(Instant.now())
                    .build();
            String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
            return new LoginResponse(token, 86400L);
        } else throw new BadCredentialsException("Username or password incorrect!");
    }

}
