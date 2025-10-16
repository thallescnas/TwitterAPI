package me.natu.twitter.twitter.service;


import me.natu.twitter.twitter.models.Pub;
import me.natu.twitter.twitter.repository.PubRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PubService {

    private PubRepo repo;
    private UserService service;


    public PubService(PubRepo repo, UserService service) {
        this.repo = repo;
        this.service = service;
    }


    public Pub findLastByUser(String username) {
        return repo.findAllByUser(service.findUserByUsername(username)).getLast();
    }

    public List<Pub> findAllByUser(String username) {
        return repo.findAllByUser(service.findUserByUsername(username));
    }

    public Pub createPub(Pub pub) {
        return repo.save(pub);
    }
    public void deletePub(Pub pub) {
        repo.delete(pub);
    }


}
