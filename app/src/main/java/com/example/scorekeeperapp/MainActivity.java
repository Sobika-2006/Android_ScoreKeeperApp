package com.example.scorekeeperapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int scoreA = 0;
    private int scoreB = 0;

    private TextView scoreTeamA;
    private TextView scoreTeamB;

    Button btnA1, btnA2, btnA3, btnB1, btnB2, btnB3, reset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        scoreTeamA = findViewById(R.id.textView3);
        scoreTeamB = findViewById(R.id.textView5);

        btnA1 = findViewById(R.id.a1);
        btnA2 = findViewById(R.id.a2);
        btnA3 = findViewById(R.id.a3);
        btnB1 = findViewById(R.id.b1);
        btnB2 = findViewById(R.id.b2);
        btnB3 = findViewById(R.id.b3);
        reset = findViewById(R.id.reset);

        btnA1.setOnClickListener(v -> updateScoreA(1));
        btnA2.setOnClickListener(v -> updateScoreA(2));
        btnA3.setOnClickListener(v -> updateScoreA(3));

        btnB1.setOnClickListener(v -> updateScoreB(1));
        btnB2.setOnClickListener(v -> updateScoreB(2));
        btnB3.setOnClickListener(v -> updateScoreB(3));

        reset.setOnClickListener(v -> resetScores());
    }

    private void updateScoreA(int points) {
        scoreA += points;
        scoreTeamA.setText(String.valueOf(scoreA));
    }

    private void updateScoreB(int points) {
        scoreB += points;
        scoreTeamB.setText(String.valueOf(scoreB));
    }

    private void resetScores() {
        scoreA = 0;
        scoreB = 0;
        scoreTeamA.setText(String.valueOf(scoreA));
        scoreTeamB.setText(String.valueOf(scoreB));
    }
}