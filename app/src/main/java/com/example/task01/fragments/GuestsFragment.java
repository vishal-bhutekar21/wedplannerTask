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
import com.example.task01.adapters.GuestAdapter;
import com.example.task01.models.Guest;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

/**
 * GuestsFragment handles wedding guest list management
 * Allows adding, editing, and tracking RSVP status of guests
 */
public class GuestsFragment extends Fragment implements GuestAdapter.GuestClickListener {

    private RecyclerView rvGuests;
    private FloatingActionButton fabAddGuest;
    private TextView tvTotalGuests, tvConfirmedGuests, tvPendingGuests, tvDeclinedGuests;
    private Spinner spinnerFilter;
    private MaterialButton btnSendInvites, btnAddFirstGuest;
    private ProgressBar progressBar;
    private View layoutEmpty;

    private GuestAdapter guestAdapter;
    private List<Guest> allGuests;
    private List<Guest> filteredGuests;

    private static final String[] FILTER_OPTIONS = {"All Guests", "Confirmed", "Pending", "Declined"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guests, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupSpinners();
        setupClickListeners();
        loadSampleGuests(); // Load sample data for demo
        
        return view;
    }

    private void initViews(View view) {
        rvGuests = view.findViewById(R.id.rv_guests);
        fabAddGuest = view.findViewById(R.id.fab_add_guest);
        tvTotalGuests = view.findViewById(R.id.tv_total_guests);
        tvConfirmedGuests = view.findViewById(R.id.tv_confirmed_guests);
        tvPendingGuests = view.findViewById(R.id.tv_pending_guests);
        tvDeclinedGuests = view.findViewById(R.id.tv_declined_guests);
        spinnerFilter = view.findViewById(R.id.spinner_filter);
        btnSendInvites = view.findViewById(R.id.btn_send_invites);
        btnAddFirstGuest = view.findViewById(R.id.btn_add_first_guest);
        progressBar = view.findViewById(R.id.progress_bar);
        layoutEmpty = view.findViewById(R.id.layout_empty);

        allGuests = new ArrayList<>();
        filteredGuests = new ArrayList<>();
    }

    private void setupRecyclerView() {
        guestAdapter = new GuestAdapter(filteredGuests, this);
        rvGuests.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvGuests.setAdapter(guestAdapter);
    }

    private void setupSpinners() {
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(
                requireContext(), 
                android.R.layout.simple_spinner_item, 
                FILTER_OPTIONS
        );
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(filterAdapter);
        
        spinnerFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterGuests(position);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupClickListeners() {
        fabAddGuest.setOnClickListener(v -> showAddGuestDialog());
        btnAddFirstGuest.setOnClickListener(v -> showAddGuestDialog());
        btnSendInvites.setOnClickListener(v -> sendInvitations());
    }

    private void loadSampleGuests() {
        // Add sample guests for demo
        allGuests.add(new Guest("John Doe", "john.doe@email.com", Guest.RSVPStatus.PENDING));
        allGuests.add(new Guest("Jane Smith", "jane.smith@email.com", Guest.RSVPStatus.YES));
        allGuests.add(new Guest("Bob Johnson", "bob.johnson@email.com", Guest.RSVPStatus.YES));
        allGuests.add(new Guest("Alice Brown", "alice.brown@email.com", Guest.RSVPStatus.MAYBE));
        allGuests.add(new Guest("Charlie Wilson", "charlie.wilson@email.com", Guest.RSVPStatus.NO));
        allGuests.add(new Guest("Diana Davis", "diana.davis@email.com", Guest.RSVPStatus.PENDING));
        
        filterGuests(0); // Show all guests
        updateGuestSummary();
    }

    private void filterGuests(int filterType) {
        filteredGuests.clear();
        
        switch (filterType) {
            case 0: // All Guests
                filteredGuests.addAll(allGuests);
                break;
            case 1: // Confirmed
                for (Guest guest : allGuests) {
                    if (guest.getRsvpStatus() == Guest.RSVPStatus.YES) {
                        filteredGuests.add(guest);
                    }
                }
                break;
            case 2: // Pending
                for (Guest guest : allGuests) {
                    if (guest.getRsvpStatus() == Guest.RSVPStatus.PENDING) {
                        filteredGuests.add(guest);
                    }
                }
                break;
            case 3: // Declined
                for (Guest guest : allGuests) {
                    if (guest.getRsvpStatus() == Guest.RSVPStatus.NO) {
                        filteredGuests.add(guest);
                    }
                }
                break;
        }
        
        guestAdapter.notifyDataSetChanged();
        updateEmptyState();
    }

    private void showAddGuestDialog() {
        showGuestDialog(null);
    }

    private void showGuestDialog(Guest existingGuest) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_add_guest, null);
        
        TextInputEditText etName = dialogView.findViewById(R.id.et_guest_name);
        TextInputEditText etEmail = dialogView.findViewById(R.id.et_guest_email);
        Spinner spinnerRsvp = dialogView.findViewById(R.id.spinner_rsvp_status);
        
