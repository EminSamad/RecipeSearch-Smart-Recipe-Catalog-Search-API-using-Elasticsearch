package com.example.recipesearch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecipeResponseDto {
    private String id;
    private String title;
    private List<String> ingredients;
    private String instructions;
    private String cuisine;
    private String difficulty;
    private Integer cookTime;
    private Instant createdAt;
}
