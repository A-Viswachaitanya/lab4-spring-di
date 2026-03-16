package com.training.config;

import com.training.entity.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student annotationStudent() {
        return new Student(32750, "Viswa", "FSAD", 2026);
    }
}
