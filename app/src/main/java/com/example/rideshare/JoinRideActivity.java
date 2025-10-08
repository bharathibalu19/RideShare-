package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class JoinRideActivity extends AppCompatActivity {

    private TextView textViewFirstName, textViewPassengers, textViewDate, textViewTime;
    private TextView textViewCarNo, textViewPickUp, textViewCarType, textViewDropPoint;
    private Button buttonJoinRide;
    private Button buttonJoinRide2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_join_ride);

        // Initialize the Button by finding its ID in the layout
        buttonJoinRide = findViewById(R.id.buttonJoinRide1); // Assuming the ID of the button you want to use is buttonJoinRide1
        buttonJoinRide2 = findViewById(R.id.buttonJoinRide1); // Assuming the ID of the button you want to use is buttonJoinRide1

        // Button Click Listener
        buttonJoinRide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(JoinRideActivity.this, "Join Request Sent!", Toast.LENGTH_SHORT).show();
            }
        });
        buttonJoinRide2.setOnClickListener(new View.OnClickListener( ) {
            @Override
            public void onClick(View v) {
                Toast.makeText(JoinRideActivity.this, "Join Request Sent!", Toast.LENGTH_SHORT).show();

                // Create an Intent to start the next activity
                Intent intent = new Intent(JoinRideActivity.this, PendingActivity.class);

                startActivity(intent);
            }
        });
    }
}