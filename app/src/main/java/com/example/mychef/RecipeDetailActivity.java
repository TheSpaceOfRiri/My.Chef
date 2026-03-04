package com.example.mychef;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

public class RecipeDetailActivity extends AppCompatActivity {

    private PantryManager pantryManager;
    private Recipe recipe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        pantryManager = PantryManager.getInstance(this);

        int recipeId = getIntent().getIntExtra("recipe_id", -1);
        List<Recipe> all = pantryManager.getAllRecipes();
        for (Recipe r : all) {
            if (r.getId() == recipeId) { recipe = r; break; }
        }

        if (recipe == null) { finish(); return; }

        setupUI();
    }

    private void setupUI() {
        // Hero image
        // 🎨 Set your food image: R.drawable.recipe_pasta, recipe_stirfry etc.
        ImageView hero = findViewById(R.id.recipe_hero_image);
        hero.setImageResource(R.drawable.recipe_placeholder);

        // Title + bookmark
        TextView name = findViewById(R.id.detail_recipe_name);
        name.setText(recipe.getName());

        ImageView bookmark = findViewById(R.id.detail_bookmark);
        updateBookmarkIcon(bookmark);
        bookmark.setOnClickListener(v -> {
            pantryManager.toggleSaved(recipe.getId());
            recipe.setSaved(!recipe.isSaved());
            updateBookmarkIcon(bookmark);
            String msg = recipe.isSaved() ? "Recipe saved! ❤️" : "Removed from saved";
            Snackbar.make(v, msg, Snackbar.LENGTH_SHORT).show();
        });

        // Build ingredients list
        LinearLayout ingredientsContainer = findViewById(R.id.ingredients_container);
        List<String> pantryMatch = recipe.getPantryMatch();

        for (String ing : recipe.getIngredients()) {
            TextView tv = new TextView(this);
            tv.setFontFamily("@font/magicdust");
            boolean inPantry = pantryMatch != null && pantryMatch.contains(ing);
            tv.setText((inPantry ? "✅ " : "🛒 ") + ing);
            tv.setTextSize(14);
            tv.setTextColor(getColor(inPantry ? R.color.expiry_safe : R.color.text_secondary));
            tv.setPadding(0, 8, 0, 8);
            ingredientsContainer.addView(tv);
        }

        // Build steps list
        LinearLayout stepsContainer = findViewById(R.id.steps_container);
        List<String> steps = recipe.getSteps();

        for (int i = 0; i < steps.size(); i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, 8, 0, 8);

            TextView num = new TextView(this);
            num.setText(String.valueOf(i + 1));
            num.setTextSize(14);
            num.setTextColor(getColor(R.color.white));
            num.setGravity(Gravity.CENTER);
            num.setMinWidth(36);
            num.setMinHeight(36);
            num.setBackground(getDrawable(R.drawable.circle_background));
            num.getBackground().setTint(getColor(R.color.primary));

            TextView step = new TextView(this);
            step.setText(steps.get(i));
            step.setTextSize(14);
            step.setTextColor(getColor(R.color.text_primary));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMarginStart(12);
            step.setLayoutParams(params);

            row.addView(num);
            row.addView(step);
            stepsContainer.addView(row);
        }

        // Start cooking button
        MaterialButton btnCook = findViewById(R.id.btn_start_cooking);
        LinearLayout mascotCheer = findViewById(R.id.mascot_cheer_layout);
        ImageView cheerMascot = findViewById(R.id.cheer_mascot);

        btnCook.setOnClickListener(v -> {
            mascotCheer.setVisibility(View.VISIBLE);
            Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce_in);
            cheerMascot.startAnimation(bounce);
            btnCook.setText("Cooking! 👨‍🍳");
            Snackbar.make(v, "Yay! Enjoy your meal! 🍽️", Snackbar.LENGTH_LONG).show();
        });
    }

    private void updateBookmarkIcon(ImageView bookmark) {
        bookmark.setImageResource(recipe.isSaved()
                ? R.drawable.ic_favorite_filled
                : R.drawable.ic_favorite);
    }
}
