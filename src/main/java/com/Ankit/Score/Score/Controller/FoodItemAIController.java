package com.Ankit.Score.Score.Controller;

import com.Ankit.Score.Score.Service.FoodItemAIService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/food-ai")
@RequiredArgsConstructor
@Slf4j
public class FoodItemAIController {

    private final FoodItemAIService foodItemAIService;

    @PostMapping("/comprehensive-info")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Map<String, String>> getComprehensiveFoodInfo(@RequestBody Map<String, String> request) {
        try {
            String foodItemName = request.get("foodItemName");
            if (foodItemName == null || foodItemName.isBlank()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Food item name is required"));
            }

            log.info("Fetching comprehensive info for: {}", foodItemName);
            String result = foodItemAIService.getFoodItemComprehensiveInfo(foodItemName);

            return ResponseEntity.ok(Map.of("foodItem", foodItemName, "information", result));

        } catch (Exception e) {
            log.error("Error in comprehensive info API", e);
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to fetch food information"));
        }
    }
}