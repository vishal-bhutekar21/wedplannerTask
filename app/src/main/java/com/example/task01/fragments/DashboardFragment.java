package com.example.task01.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task01.R;
import com.example.task01.adapters.DashboardQuickActionAdapter;
import com.example.task01.adapters.RecentActivityAdapter;
import com.example.task01.models.DashboardQuickAction;
import com.example.task01.models.RecentActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Enhanced DashboardFragment with comprehensive wedding planning overview
 * Features quick actions, progress tracking, countdown, and recent activity
 */
public class DashboardFragment extends Fragment {

    private TextView tvWelcomeMessage;
    private TextView tvWeddingCountdown;
    private TextView tvWeddingDate;
    private TextView tvProgressPercentage;
    private TextView tvTasksCompleted;
    private TextView tvBudgetUsed;
    private TextView tvGuestsConfirmed;
    
    private RecyclerView rvQuickActions;
    private RecyclerView rvRecentActivity;
    
    private CardView cardCountdown;
    private CardView cardProgress;
    private CardView cardWeather;
    
    private DashboardQuickActionAdapter quickActionAdapter;
    private RecentActivityAdapter recentActivityAdapter;
    
    private List<DashboardQuickAction> quickActions;
    private List<RecentActivity> recentActivities;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        
        initViews(view);
        setupRecyclerViews();
        loadDashboardData();
        setupClickListeners();
        
