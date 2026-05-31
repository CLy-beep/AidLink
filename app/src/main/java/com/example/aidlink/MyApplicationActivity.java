package com.example.aidlink;

import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyApplicationActivity extends AppCompatActivity {

    LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_application);

        TextView tvBack = findViewById(R.id.tvBack);
        container = findViewById(R.id.container);

        tvBack.setOnClickListener(v -> finish());

        DatabaseHelper db = new DatabaseHelper(this);
        Cursor cursor = db.getAllApplications();

        while (cursor.moveToNext()) {

            String program = cursor.getString(1);
            String ref = cursor.getString(4);
            String status = cursor.getString(5);

            container.addView(createCard(program, ref, status));
        }

        cursor.close();
    }

    private LinearLayout createCard(String program, String ref, String status) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(30, 25, 30, 25);
        card.setBackgroundColor(Color.WHITE);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 25);
        card.setLayoutParams(params);

        // PROGRAM
        TextView tvProgram = new TextView(this);
        tvProgram.setText(program);
        tvProgram.setTextSize(16);
        tvProgram.setTextColor(Color.BLACK);
        tvProgram.setPadding(0, 0, 0, 10);
        tvProgram.setTypeface(null, android.graphics.Typeface.BOLD);

        // REF
        TextView tvRef = new TextView(this);
        tvRef.setText("Reference: " + ref);
        tvRef.setTextSize(13);
        tvRef.setTextColor(Color.GRAY);

        // STATUS
        TextView tvStatus = new TextView(this);
        tvStatus.setText(status);

        tvStatus.setTextSize(12);
        tvStatus.setPadding(20, 10, 20, 10);
        tvStatus.setGravity(Gravity.CENTER);

        if (status.equals("Pending")) {
            tvStatus.setBackgroundColor(Color.parseColor("#F59E0B"));
            tvStatus.setTextColor(Color.WHITE);
        } else if (status.equals("Approved")) {
            tvStatus.setBackgroundColor(Color.parseColor("#22C55E"));
            tvStatus.setTextColor(Color.WHITE);
        } else {
            tvStatus.setBackgroundColor(Color.GRAY);
            tvStatus.setTextColor(Color.WHITE);
        }

        card.addView(tvProgram);
        card.addView(tvRef);
        card.addView(tvStatus);

        return card;
    }
}