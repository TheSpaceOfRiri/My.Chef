package com.example.mychef;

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

import java.util.ArrayList;
import java.util.List;

public class SavedRecipesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_recipes);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        PantryManager pm = PantryManager.getInstance(this);
        List<Recipe> all = pm.getAllRecipes();
        List<Recipe> saved = new ArrayList<>();
        for (Recipe r : all) { if (r.isSaved()) saved.add(r); }

        View emptyState = findViewById(R.id.saved_empty_state);
        RecyclerView recycler = findViewById(R.id.saved_recycler);

        if (saved.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recycler.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recycler.setVisibility(View.VISIBLE);
            recycler.setLayoutManager(new LinearLayoutManager(this));
            recycler.setAdapter(new SimpleRecipeAdapter(saved));
        }
    }

    class SimpleRecipeAdapter extends RecyclerView.Adapter<SimpleRecipeAdapter.VH> {
        private final List<Recipe> list;
        SimpleRecipeAdapter(List<Recipe> list) { this.list = list; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_recipe, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Recipe r = list.get(position);
            holder.name.setText(r.getName());
            holder.time.setText(r.getTimeLabel());
            holder.difficulty.setText(r.getDifficultyLabel());
            holder.cuisine.setText(r.getCuisineLabel());
            holder.thumbnail.setImageResource(R.drawable.recipe_placeholder);
            holder.bookmark.setImageResource(R.drawable.ic_favorite_filled);
            holder.pantryMatch.setText("❤️ Saved recipe");
            holder.missing.setVisibility(View.GONE);

            Animation pop = AnimationUtils.loadAnimation(holder.itemView.getContext(), R.anim.fade_in_up);
            holder.itemView.startAnimation(pop);
        }

        @Override public int getItemCount() { return list.size(); }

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
