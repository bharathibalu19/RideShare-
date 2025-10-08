package com.example.rideshare;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.example.rideshare.CustomerMapActivity;

import java.net.URLEncoder;

public class PaymentActivity extends AppCompatActivity {

    private TextView sourceTextView;
    private TextView destinationTextView;
    private TextView deliveryTimingTextView;
    private TextView amountInINRTextView;
    private String selectedPaymentMethod = "upi"; // Default selection
    private String cardNumber;
    private String expiry;
    private String cvv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);
        sourceTextView = findViewById(R.id.sourceTextView);
        destinationTextView = findViewById(R.id.destinationTextView);
        deliveryTimingTextView = findViewById(R.id.deliveryTimingTextView);
        amountInINRTextView = findViewById(R.id.amountInINRTextView);
        Intent intent = getIntent();
        // Check if there are any extras
        if (intent != null && intent.getExtras() != null) {
            // Retrieve the location and time data
            String source = intent.getStringExtra("fromLocation"); // Assuming you passed 'fromLocation'
            String destination = intent.getStringExtra("toLocation"); // Assuming you passed 'toLocation'
            String time = intent.getStringExtra("time");             // Assuming you passed 'time'

            // Update the TextViews
            if (source != null && !source.isEmpty()) {
                sourceTextView.setText(source);
            } else {
                sourceTextView.setText("Pickup Not Specified");
            }

            if (destination != null && !destination.isEmpty()) {
                destinationTextView.setText(destination);
            } else {
                destinationTextView.setText("Destination Not Specified");
            }

            if (time != null && !time.isEmpty()) {
                deliveryTimingTextView.setText("Expected Arrival: " + time); // Adjust text as needed
            } else {
                deliveryTimingTextView.setText("Arrival Time Not Specified");
            }

            // The amount is currently hardcoded in XML. If it's dynamic, retrieve it here.
            // Example:
            // int amount = intent.getIntExtra("totalAmount", 2500);
            // amountInINRTextView.setText("₹ " + amount);
        } else {
            // Handle the case where no data was passed
            sourceTextView.setText("No Details Available");
            destinationTextView.setText("No Details Available");
            deliveryTimingTextView.setText("");
        }

        // Initialize payment method selection
        setupPaymentMethodSelection();
        CustomerMapActivity.setReq(1);

        // Initialize pay button
        MaterialButton payButton = findViewById(R.id.payButton);
        payButton.setOnClickListener(v -> {
            processPayment();
        });
    }

    private void setupPaymentMethodSelection() {
        // UPI Option
        findViewById(R.id.upiOption).setOnClickListener(v -> {
            selectPaymentMethod("upi");
            showInputDialog("Enter UPI ID", "UPI ID", this::processUPIPayment);
        });

        // Card Option
        findViewById(R.id.cardOption).setOnClickListener(v -> {
            selectPaymentMethod("card");
            showCardDetailsDialog();
        });

        // Net Banking Option

        // Cash on Delivery Option
        findViewById(R.id.codOption).setOnClickListener(v -> {
            selectPaymentMethod("cod");
            confirmCashOnDelivery();
        });
    }

    private void selectPaymentMethod(String method) {
        selectedPaymentMethod = method;
        Toast.makeText(this, "Selected: " + method.toUpperCase(), Toast.LENGTH_SHORT).show();
    }

    private void processPayment() {
        if (selectedPaymentMethod.equals("cod")) {
            navigateToSuccessActivity();
        } else if (selectedPaymentMethod.equals("card") && cardNumber != null && expiry != null && cvv != null) {
            showOtpDialog();
        } else if (!selectedPaymentMethod.equals("cod")) {
            Toast.makeText(this, "Please enter payment details.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showInputDialog(String title, String hint, final OnInputSubmitListener listener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);

        View viewInflated = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        final EditText input = viewInflated.findViewById(R.id.editText);
        input.setHint(hint);

        builder.setView(viewInflated);

        builder.setPositiveButton("Pay", (dialog, which) -> {
            String value = input.getText().toString();
            if (!value.isEmpty()) {
                listener.onSubmit(value);
            } else {
                Toast.makeText(this, "Please enter the required details.", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showCardDetailsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Card Details");

        View viewInflated = LayoutInflater.from(this).inflate(R.layout.dialog_card_details, null);
        final EditText cardNumberInput = viewInflated.findViewById(R.id.editTextCardNumber);
        final EditText expiryInput = viewInflated.findViewById(R.id.editTextExpiry);
        final EditText cvvInput = viewInflated.findViewById(R.id.editTextCVV);

        builder.setView(viewInflated);

        builder.setPositiveButton("Next", (dialog, which) -> {
            cardNumber = cardNumberInput.getText().toString();
            expiry = expiryInput.getText().toString();
            cvv = cvvInput.getText().toString();

            if (!cardNumber.isEmpty() && !expiry.isEmpty() && !cvv.isEmpty()) {
                showOtpDialog();
            } else {
                Toast.makeText(this, "Please enter all card details.", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void showOtpDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter OTP");

        View viewInflated = LayoutInflater.from(this).inflate(R.layout.dialog_input, null);
        final EditText otpInput = viewInflated.findViewById(R.id.editText);
        otpInput.setHint("OTP");

        builder.setView(viewInflated);

        builder.setPositiveButton("Submit OTP", (dialog, which) -> {
            String otp = otpInput.getText().toString();
            if (!otp.isEmpty()) {
                Toast.makeText(this, "Card Payment Successful!", Toast.LENGTH_SHORT).show();
                navigateToSuccessActivity();
            } else {
                Toast.makeText(this, "Please enter the OTP.", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void processUPIPayment(String upiId) {
        Toast.makeText(this, "Processing UPI payment with ID: " + upiId, Toast.LENGTH_SHORT).show();
        navigateToSuccessActivity();
    }

    private void processNetBankingPayment(String bankName) {
        Toast.makeText(this, "Redirecting to " + bankName + " for net banking...", Toast.LENGTH_SHORT).show();
        navigateToSuccessActivity(); // In a real app, you'd redirect to the bank's page
    }

    private void confirmCashOnDelivery() {
        Toast.makeText(this, "Ride confirmed!", Toast.LENGTH_LONG).show();
        navigateToSuccessActivity();
    }

    private void navigateToSuccessActivity() {
        Intent intent = new Intent(PaymentActivity.this, SuccessActivity.class);

        // Pass all the ride details along with payment method
        intent.putExtra("fromLocation", getIntent().getStringExtra("fromLocation"));
        intent.putExtra("toLocation", getIntent().getStringExtra("toLocation"));
        intent.putExtra("time", getIntent().getStringExtra("time"));
        intent.putExtra("paymentMethod", selectedPaymentMethod);
        startActivity(intent);
        finish(); // Optional: close payment activity
    }

    private interface OnInputSubmitListener {
        void onSubmit(String value);
    }
}