package com.healthyrecipe.repository;

import com.healthyrecipe.model.Rating;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    Optional<Rating> findByUserAndRecipe(User user, Recipe recipe);
    List<Rating> findByRecipe(Recipe recipe);
    Page<Rating> findByRecipe(Recipe recipe, Pageable pageable);
    List<Rating> findByUser(User user);
    
    @Query("SELECT AVG(r.rating) FROM Rating r WHERE r.recipe = :recipe")
    Double findAverageRatingByRecipe(@Param("recipe") Recipe recipe);
    
    @Query("SELECT COUNT(r) FROM Rating r WHERE r.recipe = :recipe")
    Long countByRecipe(@Param("recipe") Recipe recipe);
    
    @Query("SELECT r FROM Rating r WHERE r.recipe = :recipe ORDER BY r.createdAt DESC")
    List<Rating> findByRecipeOrderByCreatedAtDesc(@Param("recipe") Recipe recipe);
}