package com.budgetwise.campusexpense.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.budgetwise.campusexpense.R;
import com.budgetwise.campusexpense.data.database.AppDatabase;
import com.budgetwise.campusexpense.data.database.UserDao;
import com.budgetwise.campusexpense.data.model.User;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.security.MessageDigest;

public class RegisterActivity extends AppCompatActivity {

    private TextView loginText;

    private TextInputLayout usernameInput, passwordInput, confirmPasswordInput;
    private TextInputEditText usernameEditText, passwordEditText, confirmPasswordEditText;
    private Button registerButton;
    private UserDao userDao;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        usernameInput = findViewById(R.id.usernameLayout);
        passwordInput = findViewById(R.id.passwordLayout);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        registerButton = findViewById(R.id.registerButton);


        loginText = findViewById(R.id.loginText);
        loginText.setOnClickListener(v -> finish());

        AppDatabase database = AppDatabase.getInstance(this);
        userDao = database.userDao();

        registerButton.setOnClickListener(v -> register());
    }

    private void register() {
        String username = usernameEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        String confirmPassword = confirmPasswordEditText.getText().toString();


        usernameInput.setError(null);
        passwordInput.setError(null);
        confirmPasswordInput.setError(null);

        if (username.isEmpty()) {
            usernameInput.setError(getString(R.string.error_empty_username));
            return;
        }
        if (password.isEmpty()) {
            passwordInput.setError(getString(R.string.error_empty_password));
            return;
        }
        if (!password.equals(confirmPassword)) {
            confirmPasswordInput.setError(getString(R.string.error_password_mismatch));
            return;
        }

        registerButton.setEnabled(false);
        registerButton.setText("Registering...");

        new Thread(() -> {
            int count = userDao.checkUsernameExists(username);
            if (count > 0) {
            runOnUiThread(() -> {
                registerButton.setEnabled(true);
                registerButton.setText(R.string.register);
                usernameInput.setError(getString(R.string.error_username_exists));
            });
            return;
            }
            String hashedPassword = hashPassword(password);
            User user = new User(username, hashedPassword);
            long result = userDao.insert(user);
            runOnUiThread(() -> {
                registerButton.setEnabled(true);
                registerButton.setText(R.string.register);
                if (result > 0) {
                    Toast.makeText(this, R.string.register_success, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, R.string.register_failed, Toast.LENGTH_SHORT).show();

                }
                });
            }).start();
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
}