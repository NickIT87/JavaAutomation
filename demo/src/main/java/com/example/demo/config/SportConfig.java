package com.example.demo.config;

import com.example.demo.restservice.CoachService.Coach;
import com.example.demo.restservice.CoachService.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {
    @Bean("aquatic")
    public Coach swimCoach() {
        return new SwimCoach();
    }
}

