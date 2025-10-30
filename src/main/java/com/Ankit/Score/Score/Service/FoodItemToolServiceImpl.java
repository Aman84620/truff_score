package com.Ankit.Score.Score.Service;

import com.Ankit.Score.Score.Entity.FoodItem;
import com.Ankit.Score.Score.Repo.FoodItemRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FoodItemToolServiceImpl implements FoodItemToolService {

    private final FoodItemRepo foodItemRepo;

    @Tool(description = "Get detailed information about a food item including its history, origin, culture, facts, and growing instructions")
    public String getFoodItemDetails(String foodItemName) {
        try {
            log.info("Searching for food item: {}", foodItemName);

            List<FoodItem> foodItems = foodItemRepo.findByNameContainingIgnoreCase(foodItemName.trim());

            if (foodItems.isEmpty()) {
                return "No food item found with name: " + foodItemName;
            }

            FoodItem foodItem = foodItems.get(0);

            StringBuilder response = new StringBuilder();
            response.append("Food Item Details:\n");
            response.append("==================\n");
            response.append("Name: ").append(foodItem.getName()).append("\n");
            response.append("Price: ₹").append(foodItem.getPrice()).append("\n");
            response.append("Description: ").append(foodItem.getDescription()).append("\n");

            if (foodItem.getCategory() != null) {
                response.append("Category: ").append(foodItem.getCategory().getName()).append("\n");
            }

            response.append("\nThis food item exists in our database. You can provide additional information about:\n");
            response.append("1. Historical background and origin\n");
            response.append("2. Cultural significance\n");
            response.append("3. Interesting facts\n");
            response.append("4. Growing conditions and methods\n");
            response.append("5. Nutritional information\n");
            response.append("6. Traditional preparation methods");

            return response.toString();

        } catch (Exception e) {
            log.error("Error fetching food item details for: {}", foodItemName, e);
            return "Error fetching details for food item: " + foodItemName;
        }
    }
}