package com.example.recipesearch.dto;

import lombok.Data;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Data
public class RecipeRequestDto {
    @NotBlank
    private String title;

    @NotNull
    private List<@NotBlank String> ingredients;

    @NotBlank
    private String instructions;

    private String cuisine;

    private String difficulty;

    @NotNull
    @Min(0)
    private Integer cookTime;
}
