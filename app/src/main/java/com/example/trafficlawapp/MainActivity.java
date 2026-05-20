package com.example.trafficlawapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    LinearLayout cardViolations, cardSigns, cardQuestions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardViolations = findViewById(R.id.cardViolations);
        cardSigns = findViewById(R.id.cardSigns);
        cardQuestions = findViewById(R.id.cardQuestions);

        cardViolations.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViolationListActivity.class);
            startActivity(intent);
        });

        cardSigns.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignListActivity.class);
            startActivity(intent);
        });

        cardQuestions.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuestionListActivity.class);
            startActivity(intent);
        });
    }
}