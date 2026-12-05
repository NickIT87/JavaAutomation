package com.example.util;

import org.springframework.stereotype.Component;

@Component
public class ExampleUtil {
    public String message() {
        return "Spring нашёл компонент из пакета util!";
    }
}
