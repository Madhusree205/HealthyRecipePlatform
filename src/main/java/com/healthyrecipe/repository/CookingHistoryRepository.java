package com.healthyrecipe.repository;

import com.healthyrecipe.model.CookingHistory;
import com.healthyrecipe.model.Recipe;
import com.healthyrecipe.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CookingHistoryRepository extends JpaRepository<CookingHistory, Long> {
    List<CookingHistory> findByUser(User user);
    Page<CookingHistory> findByUser(User user, Pageable pageable);
    List<CookingHistory> findByRecipe(Recipe recipe);
    
    @Query("SELECT ch FROM CookingHistory ch WHERE ch.user = :user ORDER BY ch.cookedAt DESC")
    List<CookingHistory> findByUserOrderByCookedAtDesc(@Param("user") User user);
    
    @Query("SELECT ch.recipe, COUNT(ch) FROM CookingHistory ch WHERE ch.user = :user GROUP BY ch.recipe ORDER BY COUNT(ch) DESC")
    List<Object[]> findMostCookedRecipesByUser(@Param("user") User user);
    
    @Query("SELECT ch FROM CookingHistory ch WHERE ch.user = :user AND ch.cookedAt >= :startDate")
    List<CookingHistory> findByUserAndCookedAtAfter(@Param("user") User user, @Param("startDate") LocalDateTime startDate);
}