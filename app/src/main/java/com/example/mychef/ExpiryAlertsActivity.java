package com.example.mychef;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpiryAlertsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expiry_alerts);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        PantryManager pm = PantryManager.getInstance(this);
        // Get all ingredients — in a real app you'd compute days until expiry
        List<Ingredient> allIngredients = pm.getIngredients();

        View emptyState = findViewById(R.id.expiry_empty_state);
        RecyclerView recycler = findViewById(R.id.expiry_recycler);

        if (allIngredients.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recycler.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recycler.setVisibility(View.VISIBLE);
            recycler.setLayoutManager(new LinearLayoutManager(this));
            recycler.setAdapter(new ExpiryAdapter(allIngredients));
        }
    }

    class ExpiryAdapter extends RecyclerView.Adapter<ExpiryAdapter.VH> {
        private final List<Ingredient> list;
        ExpiryAdapter(List<Ingredient> list) { this.list = list; }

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

            // Show expiry dot (all in warning for this screen)
            holder.expiryDot.getBackground().setTint(getColor(R.color.expiry_warning));
        }

        @Override public int getItemCount() { return list.size(); }

        class VH extends RecyclerView.ViewHolder {
            TextView name, quantity, expiry, category;
            View expiryDot;
            VH(View v) {
                super(v);
                name = v.findViewById(R.id.ingredient_name);
                quantity = v.findViewById(R.id.ingredient_quantity);
                expiry = v.findViewById(R.id.ingredient_expiry);
                category = v.findViewById(R.id.ingredient_category);
                expiryDot = v.findViewById(R.id.expiry_indicator);
                // Hide delete in expiry screen
                View deleteBtn = v.findViewById(R.id.btn_delete);
                if (deleteBtn != null) deleteBtn.setVisibility(View.GONE);
            }
        }
    }
}
