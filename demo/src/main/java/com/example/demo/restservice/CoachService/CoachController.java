package com.example.demo.restservice.CoachService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoachController {
    // define a private field for the dependency
    private Coach myCoach;

    // @Autowired
    // public void setCoach(@Qualifier("baseballCoach") Coach theCoach) {
    //     myCoach = theCoach;
    // }

    // define a constructor for dependency injection
    @Autowired
    public CoachController(@Qualifier("baseballCoach") Coach theCoach) {
        myCoach = theCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return myCoach.getDailyWorkout();
    }
}
