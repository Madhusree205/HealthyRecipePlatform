package com.healthyrecipe.repository;

import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Page<Recipe> findByAuthor(User author, Pageable pageable);
    
    @Query("SELECT r FROM Recipe r WHERE r.title LIKE %:keyword% OR r.description LIKE %:keyword%")
    Page<Recipe> findByKeyword(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT r FROM Recipe r WHERE r.calories <= :maxCalories")
    List<Recipe> findByCaloriesLessThanEqual(@Param("maxCalories") Integer maxCalories);
    
    @Query("SELECT r FROM Recipe r WHERE r.prepTime + r.cookTime <= :maxTime")
    List<Recipe> findByTotalTimeLessThanEqual(@Param("maxTime") Integer maxTime);
    
    @Query("SELECT r FROM Recipe r JOIN r.categories c WHERE c IN :categories")
    List<Recipe> findByCategories(@Param("categories") List<Recipe.Category> categories);
    
    @Query("SELECT r FROM Recipe r WHERE r.difficulty = :difficulty")
    List<Recipe> findByDifficulty(@Param("difficulty") Recipe.Difficulty difficulty);
    
    @Query("SELECT r FROM Recipe r ORDER BY r.createdAt DESC")
    Page<Recipe> findLatestRecipes(Pageable pageable);
}