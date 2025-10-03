package com.example.task01.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.adapters.VendorAdapter;
import com.example.task01.models.Vendor;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

/**
 * VendorsFragment manages wedding vendors and suppliers
 * Allows couples to organize and contact their wedding service providers
 */
public class VendorsFragment extends Fragment implements VendorAdapter.VendorClickListener {

    private RecyclerView rvVendors;
    private FloatingActionButton fabAddVendor;
    private MaterialButton btnToggleFilter;
    private View cardFilterPanel;
    private ChipGroup chipGroupCategory;
    private TextView tvVendorCount;
    private View layoutEmpty;

    private VendorAdapter vendorAdapter;
    private List<Vendor> allVendors;
    private List<Vendor> filteredVendors;
    private Vendor.VendorCategory currentCategory = Vendor.VendorCategory.ALL;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vendors, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupFilterToggle();
        setupClickListeners();
        loadSampleVendors();
        
        return view;
    }

    private void initViews(View view) {
        rvVendors = view.findViewById(R.id.rv_vendors);
        fabAddVendor = view.findViewById(R.id.fab_add_vendor);
        btnToggleFilter = view.findViewById(R.id.btn_toggle_filter);
        cardFilterPanel = view.findViewById(R.id.card_filter_panel);
        chipGroupCategory = view.findViewById(R.id.chip_group_capacity); // Using capacity group for now
        tvVendorCount = view.findViewById(R.id.tv_active_filters);
        layoutEmpty = view.findViewById(R.id.layout_empty);

        allVendors = new ArrayList<>();
        filteredVendors = new ArrayList<>();
    }

    private void setupRecyclerView() {
        vendorAdapter = new VendorAdapter(filteredVendors, this);
        rvVendors.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvVendors.setAdapter(vendorAdapter);
    }

    private void setupFilterToggle() {
        // Initially hide the filter panel
        cardFilterPanel.setVisibility(View.GONE);
        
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

    private void setupClickListeners() {
        fabAddVendor.setOnClickListener(v -> showAddVendorDialog());
    }

    private void loadSampleVendors() {
        allVendors.clear();
        
        // Sample photographers
        allVendors.add(new Vendor("Sarah Johnson Photography", "📸", "Professional wedding photographer with 10+ years experience", 
                Vendor.VendorCategory.PHOTOGRAPHER, "$2,500", "sarah@photography.com", "+1-555-0101", 
                4.9f, "Specializes in romantic outdoor weddings", Vendor.VendorStatus.CONTACTED));
        
        allVendors.add(new Vendor("Michael Chen Studios", "📷", "Award-winning wedding photography and videography", 
                Vendor.VendorCategory.PHOTOGRAPHER, "$3,200", "mike@chenstudios.com", "+1-555-0102", 
                4.8f, "Cinematic style, destination weddings", Vendor.VendorStatus.BOOKED));

        // Sample caterers
        allVendors.add(new Vendor("Elegant Eats Catering", "🍽️", "Full-service wedding catering with custom menus", 
                Vendor.VendorCategory.CATERER, "$85/person", "info@eleganteats.com", "+1-555-0201", 
                4.7f, "Farm-to-table cuisine, dietary accommodations", Vendor.VendorStatus.QUOTE_REQUESTED));
        
        allVendors.add(new Vendor("Bella Vista Catering", "🥂", "Luxury catering for intimate and grand celebrations", 
                Vendor.VendorCategory.CATERER, "$120/person", "events@bellavista.com", "+1-555-0202", 
                4.9f, "Italian cuisine specialist", Vendor.VendorStatus.CONTACTED));

        // Sample florists
        allVendors.add(new Vendor("Garden Dreams Florist", "🌸", "Beautiful bridal bouquets and ceremony arrangements", 
                Vendor.VendorCategory.FLORIST, "$800", "orders@gardendreams.com", "+1-555-0301", 
                4.6f, "Seasonal flowers, eco-friendly options", Vendor.VendorStatus.PENDING));
        
        allVendors.add(new Vendor("Petals & Blooms", "🌹", "Creative floral designs for modern weddings", 
                Vendor.VendorCategory.FLORIST, "$1,200", "hello@petalsblooms.com", "+1-555-0302", 
                4.8f, "Contemporary arrangements, silk options", Vendor.VendorStatus.BOOKED));

        // Sample musicians
        allVendors.add(new Vendor("Harmony Wedding Band", "🎵", "Live music for ceremony and reception", 
                Vendor.VendorCategory.MUSICIAN, "$1,800", "bookings@harmonywedding.com", "+1-555-0401", 
                4.7f, "Jazz, pop, classical repertoire", Vendor.VendorStatus.CONTACTED));

        // Sample decorators
        allVendors.add(new Vendor("Dream Decor Events", "✨", "Complete wedding decoration and styling", 
                Vendor.VendorCategory.DECORATOR, "$2,000", "design@dreamdecor.com", "+1-555-0501", 
                4.9f, "Rustic, modern, vintage themes", Vendor.VendorStatus.QUOTE_REQUESTED));

        filterVendorsByCategory(0); // Show all initially
    }

    private void filterVendorsByCategory(int tabPosition) {
        filteredVendors.clear();
        
        switch (tabPosition) {
            case 0: // All
                currentCategory = Vendor.VendorCategory.ALL;
                filteredVendors.addAll(allVendors);
                break;
            case 1: // Photographer
                currentCategory = Vendor.VendorCategory.PHOTOGRAPHER;
                for (Vendor vendor : allVendors) {
                    if (vendor.getCategory() == Vendor.VendorCategory.PHOTOGRAPHER) {
                        filteredVendors.add(vendor);
                    }
                }
                break;
            case 2: // Caterer
                currentCategory = Vendor.VendorCategory.CATERER;
                for (Vendor vendor : allVendors) {
                    if (vendor.getCategory() == Vendor.VendorCategory.CATERER) {
                        filteredVendors.add(vendor);
                    }
                }
                break;
            case 3: // Florist
                currentCategory = Vendor.VendorCategory.FLORIST;
                for (Vendor vendor : allVendors) {
                    if (vendor.getCategory() == Vendor.VendorCategory.FLORIST) {
                        filteredVendors.add(vendor);
                    }
                }
                break;
            case 4: // Musician
                currentCategory = Vendor.VendorCategory.MUSICIAN;
                for (Vendor vendor : allVendors) {
                    if (vendor.getCategory() == Vendor.VendorCategory.MUSICIAN) {
                        filteredVendors.add(vendor);
                    }
                }
                break;
            case 5: // Decorator
                currentCategory = Vendor.VendorCategory.DECORATOR;
                for (Vendor vendor : allVendors) {
                    if (vendor.getCategory() == Vendor.VendorCategory.DECORATOR) {
                        filteredVendors.add(vendor);
                    }
                }
                break;
        }
        
        updateUI();
    }

    private void updateUI() {
        if (tvVendorCount != null) {
            tvVendorCount.setText(filteredVendors.size() + " vendors");
        }
        
        boolean isEmpty = filteredVendors.isEmpty();
        if (layoutEmpty != null) {
            layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        }
        if (rvVendors != null) {
            rvVendors.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        }
        
        if (vendorAdapter != null) {
            vendorAdapter.notifyDataSetChanged();
        }
    }

    private void showAddVendorDialog() {
        Toast.makeText(requireContext(), "Add vendor feature coming soon!", Toast.LENGTH_SHORT).show();
    }

    // VendorAdapter.VendorClickListener implementation
    @Override
    public void onVendorClick(Vendor vendor) {
        showVendorDetailsDialog(vendor);
    }

    @Override
    public void onCallVendor(Vendor vendor) {
        Intent callIntent = new Intent(Intent.ACTION_DIAL);
        callIntent.setData(Uri.parse("tel:" + vendor.getPhone()));
        startActivity(callIntent);
    }

    @Override
    public void onEmailVendor(Vendor vendor) {
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:" + vendor.getEmail()));
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Wedding Inquiry - " + vendor.getName());
        startActivity(Intent.createChooser(emailIntent, "Send Email"));
    }

    @Override
    public void onBookVendor(Vendor vendor) {
        vendor.setStatus(Vendor.VendorStatus.BOOKED);
        vendorAdapter.notifyDataSetChanged();
        Toast.makeText(requireContext(), vendor.getName() + " has been booked!", Toast.LENGTH_SHORT).show();
    }

    private void showVendorDetailsDialog(Vendor vendor) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(requireContext());
        builder.setTitle(vendor.getName())
                .setMessage(vendor.getDescription() + "\n\n" +
                           "Price: " + vendor.getPrice() + "\n" +
                           "Rating: " + vendor.getRating() + "/5.0\n" +
                           "Specialties: " + vendor.getSpecialties() + "\n" +
                           "Status: " + vendor.getStatus().getDisplayName())
                .setPositiveButton("Contact", (dialog, which) -> onEmailVendor(vendor))
                .setNegativeButton("Close", null)
                .show();
    }
}