        return view;
    }

    private void initViews(View view) {
        tvWelcomeMessage = view.findViewById(R.id.tv_welcome_message);
        tvWeddingCountdown = view.findViewById(R.id.tv_wedding_countdown);
        tvWeddingDate = view.findViewById(R.id.tv_wedding_date);
        tvProgressPercentage = view.findViewById(R.id.tv_progress_percentage);
        tvTasksCompleted = view.findViewById(R.id.tv_tasks_completed);
        tvBudgetUsed = view.findViewById(R.id.tv_budget_used);
        tvGuestsConfirmed = view.findViewById(R.id.tv_guests_confirmed);
        
        rvQuickActions = view.findViewById(R.id.rv_quick_actions);
        rvRecentActivity = view.findViewById(R.id.rv_recent_activity);
        
        cardCountdown = view.findViewById(R.id.card_countdown);
        cardProgress = view.findViewById(R.id.card_progress);
        cardWeather = view.findViewById(R.id.card_weather);
        
        quickActions = new ArrayList<>();
        recentActivities = new ArrayList<>();
    }

    private void setupRecyclerViews() {
        // Quick Actions Grid
        quickActionAdapter = new DashboardQuickActionAdapter(quickActions, this::onQuickActionClick);
        rvQuickActions.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        rvQuickActions.setAdapter(quickActionAdapter);
        
        // Recent Activity List
        recentActivityAdapter = new RecentActivityAdapter(recentActivities);
        rvRecentActivity.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvRecentActivity.setAdapter(recentActivityAdapter);
    }

    private void loadDashboardData() {
        loadWelcomeMessage();
        loadWeddingCountdown();
        loadProgressStats();
        loadQuickActions();
        loadRecentActivity();
    }

    private void loadWelcomeMessage() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        
        String greeting;
        if (hour < 12) {
            greeting = "Good Morning! ☀️";
        } else if (hour < 17) {
            greeting = "Good Afternoon! 🌤️";
        } else {
            greeting = "Good Evening! 🌙";
        }
        
        tvWelcomeMessage.setText(greeting + "\nLet's plan your perfect day!");
    }

    private void loadWeddingCountdown() {
        // Sample wedding date - in a real app, get from user preferences
        Calendar weddingDate = Calendar.getInstance();
        weddingDate.add(Calendar.DAY_OF_YEAR, 120); // 120 days from now
        
        Calendar today = Calendar.getInstance();
        long diffInMillis = weddingDate.getTimeInMillis() - today.getTimeInMillis();
        long daysLeft = diffInMillis / (24 * 60 * 60 * 1000);
        
        tvWeddingCountdown.setText(String.valueOf(daysLeft));
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
        tvWeddingDate.setText(dateFormat.format(weddingDate.getTime()));
    }

    private void loadProgressStats() {
        // Sample data - in a real app, calculate from actual data
        int completedTasks = 12;
        int totalTasks = 25;
        int progressPercentage = (completedTasks * 100) / totalTasks;
        
        tvProgressPercentage.setText(progressPercentage + "%");
        tvTasksCompleted.setText(completedTasks + "/" + totalTasks + " tasks");
        tvBudgetUsed.setText("$15,000 / $30,000");
        tvGuestsConfirmed.setText("45 / 80 guests");
    }

    private void loadQuickActions() {
        quickActions.clear();
        
        quickActions.add(new DashboardQuickAction("Add Task", "📝", "Create new checklist item", DashboardQuickAction.ActionType.ADD_TASK));
        quickActions.add(new DashboardQuickAction("Find Venues", "🏛️", "Browse wedding venues", DashboardQuickAction.ActionType.BROWSE_VENUES));
        quickActions.add(new DashboardQuickAction("Manage Budget", "💰", "Track wedding expenses", DashboardQuickAction.ActionType.MANAGE_BUDGET));
        quickActions.add(new DashboardQuickAction("Guest List", "👥", "Manage invitations", DashboardQuickAction.ActionType.GUEST_LIST));
        quickActions.add(new DashboardQuickAction("Timeline", "⏰", "Plan your wedding day", DashboardQuickAction.ActionType.TIMELINE));
        quickActions.add(new DashboardQuickAction("Vendors", "🤝", "Contact suppliers", DashboardQuickAction.ActionType.VENDORS));
        quickActions.add(new DashboardQuickAction("Photo Gallery", "📸", "Wedding inspiration", DashboardQuickAction.ActionType.GALLERY));
        quickActions.add(new DashboardQuickAction("Weather", "🌤️", "Check forecast", DashboardQuickAction.ActionType.WEATHER));
        
        quickActionAdapter.notifyDataSetChanged();
    }

    private void loadRecentActivity() {
        recentActivities.clear();
        
        recentActivities.add(new RecentActivity("Task completed", "Booked wedding photographer", "2 hours ago", "✅"));
        recentActivities.add(new RecentActivity("Guest added", "Added John & Sarah to guest list", "5 hours ago", "👥"));
        recentActivities.add(new RecentActivity("Budget updated", "Added catering expense", "1 day ago", "💰"));
        recentActivities.add(new RecentActivity("Venue visited", "Visited Garden Manor venue", "2 days ago", "🏛️"));
        recentActivities.add(new RecentActivity("Timeline updated", "Added ceremony rehearsal", "3 days ago", "⏰"));
        
        recentActivityAdapter.notifyDataSetChanged();
    }

    private void setupClickListeners() {
        cardCountdown.setOnClickListener(v -> {
            // Navigate to timeline or calendar view
            navigateToFragment(new TimelineFragment());
        });
        
        cardProgress.setOnClickListener(v -> {
            // Navigate to checklist
            navigateToFragment(new ChecklistFragment());
        });
        
        cardWeather.setOnClickListener(v -> {
            // Show weather details
            showWeatherDialog();
        });
    }

    private void onQuickActionClick(DashboardQuickAction action) {
        switch (action.getActionType()) {
            case ADD_TASK:
                navigateToFragment(new ChecklistFragment());
                break;
            case BROWSE_VENUES:
                navigateToFragment(new VenuesFragment());
                break;
            case MANAGE_BUDGET:
                navigateToFragment(new BudgetFragment());
                break;
            case GUEST_LIST:
                navigateToFragment(new GuestsFragment());
                break;
            case TIMELINE:
                navigateToFragment(new TimelineFragment());
                break;
            case VENDORS:
                navigateToFragment(new VendorsFragment());
                break;
            case GALLERY:
                navigateToFragment(new GalleryFragment());
                break;
            case WEATHER:
                showWeatherDialog();
                break;
        }
    }

    private void navigateToFragment(Fragment fragment) {
        if (getParentFragmentManager() != null) {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        }
    }

    private void showWeatherDialog() {
        // Show weather forecast dialog
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(requireContext());
        builder.setTitle("Wedding Day Weather")
                .setMessage("Sunny, 75°F\nPerfect weather for your special day! ☀️")
                .setPositiveButton("OK", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresh data when returning to dashboard
        loadProgressStats();
        loadRecentActivity();
    }
}
