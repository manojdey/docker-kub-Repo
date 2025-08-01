package com.example.service1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class Service1Application {

    public static void main(String[] args) {
        SpringApplication.run(Service1Application.class, args);
    }

    @GetMapping("/")
    public Map<String, String> hello() throws Exception {
        Map<String, String> response = new HashMap<>();
        response.put("servicename", "service1");
        response.put("calleddate", LocalDateTime.now().toString());
        response.put("containerIP", InetAddress.getLocalHost().getHostAddress());
        return response;
    }
}
