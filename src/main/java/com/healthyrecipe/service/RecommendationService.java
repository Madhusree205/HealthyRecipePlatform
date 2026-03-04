package com.healthyrecipe.service;

import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.repository.FavoriteRepository;
import com.healthyrecipe.repository.RecipeRepository;
import com.healthyrecipe.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    
    @Autowired
    private RecipeRepository recipeRepository;
    
    @Autowired
    private FavoriteRepository favoriteRepository;
    
    @Autowired
    private RatingRepository ratingRepository;

    public List<Recipe> getPersonalizedRecommendations(User user, int limit) {
        List<Recipe> allRecipes = recipeRepository.findAll();
        List<Recipe> favoriteRecipes = favoriteRepository.findFavoriteRecipesByUser(user);
        
        // Score recipes based on user preferences
        Map<Recipe, Double> recipeScores = new HashMap<>();
        
        for (Recipe recipe : allRecipes) {
            double score = calculateRecipeScore(recipe, user, favoriteRecipes);
            recipeScores.put(recipe, score);
        }
        
        // Sort by score and return top recommendations
        return recipeScores.entrySet().stream()
            .sorted(Map.Entry.<Recipe, Double>comparingByValue().reversed())
            .limit(limit)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    private double calculateRecipeScore(Recipe recipe, User user, List<Recipe> favoriteRecipes) {
        double score = 0.0;
        
        // Base score from average rating
        Double avgRating = ratingRepository.findAverageRatingByRecipe(recipe);
        if (avgRating != null) {
            score += avgRating * 2; // Weight: 2
        }
        
        // Dietary preferences match
        if (user.getDietaryPreferences() != null) {
            for (User.DietaryPreference preference : user.getDietaryPreferences()) {
                if (matchesDietaryPreference(recipe, preference)) {
                    score += 5; // Weight: 5 per matching preference
                }
            }
        }
        
        // Fitness goal alignment
        if (user.getFitnessGoal() != null) {
            score += calculateFitnessGoalScore(recipe, user.getFitnessGoal());
        }
        
        // Allergy check (negative score if contains allergens)
        if (user.getAllergies() != null) {
            for (String allergy : user.getAllergies()) {
                if (containsAllergen(recipe, allergy)) {
                    score -= 10; // Heavy penalty for allergens
                }
            }
        }
        
        // Category similarity to favorites
        if (!favoriteRecipes.isEmpty()) {
            score += calculateCategorySimilarity(recipe, favoriteRecipes);
        }
        
        // Popularity boost
        Long favoriteCount = favoriteRepository.countByRecipe(recipe);
        score += Math.log(favoriteCount + 1); // Logarithmic popularity boost
        
        return Math.max(0, score); // Ensure non-negative score
    }

    private boolean matchesDietaryPreference(Recipe recipe, User.DietaryPreference preference) {
        // Simple matching logic - in real implementation, this would be more sophisticated
        switch (preference) {
            case VEGETARIAN:
                return !containsMeat(recipe);
            case VEGAN:
                return !containsAnimalProducts(recipe);
            case LOW_CARB:
                return recipe.getCarbs() != null && recipe.getCarbs() < 20;
            case HIGH_PROTEIN:
                return recipe.getProtein() != null && recipe.getProtein() > 20;
            case KETO:
                return recipe.getCarbs() != null && recipe.getCarbs() < 10 && 
                       recipe.getFat() != null && recipe.getFat() > 15;
            default:
                return false;
        }
    }

    private double calculateFitnessGoalScore(Recipe recipe, User.FitnessGoal goal) {
        switch (goal) {
            case WEIGHT_LOSS:
                return recipe.getCalories() != null && recipe.getCalories() < 400 ? 3 : 0;
            case MUSCLE_GAIN:
                return recipe.getProtein() != null && recipe.getProtein() > 25 ? 3 : 0;
            case ENDURANCE:
                return recipe.getCarbs() != null && recipe.getCarbs() > 30 ? 3 : 0;
            default:
                return 1;
        }
    }

    private boolean containsAllergen(Recipe recipe, String allergy) {
        String allergyLower = allergy.toLowerCase();
        return recipe.getIngredients().stream()
            .anyMatch(ingredient -> ingredient.toLowerCase().contains(allergyLower));
    }

    private double calculateCategorySimilarity(Recipe recipe, List<Recipe> favoriteRecipes) {
        Set<Recipe.Category> favoriteCategories = favoriteRecipes.stream()
            .flatMap(r -> r.getCategories().stream())
            .collect(Collectors.toSet());
        
        long matchingCategories = recipe.getCategories().stream()
            .mapToLong(cat -> favoriteCategories.contains(cat) ? 1 : 0)
            .sum();
        
        return matchingCategories * 2; // Weight: 2 per matching category
    }

    private boolean containsMeat(Recipe recipe) {
        List<String> meatKeywords = Arrays.asList("chicken", "beef", "pork", "lamb", "fish", "turkey");
        return recipe.getIngredients().stream()
            .anyMatch(ingredient -> meatKeywords.stream()
                .anyMatch(meat -> ingredient.toLowerCase().contains(meat)));
    }

    private boolean containsAnimalProducts(Recipe recipe) {
        List<String> animalProducts = Arrays.asList("chicken", "beef", "pork", "lamb", "fish", "turkey", 
                                                   "milk", "cheese", "butter", "egg", "cream", "yogurt");
        return recipe.getIngredients().stream()
            .anyMatch(ingredient -> animalProducts.stream()
                .anyMatch(product -> ingredient.toLowerCase().contains(product)));
    }

    public List<Recipe> getRecommendationsByCategory(Recipe.Category category, int limit) {
        return recipeRepository.findByCategories(Arrays.asList(category))
            .stream()
            .limit(limit)
            .collect(Collectors.toList());
    }

    public List<Recipe> getHealthyRecommendations(int maxCalories, int limit) {
        return recipeRepository.findByCaloriesLessThanEqual(maxCalories)
            .stream()
            .limit(limit)
            .collect(Collectors.toList());
    }
}