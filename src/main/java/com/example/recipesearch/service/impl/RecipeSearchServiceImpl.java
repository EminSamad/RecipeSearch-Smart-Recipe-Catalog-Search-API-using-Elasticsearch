package com.example.recipesearch.service.impl;

import com.example.recipesearch.model.Recipe;
import com.example.recipesearch.service.RecipeSearchService;
import com.example.recipesearch.util.ElasticsearchQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeSearchServiceImpl implements RecipeSearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    @Override
    public Page<Recipe> search(String query,
                               List<String> includeIngredients,
                               List<String> excludeIngredients,
                               String cuisine,
                               String difficulty,
                               Integer maxCookTime,
                               Pageable pageable) {

        Query searchQuery = ElasticsearchQueryBuilder.buildRecipeQuery(
                query, includeIngredients, excludeIngredients, cuisine, difficulty, maxCookTime, pageable
        );

        org.springframework.data.elasticsearch.core.SearchHits<Recipe> hits =
                elasticsearchOperations.search(searchQuery, Recipe.class);

        List<Recipe> content = hits.get().map(SearchHit::getContent).collect(Collectors.toList());
        long totalHits = hits.getTotalHits();

        return new PageImpl<>(content, pageable, totalHits);
    }
}