package com.example.nasaapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class NasaDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nasa_details);

        if (savedInstanceState == null) {
            NasaDetailsFragment fragment = new NasaDetailsFragment();
            fragment.setArguments(getIntent().getExtras());
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.detailsContainer, fragment)
                    .commit();
        }
    }
}
