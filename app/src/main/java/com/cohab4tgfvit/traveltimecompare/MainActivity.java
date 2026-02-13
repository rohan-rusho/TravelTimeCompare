package com.cohab4tgfvit.traveltimecompare;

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

    private EditText editTextRouteA, editTextRouteB;
    private AppCompatButton btnCompare, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTravelTimeCompareResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextRouteA = findViewById(R.id.editTextRouteA);
        editTextRouteB = findViewById(R.id.editTextRouteB);
        btnCompare = findViewById(R.id.btnCompareTravelTime);
        btnCopy = findViewById(R.id.btnCopyTravelTimeCompare);
        btnShare = findViewById(R.id.btnShareTravelTimeCompare);
        btnReset = findViewById(R.id.btnResetTravelTimeCompare);
        resultCard = findViewById(R.id.resultCardTravelTimeCompare);
        textTravelTimeCompareResult = findViewById(R.id.textTravelTimeCompareResult);

        resultCard.setVisibility(View.VISIBLE);
        textTravelTimeCompareResult.setText("Faster route will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCompare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareTravelTime();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void compareTravelTime() {
        String aStr = editTextRouteA.getText().toString().trim();
        String bStr = editTextRouteB.getText().toString().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            Toast.makeText(this, "Enter both route times.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);

            if (a <= 0 || b <= 0) {
                resultText = "Route times must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else if (a < b) {
                resultText = "Faster Route: Route A (" + String.format("%.2f", a) + " mins)";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            } else if (b < a) {
                resultText = "Faster Route: Route B (" + String.format("%.2f", b) + " mins)";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            } else {
                resultText = "Both routes take the same time (" + String.format("%.2f", a) + " mins)";
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textTravelTimeCompareResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textTravelTimeCompareResult.setText("Faster route will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TravelTimeCompare Result", resultText);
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
        editTextRouteA.setText("");
        editTextRouteB.setText("");
        resultText = "";
        textTravelTimeCompareResult.setText("Faster route will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}