        // Setup RSVP spinner
        String[] rsvpOptions = {"Pending", "Yes", "Maybe", "No"};
        ArrayAdapter<String> rsvpAdapter = new ArrayAdapter<>(requireContext(), 
                android.R.layout.simple_spinner_item, rsvpOptions);
        rsvpAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRsvp.setAdapter(rsvpAdapter);
        
        if (existingGuest != null) {
            etName.setText(existingGuest.getName());
            etEmail.setText(existingGuest.getEmail());
            spinnerRsvp.setSelection(existingGuest.getRsvpStatus().ordinal());
        }
        
        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(existingGuest == null ? "Add Guest" : "Edit Guest")
                .setView(dialogView)
                .setPositiveButton("Save", (d, which) -> {
                    String name = etName.getText().toString().trim();
                    String email = etEmail.getText().toString().trim();
                    int rsvpIndex = spinnerRsvp.getSelectedItemPosition();
                    
                    if (name.isEmpty()) {
                        Toast.makeText(requireContext(), "Please enter guest name", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    if (email.isEmpty()) {
                        Toast.makeText(requireContext(), "Please enter guest email", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    Guest.RSVPStatus rsvpStatus = Guest.RSVPStatus.values()[rsvpIndex];
                    
                    if (existingGuest == null) {
                        addGuest(name, email, rsvpStatus);
                    } else {
                        existingGuest.setName(name);
                        existingGuest.setEmail(email);
                        existingGuest.setRsvpStatus(rsvpStatus);
                        updateGuest(existingGuest);
                    }
                })
                .setNegativeButton("Cancel", null)
                .create();
        
        dialog.show();
    }

    private void addGuest(String name, String email, Guest.RSVPStatus rsvpStatus) {
        Guest newGuest = new Guest(name, email, rsvpStatus);
        allGuests.add(newGuest);
        
        Toast.makeText(requireContext(), "Guest added successfully", Toast.LENGTH_SHORT).show();
        filterGuests(spinnerFilter.getSelectedItemPosition());
        updateGuestSummary();
    }

    private void updateGuest(Guest guest) {
        Toast.makeText(requireContext(), "Guest updated successfully", Toast.LENGTH_SHORT).show();
        filterGuests(spinnerFilter.getSelectedItemPosition());
        updateGuestSummary();
    }

    private void deleteGuest(Guest guest) {
        allGuests.remove(guest);
        Toast.makeText(requireContext(), "Guest removed", Toast.LENGTH_SHORT).show();
        filterGuests(spinnerFilter.getSelectedItemPosition());
        updateGuestSummary();
    }

    private void updateGuestSummary() {
        int total = allGuests.size();
        int confirmed = 0;
        int pending = 0;
        int declined = 0;
        
        for (Guest guest : allGuests) {
            switch (guest.getRsvpStatus()) {
                case YES:
                    confirmed++;
                    break;
                case PENDING:
                    pending++;
                    break;
                case NO:
                    declined++;
                    break;
                case MAYBE:
                    pending++; // Count maybe as pending for summary
                    break;
            }
        }
        
        tvTotalGuests.setText(String.valueOf(total));
        tvConfirmedGuests.setText(String.valueOf(confirmed));
        tvPendingGuests.setText(String.valueOf(pending));
        tvDeclinedGuests.setText(String.valueOf(declined));
    }

    private void updateEmptyState() {
        boolean isEmpty = filteredGuests.isEmpty();
        layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvGuests.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }

    private void sendInvitations() {
        int pendingCount = 0;
        for (Guest guest : allGuests) {
            if (guest.getRsvpStatus() == Guest.RSVPStatus.PENDING) {
                pendingCount++;
            }
        }
        
        if (pendingCount == 0) {
            Toast.makeText(requireContext(), "No pending invitations to send", Toast.LENGTH_SHORT).show();
            return;
        }
        
        final int finalPendingCount = pendingCount; // Make it effectively final
        
        new AlertDialog.Builder(requireContext())
                .setTitle("Send Invitations")
                .setMessage("Send wedding invitations to " + finalPendingCount + " guests?")
                .setPositiveButton("Send", (dialog, which) -> {
                    Toast.makeText(requireContext(), "Invitations sent to " + finalPendingCount + " guests!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // GuestAdapter.GuestClickListener implementation
    @Override
    public void onGuestClick(Guest guest) {
        showGuestDialog(guest);
    }

    @Override
    public void onEditClick(Guest guest) {
        showGuestDialog(guest);
    }

    @Override
    public void onDeleteClick(Guest guest) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Remove Guest")
                .setMessage("Are you sure you want to remove " + guest.getName() + " from the guest list?")
                .setPositiveButton("Remove", (dialog, which) -> deleteGuest(guest))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onRsvpStatusChanged(Guest guest, Guest.RSVPStatus newStatus) {
        guest.setRsvpStatus(newStatus);
        updateGuest(guest);
    }
}
