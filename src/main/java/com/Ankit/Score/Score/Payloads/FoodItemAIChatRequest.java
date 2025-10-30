package com.Ankit.Score.Score.Payloads;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodItemAIChatRequest {
    private String message;
    private String foodItemName;
}