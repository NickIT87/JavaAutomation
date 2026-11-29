package com.example.demo.restservice;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingAPIController {

    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    // inject properties for: coach.name and team.name

    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    @GetMapping("/greetingapi")
    public GreetingAPI greetingAPI(@RequestParam(value = "name", defaultValue = "World") String name) {
        return new GreetingAPI(
            counter.incrementAndGet(),
            String.format(template, name),
            String.format(coachName),
            String.format(teamName)
        );
    }
}