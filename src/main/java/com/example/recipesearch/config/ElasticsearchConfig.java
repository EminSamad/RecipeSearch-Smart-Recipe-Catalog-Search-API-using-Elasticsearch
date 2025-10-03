package com.example.recipesearch.config;

import com.example.recipesearch.model.Recipe;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

import jakarta.annotation.PostConstruct;

@Configuration
@EnableElasticsearchRepositories(basePackages = "com.example.recipesearch.repository")
@RequiredArgsConstructor
public class ElasticsearchConfig {

    private final ElasticsearchOperations elasticsearchOperations;

    @PostConstruct
    public void createIndexAndMapping() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(Recipe.class);

        try {
            indexOps.create();
            indexOps.putMapping(indexOps.createMapping(Recipe.class));
            System.out.println("Elasticsearch index for Recipe created successfully.");

        } catch (Exception e) {
            System.out.println("Elasticsearch index initialization failed (Index likely exists or client bug occurred). Proceeding...");

            try {
                indexOps.putMapping(indexOps.createMapping(Recipe.class));
                System.out.println("Mapping re-applied successfully.");
            } catch (Exception updateE) {
            }
        }
    }
}