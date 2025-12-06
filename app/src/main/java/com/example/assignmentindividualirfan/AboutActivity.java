package com.example.assignmentindividualirfan;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // 1. Handle the Back Button click (returns to MainActivity)
        Button buttonBack = findViewById(R.id.buttonBack);

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 2. Handle the clickable GitHub link
        TextView textViewGitHub = findViewById(R.id.textViewGitHub);
        textViewGitHub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This URL must match the text in the XML
                String url = "https://github.com/ipangggggg/ICT602-Vehicle-Loan-Calculator-App";

                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(url));
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(AboutActivity.this, "Cannot open link", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}