package com.example.mychef;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2500; // 2.5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Animate mascot with bounce
        ImageView mascot = findViewById(R.id.splash_mascot);
        TextView title = findViewById(R.id.splash_title);

        Animation bounceAnim = AnimationUtils.loadAnimation(this, R.anim.bounce_in);
        mascot.startAnimation(bounceAnim);

        Animation fadeAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in_up);
        title.startAnimation(fadeAnim);

        // After delay, go to onboarding (first time) or home
        new Handler().postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("mychef_prefs", MODE_PRIVATE);
            boolean firstTime = prefs.getBoolean("first_time", true);

            if (firstTime) {
                startActivity(new Intent(this, OnboardingActivity.class));
            } else {
                startActivity(new Intent(this, MainActivity.class));
            }
            finish();
        }, SPLASH_DELAY);
    }
}
