package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RideDetailsActivity extends AppCompatActivity {

    private TextView pickupDisplay;
    private TextView destinationDisplay;
    private TextView dateTimeDisplay;
    private TextView driverDisplay;
    private TextView vehicleDisplay;
    private TextView fareDisplay;
    private TextView otherRidersDisplay;
    private Button homeButton;

    // Dummy ride data - replace with actual data retrieval
    private String pickupLocation = "123 Main Street, Chennai";
    private String destination = "456 Anna Salai, Chennai";
    private Date rideDateTime = new Date(); // Replace with actual date
    private String driverName = "Person 2";
    private String vehicleDetails = "Hyundai i20 (TN 01 AB 1234)";
    private double totalFare = 150.0;
    private List<String> otherRiders = Arrays.asList("Priya Sharma", "Karthik Reddy");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ride_details);

        pickupDisplay = findViewById(R.id.pickupDisplay);
        destinationDisplay = findViewById(R.id.destinationDisplay);
        dateTimeDisplay = findViewById(R.id.dateTimeDisplay);
        driverDisplay = findViewById(R.id.driverDisplay);
        vehicleDisplay = findViewById(R.id.vehicleDisplay);
        fareDisplay = findViewById(R.id.fareDisplay);
        otherRidersDisplay = findViewById(R.id.otherRidersDisplay);
        homeButton = findViewById(R.id.homeButton);

        // Populate the views with ride details
        pickupDisplay.setText(pickupLocation);
        destinationDisplay.setText(destination);
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM dd, yyyy, hh:mm a", Locale.getDefault());
        dateTimeDisplay.setText(sdf.format(rideDateTime));
        driverDisplay.setText(driverName);
        vehicleDisplay.setText(vehicleDetails);
        fareDisplay.setText(String.format("₹ %.2f", totalFare));
        otherRidersDisplay.setText(String.join(", ", otherRiders));

        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RideDetailsActivity.this, CustomerMapActivity.class);
                startActivity(intent);
                finish(); // Optional: Close RideDetailsActivity
            }
        });

        // You might want to retrieve actual ride data from an Intent or a data source
        // based on how you navigated to this activity.
    }
}