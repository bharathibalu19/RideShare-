package com.example.rideshare;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RequestedRidesListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RideAdapter rideAdapter;
    private List<RideItem> rideList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_requested_rides_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recyclerViewRides);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        rideList = new ArrayList<>();
        // Add three sample data items
        rideList.add(new RideItem(
                "Chennai Central",
                "Egmore Station",
                "2 Persons",
                "₹ 150",
                "Rider A"
        ));
        rideList.add(new RideItem(
                "Guindy Metro",
                "Airport Metro",
                "1 Person",
                "₹ 220",
                "Rider B"
        ));
        rideList.add(new RideItem(
                "T. Nagar",
                "Adyar Depot",
                "3 Persons",
                "₹ 180",
                "Rider C"
        ));

        rideAdapter = new RideAdapter(rideList);
        recyclerView.setAdapter(rideAdapter);
    }

    private static class RideItem {
        String pickupLocation;
        String dropoffLocation;
        String numberOfPersons;
        String estimatedFare;
        String riderName;

        public RideItem(String pickupLocation, String dropoffLocation, String numberOfPersons, String estimatedFare, String riderName) {
            this.pickupLocation = pickupLocation;
            this.dropoffLocation = dropoffLocation;
            this.numberOfPersons = numberOfPersons;
            this.estimatedFare = estimatedFare;
            this.riderName = riderName;
        }
    }

    private static class RideAdapter extends RecyclerView.Adapter<RideAdapter.RideViewHolder> {

        private List<RideItem> rideList;

        public RideAdapter(List<RideItem> rideList) {
            this.rideList = rideList;
        }

        @NonNull
        @Override
        public RideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View itemView = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_requested_ride, parent, false);
            return new RideViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(@NonNull RideViewHolder holder, int position) {
            RideItem ride = rideList.get(position);
            holder.pickupTextView.setText("From: " + ride.pickupLocation);
            holder.dropoffTextView.setText("To: " + ride.dropoffLocation);
            holder.personsTextView.setText("Persons: " + ride.numberOfPersons);
            holder.fareTextView.setText("Fare: " + ride.estimatedFare);
            holder.riderNameTextView.setText("Rider: " + ride.riderName);

            holder.approveButton.setOnClickListener(v -> {
                // Implement your approve logic here
                Toast.makeText(v.getContext(), "Ride Approved for " + ride.riderName, Toast.LENGTH_SHORT).show();

                // Create an Intent to start the next activity
                Intent intent = new Intent(v.getContext(), SplitFareActivity.class);

                // You can pass data to the next activity if needed
                intent.putExtra("riderName", ride.riderName); // Example of passing data

                v.getContext().startActivity(intent);

                // You might want to remove the item from the list and update the UI
                int adapterPosition = holder.getAdapterPosition();
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    rideList.remove(adapterPosition);
                    notifyItemRemoved(adapterPosition);
                }
            });

            holder.cancelButton.setOnClickListener(v -> {
                // Implement your cancel logic here
                Toast.makeText(v.getContext(), "Ride Cancelled for " + ride.riderName, Toast.LENGTH_SHORT).show();
                // You might want to remove the item from the list and update the UI
                int adapterPosition = holder.getAdapterPosition();
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    rideList.remove(adapterPosition);
                    notifyItemRemoved(adapterPosition);
                }
            });
        }

        @Override
        public int getItemCount() {
            return rideList.size();
        }

        public static class RideViewHolder extends RecyclerView.ViewHolder {
            public TextView pickupTextView;
            public TextView dropoffTextView;
            public TextView personsTextView;
            public TextView fareTextView;
            public TextView riderNameTextView;
            public CardView rideCardView;
            public Button approveButton;
            public Button cancelButton;

            public RideViewHolder(@NonNull View itemView) {
                super(itemView);
                pickupTextView = itemView.findViewById(R.id.textViewPickup);
                dropoffTextView = itemView.findViewById(R.id.textViewDropoff);
                personsTextView = itemView.findViewById(R.id.textViewPersons);
                fareTextView = itemView.findViewById(R.id.textViewFare);
                riderNameTextView = itemView.findViewById(R.id.textViewRiderName);
                rideCardView = itemView.findViewById(R.id.cardViewRide);
                approveButton = itemView.findViewById(R.id.buttonApprove);
                cancelButton = itemView.findViewById(R.id.buttonCancel);
            }
        }
    }
}