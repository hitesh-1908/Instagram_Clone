package com.example.instagram;

import android.animation.Animator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;
import com.example.instagram.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    private LottieAnimationView splashAnimation;
    private TextView textInsta, textFrom, textMeta;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        sessionManager = new SessionManager(this);

        // Initialize views
        splashAnimation = findViewById(R.id.splashAnimation);
        textInsta = findViewById(R.id.textInsta);
        textFrom = findViewById(R.id.textFrom);
        textMeta = findViewById(R.id.textMeta);
        splashAnimation.setVisibility(View.VISIBLE);

        // Listen for animation end
        splashAnimation.addAnimatorListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                fadeInText(textInsta, 500);
                fadeInText(textFrom, 1000);
                fadeInText(textMeta, 1500);

                // Navigate based on session state
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    Intent intent;
                    if (sessionManager.isLoggedIn()) {
                        intent = new Intent(SplashActivity.this, MainActivity.class);
                    } else {
                        intent = new Intent(SplashActivity.this, LoginActivity.class);
                    }
                    startActivity(intent);
                    finish();
                }, 3000);
            }

            @Override
            public void onAnimationCancel(Animator animation) {
            }

            @Override
            public void onAnimationRepeat(Animator animation) {
            }
        });
    }

    // Function to fade in text with animation
    private void fadeInText(TextView textView, int delay) {
        textView.animate()
                .alpha(1f)
                .setDuration(1000)
                .setStartDelay(delay)
                .start();
    }
}
