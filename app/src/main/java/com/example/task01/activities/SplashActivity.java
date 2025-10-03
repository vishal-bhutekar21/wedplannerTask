package com.example.task01.activities;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.task01.MainActivity;
import com.example.task01.R;
import com.example.task01.utils.Constants;

/**
 * SplashActivity displays the app logo, name, and tagline with beautiful animations
 * Checks user login status and navigates to appropriate screen
 */
public class SplashActivity extends AppCompatActivity {

    private ImageView ivWeddingRings;
    private TextView tvAppName;
    private TextView tvTagline;
    private TextView tvHeartLeft;
    private TextView tvHeartRight;
    private TextView tvVersion;
    private ProgressBar progressBar;

    private static final int SPLASH_DURATION = 3000; // 3 seconds
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        initViews();
        initSharedPreferences();
        startAnimations();
        navigateAfterDelay();
    }

    private void initViews() {
        ivWeddingRings = findViewById(R.id.iv_wedding_rings);
        tvAppName = findViewById(R.id.tv_app_name);
        tvTagline = findViewById(R.id.tv_tagline);
        tvHeartLeft = findViewById(R.id.tv_heart_left);
        tvHeartRight = findViewById(R.id.tv_heart_right);
        tvVersion = findViewById(R.id.tv_version);
        progressBar = findViewById(R.id.progress_bar);
    }

    private void initSharedPreferences() {
        sharedPreferences = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
    }

    private void startAnimations() {
        // Start animations with delays for a cascading effect
        animateWeddingRings();
        
        new Handler(Looper.getMainLooper()).postDelayed(this::animateAppName, 500);
        new Handler(Looper.getMainLooper()).postDelayed(this::animateTagline, 800);
        new Handler(Looper.getMainLooper()).postDelayed(this::animateHearts, 1100);
        new Handler(Looper.getMainLooper()).postDelayed(this::animateProgressAndVersion, 1400);
    }

    private void animateWeddingRings() {
        // Scale and rotation animation for wedding rings
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(ivWeddingRings, "scaleX", 0f, 1.2f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(ivWeddingRings, "scaleY", 0f, 1.2f, 1f);
        ObjectAnimator rotation = ObjectAnimator.ofFloat(ivWeddingRings, "rotation", 0f, 360f);
        ObjectAnimator alpha = ObjectAnimator.ofFloat(ivWeddingRings, "alpha", 0f, 1f);

        AnimatorSet ringsAnimator = new AnimatorSet();
        ringsAnimator.playTogether(scaleX, scaleY, rotation, alpha);
        ringsAnimator.setDuration(1000);
        ringsAnimator.setInterpolator(new BounceInterpolator());
        ringsAnimator.start();
    }

    private void animateAppName() {
        // Fade in and slide up animation for app name
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tvAppName, "alpha", 0f, 1f);
        ObjectAnimator slideUp = ObjectAnimator.ofFloat(tvAppName, "translationY", 50f, 0f);

        AnimatorSet nameAnimator = new AnimatorSet();
        nameAnimator.playTogether(fadeIn, slideUp);
        nameAnimator.setDuration(800);
        nameAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        nameAnimator.start();
    }

    private void animateTagline() {
        // Fade in and slide up animation for tagline
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(tvTagline, "alpha", 0f, 1f);
        ObjectAnimator slideUp = ObjectAnimator.ofFloat(tvTagline, "translationY", 30f, 0f);

        AnimatorSet taglineAnimator = new AnimatorSet();
        taglineAnimator.playTogether(fadeIn, slideUp);
        taglineAnimator.setDuration(600);
        taglineAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        taglineAnimator.start();
    }

    private void animateHearts() {
        // Bounce animation for decorative hearts
        animateHeart(tvHeartLeft, -20f);
        
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            animateHeart(tvHeartRight, 20f);
        }, 200);
    }

    private void animateHeart(TextView heart, float translationX) {
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(heart, "alpha", 0f, 1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(heart, "scaleX", 0f, 1.3f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(heart, "scaleY", 0f, 1.3f, 1f);
        ObjectAnimator slideX = ObjectAnimator.ofFloat(heart, "translationX", translationX, 0f);

        AnimatorSet heartAnimator = new AnimatorSet();
        heartAnimator.playTogether(fadeIn, scaleX, scaleY, slideX);
        heartAnimator.setDuration(500);
        heartAnimator.setInterpolator(new BounceInterpolator());
        heartAnimator.start();

        // Add a subtle floating animation
        startFloatingAnimation(heart);
    }

    private void startFloatingAnimation(TextView heart) {
        ObjectAnimator floatUp = ObjectAnimator.ofFloat(heart, "translationY", 0f, -10f, 0f);
        floatUp.setDuration(2000);
        floatUp.setRepeatCount(ObjectAnimator.INFINITE);
        floatUp.setRepeatMode(ObjectAnimator.REVERSE);
        floatUp.setInterpolator(new AccelerateDecelerateInterpolator());
        floatUp.start();
    }

    private void animateProgressAndVersion() {
        // Fade in progress bar and version
        ObjectAnimator progressFadeIn = ObjectAnimator.ofFloat(progressBar, "alpha", 0f, 1f);
        ObjectAnimator versionFadeIn = ObjectAnimator.ofFloat(tvVersion, "alpha", 0f, 1f);

        AnimatorSet finalAnimator = new AnimatorSet();
        finalAnimator.playTogether(progressFadeIn, versionFadeIn);
        finalAnimator.setDuration(400);
        finalAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        finalAnimator.start();
    }

    private void navigateAfterDelay() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            navigateToNextScreen();
        }, SPLASH_DURATION);
    }

    private void navigateToNextScreen() {
        Intent intent;
        
        // Check if user is already logged in
        boolean isLoggedIn = sharedPreferences.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
        
        if (isLoggedIn) {
            // Navigate to MainActivity if user is logged in
            intent = new Intent(SplashActivity.this, MainActivity.class);
        } else {
            // Navigate to LoginActivity if user is not logged in
            intent = new Intent(SplashActivity.this, LoginActivity.class);
        }
        
        startActivity(intent);
        
        // Add custom transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        
        finish();
    }

    @Override
    public void onBackPressed() {
        // Disable back button on splash screen
        // Do nothing - user should not be able to go back from splash
    }

    @Override
    protected void onPause() {
        super.onPause();
        // If user navigates away during splash, finish the activity
        if (!isFinishing()) {
            finish();
        }
    }
}
