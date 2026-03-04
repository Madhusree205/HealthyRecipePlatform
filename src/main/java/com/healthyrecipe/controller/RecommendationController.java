package com.healthyrecipe.controller;

import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.security.UserPrincipal;
import com.healthyrecipe.service.RecommendationService;
import com.healthyrecipe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @Autowired
    private UserService userService;

    @GetMapping("/recommendations")
    public String viewRecommendations(@AuthenticationPrincipal UserPrincipal userPrincipal, Model model) {
        User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
        if (user != null) {
            List<Recipe> recommendations = recommendationService.getPersonalizedRecommendations(user, 10);
            model.addAttribute("recommendations", recommendations);
        }
        return "recommendations/list";
    }

    @GetMapping("/api/recommendations/personalized")
    @ResponseBody
    public ResponseEntity<List<Recipe>> getPersonalizedRecommendations(
            @RequestParam(defaultValue = "10") int limit,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        
        User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().build();
        }
        
        List<Recipe> recommendations = recommendationService.getPersonalizedRecommendations(user, limit);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/api/recommendations/category/{category}")
    @ResponseBody
    public ResponseEntity<List<Recipe>> getRecommendationsByCategory(
            @PathVariable Recipe.Category category,
            @RequestParam(defaultValue = "10") int limit) {
        
        List<Recipe> recommendations = recommendationService.getRecommendationsByCategory(category, limit);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/api/recommendations/healthy")
    @ResponseBody
    public ResponseEntity<List<Recipe>> getHealthyRecommendations(
            @RequestParam(defaultValue = "400") int maxCalories,
            @RequestParam(defaultValue = "10") int limit) {
        
        List<Recipe> recommendations = recommendationService.getHealthyRecommendations(maxCalories, limit);
        return ResponseEntity.ok(recommendations);
    }
}