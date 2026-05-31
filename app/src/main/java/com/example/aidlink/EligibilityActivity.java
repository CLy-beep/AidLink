package com.example.aidlink;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EligibilityActivity extends AppCompatActivity {

    CheckBox cbLowIncome, cbSenior, cbPWD, cbUnemployed, cbMinorChild;
    Button btCheck;
    TextView tvBack, tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        cbLowIncome  = findViewById(R.id.cbLowIncome);
        cbSenior     = findViewById(R.id.cbSenior);
        cbPWD        = findViewById(R.id.cbPWD);
        cbUnemployed = findViewById(R.id.cbUnemployed);
        cbMinorChild = findViewById(R.id.cbMinorChild);
        btCheck      = findViewById(R.id.btCheck);
        tvBack       = findViewById(R.id.tvBack);
        tvResult     = findViewById(R.id.tvResult);

        tvBack.setOnClickListener(v -> finish());

        btCheck.setOnClickListener(v -> {
            StringBuilder result = new StringBuilder();

            if (cbLowIncome.isChecked() && cbMinorChild.isChecked()) {
                result.append("✅ Eligible for: Pantawid Pamilyang Pilipino Program (4Ps)\n\n");
            }
            if (cbLowIncome.isChecked() || cbUnemployed.isChecked()) {
                result.append("✅ Eligible for: AICS Financial Assistance\n\n");
            }
            if (cbSenior.isChecked()) {
                result.append("✅ Eligible for: Senior Citizens Social Pension\n\n");
            }
            if (cbPWD.isChecked()) {
                result.append("✅ Eligible for: PWD Assistance Program\n\n");
            }
            if (cbUnemployed.isChecked()) {
                result.append("✅ Eligible for: Balik Eskwela Educational Assistance\n\n");
            }

            if (result.length() == 0) {
                tvResult.setText("❌ No eligible programs found based on your selection.");
            } else {
                tvResult.setText(result.toString().trim());
            }
            tvResult.setVisibility(android.view.View.VISIBLE);
        });
    }
}