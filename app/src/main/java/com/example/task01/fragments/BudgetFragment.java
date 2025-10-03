package com.example.task01.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.task01.R;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * BudgetFragment handles wedding budget planning and allocation
 * Allows users to set total budget and allocate percentages to different categories
 */
public class BudgetFragment extends Fragment {

    private TextInputEditText etTotalBudget;
    private TextView tvRemainingBudget;
    
    // Category SeekBars
    private SeekBar seekbarVenue, seekbarCatering, seekbarPhotography, seekbarDecoration, seekbarMusic, seekbarOther;
    
    // Category TextViews for percentages
    private TextView tvVenuePercentage, tvCateringPercentage, tvPhotographyPercentage, tvDecorationPercentage, 
                     tvMusicPercentage, tvOtherPercentage;
    
    // Category TextViews for amounts
    private TextView tvVenueAmount, tvCateringAmount, tvPhotographyAmount, tvDecorationAmount, 
                     tvMusicAmount, tvOtherAmount;
    
    // Summary TextViews
    private TextView tvTotalAllocated, tvRemainingAmount;

    private double totalBudget = 50000.0; // Default budget
    private NumberFormat currencyFormat;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_budget, container, false);
        
        initViews(view);
        setupCurrencyFormat();
        setupListeners();
        updateAllCalculations();
        
        return view;
    }

    private void initViews(View view) {
        etTotalBudget = view.findViewById(R.id.et_total_budget);
        tvRemainingBudget = view.findViewById(R.id.tv_remaining_budget);
        
        // SeekBars
        seekbarVenue = view.findViewById(R.id.seekbar_venue);
        seekbarCatering = view.findViewById(R.id.seekbar_catering);
        seekbarPhotography = view.findViewById(R.id.seekbar_photography);
        seekbarDecoration = view.findViewById(R.id.seekbar_decoration);
        seekbarMusic = view.findViewById(R.id.seekbar_music);
        seekbarOther = view.findViewById(R.id.seekbar_other);
        
        // Percentage TextViews
        tvVenuePercentage = view.findViewById(R.id.tv_venue_percentage);
        tvCateringPercentage = view.findViewById(R.id.tv_catering_percentage);
        tvPhotographyPercentage = view.findViewById(R.id.tv_photography_percentage);
        tvDecorationPercentage = view.findViewById(R.id.tv_decoration_percentage);
        tvMusicPercentage = view.findViewById(R.id.tv_music_percentage);
        tvOtherPercentage = view.findViewById(R.id.tv_other_percentage);
        
        // Amount TextViews
        tvVenueAmount = view.findViewById(R.id.tv_venue_amount);
        tvCateringAmount = view.findViewById(R.id.tv_catering_amount);
        tvPhotographyAmount = view.findViewById(R.id.tv_photography_amount);
        tvDecorationAmount = view.findViewById(R.id.tv_decoration_amount);
        tvMusicAmount = view.findViewById(R.id.tv_music_amount);
        tvOtherAmount = view.findViewById(R.id.tv_other_amount);
        
        // Summary TextViews
        tvTotalAllocated = view.findViewById(R.id.tv_total_allocated);
        tvRemainingAmount = view.findViewById(R.id.tv_remaining_amount);
    }

    private void setupCurrencyFormat() {
        currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
    }

    private void setupListeners() {
        // Total budget change listener
        etTotalBudget.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                updateTotalBudget();
            }
        });

        // SeekBar listeners
        setupSeekBarListener(seekbarVenue, tvVenuePercentage, tvVenueAmount);
        setupSeekBarListener(seekbarCatering, tvCateringPercentage, tvCateringAmount);
        setupSeekBarListener(seekbarPhotography, tvPhotographyPercentage, tvPhotographyAmount);
        setupSeekBarListener(seekbarDecoration, tvDecorationPercentage, tvDecorationAmount);
        setupSeekBarListener(seekbarMusic, tvMusicPercentage, tvMusicAmount);
        setupSeekBarListener(seekbarOther, tvOtherPercentage, tvOtherAmount);
    }

    private void setupSeekBarListener(SeekBar seekBar, TextView percentageView, TextView amountView) {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    updateCategoryDisplay(seekBar, percentageView, amountView);
                    updateSummary();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void updateTotalBudget() {
        String budgetText = etTotalBudget.getText().toString().trim();
        if (!budgetText.isEmpty()) {
            try {
                totalBudget = Double.parseDouble(budgetText);
                updateAllCalculations();
            } catch (NumberFormatException e) {
                totalBudget = 0.0;
                updateAllCalculations();
            }
        } else {
            totalBudget = 0.0;
            updateAllCalculations();
        }
    }

    private void updateAllCalculations() {
        updateCategoryDisplay(seekbarVenue, tvVenuePercentage, tvVenueAmount);
        updateCategoryDisplay(seekbarCatering, tvCateringPercentage, tvCateringAmount);
        updateCategoryDisplay(seekbarPhotography, tvPhotographyPercentage, tvPhotographyAmount);
        updateCategoryDisplay(seekbarDecoration, tvDecorationPercentage, tvDecorationAmount);
        updateCategoryDisplay(seekbarMusic, tvMusicPercentage, tvMusicAmount);
        updateCategoryDisplay(seekbarOther, tvOtherPercentage, tvOtherAmount);
        updateSummary();
    }

    private void updateCategoryDisplay(SeekBar seekBar, TextView percentageView, TextView amountView) {
        int percentage = seekBar.getProgress();
        double amount = (totalBudget * percentage) / 100.0;
        
        percentageView.setText(percentage + "%");
        amountView.setText(currencyFormat.format(amount));
    }

    private void updateSummary() {
        // Calculate total allocated
        int totalPercentage = seekbarVenue.getProgress() + 
                             seekbarCatering.getProgress() + 
                             seekbarPhotography.getProgress() + 
                             seekbarDecoration.getProgress() + 
                             seekbarMusic.getProgress() + 
                             seekbarOther.getProgress();
        
        double totalAllocated = (totalBudget * totalPercentage) / 100.0;
        double remaining = totalBudget - totalAllocated;
        
        tvTotalAllocated.setText(currencyFormat.format(totalAllocated));
        tvRemainingAmount.setText(currencyFormat.format(remaining));
        tvRemainingBudget.setText("Remaining: " + currencyFormat.format(remaining));
        
        // Change color based on remaining amount
        if (remaining < 0) {
            tvRemainingAmount.setTextColor(getResources().getColor(R.color.error, null));
            tvRemainingBudget.setTextColor(getResources().getColor(R.color.error, null));
        } else if (remaining < totalBudget * 0.1) { // Less than 10% remaining
            tvRemainingAmount.setTextColor(getResources().getColor(R.color.warning, null));
            tvRemainingBudget.setTextColor(getResources().getColor(R.color.warning, null));
        } else {
            tvRemainingAmount.setTextColor(getResources().getColor(R.color.success, null));
            tvRemainingBudget.setTextColor(getResources().getColor(R.color.wedding_gold, null));
        }
        
        // Update progress indication
        updateProgressIndication(totalPercentage);
    }

    private void updateProgressIndication(int totalPercentage) {
        // Provide visual feedback on budget allocation
        if (totalPercentage > 100) {
            // Over-allocated - show warning
            showBudgetWarning("Budget over-allocated by " + (totalPercentage - 100) + "%");
        } else if (totalPercentage < 80) {
            // Under-allocated - suggest allocation
            showBudgetTip("Consider allocating more of your budget (" + (100 - totalPercentage) + "% remaining)");
        } else {
            // Good allocation
            hideBudgetMessages();
        }
    }

    private void showBudgetWarning(String message) {
        // In a real app, you might show a snackbar or update a warning TextView
        // For now, we'll just update the remaining budget color
    }

    private void showBudgetTip(String message) {
        // In a real app, you might show helpful tips
    }

    private void hideBudgetMessages() {
        // Hide any warning or tip messages
    }

    // Preset budget allocation methods
    public void applyTraditionalBudget() {
        seekbarCatering.setProgress(40);
        seekbarPhotography.setProgress(15);
        seekbarDecoration.setProgress(10);
        seekbarMusic.setProgress(8);
        seekbarOther.setProgress(7);
        updateAllCalculations();
    }

    public void applyModernBudget() {
        seekbarCatering.setProgress(35);
        seekbarPhotography.setProgress(20);
        seekbarDecoration.setProgress(15);
        seekbarMusic.setProgress(10);
        seekbarOther.setProgress(10);
        updateAllCalculations();
    }

    public void applyBudgetFriendly() {
        seekbarCatering.setProgress(30);
        seekbarPhotography.setProgress(12);
        seekbarDecoration.setProgress(8);
        seekbarMusic.setProgress(6);
        seekbarOther.setProgress(5);
        updateAllCalculations();
    }

    // Helper method to get current budget breakdown
    public BudgetBreakdown getCurrentBudgetBreakdown() {
        return new BudgetBreakdown(
            totalBudget,
            seekbarCatering.getProgress(),
            seekbarPhotography.getProgress(),
            seekbarDecoration.getProgress(),
            seekbarMusic.getProgress(),
            seekbarOther.getProgress()
        );
    }

    // Inner class to represent budget breakdown
    public static class BudgetBreakdown {
        public final double totalBudget;
        public final int cateringPercentage;
        public final int photographyPercentage;
        public final int decorationPercentage;
        public final int musicPercentage;
        public final int otherPercentage;

        public BudgetBreakdown(double totalBudget, int catering, int photography, 
                              int decoration, int music, int other) {
            this.totalBudget = totalBudget;
            this.cateringPercentage = catering;
            this.photographyPercentage = photography;
            this.decorationPercentage = decoration;
            this.musicPercentage = music;
            this.otherPercentage = other;
        }

        public double getCateringAmount() {
            return (totalBudget * cateringPercentage) / 100.0;
        }

        public double getPhotographyAmount() {
            return (totalBudget * photographyPercentage) / 100.0;
        }

        public double getDecorationAmount() {
            return (totalBudget * decorationPercentage) / 100.0;
        }

        public double getMusicAmount() {
            return (totalBudget * musicPercentage) / 100.0;
        }

        public double getOtherAmount() {
            return (totalBudget * otherPercentage) / 100.0;
        }

        public double getTotalAllocated() {
            return getCateringAmount() + getPhotographyAmount() + getDecorationAmount() + 
                   getMusicAmount() + getOtherAmount();
        }

        public double getRemaining() {
            return totalBudget - getTotalAllocated();
        }
    }
}
