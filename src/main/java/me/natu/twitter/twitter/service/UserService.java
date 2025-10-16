package me.natu.twitter.twitter.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import me.natu.twitter.twitter.models.User;
import me.natu.twitter.twitter.repository.UserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private UserRepo repo;
    @Getter
    private PasswordEncoder encoder;

    public UserService(UserRepo repo) {
        this.repo = repo;
        this.encoder = new BCryptPasswordEncoder();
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
        String pw = encoder.encode(passwd);
        user.setPasswd(pw);
        return repo.save(user);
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

}
