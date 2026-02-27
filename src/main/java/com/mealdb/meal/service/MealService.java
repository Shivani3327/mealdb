package com.mealdb.meal.service;



import com.mealdb.meal.model.Meal;

public interface MealService {
    Meal getMealWithLeastIngredients(String search);
}
