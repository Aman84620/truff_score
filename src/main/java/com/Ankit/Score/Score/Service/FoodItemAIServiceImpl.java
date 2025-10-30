package com.Ankit.Score.Score.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class FoodItemAIServiceImpl implements FoodItemAIService{

    private final ChatClient.Builder chatClientBuilder;
    private final FoodItemToolService foodItemToolService;


    private static final String COMPREHENSIVE_PROMPT = """
        Please provide comprehensive information about the food item: {foodItemName}
        
        Include the following details:
        1. Historical background and origin
        2. Cultural significance and traditional uses
        3. Interesting facts and trivia
        4. Growing conditions and cultivation methods
        5. Nutritional information and health benefits
        6. Traditional preparation methods and popular recipes
        7. Regional variations (if any)
        8. Storage and preservation methods
        
        Please provide accurate and detailed information in a structured format.
        If you're not sure about certain aspects, please mention that.
        """;

    private static final String CHAT_PROMPT = """
        You are a food expert with knowledge about various food items, their history, 
        origin, culture, facts, and growing methods. 
        
        Please help with the following query: {message}
        
        For specific food item details like prices and availability, 
        I'll check the database separately.
        """;

    public String getFoodItemComprehensiveInfo(String foodItemName) {
        try {
            log.info("Getting comprehensive AI information for food item: {}", foodItemName);

            return chatClientBuilder.build()
                    .prompt()
                    .tools(foodItemToolService) // Register the tool for automatic calling
                    .user(userSpec -> userSpec
                            .text(COMPREHENSIVE_PROMPT)
                            .param("foodItemName", foodItemName)
                    )
                    .call()
                    .content();

        } catch (Exception e) {
            log.error("Error getting AI information for food item: {}", foodItemName, e);
            return "Sorry, I couldn't fetch comprehensive information for " + foodItemName + " at the moment.";
        }
    }

}