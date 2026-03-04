package com.healthyrecipe.dto;

import com.healthyrecipe.model.Recipe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RecipeDto {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    private List<String> ingredients = new ArrayList<>();
    private List<String> instructions = new ArrayList<>();

    @NotNull(message = "Prep time is required")
    @Positive(message = "Prep time must be positive")
    private Integer prepTime;

    @NotNull(message = "Cook time is required")
    @Positive(message = "Cook time must be positive")
    private Integer cookTime;

    @NotNull(message = "Servings is required")
    @Positive(message = "Servings must be positive")
    private Integer servings;

    private Recipe.Difficulty difficulty;
    private Set<Recipe.Category> categories = new HashSet<>();

    @Positive(message = "Calories must be positive")
    private Integer calories;
    
    private Double protein;
    private Double carbs;
    private Double fat;
    private Double fiber;
    private String imageUrl;

    // Constructors
    public RecipeDto() {}

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public List<String> getInstructions() { return instructions; }
    public void setInstructions(List<String> instructions) { this.instructions = instructions; }

    public Integer getPrepTime() { return prepTime; }
    public void setPrepTime(Integer prepTime) { this.prepTime = prepTime; }

    public Integer getCookTime() { return cookTime; }
    public void setCookTime(Integer cookTime) { this.cookTime = cookTime; }

    public Integer getServings() { return servings; }
    public void setServings(Integer servings) { this.servings = servings; }

    public Recipe.Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Recipe.Difficulty difficulty) { this.difficulty = difficulty; }

    public Set<Recipe.Category> getCategories() { return categories; }
    public void setCategories(Set<Recipe.Category> categories) { this.categories = categories; }

    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }

    public Double getProtein() { return protein; }
    public void setProtein(Double protein) { this.protein = protein; }

    public Double getCarbs() { return carbs; }
    public void setCarbs(Double carbs) { this.carbs = carbs; }

    public Double getFat() { return fat; }
    public void setFat(Double fat) { this.fat = fat; }

    public Double getFiber() { return fiber; }
    public void setFiber(Double fiber) { this.fiber = fiber; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}