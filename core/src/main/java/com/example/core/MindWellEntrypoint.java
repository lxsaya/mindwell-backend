package com.example.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
@ComponentScan(basePackages = {
        "com.example.core",
        "com.example.auth"
})
@EnableJpaRepositories(basePackages = {"com.example.auth.security.repository", "com.example.core.repository"})
@EntityScan(basePackages = {"com.example.auth.security.entity", "com.example.core.entity"})
public class MindWellEntrypoint {

    public static void main(String[] args) {
        SpringApplication.run(MindWellEntrypoint.class, args);
    }

}
