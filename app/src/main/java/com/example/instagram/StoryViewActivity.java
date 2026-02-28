package com.example.instagram;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import de.hdodenhof.circleimageview.CircleImageView;

public class StoryViewActivity extends AppCompatActivity {

    private ProgressBar storyProgressBar;
    private ImageView storyImageView;
    private CircleImageView storyUserProfilePic;
    private TextView storyUsername;
    private ImageButton btnStoryClose;

    private CountDownTimer timer;
    private final long STORY_DURATION = 5000; // 5 seconds
    private final long TICK_INTERVAL = 50; // Update progress frequently
    private long timeRemaining = STORY_DURATION;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_view);

        storyProgressBar = findViewById(R.id.storyProgressBar);
        storyImageView = findViewById(R.id.storyImageView);
        storyUserProfilePic = findViewById(R.id.storyUserProfilePic);
        storyUsername = findViewById(R.id.storyUsername);
        btnStoryClose = findViewById(R.id.btnStoryClose);

        // Get data from Intent
        String username = getIntent().getStringExtra("USERNAME");
        String userPicUrl = getIntent().getStringExtra("USER_PIC_URL");
        String storyImageUrl = getIntent().getStringExtra("STORY_IMAGE_URL");

        if (username != null)
            storyUsername.setText(username);

        if (userPicUrl != null) {
            Glide.with(this).load(userPicUrl).placeholder(R.drawable.user).into(storyUserProfilePic);
        }

        if (storyImageUrl != null) {
            Glide.with(this).load(storyImageUrl).into(storyImageView);
        } else {
            // Fallback for UI testing
            Glide.with(this).load("https://picsum.photos/400/800").into(storyImageView);
        }

        btnStoryClose.setOnClickListener(v -> finish());

        // Implement touch to pause / tap to skip logic
        storyImageView.setOnTouchListener((v, event) -> {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    pauseStory();
                    return true;
                case MotionEvent.ACTION_UP:
                    long pressDuration = event.getEventTime() - event.getDownTime();
                    if (pressDuration < 200) { // It was a quick tap
                        float x = event.getX();
                        if (x < (v.getWidth() / 2f)) {
                            // Tapped left side: restart story
                            restartStory();
                        } else {
                            // Tapped right side: skip forward (for now, finish)
                            finish();
                        }
                    } else {
                        // It was a long press, so just resume
                        resumeStory();
                    }
                    return true;
            }
            return false;
        });

        startStoryTimer();
    }

    private void startStoryTimer() {
        storyProgressBar.setMax((int) STORY_DURATION);

        timer = new CountDownTimer(timeRemaining, TICK_INTERVAL) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = millisUntilFinished;
                long elapsedTime = STORY_DURATION - millisUntilFinished;
                storyProgressBar.setProgress((int) elapsedTime);
            }

            @Override
            public void onFinish() {
                storyProgressBar.setProgress((int) STORY_DURATION);
                finish(); // Automatically close when time is up
            }
        }.start();
    }

    private void pauseStory() {
        if (timer != null) {
            timer.cancel();
        }
    }

    private void resumeStory() {
        startStoryTimer(); // Resumes using the updated timeRemaining
    }

    private void restartStory() {
        if (timer != null) {
            timer.cancel();
        }
        timeRemaining = STORY_DURATION;
        storyProgressBar.setProgress(0);
        startStoryTimer();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}
