package com.example.recipesearch.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchResponseDto {
    private List<RecipeResponseDto> results;
    private long totalElements;
    private int totalPages;
    private int page;
    private int size;
}
