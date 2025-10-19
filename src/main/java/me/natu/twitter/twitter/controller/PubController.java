package me.natu.twitter.twitter.controller;

import me.natu.twitter.twitter.dto.FeedItemDTO;
import me.natu.twitter.twitter.dto.PubCreateDTO;
import me.natu.twitter.twitter.models.Pub;
import me.natu.twitter.twitter.service.PubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pub")
public class PubController {

    private PubService service;

    public  PubController(PubService service) {
        this.service = service;
    }

    @GetMapping("/feed")
    public ResponseEntity<?> getFeed(@RequestParam(value = "page", defaultValue = 0) int page,
                                     @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        return ResponseEntity.ok(service.getFeed(page, pageSize));
    }
}
