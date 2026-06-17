package com.petmatch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.petmatch.repository.UserRepository;
import com.petmatch.model.User;
import com.petmatch.service.MatchingService;
import com.petmatch.service.AnimalMatchDTO;

import java.util.List;

@RestController
@RequestMapping("/match")
@CrossOrigin
public class MatchController {

    @Autowired
    private MatchingService service;

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/{userId}")
    public List<AnimalMatchDTO> match(@PathVariable Long userId) {
        User user = userRepo.findById(userId).orElse(null);
        return service.encontrarMatches(user);
    }
}
