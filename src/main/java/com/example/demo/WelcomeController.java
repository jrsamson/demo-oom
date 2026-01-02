package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class WelcomeController {

    // inject via application.properties
    @Value("${welcome.message:test}")
    private String message = "Hello World";

    private static final List<byte[]> memoryLeakList = new ArrayList<>();


    @RequestMapping("/")
    public String welcome(Map<String, Object> model) {
        memoryLeakList.add(new byte[1024 * 1024]);
        model.put("message", this.message);
        return "welcome";
    }

}
