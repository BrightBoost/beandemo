package com.pluralsight.demo;

public abstract class Bean {
    private String recipe;

    public Bean(String recipe) {
        this.recipe = recipe;
    }

    public String getRecipe() {
        return recipe;
    }

    public void setRecipe(String recipe) {
        this.recipe = recipe;
    }
}
