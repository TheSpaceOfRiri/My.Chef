package com.example.mychef;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        ImageView mascot = findViewById(R.id.profile_mascot);
        Animation wiggle = AnimationUtils.loadAnimation(this, R.anim.wiggle);
        mascot.startAnimation(wiggle);
    }
}
