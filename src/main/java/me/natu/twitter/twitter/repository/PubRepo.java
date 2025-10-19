package me.natu.twitter.twitter.repository;

import me.natu.twitter.twitter.models.Pub;
import me.natu.twitter.twitter.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PubRepo extends JpaRepository<Pub, Long> {

    List<Pub> findAllByUser(User user);
    Optional<Pub> findByUser(User user);
}
