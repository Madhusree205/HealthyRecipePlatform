package com.healthyrecipe.service;

import com.healthyrecipe.model.Favorite;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FavoriteService {
    
    @Autowired
    private FavoriteRepository favoriteRepository;

    public Favorite addToFavorites(User user, Recipe recipe) {
        if (favoriteRepository.existsByUserAndRecipe(user, recipe)) {
            throw new RuntimeException("Recipe already in favorites");
        }
        
        Favorite favorite = new Favorite(user, recipe);
        return favoriteRepository.save(favorite);
    }

    public void removeFromFavorites(User user, Recipe recipe) {
        Optional<Favorite> favorite = favoriteRepository.findByUserAndRecipe(user, recipe);
        if (favorite.isPresent()) {
            favoriteRepository.delete(favorite.get());
        }
    }

    public List<Recipe> getUserFavoriteRecipes(User user) {
        return favoriteRepository.findFavoriteRecipesByUser(user);
    }

    public boolean isFavorite(User user, Recipe recipe) {
        return favoriteRepository.existsByUserAndRecipe(user, recipe);
    }

    public Long getFavoriteCount(Recipe recipe) {
        return favoriteRepository.countByRecipe(recipe);
    }
}