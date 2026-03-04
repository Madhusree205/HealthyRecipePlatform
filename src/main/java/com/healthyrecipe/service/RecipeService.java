package com.healthyrecipe.service;

import com.healthyrecipe.dto.RecipeDto;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RecipeService {
    
    @Autowired
    private RecipeRepository recipeRepository;

    public Recipe createRecipe(RecipeDto recipeDto, User author) {
        Recipe recipe = new Recipe();
        recipe.setTitle(recipeDto.getTitle());
        recipe.setDescription(recipeDto.getDescription());
        recipe.setIngredients(recipeDto.getIngredients());
        recipe.setInstructions(recipeDto.getInstructions());
        recipe.setPrepTime(recipeDto.getPrepTime());
        recipe.setCookTime(recipeDto.getCookTime());
        recipe.setServings(recipeDto.getServings());
        recipe.setDifficulty(recipeDto.getDifficulty());
        recipe.setCategories(recipeDto.getCategories());
        recipe.setCalories(recipeDto.getCalories());
        recipe.setProtein(recipeDto.getProtein());
        recipe.setCarbs(recipeDto.getCarbs());
        recipe.setFat(recipeDto.getFat());
        recipe.setFiber(recipeDto.getFiber());
        recipe.setImageUrl(recipeDto.getImageUrl());
        recipe.setAuthor(author);

        return recipeRepository.save(recipe);
    }

    public Recipe updateRecipe(Long id, RecipeDto recipeDto, User user) {
        Recipe recipe = recipeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Recipe not found"));

        if (!recipe.getAuthor().getId().equals(user.getId()) && !user.getRole().equals(User.Role.ADMIN)) {
            throw new RuntimeException("You don't have permission to update this recipe");
        }

        recipe.setTitle(recipeDto.getTitle());
        recipe.setDescription(recipeDto.getDescription());
        recipe.setIngredients(recipeDto.getIngredients());
        recipe.setInstructions(recipeDto.getInstructions());
        recipe.setPrepTime(recipeDto.getPrepTime());
        recipe.setCookTime(recipeDto.getCookTime());
        recipe.setServings(recipeDto.getServings());
        recipe.setDifficulty(recipeDto.getDifficulty());
        recipe.setCategories(recipeDto.getCategories());
        recipe.setCalories(recipeDto.getCalories());
        recipe.setProtein(recipeDto.getProtein());
        recipe.setCarbs(recipeDto.getCarbs());
        recipe.setFat(recipeDto.getFat());
        recipe.setFiber(recipeDto.getFiber());
        recipe.setImageUrl(recipeDto.getImageUrl());

        return recipeRepository.save(recipe);
    }

    public void deleteRecipe(Long id, User user) {
        Recipe recipe = recipeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Recipe not found"));

        if (!recipe.getAuthor().getId().equals(user.getId()) && !user.getRole().equals(User.Role.ADMIN)) {
            throw new RuntimeException("You don't have permission to delete this recipe");
        }

        recipeRepository.delete(recipe);
    }

    public Optional<Recipe> findById(Long id) {
        return recipeRepository.findById(id);
    }

    public Page<Recipe> findAll(Pageable pageable) {
        return recipeRepository.findAll(pageable);
    }

    public Page<Recipe> findByAuthor(User author, Pageable pageable) {
        return recipeRepository.findByAuthor(author, pageable);
    }

    public Page<Recipe> searchRecipes(String keyword, Pageable pageable) {
        return recipeRepository.findByKeyword(keyword, pageable);
    }

    public List<Recipe> findByCaloriesLessThanEqual(Integer maxCalories) {
        return recipeRepository.findByCaloriesLessThanEqual(maxCalories);
    }

    public List<Recipe> findByTotalTimeLessThanEqual(Integer maxTime) {
        return recipeRepository.findByTotalTimeLessThanEqual(maxTime);
    }

    public List<Recipe> findByCategories(List<Recipe.Category> categories) {
        return recipeRepository.findByCategories(categories);
    }

    public Page<Recipe> findLatestRecipes(Pageable pageable) {
        return recipeRepository.findLatestRecipes(pageable);
    }
}