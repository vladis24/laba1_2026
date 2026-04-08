package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone; // Додай цей імпорт

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // ЦЕ МАЄ БУТИ ТУТ:
        java.util.TimeZone.setDefault(java.util.TimeZone.getTimeZone("UTC"));

        SpringApplication.run(DemoApplication.class, args);
    }

}