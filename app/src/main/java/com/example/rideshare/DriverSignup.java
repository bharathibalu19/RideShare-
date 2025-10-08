package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DriverSignup extends AppCompatActivity {
    private EditText name, email, password;
    private Button registerButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_signup);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        registerButton = findViewById(R.id.register);
        dbHelper = new DatabaseHelper(this);

        registerButton.setOnClickListener(v -> {
            String userName = name.getText().toString();
            String userEmail = email.getText().toString();
            String userPass = password.getText().toString();

            if (dbHelper.registerUser(userName, userEmail, userPass, "Driver")) {
                startActivity(new Intent(DriverSignup.this, DriverLogin.class));
                finish();
            } else {
                Toast.makeText(DriverSignup.this, "Error registering user", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
