package com.example.wastemanagement;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView tv = findViewById(R.id.tvWelcomeHome);
        tv.setText("Welcome Home! Waste Management System Ready 🚮");
    }
}
