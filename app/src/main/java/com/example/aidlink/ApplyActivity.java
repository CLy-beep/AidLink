package com.example.aidlink;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class ApplyActivity extends AppCompatActivity {

    EditText etProgram, etReason, etDocuments;
    Button btSubmit;
    TextView tvBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apply);

        etProgram = findViewById(R.id.etProgram);
        etReason = findViewById(R.id.etReason);
        etDocuments = findViewById(R.id.etDocuments);
        btSubmit = findViewById(R.id.btSubmit);
        tvBack = findViewById(R.id.tvBack);

        DatabaseHelper db = new DatabaseHelper(this);

        btSubmit.setOnClickListener(v -> {

            String program = etProgram.getText().toString().trim();
            String reason = etReason.getText().toString().trim();
            String documents = etDocuments.getText().toString().trim();

            if (program.isEmpty() || reason.isEmpty() || documents.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String refNumber = "REF-" + (10000000 + new Random().nextInt(90000000));

            boolean saved = db.submitApplication(
                    program,
                    reason,
                    documents,
                    refNumber
            );

            if (saved) {
                new AlertDialog.Builder(this)
                        .setTitle("Application Submitted")
                        .setMessage("Program: " + program +
                                "\nReference: " + refNumber +
                                "\nStatus: Pending")
                        .setPositiveButton("OK", (d, w) -> finish())
                        .show();
            } else {
                Toast.makeText(this, "Failed to submit", Toast.LENGTH_SHORT).show();
            }
        });

        tvBack.setOnClickListener(v -> finish());
    }
}