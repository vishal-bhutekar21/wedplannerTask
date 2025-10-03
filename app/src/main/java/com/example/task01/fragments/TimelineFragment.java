package com.example.task01.fragments;

import android.app.TimePickerDialog;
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
import com.example.task01.adapters.TimelineAdapter;
import com.example.task01.models.TimelineEvent;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * TimelineFragment manages wedding day timeline and schedule
 * Allows couples to plan their perfect wedding day hour by hour
 */
public class TimelineFragment extends Fragment implements TimelineAdapter.TimelineEventListener {

    private RecyclerView rvTimeline;
    private FloatingActionButton fabAddEvent;
    private TextView tvWeddingDate;
    private TextView tvTotalEvents;
    private View layoutEmpty;

    private TimelineAdapter timelineAdapter;
    private List<TimelineEvent> timelineEvents;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_timeline, container, false);
        
        initViews(view);
        setupRecyclerView();
        setupClickListeners();
        loadSampleTimeline();
        
        return view;
    }

    private void initViews(View view) {
        rvTimeline = view.findViewById(R.id.rv_timeline);
        fabAddEvent = view.findViewById(R.id.fab_add_event);
        tvWeddingDate = view.findViewById(R.id.tv_wedding_date);
        tvTotalEvents = view.findViewById(R.id.tv_total_events);
        layoutEmpty = view.findViewById(R.id.layout_empty);

        timelineEvents = new ArrayList<>();
    }

    private void setupRecyclerView() {
        timelineAdapter = new TimelineAdapter(timelineEvents, this);
        rvTimeline.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTimeline.setAdapter(timelineAdapter);
    }

    private void setupClickListeners() {
        fabAddEvent.setOnClickListener(v -> showAddEventDialog());
    }

    private void loadSampleTimeline() {
        // Sample wedding day timeline
        timelineEvents.add(new TimelineEvent("9:00 AM", "Bridal Party Preparation", "Getting ready with hair and makeup", TimelineEvent.EventType.PREPARATION));
        timelineEvents.add(new TimelineEvent("11:00 AM", "Photography Session", "Bridal party and family photos", TimelineEvent.EventType.PHOTOGRAPHY));
        timelineEvents.add(new TimelineEvent("1:00 PM", "Ceremony Setup", "Final venue preparations", TimelineEvent.EventType.SETUP));
        timelineEvents.add(new TimelineEvent("3:00 PM", "Wedding Ceremony", "Exchange of vows", TimelineEvent.EventType.CEREMONY));
        timelineEvents.add(new TimelineEvent("4:00 PM", "Cocktail Hour", "Guests mingle and enjoy refreshments", TimelineEvent.EventType.RECEPTION));
        timelineEvents.add(new TimelineEvent("6:00 PM", "Reception Dinner", "Wedding feast begins", TimelineEvent.EventType.RECEPTION));
        timelineEvents.add(new TimelineEvent("8:00 PM", "First Dance", "Couple's special moment", TimelineEvent.EventType.CELEBRATION));
        timelineEvents.add(new TimelineEvent("9:00 PM", "Dancing & Celebration", "Party time!", TimelineEvent.EventType.CELEBRATION));
        timelineEvents.add(new TimelineEvent("11:00 PM", "Grand Exit", "Sparkler send-off", TimelineEvent.EventType.CELEBRATION));

        updateUI();
    }

    private void showAddEventDialog() {
        // Show time picker first
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                requireContext(),
                (view, hourOfDay, minute) -> {
                    String time = String.format("%02d:%02d %s", 
                        hourOfDay > 12 ? hourOfDay - 12 : (hourOfDay == 0 ? 12 : hourOfDay),
                        minute,
                        hourOfDay >= 12 ? "PM" : "AM");
                    showEventDetailsDialog(time);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
        );
        timePickerDialog.show();
    }

    private void showEventDetailsDialog(String time) {
        // For now, add a sample event - in a real app, this would show a dialog
        String[] sampleEvents = {
            "Hair & Makeup", "Photography", "Venue Setup", "Guest Arrival", 
            "Ceremony", "Cocktails", "Reception", "Dancing", "Cake Cutting"
        };
        
        String eventTitle = sampleEvents[(int) (Math.random() * sampleEvents.length)];
        TimelineEvent newEvent = new TimelineEvent(time, eventTitle, "Custom event", TimelineEvent.EventType.CUSTOM);
        
        timelineEvents.add(newEvent);
        sortEventsByTime();
        updateUI();
        
        Toast.makeText(requireContext(), "Event added to timeline", Toast.LENGTH_SHORT).show();
    }

    private void sortEventsByTime() {
        timelineEvents.sort((e1, e2) -> {
            // Simple time comparison - in a real app, use proper time parsing
            return e1.getTime().compareTo(e2.getTime());
        });
    }

    private void updateUI() {
        tvTotalEvents.setText(timelineEvents.size() + " events planned");
        tvWeddingDate.setText("Your Special Day"); // In a real app, get from user preferences
        
        boolean isEmpty = timelineEvents.isEmpty();
        layoutEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        rvTimeline.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        
        timelineAdapter.notifyDataSetChanged();
    }

    // TimelineAdapter.TimelineEventListener implementation
    @Override
    public void onEventClick(TimelineEvent event) {
        Toast.makeText(requireContext(), "Event: " + event.getTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEventEdit(TimelineEvent event) {
        Toast.makeText(requireContext(), "Edit: " + event.getTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEventDelete(TimelineEvent event) {
        timelineEvents.remove(event);
        updateUI();
        Toast.makeText(requireContext(), "Event removed", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEventComplete(TimelineEvent event) {
        event.setCompleted(!event.isCompleted());
        timelineAdapter.notifyDataSetChanged();
        Toast.makeText(requireContext(), 
            event.isCompleted() ? "Event completed!" : "Event marked as pending", 
            Toast.LENGTH_SHORT).show();
    }
}
