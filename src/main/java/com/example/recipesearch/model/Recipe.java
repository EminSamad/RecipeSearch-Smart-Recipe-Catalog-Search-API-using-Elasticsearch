package com.example.recipesearch.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.time.Instant;
import java.util.List;

@Document(indexName = "${recipe.index-name:recipes}", createIndex = false)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recipe {
    @Id
    private String id;

    @Field(type = FieldType.Text)
    private String title;

    @Field(type = FieldType.Text)
    private String instructions;

    @MultiField(
            mainField = @Field(type = FieldType.Text),
            otherFields = {
                    @InnerField(suffix = "keyword", type = FieldType.Keyword)
            }
    )
    private List<String> ingredients;

    @Field(type = FieldType.Keyword)
    private String cuisine;

    @Field(type = FieldType.Keyword)
    private String difficulty;

    @Field(type = FieldType.Integer)
    private Integer cookTime;

    @Field(type = FieldType.Date, format = DateFormat.date_time)
    private Instant createdAt;
}