package com.Ankit.Score.Score.Repo;

import com.Ankit.Score.Score.Entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodItemRepo extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByCategory_NameIgnoreCase(String categoryName);
    List<FoodItem> findByCategory_Id(Long categoryId);
    List<FoodItem> findByNameContainingIgnoreCase(String keyword);

    @Query("SELECT f FROM FoodItem f WHERE LOWER(f.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<FoodItem> searchByName(@Param("name") String name);
}