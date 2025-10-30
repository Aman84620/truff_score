package com.Ankit.Score.Score.Controller;

import com.Ankit.Score.Score.Service.WeatherAIService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherAgentController {

    private final WeatherAIService weatherAIService;

    public WeatherAgentController(WeatherAIService weatherAIService) {
        this.weatherAIService = weatherAIService;
    }

    @GetMapping("/chat")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> chat(@RequestParam String query) {
        String chat = weatherAIService.chat(query);
        return ResponseEntity.status(HttpStatus.OK).body(chat);
    }
}