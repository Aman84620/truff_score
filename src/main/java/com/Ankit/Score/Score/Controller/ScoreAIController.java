package com.Ankit.Score.Score.Controller;

import com.Ankit.Score.Score.Payloads.ChatRequestDto;
import com.Ankit.Score.Score.Service.IRAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/ai")
public class ScoreAIController {

    private final IRAGService ragService;

    @Autowired
    public ScoreAIController(IRAGService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/chat")
    @PreAuthorize("hasRole('USER')")
    public Flux<String> chat(@RequestBody ChatRequestDto request) {
        return ragService.chat(request.getMessage());
    }

}

