package com.example.nasaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        Button nasaButton = findViewById(R.id.btnOpenNasa);
        nasaButton.setOnClickListener(v ->
                startActivity(new Intent(MainMenuActivity.this, NasaSearchActivity.class)));
    }
}
