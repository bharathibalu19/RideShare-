package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PendingActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView waitingTextView;
    private Button goToHomeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pending);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        progressBar = findViewById(R.id.progressBar);
        waitingTextView = findViewById(R.id.waitingTextView);
        goToHomeButton = findViewById(R.id.goToHomeButton);

        // Initially, the progress bar and waiting text are visible, button is gone
        progressBar.setVisibility(View.VISIBLE);
        waitingTextView.setVisibility(View.VISIBLE);
        goToHomeButton.setVisibility(View.GONE);

        // Simulate a waiting period (you would replace this with your actual confirmation logic)
        // For example, you might have a network request here.
        new android.os.Handler().postDelayed(
                () -> {
                    // After the simulated waiting period, hide the progress bar and show the button
                    progressBar.setVisibility(View.GONE);
                    waitingTextView.setVisibility(View.GONE);
                    goToHomeButton.setVisibility(View.VISIBLE);
                },
                3000 // Simulate waiting for 3 seconds
        );

        goToHomeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to your home activity
                Intent intent = new Intent(PendingActivity.this, CustomerMapActivity.class);
                startActivity(intent);
                finish(); // Optional: Close the PendingActivity so the user can't go back
            }
        });
    }
}