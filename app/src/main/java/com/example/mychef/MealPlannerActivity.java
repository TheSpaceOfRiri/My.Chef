package com.example.mychef;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

// ──────────────────────────────────────
// MealPlannerActivity
// ──────────────────────────────────────
public class MealPlannerActivity extends AppCompatActivity {

    private static final String[] DAYS = {"MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN"};
    private static final int[] DAY_VIEWS = {
            R.id.day_mon, R.id.day_tue, R.id.day_wed,
            R.id.day_thu, R.id.day_fri, R.id.day_sat, R.id.day_sun
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_planner);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // Set day labels
        for (int i = 0; i < DAY_VIEWS.length; i++) {
            android.view.View dayView = findViewById(DAY_VIEWS[i]);
            if (dayView != null) {
                TextView dayLabel = dayView.findViewById(R.id.meal_day_label);
                if (dayLabel != null) dayLabel.setText(DAYS[i]);
            }
        }
    }
}
