package com.example.recipesearch.service.impl;

import com.example.recipesearch.dto.RecipeRequestDto;
import com.example.recipesearch.dto.RecipeResponseDto;
import com.example.recipesearch.dto.SearchResponseDto;
import com.example.recipesearch.model.Recipe;
import com.example.recipesearch.repository.RecipeRepository;
import com.example.recipesearch.service.RecipeService;
import com.example.recipesearch.service.RecipeSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;
    private final RecipeSearchService recipeSearchService;

    @Override
    public RecipeResponseDto addRecipe(RecipeRequestDto request) {
        Recipe r = new Recipe();
        r.setTitle(request.getTitle());
        r.setIngredients(request.getIngredients().stream().map(String::trim).collect(Collectors.toList()));
        r.setInstructions(request.getInstructions());
        r.setCuisine(request.getCuisine());
        r.setDifficulty(request.getDifficulty());
        r.setCookTime(request.getCookTime());
        r.setCreatedAt(Instant.now());

        Recipe saved = recipeRepository.save(r);

        return toDto(saved);
    }

    @Override
    public SearchResponseDto search(String query, List<String> includeIngredients, List<String> excludeIngredients, String cuisine, String difficulty, Integer maxCookTime, Pageable pageable) {
        Page<Recipe> page = recipeSearchService.search(query, includeIngredients, excludeIngredients, cuisine, difficulty, maxCookTime, pageable);

        List<RecipeResponseDto> results = page.getContent().stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return new SearchResponseDto(
                results,
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),
                page.getSize()
        );
    }

    private RecipeResponseDto toDto(Recipe r) {
        return new RecipeResponseDto(
                r.getId(),
                r.getTitle(),
                r.getIngredients(),
                r.getInstructions(),
                r.getCuisine(),
                r.getDifficulty(),
                r.getCookTime(),
                r.getCreatedAt()
        );
    }
}
