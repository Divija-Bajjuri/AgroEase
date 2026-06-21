package com.agroease.agroease.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ChatbotService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String getResponse(String question){

        try{

            String url="http://localhost:11434/api/generate";

            Map<String,Object> request=Map.of(
                    "model","llama3",
                    "prompt","You are AgroEase farming assistant. Answer briefly.\nUser:"+question
            );

            Map response =
                    restTemplate.postForObject(url,request,Map.class);

            return response.get("response").toString();

        }catch(Exception e){

            return "Sorry, I couldn't understand.";
        }
    }
}
