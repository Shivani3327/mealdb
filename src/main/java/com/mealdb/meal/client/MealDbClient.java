package com.mealdb.meal.client;

import com.mealdb.meal.model.MealResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class MealDbClient {

    @Value("${mealdb.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public MealResponse fetchMeals(String search) {
        String url = baseUrl + "/search.php?s=" + search;
        return restTemplate.getForObject(url, MealResponse.class);
    }
}
