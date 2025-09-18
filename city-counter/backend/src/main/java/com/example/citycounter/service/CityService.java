package com.example.citycounter.service;

import com.example.citycounter.model.ApiResponse;
import com.example.citycounter.model.City;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CityService {

    private static final String API_URL =
            "https://samples.openweathermap.org/data/2.5/box/city?bbox=12,32,15,37,10" +
            "&appid=b6907d289e10d714a6e88b30761fae22";

    public long countCitiesStartingWith(String letter) {
        RestTemplate restTemplate = new RestTemplate();
        ApiResponse response = restTemplate.getForObject(API_URL, ApiResponse.class);

        if (response == null || response.getList() == null) {
            return 0;
        }

        return response.getList().stream()
                .map(City::getName)
                .filter(name -> name.toLowerCase().startsWith(letter.toLowerCase()))
                .count();
    }
}
