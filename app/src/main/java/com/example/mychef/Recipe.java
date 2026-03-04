package com.example.mychef;

import java.util.List;

/**
 * Recipe model — holds recipe data
 */
public class Recipe {
    private int id;
    private String name;
    private String imageResName;       // drawable resource name e.g. "recipe_pasta"
    private String imageUrl;           // optional remote URL
    private List<String> ingredients;  // full ingredient list
    private List<String> steps;        // cooking steps
    private int timeMinutes;
    private String difficulty;         // "Easy", "Medium", "Hard"
    private String cuisine;            // "Italian", "Asian" etc.
    private boolean isSaved;
    private List<String> pantryMatch;  // which ingredients matched pantry
    private List<String> missing;      // which ingredients are missing

    public Recipe() {}

    public Recipe(int id, String name, String imageResName, List<String> ingredients,
                  List<String> steps, int timeMinutes, String difficulty, String cuisine) {
        this.id = id;
        this.name = name;
        this.imageResName = imageResName;
        this.ingredients = ingredients;
        this.steps = steps;
        this.timeMinutes = timeMinutes;
        this.difficulty = difficulty;
        this.cuisine = cuisine;
    }

    public String getTimeLabel() { return "⏱️ " + timeMinutes + " min"; }
    public String getDifficultyLabel() { return "⭐ " + difficulty; }
    public String getCuisineLabel() { return "🌍 " + cuisine; }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImageResName() { return imageResName; }
    public void setImageResName(String imageResName) { this.imageResName = imageResName; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }
    public List<String> getSteps() { return steps; }
    public void setSteps(List<String> steps) { this.steps = steps; }
    public int getTimeMinutes() { return timeMinutes; }
    public void setTimeMinutes(int timeMinutes) { this.timeMinutes = timeMinutes; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public boolean isSaved() { return isSaved; }
    public void setSaved(boolean saved) { isSaved = saved; }
    public List<String> getPantryMatch() { return pantryMatch; }
    public void setPantryMatch(List<String> pantryMatch) { this.pantryMatch = pantryMatch; }
    public List<String> getMissing() { return missing; }
    public void setMissing(List<String> missing) { this.missing = missing; }
}
