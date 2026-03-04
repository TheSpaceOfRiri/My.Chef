package com.example.mychef;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * PantryManager — simple SharedPreferences-based storage for ingredients & saved recipes.
 * No database needed for MVP!
 */
public class PantryManager {
    private static final String PREFS_NAME = "mychef_prefs";
    private static final String KEY_INGREDIENTS = "ingredients";
    private static final String KEY_SAVED_RECIPES = "saved_recipes";

    private static PantryManager instance;
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    private PantryManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static PantryManager getInstance(Context context) {
        if (instance == null) instance = new PantryManager(context.getApplicationContext());
        return instance;
    }

    // ── INGREDIENTS ──

    public List<Ingredient> getIngredients() {
        String json = prefs.getString(KEY_INGREDIENTS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Ingredient>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public void saveIngredients(List<Ingredient> list) {
        prefs.edit().putString(KEY_INGREDIENTS, gson.toJson(list)).apply();
    }

    public void addIngredient(Ingredient ingredient) {
        List<Ingredient> list = getIngredients();
        ingredient.setId((int) System.currentTimeMillis());
        list.add(ingredient);
        saveIngredients(list);
    }

    public void deleteIngredient(int id) {
        List<Ingredient> list = getIngredients();
        list.removeIf(i -> i.getId() == id);
        saveIngredients(list);
    }

    public List<Ingredient> getExpiringSoon(int withinDays) {
        List<Ingredient> result = new ArrayList<>();
        for (Ingredient i : getIngredients()) {
            if (i.getDaysUntilExpiry() <= withinDays) result.add(i);
        }
        return result;
    }

    // ── SAVED RECIPES ──

    public List<Integer> getSavedRecipeIds() {
        String json = prefs.getString(KEY_SAVED_RECIPES, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Integer>>(){}.getType();
        return gson.fromJson(json, type);
    }

    public void toggleSaved(int recipeId) {
        List<Integer> saved = getSavedRecipeIds();
        if (saved.contains(recipeId)) saved.remove((Integer) recipeId);
        else saved.add(recipeId);
        prefs.edit().putString(KEY_SAVED_RECIPES, gson.toJson(saved)).apply();
    }

    public boolean isRecipeSaved(int recipeId) {
        return getSavedRecipeIds().contains(recipeId);
    }

    // ── HARDCODED SAMPLE RECIPES (MVP) ──
    // 🎨 Replace these with API calls or add more recipes here

    public List<Recipe> getAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();

        recipes.add(new Recipe(1, "Tomato Pasta", "recipe_pasta",
                Arrays.asList("pasta", "tomato", "garlic", "olive oil", "basil"),
                Arrays.asList(
                        "Boil salted water and cook pasta until al dente.",
                        "Sauté garlic in olive oil for 1 minute.",
                        "Add diced tomatoes and simmer for 10 minutes.",
                        "Toss pasta with sauce, top with basil. Enjoy! 🍝"
                ), 25, "Easy", "Italian"));

        recipes.add(new Recipe(2, "Veggie Stir Fry", "recipe_stirfry",
                Arrays.asList("carrot", "broccoli", "soy sauce", "garlic", "ginger", "oil"),
                Arrays.asList(
                        "Heat oil in a wok over high heat.",
                        "Add garlic and ginger, stir for 30 seconds.",
                        "Add vegetables and stir fry for 5-7 minutes.",
                        "Add soy sauce, toss, and serve over rice! 🥢"
                ), 20, "Easy", "Asian"));

        recipes.add(new Recipe(3, "Scrambled Eggs Toast", "recipe_eggs",
                Arrays.asList("eggs", "butter", "bread", "salt", "pepper"),
                Arrays.asList(
                        "Crack eggs into a bowl, add salt & pepper, whisk.",
                        "Melt butter in pan over medium-low heat.",
                        "Pour eggs in, gently fold until just set.",
                        "Serve on toasted bread. Simple & delicious! 🍳"
                ), 10, "Easy", "Breakfast"));

        recipes.add(new Recipe(4, "Banana Smoothie", "recipe_smoothie",
                Arrays.asList("banana", "milk", "honey", "yogurt"),
                Arrays.asList(
                        "Peel banana and break into chunks.",
                        "Add all ingredients to blender.",
                        "Blend until smooth and creamy.",
                        "Pour and enjoy! 🍌"
                ), 5, "Easy", "Drink"));

        recipes.add(new Recipe(5, "Onion Soup", "recipe_soup",
                Arrays.asList("onion", "butter", "flour", "broth", "bread", "cheese"),
                Arrays.asList(
                        "Slice onions thinly and caramelize in butter (~20 min).",
                        "Sprinkle flour, stir for 1 minute.",
                        "Add broth and simmer 15 minutes.",
                        "Ladle into bowl, top with bread & cheese, broil until golden! 🧅"
                ), 45, "Medium", "French"));

        // Match with pantry
        matchWithPantry(recipes);
        return recipes;
    }

    private void matchWithPantry(List<Recipe> recipes) {
        List<Ingredient> pantry = getIngredients();
        List<String> pantryNames = new ArrayList<>();
        for (Ingredient i : pantry) pantryNames.add(i.getName().toLowerCase().trim());

        for (Recipe recipe : recipes) {
            List<String> match = new ArrayList<>();
            List<String> missing = new ArrayList<>();
            for (String ing : recipe.getIngredients()) {
                if (pantryNames.contains(ing.toLowerCase().trim())) match.add(ing);
                else missing.add(ing);
            }
            recipe.setPantryMatch(match);
            recipe.setMissing(missing);
            recipe.setSaved(isRecipeSaved(recipe.getId()));
        }
    }
}
