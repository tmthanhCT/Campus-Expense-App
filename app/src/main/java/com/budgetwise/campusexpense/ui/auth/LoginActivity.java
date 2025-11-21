package com.budgetwise.campusexpense.ui.auth;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ThemedSpinnerAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.budgetwise.campusexpense.MainActivity;
import com.budgetwise.campusexpense.R;
import com.budgetwise.campusexpense.data.database.AppDatabase;
import com.budgetwise.campusexpense.data.database.UserDao;
import com.budgetwise.campusexpense.data.model.User;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.security.MessageDigest;

public class LoginActivity extends AppCompatActivity {

    private TextView registerText;
    private TextInputLayout usernameLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText usernameInput;
    private TextInputEditText passwordInput;

    private Button loginButton;
    private UserDao userDao;
    private SharedPreferences sharedPreferences;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        registerText = findViewById(R.id.registerText);
        registerText.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));

        });

        usernameLayout = findViewById(R.id.usernameLayout);
        passwordLayout = findViewById(R.id.passwordLayout);
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.btnLogin);
        AppDatabase database = AppDatabase.getInstance(this);
        userDao = database.userDao();
        sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE);
        loginButton.setOnClickListener(v -> login());
        if (isLoggedIn()) {
            goToMainActivity();
            return;
        }
    }

    private boolean isLoggedIn() {
        return sharedPreferences.getBoolean("isLoggedIn", false);
    }

    private void goToMainActivity() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            return password;
        }
    }
    private void login() {
        String username = usernameInput.getText().toString().trim();
        String password = (passwordInput.getText().toString());

        usernameLayout.setError(null);
        passwordLayout.setError(null);

        if (username.isEmpty()) {
            usernameLayout.setError("Username is required");
            return;
        }

        if (password.isEmpty()) {
            passwordLayout.setError("Password is required");
            return;
        }
        loginButton.setEnabled(false);
        loginButton.setText("Logging in...");
        userDao = AppDatabase.getInstance(this).userDao();
        new Thread(() -> {
            String hashedPassword = hashPassword(password);
            User user = userDao.getUserByUsernameAndPassword(username, hashedPassword);

            runOnUiThread(() -> {
                loginButton.setEnabled(true);
                loginButton.setText(R.string.login);
                loginButton.setText(R.string.login);

                if (user != null) {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.putInt("userId", user.getId());
                    editor.putString("username", user.getUsername());
                    editor.apply();
                    Toast.makeText(LoginActivity.this, R.string.login_success, Toast.LENGTH_SHORT).show();
                    goToMainActivity();
                } else {
                    usernameLayout.setError(getString(R.string.error_invalid_credentials));
                }
            });
        }).start();
    }
}
