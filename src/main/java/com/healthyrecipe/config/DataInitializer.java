package com.healthyrecipe.config;

import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import com.healthyrecipe.repository.RecipeRepository;
import com.healthyrecipe.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.HashSet;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // Create sample users
            User chef = new User();
            chef.setUsername("chef");
            chef.setEmail("chef@example.com");
            chef.setPassword(passwordEncoder.encode("password"));
            chef.setFirstName("Master");
            chef.setLastName("Chef");
            chef.setRole(User.Role.CHEF);
            userRepository.save(chef);

            User user = new User();
            user.setUsername("user");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("password"));
            user.setFirstName("Regular");
            user.setLastName("User");
            user.setRole(User.Role.USER);
            userRepository.save(user);
            


            // Create sample recipes
            Recipe recipe1 = new Recipe();
            recipe1.setTitle("Healthy Quinoa Bowl");
            recipe1.setDescription("A nutritious quinoa bowl packed with vegetables and protein");
            recipe1.setIngredients(Arrays.asList("1 cup quinoa", "2 cups vegetable broth", "1 bell pepper", "1 cucumber", "1 avocado"));
            recipe1.setInstructions(Arrays.asList("Cook quinoa in broth", "Chop vegetables", "Combine all ingredients", "Serve fresh"));
            recipe1.setPrepTime(15);
            recipe1.setCookTime(20);
            recipe1.setServings(2);
            recipe1.setDifficulty(Recipe.Difficulty.EASY);
            recipe1.setCategories(new HashSet<>(Arrays.asList(Recipe.Category.LUNCH, Recipe.Category.MAIN_COURSE)));
            recipe1.setCalories(350);
            recipe1.setProtein(12.5);
            recipe1.setCarbs(45.0);
            recipe1.setFat(8.0);
            recipe1.setFiber(6.0);
            recipe1.setAuthor(chef);
            recipeRepository.save(recipe1);

            Recipe recipe2 = new Recipe();
            recipe2.setTitle("Green Smoothie");
            recipe2.setDescription("A refreshing green smoothie perfect for breakfast");
            recipe2.setIngredients(Arrays.asList("1 banana", "1 cup spinach", "1/2 avocado", "1 cup almond milk", "1 tbsp honey"));
            recipe2.setInstructions(Arrays.asList("Add all ingredients to blender", "Blend until smooth", "Serve immediately"));
            recipe2.setPrepTime(5);
            recipe2.setCookTime(0);
            recipe2.setServings(1);
            recipe2.setDifficulty(Recipe.Difficulty.EASY);
            recipe2.setCategories(new HashSet<>(Arrays.asList(Recipe.Category.BREAKFAST)));
            recipe2.setCalories(280);
            recipe2.setProtein(6.0);
            recipe2.setCarbs(35.0);
            recipe2.setFat(12.0);
            recipe2.setFiber(8.0);
            recipe2.setAuthor(chef);
            recipeRepository.save(recipe2);

            Recipe recipe3 = new Recipe();
            recipe3.setTitle("Mediterranean Salad");
            recipe3.setDescription("Fresh Mediterranean salad with olive oil dressing");
            recipe3.setIngredients(Arrays.asList("2 cups mixed greens", "1 cucumber", "1 tomato", "1/4 red onion", "1/4 cup olives", "2 tbsp olive oil"));
            recipe3.setInstructions(Arrays.asList("Chop all vegetables", "Mix greens and vegetables", "Drizzle with olive oil", "Toss and serve"));
            recipe3.setPrepTime(10);
            recipe3.setCookTime(0);
            recipe3.setServings(2);
            recipe3.setDifficulty(Recipe.Difficulty.EASY);
            recipe3.setCategories(new HashSet<>(Arrays.asList(Recipe.Category.SALAD, Recipe.Category.SIDE_DISH)));
            recipe3.setCalories(180);
            recipe3.setProtein(3.0);
            recipe3.setCarbs(12.0);
            recipe3.setFat(14.0);
            recipe3.setFiber(4.0);
            recipe3.setAuthor(user);
            recipeRepository.save(recipe3);
        }
    }
}