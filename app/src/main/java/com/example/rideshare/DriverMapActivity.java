package com.example.rideshare;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;


public class DriverMapActivity extends FragmentActivity implements OnMapReadyCallback {
    private LinearLayout travelerDetailsContainer;
    private Button acceptButton1;
    private Button acceptButton2;
    private Button acceptButton3;


    private List<CardView> travelerCards = new ArrayList<>();

    private GoogleMap googleMap;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_map);

        // Initialize Map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        // Initialize location provider
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);

        // Button Setup

        travelerDetailsContainer = findViewById(R.id.travelerDetailsContainer);
        acceptButton1 = findViewById(R.id.acceptButton1);
        acceptButton2 = findViewById(R.id.acceptButton2);
        acceptButton3 = findViewById(R.id.acceptButton3);


        // Get references to the CardViews
        travelerCards.add(findViewById(R.id.travelerCard1));
        travelerCards.add(findViewById(R.id.travelerCard2));
        travelerCards.add(findViewById(R.id.travelerCard3));

        // Set click listener for the main Accept Ride button
        acceptButton1.setOnClickListener(v -> {
            // Clear existing cards
            travelerDetailsContainer.removeAllViews();

            // Simulate fetching and displaying details of accepted travelers
            displayAcceptedTravelerDetails();
        });
        acceptButton2.setOnClickListener(v -> {
            // Clear existing cards
            travelerDetailsContainer.removeAllViews();

            // Simulate fetching and displaying details of accepted travelers
            displayAcceptedTravelerDetails();
        });
        acceptButton3.setOnClickListener(v -> {
            // Clear existing cards
            travelerDetailsContainer.removeAllViews();

            // Simulate fetching and displaying details of accepted travelers
            displayAcceptedTravelerDetails();
        });
        for (int i = 0; i < travelerCards.size(); i++) {
            int finalI = i;
            Button rejectButton = travelerCards.get(i).findViewById(R.id.rejectButton1 + i); // Dynamically find reject button
            if (rejectButton != null) {
                rejectButton.setOnClickListener(v -> rejectCard(finalI));
            }
        }

    }

    @Override
    public void onMapReady(@NonNull GoogleMap map) {
        googleMap = map;
        googleMap.getUiSettings().setZoomControlsEnabled(true);

        // Check Location Permission
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
            return;
        }

        googleMap.setMyLocationEnabled(true);
        updateDriverLocation();
    }

    private void updateDriverLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        fusedLocationProviderClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                LatLng driverLocation = new LatLng(location.getLatitude(), location.getLongitude());
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(driverLocation, 15));
                googleMap.addMarker(new MarkerOptions().position(driverLocation).title("Driver Location"));
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                updateDriverLocation();
            }
        }
    }
    private void displayAcceptedTravelerDetails() {
        // In a real scenario, you would fetch the actual accepted traveler objects here
        // For now, we'll create some sample data
        List<AcceptedTraveler> acceptedTravelers = new ArrayList<>();
        acceptedTravelers.add(new AcceptedTraveler("John Doe", "Car: Sedan", "Rating: 4.8"));
        acceptedTravelers.add(new AcceptedTraveler("Jane Smith", "Bike: Scooter", "Rating: 4.5"));

        LayoutInflater inflater = LayoutInflater.from(this);

        for (AcceptedTraveler traveler : acceptedTravelers) {
            View acceptedTravelerView = inflater.inflate(R.layout.item_accepted_traveler, travelerDetailsContainer, false);

            TextView nameTextView = acceptedTravelerView.findViewById(R.id.acceptedTravelerName);
            TextView vehicleTextView = acceptedTravelerView.findViewById(R.id.acceptedTravelerVehicle);
            TextView ratingTextView = acceptedTravelerView.findViewById(R.id.acceptedTravelerRating);
            ImageView profileImageView = acceptedTravelerView.findViewById(R.id.acceptedTravelerProfileImage); // Optional

            nameTextView.setText(traveler.getName());
            vehicleTextView.setText(traveler.getVehicle());
            ratingTextView.setText(traveler.getRating());
            // You would load the actual profile image using a library like Glide or Picasso
            // profileImageView.setImageResource(R.drawable.default_profile);

            travelerDetailsContainer.addView(acceptedTravelerView);
        }
    }

    private void rejectCard(int index) {
        if (index >= 0 && index < travelerCards.size()) {
            CardView cardToRemove = travelerCards.get(index);

            // Optional: Add animation for removal
            cardToRemove.animate()
                    .alpha(0f)
                    .translationY(-cardToRemove.getHeight())
                    .setDuration(300)
                    .setListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            travelerDetailsContainer.removeView(cardToRemove);
                            travelerCards.remove(cardToRemove);
                            // No need to explicitly stack up in LinearLayout, it happens automatically
                        }
                    })
                    .start();
        }
    }
    private static class AcceptedTraveler {
        private String name;
        private String vehicle;
        private String rating;

        public AcceptedTraveler(String name, String vehicle, String rating) {
            this.name = name;
            this.vehicle = vehicle;
            this.rating = rating;
        }

        public String getName() {
            return name;
        }

        public String getVehicle() {
            return vehicle;
        }

        public String getRating() {
            return rating;
        }
    }
}