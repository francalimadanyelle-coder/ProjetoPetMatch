package com.petmatch.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.petmatch.model.Animal;
import com.petmatch.repository.AnimalRepository;

@RestController
@RequestMapping("/animals")
@CrossOrigin
public class AnimalController {

    @Autowired
    private AnimalRepository repo;

    @PostMapping
    public Animal criar(@RequestBody Animal a) {
        a.setStatus("DISPONIVEL");
        return repo.save(a);
    }

    @GetMapping
    public List<Animal> listar() {
        return repo.findAll();
    }
}
