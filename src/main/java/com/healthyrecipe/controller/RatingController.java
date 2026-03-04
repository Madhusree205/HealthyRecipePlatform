package com.healthyrecipe.controller;

import com.healthyrecipe.model.Rating;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.security.UserPrincipal;
import com.healthyrecipe.service.RatingService;
import com.healthyrecipe.service.RecipeService;
import com.healthyrecipe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private UserService userService;

    @PostMapping("/api/ratings")
    @ResponseBody
    public ResponseEntity<?> addRating(@RequestParam Long recipeId,
                                     @RequestParam Integer rating,
                                     @RequestParam(required = false) String review,
                                     @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
            Recipe recipe = recipeService.findById(recipeId).orElse(null);
            
            if (user == null || recipe == null) {
                return ResponseEntity.badRequest().body("User or Recipe not found");
            }

            Rating newRating = ratingService.addOrUpdateRating(user, recipe, rating, review);
            return ResponseEntity.ok(newRating);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping("/api/ratings/recipe/{recipeId}")
    @ResponseBody
    public ResponseEntity<List<Rating>> getRecipeRatings(@PathVariable Long recipeId) {
        Recipe recipe = recipeService.findById(recipeId).orElse(null);
        if (recipe == null) {
            return ResponseEntity.notFound().build();
        }
        
        List<Rating> ratings = ratingService.getRecipeRatings(recipe);
        return ResponseEntity.ok(ratings);
    }
}