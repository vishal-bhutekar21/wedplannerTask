package com.example.task01.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.Venue;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * VenueAdapter handles the display of wedding venues in RecyclerView
 * Shows venue details, images, pricing, and action buttons
 */
public class VenueAdapter extends RecyclerView.Adapter<VenueAdapter.VenueViewHolder> {

    private List<Venue> venues;
    private VenueClickListener listener;

    public interface VenueClickListener {
        void onVenueClick(Venue venue);
        void onViewDetailsClick(Venue venue);
        void onContactVenueClick(Venue venue);
    }

    public VenueAdapter(List<Venue> venues, VenueClickListener listener) {
        this.venues = venues;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VenueViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_venue, parent, false);
        return new VenueViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VenueViewHolder holder, int position) {
        Venue venue = venues.get(position);
        holder.bind(venue);
    }

    @Override
    public int getItemCount() {
        return venues.size();
    }

    public class VenueViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivVenueImage;
        private TextView tvVenueName;
        private TextView tvVenueLocation;
        private TextView tvVenueDescription;
        private TextView tvPriceRange;
        private TextView tvCapacity;
        private TextView tvRating;
        private MaterialButton btnViewDetails;
        private MaterialButton btnContactVenue;

        public VenueViewHolder(@NonNull View itemView) {
            super(itemView);
            
            ivVenueImage = itemView.findViewById(R.id.iv_venue_image);
            tvVenueName = itemView.findViewById(R.id.tv_venue_name);
            tvVenueLocation = itemView.findViewById(R.id.tv_venue_location);
            tvVenueDescription = itemView.findViewById(R.id.tv_venue_description);
            tvPriceRange = itemView.findViewById(R.id.tv_price_range);
            tvCapacity = itemView.findViewById(R.id.tv_capacity);
            tvRating = itemView.findViewById(R.id.tv_rating);
            btnViewDetails = itemView.findViewById(R.id.btn_view_details);
            btnContactVenue = itemView.findViewById(R.id.btn_contact_venue);

            setupClickListeners();
        }

        private void setupClickListeners() {
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onVenueClick(venues.get(position));
                }
            });

            btnViewDetails.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onViewDetailsClick(venues.get(position));
                }
            });

            btnContactVenue.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onContactVenueClick(venues.get(position));
                }
            });
        }

        public void bind(Venue venue) {
            // Set venue data
            tvVenueName.setText(venue.getName());
            tvVenueLocation.setText(venue.getLocation());
            tvVenueDescription.setText(venue.getDescription());
            
            // Format and set price range
            String priceRange = String.format("$%,d - $%,d", venue.getPriceMin(), venue.getPriceMax());
            tvPriceRange.setText(priceRange);
            
            // Set capacity
            tvCapacity.setText(venue.getCapacity() + " guests");
            
            // Set rating
            tvRating.setText(String.valueOf(venue.getRating()));
            
            // Set venue image (using default for now, in real app would load from URL/resource)
            ivVenueImage.setImageResource(getVenueImageResource(venue));
            
            // Hide description if empty
            if (venue.getDescription() == null || venue.getDescription().trim().isEmpty()) {
                tvVenueDescription.setVisibility(View.GONE);
            } else {
                tvVenueDescription.setVisibility(View.VISIBLE);
            }
        }

        private int getVenueImageResource(Venue venue) {
            // In a real app, this would load images from URLs or specific resources
            // For demo purposes, we'll use different default images based on venue name
            String venueName = venue.getName().toLowerCase();
            
            if (venueName.contains("ballroom") || venueName.contains("grand")) {
                return android.R.drawable.ic_menu_gallery;
            } else if (venueName.contains("garden") || venueName.contains("outdoor")) {
                return android.R.drawable.ic_menu_mapmode;
            } else if (venueName.contains("beach") || venueName.contains("resort")) {
                return android.R.drawable.ic_menu_compass;
            } else if (venueName.contains("mansion") || venueName.contains("historic")) {
                return android.R.drawable.ic_menu_camera;
            } else if (venueName.contains("loft") || venueName.contains("modern")) {
                return android.R.drawable.ic_menu_view;
            } else {
                return android.R.drawable.ic_menu_gallery;
            }
        }
    }

    public void updateVenues(List<Venue> newVenues) {
        this.venues.clear();
        this.venues.addAll(newVenues);
        notifyDataSetChanged();
    }
}
