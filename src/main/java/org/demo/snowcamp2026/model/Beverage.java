package org.demo.snowcamp2026.model;

import org.jspecify.annotations.Nullable;

import java.util.List;

public class Beverage implements Good {

    private final String name;

    private final String description;

    private final @Nullable List<@Nullable String> ingredients;

    public Beverage(String name, String description, @Nullable List<@Nullable String> ingredients) {
        this.name = name;
        this.description = description;
        this.ingredients = ingredients;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public @Nullable List<@Nullable String> getIngredients() {
        return ingredients;
    }

}
