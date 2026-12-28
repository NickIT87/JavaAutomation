package com.example.demo.restservice.CoachService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoachController {
    // define a private field for the dependency
    private Coach myCoach;
    private Coach anotherCoach;
    private Coach aquaticsCoach;

    // @Autowired
    // public void setCoach(@Qualifier("baseballCoach") Coach theCoach) {
    //     myCoach = theCoach;
    // }

    // define a constructor for dependency injection
    @Autowired
    public CoachController(
                @Qualifier("cricketCoach") Coach theCoach,
                @Qualifier("cricketCoach") Coach theAnotherCoach,
                @Qualifier("aquatic") Coach theAquaticCoach) {
        System.out.println("In constructor: " + getClass().getSimpleName());
        myCoach = theCoach;
        anotherCoach = theAnotherCoach;
        aquaticsCoach = theAquaticCoach;
    }

    @GetMapping("/dailyworkout")
    public String getDailyWorkout() {
        return aquaticsCoach.getDailyWorkout();
    }

    @GetMapping("/check")
    public String check() {
        return "Comparing beans: myCoach == anotherCoach, " + (myCoach == anotherCoach);
    }
}
