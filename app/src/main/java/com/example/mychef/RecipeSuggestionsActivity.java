package com.example.mychef;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecipeSuggestionsActivity extends AppCompatActivity {

    private PantryManager pantryManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_suggestions);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        pantryManager = PantryManager.getInstance(this);

        List<Recipe> recipes = pantryManager.getAllRecipes();

        RecyclerView recycler = findViewById(R.id.recipes_recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new RecipeAdapter(recipes));
    }

    class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.VH> {
        private final List<Recipe> recipes;

        RecipeAdapter(List<Recipe> recipes) { this.recipes = recipes; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_recipe, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Recipe recipe = recipes.get(position);
            holder.name.setText(recipe.getName());
            holder.time.setText(recipe.getTimeLabel());
            holder.difficulty.setText(recipe.getDifficultyLabel());
            holder.cuisine.setText(recipe.getCuisineLabel());

            // Pantry match info
            if (recipe.getPantryMatch() != null && !recipe.getPantryMatch().isEmpty()) {
                holder.pantryMatch.setText("✅ Using " + recipe.getPantryMatch().size() + " items from pantry");
            } else {
                holder.pantryMatch.setText("Add ingredients to see matches!");
            }

            if (recipe.getMissing() != null && !recipe.getMissing().isEmpty()) {
                holder.missing.setText("🛒 Missing: " + String.join(", ", recipe.getMissing()));
                holder.missing.setVisibility(View.VISIBLE);
            } else {
                holder.missing.setVisibility(View.GONE);
            }

            // 🎨 FOOD IMAGE: Add image files named "recipe_pasta.png", "recipe_stirfry.png" etc. to res/drawable/
            // Then use: int imgRes = getResources().getIdentifier(recipe.getImageResName(), "drawable", getPackageName());
            // holder.thumbnail.setImageResource(imgRes > 0 ? imgRes : R.drawable.recipe_placeholder);
            holder.thumbnail.setImageResource(R.drawable.recipe_placeholder);

            // Bookmark state
            holder.bookmark.setImageResource(recipe.isSaved()
                    ? R.drawable.ic_favorite_filled
                    : R.drawable.ic_favorite);

            holder.bookmark.setOnClickListener(v -> {
                pantryManager.toggleSaved(recipe.getId());
                recipe.setSaved(!recipe.isSaved());
                notifyItemChanged(position);
            });

            // Pop-in animation
            Animation pop = AnimationUtils.loadAnimation(holder.itemView.getContext(), R.anim.fade_in_up);
            holder.itemView.startAnimation(pop);

            // Open recipe detail on click
            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(RecipeSuggestionsActivity.this, RecipeDetailActivity.class);
                intent.putExtra("recipe_id", recipe.getId());
                startActivity(intent);
            });
        }

        @Override public int getItemCount() { return recipes.size(); }

        class VH extends RecyclerView.ViewHolder {
            ImageView thumbnail, bookmark;
            TextView name, time, difficulty, cuisine, pantryMatch, missing;
            VH(View v) {
                super(v);
                thumbnail = v.findViewById(R.id.recipe_thumbnail);
                bookmark = v.findViewById(R.id.btn_bookmark);
                name = v.findViewById(R.id.recipe_name);
                time = v.findViewById(R.id.recipe_time);
                difficulty = v.findViewById(R.id.recipe_difficulty);
                cuisine = v.findViewById(R.id.recipe_cuisine);
                pantryMatch = v.findViewById(R.id.recipe_pantry_match);
                missing = v.findViewById(R.id.recipe_missing);
            }
        }
    }
}
