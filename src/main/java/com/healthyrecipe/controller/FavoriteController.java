package com.healthyrecipe.controller;

import com.healthyrecipe.model.Favorite;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.security.UserPrincipal;
import com.healthyrecipe.service.FavoriteService;
import com.healthyrecipe.service.RecipeService;
import com.healthyrecipe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private UserService userService;

    @GetMapping("/favorites")
    public String viewFavorites(@AuthenticationPrincipal UserPrincipal userPrincipal, Model model) {
        User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
        if (user != null) {
            List<Recipe> favoriteRecipes = favoriteService.getUserFavoriteRecipes(user);
            model.addAttribute("favoriteRecipes", favoriteRecipes);
        }
        return "favorites/list";
    }

    @PostMapping("/api/favorites")
    @ResponseBody
    public ResponseEntity<?> addToFavorites(@RequestParam Long recipeId,
                                          @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
            Recipe recipe = recipeService.findById(recipeId).orElse(null);
            
            if (user == null || recipe == null) {
                return ResponseEntity.badRequest().body("User or Recipe not found");
            }

            Favorite favorite = favoriteService.addToFavorites(user, recipe);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Added to favorites");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/api/favorites/recipe/{recipeId}")
    @ResponseBody
    public ResponseEntity<?> removeFromFavorites(@PathVariable Long recipeId,
                                               @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
            Recipe recipe = recipeService.findById(recipeId).orElse(null);
            
            if (user == null || recipe == null) {
                return ResponseEntity.badRequest().body("User or Recipe not found");
            }

            favoriteService.removeFromFavorites(user, recipe);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Removed from favorites");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}