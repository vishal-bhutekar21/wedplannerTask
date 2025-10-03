package com.example.task01.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.DashboardQuickAction;

import java.util.List;

/**
 * DashboardQuickActionAdapter displays quick action cards on the dashboard
 * Shows interactive tiles for common wedding planning actions
 */
public class DashboardQuickActionAdapter extends RecyclerView.Adapter<DashboardQuickActionAdapter.QuickActionViewHolder> {

    private List<DashboardQuickAction> quickActions;
    private OnQuickActionClickListener listener;

    public interface OnQuickActionClickListener {
        void onQuickActionClick(DashboardQuickAction action);
    }

    public DashboardQuickActionAdapter(List<DashboardQuickAction> quickActions, OnQuickActionClickListener listener) {
        this.quickActions = quickActions;
        this.listener = listener;
    }

    @NonNull
    @Override
    public QuickActionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_dashboard_quick_action, parent, false);
        return new QuickActionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuickActionViewHolder holder, int position) {
        DashboardQuickAction action = quickActions.get(position);
        holder.bind(action);
    }

    @Override
    public int getItemCount() {
        return quickActions.size();
    }

    public class QuickActionViewHolder extends RecyclerView.ViewHolder {
        private CardView cardAction;
        private TextView tvIcon;
        private TextView tvTitle;
        private TextView tvDescription;
        private TextView tvNotificationBadge;

        public QuickActionViewHolder(@NonNull View itemView) {
            super(itemView);
            
            cardAction = itemView.findViewById(R.id.card_action);
            tvIcon = itemView.findViewById(R.id.tv_icon);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvNotificationBadge = itemView.findViewById(R.id.tv_notification_badge);

            cardAction.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    DashboardQuickAction action = quickActions.get(position);
                    if (action.isEnabled()) {
                        listener.onQuickActionClick(action);
                    }
                }
            });
        }

        public void bind(DashboardQuickAction action) {
            tvIcon.setText(action.getIcon());
            tvTitle.setText(action.getTitle());
            tvDescription.setText(action.getDescription());
            
            // Set card appearance based on enabled state
            cardAction.setAlpha(action.isEnabled() ? 1.0f : 0.6f);
            cardAction.setClickable(action.isEnabled());
            
            // Set action color
            try {
                int color = Color.parseColor(action.getActionColor());
                tvIcon.setTextColor(color);
                tvTitle.setTextColor(action.isEnabled() ? 
                    ContextCompat.getColor(itemView.getContext(), R.color.text_primary_light) : 
                    ContextCompat.getColor(itemView.getContext(), R.color.text_hint_light));
            } catch (IllegalArgumentException e) {
                // Fallback to default colors
                tvIcon.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
            }
            
            // Handle notification badge
            if (action.hasNotifications()) {
                tvNotificationBadge.setVisibility(View.VISIBLE);
                tvNotificationBadge.setText(action.getFormattedNotificationCount());
            } else {
                tvNotificationBadge.setVisibility(View.GONE);
            }
            
            // Hide description if empty
            if (action.getDescription() == null || action.getDescription().trim().isEmpty()) {
                tvDescription.setVisibility(View.GONE);
            } else {
                tvDescription.setVisibility(View.VISIBLE);
                tvDescription.setTextColor(ContextCompat.getColor(itemView.getContext(), 
                    action.isEnabled() ? R.color.text_secondary_light : R.color.text_hint_light));
            }
        }
    }

    public void updateActions(List<DashboardQuickAction> newActions) {
        this.quickActions.clear();
        this.quickActions.addAll(newActions);
        notifyDataSetChanged();
    }

    public void updateAction(int position, DashboardQuickAction action) {
        if (position >= 0 && position < quickActions.size()) {
            quickActions.set(position, action);
            notifyItemChanged(position);
        }
    }
}
