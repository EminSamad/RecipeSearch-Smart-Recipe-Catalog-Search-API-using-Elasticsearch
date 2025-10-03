package com.example.recipesearch.service;

import com.example.recipesearch.model.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RecipeSearchService {
    Page<Recipe> search(String query,
                        List<String> includeIngredients,
                        List<String> excludeIngredients,
                        String cuisine,
                        String difficulty,
                        Integer maxCookTime,
                        Pageable pageable);
}
