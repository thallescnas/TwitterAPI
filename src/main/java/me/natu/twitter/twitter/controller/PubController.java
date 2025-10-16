package me.natu.twitter.twitter.controller;

import me.natu.twitter.twitter.dto.PubCreateDTO;
import me.natu.twitter.twitter.models.Pub;
import me.natu.twitter.twitter.service.PubService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pub")
public class PubController {

    private PubService service;

    public  PubController(PubService service) {
        this.service = service;
    }

    @PostMapping("/post")
    public ResponseEntity<PubCreateDTO> createPub(@RequestBody Pub pub) {

    }
}
