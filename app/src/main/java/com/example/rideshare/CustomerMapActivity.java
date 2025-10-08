package com.example.rideshare;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class CustomerMapActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap googleMap;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;    private Button requestRideButton;
    private Button joinRideButton;
    private Button viewRidesButton;
    private static int req = 0;

    public static void setReq(int value) {
        req = value;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_map);

        // Initialize Google Map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);


        joinRideButton = findViewById(R.id.joinRideButton);
        joinRideButton.setOnClickListener(v -> {
            startActivity(new Intent(CustomerMapActivity.this, JoinRideActivity.class));
        });
        // Button Setup
        requestRideButton = findViewById(R.id.requestRideButton);
        requestRideButton.setOnClickListener(v -> {
            Toast.makeText(this, "Ride Requested!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(CustomerMapActivity.this, CreateRideActivity.class));
        });

        viewRidesButton = findViewById(R.id.viewRidesButton);
        viewRidesButton.setOnClickListener(v -> {
            if (req == 1) {
                // Intent to start the activity to view requested rides
                Intent viewRidesIntent = new Intent(CustomerMapActivity.this, RequestedRidesListActivity.class);
                startActivity(viewRidesIntent);
            } else {
                Toast.makeText(this, "No Rides Requested.", Toast.LENGTH_SHORT).show();
            }
        });
        ImageView search = findViewById(R.id.searchRideButton);
        search.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMapActivity.this, JoinRideActivity.class);

                startActivity(intent);
            }
        });

        LinearLayout join = findViewById(R.id.JoinLinearLayout);
        LinearLayout create = findViewById(R.id.CreateLinearLayout);
        LinearLayout view = findViewById(R.id.ViewLinearLayout);
        join.setOnClickListener(new View.OnClickListener() {
                                    public void onClick(View v) {
                                        Intent intent = new Intent(CustomerMapActivity.this, JoinRideActivity.class);

                                        startActivity(intent);
                                    }
                                });
        create.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMapActivity.this, CreateRideActivity.class);

                startActivity(intent);
            }
        });
        view.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(CustomerMapActivity.this, RequestedRidesListActivity.class);

                startActivity(intent);
            }
        });
    }


    @Override
    public void onMapReady(GoogleMap map) {
        googleMap = map;
        // Current location: Pudupakkam, Tamil Nadu, India
        googleMap.getUiSettings().setZoomControlsEnabled(true);

        // Check Location Permission
        if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
            return;
        }

        googleMap.setMyLocationEnabled(true);
        updateDriverLocation();    }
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
}