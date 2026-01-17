package org.demo.snowcamp2026.model;

import org.jspecify.annotations.Nullable;

import java.util.List;

public interface Good {

    String getName();

    String getDescription();

    @Nullable List<@Nullable String> getIngredients();
}
