package com.example.demo;

import com.example.util.ExampleUtil;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;


@SpringBootApplication(
		scanBasePackages = {
			"com.example.demo",
			"com.example.util"
		})
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		
    // ConfigurableApplicationContext context =
    //         SpringApplication.run(DemoApplication.class, args);
    // context.close();
}

	@Bean
	CommandLineRunner checkUtil(ExampleUtil util) {
			return args -> System.out.println(util.message());
	}

}
