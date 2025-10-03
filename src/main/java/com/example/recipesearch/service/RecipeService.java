package com.example.recipesearch.service;

import com.example.recipesearch.dto.RecipeRequestDto;
import com.example.recipesearch.dto.RecipeResponseDto;
import com.example.recipesearch.dto.SearchResponseDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RecipeService {
    RecipeResponseDto addRecipe(RecipeRequestDto request);
    SearchResponseDto search(String query,
                             List<String> includeIngredients,
                             List<String> excludeIngredients,
                             String cuisine,
                             String difficulty,
                             Integer maxCookTime,
                             Pageable pageable);
}
