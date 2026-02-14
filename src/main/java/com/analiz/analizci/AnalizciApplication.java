package com.analiz.analizci;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AnalizciApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnalizciApplication.class, args);
    }
}
