package com.example.task01.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.task01.MainActivity;
import com.example.task01.R;
import com.example.task01.database.DBHelper;
import com.example.task01.models.User;
import com.example.task01.utils.Constants;
import com.example.task01.utils.Validator;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * LoginActivity handles user authentication
 * Allows users to login with email or mobile number
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilIdentifier, tilPassword;
    private TextInputEditText etIdentifier, etPassword;
    private MaterialButton btnLogin;
    private TextView tvSignupLink;
    private ProgressBar progressBar;

    private DBHelper dbHelper;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        initDatabase();
        setupClickListeners();
    }

    private void initViews() {
        tilIdentifier = findViewById(R.id.til_identifier);
        tilPassword = findViewById(R.id.til_password);
        etIdentifier = findViewById(R.id.et_identifier);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        tvSignupLink = findViewById(R.id.tv_signup_link);
        progressBar = findViewById(R.id.progress_bar);

        sharedPreferences = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
    }

    private void initDatabase() {
        dbHelper = new DBHelper(this);
    }

    private void setupClickListeners() {
        btnLogin.setOnClickListener(v -> attemptLogin());
        tvSignupLink.setOnClickListener(v -> navigateToSignup());
    }

    private void attemptLogin() {
        String identifier = etIdentifier.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Clear previous errors
        tilIdentifier.setError(null);
        tilPassword.setError(null);

        // Validate input
        boolean isValid = true;

        String identifierError = Validator.getIdentifierError(identifier);
        if (identifierError != null) {
            tilIdentifier.setError(identifierError);
            isValid = false;
        }

        String passwordError = Validator.getPasswordError(password);
        if (passwordError != null) {
            tilPassword.setError(passwordError);
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        // Show progress
        showProgress(true);

        // Simulate network delay (in real app, this would be async)
        new Thread(() -> {
            try {
                Thread.sleep(1000); // Simulate network delay

                boolean loginSuccess = dbHelper.validateLogin(identifier, password);

                runOnUiThread(() -> {
                    showProgress(false);

                    if (loginSuccess) {
                        // Get user details
                        User user = dbHelper.getUser(identifier);
                        if (user != null) {
                            // Save login state
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putBoolean(Constants.KEY_IS_LOGGED_IN, true);
                            editor.putInt(Constants.KEY_USER_ID, user.getId());
                            editor.putString(Constants.KEY_USER_EMAIL, user.getEmail());
                            editor.apply();

                            Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show();

                            // Navigate to main activity
                            Intent intent = new Intent(this, MainActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                        }
                    } else {
                        Toast.makeText(this, getString(R.string.login_failed), Toast.LENGTH_SHORT).show();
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

    private void navigateToSignup() {
        Intent intent = new Intent(this, SignupActivity.class);
        startActivity(intent);
    }

    private void showProgress(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!show);
        etIdentifier.setEnabled(!show);
        etPassword.setEnabled(!show);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
