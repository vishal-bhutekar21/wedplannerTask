package com.example.task01.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.task01.R;
import com.example.task01.database.DBHelper;
import com.example.task01.models.User;
import com.example.task01.utils.Validator;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * SignupActivity handles user registration
 * Allows new users to create an account
 */
public class SignupActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilMobile, tilPassword, tilConfirmPassword;
    private TextInputEditText etEmail, etMobile, etPassword, etConfirmPassword;
    private MaterialButton btnSignup;
    private TextView tvLoginLink;
    private ProgressBar progressBar;

    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        initViews();
        initDatabase();
        setupClickListeners();
    }

    private void initViews() {
        tilEmail = findViewById(R.id.til_email);
        tilMobile = findViewById(R.id.til_mobile);
        tilPassword = findViewById(R.id.til_password);
        tilConfirmPassword = findViewById(R.id.til_confirm_password);
        
        etEmail = findViewById(R.id.et_email);
        etMobile = findViewById(R.id.et_mobile);
        etPassword = findViewById(R.id.et_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        
        btnSignup = findViewById(R.id.btn_signup);
        tvLoginLink = findViewById(R.id.tv_login_link);
        progressBar = findViewById(R.id.progress_bar);
    }

    private void initDatabase() {
        dbHelper = new DBHelper(this);
    }

    private void setupClickListeners() {
        btnSignup.setOnClickListener(v -> attemptSignup());
        tvLoginLink.setOnClickListener(v -> navigateToLogin());
    }

    private void attemptSignup() {
        String email = etEmail.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // Clear previous errors
        clearErrors();

        // Validate input
        boolean isValid = validateInput(email, mobile, password, confirmPassword);

        if (!isValid) {
            return;
        }

        // Show progress
        showProgress(true);

        // Simulate network delay (in real app, this would be async)
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Simulate network delay

                // Check if user already exists
                boolean userExists = dbHelper.userExists(email, mobile);

                runOnUiThread(() -> {
                    if (userExists) {
                        showProgress(false);
                        tilEmail.setError("User with this email or mobile already exists");
                        return;
                    }

                    // Create new user
                    User newUser = new User(email, mobile, password);
                    long result = dbHelper.insertUser(newUser);

                    showProgress(false);

                    if (result != -1) {
                        Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_SHORT).show();
                        
                        // Navigate to login
                        Intent intent = new Intent(this, LoginActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(this, getString(R.string.signup_failed), Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (InterruptedException e) {
                runOnUiThread(() -> {
                    showProgress(false);
                    Toast.makeText(this, getString(R.string.error_occurred), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private boolean validateInput(String email, String mobile, String password, String confirmPassword) {
        boolean isValid = true;

        // Validate email
        String emailError = Validator.getEmailError(email);
        if (emailError != null) {
            tilEmail.setError(emailError);
            isValid = false;
        }

        // Validate mobile
        String mobileError = Validator.getMobileError(mobile);
        if (mobileError != null) {
            tilMobile.setError(mobileError);
            isValid = false;
        }

        // Validate password
        String passwordError = Validator.getPasswordError(password);
        if (passwordError != null) {
            tilPassword.setError(passwordError);
            isValid = false;
        }

        // Validate confirm password
        if (confirmPassword.isEmpty()) {
            tilConfirmPassword.setError("Please confirm your password");
            isValid = false;
        } else if (!password.equals(confirmPassword)) {
            tilConfirmPassword.setError("Passwords do not match");
            isValid = false;
        }

        return isValid;
    }

    private void clearErrors() {
        tilEmail.setError(null);
        tilMobile.setError(null);
        tilPassword.setError(null);
        tilConfirmPassword.setError(null);
    }

    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    private void showProgress(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        btnSignup.setEnabled(!show);
        etEmail.setEnabled(!show);
        etMobile.setEnabled(!show);
        etPassword.setEnabled(!show);
        etConfirmPassword.setEnabled(!show);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
