package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DriverLogin extends AppCompatActivity {
    private EditText email, password;
    private Button loginButton, signupButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.login);
        signupButton = findViewById(R.id.signup);
        dbHelper = new DatabaseHelper(this);

        loginButton.setOnClickListener(v -> {
            String userEmail = email.getText().toString();
            String userPass = password.getText().toString();

            if (dbHelper.validateUser(userEmail, userPass, "Driver")) {
                startActivity(new Intent(DriverLogin.this, DriverMapActivity.class));
                finish();
            } else {
                Toast.makeText(DriverLogin.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        signupButton.setOnClickListener(v -> startActivity(new Intent(DriverLogin.this, DriverSignup.class)));
    }
}
