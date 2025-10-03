package com.example.recipesearch.util;

import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;

import java.util.List;

public final class ElasticsearchQueryBuilder {

    private ElasticsearchQueryBuilder() { }

    public static Query buildRecipeQuery(String q,
                                         List<String> includeIngredients,
                                         List<String> excludeIngredients,
                                         String cuisine,
                                         String difficulty,
                                         Integer maxCookTime,
                                         Pageable pageable) {

        Criteria criteria = new Criteria();
        boolean hasQuery = false;

        if (q != null && !q.isBlank()) {
            Criteria textCriteria = new Criteria("title").contains(q)
                    .or("ingredients").contains(q)
                    .or("instructions").contains(q);

            criteria = textCriteria;
            hasQuery = true;
        }

        if (includeIngredients != null) {
            for (String ing : includeIngredients) {
                if (ing != null && !ing.isBlank()) {
                    Criteria includeCriteria = Criteria.where("ingredients.keyword").is(ing);
                    criteria = hasQuery ? criteria.and(includeCriteria) : includeCriteria;
                    hasQuery = true;
                }
            }
        }

        if (cuisine != null && !cuisine.isBlank()) {
            Criteria cuisineCriteria = Criteria.where("cuisine.keyword").is(cuisine);
            criteria = hasQuery ? criteria.and(cuisineCriteria) : cuisineCriteria;
            hasQuery = true;
        }

        if (difficulty != null && !difficulty.isBlank()) {
            Criteria difficultyCriteria = Criteria.where("difficulty.keyword").is(difficulty);
            criteria = hasQuery ? criteria.and(difficultyCriteria) : difficultyCriteria;
            hasQuery = true;
        }

        if (maxCookTime != null) {
            Criteria cookTimeCriteria = Criteria.where("cookTime").lessThanEqual(maxCookTime);
            criteria = hasQuery ? criteria.and(cookTimeCriteria) : cookTimeCriteria;
            hasQuery = true;
        }


        Query searchQuery = hasQuery ? new CriteriaQuery(criteria) : Query.findAll();

        searchQuery.setPageable(pageable);

        return searchQuery;
    }
}