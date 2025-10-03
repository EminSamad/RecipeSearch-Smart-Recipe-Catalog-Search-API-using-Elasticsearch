package com.example.recipesearch.repository;

import com.example.recipesearch.model.Recipe;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeRepository extends ElasticsearchRepository<Recipe, String> {
}
