package com.example.aidlink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btLogin;
    TextView tvRegister;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper   = new DatabaseHelper(this);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btLogin    = findViewById(R.id.btLogin);
        tvRegister = findViewById(R.id.tvRegister);

        btLogin.setOnClickListener(v -> {
            String email    = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check against database
            String fullName = dbHelper.loginUser(email, password);

            if (fullName != null) {
                // Save logged-in user name to SharedPreferences
                getSharedPreferences("AidLinkPrefs", MODE_PRIVATE)
                        .edit()
                        .putString("full_name", fullName)
                        .putString("email", email)
                        .apply();

                Toast.makeText(this, "Welcome, " + fullName + "!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            } else {
                // Wrong credentials
                Toast.makeText(this,
                        "Invalid email or password. Please register first.",
                        Toast.LENGTH_LONG).show();
            }
        });

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}