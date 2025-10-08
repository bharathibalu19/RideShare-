package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SplitFareActivity extends AppCompatActivity {

    private TextView riderNameDisplay;
    private TextView totalFareDisplay;
    private TextView splitAmountDisplay;
    private Button payNowButton;
    private Button payLaterButton;
    private Button viewRideDetailsButton;

    // Replace with actual fare calculation logic
    private double totalFare = 150.0;
    private int numberOfPassengers = 2; // Assuming you and the other rider

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_split_fare);

        riderNameDisplay = findViewById(R.id.riderNameDisplay);
        totalFareDisplay = findViewById(R.id.totalFareDisplay);
        splitAmountDisplay = findViewById(R.id.splitAmountDisplay);
        payNowButton = findViewById(R.id.payNowButton);
        payLaterButton = findViewById(R.id.payLaterButton);
        viewRideDetailsButton = findViewById(R.id.viewRideDetailsButton);

        // Get data passed from the previous activity
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("riderName")) {
            String riderName = intent.getStringExtra("riderName");
            riderNameDisplay.setText(riderName);
        }

        // Calculate split fare
        double splitFare = totalFare / numberOfPassengers;

        totalFareDisplay.setText(String.format("₹ %.2f", totalFare));
        splitAmountDisplay.setText(String.format("₹ %.2f", splitFare));

        payNowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement your payment gateway integration here
                Toast.makeText(SplitFareActivity.this, "Proceeding to Payment...", Toast.LENGTH_SHORT).show();
                // You would likely start another activity for payment processing
            }
        });

        payLaterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement logic for paying later (e.g., update ride status)
                Toast.makeText(SplitFareActivity.this, "Payment marked for later.", Toast.LENGTH_SHORT).show();
                // You might navigate back to the home screen or a ride details screen
            }
        });

        viewRideDetailsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to an activity showing full ride details
                Intent rideDetailsIntent = new Intent(SplitFareActivity.this, RideDetailsActivity.class);
                // Pass any relevant ride information
                startActivity(rideDetailsIntent);
            }
        });
    }
}