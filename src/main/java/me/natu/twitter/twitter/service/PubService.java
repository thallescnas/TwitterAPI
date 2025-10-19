package me.natu.twitter.twitter.service;


import me.natu.twitter.twitter.dto.FeedDTO;
import me.natu.twitter.twitter.dto.FeedItemDTO;
import me.natu.twitter.twitter.models.Pub;
import me.natu.twitter.twitter.repository.PubRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    public FeedDTO getFeed(int page, int pageSize) {
        Page<FeedItemDTO> posts = repo.findAll(PageRequest.of(page, pageSize, Sort.Direction.DESC, "createdAt"))
                .map(pub ->
                        new FeedItemDTO(
                                pub.getText(),
                                pub.getUser().getUsername(),
                                pub.getID()));
        return new FeedDTO(posts.getContent(), page, pageSize, posts.getTotalPages(), posts.getTotalElements());
    }
}
