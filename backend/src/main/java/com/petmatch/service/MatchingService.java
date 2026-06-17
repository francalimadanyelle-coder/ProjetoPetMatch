package com.petmatch.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petmatch.model.Animal;
import com.petmatch.model.User;
import com.petmatch.repository.AnimalRepository;

import java.util.*;

@Service
public class MatchingService {

    @Autowired
    private AnimalRepository animalRepo;

    public List<AnimalMatchDTO> encontrarMatches(User user) {
        List<Animal> animais = animalRepo.findAll();
        List<AnimalMatchDTO> resultado = new ArrayList<>();

        for (Animal a : animais) {
            int score = 0;

            if (user.getPreferenciaEspecie() != null &&
                user.getPreferenciaEspecie().equalsIgnoreCase(a.getEspecie())) score += 30;

            if (user.getPreferenciaPorte() != null &&
                user.getPreferenciaPorte().equalsIgnoreCase(a.getPorte())) score += 20;

            if (user.getPreferenciaIdadeMax() != null &&
                a.getIdade() <= user.getPreferenciaIdadeMax()) score += 20;

            if ("calmo".equalsIgnoreCase(a.getComportamento())) score += 15;
            if ("baixa".equalsIgnoreCase(a.getEnergia())) score += 15;

            resultado.add(new AnimalMatchDTO(a, score));
        }

        resultado.sort((a,b) -> b.getScore() - a.getScore());
        return resultado;
    }
}
