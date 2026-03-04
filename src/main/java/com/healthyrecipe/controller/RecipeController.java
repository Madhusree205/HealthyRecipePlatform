package com.healthyrecipe.controller;

import com.healthyrecipe.dto.RecipeDto;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.security.UserPrincipal;
import com.healthyrecipe.service.RecipeService;
import com.healthyrecipe.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private UserService userService;

    @Autowired
    private com.healthyrecipe.repository.RatingRepository ratingRepository;

    @GetMapping("/recipes")
    public String listRecipes(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) String search,
                             Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Recipe> recipes;
        
        if (search != null && !search.trim().isEmpty()) {
            recipes = recipeService.searchRecipes(search, pageable);
            model.addAttribute("search", search);
        } else {
            recipes = recipeService.findLatestRecipes(pageable);
        }
        
        model.addAttribute("recipes", recipes);
        return "recipes/list";
    }

    @GetMapping("/recipe/new")
    public String testCreateForm(Model model) {
        System.out.println("=== TEST: NEW RECIPE FORM ACCESSED ===");
        model.addAttribute("recipeDto", new RecipeDto());
        model.addAttribute("difficulties", Recipe.Difficulty.values());
        model.addAttribute("categories", Recipe.Category.values());
        return "recipes/create";
    }

    @GetMapping("/recipes/create")
    public String createRecipeForm(@AuthenticationPrincipal UserPrincipal userPrincipal, Model model) {
        System.out.println("=== DEBUG: CREATE RECIPE FORM ACCESSED ===");
        System.out.println("DEBUG: Request URL: /recipes/create");
        
        if (userPrincipal == null) {
            System.out.println("DEBUG: User principal is null, redirecting to login");
            return "redirect:/login";
        }
        
        System.out.println("DEBUG: User principal username: " + userPrincipal.getUsername());
        
        User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
        if (user == null) {
            System.out.println("DEBUG: User not found, redirecting to login");
            return "redirect:/login";
        }
        
        System.out.println("DEBUG: User found - ID: " + user.getId() + ", Role: " + user.getRole());
        
        if (!user.getRole().equals(User.Role.CHEF) && !user.getRole().equals(User.Role.ADMIN)) {
            System.out.println("DEBUG: User is not chef or admin (role: " + user.getRole() + "), showing access denied");
            return "error/access-denied";
        }
        
        System.out.println("DEBUG: User is authorized, preparing create form");
        model.addAttribute("recipeDto", new RecipeDto());
        model.addAttribute("difficulties", Recipe.Difficulty.values());
        model.addAttribute("categories", Recipe.Category.values());
        System.out.println("DEBUG: Returning template: recipes/create");
        return "recipes/create";
    }

    @PostMapping("/recipes/create")
    public String createRecipe(@Valid @ModelAttribute RecipeDto recipeDto,
                              BindingResult result,
                              @RequestParam("ingredientsText") String ingredientsText,
                              @RequestParam("instructionsText") String instructionsText,
                              @AuthenticationPrincipal UserPrincipal userPrincipal,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("difficulties", Recipe.Difficulty.values());
            model.addAttribute("categories", Recipe.Category.values());
            return "recipes/create";
        }

        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Parse ingredients and instructions from text
            if (ingredientsText != null && !ingredientsText.trim().isEmpty()) {
                String[] ingredients = ingredientsText.split("\\n");
                recipeDto.setIngredients(java.util.Arrays.asList(ingredients));
            }
            
            if (instructionsText != null && !instructionsText.trim().isEmpty()) {
                String[] instructions = instructionsText.split("\\n");
                recipeDto.setInstructions(java.util.Arrays.asList(instructions));
            }
            
            Recipe recipe = recipeService.createRecipe(recipeDto, user);
            redirectAttributes.addFlashAttribute("successMessage", "Recipe created successfully!");
            return "redirect:/recipes/" + recipe.getId();
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("difficulties", Recipe.Difficulty.values());
            model.addAttribute("categories", Recipe.Category.values());
            return "recipes/create";
        }
    }

    @GetMapping("/recipes/{id:[0-9]+}")
    public String viewRecipe(@PathVariable Long id, Model model) {
        System.out.println("=== DEBUG: VIEW RECIPE ACCESSED ===");
        System.out.println("DEBUG: Recipe ID parameter: " + id);
        try {
            Optional<Recipe> recipeOpt = recipeService.findById(id);
            if (recipeOpt.isPresent()) {
                Recipe recipe = recipeOpt.get();
                System.out.println("DEBUG: Recipe found: " + recipe.getTitle());
                System.out.println("DEBUG: Recipe author: " + (recipe.getAuthor() != null ? recipe.getAuthor().getUsername() : "null"));
                System.out.println("DEBUG: Recipe ingredients: " + (recipe.getIngredients() != null ? recipe.getIngredients().size() : "null"));
                System.out.println("DEBUG: Recipe instructions: " + (recipe.getInstructions() != null ? recipe.getInstructions().size() : "null"));
                
                // Calculate rating statistics
                java.util.List<com.healthyrecipe.model.Rating> ratings = ratingRepository.findByRecipe(recipe);
                double averageRating = ratings.stream().mapToInt(com.healthyrecipe.model.Rating::getRating).average().orElse(0.0);
                int totalRatings = ratings.size();
                
                model.addAttribute("recipe", recipe);
                model.addAttribute("averageRating", Math.round(averageRating * 10.0) / 10.0);
                model.addAttribute("totalRatings", totalRatings);
                model.addAttribute("ratings", ratings);
                return "recipes/view";
            }
            System.out.println("DEBUG: Recipe not found, redirecting to /recipes");
            return "redirect:/recipes";
        } catch (Exception e) {
            System.out.println("DEBUG: Exception in viewRecipe: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("errorMessage", "Recipe not found");
            return "redirect:/recipes";
        }
    }

    @GetMapping("/recipes/{id:[0-9]+}/edit")
    public String editRecipeForm(@PathVariable Long id, 
                                @AuthenticationPrincipal UserPrincipal userPrincipal,
                                Model model) {
        Optional<Recipe> recipeOpt = recipeService.findById(id);
        if (recipeOpt.isEmpty()) {
            return "redirect:/recipes";
        }

        Recipe recipe = recipeOpt.get();
        User user = userService.findByUsername(userPrincipal.getUsername()).orElse(null);
        
        if (user == null || (!recipe.getAuthor().getId().equals(user.getId()) && !user.getRole().equals(User.Role.ADMIN))) {
            return "redirect:/recipes/" + id;
        }

        RecipeDto recipeDto = convertToDto(recipe);
        model.addAttribute("recipeDto", recipeDto);
        model.addAttribute("recipe", recipe);
        model.addAttribute("difficulties", Recipe.Difficulty.values());
        model.addAttribute("categories", Recipe.Category.values());
        return "recipes/edit";
    }

    @PostMapping("/recipes/{id:[0-9]+}/edit")
    public String updateRecipe(@PathVariable Long id,
                              @Valid @ModelAttribute RecipeDto recipeDto,
                              BindingResult result,
                              @AuthenticationPrincipal UserPrincipal userPrincipal,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            Optional<Recipe> recipe = recipeService.findById(id);
            model.addAttribute("recipe", recipe.orElse(null));
            model.addAttribute("difficulties", Recipe.Difficulty.values());
            model.addAttribute("categories", Recipe.Category.values());
            return "recipes/edit";
        }

        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            recipeService.updateRecipe(id, recipeDto, user);
            redirectAttributes.addFlashAttribute("successMessage", "Recipe updated successfully!");
            return "redirect:/recipes/" + id;
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            Optional<Recipe> recipe = recipeService.findById(id);
            model.addAttribute("recipe", recipe.orElse(null));
            model.addAttribute("difficulties", Recipe.Difficulty.values());
            model.addAttribute("categories", Recipe.Category.values());
            return "recipes/edit";
        }
    }

    // REST API Endpoints
    @GetMapping("/api/recipes")
    @ResponseBody
    public ResponseEntity<Page<Recipe>> getRecipesApi(@RequestParam(defaultValue = "0") int page,
                                                     @RequestParam(defaultValue = "10") int size,
                                                     @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Recipe> recipes;
        
        if (search != null && !search.trim().isEmpty()) {
            recipes = recipeService.searchRecipes(search, pageable);
        } else {
            recipes = recipeService.findLatestRecipes(pageable);
        }
        
        return ResponseEntity.ok(recipes);
    }

    @GetMapping("/api/recipes/{id}")
    @ResponseBody
    public ResponseEntity<Recipe> getRecipeApi(@PathVariable Long id) {
        Optional<Recipe> recipe = recipeService.findById(id);
        return recipe.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/recipes")
    @ResponseBody
    public ResponseEntity<?> createRecipeApi(@Valid @RequestBody RecipeDto recipeDto,
                                           @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Check if user is chef or admin
            if (!user.getRole().equals(User.Role.CHEF) && !user.getRole().equals(User.Role.ADMIN)) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Only chefs and admins can create recipes");
                return ResponseEntity.badRequest().body(error);
            }
            
            Recipe recipe = recipeService.createRecipe(recipeDto, user);
            return ResponseEntity.ok(recipe);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/api/recipes/{id}")
    @ResponseBody
    public ResponseEntity<?> updateRecipeApi(@PathVariable Long id,
                                           @Valid @RequestBody RecipeDto recipeDto,
                                           @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Recipe recipe = recipeService.updateRecipe(id, recipeDto, user);
            return ResponseEntity.ok(recipe);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @DeleteMapping("/api/recipes/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteRecipeApi(@PathVariable Long id,
                                           @AuthenticationPrincipal UserPrincipal userPrincipal) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            recipeService.deleteRecipe(id, user);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Recipe deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    private RecipeDto convertToDto(Recipe recipe) {
        RecipeDto dto = new RecipeDto();
        dto.setTitle(recipe.getTitle());
        dto.setDescription(recipe.getDescription());
        dto.setIngredients(recipe.getIngredients());
        dto.setInstructions(recipe.getInstructions());
        dto.setPrepTime(recipe.getPrepTime());
        dto.setCookTime(recipe.getCookTime());
        dto.setServings(recipe.getServings());
        dto.setDifficulty(recipe.getDifficulty());
        dto.setCategories(recipe.getCategories());
        dto.setCalories(recipe.getCalories());
        dto.setProtein(recipe.getProtein());
        dto.setCarbs(recipe.getCarbs());
        dto.setFat(recipe.getFat());
        dto.setFiber(recipe.getFiber());
        dto.setImageUrl(recipe.getImageUrl());
        return dto;
    }

    @PostMapping("/recipes/{id:[0-9]+}/rate")
    public String rateRecipe(@PathVariable Long id,
                            @RequestParam Integer rating,
                            @RequestParam(required = false) String comment,
                            @AuthenticationPrincipal UserPrincipal userPrincipal,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userPrincipal.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Recipe recipe = recipeService.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipe not found"));
            
            // Create or update rating
            com.healthyrecipe.model.Rating ratingEntity = new com.healthyrecipe.model.Rating();
            ratingEntity.setUser(user);
            ratingEntity.setRecipe(recipe);
            ratingEntity.setRating(rating);
            ratingEntity.setReview(comment);
            
            ratingRepository.save(ratingEntity);
            
            redirectAttributes.addFlashAttribute("successMessage", "Rating submitted successfully!");
            return "redirect:/recipes/" + id;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to submit rating: " + e.getMessage());
            return "redirect:/recipes/" + id;
        }
    }
}