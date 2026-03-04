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
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import java.util.List;

public class PantryActivity extends AppCompatActivity {

    private PantryManager pantryManager;
    private IngredientAdapter adapter;
    private List<Ingredient> ingredients;
    private View emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantry);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        pantryManager = PantryManager.getInstance(this);
        emptyState = findViewById(R.id.pantry_empty_state);

        RecyclerView recycler = findViewById(R.id.pantry_recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        // FAB to add ingredient
        ExtendedFloatingActionButton fab = findViewById(R.id.fab_add);
        fab.setOnClickListener(v -> startActivity(new Intent(this, AddIngredientActivity.class)));

        loadIngredients(recycler);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            ingredients.clear();
            ingredients.addAll(pantryManager.getIngredients());
            adapter.notifyDataSetChanged();
            updateEmptyState();
        }
    }

    private void loadIngredients(RecyclerView recycler) {
        ingredients = pantryManager.getIngredients();
        adapter = new IngredientAdapter(ingredients);
        recycler.setAdapter(adapter);
        updateEmptyState();
    }

    private void updateEmptyState() {
        emptyState.setVisibility(ingredients.isEmpty() ? View.VISIBLE : View.GONE);

        // Update mascot speech
        TextView mascotSpeech = findViewById(R.id.pantry_mascot_speech);
        if (ingredients.isEmpty()) {
            mascotSpeech.setText("Your pantry is empty! Tap + to add ingredients 🥕");
        } else {
            mascotSpeech.setText("You have " + ingredients.size() + " ingredients! Ready to cook! 🍳");
        }
    }

    class IngredientAdapter extends RecyclerView.Adapter<IngredientAdapter.VH> {
        private final List<Ingredient> list;

        IngredientAdapter(List<Ingredient> list) { this.list = list; }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_ingredient, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Ingredient item = list.get(position);
            holder.name.setText(item.getName());
            holder.quantity.setText(item.getQuantity());
            holder.expiry.setText("Exp: " + item.getExpiryDate());
            holder.category.setText(item.getCategory());

            // Color expiry indicator
            int color;
            switch (item.getExpiryStatus()) {
                case 1: color = getColor(R.color.expiry_warning); break;
                case 2: color = getColor(R.color.expiry_danger); break;
                default: color = getColor(R.color.expiry_safe); break;
            }
            holder.expiryDot.getBackground().setTint(color);

            // Set category icon — 🎨 Add more icons in drawable to match categories
            int iconRes = R.drawable.ic_ingredient_placeholder;
            String cat = item.getCategory().toLowerCase();
            if (cat.contains("veggie") || cat.contains("vegetable")) iconRes = R.drawable.ic_veggie;
            else if (cat.contains("dairy")) iconRes = R.drawable.ic_dairy;
            else if (cat.contains("spice")) iconRes = R.drawable.ic_spice;
            else if (cat.contains("grain")) iconRes = R.drawable.ic_grain;
            holder.icon.setImageResource(iconRes);

            // Pop-in animation
            Animation pop = AnimationUtils.loadAnimation(holder.itemView.getContext(), R.anim.pop_in);
            holder.itemView.startAnimation(pop);

            // Delete
            holder.deleteBtn.setOnClickListener(v -> {
                int pos = holder.getAdapterPosition();
                pantryManager.deleteIngredient(item.getId());
                list.remove(pos);
                notifyItemRemoved(pos);
                updateEmptyState();
                Snackbar.make(v, item.getName() + " removed 🗑️", Snackbar.LENGTH_SHORT).show();
            });
        }

        @Override public int getItemCount() { return list.size(); }

        class VH extends RecyclerView.ViewHolder {
            TextView name, quantity, expiry, category;
            View expiryDot;
            ImageView icon, deleteBtn;
            VH(View v) {
                super(v);
                name = v.findViewById(R.id.ingredient_name);
                quantity = v.findViewById(R.id.ingredient_quantity);
                expiry = v.findViewById(R.id.ingredient_expiry);
                category = v.findViewById(R.id.ingredient_category);
                expiryDot = v.findViewById(R.id.expiry_indicator);
                icon = v.findViewById(R.id.ingredient_icon);
                deleteBtn = v.findViewById(R.id.btn_delete);
            }
        }
    }
}
