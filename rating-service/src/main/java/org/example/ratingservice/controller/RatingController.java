package org.example.ratingservice.controller;


import org.example.ratingservice.model.Rating;
import org.example.ratingservice.service.RatingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    private final RatingService service;

    public RatingController(RatingService service) {
        this.service = service;
    }

    // ➕ Ajouter une note
    @PostMapping
    public Rating create(@RequestBody Rating rating) {
        return service.create(rating);
    }

    // 🔍 Voir une note
    @GetMapping("/{id}")
    public Rating getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // 📋 Notes par utilisateur
    @GetMapping("/user/{userId}")
    public List<Rating> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    // ❌ Supprimer
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}
