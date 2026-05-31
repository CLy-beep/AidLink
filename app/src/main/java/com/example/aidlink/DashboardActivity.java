package com.example.aidlink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    LinearLayout cardApply, cardMyApp, cardEligibility, cardAnnouncements;
    LinearLayout navDashboard, navPrograms, navStatus, navMore;
    LinearLayout quickAccessCard, upcomingReleasesCard;
    TextView tvViewDetails, tvNotification, tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Pulls the real name from login
        tvWelcome = findViewById(R.id.tvWelcome);
        String fullName = getSharedPreferences("AidLinkPrefs", MODE_PRIVATE)
                .getString("full_name", "User");
        tvWelcome.setText("Welcome, " + fullName + "!");

        // Quick Access Grid
        cardApply         = findViewById(R.id.cardApply);
        cardMyApp         = findViewById(R.id.cardMyApp);
        cardEligibility   = findViewById(R.id.cardEligibility);
        cardAnnouncements = findViewById(R.id.cardAnnouncements);

        // Other clickables
        tvViewDetails        = findViewById(R.id.tvViewDetails);
        quickAccessCard      = findViewById(R.id.quickAccessCard);
        upcomingReleasesCard = findViewById(R.id.upcomingReleasesCard);
        tvNotification       = findViewById(R.id.tvNotification);

        // Bottom Nav
        navDashboard = findViewById(R.id.navDashboard);
        navPrograms  = findViewById(R.id.navPrograms);
        navStatus    = findViewById(R.id.navStatus);
        navMore      = findViewById(R.id.navMore);

        // Click Listeners
        cardApply.setOnClickListener(v ->
                startActivity(new Intent(this, ApplyActivity.class)));

        cardMyApp.setOnClickListener(v ->
                startActivity(new Intent(this, MyApplicationActivity.class)));

        cardEligibility.setOnClickListener(v ->
                startActivity(new Intent(this, EligibilityActivity.class)));

        cardAnnouncements.setOnClickListener(v ->
                startActivity(new Intent(this, AnnouncementsActivity.class)));

        tvViewDetails.setOnClickListener(v ->
                startActivity(new Intent(this, MyApplicationActivity.class)));

        quickAccessCard.setOnClickListener(v ->
                startActivity(new Intent(this, MyApplicationActivity.class)));

        upcomingReleasesCard.setOnClickListener(v ->
                startActivity(new Intent(this, AnnouncementsActivity.class)));

        tvNotification.setOnClickListener(v ->
                Toast.makeText(this, "No new notifications.", Toast.LENGTH_SHORT).show());

        // Bottom Nav
        navDashboard.setOnClickListener(v ->
                Toast.makeText(this, "You are on Dashboard.", Toast.LENGTH_SHORT).show());

        navPrograms.setOnClickListener(v ->
                startActivity(new Intent(this, AnnouncementsActivity.class)));

        navStatus.setOnClickListener(v ->
                startActivity(new Intent(this, MyApplicationActivity.class)));

        navMore.setOnClickListener(v ->
                Toast.makeText(this, "More options coming soon!", Toast.LENGTH_SHORT).show());
    }
}