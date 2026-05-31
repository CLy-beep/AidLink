package com.example.aidlink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etFullName, etAddress, etContact, etCategory, etEmail,
            etPassword, etConfirmPassword;
    Button btRegister;
    TextView tvLogin;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        dbHelper          = new DatabaseHelper(this);
        etFullName        = findViewById(R.id.etFullName);
        etAddress         = findViewById(R.id.etAddress);
        etContact         = findViewById(R.id.etContact);
        etCategory        = findViewById(R.id.etCategory);
        etEmail           = findViewById(R.id.etEmail);
        etPassword        = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btRegister        = findViewById(R.id.btRegister);
        tvLogin           = findViewById(R.id.tvLogin);

        btRegister.setOnClickListener(v -> {
            String fullName        = etFullName.getText().toString().trim();
            String address         = etAddress.getText().toString().trim();
            String contact         = etContact.getText().toString().trim();
            String category        = etCategory.getText().toString().trim();
            String email           = etEmail.getText().toString().trim();
            String password        = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // Validation
            if (fullName.isEmpty() || address.isEmpty() || contact.isEmpty()
                    || category.isEmpty() || email.isEmpty()
                    || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Please enter a valid email address.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save to database
            boolean success = dbHelper.registerUser(
                    fullName, address, contact, category, email, password);

            if (success) {
                Toast.makeText(this,
                        "Account created! You can now log in.", Toast.LENGTH_LONG).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this,
                        "Email already registered. Please log in instead.",
                        Toast.LENGTH_LONG).show();
            }
        });

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}