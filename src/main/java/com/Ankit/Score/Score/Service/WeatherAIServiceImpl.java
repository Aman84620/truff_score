package com.Ankit.Score.Score.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class WeatherAIServiceImpl implements WeatherAIService{

    private ChatClient chatClient;
    private WeatherTool weatherTool;


    public WeatherAIServiceImpl(ChatClient chatClient, WeatherTool weatherTool) {
        this.chatClient = chatClient;

        this.weatherTool = weatherTool;
    }

    @Override
    public String chat(String query) {
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(query)
                .call()
                .content();
    }
}
