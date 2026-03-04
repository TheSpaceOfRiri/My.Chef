package com.example.mychef;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;

public class AddIngredientActivity extends AppCompatActivity {

    private TextInputEditText inputName, inputQuantity, inputExpiry;
    private AutoCompleteTextView inputCategory;
    private PantryManager pantryManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_ingredient);

        pantryManager = PantryManager.getInstance(this);

        inputName = findViewById(R.id.input_name);
        inputQuantity = findViewById(R.id.input_quantity);
        inputExpiry = findViewById(R.id.input_expiry);
        inputCategory = findViewById(R.id.input_category);

        // Set up category dropdown
        String[] categories = getResources().getStringArray(R.array.categories);
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, categories);
        inputCategory.setAdapter(catAdapter);

        // Date picker for expiry
        inputExpiry.setOnClickListener(v -> showDatePicker());

        // Mascot float animation
        ImageView mascot = findViewById(R.id.add_mascot);
        Animation floatAnim = AnimationUtils.loadAnimation(this, R.anim.float_mascot);
        mascot.startAnimation(floatAnim);

        // Save button
        MaterialButton btnSave = findViewById(R.id.btn_save);
        btnSave.setOnClickListener(v -> saveIngredient());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            String date = String.format("%04d-%02d-%02d", year, month + 1, day);
            inputExpiry.setText(date);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveIngredient() {
        String name = inputName.getText() != null ? inputName.getText().toString().trim() : "";
        String qty = inputQuantity.getText() != null ? inputQuantity.getText().toString().trim() : "";
        String expiry = inputExpiry.getText() != null ? inputExpiry.getText().toString().trim() : "";
        String category = inputCategory.getText() != null ? inputCategory.getText().toString().trim() : "";

        if (name.isEmpty()) {
            inputName.setError("Please enter an ingredient name");
            return;
        }

        Ingredient ingredient = new Ingredient(name, qty.isEmpty() ? "1" : qty,
                expiry.isEmpty() ? "No expiry" : expiry,
                category.isEmpty() ? "🫙 Other" : category);

        pantryManager.addIngredient(ingredient);

        // Show success with mascot bounce
        ImageView mascot = findViewById(R.id.add_mascot);
        Animation bounce = AnimationUtils.loadAnimation(this, R.anim.bounce_in);
        mascot.startAnimation(bounce);

        TextView successMsg = findViewById(R.id.save_success_msg);
        successMsg.setVisibility(android.view.View.VISIBLE);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in_up);
        successMsg.startAnimation(fadeIn);

        // Clear form for another entry
        inputName.setText("");
        inputQuantity.setText("");
        inputExpiry.setText("");
        inputCategory.setText("");

        Toast.makeText(this, name + " added to pantry! 🎉", Toast.LENGTH_SHORT).show();

        // Auto-go back after short delay
        new android.os.Handler().postDelayed(this::finish, 1200);
    }
}
