package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ShowActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        // Get the city name passed from MainActivity
        String cityName = getIntent().getStringExtra("city_name");

        // Display the city name
        TextView textCityName = findViewById(R.id.text_city_name);
        textCityName.setText(cityName);

        // Back button goes back to MainActivity
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(v -> finish());
    }
}