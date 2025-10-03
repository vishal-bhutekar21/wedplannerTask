package com.example.task01.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.RecentActivity;

import java.util.List;

/**
 * RecentActivityAdapter displays recent user activities on the dashboard
 * Shows a timeline of recent actions taken in the wedding planner
 */
public class RecentActivityAdapter extends RecyclerView.Adapter<RecentActivityAdapter.ActivityViewHolder> {

    private List<RecentActivity> activities;

    public RecentActivityAdapter(List<RecentActivity> activities) {
        this.activities = activities;
    }

    @NonNull
    @Override
    public ActivityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recent_activity, parent, false);
        return new ActivityViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActivityViewHolder holder, int position) {
        RecentActivity activity = activities.get(position);
        holder.bind(activity, position);
    }

    @Override
    public int getItemCount() {
        return activities.size();
    }

    public class ActivityViewHolder extends RecyclerView.ViewHolder {
        private TextView tvIcon;
        private TextView tvTitle;
        private TextView tvDescription;
        private TextView tvTimeAgo;
        private View activityIndicator;
        private View timelineLine;

        public ActivityViewHolder(@NonNull View itemView) {
            super(itemView);
            
            tvIcon = itemView.findViewById(R.id.tv_activity_icon);
            tvTitle = itemView.findViewById(R.id.tv_activity_title);
            tvDescription = itemView.findViewById(R.id.tv_activity_description);
            tvTimeAgo = itemView.findViewById(R.id.tv_time_ago);
            activityIndicator = itemView.findViewById(R.id.activity_indicator);
            timelineLine = itemView.findViewById(R.id.timeline_line);
        }

        public void bind(RecentActivity activity, int position) {
            tvIcon.setText(activity.getIcon());
            tvTitle.setText(activity.getTitle());
            tvDescription.setText(activity.getDescription());
            tvTimeAgo.setText(activity.getTimeAgo());
            
            // Set activity type color
            try {
                int color = Color.parseColor(activity.getActivityColor());
                activityIndicator.setBackgroundColor(color);
                tvIcon.setTextColor(color);
            } catch (IllegalArgumentException e) {
                // Fallback to default color
                int defaultColor = ContextCompat.getColor(itemView.getContext(), R.color.primary_light);
                activityIndicator.setBackgroundColor(defaultColor);
                tvIcon.setTextColor(defaultColor);
            }
            
            // Handle timeline line visibility (hide for last item)
            timelineLine.setVisibility(position == activities.size() - 1 ? View.INVISIBLE : View.VISIBLE);
            
            // Highlight important activities
            if (activity.isImportant()) {
                tvTitle.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
                tvTitle.setTextSize(15f);
            } else {
                tvTitle.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.text_primary_light));
                tvTitle.setTextSize(14f);
            }
            
            // Style recent activities differently
            if (activity.isRecent()) {
                itemView.setAlpha(1.0f);
                tvTimeAgo.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
            } else {
                itemView.setAlpha(0.8f);
                tvTimeAgo.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.text_hint_light));
            }
            
            // Hide description if empty
            if (activity.getDescription() == null || activity.getDescription().trim().isEmpty()) {
                tvDescription.setVisibility(View.GONE);
            } else {
                tvDescription.setVisibility(View.VISIBLE);
            }
        }
    }

    public void updateActivities(List<RecentActivity> newActivities) {
        this.activities.clear();
        this.activities.addAll(newActivities);
        notifyDataSetChanged();
    }

    public void addActivity(RecentActivity activity) {
        activities.add(0, activity); // Add to top
        notifyItemInserted(0);
    }

    public void clearActivities() {
        activities.clear();
        notifyDataSetChanged();
    }
}
