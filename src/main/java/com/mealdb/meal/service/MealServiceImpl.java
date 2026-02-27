package com.mealdb.meal.service;

import com.mealdb.meal.client.MealDbClient;
import com.mealdb.meal.exception.MealNotFoundException;
import com.mealdb.meal.model.Meal;
import com.mealdb.meal.model.MealResponse;
import org.springframework.stereotype.Service;

@Service
public class MealServiceImpl implements MealService {

    private final MealDbClient mealDbClient;

    public MealServiceImpl(MealDbClient mealDbClient) {
        this.mealDbClient = mealDbClient;
    }

    @Override
    public Meal getMealWithLeastIngredients(String search) {

        MealResponse response = mealDbClient.fetchMeals(search);

        if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
            throw new MealNotFoundException("No meals found for search: " + search);
        }

        Meal minMeal = null;
        int minCount = Integer.MAX_VALUE;

        for (Meal meal : response.getMeals()) {
            int count = meal.countIngredients();

            if (count < minCount) {
                minCount = count;
                minMeal = meal;
            }
        }

        return minMeal;
    }
}