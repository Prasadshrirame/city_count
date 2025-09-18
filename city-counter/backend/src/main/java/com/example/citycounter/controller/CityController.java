package com.example.citycounter.controller;

import com.example.citycounter.service.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cities")
@CrossOrigin(origins = "*")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping("/count")
    public Map<String, Object> getCityCount(@RequestParam String letter) {
        long count = cityService.countCitiesStartingWith(letter);
        return Map.of("letter", letter, "count", count);
    }
}
