package com.example.mychef;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private PantryManager pantryManager;

    // Mascot messages for dashboard
    private final String[] mascotMessages = {
            "Hi Chef! What are we cooking today? 🍳",
            "Your pantry is ready! Let's get cooking! 🥕",
            "I found some great recipes for you! ✨",
            "Don't forget to check expiring items! ⚠️",
            "You're an amazing chef! 🌟"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pantryManager = PantryManager.getInstance(this);

        setupMascot();
        setupButtons();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStats();
    }

    private void setupMascot() {
        ImageView mascot = findViewById(R.id.mascot_image);
        TextView speech = findViewById(R.id.mascot_speech);

        // Random mascot message
        speech.setText(mascotMessages[new Random().nextInt(mascotMessages.length)]);

        // Float animation on mascot
        Animation floatAnim = AnimationUtils.loadAnimation(this, R.anim.float_mascot);
        mascot.startAnimation(floatAnim);

        // Tap mascot to wiggle
        mascot.setOnClickListener(v -> {
            Animation wiggle = AnimationUtils.loadAnimation(this, R.anim.wiggle);
            mascot.startAnimation(wiggle);
            speech.setText(mascotMessages[new Random().nextInt(mascotMessages.length)]);
        });
    }

    private void setupButtons() {
        // Pantry
        CardView btnPantry = findViewById(R.id.btn_pantry);
        btnPantry.setOnClickListener(v -> {
            animateCardClick(btnPantry);
            startActivity(new Intent(this, PantryActivity.class));
        });

        // Recipes
        CardView btnRecipes = findViewById(R.id.btn_recipes);
        btnRecipes.setOnClickListener(v -> {
            animateCardClick(btnRecipes);
            startActivity(new Intent(this, RecipeSuggestionsActivity.class));
        });

        // Meal Planner
        CardView btnMealPlan = findViewById(R.id.btn_meal_plan);
        btnMealPlan.setOnClickListener(v -> {
            animateCardClick(btnMealPlan);
            startActivity(new Intent(this, MealPlannerActivity.class));
        });

        // Expiring
        CardView btnExpiring = findViewById(R.id.btn_expiring);
        btnExpiring.setOnClickListener(v -> {
            animateCardClick(btnExpiring);
            startActivity(new Intent(this, ExpiryAlertsActivity.class));
        });

        // Saved
        CardView btnSaved = findViewById(R.id.btn_saved);
        btnSaved.setOnClickListener(v -> startActivity(new Intent(this, SavedRecipesActivity.class)));

        // Profile
        ImageView btnProfile = findViewById(R.id.btn_profile);
        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }

    private void updateStats() {
        List<Ingredient> all = pantryManager.getIngredients();
        List<Ingredient> expiring = pantryManager.getExpiringSoon(3);

        TextView pantryCount = findViewById(R.id.stat_pantry_count);
        TextView expiringCount = findViewById(R.id.stat_expiring_count);

        pantryCount.setText(String.valueOf(all.size()));
        expiringCount.setText(String.valueOf(expiring.size()));

        // Update mascot if things are expiring
        if (!expiring.isEmpty()) {
            TextView speech = findViewById(R.id.mascot_speech);
            speech.setText("Uh oh! " + expiring.size() + " items expiring soon. Cook them! 🍳");
        }
    }

    private void animateCardClick(CardView card) {
        Animation pop = AnimationUtils.loadAnimation(this, R.anim.pop_in);
        card.startAnimation(pop);
    }
}
