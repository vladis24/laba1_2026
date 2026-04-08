package com.example.demo.controller;

import com.example.demo.entity.City;
import com.example.demo.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cities")
public class CityController {

    @Autowired
    private CityService cityService; // Змінив назву тут, щоб вона збігалася з методом нижче

    @GetMapping
    public List<City> getAll() {
        return cityService.findAll();
    }

    @PostMapping
    public City createCity(@RequestBody City city) {
        return cityService.save(city); // Тепер помилка зникне
    }
}