package com.example.mychef;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 pager;
    private Button btnNext, btnBack;
    private TextView btnSkip;
    private LinearLayout dotsLayout;

    // Onboarding slide data
    private final String[] titles = {
            "Your Pantry, Your Recipes! 🍳",
            "Reduce Food Waste 🌿",
            "Make It Fun! ✨"
    };
    private final String[] descs = {
            "Add ingredients you have at home and discover what you can cook right now.",
            "Get alerts before ingredients expire. Cook them before they're gone!",
            "Earn badges, save recipes, and let your chef buddy guide you through every meal."
    };
    // 🎨 Add your own onboarding illustrations here:
    // Place images as: res/drawable/onboard_1.png, onboard_2.png, onboard_3.png
    private final int[] images = {
            R.drawable.ic_mascot_chibi,  // replace with onboard_1
            R.drawable.ic_mascot_chibi,  // replace with onboard_2
            R.drawable.ic_mascot_chibi   // replace with onboard_3
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        pager = findViewById(R.id.onboarding_pager);
        btnNext = findViewById(R.id.btn_next);
        btnBack = findViewById(R.id.btn_back);
        btnSkip = findViewById(R.id.btn_skip);
        dotsLayout = findViewById(R.id.dots_layout);

        pager.setAdapter(new OnboardingAdapter());
        setupDots(0);

        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                setupDots(position);
                btnBack.setVisibility(position > 0 ? View.VISIBLE : View.INVISIBLE);
                btnNext.setText(position == titles.length - 1 ? "Let's Cook! 🍳" : "Next");
            }
        });

        btnNext.setOnClickListener(v -> {
            if (pager.getCurrentItem() < titles.length - 1) {
                pager.setCurrentItem(pager.getCurrentItem() + 1);
            } else {
                finishOnboarding();
            }
        });

        btnBack.setOnClickListener(v -> pager.setCurrentItem(pager.getCurrentItem() - 1));
        btnSkip.setOnClickListener(v -> finishOnboarding());
    }

    private void setupDots(int current) {
        dotsLayout.removeAllViews();
        for (int i = 0; i < titles.length; i++) {
            View dot = new View(this);
            int size = (int) (i == current ? 12 * getResources().getDisplayMetrics().density
                    : 8 * getResources().getDisplayMetrics().density);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(size, size);
            params.setMargins(6, 0, 6, 0);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.circle_background);
            dot.getBackground().setTint(i == current
                    ? getColor(R.color.primary)
                    : getColor(R.color.divider));
            dotsLayout.addView(dot);
        }
    }

    private void finishOnboarding() {
        SharedPreferences prefs = getSharedPreferences("mychef_prefs", MODE_PRIVATE);
        prefs.edit().putBoolean("first_time", false).apply();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.SlideVH> {
        @NonNull
        @Override
        public SlideVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_onboarding_slide, parent, false);
            return new SlideVH(view);
        }

        @Override
        public void onBindViewHolder(@NonNull SlideVH holder, int position) {
            holder.image.setImageResource(images[position]);
            holder.title.setText(titles[position]);
            holder.desc.setText(descs[position]);
        }

        @Override public int getItemCount() { return titles.length; }

        class SlideVH extends RecyclerView.ViewHolder {
            ImageView image;
            TextView title, desc;
            SlideVH(View v) {
                super(v);
                image = v.findViewById(R.id.onboard_image);
                title = v.findViewById(R.id.onboard_title);
                desc = v.findViewById(R.id.onboard_desc);
            }
        }
    }
}
