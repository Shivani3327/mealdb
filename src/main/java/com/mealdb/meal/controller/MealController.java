package com.mealdb.meal.controller;


import com.mealdb.meal.model.Meal;
import com.mealdb.meal.service.MealService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/meals")
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @GetMapping("/least-ingredients")
    public Meal getMealWithLeastIngredients(@RequestParam String search) {
        return mealService.getMealWithLeastIngredients(search);
    }
}
