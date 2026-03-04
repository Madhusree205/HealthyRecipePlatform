package com.healthyrecipe.service;

import com.healthyrecipe.model.Rating;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {
    
    @Autowired
    private RatingRepository ratingRepository;

    public Rating addOrUpdateRating(User user, Recipe recipe, Integer rating, String review) {
        Optional<Rating> existingRating = ratingRepository.findByUserAndRecipe(user, recipe);
        
        Rating ratingEntity;
        if (existingRating.isPresent()) {
            ratingEntity = existingRating.get();
            ratingEntity.setRating(rating);
            ratingEntity.setReview(review);
        } else {
            ratingEntity = new Rating(rating, review, user, recipe);
        }
        
        return ratingRepository.save(ratingEntity);
    }

    public List<Rating> getRecipeRatings(Recipe recipe) {
        return ratingRepository.findByRecipeOrderByCreatedAtDesc(recipe);
    }

    public Double getAverageRating(Recipe recipe) {
        return ratingRepository.findAverageRatingByRecipe(recipe);
    }

    public Long getRatingCount(Recipe recipe) {
        return ratingRepository.countByRecipe(recipe);
    }
}