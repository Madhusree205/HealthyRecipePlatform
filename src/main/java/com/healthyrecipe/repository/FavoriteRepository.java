package com.healthyrecipe.repository;

import com.healthyrecipe.model.Favorite;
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
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    Optional<Favorite> findByUserAndRecipe(User user, Recipe recipe);
    List<Favorite> findByUser(User user);
    Page<Favorite> findByUser(User user, Pageable pageable);
    
    @Query("SELECT f.recipe FROM Favorite f WHERE f.user = :user ORDER BY f.createdAt DESC")
    List<Recipe> findFavoriteRecipesByUser(@Param("user") User user);
    
    @Query("SELECT COUNT(f) FROM Favorite f WHERE f.recipe = :recipe")
    Long countByRecipe(@Param("recipe") Recipe recipe);
    
    boolean existsByUserAndRecipe(User user, Recipe recipe);
}