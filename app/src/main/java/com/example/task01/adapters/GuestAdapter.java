package com.example.task01.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.Guest;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * GuestAdapter handles the display of wedding guests in RecyclerView
 * Shows guest details, RSVP status, and action buttons
 */
public class GuestAdapter extends RecyclerView.Adapter<GuestAdapter.GuestViewHolder> {

    private List<Guest> guests;
    private GuestClickListener listener;

    public interface GuestClickListener {
        void onGuestClick(Guest guest);
        void onEditClick(Guest guest);
        void onDeleteClick(Guest guest);
        void onRsvpStatusChanged(Guest guest, Guest.RSVPStatus newStatus);
    }

    public GuestAdapter(List<Guest> guests, GuestClickListener listener) {
        this.guests = guests;
        this.listener = listener;
    }

    @NonNull
    @Override
    public GuestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_guest, parent, false);
        return new GuestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GuestViewHolder holder, int position) {
        Guest guest = guests.get(position);
        holder.bind(guest);
    }

    @Override
    public int getItemCount() {
        return guests.size();
    }

    public class GuestViewHolder extends RecyclerView.ViewHolder {
        private TextView tvGuestInitials;
        private TextView tvGuestName;
        private TextView tvGuestEmail;
        private TextView tvRsvpStatus;
        private CardView cardRsvpStatus;
        private ImageButton btnEditGuest;
        private ImageButton btnDeleteGuest;
        private LinearLayout layoutRsvpActions;
        private MaterialButton btnRsvpYes;
        private MaterialButton btnRsvpMaybe;
        private MaterialButton btnRsvpNo;

        public GuestViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvGuestInitials = itemView.findViewById(R.id.tv_guest_initials);
            tvGuestName = itemView.findViewById(R.id.tv_guest_name);
            tvGuestEmail = itemView.findViewById(R.id.tv_guest_email);
            tvRsvpStatus = itemView.findViewById(R.id.tv_rsvp_status);
            cardRsvpStatus = itemView.findViewById(R.id.card_rsvp_status);
            btnEditGuest = itemView.findViewById(R.id.btn_edit_guest);
            btnDeleteGuest = itemView.findViewById(R.id.btn_delete_guest);
            layoutRsvpActions = itemView.findViewById(R.id.layout_rsvp_actions);
            btnRsvpYes = itemView.findViewById(R.id.btn_rsvp_yes);
            btnRsvpMaybe = itemView.findViewById(R.id.btn_rsvp_maybe);
            btnRsvpNo = itemView.findViewById(R.id.btn_rsvp_no);

            setupClickListeners();
        }

        private void setupClickListeners() {
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onGuestClick(guests.get(position));
                }
            });

            btnEditGuest.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEditClick(guests.get(position));
                }
            });

            btnDeleteGuest.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onDeleteClick(guests.get(position));
                }
            });

            btnRsvpYes.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onRsvpStatusChanged(guests.get(position), Guest.RSVPStatus.YES);
                }
            });

            btnRsvpMaybe.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onRsvpStatusChanged(guests.get(position), Guest.RSVPStatus.MAYBE);
                }
            });

            btnRsvpNo.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onRsvpStatusChanged(guests.get(position), Guest.RSVPStatus.NO);
                }
            });
        }

        public void bind(Guest guest) {
            // Set guest data
            tvGuestInitials.setText(guest.getInitials());
            tvGuestName.setText(guest.getName());
            tvGuestEmail.setText(guest.getEmail());
            
            // Set RSVP status
            tvRsvpStatus.setText(guest.getRsvpStatusText());
            updateRsvpStatusAppearance(guest);
            
            // Show/hide RSVP actions based on status
            boolean showActions = guest.getRsvpStatus() == Guest.RSVPStatus.PENDING;
            layoutRsvpActions.setVisibility(showActions ? View.VISIBLE : View.GONE);
            
            // Hide email if empty
            if (guest.getEmail() == null || guest.getEmail().trim().isEmpty()) {
                tvGuestEmail.setVisibility(View.GONE);
            } else {
                tvGuestEmail.setVisibility(View.VISIBLE);
            }
        }

        private void updateRsvpStatusAppearance(Guest guest) {
            int backgroundColor;
            int textColor = ContextCompat.getColor(itemView.getContext(), R.color.text_on_primary);
            
            switch (guest.getRsvpStatus()) {
                case YES:
                    backgroundColor = ContextCompat.getColor(itemView.getContext(), R.color.success);
                    break;
                case NO:
                    backgroundColor = ContextCompat.getColor(itemView.getContext(), R.color.error);
                    break;
                case MAYBE:
                    backgroundColor = ContextCompat.getColor(itemView.getContext(), R.color.warning);
                    textColor = ContextCompat.getColor(itemView.getContext(), R.color.text_primary);
                    break;
                case PENDING:
                default:
                    backgroundColor = ContextCompat.getColor(itemView.getContext(), R.color.text_hint);
                    break;
            }
            
            cardRsvpStatus.setCardBackgroundColor(backgroundColor);
            tvRsvpStatus.setTextColor(textColor);
        }
    }

    public void updateGuests(List<Guest> newGuests) {
        this.guests.clear();
        this.guests.addAll(newGuests);
        notifyDataSetChanged();
    }
}
