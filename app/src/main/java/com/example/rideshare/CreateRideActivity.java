package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreateRideActivity extends AppCompatActivity {

    private EditText fromLocationEditText;
    private EditText toLocationEditText;
    private EditText timeEditText;
    private EditText numberOfPersonsEditText;
    private Button nextButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_ride);

        // Initialize UI elements
        fromLocationEditText = findViewById(R.id.fromLocationEditText);
        toLocationEditText = findViewById(R.id.toLocationEditText);
        timeEditText = findViewById(R.id.timeEditText);
        numberOfPersonsEditText = findViewById(R.id.numberOfPersonsEditText);
        nextButton = findViewById(R.id.nextButton);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set click listener for the next button
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fromLocation = fromLocationEditText.getText().toString().trim();
                String toLocation = toLocationEditText.getText().toString().trim();
                String time = timeEditText.getText().toString().trim();
                String numberOfPersonsStr = numberOfPersonsEditText.getText().toString().trim();
                int numberOfPersons = 0;

                if (fromLocation.isEmpty()) {
                    Toast.makeText(CreateRideActivity.this, "Please enter the starting location", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (toLocation.isEmpty()) {
                    Toast.makeText(CreateRideActivity.this, "Please enter the destination", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (time.isEmpty()) {
                    Toast.makeText(CreateRideActivity.this, "Please enter the desired time", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (numberOfPersonsStr.isEmpty()) {
                    Toast.makeText(CreateRideActivity.this, "Please enter the number of persons", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    numberOfPersons = Integer.parseInt(numberOfPersonsStr);
                    if (numberOfPersons <= 0) {
                        Toast.makeText(CreateRideActivity.this, "Number of persons must be greater than 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(CreateRideActivity.this, "Invalid number of persons", Toast.LENGTH_SHORT).show();
                    return;
                }

                // You can pass the ride details to the next activity using Intent extras
                Intent intent = new Intent(CreateRideActivity.this, PaymentActivity.class);
                intent.putExtra("fromLocation", fromLocation);
                intent.putExtra("toLocation", toLocation);
                intent.putExtra("time", time);
                intent.putExtra("numberOfPersons", numberOfPersons);
                startActivity(intent);
            }
        });
    }
}