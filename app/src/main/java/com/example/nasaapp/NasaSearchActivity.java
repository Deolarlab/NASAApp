package com.example.nasaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NasaSearchActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private static final String PREFS = "NASA_PREFS";
    private static final String LAST_DATE = "LAST_DATE";
    private static final String API_KEY = "DEMO_KEY";

    private DrawerLayout drawerLayout;
    private EditText dateInput;
    private TextView titleText;
    private TextView dateText;
    private TextView explanationText;
    private TextView urlText;
    private ImageView openImageButton;

    private String currentTitle = "";
    private String currentDate = "";
    private String currentExplanation = "";
    private String currentUrl = "";
    private String currentHdUrl = "";

    private NasaDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nasa_search);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.drawer_open, R.string.drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        dateInput = findViewById(R.id.dateInput);
        titleText = findViewById(R.id.resultTitle);
        dateText = findViewById(R.id.resultDate);
        explanationText = findViewById(R.id.resultExplanation);
        urlText = findViewById(R.id.resultUrl);
        openImageButton = findViewById(R.id.openImageButton);

        dbHelper = new NasaDatabaseHelper(this);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        dateInput.setText(prefs.getString(LAST_DATE, "2024-01-01"));

        Button searchButton = findViewById(R.id.searchButton);
        Button saveButton = findViewById(R.id.saveButton);

        searchButton.setOnClickListener(v -> {
            String date = dateInput.getText().toString().trim();
            if (TextUtils.isEmpty(date)) {
                Toast.makeText(this, R.string.enter_date, Toast.LENGTH_SHORT).show();
                return;
            }

            prefs.edit().putString(LAST_DATE, date).apply();
            new NasaQueryTask().execute(date);
        });

        saveButton.setOnClickListener(v -> saveCurrentItem());

        openImageButton.setOnClickListener(v -> {
            if (!TextUtils.isEmpty(currentUrl)) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(currentUrl)));
            }
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    finish();
                }
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.nasa_toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_saved) {
            startActivity(new Intent(this, SavedItemsActivity.class));
            return true;
        } else if (id == R.id.action_help) {
            showHelpDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            startActivity(new Intent(this, MainMenuActivity.class));
        } else if (id == R.id.nav_saved) {
            startActivity(new Intent(this, SavedItemsActivity.class));
        } else if (id == R.id.nav_help) {
            showHelpDialog();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help_title)
                .setMessage(R.string.help_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void saveCurrentItem() {
        if (TextUtils.isEmpty(currentTitle)) {
            Snackbar.make(findViewById(R.id.nasaRoot), R.string.search_before_save, Snackbar.LENGTH_LONG).show();
            return;
        }

        NasaItem item = new NasaItem(currentTitle, currentDate, currentExplanation, currentUrl, currentHdUrl);
        dbHelper.insertFavourite(item);
        Snackbar.make(findViewById(R.id.nasaRoot), R.string.saved_successfully, Snackbar.LENGTH_LONG).show();
    }

    private class NasaQueryTask extends AsyncTask<String, Void, Boolean> {
        private String errorMessage = "";

        @Override
        protected Boolean doInBackground(String... strings) {
            try {
                String selectedDate = strings[0];
                String link = "https://api.nasa.gov/planetary/apod?api_key=" + API_KEY + "&date=" + selectedDate;

                URL url = new URL(link);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                JSONObject json = new JSONObject(response.toString());

                currentTitle = json.optString("title", "No title");
                currentDate = json.optString("date", "");
                currentExplanation = json.optString("explanation", "");
                currentUrl = json.optString("url", "");
                currentHdUrl = json.optString("hdurl", "");
                return true;

            } catch (Exception e) {
                errorMessage = e.getMessage();
                return false;
            }
        }

        @Override
        protected void onPostExecute(Boolean success) {
            if (success) {
                titleText.setText(currentTitle);
                dateText.setText(currentDate);
                explanationText.setText(currentExplanation);
                urlText.setText(currentUrl);
            } else {
                Toast.makeText(NasaSearchActivity.this,
                        getString(R.string.error_loading) + " " + errorMessage,
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}
