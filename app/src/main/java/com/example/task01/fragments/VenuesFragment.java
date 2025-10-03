package com.example.task01.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.adapters.VenueAdapter;
import com.example.task01.database.DBHelper;
import com.example.task01.models.Venue;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

/**
 * VenuesFragment displays wedding venues with filtering capabilities
 * Shows venue details, pricing, and capacity information
 */
public class VenuesFragment extends Fragment implements VenueAdapter.VenueClickListener {

    private RecyclerView rvVenues;
    private MaterialButton btnToggleFilter;
    private View cardFilterPanel;
    private ChipGroup chipGroupPrice, chipGroupCapacity;
    private MaterialButton btnClearFilters, btnApplyFilters;
    private ProgressBar progressBar;
    private View layoutEmpty;

    private VenueAdapter venueAdapter;
    private List<Venue> allVenues;
    private List<Venue> filteredVenues;
    private DBHelper dbHelper;

    private static final String[] CAPACITY_OPTIONS = {
            "Any Capacity", 
            "Small (Up to 100)", 
            "Medium (100-300)", 
            "Large (300+)"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_venues, container, false);
        
        initViews(view);
        initDatabase();
        setupRecyclerView();
        setupFilterToggle();
        setupClickListeners();
        loadVenues();
        
        return view;
    }

    private void initViews(View view) {
        rvVenues = view.findViewById(R.id.rv_venues);
        btnToggleFilter = view.findViewById(R.id.btn_toggle_filter);
        cardFilterPanel = view.findViewById(R.id.card_filter_panel);
        chipGroupPrice = view.findViewById(R.id.chip_group_price);
        chipGroupCapacity = view.findViewById(R.id.chip_group_capacity);
        btnClearFilters = view.findViewById(R.id.btn_clear_filters);
        btnApplyFilters = view.findViewById(R.id.btn_apply_filters);
        progressBar = view.findViewById(R.id.progress_bar);
        layoutEmpty = view.findViewById(R.id.layout_empty);

        allVenues = new ArrayList<>();
        filteredVenues = new ArrayList<>();
    }

    private void initDatabase() {
        dbHelper = new DBHelper(requireContext());
    }

    private void setupRecyclerView() {
        venueAdapter = new VenueAdapter(filteredVenues, this);
        rvVenues.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvVenues.setAdapter(venueAdapter);
    }

    private void setupFilterToggle() {
        // Initially hide the filter panel
        if (cardFilterPanel != null) {
            cardFilterPanel.setVisibility(View.GONE);
        }
        
        if (btnToggleFilter != null) {
            btnToggleFilter.setOnClickListener(v -> {
                if (cardFilterPanel.getVisibility() == View.GONE) {
                    cardFilterPanel.setVisibility(View.VISIBLE);
                    btnToggleFilter.setText("Hide Filter");
                } else {
                    cardFilterPanel.setVisibility(View.GONE);
                    btnToggleFilter.setText("Filter");
                }
            });
        }
    }

    private void setupClickListeners() {
        if (btnApplyFilters != null) {
            btnApplyFilters.setOnClickListener(v -> applyFilters());
        }
        if (btnClearFilters != null) {
            btnClearFilters.setOnClickListener(v -> clearFilters());
        }
    }

    private void loadVenues() {
        showProgress(true);
        
        new Thread(() -> {
            try {
                Thread.sleep(800); // Simulate loading
                
                List<Venue> venues = dbHelper.getAllVenues();
                
                requireActivity().runOnUiThread(() -> {
                    showProgress(false);
                    allVenues.clear();
                    allVenues.addAll(venues);
                    filteredVenues.clear();
                    filteredVenues.addAll(allVenues);
                    venueAdapter.notifyDataSetChanged();
                    updateEmptyState();
                });
                
            } catch (InterruptedException e) {
                requireActivity().runOnUiThread(() -> {
                    showProgress(false);
                    Toast.makeText(requireContext(), "Error loading venues", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void applyFilters() {
        // Get selected price range from chips
        int selectedPriceChip = chipGroupPrice != null ? chipGroupPrice.getCheckedChipId() : -1;
        int selectedCapacityChip = chipGroupCapacity != null ? chipGroupCapacity.getCheckedChipId() : -1;
        
        int minPrice = 0;
        int maxPrice = Integer.MAX_VALUE;
        
        // Apply price filter based on selected chip
        if (selectedPriceChip != -1) {
            if (selectedPriceChip == R.id.chip_price_budget) {
                maxPrice = 5000;
            } else if (selectedPriceChip == R.id.chip_price_mid) {
                minPrice = 5000;
                maxPrice = 15000;
            } else if (selectedPriceChip == R.id.chip_price_luxury) {
                minPrice = 15000;
            }
        }

        filteredVenues.clear();

        for (Venue venue : allVenues) {
            boolean passesFilter = true;

            // Price filter
            if (venue.getPriceMax() < minPrice || venue.getPriceMin() > maxPrice) {
                passesFilter = false;
            }

            // Capacity filter based on selected chip
            if (passesFilter && selectedCapacityChip != -1) {
                if (selectedCapacityChip == R.id.chip_capacity_small) {
                    if (venue.getCapacity() >= 50) {
                        passesFilter = false;
                    }
                } else if (selectedCapacityChip == R.id.chip_capacity_medium) {
                    if (venue.getCapacity() < 50 || venue.getCapacity() > 150) {
                        passesFilter = false;
                    }
                } else if (selectedCapacityChip == R.id.chip_capacity_large) {
                    if (venue.getCapacity() <= 150) {
                        passesFilter = false;
                    }
                }
            }

            if (passesFilter) {
                filteredVenues.add(venue);
            }
        }

        venueAdapter.notifyDataSetChanged();
        updateEmptyState();

        Toast.makeText(requireContext(), 
                filteredVenues.size() + " venues found", 
                Toast.LENGTH_SHORT).show();
    }

    private void clearFilters() {
        // Clear chip selections
        if (chipGroupPrice != null) {
            chipGroupPrice.check(R.id.chip_price_all);
        }
        if (chipGroupCapacity != null) {
            chipGroupCapacity.check(R.id.chip_capacity_all);
        }
        
        // Reset to show all venues
        filteredVenues.clear();
        filteredVenues.addAll(allVenues);
        venueAdapter.notifyDataSetChanged();
        updateEmptyState();
        
        // Hide filter panel after clearing
        if (cardFilterPanel != null) {
            cardFilterPanel.setVisibility(View.GONE);
        }
        if (btnToggleFilter != null) {
            btnToggleFilter.setText("Filter");
        }
        
        Toast.makeText(requireContext(), "Filters cleared", Toast.LENGTH_SHORT).show();
    }

    private void updateEmptyState() {
        boolean isEmpty = filteredVenues.isEmpty();
        layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvVenues.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void showProgress(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    // VenueAdapter.VenueClickListener implementation
    @Override
    public void onVenueClick(Venue venue) {
        showVenueDetailsDialog(venue);
    }

    @Override
    public void onViewDetailsClick(Venue venue) {
        showVenueDetailsDialog(venue);
    }

    @Override
    public void onContactVenueClick(Venue venue) {
        showContactDialog(venue);
    }

    private void showVenueDetailsDialog(Venue venue) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_venue_details, null);
        
        TextView tvName = dialogView.findViewById(R.id.tv_venue_name);
        TextView tvLocation = dialogView.findViewById(R.id.tv_venue_location);
        TextView tvDescription = dialogView.findViewById(R.id.tv_venue_description);
        TextView tvPriceRange = dialogView.findViewById(R.id.tv_price_range);
        TextView tvCapacity = dialogView.findViewById(R.id.tv_capacity);
        TextView tvRating = dialogView.findViewById(R.id.tv_rating);

        tvName.setText(venue.getName());
        tvLocation.setText(venue.getLocation());
        tvDescription.setText(venue.getDescription());
        tvPriceRange.setText(String.format("$%,d - $%,d", venue.getPriceMin(), venue.getPriceMax()));
        tvCapacity.setText(venue.getCapacity() + " guests");
        tvRating.setText(String.valueOf(venue.getRating()));

        new AlertDialog.Builder(requireContext())
                .setView(dialogView)
                .setPositiveButton("Contact Venue", (dialog, which) -> showContactDialog(venue))
                .setNegativeButton("Close", null)
                .create()
                .show();
    }

    private void showContactDialog(Venue venue) {
        String message = "Contact " + venue.getName() + " for booking inquiries.\n\n" +
                "Location: " + venue.getLocation() + "\n" +
                "Capacity: " + venue.getCapacity() + " guests\n" +
                "Price Range: $" + String.format("%,d - %,d", venue.getPriceMin(), venue.getPriceMax());

        new AlertDialog.Builder(requireContext())
                .setTitle("Contact Venue")
                .setMessage(message)
                .setPositiveButton("Call", (dialog, which) -> {
                    Toast.makeText(requireContext(), "Calling " + venue.getName() + "...", Toast.LENGTH_SHORT).show();
                })
                .setNeutralButton("Email", (dialog, which) -> {
                    Toast.makeText(requireContext(), "Opening email to " + venue.getName() + "...", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
