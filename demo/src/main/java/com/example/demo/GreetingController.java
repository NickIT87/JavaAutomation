package com.example.demo;

// import java.util.Map;
import com.example.util.ExampleUtil;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreetingController {

    private final ExampleUtil exampleUtil;

    public GreetingController(ExampleUtil exampleUtil) {
        this.exampleUtil = exampleUtil;
    }

    // inject properties for: coach.name and team.name

    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    // expose new endpoint for "teaminfo"

    @GetMapping("/teaminfo")
    public String getTeamInfo() {
        return "Coach: " + coachName + ", Team name: " + teamName;
    }

    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        model.addAttribute("coachName", coachName);
        model.addAttribute("teamName", teamName);

        // model.addAllAttributes(Map.of(
        //     "name", name,
        //     "coachName", coachName,
        //     "teamName", teamName
        // ));

        model.addAttribute("message", exampleUtil.message());

        return "greeting";
    }

}