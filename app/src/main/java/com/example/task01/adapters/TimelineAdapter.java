package com.example.task01.adapters;

import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.models.TimelineEvent;

import java.util.List;

/**
 * TimelineAdapter displays wedding day timeline events
 * Shows events in chronological order with interactive controls
 */
public class TimelineAdapter extends RecyclerView.Adapter<TimelineAdapter.TimelineViewHolder> {

    private List<TimelineEvent> events;
    private TimelineEventListener listener;

    public interface TimelineEventListener {
        void onEventClick(TimelineEvent event);
        void onEventEdit(TimelineEvent event);
        void onEventDelete(TimelineEvent event);
        void onEventComplete(TimelineEvent event);
    }

    public TimelineAdapter(List<TimelineEvent> events, TimelineEventListener listener) {
        this.events = events;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TimelineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_timeline_event, parent, false);
        return new TimelineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TimelineViewHolder holder, int position) {
        TimelineEvent event = events.get(position);
        holder.bind(event, position);
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public class TimelineViewHolder extends RecyclerView.ViewHolder {
        private CardView cardEvent;
        private TextView tvTime;
        private TextView tvTitle;
        private TextView tvDescription;
        private TextView tvEventType;
        private TextView tvDuration;
        private TextView tvEventIcon;
        private CheckBox cbCompleted;
        private ImageButton btnEdit;
        private ImageButton btnDelete;
        private View timelineIndicator;
        private View timelineLine;

        public TimelineViewHolder(@NonNull View itemView) {
            super(itemView);
            
            cardEvent = itemView.findViewById(R.id.card_event);
            tvTime = itemView.findViewById(R.id.tv_time);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvEventType = itemView.findViewById(R.id.tv_event_type);
            tvDuration = itemView.findViewById(R.id.tv_duration);
            tvEventIcon = itemView.findViewById(R.id.tv_event_icon);
            cbCompleted = itemView.findViewById(R.id.cb_completed);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
            timelineIndicator = itemView.findViewById(R.id.timeline_indicator);
            timelineLine = itemView.findViewById(R.id.timeline_line);

            setupClickListeners();
        }

        private void setupClickListeners() {
            cardEvent.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEventClick(events.get(position));
                }
            });

            btnEdit.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEventEdit(events.get(position));
                }
            });

            btnDelete.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEventDelete(events.get(position));
                }
            });

            cbCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onEventComplete(events.get(position));
                }
            });
        }

        public void bind(TimelineEvent event, int position) {
            // Set basic event data
            tvTime.setText(event.getTime());
            tvTitle.setText(event.getTitle());
            tvDescription.setText(event.getDescription());
            tvEventType.setText(event.getEventType().getDisplayName());
            tvDuration.setText(event.getFormattedDuration());
            tvEventIcon.setText(event.getEventIcon());
            
            // Set completion status
            cbCompleted.setChecked(event.isCompleted());
            
            // Update UI based on completion status
            updateCompletionUI(event);
            
            // Set event type color
            updateEventTypeColor(event);
            
            // Handle timeline line visibility
            timelineLine.setVisibility(position == events.size() - 1 ? View.INVISIBLE : View.VISIBLE);
            
            // Hide description if empty
            if (event.getDescription() == null || event.getDescription().trim().isEmpty()) {
                tvDescription.setVisibility(View.GONE);
            } else {
                tvDescription.setVisibility(View.VISIBLE);
            }
        }

        private void updateCompletionUI(TimelineEvent event) {
            if (event.isCompleted()) {
                // Completed event styling
                tvTitle.setPaintFlags(tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                tvTime.setAlpha(0.7f);
                tvDescription.setAlpha(0.7f);
                cardEvent.setAlpha(0.8f);
                timelineIndicator.setBackgroundColor(ContextCompat.getColor(itemView.getContext(), R.color.success));
            } else {
                // Active event styling
                tvTitle.setPaintFlags(tvTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
                tvTime.setAlpha(1.0f);
                tvDescription.setAlpha(1.0f);
                cardEvent.setAlpha(1.0f);
                updateEventTypeColor(event);
            }
        }

        private void updateEventTypeColor(TimelineEvent event) {
            if (!event.isCompleted()) {
                try {
                    int color = Color.parseColor(event.getEventType().getColor());
                    timelineIndicator.setBackgroundColor(color);
                    tvEventType.setTextColor(color);
                } catch (IllegalArgumentException e) {
                    // Fallback to default color
                    timelineIndicator.setBackgroundColor(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
                    tvEventType.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.primary_light));
                }
            }
        }
    }

    public void updateEvents(List<TimelineEvent> newEvents) {
        this.events.clear();
        this.events.addAll(newEvents);
        notifyDataSetChanged();
    }
}
