package com.example.rideshare;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.net.URLEncoder;

public class SuccessActivity extends AppCompatActivity {

    private static final String DRIVER_PHONE_NUMBER = "+918148967496"; // Replace with actual driver's number

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        // Get payment details from Intent (if passed)
        String transactionId = getIntent().getStringExtra("TRANSACTION_ID");
        String amountPaid = getIntent().getStringExtra("AMOUNT_PAID");

        // Update UI with transaction details
        TextView tvSuccessMessage = findViewById(R.id.tvSuccessMessage);
        TextView tvTransactionId = findViewById(R.id.tvTransactionId);
        TextView tvAmountPaid = findViewById(R.id.tvAmountPaid);
        Button btnGoHome = findViewById(R.id.btnGoHome);
        Button btnWhatsAppDriver = findViewById(R.id.btnWhatsAppDriver); // New button

        tvSuccessMessage.setText("Payment Successful!");
        tvTransactionId.setText("Transaction ID: " + (transactionId != null ? transactionId : "N/A"));
        tvAmountPaid.setText("Amount Paid: $" + (amountPaid != null ? amountPaid : "0.00"));

        btnGoHome.setOnClickListener(v -> goToHomeActivity());

        // Set OnClickListener for the WhatsApp button
        btnWhatsAppDriver.setOnClickListener(v -> sendWhatsAppNotification());

        // Optionally, you can still send the notification automatically after payment
        // if (getIntent() != null) {
        //     sendWhatsAppNotification();
        // }
    }

    private void sendWhatsAppNotification() {
        // Get the current intent with ride details
        Intent intent = getIntent();
        if (intent == null) {
            Toast.makeText(this, "No ride details available to send via WhatsApp", Toast.LENGTH_SHORT).show();
            return;
        }

        String source = intent.getStringExtra("fromLocation");
        String destination = intent.getStringExtra("toLocation");
        String time = intent.getStringExtra("time");
        String paymentMethod = intent.getStringExtra("paymentMethod");

        // Construct the message
        String message = "New ride request details:\n" +
                "From: " + (source != null ? source : "Not specified") + "\n" +
                "To: " + (destination != null ? destination : "Not specified") + "\n" +
                "Payment Via: " + (paymentMethod != null ? paymentMethod : "Not specified") + "\n" +
                "Time: " + (time != null ? time : "Not specified");

        openWhatsApp(DRIVER_PHONE_NUMBER, message);
    }

    private void openWhatsApp(String phoneNumber, String message) {
        try {
            phoneNumber = phoneNumber.replaceAll("[^+0-9]", "");
            boolean whatsappInstalled = isWhatsAppInstalled();
            Log.d("WhatsAppInstalled", "Is WhatsApp installed: " + whatsappInstalled);

            String url = "https://api.whatsapp.com/send?phone=" + phoneNumber +
                    "&text=" + URLEncoder.encode(message, "UTF-8");

            Intent whatsappIntent = new Intent(Intent.ACTION_VIEW);
            whatsappIntent.setData(Uri.parse(url));
            whatsappIntent.setPackage("com.whatsapp");

            if (whatsappIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(whatsappIntent);
            } else {
                // Fallback to browser (less ideal for pre-filled text)
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error opening WhatsApp", Toast.LENGTH_SHORT).show();
            sendSMSNotification(phoneNumber, message);
        }
    }

    private boolean isWhatsAppInstalled() {
        try {
            getPackageManager().getPackageInfo("com.whatsapp", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            try {
                getPackageManager().getPackageInfo("com.whatsapp.w4b", PackageManager.GET_ACTIVITIES);
                return true;
            } catch (PackageManager.NameNotFoundException e1) {
                return false;
            }
        }
    }

    private void sendSMSNotification(String phoneNumber, String message) {
        try {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("smsto:" + phoneNumber));
            smsIntent.putExtra("sms_body", message);
            startActivity(smsIntent);
        } catch (Exception e) {
            Toast.makeText(this, "Failed to send SMS", Toast.LENGTH_SHORT).show();
        }
    }

    private void goToHomeActivity() {
        startActivity(new Intent(this, CustomerMapActivity.class));
        finish();
    }
}