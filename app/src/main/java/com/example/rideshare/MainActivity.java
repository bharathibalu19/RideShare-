package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button driverButton, customerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        driverButton = findViewById(R.id.driver);
        customerButton = findViewById(R.id.customer);

        driverButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, DriverLogin.class)));
        customerButton.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CustomerLogin.class)));

    }
}
