package org.example.ratingservice.service;


import org.example.ratingservice.model.Rating;
import org.example.ratingservice.repository.RatingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RatingService {

    private final RatingRepository repository;

    public RatingService(RatingRepository repository) {
        this.repository = repository;
    }

    public Rating create(Rating rating) {
        rating.setCreatedAt(LocalDateTime.now());
        return repository.save(rating);
    }

    public Rating getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rating not found"));
    }

    public List<Rating> getByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
