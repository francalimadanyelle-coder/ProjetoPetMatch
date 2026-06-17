package com.petmatch.service;

import com.petmatch.model.Animal;

public class AnimalMatchDTO {
    private Animal animal;
    private int score;

    public AnimalMatchDTO(Animal animal, int score) {
        this.animal = animal;
        this.score = score;
    }

    public Animal getAnimal() { return animal; }
    public int getScore() { return score; }
}
