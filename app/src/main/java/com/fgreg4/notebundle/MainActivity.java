package com.fgreg4.notebundle;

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

    private EditText editTextNotesCount, editTextNoteValue;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textNoteBundleResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNotesCount = findViewById(R.id.editTextNotesCount);
        editTextNoteValue = findViewById(R.id.editTextNoteValue);
        btnCalculate = findViewById(R.id.btnCalculateNoteBundle);
        btnCopy = findViewById(R.id.btnCopyNoteBundle);
        btnShare = findViewById(R.id.btnShareNoteBundle);
        btnReset = findViewById(R.id.btnResetNoteBundle);
        resultCard = findViewById(R.id.resultCardNoteBundle);
        textNoteBundleResult = findViewById(R.id.textNoteBundleResult);

        resultCard.setVisibility(View.VISIBLE);
        textNoteBundleResult.setText("Bundle value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateNoteBundle();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateNoteBundle() {
        String countStr = editTextNotesCount.getText().toString().trim();
        String valueStr = editTextNoteValue.getText().toString().trim();

        if (countStr.isEmpty() || valueStr.isEmpty()) {
            Toast.makeText(this, "Enter notes count and value.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int count = Integer.parseInt(countStr);
            double value = Double.parseDouble(valueStr);

            if (count <= 0 || value <= 0) {
                resultText = "Notes count and value must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double total = count * value;
                resultText = "Bundle Value: " + String.format("%.2f", total);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textNoteBundleResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textNoteBundleResult.setText("Bundle value will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("NoteBundle Result", resultText);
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
        editTextNotesCount.setText("");
        editTextNoteValue.setText("");
        resultText = "";
        textNoteBundleResult.setText("Bundle value will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}