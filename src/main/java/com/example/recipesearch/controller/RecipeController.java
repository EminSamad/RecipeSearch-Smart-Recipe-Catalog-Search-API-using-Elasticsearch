package com.example.recipesearch.controller;

import com.example.recipesearch.dto.RecipeRequestDto;
import com.example.recipesearch.dto.RecipeResponseDto;
import com.example.recipesearch.dto.SearchResponseDto;
import com.example.recipesearch.service.RecipeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    @PostMapping
    public ResponseEntity<RecipeResponseDto> addRecipe(@Valid @RequestBody RecipeRequestDto request) {
        RecipeResponseDto saved = recipeService.addRecipe(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/search")
    public ResponseEntity<SearchResponseDto> search(
            @RequestParam(required = false) String query,
            @RequestParam(required = false, name = "include") List<String> includeIngredients,
            @RequestParam(required = false, name = "exclude") List<String> excludeIngredients,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) Integer maxCookTime,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "score") String sort
    ) {
        Pageable pageable;
        if ("score".equalsIgnoreCase(sort) || sort.isBlank()) {
            pageable = PageRequest.of(page, size);
        } else {
            String[] parts = sort.split(",");
            if (parts.length == 2) {
                pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(parts[1]), parts[0]));
            } else {
                pageable = PageRequest.of(page, size, Sort.by(sort));
            }
        }

        SearchResponseDto res = recipeService.search(query, includeIngredients, excludeIngredients, cuisine, difficulty, maxCookTime, pageable);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/filter")
    public ResponseEntity<SearchResponseDto> filter(
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) String difficulty,
            @RequestParam(required = false) Integer maxCookTime,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        SearchResponseDto res = recipeService.search(null, null, null, cuisine, difficulty, maxCookTime, pageable);
        return ResponseEntity.ok(res);
    }
}
