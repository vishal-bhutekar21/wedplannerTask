package com.example.task01.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.Vendor;

import java.util.List;

/**
 * VendorAdapter displays wedding vendors in a list
 * Shows vendor information with contact and booking options
 */
public class VendorAdapter extends RecyclerView.Adapter<VendorAdapter.VendorViewHolder> {

    private List<Vendor> vendors;
    private VendorClickListener listener;

    public interface VendorClickListener {
        void onVendorClick(Vendor vendor);
        void onCallVendor(Vendor vendor);
        void onEmailVendor(Vendor vendor);
        void onBookVendor(Vendor vendor);
    }

    public VendorAdapter(List<Vendor> vendors, VendorClickListener listener) {
        this.vendors = vendors;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VendorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vendor, parent, false);
        return new VendorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VendorViewHolder holder, int position) {
        Vendor vendor = vendors.get(position);
        holder.bind(vendor);
    }

    @Override
    public int getItemCount() {
        return vendors.size();
    }

    public class VendorViewHolder extends RecyclerView.ViewHolder {
        private CardView cardVendor;
        private TextView tvIcon;
        private TextView tvName;
        private TextView tvCategory;
        private TextView tvDescription;
        private TextView tvPrice;
        private TextView tvSpecialties;
        private TextView tvStatus;
        private RatingBar ratingBar;
        private TextView tvRating;
        private ImageButton btnCall;
        private ImageButton btnEmail;
        private ImageButton btnBook;
        private ImageButton btnFavorite;

        public VendorViewHolder(@NonNull View itemView) {
            super(itemView);
            
            cardVendor = itemView.findViewById(R.id.card_vendor);
            tvIcon = itemView.findViewById(R.id.tv_vendor_icon);
            tvName = itemView.findViewById(R.id.tv_vendor_name);
            tvCategory = itemView.findViewById(R.id.tv_vendor_category);
            tvDescription = itemView.findViewById(R.id.tv_vendor_description);
            tvPrice = itemView.findViewById(R.id.tv_vendor_price);
            tvSpecialties = itemView.findViewById(R.id.tv_vendor_specialties);
            tvStatus = itemView.findViewById(R.id.tv_vendor_status);
            ratingBar = itemView.findViewById(R.id.rating_bar);
            tvRating = itemView.findViewById(R.id.tv_rating);
            btnCall = itemView.findViewById(R.id.btn_call);
            btnEmail = itemView.findViewById(R.id.btn_email);
            btnBook = itemView.findViewById(R.id.btn_book);
            btnFavorite = itemView.findViewById(R.id.btn_favorite);

            setupClickListeners();
        }

        private void setupClickListeners() {
            cardVendor.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onVendorClick(vendors.get(position));
                }
            });

            btnCall.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onCallVendor(vendors.get(position));
                }
            });

            btnEmail.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEmailVendor(vendors.get(position));
                }
            });

            btnBook.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onBookVendor(vendors.get(position));
                }
            });

            btnFavorite.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    Vendor vendor = vendors.get(position);
                    vendor.setFavorite(!vendor.isFavorite());
                    updateFavoriteButton(vendor);
                }
            });
        }

        public void bind(Vendor vendor) {
            tvIcon.setText(vendor.getIcon());
            tvName.setText(vendor.getName());
            tvCategory.setText(vendor.getCategory().getDisplayName());
            tvDescription.setText(vendor.getDescription());
            tvPrice.setText(vendor.getPrice());
            tvSpecialties.setText(vendor.getSpecialties());
            tvStatus.setText(vendor.getStatus().getDisplayName());
            
            // Set rating
            ratingBar.setRating(vendor.getRating());
            tvRating.setText(vendor.getFormattedRating());
            
            // Set status color
            try {
                int statusColor = Color.parseColor(vendor.getStatusColor());
                tvStatus.setTextColor(statusColor);
            } catch (IllegalArgumentException e) {
                tvStatus.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.text_secondary_light));
            }
            
            // Update favorite button
            updateFavoriteButton(vendor);
            
            // Update book button based on status
            updateBookButton(vendor);
            
            // Hide empty fields
            if (vendor.getSpecialties() == null || vendor.getSpecialties().trim().isEmpty()) {
                tvSpecialties.setVisibility(View.GONE);
            } else {
                tvSpecialties.setVisibility(View.VISIBLE);
            }
            
            // Set card appearance based on booking status
            if (vendor.isBooked()) {
                cardVendor.setCardBackgroundColor(ContextCompat.getColor(itemView.getContext(), R.color.elevated_surface_light));
                tvName.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.success));
            } else {
                cardVendor.setCardBackgroundColor(ContextCompat.getColor(itemView.getContext(), R.color.card_background_light));
                tvName.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.text_primary_light));
            }
        }

        private void updateFavoriteButton(Vendor vendor) {
            if (vendor.isFavorite()) {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_on);
                btnFavorite.setColorFilter(ContextCompat.getColor(itemView.getContext(), R.color.warning));
            } else {
                btnFavorite.setImageResource(android.R.drawable.btn_star_big_off);
                btnFavorite.setColorFilter(ContextCompat.getColor(itemView.getContext(), R.color.text_hint_light));
            }
        }

        private void updateBookButton(Vendor vendor) {
            if (vendor.isBooked()) {
                btnBook.setImageResource(android.R.drawable.ic_menu_agenda);
                btnBook.setColorFilter(ContextCompat.getColor(itemView.getContext(), R.color.success));
                btnBook.setEnabled(false);
            } else {
                btnBook.setImageResource(android.R.drawable.ic_menu_add);
                btnBook.setColorFilter(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
                btnBook.setEnabled(true);
            }
        }
    }

    public void updateVendors(List<Vendor> newVendors) {
        this.vendors.clear();
        this.vendors.addAll(newVendors);
        notifyDataSetChanged();
    }

    public void addVendor(Vendor vendor) {
        vendors.add(vendor);
        notifyItemInserted(vendors.size() - 1);
    }

    public void removeVendor(int position) {
        if (position >= 0 && position < vendors.size()) {
            vendors.remove(position);
            notifyItemRemoved(position);
        }
    }
}
