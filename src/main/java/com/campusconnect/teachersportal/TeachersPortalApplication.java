package com.campusconnect.teachersportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TeachersPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(TeachersPortalApplication.class, args);
    }
}
