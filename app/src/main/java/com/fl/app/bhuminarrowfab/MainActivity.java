package com.fl.app.bhuminarrowfab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextAppHours, editTextTotalHours;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textAppUsagePercentResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextAppHours = findViewById(R.id.editTextAppHours);
        editTextTotalHours = findViewById(R.id.editTextTotalHours);
        btnCalculate = findViewById(R.id.btnCalculateAppUsagePercent);
        btnCopy = findViewById(R.id.btnCopyAppUsagePercent);
        btnShare = findViewById(R.id.btnShareAppUsagePercent);
        btnReset = findViewById(R.id.btnResetAppUsagePercent);
        resultCard = findViewById(R.id.resultCardAppUsagePercent);
        textAppUsagePercentResult = findViewById(R.id.textAppUsagePercentResult);

        resultCard.setVisibility(View.VISIBLE);
        textAppUsagePercentResult.setText("Usage % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAppUsagePercent();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateAppUsagePercent() {
        String appStr = editTextAppHours.getText().toString().trim();
        String totalStr = editTextTotalHours.getText().toString().trim();

        if (appStr.isEmpty() || totalStr.isEmpty()) {
            Toast.makeText(this, "Enter both app usage and total time.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double app = Double.parseDouble(appStr);
            double total = Double.parseDouble(totalStr);

            if (app < 0 || total <= 0) {
                resultText = "App hours must be ≥ 0 and total hours > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double percent = (app / total) * 100.0;
                if (percent > 100) percent = 100;
                resultText = "Usage Percent: " + String.format("%.2f", percent) + "%";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textAppUsagePercentResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textAppUsagePercentResult.setText("Usage % will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("AppUsagePercent Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextAppHours.setText("");
        editTextTotalHours.setText("");
        resultText = "";
        textAppUsagePercentResult.setText("Usage % will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}