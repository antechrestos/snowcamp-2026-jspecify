package org.demo.snowcamp2026.model;

import java.util.List;

public class Beverage implements Good {

    private final String name;

    private final String description;

    private final List<String> ingredients;

    public Beverage(String name, String description, List<String> ingredients) {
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
    public List<String> getIngredients() {
        return ingredients;
    }

}
